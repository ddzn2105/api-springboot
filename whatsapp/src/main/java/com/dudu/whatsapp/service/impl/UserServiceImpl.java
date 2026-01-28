package com.dudu.whatsapp.service.impl;

import com.dudu.whatsapp.model.Endereco;
import com.dudu.whatsapp.model.Telefone;
import com.dudu.whatsapp.model.User;
import com.dudu.whatsapp.repository.EnderecoRepository;
import com.dudu.whatsapp.repository.TelefoneRepository;
import com.dudu.whatsapp.repository.UserRepository;
import com.dudu.whatsapp.service.UserService;
import com.dudu.whatsapp.service.ViaCepService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    UserRepository userRepository;
    @Autowired
    ViaCepService viaCepService;
    @Autowired
    EnderecoRepository enderecoRepository;
    @Autowired
    TwilioServiceImpl twilioService;
    @Autowired
    TelefoneRepository telefoneRepository;

    @Override
    public Iterable<User> buscarTodos() {
        return userRepository.findAll();
    }

    @Override
    public User buscarPorId(Long id) {
        Optional<User> user = userRepository.findById(id);
        return user.get();
    }

    @Override
    public void inserir(User user) {
        inserirUsuario(user);
        String telefone = user.getTelefone().getNumeroTelefone();
        String mensagem = "Cadastro realizado com sucesso!\n";
        mensagem += "Bem vindo a nossa plataforma " + user.getNome();
        mensagem += "\nSeus dados: \n" + user.toString();
        twilioService.enviarNotificacao(telefone, mensagem);
    }

    @Override
    public void atualizar(Long id, User user) {
        Optional<User> usuario = userRepository.findById(id);
        if(usuario.isPresent()){
            userRepository.deleteById(id);
            inserirUsuario(user);
        }
        else throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuário não encontrado!");

    }

    @Override
    public void deletar(Long id) {
        userRepository.deleteById(id);
    }

    private void inserirUsuario(User user) {
        // Resolve o endereço
        String cep = user.getEndereco().getCep();
        Endereco endereco = enderecoRepository.findById(cep).orElseGet(() -> {
            return enderecoRepository.save(viaCepService.consultarCep(cep));
        });
        user.setEndereco(endereco);


        userRepository.save(user);
    }
}

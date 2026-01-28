package com.dudu.whatsapp.service.impl;

import com.dudu.whatsapp.service.TwilioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class TwilioServiceImpl {

    @Autowired
    private TwilioService twilioService;

    @Value("${twilio.account.sid}")
    private String accountSid;

    @Value("${twilio.whatsapp.from}")
    private String fromNumber;

    public void enviarNotificacao(String celularDestino, String mensagem) {
        String para = "whatsapp:" + celularDestino;
        twilioService.enviarWhatsApp(accountSid, para, fromNumber, mensagem);
    }
}

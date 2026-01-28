package com.dudu.whatsapp.service;

import com.dudu.whatsapp.config.FeignConfig;
import com.dudu.whatsapp.config.TwilioConfig;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "twilio-api", url = "https://api.twilio.com/2010-04-01", configuration = FeignConfig.class)
public interface TwilioService {

    @PostMapping(value = "/Accounts/{accountSid}/Messages.json", consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    void enviarWhatsApp(
            @PathVariable("accountSid") String accountSid,
            @RequestParam("To") String to,
            @RequestParam("From") String from,
            @RequestParam("Body") String body
    );
}
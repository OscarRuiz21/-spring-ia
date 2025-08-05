package com.ru_learning.spring_ia.domain.service;

import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;
import dev.langchain4j.service.spring.AiService;

@AiService
public interface PlayIAService {

    @UserMessage("""
            Genera un saludo de bienvenida a la plataforma de gestion de peliculas {{platform}}.\s
            Usa menos de 120 caracteres y hazlo con el estilo de Ironman.
            """)
    String generateGreeting(@V("platform") String platform);

}

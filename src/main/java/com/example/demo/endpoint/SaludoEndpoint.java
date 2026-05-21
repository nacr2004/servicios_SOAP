package com.example.demo.endpoint;

import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

import com.example.demo.wsdl.GetSaludoRequest;
import com.example.demo.wsdl.GetSaludoResponse;

@Endpoint
public class SaludoEndpoint {

    private static final String NAMESPACE_URI =
        "http://www.example.com/ws/saludo";

    @PayloadRoot(
       namespace = NAMESPACE_URI,
       localPart = "getSaludoRequest"
    )

    @ResponsePayload
    public GetSaludoResponse getSaludo(
        @RequestPayload GetSaludoRequest request) {

        GetSaludoResponse response =
            new GetSaludoResponse();

        response.setNombre("Hola, " + request.getNombre());

        response.setEdad(request.getEdad());

        response.setCorreo(request.getCorreo());

        return response;
    }
}
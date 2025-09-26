package com.neogiciel.spring_mtls_simple;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import java.io.ByteArrayInputStream;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.io.ByteArrayInputStream;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Base64;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


@Controller
public class PageController {

     /*
    *Logger
    */
    static Logger LOGGER = LoggerFactory.getLogger(PageController.class);

    @GetMapping("/")
    public String index(Model model) {
        LOGGER.info("[PageController]***************home*******************");

        ServletRequestAttributes requestAttributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        Debug.display(requestAttributes.getRequest());

        return "index.html";
    }

    @GetMapping("/ssl")
    public String ssl(Model model) {
        LOGGER.info("[PageController]***************ssl*******************");
        ServletRequestAttributes requestAttributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        Debug.display(requestAttributes.getRequest());

        try{
            String header = requestAttributes.getRequest().getHeader("x-forwarded-tls-client-cert");
            LOGGER.info("[PageController] certificat = "+header);
            byte[] decodedBytes = Base64.getDecoder().decode(header);
            String certificat = new String(decodedBytes);
            LOGGER.info("[PageController] certificat = "+certificat);
            //certificat = Constantes.CERTIFICAT;

            if(certificat != null){
                String certificatDecode = certificat;
                //if (!certificatDecode.startsWith("-----BEGIN CERTIFICATE-----\n")) {
                //    certificatDecode = "-----BEGIN CERTIFICATE-----\n" + certificatDecode + "\n-----END CERTIFICATE-----";
                //}
                
                if (!certificatDecode.startsWith("-----BEGIN CERTIFICATE-----")) {
                    certificatDecode = "-----BEGIN CERTIFICATE-----\n" + certificatDecode + "\n-----END CERTIFICATE-----";
                }
                
                LOGGER.info("[PageController] certificatDecode = "+certificatDecode);
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(certificatDecode.getBytes());
                X509Certificate certificatClient = (X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(byteArrayInputStream);

                String certificatClientName = certificatClient.getSubjectX500Principal().getName();
                LOGGER.info("[PageController] certificatClientName = "+ certificatClientName);
                LOGGER.info("[PageController] getSerialNumber = "+ certificatClient.getSerialNumber());
                LOGGER.info("[PageController] getVersion() = "+ certificatClient.getVersion());
                LOGGER.info("[PageController] getIssuerUniqueID() = "+ certificatClient.getIssuerUniqueID());
                LOGGER.info("[PageController] getExtendedKeyUsage() = "+ certificatClient.getExtendedKeyUsage());
                LOGGER.info("[PageController] getPublicKey() = "+ certificatClient.getPublicKey());
                LOGGER.info("[PageController] getSerialNumber() = "+ certificatClient.getSerialNumber());
                
                
            }
        }catch(Exception e){
            LOGGER.info("[PageController] erreur = "+e.getMessage());
        }

        return "index.html";
    }

}

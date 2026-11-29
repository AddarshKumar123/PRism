package com.project.PRism.github.auth;

import java.io.FileReader;
import java.security.PrivateKey;
import java.sql.Date;
import java.time.Instant;

import org.bouncycastle.asn1.pkcs.PrivateKeyInfo;
import org.bouncycastle.openssl.PEMKeyPair;
import org.bouncycastle.openssl.PEMParser;
import org.bouncycastle.openssl.jcajce.JcaPEMKeyConverter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Jwts;
import jakarta.annotation.PostConstruct;

import java.io.Reader;
import java.io.IOException;

@Service
public class GitHubJwtService {
    @Value("${github.app.id}")
    private String githubAppId;
    
    @Value("${github.app.private-key}")
    private String githubPrivateKeyPath;

    private PrivateKey privateKey;

    @PostConstruct
    public void loadPrivateKey() {
        try (Reader reader = new FileReader(githubPrivateKeyPath);
        PEMParser pemParser = new PEMParser(reader)) {

        Object keyObject = pemParser.readObject();

        JcaPEMKeyConverter converter = new JcaPEMKeyConverter();

        if (keyObject instanceof PEMKeyPair keyPair) {
            privateKey = converter.getKeyPair(keyPair).getPrivate();
        } else if (keyObject instanceof PrivateKeyInfo privateKeyInfo) {
            privateKey = converter.getPrivateKey(privateKeyInfo);
        } else {
            throw new IllegalArgumentException(
                "Unsupported PEM private key format"
            );
        }

        } catch (IOException e) {
            throw new IllegalStateException(
                    "Failed to load GitHub App private key", e
            );
        }
    }

    public String generateJwt() {
        Instant now=Instant.now();
        
        return Jwts.builder()
        .issuer(githubAppId)
        .issuedAt(Date.from(now.minusSeconds(60)))
        .expiration(Date.from(now.plusSeconds(9 * 60)))
        .signWith(privateKey, Jwts.SIG.RS256)
        .compact();
    }
    
}

package signature;

import org.jose4j.jws.AlgorithmIdentifiers;
import org.jose4j.jws.JsonWebSignature;
import org.jose4j.jwt.JwtClaims;
import org.jose4j.jwt.NumericDate;

import java.security.*;
import java.time.LocalDateTime;
import java.time.ZoneOffset;

// TODO. 借助第三方API生成JWT令牌
public class Rsa256JwtGenerator {

    private final KeyStore keyStore;
    private JwtProperties jwtProperties;

    // TODO. 从安全路径加载特定的KeyStore密钥
    public Rsa256JwtGenerator() throws KeyStoreException {
        // DefaultResourceLoader loader = new DefaultResourceLoader();
        // Resource storeFile = loader.getResource(jwtProperties.getKeyStoreLocation());

        char[] password = jwtProperties.getKeyStorePassword() == null ? null
                : jwtProperties.getKeyStorePassword().toCharArray();

        keyStore = KeyStore.getInstance(jwtProperties.getKeyStoreType());
        // keyStore.load(storeFile.getInputStream(), password);
    }

    public String generateNewToken(AccessTokenRequest accessTokenRequest, LocalDateTime expiredDate) {
        try {
            // Create the Claims, which will be the content of the JWT
            JwtClaims claims = new JwtClaims();
            claims.setIssuer("administration");  // who creates the token and signs it
            claims.setExpirationTime(NumericDate.fromMilliseconds(expiredDate.toInstant(ZoneOffset.UTC).toEpochMilli()));
            claims.setGeneratedJwtId(); // a unique identifier for the token
            claims.setIssuedAtToNow(); // when the token was issued/created (now)
            claims.setNotBeforeMinutesInThePast(2); // time before which the token is not yet valid (2 minutes ago)
            claims.setSubject(accessTokenRequest.getUsername()); // the subject/principal is whom the token is about

            // Add details
            if (null != accessTokenRequest.getDetails()) {
                accessTokenRequest.getDetails().forEach(claims::setClaim);
            }
            return sign(claims);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    // TODO. 基于特定KeyStore文件中private Key数据签名并生成JWT
    // private key存储在服务器文件中，避免在项目源码中直接使用
    private String sign(JwtClaims claims) throws Exception {
        Key privateKey = keyStore.getKey(jwtProperties.getKeyStorePrivatePasswordsKey(),
                jwtProperties.getKeyStorePrivatePasswordsValue().toCharArray());

        // A JWT is a JWS and/or a JWE with JSON claims as the payload.
        // In this example it is a JWS so we create a JsonWebSignature object.
        JsonWebSignature jws = new JsonWebSignature();

        // The payload of the JWS is JSON content of the JWT Claims
        jws.setPayload(claims.toJson());

        // The JWT is signed using the private key
        jws.setKey(privateKey);

        // Set the signature algorithm on the JWT/JWS that will integrity protect the claims
        jws.setAlgorithmHeaderValue(AlgorithmIdentifiers.RSA_USING_SHA256);

        // Sign the JWS and produce the compact serialization or the complete JWT/JWS
        // representation, which is a string consisting of three dot ('.') separated
        // base64url-encoded parts in the form Header.Payload.Signature
        // If you wanted to encrypt it, you can simply set this jwt as the payload
        // of a JsonWebEncryption object and set the cty (Content Type) header to "jwt".
        return jws.getCompactSerialization();
    }
}

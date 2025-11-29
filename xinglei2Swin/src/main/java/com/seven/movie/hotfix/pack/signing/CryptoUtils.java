package com.seven.movie.hotfix.pack.signing;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.GeneralSecurityException;
import java.security.Key;
import java.security.KeyFactory;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.spec.ECPrivateKeySpec;
import java.security.spec.ECPublicKeySpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import java.security.spec.PKCS8EncodedKeySpec;
import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.asn1.ASN1InputStream;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.asn1.pkcs.PrivateKeyInfo;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x9.X9ObjectIdentifiers;

public class CryptoUtils {
    static final Map<String, String> ALG_TO_ID = new HashMap();
    static final Map<String, String> ID_TO_ALG = new HashMap();

    static {
        String str = "SHA256withECDSA";
        ID_TO_ALG.put(X9ObjectIdentifiers.ecdsa_with_SHA256.getId(), str);
        String str2 = "SHA384withECDSA";
        ID_TO_ALG.put(X9ObjectIdentifiers.ecdsa_with_SHA384.getId(), str2);
        String str3 = "SHA512withECDSA";
        ID_TO_ALG.put(X9ObjectIdentifiers.ecdsa_with_SHA512.getId(), str3);
        String str4 = "SHA1withRSA";
        ID_TO_ALG.put(PKCSObjectIdentifiers.sha1WithRSAEncryption.getId(), str4);
        String str5 = "SHA256withRSA";
        ID_TO_ALG.put(PKCSObjectIdentifiers.sha256WithRSAEncryption.getId(), str5);
        String str6 = "SHA512withRSA";
        ID_TO_ALG.put(PKCSObjectIdentifiers.sha512WithRSAEncryption.getId(), str6);
        ALG_TO_ID.put(str, X9ObjectIdentifiers.ecdsa_with_SHA256.getId());
        ALG_TO_ID.put(str2, X9ObjectIdentifiers.ecdsa_with_SHA384.getId());
        ALG_TO_ID.put(str3, X9ObjectIdentifiers.ecdsa_with_SHA512.getId());
        ALG_TO_ID.put(str4, PKCSObjectIdentifiers.sha1WithRSAEncryption.getId());
        ALG_TO_ID.put(str5, PKCSObjectIdentifiers.sha256WithRSAEncryption.getId());
        ALG_TO_ID.put(str6, PKCSObjectIdentifiers.sha512WithRSAEncryption.getId());
    }

    static String getSignatureAlgorithm(Key key) throws Exception {
        String str = "EC";
        if (str.equals(key.getAlgorithm())) {
            KeyFactory instance = KeyFactory.getInstance(str);
            if (key instanceof PublicKey) {
                key = ((ECPublicKeySpec) instance.getKeySpec(key, ECPublicKeySpec.class)).getParams().getCurve().getField().getFieldSize();
            } else if (key instanceof PrivateKey) {
                key = ((ECPrivateKeySpec) instance.getKeySpec(key, ECPrivateKeySpec.class)).getParams().getCurve().getField().getFieldSize();
            } else {
                throw new InvalidKeySpecException();
            }
            if (key <= 256) {
                return "SHA256withECDSA";
            }
            return key <= 384 ? "SHA384withECDSA" : "SHA512withECDSA";
        } else {
            if ("RSA".equals(key.getAlgorithm())) {
                return "SHA256withRSA";
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Unsupported key type ");
            stringBuilder.append(key.getAlgorithm());
            throw new IllegalArgumentException(stringBuilder.toString());
        }
    }

    static AlgorithmIdentifier getSignatureAlgorithmIdentifier(Key key) throws Exception {
        String str = (String) ALG_TO_ID.get(getSignatureAlgorithm(key));
        if (str != null) {
            return new AlgorithmIdentifier(new ASN1ObjectIdentifier(str));
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Unsupported key type ");
        stringBuilder.append(key.getAlgorithm());
        throw new IllegalArgumentException(stringBuilder.toString());
    }

    public static X509Certificate readCertificate(InputStream inputStream) throws IOException, GeneralSecurityException {
        try {
            X509Certificate x509Certificate = (X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(inputStream);
            return x509Certificate;
        } finally {
            inputStream.close();
        }
    }

    public static PrivateKey readPrivateKey(InputStream inputStream) throws IOException, GeneralSecurityException {
        try {
            ByteArrayOutputStream byteArrayStream = new ByteArrayStream();
            byteArrayStream.readFrom(inputStream);
            KeySpec pKCS8EncodedKeySpec = new PKCS8EncodedKeySpec(byteArrayStream.toByteArray());
            PrivateKey generatePrivate = KeyFactory.getInstance(PrivateKeyInfo.getInstance(new ASN1InputStream(new ByteArrayInputStream(pKCS8EncodedKeySpec.getEncoded())).readObject()).getPrivateKeyAlgorithm().getAlgorithm().getId()).generatePrivate(pKCS8EncodedKeySpec);
            return generatePrivate;
        } finally {
            inputStream.close();
        }
    }
}

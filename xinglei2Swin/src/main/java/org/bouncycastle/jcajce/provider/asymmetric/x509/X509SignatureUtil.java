package org.bouncycastle.jcajce.provider.asymmetric.x509;

import java.io.IOException;
import java.security.AlgorithmParameters;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.Provider;
import java.security.Security;
import java.security.Signature;
import java.security.SignatureException;
import java.security.spec.PSSParameterSpec;
import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Null;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DERNull;
import org.bouncycastle.asn1.edec.EdECObjectIdentifiers;
import org.bouncycastle.asn1.misc.MiscObjectIdentifiers;
import org.bouncycastle.asn1.oiw.OIWObjectIdentifiers;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.asn1.pkcs.RSASSAPSSparams;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x9.X9ObjectIdentifiers;
import org.bouncycastle.jcajce.spec.EdDSAParameterSpec;
import org.bouncycastle.jcajce.util.MessageDigestUtils;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.bouncycastle.util.encoders.Hex;

class X509SignatureUtil {
    private static final Map<ASN1ObjectIdentifier, String> algNames = new HashMap();
    private static final ASN1Null derNull = DERNull.INSTANCE;

    static {
        algNames.put(EdECObjectIdentifiers.id_Ed25519, EdDSAParameterSpec.Ed25519);
        algNames.put(EdECObjectIdentifiers.id_Ed448, EdDSAParameterSpec.Ed448);
        String str = "SHA1withDSA";
        algNames.put(OIWObjectIdentifiers.dsaWithSHA1, str);
        algNames.put(X9ObjectIdentifiers.id_dsa_with_sha1, str);
    }

    X509SignatureUtil() {
    }

    private static String findAlgName(ASN1ObjectIdentifier aSN1ObjectIdentifier) {
        Provider provider = Security.getProvider(BouncyCastleProvider.PROVIDER_NAME);
        if (provider != null) {
            String lookupAlg = lookupAlg(provider, aSN1ObjectIdentifier);
            if (lookupAlg != null) {
                return lookupAlg;
            }
        }
        Provider[] providers = Security.getProviders();
        for (int i = 0; i != providers.length; i++) {
            if (provider != providers[i]) {
                String lookupAlg2 = lookupAlg(providers[i], aSN1ObjectIdentifier);
                if (lookupAlg2 != null) {
                    return lookupAlg2;
                }
            }
        }
        return aSN1ObjectIdentifier.getId();
    }

    private static String getDigestAlgName(ASN1ObjectIdentifier aSN1ObjectIdentifier) {
        String digestName = MessageDigestUtils.getDigestName(aSN1ObjectIdentifier);
        int indexOf = digestName.indexOf(45);
        if (indexOf <= 0 || digestName.startsWith("SHA3")) {
            return digestName;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(digestName.substring(0, indexOf));
        stringBuilder.append(digestName.substring(indexOf + 1));
        return stringBuilder.toString();
    }

    static String getSignatureName(AlgorithmIdentifier algorithmIdentifier) {
        ASN1Encodable parameters = algorithmIdentifier.getParameters();
        if (!(parameters == null || derNull.equals(parameters))) {
            StringBuilder stringBuilder;
            if (algorithmIdentifier.getAlgorithm().equals(PKCSObjectIdentifiers.id_RSASSA_PSS)) {
                RSASSAPSSparams instance = RSASSAPSSparams.getInstance(parameters);
                stringBuilder = new StringBuilder();
                stringBuilder.append(getDigestAlgName(instance.getHashAlgorithm().getAlgorithm()));
                stringBuilder.append("withRSAandMGF1");
                return stringBuilder.toString();
            } else if (algorithmIdentifier.getAlgorithm().equals(X9ObjectIdentifiers.ecdsa_with_SHA2)) {
                ASN1Sequence instance2 = ASN1Sequence.getInstance(parameters);
                stringBuilder = new StringBuilder();
                stringBuilder.append(getDigestAlgName((ASN1ObjectIdentifier) instance2.getObjectAt(0)));
                stringBuilder.append("withECDSA");
                return stringBuilder.toString();
            }
        }
        String str = (String) algNames.get(algorithmIdentifier.getAlgorithm());
        return str != null ? str : findAlgName(algorithmIdentifier.getAlgorithm());
    }

    static boolean isCompositeAlgorithm(AlgorithmIdentifier algorithmIdentifier) {
        return MiscObjectIdentifiers.id_alg_composite.equals(algorithmIdentifier.getAlgorithm());
    }

    private static String lookupAlg(Provider provider, ASN1ObjectIdentifier aSN1ObjectIdentifier) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Alg.Alias.Signature.");
        stringBuilder.append(aSN1ObjectIdentifier);
        String property = provider.getProperty(stringBuilder.toString());
        if (property != null) {
            return property;
        }
        stringBuilder = new StringBuilder();
        stringBuilder.append("Alg.Alias.Signature.OID.");
        stringBuilder.append(aSN1ObjectIdentifier);
        String property2 = provider.getProperty(stringBuilder.toString());
        return property2 != null ? property2 : null;
    }

    static void prettyPrintSignature(byte[] bArr, StringBuffer stringBuffer, String str) {
        int length = bArr.length;
        stringBuffer.append("            Signature: ");
        if (length > 20) {
            stringBuffer.append(Hex.toHexString(bArr, 0, 20));
            stringBuffer.append(str);
            length = 20;
            while (length < bArr.length) {
                int length2 = bArr.length - 20;
                stringBuffer.append("                       ");
                stringBuffer.append(length < length2 ? Hex.toHexString(bArr, length, 20) : Hex.toHexString(bArr, length, bArr.length - length));
                stringBuffer.append(str);
                length += 20;
            }
            return;
        }
        stringBuffer.append(Hex.toHexString(bArr));
        stringBuffer.append(str);
    }

    static void setSignatureParameters(Signature signature, ASN1Encodable aSN1Encodable) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException {
        StringBuilder stringBuilder;
        if (aSN1Encodable != null && !derNull.equals(aSN1Encodable)) {
            AlgorithmParameters instance = AlgorithmParameters.getInstance(signature.getAlgorithm(), signature.getProvider());
            try {
                instance.init(aSN1Encodable.toASN1Primitive().getEncoded());
                if (signature.getAlgorithm().endsWith("MGF1")) {
                    try {
                        signature.setParameter(instance.getParameterSpec(PSSParameterSpec.class));
                    } catch (GeneralSecurityException e) {
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("Exception extracting parameters: ");
                        stringBuilder.append(e.getMessage());
                        throw new SignatureException(stringBuilder.toString());
                    }
                }
            } catch (IOException e2) {
                stringBuilder = new StringBuilder();
                stringBuilder.append("IOException decoding parameters: ");
                stringBuilder.append(e2.getMessage());
                throw new SignatureException(stringBuilder.toString());
            }
        }
    }
}

package org.bouncycastle.jcajce.provider.asymmetric.dsa;

import java.math.BigInteger;
import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.interfaces.DSAParams;
import java.security.interfaces.DSAPrivateKey;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.oiw.OIWObjectIdentifiers;
import org.bouncycastle.asn1.x9.X9ObjectIdentifiers;
import org.bouncycastle.crypto.params.AsymmetricKeyParameter;
import org.bouncycastle.crypto.params.DSAParameters;
import org.bouncycastle.crypto.params.DSAPrivateKeyParameters;
import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.Fingerprint;

public class DSAUtil {
    public static final ASN1ObjectIdentifier[] dsaOids = new ASN1ObjectIdentifier[]{X9ObjectIdentifiers.id_dsa, OIWObjectIdentifiers.dsaWithSHA1, X9ObjectIdentifiers.id_dsa_with_sha1};

    static String generateKeyFingerprint(BigInteger bigInteger, DSAParams dSAParams) {
        return new Fingerprint(Arrays.concatenate(bigInteger.toByteArray(), dSAParams.getP().toByteArray(), dSAParams.getQ().toByteArray(), dSAParams.getG().toByteArray())).toString();
    }

    public static AsymmetricKeyParameter generatePrivateKeyParameter(PrivateKey privateKey) throws InvalidKeyException {
        if (privateKey instanceof DSAPrivateKey) {
            DSAPrivateKey dSAPrivateKey = (DSAPrivateKey) privateKey;
            return new DSAPrivateKeyParameters(dSAPrivateKey.getX(), new DSAParameters(dSAPrivateKey.getParams().getP(), dSAPrivateKey.getParams().getQ(), dSAPrivateKey.getParams().getG()));
        }
        throw new InvalidKeyException("can't identify DSA private key.");
    }

    public static org.bouncycastle.crypto.params.AsymmetricKeyParameter generatePublicKeyParameter(java.security.PublicKey r3) throws java.security.InvalidKeyException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = r3 instanceof org.bouncycastle.jcajce.provider.asymmetric.dsa.BCDSAPublicKey;
        if (r0 == 0) goto L_0x000b;
    L_0x0004:
        r3 = (org.bouncycastle.jcajce.provider.asymmetric.dsa.BCDSAPublicKey) r3;
        r3 = r3.engineGetKeyParameters();
        return r3;
    L_0x000b:
        r0 = r3 instanceof java.security.interfaces.DSAPublicKey;
        if (r0 == 0) goto L_0x001b;
    L_0x000f:
        r0 = new org.bouncycastle.jcajce.provider.asymmetric.dsa.BCDSAPublicKey;
        r3 = (java.security.interfaces.DSAPublicKey) r3;
        r0.<init>(r3);
        r3 = r0.engineGetKeyParameters();
        return r3;
    L_0x001b:
        r0 = r3.getEncoded();	 Catch:{ Exception -> 0x002d }
        r1 = new org.bouncycastle.jcajce.provider.asymmetric.dsa.BCDSAPublicKey;	 Catch:{ Exception -> 0x002d }
        r0 = org.bouncycastle.asn1.x509.SubjectPublicKeyInfo.getInstance(r0);	 Catch:{ Exception -> 0x002d }
        r1.<init>(r0);	 Catch:{ Exception -> 0x002d }
        r3 = r1.engineGetKeyParameters();	 Catch:{ Exception -> 0x002d }
        return r3;
    L_0x002d:
        r0 = new java.security.InvalidKeyException;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "can't identify DSA public key: ";
        r1.append(r2);
        r3 = r3.getClass();
        r3 = r3.getName();
        r1.append(r3);
        r3 = r1.toString();
        r0.<init>(r3);
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.dsa.DSAUtil.generatePublicKeyParameter(java.security.PublicKey):org.bouncycastle.crypto.params.AsymmetricKeyParameter");
    }

    public static boolean isDsaOid(ASN1ObjectIdentifier aSN1ObjectIdentifier) {
        int i = 0;
        while (true) {
            ASN1ObjectIdentifier[] aSN1ObjectIdentifierArr = dsaOids;
            if (i == aSN1ObjectIdentifierArr.length) {
                return false;
            }
            if (aSN1ObjectIdentifier.equals(aSN1ObjectIdentifierArr[i])) {
                return true;
            }
            i++;
        }
    }

    static DSAParameters toDSAParameters(DSAParams dSAParams) {
        return dSAParams != null ? new DSAParameters(dSAParams.getP(), dSAParams.getQ(), dSAParams.getG()) : null;
    }
}

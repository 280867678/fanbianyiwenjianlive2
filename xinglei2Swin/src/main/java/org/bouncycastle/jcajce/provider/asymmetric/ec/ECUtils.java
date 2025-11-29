package org.bouncycastle.jcajce.provider.asymmetric.ec;

import java.math.BigInteger;
import java.security.InvalidKeyException;
import java.security.PublicKey;
import java.security.spec.ECGenParameterSpec;
import java.security.spec.ECParameterSpec;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.DERNull;
import org.bouncycastle.asn1.x9.X962Parameters;
import org.bouncycastle.asn1.x9.X9ECParameters;
import org.bouncycastle.asn1.x9.X9ECPoint;
import org.bouncycastle.crypto.params.AsymmetricKeyParameter;
import org.bouncycastle.jcajce.provider.asymmetric.util.EC5Util;
import org.bouncycastle.jcajce.provider.asymmetric.util.ECUtil;
import org.bouncycastle.jce.spec.ECNamedCurveSpec;
import org.bouncycastle.math.ec.ECCurve;

class ECUtils {
    ECUtils() {
    }

    static AsymmetricKeyParameter generatePublicKeyParameter(PublicKey publicKey) throws InvalidKeyException {
        return publicKey instanceof BCECPublicKey ? ((BCECPublicKey) publicKey).engineGetKeyParameters() : ECUtil.generatePublicKeyParameter(publicKey);
    }

    static X9ECParameters getDomainParametersFromGenSpec(ECGenParameterSpec eCGenParameterSpec) {
        return getDomainParametersFromName(eCGenParameterSpec.getName());
    }

    static X962Parameters getDomainParametersFromName(ECParameterSpec eCParameterSpec, boolean z) {
        if (eCParameterSpec instanceof ECNamedCurveSpec) {
            ECNamedCurveSpec eCNamedCurveSpec = (ECNamedCurveSpec) eCParameterSpec;
            ASN1ObjectIdentifier namedCurveOid = ECUtil.getNamedCurveOid(eCNamedCurveSpec.getName());
            if (namedCurveOid == null) {
                namedCurveOid = new ASN1ObjectIdentifier(eCNamedCurveSpec.getName());
            }
            return new X962Parameters(namedCurveOid);
        } else if (eCParameterSpec == null) {
            return new X962Parameters(DERNull.INSTANCE);
        } else {
            ECCurve convertCurve = EC5Util.convertCurve(eCParameterSpec.getCurve());
            return new X962Parameters(new X9ECParameters(convertCurve, new X9ECPoint(EC5Util.convertPoint(convertCurve, eCParameterSpec.getGenerator()), z), eCParameterSpec.getOrder(), BigInteger.valueOf((long) eCParameterSpec.getCofactor()), eCParameterSpec.getCurve().getSeed()));
        }
    }

    static org.bouncycastle.asn1.x9.X9ECParameters getDomainParametersFromName(java.lang.String r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = 0;
        r1 = r3.charAt(r0);	 Catch:{ IllegalArgumentException -> 0x0032 }
        r2 = 48;	 Catch:{ IllegalArgumentException -> 0x0032 }
        if (r1 < r2) goto L_0x001b;	 Catch:{ IllegalArgumentException -> 0x0032 }
    L_0x0009:
        r0 = r3.charAt(r0);	 Catch:{ IllegalArgumentException -> 0x0032 }
        r1 = 50;	 Catch:{ IllegalArgumentException -> 0x0032 }
        if (r0 > r1) goto L_0x001b;	 Catch:{ IllegalArgumentException -> 0x0032 }
    L_0x0011:
        r0 = new org.bouncycastle.asn1.ASN1ObjectIdentifier;	 Catch:{ IllegalArgumentException -> 0x0032 }
        r0.<init>(r3);	 Catch:{ IllegalArgumentException -> 0x0032 }
        r3 = org.bouncycastle.jcajce.provider.asymmetric.util.ECUtil.getNamedCurveByOid(r0);	 Catch:{ IllegalArgumentException -> 0x0032 }
        goto L_0x0036;	 Catch:{ IllegalArgumentException -> 0x0032 }
    L_0x001b:
        r0 = 32;	 Catch:{ IllegalArgumentException -> 0x0032 }
        r1 = r3.indexOf(r0);	 Catch:{ IllegalArgumentException -> 0x0032 }
        if (r1 <= 0) goto L_0x002d;	 Catch:{ IllegalArgumentException -> 0x0032 }
    L_0x0023:
        r0 = r3.indexOf(r0);	 Catch:{ IllegalArgumentException -> 0x0032 }
        r0 = r0 + 1;	 Catch:{ IllegalArgumentException -> 0x0032 }
        r3 = r3.substring(r0);	 Catch:{ IllegalArgumentException -> 0x0032 }
    L_0x002d:
        r3 = org.bouncycastle.jcajce.provider.asymmetric.util.ECUtil.getNamedCurveByName(r3);	 Catch:{ IllegalArgumentException -> 0x0032 }
        goto L_0x0036;
    L_0x0032:
        r3 = org.bouncycastle.jcajce.provider.asymmetric.util.ECUtil.getNamedCurveByName(r3);
    L_0x0036:
        return r3;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.ec.ECUtils.getDomainParametersFromName(java.lang.String):org.bouncycastle.asn1.x9.X9ECParameters");
    }
}

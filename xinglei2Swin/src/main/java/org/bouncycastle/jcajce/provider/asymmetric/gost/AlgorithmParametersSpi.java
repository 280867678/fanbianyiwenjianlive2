package org.bouncycastle.jcajce.provider.asymmetric.gost;

import java.io.IOException;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import org.bouncycastle.jce.spec.GOST3410ParameterSpec;
import org.bouncycastle.jce.spec.GOST3410PublicKeyParameterSetSpec;

public class AlgorithmParametersSpi extends java.security.AlgorithmParametersSpi {
    GOST3410ParameterSpec currentSpec;

    protected byte[] engineGetEncoded() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r5 = this;
        r0 = new org.bouncycastle.asn1.cryptopro.GOST3410PublicKeyAlgParameters;
        r1 = new org.bouncycastle.asn1.ASN1ObjectIdentifier;
        r2 = r5.currentSpec;
        r2 = r2.getPublicKeyParamSetOID();
        r1.<init>(r2);
        r2 = new org.bouncycastle.asn1.ASN1ObjectIdentifier;
        r3 = r5.currentSpec;
        r3 = r3.getDigestParamSetOID();
        r2.<init>(r3);
        r3 = new org.bouncycastle.asn1.ASN1ObjectIdentifier;
        r4 = r5.currentSpec;
        r4 = r4.getEncryptionParamSetOID();
        r3.<init>(r4);
        r0.<init>(r1, r2, r3);
        r1 = "DER";	 Catch:{ IOException -> 0x002d }
        r0 = r0.getEncoded(r1);	 Catch:{ IOException -> 0x002d }
        return r0;
    L_0x002d:
        r0 = new java.lang.RuntimeException;
        r1 = "Error encoding GOST3410Parameters";
        r0.<init>(r1);
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.gost.AlgorithmParametersSpi.engineGetEncoded():byte[]");
    }

    protected byte[] engineGetEncoded(String str) {
        if (!isASN1FormatString(str)) {
            if (!str.equalsIgnoreCase("X.509")) {
                return null;
            }
        }
        return engineGetEncoded();
    }

    protected AlgorithmParameterSpec engineGetParameterSpec(Class cls) throws InvalidParameterSpecException {
        if (cls != null) {
            return localEngineGetParameterSpec(cls);
        }
        throw new NullPointerException("argument to getParameterSpec must not be null");
    }

    protected void engineInit(AlgorithmParameterSpec algorithmParameterSpec) throws InvalidParameterSpecException {
        if (algorithmParameterSpec instanceof GOST3410ParameterSpec) {
            this.currentSpec = (GOST3410ParameterSpec) algorithmParameterSpec;
            return;
        }
        throw new InvalidParameterSpecException("GOST3410ParameterSpec required to initialise a GOST3410 algorithm parameters object");
    }

    protected void engineInit(byte[] r2) throws java.io.IOException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r1 = this;
        r0 = "Not a valid GOST3410 Parameter encoding.";
        r2 = org.bouncycastle.asn1.ASN1Primitive.fromByteArray(r2);	 Catch:{ ClassCastException -> 0x0019, ArrayIndexOutOfBoundsException -> 0x0013 }
        r2 = (org.bouncycastle.asn1.ASN1Sequence) r2;	 Catch:{ ClassCastException -> 0x0019, ArrayIndexOutOfBoundsException -> 0x0013 }
        r2 = org.bouncycastle.asn1.cryptopro.GOST3410PublicKeyAlgParameters.getInstance(r2);	 Catch:{ ClassCastException -> 0x0019, ArrayIndexOutOfBoundsException -> 0x0013 }
        r2 = org.bouncycastle.jce.spec.GOST3410ParameterSpec.fromPublicKeyAlg(r2);	 Catch:{ ClassCastException -> 0x0019, ArrayIndexOutOfBoundsException -> 0x0013 }
        r1.currentSpec = r2;	 Catch:{ ClassCastException -> 0x0019, ArrayIndexOutOfBoundsException -> 0x0013 }
        return;
    L_0x0013:
        r2 = new java.io.IOException;
        r2.<init>(r0);
        throw r2;
    L_0x0019:
        r2 = new java.io.IOException;
        r2.<init>(r0);
        throw r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.gost.AlgorithmParametersSpi.engineInit(byte[]):void");
    }

    protected void engineInit(byte[] bArr, String str) throws IOException {
        if (!isASN1FormatString(str)) {
            if (!str.equalsIgnoreCase("X.509")) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unknown parameter format ");
                stringBuilder.append(str);
                throw new IOException(stringBuilder.toString());
            }
        }
        engineInit(bArr);
    }

    protected String engineToString() {
        return "GOST3410 Parameters";
    }

    protected boolean isASN1FormatString(String str) {
        if (str != null) {
            if (!str.equals("ASN.1")) {
                return false;
            }
        }
        return true;
    }

    protected AlgorithmParameterSpec localEngineGetParameterSpec(Class cls) throws InvalidParameterSpecException {
        if (cls != GOST3410PublicKeyParameterSetSpec.class) {
            if (cls != AlgorithmParameterSpec.class) {
                throw new InvalidParameterSpecException("unknown parameter spec passed to GOST3410 parameters object.");
            }
        }
        return this.currentSpec;
    }
}

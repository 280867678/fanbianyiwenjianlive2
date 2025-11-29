package org.bouncycastle.jcajce.provider.asymmetric.dsa;

import java.io.IOException;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.DSAParameterSpec;
import java.security.spec.InvalidParameterSpecException;

public class AlgorithmParametersSpi extends java.security.AlgorithmParametersSpi {
    DSAParameterSpec currentSpec;

    protected byte[] engineGetEncoded() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r4 = this;
        r0 = new org.bouncycastle.asn1.x509.DSAParameter;
        r1 = r4.currentSpec;
        r1 = r1.getP();
        r2 = r4.currentSpec;
        r2 = r2.getQ();
        r3 = r4.currentSpec;
        r3 = r3.getG();
        r0.<init>(r1, r2, r3);
        r1 = "DER";	 Catch:{ IOException -> 0x001e }
        r0 = r0.getEncoded(r1);	 Catch:{ IOException -> 0x001e }
        return r0;
    L_0x001e:
        r0 = new java.lang.RuntimeException;
        r1 = "Error encoding DSAParameters";
        r0.<init>(r1);
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.dsa.AlgorithmParametersSpi.engineGetEncoded():byte[]");
    }

    protected byte[] engineGetEncoded(String str) {
        return isASN1FormatString(str) ? engineGetEncoded() : null;
    }

    protected AlgorithmParameterSpec engineGetParameterSpec(Class cls) throws InvalidParameterSpecException {
        if (cls != null) {
            return localEngineGetParameterSpec(cls);
        }
        throw new NullPointerException("argument to getParameterSpec must not be null");
    }

    protected void engineInit(AlgorithmParameterSpec algorithmParameterSpec) throws InvalidParameterSpecException {
        if (algorithmParameterSpec instanceof DSAParameterSpec) {
            this.currentSpec = (DSAParameterSpec) algorithmParameterSpec;
            return;
        }
        throw new InvalidParameterSpecException("DSAParameterSpec required to initialise a DSA algorithm parameters object");
    }

    protected void engineInit(byte[] r5) throws java.io.IOException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r4 = this;
        r0 = "Not a valid DSA Parameter encoding.";
        r5 = org.bouncycastle.asn1.ASN1Primitive.fromByteArray(r5);	 Catch:{ ClassCastException -> 0x0024, ArrayIndexOutOfBoundsException -> 0x001e }
        r5 = org.bouncycastle.asn1.x509.DSAParameter.getInstance(r5);	 Catch:{ ClassCastException -> 0x0024, ArrayIndexOutOfBoundsException -> 0x001e }
        r1 = new java.security.spec.DSAParameterSpec;	 Catch:{ ClassCastException -> 0x0024, ArrayIndexOutOfBoundsException -> 0x001e }
        r2 = r5.getP();	 Catch:{ ClassCastException -> 0x0024, ArrayIndexOutOfBoundsException -> 0x001e }
        r3 = r5.getQ();	 Catch:{ ClassCastException -> 0x0024, ArrayIndexOutOfBoundsException -> 0x001e }
        r5 = r5.getG();	 Catch:{ ClassCastException -> 0x0024, ArrayIndexOutOfBoundsException -> 0x001e }
        r1.<init>(r2, r3, r5);	 Catch:{ ClassCastException -> 0x0024, ArrayIndexOutOfBoundsException -> 0x001e }
        r4.currentSpec = r1;	 Catch:{ ClassCastException -> 0x0024, ArrayIndexOutOfBoundsException -> 0x001e }
        return;
    L_0x001e:
        r5 = new java.io.IOException;
        r5.<init>(r0);
        throw r5;
    L_0x0024:
        r5 = new java.io.IOException;
        r5.<init>(r0);
        throw r5;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.dsa.AlgorithmParametersSpi.engineInit(byte[]):void");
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
        return "DSA Parameters";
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
        if (cls != DSAParameterSpec.class) {
            if (cls != AlgorithmParameterSpec.class) {
                throw new InvalidParameterSpecException("unknown parameter spec passed to DSA parameters object.");
            }
        }
        return this.currentSpec;
    }
}

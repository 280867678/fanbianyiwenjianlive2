package org.bouncycastle.jcajce.provider.asymmetric.dh;

import java.io.IOException;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import javax.crypto.spec.DHParameterSpec;

public class AlgorithmParametersSpi extends java.security.AlgorithmParametersSpi {
    DHParameterSpec currentSpec;

    protected byte[] engineGetEncoded() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r4 = this;
        r0 = new org.bouncycastle.asn1.pkcs.DHParameter;
        r1 = r4.currentSpec;
        r1 = r1.getP();
        r2 = r4.currentSpec;
        r2 = r2.getG();
        r3 = r4.currentSpec;
        r3 = r3.getL();
        r0.<init>(r1, r2, r3);
        r1 = "DER";	 Catch:{ IOException -> 0x001e }
        r0 = r0.getEncoded(r1);	 Catch:{ IOException -> 0x001e }
        return r0;
    L_0x001e:
        r0 = new java.lang.RuntimeException;
        r1 = "Error encoding DHParameters";
        r0.<init>(r1);
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.dh.AlgorithmParametersSpi.engineGetEncoded():byte[]");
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
        if (algorithmParameterSpec instanceof DHParameterSpec) {
            this.currentSpec = (DHParameterSpec) algorithmParameterSpec;
            return;
        }
        throw new InvalidParameterSpecException("DHParameterSpec required to initialise a Diffie-Hellman algorithm parameters object");
    }

    protected void engineInit(byte[] r5) throws java.io.IOException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r4 = this;
        r0 = "Not a valid DH Parameter encoding.";
        r5 = org.bouncycastle.asn1.pkcs.DHParameter.getInstance(r5);	 Catch:{ ClassCastException -> 0x0039, ArrayIndexOutOfBoundsException -> 0x0033 }
        r1 = r5.getL();	 Catch:{ ClassCastException -> 0x0039, ArrayIndexOutOfBoundsException -> 0x0033 }
        if (r1 == 0) goto L_0x0024;	 Catch:{ ClassCastException -> 0x0039, ArrayIndexOutOfBoundsException -> 0x0033 }
    L_0x000c:
        r1 = new javax.crypto.spec.DHParameterSpec;	 Catch:{ ClassCastException -> 0x0039, ArrayIndexOutOfBoundsException -> 0x0033 }
        r2 = r5.getP();	 Catch:{ ClassCastException -> 0x0039, ArrayIndexOutOfBoundsException -> 0x0033 }
        r3 = r5.getG();	 Catch:{ ClassCastException -> 0x0039, ArrayIndexOutOfBoundsException -> 0x0033 }
        r5 = r5.getL();	 Catch:{ ClassCastException -> 0x0039, ArrayIndexOutOfBoundsException -> 0x0033 }
        r5 = r5.intValue();	 Catch:{ ClassCastException -> 0x0039, ArrayIndexOutOfBoundsException -> 0x0033 }
        r1.<init>(r2, r3, r5);	 Catch:{ ClassCastException -> 0x0039, ArrayIndexOutOfBoundsException -> 0x0033 }
    L_0x0021:
        r4.currentSpec = r1;	 Catch:{ ClassCastException -> 0x0039, ArrayIndexOutOfBoundsException -> 0x0033 }
        goto L_0x0032;	 Catch:{ ClassCastException -> 0x0039, ArrayIndexOutOfBoundsException -> 0x0033 }
    L_0x0024:
        r1 = new javax.crypto.spec.DHParameterSpec;	 Catch:{ ClassCastException -> 0x0039, ArrayIndexOutOfBoundsException -> 0x0033 }
        r2 = r5.getP();	 Catch:{ ClassCastException -> 0x0039, ArrayIndexOutOfBoundsException -> 0x0033 }
        r5 = r5.getG();	 Catch:{ ClassCastException -> 0x0039, ArrayIndexOutOfBoundsException -> 0x0033 }
        r1.<init>(r2, r5);	 Catch:{ ClassCastException -> 0x0039, ArrayIndexOutOfBoundsException -> 0x0033 }
        goto L_0x0021;
    L_0x0032:
        return;
    L_0x0033:
        r5 = new java.io.IOException;
        r5.<init>(r0);
        throw r5;
    L_0x0039:
        r5 = new java.io.IOException;
        r5.<init>(r0);
        goto L_0x0040;
    L_0x003f:
        throw r5;
    L_0x0040:
        goto L_0x003f;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.dh.AlgorithmParametersSpi.engineInit(byte[]):void");
    }

    protected void engineInit(byte[] bArr, String str) throws IOException {
        if (isASN1FormatString(str)) {
            engineInit(bArr);
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Unknown parameter format ");
        stringBuilder.append(str);
        throw new IOException(stringBuilder.toString());
    }

    protected String engineToString() {
        return "Diffie-Hellman Parameters";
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
        if (cls != DHParameterSpec.class) {
            if (cls != AlgorithmParameterSpec.class) {
                throw new InvalidParameterSpecException("unknown parameter spec passed to DH parameters object.");
            }
        }
        return this.currentSpec;
    }
}

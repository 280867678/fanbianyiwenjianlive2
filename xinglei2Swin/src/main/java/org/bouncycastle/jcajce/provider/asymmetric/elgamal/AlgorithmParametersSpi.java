package org.bouncycastle.jcajce.provider.asymmetric.elgamal;

import java.io.IOException;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import javax.crypto.spec.DHParameterSpec;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseAlgorithmParameters;
import org.bouncycastle.jce.spec.ElGamalParameterSpec;

public class AlgorithmParametersSpi extends BaseAlgorithmParameters {
    ElGamalParameterSpec currentSpec;

    protected byte[] engineGetEncoded() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r3 = this;
        r0 = new org.bouncycastle.asn1.oiw.ElGamalParameter;
        r1 = r3.currentSpec;
        r1 = r1.getP();
        r2 = r3.currentSpec;
        r2 = r2.getG();
        r0.<init>(r1, r2);
        r1 = "DER";	 Catch:{ IOException -> 0x0018 }
        r0 = r0.getEncoded(r1);	 Catch:{ IOException -> 0x0018 }
        return r0;
    L_0x0018:
        r0 = new java.lang.RuntimeException;
        r1 = "Error encoding ElGamalParameters";
        r0.<init>(r1);
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.elgamal.AlgorithmParametersSpi.engineGetEncoded():byte[]");
    }

    protected byte[] engineGetEncoded(String str) {
        if (!isASN1FormatString(str)) {
            if (!str.equalsIgnoreCase("X.509")) {
                return null;
            }
        }
        return engineGetEncoded();
    }

    protected void engineInit(AlgorithmParameterSpec algorithmParameterSpec) throws InvalidParameterSpecException {
        boolean z = algorithmParameterSpec instanceof ElGamalParameterSpec;
        if (!z) {
            if (!(algorithmParameterSpec instanceof DHParameterSpec)) {
                throw new InvalidParameterSpecException("DHParameterSpec required to initialise a ElGamal algorithm parameters object");
            }
        }
        if (z) {
            this.currentSpec = (ElGamalParameterSpec) algorithmParameterSpec;
            return;
        }
        DHParameterSpec dHParameterSpec = (DHParameterSpec) algorithmParameterSpec;
        this.currentSpec = new ElGamalParameterSpec(dHParameterSpec.getP(), dHParameterSpec.getG());
    }

    protected void engineInit(byte[] r4) throws java.io.IOException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r3 = this;
        r0 = "Not a valid ElGamal Parameter encoding.";
        r4 = org.bouncycastle.asn1.ASN1Primitive.fromByteArray(r4);	 Catch:{ ClassCastException -> 0x0020, ArrayIndexOutOfBoundsException -> 0x001a }
        r4 = org.bouncycastle.asn1.oiw.ElGamalParameter.getInstance(r4);	 Catch:{ ClassCastException -> 0x0020, ArrayIndexOutOfBoundsException -> 0x001a }
        r1 = new org.bouncycastle.jce.spec.ElGamalParameterSpec;	 Catch:{ ClassCastException -> 0x0020, ArrayIndexOutOfBoundsException -> 0x001a }
        r2 = r4.getP();	 Catch:{ ClassCastException -> 0x0020, ArrayIndexOutOfBoundsException -> 0x001a }
        r4 = r4.getG();	 Catch:{ ClassCastException -> 0x0020, ArrayIndexOutOfBoundsException -> 0x001a }
        r1.<init>(r2, r4);	 Catch:{ ClassCastException -> 0x0020, ArrayIndexOutOfBoundsException -> 0x001a }
        r3.currentSpec = r1;	 Catch:{ ClassCastException -> 0x0020, ArrayIndexOutOfBoundsException -> 0x001a }
        return;
    L_0x001a:
        r4 = new java.io.IOException;
        r4.<init>(r0);
        throw r4;
    L_0x0020:
        r4 = new java.io.IOException;
        r4.<init>(r0);
        throw r4;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.elgamal.AlgorithmParametersSpi.engineInit(byte[]):void");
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
        return "ElGamal Parameters";
    }

    protected AlgorithmParameterSpec localEngineGetParameterSpec(Class cls) throws InvalidParameterSpecException {
        if (cls != ElGamalParameterSpec.class) {
            if (cls != AlgorithmParameterSpec.class) {
                if (cls == DHParameterSpec.class) {
                    return new DHParameterSpec(this.currentSpec.getP(), this.currentSpec.getG());
                }
                throw new InvalidParameterSpecException("unknown parameter spec passed to ElGamal parameters object.");
            }
        }
        return this.currentSpec;
    }
}

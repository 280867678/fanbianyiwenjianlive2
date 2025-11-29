package org.bouncycastle.jcajce.provider.asymmetric.rsa;

import java.io.IOException;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.PSSParameterSpec;
import javax.crypto.spec.OAEPParameterSpec;
import org.bouncycastle.asn1.ASN1Encoding;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.DERNull;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.asn1.pkcs.RSASSAPSSparams;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.jcajce.provider.util.DigestFactory;

public abstract class AlgorithmParametersSpi extends java.security.AlgorithmParametersSpi {

    public static class OAEP extends AlgorithmParametersSpi {
        OAEPParameterSpec currentSpec;

        protected byte[] engineGetEncoded() {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r6 = this;
            r0 = new org.bouncycastle.asn1.x509.AlgorithmIdentifier;
            r1 = r6.currentSpec;
            r1 = r1.getDigestAlgorithm();
            r1 = org.bouncycastle.jcajce.provider.util.DigestFactory.getOID(r1);
            r2 = org.bouncycastle.asn1.DERNull.INSTANCE;
            r0.<init>(r1, r2);
            r1 = r6.currentSpec;
            r1 = r1.getMGFParameters();
            r1 = (java.security.spec.MGF1ParameterSpec) r1;
            r2 = new org.bouncycastle.asn1.x509.AlgorithmIdentifier;
            r3 = org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers.id_mgf1;
            r4 = new org.bouncycastle.asn1.x509.AlgorithmIdentifier;
            r1 = r1.getDigestAlgorithm();
            r1 = org.bouncycastle.jcajce.provider.util.DigestFactory.getOID(r1);
            r5 = org.bouncycastle.asn1.DERNull.INSTANCE;
            r4.<init>(r1, r5);
            r2.<init>(r3, r4);
            r1 = r6.currentSpec;
            r1 = r1.getPSource();
            r1 = (javax.crypto.spec.PSource.PSpecified) r1;
            r3 = new org.bouncycastle.asn1.x509.AlgorithmIdentifier;
            r4 = org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers.id_pSpecified;
            r5 = new org.bouncycastle.asn1.DEROctetString;
            r1 = r1.getValue();
            r5.<init>(r1);
            r3.<init>(r4, r5);
            r1 = new org.bouncycastle.asn1.pkcs.RSAESOAEPparams;
            r1.<init>(r0, r2, r3);
            r0 = "DER";	 Catch:{ IOException -> 0x0053 }
            r0 = r1.getEncoded(r0);	 Catch:{ IOException -> 0x0053 }
            return r0;
        L_0x0053:
            r0 = new java.lang.RuntimeException;
            r1 = "Error encoding OAEPParameters";
            r0.<init>(r1);
            throw r0;
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.rsa.AlgorithmParametersSpi.OAEP.engineGetEncoded():byte[]");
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
            if (algorithmParameterSpec instanceof OAEPParameterSpec) {
                this.currentSpec = (OAEPParameterSpec) algorithmParameterSpec;
                return;
            }
            throw new InvalidParameterSpecException("OAEPParameterSpec required to initialise an OAEP algorithm parameters object");
        }

        protected void engineInit(byte[] r7) throws java.io.IOException {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r6 = this;
            r0 = "Not a valid OAEP Parameter encoding.";
            r7 = org.bouncycastle.asn1.pkcs.RSAESOAEPparams.getInstance(r7);	 Catch:{ ClassCastException -> 0x0083, ArrayIndexOutOfBoundsException -> 0x007d }
            r1 = r7.getMaskGenAlgorithm();	 Catch:{ ClassCastException -> 0x0083, ArrayIndexOutOfBoundsException -> 0x007d }
            r1 = r1.getAlgorithm();	 Catch:{ ClassCastException -> 0x0083, ArrayIndexOutOfBoundsException -> 0x007d }
            r2 = org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers.id_mgf1;	 Catch:{ ClassCastException -> 0x0083, ArrayIndexOutOfBoundsException -> 0x007d }
            r1 = r1.equals(r2);	 Catch:{ ClassCastException -> 0x0083, ArrayIndexOutOfBoundsException -> 0x007d }
            if (r1 == 0) goto L_0x005e;	 Catch:{ ClassCastException -> 0x0083, ArrayIndexOutOfBoundsException -> 0x007d }
        L_0x0016:
            r1 = new javax.crypto.spec.OAEPParameterSpec;	 Catch:{ ClassCastException -> 0x0083, ArrayIndexOutOfBoundsException -> 0x007d }
            r2 = r7.getHashAlgorithm();	 Catch:{ ClassCastException -> 0x0083, ArrayIndexOutOfBoundsException -> 0x007d }
            r2 = r2.getAlgorithm();	 Catch:{ ClassCastException -> 0x0083, ArrayIndexOutOfBoundsException -> 0x007d }
            r2 = org.bouncycastle.jcajce.util.MessageDigestUtils.getDigestName(r2);	 Catch:{ ClassCastException -> 0x0083, ArrayIndexOutOfBoundsException -> 0x007d }
            r3 = javax.crypto.spec.OAEPParameterSpec.DEFAULT;	 Catch:{ ClassCastException -> 0x0083, ArrayIndexOutOfBoundsException -> 0x007d }
            r3 = r3.getMGFAlgorithm();	 Catch:{ ClassCastException -> 0x0083, ArrayIndexOutOfBoundsException -> 0x007d }
            r4 = new java.security.spec.MGF1ParameterSpec;	 Catch:{ ClassCastException -> 0x0083, ArrayIndexOutOfBoundsException -> 0x007d }
            r5 = r7.getMaskGenAlgorithm();	 Catch:{ ClassCastException -> 0x0083, ArrayIndexOutOfBoundsException -> 0x007d }
            r5 = r5.getParameters();	 Catch:{ ClassCastException -> 0x0083, ArrayIndexOutOfBoundsException -> 0x007d }
            r5 = org.bouncycastle.asn1.x509.AlgorithmIdentifier.getInstance(r5);	 Catch:{ ClassCastException -> 0x0083, ArrayIndexOutOfBoundsException -> 0x007d }
            r5 = r5.getAlgorithm();	 Catch:{ ClassCastException -> 0x0083, ArrayIndexOutOfBoundsException -> 0x007d }
            r5 = org.bouncycastle.jcajce.util.MessageDigestUtils.getDigestName(r5);	 Catch:{ ClassCastException -> 0x0083, ArrayIndexOutOfBoundsException -> 0x007d }
            r4.<init>(r5);	 Catch:{ ClassCastException -> 0x0083, ArrayIndexOutOfBoundsException -> 0x007d }
            r5 = new javax.crypto.spec.PSource$PSpecified;	 Catch:{ ClassCastException -> 0x0083, ArrayIndexOutOfBoundsException -> 0x007d }
            r7 = r7.getPSourceAlgorithm();	 Catch:{ ClassCastException -> 0x0083, ArrayIndexOutOfBoundsException -> 0x007d }
            r7 = r7.getParameters();	 Catch:{ ClassCastException -> 0x0083, ArrayIndexOutOfBoundsException -> 0x007d }
            r7 = org.bouncycastle.asn1.ASN1OctetString.getInstance(r7);	 Catch:{ ClassCastException -> 0x0083, ArrayIndexOutOfBoundsException -> 0x007d }
            r7 = r7.getOctets();	 Catch:{ ClassCastException -> 0x0083, ArrayIndexOutOfBoundsException -> 0x007d }
            r5.<init>(r7);	 Catch:{ ClassCastException -> 0x0083, ArrayIndexOutOfBoundsException -> 0x007d }
            r1.<init>(r2, r3, r4, r5);	 Catch:{ ClassCastException -> 0x0083, ArrayIndexOutOfBoundsException -> 0x007d }
            r6.currentSpec = r1;	 Catch:{ ClassCastException -> 0x0083, ArrayIndexOutOfBoundsException -> 0x007d }
            return;	 Catch:{ ClassCastException -> 0x0083, ArrayIndexOutOfBoundsException -> 0x007d }
        L_0x005e:
            r1 = new java.io.IOException;	 Catch:{ ClassCastException -> 0x0083, ArrayIndexOutOfBoundsException -> 0x007d }
            r2 = new java.lang.StringBuilder;	 Catch:{ ClassCastException -> 0x0083, ArrayIndexOutOfBoundsException -> 0x007d }
            r2.<init>();	 Catch:{ ClassCastException -> 0x0083, ArrayIndexOutOfBoundsException -> 0x007d }
            r3 = "unknown mask generation function: ";	 Catch:{ ClassCastException -> 0x0083, ArrayIndexOutOfBoundsException -> 0x007d }
            r2.append(r3);	 Catch:{ ClassCastException -> 0x0083, ArrayIndexOutOfBoundsException -> 0x007d }
            r7 = r7.getMaskGenAlgorithm();	 Catch:{ ClassCastException -> 0x0083, ArrayIndexOutOfBoundsException -> 0x007d }
            r7 = r7.getAlgorithm();	 Catch:{ ClassCastException -> 0x0083, ArrayIndexOutOfBoundsException -> 0x007d }
            r2.append(r7);	 Catch:{ ClassCastException -> 0x0083, ArrayIndexOutOfBoundsException -> 0x007d }
            r7 = r2.toString();	 Catch:{ ClassCastException -> 0x0083, ArrayIndexOutOfBoundsException -> 0x007d }
            r1.<init>(r7);	 Catch:{ ClassCastException -> 0x0083, ArrayIndexOutOfBoundsException -> 0x007d }
            throw r1;	 Catch:{ ClassCastException -> 0x0083, ArrayIndexOutOfBoundsException -> 0x007d }
        L_0x007d:
            r7 = new java.io.IOException;
            r7.<init>(r0);
            throw r7;
        L_0x0083:
            r7 = new java.io.IOException;
            r7.<init>(r0);
            throw r7;
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.rsa.AlgorithmParametersSpi.OAEP.engineInit(byte[]):void");
        }

        protected void engineInit(byte[] bArr, String str) throws IOException {
            if (!str.equalsIgnoreCase("X.509")) {
                if (!str.equalsIgnoreCase("ASN.1")) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Unknown parameter format ");
                    stringBuilder.append(str);
                    throw new IOException(stringBuilder.toString());
                }
            }
            engineInit(bArr);
        }

        protected String engineToString() {
            return "OAEP Parameters";
        }

        protected AlgorithmParameterSpec localEngineGetParameterSpec(Class cls) throws InvalidParameterSpecException {
            if (cls != OAEPParameterSpec.class) {
                if (cls != AlgorithmParameterSpec.class) {
                    throw new InvalidParameterSpecException("unknown parameter spec passed to OAEP parameters object.");
                }
            }
            return this.currentSpec;
        }
    }

    public static class PSS extends AlgorithmParametersSpi {
        PSSParameterSpec currentSpec;

        protected byte[] engineGetEncoded() throws IOException {
            PSSParameterSpec pSSParameterSpec = this.currentSpec;
            return new RSASSAPSSparams(new AlgorithmIdentifier(DigestFactory.getOID(pSSParameterSpec.getDigestAlgorithm()), DERNull.INSTANCE), new AlgorithmIdentifier(PKCSObjectIdentifiers.id_mgf1, new AlgorithmIdentifier(DigestFactory.getOID(((MGF1ParameterSpec) pSSParameterSpec.getMGFParameters()).getDigestAlgorithm()), DERNull.INSTANCE)), new ASN1Integer((long) pSSParameterSpec.getSaltLength()), new ASN1Integer((long) pSSParameterSpec.getTrailerField())).getEncoded(ASN1Encoding.DER);
        }

        protected byte[] engineGetEncoded(String str) throws IOException {
            if (!str.equalsIgnoreCase("X.509")) {
                if (!str.equalsIgnoreCase("ASN.1")) {
                    return null;
                }
            }
            return engineGetEncoded();
        }

        protected void engineInit(AlgorithmParameterSpec algorithmParameterSpec) throws InvalidParameterSpecException {
            if (algorithmParameterSpec instanceof PSSParameterSpec) {
                this.currentSpec = (PSSParameterSpec) algorithmParameterSpec;
                return;
            }
            throw new InvalidParameterSpecException("PSSParameterSpec required to initialise an PSS algorithm parameters object");
        }

        protected void engineInit(byte[] r9) throws java.io.IOException {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r8 = this;
            r0 = "Not a valid PSS Parameter encoding.";
            r9 = org.bouncycastle.asn1.pkcs.RSASSAPSSparams.getInstance(r9);	 Catch:{ ClassCastException -> 0x007f, ArrayIndexOutOfBoundsException -> 0x0079 }
            r1 = r9.getMaskGenAlgorithm();	 Catch:{ ClassCastException -> 0x007f, ArrayIndexOutOfBoundsException -> 0x0079 }
            r1 = r1.getAlgorithm();	 Catch:{ ClassCastException -> 0x007f, ArrayIndexOutOfBoundsException -> 0x0079 }
            r2 = org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers.id_mgf1;	 Catch:{ ClassCastException -> 0x007f, ArrayIndexOutOfBoundsException -> 0x0079 }
            r1 = r1.equals(r2);	 Catch:{ ClassCastException -> 0x007f, ArrayIndexOutOfBoundsException -> 0x0079 }
            if (r1 == 0) goto L_0x005a;	 Catch:{ ClassCastException -> 0x007f, ArrayIndexOutOfBoundsException -> 0x0079 }
        L_0x0016:
            r1 = new java.security.spec.PSSParameterSpec;	 Catch:{ ClassCastException -> 0x007f, ArrayIndexOutOfBoundsException -> 0x0079 }
            r2 = r9.getHashAlgorithm();	 Catch:{ ClassCastException -> 0x007f, ArrayIndexOutOfBoundsException -> 0x0079 }
            r2 = r2.getAlgorithm();	 Catch:{ ClassCastException -> 0x007f, ArrayIndexOutOfBoundsException -> 0x0079 }
            r3 = org.bouncycastle.jcajce.util.MessageDigestUtils.getDigestName(r2);	 Catch:{ ClassCastException -> 0x007f, ArrayIndexOutOfBoundsException -> 0x0079 }
            r2 = java.security.spec.PSSParameterSpec.DEFAULT;	 Catch:{ ClassCastException -> 0x007f, ArrayIndexOutOfBoundsException -> 0x0079 }
            r4 = r2.getMGFAlgorithm();	 Catch:{ ClassCastException -> 0x007f, ArrayIndexOutOfBoundsException -> 0x0079 }
            r5 = new java.security.spec.MGF1ParameterSpec;	 Catch:{ ClassCastException -> 0x007f, ArrayIndexOutOfBoundsException -> 0x0079 }
            r2 = r9.getMaskGenAlgorithm();	 Catch:{ ClassCastException -> 0x007f, ArrayIndexOutOfBoundsException -> 0x0079 }
            r2 = r2.getParameters();	 Catch:{ ClassCastException -> 0x007f, ArrayIndexOutOfBoundsException -> 0x0079 }
            r2 = org.bouncycastle.asn1.x509.AlgorithmIdentifier.getInstance(r2);	 Catch:{ ClassCastException -> 0x007f, ArrayIndexOutOfBoundsException -> 0x0079 }
            r2 = r2.getAlgorithm();	 Catch:{ ClassCastException -> 0x007f, ArrayIndexOutOfBoundsException -> 0x0079 }
            r2 = org.bouncycastle.jcajce.util.MessageDigestUtils.getDigestName(r2);	 Catch:{ ClassCastException -> 0x007f, ArrayIndexOutOfBoundsException -> 0x0079 }
            r5.<init>(r2);	 Catch:{ ClassCastException -> 0x007f, ArrayIndexOutOfBoundsException -> 0x0079 }
            r2 = r9.getSaltLength();	 Catch:{ ClassCastException -> 0x007f, ArrayIndexOutOfBoundsException -> 0x0079 }
            r6 = r2.intValue();	 Catch:{ ClassCastException -> 0x007f, ArrayIndexOutOfBoundsException -> 0x0079 }
            r9 = r9.getTrailerField();	 Catch:{ ClassCastException -> 0x007f, ArrayIndexOutOfBoundsException -> 0x0079 }
            r7 = r9.intValue();	 Catch:{ ClassCastException -> 0x007f, ArrayIndexOutOfBoundsException -> 0x0079 }
            r2 = r1;	 Catch:{ ClassCastException -> 0x007f, ArrayIndexOutOfBoundsException -> 0x0079 }
            r2.<init>(r3, r4, r5, r6, r7);	 Catch:{ ClassCastException -> 0x007f, ArrayIndexOutOfBoundsException -> 0x0079 }
            r8.currentSpec = r1;	 Catch:{ ClassCastException -> 0x007f, ArrayIndexOutOfBoundsException -> 0x0079 }
            return;	 Catch:{ ClassCastException -> 0x007f, ArrayIndexOutOfBoundsException -> 0x0079 }
        L_0x005a:
            r1 = new java.io.IOException;	 Catch:{ ClassCastException -> 0x007f, ArrayIndexOutOfBoundsException -> 0x0079 }
            r2 = new java.lang.StringBuilder;	 Catch:{ ClassCastException -> 0x007f, ArrayIndexOutOfBoundsException -> 0x0079 }
            r2.<init>();	 Catch:{ ClassCastException -> 0x007f, ArrayIndexOutOfBoundsException -> 0x0079 }
            r3 = "unknown mask generation function: ";	 Catch:{ ClassCastException -> 0x007f, ArrayIndexOutOfBoundsException -> 0x0079 }
            r2.append(r3);	 Catch:{ ClassCastException -> 0x007f, ArrayIndexOutOfBoundsException -> 0x0079 }
            r9 = r9.getMaskGenAlgorithm();	 Catch:{ ClassCastException -> 0x007f, ArrayIndexOutOfBoundsException -> 0x0079 }
            r9 = r9.getAlgorithm();	 Catch:{ ClassCastException -> 0x007f, ArrayIndexOutOfBoundsException -> 0x0079 }
            r2.append(r9);	 Catch:{ ClassCastException -> 0x007f, ArrayIndexOutOfBoundsException -> 0x0079 }
            r9 = r2.toString();	 Catch:{ ClassCastException -> 0x007f, ArrayIndexOutOfBoundsException -> 0x0079 }
            r1.<init>(r9);	 Catch:{ ClassCastException -> 0x007f, ArrayIndexOutOfBoundsException -> 0x0079 }
            throw r1;	 Catch:{ ClassCastException -> 0x007f, ArrayIndexOutOfBoundsException -> 0x0079 }
        L_0x0079:
            r9 = new java.io.IOException;
            r9.<init>(r0);
            throw r9;
        L_0x007f:
            r9 = new java.io.IOException;
            r9.<init>(r0);
            throw r9;
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.rsa.AlgorithmParametersSpi.PSS.engineInit(byte[]):void");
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
            return "PSS Parameters";
        }

        protected AlgorithmParameterSpec localEngineGetParameterSpec(Class cls) throws InvalidParameterSpecException {
            if (cls != PSSParameterSpec.class) {
                if (cls != AlgorithmParameterSpec.class) {
                    throw new InvalidParameterSpecException("unknown parameter spec passed to PSS parameters object.");
                }
            }
            return this.currentSpec;
        }
    }

    protected AlgorithmParameterSpec engineGetParameterSpec(Class cls) throws InvalidParameterSpecException {
        if (cls != null) {
            return localEngineGetParameterSpec(cls);
        }
        throw new NullPointerException("argument to getParameterSpec must not be null");
    }

    protected boolean isASN1FormatString(String str) {
        if (str != null) {
            if (!str.equals("ASN.1")) {
                return false;
            }
        }
        return true;
    }

    protected abstract AlgorithmParameterSpec localEngineGetParameterSpec(Class cls) throws InvalidParameterSpecException;
}

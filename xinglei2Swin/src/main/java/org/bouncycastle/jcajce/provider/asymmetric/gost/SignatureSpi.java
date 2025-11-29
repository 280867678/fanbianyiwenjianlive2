package org.bouncycastle.jcajce.provider.asymmetric.gost;

import java.math.BigInteger;
import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.SecureRandom;
import java.security.SignatureException;
import java.security.spec.AlgorithmParameterSpec;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.asn1.x509.X509ObjectIdentifiers;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DSAExt;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.digests.GOST3411Digest;
import org.bouncycastle.crypto.params.ParametersWithRandom;
import org.bouncycastle.crypto.signers.GOST3410Signer;
import org.bouncycastle.jcajce.provider.asymmetric.util.ECUtil;
import org.bouncycastle.jcajce.provider.asymmetric.util.GOST3410Util;
import org.bouncycastle.jce.interfaces.ECKey;

public class SignatureSpi extends java.security.SignatureSpi implements PKCSObjectIdentifiers, X509ObjectIdentifiers {
    private Digest digest = new GOST3411Digest();
    private SecureRandom random;
    private DSAExt signer = new GOST3410Signer();

    protected Object engineGetParameter(String str) {
        throw new UnsupportedOperationException("engineSetParameter unsupported");
    }

    protected void engineInitSign(PrivateKey privateKey) throws InvalidKeyException {
        CipherParameters generatePrivateKeyParameter = privateKey instanceof ECKey ? ECUtil.generatePrivateKeyParameter(privateKey) : GOST3410Util.generatePrivateKeyParameter(privateKey);
        this.digest.reset();
        SecureRandom secureRandom = this.random;
        if (secureRandom != null) {
            this.signer.init(true, new ParametersWithRandom(generatePrivateKeyParameter, secureRandom));
        } else {
            this.signer.init(true, generatePrivateKeyParameter);
        }
    }

    protected void engineInitSign(PrivateKey privateKey, SecureRandom secureRandom) throws InvalidKeyException {
        this.random = secureRandom;
        engineInitSign(privateKey);
    }

    protected void engineInitVerify(java.security.PublicKey r3) throws java.security.InvalidKeyException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r2 = this;
        r0 = "can't recognise key type in DSA based signer";
        r1 = r3 instanceof org.bouncycastle.jce.interfaces.ECPublicKey;
        if (r1 == 0) goto L_0x000b;
    L_0x0006:
        r3 = org.bouncycastle.jcajce.provider.asymmetric.util.ECUtil.generatePublicKeyParameter(r3);
        goto L_0x0028;
    L_0x000b:
        r1 = r3 instanceof org.bouncycastle.jce.interfaces.GOST3410Key;
        if (r1 == 0) goto L_0x0014;
    L_0x000f:
        r3 = org.bouncycastle.jcajce.provider.asymmetric.util.GOST3410Util.generatePublicKeyParameter(r3);
        goto L_0x0028;
    L_0x0014:
        r3 = r3.getEncoded();	 Catch:{ Exception -> 0x003a }
        r3 = org.bouncycastle.asn1.x509.SubjectPublicKeyInfo.getInstance(r3);	 Catch:{ Exception -> 0x003a }
        r3 = org.bouncycastle.jce.provider.BouncyCastleProvider.getPublicKey(r3);	 Catch:{ Exception -> 0x003a }
        r1 = r3 instanceof org.bouncycastle.jce.interfaces.ECPublicKey;	 Catch:{ Exception -> 0x003a }
        if (r1 == 0) goto L_0x0034;	 Catch:{ Exception -> 0x003a }
    L_0x0024:
        r3 = org.bouncycastle.jcajce.provider.asymmetric.util.ECUtil.generatePublicKeyParameter(r3);	 Catch:{ Exception -> 0x003a }
    L_0x0028:
        r0 = r2.digest;
        r0.reset();
        r0 = r2.signer;
        r1 = 0;
        r0.init(r1, r3);
        return;
    L_0x0034:
        r3 = new java.security.InvalidKeyException;	 Catch:{ Exception -> 0x003a }
        r3.<init>(r0);	 Catch:{ Exception -> 0x003a }
        throw r3;	 Catch:{ Exception -> 0x003a }
    L_0x003a:
        r3 = new java.security.InvalidKeyException;
        r3.<init>(r0);
        throw r3;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.gost.SignatureSpi.engineInitVerify(java.security.PublicKey):void");
    }

    protected void engineSetParameter(String str, Object obj) {
        throw new UnsupportedOperationException("engineSetParameter unsupported");
    }

    protected void engineSetParameter(AlgorithmParameterSpec algorithmParameterSpec) {
        throw new UnsupportedOperationException("engineSetParameter unsupported");
    }

    protected byte[] engineSign() throws SignatureException {
        byte[] bArr = new byte[this.digest.getDigestSize()];
        this.digest.doFinal(bArr, 0);
        try {
            Object obj = new byte[64];
            BigInteger[] generateSignature = this.signer.generateSignature(bArr);
            Object toByteArray = generateSignature[0].toByteArray();
            Object toByteArray2 = generateSignature[1].toByteArray();
            if (toByteArray2[0] != (byte) 0) {
                System.arraycopy(toByteArray2, 0, obj, 32 - toByteArray2.length, toByteArray2.length);
            } else {
                System.arraycopy(toByteArray2, 1, obj, 32 - (toByteArray2.length - 1), toByteArray2.length - 1);
            }
            if (toByteArray[0] != (byte) 0) {
                System.arraycopy(toByteArray, 0, obj, 64 - toByteArray.length, toByteArray.length);
            } else {
                System.arraycopy(toByteArray, 1, obj, 64 - (toByteArray.length - 1), toByteArray.length - 1);
            }
            return obj;
        } catch (Exception e) {
            throw new SignatureException(e.toString());
        }
    }

    protected void engineUpdate(byte b) throws SignatureException {
        this.digest.update(b);
    }

    protected void engineUpdate(byte[] bArr, int i, int i2) throws SignatureException {
        this.digest.update(bArr, i, i2);
    }

    protected boolean engineVerify(byte[] r7) throws java.security.SignatureException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r6 = this;
        r0 = r6.digest;
        r0 = r0.getDigestSize();
        r0 = new byte[r0];
        r1 = r6.digest;
        r2 = 0;
        r1.doFinal(r0, r2);
        r1 = 32;
        r3 = new byte[r1];	 Catch:{ Exception -> 0x0037 }
        r4 = new byte[r1];	 Catch:{ Exception -> 0x0037 }
        java.lang.System.arraycopy(r7, r2, r4, r2, r1);	 Catch:{ Exception -> 0x0037 }
        java.lang.System.arraycopy(r7, r1, r3, r2, r1);	 Catch:{ Exception -> 0x0037 }
        r7 = 2;	 Catch:{ Exception -> 0x0037 }
        r7 = new java.math.BigInteger[r7];	 Catch:{ Exception -> 0x0037 }
        r1 = new java.math.BigInteger;	 Catch:{ Exception -> 0x0037 }
        r5 = 1;	 Catch:{ Exception -> 0x0037 }
        r1.<init>(r5, r3);	 Catch:{ Exception -> 0x0037 }
        r7[r2] = r1;	 Catch:{ Exception -> 0x0037 }
        r1 = new java.math.BigInteger;	 Catch:{ Exception -> 0x0037 }
        r1.<init>(r5, r4);	 Catch:{ Exception -> 0x0037 }
        r7[r5] = r1;	 Catch:{ Exception -> 0x0037 }
        r1 = r6.signer;
        r2 = r7[r2];
        r7 = r7[r5];
        r7 = r1.verifySignature(r0, r2, r7);
        return r7;
    L_0x0037:
        r7 = new java.security.SignatureException;
        r0 = "error decoding signature bytes.";
        r7.<init>(r0);
        throw r7;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.gost.SignatureSpi.engineVerify(byte[]):boolean");
    }
}

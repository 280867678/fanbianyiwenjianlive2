package org.bouncycastle.jcajce.provider.asymmetric.ecgost12;

import java.math.BigInteger;
import java.security.AlgorithmParameters;
import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.SignatureException;
import java.security.SignatureSpi;
import java.security.spec.AlgorithmParameterSpec;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.asn1.x509.X509ObjectIdentifiers;
import org.bouncycastle.crypto.DSAExt;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.digests.GOST3411_2012_256Digest;
import org.bouncycastle.crypto.params.AsymmetricKeyParameter;
import org.bouncycastle.crypto.params.ECKeyParameters;
import org.bouncycastle.crypto.params.ParametersWithRandom;
import org.bouncycastle.crypto.signers.ECGOST3410_2012Signer;
import org.bouncycastle.jcajce.provider.asymmetric.util.ECUtil;
import org.bouncycastle.jce.interfaces.ECKey;

public class ECGOST2012SignatureSpi256 extends SignatureSpi implements PKCSObjectIdentifiers, X509ObjectIdentifiers {
    private Digest digest = new GOST3411_2012_256Digest();
    private int halfSize = (this.size / 2);
    private DSAExt signer = new ECGOST3410_2012Signer();
    private int size = 64;

    static AsymmetricKeyParameter generatePublicKeyParameter(PublicKey publicKey) throws InvalidKeyException {
        return publicKey instanceof BCECGOST3410_2012PublicKey ? ((BCECGOST3410_2012PublicKey) publicKey).engineGetKeyParameters() : ECUtil.generatePublicKeyParameter(publicKey);
    }

    protected Object engineGetParameter(String str) {
        throw new UnsupportedOperationException("engineSetParameter unsupported");
    }

    protected AlgorithmParameters engineGetParameters() {
        return null;
    }

    protected void engineInitSign(PrivateKey privateKey) throws InvalidKeyException {
        if (privateKey instanceof ECKey) {
            ECKeyParameters eCKeyParameters = (ECKeyParameters) ECUtil.generatePrivateKeyParameter(privateKey);
            if (eCKeyParameters.getParameters().getN().bitLength() <= 256) {
                this.digest.reset();
                SecureRandom secureRandom = this.appRandom;
                if (secureRandom != null) {
                    this.signer.init(true, new ParametersWithRandom(eCKeyParameters, secureRandom));
                    return;
                } else {
                    this.signer.init(true, eCKeyParameters);
                    return;
                }
            }
            throw new InvalidKeyException("key out of range for ECGOST-2012-256");
        }
        throw new InvalidKeyException("cannot recognise key type in ECGOST-2012-256 signer");
    }

    protected void engineInitVerify(java.security.PublicKey r3) throws java.security.InvalidKeyException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r2 = this;
        r0 = r3 instanceof org.bouncycastle.jce.interfaces.ECPublicKey;
        if (r0 == 0) goto L_0x000b;
    L_0x0004:
        r3 = generatePublicKeyParameter(r3);
        r3 = (org.bouncycastle.crypto.params.ECKeyParameters) r3;
        goto L_0x001d;
    L_0x000b:
        r3 = r3.getEncoded();	 Catch:{ Exception -> 0x0041 }
        r3 = org.bouncycastle.asn1.x509.SubjectPublicKeyInfo.getInstance(r3);	 Catch:{ Exception -> 0x0041 }
        r3 = org.bouncycastle.jce.provider.BouncyCastleProvider.getPublicKey(r3);	 Catch:{ Exception -> 0x0041 }
        r3 = org.bouncycastle.jcajce.provider.asymmetric.util.ECUtil.generatePublicKeyParameter(r3);	 Catch:{ Exception -> 0x0041 }
        r3 = (org.bouncycastle.crypto.params.ECKeyParameters) r3;	 Catch:{ Exception -> 0x0041 }
    L_0x001d:
        r0 = r3.getParameters();
        r0 = r0.getN();
        r0 = r0.bitLength();
        r1 = 256; // 0x100 float:3.59E-43 double:1.265E-321;
        if (r0 > r1) goto L_0x0039;
    L_0x002d:
        r0 = r2.digest;
        r0.reset();
        r0 = r2.signer;
        r1 = 0;
        r0.init(r1, r3);
        return;
    L_0x0039:
        r3 = new java.security.InvalidKeyException;
        r0 = "key out of range for ECGOST-2012-256";
        r3.<init>(r0);
        throw r3;
    L_0x0041:
        r3 = new java.security.InvalidKeyException;
        r0 = "cannot recognise key type in ECGOST-2012-256 signer";
        r3.<init>(r0);
        throw r3;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.ecgost12.ECGOST2012SignatureSpi256.engineInitVerify(java.security.PublicKey):void");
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
            Object obj = new byte[this.size];
            BigInteger[] generateSignature = this.signer.generateSignature(bArr);
            Object toByteArray = generateSignature[0].toByteArray();
            Object toByteArray2 = generateSignature[1].toByteArray();
            if (toByteArray2[0] != (byte) 0) {
                System.arraycopy(toByteArray2, 0, obj, this.halfSize - toByteArray2.length, toByteArray2.length);
            } else {
                System.arraycopy(toByteArray2, 1, obj, this.halfSize - (toByteArray2.length - 1), toByteArray2.length - 1);
            }
            if (toByteArray[0] != (byte) 0) {
                System.arraycopy(toByteArray, 0, obj, this.size - toByteArray.length, toByteArray.length);
            } else {
                System.arraycopy(toByteArray, 1, obj, this.size - (toByteArray.length - 1), toByteArray.length - 1);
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
        r1 = r6.halfSize;	 Catch:{ Exception -> 0x003f }
        r1 = new byte[r1];	 Catch:{ Exception -> 0x003f }
        r3 = r6.halfSize;	 Catch:{ Exception -> 0x003f }
        r3 = new byte[r3];	 Catch:{ Exception -> 0x003f }
        r4 = r6.halfSize;	 Catch:{ Exception -> 0x003f }
        java.lang.System.arraycopy(r7, r2, r3, r2, r4);	 Catch:{ Exception -> 0x003f }
        r4 = r6.halfSize;	 Catch:{ Exception -> 0x003f }
        r5 = r6.halfSize;	 Catch:{ Exception -> 0x003f }
        java.lang.System.arraycopy(r7, r4, r1, r2, r5);	 Catch:{ Exception -> 0x003f }
        r7 = 2;	 Catch:{ Exception -> 0x003f }
        r7 = new java.math.BigInteger[r7];	 Catch:{ Exception -> 0x003f }
        r4 = new java.math.BigInteger;	 Catch:{ Exception -> 0x003f }
        r5 = 1;	 Catch:{ Exception -> 0x003f }
        r4.<init>(r5, r1);	 Catch:{ Exception -> 0x003f }
        r7[r2] = r4;	 Catch:{ Exception -> 0x003f }
        r1 = new java.math.BigInteger;	 Catch:{ Exception -> 0x003f }
        r1.<init>(r5, r3);	 Catch:{ Exception -> 0x003f }
        r7[r5] = r1;	 Catch:{ Exception -> 0x003f }
        r1 = r6.signer;
        r2 = r7[r2];
        r7 = r7[r5];
        r7 = r1.verifySignature(r0, r2, r7);
        return r7;
    L_0x003f:
        r7 = new java.security.SignatureException;
        r0 = "error decoding signature bytes.";
        r7.<init>(r0);
        throw r7;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.ecgost12.ECGOST2012SignatureSpi256.engineVerify(byte[]):boolean");
    }
}

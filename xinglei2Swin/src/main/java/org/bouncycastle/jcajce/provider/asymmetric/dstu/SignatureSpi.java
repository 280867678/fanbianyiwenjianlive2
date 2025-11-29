package org.bouncycastle.jcajce.provider.asymmetric.dstu;

import java.math.BigInteger;
import java.security.AlgorithmParameters;
import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.SignatureException;
import java.security.spec.AlgorithmParameterSpec;
import org.bouncycastle.asn1.DEROctetString;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.asn1.ua.DSTU4145Params;
import org.bouncycastle.asn1.x509.X509ObjectIdentifiers;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DSAExt;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.digests.GOST3411Digest;
import org.bouncycastle.crypto.params.ParametersWithRandom;
import org.bouncycastle.crypto.signers.DSTU4145Signer;
import org.bouncycastle.jcajce.provider.asymmetric.util.ECUtil;
import org.bouncycastle.jce.interfaces.ECKey;

public class SignatureSpi extends java.security.SignatureSpi implements PKCSObjectIdentifiers, X509ObjectIdentifiers {
    private Digest digest;
    private DSAExt signer = new DSTU4145Signer();

    protected Object engineGetParameter(String str) {
        throw new UnsupportedOperationException("engineSetParameter unsupported");
    }

    protected AlgorithmParameters engineGetParameters() {
        return null;
    }

    protected void engineInitSign(PrivateKey privateKey) throws InvalidKeyException {
        CipherParameters generatePrivateKeyParameter;
        Digest gOST3411Digest;
        SecureRandom secureRandom;
        if (privateKey instanceof BCDSTU4145PrivateKey) {
            generatePrivateKeyParameter = ECUtil.generatePrivateKeyParameter(privateKey);
            gOST3411Digest = new GOST3411Digest(expandSbox(DSTU4145Params.getDefaultDKE()));
        } else if (privateKey instanceof ECKey) {
            generatePrivateKeyParameter = ECUtil.generatePrivateKeyParameter(privateKey);
            gOST3411Digest = new GOST3411Digest(expandSbox(DSTU4145Params.getDefaultDKE()));
        } else {
            generatePrivateKeyParameter = null;
            secureRandom = this.appRandom;
            if (secureRandom == null) {
                this.signer.init(true, new ParametersWithRandom(generatePrivateKeyParameter, secureRandom));
            } else {
                this.signer.init(true, generatePrivateKeyParameter);
            }
        }
        this.digest = gOST3411Digest;
        secureRandom = this.appRandom;
        if (secureRandom == null) {
            this.signer.init(true, generatePrivateKeyParameter);
        } else {
            this.signer.init(true, new ParametersWithRandom(generatePrivateKeyParameter, secureRandom));
        }
    }

    protected void engineInitVerify(PublicKey publicKey) throws InvalidKeyException {
        CipherParameters engineGetKeyParameters;
        if (publicKey instanceof BCDSTU4145PublicKey) {
            BCDSTU4145PublicKey bCDSTU4145PublicKey = (BCDSTU4145PublicKey) publicKey;
            engineGetKeyParameters = bCDSTU4145PublicKey.engineGetKeyParameters();
            this.digest = new GOST3411Digest(expandSbox(bCDSTU4145PublicKey.getSbox()));
        } else {
            engineGetKeyParameters = ECUtil.generatePublicKeyParameter(publicKey);
            this.digest = new GOST3411Digest(expandSbox(DSTU4145Params.getDefaultDKE()));
        }
        this.signer.init(false, engineGetKeyParameters);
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
            BigInteger[] generateSignature = this.signer.generateSignature(bArr);
            Object toByteArray = generateSignature[0].toByteArray();
            Object toByteArray2 = generateSignature[1].toByteArray();
            Object obj = new byte[((toByteArray.length > toByteArray2.length ? toByteArray.length : toByteArray2.length) * 2)];
            System.arraycopy(toByteArray2, 0, obj, (obj.length / 2) - toByteArray2.length, toByteArray2.length);
            System.arraycopy(toByteArray, 0, obj, obj.length - toByteArray.length, toByteArray.length);
            return new DEROctetString(obj).getEncoded();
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

    protected boolean engineVerify(byte[] r8) throws java.security.SignatureException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r7 = this;
        r0 = r7.digest;
        r0 = r0.getDigestSize();
        r0 = new byte[r0];
        r1 = r7.digest;
        r2 = 0;
        r1.doFinal(r0, r2);
        r8 = org.bouncycastle.asn1.ASN1Primitive.fromByteArray(r8);	 Catch:{ Exception -> 0x0049 }
        r8 = (org.bouncycastle.asn1.ASN1OctetString) r8;	 Catch:{ Exception -> 0x0049 }
        r8 = r8.getOctets();	 Catch:{ Exception -> 0x0049 }
        r1 = r8.length;	 Catch:{ Exception -> 0x0049 }
        r3 = 2;	 Catch:{ Exception -> 0x0049 }
        r1 = r1 / r3;	 Catch:{ Exception -> 0x0049 }
        r1 = new byte[r1];	 Catch:{ Exception -> 0x0049 }
        r4 = r8.length;	 Catch:{ Exception -> 0x0049 }
        r4 = r4 / r3;	 Catch:{ Exception -> 0x0049 }
        r4 = new byte[r4];	 Catch:{ Exception -> 0x0049 }
        r5 = r8.length;	 Catch:{ Exception -> 0x0049 }
        r5 = r5 / r3;	 Catch:{ Exception -> 0x0049 }
        java.lang.System.arraycopy(r8, r2, r4, r2, r5);	 Catch:{ Exception -> 0x0049 }
        r5 = r8.length;	 Catch:{ Exception -> 0x0049 }
        r5 = r5 / r3;	 Catch:{ Exception -> 0x0049 }
        r6 = r8.length;	 Catch:{ Exception -> 0x0049 }
        r6 = r6 / r3;	 Catch:{ Exception -> 0x0049 }
        java.lang.System.arraycopy(r8, r5, r1, r2, r6);	 Catch:{ Exception -> 0x0049 }
        r8 = new java.math.BigInteger[r3];	 Catch:{ Exception -> 0x0049 }
        r3 = new java.math.BigInteger;	 Catch:{ Exception -> 0x0049 }
        r5 = 1;	 Catch:{ Exception -> 0x0049 }
        r3.<init>(r5, r1);	 Catch:{ Exception -> 0x0049 }
        r8[r2] = r3;	 Catch:{ Exception -> 0x0049 }
        r1 = new java.math.BigInteger;	 Catch:{ Exception -> 0x0049 }
        r1.<init>(r5, r4);	 Catch:{ Exception -> 0x0049 }
        r8[r5] = r1;	 Catch:{ Exception -> 0x0049 }
        r1 = r7.signer;
        r2 = r8[r2];
        r8 = r8[r5];
        r8 = r1.verifySignature(r0, r2, r8);
        return r8;
    L_0x0049:
        r8 = new java.security.SignatureException;
        r0 = "error decoding signature bytes.";
        r8.<init>(r0);
        throw r8;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.dstu.SignatureSpi.engineVerify(byte[]):boolean");
    }

    byte[] expandSbox(byte[] bArr) {
        byte[] bArr2 = new byte[128];
        for (int i = 0; i < bArr.length; i++) {
            int i2 = i * 2;
            bArr2[i2] = (byte) ((bArr[i] >> 4) & 15);
            bArr2[i2 + 1] = (byte) (bArr[i] & 15);
        }
        return bArr2;
    }
}

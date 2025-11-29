package org.bouncycastle.jcajce.provider.asymmetric.util;

import java.io.ByteArrayOutputStream;
import java.security.AlgorithmParameters;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import javax.crypto.BadPaddingException;
import javax.crypto.CipherSpi;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEParameterSpec;
import javax.crypto.spec.RC2ParameterSpec;
import javax.crypto.spec.RC5ParameterSpec;
import org.bouncycastle.crypto.Wrapper;
import org.bouncycastle.jcajce.util.BCJcaJceHelper;
import org.bouncycastle.jcajce.util.JcaJceHelper;
import org.bouncycastle.util.Arrays;

public abstract class BaseCipherSpi extends CipherSpi {
    private Class[] availableSpecs = new Class[]{IvParameterSpec.class, PBEParameterSpec.class, RC2ParameterSpec.class, RC5ParameterSpec.class};
    protected AlgorithmParameters engineParams = null;
    private final JcaJceHelper helper = new BCJcaJceHelper();
    private byte[] iv;
    private int ivSize;
    protected Wrapper wrapEngine = null;

    protected static final class ErasableOutputStream extends ByteArrayOutputStream {
        public void erase() {
            Arrays.fill(this.buf, (byte) 0);
            reset();
        }

        public byte[] getBuf() {
            return this.buf;
        }
    }

    protected BaseCipherSpi() {
    }

    protected final AlgorithmParameters createParametersInstance(String str) throws NoSuchAlgorithmException, NoSuchProviderException {
        return this.helper.createAlgorithmParameters(str);
    }

    protected int engineGetBlockSize() {
        return 0;
    }

    protected byte[] engineGetIV() {
        return null;
    }

    protected int engineGetKeySize(Key key) {
        return key.getEncoded().length;
    }

    protected int engineGetOutputSize(int i) {
        return -1;
    }

    protected AlgorithmParameters engineGetParameters() {
        return null;
    }

    protected void engineSetMode(String str) throws NoSuchAlgorithmException {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("can't support mode ");
        stringBuilder.append(str);
        throw new NoSuchAlgorithmException(stringBuilder.toString());
    }

    protected void engineSetPadding(String str) throws NoSuchPaddingException {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Padding ");
        stringBuilder.append(str);
        stringBuilder.append(" unknown.");
        throw new NoSuchPaddingException(stringBuilder.toString());
    }

    protected java.security.Key engineUnwrap(byte[] r5, java.lang.String r6, int r7) throws java.security.InvalidKeyException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r4 = this;
        r0 = "Unknown key type ";
        r1 = r4.wrapEngine;	 Catch:{ InvalidCipherTextException -> 0x00f5, BadPaddingException -> 0x00ec, IllegalBlockSizeException -> 0x00e1 }
        r2 = 0;	 Catch:{ InvalidCipherTextException -> 0x00f5, BadPaddingException -> 0x00ec, IllegalBlockSizeException -> 0x00e1 }
        if (r1 != 0) goto L_0x000d;	 Catch:{ InvalidCipherTextException -> 0x00f5, BadPaddingException -> 0x00ec, IllegalBlockSizeException -> 0x00e1 }
    L_0x0007:
        r1 = r5.length;	 Catch:{ InvalidCipherTextException -> 0x00f5, BadPaddingException -> 0x00ec, IllegalBlockSizeException -> 0x00e1 }
        r5 = r4.engineDoFinal(r5, r2, r1);	 Catch:{ InvalidCipherTextException -> 0x00f5, BadPaddingException -> 0x00ec, IllegalBlockSizeException -> 0x00e1 }
        goto L_0x0014;	 Catch:{ InvalidCipherTextException -> 0x00f5, BadPaddingException -> 0x00ec, IllegalBlockSizeException -> 0x00e1 }
    L_0x000d:
        r1 = r4.wrapEngine;	 Catch:{ InvalidCipherTextException -> 0x00f5, BadPaddingException -> 0x00ec, IllegalBlockSizeException -> 0x00e1 }
        r3 = r5.length;	 Catch:{ InvalidCipherTextException -> 0x00f5, BadPaddingException -> 0x00ec, IllegalBlockSizeException -> 0x00e1 }
        r5 = r1.unwrap(r5, r2, r3);	 Catch:{ InvalidCipherTextException -> 0x00f5, BadPaddingException -> 0x00ec, IllegalBlockSizeException -> 0x00e1 }
    L_0x0014:
        r1 = 3;
        if (r7 != r1) goto L_0x001d;
    L_0x0017:
        r7 = new javax.crypto.spec.SecretKeySpec;
        r7.<init>(r5, r6);
        return r7;
    L_0x001d:
        r1 = "";
        r1 = r6.equals(r1);
        r2 = 2;
        if (r1 == 0) goto L_0x005f;
    L_0x0026:
        if (r7 != r2) goto L_0x005f;
    L_0x0028:
        r5 = org.bouncycastle.asn1.pkcs.PrivateKeyInfo.getInstance(r5);	 Catch:{ Exception -> 0x0057 }
        r6 = org.bouncycastle.jce.provider.BouncyCastleProvider.getPrivateKey(r5);	 Catch:{ Exception -> 0x0057 }
        if (r6 == 0) goto L_0x0033;	 Catch:{ Exception -> 0x0057 }
    L_0x0032:
        return r6;	 Catch:{ Exception -> 0x0057 }
    L_0x0033:
        r6 = new java.security.InvalidKeyException;	 Catch:{ Exception -> 0x0057 }
        r7 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x0057 }
        r7.<init>();	 Catch:{ Exception -> 0x0057 }
        r0 = "algorithm ";	 Catch:{ Exception -> 0x0057 }
        r7.append(r0);	 Catch:{ Exception -> 0x0057 }
        r5 = r5.getPrivateKeyAlgorithm();	 Catch:{ Exception -> 0x0057 }
        r5 = r5.getAlgorithm();	 Catch:{ Exception -> 0x0057 }
        r7.append(r5);	 Catch:{ Exception -> 0x0057 }
        r5 = " not supported";	 Catch:{ Exception -> 0x0057 }
        r7.append(r5);	 Catch:{ Exception -> 0x0057 }
        r5 = r7.toString();	 Catch:{ Exception -> 0x0057 }
        r6.<init>(r5);	 Catch:{ Exception -> 0x0057 }
        throw r6;	 Catch:{ Exception -> 0x0057 }
    L_0x0057:
        r5 = new java.security.InvalidKeyException;
        r6 = "Invalid key encoding.";
        r5.<init>(r6);
        throw r5;
    L_0x005f:
        r1 = r4.helper;	 Catch:{ NoSuchAlgorithmException -> 0x00c7, InvalidKeySpecException -> 0x00ad, NoSuchProviderException -> 0x0093 }
        r6 = r1.createKeyFactory(r6);	 Catch:{ NoSuchAlgorithmException -> 0x00c7, InvalidKeySpecException -> 0x00ad, NoSuchProviderException -> 0x0093 }
        r1 = 1;	 Catch:{ NoSuchAlgorithmException -> 0x00c7, InvalidKeySpecException -> 0x00ad, NoSuchProviderException -> 0x0093 }
        if (r7 != r1) goto L_0x0072;	 Catch:{ NoSuchAlgorithmException -> 0x00c7, InvalidKeySpecException -> 0x00ad, NoSuchProviderException -> 0x0093 }
    L_0x0068:
        r7 = new java.security.spec.X509EncodedKeySpec;	 Catch:{ NoSuchAlgorithmException -> 0x00c7, InvalidKeySpecException -> 0x00ad, NoSuchProviderException -> 0x0093 }
        r7.<init>(r5);	 Catch:{ NoSuchAlgorithmException -> 0x00c7, InvalidKeySpecException -> 0x00ad, NoSuchProviderException -> 0x0093 }
        r5 = r6.generatePublic(r7);	 Catch:{ NoSuchAlgorithmException -> 0x00c7, InvalidKeySpecException -> 0x00ad, NoSuchProviderException -> 0x0093 }
        return r5;	 Catch:{ NoSuchAlgorithmException -> 0x00c7, InvalidKeySpecException -> 0x00ad, NoSuchProviderException -> 0x0093 }
    L_0x0072:
        if (r7 != r2) goto L_0x007e;	 Catch:{ NoSuchAlgorithmException -> 0x00c7, InvalidKeySpecException -> 0x00ad, NoSuchProviderException -> 0x0093 }
    L_0x0074:
        r7 = new java.security.spec.PKCS8EncodedKeySpec;	 Catch:{ NoSuchAlgorithmException -> 0x00c7, InvalidKeySpecException -> 0x00ad, NoSuchProviderException -> 0x0093 }
        r7.<init>(r5);	 Catch:{ NoSuchAlgorithmException -> 0x00c7, InvalidKeySpecException -> 0x00ad, NoSuchProviderException -> 0x0093 }
        r5 = r6.generatePrivate(r7);	 Catch:{ NoSuchAlgorithmException -> 0x00c7, InvalidKeySpecException -> 0x00ad, NoSuchProviderException -> 0x0093 }
        return r5;
    L_0x007e:
        r5 = new java.security.InvalidKeyException;
        r6 = new java.lang.StringBuilder;
        r6.<init>();
        r6.append(r0);
        r6.append(r7);
        r6 = r6.toString();
        r5.<init>(r6);
        throw r5;
    L_0x0093:
        r5 = move-exception;
        r6 = new java.security.InvalidKeyException;
        r7 = new java.lang.StringBuilder;
        r7.<init>();
        r7.append(r0);
        r5 = r5.getMessage();
        r7.append(r5);
        r5 = r7.toString();
        r6.<init>(r5);
        throw r6;
    L_0x00ad:
        r5 = move-exception;
        r6 = new java.security.InvalidKeyException;
        r7 = new java.lang.StringBuilder;
        r7.<init>();
        r7.append(r0);
        r5 = r5.getMessage();
        r7.append(r5);
        r5 = r7.toString();
        r6.<init>(r5);
        throw r6;
    L_0x00c7:
        r5 = move-exception;
        r6 = new java.security.InvalidKeyException;
        r7 = new java.lang.StringBuilder;
        r7.<init>();
        r7.append(r0);
        r5 = r5.getMessage();
        r7.append(r5);
        r5 = r7.toString();
        r6.<init>(r5);
        throw r6;
    L_0x00e1:
        r5 = move-exception;
        r6 = new java.security.InvalidKeyException;
        r5 = r5.getMessage();
        r6.<init>(r5);
        throw r6;
    L_0x00ec:
        r5 = move-exception;
        r6 = new org.bouncycastle.jcajce.provider.asymmetric.util.BaseCipherSpi$1;
        r7 = "unable to unwrap";
        r6.<init>(r7, r5);
        throw r6;
    L_0x00f5:
        r5 = move-exception;
        r6 = new java.security.InvalidKeyException;
        r5 = r5.getMessage();
        r6.<init>(r5);
        throw r6;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.util.BaseCipherSpi.engineUnwrap(byte[], java.lang.String, int):java.security.Key");
    }

    protected byte[] engineWrap(Key key) throws IllegalBlockSizeException, InvalidKeyException {
        byte[] encoded = key.getEncoded();
        if (encoded != null) {
            try {
                return this.wrapEngine == null ? engineDoFinal(encoded, 0, encoded.length) : this.wrapEngine.wrap(encoded, 0, encoded.length);
            } catch (BadPaddingException e) {
                throw new IllegalBlockSizeException(e.getMessage());
            }
        }
        throw new InvalidKeyException("Cannot wrap key, null encoding.");
    }
}

package org.bouncycastle.jcajce.provider.symmetric.util;

import java.io.ByteArrayOutputStream;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.InvalidParameterException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.BadPaddingException;
import javax.crypto.CipherSpi;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.ShortBufferException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEParameterSpec;
import javax.crypto.spec.RC2ParameterSpec;
import javax.crypto.spec.RC5ParameterSpec;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.Wrapper;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.params.ParametersWithIV;
import org.bouncycastle.crypto.params.ParametersWithRandom;
import org.bouncycastle.crypto.params.ParametersWithSBox;
import org.bouncycastle.crypto.params.ParametersWithUKM;
import org.bouncycastle.jcajce.provider.symmetric.util.PBE.Util;
import org.bouncycastle.jcajce.spec.GOST28147WrapParameterSpec;
import org.bouncycastle.jcajce.util.BCJcaJceHelper;
import org.bouncycastle.jcajce.util.JcaJceHelper;
import org.bouncycastle.util.Arrays;

public abstract class BaseWrapCipher extends CipherSpi implements PBE {
    private Class[] availableSpecs;
    protected AlgorithmParameters engineParams;
    private boolean forWrapping;
    private final JcaJceHelper helper;
    private byte[] iv;
    private int ivSize;
    protected int pbeHash;
    protected int pbeIvSize;
    protected int pbeKeySize;
    protected int pbeType;
    protected Wrapper wrapEngine;
    private ErasableOutputStream wrapStream;

    protected static final class ErasableOutputStream extends ByteArrayOutputStream {
        public void erase() {
            Arrays.fill(this.buf, (byte) 0);
            reset();
        }

        public byte[] getBuf() {
            return this.buf;
        }
    }

    protected static class InvalidKeyOrParametersException extends InvalidKeyException {
        private final Throwable cause;

        InvalidKeyOrParametersException(String str, Throwable th) {
            super(str);
            this.cause = th;
        }

        public Throwable getCause() {
            return this.cause;
        }
    }

    protected BaseWrapCipher() {
        this.availableSpecs = new Class[]{GOST28147WrapParameterSpec.class, PBEParameterSpec.class, RC2ParameterSpec.class, RC5ParameterSpec.class, IvParameterSpec.class};
        this.pbeType = 2;
        this.pbeHash = 1;
        this.engineParams = null;
        this.wrapEngine = null;
        this.wrapStream = null;
        this.helper = new BCJcaJceHelper();
    }

    protected BaseWrapCipher(Wrapper wrapper) {
        this(wrapper, 0);
    }

    protected BaseWrapCipher(Wrapper wrapper, int i) {
        this.availableSpecs = new Class[]{GOST28147WrapParameterSpec.class, PBEParameterSpec.class, RC2ParameterSpec.class, RC5ParameterSpec.class, IvParameterSpec.class};
        this.pbeType = 2;
        this.pbeHash = 1;
        this.engineParams = null;
        this.wrapEngine = null;
        this.wrapStream = null;
        this.helper = new BCJcaJceHelper();
        this.wrapEngine = wrapper;
        this.ivSize = i;
    }

    protected final AlgorithmParameters createParametersInstance(String str) throws NoSuchAlgorithmException, NoSuchProviderException {
        return this.helper.createAlgorithmParameters(str);
    }

    protected int engineDoFinal(byte[] bArr, int i, int i2, byte[] bArr2, int i3) throws IllegalBlockSizeException, BadPaddingException, ShortBufferException {
        ByteArrayOutputStream byteArrayOutputStream = this.wrapStream;
        if (byteArrayOutputStream != null) {
            byteArrayOutputStream.write(bArr, i, i2);
            try {
                Object wrap = this.forWrapping ? this.wrapEngine.wrap(this.wrapStream.getBuf(), 0, this.wrapStream.size()) : this.wrapEngine.unwrap(this.wrapStream.getBuf(), 0, this.wrapStream.size());
                if (wrap.length + i3 <= bArr2.length) {
                    System.arraycopy(wrap, 0, bArr2, i3, wrap.length);
                    int length = wrap.length;
                    this.wrapStream.erase();
                    return length;
                }
                throw new ShortBufferException("output buffer too short for input.");
            } catch (Exception e) {
                throw new BadPaddingException(e.getMessage());
            } catch (Exception e2) {
                throw new IllegalBlockSizeException(e2.getMessage());
            } catch (Throwable th) {
                this.wrapStream.erase();
            }
        } else {
            throw new IllegalStateException("not supported in a wrapping mode");
        }
    }

    protected byte[] engineDoFinal(byte[] bArr, int i, int i2) throws IllegalBlockSizeException, BadPaddingException {
        ByteArrayOutputStream byteArrayOutputStream = this.wrapStream;
        if (byteArrayOutputStream != null) {
            if (bArr != null) {
                byteArrayOutputStream.write(bArr, i, i2);
            }
            try {
                bArr = this.forWrapping ? this.wrapEngine.wrap(this.wrapStream.getBuf(), 0, this.wrapStream.size()) : this.wrapEngine.unwrap(this.wrapStream.getBuf(), 0, this.wrapStream.size());
                this.wrapStream.erase();
                return bArr;
            } catch (Exception e) {
                throw new BadPaddingException(e.getMessage());
            } catch (Exception e2) {
                throw new IllegalBlockSizeException(e2.getMessage());
            } catch (Throwable th) {
                this.wrapStream.erase();
            }
        } else {
            throw new IllegalStateException("not supported in a wrapping mode");
        }
    }

    protected int engineGetBlockSize() {
        return 0;
    }

    protected byte[] engineGetIV() {
        return Arrays.clone(this.iv);
    }

    protected int engineGetKeySize(Key key) {
        return key.getEncoded().length * 8;
    }

    protected int engineGetOutputSize(int i) {
        return -1;
    }

    protected AlgorithmParameters engineGetParameters() {
        if (this.engineParams == null && this.iv != null) {
            String algorithmName = this.wrapEngine.getAlgorithmName();
            if (algorithmName.indexOf(47) >= 0) {
                algorithmName = algorithmName.substring(0, algorithmName.indexOf(47));
            }
            try {
                this.engineParams = createParametersInstance(algorithmName);
                this.engineParams.init(new IvParameterSpec(this.iv));
            } catch (Exception e) {
                throw new RuntimeException(e.toString());
            }
        }
        return this.engineParams;
    }

    protected void engineInit(int i, Key key, AlgorithmParameters algorithmParameters, SecureRandom secureRandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
        AlgorithmParameterSpec extractSpec;
        if (algorithmParameters != null) {
            extractSpec = SpecUtil.extractSpec(algorithmParameters, this.availableSpecs);
            if (extractSpec == null) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("can't handle parameter ");
                stringBuilder.append(algorithmParameters.toString());
                throw new InvalidAlgorithmParameterException(stringBuilder.toString());
            }
        } else {
            extractSpec = null;
        }
        this.engineParams = algorithmParameters;
        engineInit(i, key, extractSpec, secureRandom);
    }

    protected void engineInit(int i, Key key, SecureRandom secureRandom) throws InvalidKeyException {
        try {
            engineInit(i, key, null, secureRandom);
        } catch (Throwable e) {
            throw new InvalidKeyOrParametersException(e.getMessage(), e);
        }
    }

    protected void engineInit(int i, Key key, AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
        CipherParameters makePBEParameters;
        if (key instanceof BCPBEKey) {
            BCPBEKey bCPBEKey = (BCPBEKey) key;
            if (algorithmParameterSpec instanceof PBEParameterSpec) {
                makePBEParameters = Util.makePBEParameters(bCPBEKey, algorithmParameterSpec, this.wrapEngine.getAlgorithmName());
            } else if (bCPBEKey.getParam() != null) {
                makePBEParameters = bCPBEKey.getParam();
            } else {
                throw new InvalidAlgorithmParameterException("PBE requires PBE parameters to be set.");
            }
        }
        makePBEParameters = new KeyParameter(key.getEncoded());
        if (algorithmParameterSpec instanceof IvParameterSpec) {
            this.iv = ((IvParameterSpec) algorithmParameterSpec).getIV();
            makePBEParameters = new ParametersWithIV(makePBEParameters, this.iv);
        }
        if (algorithmParameterSpec instanceof GOST28147WrapParameterSpec) {
            GOST28147WrapParameterSpec gOST28147WrapParameterSpec = (GOST28147WrapParameterSpec) algorithmParameterSpec;
            byte[] sBox = gOST28147WrapParameterSpec.getSBox();
            if (sBox != null) {
                makePBEParameters = new ParametersWithSBox(makePBEParameters, sBox);
            }
            makePBEParameters = new ParametersWithUKM(makePBEParameters, gOST28147WrapParameterSpec.getUKM());
        }
        if ((makePBEParameters instanceof KeyParameter) && this.ivSize != 0 && (i == 3 || i == 1)) {
            this.iv = new byte[this.ivSize];
            secureRandom.nextBytes(this.iv);
            makePBEParameters = new ParametersWithIV(makePBEParameters, this.iv);
        }
        if (secureRandom != null) {
            makePBEParameters = new ParametersWithRandom(makePBEParameters, secureRandom);
        }
        if (i != 1) {
            if (i == 2) {
                this.wrapEngine.init(false, makePBEParameters);
                this.wrapStream = new ErasableOutputStream();
            } else if (i == 3) {
                this.wrapEngine.init(true, makePBEParameters);
                this.wrapStream = null;
            } else if (i == 4) {
                try {
                    this.wrapEngine.init(false, makePBEParameters);
                    this.wrapStream = null;
                } catch (Throwable e) {
                    throw new InvalidKeyOrParametersException(e.getMessage(), e);
                }
            } else {
                throw new InvalidParameterException("Unknown mode parameter passed to init.");
            }
            this.forWrapping = false;
            return;
        }
        this.wrapEngine.init(true, makePBEParameters);
        this.wrapStream = new ErasableOutputStream();
        this.forWrapping = true;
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

    protected java.security.Key engineUnwrap(byte[] r5, java.lang.String r6, int r7) throws java.security.InvalidKeyException, java.security.NoSuchAlgorithmException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r4 = this;
        r0 = "Unknown key type ";
        r1 = r4.wrapEngine;	 Catch:{ InvalidCipherTextException -> 0x00dd, BadPaddingException -> 0x00d2, IllegalBlockSizeException -> 0x00c7 }
        r2 = 0;	 Catch:{ InvalidCipherTextException -> 0x00dd, BadPaddingException -> 0x00d2, IllegalBlockSizeException -> 0x00c7 }
        if (r1 != 0) goto L_0x000d;	 Catch:{ InvalidCipherTextException -> 0x00dd, BadPaddingException -> 0x00d2, IllegalBlockSizeException -> 0x00c7 }
    L_0x0007:
        r1 = r5.length;	 Catch:{ InvalidCipherTextException -> 0x00dd, BadPaddingException -> 0x00d2, IllegalBlockSizeException -> 0x00c7 }
        r5 = r4.engineDoFinal(r5, r2, r1);	 Catch:{ InvalidCipherTextException -> 0x00dd, BadPaddingException -> 0x00d2, IllegalBlockSizeException -> 0x00c7 }
        goto L_0x0014;	 Catch:{ InvalidCipherTextException -> 0x00dd, BadPaddingException -> 0x00d2, IllegalBlockSizeException -> 0x00c7 }
    L_0x000d:
        r1 = r4.wrapEngine;	 Catch:{ InvalidCipherTextException -> 0x00dd, BadPaddingException -> 0x00d2, IllegalBlockSizeException -> 0x00c7 }
        r3 = r5.length;	 Catch:{ InvalidCipherTextException -> 0x00dd, BadPaddingException -> 0x00d2, IllegalBlockSizeException -> 0x00c7 }
        r5 = r1.unwrap(r5, r2, r3);	 Catch:{ InvalidCipherTextException -> 0x00dd, BadPaddingException -> 0x00d2, IllegalBlockSizeException -> 0x00c7 }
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
        r1 = r4.helper;	 Catch:{ NoSuchProviderException -> 0x00ad, InvalidKeySpecException -> 0x0093 }
        r6 = r1.createKeyFactory(r6);	 Catch:{ NoSuchProviderException -> 0x00ad, InvalidKeySpecException -> 0x0093 }
        r1 = 1;	 Catch:{ NoSuchProviderException -> 0x00ad, InvalidKeySpecException -> 0x0093 }
        if (r7 != r1) goto L_0x0072;	 Catch:{ NoSuchProviderException -> 0x00ad, InvalidKeySpecException -> 0x0093 }
    L_0x0068:
        r7 = new java.security.spec.X509EncodedKeySpec;	 Catch:{ NoSuchProviderException -> 0x00ad, InvalidKeySpecException -> 0x0093 }
        r7.<init>(r5);	 Catch:{ NoSuchProviderException -> 0x00ad, InvalidKeySpecException -> 0x0093 }
        r5 = r6.generatePublic(r7);	 Catch:{ NoSuchProviderException -> 0x00ad, InvalidKeySpecException -> 0x0093 }
        return r5;	 Catch:{ NoSuchProviderException -> 0x00ad, InvalidKeySpecException -> 0x0093 }
    L_0x0072:
        if (r7 != r2) goto L_0x007e;	 Catch:{ NoSuchProviderException -> 0x00ad, InvalidKeySpecException -> 0x0093 }
    L_0x0074:
        r7 = new java.security.spec.PKCS8EncodedKeySpec;	 Catch:{ NoSuchProviderException -> 0x00ad, InvalidKeySpecException -> 0x0093 }
        r7.<init>(r5);	 Catch:{ NoSuchProviderException -> 0x00ad, InvalidKeySpecException -> 0x0093 }
        r5 = r6.generatePrivate(r7);	 Catch:{ NoSuchProviderException -> 0x00ad, InvalidKeySpecException -> 0x0093 }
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
        r5 = r5.getMessage();
        r6.<init>(r5);
        throw r6;
    L_0x00d2:
        r5 = move-exception;
        r6 = new java.security.InvalidKeyException;
        r5 = r5.getMessage();
        r6.<init>(r5);
        throw r6;
    L_0x00dd:
        r5 = move-exception;
        r6 = new java.security.InvalidKeyException;
        r5 = r5.getMessage();
        r6.<init>(r5);
        throw r6;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher.engineUnwrap(byte[], java.lang.String, int):java.security.Key");
    }

    protected int engineUpdate(byte[] bArr, int i, int i2, byte[] bArr2, int i3) throws ShortBufferException {
        ByteArrayOutputStream byteArrayOutputStream = this.wrapStream;
        if (byteArrayOutputStream != null) {
            byteArrayOutputStream.write(bArr, i, i2);
            return 0;
        }
        throw new IllegalStateException("not supported in a wrapping mode");
    }

    protected byte[] engineUpdate(byte[] bArr, int i, int i2) {
        ByteArrayOutputStream byteArrayOutputStream = this.wrapStream;
        if (byteArrayOutputStream != null) {
            byteArrayOutputStream.write(bArr, i, i2);
            return null;
        }
        throw new IllegalStateException("not supported in a wrapping mode");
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

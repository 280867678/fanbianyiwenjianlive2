package org.bouncycastle.jcajce.provider.symmetric.util;

import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.InvalidParameterException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.ShortBufferException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEParameterSpec;
import javax.crypto.spec.RC2ParameterSpec;
import javax.crypto.spec.RC5ParameterSpec;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.CryptoServicesRegistrar;
import org.bouncycastle.crypto.StreamCipher;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.params.ParametersWithIV;
import org.bouncycastle.jcajce.PKCS12Key;
import org.bouncycastle.jcajce.PKCS12KeyWithParameters;
import org.bouncycastle.jcajce.provider.symmetric.util.PBE.Util;

public class BaseStreamCipher extends BaseWrapCipher implements PBE {
    private Class[] availableSpecs;
    private StreamCipher cipher;
    private int digest;
    private int ivLength;
    private ParametersWithIV ivParam;
    private int keySizeInBits;
    private String pbeAlgorithm;
    private PBEParameterSpec pbeSpec;

    protected BaseStreamCipher(StreamCipher streamCipher, int i) {
        this(streamCipher, i, -1, -1);
    }

    protected BaseStreamCipher(StreamCipher streamCipher, int i, int i2) {
        this(streamCipher, i, i2, -1);
    }

    protected BaseStreamCipher(StreamCipher streamCipher, int i, int i2, int i3) {
        this.availableSpecs = new Class[]{RC2ParameterSpec.class, RC5ParameterSpec.class, IvParameterSpec.class, PBEParameterSpec.class};
        this.ivLength = 0;
        this.pbeSpec = null;
        this.pbeAlgorithm = null;
        this.cipher = streamCipher;
        this.ivLength = i;
        this.keySizeInBits = i2;
        this.digest = i3;
    }

    protected int engineDoFinal(byte[] bArr, int i, int i2, byte[] bArr2, int i3) throws ShortBufferException {
        if (i3 + i2 <= bArr2.length) {
            if (i2 != 0) {
                this.cipher.processBytes(bArr, i, i2, bArr2, i3);
            }
            this.cipher.reset();
            return i2;
        }
        throw new ShortBufferException("output buffer too short for input.");
    }

    protected byte[] engineDoFinal(byte[] bArr, int i, int i2) {
        if (i2 != 0) {
            bArr = engineUpdate(bArr, i, i2);
            this.cipher.reset();
            return bArr;
        }
        this.cipher.reset();
        return new byte[0];
    }

    protected int engineGetBlockSize() {
        return 0;
    }

    protected byte[] engineGetIV() {
        ParametersWithIV parametersWithIV = this.ivParam;
        return parametersWithIV != null ? parametersWithIV.getIV() : null;
    }

    protected int engineGetKeySize(Key key) {
        return key.getEncoded().length * 8;
    }

    protected int engineGetOutputSize(int i) {
        return i;
    }

    protected java.security.AlgorithmParameters engineGetParameters() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r4 = this;
        r0 = r4.engineParams;
        if (r0 != 0) goto L_0x008f;
    L_0x0004:
        r0 = r4.pbeSpec;
        if (r0 == 0) goto L_0x0016;
    L_0x0008:
        r0 = r4.pbeAlgorithm;	 Catch:{ Exception -> 0x0014 }
        r0 = r4.createParametersInstance(r0);	 Catch:{ Exception -> 0x0014 }
        r1 = r4.pbeSpec;	 Catch:{ Exception -> 0x0014 }
        r0.init(r1);	 Catch:{ Exception -> 0x0014 }
        return r0;
    L_0x0014:
        r0 = 0;
        return r0;
    L_0x0016:
        r0 = r4.ivParam;
        if (r0 == 0) goto L_0x008f;
    L_0x001a:
        r0 = r4.cipher;
        r0 = r0.getAlgorithmName();
        r1 = 47;
        r2 = r0.indexOf(r1);
        r3 = 0;
        if (r2 < 0) goto L_0x0031;
    L_0x0029:
        r1 = r0.indexOf(r1);
        r0 = r0.substring(r3, r1);
    L_0x0031:
        r1 = "ChaCha7539";
        r2 = r0.startsWith(r1);
        if (r2 == 0) goto L_0x003b;
    L_0x0039:
        r0 = r1;
        goto L_0x006d;
    L_0x003b:
        r1 = "Grain";
        r1 = r0.startsWith(r1);
        if (r1 == 0) goto L_0x0046;
    L_0x0043:
        r0 = "Grainv1";
        goto L_0x006d;
    L_0x0046:
        r1 = "HC";
        r1 = r0.startsWith(r1);
        if (r1 == 0) goto L_0x006d;
    L_0x004e:
        r1 = 45;
        r1 = r0.indexOf(r1);
        r2 = new java.lang.StringBuilder;
        r2.<init>();
        r3 = r0.substring(r3, r1);
        r2.append(r3);
        r1 = r1 + 1;
        r0 = r0.substring(r1);
        r2.append(r0);
        r0 = r2.toString();
    L_0x006d:
        r0 = r4.createParametersInstance(r0);	 Catch:{ Exception -> 0x0084 }
        r4.engineParams = r0;	 Catch:{ Exception -> 0x0084 }
        r0 = r4.engineParams;	 Catch:{ Exception -> 0x0084 }
        r1 = new javax.crypto.spec.IvParameterSpec;	 Catch:{ Exception -> 0x0084 }
        r2 = r4.ivParam;	 Catch:{ Exception -> 0x0084 }
        r2 = r2.getIV();	 Catch:{ Exception -> 0x0084 }
        r1.<init>(r2);	 Catch:{ Exception -> 0x0084 }
        r0.init(r1);	 Catch:{ Exception -> 0x0084 }
        goto L_0x008f;
    L_0x0084:
        r0 = move-exception;
        r1 = new java.lang.RuntimeException;
        r0 = r0.toString();
        r1.<init>(r0);
        throw r1;
    L_0x008f:
        r0 = r4.engineParams;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.symmetric.util.BaseStreamCipher.engineGetParameters():java.security.AlgorithmParameters");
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
        engineInit(i, key, extractSpec, secureRandom);
        this.engineParams = algorithmParameters;
    }

    protected void engineInit(int i, Key key, SecureRandom secureRandom) throws InvalidKeyException {
        try {
            engineInit(i, key, null, secureRandom);
        } catch (InvalidAlgorithmParameterException e) {
            throw new InvalidKeyException(e.getMessage());
        }
    }

    protected void engineInit(int i, Key key, AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
        this.pbeSpec = null;
        this.pbeAlgorithm = null;
        this.engineParams = null;
        if (key instanceof SecretKey) {
            CipherParameters makePBEParameters;
            if (key instanceof PKCS12Key) {
                PKCS12Key pKCS12Key = (PKCS12Key) key;
                this.pbeSpec = (PBEParameterSpec) algorithmParameterSpec;
                if ((pKCS12Key instanceof PKCS12KeyWithParameters) && this.pbeSpec == null) {
                    PKCS12KeyWithParameters pKCS12KeyWithParameters = (PKCS12KeyWithParameters) pKCS12Key;
                    this.pbeSpec = new PBEParameterSpec(pKCS12KeyWithParameters.getSalt(), pKCS12KeyWithParameters.getIterationCount());
                }
                makePBEParameters = Util.makePBEParameters(pKCS12Key.getEncoded(), 2, this.digest, this.keySizeInBits, this.ivLength * 8, this.pbeSpec, this.cipher.getAlgorithmName());
            } else if (key instanceof BCPBEKey) {
                BCPBEKey bCPBEKey = (BCPBEKey) key;
                this.pbeAlgorithm = bCPBEKey.getOID() != null ? bCPBEKey.getOID().getId() : bCPBEKey.getAlgorithm();
                if (bCPBEKey.getParam() != null) {
                    makePBEParameters = bCPBEKey.getParam();
                    this.pbeSpec = new PBEParameterSpec(bCPBEKey.getSalt(), bCPBEKey.getIterationCount());
                } else if (algorithmParameterSpec instanceof PBEParameterSpec) {
                    CipherParameters makePBEParameters2 = Util.makePBEParameters(bCPBEKey, algorithmParameterSpec, this.cipher.getAlgorithmName());
                    this.pbeSpec = (PBEParameterSpec) algorithmParameterSpec;
                    makePBEParameters = makePBEParameters2;
                } else {
                    throw new InvalidAlgorithmParameterException("PBE requires PBE parameters to be set.");
                }
                if (bCPBEKey.getIvSize() != 0) {
                    this.ivParam = (ParametersWithIV) makePBEParameters;
                }
            } else if (algorithmParameterSpec == null) {
                if (this.digest <= 0) {
                    makePBEParameters = new KeyParameter(key.getEncoded());
                } else {
                    throw new InvalidKeyException("Algorithm requires a PBE key");
                }
            } else if (algorithmParameterSpec instanceof IvParameterSpec) {
                ParametersWithIV parametersWithIV = new ParametersWithIV(new KeyParameter(key.getEncoded()), ((IvParameterSpec) algorithmParameterSpec).getIV());
                this.ivParam = parametersWithIV;
                makePBEParameters = parametersWithIV;
            } else {
                throw new InvalidAlgorithmParameterException("unknown parameter type.");
            }
            if (!(this.ivLength == 0 || (makePBEParameters instanceof ParametersWithIV))) {
                if (secureRandom == null) {
                    secureRandom = CryptoServicesRegistrar.getSecureRandom();
                }
                if (i != 1) {
                    if (i != 3) {
                        throw new InvalidAlgorithmParameterException("no IV set when one expected");
                    }
                }
                byte[] bArr = new byte[this.ivLength];
                secureRandom.nextBytes(bArr);
                ParametersWithIV parametersWithIV2 = new ParametersWithIV(makePBEParameters, bArr);
                this.ivParam = parametersWithIV2;
                makePBEParameters = parametersWithIV2;
            }
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            try {
                                StringBuilder stringBuilder = new StringBuilder();
                                stringBuilder.append("unknown opmode ");
                                stringBuilder.append(i);
                                stringBuilder.append(" passed");
                                throw new InvalidParameterException(stringBuilder.toString());
                            } catch (Exception e) {
                                throw new InvalidKeyException(e.getMessage());
                            }
                        }
                    }
                }
                this.cipher.init(false, makePBEParameters);
                return;
            }
            this.cipher.init(true, makePBEParameters);
            return;
        }
        stringBuilder = new StringBuilder();
        stringBuilder.append("Key for algorithm ");
        stringBuilder.append(key.getAlgorithm());
        stringBuilder.append(" not suitable for symmetric enryption.");
        throw new InvalidKeyException(stringBuilder.toString());
    }

    protected void engineSetMode(String str) throws NoSuchAlgorithmException {
        if (!str.equalsIgnoreCase("ECB")) {
            if (!str.equals("NONE")) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("can't support mode ");
                stringBuilder.append(str);
                throw new NoSuchAlgorithmException(stringBuilder.toString());
            }
        }
    }

    protected void engineSetPadding(String str) throws NoSuchPaddingException {
        if (!str.equalsIgnoreCase("NoPadding")) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Padding ");
            stringBuilder.append(str);
            stringBuilder.append(" unknown.");
            throw new NoSuchPaddingException(stringBuilder.toString());
        }
    }

    protected int engineUpdate(byte[] bArr, int i, int i2, byte[] bArr2, int i3) throws ShortBufferException {
        if (i3 + i2 <= bArr2.length) {
            try {
                this.cipher.processBytes(bArr, i, i2, bArr2, i3);
                return i2;
            } catch (RuntimeException e) {
                throw new IllegalStateException(e.getMessage());
            }
        }
        throw new ShortBufferException("output buffer too short for input.");
    }

    protected byte[] engineUpdate(byte[] bArr, int i, int i2) {
        byte[] bArr2 = new byte[i2];
        this.cipher.processBytes(bArr, i, i2, bArr2, 0);
        return bArr2;
    }
}

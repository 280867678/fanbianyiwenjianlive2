package org.bouncycastle.jcajce.provider.symmetric.util;

import java.nio.ByteBuffer;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.ShortBufferException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEParameterSpec;
import javax.crypto.spec.RC2ParameterSpec;
import javax.crypto.spec.RC5ParameterSpec;
import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.BufferedBlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.engines.DSTU7624Engine;
import org.bouncycastle.crypto.modes.AEADBlockCipher;
import org.bouncycastle.crypto.modes.AEADCipher;
import org.bouncycastle.crypto.modes.CBCBlockCipher;
import org.bouncycastle.crypto.modes.CCMBlockCipher;
import org.bouncycastle.crypto.modes.CFBBlockCipher;
import org.bouncycastle.crypto.modes.CTSBlockCipher;
import org.bouncycastle.crypto.modes.EAXBlockCipher;
import org.bouncycastle.crypto.modes.GCFBBlockCipher;
import org.bouncycastle.crypto.modes.GCMBlockCipher;
import org.bouncycastle.crypto.modes.GOFBBlockCipher;
import org.bouncycastle.crypto.modes.KCCMBlockCipher;
import org.bouncycastle.crypto.modes.KCTRBlockCipher;
import org.bouncycastle.crypto.modes.KGCMBlockCipher;
import org.bouncycastle.crypto.modes.OCBBlockCipher;
import org.bouncycastle.crypto.modes.OFBBlockCipher;
import org.bouncycastle.crypto.modes.OpenPGPCFBBlockCipher;
import org.bouncycastle.crypto.modes.PGPCFBBlockCipher;
import org.bouncycastle.crypto.modes.SICBlockCipher;
import org.bouncycastle.crypto.paddings.ISO10126d2Padding;
import org.bouncycastle.crypto.paddings.ISO7816d4Padding;
import org.bouncycastle.crypto.paddings.TBCPadding;
import org.bouncycastle.crypto.paddings.X923Padding;
import org.bouncycastle.crypto.paddings.ZeroBytePadding;
import org.bouncycastle.crypto.params.AEADParameters;
import org.bouncycastle.crypto.params.ParametersWithIV;
import org.bouncycastle.crypto.params.ParametersWithSBox;
import org.bouncycastle.jcajce.spec.GOST28147ParameterSpec;
import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.Strings;

public class BaseBlockCipher extends BaseWrapCipher implements PBE {
    private static final int BUF_SIZE = 512;
    private static final Class gcmSpecClass = ClassUtil.loadClass(BaseBlockCipher.class, "javax.crypto.spec.GCMParameterSpec");
    private AEADParameters aeadParams;
    private Class[] availableSpecs;
    private BlockCipher baseEngine;
    private BaseBlockCipher$GenericBlockCipher cipher;
    private int digest;
    private BlockCipherProvider engineProvider;
    private boolean fixedIv;
    private int ivLength;
    private ParametersWithIV ivParam;
    private int keySizeInBits;
    private String modeName;
    private boolean padded;
    private String pbeAlgorithm;
    private PBEParameterSpec pbeSpec;
    private int scheme;

    protected BaseBlockCipher(BlockCipher blockCipher) {
        this.availableSpecs = new Class[]{RC2ParameterSpec.class, RC5ParameterSpec.class, gcmSpecClass, GOST28147ParameterSpec.class, IvParameterSpec.class, PBEParameterSpec.class};
        this.scheme = -1;
        this.ivLength = 0;
        this.fixedIv = true;
        this.pbeSpec = null;
        this.pbeAlgorithm = null;
        this.modeName = null;
        this.baseEngine = blockCipher;
        this.cipher = new BaseBlockCipher$BufferedGenericBlockCipher(blockCipher);
    }

    protected BaseBlockCipher(BlockCipher blockCipher, int i) {
        this(blockCipher, true, i);
    }

    protected BaseBlockCipher(BlockCipher blockCipher, int i, int i2, int i3, int i4) {
        this.availableSpecs = new Class[]{RC2ParameterSpec.class, RC5ParameterSpec.class, gcmSpecClass, GOST28147ParameterSpec.class, IvParameterSpec.class, PBEParameterSpec.class};
        this.scheme = -1;
        this.ivLength = 0;
        this.fixedIv = true;
        this.pbeSpec = null;
        this.pbeAlgorithm = null;
        this.modeName = null;
        this.baseEngine = blockCipher;
        this.scheme = i;
        this.digest = i2;
        this.keySizeInBits = i3;
        this.ivLength = i4;
        this.cipher = new BaseBlockCipher$BufferedGenericBlockCipher(blockCipher);
    }

    protected BaseBlockCipher(BlockCipher blockCipher, boolean z, int i) {
        this.availableSpecs = new Class[]{RC2ParameterSpec.class, RC5ParameterSpec.class, gcmSpecClass, GOST28147ParameterSpec.class, IvParameterSpec.class, PBEParameterSpec.class};
        this.scheme = -1;
        this.ivLength = 0;
        this.fixedIv = true;
        this.pbeSpec = null;
        this.pbeAlgorithm = null;
        this.modeName = null;
        this.baseEngine = blockCipher;
        this.fixedIv = z;
        this.cipher = new BaseBlockCipher$BufferedGenericBlockCipher(blockCipher);
        this.ivLength = i / 8;
    }

    protected BaseBlockCipher(BufferedBlockCipher bufferedBlockCipher, int i) {
        this(bufferedBlockCipher, true, i);
    }

    protected BaseBlockCipher(BufferedBlockCipher bufferedBlockCipher, boolean z, int i) {
        this.availableSpecs = new Class[]{RC2ParameterSpec.class, RC5ParameterSpec.class, gcmSpecClass, GOST28147ParameterSpec.class, IvParameterSpec.class, PBEParameterSpec.class};
        this.scheme = -1;
        this.ivLength = 0;
        this.fixedIv = true;
        this.pbeSpec = null;
        this.pbeAlgorithm = null;
        this.modeName = null;
        this.baseEngine = bufferedBlockCipher.getUnderlyingCipher();
        this.cipher = new BaseBlockCipher$BufferedGenericBlockCipher(bufferedBlockCipher);
        this.fixedIv = z;
        this.ivLength = i / 8;
    }

    protected BaseBlockCipher(AEADBlockCipher aEADBlockCipher) {
        this.availableSpecs = new Class[]{RC2ParameterSpec.class, RC5ParameterSpec.class, gcmSpecClass, GOST28147ParameterSpec.class, IvParameterSpec.class, PBEParameterSpec.class};
        this.scheme = -1;
        this.ivLength = 0;
        this.fixedIv = true;
        this.pbeSpec = null;
        this.pbeAlgorithm = null;
        this.modeName = null;
        this.baseEngine = aEADBlockCipher.getUnderlyingCipher();
        this.ivLength = this.baseEngine.getBlockSize();
        this.cipher = new BaseBlockCipher$AEADGenericBlockCipher(aEADBlockCipher);
    }

    protected BaseBlockCipher(AEADBlockCipher aEADBlockCipher, boolean z, int i) {
        this.availableSpecs = new Class[]{RC2ParameterSpec.class, RC5ParameterSpec.class, gcmSpecClass, GOST28147ParameterSpec.class, IvParameterSpec.class, PBEParameterSpec.class};
        this.scheme = -1;
        this.ivLength = 0;
        this.fixedIv = true;
        this.pbeSpec = null;
        this.pbeAlgorithm = null;
        this.modeName = null;
        this.baseEngine = aEADBlockCipher.getUnderlyingCipher();
        this.fixedIv = z;
        this.ivLength = i;
        this.cipher = new BaseBlockCipher$AEADGenericBlockCipher(aEADBlockCipher);
    }

    protected BaseBlockCipher(AEADCipher aEADCipher, boolean z, int i) {
        this.availableSpecs = new Class[]{RC2ParameterSpec.class, RC5ParameterSpec.class, gcmSpecClass, GOST28147ParameterSpec.class, IvParameterSpec.class, PBEParameterSpec.class};
        this.scheme = -1;
        this.ivLength = 0;
        this.fixedIv = true;
        this.pbeSpec = null;
        this.pbeAlgorithm = null;
        this.modeName = null;
        this.baseEngine = null;
        this.fixedIv = z;
        this.ivLength = i;
        this.cipher = new BaseBlockCipher$AEADGenericBlockCipher(aEADCipher);
    }

    protected BaseBlockCipher(BlockCipherProvider blockCipherProvider) {
        this.availableSpecs = new Class[]{RC2ParameterSpec.class, RC5ParameterSpec.class, gcmSpecClass, GOST28147ParameterSpec.class, IvParameterSpec.class, PBEParameterSpec.class};
        this.scheme = -1;
        this.ivLength = 0;
        this.fixedIv = true;
        this.pbeSpec = null;
        this.pbeAlgorithm = null;
        this.modeName = null;
        this.baseEngine = blockCipherProvider.get();
        this.engineProvider = blockCipherProvider;
        this.cipher = new BaseBlockCipher$BufferedGenericBlockCipher(blockCipherProvider.get());
    }

    private CipherParameters adjustParameters(AlgorithmParameterSpec algorithmParameterSpec, CipherParameters cipherParameters) {
        CipherParameters parameters;
        GOST28147ParameterSpec gOST28147ParameterSpec;
        if (cipherParameters instanceof ParametersWithIV) {
            parameters = ((ParametersWithIV) cipherParameters).getParameters();
            if (algorithmParameterSpec instanceof IvParameterSpec) {
                this.ivParam = new ParametersWithIV(parameters, ((IvParameterSpec) algorithmParameterSpec).getIV());
            } else if (!(algorithmParameterSpec instanceof GOST28147ParameterSpec)) {
                return cipherParameters;
            } else {
                gOST28147ParameterSpec = (GOST28147ParameterSpec) algorithmParameterSpec;
                ParametersWithSBox parametersWithSBox = new ParametersWithSBox(cipherParameters, gOST28147ParameterSpec.getSbox());
                if (gOST28147ParameterSpec.getIV() == null || this.ivLength == 0) {
                    return parametersWithSBox;
                }
                this.ivParam = new ParametersWithIV(parameters, gOST28147ParameterSpec.getIV());
                return this.ivParam;
            }
        } else if (algorithmParameterSpec instanceof IvParameterSpec) {
            this.ivParam = new ParametersWithIV(cipherParameters, ((IvParameterSpec) algorithmParameterSpec).getIV());
        } else if (!(algorithmParameterSpec instanceof GOST28147ParameterSpec)) {
            return cipherParameters;
        } else {
            gOST28147ParameterSpec = (GOST28147ParameterSpec) algorithmParameterSpec;
            parameters = new ParametersWithSBox(cipherParameters, gOST28147ParameterSpec.getSbox());
            return (gOST28147ParameterSpec.getIV() == null || this.ivLength == 0) ? parameters : new ParametersWithIV(parameters, gOST28147ParameterSpec.getIV());
        }
        return this.ivParam;
    }

    private boolean isAEADModeName(String str) {
        if (!("CCM".equals(str) || "EAX".equals(str) || "GCM".equals(str))) {
            if (!"OCB".equals(str)) {
                return false;
            }
        }
        return true;
    }

    protected int engineDoFinal(byte[] bArr, int i, int i2, byte[] bArr2, int i3) throws IllegalBlockSizeException, BadPaddingException, ShortBufferException {
        if (engineGetOutputSize(i2) + i3 <= bArr2.length) {
            int processBytes;
            if (i2 != 0) {
                try {
                    processBytes = this.cipher.processBytes(bArr, i, i2, bArr2, i3);
                } catch (RuntimeException e) {
                    throw new IllegalBlockSizeException(e.getMessage());
                } catch (RuntimeException e2) {
                    throw new IllegalBlockSizeException(e2.getMessage());
                }
            }
            processBytes = 0;
            return processBytes + this.cipher.doFinal(bArr2, i3 + processBytes);
        }
        throw new ShortBufferException("output buffer too short for input.");
    }

    protected byte[] engineDoFinal(byte[] bArr, int i, int i2) throws IllegalBlockSizeException, BadPaddingException {
        Object obj = new byte[engineGetOutputSize(i2)];
        int processBytes = i2 != 0 ? this.cipher.processBytes(bArr, i, i2, obj, 0) : 0;
        try {
            processBytes += this.cipher.doFinal(obj, processBytes);
            if (processBytes == obj.length) {
                return obj;
            }
            if (processBytes <= obj.length) {
                Object obj2 = new byte[processBytes];
                System.arraycopy(obj, 0, obj2, 0, processBytes);
                return obj2;
            }
            throw new IllegalBlockSizeException("internal buffer overflow");
        } catch (RuntimeException e) {
            throw new IllegalBlockSizeException(e.getMessage());
        }
    }

    protected int engineGetBlockSize() {
        BlockCipher blockCipher = this.baseEngine;
        return blockCipher == null ? -1 : blockCipher.getBlockSize();
    }

    protected byte[] engineGetIV() {
        AEADParameters aEADParameters = this.aeadParams;
        if (aEADParameters != null) {
            return aEADParameters.getNonce();
        }
        ParametersWithIV parametersWithIV = this.ivParam;
        return parametersWithIV != null ? parametersWithIV.getIV() : null;
    }

    protected int engineGetKeySize(Key key) {
        return key.getEncoded().length * 8;
    }

    protected int engineGetOutputSize(int i) {
        return this.cipher.getOutputSize(i);
    }

    protected java.security.AlgorithmParameters engineGetParameters() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r4 = this;
        r0 = r4.engineParams;
        if (r0 != 0) goto L_0x00c1;
    L_0x0004:
        r0 = r4.pbeSpec;
        if (r0 == 0) goto L_0x001b;
    L_0x0008:
        r0 = r4.pbeAlgorithm;	 Catch:{ Exception -> 0x0019 }
        r0 = r4.createParametersInstance(r0);	 Catch:{ Exception -> 0x0019 }
        r4.engineParams = r0;	 Catch:{ Exception -> 0x0019 }
        r0 = r4.engineParams;	 Catch:{ Exception -> 0x0019 }
        r1 = r4.pbeSpec;	 Catch:{ Exception -> 0x0019 }
        r0.init(r1);	 Catch:{ Exception -> 0x0019 }
        goto L_0x00c1;
    L_0x0019:
        r0 = 0;
        return r0;
    L_0x001b:
        r0 = r4.aeadParams;
        if (r0 == 0) goto L_0x0080;
    L_0x001f:
        r0 = r4.baseEngine;
        if (r0 != 0) goto L_0x0050;
    L_0x0023:
        r0 = org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers.id_alg_AEADChaCha20Poly1305;	 Catch:{ Exception -> 0x0045 }
        r0 = r0.getId();	 Catch:{ Exception -> 0x0045 }
        r0 = r4.createParametersInstance(r0);	 Catch:{ Exception -> 0x0045 }
        r4.engineParams = r0;	 Catch:{ Exception -> 0x0045 }
        r0 = r4.engineParams;	 Catch:{ Exception -> 0x0045 }
        r1 = new org.bouncycastle.asn1.DEROctetString;	 Catch:{ Exception -> 0x0045 }
        r2 = r4.aeadParams;	 Catch:{ Exception -> 0x0045 }
        r2 = r2.getNonce();	 Catch:{ Exception -> 0x0045 }
        r1.<init>(r2);	 Catch:{ Exception -> 0x0045 }
        r1 = r1.getEncoded();	 Catch:{ Exception -> 0x0045 }
        r0.init(r1);	 Catch:{ Exception -> 0x0045 }
        goto L_0x00c1;
    L_0x0045:
        r0 = move-exception;
        r1 = new java.lang.RuntimeException;
        r0 = r0.toString();
        r1.<init>(r0);
        throw r1;
    L_0x0050:
        r0 = "GCM";	 Catch:{ Exception -> 0x0075 }
        r0 = r4.createParametersInstance(r0);	 Catch:{ Exception -> 0x0075 }
        r4.engineParams = r0;	 Catch:{ Exception -> 0x0075 }
        r0 = r4.engineParams;	 Catch:{ Exception -> 0x0075 }
        r1 = new org.bouncycastle.asn1.cms.GCMParameters;	 Catch:{ Exception -> 0x0075 }
        r2 = r4.aeadParams;	 Catch:{ Exception -> 0x0075 }
        r2 = r2.getNonce();	 Catch:{ Exception -> 0x0075 }
        r3 = r4.aeadParams;	 Catch:{ Exception -> 0x0075 }
        r3 = r3.getMacSize();	 Catch:{ Exception -> 0x0075 }
        r3 = r3 / 8;	 Catch:{ Exception -> 0x0075 }
        r1.<init>(r2, r3);	 Catch:{ Exception -> 0x0075 }
        r1 = r1.getEncoded();	 Catch:{ Exception -> 0x0075 }
        r0.init(r1);	 Catch:{ Exception -> 0x0075 }
        goto L_0x00c1;
    L_0x0075:
        r0 = move-exception;
        r1 = new java.lang.RuntimeException;
        r0 = r0.toString();
        r1.<init>(r0);
        throw r1;
    L_0x0080:
        r0 = r4.ivParam;
        if (r0 == 0) goto L_0x00c1;
    L_0x0084:
        r0 = r4.cipher;
        r0 = r0.getUnderlyingCipher();
        r0 = r0.getAlgorithmName();
        r1 = 47;
        r2 = r0.indexOf(r1);
        if (r2 < 0) goto L_0x009f;
    L_0x0096:
        r2 = 0;
        r1 = r0.indexOf(r1);
        r0 = r0.substring(r2, r1);
    L_0x009f:
        r0 = r4.createParametersInstance(r0);	 Catch:{ Exception -> 0x00b6 }
        r4.engineParams = r0;	 Catch:{ Exception -> 0x00b6 }
        r0 = r4.engineParams;	 Catch:{ Exception -> 0x00b6 }
        r1 = new javax.crypto.spec.IvParameterSpec;	 Catch:{ Exception -> 0x00b6 }
        r2 = r4.ivParam;	 Catch:{ Exception -> 0x00b6 }
        r2 = r2.getIV();	 Catch:{ Exception -> 0x00b6 }
        r1.<init>(r2);	 Catch:{ Exception -> 0x00b6 }
        r0.init(r1);	 Catch:{ Exception -> 0x00b6 }
        goto L_0x00c1;
    L_0x00b6:
        r0 = move-exception;
        r1 = new java.lang.RuntimeException;
        r0 = r0.toString();
        r1.<init>(r0);
        throw r1;
    L_0x00c1:
        r0 = r4.engineParams;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher.engineGetParameters():java.security.AlgorithmParameters");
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

    protected void engineInit(int r21, java.security.Key r22, java.security.spec.AlgorithmParameterSpec r23, java.security.SecureRandom r24) throws java.security.InvalidKeyException, java.security.InvalidAlgorithmParameterException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r20 = this;
        r1 = r20;
        r0 = r21;
        r2 = r22;
        r3 = r23;
        r4 = r24;
        r5 = 0;
        r1.pbeSpec = r5;
        r1.pbeAlgorithm = r5;
        r1.engineParams = r5;
        r1.aeadParams = r5;
        r6 = r2 instanceof javax.crypto.SecretKey;
        if (r6 != 0) goto L_0x0039;
    L_0x0017:
        r0 = new java.security.InvalidKeyException;
        r3 = new java.lang.StringBuilder;
        r3.<init>();
        r4 = "Key for algorithm ";
        r3.append(r4);
        if (r2 == 0) goto L_0x0029;
    L_0x0025:
        r5 = r22.getAlgorithm();
    L_0x0029:
        r3.append(r5);
        r2 = " not suitable for symmetric enryption.";
        r3.append(r2);
        r2 = r3.toString();
        r0.<init>(r2);
        throw r0;
    L_0x0039:
        r6 = "RC5-64";
        if (r3 != 0) goto L_0x0054;
    L_0x003d:
        r7 = r1.baseEngine;
        if (r7 == 0) goto L_0x0054;
    L_0x0041:
        r7 = r7.getAlgorithmName();
        r7 = r7.startsWith(r6);
        if (r7 != 0) goto L_0x004c;
    L_0x004b:
        goto L_0x0054;
    L_0x004c:
        r0 = new java.security.InvalidAlgorithmParameterException;
        r2 = "RC5 requires an RC5ParametersSpec to be passed in.";
        r0.<init>(r2);
        throw r0;
    L_0x0054:
        r7 = r1.scheme;
        r8 = 4;
        r9 = "Algorithm requires a PBE key";
        r10 = 2;
        r11 = 1;
        if (r7 == r10) goto L_0x0169;
    L_0x005d:
        r12 = r2 instanceof org.bouncycastle.jcajce.PKCS12Key;
        if (r12 == 0) goto L_0x0063;
    L_0x0061:
        goto L_0x0169;
    L_0x0063:
        r12 = r2 instanceof org.bouncycastle.jcajce.PBKDF1Key;
        if (r12 == 0) goto L_0x00b5;
    L_0x0067:
        r5 = r2;
        r5 = (org.bouncycastle.jcajce.PBKDF1Key) r5;
        r7 = r3 instanceof javax.crypto.spec.PBEParameterSpec;
        if (r7 == 0) goto L_0x0073;
    L_0x006e:
        r7 = r3;
        r7 = (javax.crypto.spec.PBEParameterSpec) r7;
        r1.pbeSpec = r7;
    L_0x0073:
        r7 = r5 instanceof org.bouncycastle.jcajce.PBKDF1KeyWithParameters;
        if (r7 == 0) goto L_0x008d;
    L_0x0077:
        r7 = r1.pbeSpec;
        if (r7 != 0) goto L_0x008d;
    L_0x007b:
        r7 = new javax.crypto.spec.PBEParameterSpec;
        r9 = r5;
        r9 = (org.bouncycastle.jcajce.PBKDF1KeyWithParameters) r9;
        r12 = r9.getSalt();
        r9 = r9.getIterationCount();
        r7.<init>(r12, r9);
        r1.pbeSpec = r7;
    L_0x008d:
        r13 = r5.getEncoded();
        r14 = 0;
        r15 = r1.digest;
        r5 = r1.keySizeInBits;
        r7 = r1.ivLength;
        r17 = r7 * 8;
        r7 = r1.pbeSpec;
        r9 = r1.cipher;
        r19 = r9.getAlgorithmName();
        r16 = r5;
        r18 = r7;
        r5 = org.bouncycastle.jcajce.provider.symmetric.util.PBE.Util.makePBEParameters(r13, r14, r15, r16, r17, r18, r19);
        r7 = r5 instanceof org.bouncycastle.crypto.params.ParametersWithIV;
        if (r7 == 0) goto L_0x0203;
    L_0x00ae:
        r7 = r5;
        r7 = (org.bouncycastle.crypto.params.ParametersWithIV) r7;
        r1.ivParam = r7;
        goto L_0x0203;
    L_0x00b5:
        r12 = r2 instanceof org.bouncycastle.jcajce.provider.symmetric.util.BCPBEKey;
        if (r12 == 0) goto L_0x0104;
    L_0x00b9:
        r5 = r2;
        r5 = (org.bouncycastle.jcajce.provider.symmetric.util.BCPBEKey) r5;
        r7 = r5.getOID();
        if (r7 == 0) goto L_0x00cb;
    L_0x00c2:
        r7 = r5.getOID();
        r7 = r7.getId();
        goto L_0x00cf;
    L_0x00cb:
        r7 = r5.getAlgorithm();
    L_0x00cf:
        r1.pbeAlgorithm = r7;
        r7 = r5.getParam();
        if (r7 == 0) goto L_0x00e0;
    L_0x00d7:
        r5 = r5.getParam();
        r5 = r1.adjustParameters(r3, r5);
        goto L_0x00f7;
    L_0x00e0:
        r7 = r3 instanceof javax.crypto.spec.PBEParameterSpec;
        if (r7 == 0) goto L_0x00fc;
    L_0x00e4:
        r7 = r3;
        r7 = (javax.crypto.spec.PBEParameterSpec) r7;
        r1.pbeSpec = r7;
        r7 = r1.cipher;
        r7 = r7.getUnderlyingCipher();
        r7 = r7.getAlgorithmName();
        r5 = org.bouncycastle.jcajce.provider.symmetric.util.PBE.Util.makePBEParameters(r5, r3, r7);
    L_0x00f7:
        r7 = r5 instanceof org.bouncycastle.crypto.params.ParametersWithIV;
        if (r7 == 0) goto L_0x0203;
    L_0x00fb:
        goto L_0x00ae;
    L_0x00fc:
        r0 = new java.security.InvalidAlgorithmParameterException;
        r2 = "PBE requires PBE parameters to be set.";
        r0.<init>(r2);
        throw r0;
    L_0x0104:
        r12 = r2 instanceof javax.crypto.interfaces.PBEKey;
        if (r12 == 0) goto L_0x014b;
    L_0x0108:
        r5 = r2;
        r5 = (javax.crypto.interfaces.PBEKey) r5;
        r7 = r3;
        r7 = (javax.crypto.spec.PBEParameterSpec) r7;
        r1.pbeSpec = r7;
        r7 = r5 instanceof org.bouncycastle.jcajce.PKCS12KeyWithParameters;
        if (r7 == 0) goto L_0x0127;
    L_0x0114:
        r7 = r1.pbeSpec;
        if (r7 != 0) goto L_0x0127;
    L_0x0118:
        r7 = new javax.crypto.spec.PBEParameterSpec;
        r9 = r5.getSalt();
        r12 = r5.getIterationCount();
        r7.<init>(r9, r12);
        r1.pbeSpec = r7;
    L_0x0127:
        r13 = r5.getEncoded();
        r14 = r1.scheme;
        r15 = r1.digest;
        r5 = r1.keySizeInBits;
        r7 = r1.ivLength;
        r17 = r7 * 8;
        r7 = r1.pbeSpec;
        r9 = r1.cipher;
        r19 = r9.getAlgorithmName();
        r16 = r5;
        r18 = r7;
        r5 = org.bouncycastle.jcajce.provider.symmetric.util.PBE.Util.makePBEParameters(r13, r14, r15, r16, r17, r18, r19);
        r7 = r5 instanceof org.bouncycastle.crypto.params.ParametersWithIV;
        if (r7 == 0) goto L_0x0203;
    L_0x0149:
        goto L_0x00ae;
    L_0x014b:
        r12 = r2 instanceof org.bouncycastle.jcajce.spec.RepeatedSecretKeySpec;
        if (r12 != 0) goto L_0x0203;
    L_0x014f:
        if (r7 == 0) goto L_0x0163;
    L_0x0151:
        if (r7 == r8) goto L_0x0163;
    L_0x0153:
        if (r7 == r11) goto L_0x0163;
    L_0x0155:
        r5 = 5;
        if (r7 == r5) goto L_0x0163;
    L_0x0158:
        r5 = new org.bouncycastle.crypto.params.KeyParameter;
        r7 = r22.getEncoded();
        r5.<init>(r7);
        goto L_0x0203;
    L_0x0163:
        r0 = new java.security.InvalidKeyException;
        r0.<init>(r9);
        throw r0;
    L_0x0169:
        r5 = r2;	 Catch:{ Exception -> 0x0506 }
        r5 = (javax.crypto.SecretKey) r5;	 Catch:{ Exception -> 0x0506 }
        r7 = r3 instanceof javax.crypto.spec.PBEParameterSpec;
        if (r7 == 0) goto L_0x0175;
    L_0x0170:
        r7 = r3;
        r7 = (javax.crypto.spec.PBEParameterSpec) r7;
        r1.pbeSpec = r7;
    L_0x0175:
        r7 = r5 instanceof javax.crypto.interfaces.PBEKey;
        if (r7 == 0) goto L_0x019e;
    L_0x0179:
        r12 = r1.pbeSpec;
        if (r12 != 0) goto L_0x019e;
    L_0x017d:
        r12 = r5;
        r12 = (javax.crypto.interfaces.PBEKey) r12;
        r13 = r12.getSalt();
        if (r13 == 0) goto L_0x0196;
    L_0x0186:
        r13 = new javax.crypto.spec.PBEParameterSpec;
        r14 = r12.getSalt();
        r12 = r12.getIterationCount();
        r13.<init>(r14, r12);
        r1.pbeSpec = r13;
        goto L_0x019e;
    L_0x0196:
        r0 = new java.security.InvalidAlgorithmParameterException;
        r2 = "PBEKey requires parameters to specify salt";
        r0.<init>(r2);
        throw r0;
    L_0x019e:
        r12 = r1.pbeSpec;
        if (r12 != 0) goto L_0x01ab;
    L_0x01a2:
        if (r7 == 0) goto L_0x01a5;
    L_0x01a4:
        goto L_0x01ab;
    L_0x01a5:
        r0 = new java.security.InvalidKeyException;
        r0.<init>(r9);
        throw r0;
    L_0x01ab:
        r7 = r2 instanceof org.bouncycastle.jcajce.provider.symmetric.util.BCPBEKey;
        if (r7 == 0) goto L_0x01e2;
    L_0x01af:
        r7 = r2;
        r7 = (org.bouncycastle.jcajce.provider.symmetric.util.BCPBEKey) r7;
        r7 = r7.getParam();
        r9 = r7 instanceof org.bouncycastle.crypto.params.ParametersWithIV;
        if (r9 == 0) goto L_0x01bb;
    L_0x01ba:
        goto L_0x01d8;
    L_0x01bb:
        if (r7 != 0) goto L_0x01da;
    L_0x01bd:
        r12 = r5.getEncoded();
        r13 = 2;
        r14 = r1.digest;
        r15 = r1.keySizeInBits;
        r5 = r1.ivLength;
        r16 = r5 * 8;
        r5 = r1.pbeSpec;
        r7 = r1.cipher;
        r18 = r7.getAlgorithmName();
        r17 = r5;
        r7 = org.bouncycastle.jcajce.provider.symmetric.util.PBE.Util.makePBEParameters(r12, r13, r14, r15, r16, r17, r18);
    L_0x01d8:
        r5 = r7;
        goto L_0x01fd;
    L_0x01da:
        r0 = new java.security.InvalidKeyException;
        r2 = "Algorithm requires a PBE key suitable for PKCS12";
        r0.<init>(r2);
        throw r0;
    L_0x01e2:
        r12 = r5.getEncoded();
        r13 = 2;
        r14 = r1.digest;
        r15 = r1.keySizeInBits;
        r5 = r1.ivLength;
        r16 = r5 * 8;
        r5 = r1.pbeSpec;
        r7 = r1.cipher;
        r18 = r7.getAlgorithmName();
        r17 = r5;
        r5 = org.bouncycastle.jcajce.provider.symmetric.util.PBE.Util.makePBEParameters(r12, r13, r14, r15, r16, r17, r18);
    L_0x01fd:
        r7 = r5 instanceof org.bouncycastle.crypto.params.ParametersWithIV;
        if (r7 == 0) goto L_0x0203;
    L_0x0201:
        goto L_0x00ae;
    L_0x0203:
        r7 = r3 instanceof org.bouncycastle.jcajce.spec.AEADParameterSpec;
        if (r7 == 0) goto L_0x0246;
    L_0x0207:
        r2 = r1.modeName;
        r2 = r1.isAEADModeName(r2);
        if (r2 != 0) goto L_0x021e;
    L_0x020f:
        r2 = r1.cipher;
        r2 = r2 instanceof org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher$AEADGenericBlockCipher;
        if (r2 == 0) goto L_0x0216;
    L_0x0215:
        goto L_0x021e;
    L_0x0216:
        r0 = new java.security.InvalidAlgorithmParameterException;
        r2 = "AEADParameterSpec can only be used with AEAD modes.";
        r0.<init>(r2);
        throw r0;
    L_0x021e:
        r2 = r3;
        r2 = (org.bouncycastle.jcajce.spec.AEADParameterSpec) r2;
        r3 = r5 instanceof org.bouncycastle.crypto.params.ParametersWithIV;
        if (r3 == 0) goto L_0x022e;
    L_0x0225:
        r5 = (org.bouncycastle.crypto.params.ParametersWithIV) r5;
        r3 = r5.getParameters();
        r3 = (org.bouncycastle.crypto.params.KeyParameter) r3;
        goto L_0x0231;
    L_0x022e:
        r3 = r5;
        r3 = (org.bouncycastle.crypto.params.KeyParameter) r3;
    L_0x0231:
        r5 = new org.bouncycastle.crypto.params.AEADParameters;
        r6 = r2.getMacSizeInBits();
        r7 = r2.getNonce();
        r2 = r2.getAssociatedData();
        r5.<init>(r3, r6, r7, r2);
    L_0x0242:
        r1.aeadParams = r5;
        goto L_0x043d;
    L_0x0246:
        r7 = r3 instanceof javax.crypto.spec.IvParameterSpec;
        if (r7 == 0) goto L_0x02bb;
    L_0x024a:
        r2 = r1.ivLength;
        if (r2 == 0) goto L_0x02a5;
    L_0x024e:
        r2 = r3;
        r2 = (javax.crypto.spec.IvParameterSpec) r2;
        r3 = r2.getIV();
        r3 = r3.length;
        r6 = r1.ivLength;
        if (r3 == r6) goto L_0x0283;
    L_0x025a:
        r3 = r1.cipher;
        r3 = r3 instanceof org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher$AEADGenericBlockCipher;
        if (r3 != 0) goto L_0x0283;
    L_0x0260:
        r3 = r1.fixedIv;
        if (r3 != 0) goto L_0x0265;
    L_0x0264:
        goto L_0x0283;
    L_0x0265:
        r0 = new java.security.InvalidAlgorithmParameterException;
        r2 = new java.lang.StringBuilder;
        r2.<init>();
        r3 = "IV must be ";
        r2.append(r3);
        r3 = r1.ivLength;
        r2.append(r3);
        r3 = " bytes long.";
        r2.append(r3);
        r2 = r2.toString();
        r0.<init>(r2);
        throw r0;
    L_0x0283:
        r3 = r5 instanceof org.bouncycastle.crypto.params.ParametersWithIV;
        if (r3 == 0) goto L_0x0297;
    L_0x0287:
        r3 = new org.bouncycastle.crypto.params.ParametersWithIV;
        r5 = (org.bouncycastle.crypto.params.ParametersWithIV) r5;
        r5 = r5.getParameters();
        r2 = r2.getIV();
        r3.<init>(r5, r2);
        goto L_0x02a0;
    L_0x0297:
        r3 = new org.bouncycastle.crypto.params.ParametersWithIV;
        r2 = r2.getIV();
        r3.<init>(r5, r2);
    L_0x02a0:
        r5 = r3;
        r1.ivParam = r5;
        goto L_0x043d;
    L_0x02a5:
        r2 = r1.modeName;
        if (r2 == 0) goto L_0x043d;
    L_0x02a9:
        r3 = "ECB";
        r2 = r2.equals(r3);
        if (r2 != 0) goto L_0x02b3;
    L_0x02b1:
        goto L_0x043d;
    L_0x02b3:
        r0 = new java.security.InvalidAlgorithmParameterException;
        r2 = "ECB mode does not use an IV";
        r0.<init>(r2);
        throw r0;
    L_0x02bb:
        r7 = r3 instanceof org.bouncycastle.jcajce.spec.GOST28147ParameterSpec;
        if (r7 == 0) goto L_0x02ff;
    L_0x02bf:
        r3 = (org.bouncycastle.jcajce.spec.GOST28147ParameterSpec) r3;
        r5 = new org.bouncycastle.crypto.params.ParametersWithSBox;
        r6 = new org.bouncycastle.crypto.params.KeyParameter;
        r2 = r22.getEncoded();
        r6.<init>(r2);
        r2 = r3.getSbox();
        r5.<init>(r6, r2);
        r2 = r3.getIV();
        if (r2 == 0) goto L_0x043d;
    L_0x02d9:
        r2 = r1.ivLength;
        if (r2 == 0) goto L_0x043d;
    L_0x02dd:
        r2 = r5 instanceof org.bouncycastle.crypto.params.ParametersWithIV;
        if (r2 == 0) goto L_0x02f1;
    L_0x02e1:
        r2 = new org.bouncycastle.crypto.params.ParametersWithIV;
        r5 = (org.bouncycastle.crypto.params.ParametersWithIV) r5;
        r5 = r5.getParameters();
        r3 = r3.getIV();
        r2.<init>(r5, r3);
        goto L_0x02fa;
    L_0x02f1:
        r2 = new org.bouncycastle.crypto.params.ParametersWithIV;
        r3 = r3.getIV();
        r2.<init>(r5, r3);
    L_0x02fa:
        r1.ivParam = r2;
        r5 = r2;
        goto L_0x043d;
    L_0x02ff:
        r7 = r3 instanceof javax.crypto.spec.RC2ParameterSpec;
        if (r7 == 0) goto L_0x033a;
    L_0x0303:
        r3 = (javax.crypto.spec.RC2ParameterSpec) r3;
        r5 = new org.bouncycastle.crypto.params.RC2Parameters;
        r2 = r22.getEncoded();
        r6 = r3.getEffectiveKeyBits();
        r5.<init>(r2, r6);
        r2 = r3.getIV();
        if (r2 == 0) goto L_0x043d;
    L_0x0318:
        r2 = r1.ivLength;
        if (r2 == 0) goto L_0x043d;
    L_0x031c:
        r2 = r5 instanceof org.bouncycastle.crypto.params.ParametersWithIV;
        if (r2 == 0) goto L_0x0330;
    L_0x0320:
        r2 = new org.bouncycastle.crypto.params.ParametersWithIV;
        r5 = (org.bouncycastle.crypto.params.ParametersWithIV) r5;
        r5 = r5.getParameters();
        r3 = r3.getIV();
        r2.<init>(r5, r3);
        goto L_0x02fa;
    L_0x0330:
        r2 = new org.bouncycastle.crypto.params.ParametersWithIV;
        r3 = r3.getIV();
        r2.<init>(r5, r3);
        goto L_0x02fa;
    L_0x033a:
        r7 = r3 instanceof javax.crypto.spec.RC5ParameterSpec;
        if (r7 == 0) goto L_0x03f7;
    L_0x033e:
        r3 = (javax.crypto.spec.RC5ParameterSpec) r3;
        r5 = new org.bouncycastle.crypto.params.RC5Parameters;
        r2 = r22.getEncoded();
        r7 = r3.getRounds();
        r5.<init>(r2, r7);
        r2 = r1.baseEngine;
        r2 = r2.getAlgorithmName();
        r7 = "RC5";
        r2 = r2.startsWith(r7);
        if (r2 == 0) goto L_0x03ef;
    L_0x035b:
        r2 = r1.baseEngine;
        r2 = r2.getAlgorithmName();
        r7 = "RC5-32";
        r2 = r2.equals(r7);
        r7 = ".";
        if (r2 == 0) goto L_0x0392;
    L_0x036b:
        r2 = r3.getWordSize();
        r6 = 32;
        if (r2 != r6) goto L_0x0374;
    L_0x0373:
        goto L_0x03c5;
    L_0x0374:
        r0 = new java.security.InvalidAlgorithmParameterException;
        r2 = new java.lang.StringBuilder;
        r2.<init>();
        r4 = "RC5 already set up for a word size of 32 not ";
        r2.append(r4);
        r3 = r3.getWordSize();
        r2.append(r3);
        r2.append(r7);
        r2 = r2.toString();
        r0.<init>(r2);
        throw r0;
    L_0x0392:
        r2 = r1.baseEngine;
        r2 = r2.getAlgorithmName();
        r2 = r2.equals(r6);
        if (r2 == 0) goto L_0x03c5;
    L_0x039e:
        r2 = r3.getWordSize();
        r6 = 64;
        if (r2 != r6) goto L_0x03a7;
    L_0x03a6:
        goto L_0x03c5;
    L_0x03a7:
        r0 = new java.security.InvalidAlgorithmParameterException;
        r2 = new java.lang.StringBuilder;
        r2.<init>();
        r4 = "RC5 already set up for a word size of 64 not ";
        r2.append(r4);
        r3 = r3.getWordSize();
        r2.append(r3);
        r2.append(r7);
        r2 = r2.toString();
        r0.<init>(r2);
        throw r0;
    L_0x03c5:
        r2 = r3.getIV();
        if (r2 == 0) goto L_0x043d;
    L_0x03cb:
        r2 = r1.ivLength;
        if (r2 == 0) goto L_0x043d;
    L_0x03cf:
        r2 = r5 instanceof org.bouncycastle.crypto.params.ParametersWithIV;
        if (r2 == 0) goto L_0x03e4;
    L_0x03d3:
        r2 = new org.bouncycastle.crypto.params.ParametersWithIV;
        r5 = (org.bouncycastle.crypto.params.ParametersWithIV) r5;
        r5 = r5.getParameters();
        r3 = r3.getIV();
        r2.<init>(r5, r3);
        goto L_0x02fa;
    L_0x03e4:
        r2 = new org.bouncycastle.crypto.params.ParametersWithIV;
        r3 = r3.getIV();
        r2.<init>(r5, r3);
        goto L_0x02fa;
    L_0x03ef:
        r0 = new java.security.InvalidAlgorithmParameterException;
        r2 = "RC5 parameters passed to a cipher that is not RC5.";
        r0.<init>(r2);
        throw r0;
    L_0x03f7:
        r2 = gcmSpecClass;
        if (r2 == 0) goto L_0x042e;
    L_0x03fb:
        r2 = r2.isInstance(r3);
        if (r2 == 0) goto L_0x042e;
    L_0x0401:
        r2 = r1.modeName;
        r2 = r1.isAEADModeName(r2);
        if (r2 != 0) goto L_0x0418;
    L_0x0409:
        r2 = r1.cipher;
        r2 = r2 instanceof org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher$AEADGenericBlockCipher;
        if (r2 == 0) goto L_0x0410;
    L_0x040f:
        goto L_0x0418;
    L_0x0410:
        r0 = new java.security.InvalidAlgorithmParameterException;
        r2 = "GCMParameterSpec can only be used with AEAD modes.";
        r0.<init>(r2);
        throw r0;
    L_0x0418:
        r2 = r5 instanceof org.bouncycastle.crypto.params.ParametersWithIV;
        if (r2 == 0) goto L_0x0425;
    L_0x041c:
        r5 = (org.bouncycastle.crypto.params.ParametersWithIV) r5;
        r2 = r5.getParameters();
        r2 = (org.bouncycastle.crypto.params.KeyParameter) r2;
        goto L_0x0428;
    L_0x0425:
        r2 = r5;
        r2 = (org.bouncycastle.crypto.params.KeyParameter) r2;
    L_0x0428:
        r5 = org.bouncycastle.jcajce.provider.symmetric.util.GcmSpecUtil.extractAeadParameters(r2, r3);
        goto L_0x0242;
    L_0x042e:
        if (r3 == 0) goto L_0x043d;
    L_0x0430:
        r2 = r3 instanceof javax.crypto.spec.PBEParameterSpec;
        if (r2 == 0) goto L_0x0435;
    L_0x0434:
        goto L_0x043d;
    L_0x0435:
        r0 = new java.security.InvalidAlgorithmParameterException;
        r2 = "unknown parameter type.";
        r0.<init>(r2);
        throw r0;
    L_0x043d:
        r2 = r1.ivLength;
        r3 = 3;
        if (r2 == 0) goto L_0x0481;
    L_0x0442:
        r2 = r5 instanceof org.bouncycastle.crypto.params.ParametersWithIV;
        if (r2 != 0) goto L_0x0481;
    L_0x0446:
        r2 = r5 instanceof org.bouncycastle.crypto.params.AEADParameters;
        if (r2 != 0) goto L_0x0481;
    L_0x044a:
        if (r4 != 0) goto L_0x0451;
    L_0x044c:
        r2 = org.bouncycastle.crypto.CryptoServicesRegistrar.getSecureRandom();
        goto L_0x0452;
    L_0x0451:
        r2 = r4;
    L_0x0452:
        if (r0 == r11) goto L_0x0472;
    L_0x0454:
        if (r0 != r3) goto L_0x0457;
    L_0x0456:
        goto L_0x0472;
    L_0x0457:
        r2 = r1.cipher;
        r2 = r2.getUnderlyingCipher();
        r2 = r2.getAlgorithmName();
        r6 = "PGPCFB";
        r2 = r2.indexOf(r6);
        if (r2 < 0) goto L_0x046a;
    L_0x0469:
        goto L_0x0481;
    L_0x046a:
        r0 = new java.security.InvalidAlgorithmParameterException;
        r2 = "no IV set when one expected";
        r0.<init>(r2);
        throw r0;
    L_0x0472:
        r6 = r1.ivLength;
        r6 = new byte[r6];
        r2.nextBytes(r6);
        r2 = new org.bouncycastle.crypto.params.ParametersWithIV;
        r2.<init>(r5, r6);
        r1.ivParam = r2;
        goto L_0x0482;
    L_0x0481:
        r2 = r5;
    L_0x0482:
        if (r4 == 0) goto L_0x048e;
    L_0x0484:
        r5 = r1.padded;
        if (r5 == 0) goto L_0x048e;
    L_0x0488:
        r5 = new org.bouncycastle.crypto.params.ParametersWithRandom;
        r5.<init>(r2, r4);
        r2 = r5;
    L_0x048e:
        if (r0 == r11) goto L_0x04be;
    L_0x0490:
        if (r0 == r10) goto L_0x04b7;
    L_0x0492:
        if (r0 == r3) goto L_0x04be;
    L_0x0494:
        if (r0 != r8) goto L_0x0497;
    L_0x0496:
        goto L_0x04b7;
    L_0x0497:
        r2 = new java.security.InvalidParameterException;	 Catch:{ IllegalArgumentException -> 0x04b5, Exception -> 0x04b3 }
        r3 = new java.lang.StringBuilder;	 Catch:{ IllegalArgumentException -> 0x04b5, Exception -> 0x04b3 }
        r3.<init>();	 Catch:{ IllegalArgumentException -> 0x04b5, Exception -> 0x04b3 }
        r4 = "unknown opmode ";	 Catch:{ IllegalArgumentException -> 0x04b5, Exception -> 0x04b3 }
        r3.append(r4);	 Catch:{ IllegalArgumentException -> 0x04b5, Exception -> 0x04b3 }
        r3.append(r0);	 Catch:{ IllegalArgumentException -> 0x04b5, Exception -> 0x04b3 }
        r0 = " passed";	 Catch:{ IllegalArgumentException -> 0x04b5, Exception -> 0x04b3 }
        r3.append(r0);	 Catch:{ IllegalArgumentException -> 0x04b5, Exception -> 0x04b3 }
        r0 = r3.toString();	 Catch:{ IllegalArgumentException -> 0x04b5, Exception -> 0x04b3 }
        r2.<init>(r0);	 Catch:{ IllegalArgumentException -> 0x04b5, Exception -> 0x04b3 }
        throw r2;	 Catch:{ IllegalArgumentException -> 0x04b5, Exception -> 0x04b3 }
    L_0x04b3:
        r0 = move-exception;	 Catch:{ IllegalArgumentException -> 0x04b5, Exception -> 0x04b3 }
        goto L_0x04f2;	 Catch:{ IllegalArgumentException -> 0x04b5, Exception -> 0x04b3 }
    L_0x04b5:
        r0 = move-exception;	 Catch:{ IllegalArgumentException -> 0x04b5, Exception -> 0x04b3 }
        goto L_0x04fc;	 Catch:{ IllegalArgumentException -> 0x04b5, Exception -> 0x04b3 }
    L_0x04b7:
        r0 = r1.cipher;	 Catch:{ IllegalArgumentException -> 0x04b5, Exception -> 0x04b3 }
        r3 = 0;	 Catch:{ IllegalArgumentException -> 0x04b5, Exception -> 0x04b3 }
        r0.init(r3, r2);	 Catch:{ IllegalArgumentException -> 0x04b5, Exception -> 0x04b3 }
        goto L_0x04c3;	 Catch:{ IllegalArgumentException -> 0x04b5, Exception -> 0x04b3 }
    L_0x04be:
        r0 = r1.cipher;	 Catch:{ IllegalArgumentException -> 0x04b5, Exception -> 0x04b3 }
        r0.init(r11, r2);	 Catch:{ IllegalArgumentException -> 0x04b5, Exception -> 0x04b3 }
    L_0x04c3:
        r0 = r1.cipher;	 Catch:{ IllegalArgumentException -> 0x04b5, Exception -> 0x04b3 }
        r0 = r0 instanceof org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher$AEADGenericBlockCipher;	 Catch:{ IllegalArgumentException -> 0x04b5, Exception -> 0x04b3 }
        if (r0 == 0) goto L_0x04f1;	 Catch:{ IllegalArgumentException -> 0x04b5, Exception -> 0x04b3 }
    L_0x04c9:
        r0 = r1.aeadParams;	 Catch:{ IllegalArgumentException -> 0x04b5, Exception -> 0x04b3 }
        if (r0 != 0) goto L_0x04f1;	 Catch:{ IllegalArgumentException -> 0x04b5, Exception -> 0x04b3 }
    L_0x04cd:
        r0 = r1.cipher;	 Catch:{ IllegalArgumentException -> 0x04b5, Exception -> 0x04b3 }
        r0 = (org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher$AEADGenericBlockCipher) r0;	 Catch:{ IllegalArgumentException -> 0x04b5, Exception -> 0x04b3 }
        r0 = org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher$AEADGenericBlockCipher.access$000(r0);	 Catch:{ IllegalArgumentException -> 0x04b5, Exception -> 0x04b3 }
        r2 = new org.bouncycastle.crypto.params.AEADParameters;	 Catch:{ IllegalArgumentException -> 0x04b5, Exception -> 0x04b3 }
        r3 = r1.ivParam;	 Catch:{ IllegalArgumentException -> 0x04b5, Exception -> 0x04b3 }
        r3 = r3.getParameters();	 Catch:{ IllegalArgumentException -> 0x04b5, Exception -> 0x04b3 }
        r3 = (org.bouncycastle.crypto.params.KeyParameter) r3;	 Catch:{ IllegalArgumentException -> 0x04b5, Exception -> 0x04b3 }
        r0 = r0.getMac();	 Catch:{ IllegalArgumentException -> 0x04b5, Exception -> 0x04b3 }
        r0 = r0.length;	 Catch:{ IllegalArgumentException -> 0x04b5, Exception -> 0x04b3 }
        r0 = r0 * 8;	 Catch:{ IllegalArgumentException -> 0x04b5, Exception -> 0x04b3 }
        r4 = r1.ivParam;	 Catch:{ IllegalArgumentException -> 0x04b5, Exception -> 0x04b3 }
        r4 = r4.getIV();	 Catch:{ IllegalArgumentException -> 0x04b5, Exception -> 0x04b3 }
        r2.<init>(r3, r0, r4);	 Catch:{ IllegalArgumentException -> 0x04b5, Exception -> 0x04b3 }
        r1.aeadParams = r2;	 Catch:{ IllegalArgumentException -> 0x04b5, Exception -> 0x04b3 }
    L_0x04f1:
        return;
    L_0x04f2:
        r2 = new org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher$InvalidKeyOrParametersException;
        r3 = r0.getMessage();
        r2.<init>(r3, r0);
        throw r2;
    L_0x04fc:
        r2 = new java.security.InvalidAlgorithmParameterException;
        r3 = r0.getMessage();
        r2.<init>(r3, r0);
        throw r2;
    L_0x0506:
        r0 = new java.security.InvalidKeyException;
        r2 = "PKCS12 requires a SecretKey/PBEKey";
        r0.<init>(r2);
        goto L_0x050f;
    L_0x050e:
        throw r0;
    L_0x050f:
        goto L_0x050e;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher.engineInit(int, java.security.Key, java.security.spec.AlgorithmParameterSpec, java.security.SecureRandom):void");
    }

    protected void engineSetMode(String str) throws NoSuchAlgorithmException {
        if (this.baseEngine != null) {
            BaseBlockCipher$GenericBlockCipher baseBlockCipher$BufferedGenericBlockCipher;
            this.modeName = Strings.toUpperCase(str);
            if (this.modeName.equals("ECB")) {
                this.ivLength = 0;
                baseBlockCipher$BufferedGenericBlockCipher = new BaseBlockCipher$BufferedGenericBlockCipher(this.baseEngine);
            } else if (this.modeName.equals("CBC")) {
                this.ivLength = this.baseEngine.getBlockSize();
                baseBlockCipher$BufferedGenericBlockCipher = new BaseBlockCipher$BufferedGenericBlockCipher(new CBCBlockCipher(this.baseEngine));
            } else {
                BaseBlockCipher$GenericBlockCipher baseBlockCipher$BufferedGenericBlockCipher2;
                BlockCipher blockCipher;
                if (this.modeName.startsWith("OFB")) {
                    this.ivLength = this.baseEngine.getBlockSize();
                    if (this.modeName.length() != 3) {
                        baseBlockCipher$BufferedGenericBlockCipher2 = new BaseBlockCipher$BufferedGenericBlockCipher(new OFBBlockCipher(this.baseEngine, Integer.parseInt(this.modeName.substring(3))));
                    } else {
                        blockCipher = this.baseEngine;
                        baseBlockCipher$BufferedGenericBlockCipher = new BaseBlockCipher$BufferedGenericBlockCipher(new OFBBlockCipher(blockCipher, blockCipher.getBlockSize() * 8));
                    }
                } else if (this.modeName.startsWith("CFB")) {
                    this.ivLength = this.baseEngine.getBlockSize();
                    if (this.modeName.length() != 3) {
                        baseBlockCipher$BufferedGenericBlockCipher2 = new BaseBlockCipher$BufferedGenericBlockCipher(new CFBBlockCipher(this.baseEngine, Integer.parseInt(this.modeName.substring(3))));
                    } else {
                        blockCipher = this.baseEngine;
                        baseBlockCipher$BufferedGenericBlockCipher = new BaseBlockCipher$BufferedGenericBlockCipher(new CFBBlockCipher(blockCipher, blockCipher.getBlockSize() * 8));
                    }
                } else if (this.modeName.startsWith("PGPCFB")) {
                    boolean equals = this.modeName.equals("PGPCFBWITHIV");
                    if (!equals) {
                        if (this.modeName.length() != 6) {
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("no mode support for ");
                            stringBuilder.append(this.modeName);
                            throw new NoSuchAlgorithmException(stringBuilder.toString());
                        }
                    }
                    this.ivLength = this.baseEngine.getBlockSize();
                    baseBlockCipher$BufferedGenericBlockCipher2 = new BaseBlockCipher$BufferedGenericBlockCipher(new PGPCFBBlockCipher(this.baseEngine, equals));
                } else if (this.modeName.equals("OPENPGPCFB")) {
                    this.ivLength = 0;
                    baseBlockCipher$BufferedGenericBlockCipher = new BaseBlockCipher$BufferedGenericBlockCipher(new OpenPGPCFBBlockCipher(this.baseEngine));
                } else if (this.modeName.equals("SIC")) {
                    this.ivLength = this.baseEngine.getBlockSize();
                    if (this.ivLength >= 16) {
                        this.fixedIv = false;
                        baseBlockCipher$BufferedGenericBlockCipher = new BaseBlockCipher$BufferedGenericBlockCipher(new BufferedBlockCipher(new SICBlockCipher(this.baseEngine)));
                    } else {
                        throw new IllegalArgumentException("Warning: SIC-Mode can become a twotime-pad if the blocksize of the cipher is too small. Use a cipher with a block size of at least 128 bits (e.g. AES)");
                    }
                } else if (this.modeName.equals("CTR")) {
                    this.ivLength = this.baseEngine.getBlockSize();
                    this.fixedIv = false;
                    r5 = this.baseEngine;
                    baseBlockCipher$BufferedGenericBlockCipher2 = r5 instanceof DSTU7624Engine ? new BaseBlockCipher$BufferedGenericBlockCipher(new BufferedBlockCipher(new KCTRBlockCipher(r5))) : new BaseBlockCipher$BufferedGenericBlockCipher(new BufferedBlockCipher(new SICBlockCipher(r5)));
                } else if (this.modeName.equals("GOFB")) {
                    this.ivLength = this.baseEngine.getBlockSize();
                    baseBlockCipher$BufferedGenericBlockCipher = new BaseBlockCipher$BufferedGenericBlockCipher(new BufferedBlockCipher(new GOFBBlockCipher(this.baseEngine)));
                } else if (this.modeName.equals("GCFB")) {
                    this.ivLength = this.baseEngine.getBlockSize();
                    baseBlockCipher$BufferedGenericBlockCipher = new BaseBlockCipher$BufferedGenericBlockCipher(new BufferedBlockCipher(new GCFBBlockCipher(this.baseEngine)));
                } else if (this.modeName.equals("CTS")) {
                    this.ivLength = this.baseEngine.getBlockSize();
                    baseBlockCipher$BufferedGenericBlockCipher = new BaseBlockCipher$BufferedGenericBlockCipher(new CTSBlockCipher(new CBCBlockCipher(this.baseEngine)));
                } else if (this.modeName.equals("CCM")) {
                    this.ivLength = 12;
                    r5 = this.baseEngine;
                    baseBlockCipher$BufferedGenericBlockCipher2 = r5 instanceof DSTU7624Engine ? new BaseBlockCipher$AEADGenericBlockCipher(new KCCMBlockCipher(r5)) : new BaseBlockCipher$AEADGenericBlockCipher(new CCMBlockCipher(r5));
                } else {
                    String str2 = "can't support mode ";
                    StringBuilder stringBuilder2;
                    if (this.modeName.equals("OCB")) {
                        BlockCipherProvider blockCipherProvider = this.engineProvider;
                        if (blockCipherProvider != null) {
                            this.ivLength = 15;
                            baseBlockCipher$BufferedGenericBlockCipher = new BaseBlockCipher$AEADGenericBlockCipher(new OCBBlockCipher(this.baseEngine, blockCipherProvider.get()));
                        } else {
                            stringBuilder2 = new StringBuilder();
                            stringBuilder2.append(str2);
                            stringBuilder2.append(str);
                            throw new NoSuchAlgorithmException(stringBuilder2.toString());
                        }
                    } else if (this.modeName.equals("EAX")) {
                        this.ivLength = this.baseEngine.getBlockSize();
                        baseBlockCipher$BufferedGenericBlockCipher = new BaseBlockCipher$AEADGenericBlockCipher(new EAXBlockCipher(this.baseEngine));
                    } else if (this.modeName.equals("GCM")) {
                        this.ivLength = this.baseEngine.getBlockSize();
                        r5 = this.baseEngine;
                        baseBlockCipher$BufferedGenericBlockCipher2 = r5 instanceof DSTU7624Engine ? new BaseBlockCipher$AEADGenericBlockCipher(new KGCMBlockCipher(r5)) : new BaseBlockCipher$AEADGenericBlockCipher(new GCMBlockCipher(r5));
                    } else {
                        stringBuilder2 = new StringBuilder();
                        stringBuilder2.append(str2);
                        stringBuilder2.append(str);
                        throw new NoSuchAlgorithmException(stringBuilder2.toString());
                    }
                }
                this.cipher = baseBlockCipher$BufferedGenericBlockCipher2;
                return;
            }
            this.cipher = baseBlockCipher$BufferedGenericBlockCipher;
            return;
        }
        throw new NoSuchAlgorithmException("no mode supported for this algorithm");
    }

    protected void engineSetPadding(String str) throws NoSuchPaddingException {
        if (this.baseEngine != null) {
            BaseBlockCipher$GenericBlockCipher baseBlockCipher$BufferedGenericBlockCipher;
            String toUpperCase = Strings.toUpperCase(str);
            if (!toUpperCase.equals("NOPADDING")) {
                if (!(toUpperCase.equals("WITHCTS") || toUpperCase.equals("CTSPADDING"))) {
                    if (!toUpperCase.equals("CS3PADDING")) {
                        this.padded = true;
                        if (isAEADModeName(this.modeName)) {
                            throw new NoSuchPaddingException("Only NoPadding can be used with AEAD modes.");
                        }
                        if (!toUpperCase.equals("PKCS5PADDING")) {
                            if (!toUpperCase.equals("PKCS7PADDING")) {
                                if (toUpperCase.equals("ZEROBYTEPADDING")) {
                                    baseBlockCipher$BufferedGenericBlockCipher = new BaseBlockCipher$BufferedGenericBlockCipher(this.cipher.getUnderlyingCipher(), new ZeroBytePadding());
                                } else {
                                    if (!toUpperCase.equals("ISO10126PADDING")) {
                                        if (!toUpperCase.equals("ISO10126-2PADDING")) {
                                            if (!toUpperCase.equals("X9.23PADDING")) {
                                                if (!toUpperCase.equals("X923PADDING")) {
                                                    if (!toUpperCase.equals("ISO7816-4PADDING")) {
                                                        if (!toUpperCase.equals("ISO9797-1PADDING")) {
                                                            if (toUpperCase.equals("TBCPADDING")) {
                                                                baseBlockCipher$BufferedGenericBlockCipher = new BaseBlockCipher$BufferedGenericBlockCipher(this.cipher.getUnderlyingCipher(), new TBCPadding());
                                                            } else {
                                                                StringBuilder stringBuilder = new StringBuilder();
                                                                stringBuilder.append("Padding ");
                                                                stringBuilder.append(str);
                                                                stringBuilder.append(" unknown.");
                                                                throw new NoSuchPaddingException(stringBuilder.toString());
                                                            }
                                                        }
                                                    }
                                                    baseBlockCipher$BufferedGenericBlockCipher = new BaseBlockCipher$BufferedGenericBlockCipher(this.cipher.getUnderlyingCipher(), new ISO7816d4Padding());
                                                }
                                            }
                                            baseBlockCipher$BufferedGenericBlockCipher = new BaseBlockCipher$BufferedGenericBlockCipher(this.cipher.getUnderlyingCipher(), new X923Padding());
                                        }
                                    }
                                    baseBlockCipher$BufferedGenericBlockCipher = new BaseBlockCipher$BufferedGenericBlockCipher(this.cipher.getUnderlyingCipher(), new ISO10126d2Padding());
                                }
                            }
                        }
                        baseBlockCipher$BufferedGenericBlockCipher = new BaseBlockCipher$BufferedGenericBlockCipher(this.cipher.getUnderlyingCipher());
                    }
                }
                baseBlockCipher$BufferedGenericBlockCipher = new BaseBlockCipher$BufferedGenericBlockCipher(new CTSBlockCipher(this.cipher.getUnderlyingCipher()));
            } else if (this.cipher.wrapOnNoPadding()) {
                baseBlockCipher$BufferedGenericBlockCipher = new BaseBlockCipher$BufferedGenericBlockCipher(new BufferedBlockCipher(this.cipher.getUnderlyingCipher()));
            } else {
                return;
            }
            this.cipher = baseBlockCipher$BufferedGenericBlockCipher;
            return;
        }
        throw new NoSuchPaddingException("no padding supported for this algorithm");
    }

    protected int engineUpdate(byte[] bArr, int i, int i2, byte[] bArr2, int i3) throws ShortBufferException {
        if (this.cipher.getUpdateOutputSize(i2) + i3 <= bArr2.length) {
            try {
                return this.cipher.processBytes(bArr, i, i2, bArr2, i3);
            } catch (RuntimeException e) {
                throw new IllegalStateException(e.toString());
            }
        }
        throw new ShortBufferException("output buffer too short for input.");
    }

    protected byte[] engineUpdate(byte[] bArr, int i, int i2) {
        int updateOutputSize = this.cipher.getUpdateOutputSize(i2);
        if (updateOutputSize > 0) {
            Object obj = new byte[updateOutputSize];
            int processBytes = this.cipher.processBytes(bArr, i, i2, obj, 0);
            if (processBytes == 0) {
                return null;
            }
            if (processBytes == obj.length) {
                return obj;
            }
            Object obj2 = new byte[processBytes];
            System.arraycopy(obj, 0, obj2, 0, processBytes);
            return obj2;
        }
        this.cipher.processBytes(bArr, i, i2, null, 0);
        return null;
    }

    protected void engineUpdateAAD(ByteBuffer byteBuffer) {
        int remaining = byteBuffer.remaining();
        if (remaining >= 1) {
            if (byteBuffer.hasArray()) {
                engineUpdateAAD(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), remaining);
                byteBuffer.position(byteBuffer.limit());
            } else if (remaining <= 512) {
                byte[] bArr = new byte[remaining];
                byteBuffer.get(bArr);
                engineUpdateAAD(bArr, 0, bArr.length);
                Arrays.fill(bArr, (byte) 0);
            } else {
                byte[] bArr2 = new byte[512];
                do {
                    int min = Math.min(bArr2.length, remaining);
                    byteBuffer.get(bArr2, 0, min);
                    engineUpdateAAD(bArr2, 0, min);
                    remaining -= min;
                } while (remaining > 0);
                Arrays.fill(bArr2, (byte) 0);
            }
        }
    }

    protected void engineUpdateAAD(byte[] bArr, int i, int i2) {
        this.cipher.updateAAD(bArr, i, i2);
    }
}

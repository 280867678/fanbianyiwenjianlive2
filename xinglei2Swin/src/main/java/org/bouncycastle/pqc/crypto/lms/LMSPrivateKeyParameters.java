package org.bouncycastle.pqc.crypto.lms;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import java.util.WeakHashMap;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.pqc.crypto.ExhaustedPrivateKeyException;
import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.io.Streams;

public class LMSPrivateKeyParameters extends LMSKeyParameters implements LMSContextBasedSigner {
    private static LMSPrivateKeyParameters$CacheKey T1 = new LMSPrivateKeyParameters$CacheKey(1);
    private static LMSPrivateKeyParameters$CacheKey[] internedKeys = new LMSPrivateKeyParameters$CacheKey[129];
    private final byte[] I;
    private final byte[] masterSecret;
    private final int maxCacheR;
    private final int maxQ;
    private final LMOtsParameters otsParameters;
    private final LMSigParameters parameters;
    private LMSPublicKeyParameters publicKey;
    private int q;
    private final Map<LMSPrivateKeyParameters$CacheKey, byte[]> tCache;
    private final Digest tDigest;

    static {
        internedKeys[1] = T1;
        int i = 2;
        while (true) {
            LMSPrivateKeyParameters$CacheKey[] lMSPrivateKeyParameters$CacheKeyArr = internedKeys;
            if (i < lMSPrivateKeyParameters$CacheKeyArr.length) {
                lMSPrivateKeyParameters$CacheKeyArr[i] = new LMSPrivateKeyParameters$CacheKey(i);
                i++;
            } else {
                return;
            }
        }
    }

    private LMSPrivateKeyParameters(LMSPrivateKeyParameters lMSPrivateKeyParameters, int i, int i2) {
        super(true);
        this.parameters = lMSPrivateKeyParameters.parameters;
        this.otsParameters = lMSPrivateKeyParameters.otsParameters;
        this.q = i;
        this.I = lMSPrivateKeyParameters.I;
        this.maxQ = i2;
        this.masterSecret = lMSPrivateKeyParameters.masterSecret;
        this.maxCacheR = 1 << this.parameters.getH();
        this.tCache = lMSPrivateKeyParameters.tCache;
        this.tDigest = DigestUtil.getDigest(this.parameters.getDigestOID());
        this.publicKey = lMSPrivateKeyParameters.publicKey;
    }

    public LMSPrivateKeyParameters(LMSigParameters lMSigParameters, LMOtsParameters lMOtsParameters, int i, byte[] bArr, int i2, byte[] bArr2) {
        super(true);
        this.parameters = lMSigParameters;
        this.otsParameters = lMOtsParameters;
        this.q = i;
        this.I = Arrays.clone(bArr);
        this.maxQ = i2;
        this.masterSecret = Arrays.clone(bArr2);
        this.maxCacheR = 1 << (this.parameters.getH() + 1);
        this.tCache = new WeakHashMap();
        this.tDigest = DigestUtil.getDigest(lMSigParameters.getDigestOID());
    }

    private byte[] calcT(int i) {
        int h = 1 << getSigParameters().getH();
        if (i >= h) {
            LmsUtils.byteArray(getI(), this.tDigest);
            LmsUtils.u32str(i, this.tDigest);
            LmsUtils.u16str((short) -32126, this.tDigest);
            LmsUtils.byteArray(LM_OTS.lms_ots_generatePublicKey(getOtsParameters(), getI(), i - h, getMasterSecret()), this.tDigest);
            byte[] bArr = new byte[this.tDigest.getDigestSize()];
            this.tDigest.doFinal(bArr, 0);
            return bArr;
        }
        h = i * 2;
        byte[] findT = findT(h);
        byte[] findT2 = findT(h + 1);
        LmsUtils.byteArray(getI(), this.tDigest);
        LmsUtils.u32str(i, this.tDigest);
        LmsUtils.u16str((short) -31869, this.tDigest);
        LmsUtils.byteArray(findT, this.tDigest);
        LmsUtils.byteArray(findT2, this.tDigest);
        bArr = new byte[this.tDigest.getDigestSize()];
        this.tDigest.doFinal(bArr, 0);
        return bArr;
    }

    private byte[] findT(LMSPrivateKeyParameters$CacheKey lMSPrivateKeyParameters$CacheKey) {
        synchronized (this.tCache) {
            byte[] bArr = (byte[]) this.tCache.get(lMSPrivateKeyParameters$CacheKey);
            if (bArr != null) {
                return bArr;
            }
            Object calcT = calcT(LMSPrivateKeyParameters$CacheKey.access$000(lMSPrivateKeyParameters$CacheKey));
            this.tCache.put(lMSPrivateKeyParameters$CacheKey, calcT);
            return calcT;
        }
    }

    public static LMSPrivateKeyParameters getInstance(Object obj) throws IOException {
        Throwable th;
        if (obj instanceof LMSPrivateKeyParameters) {
            return (LMSPrivateKeyParameters) obj;
        }
        StringBuilder stringBuilder;
        if (obj instanceof DataInputStream) {
            DataInputStream dataInputStream = (DataInputStream) obj;
            if (dataInputStream.readInt() == 0) {
                LMSigParameters parametersForType = LMSigParameters.getParametersForType(dataInputStream.readInt());
                LMOtsParameters parametersForType2 = LMOtsParameters.getParametersForType(dataInputStream.readInt());
                byte[] bArr = new byte[16];
                dataInputStream.readFully(bArr);
                int readInt = dataInputStream.readInt();
                int readInt2 = dataInputStream.readInt();
                int readInt3 = dataInputStream.readInt();
                if (readInt3 < 0) {
                    throw new IllegalStateException("secret length less than zero");
                } else if (readInt3 <= dataInputStream.available()) {
                    byte[] bArr2 = new byte[readInt3];
                    dataInputStream.readFully(bArr2);
                    return new LMSPrivateKeyParameters(parametersForType, parametersForType2, readInt, bArr, readInt2, bArr2);
                } else {
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("secret length exceeded ");
                    stringBuilder.append(dataInputStream.available());
                    throw new IOException(stringBuilder.toString());
                }
            }
            throw new IllegalStateException("expected version 0 lms private key");
        } else if (obj instanceof byte[]) {
            InputStream inputStream = null;
            try {
                InputStream dataInputStream2 = new DataInputStream(new ByteArrayInputStream((byte[]) obj));
                try {
                    LMSPrivateKeyParameters instance = getInstance(dataInputStream2);
                    dataInputStream2.close();
                    return instance;
                } catch (Throwable th2) {
                    th = th2;
                    inputStream = dataInputStream2;
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                if (inputStream != null) {
                    inputStream.close();
                }
                throw th;
            }
        } else if (obj instanceof InputStream) {
            return getInstance(Streams.readAll((InputStream) obj));
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append("cannot parse ");
            stringBuilder.append(obj);
            throw new IllegalArgumentException(stringBuilder.toString());
        }
    }

    public static LMSPrivateKeyParameters getInstance(byte[] bArr, byte[] bArr2) throws IOException {
        LMSPrivateKeyParameters instance = getInstance(bArr);
        instance.publicKey = LMSPublicKeyParameters.getInstance(bArr2);
        return instance;
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean equals(java.lang.Object r5) {
        /*
        r4 = this;
        r0 = 1;
        if (r4 != r5) goto L_0x0004;
    L_0x0003:
        return r0;
    L_0x0004:
        r1 = 0;
        if (r5 == 0) goto L_0x006a;
    L_0x0007:
        r2 = r4.getClass();
        r3 = r5.getClass();
        if (r2 == r3) goto L_0x0012;
    L_0x0011:
        goto L_0x006a;
    L_0x0012:
        r5 = (org.bouncycastle.pqc.crypto.lms.LMSPrivateKeyParameters) r5;
        r2 = r4.q;
        r3 = r5.q;
        if (r2 == r3) goto L_0x001b;
    L_0x001a:
        return r1;
    L_0x001b:
        r2 = r4.maxQ;
        r3 = r5.maxQ;
        if (r2 == r3) goto L_0x0022;
    L_0x0021:
        return r1;
    L_0x0022:
        r2 = r4.I;
        r3 = r5.I;
        r2 = org.bouncycastle.util.Arrays.areEqual(r2, r3);
        if (r2 != 0) goto L_0x002d;
    L_0x002c:
        return r1;
    L_0x002d:
        r2 = r4.parameters;
        if (r2 == 0) goto L_0x003a;
    L_0x0031:
        r3 = r5.parameters;
        r2 = r2.equals(r3);
        if (r2 != 0) goto L_0x003f;
    L_0x0039:
        goto L_0x003e;
    L_0x003a:
        r2 = r5.parameters;
        if (r2 == 0) goto L_0x003f;
    L_0x003e:
        return r1;
    L_0x003f:
        r2 = r4.otsParameters;
        if (r2 == 0) goto L_0x004c;
    L_0x0043:
        r3 = r5.otsParameters;
        r2 = r2.equals(r3);
        if (r2 != 0) goto L_0x0051;
    L_0x004b:
        goto L_0x0050;
    L_0x004c:
        r2 = r5.otsParameters;
        if (r2 == 0) goto L_0x0051;
    L_0x0050:
        return r1;
    L_0x0051:
        r2 = r4.masterSecret;
        r3 = r5.masterSecret;
        r2 = org.bouncycastle.util.Arrays.areEqual(r2, r3);
        if (r2 != 0) goto L_0x005c;
    L_0x005b:
        return r1;
    L_0x005c:
        r1 = r4.publicKey;
        if (r1 == 0) goto L_0x0069;
    L_0x0060:
        r5 = r5.publicKey;
        if (r5 == 0) goto L_0x0069;
    L_0x0064:
        r5 = r1.equals(r5);
        return r5;
    L_0x0069:
        return r0;
    L_0x006a:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.pqc.crypto.lms.LMSPrivateKeyParameters.equals(java.lang.Object):boolean");
    }

    public LMSPrivateKeyParameters extractKeyShard(int i) {
        LMSPrivateKeyParameters lMSPrivateKeyParameters;
        synchronized (this) {
            if (this.q + i < this.maxQ) {
                lMSPrivateKeyParameters = new LMSPrivateKeyParameters(this, this.q, this.q + i);
                this.q += i;
            } else {
                throw new IllegalArgumentException("usageCount exceeds usages remaining");
            }
        }
        return lMSPrivateKeyParameters;
    }

    byte[] findT(int i) {
        if (i >= this.maxCacheR) {
            return calcT(i);
        }
        LMSPrivateKeyParameters$CacheKey[] lMSPrivateKeyParameters$CacheKeyArr = internedKeys;
        return findT(i < lMSPrivateKeyParameters$CacheKeyArr.length ? lMSPrivateKeyParameters$CacheKeyArr[i] : new LMSPrivateKeyParameters$CacheKey(i));
    }

    public LMSContext generateLMSContext() {
        int h = getSigParameters().getH();
        int index = getIndex();
        LMOtsPrivateKey nextOtsPrivateKey = getNextOtsPrivateKey();
        int i = (1 << h) + index;
        byte[][] bArr = new byte[h][];
        for (int i2 = 0; i2 < h; i2++) {
            bArr[i2] = findT((i / (1 << i2)) ^ 1);
        }
        return nextOtsPrivateKey.getSignatureContext(getSigParameters(), bArr);
    }

    public byte[] generateSignature(LMSContext lMSContext) {
        try {
            return LMS.generateSign(lMSContext).getEncoded();
        } catch (Throwable e) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("unable to encode signature: ");
            stringBuilder.append(e.getMessage());
            throw new IllegalStateException(stringBuilder.toString(), e);
        }
    }

    LMOtsPrivateKey getCurrentOTSKey() {
        LMOtsPrivateKey lMOtsPrivateKey;
        synchronized (this) {
            if (this.q < this.maxQ) {
                lMOtsPrivateKey = new LMOtsPrivateKey(this.otsParameters, this.I, this.q, this.masterSecret);
            } else {
                throw new ExhaustedPrivateKeyException("ots private keys expired");
            }
        }
        return lMOtsPrivateKey;
    }

    public byte[] getEncoded() throws IOException {
        return Composer.compose().u32str(0).u32str(this.parameters.getType()).u32str(this.otsParameters.getType()).bytes(this.I).u32str(this.q).u32str(this.maxQ).u32str(this.masterSecret.length).bytes(this.masterSecret).build();
    }

    public byte[] getI() {
        return Arrays.clone(this.I);
    }

    public synchronized int getIndex() {
        return this.q;
    }

    public byte[] getMasterSecret() {
        return Arrays.clone(this.masterSecret);
    }

    LMOtsPrivateKey getNextOtsPrivateKey() {
        LMOtsPrivateKey lMOtsPrivateKey;
        synchronized (this) {
            if (this.q < this.maxQ) {
                lMOtsPrivateKey = new LMOtsPrivateKey(this.otsParameters, this.I, this.q, this.masterSecret);
                incIndex();
            } else {
                throw new ExhaustedPrivateKeyException("ots private key exhausted");
            }
        }
        return lMOtsPrivateKey;
    }

    public LMOtsParameters getOtsParameters() {
        return this.otsParameters;
    }

    public LMSPublicKeyParameters getPublicKey() {
        LMSPublicKeyParameters lMSPublicKeyParameters;
        synchronized (this) {
            if (this.publicKey == null) {
                this.publicKey = new LMSPublicKeyParameters(this.parameters, this.otsParameters, findT(T1), this.I);
            }
            lMSPublicKeyParameters = this.publicKey;
        }
        return lMSPublicKeyParameters;
    }

    public LMSigParameters getSigParameters() {
        return this.parameters;
    }

    public long getUsagesRemaining() {
        return (long) (this.maxQ - this.q);
    }

    public int hashCode() {
        int hashCode = ((this.q * 31) + Arrays.hashCode(this.I)) * 31;
        LMSigParameters lMSigParameters = this.parameters;
        int i = 0;
        hashCode = (hashCode + (lMSigParameters != null ? lMSigParameters.hashCode() : 0)) * 31;
        LMOtsParameters lMOtsParameters = this.otsParameters;
        hashCode = (((((hashCode + (lMOtsParameters != null ? lMOtsParameters.hashCode() : 0)) * 31) + this.maxQ) * 31) + Arrays.hashCode(this.masterSecret)) * 31;
        LMSPublicKeyParameters lMSPublicKeyParameters = this.publicKey;
        if (lMSPublicKeyParameters != null) {
            i = lMSPublicKeyParameters.hashCode();
        }
        return hashCode + i;
    }

    synchronized void incIndex() {
        this.q++;
    }
}

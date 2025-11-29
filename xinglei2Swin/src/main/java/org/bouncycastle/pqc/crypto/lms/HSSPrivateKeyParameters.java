package org.bouncycastle.pqc.crypto.lms;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.bouncycastle.util.io.Streams;

public class HSSPrivateKeyParameters extends LMSKeyParameters implements LMSContextBasedSigner {
    private long index = 0;
    private final long indexLimit;
    private final boolean isShard;
    private List<LMSPrivateKeyParameters> keys;
    private final int l;
    private HSSPublicKeyParameters publicKey;
    private List<LMSSignature> sig;

    public HSSPrivateKeyParameters(int i, List<LMSPrivateKeyParameters> list, List<LMSSignature> list2, long j, long j2) {
        super(true);
        this.l = i;
        this.keys = Collections.unmodifiableList(list);
        this.sig = Collections.unmodifiableList(list2);
        this.index = j;
        this.indexLimit = j2;
        this.isShard = false;
        resetKeyToIndex();
    }

    private HSSPrivateKeyParameters(int i, List<LMSPrivateKeyParameters> list, List<LMSSignature> list2, long j, long j2, boolean z) {
        super(true);
        this.l = i;
        this.keys = Collections.unmodifiableList(list);
        this.sig = Collections.unmodifiableList(list2);
        this.index = j;
        this.indexLimit = j2;
        this.isShard = z;
    }

    public static HSSPrivateKeyParameters getInstance(Object obj) throws IOException {
        Throwable th;
        if (obj instanceof HSSPrivateKeyParameters) {
            return (HSSPrivateKeyParameters) obj;
        }
        if (obj instanceof DataInputStream) {
            DataInputStream dataInputStream = (DataInputStream) obj;
            if (dataInputStream.readInt() == 0) {
                int readInt = dataInputStream.readInt();
                long readLong = dataInputStream.readLong();
                long readLong2 = dataInputStream.readLong();
                boolean readBoolean = dataInputStream.readBoolean();
                List arrayList = new ArrayList();
                List arrayList2 = new ArrayList();
                for (int i = 0; i < readInt; i++) {
                    arrayList.add(LMSPrivateKeyParameters.getInstance(obj));
                }
                for (int i2 = 0; i2 < readInt - 1; i2++) {
                    arrayList2.add(LMSSignature.getInstance(obj));
                }
                return new HSSPrivateKeyParameters(readInt, arrayList, arrayList2, readLong, readLong2, readBoolean);
            }
            throw new IllegalStateException("unknown version for hss private key");
        } else if (obj instanceof byte[]) {
            InputStream inputStream = null;
            try {
                InputStream dataInputStream2 = new DataInputStream(new ByteArrayInputStream((byte[]) obj));
                try {
                    HSSPrivateKeyParameters instance = getInstance(dataInputStream2);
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
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("cannot parse ");
            stringBuilder.append(obj);
            throw new IllegalArgumentException(stringBuilder.toString());
        }
    }

    public static HSSPrivateKeyParameters getInstance(byte[] bArr, byte[] bArr2) throws IOException {
        HSSPrivateKeyParameters instance = getInstance(bArr);
        instance.publicKey = HSSPublicKeyParameters.getInstance(bArr2);
        return instance;
    }

    private static HSSPrivateKeyParameters makeCopy(HSSPrivateKeyParameters hSSPrivateKeyParameters) {
        try {
            return getInstance(hSSPrivateKeyParameters.getEncoded());
        } catch (Throwable e) {
            throw new RuntimeException(e.getMessage(), e);
        }
    }

    protected Object clone() throws CloneNotSupportedException {
        return makeCopy(this);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            if (HSSPrivateKeyParameters.class == obj.getClass()) {
                HSSPrivateKeyParameters hSSPrivateKeyParameters = (HSSPrivateKeyParameters) obj;
                return (this.l == hSSPrivateKeyParameters.l && this.isShard == hSSPrivateKeyParameters.isShard && this.indexLimit == hSSPrivateKeyParameters.indexLimit && this.index == hSSPrivateKeyParameters.index && this.keys.equals(hSSPrivateKeyParameters.keys)) ? this.sig.equals(hSSPrivateKeyParameters.sig) : false;
            }
        }
        return false;
    }

    public HSSPrivateKeyParameters extractKeyShard(int i) {
        HSSPrivateKeyParameters makeCopy;
        synchronized (this) {
            long j = (long) i;
            if (getUsagesRemaining() >= j) {
                long j2 = this.index + j;
                long j3 = this.index;
                this.index += j;
                makeCopy = makeCopy(new HSSPrivateKeyParameters(this.l, new ArrayList(getKeys()), new ArrayList(getSig()), j3, j2, true));
                resetKeyToIndex();
            } else {
                throw new IllegalArgumentException("usageCount exceeds usages remaining in current leaf");
            }
        }
        return makeCopy;
    }

    public LMSContext generateLMSContext() {
        LMSPrivateKeyParameters lMSPrivateKeyParameters;
        LMSSignedPubKey[] lMSSignedPubKeyArr;
        int l = getL();
        synchronized (this) {
            HSS.rangeTestKeys(this);
            List keys = getKeys();
            List sig = getSig();
            l--;
            lMSPrivateKeyParameters = (LMSPrivateKeyParameters) getKeys().get(l);
            int i = 0;
            lMSSignedPubKeyArr = new LMSSignedPubKey[l];
            while (i < l) {
                int i2 = i + 1;
                lMSSignedPubKeyArr[i] = new LMSSignedPubKey((LMSSignature) sig.get(i), ((LMSPrivateKeyParameters) keys.get(i2)).getPublicKey());
                i = i2;
            }
            incIndex();
        }
        return lMSPrivateKeyParameters.generateLMSContext().withSignedPublicKeys(lMSSignedPubKeyArr);
    }

    public byte[] generateSignature(LMSContext lMSContext) {
        try {
            return HSS.generateSignature(getL(), lMSContext).getEncoded();
        } catch (Throwable e) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("unable to encode signature: ");
            stringBuilder.append(e.getMessage());
            throw new IllegalStateException(stringBuilder.toString(), e);
        }
    }

    public synchronized byte[] getEncoded() throws IOException {
        Composer bool;
        bool = Composer.compose().u32str(0).u32str(this.l).u64str(this.index).u64str(this.indexLimit).bool(this.isShard);
        for (LMSPrivateKeyParameters bytes : this.keys) {
            bool.bytes(bytes);
        }
        for (LMSSignature bytes2 : this.sig) {
            bool.bytes(bytes2);
        }
        return bool.build();
    }

    public synchronized long getIndex() {
        return this.index;
    }

    long getIndexLimit() {
        return this.indexLimit;
    }

    synchronized List<LMSPrivateKeyParameters> getKeys() {
        return this.keys;
    }

    public int getL() {
        return this.l;
    }

    public synchronized LMSParameters[] getLMSParameters() {
        LMSParameters[] lMSParametersArr;
        int size = this.keys.size();
        lMSParametersArr = new LMSParameters[size];
        for (int i = 0; i < size; i++) {
            LMSPrivateKeyParameters lMSPrivateKeyParameters = (LMSPrivateKeyParameters) this.keys.get(i);
            lMSParametersArr[i] = new LMSParameters(lMSPrivateKeyParameters.getSigParameters(), lMSPrivateKeyParameters.getOtsParameters());
        }
        return lMSParametersArr;
    }

    public synchronized HSSPublicKeyParameters getPublicKey() {
        return new HSSPublicKeyParameters(this.l, getRootKey().getPublicKey());
    }

    LMSPrivateKeyParameters getRootKey() {
        return (LMSPrivateKeyParameters) this.keys.get(0);
    }

    synchronized List<LMSSignature> getSig() {
        return this.sig;
    }

    public long getUsagesRemaining() {
        return this.indexLimit - this.index;
    }

    public int hashCode() {
        int hashCode = ((((((this.l * 31) + this.isShard) * 31) + this.keys.hashCode()) * 31) + this.sig.hashCode()) * 31;
        long j = this.indexLimit;
        hashCode = (hashCode + ((int) (j ^ (j >>> 32)))) * 31;
        j = this.index;
        return hashCode + ((int) (j ^ (j >>> 32)));
    }

    synchronized void incIndex() {
        this.index++;
    }

    boolean isShard() {
        return this.isShard;
    }

    void replaceConsumedKey(int i) {
        int i2 = i - 1;
        SeedDerive derivationFunction = ((LMSPrivateKeyParameters) this.keys.get(i2)).getCurrentOTSKey().getDerivationFunction();
        derivationFunction.setJ(-2);
        byte[] bArr = new byte[32];
        derivationFunction.deriveSeed(bArr, true);
        Object obj = new byte[32];
        derivationFunction.deriveSeed(obj, false);
        Object obj2 = new byte[16];
        System.arraycopy(obj, 0, obj2, 0, obj2.length);
        List arrayList = new ArrayList(this.keys);
        LMSPrivateKeyParameters lMSPrivateKeyParameters = (LMSPrivateKeyParameters) this.keys.get(i);
        arrayList.set(i, LMS.generateKeys(lMSPrivateKeyParameters.getSigParameters(), lMSPrivateKeyParameters.getOtsParameters(), 0, obj2, bArr));
        List arrayList2 = new ArrayList(this.sig);
        arrayList2.set(i2, LMS.generateSign((LMSPrivateKeyParameters) arrayList.get(i2), ((LMSPrivateKeyParameters) arrayList.get(i)).getPublicKey().toByteArray()));
        this.keys = Collections.unmodifiableList(arrayList);
        this.sig = Collections.unmodifiableList(arrayList2);
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    void resetKeyToIndex() {
        /*
        r17 = this;
        r0 = r17;
        r1 = r17.getKeys();
        r2 = r1.size();
        r2 = new long[r2];
        r3 = r17.getIndex();
        r5 = r1.size();
        r6 = 1;
        r5 = r5 - r6;
    L_0x0016:
        if (r5 < 0) goto L_0x0035;
    L_0x0018:
        r7 = r1.get(r5);
        r7 = (org.bouncycastle.pqc.crypto.lms.LMSPrivateKeyParameters) r7;
        r7 = r7.getSigParameters();
        r8 = r7.getH();
        r8 = r6 << r8;
        r8 = r8 - r6;
        r8 = (long) r8;
        r8 = r8 & r3;
        r2[r5] = r8;
        r7 = r7.getH();
        r3 = r3 >>> r7;
        r5 = r5 + -1;
        goto L_0x0016;
    L_0x0035:
        r3 = r1.size();
        r3 = new org.bouncycastle.pqc.crypto.lms.LMSPrivateKeyParameters[r3];
        r3 = r1.toArray(r3);
        r3 = (org.bouncycastle.pqc.crypto.lms.LMSPrivateKeyParameters[]) r3;
        r4 = r0.sig;
        r5 = r4.size();
        r5 = new org.bouncycastle.pqc.crypto.lms.LMSSignature[r5];
        r4 = r4.toArray(r5);
        r4 = (org.bouncycastle.pqc.crypto.lms.LMSSignature[]) r4;
        r5 = r17.getRootKey();
        r7 = 0;
        r8 = r3[r7];
        r8 = r8.getIndex();
        r8 = r8 - r6;
        r8 = (long) r8;
        r10 = r2[r7];
        r12 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1));
        if (r12 == 0) goto L_0x007d;
    L_0x0062:
        r8 = r5.getSigParameters();
        r9 = r5.getOtsParameters();
        r10 = r2[r7];
        r11 = (int) r10;
        r10 = r5.getI();
        r5 = r5.getMasterSecret();
        r5 = org.bouncycastle.pqc.crypto.lms.LMS.generateKeys(r8, r9, r11, r10, r5);
        r3[r7] = r5;
        r5 = 1;
        goto L_0x007e;
    L_0x007d:
        r5 = 0;
    L_0x007e:
        r8 = r5;
        r5 = 1;
    L_0x0080:
        r9 = r2.length;
        if (r5 >= r9) goto L_0x0157;
    L_0x0083:
        r9 = r5 + -1;
        r10 = r3[r9];
        r11 = 16;
        r11 = new byte[r11];
        r12 = 32;
        r13 = new byte[r12];
        r14 = new org.bouncycastle.pqc.crypto.lms.SeedDerive;
        r15 = r10.getI();
        r7 = r10.getMasterSecret();
        r10 = r10.getOtsParameters();
        r10 = r10.getDigestOID();
        r10 = org.bouncycastle.pqc.crypto.lms.DigestUtil.getDigest(r10);
        r14.<init>(r15, r7, r10);
        r6 = r2[r9];
        r7 = (int) r6;
        r14.setQ(r7);
        r6 = -2;
        r14.setJ(r6);
        r6 = 1;
        r14.deriveSeed(r13, r6);
        r7 = new byte[r12];
        r10 = 0;
        r14.deriveSeed(r7, r10);
        r12 = r11.length;
        java.lang.System.arraycopy(r7, r10, r11, r10, r12);
        r7 = r2.length;
        r7 = r7 - r6;
        if (r5 >= r7) goto L_0x00d3;
    L_0x00c4:
        r14 = r2[r5];
        r7 = r3[r5];
        r7 = r7.getIndex();
        r7 = r7 - r6;
        r6 = (long) r7;
        r16 = (r14 > r6 ? 1 : (r14 == r6 ? 0 : -1));
        if (r16 != 0) goto L_0x00e2;
    L_0x00d2:
        goto L_0x00e0;
    L_0x00d3:
        r6 = r2[r5];
        r14 = r3[r5];
        r14 = r14.getIndex();
        r14 = (long) r14;
        r16 = (r6 > r14 ? 1 : (r6 == r14 ? 0 : -1));
        if (r16 != 0) goto L_0x00e2;
    L_0x00e0:
        r6 = 1;
        goto L_0x00e3;
    L_0x00e2:
        r6 = 0;
    L_0x00e3:
        r7 = r3[r5];
        r7 = r7.getI();
        r7 = org.bouncycastle.util.Arrays.areEqual(r11, r7);
        if (r7 == 0) goto L_0x00fd;
    L_0x00ef:
        r7 = r3[r5];
        r7 = r7.getMasterSecret();
        r7 = org.bouncycastle.util.Arrays.areEqual(r13, r7);
        if (r7 == 0) goto L_0x00fd;
    L_0x00fb:
        r7 = 1;
        goto L_0x00fe;
    L_0x00fd:
        r7 = 0;
    L_0x00fe:
        if (r7 != 0) goto L_0x0131;
    L_0x0100:
        r6 = r1.get(r5);
        r6 = (org.bouncycastle.pqc.crypto.lms.LMSPrivateKeyParameters) r6;
        r6 = r6.getSigParameters();
        r7 = r1.get(r5);
        r7 = (org.bouncycastle.pqc.crypto.lms.LMSPrivateKeyParameters) r7;
        r7 = r7.getOtsParameters();
        r14 = r2[r5];
        r8 = (int) r14;
        r6 = org.bouncycastle.pqc.crypto.lms.LMS.generateKeys(r6, r7, r8, r11, r13);
        r3[r5] = r6;
        r6 = r3[r9];
        r7 = r3[r5];
        r7 = r7.getPublicKey();
        r7 = r7.toByteArray();
        r6 = org.bouncycastle.pqc.crypto.lms.LMS.generateSign(r6, r7);
        r4[r9] = r6;
    L_0x012f:
        r8 = 1;
        goto L_0x0151;
    L_0x0131:
        if (r6 != 0) goto L_0x0151;
    L_0x0133:
        r6 = r1.get(r5);
        r6 = (org.bouncycastle.pqc.crypto.lms.LMSPrivateKeyParameters) r6;
        r6 = r6.getSigParameters();
        r7 = r1.get(r5);
        r7 = (org.bouncycastle.pqc.crypto.lms.LMSPrivateKeyParameters) r7;
        r7 = r7.getOtsParameters();
        r8 = r2[r5];
        r9 = (int) r8;
        r6 = org.bouncycastle.pqc.crypto.lms.LMS.generateKeys(r6, r7, r9, r11, r13);
        r3[r5] = r6;
        goto L_0x012f;
    L_0x0151:
        r5 = r5 + 1;
        r6 = 1;
        r7 = 0;
        goto L_0x0080;
    L_0x0157:
        if (r8 == 0) goto L_0x015c;
    L_0x0159:
        r0.updateHierarchy(r3, r4);
    L_0x015c:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.pqc.crypto.lms.HSSPrivateKeyParameters.resetKeyToIndex():void");
    }

    protected void updateHierarchy(LMSPrivateKeyParameters[] lMSPrivateKeyParametersArr, LMSSignature[] lMSSignatureArr) {
        synchronized (this) {
            this.keys = Collections.unmodifiableList(Arrays.asList(lMSPrivateKeyParametersArr));
            this.sig = Collections.unmodifiableList(Arrays.asList(lMSSignatureArr));
        }
    }
}

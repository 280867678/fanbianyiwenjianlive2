package com.umeng.commonsdk.proguard;

import java.util.BitSet;

/* renamed from: com.umeng.commonsdk.proguard.aq */
/* loaded from: classes3.dex */
public final class C16043aq extends C16026ae {

    /* renamed from: com.umeng.commonsdk.proguard.aq$a */
    /* loaded from: classes5.dex */
    public static class C16044a implements AbstractC16039am {
        @Override // com.umeng.commonsdk.proguard.AbstractC16039am
        /* renamed from: a */
        public AbstractC16062g mo24389a(AbstractC16029af afVar) {
            return new C16043aq(afVar);
        }
    }

    public C16043aq(AbstractC16029af afVar) {
        super(afVar);
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16062g
    /* renamed from: D */
    public Class<? extends AbstractC16076o> mo24335D() {
        return AbstractC16080s.class;
    }

    /* renamed from: a */
    public void m24393a(BitSet bitSet, int i) throws C16079r {
        for (byte b : m24390b(bitSet, i)) {
            mo24333a(b);
        }
    }

    /* renamed from: b */
    public BitSet m24391b(int i) throws C16079r {
        double d = i;
        Double.isNaN(d);
        int ceil = (int) Math.ceil(d / 8.0d);
        byte[] bArr = new byte[ceil];
        for (int i2 = 0; i2 < ceil; i2++) {
            bArr[i2] = mo24300u();
        }
        return m24392a(bArr);
    }

    /* renamed from: a */
    public static BitSet m24392a(byte[] bArr) {
        BitSet bitSet = new BitSet();
        for (int i = 0; i < bArr.length * 8; i++) {
            if ((bArr[(bArr.length - (i / 8)) - 1] & (1 << (i % 8))) > 0) {
                bitSet.set(i);
            }
        }
        return bitSet;
    }

    /* renamed from: b */
    public static byte[] m24390b(BitSet bitSet, int i) {
        double d = i;
        Double.isNaN(d);
        byte[] bArr = new byte[(int) Math.ceil(d / 8.0d)];
        for (int i2 = 0; i2 < bitSet.length(); i2++) {
            if (bitSet.get(i2)) {
                int length = (bArr.length - (i2 / 8)) - 1;
                bArr[length] = (byte) ((1 << (i2 % 8)) | bArr[length]);
            }
        }
        return bArr;
    }
}

package com.umeng.analytics.pro;

import java.util.BitSet;

/* renamed from: com.umeng.analytics.pro.ca */
/* loaded from: classes2.dex */
public final class C6877ca extends C6862bo {

    /* renamed from: com.umeng.analytics.pro.ca$a */
    /* loaded from: classes2.dex */
    public static class C6878a implements AbstractC6872bw {
        @Override // com.umeng.analytics.pro.AbstractC6872bw
        /* renamed from: a */
        public AbstractC6870bu mo3846a(AbstractC6886ci abstractC6886ci) {
            return new C6877ca(abstractC6886ci);
        }
    }

    public C6877ca(AbstractC6886ci abstractC6886ci) {
        super(abstractC6886ci);
    }

    /* renamed from: a */
    public static BitSet m3849a(byte[] bArr) {
        BitSet bitSet = new BitSet();
        for (int i = 0; i < bArr.length * 8; i++) {
            if ((bArr[(bArr.length - (i / 8)) - 1] & (1 << (i % 8))) > 0) {
                bitSet.set(i);
            }
        }
        return bitSet;
    }

    /* renamed from: b */
    public static byte[] m3847b(BitSet bitSet, int i) {
        int ceil = (int) Math.ceil(i / 8.0d);
        byte[] bArr = new byte[ceil];
        for (int i2 = 0; i2 < bitSet.length(); i2++) {
            if (bitSet.get(i2)) {
                int i3 = (ceil - (i2 / 8)) - 1;
                bArr[i3] = (byte) ((1 << (i2 % 8)) | bArr[i3]);
            }
        }
        return bArr;
    }

    @Override // com.umeng.analytics.pro.AbstractC6870bu
    /* renamed from: D */
    public Class<? extends AbstractC6880cc> mo3851D() {
        return AbstractC6883cf.class;
    }

    /* renamed from: a */
    public void m3850a(BitSet bitSet, int i) {
        for (byte b : m3847b(bitSet, i)) {
            mo3895a(b);
        }
    }

    /* renamed from: b */
    public BitSet m3848b(int i) {
        int ceil = (int) Math.ceil(i / 8.0d);
        byte[] bArr = new byte[ceil];
        for (int i2 = 0; i2 < ceil; i2++) {
            bArr[i2] = mo3862u();
        }
        return m3849a(bArr);
    }
}

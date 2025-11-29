package com.umeng.analytics.pro;

import java.util.BitSet;

/* renamed from: com.umeng.analytics.pro.ca */
/* loaded from: classes.dex */
public final class C6508ca extends C6493bo {

    /* renamed from: com.umeng.analytics.pro.ca$a */
    /* loaded from: classes.dex */
    public static class C6509a implements AbstractC6503bw {
        @Override // com.umeng.analytics.pro.AbstractC6503bw
        /* renamed from: a */
        public AbstractC6501bu mo23723a(AbstractC6517ci abstractC6517ci) {
            return new C6508ca(abstractC6517ci);
        }
    }

    public C6508ca(AbstractC6517ci abstractC6517ci) {
        super(abstractC6517ci);
    }

    /* renamed from: a */
    public static BitSet m28516a(byte[] bArr) {
        BitSet bitSet = new BitSet();
        for (int i = 0; i < bArr.length * 8; i++) {
            if ((bArr[(bArr.length - (i / 8)) - 1] & (1 << (i % 8))) > 0) {
                bitSet.set(i);
            }
        }
        return bitSet;
    }

    /* renamed from: b */
    public static byte[] m28517b(BitSet bitSet, int i) {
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

    @Override // com.umeng.analytics.pro.AbstractC6501bu
    /* renamed from: D */
    public Class<? extends AbstractC6511cc> mo23732D() {
        return AbstractC6514cf.class;
    }

    /* renamed from: a */
    public void mo23737a(BitSet bitSet, int i) {
        for (byte b : m28517b(bitSet, i)) {
            mo23681a(b);
        }
    }

    /* renamed from: b */
    public BitSet mo23738b(int i) {
        int ceil = (int) Math.ceil(i / 8.0d);
        byte[] bArr = new byte[ceil];
        for (int i2 = 0; i2 < ceil; i2++) {
            bArr[i2] = mo23717u();
        }
        return m28516a(bArr);
    }
}

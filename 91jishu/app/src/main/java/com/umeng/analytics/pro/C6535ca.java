package com.umeng.analytics.pro;

import java.util.BitSet;

/* renamed from: com.umeng.analytics.pro.ca */
/* loaded from: classes.dex */
public final class C6535ca extends C6520bo {

    /* renamed from: com.umeng.analytics.pro.ca$a */
    /* loaded from: classes.dex */
    public static class C6536a implements AbstractC6530bw {
        @Override // com.umeng.analytics.pro.AbstractC6530bw
        /* renamed from: a */
        public AbstractC6528bu mo3717a(AbstractC6544ci abstractC6544ci) {
            return new C6535ca(abstractC6544ci);
        }
    }

    public C6535ca(AbstractC6544ci abstractC6544ci) {
        super(abstractC6544ci);
    }

    /* renamed from: a */
    public static BitSet m3720a(byte[] bArr) {
        BitSet bitSet = new BitSet();
        for (int i = 0; i < bArr.length * 8; i++) {
            if ((bArr[(bArr.length - (i / 8)) - 1] & (1 << (i % 8))) > 0) {
                bitSet.set(i);
            }
        }
        return bitSet;
    }

    /* renamed from: b */
    public static byte[] m3718b(BitSet bitSet, int i) {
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

    @Override // com.umeng.analytics.pro.AbstractC6528bu
    /* renamed from: D */
    public Class<? extends AbstractC6538cc> mo3722D() {
        return AbstractC6541cf.class;
    }

    /* renamed from: a */
    public void m3721a(BitSet bitSet, int i) {
        for (byte b : m3718b(bitSet, i)) {
            mo3766a(b);
        }
    }

    /* renamed from: b */
    public BitSet m3719b(int i) {
        int ceil = (int) Math.ceil(i / 8.0d);
        byte[] bArr = new byte[ceil];
        for (int i2 = 0; i2 < ceil; i2++) {
            bArr[i2] = mo3733u();
        }
        return m3720a(bArr);
    }
}

package com.umeng.commonsdk.proguard;

import java.util.BitSet;

/* renamed from: com.umeng.commonsdk.proguard.an */
/* loaded from: classes.dex */
public final class TTupleProtocol extends TCompactProtocol {

    /* compiled from: TTupleProtocol.java */
    /* renamed from: com.umeng.commonsdk.proguard.an$a */
    /* loaded from: classes.dex */
    public static class C0692a implements TProtocolFactory {
        @Override // com.umeng.commonsdk.proguard.TProtocolFactory
        /* renamed from: a */
        public TProtocol mo10697a(TTransport avVar) {
            return new TTupleProtocol(avVar);
        }
    }

    public TTupleProtocol(TTransport avVar) {
        super(avVar);
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: D */
    public Class<? extends IScheme> mo10702D() {
        return TupleScheme.class;
    }

    /* renamed from: a */
    public void m10701a(BitSet bitSet, int i) {
        for (byte b : m10698b(bitSet, i)) {
            mo10746a(b);
        }
    }

    /* renamed from: b */
    public BitSet m10699b(int i) {
        int ceil = (int) Math.ceil(i / 8.0d);
        byte[] bArr = new byte[ceil];
        for (int i2 = 0; i2 < ceil; i2++) {
            bArr[i2] = mo10713u();
        }
        return m10700a(bArr);
    }

    /* renamed from: a */
    public static BitSet m10700a(byte[] bArr) {
        BitSet bitSet = new BitSet();
        for (int i = 0; i < bArr.length * 8; i++) {
            if ((bArr[(bArr.length - (i / 8)) - 1] & (1 << (i % 8))) > 0) {
                bitSet.set(i);
            }
        }
        return bitSet;
    }

    /* renamed from: b */
    public static byte[] m10698b(BitSet bitSet, int i) {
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
}

package com.umeng.commonsdk.proguard;

import java.util.BitSet;

/* renamed from: com.umeng.commonsdk.proguard.an */
/* loaded from: classes2.dex */
public final class TTupleProtocol extends TCompactProtocol {

    /* compiled from: TTupleProtocol.java */
    /* renamed from: com.umeng.commonsdk.proguard.an$a */
    /* loaded from: classes2.dex */
    public static class C5027a implements TProtocolFactory {
        @Override // com.umeng.commonsdk.proguard.TProtocolFactory
        /* renamed from: a */
        public TProtocol mo6894a(TTransport avVar) {
            return new TTupleProtocol(avVar);
        }
    }

    public TTupleProtocol(TTransport avVar) {
        super(avVar);
    }

    /* renamed from: a */
    public void m6899a(BitSet bitSet, int i) throws TException {
        for (byte b : m6896b(bitSet, i)) {
            m6953a(b);
        }
    }

    @Override // com.umeng.commonsdk.proguard.TCompactProtocol
    /* renamed from: b */
    public BitSet mo6897b(int i) throws TException {
        int ceil = (int) Math.ceil(i / 8.0d);
        byte[] bArr = new byte[ceil];
        for (int i2 = 0; i2 < ceil; i2++) {
            bArr[i2] = mo6907t();
        }
        return m6898a(bArr);
    }

    @Override // com.umeng.commonsdk.proguard.TProtocol
    /* renamed from: c */
    public Class<? extends IScheme> mo6895c() {
        return TupleScheme.class;
    }

    /* renamed from: a */
    public static BitSet m6898a(byte[] bArr) {
        BitSet bitSet = new BitSet();
        for (int i = 0; i < bArr.length * 8; i++) {
            if ((bArr[(bArr.length - (i / 8)) - 1] & (1 << (i % 8))) > 0) {
                bitSet.set(i);
            }
        }
        return bitSet;
    }

    /* renamed from: b */
    public static byte[] m6896b(BitSet bitSet, int i) {
        byte[] bArr = new byte[(int) Math.ceil(i / 8.0d)];
        for (int i2 = 0; i2 < bitSet.length(); i2++) {
            if (bitSet.get(i2)) {
                int length = (bArr.length - (i2 / 8)) - 1;
                bArr[length] = (byte) ((1 << (i2 % 8)) | bArr[length]);
            }
        }
        return bArr;
    }
}

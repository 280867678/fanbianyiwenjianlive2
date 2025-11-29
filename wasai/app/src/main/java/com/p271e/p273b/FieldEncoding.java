package com.p271e.p273b;

/* renamed from: com.e.b.c */
/* loaded from: classes.dex */
public enum FieldEncoding {
    VARINT(0),
    FIXED64(1),
    LENGTH_DELIMITED(2),
    FIXED32(5);
    

    /* renamed from: e */
    final int f14825e;

    FieldEncoding(int i) {
        this.f14825e = i;
    }

    /* renamed from: a */
    public ProtoAdapter<?> m10029a() {
        switch (this) {
            case VARINT:
                return ProtoAdapter.f14841j;
            case FIXED32:
                return ProtoAdapter.f14838g;
            case FIXED64:
                return ProtoAdapter.f14843l;
            case LENGTH_DELIMITED:
                return ProtoAdapter.f14848q;
            default:
                throw new AssertionError();
        }
    }
}

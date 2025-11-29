package com.bumptech.glide.load.engine.p139a;

/* renamed from: com.bumptech.glide.load.engine.a.i */
/* loaded from: classes.dex */
public final class IntegerArrayAdapter implements ArrayAdapterInterface<int[]> {

    /* renamed from: a */
    private static final String f11698a = "IntegerArrayPool";

    @Override // com.bumptech.glide.load.engine.p139a.ArrayAdapterInterface
    /* renamed from: a */
    public String mo25101a() {
        return f11698a;
    }

    @Override // com.bumptech.glide.load.engine.p139a.ArrayAdapterInterface
    /* renamed from: b */
    public int mo25097b() {
        return 4;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public int mo25099a(int[] iArr) {
        return iArr.length;
    }

    /* renamed from: b */
    public int[] mo25100a(int i) {
        return new int[i];
    }
}

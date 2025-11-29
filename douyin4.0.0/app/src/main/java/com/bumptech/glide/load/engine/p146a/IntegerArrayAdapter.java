package com.bumptech.glide.load.engine.p146a;

/* renamed from: com.bumptech.glide.load.engine.a.i */
/* loaded from: classes.dex */
public final class IntegerArrayAdapter implements ArrayAdapterInterface<int[]> {

    /* renamed from: a */
    private static final String f13442a = "IntegerArrayPool";

    @Override // com.bumptech.glide.load.engine.p146a.ArrayAdapterInterface
    /* renamed from: a */
    public String mo28234a() {
        return f13442a;
    }

    @Override // com.bumptech.glide.load.engine.p146a.ArrayAdapterInterface
    /* renamed from: b */
    public int mo28230b() {
        return 4;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public int mo28232a(int[] iArr) {
        return iArr.length;
    }

    /* renamed from: b */
    public int[] mo28233a(int i) {
        return new int[i];
    }
}

package com.bumptech.glide.load.p245b.p246a;

/* renamed from: com.bumptech.glide.load.b.a.i */
/* loaded from: classes.dex */
public final class IntegerArrayAdapter implements ArrayAdapterInterface<int[]> {
    @Override // com.bumptech.glide.load.p245b.p246a.ArrayAdapterInterface
    /* renamed from: a */
    public String mo11046a() {
        return "IntegerArrayPool";
    }

    @Override // com.bumptech.glide.load.p245b.p246a.ArrayAdapterInterface
    /* renamed from: b */
    public int mo11042b() {
        return 4;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public int mo11044a(int[] iArr) {
        return iArr.length;
    }

    /* renamed from: b */
    public int[] mo11045a(int i) {
        return new int[i];
    }
}

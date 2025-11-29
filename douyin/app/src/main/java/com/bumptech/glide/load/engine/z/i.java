package com.bumptech.glide.load.engine.z;

/* compiled from: IntegerArrayAdapter.java */
/* loaded from: classes.dex */
public final class i implements a<int[]> {

    /* renamed from: a  reason: collision with root package name */
    private static final String f3880a = "IntegerArrayPool";

    @Override // com.bumptech.glide.load.engine.z.a
    public int a() {
        return 4;
    }

    @Override // com.bumptech.glide.load.engine.z.a
    public String getTag() {
        return f3880a;
    }

    public int a(int[] iArr) {
        return iArr.length;
    }

    @Override // com.bumptech.glide.load.engine.z.a
    public int[] newArray(int i) {
        return new int[i];
    }
}

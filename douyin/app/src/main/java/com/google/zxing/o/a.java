package com.google.zxing.o;

import com.google.zxing.common.b;
import com.google.zxing.common.f;
import com.google.zxing.l;

/* compiled from: AztecDetectorResult.java */
/* loaded from: classes.dex */
public final class a extends f {

    /* renamed from: c  reason: collision with root package name */
    private final boolean f7422c;

    /* renamed from: d  reason: collision with root package name */
    private final int f7423d;
    private final int e;

    public a(b bVar, l[] lVarArr, boolean z, int i, int i2) {
        super(bVar, lVarArr);
        this.f7422c = z;
        this.f7423d = i;
        this.e = i2;
    }

    public int c() {
        return this.f7423d;
    }

    public int d() {
        return this.e;
    }

    public boolean e() {
        return this.f7422c;
    }
}

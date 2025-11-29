package com.google.android.exoplayer2;

import androidx.annotation.Nullable;

/* compiled from: RendererConfiguration.java */
/* loaded from: classes.dex */
public final class w {

    /* renamed from: b  reason: collision with root package name */
    public static final w f5720b = new w(0);

    /* renamed from: a  reason: collision with root package name */
    public final int f5721a;

    public w(int i) {
        this.f5721a = i;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && w.class == obj.getClass() && this.f5721a == ((w) obj).f5721a;
    }

    public int hashCode() {
        return this.f5721a;
    }
}

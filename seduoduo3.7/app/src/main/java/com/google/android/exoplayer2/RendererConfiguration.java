package com.google.android.exoplayer2;

import androidx.annotation.Nullable;

/* loaded from: classes.dex */
public final class RendererConfiguration {

    /* renamed from: a */
    public static final RendererConfiguration f14229a = new RendererConfiguration(false);

    /* renamed from: b */
    public final boolean f14230b;

    public RendererConfiguration(boolean z) {
        this.f14230b = z;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && RendererConfiguration.class == obj.getClass() && this.f14230b == ((RendererConfiguration) obj).f14230b;
    }

    public int hashCode() {
        return !this.f14230b ? 1 : 0;
    }
}

package com.google.android.exoplayer2;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Bundleable;
import com.google.common.base.Objects;
import p013c.p017b.p018a.p019a.C0774P;

/* loaded from: classes.dex */
public final class PercentageRating extends Rating {

    /* renamed from: b */
    public static final Bundleable.Creator<PercentageRating> f14167b = C0774P.f6558a;

    /* renamed from: c */
    public final float f14168c = -1.0f;

    public boolean equals(@Nullable Object obj) {
        return (obj instanceof PercentageRating) && this.f14168c == ((PercentageRating) obj).f14168c;
    }

    public int hashCode() {
        return Objects.m19051a(Float.valueOf(this.f14168c));
    }
}

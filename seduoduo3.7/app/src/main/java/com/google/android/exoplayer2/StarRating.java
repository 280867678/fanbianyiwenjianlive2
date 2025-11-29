package com.google.android.exoplayer2;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Bundleable;
import com.google.common.base.Objects;
import p013c.p017b.p018a.p019a.C0768J;

/* loaded from: classes.dex */
public final class StarRating extends Rating {

    /* renamed from: b */
    public static final Bundleable.Creator<StarRating> f14310b = C0768J.f6552a;

    /* renamed from: c */
    public final int f14311c;

    /* renamed from: d */
    public final float f14312d;

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof StarRating)) {
            return false;
        }
        StarRating starRating = (StarRating) obj;
        return this.f14311c == starRating.f14311c && this.f14312d == starRating.f14312d;
    }

    public int hashCode() {
        return Objects.m19051a(Integer.valueOf(this.f14311c), Float.valueOf(this.f14312d));
    }
}

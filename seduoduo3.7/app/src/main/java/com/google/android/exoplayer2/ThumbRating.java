package com.google.android.exoplayer2;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Bundleable;
import com.google.common.base.Objects;
import p013c.p017b.p018a.p019a.C0763E;

/* loaded from: classes.dex */
public final class ThumbRating extends Rating {

    /* renamed from: b */
    public static final Bundleable.Creator<ThumbRating> f14321b = C0763E.f6545a;

    /* renamed from: c */
    public final boolean f14322c = false;

    /* renamed from: d */
    public final boolean f14323d = false;

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof ThumbRating)) {
            return false;
        }
        ThumbRating thumbRating = (ThumbRating) obj;
        return this.f14323d == thumbRating.f14323d && this.f14322c == thumbRating.f14322c;
    }

    public int hashCode() {
        return Objects.m19051a(Boolean.valueOf(this.f14322c), Boolean.valueOf(this.f14323d));
    }
}

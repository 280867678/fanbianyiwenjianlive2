package com.google.android.exoplayer2;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Bundleable;
import com.google.common.base.Objects;
import p013c.p017b.p018a.p019a.C0761C;

/* loaded from: classes.dex */
public final class HeartRating extends Rating {

    /* renamed from: b */
    public static final Bundleable.Creator<HeartRating> f13979b = C0761C.f6543a;

    /* renamed from: c */
    public final boolean f13980c = false;

    /* renamed from: d */
    public final boolean f13981d = false;

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof HeartRating)) {
            return false;
        }
        HeartRating heartRating = (HeartRating) obj;
        return this.f13981d == heartRating.f13981d && this.f13980c == heartRating.f13980c;
    }

    public int hashCode() {
        return Objects.m19051a(Boolean.valueOf(this.f13980c), Boolean.valueOf(this.f13981d));
    }
}

package com.google.android.exoplayer2.trackselection;

import androidx.annotation.Nullable;
import java.util.Arrays;

/* compiled from: TrackSelectionArray.java */
/* loaded from: classes.dex */
public final class g {

    /* renamed from: a  reason: collision with root package name */
    public final int f5464a;

    /* renamed from: b  reason: collision with root package name */
    private final f[] f5465b;

    /* renamed from: c  reason: collision with root package name */
    private int f5466c;

    public g(f... fVarArr) {
        this.f5465b = fVarArr;
        this.f5464a = fVarArr.length;
    }

    @Nullable
    public f a(int i) {
        return this.f5465b[i];
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || g.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f5465b, ((g) obj).f5465b);
    }

    public int hashCode() {
        if (this.f5466c == 0) {
            this.f5466c = 527 + Arrays.hashCode(this.f5465b);
        }
        return this.f5466c;
    }

    public f[] a() {
        return (f[]) this.f5465b.clone();
    }
}

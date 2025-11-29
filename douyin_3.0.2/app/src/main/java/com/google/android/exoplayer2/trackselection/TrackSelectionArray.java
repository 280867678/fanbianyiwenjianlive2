package com.google.android.exoplayer2.trackselection;

import androidx.annotation.Nullable;
import java.util.Arrays;

/* renamed from: com.google.android.exoplayer2.trackselection.g */
/* loaded from: classes.dex */
public final class TrackSelectionArray {

    /* renamed from: a */
    public final int f17696a;

    /* renamed from: b */
    private final TrackSelection[] f17697b;

    /* renamed from: c */
    private int f17698c;

    public TrackSelectionArray(TrackSelection... fVarArr) {
        this.f17697b = fVarArr;
        this.f17696a = fVarArr.length;
    }

    @Nullable
    /* renamed from: a */
    public TrackSelection m20896a(int i) {
        return this.f17697b[i];
    }

    /* renamed from: a */
    public TrackSelection[] m20897a() {
        return (TrackSelection[]) this.f17697b.clone();
    }

    public int hashCode() {
        if (this.f17698c == 0) {
            this.f17698c = 527 + Arrays.hashCode(this.f17697b);
        }
        return this.f17698c;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f17697b, ((TrackSelectionArray) obj).f17697b);
    }
}

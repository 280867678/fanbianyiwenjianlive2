package com.google.android.exoplayer2.trackselection;

import androidx.annotation.Nullable;
import java.util.Arrays;

/* renamed from: com.google.android.exoplayer2.trackselection.g */
/* loaded from: classes.dex */
public final class TrackSelectionArray {

    /* renamed from: a */
    public final int f19722a;

    /* renamed from: b */
    private final TrackSelection[] f19723b;

    /* renamed from: c */
    private int f19724c;

    public TrackSelectionArray(TrackSelection... fVarArr) {
        this.f19723b = fVarArr;
        this.f19722a = fVarArr.length;
    }

    @Nullable
    /* renamed from: a */
    public TrackSelection m23481a(int i) {
        return this.f19723b[i];
    }

    /* renamed from: a */
    public TrackSelection[] m23482a() {
        return (TrackSelection[]) this.f19723b.clone();
    }

    public int hashCode() {
        if (this.f19724c == 0) {
            this.f19724c = 527 + Arrays.hashCode(this.f19723b);
        }
        return this.f19724c;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f19723b, ((TrackSelectionArray) obj).f19723b);
    }
}

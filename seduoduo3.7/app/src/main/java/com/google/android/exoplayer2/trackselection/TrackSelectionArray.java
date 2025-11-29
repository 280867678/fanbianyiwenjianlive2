package com.google.android.exoplayer2.trackselection;

import androidx.annotation.Nullable;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class TrackSelectionArray {

    /* renamed from: a */
    public final int f18562a;

    /* renamed from: b */
    public final TrackSelection[] f18563b;

    /* renamed from: c */
    public int f18564c;

    public TrackSelectionArray(TrackSelection... trackSelectionArr) {
        this.f18563b = trackSelectionArr;
        this.f18562a = trackSelectionArr.length;
    }

    @Nullable
    /* renamed from: a */
    public TrackSelection m26506a(int i) {
        return this.f18563b[i];
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || TrackSelectionArray.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f18563b, ((TrackSelectionArray) obj).f18563b);
    }

    public int hashCode() {
        if (this.f18564c == 0) {
            this.f18564c = 527 + Arrays.hashCode(this.f18563b);
        }
        return this.f18564c;
    }

    /* renamed from: a */
    public TrackSelection[] m26507a() {
        return (TrackSelection[]) this.f18563b.clone();
    }
}

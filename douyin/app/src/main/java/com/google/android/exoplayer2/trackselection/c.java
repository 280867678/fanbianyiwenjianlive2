package com.google.android.exoplayer2.trackselection;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.trackselection.f;

/* compiled from: FixedTrackSelection.java */
/* loaded from: classes.dex */
public final class c extends b {
    private final int g;
    @Nullable
    private final Object h;

    /* compiled from: FixedTrackSelection.java */
    /* loaded from: classes.dex */
    public static final class a implements f.a {

        /* renamed from: a  reason: collision with root package name */
        private final int f5456a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        private final Object f5457b;

        public a() {
            this.f5456a = 0;
            this.f5457b = null;
        }

        @Override // com.google.android.exoplayer2.trackselection.f.a
        public c a(TrackGroup trackGroup, int... iArr) {
            boolean z = true;
            if (iArr.length != 1) {
                z = false;
            }
            com.google.android.exoplayer2.util.a.a(z);
            return new c(trackGroup, iArr[0], this.f5456a, this.f5457b);
        }

        public a(int i, @Nullable Object obj) {
            this.f5456a = i;
            this.f5457b = obj;
        }
    }

    public c(TrackGroup trackGroup, int i) {
        this(trackGroup, i, 0, null);
    }

    @Override // com.google.android.exoplayer2.trackselection.f
    public void a(long j, long j2, long j3) {
    }

    @Override // com.google.android.exoplayer2.trackselection.f
    public int b() {
        return 0;
    }

    @Override // com.google.android.exoplayer2.trackselection.f
    public int g() {
        return this.g;
    }

    @Override // com.google.android.exoplayer2.trackselection.f
    @Nullable
    public Object h() {
        return this.h;
    }

    public c(TrackGroup trackGroup, int i, int i2, @Nullable Object obj) {
        super(trackGroup, i);
        this.g = i2;
        this.h = obj;
    }
}

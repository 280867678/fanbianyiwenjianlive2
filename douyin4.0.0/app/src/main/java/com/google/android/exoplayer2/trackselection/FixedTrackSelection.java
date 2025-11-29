package com.google.android.exoplayer2.trackselection;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.trackselection.TrackSelection;
import com.google.android.exoplayer2.util.Assertions;

/* renamed from: com.google.android.exoplayer2.trackselection.c */
/* loaded from: classes.dex */
public final class FixedTrackSelection extends BaseTrackSelection {

    /* renamed from: a */
    private final int f19703a;
    @Nullable

    /* renamed from: b */
    private final Object f19704b;

    @Override // com.google.android.exoplayer2.trackselection.TrackSelection
    /* renamed from: a */
    public int mo23500a() {
        return 0;
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelection
    /* renamed from: a */
    public void mo23496a(long j, long j2, long j3) {
    }

    /* compiled from: FixedTrackSelection.java */
    /* renamed from: com.google.android.exoplayer2.trackselection.c$a */
    /* loaded from: classes.dex */
    public static final class C2797a implements TrackSelection.AbstractC2800a {

        /* renamed from: a */
        private final int f19705a;
        @Nullable

        /* renamed from: b */
        private final Object f19706b;

        public C2797a() {
            this.f19705a = 0;
            this.f19706b = null;
        }

        public C2797a(int i, @Nullable Object obj) {
            this.f19705a = i;
            this.f19706b = obj;
        }

        /* renamed from: a */
        public FixedTrackSelection mo23483b(TrackGroup trackGroup, int... iArr) {
            boolean z = true;
            if (iArr.length != 1) {
                z = false;
            }
            Assertions.m22987a(z);
            return new FixedTrackSelection(trackGroup, iArr[0], this.f19705a, this.f19706b);
        }
    }

    public FixedTrackSelection(TrackGroup trackGroup, int i) {
        this(trackGroup, i, 0, null);
    }

    public FixedTrackSelection(TrackGroup trackGroup, int i, int i2, @Nullable Object obj) {
        super(trackGroup, i);
        this.f19703a = i2;
        this.f19704b = obj;
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelection
    /* renamed from: b */
    public int mo23493b() {
        return this.f19703a;
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelection
    @Nullable
    /* renamed from: c */
    public Object mo23491c() {
        return this.f19704b;
    }
}

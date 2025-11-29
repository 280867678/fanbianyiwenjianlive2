package com.google.android.exoplayer2.trackselection;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.trackselection.TrackSelection;
import com.google.android.exoplayer2.util.Assertions;

/* renamed from: com.google.android.exoplayer2.trackselection.c */
/* loaded from: classes.dex */
public final class FixedTrackSelection extends BaseTrackSelection {

    /* renamed from: a */
    private final int f17677a;
    @Nullable

    /* renamed from: b */
    private final Object f17678b;

    @Override // com.google.android.exoplayer2.trackselection.TrackSelection
    /* renamed from: a */
    public int mo20915a() {
        return 0;
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelection
    /* renamed from: a */
    public void mo20911a(long j, long j2, long j3) {
    }

    /* compiled from: FixedTrackSelection.java */
    /* renamed from: com.google.android.exoplayer2.trackselection.c$a */
    /* loaded from: classes.dex */
    public static final class C2435a implements TrackSelection.AbstractC2438a {

        /* renamed from: a */
        private final int f17679a;
        @Nullable

        /* renamed from: b */
        private final Object f17680b;

        public C2435a() {
            this.f17679a = 0;
            this.f17680b = null;
        }

        public C2435a(int i, @Nullable Object obj) {
            this.f17679a = i;
            this.f17680b = obj;
        }

        /* renamed from: a */
        public FixedTrackSelection mo20898b(TrackGroup trackGroup, int... iArr) {
            boolean z = true;
            if (iArr.length != 1) {
                z = false;
            }
            Assertions.m20402a(z);
            return new FixedTrackSelection(trackGroup, iArr[0], this.f17679a, this.f17680b);
        }
    }

    public FixedTrackSelection(TrackGroup trackGroup, int i) {
        this(trackGroup, i, 0, null);
    }

    public FixedTrackSelection(TrackGroup trackGroup, int i, int i2, @Nullable Object obj) {
        super(trackGroup, i);
        this.f17677a = i2;
        this.f17678b = obj;
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelection
    /* renamed from: b */
    public int mo20908b() {
        return this.f17677a;
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelection
    @Nullable
    /* renamed from: c */
    public Object mo20906c() {
        return this.f17678b;
    }
}

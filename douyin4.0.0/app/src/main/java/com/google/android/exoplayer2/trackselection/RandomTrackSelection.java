package com.google.android.exoplayer2.trackselection;

import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.trackselection.TrackSelection;
import java.util.Random;

/* renamed from: com.google.android.exoplayer2.trackselection.e */
/* loaded from: classes.dex */
public final class RandomTrackSelection extends BaseTrackSelection {

    /* renamed from: a */
    private final Random f19719a;

    /* renamed from: b */
    private int f19720b;

    @Override // com.google.android.exoplayer2.trackselection.TrackSelection
    /* renamed from: b */
    public int mo23493b() {
        return 3;
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelection
    @Nullable
    /* renamed from: c */
    public Object mo23491c() {
        return null;
    }

    /* compiled from: RandomTrackSelection.java */
    /* renamed from: com.google.android.exoplayer2.trackselection.e$a */
    /* loaded from: classes.dex */
    public static final class C2799a implements TrackSelection.AbstractC2800a {

        /* renamed from: a */
        private final Random f19721a;

        public C2799a() {
            this.f19721a = new Random();
        }

        public C2799a(int i) {
            this.f19721a = new Random(i);
        }

        /* renamed from: a */
        public RandomTrackSelection mo23483b(TrackGroup trackGroup, int... iArr) {
            return new RandomTrackSelection(trackGroup, iArr, this.f19721a);
        }
    }

    public RandomTrackSelection(TrackGroup trackGroup, int... iArr) {
        super(trackGroup, iArr);
        this.f19719a = new Random();
        this.f19720b = this.f19719a.nextInt(this.f19701h);
    }

    public RandomTrackSelection(TrackGroup trackGroup, int[] iArr, long j) {
        this(trackGroup, iArr, new Random(j));
    }

    public RandomTrackSelection(TrackGroup trackGroup, int[] iArr, Random random) {
        super(trackGroup, iArr);
        this.f19719a = random;
        this.f19720b = random.nextInt(this.f19701h);
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelection
    /* renamed from: a */
    public void mo23496a(long j, long j2, long j3) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        int i = 0;
        for (int i2 = 0; i2 < this.f19701h; i2++) {
            if (!m23521b(i2, elapsedRealtime)) {
                i++;
            }
        }
        this.f19720b = this.f19719a.nextInt(i);
        if (i != this.f19701h) {
            int i3 = 0;
            for (int i4 = 0; i4 < this.f19701h; i4++) {
                if (!m23521b(i4, elapsedRealtime)) {
                    i3++;
                    if (this.f19720b == i3) {
                        this.f19720b = i4;
                        return;
                    }
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelection
    /* renamed from: a */
    public int mo23500a() {
        return this.f19720b;
    }
}

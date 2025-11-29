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
    private final Random f17693a;

    /* renamed from: b */
    private int f17694b;

    @Override // com.google.android.exoplayer2.trackselection.TrackSelection
    /* renamed from: b */
    public int mo20908b() {
        return 3;
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelection
    @Nullable
    /* renamed from: c */
    public Object mo20906c() {
        return null;
    }

    /* compiled from: RandomTrackSelection.java */
    /* renamed from: com.google.android.exoplayer2.trackselection.e$a */
    /* loaded from: classes.dex */
    public static final class C2437a implements TrackSelection.AbstractC2438a {

        /* renamed from: a */
        private final Random f17695a;

        public C2437a() {
            this.f17695a = new Random();
        }

        public C2437a(int i) {
            this.f17695a = new Random(i);
        }

        /* renamed from: a */
        public RandomTrackSelection mo20898b(TrackGroup trackGroup, int... iArr) {
            return new RandomTrackSelection(trackGroup, iArr, this.f17695a);
        }
    }

    public RandomTrackSelection(TrackGroup trackGroup, int... iArr) {
        super(trackGroup, iArr);
        this.f17693a = new Random();
        this.f17694b = this.f17693a.nextInt(this.f17675h);
    }

    public RandomTrackSelection(TrackGroup trackGroup, int[] iArr, long j) {
        this(trackGroup, iArr, new Random(j));
    }

    public RandomTrackSelection(TrackGroup trackGroup, int[] iArr, Random random) {
        super(trackGroup, iArr);
        this.f17693a = random;
        this.f17694b = random.nextInt(this.f17675h);
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelection
    /* renamed from: a */
    public void mo20911a(long j, long j2, long j3) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        int i = 0;
        for (int i2 = 0; i2 < this.f17675h; i2++) {
            if (!m20936b(i2, elapsedRealtime)) {
                i++;
            }
        }
        this.f17694b = this.f17693a.nextInt(i);
        if (i != this.f17675h) {
            int i3 = 0;
            for (int i4 = 0; i4 < this.f17675h; i4++) {
                if (!m20936b(i4, elapsedRealtime)) {
                    i3++;
                    if (this.f17694b == i3) {
                        this.f17694b = i4;
                        return;
                    }
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelection
    /* renamed from: a */
    public int mo20915a() {
        return this.f17694b;
    }
}

package com.google.android.exoplayer2.trackselection;

import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.trackselection.f;
import java.util.Random;

/* compiled from: RandomTrackSelection.java */
/* loaded from: classes.dex */
public final class e extends b {
    private final Random g;
    private int h;

    /* compiled from: RandomTrackSelection.java */
    /* loaded from: classes.dex */
    public static final class a implements f.a {

        /* renamed from: a  reason: collision with root package name */
        private final Random f5463a;

        public a() {
            this.f5463a = new Random();
        }

        @Override // com.google.android.exoplayer2.trackselection.f.a
        public e a(TrackGroup trackGroup, int... iArr) {
            return new e(trackGroup, iArr, this.f5463a);
        }

        public a(int i) {
            this.f5463a = new Random(i);
        }
    }

    public e(TrackGroup trackGroup, int... iArr) {
        super(trackGroup, iArr);
        this.g = new Random();
        this.h = this.g.nextInt(this.f5453b);
    }

    @Override // com.google.android.exoplayer2.trackselection.f
    public void a(long j, long j2, long j3) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        int i = 0;
        for (int i2 = 0; i2 < this.f5453b; i2++) {
            if (!b(i2, elapsedRealtime)) {
                i++;
            }
        }
        this.h = this.g.nextInt(i);
        if (i != this.f5453b) {
            int i3 = 0;
            for (int i4 = 0; i4 < this.f5453b; i4++) {
                if (!b(i4, elapsedRealtime)) {
                    i3++;
                    if (this.h == i3) {
                        this.h = i4;
                        return;
                    }
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.trackselection.f
    public int b() {
        return this.h;
    }

    @Override // com.google.android.exoplayer2.trackselection.f
    public int g() {
        return 3;
    }

    @Override // com.google.android.exoplayer2.trackselection.f
    @Nullable
    public Object h() {
        return null;
    }

    public e(TrackGroup trackGroup, int[] iArr, long j) {
        this(trackGroup, iArr, new Random(j));
    }

    public e(TrackGroup trackGroup, int[] iArr, Random random) {
        super(trackGroup, iArr);
        this.g = random;
        this.h = random.nextInt(this.f5453b);
    }
}

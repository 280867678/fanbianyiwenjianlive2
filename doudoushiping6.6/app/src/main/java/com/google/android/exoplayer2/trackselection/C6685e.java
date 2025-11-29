package com.google.android.exoplayer2.trackselection;

import android.os.SystemClock;
import android.support.annotation.AbstractC0209ag;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.trackselection.AbstractC6687f;
import java.util.Random;

/* renamed from: com.google.android.exoplayer2.trackselection.e */
/* loaded from: classes4.dex */
public final class C6685e extends AbstractC6678b {

    /* renamed from: a */
    private final Random f21836a;

    /* renamed from: b */
    private int f21837b;

    @Override // com.google.android.exoplayer2.trackselection.AbstractC6687f
    /* renamed from: b */
    public int mo48332b() {
        return 3;
    }

    @Override // com.google.android.exoplayer2.trackselection.AbstractC6687f
    @AbstractC0209ag
    /* renamed from: c */
    public Object mo48330c() {
        return null;
    }

    /* renamed from: com.google.android.exoplayer2.trackselection.e$a */
    /* loaded from: classes4.dex */
    public static final class C6686a implements AbstractC6687f.AbstractC6688a {

        /* renamed from: a */
        private final Random f21838a;

        public C6686a() {
            this.f21838a = new Random();
        }

        public C6686a(int i) {
            this.f21838a = new Random(i);
        }

        /* renamed from: a */
        public C6685e mo48322b(TrackGroup trackGroup, int... iArr) {
            return new C6685e(trackGroup, iArr, this.f21838a);
        }
    }

    public C6685e(TrackGroup trackGroup, int... iArr) {
        super(trackGroup, iArr);
        this.f21836a = new Random();
        this.f21837b = this.f21836a.nextInt(this.f21818h);
    }

    public C6685e(TrackGroup trackGroup, int[] iArr, long j) {
        this(trackGroup, iArr, new Random(j));
    }

    public C6685e(TrackGroup trackGroup, int[] iArr, Random random) {
        super(trackGroup, iArr);
        this.f21836a = random;
        this.f21837b = random.nextInt(this.f21818h);
    }

    @Override // com.google.android.exoplayer2.trackselection.AbstractC6687f
    /* renamed from: a */
    public void mo48335a(long j, long j2, long j3) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        int i = 0;
        for (int i2 = 0; i2 < this.f21818h; i2++) {
            if (!m48360b(i2, elapsedRealtime)) {
                i++;
            }
        }
        this.f21837b = this.f21836a.nextInt(i);
        if (i != this.f21818h) {
            int i3 = 0;
            for (int i4 = 0; i4 < this.f21818h; i4++) {
                if (!m48360b(i4, elapsedRealtime)) {
                    i3++;
                    if (this.f21837b == i3) {
                        this.f21837b = i4;
                        return;
                    }
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.trackselection.AbstractC6687f
    /* renamed from: a */
    public int mo48339a() {
        return this.f21837b;
    }
}

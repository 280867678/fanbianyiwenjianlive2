package com.google.android.exoplayer2.audio;

import android.annotation.TargetApi;
import android.media.AudioTimestamp;
import android.media.AudioTrack;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C2423C;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.google.android.exoplayer2.util.C2855ab;

/* renamed from: com.google.android.exoplayer2.audio.e */
/* loaded from: classes.dex */
final class AudioTimestampPoller {

    /* renamed from: a */
    private static final int f15462a = 0;

    /* renamed from: b */
    private static final int f15463b = 1;

    /* renamed from: c */
    private static final int f15464c = 2;

    /* renamed from: d */
    private static final int f15465d = 3;

    /* renamed from: e */
    private static final int f15466e = 4;

    /* renamed from: f */
    private static final int f15467f = 5000;

    /* renamed from: g */
    private static final int f15468g = 10000000;

    /* renamed from: h */
    private static final int f15469h = 500000;

    /* renamed from: i */
    private static final int f15470i = 500000;
    @Nullable

    /* renamed from: j */
    private final C2463a f15471j;

    /* renamed from: k */
    private int f15472k;

    /* renamed from: l */
    private long f15473l;

    /* renamed from: m */
    private long f15474m;

    /* renamed from: n */
    private long f15475n;

    /* renamed from: o */
    private long f15476o;

    public AudioTimestampPoller(AudioTrack audioTrack) {
        if (C2855ab.f20360a >= 19) {
            this.f15471j = new C2463a(audioTrack);
            m26125e();
            return;
        }
        this.f15471j = null;
        m26130a(3);
    }

    /* renamed from: a */
    public boolean m26129a(long j) {
        C2463a aVar = this.f15471j;
        if (aVar == null || j - this.f15475n < this.f15474m) {
            return false;
        }
        this.f15475n = j;
        boolean a = aVar.m26122a();
        switch (this.f15472k) {
            case 0:
                if (a) {
                    if (this.f15471j.m26121b() < this.f15473l) {
                        return false;
                    }
                    this.f15476o = this.f15471j.m26120c();
                    m26130a(1);
                    return a;
                } else if (j - this.f15473l <= 500000) {
                    return a;
                } else {
                    m26130a(3);
                    return a;
                }
            case 1:
                if (!a) {
                    m26125e();
                    return a;
                } else if (this.f15471j.m26120c() <= this.f15476o) {
                    return a;
                } else {
                    m26130a(2);
                    return a;
                }
            case 2:
                if (a) {
                    return a;
                }
                m26125e();
                return a;
            case 3:
                if (!a) {
                    return a;
                }
                m26125e();
                return a;
            case 4:
                return a;
            default:
                throw new IllegalStateException();
        }
    }

    /* renamed from: a */
    public void m26131a() {
        m26130a(4);
    }

    /* renamed from: b */
    public void m26128b() {
        if (this.f15472k == 4) {
            m26125e();
        }
    }

    /* renamed from: c */
    public boolean m26127c() {
        int i = this.f15472k;
        return i == 1 || i == 2;
    }

    /* renamed from: d */
    public boolean m26126d() {
        return this.f15472k == 2;
    }

    /* renamed from: e */
    public void m26125e() {
        if (this.f15471j != null) {
            m26130a(0);
        }
    }

    /* renamed from: f */
    public long m26124f() {
        C2463a aVar = this.f15471j;
        return aVar != null ? aVar.m26121b() : C2423C.f15137b;
    }

    /* renamed from: g */
    public long m26123g() {
        C2463a aVar = this.f15471j;
        if (aVar != null) {
            return aVar.m26120c();
        }
        return -1L;
    }

    /* renamed from: a */
    private void m26130a(int i) {
        this.f15472k = i;
        switch (i) {
            case 0:
                this.f15475n = 0L;
                this.f15476o = -1L;
                this.f15473l = System.nanoTime() / 1000;
                this.f15474m = DefaultRenderersFactory.f15193a;
                return;
            case 1:
                this.f15474m = DefaultRenderersFactory.f15193a;
                return;
            case 2:
            case 3:
                this.f15474m = 10000000L;
                return;
            case 4:
                this.f15474m = 500000L;
                return;
            default:
                throw new IllegalStateException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AudioTimestampPoller.java */
    @TargetApi(19)
    /* renamed from: com.google.android.exoplayer2.audio.e$a */
    /* loaded from: classes.dex */
    public static final class C2463a {

        /* renamed from: a */
        private final AudioTrack f15477a;

        /* renamed from: b */
        private final AudioTimestamp f15478b = new AudioTimestamp();

        /* renamed from: c */
        private long f15479c;

        /* renamed from: d */
        private long f15480d;

        /* renamed from: e */
        private long f15481e;

        public C2463a(AudioTrack audioTrack) {
            this.f15477a = audioTrack;
        }

        /* renamed from: a */
        public boolean m26122a() {
            boolean timestamp = this.f15477a.getTimestamp(this.f15478b);
            if (timestamp) {
                long j = this.f15478b.framePosition;
                if (this.f15480d > j) {
                    this.f15479c++;
                }
                this.f15480d = j;
                this.f15481e = j + (this.f15479c << 32);
            }
            return timestamp;
        }

        /* renamed from: b */
        public long m26121b() {
            return this.f15478b.nanoTime / 1000;
        }

        /* renamed from: c */
        public long m26120c() {
            return this.f15481e;
        }
    }
}

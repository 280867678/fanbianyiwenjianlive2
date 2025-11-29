package com.google.android.exoplayer2.audio;

import android.annotation.TargetApi;
import android.media.AudioTimestamp;
import android.media.AudioTrack;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C2061C;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.google.android.exoplayer2.util.C2493ab;

/* renamed from: com.google.android.exoplayer2.audio.e */
/* loaded from: classes.dex */
final class AudioTimestampPoller {

    /* renamed from: a */
    private static final int f13436a = 0;

    /* renamed from: b */
    private static final int f13437b = 1;

    /* renamed from: c */
    private static final int f13438c = 2;

    /* renamed from: d */
    private static final int f13439d = 3;

    /* renamed from: e */
    private static final int f13440e = 4;

    /* renamed from: f */
    private static final int f13441f = 5000;

    /* renamed from: g */
    private static final int f13442g = 10000000;

    /* renamed from: h */
    private static final int f13443h = 500000;

    /* renamed from: i */
    private static final int f13444i = 500000;
    @Nullable

    /* renamed from: j */
    private final C2101a f13445j;

    /* renamed from: k */
    private int f13446k;

    /* renamed from: l */
    private long f13447l;

    /* renamed from: m */
    private long f13448m;

    /* renamed from: n */
    private long f13449n;

    /* renamed from: o */
    private long f13450o;

    public AudioTimestampPoller(AudioTrack audioTrack) {
        if (C2493ab.f18334a >= 19) {
            this.f13445j = new C2101a(audioTrack);
            m23540e();
            return;
        }
        this.f13445j = null;
        m23545a(3);
    }

    /* renamed from: a */
    public boolean m23544a(long j) {
        C2101a aVar = this.f13445j;
        if (aVar == null || j - this.f13449n < this.f13448m) {
            return false;
        }
        this.f13449n = j;
        boolean a = aVar.m23537a();
        switch (this.f13446k) {
            case 0:
                if (a) {
                    if (this.f13445j.m23536b() < this.f13447l) {
                        return false;
                    }
                    this.f13450o = this.f13445j.m23535c();
                    m23545a(1);
                    return a;
                } else if (j - this.f13447l <= 500000) {
                    return a;
                } else {
                    m23545a(3);
                    return a;
                }
            case 1:
                if (!a) {
                    m23540e();
                    return a;
                } else if (this.f13445j.m23535c() <= this.f13450o) {
                    return a;
                } else {
                    m23545a(2);
                    return a;
                }
            case 2:
                if (a) {
                    return a;
                }
                m23540e();
                return a;
            case 3:
                if (!a) {
                    return a;
                }
                m23540e();
                return a;
            case 4:
                return a;
            default:
                throw new IllegalStateException();
        }
    }

    /* renamed from: a */
    public void m23546a() {
        m23545a(4);
    }

    /* renamed from: b */
    public void m23543b() {
        if (this.f13446k == 4) {
            m23540e();
        }
    }

    /* renamed from: c */
    public boolean m23542c() {
        int i = this.f13446k;
        return i == 1 || i == 2;
    }

    /* renamed from: d */
    public boolean m23541d() {
        return this.f13446k == 2;
    }

    /* renamed from: e */
    public void m23540e() {
        if (this.f13445j != null) {
            m23545a(0);
        }
    }

    /* renamed from: f */
    public long m23539f() {
        C2101a aVar = this.f13445j;
        return aVar != null ? aVar.m23536b() : C2061C.f13111b;
    }

    /* renamed from: g */
    public long m23538g() {
        C2101a aVar = this.f13445j;
        if (aVar != null) {
            return aVar.m23535c();
        }
        return -1L;
    }

    /* renamed from: a */
    private void m23545a(int i) {
        this.f13446k = i;
        switch (i) {
            case 0:
                this.f13449n = 0L;
                this.f13450o = -1L;
                this.f13447l = System.nanoTime() / 1000;
                this.f13448m = DefaultRenderersFactory.f13167a;
                return;
            case 1:
                this.f13448m = DefaultRenderersFactory.f13167a;
                return;
            case 2:
            case 3:
                this.f13448m = 10000000L;
                return;
            case 4:
                this.f13448m = 500000L;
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
    public static final class C2101a {

        /* renamed from: a */
        private final AudioTrack f13451a;

        /* renamed from: b */
        private final AudioTimestamp f13452b = new AudioTimestamp();

        /* renamed from: c */
        private long f13453c;

        /* renamed from: d */
        private long f13454d;

        /* renamed from: e */
        private long f13455e;

        public C2101a(AudioTrack audioTrack) {
            this.f13451a = audioTrack;
        }

        /* renamed from: a */
        public boolean m23537a() {
            boolean timestamp = this.f13451a.getTimestamp(this.f13452b);
            if (timestamp) {
                long j = this.f13452b.framePosition;
                if (this.f13454d > j) {
                    this.f13453c++;
                }
                this.f13454d = j;
                this.f13455e = j + (this.f13453c << 32);
            }
            return timestamp;
        }

        /* renamed from: b */
        public long m23536b() {
            return this.f13452b.nanoTime / 1000;
        }

        /* renamed from: c */
        public long m23535c() {
            return this.f13455e;
        }
    }
}

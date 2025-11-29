package tencent.p741x4;

import android.media.AudioTimestamp;
import android.media.AudioTrack;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.x4.u */
/* loaded from: classes.dex */
public final class AudioTimestampPoller {

    /* renamed from: a */
    public final C6713a f25057a;

    /* renamed from: b */
    public int f25058b;

    /* renamed from: c */
    public long f25059c;

    /* renamed from: d */
    public long f25060d;

    /* renamed from: e */
    public long f25061e;

    /* renamed from: f */
    public long f25062f;

    /* compiled from: AudioTimestampPoller.java */
    /* renamed from: tencent.x4.u$a */
    /* loaded from: classes.dex */
    public static final class C6713a {

        /* renamed from: a */
        public final AudioTrack f25063a;

        /* renamed from: b */
        public final AudioTimestamp f25064b = new AudioTimestamp();

        /* renamed from: c */
        public long f25065c;

        /* renamed from: d */
        public long f25066d;

        /* renamed from: e */
        public long f25067e;

        public C6713a(AudioTrack audioTrack) {
            this.f25063a = audioTrack;
        }
    }

    public AudioTimestampPoller(AudioTrack audioTrack) {
        if (C6958m0.f26345a >= 19) {
            this.f25057a = new C6713a(audioTrack);
            m1424a();
            return;
        }
        this.f25057a = null;
        m1423b(3);
    }

    /* renamed from: a */
    public void m1424a() {
        if (this.f25057a != null) {
            m1423b(0);
        }
    }

    /* renamed from: b */
    public final void m1423b(int i) {
        this.f25058b = i;
        if (i == 0) {
            this.f25061e = 0L;
            this.f25062f = -1L;
            this.f25059c = System.nanoTime() / 1000;
            this.f25060d = 10000L;
        } else if (i == 1) {
            this.f25060d = 10000L;
        } else if (i == 2 || i == 3) {
            this.f25060d = 10000000L;
        } else if (i == 4) {
            this.f25060d = 500000L;
        } else {
            throw new IllegalStateException();
        }
    }
}

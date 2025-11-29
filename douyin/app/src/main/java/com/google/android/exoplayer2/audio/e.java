package com.google.android.exoplayer2.audio;

import android.annotation.TargetApi;
import android.media.AudioTimestamp;
import android.media.AudioTrack;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.google.android.exoplayer2.util.b0;

/* compiled from: AudioTimestampPoller.java */
/* loaded from: classes.dex */
final class e {
    private static final int g = 0;
    private static final int h = 1;
    private static final int i = 2;
    private static final int j = 3;
    private static final int k = 4;
    private static final int l = 5000;
    private static final int m = 10000000;
    private static final int n = 500000;
    private static final int o = 500000;
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final a f4489a;

    /* renamed from: b  reason: collision with root package name */
    private int f4490b;

    /* renamed from: c  reason: collision with root package name */
    private long f4491c;

    /* renamed from: d  reason: collision with root package name */
    private long f4492d;
    private long e;
    private long f;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AudioTimestampPoller.java */
    @TargetApi(19)
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final AudioTrack f4493a;

        /* renamed from: b  reason: collision with root package name */
        private final AudioTimestamp f4494b = new AudioTimestamp();

        /* renamed from: c  reason: collision with root package name */
        private long f4495c;

        /* renamed from: d  reason: collision with root package name */
        private long f4496d;
        private long e;

        public a(AudioTrack audioTrack) {
            this.f4493a = audioTrack;
        }

        public long a() {
            return this.e;
        }

        public long b() {
            return this.f4494b.nanoTime / 1000;
        }

        public boolean c() {
            boolean timestamp = this.f4493a.getTimestamp(this.f4494b);
            if (timestamp) {
                long j = this.f4494b.framePosition;
                if (this.f4496d > j) {
                    this.f4495c++;
                }
                this.f4496d = j;
                this.e = j + (this.f4495c << 32);
            }
            return timestamp;
        }
    }

    public e(AudioTrack audioTrack) {
        if (b0.f5637a >= 19) {
            this.f4489a = new a(audioTrack);
            g();
            return;
        }
        this.f4489a = null;
        a(3);
    }

    public boolean a(long j2) {
        a aVar = this.f4489a;
        if (aVar == null || j2 - this.e < this.f4492d) {
            return false;
        }
        this.e = j2;
        boolean c2 = aVar.c();
        int i2 = this.f4490b;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 == 4) {
                            return c2;
                        }
                        throw new IllegalStateException();
                    } else if (!c2) {
                        return c2;
                    } else {
                        g();
                        return c2;
                    }
                } else if (c2) {
                    return c2;
                } else {
                    g();
                    return c2;
                }
            } else if (!c2) {
                g();
                return c2;
            } else if (this.f4489a.a() <= this.f) {
                return c2;
            } else {
                a(2);
                return c2;
            }
        } else if (c2) {
            if (this.f4489a.b() < this.f4491c) {
                return false;
            }
            this.f = this.f4489a.a();
            a(1);
            return c2;
        } else if (j2 - this.f4491c <= 500000) {
            return c2;
        } else {
            a(3);
            return c2;
        }
    }

    public long b() {
        a aVar = this.f4489a;
        if (aVar != null) {
            return aVar.a();
        }
        return -1L;
    }

    public long c() {
        a aVar = this.f4489a;
        return aVar != null ? aVar.b() : C.f4435b;
    }

    public boolean d() {
        int i2 = this.f4490b;
        return i2 == 1 || i2 == 2;
    }

    public boolean e() {
        return this.f4490b == 2;
    }

    public void f() {
        a(4);
    }

    public void g() {
        if (this.f4489a != null) {
            a(0);
        }
    }

    public void a() {
        if (this.f4490b == 4) {
            g();
        }
    }

    private void a(int i2) {
        this.f4490b = i2;
        if (i2 == 0) {
            this.e = 0L;
            this.f = -1L;
            this.f4491c = System.nanoTime() / 1000;
            this.f4492d = DefaultRenderersFactory.e;
        } else if (i2 == 1) {
            this.f4492d = DefaultRenderersFactory.e;
        } else if (i2 == 2 || i2 == 3) {
            this.f4492d = 10000000L;
        } else if (i2 == 4) {
            this.f4492d = 500000L;
        } else {
            throw new IllegalStateException();
        }
    }
}

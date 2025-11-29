package com.google.android.exoplayer2.audio;

import android.annotation.TargetApi;
import android.media.AudioTimestamp;
import android.media.AudioTrack;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Util;

/* loaded from: classes.dex */
public final class AudioTimestampPoller {
    @Nullable

    /* renamed from: a */
    public final AudioTimestampV19 f14578a;

    /* renamed from: b */
    public int f14579b;

    /* renamed from: c */
    public long f14580c;

    /* renamed from: d */
    public long f14581d;

    /* renamed from: e */
    public long f14582e;

    /* renamed from: f */
    public long f14583f;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class AudioTimestampV19 {

        /* renamed from: a */
        public final AudioTrack f14584a;

        /* renamed from: b */
        public final AudioTimestamp f14585b = new AudioTimestamp();

        /* renamed from: c */
        public long f14586c;

        /* renamed from: d */
        public long f14587d;

        /* renamed from: e */
        public long f14588e;

        public AudioTimestampV19(AudioTrack audioTrack) {
            this.f14584a = audioTrack;
        }

        /* renamed from: a */
        public long m29848a() {
            return this.f14588e;
        }

        /* renamed from: b */
        public long m29847b() {
            return this.f14585b.nanoTime / 1000;
        }

        /* renamed from: c */
        public boolean m29846c() {
            boolean timestamp = this.f14584a.getTimestamp(this.f14585b);
            if (timestamp) {
                long j = this.f14585b.framePosition;
                if (this.f14587d > j) {
                    this.f14586c++;
                }
                this.f14587d = j;
                this.f14588e = j + (this.f14586c << 32);
            }
            return timestamp;
        }
    }

    public AudioTimestampPoller(AudioTrack audioTrack) {
        if (Util.f19577a >= 19) {
            this.f14578a = new AudioTimestampV19(audioTrack);
            m29849f();
            return;
        }
        this.f14578a = null;
        m29855a(3);
    }

    @TargetApi(19)
    /* renamed from: a */
    public boolean m29854a(long j) {
        AudioTimestampV19 audioTimestampV19 = this.f14578a;
        if (audioTimestampV19 == null || j - this.f14582e < this.f14581d) {
            return false;
        }
        this.f14582e = j;
        boolean c = audioTimestampV19.m29846c();
        int i = this.f14579b;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            return c;
                        }
                        throw new IllegalStateException();
                    } else if (!c) {
                        return c;
                    } else {
                        m29849f();
                        return c;
                    }
                } else if (c) {
                    return c;
                } else {
                    m29849f();
                    return c;
                }
            } else if (!c) {
                m29849f();
                return c;
            } else if (this.f14578a.m29848a() <= this.f14583f) {
                return c;
            } else {
                m29855a(2);
                return c;
            }
        } else if (c) {
            if (this.f14578a.m29847b() < this.f14580c) {
                return false;
            }
            this.f14583f = this.f14578a.m29848a();
            m29855a(1);
            return c;
        } else if (j - this.f14580c <= 500000) {
            return c;
        } else {
            m29855a(3);
            return c;
        }
    }

    @TargetApi(19)
    /* renamed from: b */
    public long m29853b() {
        AudioTimestampV19 audioTimestampV19 = this.f14578a;
        if (audioTimestampV19 != null) {
            return audioTimestampV19.m29848a();
        }
        return -1L;
    }

    @TargetApi(19)
    /* renamed from: c */
    public long m29852c() {
        AudioTimestampV19 audioTimestampV19 = this.f14578a;
        if (audioTimestampV19 != null) {
            return audioTimestampV19.m29847b();
        }
        return -9223372036854775807L;
    }

    /* renamed from: d */
    public boolean m29851d() {
        return this.f14579b == 2;
    }

    /* renamed from: e */
    public void m29850e() {
        m29855a(4);
    }

    /* renamed from: f */
    public void m29849f() {
        if (this.f14578a != null) {
            m29855a(0);
        }
    }

    /* renamed from: a */
    public void m29856a() {
        if (this.f14579b == 4) {
            m29849f();
        }
    }

    /* renamed from: a */
    public final void m29855a(int i) {
        this.f14579b = i;
        if (i == 0) {
            this.f14582e = 0L;
            this.f14583f = -1L;
            this.f14580c = System.nanoTime() / 1000;
            this.f14581d = 10000L;
        } else if (i == 1) {
            this.f14581d = 10000L;
        } else if (i == 2 || i == 3) {
            this.f14581d = 10000000L;
        } else if (i == 4) {
            this.f14581d = 500000L;
        } else {
            throw new IllegalStateException();
        }
    }
}

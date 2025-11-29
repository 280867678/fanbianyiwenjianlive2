package com.google.android.exoplayer2.source;

import android.os.Handler;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.upstream.Allocator;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.source.s */
/* loaded from: classes.dex */
public interface MediaSource {

    /* compiled from: MediaSource.java */
    /* renamed from: com.google.android.exoplayer2.source.s$b */
    /* loaded from: classes.dex */
    public interface AbstractC2368b {
        /* renamed from: a */
        void mo21545a(MediaSource sVar, Timeline acVar, @Nullable Object obj);
    }

    /* renamed from: a */
    MediaPeriod mo21503a(C2367a aVar, Allocator bVar);

    /* renamed from: a */
    void mo21551a(Handler handler, MediaSourceEventListener tVar);

    /* renamed from: a */
    void mo21550a(ExoPlayer hVar, boolean z, AbstractC2368b bVar);

    /* renamed from: a */
    void mo21504a(MediaPeriod rVar);

    /* renamed from: a */
    void mo21549a(AbstractC2368b bVar);

    /* renamed from: a */
    void mo21548a(MediaSourceEventListener tVar);

    /* renamed from: b */
    void mo21498b() throws IOException;

    /* compiled from: MediaSource.java */
    /* renamed from: com.google.android.exoplayer2.source.s$a */
    /* loaded from: classes.dex */
    public static final class C2367a {

        /* renamed from: a */
        public final int f16663a;

        /* renamed from: b */
        public final int f16664b;

        /* renamed from: c */
        public final int f16665c;

        /* renamed from: d */
        public final long f16666d;

        public C2367a(int i) {
            this(i, -1L);
        }

        public C2367a(int i, long j) {
            this(i, -1, -1, j);
        }

        public C2367a(int i, int i2, int i3, long j) {
            this.f16663a = i;
            this.f16664b = i2;
            this.f16665c = i3;
            this.f16666d = j;
        }

        /* renamed from: a */
        public C2367a m21546a(int i) {
            return this.f16663a == i ? this : new C2367a(i, this.f16664b, this.f16665c, this.f16666d);
        }

        /* renamed from: a */
        public boolean m21547a() {
            return this.f16664b != -1;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            C2367a aVar = (C2367a) obj;
            return this.f16663a == aVar.f16663a && this.f16664b == aVar.f16664b && this.f16665c == aVar.f16665c && this.f16666d == aVar.f16666d;
        }

        public int hashCode() {
            return ((((((527 + this.f16663a) * 31) + this.f16664b) * 31) + this.f16665c) * 31) + ((int) this.f16666d);
        }
    }
}

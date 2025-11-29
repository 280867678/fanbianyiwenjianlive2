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
    public interface AbstractC2730b {
        /* renamed from: a */
        void mo24130a(MediaSource sVar, Timeline acVar, @Nullable Object obj);
    }

    /* renamed from: a */
    MediaPeriod mo24088a(C2729a aVar, Allocator bVar);

    /* renamed from: a */
    void mo24136a(Handler handler, MediaSourceEventListener tVar);

    /* renamed from: a */
    void mo24135a(ExoPlayer hVar, boolean z, AbstractC2730b bVar);

    /* renamed from: a */
    void mo24089a(MediaPeriod rVar);

    /* renamed from: a */
    void mo24134a(AbstractC2730b bVar);

    /* renamed from: a */
    void mo24133a(MediaSourceEventListener tVar);

    /* renamed from: b */
    void mo24083b() throws IOException;

    /* compiled from: MediaSource.java */
    /* renamed from: com.google.android.exoplayer2.source.s$a */
    /* loaded from: classes.dex */
    public static final class C2729a {

        /* renamed from: a */
        public final int f18689a;

        /* renamed from: b */
        public final int f18690b;

        /* renamed from: c */
        public final int f18691c;

        /* renamed from: d */
        public final long f18692d;

        public C2729a(int i) {
            this(i, -1L);
        }

        public C2729a(int i, long j) {
            this(i, -1, -1, j);
        }

        public C2729a(int i, int i2, int i3, long j) {
            this.f18689a = i;
            this.f18690b = i2;
            this.f18691c = i3;
            this.f18692d = j;
        }

        /* renamed from: a */
        public C2729a m24131a(int i) {
            return this.f18689a == i ? this : new C2729a(i, this.f18690b, this.f18691c, this.f18692d);
        }

        /* renamed from: a */
        public boolean m24132a() {
            return this.f18690b != -1;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            C2729a aVar = (C2729a) obj;
            return this.f18689a == aVar.f18689a && this.f18690b == aVar.f18690b && this.f18691c == aVar.f18691c && this.f18692d == aVar.f18692d;
        }

        public int hashCode() {
            return ((((((527 + this.f18689a) * 31) + this.f18690b) * 31) + this.f18691c) * 31) + ((int) this.f18692d);
        }
    }
}

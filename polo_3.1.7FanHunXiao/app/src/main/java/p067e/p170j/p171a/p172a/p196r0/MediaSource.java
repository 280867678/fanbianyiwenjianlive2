package p067e.p170j.p171a.p172a.p196r0;

import android.os.Handler;
import android.support.annotation.Nullable;
import java.io.IOException;
import p067e.p170j.p171a.p172a.ExoPlayer;
import p067e.p170j.p171a.p172a.Timeline;
import p067e.p170j.p171a.p172a.p217v0.AbstractC4617a0;
import p067e.p170j.p171a.p172a.p217v0.Allocator;

/* renamed from: e.j.a.a.r0.z */
/* loaded from: classes.dex */
public interface MediaSource {

    /* compiled from: MediaSource.java */
    /* renamed from: e.j.a.a.r0.z$a */
    /* loaded from: classes.dex */
    public static final class C4574a {

        /* renamed from: a */
        public final Object f15708a;

        /* renamed from: b */
        public final int f15709b;

        /* renamed from: c */
        public final int f15710c;

        /* renamed from: d */
        public final long f15711d;

        /* renamed from: e */
        public final long f15712e;

        public C4574a(Object obj) {
            this(obj, -1L);
        }

        /* renamed from: a */
        public C4574a m7007a(Object obj) {
            return this.f15708a.equals(obj) ? this : new C4574a(obj, this.f15709b, this.f15710c, this.f15711d, this.f15712e);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || C4574a.class != obj.getClass()) {
                return false;
            }
            C4574a aVar = (C4574a) obj;
            return this.f15708a.equals(aVar.f15708a) && this.f15709b == aVar.f15709b && this.f15710c == aVar.f15710c && this.f15711d == aVar.f15711d && this.f15712e == aVar.f15712e;
        }

        public int hashCode() {
            return ((((((((527 + this.f15708a.hashCode()) * 31) + this.f15709b) * 31) + this.f15710c) * 31) + ((int) this.f15711d)) * 31) + ((int) this.f15712e);
        }

        public C4574a(Object obj, long j) {
            this(obj, -1, -1, j, Long.MIN_VALUE);
        }

        /* renamed from: a */
        public boolean m7008a() {
            return this.f15709b != -1;
        }

        public C4574a(Object obj, long j, long j2) {
            this(obj, -1, -1, j, j2);
        }

        public C4574a(Object obj, int i, int i2, long j) {
            this(obj, i, i2, j, Long.MIN_VALUE);
        }

        public C4574a(Object obj, int i, int i2, long j, long j2) {
            this.f15708a = obj;
            this.f15709b = i;
            this.f15710c = i2;
            this.f15711d = j;
            this.f15712e = j2;
        }
    }

    /* compiled from: MediaSource.java */
    /* renamed from: e.j.a.a.r0.z$b */
    /* loaded from: classes.dex */
    public interface AbstractC4575b {
        /* renamed from: a */
        void mo7006a(MediaSource zVar, Timeline g0Var, @Nullable Object obj);
    }

    /* renamed from: a */
    MediaPeriod mo7010a(C4574a aVar, Allocator dVar);

    /* renamed from: a */
    void mo7015a() throws IOException;

    /* renamed from: a */
    void mo7014a(Handler handler, MediaSourceEventListener a0Var);

    /* renamed from: a */
    void mo7013a(ExoPlayer jVar, boolean z, AbstractC4575b bVar, @Nullable AbstractC4617a0 a0Var);

    /* renamed from: a */
    void mo7012a(MediaSourceEventListener a0Var);

    /* renamed from: a */
    void mo7011a(MediaPeriod yVar);

    /* renamed from: a */
    void mo7009a(AbstractC4575b bVar);
}

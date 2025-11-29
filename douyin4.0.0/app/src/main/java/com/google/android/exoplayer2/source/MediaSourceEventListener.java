package com.google.android.exoplayer2.source;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C2423C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.util.Assertions;
import java.io.IOException;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: com.google.android.exoplayer2.source.t */
/* loaded from: classes.dex */
public interface MediaSourceEventListener {
    /* renamed from: a */
    void mo432a(int i, MediaSource.C2729a aVar);

    /* renamed from: a */
    void mo431a(int i, @Nullable MediaSource.C2729a aVar, C2756b bVar, C2757c cVar);

    /* renamed from: a */
    void mo430a(int i, @Nullable MediaSource.C2729a aVar, C2756b bVar, C2757c cVar, IOException iOException, boolean z);

    /* renamed from: a */
    void mo429a(int i, MediaSource.C2729a aVar, C2757c cVar);

    /* renamed from: b */
    void mo417b(int i, MediaSource.C2729a aVar);

    /* renamed from: b */
    void mo416b(int i, @Nullable MediaSource.C2729a aVar, C2756b bVar, C2757c cVar);

    /* renamed from: b */
    void mo415b(int i, @Nullable MediaSource.C2729a aVar, C2757c cVar);

    /* renamed from: c */
    void mo410c(int i, MediaSource.C2729a aVar);

    /* renamed from: c */
    void mo409c(int i, @Nullable MediaSource.C2729a aVar, C2756b bVar, C2757c cVar);

    /* compiled from: MediaSourceEventListener.java */
    /* renamed from: com.google.android.exoplayer2.source.t$b */
    /* loaded from: classes.dex */
    public static final class C2756b {

        /* renamed from: a */
        public final DataSpec f18899a;

        /* renamed from: b */
        public final long f18900b;

        /* renamed from: c */
        public final long f18901c;

        /* renamed from: d */
        public final long f18902d;

        public C2756b(DataSpec dataSpec, long j, long j2, long j3) {
            this.f18899a = dataSpec;
            this.f18900b = j;
            this.f18901c = j2;
            this.f18902d = j3;
        }
    }

    /* compiled from: MediaSourceEventListener.java */
    /* renamed from: com.google.android.exoplayer2.source.t$c */
    /* loaded from: classes.dex */
    public static final class C2757c {

        /* renamed from: a */
        public final int f18903a;

        /* renamed from: b */
        public final int f18904b;
        @Nullable

        /* renamed from: c */
        public final Format f18905c;

        /* renamed from: d */
        public final int f18906d;
        @Nullable

        /* renamed from: e */
        public final Object f18907e;

        /* renamed from: f */
        public final long f18908f;

        /* renamed from: g */
        public final long f18909g;

        public C2757c(int i, int i2, @Nullable Format format, int i3, @Nullable Object obj, long j, long j2) {
            this.f18903a = i;
            this.f18904b = i2;
            this.f18905c = format;
            this.f18906d = i3;
            this.f18907e = obj;
            this.f18908f = j;
            this.f18909g = j2;
        }
    }

    /* compiled from: MediaSourceEventListener.java */
    /* renamed from: com.google.android.exoplayer2.source.t$a */
    /* loaded from: classes.dex */
    public static final class C2745a {

        /* renamed from: a */
        public final int f18863a;
        @Nullable

        /* renamed from: b */
        public final MediaSource.C2729a f18864b;

        /* renamed from: c */
        private final CopyOnWriteArrayList<C2755a> f18865c;

        /* renamed from: d */
        private final long f18866d;

        public C2745a() {
            this(new CopyOnWriteArrayList(), 0, null, 0L);
        }

        private C2745a(CopyOnWriteArrayList<C2755a> copyOnWriteArrayList, int i, @Nullable MediaSource.C2729a aVar, long j) {
            this.f18865c = copyOnWriteArrayList;
            this.f18863a = i;
            this.f18864b = aVar;
            this.f18866d = j;
        }

        @CheckResult
        /* renamed from: a */
        public C2745a m24033a(int i, @Nullable MediaSource.C2729a aVar, long j) {
            return new C2745a(this.f18865c, i, aVar, j);
        }

        /* renamed from: a */
        public void m24031a(Handler handler, MediaSourceEventListener tVar) {
            Assertions.m22987a((handler == null || tVar == null) ? false : true);
            this.f18865c.add(new C2755a(handler, tVar));
        }

        /* renamed from: a */
        public void m24026a(MediaSourceEventListener tVar) {
            Iterator<C2755a> it = this.f18865c.iterator();
            while (it.hasNext()) {
                C2755a next = it.next();
                if (next.f18898b == tVar) {
                    this.f18865c.remove(next);
                }
            }
        }

        /* renamed from: a */
        public void m24036a() {
            Assertions.m22985b(this.f18864b != null);
            Iterator<C2755a> it = this.f18865c.iterator();
            while (it.hasNext()) {
                C2755a next = it.next();
                final MediaSourceEventListener tVar = next.f18898b;
                m24030a(next.f18897a, new Runnable() { // from class: com.google.android.exoplayer2.source.t.a.1
                    @Override // java.lang.Runnable
                    public void run() {
                        tVar.mo432a(C2745a.this.f18863a, C2745a.this.f18864b);
                    }
                });
            }
        }

        /* renamed from: b */
        public void m24019b() {
            Assertions.m22985b(this.f18864b != null);
            Iterator<C2755a> it = this.f18865c.iterator();
            while (it.hasNext()) {
                C2755a next = it.next();
                final MediaSourceEventListener tVar = next.f18898b;
                m24030a(next.f18897a, new Runnable() { // from class: com.google.android.exoplayer2.source.t.a.2
                    @Override // java.lang.Runnable
                    public void run() {
                        tVar.mo417b(C2745a.this.f18863a, C2745a.this.f18864b);
                    }
                });
            }
        }

        /* renamed from: a */
        public void m24022a(DataSpec dataSpec, int i, long j) {
            m24025a(dataSpec, i, -1, null, 0, null, C2423C.f15137b, C2423C.f15137b, j);
        }

        /* renamed from: a */
        public void m24025a(DataSpec dataSpec, int i, int i2, @Nullable Format format, int i3, @Nullable Object obj, long j, long j2, long j3) {
            m24029a(new C2756b(dataSpec, j3, 0L, 0L), new C2757c(i, i2, format, i3, obj, m24032a(j), m24032a(j2)));
        }

        /* renamed from: a */
        public void m24029a(final C2756b bVar, final C2757c cVar) {
            Iterator<C2755a> it = this.f18865c.iterator();
            while (it.hasNext()) {
                C2755a next = it.next();
                final MediaSourceEventListener tVar = next.f18898b;
                m24030a(next.f18897a, new Runnable() { // from class: com.google.android.exoplayer2.source.t.a.3
                    @Override // java.lang.Runnable
                    public void run() {
                        tVar.mo431a(C2745a.this.f18863a, C2745a.this.f18864b, bVar, cVar);
                    }
                });
            }
        }

        /* renamed from: a */
        public void m24021a(DataSpec dataSpec, int i, long j, long j2, long j3) {
            m24024a(dataSpec, i, -1, null, 0, null, C2423C.f15137b, C2423C.f15137b, j, j2, j3);
        }

        /* renamed from: a */
        public void m24024a(DataSpec dataSpec, int i, int i2, @Nullable Format format, int i3, @Nullable Object obj, long j, long j2, long j3, long j4, long j5) {
            m24018b(new C2756b(dataSpec, j3, j4, j5), new C2757c(i, i2, format, i3, obj, m24032a(j), m24032a(j2)));
        }

        /* renamed from: b */
        public void m24018b(final C2756b bVar, final C2757c cVar) {
            Iterator<C2755a> it = this.f18865c.iterator();
            while (it.hasNext()) {
                C2755a next = it.next();
                final MediaSourceEventListener tVar = next.f18898b;
                m24030a(next.f18897a, new Runnable() { // from class: com.google.android.exoplayer2.source.t.a.4
                    @Override // java.lang.Runnable
                    public void run() {
                        tVar.mo416b(C2745a.this.f18863a, C2745a.this.f18864b, bVar, cVar);
                    }
                });
            }
        }

        /* renamed from: b */
        public void m24015b(DataSpec dataSpec, int i, long j, long j2, long j3) {
            m24016b(dataSpec, i, -1, null, 0, null, C2423C.f15137b, C2423C.f15137b, j, j2, j3);
        }

        /* renamed from: b */
        public void m24016b(DataSpec dataSpec, int i, int i2, @Nullable Format format, int i3, @Nullable Object obj, long j, long j2, long j3, long j4, long j5) {
            m24013c(new C2756b(dataSpec, j3, j4, j5), new C2757c(i, i2, format, i3, obj, m24032a(j), m24032a(j2)));
        }

        /* renamed from: c */
        public void m24013c(final C2756b bVar, final C2757c cVar) {
            Iterator<C2755a> it = this.f18865c.iterator();
            while (it.hasNext()) {
                C2755a next = it.next();
                final MediaSourceEventListener tVar = next.f18898b;
                m24030a(next.f18897a, new Runnable() { // from class: com.google.android.exoplayer2.source.t.a.5
                    @Override // java.lang.Runnable
                    public void run() {
                        tVar.mo409c(C2745a.this.f18863a, C2745a.this.f18864b, bVar, cVar);
                    }
                });
            }
        }

        /* renamed from: a */
        public void m24020a(DataSpec dataSpec, int i, long j, long j2, long j3, IOException iOException, boolean z) {
            m24023a(dataSpec, i, -1, null, 0, null, C2423C.f15137b, C2423C.f15137b, j, j2, j3, iOException, z);
        }

        /* renamed from: a */
        public void m24023a(DataSpec dataSpec, int i, int i2, @Nullable Format format, int i3, @Nullable Object obj, long j, long j2, long j3, long j4, long j5, IOException iOException, boolean z) {
            m24028a(new C2756b(dataSpec, j3, j4, j5), new C2757c(i, i2, format, i3, obj, m24032a(j), m24032a(j2)), iOException, z);
        }

        /* renamed from: a */
        public void m24028a(final C2756b bVar, final C2757c cVar, final IOException iOException, final boolean z) {
            Iterator<C2755a> it = this.f18865c.iterator();
            while (it.hasNext()) {
                C2755a next = it.next();
                final MediaSourceEventListener tVar = next.f18898b;
                m24030a(next.f18897a, new Runnable() { // from class: com.google.android.exoplayer2.source.t.a.6
                    @Override // java.lang.Runnable
                    public void run() {
                        tVar.mo430a(C2745a.this.f18863a, C2745a.this.f18864b, bVar, cVar, iOException, z);
                    }
                });
            }
        }

        /* renamed from: c */
        public void m24014c() {
            Assertions.m22985b(this.f18864b != null);
            Iterator<C2755a> it = this.f18865c.iterator();
            while (it.hasNext()) {
                C2755a next = it.next();
                final MediaSourceEventListener tVar = next.f18898b;
                m24030a(next.f18897a, new Runnable() { // from class: com.google.android.exoplayer2.source.t.a.7
                    @Override // java.lang.Runnable
                    public void run() {
                        tVar.mo410c(C2745a.this.f18863a, C2745a.this.f18864b);
                    }
                });
            }
        }

        /* renamed from: a */
        public void m24035a(int i, long j, long j2) {
            m24027a(new C2757c(1, i, null, 3, null, m24032a(j), m24032a(j2)));
        }

        /* renamed from: a */
        public void m24027a(final C2757c cVar) {
            Iterator<C2755a> it = this.f18865c.iterator();
            while (it.hasNext()) {
                C2755a next = it.next();
                final MediaSourceEventListener tVar = next.f18898b;
                m24030a(next.f18897a, new Runnable() { // from class: com.google.android.exoplayer2.source.t.a.8
                    @Override // java.lang.Runnable
                    public void run() {
                        tVar.mo429a(C2745a.this.f18863a, C2745a.this.f18864b, cVar);
                    }
                });
            }
        }

        /* renamed from: a */
        public void m24034a(int i, @Nullable Format format, int i2, @Nullable Object obj, long j) {
            m24017b(new C2757c(1, i, format, i2, obj, m24032a(j), C2423C.f15137b));
        }

        /* renamed from: b */
        public void m24017b(final C2757c cVar) {
            Iterator<C2755a> it = this.f18865c.iterator();
            while (it.hasNext()) {
                C2755a next = it.next();
                final MediaSourceEventListener tVar = next.f18898b;
                m24030a(next.f18897a, new Runnable() { // from class: com.google.android.exoplayer2.source.t.a.9
                    @Override // java.lang.Runnable
                    public void run() {
                        tVar.mo415b(C2745a.this.f18863a, C2745a.this.f18864b, cVar);
                    }
                });
            }
        }

        /* renamed from: a */
        private long m24032a(long j) {
            long a = C2423C.m26391a(j);
            return a == C2423C.f15137b ? C2423C.f15137b : this.f18866d + a;
        }

        /* renamed from: a */
        private void m24030a(Handler handler, Runnable runnable) {
            if (handler.getLooper() == Looper.myLooper()) {
                runnable.run();
            } else {
                handler.post(runnable);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: MediaSourceEventListener.java */
        /* renamed from: com.google.android.exoplayer2.source.t$a$a */
        /* loaded from: classes.dex */
        public static final class C2755a {

            /* renamed from: a */
            public final Handler f18897a;

            /* renamed from: b */
            public final MediaSourceEventListener f18898b;

            public C2755a(Handler handler, MediaSourceEventListener tVar) {
                this.f18897a = handler;
                this.f18898b = tVar;
            }
        }
    }
}

package com.google.android.exoplayer2.source;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C2061C;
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
    void mo432a(int i, MediaSource.C2367a aVar);

    /* renamed from: a */
    void mo431a(int i, @Nullable MediaSource.C2367a aVar, C2394b bVar, C2395c cVar);

    /* renamed from: a */
    void mo430a(int i, @Nullable MediaSource.C2367a aVar, C2394b bVar, C2395c cVar, IOException iOException, boolean z);

    /* renamed from: a */
    void mo429a(int i, MediaSource.C2367a aVar, C2395c cVar);

    /* renamed from: b */
    void mo417b(int i, MediaSource.C2367a aVar);

    /* renamed from: b */
    void mo416b(int i, @Nullable MediaSource.C2367a aVar, C2394b bVar, C2395c cVar);

    /* renamed from: b */
    void mo415b(int i, @Nullable MediaSource.C2367a aVar, C2395c cVar);

    /* renamed from: c */
    void mo410c(int i, MediaSource.C2367a aVar);

    /* renamed from: c */
    void mo409c(int i, @Nullable MediaSource.C2367a aVar, C2394b bVar, C2395c cVar);

    /* compiled from: MediaSourceEventListener.java */
    /* renamed from: com.google.android.exoplayer2.source.t$b */
    /* loaded from: classes.dex */
    public static final class C2394b {

        /* renamed from: a */
        public final DataSpec f16873a;

        /* renamed from: b */
        public final long f16874b;

        /* renamed from: c */
        public final long f16875c;

        /* renamed from: d */
        public final long f16876d;

        public C2394b(DataSpec dataSpec, long j, long j2, long j3) {
            this.f16873a = dataSpec;
            this.f16874b = j;
            this.f16875c = j2;
            this.f16876d = j3;
        }
    }

    /* compiled from: MediaSourceEventListener.java */
    /* renamed from: com.google.android.exoplayer2.source.t$c */
    /* loaded from: classes.dex */
    public static final class C2395c {

        /* renamed from: a */
        public final int f16877a;

        /* renamed from: b */
        public final int f16878b;
        @Nullable

        /* renamed from: c */
        public final Format f16879c;

        /* renamed from: d */
        public final int f16880d;
        @Nullable

        /* renamed from: e */
        public final Object f16881e;

        /* renamed from: f */
        public final long f16882f;

        /* renamed from: g */
        public final long f16883g;

        public C2395c(int i, int i2, @Nullable Format format, int i3, @Nullable Object obj, long j, long j2) {
            this.f16877a = i;
            this.f16878b = i2;
            this.f16879c = format;
            this.f16880d = i3;
            this.f16881e = obj;
            this.f16882f = j;
            this.f16883g = j2;
        }
    }

    /* compiled from: MediaSourceEventListener.java */
    /* renamed from: com.google.android.exoplayer2.source.t$a */
    /* loaded from: classes.dex */
    public static final class C2383a {

        /* renamed from: a */
        public final int f16837a;
        @Nullable

        /* renamed from: b */
        public final MediaSource.C2367a f16838b;

        /* renamed from: c */
        private final CopyOnWriteArrayList<C2393a> f16839c;

        /* renamed from: d */
        private final long f16840d;

        public C2383a() {
            this(new CopyOnWriteArrayList(), 0, null, 0L);
        }

        private C2383a(CopyOnWriteArrayList<C2393a> copyOnWriteArrayList, int i, @Nullable MediaSource.C2367a aVar, long j) {
            this.f16839c = copyOnWriteArrayList;
            this.f16837a = i;
            this.f16838b = aVar;
            this.f16840d = j;
        }

        @CheckResult
        /* renamed from: a */
        public C2383a m21448a(int i, @Nullable MediaSource.C2367a aVar, long j) {
            return new C2383a(this.f16839c, i, aVar, j);
        }

        /* renamed from: a */
        public void m21446a(Handler handler, MediaSourceEventListener tVar) {
            Assertions.m20402a((handler == null || tVar == null) ? false : true);
            this.f16839c.add(new C2393a(handler, tVar));
        }

        /* renamed from: a */
        public void m21441a(MediaSourceEventListener tVar) {
            Iterator<C2393a> it = this.f16839c.iterator();
            while (it.hasNext()) {
                C2393a next = it.next();
                if (next.f16872b == tVar) {
                    this.f16839c.remove(next);
                }
            }
        }

        /* renamed from: a */
        public void m21451a() {
            Assertions.m20400b(this.f16838b != null);
            Iterator<C2393a> it = this.f16839c.iterator();
            while (it.hasNext()) {
                C2393a next = it.next();
                final MediaSourceEventListener tVar = next.f16872b;
                m21445a(next.f16871a, new Runnable() { // from class: com.google.android.exoplayer2.source.t.a.1
                    @Override // java.lang.Runnable
                    public void run() {
                        tVar.mo432a(C2383a.this.f16837a, C2383a.this.f16838b);
                    }
                });
            }
        }

        /* renamed from: b */
        public void m21434b() {
            Assertions.m20400b(this.f16838b != null);
            Iterator<C2393a> it = this.f16839c.iterator();
            while (it.hasNext()) {
                C2393a next = it.next();
                final MediaSourceEventListener tVar = next.f16872b;
                m21445a(next.f16871a, new Runnable() { // from class: com.google.android.exoplayer2.source.t.a.2
                    @Override // java.lang.Runnable
                    public void run() {
                        tVar.mo417b(C2383a.this.f16837a, C2383a.this.f16838b);
                    }
                });
            }
        }

        /* renamed from: a */
        public void m21437a(DataSpec dataSpec, int i, long j) {
            m21440a(dataSpec, i, -1, null, 0, null, C2061C.f13111b, C2061C.f13111b, j);
        }

        /* renamed from: a */
        public void m21440a(DataSpec dataSpec, int i, int i2, @Nullable Format format, int i3, @Nullable Object obj, long j, long j2, long j3) {
            m21444a(new C2394b(dataSpec, j3, 0L, 0L), new C2395c(i, i2, format, i3, obj, m21447a(j), m21447a(j2)));
        }

        /* renamed from: a */
        public void m21444a(final C2394b bVar, final C2395c cVar) {
            Iterator<C2393a> it = this.f16839c.iterator();
            while (it.hasNext()) {
                C2393a next = it.next();
                final MediaSourceEventListener tVar = next.f16872b;
                m21445a(next.f16871a, new Runnable() { // from class: com.google.android.exoplayer2.source.t.a.3
                    @Override // java.lang.Runnable
                    public void run() {
                        tVar.mo431a(C2383a.this.f16837a, C2383a.this.f16838b, bVar, cVar);
                    }
                });
            }
        }

        /* renamed from: a */
        public void m21436a(DataSpec dataSpec, int i, long j, long j2, long j3) {
            m21439a(dataSpec, i, -1, null, 0, null, C2061C.f13111b, C2061C.f13111b, j, j2, j3);
        }

        /* renamed from: a */
        public void m21439a(DataSpec dataSpec, int i, int i2, @Nullable Format format, int i3, @Nullable Object obj, long j, long j2, long j3, long j4, long j5) {
            m21433b(new C2394b(dataSpec, j3, j4, j5), new C2395c(i, i2, format, i3, obj, m21447a(j), m21447a(j2)));
        }

        /* renamed from: b */
        public void m21433b(final C2394b bVar, final C2395c cVar) {
            Iterator<C2393a> it = this.f16839c.iterator();
            while (it.hasNext()) {
                C2393a next = it.next();
                final MediaSourceEventListener tVar = next.f16872b;
                m21445a(next.f16871a, new Runnable() { // from class: com.google.android.exoplayer2.source.t.a.4
                    @Override // java.lang.Runnable
                    public void run() {
                        tVar.mo416b(C2383a.this.f16837a, C2383a.this.f16838b, bVar, cVar);
                    }
                });
            }
        }

        /* renamed from: b */
        public void m21430b(DataSpec dataSpec, int i, long j, long j2, long j3) {
            m21431b(dataSpec, i, -1, null, 0, null, C2061C.f13111b, C2061C.f13111b, j, j2, j3);
        }

        /* renamed from: b */
        public void m21431b(DataSpec dataSpec, int i, int i2, @Nullable Format format, int i3, @Nullable Object obj, long j, long j2, long j3, long j4, long j5) {
            m21428c(new C2394b(dataSpec, j3, j4, j5), new C2395c(i, i2, format, i3, obj, m21447a(j), m21447a(j2)));
        }

        /* renamed from: c */
        public void m21428c(final C2394b bVar, final C2395c cVar) {
            Iterator<C2393a> it = this.f16839c.iterator();
            while (it.hasNext()) {
                C2393a next = it.next();
                final MediaSourceEventListener tVar = next.f16872b;
                m21445a(next.f16871a, new Runnable() { // from class: com.google.android.exoplayer2.source.t.a.5
                    @Override // java.lang.Runnable
                    public void run() {
                        tVar.mo409c(C2383a.this.f16837a, C2383a.this.f16838b, bVar, cVar);
                    }
                });
            }
        }

        /* renamed from: a */
        public void m21435a(DataSpec dataSpec, int i, long j, long j2, long j3, IOException iOException, boolean z) {
            m21438a(dataSpec, i, -1, null, 0, null, C2061C.f13111b, C2061C.f13111b, j, j2, j3, iOException, z);
        }

        /* renamed from: a */
        public void m21438a(DataSpec dataSpec, int i, int i2, @Nullable Format format, int i3, @Nullable Object obj, long j, long j2, long j3, long j4, long j5, IOException iOException, boolean z) {
            m21443a(new C2394b(dataSpec, j3, j4, j5), new C2395c(i, i2, format, i3, obj, m21447a(j), m21447a(j2)), iOException, z);
        }

        /* renamed from: a */
        public void m21443a(final C2394b bVar, final C2395c cVar, final IOException iOException, final boolean z) {
            Iterator<C2393a> it = this.f16839c.iterator();
            while (it.hasNext()) {
                C2393a next = it.next();
                final MediaSourceEventListener tVar = next.f16872b;
                m21445a(next.f16871a, new Runnable() { // from class: com.google.android.exoplayer2.source.t.a.6
                    @Override // java.lang.Runnable
                    public void run() {
                        tVar.mo430a(C2383a.this.f16837a, C2383a.this.f16838b, bVar, cVar, iOException, z);
                    }
                });
            }
        }

        /* renamed from: c */
        public void m21429c() {
            Assertions.m20400b(this.f16838b != null);
            Iterator<C2393a> it = this.f16839c.iterator();
            while (it.hasNext()) {
                C2393a next = it.next();
                final MediaSourceEventListener tVar = next.f16872b;
                m21445a(next.f16871a, new Runnable() { // from class: com.google.android.exoplayer2.source.t.a.7
                    @Override // java.lang.Runnable
                    public void run() {
                        tVar.mo410c(C2383a.this.f16837a, C2383a.this.f16838b);
                    }
                });
            }
        }

        /* renamed from: a */
        public void m21450a(int i, long j, long j2) {
            m21442a(new C2395c(1, i, null, 3, null, m21447a(j), m21447a(j2)));
        }

        /* renamed from: a */
        public void m21442a(final C2395c cVar) {
            Iterator<C2393a> it = this.f16839c.iterator();
            while (it.hasNext()) {
                C2393a next = it.next();
                final MediaSourceEventListener tVar = next.f16872b;
                m21445a(next.f16871a, new Runnable() { // from class: com.google.android.exoplayer2.source.t.a.8
                    @Override // java.lang.Runnable
                    public void run() {
                        tVar.mo429a(C2383a.this.f16837a, C2383a.this.f16838b, cVar);
                    }
                });
            }
        }

        /* renamed from: a */
        public void m21449a(int i, @Nullable Format format, int i2, @Nullable Object obj, long j) {
            m21432b(new C2395c(1, i, format, i2, obj, m21447a(j), C2061C.f13111b));
        }

        /* renamed from: b */
        public void m21432b(final C2395c cVar) {
            Iterator<C2393a> it = this.f16839c.iterator();
            while (it.hasNext()) {
                C2393a next = it.next();
                final MediaSourceEventListener tVar = next.f16872b;
                m21445a(next.f16871a, new Runnable() { // from class: com.google.android.exoplayer2.source.t.a.9
                    @Override // java.lang.Runnable
                    public void run() {
                        tVar.mo415b(C2383a.this.f16837a, C2383a.this.f16838b, cVar);
                    }
                });
            }
        }

        /* renamed from: a */
        private long m21447a(long j) {
            long a = C2061C.m23806a(j);
            return a == C2061C.f13111b ? C2061C.f13111b : this.f16840d + a;
        }

        /* renamed from: a */
        private void m21445a(Handler handler, Runnable runnable) {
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
        public static final class C2393a {

            /* renamed from: a */
            public final Handler f16871a;

            /* renamed from: b */
            public final MediaSourceEventListener f16872b;

            public C2393a(Handler handler, MediaSourceEventListener tVar) {
                this.f16871a = handler;
                this.f16872b = tVar;
            }
        }
    }
}

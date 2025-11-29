package p067e.p170j.p171a.p172a.p196r0;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.support.annotation.CheckResult;
import android.support.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import java.io.IOException;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import p067e.p170j.p171a.p172a.C;
import p067e.p170j.p171a.p172a.p196r0.MediaSource;
import p067e.p170j.p171a.p172a.p196r0.MediaSourceEventListener;
import p067e.p170j.p171a.p172a.p217v0.DataSpec;
import p067e.p170j.p171a.p172a.p219w0.Assertions;

/* renamed from: e.j.a.a.r0.a0 */
/* loaded from: classes.dex */
public interface MediaSourceEventListener {

    /* compiled from: MediaSourceEventListener.java */
    /* renamed from: e.j.a.a.r0.a0$a */
    /* loaded from: classes.dex */
    public static final class C4483a {

        /* renamed from: a */
        public final int f14871a;
        @Nullable

        /* renamed from: b */
        public final MediaSource.C4574a f14872b;

        /* renamed from: c */
        public final CopyOnWriteArrayList<C4484a> f14873c;

        /* renamed from: d */
        public final long f14874d;

        /* compiled from: MediaSourceEventListener.java */
        /* renamed from: e.j.a.a.r0.a0$a$a */
        /* loaded from: classes.dex */
        public static final class C4484a {

            /* renamed from: a */
            public final Handler f14875a;

            /* renamed from: b */
            public final MediaSourceEventListener f14876b;

            public C4484a(Handler handler, MediaSourceEventListener a0Var) {
                this.f14875a = handler;
                this.f14876b = a0Var;
            }
        }

        public C4483a() {
            this(new CopyOnWriteArrayList(), 0, null, 0L);
        }

        @CheckResult
        /* renamed from: a */
        public C4483a m7673a(int i, @Nullable MediaSource.C4574a aVar, long j) {
            return new C4483a(this.f14873c, i, aVar, j);
        }

        /* renamed from: b */
        public void m7654b() {
            MediaSource.C4574a aVar = this.f14872b;
            Assertions.m6345a(aVar);
            final MediaSource.C4574a aVar2 = aVar;
            Iterator<C4484a> it = this.f14873c.iterator();
            while (it.hasNext()) {
                C4484a next = it.next();
                final MediaSourceEventListener a0Var = next.f14876b;
                m7670a(next.f14875a, new Runnable() { // from class: e.j.a.a.r0.k
                    @Override // java.lang.Runnable
                    public final void run() {
                        MediaSourceEventListener.C4483a.this.m7650b(a0Var, aVar2);
                    }
                });
            }
        }

        /* renamed from: c */
        public void m7646c(final C4485b bVar, final C4486c cVar) {
            Iterator<C4484a> it = this.f14873c.iterator();
            while (it.hasNext()) {
                C4484a next = it.next();
                final MediaSourceEventListener a0Var = next.f14876b;
                m7670a(next.f14875a, new Runnable() { // from class: e.j.a.a.r0.j
                    @Override // java.lang.Runnable
                    public final void run() {
                        MediaSourceEventListener.C4483a.this.m7645c(a0Var, bVar, cVar);
                    }
                });
            }
        }

        public C4483a(CopyOnWriteArrayList<C4484a> copyOnWriteArrayList, int i, @Nullable MediaSource.C4574a aVar, long j) {
            this.f14873c = copyOnWriteArrayList;
            this.f14871a = i;
            this.f14872b = aVar;
            this.f14874d = j;
        }

        /* renamed from: a */
        public void m7671a(Handler handler, MediaSourceEventListener a0Var) {
            Assertions.m6343a((handler == null || a0Var == null) ? false : true);
            this.f14873c.add(new C4484a(handler, a0Var));
        }

        /* renamed from: a */
        public void m7666a(MediaSourceEventListener a0Var) {
            Iterator<C4484a> it = this.f14873c.iterator();
            while (it.hasNext()) {
                C4484a next = it.next();
                if (next.f14876b == a0Var) {
                    this.f14873c.remove(next);
                }
            }
        }

        /* renamed from: c */
        public /* synthetic */ void m7645c(MediaSourceEventListener a0Var, C4485b bVar, C4486c cVar) {
            a0Var.onLoadStarted(this.f14871a, this.f14872b, bVar, cVar);
        }

        /* renamed from: b */
        public /* synthetic */ void m7650b(MediaSourceEventListener a0Var, MediaSource.C4574a aVar) {
            a0Var.onMediaPeriodReleased(this.f14871a, aVar);
        }

        /* renamed from: c */
        public void m7647c() {
            MediaSource.C4574a aVar = this.f14872b;
            Assertions.m6345a(aVar);
            final MediaSource.C4574a aVar2 = aVar;
            Iterator<C4484a> it = this.f14873c.iterator();
            while (it.hasNext()) {
                C4484a next = it.next();
                final MediaSourceEventListener a0Var = next.f14876b;
                m7670a(next.f14875a, new Runnable() { // from class: e.j.a.a.r0.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        MediaSourceEventListener.C4483a.this.m7644c(a0Var, aVar2);
                    }
                });
            }
        }

        /* renamed from: b */
        public void m7648b(DataSpec lVar, Uri uri, Map<String, List<String>> map, int i, long j, long j2, long j3) {
            m7649b(lVar, uri, map, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, j, j2, j3);
        }

        /* renamed from: a */
        public void m7676a() {
            MediaSource.C4574a aVar = this.f14872b;
            Assertions.m6345a(aVar);
            final MediaSource.C4574a aVar2 = aVar;
            Iterator<C4484a> it = this.f14873c.iterator();
            while (it.hasNext()) {
                C4484a next = it.next();
                final MediaSourceEventListener a0Var = next.f14876b;
                m7670a(next.f14875a, new Runnable() { // from class: e.j.a.a.r0.h
                    @Override // java.lang.Runnable
                    public final void run() {
                        MediaSourceEventListener.C4483a.this.m7662a(a0Var, aVar2);
                    }
                });
            }
        }

        /* renamed from: b */
        public void m7649b(DataSpec lVar, Uri uri, Map<String, List<String>> map, int i, int i2, @Nullable Format format, int i3, @Nullable Object obj, long j, long j2, long j3, long j4, long j5) {
            m7653b(new C4485b(lVar, uri, map, j3, j4, j5), new C4486c(i, i2, format, i3, obj, m7672a(j), m7672a(j2)));
        }

        /* renamed from: c */
        public /* synthetic */ void m7644c(MediaSourceEventListener a0Var, MediaSource.C4574a aVar) {
            a0Var.onReadingStarted(this.f14871a, aVar);
        }

        /* renamed from: a */
        public /* synthetic */ void m7662a(MediaSourceEventListener a0Var, MediaSource.C4574a aVar) {
            a0Var.onMediaPeriodCreated(this.f14871a, aVar);
        }

        /* renamed from: b */
        public void m7653b(final C4485b bVar, final C4486c cVar) {
            Iterator<C4484a> it = this.f14873c.iterator();
            while (it.hasNext()) {
                C4484a next = it.next();
                final MediaSourceEventListener a0Var = next.f14876b;
                m7670a(next.f14875a, new Runnable() { // from class: e.j.a.a.r0.g
                    @Override // java.lang.Runnable
                    public final void run() {
                        MediaSourceEventListener.C4483a.this.m7651b(a0Var, bVar, cVar);
                    }
                });
            }
        }

        /* renamed from: a */
        public void m7659a(DataSpec lVar, int i, long j) {
            m7660a(lVar, i, -1, (Format) null, 0, (Object) null, -9223372036854775807L, -9223372036854775807L, j);
        }

        /* renamed from: a */
        public void m7660a(DataSpec lVar, int i, int i2, @Nullable Format format, int i3, @Nullable Object obj, long j, long j2, long j3) {
            m7646c(new C4485b(lVar, lVar.f16295a, Collections.emptyMap(), j3, 0L, 0L), new C4486c(i, i2, format, i3, obj, m7672a(j), m7672a(j2)));
        }

        /* renamed from: b */
        public /* synthetic */ void m7651b(MediaSourceEventListener a0Var, C4485b bVar, C4486c cVar) {
            a0Var.onLoadCompleted(this.f14871a, this.f14872b, bVar, cVar);
        }

        /* renamed from: b */
        public void m7652b(final C4486c cVar) {
            MediaSource.C4574a aVar = this.f14872b;
            Assertions.m6345a(aVar);
            final MediaSource.C4574a aVar2 = aVar;
            Iterator<C4484a> it = this.f14873c.iterator();
            while (it.hasNext()) {
                C4484a next = it.next();
                final MediaSourceEventListener a0Var = next.f14876b;
                m7670a(next.f14875a, new Runnable() { // from class: e.j.a.a.r0.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        MediaSourceEventListener.C4483a.this.m7661a(a0Var, aVar2, cVar);
                    }
                });
            }
        }

        /* renamed from: a */
        public void m7656a(DataSpec lVar, Uri uri, Map<String, List<String>> map, int i, long j, long j2, long j3) {
            m7658a(lVar, uri, map, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, j, j2, j3);
        }

        /* renamed from: a */
        public void m7658a(DataSpec lVar, Uri uri, Map<String, List<String>> map, int i, int i2, @Nullable Format format, int i3, @Nullable Object obj, long j, long j2, long j3, long j4, long j5) {
            m7669a(new C4485b(lVar, uri, map, j3, j4, j5), new C4486c(i, i2, format, i3, obj, m7672a(j), m7672a(j2)));
        }

        /* renamed from: a */
        public void m7669a(final C4485b bVar, final C4486c cVar) {
            Iterator<C4484a> it = this.f14873c.iterator();
            while (it.hasNext()) {
                C4484a next = it.next();
                final MediaSourceEventListener a0Var = next.f14876b;
                m7670a(next.f14875a, new Runnable() { // from class: e.j.a.a.r0.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        MediaSourceEventListener.C4483a.this.m7665a(a0Var, bVar, cVar);
                    }
                });
            }
        }

        /* renamed from: a */
        public /* synthetic */ void m7665a(MediaSourceEventListener a0Var, C4485b bVar, C4486c cVar) {
            a0Var.onLoadCanceled(this.f14871a, this.f14872b, bVar, cVar);
        }

        /* renamed from: a */
        public void m7655a(DataSpec lVar, Uri uri, Map<String, List<String>> map, int i, long j, long j2, long j3, IOException iOException, boolean z) {
            m7657a(lVar, uri, map, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, j, j2, j3, iOException, z);
        }

        /* renamed from: a */
        public void m7657a(DataSpec lVar, Uri uri, Map<String, List<String>> map, int i, int i2, @Nullable Format format, int i3, @Nullable Object obj, long j, long j2, long j3, long j4, long j5, IOException iOException, boolean z) {
            m7668a(new C4485b(lVar, uri, map, j3, j4, j5), new C4486c(i, i2, format, i3, obj, m7672a(j), m7672a(j2)), iOException, z);
        }

        /* renamed from: a */
        public void m7668a(final C4485b bVar, final C4486c cVar, final IOException iOException, final boolean z) {
            Iterator<C4484a> it = this.f14873c.iterator();
            while (it.hasNext()) {
                C4484a next = it.next();
                final MediaSourceEventListener a0Var = next.f14876b;
                m7670a(next.f14875a, new Runnable() { // from class: e.j.a.a.r0.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        MediaSourceEventListener.C4483a.this.m7664a(a0Var, bVar, cVar, iOException, z);
                    }
                });
            }
        }

        /* renamed from: a */
        public /* synthetic */ void m7664a(MediaSourceEventListener a0Var, C4485b bVar, C4486c cVar, IOException iOException, boolean z) {
            a0Var.onLoadError(this.f14871a, this.f14872b, bVar, cVar, iOException, z);
        }

        /* renamed from: a */
        public void m7675a(int i, long j, long j2) {
            m7652b(new C4486c(1, i, null, 3, null, m7672a(j), m7672a(j2)));
        }

        /* renamed from: a */
        public /* synthetic */ void m7661a(MediaSourceEventListener a0Var, MediaSource.C4574a aVar, C4486c cVar) {
            a0Var.onUpstreamDiscarded(this.f14871a, aVar, cVar);
        }

        /* renamed from: a */
        public void m7674a(int i, @Nullable Format format, int i2, @Nullable Object obj, long j) {
            m7667a(new C4486c(1, i, format, i2, obj, m7672a(j), -9223372036854775807L));
        }

        /* renamed from: a */
        public void m7667a(final C4486c cVar) {
            Iterator<C4484a> it = this.f14873c.iterator();
            while (it.hasNext()) {
                C4484a next = it.next();
                final MediaSourceEventListener a0Var = next.f14876b;
                m7670a(next.f14875a, new Runnable() { // from class: e.j.a.a.r0.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        MediaSourceEventListener.C4483a.this.m7663a(a0Var, cVar);
                    }
                });
            }
        }

        /* renamed from: a */
        public /* synthetic */ void m7663a(MediaSourceEventListener a0Var, C4486c cVar) {
            a0Var.onDownstreamFormatChanged(this.f14871a, this.f14872b, cVar);
        }

        /* renamed from: a */
        public final long m7672a(long j) {
            long b = C.m8806b(j);
            if (b == -9223372036854775807L) {
                return -9223372036854775807L;
            }
            return this.f14874d + b;
        }

        /* renamed from: a */
        public final void m7670a(Handler handler, Runnable runnable) {
            if (handler.getLooper() == Looper.myLooper()) {
                runnable.run();
            } else {
                handler.post(runnable);
            }
        }
    }

    /* compiled from: MediaSourceEventListener.java */
    /* renamed from: e.j.a.a.r0.a0$b */
    /* loaded from: classes.dex */
    public static final class C4485b {
        public C4485b(DataSpec lVar, Uri uri, Map<String, List<String>> map, long j, long j2, long j3) {
        }
    }

    /* compiled from: MediaSourceEventListener.java */
    /* renamed from: e.j.a.a.r0.a0$c */
    /* loaded from: classes.dex */
    public static final class C4486c {

        /* renamed from: a */
        public final int f14877a;

        /* renamed from: b */
        public final int f14878b;
        @Nullable

        /* renamed from: c */
        public final Format f14879c;

        /* renamed from: d */
        public final int f14880d;
        @Nullable

        /* renamed from: e */
        public final Object f14881e;

        /* renamed from: f */
        public final long f14882f;

        /* renamed from: g */
        public final long f14883g;

        public C4486c(int i, int i2, @Nullable Format format, int i3, @Nullable Object obj, long j, long j2) {
            this.f14877a = i;
            this.f14878b = i2;
            this.f14879c = format;
            this.f14880d = i3;
            this.f14881e = obj;
            this.f14882f = j;
            this.f14883g = j2;
        }
    }

    void onDownstreamFormatChanged(int i, @Nullable MediaSource.C4574a aVar, C4486c cVar);

    void onLoadCanceled(int i, @Nullable MediaSource.C4574a aVar, C4485b bVar, C4486c cVar);

    void onLoadCompleted(int i, @Nullable MediaSource.C4574a aVar, C4485b bVar, C4486c cVar);

    void onLoadError(int i, @Nullable MediaSource.C4574a aVar, C4485b bVar, C4486c cVar, IOException iOException, boolean z);

    void onLoadStarted(int i, @Nullable MediaSource.C4574a aVar, C4485b bVar, C4486c cVar);

    void onMediaPeriodCreated(int i, MediaSource.C4574a aVar);

    void onMediaPeriodReleased(int i, MediaSource.C4574a aVar);

    void onReadingStarted(int i, MediaSource.C4574a aVar);

    void onUpstreamDiscarded(int i, MediaSource.C4574a aVar, C4486c cVar);
}

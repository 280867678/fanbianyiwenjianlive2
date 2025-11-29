package e.j.a.a.r0;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.support.annotation.CheckResult;
import android.support.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import e.j.a.a.d;
import e.j.a.a.r0.a0;
import e.j.a.a.r0.z;
import e.j.a.a.v0.l;
import e.j.a.a.w0.e;
import java.io.IOException;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: MediaSourceEventListener.java */
/* loaded from: classes.dex */
public interface a0 {

    /* compiled from: MediaSourceEventListener.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final int f9834a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        public final z.a f9835b;

        /* renamed from: c  reason: collision with root package name */
        public final CopyOnWriteArrayList<C0098a> f9836c;

        /* renamed from: d  reason: collision with root package name */
        public final long f9837d;

        /* compiled from: MediaSourceEventListener.java */
        /* renamed from: e.j.a.a.r0.a0$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static final class C0098a {

            /* renamed from: a  reason: collision with root package name */
            public final Handler f9838a;

            /* renamed from: b  reason: collision with root package name */
            public final a0 f9839b;

            public C0098a(Handler handler, a0 a0Var) {
                this.f9838a = handler;
                this.f9839b = a0Var;
            }
        }

        public a() {
            this(new CopyOnWriteArrayList(), 0, null, 0L);
        }

        @CheckResult
        public a a(int i2, @Nullable z.a aVar, long j) {
            return new a(this.f9836c, i2, aVar, j);
        }

        public void b() {
            z.a aVar = this.f9835b;
            e.a(aVar);
            final z.a aVar2 = aVar;
            Iterator<C0098a> it = this.f9836c.iterator();
            while (it.hasNext()) {
                C0098a next = it.next();
                final a0 a0Var = next.f9839b;
                a(next.f9838a, new Runnable() { // from class: e.j.a.a.r0.k
                    @Override // java.lang.Runnable
                    public final void run() {
                        a0.a.this.b(a0Var, aVar2);
                    }
                });
            }
        }

        public void c(final b bVar, final c cVar) {
            Iterator<C0098a> it = this.f9836c.iterator();
            while (it.hasNext()) {
                C0098a next = it.next();
                final a0 a0Var = next.f9839b;
                a(next.f9838a, new Runnable() { // from class: e.j.a.a.r0.j
                    @Override // java.lang.Runnable
                    public final void run() {
                        a0.a.this.c(a0Var, bVar, cVar);
                    }
                });
            }
        }

        public a(CopyOnWriteArrayList<C0098a> copyOnWriteArrayList, int i2, @Nullable z.a aVar, long j) {
            this.f9836c = copyOnWriteArrayList;
            this.f9834a = i2;
            this.f9835b = aVar;
            this.f9837d = j;
        }

        public void a(Handler handler, a0 a0Var) {
            e.a((handler == null || a0Var == null) ? false : true);
            this.f9836c.add(new C0098a(handler, a0Var));
        }

        public void a(a0 a0Var) {
            Iterator<C0098a> it = this.f9836c.iterator();
            while (it.hasNext()) {
                C0098a next = it.next();
                if (next.f9839b == a0Var) {
                    this.f9836c.remove(next);
                }
            }
        }

        public /* synthetic */ void c(a0 a0Var, b bVar, c cVar) {
            a0Var.onLoadStarted(this.f9834a, this.f9835b, bVar, cVar);
        }

        public /* synthetic */ void b(a0 a0Var, z.a aVar) {
            a0Var.onMediaPeriodReleased(this.f9834a, aVar);
        }

        public void c() {
            z.a aVar = this.f9835b;
            e.a(aVar);
            final z.a aVar2 = aVar;
            Iterator<C0098a> it = this.f9836c.iterator();
            while (it.hasNext()) {
                C0098a next = it.next();
                final a0 a0Var = next.f9839b;
                a(next.f9838a, new Runnable() { // from class: e.j.a.a.r0.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        a0.a.this.c(a0Var, aVar2);
                    }
                });
            }
        }

        public void b(l lVar, Uri uri, Map<String, List<String>> map, int i2, long j, long j2, long j3) {
            b(lVar, uri, map, i2, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, j, j2, j3);
        }

        public void a() {
            z.a aVar = this.f9835b;
            e.a(aVar);
            final z.a aVar2 = aVar;
            Iterator<C0098a> it = this.f9836c.iterator();
            while (it.hasNext()) {
                C0098a next = it.next();
                final a0 a0Var = next.f9839b;
                a(next.f9838a, new Runnable() { // from class: e.j.a.a.r0.h
                    @Override // java.lang.Runnable
                    public final void run() {
                        a0.a.this.a(a0Var, aVar2);
                    }
                });
            }
        }

        public void b(l lVar, Uri uri, Map<String, List<String>> map, int i2, int i3, @Nullable Format format, int i4, @Nullable Object obj, long j, long j2, long j3, long j4, long j5) {
            b(new b(lVar, uri, map, j3, j4, j5), new c(i2, i3, format, i4, obj, a(j), a(j2)));
        }

        public /* synthetic */ void c(a0 a0Var, z.a aVar) {
            a0Var.onReadingStarted(this.f9834a, aVar);
        }

        public /* synthetic */ void a(a0 a0Var, z.a aVar) {
            a0Var.onMediaPeriodCreated(this.f9834a, aVar);
        }

        public void b(final b bVar, final c cVar) {
            Iterator<C0098a> it = this.f9836c.iterator();
            while (it.hasNext()) {
                C0098a next = it.next();
                final a0 a0Var = next.f9839b;
                a(next.f9838a, new Runnable() { // from class: e.j.a.a.r0.g
                    @Override // java.lang.Runnable
                    public final void run() {
                        a0.a.this.b(a0Var, bVar, cVar);
                    }
                });
            }
        }

        public void a(l lVar, int i2, long j) {
            a(lVar, i2, -1, (Format) null, 0, (Object) null, -9223372036854775807L, -9223372036854775807L, j);
        }

        public void a(l lVar, int i2, int i3, @Nullable Format format, int i4, @Nullable Object obj, long j, long j2, long j3) {
            c(new b(lVar, lVar.f10750a, Collections.emptyMap(), j3, 0L, 0L), new c(i2, i3, format, i4, obj, a(j), a(j2)));
        }

        public /* synthetic */ void b(a0 a0Var, b bVar, c cVar) {
            a0Var.onLoadCompleted(this.f9834a, this.f9835b, bVar, cVar);
        }

        public void b(final c cVar) {
            z.a aVar = this.f9835b;
            e.a(aVar);
            final z.a aVar2 = aVar;
            Iterator<C0098a> it = this.f9836c.iterator();
            while (it.hasNext()) {
                C0098a next = it.next();
                final a0 a0Var = next.f9839b;
                a(next.f9838a, new Runnable() { // from class: e.j.a.a.r0.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        a0.a.this.a(a0Var, aVar2, cVar);
                    }
                });
            }
        }

        public void a(l lVar, Uri uri, Map<String, List<String>> map, int i2, long j, long j2, long j3) {
            a(lVar, uri, map, i2, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, j, j2, j3);
        }

        public void a(l lVar, Uri uri, Map<String, List<String>> map, int i2, int i3, @Nullable Format format, int i4, @Nullable Object obj, long j, long j2, long j3, long j4, long j5) {
            a(new b(lVar, uri, map, j3, j4, j5), new c(i2, i3, format, i4, obj, a(j), a(j2)));
        }

        public void a(final b bVar, final c cVar) {
            Iterator<C0098a> it = this.f9836c.iterator();
            while (it.hasNext()) {
                C0098a next = it.next();
                final a0 a0Var = next.f9839b;
                a(next.f9838a, new Runnable() { // from class: e.j.a.a.r0.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        a0.a.this.a(a0Var, bVar, cVar);
                    }
                });
            }
        }

        public /* synthetic */ void a(a0 a0Var, b bVar, c cVar) {
            a0Var.onLoadCanceled(this.f9834a, this.f9835b, bVar, cVar);
        }

        public void a(l lVar, Uri uri, Map<String, List<String>> map, int i2, long j, long j2, long j3, IOException iOException, boolean z) {
            a(lVar, uri, map, i2, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, j, j2, j3, iOException, z);
        }

        public void a(l lVar, Uri uri, Map<String, List<String>> map, int i2, int i3, @Nullable Format format, int i4, @Nullable Object obj, long j, long j2, long j3, long j4, long j5, IOException iOException, boolean z) {
            a(new b(lVar, uri, map, j3, j4, j5), new c(i2, i3, format, i4, obj, a(j), a(j2)), iOException, z);
        }

        public void a(final b bVar, final c cVar, final IOException iOException, final boolean z) {
            Iterator<C0098a> it = this.f9836c.iterator();
            while (it.hasNext()) {
                C0098a next = it.next();
                final a0 a0Var = next.f9839b;
                a(next.f9838a, new Runnable() { // from class: e.j.a.a.r0.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        a0.a.this.a(a0Var, bVar, cVar, iOException, z);
                    }
                });
            }
        }

        public /* synthetic */ void a(a0 a0Var, b bVar, c cVar, IOException iOException, boolean z) {
            a0Var.onLoadError(this.f9834a, this.f9835b, bVar, cVar, iOException, z);
        }

        public void a(int i2, long j, long j2) {
            b(new c(1, i2, null, 3, null, a(j), a(j2)));
        }

        public /* synthetic */ void a(a0 a0Var, z.a aVar, c cVar) {
            a0Var.onUpstreamDiscarded(this.f9834a, aVar, cVar);
        }

        public void a(int i2, @Nullable Format format, int i3, @Nullable Object obj, long j) {
            a(new c(1, i2, format, i3, obj, a(j), -9223372036854775807L));
        }

        public void a(final c cVar) {
            Iterator<C0098a> it = this.f9836c.iterator();
            while (it.hasNext()) {
                C0098a next = it.next();
                final a0 a0Var = next.f9839b;
                a(next.f9838a, new Runnable() { // from class: e.j.a.a.r0.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        a0.a.this.a(a0Var, cVar);
                    }
                });
            }
        }

        public /* synthetic */ void a(a0 a0Var, c cVar) {
            a0Var.onDownstreamFormatChanged(this.f9834a, this.f9835b, cVar);
        }

        public final long a(long j) {
            long b2 = d.b(j);
            if (b2 == -9223372036854775807L) {
                return -9223372036854775807L;
            }
            return this.f9837d + b2;
        }

        public final void a(Handler handler, Runnable runnable) {
            if (handler.getLooper() == Looper.myLooper()) {
                runnable.run();
            } else {
                handler.post(runnable);
            }
        }
    }

    /* compiled from: MediaSourceEventListener.java */
    /* loaded from: classes.dex */
    public static final class b {
        public b(l lVar, Uri uri, Map<String, List<String>> map, long j, long j2, long j3) {
        }
    }

    /* compiled from: MediaSourceEventListener.java */
    /* loaded from: classes.dex */
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        public final int f9840a;

        /* renamed from: b  reason: collision with root package name */
        public final int f9841b;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        public final Format f9842c;

        /* renamed from: d  reason: collision with root package name */
        public final int f9843d;
        @Nullable

        /* renamed from: e  reason: collision with root package name */
        public final Object f9844e;

        /* renamed from: f  reason: collision with root package name */
        public final long f9845f;

        /* renamed from: g  reason: collision with root package name */
        public final long f9846g;

        public c(int i2, int i3, @Nullable Format format, int i4, @Nullable Object obj, long j, long j2) {
            this.f9840a = i2;
            this.f9841b = i3;
            this.f9842c = format;
            this.f9843d = i4;
            this.f9844e = obj;
            this.f9845f = j;
            this.f9846g = j2;
        }
    }

    void onDownstreamFormatChanged(int i2, @Nullable z.a aVar, c cVar);

    void onLoadCanceled(int i2, @Nullable z.a aVar, b bVar, c cVar);

    void onLoadCompleted(int i2, @Nullable z.a aVar, b bVar, c cVar);

    void onLoadError(int i2, @Nullable z.a aVar, b bVar, c cVar, IOException iOException, boolean z);

    void onLoadStarted(int i2, @Nullable z.a aVar, b bVar, c cVar);

    void onMediaPeriodCreated(int i2, z.a aVar);

    void onMediaPeriodReleased(int i2, z.a aVar);

    void onReadingStarted(int i2, z.a aVar);

    void onUpstreamDiscarded(int i2, z.a aVar, c cVar);
}

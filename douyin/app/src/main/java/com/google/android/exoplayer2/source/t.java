package com.google.android.exoplayer2.source;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.s;
import com.google.android.exoplayer2.upstream.DataSpec;
import java.io.IOException;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: MediaSourceEventListener.java */
/* loaded from: classes.dex */
public interface t {

    /* compiled from: MediaSourceEventListener.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final int f5300a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        public final s.a f5301b;

        /* renamed from: c  reason: collision with root package name */
        private final CopyOnWriteArrayList<j> f5302c;

        /* renamed from: d  reason: collision with root package name */
        private final long f5303d;

        /* compiled from: MediaSourceEventListener.java */
        /* renamed from: com.google.android.exoplayer2.source.t$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class RunnableC0202a implements Runnable {
            final /* synthetic */ t o0;

            RunnableC0202a(t tVar) {
                this.o0 = tVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                t tVar = this.o0;
                a aVar = a.this;
                tVar.c(aVar.f5300a, aVar.f5301b);
            }
        }

        /* compiled from: MediaSourceEventListener.java */
        /* loaded from: classes.dex */
        class b implements Runnable {
            final /* synthetic */ t o0;

            b(t tVar) {
                this.o0 = tVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                t tVar = this.o0;
                a aVar = a.this;
                tVar.b(aVar.f5300a, aVar.f5301b);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: MediaSourceEventListener.java */
        /* loaded from: classes.dex */
        public class c implements Runnable {
            final /* synthetic */ t o0;
            final /* synthetic */ b p0;
            final /* synthetic */ c q0;

            c(t tVar, b bVar, c cVar) {
                this.o0 = tVar;
                this.p0 = bVar;
                this.q0 = cVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                t tVar = this.o0;
                a aVar = a.this;
                tVar.c(aVar.f5300a, aVar.f5301b, this.p0, this.q0);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: MediaSourceEventListener.java */
        /* loaded from: classes.dex */
        public class d implements Runnable {
            final /* synthetic */ t o0;
            final /* synthetic */ b p0;
            final /* synthetic */ c q0;

            d(t tVar, b bVar, c cVar) {
                this.o0 = tVar;
                this.p0 = bVar;
                this.q0 = cVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                t tVar = this.o0;
                a aVar = a.this;
                tVar.a(aVar.f5300a, aVar.f5301b, this.p0, this.q0);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: MediaSourceEventListener.java */
        /* loaded from: classes.dex */
        public class e implements Runnable {
            final /* synthetic */ t o0;
            final /* synthetic */ b p0;
            final /* synthetic */ c q0;

            e(t tVar, b bVar, c cVar) {
                this.o0 = tVar;
                this.p0 = bVar;
                this.q0 = cVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                t tVar = this.o0;
                a aVar = a.this;
                tVar.b(aVar.f5300a, aVar.f5301b, this.p0, this.q0);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: MediaSourceEventListener.java */
        /* loaded from: classes.dex */
        public class f implements Runnable {
            final /* synthetic */ t o0;
            final /* synthetic */ b p0;
            final /* synthetic */ c q0;
            final /* synthetic */ IOException r0;
            final /* synthetic */ boolean s0;

            f(t tVar, b bVar, c cVar, IOException iOException, boolean z) {
                this.o0 = tVar;
                this.p0 = bVar;
                this.q0 = cVar;
                this.r0 = iOException;
                this.s0 = z;
            }

            @Override // java.lang.Runnable
            public void run() {
                t tVar = this.o0;
                a aVar = a.this;
                tVar.a(aVar.f5300a, aVar.f5301b, this.p0, this.q0, this.r0, this.s0);
            }
        }

        /* compiled from: MediaSourceEventListener.java */
        /* loaded from: classes.dex */
        class g implements Runnable {
            final /* synthetic */ t o0;

            g(t tVar) {
                this.o0 = tVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                t tVar = this.o0;
                a aVar = a.this;
                tVar.a(aVar.f5300a, aVar.f5301b);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: MediaSourceEventListener.java */
        /* loaded from: classes.dex */
        public class h implements Runnable {
            final /* synthetic */ t o0;
            final /* synthetic */ c p0;

            h(t tVar, c cVar) {
                this.o0 = tVar;
                this.p0 = cVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                t tVar = this.o0;
                a aVar = a.this;
                tVar.a(aVar.f5300a, aVar.f5301b, this.p0);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: MediaSourceEventListener.java */
        /* loaded from: classes.dex */
        public class i implements Runnable {
            final /* synthetic */ t o0;
            final /* synthetic */ c p0;

            i(t tVar, c cVar) {
                this.o0 = tVar;
                this.p0 = cVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                t tVar = this.o0;
                a aVar = a.this;
                tVar.b(aVar.f5300a, aVar.f5301b, this.p0);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: MediaSourceEventListener.java */
        /* loaded from: classes.dex */
        public static final class j {

            /* renamed from: a  reason: collision with root package name */
            public final Handler f5304a;

            /* renamed from: b  reason: collision with root package name */
            public final t f5305b;

            public j(Handler handler, t tVar) {
                this.f5304a = handler;
                this.f5305b = tVar;
            }
        }

        public a() {
            this(new CopyOnWriteArrayList(), 0, null, 0L);
        }

        @CheckResult
        public a a(int i2, @Nullable s.a aVar, long j2) {
            return new a(this.f5302c, i2, aVar, j2);
        }

        public void b() {
            com.google.android.exoplayer2.util.a.b(this.f5301b != null);
            Iterator<j> it = this.f5302c.iterator();
            while (it.hasNext()) {
                j next = it.next();
                a(next.f5304a, new b(next.f5305b));
            }
        }

        public void c(b bVar, c cVar) {
            Iterator<j> it = this.f5302c.iterator();
            while (it.hasNext()) {
                j next = it.next();
                a(next.f5304a, new c(next.f5305b, bVar, cVar));
            }
        }

        private a(CopyOnWriteArrayList<j> copyOnWriteArrayList, int i2, @Nullable s.a aVar, long j2) {
            this.f5302c = copyOnWriteArrayList;
            this.f5300a = i2;
            this.f5301b = aVar;
            this.f5303d = j2;
        }

        public void a(Handler handler, t tVar) {
            com.google.android.exoplayer2.util.a.a((handler == null || tVar == null) ? false : true);
            this.f5302c.add(new j(handler, tVar));
        }

        public void a(t tVar) {
            Iterator<j> it = this.f5302c.iterator();
            while (it.hasNext()) {
                j next = it.next();
                if (next.f5305b == tVar) {
                    this.f5302c.remove(next);
                }
            }
        }

        public void c() {
            com.google.android.exoplayer2.util.a.b(this.f5301b != null);
            Iterator<j> it = this.f5302c.iterator();
            while (it.hasNext()) {
                j next = it.next();
                a(next.f5304a, new g(next.f5305b));
            }
        }

        public void b(DataSpec dataSpec, int i2, long j2, long j3, long j4) {
            b(dataSpec, i2, -1, null, 0, null, C.f4435b, C.f4435b, j2, j3, j4);
        }

        public void b(DataSpec dataSpec, int i2, int i3, @Nullable Format format, int i4, @Nullable Object obj, long j2, long j3, long j4, long j5, long j6) {
            b(new b(dataSpec, j4, j5, j6), new c(i2, i3, format, i4, obj, a(j2), a(j3)));
        }

        public void a() {
            com.google.android.exoplayer2.util.a.b(this.f5301b != null);
            Iterator<j> it = this.f5302c.iterator();
            while (it.hasNext()) {
                j next = it.next();
                a(next.f5304a, new RunnableC0202a(next.f5305b));
            }
        }

        public void b(b bVar, c cVar) {
            Iterator<j> it = this.f5302c.iterator();
            while (it.hasNext()) {
                j next = it.next();
                a(next.f5304a, new d(next.f5305b, bVar, cVar));
            }
        }

        public void a(DataSpec dataSpec, int i2, long j2) {
            a(dataSpec, i2, -1, null, 0, null, C.f4435b, C.f4435b, j2);
        }

        public void a(DataSpec dataSpec, int i2, int i3, @Nullable Format format, int i4, @Nullable Object obj, long j2, long j3, long j4) {
            c(new b(dataSpec, j4, 0L, 0L), new c(i2, i3, format, i4, obj, a(j2), a(j3)));
        }

        public void b(c cVar) {
            Iterator<j> it = this.f5302c.iterator();
            while (it.hasNext()) {
                j next = it.next();
                a(next.f5304a, new h(next.f5305b, cVar));
            }
        }

        public void a(DataSpec dataSpec, int i2, long j2, long j3, long j4) {
            a(dataSpec, i2, -1, null, 0, null, C.f4435b, C.f4435b, j2, j3, j4);
        }

        public void a(DataSpec dataSpec, int i2, int i3, @Nullable Format format, int i4, @Nullable Object obj, long j2, long j3, long j4, long j5, long j6) {
            a(new b(dataSpec, j4, j5, j6), new c(i2, i3, format, i4, obj, a(j2), a(j3)));
        }

        public void a(b bVar, c cVar) {
            Iterator<j> it = this.f5302c.iterator();
            while (it.hasNext()) {
                j next = it.next();
                a(next.f5304a, new e(next.f5305b, bVar, cVar));
            }
        }

        public void a(DataSpec dataSpec, int i2, long j2, long j3, long j4, IOException iOException, boolean z) {
            a(dataSpec, i2, -1, null, 0, null, C.f4435b, C.f4435b, j2, j3, j4, iOException, z);
        }

        public void a(DataSpec dataSpec, int i2, int i3, @Nullable Format format, int i4, @Nullable Object obj, long j2, long j3, long j4, long j5, long j6, IOException iOException, boolean z) {
            a(new b(dataSpec, j4, j5, j6), new c(i2, i3, format, i4, obj, a(j2), a(j3)), iOException, z);
        }

        public void a(b bVar, c cVar, IOException iOException, boolean z) {
            Iterator<j> it = this.f5302c.iterator();
            while (it.hasNext()) {
                j next = it.next();
                a(next.f5304a, new f(next.f5305b, bVar, cVar, iOException, z));
            }
        }

        public void a(int i2, long j2, long j3) {
            b(new c(1, i2, null, 3, null, a(j2), a(j3)));
        }

        public void a(int i2, @Nullable Format format, int i3, @Nullable Object obj, long j2) {
            a(new c(1, i2, format, i3, obj, a(j2), C.f4435b));
        }

        public void a(c cVar) {
            Iterator<j> it = this.f5302c.iterator();
            while (it.hasNext()) {
                j next = it.next();
                a(next.f5304a, new i(next.f5305b, cVar));
            }
        }

        private long a(long j2) {
            long b2 = C.b(j2);
            return b2 == C.f4435b ? C.f4435b : this.f5303d + b2;
        }

        private void a(Handler handler, Runnable runnable) {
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

        /* renamed from: a  reason: collision with root package name */
        public final DataSpec f5306a;

        /* renamed from: b  reason: collision with root package name */
        public final long f5307b;

        /* renamed from: c  reason: collision with root package name */
        public final long f5308c;

        /* renamed from: d  reason: collision with root package name */
        public final long f5309d;

        public b(DataSpec dataSpec, long j, long j2, long j3) {
            this.f5306a = dataSpec;
            this.f5307b = j;
            this.f5308c = j2;
            this.f5309d = j3;
        }
    }

    /* compiled from: MediaSourceEventListener.java */
    /* loaded from: classes.dex */
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        public final int f5310a;

        /* renamed from: b  reason: collision with root package name */
        public final int f5311b;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        public final Format f5312c;

        /* renamed from: d  reason: collision with root package name */
        public final int f5313d;
        @Nullable
        public final Object e;
        public final long f;
        public final long g;

        public c(int i, int i2, @Nullable Format format, int i3, @Nullable Object obj, long j, long j2) {
            this.f5310a = i;
            this.f5311b = i2;
            this.f5312c = format;
            this.f5313d = i3;
            this.e = obj;
            this.f = j;
            this.g = j2;
        }
    }

    void a(int i, s.a aVar);

    void a(int i, @Nullable s.a aVar, b bVar, c cVar);

    void a(int i, @Nullable s.a aVar, b bVar, c cVar, IOException iOException, boolean z);

    void a(int i, s.a aVar, c cVar);

    void b(int i, s.a aVar);

    void b(int i, @Nullable s.a aVar, b bVar, c cVar);

    void b(int i, @Nullable s.a aVar, c cVar);

    void c(int i, s.a aVar);

    void c(int i, @Nullable s.a aVar, b bVar, c cVar);
}

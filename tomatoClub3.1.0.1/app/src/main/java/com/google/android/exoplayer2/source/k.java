package com.google.android.exoplayer2.source;

import android.os.Handler;
import android.os.Looper;
import android.support.annotation.CheckResult;
import android.support.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.j;
import com.google.android.exoplayer2.upstream.g;
import java.io.IOException;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: MediaSourceEventListener.java */
/* loaded from: classes.dex */
public interface k {

    /* compiled from: MediaSourceEventListener.java */
    /* loaded from: classes.dex */
    public static final class a {
        public final int a;
        @Nullable
        public final j.a b;
        private final CopyOnWriteArrayList<j> c;
        private final long d;

        /* compiled from: MediaSourceEventListener.java */
        /* renamed from: com.google.android.exoplayer2.source.k$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class RunnableC0062a implements Runnable {
            final /* synthetic */ k a;

            RunnableC0062a(k kVar) {
                this.a = kVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                k kVar = this.a;
                a aVar = a.this;
                kVar.c(aVar.a, aVar.b);
            }
        }

        /* compiled from: MediaSourceEventListener.java */
        /* loaded from: classes.dex */
        class b implements Runnable {
            final /* synthetic */ k a;

            b(k kVar) {
                this.a = kVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                k kVar = this.a;
                a aVar = a.this;
                kVar.b(aVar.a, aVar.b);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: MediaSourceEventListener.java */
        /* loaded from: classes.dex */
        public class c implements Runnable {
            final /* synthetic */ k a;
            final /* synthetic */ b b;
            final /* synthetic */ c c;

            c(k kVar, b bVar, c cVar) {
                this.a = kVar;
                this.b = bVar;
                this.c = cVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                k kVar = this.a;
                a aVar = a.this;
                kVar.c(aVar.a, aVar.b, this.b, this.c);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: MediaSourceEventListener.java */
        /* loaded from: classes.dex */
        public class d implements Runnable {
            final /* synthetic */ k a;
            final /* synthetic */ b b;
            final /* synthetic */ c c;

            d(k kVar, b bVar, c cVar) {
                this.a = kVar;
                this.b = bVar;
                this.c = cVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                k kVar = this.a;
                a aVar = a.this;
                kVar.a(aVar.a, aVar.b, this.b, this.c);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: MediaSourceEventListener.java */
        /* loaded from: classes.dex */
        public class e implements Runnable {
            final /* synthetic */ k a;
            final /* synthetic */ b b;
            final /* synthetic */ c c;

            e(k kVar, b bVar, c cVar) {
                this.a = kVar;
                this.b = bVar;
                this.c = cVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                k kVar = this.a;
                a aVar = a.this;
                kVar.b(aVar.a, aVar.b, this.b, this.c);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: MediaSourceEventListener.java */
        /* loaded from: classes.dex */
        public class f implements Runnable {
            final /* synthetic */ k a;
            final /* synthetic */ b b;
            final /* synthetic */ c c;
            final /* synthetic */ IOException d;
            final /* synthetic */ boolean e;

            f(k kVar, b bVar, c cVar, IOException iOException, boolean z) {
                this.a = kVar;
                this.b = bVar;
                this.c = cVar;
                this.d = iOException;
                this.e = z;
            }

            @Override // java.lang.Runnable
            public void run() {
                k kVar = this.a;
                a aVar = a.this;
                kVar.a(aVar.a, aVar.b, this.b, this.c, this.d, this.e);
            }
        }

        /* compiled from: MediaSourceEventListener.java */
        /* loaded from: classes.dex */
        class g implements Runnable {
            final /* synthetic */ k a;

            g(k kVar) {
                this.a = kVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                k kVar = this.a;
                a aVar = a.this;
                kVar.a(aVar.a, aVar.b);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: MediaSourceEventListener.java */
        /* loaded from: classes.dex */
        public class h implements Runnable {
            final /* synthetic */ k a;
            final /* synthetic */ c b;

            h(k kVar, c cVar) {
                this.a = kVar;
                this.b = cVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                k kVar = this.a;
                a aVar = a.this;
                kVar.a(aVar.a, aVar.b, this.b);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: MediaSourceEventListener.java */
        /* loaded from: classes.dex */
        public class i implements Runnable {
            final /* synthetic */ k a;
            final /* synthetic */ c b;

            i(k kVar, c cVar) {
                this.a = kVar;
                this.b = cVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                k kVar = this.a;
                a aVar = a.this;
                kVar.b(aVar.a, aVar.b, this.b);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: MediaSourceEventListener.java */
        /* loaded from: classes.dex */
        public static final class j {
            public final Handler a;
            public final k b;

            public j(Handler handler, k kVar) {
                this.a = handler;
                this.b = kVar;
            }
        }

        public a() {
            this(new CopyOnWriteArrayList(), 0, null, 0L);
        }

        @CheckResult
        public a a(int i2, @Nullable j.a aVar, long j2) {
            return new a(this.c, i2, aVar, j2);
        }

        public void b() {
            com.google.android.exoplayer2.util.a.b(this.b != null);
            Iterator<j> it2 = this.c.iterator();
            while (it2.hasNext()) {
                j next = it2.next();
                a(next.a, new b(next.b));
            }
        }

        public void c(b bVar, c cVar) {
            Iterator<j> it2 = this.c.iterator();
            while (it2.hasNext()) {
                j next = it2.next();
                a(next.a, new c(next.b, bVar, cVar));
            }
        }

        private a(CopyOnWriteArrayList<j> copyOnWriteArrayList, int i2, @Nullable j.a aVar, long j2) {
            this.c = copyOnWriteArrayList;
            this.a = i2;
            this.b = aVar;
            this.d = j2;
        }

        public void a(Handler handler, k kVar) {
            com.google.android.exoplayer2.util.a.a((handler == null || kVar == null) ? false : true);
            this.c.add(new j(handler, kVar));
        }

        public void a(k kVar) {
            Iterator<j> it2 = this.c.iterator();
            while (it2.hasNext()) {
                j next = it2.next();
                if (next.b == kVar) {
                    this.c.remove(next);
                }
            }
        }

        public void c() {
            com.google.android.exoplayer2.util.a.b(this.b != null);
            Iterator<j> it2 = this.c.iterator();
            while (it2.hasNext()) {
                j next = it2.next();
                a(next.a, new g(next.b));
            }
        }

        public void b(com.google.android.exoplayer2.upstream.g gVar, int i2, long j2, long j3, long j4) {
            b(gVar, i2, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, j2, j3, j4);
        }

        public void b(com.google.android.exoplayer2.upstream.g gVar, int i2, int i3, @Nullable Format format, int i4, @Nullable Object obj, long j2, long j3, long j4, long j5, long j6) {
            b(new b(gVar, j4, j5, j6), new c(i2, i3, format, i4, obj, a(j2), a(j3)));
        }

        public void a() {
            com.google.android.exoplayer2.util.a.b(this.b != null);
            Iterator<j> it2 = this.c.iterator();
            while (it2.hasNext()) {
                j next = it2.next();
                a(next.a, new RunnableC0062a(next.b));
            }
        }

        public void b(b bVar, c cVar) {
            Iterator<j> it2 = this.c.iterator();
            while (it2.hasNext()) {
                j next = it2.next();
                a(next.a, new d(next.b, bVar, cVar));
            }
        }

        public void a(com.google.android.exoplayer2.upstream.g gVar, int i2, long j2) {
            a(gVar, i2, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, j2);
        }

        public void a(com.google.android.exoplayer2.upstream.g gVar, int i2, int i3, @Nullable Format format, int i4, @Nullable Object obj, long j2, long j3, long j4) {
            c(new b(gVar, j4, 0L, 0L), new c(i2, i3, format, i4, obj, a(j2), a(j3)));
        }

        public void b(c cVar) {
            Iterator<j> it2 = this.c.iterator();
            while (it2.hasNext()) {
                j next = it2.next();
                a(next.a, new h(next.b, cVar));
            }
        }

        public void a(com.google.android.exoplayer2.upstream.g gVar, int i2, long j2, long j3, long j4) {
            a(gVar, i2, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, j2, j3, j4);
        }

        public void a(com.google.android.exoplayer2.upstream.g gVar, int i2, int i3, @Nullable Format format, int i4, @Nullable Object obj, long j2, long j3, long j4, long j5, long j6) {
            a(new b(gVar, j4, j5, j6), new c(i2, i3, format, i4, obj, a(j2), a(j3)));
        }

        public void a(b bVar, c cVar) {
            Iterator<j> it2 = this.c.iterator();
            while (it2.hasNext()) {
                j next = it2.next();
                a(next.a, new e(next.b, bVar, cVar));
            }
        }

        public void a(com.google.android.exoplayer2.upstream.g gVar, int i2, long j2, long j3, long j4, IOException iOException, boolean z) {
            a(gVar, i2, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, j2, j3, j4, iOException, z);
        }

        public void a(com.google.android.exoplayer2.upstream.g gVar, int i2, int i3, @Nullable Format format, int i4, @Nullable Object obj, long j2, long j3, long j4, long j5, long j6, IOException iOException, boolean z) {
            a(new b(gVar, j4, j5, j6), new c(i2, i3, format, i4, obj, a(j2), a(j3)), iOException, z);
        }

        public void a(b bVar, c cVar, IOException iOException, boolean z) {
            Iterator<j> it2 = this.c.iterator();
            while (it2.hasNext()) {
                j next = it2.next();
                a(next.a, new f(next.b, bVar, cVar, iOException, z));
            }
        }

        public void a(int i2, long j2, long j3) {
            b(new c(1, i2, null, 3, null, a(j2), a(j3)));
        }

        public void a(int i2, @Nullable Format format, int i3, @Nullable Object obj, long j2) {
            a(new c(1, i2, format, i3, obj, a(j2), -9223372036854775807L));
        }

        public void a(c cVar) {
            Iterator<j> it2 = this.c.iterator();
            while (it2.hasNext()) {
                j next = it2.next();
                a(next.a, new i(next.b, cVar));
            }
        }

        private long a(long j2) {
            long b2 = com.google.android.exoplayer2.b.b(j2);
            if (b2 == -9223372036854775807L) {
                return -9223372036854775807L;
            }
            return this.d + b2;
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
        public b(g gVar, long j, long j2, long j3) {
        }
    }

    /* compiled from: MediaSourceEventListener.java */
    /* loaded from: classes.dex */
    public static final class c {
        public c(int i, int i2, @Nullable Format format, int i3, @Nullable Object obj, long j, long j2) {
        }
    }

    void a(int i, j.a aVar);

    void a(int i, @Nullable j.a aVar, b bVar, c cVar);

    void a(int i, @Nullable j.a aVar, b bVar, c cVar, IOException iOException, boolean z);

    void a(int i, j.a aVar, c cVar);

    void b(int i, j.a aVar);

    void b(int i, @Nullable j.a aVar, b bVar, c cVar);

    void b(int i, @Nullable j.a aVar, c cVar);

    void c(int i, j.a aVar);

    void c(int i, @Nullable j.a aVar, b bVar, c cVar);
}

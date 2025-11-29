package com.google.android.exoplayer2.source;

import android.os.Handler;
import android.os.Looper;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0236j;
import com.google.android.exoplayer2.C6011c;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.AbstractC6541s;
import com.google.android.exoplayer2.upstream.C6785j;
import com.google.android.exoplayer2.util.C6808a;
import java.io.IOException;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: com.google.android.exoplayer2.source.t */
/* loaded from: classes3.dex */
public interface AbstractC6568t {
    void onDownstreamFormatChanged(int i, @AbstractC0209ag AbstractC6541s.C6542a aVar, C6581c cVar);

    void onLoadCanceled(int i, @AbstractC0209ag AbstractC6541s.C6542a aVar, C6580b bVar, C6581c cVar);

    void onLoadCompleted(int i, @AbstractC0209ag AbstractC6541s.C6542a aVar, C6580b bVar, C6581c cVar);

    void onLoadError(int i, @AbstractC0209ag AbstractC6541s.C6542a aVar, C6580b bVar, C6581c cVar, IOException iOException, boolean z);

    void onLoadStarted(int i, @AbstractC0209ag AbstractC6541s.C6542a aVar, C6580b bVar, C6581c cVar);

    void onMediaPeriodCreated(int i, AbstractC6541s.C6542a aVar);

    void onMediaPeriodReleased(int i, AbstractC6541s.C6542a aVar);

    void onReadingStarted(int i, AbstractC6541s.C6542a aVar);

    void onUpstreamDiscarded(int i, AbstractC6541s.C6542a aVar, C6581c cVar);

    /* renamed from: com.google.android.exoplayer2.source.t$b */
    /* loaded from: classes4.dex */
    public static final class C6580b {

        /* renamed from: a */
        public final C6785j f21022a;

        /* renamed from: b */
        public final long f21023b;

        /* renamed from: c */
        public final long f21024c;

        /* renamed from: d */
        public final long f21025d;

        public C6580b(C6785j jVar, long j, long j2, long j3) {
            this.f21022a = jVar;
            this.f21023b = j;
            this.f21024c = j2;
            this.f21025d = j3;
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.t$c */
    /* loaded from: classes4.dex */
    public static final class C6581c {

        /* renamed from: a */
        public final int f21026a;

        /* renamed from: b */
        public final int f21027b;
        @AbstractC0209ag

        /* renamed from: c */
        public final Format f21028c;

        /* renamed from: d */
        public final int f21029d;
        @AbstractC0209ag

        /* renamed from: e */
        public final Object f21030e;

        /* renamed from: f */
        public final long f21031f;

        /* renamed from: g */
        public final long f21032g;

        public C6581c(int i, int i2, @AbstractC0209ag Format format, int i3, @AbstractC0209ag Object obj, long j, long j2) {
            this.f21026a = i;
            this.f21027b = i2;
            this.f21028c = format;
            this.f21029d = i3;
            this.f21030e = obj;
            this.f21031f = j;
            this.f21032g = j2;
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.t$a */
    /* loaded from: classes4.dex */
    public static final class C6569a {

        /* renamed from: a */
        public final int f20986a;
        @AbstractC0209ag

        /* renamed from: b */
        public final AbstractC6541s.C6542a f20987b;

        /* renamed from: c */
        private final CopyOnWriteArrayList<C6579a> f20988c;

        /* renamed from: d */
        private final long f20989d;

        public C6569a() {
            this(new CopyOnWriteArrayList(), 0, null, 0L);
        }

        private C6569a(CopyOnWriteArrayList<C6579a> copyOnWriteArrayList, int i, @AbstractC0209ag AbstractC6541s.C6542a aVar, long j) {
            this.f20988c = copyOnWriteArrayList;
            this.f20986a = i;
            this.f20987b = aVar;
            this.f20989d = j;
        }

        @AbstractC0236j
        /* renamed from: a */
        public C6569a m48873a(int i, @AbstractC0209ag AbstractC6541s.C6542a aVar, long j) {
            return new C6569a(this.f20988c, i, aVar, j);
        }

        /* renamed from: a */
        public void m48871a(Handler handler, AbstractC6568t tVar) {
            C6808a.m47824a((handler == null || tVar == null) ? false : true);
            this.f20988c.add(new C6579a(handler, tVar));
        }

        /* renamed from: a */
        public void m48866a(AbstractC6568t tVar) {
            Iterator<C6579a> it2 = this.f20988c.iterator();
            while (it2.hasNext()) {
                C6579a next = it2.next();
                if (next.f21021b == tVar) {
                    this.f20988c.remove(next);
                }
            }
        }

        /* renamed from: a */
        public void m48876a() {
            C6808a.m47822b(this.f20987b != null);
            Iterator<C6579a> it2 = this.f20988c.iterator();
            while (it2.hasNext()) {
                C6579a next = it2.next();
                final AbstractC6568t tVar = next.f21021b;
                m48870a(next.f21020a, new Runnable() { // from class: com.google.android.exoplayer2.source.t.a.1
                    @Override // java.lang.Runnable
                    public void run() {
                        tVar.onMediaPeriodCreated(C6569a.this.f20986a, C6569a.this.f20987b);
                    }
                });
            }
        }

        /* renamed from: b */
        public void m48859b() {
            C6808a.m47822b(this.f20987b != null);
            Iterator<C6579a> it2 = this.f20988c.iterator();
            while (it2.hasNext()) {
                C6579a next = it2.next();
                final AbstractC6568t tVar = next.f21021b;
                m48870a(next.f21020a, new Runnable() { // from class: com.google.android.exoplayer2.source.t.a.2
                    @Override // java.lang.Runnable
                    public void run() {
                        tVar.onMediaPeriodReleased(C6569a.this.f20986a, C6569a.this.f20987b);
                    }
                });
            }
        }

        /* renamed from: a */
        public void m48862a(C6785j jVar, int i, long j) {
            m48865a(jVar, i, -1, null, 0, null, C6011c.f17743b, C6011c.f17743b, j);
        }

        /* renamed from: a */
        public void m48865a(C6785j jVar, int i, int i2, @AbstractC0209ag Format format, int i3, @AbstractC0209ag Object obj, long j, long j2, long j3) {
            m48869a(new C6580b(jVar, j3, 0L, 0L), new C6581c(i, i2, format, i3, obj, m48872a(j), m48872a(j2)));
        }

        /* renamed from: a */
        public void m48869a(final C6580b bVar, final C6581c cVar) {
            Iterator<C6579a> it2 = this.f20988c.iterator();
            while (it2.hasNext()) {
                C6579a next = it2.next();
                final AbstractC6568t tVar = next.f21021b;
                m48870a(next.f21020a, new Runnable() { // from class: com.google.android.exoplayer2.source.t.a.3
                    @Override // java.lang.Runnable
                    public void run() {
                        tVar.onLoadStarted(C6569a.this.f20986a, C6569a.this.f20987b, bVar, cVar);
                    }
                });
            }
        }

        /* renamed from: a */
        public void m48861a(C6785j jVar, int i, long j, long j2, long j3) {
            m48864a(jVar, i, -1, null, 0, null, C6011c.f17743b, C6011c.f17743b, j, j2, j3);
        }

        /* renamed from: a */
        public void m48864a(C6785j jVar, int i, int i2, @AbstractC0209ag Format format, int i3, @AbstractC0209ag Object obj, long j, long j2, long j3, long j4, long j5) {
            m48858b(new C6580b(jVar, j3, j4, j5), new C6581c(i, i2, format, i3, obj, m48872a(j), m48872a(j2)));
        }

        /* renamed from: b */
        public void m48858b(final C6580b bVar, final C6581c cVar) {
            Iterator<C6579a> it2 = this.f20988c.iterator();
            while (it2.hasNext()) {
                C6579a next = it2.next();
                final AbstractC6568t tVar = next.f21021b;
                m48870a(next.f21020a, new Runnable() { // from class: com.google.android.exoplayer2.source.t.a.4
                    @Override // java.lang.Runnable
                    public void run() {
                        tVar.onLoadCompleted(C6569a.this.f20986a, C6569a.this.f20987b, bVar, cVar);
                    }
                });
            }
        }

        /* renamed from: b */
        public void m48855b(C6785j jVar, int i, long j, long j2, long j3) {
            m48856b(jVar, i, -1, null, 0, null, C6011c.f17743b, C6011c.f17743b, j, j2, j3);
        }

        /* renamed from: b */
        public void m48856b(C6785j jVar, int i, int i2, @AbstractC0209ag Format format, int i3, @AbstractC0209ag Object obj, long j, long j2, long j3, long j4, long j5) {
            m48853c(new C6580b(jVar, j3, j4, j5), new C6581c(i, i2, format, i3, obj, m48872a(j), m48872a(j2)));
        }

        /* renamed from: c */
        public void m48853c(final C6580b bVar, final C6581c cVar) {
            Iterator<C6579a> it2 = this.f20988c.iterator();
            while (it2.hasNext()) {
                C6579a next = it2.next();
                final AbstractC6568t tVar = next.f21021b;
                m48870a(next.f21020a, new Runnable() { // from class: com.google.android.exoplayer2.source.t.a.5
                    @Override // java.lang.Runnable
                    public void run() {
                        tVar.onLoadCanceled(C6569a.this.f20986a, C6569a.this.f20987b, bVar, cVar);
                    }
                });
            }
        }

        /* renamed from: a */
        public void m48860a(C6785j jVar, int i, long j, long j2, long j3, IOException iOException, boolean z) {
            m48863a(jVar, i, -1, null, 0, null, C6011c.f17743b, C6011c.f17743b, j, j2, j3, iOException, z);
        }

        /* renamed from: a */
        public void m48863a(C6785j jVar, int i, int i2, @AbstractC0209ag Format format, int i3, @AbstractC0209ag Object obj, long j, long j2, long j3, long j4, long j5, IOException iOException, boolean z) {
            m48868a(new C6580b(jVar, j3, j4, j5), new C6581c(i, i2, format, i3, obj, m48872a(j), m48872a(j2)), iOException, z);
        }

        /* renamed from: a */
        public void m48868a(final C6580b bVar, final C6581c cVar, final IOException iOException, final boolean z) {
            Iterator<C6579a> it2 = this.f20988c.iterator();
            while (it2.hasNext()) {
                C6579a next = it2.next();
                final AbstractC6568t tVar = next.f21021b;
                m48870a(next.f21020a, new Runnable() { // from class: com.google.android.exoplayer2.source.t.a.6
                    @Override // java.lang.Runnable
                    public void run() {
                        tVar.onLoadError(C6569a.this.f20986a, C6569a.this.f20987b, bVar, cVar, iOException, z);
                    }
                });
            }
        }

        /* renamed from: c */
        public void m48854c() {
            C6808a.m47822b(this.f20987b != null);
            Iterator<C6579a> it2 = this.f20988c.iterator();
            while (it2.hasNext()) {
                C6579a next = it2.next();
                final AbstractC6568t tVar = next.f21021b;
                m48870a(next.f21020a, new Runnable() { // from class: com.google.android.exoplayer2.source.t.a.7
                    @Override // java.lang.Runnable
                    public void run() {
                        tVar.onReadingStarted(C6569a.this.f20986a, C6569a.this.f20987b);
                    }
                });
            }
        }

        /* renamed from: a */
        public void m48875a(int i, long j, long j2) {
            m48867a(new C6581c(1, i, null, 3, null, m48872a(j), m48872a(j2)));
        }

        /* renamed from: a */
        public void m48867a(final C6581c cVar) {
            Iterator<C6579a> it2 = this.f20988c.iterator();
            while (it2.hasNext()) {
                C6579a next = it2.next();
                final AbstractC6568t tVar = next.f21021b;
                m48870a(next.f21020a, new Runnable() { // from class: com.google.android.exoplayer2.source.t.a.8
                    @Override // java.lang.Runnable
                    public void run() {
                        tVar.onUpstreamDiscarded(C6569a.this.f20986a, C6569a.this.f20987b, cVar);
                    }
                });
            }
        }

        /* renamed from: a */
        public void m48874a(int i, @AbstractC0209ag Format format, int i2, @AbstractC0209ag Object obj, long j) {
            m48857b(new C6581c(1, i, format, i2, obj, m48872a(j), C6011c.f17743b));
        }

        /* renamed from: b */
        public void m48857b(final C6581c cVar) {
            Iterator<C6579a> it2 = this.f20988c.iterator();
            while (it2.hasNext()) {
                C6579a next = it2.next();
                final AbstractC6568t tVar = next.f21021b;
                m48870a(next.f21020a, new Runnable() { // from class: com.google.android.exoplayer2.source.t.a.9
                    @Override // java.lang.Runnable
                    public void run() {
                        tVar.onDownstreamFormatChanged(C6569a.this.f20986a, C6569a.this.f20987b, cVar);
                    }
                });
            }
        }

        /* renamed from: a */
        private long m48872a(long j) {
            long a = C6011c.m50783a(j);
            return a == C6011c.f17743b ? C6011c.f17743b : this.f20989d + a;
        }

        /* renamed from: a */
        private void m48870a(Handler handler, Runnable runnable) {
            if (handler.getLooper() == Looper.myLooper()) {
                runnable.run();
            } else {
                handler.post(runnable);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: com.google.android.exoplayer2.source.t$a$a */
        /* loaded from: classes4.dex */
        public static final class C6579a {

            /* renamed from: a */
            public final Handler f21020a;

            /* renamed from: b */
            public final AbstractC6568t f21021b;

            public C6579a(Handler handler, AbstractC6568t tVar) {
                this.f21020a = handler;
                this.f21021b = tVar;
            }
        }
    }
}

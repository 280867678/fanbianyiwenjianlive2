package com.google.android.exoplayer2.drm;

import android.os.Handler;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: DefaultDrmSessionEventListener.java */
/* loaded from: classes.dex */
public interface c {
    void a();

    void a(Exception exc);

    void b();

    void c();

    /* compiled from: DefaultDrmSessionEventListener.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final CopyOnWriteArrayList<e> f4582a = new CopyOnWriteArrayList<>();

        /* compiled from: DefaultDrmSessionEventListener.java */
        /* renamed from: com.google.android.exoplayer2.drm.c$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class RunnableC0182a implements Runnable {
            final /* synthetic */ c o0;

            RunnableC0182a(c cVar) {
                this.o0 = cVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.o0.b();
            }
        }

        /* compiled from: DefaultDrmSessionEventListener.java */
        /* loaded from: classes.dex */
        class b implements Runnable {
            final /* synthetic */ c o0;
            final /* synthetic */ Exception p0;

            b(c cVar, Exception exc) {
                this.o0 = cVar;
                this.p0 = exc;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.o0.a(this.p0);
            }
        }

        /* compiled from: DefaultDrmSessionEventListener.java */
        /* renamed from: com.google.android.exoplayer2.drm.c$a$c  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class RunnableC0183c implements Runnable {
            final /* synthetic */ c o0;

            RunnableC0183c(c cVar) {
                this.o0 = cVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.o0.a();
            }
        }

        /* compiled from: DefaultDrmSessionEventListener.java */
        /* loaded from: classes.dex */
        class d implements Runnable {
            final /* synthetic */ c o0;

            d(c cVar) {
                this.o0 = cVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.o0.c();
            }
        }

        /* compiled from: DefaultDrmSessionEventListener.java */
        /* loaded from: classes.dex */
        private static final class e {

            /* renamed from: a  reason: collision with root package name */
            public final Handler f4583a;

            /* renamed from: b  reason: collision with root package name */
            public final c f4584b;

            public e(Handler handler, c cVar) {
                this.f4583a = handler;
                this.f4584b = cVar;
            }
        }

        public void a(Handler handler, c cVar) {
            com.google.android.exoplayer2.util.a.a((handler == null || cVar == null) ? false : true);
            this.f4582a.add(new e(handler, cVar));
        }

        public void b() {
            Iterator<e> it = this.f4582a.iterator();
            while (it.hasNext()) {
                e next = it.next();
                next.f4583a.post(new d(next.f4584b));
            }
        }

        public void c() {
            Iterator<e> it = this.f4582a.iterator();
            while (it.hasNext()) {
                e next = it.next();
                next.f4583a.post(new RunnableC0183c(next.f4584b));
            }
        }

        public void a(c cVar) {
            Iterator<e> it = this.f4582a.iterator();
            while (it.hasNext()) {
                e next = it.next();
                if (next.f4584b == cVar) {
                    this.f4582a.remove(next);
                }
            }
        }

        public void a() {
            Iterator<e> it = this.f4582a.iterator();
            while (it.hasNext()) {
                e next = it.next();
                next.f4583a.post(new RunnableC0182a(next.f4584b));
            }
        }

        public void a(Exception exc) {
            Iterator<e> it = this.f4582a.iterator();
            while (it.hasNext()) {
                e next = it.next();
                next.f4583a.post(new b(next.f4584b, exc));
            }
        }
    }
}

package com.google.android.exoplayer2.drm;

import android.os.Handler;
import com.google.android.exoplayer2.util.Assertions;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: com.google.android.exoplayer2.drm.c */
/* loaded from: classes.dex */
public interface DefaultDrmSessionEventListener {
    /* renamed from: a */
    void mo421a(Exception exc);

    /* renamed from: d */
    void mo406d();

    /* renamed from: e */
    void mo403e();

    /* renamed from: f */
    void mo401f();

    /* compiled from: DefaultDrmSessionEventListener.java */
    /* renamed from: com.google.android.exoplayer2.drm.c$a */
    /* loaded from: classes.dex */
    public static final class C2486a {

        /* renamed from: a */
        private final CopyOnWriteArrayList<C2491a> f15802a = new CopyOnWriteArrayList<>();

        /* renamed from: a */
        public void m25905a(Handler handler, DefaultDrmSessionEventListener cVar) {
            Assertions.m22987a((handler == null || cVar == null) ? false : true);
            this.f15802a.add(new C2491a(handler, cVar));
        }

        /* renamed from: a */
        public void m25904a(DefaultDrmSessionEventListener cVar) {
            Iterator<C2491a> it = this.f15802a.iterator();
            while (it.hasNext()) {
                C2491a next = it.next();
                if (next.f15813b == cVar) {
                    this.f15802a.remove(next);
                }
            }
        }

        /* renamed from: a */
        public void m25906a() {
            Iterator<C2491a> it = this.f15802a.iterator();
            while (it.hasNext()) {
                C2491a next = it.next();
                final DefaultDrmSessionEventListener cVar = next.f15813b;
                next.f15812a.post(new Runnable() { // from class: com.google.android.exoplayer2.drm.c.a.1
                    @Override // java.lang.Runnable
                    public void run() {
                        cVar.mo406d();
                    }
                });
            }
        }

        /* renamed from: a */
        public void m25903a(final Exception exc) {
            Iterator<C2491a> it = this.f15802a.iterator();
            while (it.hasNext()) {
                C2491a next = it.next();
                final DefaultDrmSessionEventListener cVar = next.f15813b;
                next.f15812a.post(new Runnable() { // from class: com.google.android.exoplayer2.drm.c.a.2
                    @Override // java.lang.Runnable
                    public void run() {
                        cVar.mo421a(exc);
                    }
                });
            }
        }

        /* renamed from: b */
        public void m25902b() {
            Iterator<C2491a> it = this.f15802a.iterator();
            while (it.hasNext()) {
                C2491a next = it.next();
                final DefaultDrmSessionEventListener cVar = next.f15813b;
                next.f15812a.post(new Runnable() { // from class: com.google.android.exoplayer2.drm.c.a.3
                    @Override // java.lang.Runnable
                    public void run() {
                        cVar.mo403e();
                    }
                });
            }
        }

        /* renamed from: c */
        public void m25901c() {
            Iterator<C2491a> it = this.f15802a.iterator();
            while (it.hasNext()) {
                C2491a next = it.next();
                final DefaultDrmSessionEventListener cVar = next.f15813b;
                next.f15812a.post(new Runnable() { // from class: com.google.android.exoplayer2.drm.c.a.4
                    @Override // java.lang.Runnable
                    public void run() {
                        cVar.mo401f();
                    }
                });
            }
        }

        /* compiled from: DefaultDrmSessionEventListener.java */
        /* renamed from: com.google.android.exoplayer2.drm.c$a$a */
        /* loaded from: classes.dex */
        private static final class C2491a {

            /* renamed from: a */
            public final Handler f15812a;

            /* renamed from: b */
            public final DefaultDrmSessionEventListener f15813b;

            public C2491a(Handler handler, DefaultDrmSessionEventListener cVar) {
                this.f15812a = handler;
                this.f15813b = cVar;
            }
        }
    }
}

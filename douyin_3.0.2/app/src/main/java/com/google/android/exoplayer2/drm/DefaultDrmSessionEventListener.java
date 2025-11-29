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
    public static final class C2124a {

        /* renamed from: a */
        private final CopyOnWriteArrayList<C2129a> f13776a = new CopyOnWriteArrayList<>();

        /* renamed from: a */
        public void m23320a(Handler handler, DefaultDrmSessionEventListener cVar) {
            Assertions.m20402a((handler == null || cVar == null) ? false : true);
            this.f13776a.add(new C2129a(handler, cVar));
        }

        /* renamed from: a */
        public void m23319a(DefaultDrmSessionEventListener cVar) {
            Iterator<C2129a> it = this.f13776a.iterator();
            while (it.hasNext()) {
                C2129a next = it.next();
                if (next.f13787b == cVar) {
                    this.f13776a.remove(next);
                }
            }
        }

        /* renamed from: a */
        public void m23321a() {
            Iterator<C2129a> it = this.f13776a.iterator();
            while (it.hasNext()) {
                C2129a next = it.next();
                final DefaultDrmSessionEventListener cVar = next.f13787b;
                next.f13786a.post(new Runnable() { // from class: com.google.android.exoplayer2.drm.c.a.1
                    @Override // java.lang.Runnable
                    public void run() {
                        cVar.mo406d();
                    }
                });
            }
        }

        /* renamed from: a */
        public void m23318a(final Exception exc) {
            Iterator<C2129a> it = this.f13776a.iterator();
            while (it.hasNext()) {
                C2129a next = it.next();
                final DefaultDrmSessionEventListener cVar = next.f13787b;
                next.f13786a.post(new Runnable() { // from class: com.google.android.exoplayer2.drm.c.a.2
                    @Override // java.lang.Runnable
                    public void run() {
                        cVar.mo421a(exc);
                    }
                });
            }
        }

        /* renamed from: b */
        public void m23317b() {
            Iterator<C2129a> it = this.f13776a.iterator();
            while (it.hasNext()) {
                C2129a next = it.next();
                final DefaultDrmSessionEventListener cVar = next.f13787b;
                next.f13786a.post(new Runnable() { // from class: com.google.android.exoplayer2.drm.c.a.3
                    @Override // java.lang.Runnable
                    public void run() {
                        cVar.mo403e();
                    }
                });
            }
        }

        /* renamed from: c */
        public void m23316c() {
            Iterator<C2129a> it = this.f13776a.iterator();
            while (it.hasNext()) {
                C2129a next = it.next();
                final DefaultDrmSessionEventListener cVar = next.f13787b;
                next.f13786a.post(new Runnable() { // from class: com.google.android.exoplayer2.drm.c.a.4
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
        private static final class C2129a {

            /* renamed from: a */
            public final Handler f13786a;

            /* renamed from: b */
            public final DefaultDrmSessionEventListener f13787b;

            public C2129a(Handler handler, DefaultDrmSessionEventListener cVar) {
                this.f13786a = handler;
                this.f13787b = cVar;
            }
        }
    }
}

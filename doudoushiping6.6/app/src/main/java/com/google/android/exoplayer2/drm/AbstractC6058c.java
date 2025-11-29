package com.google.android.exoplayer2.drm;

import android.os.Handler;
import com.google.android.exoplayer2.util.C6808a;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: com.google.android.exoplayer2.drm.c */
/* loaded from: classes3.dex */
public interface AbstractC6058c {
    void onDrmKeysLoaded();

    void onDrmKeysRemoved();

    void onDrmKeysRestored();

    void onDrmSessionManagerError(Exception exc);

    /* renamed from: com.google.android.exoplayer2.drm.c$a */
    /* loaded from: classes4.dex */
    public static final class C6059a {

        /* renamed from: a */
        private final CopyOnWriteArrayList<C6064a> f17920a = new CopyOnWriteArrayList<>();

        /* renamed from: a */
        public void m50683a(Handler handler, AbstractC6058c cVar) {
            C6808a.m47824a((handler == null || cVar == null) ? false : true);
            this.f17920a.add(new C6064a(handler, cVar));
        }

        /* renamed from: a */
        public void m50682a(AbstractC6058c cVar) {
            Iterator<C6064a> it2 = this.f17920a.iterator();
            while (it2.hasNext()) {
                C6064a next = it2.next();
                if (next.f17931b == cVar) {
                    this.f17920a.remove(next);
                }
            }
        }

        /* renamed from: a */
        public void m50684a() {
            Iterator<C6064a> it2 = this.f17920a.iterator();
            while (it2.hasNext()) {
                C6064a next = it2.next();
                final AbstractC6058c cVar = next.f17931b;
                next.f17930a.post(new Runnable() { // from class: com.google.android.exoplayer2.drm.c.a.1
                    @Override // java.lang.Runnable
                    public void run() {
                        cVar.onDrmKeysLoaded();
                    }
                });
            }
        }

        /* renamed from: a */
        public void m50681a(final Exception exc) {
            Iterator<C6064a> it2 = this.f17920a.iterator();
            while (it2.hasNext()) {
                C6064a next = it2.next();
                final AbstractC6058c cVar = next.f17931b;
                next.f17930a.post(new Runnable() { // from class: com.google.android.exoplayer2.drm.c.a.2
                    @Override // java.lang.Runnable
                    public void run() {
                        cVar.onDrmSessionManagerError(exc);
                    }
                });
            }
        }

        /* renamed from: b */
        public void m50680b() {
            Iterator<C6064a> it2 = this.f17920a.iterator();
            while (it2.hasNext()) {
                C6064a next = it2.next();
                final AbstractC6058c cVar = next.f17931b;
                next.f17930a.post(new Runnable() { // from class: com.google.android.exoplayer2.drm.c.a.3
                    @Override // java.lang.Runnable
                    public void run() {
                        cVar.onDrmKeysRestored();
                    }
                });
            }
        }

        /* renamed from: c */
        public void m50679c() {
            Iterator<C6064a> it2 = this.f17920a.iterator();
            while (it2.hasNext()) {
                C6064a next = it2.next();
                final AbstractC6058c cVar = next.f17931b;
                next.f17930a.post(new Runnable() { // from class: com.google.android.exoplayer2.drm.c.a.4
                    @Override // java.lang.Runnable
                    public void run() {
                        cVar.onDrmKeysRemoved();
                    }
                });
            }
        }

        /* renamed from: com.google.android.exoplayer2.drm.c$a$a */
        /* loaded from: classes4.dex */
        private static final class C6064a {

            /* renamed from: a */
            public final Handler f17930a;

            /* renamed from: b */
            public final AbstractC6058c f17931b;

            public C6064a(Handler handler, AbstractC6058c cVar) {
                this.f17930a = handler;
                this.f17931b = cVar;
            }
        }
    }
}

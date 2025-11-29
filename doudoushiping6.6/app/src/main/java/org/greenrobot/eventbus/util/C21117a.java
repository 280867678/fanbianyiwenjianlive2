package org.greenrobot.eventbus.util;

import java.lang.reflect.Constructor;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.logging.Level;
import org.greenrobot.eventbus.C21094c;

/* renamed from: org.greenrobot.eventbus.util.a */
/* loaded from: classes.dex */
public class C21117a {

    /* renamed from: a */
    private final Executor f65594a;

    /* renamed from: b */
    private final Constructor<?> f65595b;

    /* renamed from: c */
    private final C21094c f65596c;

    /* renamed from: d */
    private final Object f65597d;

    /* renamed from: org.greenrobot.eventbus.util.a$b */
    /* loaded from: classes.dex */
    public interface AbstractC21120b {
        /* renamed from: a */
        void m2807a() throws Exception;
    }

    /* renamed from: org.greenrobot.eventbus.util.a$a */
    /* loaded from: classes.dex */
    public static class C21119a {

        /* renamed from: a */
        private Executor f65600a;

        /* renamed from: b */
        private Class<?> f65601b;

        /* renamed from: c */
        private C21094c f65602c;

        private C21119a() {
        }

        /* renamed from: a */
        public C21119a m2809a(Executor executor) {
            this.f65600a = executor;
            return this;
        }

        /* renamed from: a */
        public C21119a m2811a(Class<?> cls) {
            this.f65601b = cls;
            return this;
        }

        /* renamed from: a */
        public C21119a m2808a(C21094c cVar) {
            this.f65602c = cVar;
            return this;
        }

        /* renamed from: a */
        public C21117a m2812a() {
            return m2810a((Object) null);
        }

        /* renamed from: a */
        public C21117a m2810a(Object obj) {
            if (this.f65602c == null) {
                this.f65602c = C21094c.m2907a();
            }
            if (this.f65600a == null) {
                this.f65600a = Executors.newCachedThreadPool();
            }
            if (this.f65601b == null) {
                this.f65601b = C21127f.class;
            }
            return new C21117a(this.f65600a, this.f65602c, this.f65601b, obj);
        }
    }

    /* renamed from: a */
    public static C21119a m2818a() {
        return new C21119a();
    }

    /* renamed from: b */
    public static C21117a m2815b() {
        return new C21119a().m2812a();
    }

    private C21117a(Executor executor, C21094c cVar, Class<?> cls, Object obj) {
        this.f65594a = executor;
        this.f65596c = cVar;
        this.f65597d = obj;
        try {
            this.f65595b = cls.getConstructor(Throwable.class);
        } catch (NoSuchMethodException e) {
            throw new RuntimeException("Failure event class must have a constructor with one parameter of type Throwable", e);
        }
    }

    /* renamed from: a */
    public void m2817a(final AbstractC21120b bVar) {
        this.f65594a.execute(new Runnable() { // from class: org.greenrobot.eventbus.util.a.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    bVar.m2807a();
                } catch (Exception e) {
                    try {
                        Object newInstance = C21117a.this.f65595b.newInstance(e);
                        if (newInstance instanceof AbstractC21126e) {
                            ((AbstractC21126e) newInstance).mo2788a(C21117a.this.f65597d);
                        }
                        C21117a.this.f65596c.m2886d(newInstance);
                    } catch (Exception e2) {
                        C21117a.this.f65596c.m2883f().mo2857a(Level.SEVERE, "Original exception:", e);
                        throw new RuntimeException("Could not create failure event", e2);
                    }
                }
            }
        });
    }
}

package com.asha.vrlib;

import android.view.MotionEvent;
import com.asha.vrlib.C3408l;
import com.asha.vrlib.common.C3325d;
import com.asha.vrlib.common.C3327f;
import com.asha.vrlib.p099b.C3290c;
import com.asha.vrlib.p099b.C3292e;
import com.asha.vrlib.p099b.C3293f;
import com.asha.vrlib.p099b.C3304m;
import com.asha.vrlib.p102d.p103a.C3332b;
import com.asha.vrlib.p102d.p105c.C3366h;
import com.asha.vrlib.plugins.AbstractC3430b;
import com.asha.vrlib.plugins.C3438h;
import com.asha.vrlib.plugins.C3448i;
import com.asha.vrlib.plugins.hotspot.AbstractC3440a;
import java.util.LinkedList;
import java.util.List;

/* renamed from: com.asha.vrlib.j */
/* loaded from: classes2.dex */
public class C3395j {

    /* renamed from: a */
    private static final String f10101a = "MDPickerManager";

    /* renamed from: b */
    private static final int f10102b = 1;

    /* renamed from: c */
    private static final int f10103c = 2;

    /* renamed from: d */
    private boolean f10104d;

    /* renamed from: e */
    private C3332b f10105e;

    /* renamed from: f */
    private C3366h f10106f;

    /* renamed from: g */
    private C3448i f10107g;

    /* renamed from: h */
    private C3408l.AbstractC3421i f10108h;

    /* renamed from: i */
    private C3408l.AbstractC3427o f10109i;

    /* renamed from: j */
    private C3400c f10110j;

    /* renamed from: k */
    private C3403f f10111k;

    /* renamed from: l */
    private RunnableC3402e f10112l;

    /* renamed from: m */
    private RunnableC3401d f10113m;

    /* renamed from: n */
    private C3399b f10114n;

    /* renamed from: o */
    private final Object f10115o;

    /* renamed from: p */
    private C3408l.AbstractC3422j f10116p;

    /* renamed from: q */
    private AbstractC3430b f10117q;

    private C3395j(C3398a aVar) {
        this.f10110j = new C3400c();
        this.f10111k = new C3403f();
        this.f10112l = new RunnableC3402e();
        this.f10113m = new RunnableC3401d();
        this.f10114n = new C3399b();
        this.f10115o = new Object();
        this.f10116p = new C3408l.AbstractC3422j() { // from class: com.asha.vrlib.j.1
            @Override // com.asha.vrlib.C3408l.AbstractC3422j
            /* renamed from: a */
            public void mo60478a(MotionEvent motionEvent) {
                C3395j.this.f10112l.m60628a(motionEvent.getX(), motionEvent.getY());
                C3395j.this.f10112l.run();
            }
        };
        this.f10117q = new C3438h() { // from class: com.asha.vrlib.j.2

            /* renamed from: b */
            private long f10120b;

            @Override // com.asha.vrlib.plugins.C3438h, com.asha.vrlib.plugins.AbstractC3430b
            /* renamed from: a */
            public void mo60446a(int i, int i2) {
                synchronized (C3395j.this.f10115o) {
                    C3395j.this.f10114n.m60632a(C3395j.this.f10106f.m60776f());
                }
                if (C3395j.this.m60661a()) {
                    long currentTimeMillis = System.currentTimeMillis();
                    if (currentTimeMillis - this.f10120b > 100) {
                        C3325d.m60871b().post(C3395j.this.f10113m);
                        this.f10120b = currentTimeMillis;
                    }
                }
            }
        };
        this.f10105e = aVar.f10121a;
        this.f10106f = aVar.f10122b;
        this.f10107g = aVar.f10123c;
    }

    /* renamed from: a */
    public boolean m60661a() {
        return this.f10104d;
    }

    /* renamed from: a */
    public void m60652a(boolean z) {
        this.f10104d = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m60660a(float f, float f2, C3399b bVar) {
        C3290c a;
        C3290c a2;
        int e = this.f10105e.mo60834e();
        if (e != 0 && (a = bVar.m60633a(0)) != null) {
            int c = (int) a.m61032c();
            int i = (int) (f / c);
            if (i < e && (a2 = bVar.m60633a(i)) != null) {
                m60659a(C3327f.m60867a(f - (c * i), f2, a2), 2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m60658a(C3399b bVar) {
        C3290c a = bVar.m60633a(0);
        if (a != null) {
            m60659a(C3327f.m60867a(a.m61032c() / 2.0f, a.m61031d() / 2.0f, a), 1);
        }
    }

    /* renamed from: a */
    private AbstractC3440a m60659a(C3304m mVar, int i) {
        if (mVar == null) {
            return null;
        }
        return m60650b(mVar, i);
    }

    /* renamed from: b */
    private AbstractC3440a m60650b(C3304m mVar, int i) {
        C3327f.m60861a("hitTest must in main thread");
        List<AbstractC3430b> a = this.f10107g.m60427a();
        C3293f e = C3293f.m61010e();
        AbstractC3440a aVar = null;
        for (AbstractC3430b bVar : a) {
            if (bVar instanceof AbstractC3440a) {
                AbstractC3440a aVar2 = (AbstractC3440a) bVar;
                C3293f a2 = aVar2.mo60445a(mVar);
                if (!a2.m61011b() && a2.m61013a(e)) {
                    aVar = aVar2;
                    e = a2;
                }
            }
        }
        if (i == 1) {
            this.f10110j.m60629a(aVar, mVar, e);
        } else if (i == 2 && aVar != null && !e.m61011b()) {
            aVar.mo60442b(mVar);
            this.f10111k.m60627a(aVar, mVar, e);
        }
        return aVar;
    }

    /* renamed from: b */
    public C3408l.AbstractC3422j m60651b() {
        return this.f10116p;
    }

    /* renamed from: c */
    public AbstractC3430b m60648c() {
        return this.f10117q;
    }

    /* renamed from: d */
    public static C3398a m60646d() {
        return new C3398a();
    }

    /* renamed from: a */
    public void m60654a(C3408l.AbstractC3421i iVar) {
        this.f10108h = iVar;
    }

    /* renamed from: a */
    public void m60653a(C3408l.AbstractC3427o oVar) {
        this.f10109i = oVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public void m60644e() {
        C3400c cVar = this.f10110j;
        if (cVar != null) {
            cVar.m60630a(null);
        }
    }

    /* renamed from: com.asha.vrlib.j$a */
    /* loaded from: classes2.dex */
    public static class C3398a {

        /* renamed from: a */
        private C3332b f10121a;

        /* renamed from: b */
        private C3366h f10122b;

        /* renamed from: c */
        private C3448i f10123c;

        private C3398a() {
        }

        /* renamed from: a */
        public C3395j m60640a() {
            return new C3395j(this);
        }

        /* renamed from: a */
        public C3398a m60636a(C3448i iVar) {
            this.f10123c = iVar;
            return this;
        }

        /* renamed from: a */
        public C3398a m60639a(C3332b bVar) {
            this.f10121a = bVar;
            return this;
        }

        /* renamed from: a */
        public C3398a m60638a(C3366h hVar) {
            this.f10122b = hVar;
            return this;
        }
    }

    /* renamed from: com.asha.vrlib.j$e */
    /* loaded from: classes2.dex */
    private class RunnableC3402e implements Runnable {

        /* renamed from: a */
        float f10130a;

        /* renamed from: b */
        float f10131b;

        private RunnableC3402e() {
        }

        /* renamed from: a */
        public void m60628a(float f, float f2) {
            this.f10130a = f;
            this.f10131b = f2;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (C3395j.this.f10115o) {
                C3395j.this.m60660a(this.f10130a, this.f10131b, C3395j.this.f10114n);
            }
        }
    }

    /* renamed from: com.asha.vrlib.j$d */
    /* loaded from: classes2.dex */
    private class RunnableC3401d implements Runnable {
        private RunnableC3401d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (C3395j.this.f10115o) {
                C3395j.this.m60658a(C3395j.this.f10114n);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.asha.vrlib.j$c */
    /* loaded from: classes2.dex */
    public class C3400c {

        /* renamed from: b */
        private AbstractC3440a f10127b;

        /* renamed from: c */
        private long f10128c;

        private C3400c() {
        }

        /* renamed from: a */
        void m60629a(AbstractC3440a aVar, C3304m mVar, C3293f fVar) {
            m60630a(aVar);
            C3292e e = C3292e.m61015e();
            e.m61019a(aVar);
            e.m61020a(mVar);
            e.m61023a(this.f10128c);
            e.m61021a(fVar);
            AbstractC3440a aVar2 = this.f10127b;
            if (aVar2 != null) {
                aVar2.mo60420a(e);
            }
            if (C3395j.this.f10108h != null) {
                C3395j.this.f10108h.mo60479a(e);
            }
            C3292e.m61022a(e);
        }

        /* renamed from: a */
        void m60630a(AbstractC3440a aVar) {
            AbstractC3440a aVar2 = this.f10127b;
            if (aVar2 != aVar) {
                if (aVar2 != null) {
                    aVar2.mo60421a(this.f10128c);
                }
                this.f10128c = System.currentTimeMillis();
            }
            this.f10127b = aVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.asha.vrlib.j$f */
    /* loaded from: classes2.dex */
    public class C3403f {
        private C3403f() {
        }

        /* renamed from: a */
        void m60627a(AbstractC3440a aVar, C3304m mVar, C3293f fVar) {
            if (C3395j.this.f10109i != null) {
                C3292e e = C3292e.m61015e();
                e.m61019a(aVar);
                e.m61020a(mVar);
                e.m61023a(System.currentTimeMillis());
                e.m61021a(fVar);
                C3395j.this.f10109i.mo60475a(e);
                C3292e.m61022a(e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.asha.vrlib.j$b */
    /* loaded from: classes2.dex */
    public static class C3399b {

        /* renamed from: a */
        private int f10124a;

        /* renamed from: b */
        private List<C3290c> f10125b;

        private C3399b() {
            this.f10125b = new LinkedList();
        }

        /* renamed from: a */
        public void m60632a(List<C3285b> list) {
            C3327f.m60856b("snapshot must in gl thread!");
            m60631b(list.size());
            for (int i = 0; i < list.size(); i++) {
                this.f10125b.get(i).m61034a(list.get(i));
            }
        }

        /* renamed from: b */
        private void m60631b(int i) {
            this.f10124a = i;
            while (this.f10125b.size() < i) {
                this.f10125b.add(new C3290c());
            }
        }

        /* renamed from: a */
        public C3290c m60633a(int i) {
            if (i < this.f10124a) {
                return this.f10125b.get(0);
            }
            return null;
        }
    }
}

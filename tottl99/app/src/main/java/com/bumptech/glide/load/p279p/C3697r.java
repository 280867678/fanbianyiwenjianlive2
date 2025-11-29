package com.bumptech.glide.load.p279p;

import com.bumptech.glide.C3466j;
import com.bumptech.glide.load.C3524j;
import com.bumptech.glide.load.p279p.AbstractC3689n;
import com.bumptech.glide.p296t.C3938j;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import p006b.p028g.p037k.AbstractC1060e;

/* renamed from: com.bumptech.glide.load.p.r */
/* loaded from: classes.dex */
public class C3697r {

    /* renamed from: a */
    private static final C3700c f14469a = new C3700c();

    /* renamed from: b */
    private static final AbstractC3689n<Object, Object> f14470b = new C3698a();

    /* renamed from: c */
    private final List<C3699b<?, ?>> f14471c;

    /* renamed from: d */
    private final C3700c f14472d;

    /* renamed from: e */
    private final Set<C3699b<?, ?>> f14473e;

    /* renamed from: f */
    private final AbstractC1060e<List<Throwable>> f14474f;

    /* renamed from: com.bumptech.glide.load.p.r$a */
    /* loaded from: classes.dex */
    private static class C3698a implements AbstractC3689n<Object, Object> {
        C3698a() {
        }

        @Override // com.bumptech.glide.load.p279p.AbstractC3689n
        /* renamed from: a */
        public boolean mo13255a(Object obj) {
            return false;
        }

        @Override // com.bumptech.glide.load.p279p.AbstractC3689n
        /* renamed from: b */
        public AbstractC3689n.C3690a<Object> mo13256b(Object obj, int i, int i2, C3524j c3524j) {
            return null;
        }
    }

    /* renamed from: com.bumptech.glide.load.p.r$b */
    /* loaded from: classes.dex */
    public static class C3699b<Model, Data> {

        /* renamed from: a */
        private final Class<Model> f14475a;

        /* renamed from: b */
        final Class<Data> f14476b;

        /* renamed from: c */
        final AbstractC3691o<? extends Model, ? extends Data> f14477c;

        public C3699b(Class<Model> cls, Class<Data> cls2, AbstractC3691o<? extends Model, ? extends Data> abstractC3691o) {
            this.f14475a = cls;
            this.f14476b = cls2;
            this.f14477c = abstractC3691o;
        }

        /* renamed from: a */
        public boolean mo13320a(Class<?> cls) {
            return this.f14475a.isAssignableFrom(cls);
        }

        /* renamed from: b */
        public boolean mo13321b(Class<?> cls, Class<?> cls2) {
            return mo13320a(cls) && this.f14476b.isAssignableFrom(cls2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.load.p.r$c */
    /* loaded from: classes.dex */
    public static class C3700c {
        C3700c() {
        }

        /* renamed from: a */
        public <Model, Data> C3695q<Model, Data> mo13322a(List<AbstractC3689n<Model, Data>> list, AbstractC1060e<List<Throwable>> abstractC1060e) {
            return new C3695q<>(list, abstractC1060e);
        }
    }

    public C3697r(AbstractC1060e<List<Throwable>> abstractC1060e) {
        this(abstractC1060e, f14469a);
    }

    C3697r(AbstractC1060e<List<Throwable>> abstractC1060e, C3700c c3700c) {
        this.f14471c = new ArrayList();
        this.f14473e = new HashSet();
        this.f14474f = abstractC1060e;
        this.f14472d = c3700c;
    }

    /* renamed from: a */
    private <Model, Data> void m16544a(Class<Model> cls, Class<Data> cls2, AbstractC3691o<? extends Model, ? extends Data> abstractC3691o, boolean z) {
        C3699b<?, ?> c3699b = new C3699b<>(cls, cls2, abstractC3691o);
        List<C3699b<?, ?>> list = this.f14471c;
        list.add(z ? list.size() : 0, c3699b);
    }

    /* renamed from: c */
    private <Model, Data> AbstractC3689n<Model, Data> m16545c(C3699b<?, ?> c3699b) {
        return (AbstractC3689n) C3938j.m17439d(c3699b.f14477c.mo13260b(this));
    }

    /* renamed from: f */
    private static <Model, Data> AbstractC3689n<Model, Data> m16546f() {
        return (AbstractC3689n<Model, Data>) f14470b;
    }

    /* renamed from: b */
    public synchronized <Model, Data> void mo13315b(Class<Model> cls, Class<Data> cls2, AbstractC3691o<? extends Model, ? extends Data> abstractC3691o) {
        m16544a(cls, cls2, abstractC3691o, true);
    }

    /* renamed from: d */
    public synchronized <Model, Data> AbstractC3689n<Model, Data> mo13316d(Class<Model> cls, Class<Data> cls2) {
        try {
            ArrayList arrayList = new ArrayList();
            boolean z = false;
            for (C3699b<?, ?> c3699b : this.f14471c) {
                if (this.f14473e.contains(c3699b)) {
                    z = true;
                } else if (c3699b.mo13321b(cls, cls2)) {
                    this.f14473e.add(c3699b);
                    arrayList.add(m16545c(c3699b));
                    this.f14473e.remove(c3699b);
                }
            }
            if (arrayList.size() > 1) {
                return this.f14472d.mo13322a(arrayList, this.f14474f);
            } else if (arrayList.size() == 1) {
                return (AbstractC3689n) arrayList.get(0);
            } else if (!z) {
                throw new C3466j.C3469c((Class<?>) cls, (Class<?>) cls2);
            } else {
                return m16546f();
            }
        } catch (Throwable th) {
            this.f14473e.clear();
            throw th;
        }
    }

    /* renamed from: e */
    public synchronized <Model> List<AbstractC3689n<Model, ?>> mo13317e(Class<Model> cls) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            for (C3699b<?, ?> c3699b : this.f14471c) {
                if (!this.f14473e.contains(c3699b) && c3699b.mo13320a(cls)) {
                    this.f14473e.add(c3699b);
                    arrayList.add(m16545c(c3699b));
                    this.f14473e.remove(c3699b);
                }
            }
        } catch (Throwable th) {
            this.f14473e.clear();
            throw th;
        }
        return arrayList;
    }

    /* renamed from: g */
    public synchronized List<Class<?>> mo13318g(Class<?> cls) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (C3699b<?, ?> c3699b : this.f14471c) {
            if (!arrayList.contains(c3699b.f14476b) && c3699b.mo13320a(cls)) {
                arrayList.add(c3699b.f14476b);
            }
        }
        return arrayList;
    }

    /* renamed from: h */
    public synchronized <Model, Data> void mo13319h(Class<Model> cls, Class<Data> cls2, AbstractC3691o<? extends Model, ? extends Data> abstractC3691o) {
        m16544a(cls, cls2, abstractC3691o, false);
    }
}

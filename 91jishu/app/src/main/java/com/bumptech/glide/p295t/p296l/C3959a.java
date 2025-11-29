package com.bumptech.glide.p295t.p296l;

import android.util.Log;
import java.util.ArrayList;
import java.util.List;
import p006b.p028g.p037k.AbstractC1078e;
import p006b.p028g.p037k.C1080g;

/* renamed from: com.bumptech.glide.t.l.a */
/* loaded from: classes.dex */
public final class C3959a {

    /* renamed from: a */
    private static final AbstractC3966g<Object> f14979a = new C3960a();

    /* renamed from: com.bumptech.glide.t.l.a$a */
    /* loaded from: classes.dex */
    class C3960a implements AbstractC3966g<Object> {
        C3960a() {
        }

        @Override // com.bumptech.glide.p295t.p296l.C3959a.AbstractC3966g
        /* renamed from: a */
        public void mo12925a(Object obj) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.t.l.a$b */
    /* loaded from: classes.dex */
    public class C3961b implements AbstractC3963d<List<T>> {
        C3961b() {
        }

        @Override // com.bumptech.glide.p295t.p296l.C3959a.AbstractC3963d
        /* renamed from: a */
        public List<T> create() {
            return new ArrayList();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.t.l.a$c */
    /* loaded from: classes.dex */
    public class C3962c implements AbstractC3966g<List<T>> {
        C3962c() {
        }

        @Override // com.bumptech.glide.p295t.p296l.C3959a.AbstractC3966g
        /* renamed from: b */
        public void mo12925a(List<T> list) {
            list.clear();
        }
    }

    /* renamed from: com.bumptech.glide.t.l.a$d */
    /* loaded from: classes.dex */
    public interface AbstractC3963d<T> {
        T create();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.t.l.a$e */
    /* loaded from: classes.dex */
    public static final class C3964e<T> implements AbstractC1078e<T> {

        /* renamed from: a */
        private final AbstractC3963d<T> f14980a;

        /* renamed from: b */
        private final AbstractC3966g<T> f14981b;

        /* renamed from: c */
        private final AbstractC1078e<T> f14982c;

        C3964e(AbstractC1078e<T> abstractC1078e, AbstractC3963d<T> abstractC3963d, AbstractC3966g<T> abstractC3966g) {
            this.f14982c = abstractC1078e;
            this.f14980a = abstractC3963d;
            this.f14981b = abstractC3966g;
        }

        @Override // p006b.p028g.p037k.AbstractC1078e
        /* renamed from: a */
        public boolean mo12928a(T t) {
            if (t instanceof AbstractC3965f) {
                ((AbstractC3965f) t).mo12926b().mo12919b(true);
            }
            this.f14981b.mo12925a(t);
            return this.f14982c.mo12928a(t);
        }

        @Override // p006b.p028g.p037k.AbstractC1078e
        /* renamed from: b */
        public T mo12927b() {
            T mo12927b = this.f14982c.mo12927b();
            if (mo12927b == null) {
                mo12927b = this.f14980a.create();
                if (Log.isLoggable("FactoryPools", 2)) {
                    Log.v("FactoryPools", "Created new " + mo12927b.getClass());
                }
            }
            if (mo12927b instanceof AbstractC3965f) {
                ((AbstractC3965f) mo12927b).mo12926b().mo12919b(false);
            }
            return mo12927b;
        }
    }

    /* renamed from: com.bumptech.glide.t.l.a$f */
    /* loaded from: classes.dex */
    public interface AbstractC3965f {
        /* renamed from: b */
        AbstractC3968c mo12926b();
    }

    /* renamed from: com.bumptech.glide.t.l.a$g */
    /* loaded from: classes.dex */
    public interface AbstractC3966g<T> {
        /* renamed from: a */
        void mo12925a(T t);
    }

    /* renamed from: a */
    private static <T extends AbstractC3965f> AbstractC1078e<T> m12936a(AbstractC1078e<T> abstractC1078e, AbstractC3963d<T> abstractC3963d) {
        return m12935b(abstractC1078e, abstractC3963d, m12934c());
    }

    /* renamed from: b */
    private static <T> AbstractC1078e<T> m12935b(AbstractC1078e<T> abstractC1078e, AbstractC3963d<T> abstractC3963d, AbstractC3966g<T> abstractC3966g) {
        return new C3964e(abstractC1078e, abstractC3963d, abstractC3966g);
    }

    /* renamed from: c */
    private static <T> AbstractC3966g<T> m12934c() {
        return (AbstractC3966g<T>) f14979a;
    }

    /* renamed from: d */
    public static <T extends AbstractC3965f> AbstractC1078e<T> m12933d(int i, AbstractC3963d<T> abstractC3963d) {
        return m12936a(new C1080g(i), abstractC3963d);
    }

    /* renamed from: e */
    public static <T> AbstractC1078e<List<T>> m12932e() {
        return m12931f(20);
    }

    /* renamed from: f */
    public static <T> AbstractC1078e<List<T>> m12931f(int i) {
        return m12935b(new C1080g(i), new C3961b(), new C3962c());
    }
}

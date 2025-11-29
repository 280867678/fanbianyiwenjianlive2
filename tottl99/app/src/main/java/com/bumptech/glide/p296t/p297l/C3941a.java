package com.bumptech.glide.p296t.p297l;

import android.util.Log;
import java.util.ArrayList;
import java.util.List;
import p006b.p028g.p037k.AbstractC1060e;
import p006b.p028g.p037k.C1062g;

/* renamed from: com.bumptech.glide.t.l.a */
/* loaded from: classes.dex */
public final class C3941a {

    /* renamed from: a */
    private static final AbstractC3948g<Object> f14973a = new C3942a();

    /* renamed from: com.bumptech.glide.t.l.a$a */
    /* loaded from: classes.dex */
    class C3942a implements AbstractC3948g<Object> {
        C3942a() {
        }

        @Override // com.bumptech.glide.p296t.p297l.C3941a.AbstractC3948g
        /* renamed from: a */
        public void mo13742a(Object obj) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.t.l.a$b */
    /* loaded from: classes.dex */
    public class C3943b implements AbstractC3945d<List<T>> {
        C3943b() {
        }

        @Override // com.bumptech.glide.p296t.p297l.C3941a.AbstractC3945d
        /* renamed from: a */
        public List<T> create() {
            return new ArrayList();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.t.l.a$c */
    /* loaded from: classes.dex */
    public class C3944c implements AbstractC3948g<List<T>> {
        C3944c() {
        }

        @Override // com.bumptech.glide.p296t.p297l.C3941a.AbstractC3948g
        /* renamed from: b */
        public void mo13742a(List<T> list) {
            list.clear();
        }
    }

    /* renamed from: com.bumptech.glide.t.l.a$d */
    /* loaded from: classes.dex */
    public interface AbstractC3945d<T> {
        T create();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.t.l.a$e */
    /* loaded from: classes.dex */
    public static final class C3946e<T> implements AbstractC1060e<T> {

        /* renamed from: a */
        private final AbstractC3945d<T> f14974a;

        /* renamed from: b */
        private final AbstractC3948g<T> f14975b;

        /* renamed from: c */
        private final AbstractC1060e<T> f14976c;

        C3946e(AbstractC1060e<T> abstractC1060e, AbstractC3945d<T> abstractC3945d, AbstractC3948g<T> abstractC3948g) {
            this.f14976c = abstractC1060e;
            this.f14974a = abstractC3945d;
            this.f14975b = abstractC3948g;
        }

        @Override // p006b.p028g.p037k.AbstractC1060e
        /* renamed from: a */
        public boolean mo5914a(T t) {
            if (t instanceof AbstractC3947f) {
                ((AbstractC3947f) t).mo13105b().mo13745b(true);
            }
            this.f14975b.mo13742a(t);
            return this.f14976c.mo5914a(t);
        }

        @Override // p006b.p028g.p037k.AbstractC1060e
        /* renamed from: b */
        public T mo5915b() {
            T mo5915b = this.f14976c.mo5915b();
            if (mo5915b == null) {
                mo5915b = this.f14974a.create();
                if (Log.isLoggable("FactoryPools", 2)) {
                    Log.v("FactoryPools", "Created new " + mo5915b.getClass());
                }
            }
            if (mo5915b instanceof AbstractC3947f) {
                ((AbstractC3947f) mo5915b).mo13105b().mo13745b(false);
            }
            return mo5915b;
        }
    }

    /* renamed from: com.bumptech.glide.t.l.a$f */
    /* loaded from: classes.dex */
    public interface AbstractC3947f {
        /* renamed from: b */
        AbstractC3950c mo13105b();
    }

    /* renamed from: com.bumptech.glide.t.l.a$g */
    /* loaded from: classes.dex */
    public interface AbstractC3948g<T> {
        /* renamed from: a */
        void mo13742a(T t);
    }

    /* renamed from: a */
    private static <T extends AbstractC3947f> AbstractC1060e<T> m17464a(AbstractC1060e<T> abstractC1060e, AbstractC3945d<T> abstractC3945d) {
        return m17465b(abstractC1060e, abstractC3945d, m17466c());
    }

    /* renamed from: b */
    private static <T> AbstractC1060e<T> m17465b(AbstractC1060e<T> abstractC1060e, AbstractC3945d<T> abstractC3945d, AbstractC3948g<T> abstractC3948g) {
        return new C3946e(abstractC1060e, abstractC3945d, abstractC3948g);
    }

    /* renamed from: c */
    private static <T> AbstractC3948g<T> m17466c() {
        return (AbstractC3948g<T>) f14973a;
    }

    /* renamed from: d */
    public static <T extends AbstractC3947f> AbstractC1060e<T> m17467d(int i, AbstractC3945d<T> abstractC3945d) {
        return m17464a(new C1062g(i), abstractC3945d);
    }

    /* renamed from: e */
    public static <T> AbstractC1060e<List<T>> m17468e() {
        return m17469f(20);
    }

    /* renamed from: f */
    public static <T> AbstractC1060e<List<T>> m17469f(int i) {
        return m17465b(new C1062g(i), new C3943b(), new C3944c());
    }
}

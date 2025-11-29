package com.bumptech.glide.p300t.p301l;

import android.util.Log;
import java.util.ArrayList;
import java.util.List;
import p006b.p028g.p037k.AbstractC1086e;
import p006b.p028g.p037k.C1088g;

/* renamed from: com.bumptech.glide.t.l.a */
/* loaded from: classes.dex */
public final class C4032a {

    /* renamed from: a */
    private static final AbstractC4039g<Object> f15152a = new C4033a();

    /* renamed from: com.bumptech.glide.t.l.a$a */
    /* loaded from: classes.dex */
    class C4033a implements AbstractC4039g<Object> {
        C4033a() {
        }

        @Override // com.bumptech.glide.p300t.p301l.C4032a.AbstractC4039g
        /* renamed from: a */
        public void mo13836a(Object obj) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.t.l.a$b */
    /* loaded from: classes.dex */
    public class C4034b implements AbstractC4036d<List<T>> {
        C4034b() {
        }

        @Override // com.bumptech.glide.p300t.p301l.C4032a.AbstractC4036d
        /* renamed from: a */
        public List<T> create() {
            return new ArrayList();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.t.l.a$c */
    /* loaded from: classes.dex */
    public class C4035c implements AbstractC4039g<List<T>> {
        C4035c() {
        }

        @Override // com.bumptech.glide.p300t.p301l.C4032a.AbstractC4039g
        /* renamed from: b */
        public void mo13836a(List<T> list) {
            list.clear();
        }
    }

    /* renamed from: com.bumptech.glide.t.l.a$d */
    /* loaded from: classes.dex */
    public interface AbstractC4036d<T> {
        T create();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.t.l.a$e */
    /* loaded from: classes.dex */
    public static final class C4037e<T> implements AbstractC1086e<T> {

        /* renamed from: a */
        private final AbstractC4036d<T> f15153a;

        /* renamed from: b */
        private final AbstractC4039g<T> f15154b;

        /* renamed from: c */
        private final AbstractC1086e<T> f15155c;

        C4037e(AbstractC1086e<T> abstractC1086e, AbstractC4036d<T> abstractC4036d, AbstractC4039g<T> abstractC4039g) {
            this.f15155c = abstractC1086e;
            this.f15153a = abstractC4036d;
            this.f15154b = abstractC4039g;
        }

        @Override // p006b.p028g.p037k.AbstractC1086e
        /* renamed from: a */
        public boolean mo13839a(T t) {
            if (t instanceof AbstractC4038f) {
                ((AbstractC4038f) t).mo13837b().mo13830b(true);
            }
            this.f15154b.mo13836a(t);
            return this.f15155c.mo13839a(t);
        }

        @Override // p006b.p028g.p037k.AbstractC1086e
        /* renamed from: b */
        public T mo13838b() {
            T mo13838b = this.f15155c.mo13838b();
            if (mo13838b == null) {
                mo13838b = this.f15153a.create();
                if (Log.isLoggable("FactoryPools", 2)) {
                    Log.v("FactoryPools", "Created new " + mo13838b.getClass());
                }
            }
            if (mo13838b instanceof AbstractC4038f) {
                ((AbstractC4038f) mo13838b).mo13837b().mo13830b(false);
            }
            return mo13838b;
        }
    }

    /* renamed from: com.bumptech.glide.t.l.a$f */
    /* loaded from: classes.dex */
    public interface AbstractC4038f {
        /* renamed from: b */
        AbstractC4041c mo13837b();
    }

    /* renamed from: com.bumptech.glide.t.l.a$g */
    /* loaded from: classes.dex */
    public interface AbstractC4039g<T> {
        /* renamed from: a */
        void mo13836a(T t);
    }

    /* renamed from: a */
    private static <T extends AbstractC4038f> AbstractC1086e<T> m13847a(AbstractC1086e<T> abstractC1086e, AbstractC4036d<T> abstractC4036d) {
        return m13846b(abstractC1086e, abstractC4036d, m13845c());
    }

    /* renamed from: b */
    private static <T> AbstractC1086e<T> m13846b(AbstractC1086e<T> abstractC1086e, AbstractC4036d<T> abstractC4036d, AbstractC4039g<T> abstractC4039g) {
        return new C4037e(abstractC1086e, abstractC4036d, abstractC4039g);
    }

    /* renamed from: c */
    private static <T> AbstractC4039g<T> m13845c() {
        return (AbstractC4039g<T>) f15152a;
    }

    /* renamed from: d */
    public static <T extends AbstractC4038f> AbstractC1086e<T> m13844d(int i, AbstractC4036d<T> abstractC4036d) {
        return m13847a(new C1088g(i), abstractC4036d);
    }

    /* renamed from: e */
    public static <T> AbstractC1086e<List<T>> m13843e() {
        return m13842f(20);
    }

    /* renamed from: f */
    public static <T> AbstractC1086e<List<T>> m13842f(int i) {
        return m13846b(new C1088g(i), new C4034b(), new C4035c());
    }
}

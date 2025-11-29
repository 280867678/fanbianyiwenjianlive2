package com.google.firebase.components;

import com.alipay.sdk.util.C1705g;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.C3156aa;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* compiled from: com.google.firebase:firebase-common@@19.0.0 */
@KeepForSdk
/* renamed from: com.google.firebase.components.b */
/* loaded from: classes2.dex */
public final class C4405b<T> {

    /* renamed from: a */
    private final Set<Class<? super T>> f25027a;

    /* renamed from: b */
    private final Set<C4426o> f25028b;

    /* renamed from: c */
    private final int f25029c;

    /* renamed from: d */
    private final int f25030d;

    /* renamed from: e */
    private final AbstractC4416h<T> f25031e;

    /* renamed from: f */
    private final Set<Class<?>> f25032f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static /* synthetic */ Object m16773a(Object obj, AbstractC4411f fVar) {
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static /* synthetic */ Object m16768b(Object obj, AbstractC4411f fVar) {
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static /* synthetic */ Object m16766c(Object obj, AbstractC4411f fVar) {
        return obj;
    }

    private C4405b(Set<Class<? super T>> set, Set<C4426o> set2, int i, int i2, AbstractC4416h<T> hVar, Set<Class<?>> set3) {
        this.f25027a = Collections.unmodifiableSet(set);
        this.f25028b = Collections.unmodifiableSet(set2);
        this.f25029c = i;
        this.f25030d = i2;
        this.f25031e = hVar;
        this.f25032f = Collections.unmodifiableSet(set3);
    }

    /* renamed from: a */
    public Set<Class<? super T>> m16777a() {
        return this.f25027a;
    }

    /* renamed from: b */
    public Set<C4426o> m16770b() {
        return this.f25028b;
    }

    /* renamed from: c */
    public AbstractC4416h<T> m16767c() {
        return this.f25031e;
    }

    /* renamed from: d */
    public Set<Class<?>> m16765d() {
        return this.f25032f;
    }

    /* renamed from: e */
    public boolean m16764e() {
        return this.f25029c == 0;
    }

    /* renamed from: f */
    public boolean m16763f() {
        return this.f25029c == 1;
    }

    /* renamed from: g */
    public boolean m16762g() {
        return this.f25029c == 2;
    }

    /* renamed from: h */
    public boolean m16761h() {
        return this.f25030d == 0;
    }

    public String toString() {
        return "Component<" + Arrays.toString(this.f25027a.toArray()) + ">{" + this.f25029c + ", type=" + this.f25030d + ", deps=" + Arrays.toString(this.f25028b.toArray()) + C1705g.f11538d;
    }

    @KeepForSdk
    /* renamed from: a */
    public static <T> C4407a<T> m16776a(Class<T> cls) {
        return new C4407a<>(cls, new Class[0]);
    }

    @SafeVarargs
    @KeepForSdk
    /* renamed from: a */
    public static <T> C4407a<T> m16774a(Class<T> cls, Class<? super T>... clsArr) {
        return new C4407a<>(cls, clsArr);
    }

    @KeepForSdk
    @Deprecated
    /* renamed from: a */
    public static <T> C4405b<T> m16775a(Class<T> cls, T t) {
        return m16776a(cls).m16757a(C4408c.m16750a(t)).m16752c();
    }

    @SafeVarargs
    @KeepForSdk
    /* renamed from: a */
    public static <T> C4405b<T> m16771a(T t, Class<T> cls, Class<? super T>... clsArr) {
        return m16774a((Class) cls, (Class[]) clsArr).m16757a(C4409d.m16749a(t)).m16752c();
    }

    @KeepForSdk
    /* renamed from: b */
    public static <T> C4407a<T> m16769b(Class<T> cls) {
        return m16776a(cls).m16751d();
    }

    @KeepForSdk
    /* renamed from: a */
    public static <T> C4405b<T> m16772a(T t, Class<T> cls) {
        return m16769b(cls).m16757a(C4410e.m16748a(t)).m16752c();
    }

    /* compiled from: com.google.firebase:firebase-common@@19.0.0 */
    @KeepForSdk
    /* renamed from: com.google.firebase.components.b$a */
    /* loaded from: classes2.dex */
    public static class C4407a<T> {

        /* renamed from: a */
        private final Set<Class<? super T>> f25033a;

        /* renamed from: b */
        private final Set<C4426o> f25034b;

        /* renamed from: c */
        private int f25035c;

        /* renamed from: d */
        private int f25036d;

        /* renamed from: e */
        private AbstractC4416h<T> f25037e;

        /* renamed from: f */
        private Set<Class<?>> f25038f;

        @SafeVarargs
        private C4407a(Class<T> cls, Class<? super T>... clsArr) {
            this.f25033a = new HashSet();
            this.f25034b = new HashSet();
            this.f25035c = 0;
            this.f25036d = 0;
            this.f25038f = new HashSet();
            C3156aa.m21634a(cls, "Null interface");
            this.f25033a.add(cls);
            for (Class<? super T> cls2 : clsArr) {
                C3156aa.m21634a(cls2, "Null interface");
            }
            Collections.addAll(this.f25033a, clsArr);
        }

        @KeepForSdk
        /* renamed from: a */
        public C4407a<T> m16756a(C4426o oVar) {
            C3156aa.m21634a(oVar, "Null dependency");
            m16753b(oVar.m16721a());
            this.f25034b.add(oVar);
            return this;
        }

        @KeepForSdk
        /* renamed from: a */
        public C4407a<T> m16760a() {
            return m16759a(1);
        }

        @KeepForSdk
        /* renamed from: b */
        public C4407a<T> m16754b() {
            return m16759a(2);
        }

        @KeepForSdk
        /* renamed from: a */
        public C4407a<T> m16755a(Class<?> cls) {
            this.f25038f.add(cls);
            return this;
        }

        /* renamed from: a */
        private C4407a<T> m16759a(int i) {
            C3156aa.m21630a(this.f25035c == 0, "Instantiation type has already been set.");
            this.f25035c = i;
            return this;
        }

        /* renamed from: b */
        private void m16753b(Class<?> cls) {
            C3156aa.m21626b(!this.f25033a.contains(cls), "Components are not allowed to depend on interfaces they themselves provide.");
        }

        @KeepForSdk
        /* renamed from: a */
        public C4407a<T> m16757a(AbstractC4416h<T> hVar) {
            this.f25037e = (AbstractC4416h) C3156aa.m21634a(hVar, "Null factory");
            return this;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: d */
        public C4407a<T> m16751d() {
            this.f25036d = 1;
            return this;
        }

        @KeepForSdk
        /* renamed from: c */
        public C4405b<T> m16752c() {
            C3156aa.m21630a(this.f25037e != null, "Missing required property: factory.");
            return new C4405b<>(new HashSet(this.f25033a), new HashSet(this.f25034b), this.f25035c, this.f25036d, this.f25037e, this.f25038f);
        }
    }
}

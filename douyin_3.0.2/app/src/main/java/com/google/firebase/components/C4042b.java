package com.google.firebase.components;

import com.alipay.sdk.util.C1493g;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.C2793aa;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* compiled from: com.google.firebase:firebase-common@@19.0.0 */
@KeepForSdk
/* renamed from: com.google.firebase.components.b */
/* loaded from: classes.dex */
public final class C4042b<T> {

    /* renamed from: a */
    private final Set<Class<? super T>> f23001a;

    /* renamed from: b */
    private final Set<C4063o> f23002b;

    /* renamed from: c */
    private final int f23003c;

    /* renamed from: d */
    private final int f23004d;

    /* renamed from: e */
    private final AbstractC4053h<T> f23005e;

    /* renamed from: f */
    private final Set<Class<?>> f23006f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static /* synthetic */ Object m14188a(Object obj, AbstractC4048f fVar) {
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static /* synthetic */ Object m14183b(Object obj, AbstractC4048f fVar) {
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static /* synthetic */ Object m14181c(Object obj, AbstractC4048f fVar) {
        return obj;
    }

    private C4042b(Set<Class<? super T>> set, Set<C4063o> set2, int i, int i2, AbstractC4053h<T> hVar, Set<Class<?>> set3) {
        this.f23001a = Collections.unmodifiableSet(set);
        this.f23002b = Collections.unmodifiableSet(set2);
        this.f23003c = i;
        this.f23004d = i2;
        this.f23005e = hVar;
        this.f23006f = Collections.unmodifiableSet(set3);
    }

    /* renamed from: a */
    public Set<Class<? super T>> m14192a() {
        return this.f23001a;
    }

    /* renamed from: b */
    public Set<C4063o> m14185b() {
        return this.f23002b;
    }

    /* renamed from: c */
    public AbstractC4053h<T> m14182c() {
        return this.f23005e;
    }

    /* renamed from: d */
    public Set<Class<?>> m14180d() {
        return this.f23006f;
    }

    /* renamed from: e */
    public boolean m14179e() {
        return this.f23003c == 0;
    }

    /* renamed from: f */
    public boolean m14178f() {
        return this.f23003c == 1;
    }

    /* renamed from: g */
    public boolean m14177g() {
        return this.f23003c == 2;
    }

    /* renamed from: h */
    public boolean m14176h() {
        return this.f23004d == 0;
    }

    public String toString() {
        return "Component<" + Arrays.toString(this.f23001a.toArray()) + ">{" + this.f23003c + ", type=" + this.f23004d + ", deps=" + Arrays.toString(this.f23002b.toArray()) + C1493g.f10008d;
    }

    @KeepForSdk
    /* renamed from: a */
    public static <T> C4044a<T> m14191a(Class<T> cls) {
        return new C4044a<>(cls, new Class[0]);
    }

    @SafeVarargs
    @KeepForSdk
    /* renamed from: a */
    public static <T> C4044a<T> m14189a(Class<T> cls, Class<? super T>... clsArr) {
        return new C4044a<>(cls, clsArr);
    }

    @KeepForSdk
    @Deprecated
    /* renamed from: a */
    public static <T> C4042b<T> m14190a(Class<T> cls, T t) {
        return m14191a(cls).m14172a(C4045c.m14165a(t)).m14167c();
    }

    @SafeVarargs
    @KeepForSdk
    /* renamed from: a */
    public static <T> C4042b<T> m14186a(T t, Class<T> cls, Class<? super T>... clsArr) {
        return m14189a((Class) cls, (Class[]) clsArr).m14172a(C4046d.m14164a(t)).m14167c();
    }

    @KeepForSdk
    /* renamed from: b */
    public static <T> C4044a<T> m14184b(Class<T> cls) {
        return m14191a(cls).m14166d();
    }

    @KeepForSdk
    /* renamed from: a */
    public static <T> C4042b<T> m14187a(T t, Class<T> cls) {
        return m14184b(cls).m14172a(C4047e.m14163a(t)).m14167c();
    }

    /* compiled from: com.google.firebase:firebase-common@@19.0.0 */
    @KeepForSdk
    /* renamed from: com.google.firebase.components.b$a */
    /* loaded from: classes.dex */
    public static class C4044a<T> {

        /* renamed from: a */
        private final Set<Class<? super T>> f23007a;

        /* renamed from: b */
        private final Set<C4063o> f23008b;

        /* renamed from: c */
        private int f23009c;

        /* renamed from: d */
        private int f23010d;

        /* renamed from: e */
        private AbstractC4053h<T> f23011e;

        /* renamed from: f */
        private Set<Class<?>> f23012f;

        @SafeVarargs
        private C4044a(Class<T> cls, Class<? super T>... clsArr) {
            this.f23007a = new HashSet();
            this.f23008b = new HashSet();
            this.f23009c = 0;
            this.f23010d = 0;
            this.f23012f = new HashSet();
            C2793aa.m19049a(cls, "Null interface");
            this.f23007a.add(cls);
            for (Class<? super T> cls2 : clsArr) {
                C2793aa.m19049a(cls2, "Null interface");
            }
            Collections.addAll(this.f23007a, clsArr);
        }

        @KeepForSdk
        /* renamed from: a */
        public C4044a<T> m14171a(C4063o oVar) {
            C2793aa.m19049a(oVar, "Null dependency");
            m14168b(oVar.m14136a());
            this.f23008b.add(oVar);
            return this;
        }

        @KeepForSdk
        /* renamed from: a */
        public C4044a<T> m14175a() {
            return m14174a(1);
        }

        @KeepForSdk
        /* renamed from: b */
        public C4044a<T> m14169b() {
            return m14174a(2);
        }

        @KeepForSdk
        /* renamed from: a */
        public C4044a<T> m14170a(Class<?> cls) {
            this.f23012f.add(cls);
            return this;
        }

        /* renamed from: a */
        private C4044a<T> m14174a(int i) {
            C2793aa.m19045a(this.f23009c == 0, "Instantiation type has already been set.");
            this.f23009c = i;
            return this;
        }

        /* renamed from: b */
        private void m14168b(Class<?> cls) {
            C2793aa.m19041b(!this.f23007a.contains(cls), "Components are not allowed to depend on interfaces they themselves provide.");
        }

        @KeepForSdk
        /* renamed from: a */
        public C4044a<T> m14172a(AbstractC4053h<T> hVar) {
            this.f23011e = (AbstractC4053h) C2793aa.m19049a(hVar, "Null factory");
            return this;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: d */
        public C4044a<T> m14166d() {
            this.f23010d = 1;
            return this;
        }

        @KeepForSdk
        /* renamed from: c */
        public C4042b<T> m14167c() {
            C2793aa.m19045a(this.f23011e != null, "Missing required property: factory.");
            return new C4042b<>(new HashSet(this.f23007a), new HashSet(this.f23008b), this.f23009c, this.f23010d, this.f23011e, this.f23012f);
        }
    }
}

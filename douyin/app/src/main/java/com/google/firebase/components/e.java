package com.google.firebase.components;

import com.alipay.sdk.util.g;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.a0;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* compiled from: com.google.firebase:firebase-common@@19.0.0 */
@KeepForSdk
/* loaded from: classes.dex */
public final class e<T> {

    /* renamed from: a  reason: collision with root package name */
    private final Set<Class<? super T>> f7027a;

    /* renamed from: b  reason: collision with root package name */
    private final Set<o> f7028b;

    /* renamed from: c  reason: collision with root package name */
    private final int f7029c;

    /* renamed from: d  reason: collision with root package name */
    private final int f7030d;
    private final h<T> e;
    private final Set<Class<?>> f;

    /* compiled from: com.google.firebase:firebase-common@@19.0.0 */
    @KeepForSdk
    /* loaded from: classes.dex */
    public static class b<T> {

        /* renamed from: a  reason: collision with root package name */
        private final Set<Class<? super T>> f7031a;

        /* renamed from: b  reason: collision with root package name */
        private final Set<o> f7032b;

        /* renamed from: c  reason: collision with root package name */
        private int f7033c;

        /* renamed from: d  reason: collision with root package name */
        private int f7034d;
        private h<T> e;
        private Set<Class<?>> f;

        private void b(Class<?> cls) {
            a0.a(!this.f7031a.contains(cls), "Components are not allowed to depend on interfaces they themselves provide.");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public b<T> d() {
            this.f7034d = 1;
            return this;
        }

        @KeepForSdk
        public b<T> c() {
            return a(2);
        }

        @SafeVarargs
        private b(Class<T> cls, Class<? super T>... clsArr) {
            this.f7031a = new HashSet();
            this.f7032b = new HashSet();
            this.f7033c = 0;
            this.f7034d = 0;
            this.f = new HashSet();
            a0.a(cls, "Null interface");
            this.f7031a.add(cls);
            for (Class<? super T> cls2 : clsArr) {
                a0.a(cls2, "Null interface");
            }
            Collections.addAll(this.f7031a, clsArr);
        }

        @KeepForSdk
        public b<T> a(o oVar) {
            a0.a(oVar, "Null dependency");
            b(oVar.a());
            this.f7032b.add(oVar);
            return this;
        }

        @KeepForSdk
        public e<T> b() {
            a0.b(this.e != null, "Missing required property: factory.");
            return new e<>(new HashSet(this.f7031a), new HashSet(this.f7032b), this.f7033c, this.f7034d, this.e, this.f);
        }

        @KeepForSdk
        public b<T> a() {
            return a(1);
        }

        @KeepForSdk
        public b<T> a(Class<?> cls) {
            this.f.add(cls);
            return this;
        }

        private b<T> a(int i) {
            a0.b(this.f7033c == 0, "Instantiation type has already been set.");
            this.f7033c = i;
            return this;
        }

        @KeepForSdk
        public b<T> a(h<T> hVar) {
            this.e = (h) a0.a(hVar, "Null factory");
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ Object a(Object obj, f fVar) {
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ Object b(Object obj, f fVar) {
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ Object c(Object obj, f fVar) {
        return obj;
    }

    public Set<o> a() {
        return this.f7028b;
    }

    public h<T> b() {
        return this.e;
    }

    public Set<Class<? super T>> c() {
        return this.f7027a;
    }

    public Set<Class<?>> d() {
        return this.f;
    }

    public boolean e() {
        return this.f7029c == 1;
    }

    public boolean f() {
        return this.f7029c == 2;
    }

    public boolean g() {
        return this.f7029c == 0;
    }

    public boolean h() {
        return this.f7030d == 0;
    }

    public String toString() {
        return "Component<" + Arrays.toString(this.f7027a.toArray()) + ">{" + this.f7029c + ", type=" + this.f7030d + ", deps=" + Arrays.toString(this.f7028b.toArray()) + g.f3195d;
    }

    private e(Set<Class<? super T>> set, Set<o> set2, int i, int i2, h<T> hVar, Set<Class<?>> set3) {
        this.f7027a = Collections.unmodifiableSet(set);
        this.f7028b = Collections.unmodifiableSet(set2);
        this.f7029c = i;
        this.f7030d = i2;
        this.e = hVar;
        this.f = Collections.unmodifiableSet(set3);
    }

    @KeepForSdk
    public static <T> b<T> a(Class<T> cls) {
        return new b<>(cls, new Class[0]);
    }

    @KeepForSdk
    public static <T> b<T> b(Class<T> cls) {
        return a(cls).d();
    }

    @SafeVarargs
    @KeepForSdk
    public static <T> b<T> a(Class<T> cls, Class<? super T>... clsArr) {
        return new b<>(cls, clsArr);
    }

    @KeepForSdk
    @Deprecated
    public static <T> e<T> a(Class<T> cls, T t) {
        return a(cls).a(com.google.firebase.components.b.a(t)).b();
    }

    @SafeVarargs
    @KeepForSdk
    public static <T> e<T> a(T t, Class<T> cls, Class<? super T>... clsArr) {
        return a((Class) cls, (Class[]) clsArr).a(c.a(t)).b();
    }

    @KeepForSdk
    public static <T> e<T> a(T t, Class<T> cls) {
        return b(cls).a(d.a(t)).b();
    }
}

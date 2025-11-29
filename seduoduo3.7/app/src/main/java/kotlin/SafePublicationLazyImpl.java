package kotlin;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.functions.Functions;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LazyJVM.kt */
/* loaded from: classes.dex */
public final class SafePublicationLazyImpl<T> implements Lazy<T>, Serializable {

    /* renamed from: c */
    public volatile Functions<? extends T> f40194c;

    /* renamed from: d */
    public volatile Object f40195d;

    /* renamed from: e */
    public final Object f40196e;
    @NotNull

    /* renamed from: b */
    public static final Companion f40193b = new Companion(null);

    /* renamed from: a */
    public static final AtomicReferenceFieldUpdater<SafePublicationLazyImpl<?>, Object> f40192a = AtomicReferenceFieldUpdater.newUpdater(SafePublicationLazyImpl.class, Object.class, "d");

    /* compiled from: LazyJVM.kt */
    /* loaded from: classes.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public SafePublicationLazyImpl(@NotNull Functions<? extends T> initializer) {
        Intrinsics.m3923c(initializer, "initializer");
        this.f40194c = initializer;
        UNINITIALIZED_VALUE uninitialized_value = UNINITIALIZED_VALUE.f40218a;
        this.f40195d = uninitialized_value;
        this.f40196e = uninitialized_value;
    }

    /* renamed from: b */
    public boolean m4410b() {
        return this.f40195d != UNINITIALIZED_VALUE.f40218a;
    }

    @Override // kotlin.Lazy
    public T getValue() {
        T t = (T) this.f40195d;
        if (t != UNINITIALIZED_VALUE.f40218a) {
            return t;
        }
        Functions<? extends T> function0 = this.f40194c;
        if (function0 != null) {
            T c = function0.mo3658c();
            if (f40192a.compareAndSet(this, UNINITIALIZED_VALUE.f40218a, c)) {
                this.f40194c = null;
                return c;
            }
        }
        return (T) this.f40195d;
    }

    @NotNull
    public String toString() {
        return m4410b() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}

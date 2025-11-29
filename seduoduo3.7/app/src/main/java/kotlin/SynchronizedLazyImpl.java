package kotlin;

import java.io.Serializable;
import kotlin.jvm.functions.Functions;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: LazyJVM.kt */
/* loaded from: classes.dex */
public final class SynchronizedLazyImpl<T> implements Lazy<T>, Serializable {

    /* renamed from: a */
    public Functions<? extends T> f40197a;

    /* renamed from: b */
    public volatile Object f40198b;

    /* renamed from: c */
    public final Object f40199c;

    public SynchronizedLazyImpl(@NotNull Functions<? extends T> initializer, @Nullable Object obj) {
        Intrinsics.m3923c(initializer, "initializer");
        this.f40197a = initializer;
        this.f40198b = UNINITIALIZED_VALUE.f40218a;
        this.f40199c = obj == null ? this : obj;
    }

    /* renamed from: b */
    public boolean m4409b() {
        return this.f40198b != UNINITIALIZED_VALUE.f40218a;
    }

    @Override // kotlin.Lazy
    public T getValue() {
        T t;
        T t2 = (T) this.f40198b;
        if (t2 != UNINITIALIZED_VALUE.f40218a) {
            return t2;
        }
        synchronized (this.f40199c) {
            t = (T) this.f40198b;
            if (t == UNINITIALIZED_VALUE.f40218a) {
                Functions<? extends T> function0 = this.f40197a;
                Intrinsics.m3934a(function0);
                t = function0.mo3658c();
                this.f40198b = t;
                this.f40197a = null;
            }
        }
        return t;
    }

    @NotNull
    public String toString() {
        return m4409b() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }

    public /* synthetic */ SynchronizedLazyImpl(Functions function0, Object obj, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(function0, (i & 2) != 0 ? null : obj);
    }
}

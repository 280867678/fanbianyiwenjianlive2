package kotlin;

import java.io.Serializable;
import kotlin.jvm.functions.Functions;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Lazy.kt */
/* loaded from: classes.dex */
public final class UnsafeLazyImpl<T> implements Lazy<T>, Serializable {

    /* renamed from: a */
    public Functions<? extends T> f40225a;

    /* renamed from: b */
    public Object f40226b = UNINITIALIZED_VALUE.f40218a;

    public UnsafeLazyImpl(@NotNull Functions<? extends T> initializer) {
        Intrinsics.m3923c(initializer, "initializer");
        this.f40225a = initializer;
    }

    /* renamed from: b */
    public boolean m4324b() {
        return this.f40226b != UNINITIALIZED_VALUE.f40218a;
    }

    @Override // kotlin.Lazy
    public T getValue() {
        if (this.f40226b == UNINITIALIZED_VALUE.f40218a) {
            Functions<? extends T> function0 = this.f40225a;
            Intrinsics.m3934a(function0);
            this.f40226b = function0.mo3658c();
            this.f40225a = null;
        }
        return (T) this.f40226b;
    }

    @NotNull
    public String toString() {
        return m4324b() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}

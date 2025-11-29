package defpackage;

import android.support.annotation.Nullable;
import android.support.annotation.RestrictTo;

/* compiled from: LottieValueCallback.java */
/* renamed from: g3  reason: default package */
/* loaded from: classes.dex */
public class g3<T> {
    private final f3<T> a = new f3<>();
    @Nullable
    protected T b;

    public g3(@Nullable T t) {
        this.b = null;
        this.b = t;
    }

    public T a(f3<T> f3Var) {
        return this.b;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public final void a(@Nullable a0<?, ?> a0Var) {
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public final T a(float f, float f2, T t, T t2, float f3, float f4, float f5) {
        f3<T> f3Var = this.a;
        f3Var.a(f, f2, t, t2, f3, f4, f5);
        return a(f3Var);
    }
}

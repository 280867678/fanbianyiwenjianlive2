package androidx.core.i;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alipay.sdk.util.g;

/* compiled from: Pair.java */
/* loaded from: classes.dex */
public class f<F, S> {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    public final F f972a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    public final S f973b;

    public f(@Nullable F f, @Nullable S s) {
        this.f972a = f;
        this.f973b = s;
    }

    @NonNull
    public static <A, B> f<A, B> a(@Nullable A a2, @Nullable B b2) {
        return new f<>(a2, b2);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return e.a(fVar.f972a, this.f972a) && e.a(fVar.f973b, this.f973b);
    }

    public int hashCode() {
        F f = this.f972a;
        int i = 0;
        int hashCode = f == null ? 0 : f.hashCode();
        S s = this.f973b;
        if (s != null) {
            i = s.hashCode();
        }
        return hashCode ^ i;
    }

    @NonNull
    public String toString() {
        return "Pair{" + String.valueOf(this.f972a) + " " + String.valueOf(this.f973b) + g.f3195d;
    }
}

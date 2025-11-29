package androidx.core.p032h;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alipay.sdk.util.C1705g;

/* renamed from: androidx.core.h.f */
/* loaded from: classes.dex */
public class Pair<F, S> {
    @Nullable

    /* renamed from: a */
    public final F f4871a;
    @Nullable

    /* renamed from: b */
    public final S f4872b;

    public Pair(@Nullable F f, @Nullable S s) {
        this.f4871a = f;
        this.f4872b = s;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Pair)) {
            return false;
        }
        Pair fVar = (Pair) obj;
        return ObjectsCompat.m39346a(fVar.f4871a, this.f4871a) && ObjectsCompat.m39346a(fVar.f4872b, this.f4872b);
    }

    public int hashCode() {
        F f = this.f4871a;
        int i = 0;
        int hashCode = f == null ? 0 : f.hashCode();
        S s = this.f4872b;
        if (s != null) {
            i = s.hashCode();
        }
        return hashCode ^ i;
    }

    @NonNull
    public String toString() {
        return "Pair{" + String.valueOf(this.f4871a) + " " + String.valueOf(this.f4872b) + C1705g.f11538d;
    }

    @NonNull
    /* renamed from: a */
    public static <A, B> Pair<A, B> m39344a(@Nullable A a, @Nullable B b) {
        return new Pair<>(a, b);
    }
}

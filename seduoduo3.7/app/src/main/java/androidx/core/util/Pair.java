package androidx.core.util;

import androidx.annotation.NonNull;

/* loaded from: classes.dex */
public class Pair<F, S> {

    /* renamed from: a */
    public final F f3516a;

    /* renamed from: b */
    public final S f3517b;

    public Pair(F f, S s) {
        this.f3516a = f;
        this.f3517b = s;
    }

    @NonNull
    /* renamed from: a */
    public static <A, B> Pair<A, B> m39789a(A a, B b) {
        return new Pair<>(a, b);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Pair)) {
            return false;
        }
        Pair pair = (Pair) obj;
        return ObjectsCompat.m39792a(pair.f3516a, this.f3516a) && ObjectsCompat.m39792a(pair.f3517b, this.f3517b);
    }

    public int hashCode() {
        F f = this.f3516a;
        int i = 0;
        int hashCode = f == null ? 0 : f.hashCode();
        S s = this.f3517b;
        if (s != null) {
            i = s.hashCode();
        }
        return hashCode ^ i;
    }

    @NonNull
    public String toString() {
        return "Pair{" + this.f3516a + " " + this.f3517b + "}";
    }
}

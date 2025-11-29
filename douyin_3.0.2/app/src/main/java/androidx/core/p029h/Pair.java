package androidx.core.p029h;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alipay.sdk.util.C1493g;

/* renamed from: androidx.core.h.f */
/* loaded from: classes.dex */
public class Pair<F, S> {
    @Nullable

    /* renamed from: a */
    public final F f3497a;
    @Nullable

    /* renamed from: b */
    public final S f3498b;

    public Pair(@Nullable F f, @Nullable S s) {
        this.f3497a = f;
        this.f3498b = s;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Pair)) {
            return false;
        }
        Pair fVar = (Pair) obj;
        return ObjectsCompat.m35571a(fVar.f3497a, this.f3497a) && ObjectsCompat.m35571a(fVar.f3498b, this.f3498b);
    }

    public int hashCode() {
        F f = this.f3497a;
        int i = 0;
        int hashCode = f == null ? 0 : f.hashCode();
        S s = this.f3498b;
        if (s != null) {
            i = s.hashCode();
        }
        return hashCode ^ i;
    }

    public String toString() {
        return "Pair{" + String.valueOf(this.f3497a) + " " + String.valueOf(this.f3498b) + C1493g.f10008d;
    }

    @NonNull
    /* renamed from: a */
    public static <A, B> Pair<A, B> m35569a(@Nullable A a, @Nullable B b) {
        return new Pair<>(a, b);
    }
}

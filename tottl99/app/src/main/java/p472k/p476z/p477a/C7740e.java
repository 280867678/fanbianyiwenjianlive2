package p472k.p476z.p477a;

import java.util.Objects;
import javax.annotation.Nullable;
import p472k.C7722t;

/* renamed from: k.z.a.e */
/* loaded from: classes2.dex */
public final class C7740e<T> {
    @Nullable

    /* renamed from: a */
    private final C7722t<T> f27786a;
    @Nullable

    /* renamed from: b */
    private final Throwable f27787b;

    private C7740e(@Nullable C7722t<T> c7722t, @Nullable Throwable th) {
        this.f27786a = c7722t;
        this.f27787b = th;
    }

    /* renamed from: a */
    public static <T> C7740e<T> m32639a(Throwable th) {
        Objects.requireNonNull(th, "error == null");
        return new C7740e<>(null, th);
    }

    /* renamed from: b */
    public static <T> C7740e<T> m32640b(C7722t<T> c7722t) {
        Objects.requireNonNull(c7722t, "response == null");
        return new C7740e<>(c7722t, null);
    }
}

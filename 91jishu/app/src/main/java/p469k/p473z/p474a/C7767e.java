package p469k.p473z.p474a;

import java.util.Objects;
import javax.annotation.Nullable;
import p469k.C7749t;

/* renamed from: k.z.a.e */
/* loaded from: classes2.dex */
public final class C7767e<T> {
    @Nullable

    /* renamed from: a */
    private final C7749t<T> f30635a;
    @Nullable

    /* renamed from: b */
    private final Throwable f30636b;

    private C7767e(@Nullable C7749t<T> c7749t, @Nullable Throwable th) {
        this.f30635a = c7749t;
        this.f30636b = th;
    }

    /* renamed from: a */
    public static <T> C7767e<T> m219a(Throwable th) {
        Objects.requireNonNull(th, "error == null");
        return new C7767e<>(null, th);
    }

    /* renamed from: b */
    public static <T> C7767e<T> m218b(C7749t<T> c7749t) {
        Objects.requireNonNull(c7749t, "response == null");
        return new C7767e<>(c7749t, null);
    }
}

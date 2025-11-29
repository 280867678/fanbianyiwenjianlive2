package p475k.p479z.p480a;

import java.util.Objects;
import javax.annotation.Nullable;
import p475k.C8115t;

/* renamed from: k.z.a.e */
/* loaded from: classes2.dex */
public final class C8133e<T> {
    @Nullable

    /* renamed from: a */
    private final C8115t<T> f31507a;
    @Nullable

    /* renamed from: b */
    private final Throwable f31508b;

    private C8133e(@Nullable C8115t<T> c8115t, @Nullable Throwable th) {
        this.f31507a = c8115t;
        this.f31508b = th;
    }

    /* renamed from: a */
    public static <T> C8133e<T> m251a(Throwable th) {
        Objects.requireNonNull(th, "error == null");
        return new C8133e<>(null, th);
    }

    /* renamed from: b */
    public static <T> C8133e<T> m250b(C8115t<T> c8115t) {
        Objects.requireNonNull(c8115t, "response == null");
        return new C8133e<>(c8115t, null);
    }
}

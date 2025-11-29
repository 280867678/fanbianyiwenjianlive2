package p472k;

import java.util.Objects;
import javax.annotation.Nullable;
import p448h.AbstractC7296f0;
import p448h.C7293e0;

/* renamed from: k.t */
/* loaded from: classes2.dex */
public final class C7722t<T> {

    /* renamed from: a */
    private final C7293e0 f27746a;
    @Nullable

    /* renamed from: b */
    private final T f27747b;
    @Nullable

    /* renamed from: c */
    private final AbstractC7296f0 f27748c;

    private C7722t(C7293e0 c7293e0, @Nullable T t, @Nullable AbstractC7296f0 abstractC7296f0) {
        this.f27746a = c7293e0;
        this.f27747b = t;
        this.f27748c = abstractC7296f0;
    }

    /* renamed from: c */
    public static <T> C7722t<T> m32582c(AbstractC7296f0 abstractC7296f0, C7293e0 c7293e0) {
        Objects.requireNonNull(abstractC7296f0, "body == null");
        Objects.requireNonNull(c7293e0, "rawResponse == null");
        if (!c7293e0.mo25244J()) {
            return new C7722t<>(c7293e0, null, abstractC7296f0);
        }
        throw new IllegalArgumentException("rawResponse should not be successful response");
    }

    /* renamed from: f */
    public static <T> C7722t<T> m32583f(@Nullable T t, C7293e0 c7293e0) {
        Objects.requireNonNull(c7293e0, "rawResponse == null");
        if (c7293e0.mo25244J()) {
            return new C7722t<>(c7293e0, t, null);
        }
        throw new IllegalArgumentException("rawResponse must be successful response");
    }

    @Nullable
    /* renamed from: a */
    public T mo26346a() {
        return this.f27747b;
    }

    /* renamed from: b */
    public int mo26347b() {
        return this.f27746a.mo25238C();
    }

    /* renamed from: d */
    public boolean mo26348d() {
        return this.f27746a.mo25244J();
    }

    /* renamed from: e */
    public String mo26349e() {
        return this.f27746a.mo25245K();
    }

    public String toString() {
        return this.f27746a.toString();
    }
}

package p475k;

import java.util.Objects;
import javax.annotation.Nullable;
import p451h.AbstractC7666f0;
import p451h.C7663e0;

/* renamed from: k.t */
/* loaded from: classes2.dex */
public final class C8115t<T> {

    /* renamed from: a */
    private final C7663e0 f31467a;
    @Nullable

    /* renamed from: b */
    private final T f31468b;
    @Nullable

    /* renamed from: c */
    private final AbstractC7666f0 f31469c;

    private C8115t(C7663e0 c7663e0, @Nullable T t, @Nullable AbstractC7666f0 abstractC7666f0) {
        this.f31467a = c7663e0;
        this.f31468b = t;
        this.f31469c = abstractC7666f0;
    }

    /* renamed from: c */
    public static <T> C8115t<T> m300c(AbstractC7666f0 abstractC7666f0, C7663e0 c7663e0) {
        Objects.requireNonNull(abstractC7666f0, "body == null");
        Objects.requireNonNull(c7663e0, "rawResponse == null");
        if (!c7663e0.m1724L()) {
            return new C8115t<>(c7663e0, null, abstractC7666f0);
        }
        throw new IllegalArgumentException("rawResponse should not be successful response");
    }

    /* renamed from: f */
    public static <T> C8115t<T> m297f(@Nullable T t, C7663e0 c7663e0) {
        Objects.requireNonNull(c7663e0, "rawResponse == null");
        if (c7663e0.m1724L()) {
            return new C8115t<>(c7663e0, t, null);
        }
        throw new IllegalArgumentException("rawResponse must be successful response");
    }

    @Nullable
    /* renamed from: a */
    public T m302a() {
        return this.f31468b;
    }

    /* renamed from: b */
    public int m301b() {
        return this.f31467a.m1731E();
    }

    /* renamed from: d */
    public boolean m299d() {
        return this.f31467a.m1724L();
    }

    /* renamed from: e */
    public String m298e() {
        return this.f31467a.m1723M();
    }

    public String toString() {
        return this.f31467a.toString();
    }
}

package p469k;

import java.util.Objects;
import javax.annotation.Nullable;
import p446h.AbstractC7323f0;
import p446h.C7320e0;

/* renamed from: k.t */
/* loaded from: classes2.dex */
public final class C7749t<T> {

    /* renamed from: a */
    private final C7320e0 f30595a;
    @Nullable

    /* renamed from: b */
    private final T f30596b;
    @Nullable

    /* renamed from: c */
    private final AbstractC7323f0 f30597c;

    private C7749t(C7320e0 c7320e0, @Nullable T t, @Nullable AbstractC7323f0 abstractC7323f0) {
        this.f30595a = c7320e0;
        this.f30596b = t;
        this.f30597c = abstractC7323f0;
    }

    /* renamed from: c */
    public static <T> C7749t<T> m268c(AbstractC7323f0 abstractC7323f0, C7320e0 c7320e0) {
        Objects.requireNonNull(abstractC7323f0, "body == null");
        Objects.requireNonNull(c7320e0, "rawResponse == null");
        if (!c7320e0.m1613J()) {
            return new C7749t<>(c7320e0, null, abstractC7323f0);
        }
        throw new IllegalArgumentException("rawResponse should not be successful response");
    }

    /* renamed from: f */
    public static <T> C7749t<T> m265f(@Nullable T t, C7320e0 c7320e0) {
        Objects.requireNonNull(c7320e0, "rawResponse == null");
        if (c7320e0.m1613J()) {
            return new C7749t<>(c7320e0, t, null);
        }
        throw new IllegalArgumentException("rawResponse must be successful response");
    }

    @Nullable
    /* renamed from: a */
    public T m270a() {
        return this.f30596b;
    }

    /* renamed from: b */
    public int m269b() {
        return this.f30595a.m1620C();
    }

    /* renamed from: d */
    public boolean m267d() {
        return this.f30595a.m1613J();
    }

    /* renamed from: e */
    public String m266e() {
        return this.f30595a.m1612K();
    }

    public String toString() {
        return this.f30595a.toString();
    }
}

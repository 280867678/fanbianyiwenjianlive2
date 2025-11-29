package p469k;

import java.util.Objects;

/* renamed from: k.j */
/* loaded from: classes2.dex */
public class C7702j extends RuntimeException {

    /* renamed from: a */
    private final int f30454a;

    /* renamed from: b */
    private final String f30455b;

    /* renamed from: c */
    private final transient C7749t<?> f30456c;

    public C7702j(C7749t<?> c7749t) {
        super(m349b(c7749t));
        this.f30454a = c7749t.m269b();
        this.f30455b = c7749t.m266e();
        this.f30456c = c7749t;
    }

    /* renamed from: b */
    private static String m349b(C7749t<?> c7749t) {
        Objects.requireNonNull(c7749t, "response == null");
        return "HTTP " + c7749t.m269b() + " " + c7749t.m266e();
    }

    /* renamed from: a */
    public int m350a() {
        return this.f30454a;
    }

    /* renamed from: c */
    public String m348c() {
        return this.f30455b;
    }
}

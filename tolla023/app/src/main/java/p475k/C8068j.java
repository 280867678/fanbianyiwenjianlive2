package p475k;

import java.util.Objects;

/* renamed from: k.j */
/* loaded from: classes2.dex */
public class C8068j extends RuntimeException {

    /* renamed from: a */
    private final int f31326a;

    /* renamed from: b */
    private final String f31327b;

    /* renamed from: c */
    private final transient C8115t<?> f31328c;

    public C8068j(C8115t<?> c8115t) {
        super(m381b(c8115t));
        this.f31326a = c8115t.m301b();
        this.f31327b = c8115t.m298e();
        this.f31328c = c8115t;
    }

    /* renamed from: b */
    private static String m381b(C8115t<?> c8115t) {
        Objects.requireNonNull(c8115t, "response == null");
        return "HTTP " + c8115t.m301b() + " " + c8115t.m298e();
    }

    /* renamed from: a */
    public int m382a() {
        return this.f31326a;
    }

    /* renamed from: c */
    public String m380c() {
        return this.f31327b;
    }
}

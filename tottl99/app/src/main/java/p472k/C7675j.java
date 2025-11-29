package p472k;

import java.util.Objects;

/* renamed from: k.j */
/* loaded from: classes2.dex */
public class C7675j extends RuntimeException {

    /* renamed from: a */
    private final int f27605a;

    /* renamed from: b */
    private final String f27606b;

    /* renamed from: c */
    private final transient C7722t<?> f27607c;

    public C7675j(C7722t<?> c7722t) {
        super(m32471b(c7722t));
        this.f27605a = c7722t.mo26347b();
        this.f27606b = c7722t.mo26349e();
        this.f27607c = c7722t;
    }

    /* renamed from: b */
    private static String m32471b(C7722t<?> c7722t) {
        Objects.requireNonNull(c7722t, "response == null");
        return "HTTP " + c7722t.mo26347b() + " " + c7722t.mo26349e();
    }

    /* renamed from: a */
    public int mo26301a() {
        return this.f27605a;
    }

    /* renamed from: c */
    public String mo26302c() {
        return this.f27606b;
    }
}

package d.l.c;

import d.l.c.h8;

/* loaded from: classes.dex */
public class e8 {

    /* renamed from: a  reason: collision with root package name */
    private final m8 f10193a;

    /* renamed from: b  reason: collision with root package name */
    private final v8 f10194b;

    public e8() {
        this(new h8.a());
    }

    public e8(o8 o8Var) {
        this.f10194b = new v8();
        this.f10193a = o8Var.a(this.f10194b);
    }

    public void a(a8 a8Var, byte[] bArr) {
        try {
            this.f10194b.a(bArr);
            a8Var.b(this.f10193a);
        } finally {
            this.f10193a.k();
        }
    }
}

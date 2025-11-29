package d.l.c;

import d.l.c.h8;
import java.io.ByteArrayOutputStream;

/* loaded from: classes.dex */
public class g8 {

    /* renamed from: a  reason: collision with root package name */
    private final ByteArrayOutputStream f10258a;

    /* renamed from: b  reason: collision with root package name */
    private final t8 f10259b;

    /* renamed from: c  reason: collision with root package name */
    private m8 f10260c;

    public g8() {
        this(new h8.a());
    }

    public g8(o8 o8Var) {
        this.f10258a = new ByteArrayOutputStream();
        this.f10259b = new t8(this.f10258a);
        this.f10260c = o8Var.a(this.f10259b);
    }

    public byte[] a(a8 a8Var) {
        this.f10258a.reset();
        a8Var.a(this.f10260c);
        return this.f10258a.toByteArray();
    }
}

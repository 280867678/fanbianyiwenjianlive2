package e.j0.h;

import b.a.a.a.a;
import d.j.b.d;
import e.c0;
import e.e0;
import e.j0.g.c;
import e.j0.g.e;
import e.y;
import java.util.List;

/* loaded from: classes.dex */
public final class g implements y.a {

    /* renamed from: a  reason: collision with root package name */
    public int f3142a;

    /* renamed from: b  reason: collision with root package name */
    public final e f3143b;

    /* renamed from: c  reason: collision with root package name */
    public final List<y> f3144c;

    /* renamed from: d  reason: collision with root package name */
    public final int f3145d;

    /* renamed from: e  reason: collision with root package name */
    public final c f3146e;

    /* renamed from: f  reason: collision with root package name */
    public final c0 f3147f;

    /* renamed from: g  reason: collision with root package name */
    public final int f3148g;
    public final int h;
    public final int i;

    /* JADX WARN: Multi-variable type inference failed */
    public g(e eVar, List<? extends y> list, int i, c cVar, c0 c0Var, int i2, int i3, int i4) {
        d.d(eVar, "call");
        d.d(list, "interceptors");
        d.d(c0Var, "request");
        this.f3143b = eVar;
        this.f3144c = list;
        this.f3145d = i;
        this.f3146e = cVar;
        this.f3147f = c0Var;
        this.f3148g = i2;
        this.h = i3;
        this.i = i4;
    }

    public static g a(g gVar, int i, c cVar, c0 c0Var, int i2, int i3, int i4, int i5) {
        int i6 = (i5 & 1) != 0 ? gVar.f3145d : i;
        c cVar2 = (i5 & 2) != 0 ? gVar.f3146e : cVar;
        c0 c0Var2 = (i5 & 4) != 0 ? gVar.f3147f : c0Var;
        int i7 = (i5 & 8) != 0 ? gVar.f3148g : i2;
        int i8 = (i5 & 16) != 0 ? gVar.h : i3;
        int i9 = (i5 & 32) != 0 ? gVar.i : i4;
        d.d(c0Var2, "request");
        return new g(gVar.f3143b, gVar.f3144c, i6, cVar2, c0Var2, i7, i8, i9);
    }

    public e0 b(c0 c0Var) {
        d.d(c0Var, "request");
        boolean z = false;
        if (this.f3145d < this.f3144c.size()) {
            this.f3142a++;
            c cVar = this.f3146e;
            if (cVar != null) {
                if (cVar.f3080f.b(c0Var.f2976b)) {
                    if (!(this.f3142a == 1)) {
                        StringBuilder i = a.i("network interceptor ");
                        i.append(this.f3144c.get(this.f3145d - 1));
                        i.append(" must call proceed() exactly once");
                        throw new IllegalStateException(i.toString().toString());
                    }
                } else {
                    StringBuilder i2 = a.i("network interceptor ");
                    i2.append(this.f3144c.get(this.f3145d - 1));
                    i2.append(" must retain the same host and port");
                    throw new IllegalStateException(i2.toString().toString());
                }
            }
            g a2 = a(this, this.f3145d + 1, null, c0Var, 0, 0, 0, 58);
            y yVar = this.f3144c.get(this.f3145d);
            e0 a3 = yVar.a(a2);
            if (a3 != null) {
                if (this.f3146e != null) {
                    if (!(this.f3145d + 1 >= this.f3144c.size() || a2.f3142a == 1)) {
                        throw new IllegalStateException(("network interceptor " + yVar + " must call proceed() exactly once").toString());
                    }
                }
                if (a3.h != null) {
                    z = true;
                }
                if (z) {
                    return a3;
                }
                throw new IllegalStateException(("interceptor " + yVar + " returned a response with no body").toString());
            }
            throw new NullPointerException("interceptor " + yVar + " returned null");
        }
        throw new IllegalStateException("Check failed.".toString());
    }
}

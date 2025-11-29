package p423f.p437x.p439c;

import p423f.p424a0.AbstractC7057a;
import p423f.p424a0.AbstractC7060d;

/* renamed from: f.x.c.i */
/* loaded from: classes2.dex */
public class C7231i extends AbstractC7223c implements AbstractC7230h, AbstractC7060d {

    /* renamed from: h */
    private final int f26346h;

    /* renamed from: i */
    private final int f26347i;

    public C7231i(int i, Object obj, Class cls, String str, String str2, int i2) {
        super(obj, cls, str, str2, (i2 & 1) == 1);
        this.f26346h = i;
        this.f26347i = i2 >> 1;
    }

    @Override // p423f.p437x.p439c.AbstractC7223c
    /* renamed from: b */
    protected AbstractC7057a mo25015b() {
        return C7241r.m30631a(this);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C7231i) {
            C7231i c7231i = (C7231i) obj;
            return C7234l.m30613a(mo25018f(), c7231i.mo25018f()) && mo25017e().equals(c7231i.mo25017e()) && mo25019g().equals(c7231i.mo25019g()) && this.f26347i == c7231i.f26347i && this.f26346h == c7231i.f26346h && C7234l.m30613a(mo25016d(), c7231i.mo25016d());
        } else if (!(obj instanceof AbstractC7060d)) {
            return false;
        } else {
            return obj.equals(mo25014a());
        }
    }

    public int hashCode() {
        return (((mo25018f() == null ? 0 : mo25018f().hashCode() * 31) + mo25017e().hashCode()) * 31) + mo25019g().hashCode();
    }

    public String toString() {
        AbstractC7057a mo25014a = mo25014a();
        if (mo25014a != this) {
            return mo25014a.toString();
        }
        if ("<init>".equals(mo25017e())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + mo25017e() + " (Kotlin reflection is not available)";
    }
}

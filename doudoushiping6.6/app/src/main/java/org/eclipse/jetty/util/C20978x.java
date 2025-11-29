package org.eclipse.jetty.util;

/* renamed from: org.eclipse.jetty.util.x */
/* loaded from: classes.dex */
public class C20978x extends Utf8Appendable {

    /* renamed from: e */
    final StringBuffer f65415e = (StringBuffer) this.f64999c;

    public C20978x() {
        super(new StringBuffer());
    }

    public C20978x(int i) {
        super(new StringBuffer(i));
    }

    @Override // org.eclipse.jetty.util.Utf8Appendable
    /* renamed from: a */
    public int mo2918a() {
        return this.f65415e.length();
    }

    @Override // org.eclipse.jetty.util.Utf8Appendable
    /* renamed from: b */
    public void mo2917b() {
        super.mo2917b();
        this.f65415e.setLength(0);
    }

    /* renamed from: f */
    public StringBuffer m2919f() {
        m3605d();
        return this.f65415e;
    }

    public String toString() {
        m3605d();
        return this.f65415e.toString();
    }
}

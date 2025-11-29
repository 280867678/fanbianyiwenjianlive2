package org.eclipse.jetty.util;

/* renamed from: org.eclipse.jetty.util.y */
/* loaded from: classes.dex */
public class C20979y extends Utf8Appendable {

    /* renamed from: e */
    final StringBuilder f65416e = (StringBuilder) this.f64999c;

    public C20979y() {
        super(new StringBuilder());
    }

    public C20979y(int i) {
        super(new StringBuilder(i));
    }

    @Override // org.eclipse.jetty.util.Utf8Appendable
    /* renamed from: a */
    public int mo2918a() {
        return this.f65416e.length();
    }

    @Override // org.eclipse.jetty.util.Utf8Appendable
    /* renamed from: b */
    public void mo2917b() {
        super.mo2917b();
        this.f65416e.setLength(0);
    }

    /* renamed from: f */
    public StringBuilder m2916f() {
        m3605d();
        return this.f65416e;
    }

    public String toString() {
        m3605d();
        return this.f65416e.toString();
    }
}

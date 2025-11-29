package org.dom4j.p556io;

import org.dom4j.AbstractC20395i;
import org.dom4j.AbstractC20429j;

/* renamed from: org.dom4j.io.o */
/* loaded from: classes.dex */
class C20415o extends C20409j {

    /* renamed from: c */
    private AbstractC20429j f62896c;

    /* renamed from: d */
    private String[] f62897d;

    /* renamed from: e */
    private int f62898e;

    public C20415o(String[] strArr, AbstractC20429j jVar) {
        this.f62897d = strArr;
        this.f62896c = jVar;
        m6374h();
    }

    public C20415o(String[] strArr, AbstractC20429j jVar, int i) {
        super(i);
        this.f62897d = strArr;
        this.f62896c = jVar;
        m6374h();
    }

    @Override // org.dom4j.p556io.C20409j
    /* renamed from: g */
    public AbstractC20395i mo6375g() {
        AbstractC20395i g = super.mo6375g();
        if (this.f62867b == this.f62898e && this.f62867b >= 0 && m6377a(g, this.f62867b + 1)) {
            int i = 0;
            AbstractC20395i iVar = null;
            AbstractC20395i iVar2 = null;
            while (true) {
                if (i > this.f62867b) {
                    iVar = iVar2;
                    break;
                }
                iVar2 = this.f62866a[i];
                if (!m6377a(iVar2, i)) {
                    break;
                }
                i++;
            }
            if (iVar != null) {
                m6376a(iVar, g);
            }
        }
        return g;
    }

    /* renamed from: a */
    protected void m6376a(AbstractC20395i iVar, AbstractC20395i iVar2) {
        this.f62896c.mo6179b(this);
        iVar.remove(iVar2);
    }

    /* renamed from: a */
    protected boolean m6377a(AbstractC20395i iVar, int i) {
        String str = this.f62897d[i];
        String name = iVar.getName();
        if (str == name) {
            return true;
        }
        if (str == null || name == null) {
            return false;
        }
        return str.equals(name);
    }

    /* renamed from: h */
    private void m6374h() {
        String[] strArr = this.f62897d;
        if (strArr.length >= 2) {
            this.f62898e = strArr.length - 2;
            return;
        }
        throw new RuntimeException("Invalid path of length: " + this.f62897d.length + " it must be greater than 2");
    }
}

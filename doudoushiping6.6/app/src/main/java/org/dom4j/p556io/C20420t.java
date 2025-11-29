package org.dom4j.p556io;

import org.dom4j.AbstractC20395i;
import org.dom4j.AbstractC20429j;
import org.dom4j.AbstractC20439k;

/* renamed from: org.dom4j.io.t */
/* loaded from: classes.dex */
class C20420t implements AbstractC20429j {

    /* renamed from: a */
    private AbstractC20408i f62931a;

    /* renamed from: b */
    private AbstractC20395i f62932b;

    public C20420t(AbstractC20408i iVar) {
        this.f62931a = iVar;
    }

    @Override // org.dom4j.AbstractC20429j
    /* renamed from: a */
    public void mo6180a(AbstractC20439k kVar) {
        this.f62932b = kVar.mo6155c();
    }

    @Override // org.dom4j.AbstractC20429j
    /* renamed from: b */
    public void mo6179b(AbstractC20439k kVar) {
        try {
            AbstractC20395i c = kVar.mo6155c();
            AbstractC20395i parent = c.getParent();
            if (parent != null) {
                this.f62932b = this.f62931a.mo6200a((AbstractC20395i) c.clone());
                if (this.f62932b != null) {
                    this.f62932b.setParent(c.getParent());
                    this.f62932b.setDocument(c.getDocument());
                    parent.content().set(parent.indexOf(c), this.f62932b);
                }
                c.detach();
            } else if (c.isRootElement()) {
                this.f62932b = this.f62931a.mo6200a((AbstractC20395i) c.clone());
                if (this.f62932b != null) {
                    this.f62932b.setDocument(c.getDocument());
                    c.getDocument().setRootElement(this.f62932b);
                }
                c.detach();
            }
            if (kVar instanceof C20409j) {
                C20409j jVar = (C20409j) kVar;
                jVar.mo6375g();
                jVar.m6441a(this.f62932b);
            }
        } catch (Exception e) {
            throw new SAXModifyException(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public AbstractC20395i m6320a() {
        return this.f62932b;
    }
}

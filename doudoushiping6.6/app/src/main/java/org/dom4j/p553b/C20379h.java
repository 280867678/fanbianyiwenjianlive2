package org.dom4j.p553b;

import java.util.List;
import org.dom4j.AbstractC20392f;
import org.dom4j.AbstractC20395i;
import org.dom4j.AbstractC20441m;
import org.dom4j.AbstractC20447s;

/* renamed from: org.dom4j.b.h */
/* loaded from: classes.dex */
public class C20379h {

    /* renamed from: a */
    private C20376f f62730a = new C20376f();

    /* renamed from: b */
    private String f62731b;

    /* renamed from: a */
    public void m6814a(C20375e eVar) {
        this.f62730a.m6831a(eVar);
    }

    /* renamed from: b */
    public void m6804b(C20375e eVar) {
        this.f62730a.m6829b(eVar);
    }

    /* renamed from: a */
    public void m6817a(List<AbstractC20441m> list) throws Exception {
        m6816a(list, this.f62731b);
    }

    /* renamed from: a */
    public void m6816a(List<AbstractC20441m> list, String str) throws Exception {
        for (AbstractC20441m mVar : list) {
            m6808a(mVar, str);
        }
    }

    /* renamed from: a */
    public void m6809a(AbstractC20441m mVar) throws Exception {
        m6808a(mVar, this.f62731b);
    }

    /* renamed from: a */
    public void m6808a(AbstractC20441m mVar, String str) throws Exception {
        this.f62730a.m6837a(str).m6860a(mVar);
    }

    /* renamed from: a */
    public void m6820a(Object obj, AbstractC20447s sVar) throws Exception {
        m6819a(obj, sVar, this.f62731b);
    }

    /* renamed from: a */
    public void m6819a(Object obj, AbstractC20447s sVar, String str) throws Exception {
        C20372b a = this.f62730a.m6837a(str);
        for (AbstractC20441m mVar : sVar.selectNodes(obj)) {
            a.m6860a(mVar);
        }
    }

    /* renamed from: b */
    public void m6803b(AbstractC20441m mVar) throws Exception {
        m6802b(mVar, this.f62731b);
    }

    /* renamed from: a */
    public void m6811a(AbstractC20395i iVar) throws Exception {
        m6810a(iVar, this.f62731b);
    }

    /* renamed from: a */
    public void m6813a(AbstractC20392f fVar) throws Exception {
        m6812a(fVar, this.f62731b);
    }

    /* renamed from: b */
    public void m6806b(List<AbstractC20441m> list) throws Exception {
        m6805b(list, this.f62731b);
    }

    /* renamed from: b */
    public void m6802b(AbstractC20441m mVar, String str) throws Exception {
        if (mVar instanceof AbstractC20395i) {
            m6810a((AbstractC20395i) mVar, str);
        } else if (mVar instanceof AbstractC20392f) {
            m6812a((AbstractC20392f) mVar, str);
        }
    }

    /* renamed from: a */
    public void m6810a(AbstractC20395i iVar, String str) throws Exception {
        C20372b a = this.f62730a.m6837a(str);
        int nodeCount = iVar.nodeCount();
        for (int i = 0; i < nodeCount; i++) {
            a.m6860a(iVar.node(i));
        }
    }

    /* renamed from: a */
    public void m6812a(AbstractC20392f fVar, String str) throws Exception {
        C20372b a = this.f62730a.m6837a(str);
        int nodeCount = fVar.nodeCount();
        for (int i = 0; i < nodeCount; i++) {
            a.m6860a(fVar.node(i));
        }
    }

    /* renamed from: b */
    public void m6805b(List<? extends AbstractC20441m> list, String str) throws Exception {
        for (AbstractC20441m mVar : list) {
            if (mVar instanceof AbstractC20395i) {
                m6810a((AbstractC20395i) mVar, str);
            } else if (mVar instanceof AbstractC20392f) {
                m6812a((AbstractC20392f) mVar, str);
            }
        }
    }

    /* renamed from: a */
    public void m6821a() {
        this.f62730a.m6838a();
    }

    /* renamed from: b */
    public String m6807b() {
        return this.f62731b;
    }

    /* renamed from: a */
    public void m6818a(String str) {
        this.f62731b = str;
    }

    /* renamed from: c */
    public AbstractC20369a m6801c() {
        return this.f62730a.m6830b();
    }

    /* renamed from: a */
    public void m6815a(AbstractC20369a aVar) {
        this.f62730a.m6835a(aVar);
    }
}

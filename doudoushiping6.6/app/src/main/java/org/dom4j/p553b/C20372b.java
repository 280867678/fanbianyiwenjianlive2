package org.dom4j.p553b;

import java.util.HashMap;
import java.util.Map;
import org.dom4j.AbstractC20392f;
import org.dom4j.AbstractC20395i;
import org.dom4j.AbstractC20441m;

/* renamed from: org.dom4j.b.b */
/* loaded from: classes.dex */
public class C20372b {

    /* renamed from: a */
    private C20378g[] f62709a = new C20378g[14];

    /* renamed from: b */
    private Map<String, C20378g> f62710b;

    /* renamed from: c */
    private Map<String, C20378g> f62711c;

    /* renamed from: a */
    public void m6860a(AbstractC20441m mVar) throws Exception {
        C20375e b;
        AbstractC20369a i;
        if (mVar != null && (b = m6857b(mVar)) != null && (i = b.m6839i()) != null) {
            i.mo6827a(mVar);
        }
    }

    /* renamed from: a */
    public void m6861a(AbstractC20395i iVar) throws Exception {
        int attributeCount = iVar.attributeCount();
        for (int i = 0; i < attributeCount; i++) {
            m6860a(iVar.attribute(i));
        }
        int nodeCount = iVar.nodeCount();
        for (int i2 = 0; i2 < nodeCount; i2++) {
            m6860a(iVar.node(i2));
        }
    }

    /* renamed from: a */
    public void m6862a(AbstractC20392f fVar) throws Exception {
        int nodeCount = fVar.nodeCount();
        for (int i = 0; i < nodeCount; i++) {
            m6860a(fVar.node(i));
        }
    }

    /* renamed from: a */
    public void m6863a(C20375e eVar) {
        short b = eVar.m6847b();
        String c = eVar.m6845c();
        if (c != null) {
            if (b == 1) {
                this.f62710b = m6864a(this.f62710b, c, eVar);
            } else if (b == 2) {
                this.f62711c = m6864a(this.f62711c, c, eVar);
            }
        }
        if (b >= 14) {
            b = 0;
        }
        if (b == 0) {
            int length = this.f62709a.length;
            for (int i = 1; i < length; i++) {
                C20378g gVar = this.f62709a[i];
                if (gVar != null) {
                    gVar.m6825a(eVar);
                }
            }
        }
        m6865a(b).m6825a(eVar);
    }

    /* renamed from: b */
    public void m6858b(C20375e eVar) {
        short b = eVar.m6847b();
        String c = eVar.m6845c();
        if (c != null) {
            if (b == 1) {
                m6859b(this.f62710b, c, eVar);
            } else if (b == 2) {
                m6859b(this.f62711c, c, eVar);
            }
        }
        if (b >= 14) {
            b = 0;
        }
        m6865a(b).m6822b(eVar);
        if (b != 0) {
            m6865a(0).m6822b(eVar);
        }
    }

    /* renamed from: b */
    public C20375e m6857b(AbstractC20441m mVar) {
        C20378g gVar;
        C20375e a;
        C20375e a2;
        short nodeType = mVar.getNodeType();
        if (nodeType == 1) {
            if (this.f62710b != null) {
                C20378g gVar2 = this.f62710b.get(mVar.getName());
                if (!(gVar2 == null || (a2 = gVar2.m6823a(mVar)) == null)) {
                    return a2;
                }
            }
        } else if (nodeType == 2 && this.f62711c != null) {
            C20378g gVar3 = this.f62711c.get(mVar.getName());
            if (!(gVar3 == null || (a = gVar3.m6823a(mVar)) == null)) {
                return a;
            }
        }
        if (nodeType < 0 || nodeType >= this.f62709a.length) {
            nodeType = 0;
        }
        C20375e eVar = null;
        C20378g gVar4 = this.f62709a[nodeType];
        if (gVar4 != null) {
            eVar = gVar4.m6823a(mVar);
        }
        return (eVar != null || nodeType == 0 || (gVar = this.f62709a[0]) == null) ? eVar : gVar.m6823a(mVar);
    }

    /* renamed from: a */
    protected C20378g m6865a(int i) {
        C20378g gVar;
        C20378g gVar2 = this.f62709a[i];
        if (gVar2 == null) {
            gVar2 = new C20378g();
            C20378g[] gVarArr = this.f62709a;
            gVarArr[i] = gVar2;
            if (!(i == 0 || (gVar = gVarArr[0]) == null)) {
                gVar2.m6824a(gVar);
            }
        }
        return gVar2;
    }

    /* renamed from: a */
    protected Map<String, C20378g> m6864a(Map<String, C20378g> map, String str, C20375e eVar) {
        if (map == null) {
            map = new HashMap<>();
        }
        C20378g gVar = map.get(str);
        if (gVar == null) {
            gVar = new C20378g();
            map.put(str, gVar);
        }
        gVar.m6825a(eVar);
        return map;
    }

    /* renamed from: b */
    protected void m6859b(Map<String, C20378g> map, String str, C20375e eVar) {
        C20378g gVar;
        if (map != null && (gVar = map.get(str)) != null) {
            gVar.m6822b(eVar);
        }
    }
}

package org.dom4j.p553b;

import java.io.PrintStream;
import java.util.HashMap;
import org.dom4j.AbstractC20392f;
import org.dom4j.AbstractC20395i;
import org.dom4j.AbstractC20441m;
import org.dom4j.p553b.p554a.C20371b;

/* renamed from: org.dom4j.b.f */
/* loaded from: classes.dex */
public class C20376f {

    /* renamed from: a */
    private HashMap<String, C20372b> f62723a = new HashMap<>();

    /* renamed from: b */
    private int f62724b;

    /* renamed from: c */
    private AbstractC20369a f62725c;

    /* renamed from: a */
    public C20372b m6837a(String str) {
        C20372b bVar = this.f62723a.get(str);
        if (bVar != null) {
            return bVar;
        }
        C20372b c = m6828c();
        this.f62723a.put(str, c);
        return c;
    }

    /* renamed from: a */
    public void m6831a(C20375e eVar) {
        int i = this.f62724b + 1;
        this.f62724b = i;
        eVar.m6846b(i);
        C20372b a = m6837a(eVar.m6844d());
        C20375e[] a2 = eVar.m6856a();
        if (a2 != null) {
            for (C20375e eVar2 : a2) {
                a.m6863a(eVar2);
            }
            return;
        }
        a.m6863a(eVar);
    }

    /* renamed from: b */
    public void m6829b(C20375e eVar) {
        C20372b a = m6837a(eVar.m6844d());
        C20375e[] a2 = eVar.m6856a();
        if (a2 != null) {
            for (C20375e eVar2 : a2) {
                a.m6858b(eVar2);
            }
            return;
        }
        a.m6858b(eVar);
    }

    /* renamed from: a */
    public C20375e m6836a(String str, AbstractC20441m mVar) {
        C20372b bVar = this.f62723a.get(str);
        if (bVar != null) {
            return bVar.m6857b(mVar);
        }
        PrintStream printStream = System.out;
        printStream.println("Warning: No Mode for mode: " + bVar);
        return null;
    }

    /* renamed from: a */
    public void m6838a() {
        this.f62723a.clear();
        this.f62724b = 0;
    }

    /* renamed from: b */
    public AbstractC20369a m6830b() {
        return this.f62725c;
    }

    /* renamed from: a */
    public void m6835a(AbstractC20369a aVar) {
        this.f62725c = aVar;
    }

    /* renamed from: c */
    protected C20372b m6828c() {
        C20372b bVar = new C20372b();
        m6834a(bVar);
        return bVar;
    }

    /* renamed from: a */
    protected void m6834a(final C20372b bVar) {
        AbstractC20369a aVar = new AbstractC20369a() { // from class: org.dom4j.b.f.1
            @Override // org.dom4j.p553b.AbstractC20369a
            /* renamed from: a */
            public void mo6827a(AbstractC20441m mVar) throws Exception {
                if (mVar instanceof AbstractC20395i) {
                    bVar.m6861a((AbstractC20395i) mVar);
                } else if (mVar instanceof AbstractC20392f) {
                    bVar.m6862a((AbstractC20392f) mVar);
                }
            }
        };
        AbstractC20369a b = m6830b();
        m6833a(bVar, C20371b.f62704g, aVar);
        m6833a(bVar, C20371b.f62705h, aVar);
        if (b != null) {
            m6833a(bVar, C20371b.f62702e, b);
            m6833a(bVar, C20371b.f62707j, b);
        }
    }

    /* renamed from: a */
    protected void m6833a(C20372b bVar, AbstractC20374d dVar, AbstractC20369a aVar) {
        bVar.m6863a(m6832a(dVar, aVar));
    }

    /* renamed from: a */
    protected C20375e m6832a(AbstractC20374d dVar, AbstractC20369a aVar) {
        C20375e eVar = new C20375e(dVar, aVar);
        eVar.m6854a(-1);
        return eVar;
    }
}

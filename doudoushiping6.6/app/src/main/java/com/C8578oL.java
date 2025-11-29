package com;

import arm.be;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;

/* compiled from: ۢۢۖۖۢۢۢۖۖۢۢۖۢۢۖۖۢۢۖۢۢۢۖۢۢۢۢۖۖۖ */
/* renamed from: com.oL */
/* loaded from: classes6.dex */
public class C8578oL implements AbstractC2031S {

    /* renamed from: a */
    public final Set<be> f27659a = Collections.newSetFromMap(new WeakHashMap());

    /* renamed from: b */
    public boolean f27660b;

    /* renamed from: c */
    public boolean f27661c;

    /* renamed from: a */
    public void m42110a() {
        this.f27661c = true;
        Iterator it2 = ((ArrayList) C12065tH.m31484a(this.f27659a)).iterator();
        while (it2.hasNext()) {
            ((AbstractC2396aP) it2.next()).mo33551d();
        }
    }

    @Override // com.AbstractC2031S
    /* renamed from: a */
    public void mo34226a(AbstractC2396aP aPVar) {
        this.f27659a.remove(aPVar);
    }

    /* renamed from: b */
    public void m42109b() {
        this.f27660b = true;
        Iterator it2 = ((ArrayList) C12065tH.m31484a(this.f27659a)).iterator();
        while (it2.hasNext()) {
            ((AbstractC2396aP) it2.next()).mo33554a();
        }
    }

    @Override // com.AbstractC2031S
    /* renamed from: b */
    public void mo34225b(AbstractC2396aP aPVar) {
        this.f27659a.add(aPVar);
        if (this.f27661c) {
            aPVar.mo33551d();
        } else if (this.f27660b) {
            aPVar.mo33554a();
        } else {
            aPVar.mo33552b();
        }
    }

    /* renamed from: c */
    public void m42108c() {
        this.f27660b = false;
        Iterator it2 = ((ArrayList) C12065tH.m31484a(this.f27659a)).iterator();
        while (it2.hasNext()) {
            ((AbstractC2396aP) it2.next()).mo33552b();
        }
    }
}

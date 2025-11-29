package com.p440wj.rebound;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: com.wj.rebound.c */
/* loaded from: classes5.dex */
public class C16630c {

    /* renamed from: c */
    private final AbstractC16646n f52280c;

    /* renamed from: a */
    private final Map<String, C16639i> f52278a = new HashMap();

    /* renamed from: b */
    private final Set<C16639i> f52279b = new CopyOnWriteArraySet();

    /* renamed from: d */
    private final CopyOnWriteArraySet<AbstractC16648p> f52281d = new CopyOnWriteArraySet<>();

    /* renamed from: e */
    private boolean f52282e = true;

    public C16630c(AbstractC16646n nVar) {
        if (nVar != null) {
            this.f52280c = nVar;
            this.f52280c.m22070a(this);
            return;
        }
        throw new IllegalArgumentException("springLooper is required");
    }

    /* renamed from: a */
    public boolean m22155a() {
        return this.f52282e;
    }

    /* renamed from: b */
    public C16639i m22150b() {
        C16639i iVar = new C16639i(this);
        m22153a(iVar);
        return iVar;
    }

    /* renamed from: a */
    public C16639i m22151a(String str) {
        if (str != null) {
            return this.f52278a.get(str);
        }
        throw new IllegalArgumentException("id is required");
    }

    /* renamed from: c */
    public List<C16639i> m22145c() {
        List list;
        Collection<C16639i> values = this.f52278a.values();
        if (values instanceof List) {
            list = (List) values;
        } else {
            list = new ArrayList(values);
        }
        return Collections.unmodifiableList(list);
    }

    /* renamed from: a */
    void m22153a(C16639i iVar) {
        if (iVar == null) {
            throw new IllegalArgumentException("spring is required");
        } else if (!this.f52278a.containsKey(iVar.m22109b())) {
            this.f52278a.put(iVar.m22109b(), iVar);
        } else {
            throw new IllegalArgumentException("spring is already registered");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m22148b(C16639i iVar) {
        if (iVar != null) {
            this.f52279b.remove(iVar);
            this.f52278a.remove(iVar.m22109b());
            return;
        }
        throw new IllegalArgumentException("spring is required");
    }

    /* renamed from: a */
    void m22154a(double d) {
        for (C16639i iVar : this.f52279b) {
            if (iVar.m22090m()) {
                iVar.m22099f(d / 1000.0d);
            } else {
                this.f52279b.remove(iVar);
            }
        }
    }

    /* renamed from: b */
    public void m22149b(double d) {
        Iterator<AbstractC16648p> it2 = this.f52281d.iterator();
        while (it2.hasNext()) {
            it2.next().m22068a(this);
        }
        m22154a(d);
        if (this.f52279b.isEmpty()) {
            this.f52282e = true;
        }
        Iterator<AbstractC16648p> it3 = this.f52281d.iterator();
        while (it3.hasNext()) {
            it3.next().m22067b(this);
        }
        if (this.f52282e) {
            this.f52280c.mo22060c();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m22146b(String str) {
        C16639i iVar = this.f52278a.get(str);
        if (iVar != null) {
            this.f52279b.add(iVar);
            if (m22155a()) {
                this.f52282e = false;
                this.f52280c.mo22061b();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("springId " + str + " does not reference a registered spring");
    }

    /* renamed from: a */
    public void m22152a(AbstractC16648p pVar) {
        if (pVar != null) {
            this.f52281d.add(pVar);
            return;
        }
        throw new IllegalArgumentException("newListener is required");
    }

    /* renamed from: b */
    public void m22147b(AbstractC16648p pVar) {
        if (pVar != null) {
            this.f52281d.remove(pVar);
            return;
        }
        throw new IllegalArgumentException("listenerToRemove is required");
    }

    /* renamed from: d */
    public void m22144d() {
        this.f52281d.clear();
    }
}

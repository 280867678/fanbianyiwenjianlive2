package org.eclipse.jetty.util;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* renamed from: org.eclipse.jetty.util.d */
/* loaded from: classes.dex */
public class C20908d implements AbstractC20898c {

    /* renamed from: a */
    protected final Map<String, Object> f65119a;

    public C20908d() {
        this.f65119a = new HashMap();
    }

    public C20908d(Map<String, Object> map) {
        this.f65119a = map;
    }

    public C20908d(C20908d dVar) {
        this.f65119a = new HashMap(dVar.f65119a);
    }

    @Override // org.eclipse.jetty.util.AbstractC20898c
    /* renamed from: b */
    public void mo3381b(String str) {
        this.f65119a.remove(str);
    }

    @Override // org.eclipse.jetty.util.AbstractC20898c
    /* renamed from: a */
    public void mo3384a(String str, Object obj) {
        if (obj == null) {
            this.f65119a.remove(str);
        } else {
            this.f65119a.put(str, obj);
        }
    }

    @Override // org.eclipse.jetty.util.AbstractC20898c
    /* renamed from: a */
    public Object mo3385a(String str) {
        return this.f65119a.get(str);
    }

    @Override // org.eclipse.jetty.util.AbstractC20898c
    /* renamed from: c */
    public Enumeration<String> mo3379c() {
        return Collections.enumeration(this.f65119a.keySet());
    }

    /* renamed from: a */
    public Set<String> m3386a() {
        return this.f65119a.keySet();
    }

    /* renamed from: b */
    public Set<Map.Entry<String, Object>> m3382b() {
        return this.f65119a.entrySet();
    }

    /* renamed from: a */
    public static Enumeration<String> m3383a(AbstractC20898c cVar) {
        if (cVar instanceof C20908d) {
            return Collections.enumeration(((C20908d) cVar).f65119a.keySet());
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(Collections.list(cVar.mo3379c()));
        return Collections.enumeration(arrayList);
    }

    @Override // org.eclipse.jetty.util.AbstractC20898c
    /* renamed from: d */
    public void mo3378d() {
        this.f65119a.clear();
    }

    /* renamed from: e */
    public int m3377e() {
        return this.f65119a.size();
    }

    public String toString() {
        return this.f65119a.toString();
    }

    /* renamed from: f */
    public Set<String> m3376f() {
        return this.f65119a.keySet();
    }

    /* renamed from: b */
    public void m3380b(AbstractC20898c cVar) {
        Enumeration<String> c = cVar.mo3379c();
        while (c.hasMoreElements()) {
            String nextElement = c.nextElement();
            mo3384a(nextElement, cVar.mo3385a(nextElement));
        }
    }
}

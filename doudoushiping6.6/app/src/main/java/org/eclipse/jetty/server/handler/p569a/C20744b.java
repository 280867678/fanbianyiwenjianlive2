package org.eclipse.jetty.server.handler.p569a;

import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;
import org.eclipse.jetty.server.handler.C20751d;
import org.eclipse.jetty.util.AbstractC20898c;

/* renamed from: org.eclipse.jetty.server.handler.a.b */
/* loaded from: classes.dex */
public class C20744b extends C20743a {
    public C20744b(Object obj) {
        super(obj);
    }

    /* renamed from: c */
    public Map m4584c() {
        HashMap hashMap = new HashMap();
        AbstractC20898c h = ((C20751d) this._managed).m4467h();
        Enumeration<String> c = h.mo3379c();
        while (c.hasMoreElements()) {
            String nextElement = c.nextElement();
            hashMap.put(nextElement, h.mo3385a(nextElement));
        }
        return hashMap;
    }

    /* renamed from: a */
    public void m4586a(String str, Object obj) {
        ((C20751d) this._managed).m4467h().mo3384a(str, obj);
    }

    /* renamed from: a */
    public void m4585a(String str, String str2) {
        ((C20751d) this._managed).m4467h().mo3384a(str, str2);
    }

    /* renamed from: a */
    public void m4587a(String str) {
        ((C20751d) this._managed).m4467h().mo3381b(str);
    }
}

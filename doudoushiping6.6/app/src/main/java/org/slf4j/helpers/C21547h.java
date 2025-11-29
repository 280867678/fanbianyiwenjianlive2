package org.slf4j.helpers;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import org.slf4j.AbstractC21523a;
import org.slf4j.AbstractC21529c;
import org.slf4j.event.C21537d;

/* renamed from: org.slf4j.helpers.h */
/* loaded from: classes.dex */
public class C21547h implements AbstractC21523a {

    /* renamed from: a */
    boolean f66743a = false;

    /* renamed from: b */
    final Map<String, C21546g> f66744b = new HashMap();

    /* renamed from: c */
    final LinkedBlockingQueue<C21537d> f66745c = new LinkedBlockingQueue<>();

    @Override // org.slf4j.AbstractC21523a
    /* renamed from: a */
    public synchronized AbstractC21529c mo1013a(String str) {
        C21546g gVar;
        gVar = this.f66744b.get(str);
        if (gVar == null) {
            gVar = new C21546g(str, this.f66745c, this.f66743a);
            this.f66744b.put(str, gVar);
        }
        return gVar;
    }

    /* renamed from: a */
    public List<String> m1029a() {
        return new ArrayList(this.f66744b.keySet());
    }

    /* renamed from: b */
    public List<C21546g> m1028b() {
        return new ArrayList(this.f66744b.values());
    }

    /* renamed from: c */
    public LinkedBlockingQueue<C21537d> m1027c() {
        return this.f66745c;
    }

    /* renamed from: d */
    public void m1026d() {
        this.f66743a = true;
    }

    /* renamed from: e */
    public void m1025e() {
        this.f66744b.clear();
        this.f66745c.clear();
    }
}

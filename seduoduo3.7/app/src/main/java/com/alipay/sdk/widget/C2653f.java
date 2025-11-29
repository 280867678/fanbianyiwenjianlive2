package com.alipay.sdk.widget;

import java.util.Iterator;
import java.util.Stack;

/* renamed from: com.alipay.sdk.widget.f */
/* loaded from: classes.dex */
public class C2653f {

    /* renamed from: a */
    public Stack<C2643e> f9031a = new Stack<>();

    /* renamed from: a */
    public C2643e m35326a() {
        return this.f9031a.pop();
    }

    /* renamed from: b */
    public boolean m35324b() {
        return this.f9031a.isEmpty();
    }

    /* renamed from: c */
    public void m35323c() {
        if (!m35324b()) {
            Iterator<C2643e> it = this.f9031a.iterator();
            while (it.hasNext()) {
                it.next().m35353a();
            }
            this.f9031a.clear();
        }
    }

    /* renamed from: a */
    public void m35325a(C2643e eVar) {
        this.f9031a.push(eVar);
    }
}

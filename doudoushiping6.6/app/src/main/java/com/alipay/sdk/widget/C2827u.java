package com.alipay.sdk.widget;

import java.util.Iterator;
import java.util.Stack;

/* renamed from: com.alipay.sdk.widget.u */
/* loaded from: classes2.dex */
public class C2827u {

    /* renamed from: a */
    private Stack<C2819p> f5859a = new Stack<>();

    /* renamed from: a */
    public C2819p m66445a() {
        return this.f5859a.pop();
    }

    /* renamed from: a */
    public void m66444a(C2819p pVar) {
        this.f5859a.push(pVar);
    }

    /* renamed from: b */
    public boolean m66443b() {
        return this.f5859a.isEmpty();
    }

    /* renamed from: c */
    public void m66442c() {
        if (!m66443b()) {
            Iterator<C2819p> it2 = this.f5859a.iterator();
            while (it2.hasNext()) {
                it2.next().m66468a();
            }
            this.f5859a.clear();
        }
    }
}

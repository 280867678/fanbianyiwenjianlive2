package com.alipay.sdk.widget;

import java.util.Iterator;
import java.util.Stack;

/* renamed from: com.alipay.sdk.widget.u */
public class C1026u {

    /* renamed from: a */
    private Stack<C1018p> f1131a = new Stack<>();

    /* renamed from: a */
    public C1018p mo12795a() {
        return this.f1131a.pop();
    }

    /* renamed from: a */
    public void mo12796a(C1018p pVar) {
        this.f1131a.push(pVar);
    }

    /* renamed from: b */
    public boolean mo12797b() {
        return this.f1131a.isEmpty();
    }

    /* renamed from: c */
    public void mo12798c() {
        if (!mo12797b()) {
            Iterator<C1018p> it = this.f1131a.iterator();
            while (it.hasNext()) {
                it.next().mo12773a();
            }
            this.f1131a.clear();
        }
    }
}

package com.alipay.sdk.widget;

import java.util.Iterator;
import java.util.Stack;

/* renamed from: com.alipay.sdk.widget.u */
/* loaded from: classes.dex */
public class C1080u {

    /* renamed from: a */
    private Stack<C1072p> f744a = new Stack<>();

    /* renamed from: a */
    public C1072p m2023a() {
        return this.f744a.pop();
    }

    /* renamed from: a */
    public void m2022a(C1072p pVar) {
        this.f744a.push(pVar);
    }

    /* renamed from: b */
    public boolean m2021b() {
        return this.f744a.isEmpty();
    }

    /* renamed from: c */
    public void m2020c() {
        if (!m2021b()) {
            Iterator<C1072p> it2 = this.f744a.iterator();
            while (it2.hasNext()) {
                it2.next().m2046a();
            }
            this.f744a.clear();
        }
    }
}

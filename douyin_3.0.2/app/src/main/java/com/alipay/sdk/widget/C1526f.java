package com.alipay.sdk.widget;

import java.util.Iterator;
import java.util.Stack;

/* renamed from: com.alipay.sdk.widget.f */
/* loaded from: classes.dex */
class C1526f {

    /* renamed from: a */
    private Stack<C1516e> f10109a = new Stack<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public C1516e m28543a() {
        return this.f10109a.pop();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m28542a(C1516e eVar) {
        this.f10109a.push(eVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public boolean m28541b() {
        return this.f10109a.isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m28540c() {
        if (!m28541b()) {
            Iterator<C1516e> it = this.f10109a.iterator();
            while (it.hasNext()) {
                it.next().m28570a();
            }
            this.f10109a.clear();
        }
    }
}

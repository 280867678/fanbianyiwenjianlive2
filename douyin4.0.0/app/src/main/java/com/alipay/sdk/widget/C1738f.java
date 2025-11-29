package com.alipay.sdk.widget;

import java.util.Iterator;
import java.util.Stack;

/* renamed from: com.alipay.sdk.widget.f */
/* loaded from: classes.dex */
class C1738f {

    /* renamed from: a */
    private Stack<C1728e> f11639a = new Stack<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public C1728e m32387a() {
        return this.f11639a.pop();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m32386a(C1728e eVar) {
        this.f11639a.push(eVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public boolean m32385b() {
        return this.f11639a.isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m32384c() {
        if (!m32385b()) {
            Iterator<C1728e> it = this.f11639a.iterator();
            while (it.hasNext()) {
                it.next().m32414a();
            }
            this.f11639a.clear();
        }
    }
}

package com.alipay.sdk.widget;

import java.util.Iterator;
import java.util.Stack;

/* loaded from: classes.dex */
class f {

    /* renamed from: a  reason: collision with root package name */
    private Stack<e> f3228a = new Stack<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    public e a() {
        return this.f3228a.pop();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean b() {
        return this.f3228a.isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c() {
        if (!b()) {
            Iterator<e> it = this.f3228a.iterator();
            while (it.hasNext()) {
                it.next().a();
            }
            this.f3228a.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(e eVar) {
        this.f3228a.push(eVar);
    }
}

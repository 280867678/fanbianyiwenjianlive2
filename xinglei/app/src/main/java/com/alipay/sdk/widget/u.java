package com.alipay.sdk.widget;

import java.util.Iterator;
import java.util.Stack;

/* loaded from: classes.dex */
public class u {
    private Stack<p> a = new Stack<>();

    public p a() {
        return this.a.pop();
    }

    public void a(p pVar) {
        this.a.push(pVar);
    }

    public boolean b() {
        return this.a.isEmpty();
    }

    public void c() {
        if (!b()) {
            Iterator<p> it2 = this.a.iterator();
            while (it2.hasNext()) {
                it2.next().a();
            }
            this.a.clear();
        }
    }
}

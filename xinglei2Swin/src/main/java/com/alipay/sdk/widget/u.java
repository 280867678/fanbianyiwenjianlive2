package com.alipay.sdk.widget;

import java.util.Iterator;
import java.util.Stack;

public class u {
    private Stack<p> a = new Stack();

    public p a() {
        return (p) this.a.pop();
    }

    public void a(p pVar) {
        this.a.push(pVar);
    }

    public boolean b() {
        return this.a.isEmpty();
    }

    public void c() {
        if (!b()) {
            Iterator it = this.a.iterator();
            while (it.hasNext()) {
                ((p) it.next()).a();
            }
            this.a.clear();
        }
    }
}

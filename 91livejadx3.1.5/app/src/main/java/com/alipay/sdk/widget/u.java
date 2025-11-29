package com.alipay.sdk.widget;

import java.util.Iterator;
import java.util.Stack;

/* loaded from: classes2.dex */
public class u {

    /* renamed from: a  reason: collision with root package name */
    private Stack<p> f416a = new Stack<>();

    public p a() {
        return this.f416a.pop();
    }

    public void a(p pVar) {
        this.f416a.push(pVar);
    }

    public boolean b() {
        return this.f416a.isEmpty();
    }

    public void c() {
        if (!b()) {
            Iterator<p> it2 = this.f416a.iterator();
            while (it2.hasNext()) {
                it2.next().a();
            }
            this.f416a.clear();
        }
    }
}

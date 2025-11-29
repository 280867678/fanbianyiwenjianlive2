package org.eclipse.jetty.servlet.p570a;

import org.eclipse.jetty.jmx.ObjectMBean;
import org.eclipse.jetty.servlet.C20844g;

/* renamed from: org.eclipse.jetty.servlet.a.c */
/* loaded from: classes.dex */
public class C20823c extends ObjectMBean {
    public C20823c(Object obj) {
        super(obj);
    }

    /* renamed from: a */
    public String m3893a() {
        String b;
        return (this._managed == null || !(this._managed instanceof C20844g) || (b = ((C20844g) this._managed).m3656b()) == null) ? C20823c.super.getObjectNameBasis() : b;
    }
}

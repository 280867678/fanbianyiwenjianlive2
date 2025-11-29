package org.eclipse.jetty.servlet.p570a;

import org.eclipse.jetty.jmx.ObjectMBean;
import org.eclipse.jetty.servlet.Holder;

/* renamed from: org.eclipse.jetty.servlet.a.b */
/* loaded from: classes.dex */
public class C20822b extends ObjectMBean {
    public C20822b(Object obj) {
        super(obj);
    }

    /* renamed from: a */
    public String m3894a() {
        String b;
        return (this._managed == null || !(this._managed instanceof Holder) || (b = ((Holder) this._managed).m3925b()) == null) ? C20822b.super.getObjectNameBasis() : b;
    }
}

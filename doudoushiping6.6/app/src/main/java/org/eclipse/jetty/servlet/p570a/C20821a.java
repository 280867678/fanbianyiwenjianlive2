package org.eclipse.jetty.servlet.p570a;

import org.eclipse.jetty.jmx.ObjectMBean;
import org.eclipse.jetty.servlet.C20829c;

/* renamed from: org.eclipse.jetty.servlet.a.a */
/* loaded from: classes.dex */
public class C20821a extends ObjectMBean {
    public C20821a(Object obj) {
        super(obj);
    }

    public String a() {
        String a;
        return (this._managed == null || !(this._managed instanceof C20829c) || (a = ((C20829c) this._managed).m3880a()) == null) ? C20821a.super.getObjectNameBasis() : a;
    }
}

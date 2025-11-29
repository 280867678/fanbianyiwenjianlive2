package org.eclipse.jetty.server.p564b;

import org.eclipse.jetty.jmx.ObjectMBean;
import org.eclipse.jetty.server.AbstractC20789k;
import org.eclipse.jetty.server.C20810w;
import org.eclipse.jetty.server.handler.C20751d;

/* renamed from: org.eclipse.jetty.server.b.a */
/* loaded from: classes.dex */
public class C20680a extends ObjectMBean {

    /* renamed from: a */
    private final long f64257a = System.currentTimeMillis();

    /* renamed from: b */
    private final C20810w f64258b;

    public C20680a(Object obj) {
        super(obj);
        this.f64258b = (C20810w) obj;
    }

    /* renamed from: a */
    public AbstractC20789k[] m5030a() {
        return this.f64258b.mo4258a(C20751d.class);
    }

    /* renamed from: b */
    public long m5027b() {
        return this.f64257a;
    }
}

package org.eclipse.jetty.servlet.p571b;

import java.beans.Introspector;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;

/* renamed from: org.eclipse.jetty.servlet.b.b */
/* loaded from: classes.dex */
public class C20828b implements ServletContextListener {
    @Override // javax.servlet.ServletContextListener
    /* renamed from: a */
    public void mo3884a(ServletContextEvent servletContextEvent) {
    }

    @Override // javax.servlet.ServletContextListener
    /* renamed from: b */
    public void mo3881b(ServletContextEvent servletContextEvent) {
        Introspector.flushCaches();
    }
}

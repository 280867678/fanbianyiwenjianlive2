package org.eclipse.jetty.server.handler;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.eclipse.jetty.server.AbstractC20789k;
import org.eclipse.jetty.server.C20801s;

/* renamed from: org.eclipse.jetty.server.handler.k */
/* loaded from: classes.dex */
public class C20768k extends C20766j {
    @Override // org.eclipse.jetty.server.handler.C20766j, org.eclipse.jetty.server.AbstractC20789k
    /* renamed from: a */
    public void mo3899a(String str, C20801s sVar, HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws IOException, ServletException {
        AbstractC20789k[] p = mo4256p();
        if (p != null && isStarted()) {
            for (AbstractC20789k kVar : p) {
                kVar.mo3899a(str, sVar, httpServletRequest, httpServletResponse);
                if (sVar.m4149as()) {
                    return;
                }
            }
        }
    }
}

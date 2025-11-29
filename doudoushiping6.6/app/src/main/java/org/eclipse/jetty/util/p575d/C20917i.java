package org.eclipse.jetty.util.p575d;

/* renamed from: org.eclipse.jetty.util.d.i */
/* loaded from: classes.dex */
public class C20917i extends AbstractC20910b {
    @Override // org.eclipse.jetty.util.p575d.AbstractC20910b
    /* renamed from: a */
    public void mo3375a(ClassLoader classLoader) {
        try {
            Class.forName("javax.security.auth.login.Configuration", true, classLoader);
        } catch (ClassNotFoundException e) {
            f65120a.mo3407a(e);
        }
    }
}

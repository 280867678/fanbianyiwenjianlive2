package org.eclipse.jetty.util.p575d;

/* renamed from: org.eclipse.jetty.util.d.h */
/* loaded from: classes.dex */
public class C20916h extends AbstractC20910b {
    @Override // org.eclipse.jetty.util.p575d.AbstractC20910b
    /* renamed from: a */
    public void mo3375a(ClassLoader classLoader) {
        try {
            Class.forName("com.sun.jndi.LdapPoolManager", true, classLoader);
        } catch (ClassNotFoundException e) {
            f65120a.mo3390d(e);
        }
    }
}

package org.eclipse.jetty.util.p575d;

/* renamed from: org.eclipse.jetty.util.d.g */
/* loaded from: classes.dex */
public class C20915g extends AbstractC20910b {
    @Override // org.eclipse.jetty.util.p575d.AbstractC20910b
    /* renamed from: a */
    public void mo3375a(ClassLoader classLoader) {
        try {
            Class.forName("sun.java2d.Disposer", true, classLoader);
        } catch (ClassNotFoundException e) {
            f65120a.mo3390d(e);
        }
    }
}

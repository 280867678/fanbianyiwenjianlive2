package org.eclipse.jetty.util.p575d;

/* renamed from: org.eclipse.jetty.util.d.f */
/* loaded from: classes.dex */
public class C20914f extends AbstractC20910b {
    @Override // org.eclipse.jetty.util.p575d.AbstractC20910b
    /* renamed from: a */
    public void mo3375a(ClassLoader classLoader) {
        try {
            Class.forName("sun.misc.GC").getMethod("requestLatency", Long.TYPE).invoke(null, 9223372036854775806L);
        } catch (ClassNotFoundException e) {
            f65120a.mo3390d(e);
        } catch (Exception e2) {
            f65120a.mo3407a(e2);
        }
    }
}

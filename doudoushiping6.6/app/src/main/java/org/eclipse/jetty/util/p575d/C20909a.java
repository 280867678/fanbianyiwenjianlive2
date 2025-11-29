package org.eclipse.jetty.util.p575d;

import java.awt.Toolkit;
import org.eclipse.jetty.util.p574c.AbstractC20904e;

/* renamed from: org.eclipse.jetty.util.d.a */
/* loaded from: classes.dex */
public class C20909a extends AbstractC20910b {
    @Override // org.eclipse.jetty.util.p575d.AbstractC20910b
    /* renamed from: a */
    public void mo3375a(ClassLoader classLoader) {
        AbstractC20904e eVar = f65120a;
        eVar.mo3394c("Pinning classloader for java.awt.EventQueue using " + classLoader, new Object[0]);
        Toolkit.getDefaultToolkit();
    }
}

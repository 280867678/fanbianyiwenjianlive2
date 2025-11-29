package org.eclipse.jetty.util.p575d;

import javax.imageio.ImageIO;
import org.eclipse.jetty.util.p574c.AbstractC20904e;

/* renamed from: org.eclipse.jetty.util.d.c */
/* loaded from: classes.dex */
public class C20911c extends AbstractC20910b {
    @Override // org.eclipse.jetty.util.p575d.AbstractC20910b
    /* renamed from: a */
    public void mo3375a(ClassLoader classLoader) {
        AbstractC20904e eVar = f65120a;
        eVar.mo3394c("Pinning classloader for AppContext.getContext() with " + classLoader, new Object[0]);
        ImageIO.getUseCache();
    }
}

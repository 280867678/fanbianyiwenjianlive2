package org.eclipse.jetty.util.p575d;

import org.eclipse.jetty.util.p573b.AbstractC20884a;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;

/* renamed from: org.eclipse.jetty.util.d.b */
/* loaded from: classes.dex */
public abstract class AbstractC20910b extends AbstractC20884a {

    /* renamed from: a */
    protected static final AbstractC20904e f65120a = C20902d.m3444a(AbstractC20910b.class);

    /* renamed from: a */
    public abstract void mo3375a(ClassLoader classLoader);

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.eclipse.jetty.util.p573b.AbstractC20884a
    public void doStart() throws Exception {
        ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
        try {
            Thread.currentThread().setContextClassLoader(getClass().getClassLoader());
            mo3375a(getClass().getClassLoader());
            super.doStart();
        } finally {
            Thread.currentThread().setContextClassLoader(contextClassLoader);
        }
    }
}

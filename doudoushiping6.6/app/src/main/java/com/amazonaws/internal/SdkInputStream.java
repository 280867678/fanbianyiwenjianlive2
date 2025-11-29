package com.amazonaws.internal;

import com.amazonaws.AbortedException;
import com.amazonaws.logging.LogFactory;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes2.dex */
public abstract class SdkInputStream extends InputStream implements MetricAware {
    /* renamed from: a */
    protected abstract InputStream mo63227a();

    /* renamed from: f */
    protected void m65897f() throws IOException {
    }

    @Override // com.amazonaws.internal.MetricAware
    @Deprecated
    /* renamed from: d */
    public final boolean mo65812d() {
        InputStream a = mo63227a();
        if (a instanceof MetricAware) {
            return ((MetricAware) a).mo65812d();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: e */
    public final void m65898e() {
        if (Thread.interrupted()) {
            try {
                m65897f();
            } catch (IOException e) {
                LogFactory.m65837a(getClass()).mo65849b("FYI", e);
            }
            throw new AbortedException();
        }
    }
}

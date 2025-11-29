package com.amazonaws.internal;

import com.amazonaws.AbortedException;
import com.amazonaws.logging.LogFactory;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes.dex */
public abstract class SdkInputStream extends InputStream implements MetricAware {
    @Override // com.amazonaws.internal.MetricAware
    @Deprecated
    public final boolean n() {
        InputStream q2 = q();
        if (q2 instanceof MetricAware) {
            return ((MetricAware) q2).n();
        }
        return false;
    }

    protected void o() throws IOException {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void p() {
        if (Thread.interrupted()) {
            try {
                o();
            } catch (IOException e) {
                LogFactory.a(getClass()).a("FYI", e);
            }
            throw new AbortedException();
        }
    }

    protected abstract InputStream q();
}

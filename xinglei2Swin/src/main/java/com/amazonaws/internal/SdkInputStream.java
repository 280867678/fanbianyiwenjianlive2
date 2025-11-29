package com.amazonaws.internal;

import com.amazonaws.AbortedException;
import com.amazonaws.logging.LogFactory;
import java.io.IOException;
import java.io.InputStream;

public abstract class SdkInputStream extends InputStream implements MetricAware {
    protected void abort() throws IOException {
    }

    protected abstract InputStream getWrappedInputStream();

    @Deprecated
    public final boolean isMetricActivated() {
        InputStream wrappedInputStream = getWrappedInputStream();
        return wrappedInputStream instanceof MetricAware ? ((MetricAware) wrappedInputStream).isMetricActivated() : false;
    }

    protected final void abortIfNeeded() {
        if (Thread.interrupted()) {
            try {
                abort();
            } catch (Throwable e) {
                LogFactory.getLog(getClass()).debug("FYI", e);
            }
            throw new AbortedException();
        }
    }
}

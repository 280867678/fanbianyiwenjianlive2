package org.greenrobot.eventbus.util;

public class ThrowableFailureEvent implements HasExecutionScope {
    protected final Throwable throwable;

    public Object getExecutionScope() {
        throw null;
    }
}

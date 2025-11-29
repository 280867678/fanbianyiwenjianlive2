package org.greenrobot.eventbus.util;

import android.os.Bundle;

public abstract class ErrorDialogFragmentFactory<T> {
    protected final ErrorDialogConfig config;

    /* access modifiers changed from: protected */
    public abstract T prepareErrorFragment(ThrowableFailureEvent throwableFailureEvent, boolean z, Bundle bundle);
}

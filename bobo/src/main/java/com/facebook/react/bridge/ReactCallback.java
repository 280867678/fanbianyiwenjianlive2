package com.facebook.react.bridge;

import com.facebook.proguard.annotations.DoNotStrip;

/* access modifiers changed from: package-private */
@DoNotStrip
public interface ReactCallback {
    @DoNotStrip
    void decrementPendingJSCalls();

    @DoNotStrip
    void incrementPendingJSCalls();

    @DoNotStrip
    void onBatchComplete();
}

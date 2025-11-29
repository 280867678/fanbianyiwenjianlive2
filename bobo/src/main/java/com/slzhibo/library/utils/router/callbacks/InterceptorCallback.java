package com.slzhibo.library.utils.router.callbacks;

import android.content.Intent;

public interface InterceptorCallback {
    void onContinue(Intent intent);

    void onInterrupt(Throwable th);
}

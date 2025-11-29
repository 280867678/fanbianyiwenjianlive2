package com.slzhibo.library.utils;

import com.slzhibo.library.utils.CountDownUtils.OnCountDownListener;
import io.reactivex.functions.Action;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$CountDownUtils$QErepro8qo1nG2iFD0FX6tJBXXc implements Action {
    private final /* synthetic */ OnCountDownListener f$0;

    public /* synthetic */ -$$Lambda$CountDownUtils$QErepro8qo1nG2iFD0FX6tJBXXc(OnCountDownListener onCountDownListener) {
        this.f$0 = onCountDownListener;
    }

    public final void run() {
        this.f$0.onFinish();
    }
}

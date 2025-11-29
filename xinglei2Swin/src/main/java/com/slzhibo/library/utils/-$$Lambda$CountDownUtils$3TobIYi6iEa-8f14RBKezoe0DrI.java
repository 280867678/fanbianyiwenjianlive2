package com.slzhibo.library.utils;

import com.slzhibo.library.utils.CountDownUtils.OnCountDownListener;
import io.reactivex.functions.Consumer;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$CountDownUtils$3TobIYi6iEa-8f14RBKezoe0DrI implements Consumer {
    private final /* synthetic */ OnCountDownListener f$0;
    private final /* synthetic */ long f$1;

    public /* synthetic */ -$$Lambda$CountDownUtils$3TobIYi6iEa-8f14RBKezoe0DrI(OnCountDownListener onCountDownListener, long j) {
        this.f$0 = onCountDownListener;
        this.f$1 = j;
    }

    public final void accept(Object obj) {
        this.f$0.onTick(Long.valueOf(this.f$1 - ((Long) obj).longValue()));
    }
}

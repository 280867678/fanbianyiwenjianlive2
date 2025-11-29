package com.slzhibo.library.utils;

import com.slzhibo.library.utils.CountDownUtils.OnCountDownListener;
import io.reactivex.functions.Consumer;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$CountDownUtils$fziDGvkGHM6MJuVonIQhPGKmOzg implements Consumer {
    private final /* synthetic */ OnCountDownListener f$0;

    public /* synthetic */ -$$Lambda$CountDownUtils$fziDGvkGHM6MJuVonIQhPGKmOzg(OnCountDownListener onCountDownListener) {
        this.f$0 = onCountDownListener;
    }

    public final void accept(Object obj) {
        this.f$0.onStart();
    }
}

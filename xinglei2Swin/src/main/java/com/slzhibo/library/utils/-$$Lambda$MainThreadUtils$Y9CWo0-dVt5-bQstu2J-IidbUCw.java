package com.slzhibo.library.utils;

import com.slzhibo.library.utils.MainThreadUtils.Action;
import io.reactivex.functions.Consumer;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$MainThreadUtils$Y9CWo0-dVt5-bQstu2J-IidbUCw implements Consumer {
    private final /* synthetic */ Action f$0;

    public /* synthetic */ -$$Lambda$MainThreadUtils$Y9CWo0-dVt5-bQstu2J-IidbUCw(Action action) {
        this.f$0 = action;
    }

    public final void accept(Object obj) {
        MainThreadUtils.lambda$executeOnMainThread$0(this.f$0, (Boolean) obj);
    }
}

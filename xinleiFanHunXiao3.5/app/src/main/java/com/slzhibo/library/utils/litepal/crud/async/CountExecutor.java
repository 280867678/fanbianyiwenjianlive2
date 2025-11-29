package com.slzhibo.library.utils.litepal.crud.async;

import com.slzhibo.library.utils.litepal.crud.callback.CountCallback;

/* loaded from: classes6.dex */
public class CountExecutor extends AsyncExecutor {

    /* renamed from: cb */
    private CountCallback f3215cb;

    public void listen(CountCallback countCallback) {
        this.f3215cb = countCallback;
        execute();
    }

    public CountCallback getListener() {
        return this.f3215cb;
    }
}

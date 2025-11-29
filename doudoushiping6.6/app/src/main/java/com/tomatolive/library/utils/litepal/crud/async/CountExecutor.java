package com.tomatolive.library.utils.litepal.crud.async;

import com.tomatolive.library.utils.litepal.crud.callback.CountCallback;

/* loaded from: classes3.dex */
public class CountExecutor extends AsyncExecutor {

    /* renamed from: cb */
    private CountCallback f49034cb;

    public void listen(CountCallback countCallback) {
        this.f49034cb = countCallback;
        execute();
    }

    public CountCallback getListener() {
        return this.f49034cb;
    }
}

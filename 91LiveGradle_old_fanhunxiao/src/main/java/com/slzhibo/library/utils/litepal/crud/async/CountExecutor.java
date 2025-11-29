package com.slzhibo.library.utils.litepal.crud.async;

import com.slzhibo.library.utils.litepal.crud.callback.CountCallback;

public class CountExecutor extends AsyncExecutor {

    /* renamed from: cb */
    private CountCallback f1985cb;

    public void listen(CountCallback countCallback) {
        this.f1985cb = countCallback;
        execute();
    }

    public CountCallback getListener() {
        return this.f1985cb;
    }
}

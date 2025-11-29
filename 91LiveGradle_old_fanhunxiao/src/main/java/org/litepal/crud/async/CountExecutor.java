package org.litepal.crud.async;

import org.litepal.crud.callback.CountCallback;

public class CountExecutor extends AsyncExecutor {

    /* renamed from: cb */
    private CountCallback f3053cb;

    public void listen(CountCallback countCallback) {
        this.f3053cb = countCallback;
        execute();
    }

    public CountCallback getListener() {
        return this.f3053cb;
    }
}

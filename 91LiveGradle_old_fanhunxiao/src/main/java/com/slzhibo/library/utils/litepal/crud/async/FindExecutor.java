package com.slzhibo.library.utils.litepal.crud.async;

import com.slzhibo.library.utils.litepal.crud.callback.FindCallback;

public class FindExecutor<T> extends AsyncExecutor {

    /* renamed from: cb */
    private FindCallback<T> f1986cb;

    public void listen(FindCallback<T> findCallback) {
        this.f1986cb = findCallback;
        execute();
    }

    public FindCallback<T> getListener() {
        return this.f1986cb;
    }
}

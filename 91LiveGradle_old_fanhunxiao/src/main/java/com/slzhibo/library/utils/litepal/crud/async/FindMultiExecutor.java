package com.slzhibo.library.utils.litepal.crud.async;

import com.slzhibo.library.utils.litepal.crud.callback.FindMultiCallback;

public class FindMultiExecutor<T> extends AsyncExecutor {

    /* renamed from: cb */
    private FindMultiCallback<T> f1987cb;

    public void listen(FindMultiCallback<T> findMultiCallback) {
        this.f1987cb = findMultiCallback;
        execute();
    }

    public FindMultiCallback<T> getListener() {
        return this.f1987cb;
    }
}

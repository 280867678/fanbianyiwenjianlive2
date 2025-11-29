package com.tomatolive.library.utils.litepal.crud.async;

import com.tomatolive.library.utils.litepal.crud.callback.FindCallback;

/* loaded from: classes2.dex */
public class FindExecutor<T> extends AsyncExecutor {
    private FindCallback<T> cb;

    public FindCallback<T> getListener() {
        return this.cb;
    }

    public void listen(FindCallback<T> findCallback) {
        this.cb = findCallback;
        execute();
    }
}

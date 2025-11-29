package com.tomatolive.library.utils.litepal.crud.async;

import com.tomatolive.library.utils.litepal.crud.callback.FindCallback;

/* loaded from: classes3.dex */
public class FindExecutor<T> extends AsyncExecutor {

    /* renamed from: cb */
    private FindCallback<T> f49035cb;

    public void listen(FindCallback<T> findCallback) {
        this.f49035cb = findCallback;
        execute();
    }

    public FindCallback<T> getListener() {
        return this.f49035cb;
    }
}

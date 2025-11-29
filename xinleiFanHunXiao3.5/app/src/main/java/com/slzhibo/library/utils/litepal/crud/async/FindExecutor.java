package com.slzhibo.library.utils.litepal.crud.async;

import com.slzhibo.library.utils.litepal.crud.callback.FindCallback;

/* loaded from: classes6.dex */
public class FindExecutor<T> extends AsyncExecutor {

    /* renamed from: cb */
    private FindCallback<T> f3216cb;

    public void listen(FindCallback<T> findCallback) {
        this.f3216cb = findCallback;
        execute();
    }

    public FindCallback<T> getListener() {
        return this.f3216cb;
    }
}

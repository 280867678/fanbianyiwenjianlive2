package com.slzhibo.library.utils.litepal.crud.async;

import com.slzhibo.library.utils.litepal.crud.callback.FindMultiCallback;

/* loaded from: classes6.dex */
public class FindMultiExecutor<T> extends AsyncExecutor {

    /* renamed from: cb */
    private FindMultiCallback<T> f3217cb;

    public void listen(FindMultiCallback<T> findMultiCallback) {
        this.f3217cb = findMultiCallback;
        execute();
    }

    public FindMultiCallback<T> getListener() {
        return this.f3217cb;
    }
}

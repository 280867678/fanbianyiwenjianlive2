package com.tomatolive.library.utils.litepal.crud.async;

import com.tomatolive.library.utils.litepal.crud.callback.FindMultiCallback;

/* loaded from: classes3.dex */
public class FindMultiExecutor<T> extends AsyncExecutor {

    /* renamed from: cb */
    private FindMultiCallback<T> f49036cb;

    public void listen(FindMultiCallback<T> findMultiCallback) {
        this.f49036cb = findMultiCallback;
        execute();
    }

    public FindMultiCallback<T> getListener() {
        return this.f49036cb;
    }
}

package com.tomatolive.library.utils.litepal.crud.async;

import com.tomatolive.library.utils.litepal.crud.callback.UpdateOrDeleteCallback;

/* loaded from: classes3.dex */
public class UpdateOrDeleteExecutor extends AsyncExecutor {

    /* renamed from: cb */
    private UpdateOrDeleteCallback f49038cb;

    public void listen(UpdateOrDeleteCallback updateOrDeleteCallback) {
        this.f49038cb = updateOrDeleteCallback;
        execute();
    }

    public UpdateOrDeleteCallback getListener() {
        return this.f49038cb;
    }
}

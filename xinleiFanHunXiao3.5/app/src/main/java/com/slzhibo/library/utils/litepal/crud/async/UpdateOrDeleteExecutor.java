package com.slzhibo.library.utils.litepal.crud.async;

import com.slzhibo.library.utils.litepal.crud.callback.UpdateOrDeleteCallback;

/* loaded from: classes6.dex */
public class UpdateOrDeleteExecutor extends AsyncExecutor {

    /* renamed from: cb */
    private UpdateOrDeleteCallback f3219cb;

    public void listen(UpdateOrDeleteCallback updateOrDeleteCallback) {
        this.f3219cb = updateOrDeleteCallback;
        execute();
    }

    public UpdateOrDeleteCallback getListener() {
        return this.f3219cb;
    }
}

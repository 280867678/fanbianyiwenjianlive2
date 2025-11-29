package com.slzhibo.library.utils.litepal.crud.async;

import com.slzhibo.library.utils.litepal.crud.callback.UpdateOrDeleteCallback;

public class UpdateOrDeleteExecutor extends AsyncExecutor {

    /* renamed from: cb */
    private UpdateOrDeleteCallback f1989cb;

    public void listen(UpdateOrDeleteCallback updateOrDeleteCallback) {
        this.f1989cb = updateOrDeleteCallback;
        execute();
    }

    public UpdateOrDeleteCallback getListener() {
        return this.f1989cb;
    }
}

package org.litepal.crud.async;

import org.litepal.crud.callback.UpdateOrDeleteCallback;

public class UpdateOrDeleteExecutor extends AsyncExecutor {

    /* renamed from: cb */
    private UpdateOrDeleteCallback f3057cb;

    public void listen(UpdateOrDeleteCallback updateOrDeleteCallback) {
        this.f3057cb = updateOrDeleteCallback;
        execute();
    }

    public UpdateOrDeleteCallback getListener() {
        return this.f3057cb;
    }
}

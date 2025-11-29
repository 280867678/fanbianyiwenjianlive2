package com.slzhibo.library.utils.litepal.crud.async;

import com.slzhibo.library.utils.litepal.crud.callback.SaveCallback;

public class SaveExecutor extends AsyncExecutor {

    /* renamed from: cb */
    private SaveCallback f1988cb;

    public void listen(SaveCallback saveCallback) {
        this.f1988cb = saveCallback;
        execute();
    }

    public SaveCallback getListener() {
        return this.f1988cb;
    }
}

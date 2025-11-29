package org.litepal.crud.async;

import org.litepal.crud.callback.SaveCallback;

public class SaveExecutor extends AsyncExecutor {

    /* renamed from: cb */
    private SaveCallback f3056cb;

    public void listen(SaveCallback saveCallback) {
        this.f3056cb = saveCallback;
        execute();
    }

    public SaveCallback getListener() {
        return this.f3056cb;
    }
}

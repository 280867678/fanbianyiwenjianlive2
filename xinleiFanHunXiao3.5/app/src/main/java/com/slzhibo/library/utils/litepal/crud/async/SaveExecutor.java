package com.slzhibo.library.utils.litepal.crud.async;

import com.slzhibo.library.utils.litepal.crud.callback.SaveCallback;

/* loaded from: classes6.dex */
public class SaveExecutor extends AsyncExecutor {

    /* renamed from: cb */
    private SaveCallback f3218cb;

    public void listen(SaveCallback saveCallback) {
        this.f3218cb = saveCallback;
        execute();
    }

    public SaveCallback getListener() {
        return this.f3218cb;
    }
}

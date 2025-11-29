package com.tomatolive.library.utils.litepal.crud.async;

import com.tomatolive.library.utils.litepal.crud.callback.SaveCallback;

/* loaded from: classes3.dex */
public class SaveExecutor extends AsyncExecutor {

    /* renamed from: cb */
    private SaveCallback f49037cb;

    public void listen(SaveCallback saveCallback) {
        this.f49037cb = saveCallback;
        execute();
    }

    public SaveCallback getListener() {
        return this.f49037cb;
    }
}

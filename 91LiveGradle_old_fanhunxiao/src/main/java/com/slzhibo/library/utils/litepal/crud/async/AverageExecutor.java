package com.slzhibo.library.utils.litepal.crud.async;

import com.slzhibo.library.utils.litepal.crud.callback.AverageCallback;

public class AverageExecutor extends AsyncExecutor {

    /* renamed from: cb */
    private AverageCallback f1984cb;

    public void listen(AverageCallback averageCallback) {
        this.f1984cb = averageCallback;
        execute();
    }

    public AverageCallback getListener() {
        return this.f1984cb;
    }
}

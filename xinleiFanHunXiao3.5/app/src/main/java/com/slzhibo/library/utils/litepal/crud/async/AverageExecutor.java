package com.slzhibo.library.utils.litepal.crud.async;

import com.slzhibo.library.utils.litepal.crud.callback.AverageCallback;

/* loaded from: classes6.dex */
public class AverageExecutor extends AsyncExecutor {

    /* renamed from: cb */
    private AverageCallback f3214cb;

    public void listen(AverageCallback averageCallback) {
        this.f3214cb = averageCallback;
        execute();
    }

    public AverageCallback getListener() {
        return this.f3214cb;
    }
}

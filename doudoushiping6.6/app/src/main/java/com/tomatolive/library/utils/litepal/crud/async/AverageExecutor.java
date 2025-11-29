package com.tomatolive.library.utils.litepal.crud.async;

import com.tomatolive.library.utils.litepal.crud.callback.AverageCallback;

/* loaded from: classes3.dex */
public class AverageExecutor extends AsyncExecutor {

    /* renamed from: cb */
    private AverageCallback f49033cb;

    public void listen(AverageCallback averageCallback) {
        this.f49033cb = averageCallback;
        execute();
    }

    public AverageCallback getListener() {
        return this.f49033cb;
    }
}

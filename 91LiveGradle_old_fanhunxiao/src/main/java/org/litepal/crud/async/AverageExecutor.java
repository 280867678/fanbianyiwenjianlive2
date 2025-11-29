package org.litepal.crud.async;

import org.litepal.crud.callback.AverageCallback;

public class AverageExecutor extends AsyncExecutor {

    /* renamed from: cb */
    private AverageCallback f3052cb;

    public void listen(AverageCallback averageCallback) {
        this.f3052cb = averageCallback;
        execute();
    }

    public AverageCallback getListener() {
        return this.f3052cb;
    }
}

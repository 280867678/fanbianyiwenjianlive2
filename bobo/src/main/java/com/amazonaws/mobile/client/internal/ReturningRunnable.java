package com.amazonaws.mobile.client.internal;

import com.amazonaws.mobile.client.Callback;

public abstract class ReturningRunnable<R> {
    private final String operationDescription;

    public abstract R run() throws Exception;

    public ReturningRunnable() {
        this.operationDescription = null;
    }

    public ReturningRunnable(String str) {
        this.operationDescription = str;
    }

    public R await() throws Exception {
        return run();
    }

    public void async(final Callback<R> callback) {
        new Thread(new Runnable() {
            /* class com.amazonaws.mobile.client.internal.ReturningRunnable.AnonymousClass1 */

            /* JADX DEBUG: Multi-variable search result rejected for r0v1, resolved type: com.amazonaws.mobile.client.Callback */
            /* JADX WARN: Multi-variable type inference failed */
            public void run() {
                try {
                    callback.onResult(ReturningRunnable.this.run());
                } catch (Exception e) {
                    if (ReturningRunnable.this.operationDescription == null) {
                        callback.onError(e);
                    } else {
                        callback.onError(new Exception(ReturningRunnable.this.operationDescription, e));
                    }
                }
            }
        }).start();
    }
}

package com.coloros.ocs.base.task;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

public final class r implements Executor {
    r() {
    }

    public final void execute(@NonNull Runnable runnable) {
        runnable.run();
    }
}

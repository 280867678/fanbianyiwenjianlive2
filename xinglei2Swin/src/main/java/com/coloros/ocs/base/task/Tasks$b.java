package com.coloros.ocs.base.task;

import androidx.annotation.NonNull;
import com.coloros.ocs.base.task.Tasks.c;
import java.util.concurrent.CountDownLatch;

class Tasks$b implements c {
    CountDownLatch a;

    private Tasks$b() {
        this.a = new CountDownLatch(1);
    }

    public final void onSuccess(Object obj) {
        this.a.countDown();
    }

    public final void onFailure(@NonNull Exception exception) {
        this.a.countDown();
    }

    public final void onCanceled() {
        this.a.countDown();
    }

    Tasks$b(byte b) {
        this();
    }
}

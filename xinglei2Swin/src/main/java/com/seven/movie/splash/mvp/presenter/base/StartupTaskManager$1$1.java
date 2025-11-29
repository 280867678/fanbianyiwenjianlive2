package com.seven.movie.splash.mvp.presenter.base;

class StartupTaskManager$1$1 implements Runnable {
    final /* synthetic */ StartupTaskManager$1 this$1;

    StartupTaskManager$1$1(StartupTaskManager$1 startupTaskManager$1) {
        this.this$1 = startupTaskManager$1;
    }

    public void run() {
        StartupTaskManager$1 startupTaskManager$1 = this.this$1;
        startupTaskManager$1.this$0.start(startupTaskManager$1.val$onTaskRunListener);
    }
}

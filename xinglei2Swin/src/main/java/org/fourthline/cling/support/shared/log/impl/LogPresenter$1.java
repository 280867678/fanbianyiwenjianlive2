package org.fourthline.cling.support.shared.log.impl;

class LogPresenter$1 implements Runnable {
    final /* synthetic */ LogPresenter this$0;

    LogPresenter$1(LogPresenter logPresenter) {
        this.this$0 = logPresenter;
    }

    public void run() {
        this.this$0.view.dispose();
    }
}

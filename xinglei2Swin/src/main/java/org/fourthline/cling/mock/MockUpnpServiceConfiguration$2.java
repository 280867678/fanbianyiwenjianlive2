package org.fourthline.cling.mock;

import java.util.concurrent.Executor;

class MockUpnpServiceConfiguration$2 implements Executor {
    final /* synthetic */ MockUpnpServiceConfiguration this$0;

    MockUpnpServiceConfiguration$2(MockUpnpServiceConfiguration mockUpnpServiceConfiguration) {
        this.this$0 = mockUpnpServiceConfiguration;
    }

    public void execute(Runnable runnable) {
        new Thread(runnable).start();
    }
}

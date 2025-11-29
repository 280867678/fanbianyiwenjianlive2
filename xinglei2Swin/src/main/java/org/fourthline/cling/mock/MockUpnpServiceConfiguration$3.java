package org.fourthline.cling.mock;

import java.util.List;
import java.util.concurrent.AbstractExecutorService;
import java.util.concurrent.TimeUnit;

class MockUpnpServiceConfiguration$3 extends AbstractExecutorService {
    boolean terminated;
    final /* synthetic */ MockUpnpServiceConfiguration this$0;

    MockUpnpServiceConfiguration$3(MockUpnpServiceConfiguration mockUpnpServiceConfiguration) {
        this.this$0 = mockUpnpServiceConfiguration;
    }

    public void shutdown() {
        this.terminated = true;
    }

    public List<Runnable> shutdownNow() {
        shutdown();
        return null;
    }

    public boolean isShutdown() {
        return this.terminated;
    }

    public boolean isTerminated() {
        return this.terminated;
    }

    public boolean awaitTermination(long j, TimeUnit timeUnit) throws InterruptedException {
        shutdown();
        return this.terminated;
    }

    public void execute(Runnable runnable) {
        runnable.run();
    }
}

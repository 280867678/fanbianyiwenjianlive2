package org.fourthline.cling;

import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.ThreadPoolExecutor.DiscardPolicy;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;
import org.seamless.util.Exceptions;

public class DefaultUpnpServiceConfiguration$ClingExecutor extends ThreadPoolExecutor {
    public DefaultUpnpServiceConfiguration$ClingExecutor() {
        this(new DefaultUpnpServiceConfiguration$ClingThreadFactory(), new DiscardPolicy() {
            public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
                Logger access$000 = DefaultUpnpServiceConfiguration.access$000();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Thread pool rejected execution of ");
                stringBuilder.append(runnable.getClass());
                access$000.info(stringBuilder.toString());
                super.rejectedExecution(runnable, threadPoolExecutor);
            }
        });
    }

    public DefaultUpnpServiceConfiguration$ClingExecutor(ThreadFactory threadFactory, RejectedExecutionHandler rejectedExecutionHandler) {
        super(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), threadFactory, rejectedExecutionHandler);
    }

    protected void afterExecute(Runnable runnable, Throwable th) {
        super.afterExecute(runnable, th);
        if (th != null) {
            Throwable unwrap = Exceptions.unwrap(th);
            if (!(unwrap instanceof InterruptedException)) {
                Logger access$000 = DefaultUpnpServiceConfiguration.access$000();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Thread terminated ");
                stringBuilder.append(runnable);
                stringBuilder.append(" abruptly with exception: ");
                stringBuilder.append(th);
                access$000.warning(stringBuilder.toString());
                runnable = DefaultUpnpServiceConfiguration.access$000();
                th = new StringBuilder();
                th.append("Root cause: ");
                th.append(unwrap);
                runnable.warning(th.toString());
            }
        }
    }
}

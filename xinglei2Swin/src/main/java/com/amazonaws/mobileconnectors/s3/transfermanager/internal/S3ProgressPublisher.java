package com.amazonaws.mobileconnectors.s3.transfermanager.internal;

import com.amazonaws.event.ProgressListener;
import com.amazonaws.event.ProgressListenerCallbackExecutor;
import com.amazonaws.mobileconnectors.s3.transfermanager.PersistableTransfer;
import java.util.concurrent.Future;

public class S3ProgressPublisher extends ProgressListenerCallbackExecutor {
    public static Future<?> publishTransferPersistable(ProgressListener progressListener, final PersistableTransfer persistableTransfer) {
        if (persistableTransfer != null) {
            if (progressListener instanceof S3ProgressListener) {
                final S3ProgressListener s3ProgressListener = (S3ProgressListener) progressListener;
                return ProgressListenerCallbackExecutor.getExecutorService().submit(new Runnable() {
                    public void run() {
                        s3ProgressListener.onPersistableTransfer(persistableTransfer);
                    }
                });
            }
        }
        return null;
    }
}

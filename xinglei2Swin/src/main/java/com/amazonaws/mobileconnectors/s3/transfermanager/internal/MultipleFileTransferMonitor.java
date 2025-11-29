package com.amazonaws.mobileconnectors.s3.transfermanager.internal;

import com.amazonaws.mobileconnectors.s3.transfermanager.Transfer;
import com.amazonaws.mobileconnectors.s3.transfermanager.Transfer.TransferState;
import java.util.Collection;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class MultipleFileTransferMonitor implements TransferMonitor {
    private final Future<?> future = new Future<Object>() {
        public boolean cancel(boolean z) {
            return true;
        }

        public Object get() throws InterruptedException, ExecutionException {
            Object obj = null;
            for (AbstractTransfer monitor : MultipleFileTransferMonitor.this.subTransfers) {
                obj = monitor.getMonitor().getFuture().get();
            }
            return obj;
        }

        public Object get(long j, TimeUnit timeUnit) throws InterruptedException, ExecutionException, TimeoutException {
            Object obj = null;
            for (AbstractTransfer monitor : MultipleFileTransferMonitor.this.subTransfers) {
                obj = monitor.getMonitor().getFuture().get(j, timeUnit);
            }
            return obj;
        }

        public boolean isCancelled() {
            return MultipleFileTransferMonitor.this.transfer.getState() == TransferState.Canceled;
        }

        public boolean isDone() {
            return MultipleFileTransferMonitor.this.isDone();
        }
    };
    private final Collection<? extends AbstractTransfer> subTransfers;
    private final AbstractTransfer transfer;

    public MultipleFileTransferMonitor(AbstractTransfer abstractTransfer, Collection<? extends AbstractTransfer> collection) {
        this.subTransfers = collection;
        this.transfer = abstractTransfer;
    }

    public Future<?> getFuture() {
        return this.future;
    }

    public synchronized boolean isDone() {
        for (Transfer isDone : this.subTransfers) {
            if (!isDone.isDone()) {
                return false;
            }
        }
        return true;
    }
}

package com.amazonaws.mobileconnectors.p091s3.transfermanager.internal;

import com.amazonaws.mobileconnectors.p091s3.transfermanager.Transfer;
import java.util.Collection;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* renamed from: com.amazonaws.mobileconnectors.s3.transfermanager.internal.MultipleFileTransferMonitor */
/* loaded from: classes2.dex */
public class MultipleFileTransferMonitor implements TransferMonitor {

    /* renamed from: a */
    private final Collection<? extends AbstractTransfer> f7459a;

    /* renamed from: b */
    private final AbstractTransfer f7460b;

    /* renamed from: c */
    private final Future<?> f7461c = new Future<Object>() { // from class: com.amazonaws.mobileconnectors.s3.transfermanager.internal.MultipleFileTransferMonitor.1
        @Override // java.util.concurrent.Future
        public boolean cancel(boolean z) {
            return true;
        }

        @Override // java.util.concurrent.Future
        public Object get() throws InterruptedException, ExecutionException {
            Object obj = null;
            for (AbstractTransfer abstractTransfer : MultipleFileTransferMonitor.this.f7459a) {
                obj = abstractTransfer.m64898l().mo64815a().get();
            }
            return obj;
        }

        @Override // java.util.concurrent.Future
        public Object get(long j, TimeUnit timeUnit) throws InterruptedException, ExecutionException, TimeoutException {
            Object obj = null;
            for (AbstractTransfer abstractTransfer : MultipleFileTransferMonitor.this.f7459a) {
                obj = abstractTransfer.m64898l().mo64815a().get(j, timeUnit);
            }
            return obj;
        }

        @Override // java.util.concurrent.Future
        public boolean isCancelled() {
            return MultipleFileTransferMonitor.this.f7460b.mo64900j() == Transfer.TransferState.Canceled;
        }

        @Override // java.util.concurrent.Future
        public boolean isDone() {
            return MultipleFileTransferMonitor.this.mo64808b();
        }
    };

    public MultipleFileTransferMonitor(AbstractTransfer abstractTransfer, Collection<? extends AbstractTransfer> collection) {
        this.f7459a = collection;
        this.f7460b = abstractTransfer;
    }

    @Override // com.amazonaws.mobileconnectors.p091s3.transfermanager.internal.TransferMonitor
    /* renamed from: a */
    public Future<?> mo64815a() {
        return this.f7461c;
    }

    @Override // com.amazonaws.mobileconnectors.p091s3.transfermanager.internal.TransferMonitor
    /* renamed from: b */
    public synchronized boolean mo64808b() {
        for (AbstractTransfer abstractTransfer : this.f7459a) {
            if (!abstractTransfer.mo64903f()) {
                return false;
            }
        }
        return true;
    }
}

package com.amazonaws.mobileconnectors.p091s3.transfermanager.internal;

import com.amazonaws.AmazonClientException;
import com.amazonaws.AmazonServiceException;
import com.amazonaws.event.ProgressEvent;
import com.amazonaws.event.ProgressListener;
import com.amazonaws.event.ProgressListenerCallbackExecutor;
import com.amazonaws.event.ProgressListenerChain;
import com.amazonaws.mobileconnectors.p091s3.transfermanager.Transfer;
import com.amazonaws.mobileconnectors.p091s3.transfermanager.TransferProgress;
import com.amazonaws.services.p092s3.model.LegacyS3ProgressListener;
import java.util.Collection;
import java.util.LinkedList;
import java.util.concurrent.ExecutionException;

/* renamed from: com.amazonaws.mobileconnectors.s3.transfermanager.internal.AbstractTransfer */
/* loaded from: classes2.dex */
public abstract class AbstractTransfer implements Transfer {

    /* renamed from: a */
    protected volatile Transfer.TransferState f7413a;

    /* renamed from: b */
    protected TransferMonitor f7414b;

    /* renamed from: c */
    protected final ProgressListenerChain f7415c;

    /* renamed from: d */
    protected final Collection<TransferStateChangeListener> f7416d;

    /* renamed from: e */
    private final TransferProgress f7417e;

    /* renamed from: f */
    private final String f7418f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractTransfer(String str, TransferProgress transferProgress, ProgressListenerChain progressListenerChain) {
        this(str, transferProgress, progressListenerChain, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractTransfer(String str, TransferProgress transferProgress, ProgressListenerChain progressListenerChain, TransferStateChangeListener transferStateChangeListener) {
        this.f7413a = Transfer.TransferState.Waiting;
        this.f7416d = new LinkedList();
        this.f7418f = str;
        this.f7415c = progressListenerChain;
        this.f7417e = transferProgress;
        m64911a(transferStateChangeListener);
    }

    @Override // com.amazonaws.mobileconnectors.p091s3.transfermanager.Transfer
    /* renamed from: f */
    public synchronized boolean mo64903f() {
        boolean z;
        if (!(this.f7413a == Transfer.TransferState.Failed || this.f7413a == Transfer.TransferState.Completed)) {
            if (this.f7413a != Transfer.TransferState.Canceled) {
                z = false;
            }
        }
        z = true;
        return z;
    }

    @Override // com.amazonaws.mobileconnectors.p091s3.transfermanager.Transfer
    /* renamed from: g */
    public void mo64849g() throws AmazonClientException, AmazonServiceException, InterruptedException {
        Object obj = null;
        while (true) {
            try {
                if (!this.f7414b.mo64808b() || obj == null) {
                    obj = this.f7414b.mo64815a().get();
                } else {
                    return;
                }
            } catch (ExecutionException e) {
                m64909a(e);
                return;
            }
        }
    }

    @Override // com.amazonaws.mobileconnectors.p091s3.transfermanager.Transfer
    /* renamed from: h */
    public AmazonClientException mo64902h() throws InterruptedException {
        while (!this.f7414b.mo64808b()) {
            try {
                this.f7414b.mo64815a().get();
            } catch (ExecutionException e) {
                return m64904b(e);
            }
        }
        this.f7414b.mo64815a().get();
        return null;
    }

    @Override // com.amazonaws.mobileconnectors.p091s3.transfermanager.Transfer
    /* renamed from: i */
    public String mo64901i() {
        return this.f7418f;
    }

    @Override // com.amazonaws.mobileconnectors.p091s3.transfermanager.Transfer
    /* renamed from: j */
    public synchronized Transfer.TransferState mo64900j() {
        return this.f7413a;
    }

    /* renamed from: a */
    public void mo64856a(Transfer.TransferState transferState) {
        synchronized (this) {
            this.f7413a = transferState;
        }
        for (TransferStateChangeListener transferStateChangeListener : this.f7416d) {
            transferStateChangeListener.mo64838a(this, transferState);
        }
    }

    /* renamed from: b */
    public void m64907b(Transfer.TransferState transferState) {
        for (TransferStateChangeListener transferStateChangeListener : this.f7416d) {
            transferStateChangeListener.mo64838a(this, transferState);
        }
    }

    @Override // com.amazonaws.mobileconnectors.p091s3.transfermanager.Transfer
    /* renamed from: a */
    public synchronized void mo64913a(ProgressListener progressListener) {
        this.f7415c.m66027a(progressListener);
    }

    @Override // com.amazonaws.mobileconnectors.p091s3.transfermanager.Transfer
    /* renamed from: b */
    public synchronized void mo64908b(ProgressListener progressListener) {
        this.f7415c.m66026b(progressListener);
    }

    @Override // com.amazonaws.mobileconnectors.p091s3.transfermanager.Transfer
    @Deprecated
    /* renamed from: a */
    public synchronized void mo64910a(com.amazonaws.services.p092s3.model.ProgressListener progressListener) {
        this.f7415c.m66027a(new LegacyS3ProgressListener(progressListener));
    }

    @Override // com.amazonaws.mobileconnectors.p091s3.transfermanager.Transfer
    @Deprecated
    /* renamed from: b */
    public synchronized void mo64905b(com.amazonaws.services.p092s3.model.ProgressListener progressListener) {
        this.f7415c.m66026b(new LegacyS3ProgressListener(progressListener));
    }

    /* renamed from: a */
    public synchronized void m64911a(TransferStateChangeListener transferStateChangeListener) {
        if (transferStateChangeListener != null) {
            this.f7416d.add(transferStateChangeListener);
        }
    }

    /* renamed from: b */
    public synchronized void m64906b(TransferStateChangeListener transferStateChangeListener) {
        if (transferStateChangeListener != null) {
            this.f7416d.remove(transferStateChangeListener);
        }
    }

    @Override // com.amazonaws.mobileconnectors.p091s3.transfermanager.Transfer
    /* renamed from: k */
    public TransferProgress mo64899k() {
        return this.f7417e;
    }

    /* renamed from: a */
    public void m64912a(TransferMonitor transferMonitor) {
        this.f7414b = transferMonitor;
    }

    /* renamed from: l */
    public TransferMonitor m64898l() {
        return this.f7414b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m64914a(int i) {
        ProgressListenerCallbackExecutor.m66032a(this.f7415c, new ProgressEvent(i, 0L));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m64909a(ExecutionException executionException) {
        throw m64904b(executionException);
    }

    /* renamed from: b */
    protected AmazonClientException m64904b(ExecutionException executionException) {
        Throwable cause = executionException.getCause();
        if (cause instanceof AmazonClientException) {
            return (AmazonClientException) cause;
        }
        return new AmazonClientException("Unable to complete transfer: " + cause.getMessage(), cause);
    }
}

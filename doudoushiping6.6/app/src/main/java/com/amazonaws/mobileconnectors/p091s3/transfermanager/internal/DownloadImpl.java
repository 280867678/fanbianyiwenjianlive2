package com.amazonaws.mobileconnectors.p091s3.transfermanager.internal;

import com.amazonaws.event.ProgressListenerChain;
import com.amazonaws.mobileconnectors.p091s3.transfermanager.Download;
import com.amazonaws.mobileconnectors.p091s3.transfermanager.PersistableDownload;
import com.amazonaws.mobileconnectors.p091s3.transfermanager.Transfer;
import com.amazonaws.mobileconnectors.p091s3.transfermanager.TransferProgress;
import com.amazonaws.mobileconnectors.p091s3.transfermanager.exception.PauseException;
import com.amazonaws.services.p092s3.model.GetObjectRequest;
import com.amazonaws.services.p092s3.model.ObjectMetadata;
import com.amazonaws.services.p092s3.model.S3Object;
import java.io.File;
import java.io.IOException;

/* renamed from: com.amazonaws.mobileconnectors.s3.transfermanager.internal.DownloadImpl */
/* loaded from: classes2.dex */
public class DownloadImpl extends AbstractTransfer implements Download {

    /* renamed from: e */
    S3Object f7450e;

    /* renamed from: f */
    private final PersistableDownload f7451f;

    public DownloadImpl(String str, TransferProgress transferProgress, ProgressListenerChain progressListenerChain, S3Object s3Object, TransferStateChangeListener transferStateChangeListener, GetObjectRequest getObjectRequest, File file) {
        super(str, transferProgress, progressListenerChain, transferStateChangeListener);
        this.f7450e = s3Object;
        this.f7451f = m64866a(getObjectRequest, file);
        S3ProgressPublisher.m64847a(progressListenerChain, this.f7451f);
    }

    @Override // com.amazonaws.mobileconnectors.p091s3.transfermanager.Download
    /* renamed from: a */
    public ObjectMetadata mo64867a() {
        return this.f7450e.getObjectMetadata();
    }

    @Override // com.amazonaws.mobileconnectors.p091s3.transfermanager.Download
    /* renamed from: b */
    public String mo64864b() {
        return this.f7450e.getBucketName();
    }

    @Override // com.amazonaws.mobileconnectors.p091s3.transfermanager.Download
    /* renamed from: c */
    public String mo64863c() {
        return this.f7450e.getKey();
    }

    @Override // com.amazonaws.mobileconnectors.p091s3.transfermanager.Download
    /* renamed from: d */
    public synchronized void mo64862d() throws IOException {
        this.f7414b.mo64815a().cancel(true);
        if (this.f7450e != null) {
            this.f7450e.getObjectContent().mo62530g();
        }
        mo64856a(Transfer.TransferState.Canceled);
    }

    /* renamed from: m */
    public synchronized void m64860m() throws IOException {
        this.f7414b.mo64815a().cancel(true);
        synchronized (this) {
            this.f7413a = Transfer.TransferState.Canceled;
        }
    }

    /* renamed from: a */
    public synchronized void m64865a(S3Object s3Object) {
        this.f7450e = s3Object;
    }

    @Override // com.amazonaws.mobileconnectors.p091s3.transfermanager.internal.AbstractTransfer
    /* renamed from: a */
    public void mo64856a(Transfer.TransferState transferState) {
        super.mo64856a(transferState);
        if (transferState == Transfer.TransferState.Completed) {
            m64914a(4);
        }
    }

    /* renamed from: a */
    private PersistableDownload m64866a(GetObjectRequest getObjectRequest, File file) {
        if (getObjectRequest.getSSECustomerKey() == null) {
            return new PersistableDownload(getObjectRequest.getBucketName(), getObjectRequest.getKey(), getObjectRequest.getVersionId(), getObjectRequest.getRange(), getObjectRequest.getResponseHeaders(), getObjectRequest.isRequesterPays(), file.getAbsolutePath());
        }
        return null;
    }

    @Override // com.amazonaws.mobileconnectors.p091s3.transfermanager.Download
    /* renamed from: e */
    public PersistableDownload mo64861e() throws PauseException {
        Transfer.TransferState j = mo64900j();
        this.f7414b.mo64815a().cancel(true);
        PersistableDownload persistableDownload = this.f7451f;
        if (persistableDownload != null) {
            return persistableDownload;
        }
        throw new PauseException(TransferManagerUtils.m64845a(j, true));
    }
}

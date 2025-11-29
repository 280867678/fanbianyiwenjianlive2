package com.amazonaws.mobileconnectors.p091s3.transfermanager.internal;

import com.amazonaws.AmazonClientException;
import com.amazonaws.AmazonServiceException;
import com.amazonaws.event.ProgressListenerChain;
import com.amazonaws.mobileconnectors.p091s3.transfermanager.PauseResult;
import com.amazonaws.mobileconnectors.p091s3.transfermanager.PauseStatus;
import com.amazonaws.mobileconnectors.p091s3.transfermanager.PersistableUpload;
import com.amazonaws.mobileconnectors.p091s3.transfermanager.TransferProgress;
import com.amazonaws.mobileconnectors.p091s3.transfermanager.Upload;
import com.amazonaws.mobileconnectors.p091s3.transfermanager.exception.PauseException;
import com.amazonaws.mobileconnectors.p091s3.transfermanager.model.UploadResult;
import java.util.concurrent.ExecutionException;

/* renamed from: com.amazonaws.mobileconnectors.s3.transfermanager.internal.UploadImpl */
/* loaded from: classes2.dex */
public class UploadImpl extends AbstractTransfer implements Upload {
    public UploadImpl(String str, TransferProgress transferProgress, ProgressListenerChain progressListenerChain, TransferStateChangeListener transferStateChangeListener) {
        super(str, transferProgress, progressListenerChain, transferStateChangeListener);
    }

    @Override // com.amazonaws.mobileconnectors.p091s3.transfermanager.Upload
    /* renamed from: a */
    public UploadResult mo64820a() throws AmazonClientException, AmazonServiceException, InterruptedException {
        UploadResult uploadResult = null;
        while (true) {
            try {
                if (this.f7414b.mo64808b() && uploadResult != null) {
                    return uploadResult;
                }
                uploadResult = (UploadResult) this.f7414b.mo64815a().get();
            } catch (ExecutionException e) {
                m64909a(e);
                return null;
            }
        }
    }

    @Override // com.amazonaws.mobileconnectors.p091s3.transfermanager.Upload
    /* renamed from: b */
    public PersistableUpload mo64818b() throws PauseException {
        PauseResult<PersistableUpload> b = m64817b(true);
        if (b.m64983a() == PauseStatus.SUCCESS) {
            return b.m64982b();
        }
        throw new PauseException(b.m64983a());
    }

    /* renamed from: b */
    private PauseResult<PersistableUpload> m64817b(boolean z) throws AmazonClientException {
        return ((UploadMonitor) this.f7414b).m64809a(z);
    }

    @Override // com.amazonaws.mobileconnectors.p091s3.transfermanager.Upload
    /* renamed from: a */
    public PauseResult<PersistableUpload> mo64819a(boolean z) {
        return m64817b(z);
    }

    @Override // com.amazonaws.mobileconnectors.p091s3.transfermanager.Upload
    /* renamed from: c */
    public void mo64816c() {
        ((UploadMonitor) this.f7414b).m64806d();
    }
}

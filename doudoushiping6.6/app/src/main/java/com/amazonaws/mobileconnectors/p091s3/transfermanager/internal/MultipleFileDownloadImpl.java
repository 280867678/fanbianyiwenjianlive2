package com.amazonaws.mobileconnectors.p091s3.transfermanager.internal;

import com.amazonaws.AmazonClientException;
import com.amazonaws.AmazonServiceException;
import com.amazonaws.event.ProgressListenerChain;
import com.amazonaws.mobileconnectors.p091s3.transfermanager.Download;
import com.amazonaws.mobileconnectors.p091s3.transfermanager.MultipleFileDownload;
import com.amazonaws.mobileconnectors.p091s3.transfermanager.Transfer;
import com.amazonaws.mobileconnectors.p091s3.transfermanager.TransferProgress;
import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: com.amazonaws.mobileconnectors.s3.transfermanager.internal.MultipleFileDownloadImpl */
/* loaded from: classes2.dex */
public class MultipleFileDownloadImpl extends MultipleFileTransfer<Download> implements MultipleFileDownload {

    /* renamed from: f */
    private final String f7454f;

    /* renamed from: g */
    private final String f7455g;

    public MultipleFileDownloadImpl(String str, TransferProgress transferProgress, ProgressListenerChain progressListenerChain, String str2, String str3, Collection<? extends Download> collection) {
        super(str, transferProgress, progressListenerChain, collection);
        this.f7454f = str2;
        this.f7455g = str3;
    }

    @Override // com.amazonaws.mobileconnectors.p091s3.transfermanager.MultipleFileDownload
    /* renamed from: a */
    public String mo64859a() {
        return this.f7454f;
    }

    @Override // com.amazonaws.mobileconnectors.p091s3.transfermanager.MultipleFileDownload
    /* renamed from: b */
    public String mo64858b() {
        return this.f7455g;
    }

    @Override // com.amazonaws.mobileconnectors.p091s3.transfermanager.internal.AbstractTransfer, com.amazonaws.mobileconnectors.p091s3.transfermanager.Transfer
    /* renamed from: g */
    public void mo64849g() throws AmazonClientException, AmazonServiceException, InterruptedException {
        if (!this.f7456e.isEmpty()) {
            super.mo64849g();
        }
    }

    @Override // com.amazonaws.mobileconnectors.p091s3.transfermanager.MultipleFileDownload
    /* renamed from: c */
    public void mo64857c() throws IOException {
        Iterator it2 = this.f7456e.iterator();
        while (it2.hasNext()) {
            ((DownloadImpl) ((Transfer) it2.next())).m64860m();
        }
        Iterator it3 = this.f7456e.iterator();
        while (it3.hasNext()) {
            ((DownloadImpl) ((Transfer) it3.next())).m64907b(Transfer.TransferState.Canceled);
        }
    }
}

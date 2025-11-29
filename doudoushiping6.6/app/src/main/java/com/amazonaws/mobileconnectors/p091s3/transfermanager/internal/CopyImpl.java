package com.amazonaws.mobileconnectors.p091s3.transfermanager.internal;

import com.amazonaws.AmazonClientException;
import com.amazonaws.AmazonServiceException;
import com.amazonaws.event.ProgressListenerChain;
import com.amazonaws.mobileconnectors.p091s3.transfermanager.Copy;
import com.amazonaws.mobileconnectors.p091s3.transfermanager.TransferProgress;
import com.amazonaws.mobileconnectors.p091s3.transfermanager.model.CopyResult;
import java.util.concurrent.ExecutionException;

/* renamed from: com.amazonaws.mobileconnectors.s3.transfermanager.internal.CopyImpl */
/* loaded from: classes2.dex */
public class CopyImpl extends AbstractTransfer implements Copy {
    public CopyImpl(String str, TransferProgress transferProgress, ProgressListenerChain progressListenerChain, TransferStateChangeListener transferStateChangeListener) {
        super(str, transferProgress, progressListenerChain, transferStateChangeListener);
    }

    @Override // com.amazonaws.mobileconnectors.p091s3.transfermanager.Copy
    /* renamed from: a */
    public CopyResult mo64886a() throws AmazonClientException, AmazonServiceException, InterruptedException {
        CopyResult copyResult = null;
        while (true) {
            try {
                if (this.f7414b.mo64808b() && copyResult != null) {
                    return copyResult;
                }
                copyResult = (CopyResult) this.f7414b.mo64815a().get();
            } catch (ExecutionException e) {
                m64909a(e);
                return null;
            }
        }
    }
}

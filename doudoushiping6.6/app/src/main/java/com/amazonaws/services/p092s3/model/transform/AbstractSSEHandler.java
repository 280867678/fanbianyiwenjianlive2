package com.amazonaws.services.p092s3.model.transform;

import com.amazonaws.services.p092s3.internal.ServerSideEncryptionResult;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.amazonaws.services.s3.model.transform.AbstractSSEHandler */
/* loaded from: classes2.dex */
public abstract class AbstractSSEHandler extends AbstractHandler implements ServerSideEncryptionResult {
    /* renamed from: c */
    protected abstract ServerSideEncryptionResult mo62185c();

    @Override // com.amazonaws.services.p092s3.internal.ServerSideEncryptionResult
    public final String getSSEAlgorithm() {
        ServerSideEncryptionResult c = mo62185c();
        if (c == null) {
            return null;
        }
        return c.getSSEAlgorithm();
    }

    @Override // com.amazonaws.services.p092s3.internal.ServerSideEncryptionResult
    public final void setSSEAlgorithm(String str) {
        ServerSideEncryptionResult c = mo62185c();
        if (c != null) {
            c.setSSEAlgorithm(str);
        }
    }

    @Override // com.amazonaws.services.p092s3.internal.ServerSideEncryptionResult
    public final String getSSECustomerAlgorithm() {
        ServerSideEncryptionResult c = mo62185c();
        if (c == null) {
            return null;
        }
        return c.getSSECustomerAlgorithm();
    }

    @Override // com.amazonaws.services.p092s3.internal.ServerSideEncryptionResult
    public final void setSSECustomerAlgorithm(String str) {
        ServerSideEncryptionResult c = mo62185c();
        if (c != null) {
            c.setSSECustomerAlgorithm(str);
        }
    }

    @Override // com.amazonaws.services.p092s3.internal.ServerSideEncryptionResult
    public final String getSSECustomerKeyMd5() {
        ServerSideEncryptionResult c = mo62185c();
        if (c == null) {
            return null;
        }
        return c.getSSECustomerKeyMd5();
    }

    @Override // com.amazonaws.services.p092s3.internal.ServerSideEncryptionResult
    public final void setSSECustomerKeyMd5(String str) {
        ServerSideEncryptionResult c = mo62185c();
        if (c != null) {
            c.setSSECustomerKeyMd5(str);
        }
    }
}

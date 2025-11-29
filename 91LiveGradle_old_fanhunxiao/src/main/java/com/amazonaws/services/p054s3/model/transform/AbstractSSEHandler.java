package com.amazonaws.services.p054s3.model.transform;

import com.amazonaws.services.p054s3.internal.ServerSideEncryptionResult;

/* access modifiers changed from: package-private */
/* renamed from: com.amazonaws.services.s3.model.transform.AbstractSSEHandler */
public abstract class AbstractSSEHandler extends AbstractHandler implements ServerSideEncryptionResult {
    /* access modifiers changed from: protected */
    public abstract ServerSideEncryptionResult sseResult();

    AbstractSSEHandler() {
    }

    @Override // com.amazonaws.services.p054s3.internal.ServerSideEncryptionResult
    public final void setSSEAlgorithm(String str) {
        ServerSideEncryptionResult sseResult = sseResult();
        if (sseResult != null) {
            sseResult.setSSEAlgorithm(str);
        }
    }

    @Override // com.amazonaws.services.p054s3.internal.ServerSideEncryptionResult
    public final void setSSECustomerAlgorithm(String str) {
        ServerSideEncryptionResult sseResult = sseResult();
        if (sseResult != null) {
            sseResult.setSSECustomerAlgorithm(str);
        }
    }

    @Override // com.amazonaws.services.p054s3.internal.ServerSideEncryptionResult
    public final void setSSECustomerKeyMd5(String str) {
        ServerSideEncryptionResult sseResult = sseResult();
        if (sseResult != null) {
            sseResult.setSSECustomerKeyMd5(str);
        }
    }
}

package com.efs.sdk.base.core.p309e;

import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.p314c.C4204a;
import com.efs.sdk.base.processor.action.ILogEncryptAction;

/* renamed from: com.efs.sdk.base.core.e.b */
/* loaded from: classes.dex */
public final class C4177b implements ILogEncryptAction {
    @Override // com.efs.sdk.base.processor.action.ILogEncryptAction
    public final byte[] decrypt(String str, byte[] bArr) {
        try {
            return C4204a.m13431a(bArr, str);
        } catch (Exception e) {
            Log.m13485e("efs.base", "aes decrypt error", e);
            return null;
        }
    }

    @Override // com.efs.sdk.base.processor.action.ILogEncryptAction
    public final byte[] encrypt(String str, byte[] bArr) {
        try {
            return C4204a.m13430b(bArr, str);
        } catch (Exception e) {
            Log.m13485e("efs.base", "aes encrypt error", e);
            return null;
        }
    }

    @Override // com.efs.sdk.base.processor.action.ILogEncryptAction
    public final int getDeVal() {
        return 2;
    }
}

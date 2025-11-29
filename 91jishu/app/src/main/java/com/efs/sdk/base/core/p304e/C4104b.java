package com.efs.sdk.base.core.p304e;

import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.p309c.C4131a;
import com.efs.sdk.base.processor.action.ILogEncryptAction;

/* renamed from: com.efs.sdk.base.core.e.b */
/* loaded from: classes.dex */
public final class C4104b implements ILogEncryptAction {
    @Override // com.efs.sdk.base.processor.action.ILogEncryptAction
    public final byte[] decrypt(String str, byte[] bArr) {
        try {
            return C4131a.m12520a(bArr, str);
        } catch (Exception e) {
            Log.m12574e("efs.base", "aes decrypt error", e);
            return null;
        }
    }

    @Override // com.efs.sdk.base.processor.action.ILogEncryptAction
    public final byte[] encrypt(String str, byte[] bArr) {
        try {
            return C4131a.m12519b(bArr, str);
        } catch (Exception e) {
            Log.m12574e("efs.base", "aes encrypt error", e);
            return null;
        }
    }

    @Override // com.efs.sdk.base.processor.action.ILogEncryptAction
    public final int getDeVal() {
        return 2;
    }
}

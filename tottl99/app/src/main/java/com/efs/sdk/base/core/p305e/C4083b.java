package com.efs.sdk.base.core.p305e;

import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.p310c.C4110a;
import com.efs.sdk.base.processor.action.ILogEncryptAction;

/* renamed from: com.efs.sdk.base.core.e.b */
/* loaded from: classes.dex */
public final class C4083b implements ILogEncryptAction {
    @Override // com.efs.sdk.base.processor.action.ILogEncryptAction
    public final byte[] decrypt(String str, byte[] bArr) {
        try {
            return C4110a.m17916a(bArr, str);
        } catch (Exception e) {
            Log.m17861e("efs.base", "aes decrypt error", e);
            return null;
        }
    }

    @Override // com.efs.sdk.base.processor.action.ILogEncryptAction
    public final byte[] encrypt(String str, byte[] bArr) {
        try {
            return C4110a.m17917b(bArr, str);
        } catch (Exception e) {
            Log.m17861e("efs.base", "aes encrypt error", e);
            return null;
        }
    }

    @Override // com.efs.sdk.base.processor.action.ILogEncryptAction
    public final int getDeVal() {
        return 2;
    }
}

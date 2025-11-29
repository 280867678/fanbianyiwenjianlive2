package com.efs.sdk.base.core.p304b;

import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.p308d.C4167b;
import com.efs.sdk.base.core.p311f.C4187f;
import com.efs.sdk.base.core.util.C4191a;
import com.efs.sdk.base.core.util.C4197b;
import java.io.File;

/* renamed from: com.efs.sdk.base.core.b.d */
/* loaded from: classes.dex */
public final class C4135d implements AbstractC4136e {
    @Override // com.efs.sdk.base.core.p304b.AbstractC4136e
    /* renamed from: a */
    public final void mo13579a(C4167b c4167b) {
        C4187f c4187f;
        C4187f c4187f2;
        if (c4167b.f15431c == null) {
            return;
        }
        C4197b.m13453a(new File(C4191a.m13464f(ControllerCenter.getGlobalEnvStruct().mAppContext, ControllerCenter.getGlobalEnvStruct().getAppid()), C4197b.m13458a(c4167b)), c4167b.f15431c);
        c4187f = C4187f.C4188a.f15460a;
        c4187f.f15458c.m13504b();
        c4187f2 = C4187f.C4188a.f15460a;
        c4187f2.f15458c.m13503c();
    }

    @Override // com.efs.sdk.base.core.p304b.AbstractC4136e
    /* renamed from: a */
    public final void mo13577a(File file) {
        C4197b.m13455a(file, C4191a.m13464f(ControllerCenter.getGlobalEnvStruct().mAppContext, ControllerCenter.getGlobalEnvStruct().getAppid()));
    }

    @Override // com.efs.sdk.base.core.p304b.AbstractC4136e
    /* renamed from: a */
    public final void mo13575a(String str) {
    }

    @Override // com.efs.sdk.base.core.p304b.AbstractC4136e
    /* renamed from: a */
    public final boolean mo13576a(File file, C4167b c4167b) {
        if (!file.exists()) {
            return false;
        }
        c4167b.f15432d = file;
        c4167b.m13512c();
        c4167b.m13513b(1);
        return true;
    }
}

package com.efs.sdk.base.core.p300b;

import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.p304d.C4073b;
import com.efs.sdk.base.core.p307f.C4093f;
import com.efs.sdk.base.core.util.C4097a;
import com.efs.sdk.base.core.util.C4103b;
import java.io.File;

/* renamed from: com.efs.sdk.base.core.b.d */
/* loaded from: classes.dex */
public final class C4041d implements AbstractC4042e {
    @Override // com.efs.sdk.base.core.p300b.AbstractC4042e
    /* renamed from: a */
    public final void mo14420a(C4073b c4073b) {
        C4093f c4093f;
        C4093f c4093f2;
        if (c4073b.f15247c == null) {
            return;
        }
        C4103b.m17894a(new File(C4097a.m17882f(ControllerCenter.getGlobalEnvStruct().mAppContext, ControllerCenter.getGlobalEnvStruct().getAppid()), C4103b.m17889a(c4073b)), c4073b.f15247c);
        c4093f = C4093f.C4094a.f15276a;
        c4093f.f15274c.mo14505b();
        c4093f2 = C4093f.C4094a.f15276a;
        c4093f2.f15274c.mo14506c();
    }

    @Override // com.efs.sdk.base.core.p300b.AbstractC4042e
    /* renamed from: a */
    public final void mo14421a(File file) {
        C4103b.m17892a(file, C4097a.m17882f(ControllerCenter.getGlobalEnvStruct().mAppContext, ControllerCenter.getGlobalEnvStruct().getAppid()));
    }

    @Override // com.efs.sdk.base.core.p300b.AbstractC4042e
    /* renamed from: a */
    public final void mo14422a(String str) {
    }

    @Override // com.efs.sdk.base.core.p300b.AbstractC4042e
    /* renamed from: a */
    public final boolean mo14423a(File file, C4073b c4073b) {
        if (!file.exists()) {
            return false;
        }
        c4073b.f15248d = file;
        c4073b.mo14489c();
        c4073b.mo14487b(1);
        return true;
    }
}

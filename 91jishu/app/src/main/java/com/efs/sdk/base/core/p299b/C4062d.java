package com.efs.sdk.base.core.p299b;

import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.p303d.C4094b;
import com.efs.sdk.base.core.p306f.C4114f;
import com.efs.sdk.base.core.util.C4118a;
import com.efs.sdk.base.core.util.C4124b;
import java.io.File;

/* renamed from: com.efs.sdk.base.core.b.d */
/* loaded from: classes.dex */
public final class C4062d implements AbstractC4063e {
    @Override // com.efs.sdk.base.core.p299b.AbstractC4063e
    /* renamed from: a */
    public final void mo12668a(C4094b c4094b) {
        C4114f c4114f;
        C4114f c4114f2;
        if (c4094b.f15258c == null) {
            return;
        }
        C4124b.m12542a(new File(C4118a.m12553f(ControllerCenter.getGlobalEnvStruct().mAppContext, ControllerCenter.getGlobalEnvStruct().getAppid()), C4124b.m12547a(c4094b)), c4094b.f15258c);
        c4114f = C4114f.C4115a.f15287a;
        c4114f.f15285c.m12593b();
        c4114f2 = C4114f.C4115a.f15287a;
        c4114f2.f15285c.m12592c();
    }

    @Override // com.efs.sdk.base.core.p299b.AbstractC4063e
    /* renamed from: a */
    public final void mo12666a(File file) {
        C4124b.m12544a(file, C4118a.m12553f(ControllerCenter.getGlobalEnvStruct().mAppContext, ControllerCenter.getGlobalEnvStruct().getAppid()));
    }

    @Override // com.efs.sdk.base.core.p299b.AbstractC4063e
    /* renamed from: a */
    public final void mo12664a(String str) {
    }

    @Override // com.efs.sdk.base.core.p299b.AbstractC4063e
    /* renamed from: a */
    public final boolean mo12665a(File file, C4094b c4094b) {
        if (!file.exists()) {
            return false;
        }
        c4094b.f15259d = file;
        c4094b.m12601c();
        c4094b.m12602b(1);
        return true;
    }
}

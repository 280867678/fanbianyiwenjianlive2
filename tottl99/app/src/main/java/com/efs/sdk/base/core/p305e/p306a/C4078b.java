package com.efs.sdk.base.core.p305e.p306a;

import com.efs.sdk.base.core.config.p302a.C4063c;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.p300b.AbstractC4042e;
import com.efs.sdk.base.core.p300b.C4035a;
import com.efs.sdk.base.core.p300b.HandlerC4039c;
import com.efs.sdk.base.core.p304d.C4072a;
import com.efs.sdk.base.core.p304d.C4073b;
import com.efs.sdk.base.core.p307f.C4093f;

/* renamed from: com.efs.sdk.base.core.e.a.b */
/* loaded from: classes.dex */
public final class C4078b extends AbstractC4077a {
    @Override // com.efs.sdk.base.core.p305e.p306a.AbstractC4077a
    /* renamed from: a */
    public final void mo14492a(C4073b c4073b) {
        C4035a c4035a;
        AbstractC4042e mo14417a;
        byte[] bArr;
        C4093f c4093f;
        if (c4073b.f15246b.f15249a) {
            mo14493b(c4073b);
            return;
        }
        c4035a = C4035a.C4037b.f15156a;
        if ("wa".equals(c4073b.f15245a.f15238a) || HandlerC4039c.m17746a().f15158a) {
            C4072a c4072a = c4073b.f15245a;
            if ((c4072a.f15240c == 0 && ((bArr = c4073b.f15247c) == null || bArr.length == 0)) || (mo14417a = c4035a.f15154c.mo14417a(c4072a.f15239b)) == null) {
                return;
            }
            mo14417a.mo14420a(c4073b);
            return;
        }
        if (!c4035a.f15152a) {
            c4093f = C4093f.C4094a.f15276a;
            int i = C4063c.m17791a().f15215d.f15205a;
            if (c4093f.f15273b != null || ControllerCenter.getGlobalEnvStruct().isEnableWaStat()) {
                c4093f.f15273b.send(c4093f.mo14509a("disk_limit", i));
            }
        }
        c4035a.f15152a = true;
    }
}

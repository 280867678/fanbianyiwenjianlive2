package com.efs.sdk.base.core.p305e.p306a;

import com.efs.sdk.base.Constants;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.p304d.C4072a;
import com.efs.sdk.base.core.p304d.C4073b;
import com.efs.sdk.base.core.p305e.C4083b;
import com.efs.sdk.base.processor.action.ILogEncryptAction;

/* renamed from: com.efs.sdk.base.core.e.a.d */
/* loaded from: classes.dex */
public final class C4080d extends AbstractC4077a {

    /* renamed from: b */
    private ILogEncryptAction f15254b;

    public C4080d() {
        this.f15254b = ControllerCenter.getGlobalEnvStruct().getLogEncryptAction() == null ? new C4083b() : ControllerCenter.getGlobalEnvStruct().getLogEncryptAction();
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002d, code lost:
        if (r5.f15246b.f15249a == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0031, code lost:
        if (1 == r0.f15240c) goto L24;
     */
    @Override // com.efs.sdk.base.core.p305e.p306a.AbstractC4077a
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo14492a(C4073b c4073b) {
        C4072a c4072a = c4073b.f15245a;
        boolean z = false;
        if (!(1 != c4072a.f15242e) && !"wa".equals(c4072a.f15238a) && !Constants.LOG_TYPE_STARTPERF.equals(c4073b.f15245a.f15238a)) {
            C4072a c4072a2 = c4073b.f15245a;
            if (1 == c4072a2.f15239b) {
            }
        }
        z = true;
        if (z) {
            mo14493b(c4073b);
            return;
        }
        byte[] encrypt = this.f15254b.encrypt(ControllerCenter.getGlobalEnvStruct().getSecret(), c4073b.f15247c);
        if (encrypt != null) {
            c4073b.mo14486a(encrypt);
            c4073b.mo14484a(this.f15254b.getDeVal());
        }
        mo14493b(c4073b);
    }
}

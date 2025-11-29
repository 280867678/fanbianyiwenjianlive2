package com.efs.sdk.base.core.p309e.p310a;

import com.efs.sdk.base.Constants;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.p308d.C4166a;
import com.efs.sdk.base.core.p308d.C4167b;
import com.efs.sdk.base.core.p309e.C4177b;
import com.efs.sdk.base.processor.action.ILogEncryptAction;

/* renamed from: com.efs.sdk.base.core.e.a.d */
/* loaded from: classes.dex */
public final class C4174d extends AbstractC4171a {

    /* renamed from: b */
    private ILogEncryptAction f15438b;

    public C4174d() {
        this.f15438b = ControllerCenter.getGlobalEnvStruct().getLogEncryptAction() == null ? new C4177b() : ControllerCenter.getGlobalEnvStruct().getLogEncryptAction();
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002d, code lost:
        if (r5.f15430b.f15433a == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0031, code lost:
        if (1 == r0.f15424c) goto L24;
     */
    @Override // com.efs.sdk.base.core.p309e.p310a.AbstractC4171a
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo13507a(C4167b c4167b) {
        C4166a c4166a = c4167b.f15429a;
        boolean z = false;
        if (!(1 != c4166a.f15426e) && !"wa".equals(c4166a.f15422a) && !Constants.LOG_TYPE_STARTPERF.equals(c4167b.f15429a.f15422a)) {
            C4166a c4166a2 = c4167b.f15429a;
            if (1 == c4166a2.f15423b) {
            }
        }
        z = true;
        if (z) {
            m13509b(c4167b);
            return;
        }
        byte[] encrypt = this.f15438b.encrypt(ControllerCenter.getGlobalEnvStruct().getSecret(), c4167b.f15431c);
        if (encrypt != null) {
            c4167b.m13515a(encrypt);
            c4167b.m13518a(this.f15438b.getDeVal());
        }
        m13509b(c4167b);
    }
}

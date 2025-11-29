package com.efs.sdk.base.core.p304e.p305a;

import com.efs.sdk.base.Constants;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.p303d.C4093a;
import com.efs.sdk.base.core.p303d.C4094b;
import com.efs.sdk.base.core.p304e.C4104b;
import com.efs.sdk.base.processor.action.ILogEncryptAction;

/* renamed from: com.efs.sdk.base.core.e.a.d */
/* loaded from: classes.dex */
public final class C4101d extends AbstractC4098a {

    /* renamed from: b */
    private ILogEncryptAction f15265b;

    public C4101d() {
        this.f15265b = ControllerCenter.getGlobalEnvStruct().getLogEncryptAction() == null ? new C4104b() : ControllerCenter.getGlobalEnvStruct().getLogEncryptAction();
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002d, code lost:
        if (r5.f15257b.f15260a == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0031, code lost:
        if (1 == r0.f15251c) goto L24;
     */
    @Override // com.efs.sdk.base.core.p304e.p305a.AbstractC4098a
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo12596a(C4094b c4094b) {
        C4093a c4093a = c4094b.f15256a;
        boolean z = false;
        if (!(1 != c4093a.f15253e) && !"wa".equals(c4093a.f15249a) && !Constants.LOG_TYPE_STARTPERF.equals(c4094b.f15256a.f15249a)) {
            C4093a c4093a2 = c4094b.f15256a;
            if (1 == c4093a2.f15250b) {
            }
        }
        z = true;
        if (z) {
            m12598b(c4094b);
            return;
        }
        byte[] encrypt = this.f15265b.encrypt(ControllerCenter.getGlobalEnvStruct().getSecret(), c4094b.f15258c);
        if (encrypt != null) {
            c4094b.m12604a(encrypt);
            c4094b.m12607a(this.f15265b.getDeVal());
        }
        m12598b(c4094b);
    }
}

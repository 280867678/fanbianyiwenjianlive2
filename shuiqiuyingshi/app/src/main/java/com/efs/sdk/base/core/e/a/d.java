package com.efs.sdk.base.core.e.a;

import com.efs.sdk.base.Constants;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.processor.action.ILogEncryptAction;

/* loaded from: classes7.dex */
public final class d extends a {

    /* renamed from: b */
    private ILogEncryptAction f1215b;

    public d() {
        if (ControllerCenter.getGlobalEnvStruct().getLogEncryptAction() == null) {
            this.f1215b = new com.efs.sdk.base.core.e.b();
        } else {
            this.f1215b = ControllerCenter.getGlobalEnvStruct().getLogEncryptAction();
        }
    }

    @Override // com.efs.sdk.base.core.e.a.a
    public final void a(com.efs.sdk.base.core.d.b bVar) {
        boolean z = false;
        if ((1 != bVar.f1209a.e) || "wa".equals(bVar.f1209a.f1207a) || Constants.LOG_TYPE_STARTPERF.equals(bVar.f1209a.f1207a) || ((1 == bVar.f1209a.f1208b && !bVar.f1210b.f1211a) || 1 == bVar.f1209a.c)) {
            z = true;
        }
        if (z) {
            b(bVar);
            return;
        }
        byte[] encrypt = this.f1215b.encrypt(ControllerCenter.getGlobalEnvStruct().getSecret(), bVar.c);
        if (encrypt != null) {
            bVar.a(encrypt);
            bVar.a(this.f1215b.getDeVal());
        }
        b(bVar);
    }
}

package com.vivo.push.p419b;

import com.tencent.connect.common.Constants;
import com.vivo.push.BundleWapper;

/* renamed from: com.vivo.push.b.g */
/* loaded from: classes2.dex */
public final class OnAppReceiveCommand extends OnReceiveCommand {

    /* renamed from: a */
    private String f19060a;

    /* renamed from: b */
    private String f19061b;

    /* renamed from: c */
    private String f19062c;

    @Override // com.vivo.push.p419b.OnReceiveCommand, com.vivo.push.PushCommand
    public final String toString() {
        return "OnBindCommand";
    }

    /* renamed from: a */
    public final String m5392a() {
        return this.f19060a;
    }

    /* renamed from: j_ */
    public final String m5391j_() {
        return this.f19062c;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.vivo.push.p419b.OnReceiveCommand, com.vivo.push.PushCommand
    /* renamed from: a */
    public final void mo5068a(BundleWapper dVar) {
        super.mo5068a(dVar);
        dVar.m5322a("app_id", this.f19060a);
        dVar.m5322a(Constants.PARAM_CLIENT_ID, this.f19061b);
        dVar.m5322a("client_token", this.f19062c);
    }
}

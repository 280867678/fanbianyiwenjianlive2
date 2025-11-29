package com.vivo.push.p419b;

import com.vivo.push.BundleWapper;

/* renamed from: com.vivo.push.b.h */
/* loaded from: classes2.dex */
public final class OnChangePushStatusReceiveCommand extends OnReceiveCommand {

    /* renamed from: a */
    private int f19063a = -1;

    /* renamed from: b */
    private int f19064b = -1;

    @Override // com.vivo.push.p419b.OnReceiveCommand, com.vivo.push.PushCommand
    public final String toString() {
        return "OnChangePushStatusCommand";
    }

    public OnChangePushStatusReceiveCommand() {
        super(12);
    }

    /* renamed from: a */
    public final int m5390a() {
        return this.f19063a;
    }

    /* renamed from: k_ */
    public final int m5389k_() {
        return this.f19064b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.vivo.push.p419b.OnReceiveCommand, com.vivo.push.PushCommand
    /* renamed from: a */
    public final void mo5068a(BundleWapper dVar) {
        super.mo5068a(dVar);
        dVar.m5325a("OnChangePushStatus.EXTRA_REQ_SERVICE_STATUS", this.f19063a);
        dVar.m5325a("OnChangePushStatus.EXTRA_REQ_RECEIVER_STATUS", this.f19064b);
    }
}

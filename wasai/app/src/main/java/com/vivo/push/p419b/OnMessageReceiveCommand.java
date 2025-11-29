package com.vivo.push.p419b;

import com.vivo.push.BundleWapper;
import com.vivo.push.p423f.UnvarnishedMessage;

/* renamed from: com.vivo.push.b.k */
/* loaded from: classes2.dex */
public final class OnMessageReceiveCommand extends OnVerifyReceiveCommand {

    /* renamed from: a */
    protected UnvarnishedMessage f19069a;

    @Override // com.vivo.push.p419b.OnReceiveCommand, com.vivo.push.PushCommand
    public final String toString() {
        return "OnMessageCommand";
    }

    public OnMessageReceiveCommand() {
        super(3);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.vivo.push.p419b.OnVerifyReceiveCommand, com.vivo.push.p419b.OnReceiveCommand, com.vivo.push.PushCommand
    /* renamed from: a */
    public final void mo5068a(BundleWapper dVar) {
        super.mo5068a(dVar);
        dVar.m5322a("msg_v1", this.f19069a.m5238c());
    }

    /* renamed from: a */
    public final String m5381a() {
        UnvarnishedMessage cVar = this.f19069a;
        if (cVar == null) {
            return null;
        }
        return cVar.m5238c();
    }

    /* renamed from: m_ */
    public final UnvarnishedMessage m5380m_() {
        return this.f19069a;
    }
}

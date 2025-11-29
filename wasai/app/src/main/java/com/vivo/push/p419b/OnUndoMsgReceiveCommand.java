package com.vivo.push.p419b;

import com.vivo.push.BundleWapper;

/* renamed from: com.vivo.push.b.q */
/* loaded from: classes2.dex */
public final class OnUndoMsgReceiveCommand extends OnVerifyReceiveCommand {

    /* renamed from: a */
    private long f19081a = -1;

    /* renamed from: b */
    private int f19082b;

    @Override // com.vivo.push.p419b.OnReceiveCommand, com.vivo.push.PushCommand
    public final String toString() {
        return "OnUndoMsgCommand";
    }

    public OnUndoMsgReceiveCommand() {
        super(20);
    }

    /* renamed from: a */
    public final long m5370a() {
        return this.f19081a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.vivo.push.p419b.OnVerifyReceiveCommand, com.vivo.push.p419b.OnReceiveCommand, com.vivo.push.PushCommand
    /* renamed from: a */
    public final void mo5068a(BundleWapper dVar) {
        super.mo5068a(dVar);
        dVar.m5324a("undo_msg_v1", this.f19081a);
        dVar.m5325a("undo_msg_type_v1", this.f19082b);
    }

    /* renamed from: q_ */
    public final String m5369q_() {
        long j = this.f19081a;
        if (j != -1) {
            return String.valueOf(j);
        }
        return null;
    }
}

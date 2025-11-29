package com.vivo.push.p419b;

import com.vivo.push.BundleWapper;

/* renamed from: com.vivo.push.b.r */
/* loaded from: classes2.dex */
public abstract class OnVerifyReceiveCommand extends OnReceiveCommand {

    /* renamed from: a */
    private String f19083a;

    /* renamed from: b */
    private long f19084b;

    public OnVerifyReceiveCommand(int i) {
        super(i);
    }

    /* renamed from: c */
    public final long m5368c() {
        return this.f19084b;
    }

    /* renamed from: f */
    public final String m5367f() {
        return this.f19083a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.vivo.push.p419b.OnReceiveCommand, com.vivo.push.PushCommand
    /* renamed from: a */
    public void mo5068a(BundleWapper dVar) {
        super.mo5068a(dVar);
        dVar.m5322a("OnVerifyCallBackCommand.EXTRA_SECURITY_CONTENT", this.f19083a);
        dVar.m5324a("notify_id", this.f19084b);
    }
}

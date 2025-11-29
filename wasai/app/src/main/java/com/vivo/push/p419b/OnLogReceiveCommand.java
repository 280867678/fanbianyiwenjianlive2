package com.vivo.push.p419b;

import com.vivo.push.BundleWapper;

/* renamed from: com.vivo.push.b.j */
/* loaded from: classes2.dex */
public final class OnLogReceiveCommand extends OnReceiveCommand {

    /* renamed from: a */
    private String f19066a;

    /* renamed from: b */
    private int f19067b = 0;

    /* renamed from: c */
    private boolean f19068c = false;

    @Override // com.vivo.push.p419b.OnReceiveCommand, com.vivo.push.PushCommand
    public final String toString() {
        return "OnLogCommand";
    }

    public OnLogReceiveCommand() {
        super(7);
    }

    /* renamed from: a */
    public final String m5387a() {
        return this.f19066a;
    }

    /* renamed from: a */
    public final void m5385a(String str) {
        this.f19066a = str;
    }

    /* renamed from: l_ */
    public final int m5382l_() {
        return this.f19067b;
    }

    /* renamed from: a */
    public final void m5386a(int i) {
        this.f19067b = i;
    }

    /* renamed from: c */
    public final boolean m5383c() {
        return this.f19068c;
    }

    /* renamed from: a */
    public final void m5384a(boolean z) {
        this.f19068c = z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.vivo.push.p419b.OnReceiveCommand, com.vivo.push.PushCommand
    /* renamed from: a */
    public final void mo5068a(BundleWapper dVar) {
        super.mo5068a(dVar);
        dVar.m5322a("content", this.f19066a);
        dVar.m5325a("log_level", this.f19067b);
        dVar.m5320a("is_server_log", this.f19068c);
    }
}

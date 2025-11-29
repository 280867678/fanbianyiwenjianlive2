package com.vivo.push.p419b;

import com.vivo.push.BundleWapper;
import com.vivo.push.PushCommand;

/* renamed from: com.vivo.push.b.o */
/* loaded from: classes2.dex */
public class OnReceiveCommand extends PushCommand {

    /* renamed from: a */
    private String f19077a = null;

    /* renamed from: b */
    private int f19078b = 0;

    @Override // com.vivo.push.PushCommand
    public String toString() {
        return "OnReceiveCommand";
    }

    public OnReceiveCommand(int i) {
        super(i);
    }

    /* renamed from: d */
    public final String m5374d() {
        return this.f19077a;
    }

    /* renamed from: e */
    public final int m5373e() {
        return this.f19078b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.vivo.push.PushCommand
    /* renamed from: a */
    public void mo5068a(BundleWapper dVar) {
        dVar.m5322a("req_id", this.f19077a);
        dVar.m5325a("status_msg_code", this.f19078b);
    }
}

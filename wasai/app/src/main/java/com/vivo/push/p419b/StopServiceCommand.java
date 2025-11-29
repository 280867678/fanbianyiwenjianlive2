package com.vivo.push.p419b;

import com.vivo.push.BundleWapper;
import com.vivo.push.PushCommand;

/* renamed from: com.vivo.push.b.u */
/* loaded from: classes2.dex */
public final class StopServiceCommand extends PushCommand {

    /* renamed from: a */
    private String f19088a;

    @Override // com.vivo.push.PushCommand
    public final String toString() {
        return "StopServiceCommand";
    }

    public StopServiceCommand(String str) {
        super(2008);
        this.f19088a = str;
    }

    public StopServiceCommand() {
        super(2008);
    }

    @Override // com.vivo.push.PushCommand
    /* renamed from: a */
    protected final void mo5068a(BundleWapper dVar) {
        dVar.m5322a("package_name", this.f19088a);
    }
}

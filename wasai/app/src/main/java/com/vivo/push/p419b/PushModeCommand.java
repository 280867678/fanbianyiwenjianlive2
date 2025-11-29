package com.vivo.push.p419b;

import com.autonavi.amap.mapcore.tools.GLMapStaticValue;
import com.vivo.push.BundleWapper;
import com.vivo.push.PushCommand;

/* renamed from: com.vivo.push.b.s */
/* loaded from: classes2.dex */
public final class PushModeCommand extends PushCommand {

    /* renamed from: a */
    private int f19085a = 0;

    @Override // com.vivo.push.PushCommand
    /* renamed from: b */
    public final boolean mo5067b() {
        return true;
    }

    @Override // com.vivo.push.PushCommand
    public final String toString() {
        return "PushModeCommand";
    }

    public PushModeCommand() {
        super(GLMapStaticValue.MAP_PARAMETERNAME_SATELLITE);
    }

    /* renamed from: a */
    public final int m5366a() {
        return this.f19085a;
    }

    @Override // com.vivo.push.PushCommand
    /* renamed from: a */
    protected final void mo5068a(BundleWapper dVar) {
        dVar.m5325a("com.bbk.push.ikey.MODE_TYPE", this.f19085a);
    }
}

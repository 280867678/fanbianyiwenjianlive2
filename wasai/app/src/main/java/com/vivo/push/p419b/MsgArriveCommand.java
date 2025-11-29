package com.vivo.push.p419b;

import com.autonavi.amap.mapcore.tools.GLMapStaticValue;
import com.vivo.push.BundleWapper;
import com.vivo.push.PushCommand;

/* renamed from: com.vivo.push.b.f */
/* loaded from: classes2.dex */
public final class MsgArriveCommand extends PushCommand {

    /* renamed from: a */
    private String f19059a;

    public MsgArriveCommand() {
        super(GLMapStaticValue.AM_PARAMETERNAME_MAPMODESTATE);
    }

    public MsgArriveCommand(String str) {
        this();
        this.f19059a = str;
    }

    @Override // com.vivo.push.PushCommand
    /* renamed from: a */
    protected final void mo5068a(BundleWapper dVar) {
        dVar.m5322a("MsgArriveCommand.MSG_TAG", this.f19059a);
    }
}

package com.vivo.push.p419b;

import com.vivo.push.BundleWapper;
import java.util.ArrayList;

/* renamed from: com.vivo.push.b.i */
/* loaded from: classes2.dex */
public final class OnListTagReceiveCommand extends OnReceiveCommand {

    /* renamed from: a */
    private ArrayList<String> f19065a;

    @Override // com.vivo.push.p419b.OnReceiveCommand, com.vivo.push.PushCommand
    public final String toString() {
        return "OnListTagCommand";
    }

    public OnListTagReceiveCommand() {
        super(8);
    }

    /* renamed from: a */
    public final ArrayList<String> m5388a() {
        return this.f19065a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.vivo.push.p419b.OnReceiveCommand, com.vivo.push.PushCommand
    /* renamed from: a */
    public final void mo5068a(BundleWapper dVar) {
        super.mo5068a(dVar);
        dVar.m5321a("tags_list", this.f19065a);
    }
}

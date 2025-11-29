package com.vivo.push.p419b;

import com.vivo.push.BundleWapper;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.vivo.push.b.p */
/* loaded from: classes2.dex */
public final class OnTagsReceiveCommand extends OnReceiveCommand {

    /* renamed from: a */
    private ArrayList<String> f19079a;

    /* renamed from: b */
    private ArrayList<String> f19080b;

    @Override // com.vivo.push.p419b.OnReceiveCommand, com.vivo.push.PushCommand
    public final String toString() {
        return "OnSetTagsCommand";
    }

    /* renamed from: a */
    public final ArrayList<String> m5372a() {
        return this.f19079a;
    }

    /* renamed from: p_ */
    public final List<String> m5371p_() {
        return this.f19080b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.vivo.push.p419b.OnReceiveCommand, com.vivo.push.PushCommand
    /* renamed from: a */
    public final void mo5068a(BundleWapper dVar) {
        super.mo5068a(dVar);
        dVar.m5321a("content", this.f19079a);
        dVar.m5321a("error_msg", this.f19080b);
    }
}

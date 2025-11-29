package com.toad.jcchat.p398b;

import android.util.Log;
import co.tinode.tinodesdk.JCCoreApplication;
import co.tinode.tinodesdk.PromisedReply;
import co.tinode.tinodesdk.model.PromisedMessage;

/* renamed from: com.toad.jcchat.b.i */
/* loaded from: classes5.dex */
class C13544i extends PromisedReply.FailureListener<PromisedMessage> {

    /* renamed from: a */
    final /* synthetic */ C13505ac f47202a;

    C13544i(C13505ac acVar) {
        this.f47202a = acVar;
    }

    @Override // co.tinode.tinodesdk.PromisedReply.FailureListener
    public <E extends Exception> PromisedReply<PromisedMessage> onFailure(E e) {
        Log.e("删除结果", "失败");
        this.f47202a.f47147a.mo25772i();
        JCCoreApplication.showJcToast(e.getMessage());
        return null;
    }
}

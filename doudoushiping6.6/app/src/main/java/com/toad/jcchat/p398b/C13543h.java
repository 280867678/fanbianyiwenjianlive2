package com.toad.jcchat.p398b;

import android.util.Log;
import co.tinode.tinodesdk.PromisedReply;
import co.tinode.tinodesdk.model.PromisedMessage;

/* renamed from: com.toad.jcchat.b.h */
/* loaded from: classes5.dex */
class C13543h extends PromisedReply.SuccessListener<PromisedMessage> {

    /* renamed from: a */
    final /* synthetic */ C13505ac f47201a;

    C13543h(C13505ac acVar) {
        this.f47201a = acVar;
    }

    /* renamed from: a */
    public PromisedReply<PromisedMessage> onSuccess(PromisedMessage promisedMessage) {
        Log.e("删除结果", "成功");
        this.f47201a.f47147a.mo25772i();
        return null;
    }
}

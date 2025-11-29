package com.toad.jcchat.p398b;

import co.tinode.tinodesdk.JCCoreInterface;
import co.tinode.tinodesdk.http.RequestCallback;
import co.tinode.tinodesdk.http.ResponseBean;

/* renamed from: com.toad.jcchat.b.n */
/* loaded from: classes5.dex */
class C13571n extends RequestCallback {

    /* renamed from: a */
    final /* synthetic */ int f47262a;

    /* renamed from: b */
    final /* synthetic */ C13568m f47263b;

    C13571n(C13568m mVar, int i) {
        this.f47263b = mVar;
        this.f47262a = i;
    }

    @Override // co.tinode.tinodesdk.http.RequestCallback
    public void onFailure(int i, String str, ResponseBean responseBean) {
        this.f47263b.f47257b.mo25564c();
        this.f47263b.f47257b.mo25566a();
    }

    @Override // co.tinode.tinodesdk.http.RequestCallback
    public void onSuccess(ResponseBean responseBean) {
        this.f47263b.f47257b.mo25564c();
        JCCoreInterface.getInstance().getJcCoreUserData().setAllowGroup(this.f47262a);
    }
}

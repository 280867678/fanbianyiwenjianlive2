package com.toad.jcchat.p398b;

import co.tinode.tinodesdk.http.RequestCallback;
import co.tinode.tinodesdk.http.ResponseBean;
import com.toad.jcchat.C13472a;

/* renamed from: com.toad.jcchat.b.r */
/* loaded from: classes5.dex */
class C13593r extends RequestCallback {

    /* renamed from: a */
    final /* synthetic */ C13586q f47298a;

    C13593r(C13586q qVar) {
        this.f47298a = qVar;
    }

    @Override // co.tinode.tinodesdk.http.RequestCallback
    public void onFailure(int i, String str, ResponseBean responseBean) {
        this.f47298a.f47287a.mo25552b();
    }

    @Override // co.tinode.tinodesdk.http.RequestCallback
    public void onSuccess(ResponseBean responseBean) {
        this.f47298a.f47287a.mo25552b();
        C13472a.m26100a().m26039t();
    }
}

package com.alipay.sdk.p210j;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import com.alipay.android.app.IRemoteServiceCallback;
import com.alipay.sdk.p210j.C1923e;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.alipay.sdk.j.g */
/* loaded from: classes.dex */
public final class BinderC1926g extends IRemoteServiceCallback.Stub {

    /* renamed from: a */
    final /* synthetic */ C1923e f8330a;

    @Override // com.alipay.android.app.IRemoteServiceCallback
    public final boolean isHideLoadingScreen() throws RemoteException {
        return false;
    }

    @Override // com.alipay.android.app.IRemoteServiceCallback
    public final void payEnd(boolean z, String str) throws RemoteException {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public BinderC1926g(C1923e eVar) {
        this.f8330a = eVar;
    }

    @Override // com.alipay.android.app.IRemoteServiceCallback
    public final void startActivity(String str, String str2, int i, Bundle bundle) throws RemoteException {
        Activity activity;
        C1923e.AbstractC1924a aVar;
        Activity activity2;
        Intent intent = new Intent("android.intent.action.MAIN", (Uri) null);
        if (bundle == null) {
            bundle = new Bundle();
        }
        try {
            bundle.putInt("CallingPid", i);
            intent.putExtras(bundle);
        } catch (Exception unused) {
        }
        intent.setClassName(str, str2);
        activity = this.f8330a.f8322a;
        if (activity != null) {
            activity2 = this.f8330a.f8322a;
            activity2.startActivity(intent);
        }
        aVar = this.f8330a.f8326e;
        aVar.mo16373a();
    }
}

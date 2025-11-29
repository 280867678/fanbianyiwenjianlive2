package com.alipay.sdk.util;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.SystemClock;
import com.alipay.android.app.IRemoteServiceCallback;
import com.alipay.sdk.app.p079a.C2728a;
import com.alipay.sdk.app.p079a.C2734c;
import com.alipay.sdk.p086g.C2773a;
import com.alipay.sdk.util.C2789f;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.alipay.sdk.util.i */
/* loaded from: classes2.dex */
public class BinderC2793i extends IRemoteServiceCallback.Stub {

    /* renamed from: a */
    final /* synthetic */ C2789f f5762a;

    @Override // com.alipay.android.app.IRemoteServiceCallback
    public boolean isHideLoadingScreen() throws RemoteException {
        return false;
    }

    @Override // com.alipay.android.app.IRemoteServiceCallback
    public void payEnd(boolean z, String str) throws RemoteException {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public BinderC2793i(C2789f fVar) {
        this.f5762a = fVar;
    }

    @Override // com.alipay.android.app.IRemoteServiceCallback
    public void startActivity(String str, String str2, int i, Bundle bundle) throws RemoteException {
        C2773a aVar;
        Activity activity;
        C2789f.AbstractC2790a aVar2;
        C2773a aVar3;
        C2773a aVar4;
        Activity activity2;
        C2773a aVar5;
        C2773a aVar6;
        Intent intent = new Intent("android.intent.action.MAIN", (Uri) null);
        if (bundle == null) {
            bundle = new Bundle();
        }
        try {
            bundle.putInt("CallingPid", i);
            intent.putExtras(bundle);
        } catch (Exception e) {
            aVar6 = this.f5762a.f5755h;
            C2728a.m66835a(aVar6, C2734c.f5493b, C2734c.f5465R, e);
        }
        intent.setClassName(str, str2);
        try {
            activity = this.f5762a.f5750c;
            if (activity != null) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                activity2 = this.f5762a.f5750c;
                activity2.startActivity(intent);
                aVar5 = this.f5762a.f5755h;
                C2728a.m66831b(aVar5, C2734c.f5493b, "stAct2", "" + (SystemClock.elapsedRealtime() - elapsedRealtime));
            } else {
                aVar3 = this.f5762a.f5755h;
                C2728a.m66836a(aVar3, C2734c.f5493b, "ErrActNull", "");
                aVar4 = this.f5762a.f5755h;
                Context b = aVar4.m66673b();
                if (b != null) {
                    b.startActivity(intent);
                }
            }
            aVar2 = this.f5762a.f5754g;
            aVar2.mo66558b();
        } catch (Throwable th) {
            aVar = this.f5762a.f5755h;
            C2728a.m66835a(aVar, C2734c.f5493b, "ErrActNull", th);
            throw th;
        }
    }
}

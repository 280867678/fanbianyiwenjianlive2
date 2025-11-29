package com.alipay.sdk.util;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.SystemClock;
import com.alipay.android.app.IRemoteServiceCallback;
import com.alipay.sdk.sys.a;
import com.alipay.sdk.util.e;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public class h extends IRemoteServiceCallback.Stub {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ e f406a;

    @Override // com.alipay.android.app.IRemoteServiceCallback
    public boolean isHideLoadingScreen() throws RemoteException {
        return false;
    }

    @Override // com.alipay.android.app.IRemoteServiceCallback
    public void payEnd(boolean z, String str) throws RemoteException {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public h(e eVar) {
        this.f406a = eVar;
    }

    @Override // com.alipay.android.app.IRemoteServiceCallback
    public void startActivity(String str, String str2, int i, Bundle bundle) throws RemoteException {
        a aVar;
        Activity activity;
        e.a aVar2;
        a aVar3;
        a aVar4;
        Activity activity2;
        a aVar5;
        a aVar6;
        Intent intent = new Intent("android.intent.action.MAIN", (Uri) null);
        if (bundle == null) {
            bundle = new Bundle();
        }
        try {
            bundle.putInt("CallingPid", i);
            intent.putExtras(bundle);
        } catch (Exception e) {
            aVar6 = this.f406a.h;
            com.alipay.sdk.app.statistic.a.a(aVar6, "biz", "ErrIntentEx", e);
        }
        intent.setClassName(str, str2);
        try {
            activity = this.f406a.c;
            if (activity != null) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                activity2 = this.f406a.c;
                activity2.startActivity(intent);
                aVar5 = this.f406a.h;
                com.alipay.sdk.app.statistic.a.b(aVar5, "biz", "stAct2", "" + (SystemClock.elapsedRealtime() - elapsedRealtime));
            } else {
                aVar3 = this.f406a.h;
                com.alipay.sdk.app.statistic.a.a(aVar3, "biz", "ErrActNull", "");
                aVar4 = this.f406a.h;
                Context b2 = aVar4.b();
                if (b2 != null) {
                    b2.startActivity(intent);
                }
            }
            aVar2 = this.f406a.g;
            aVar2.b();
        } catch (Throwable th) {
            aVar = this.f406a.h;
            com.alipay.sdk.app.statistic.a.a(aVar, "biz", "ErrActNull", th);
            throw th;
        }
    }
}

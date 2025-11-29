package com.alipay.sdk.util;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.SystemClock;
import com.alipay.android.app.IRemoteServiceCallback;
import com.alipay.sdk.app.statistic.c;
import com.alipay.sdk.sys.a;
import com.alipay.sdk.util.e;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class h extends IRemoteServiceCallback.Stub {
    final /* synthetic */ e a;

    @Override // com.alipay.android.app.IRemoteServiceCallback
    public boolean isHideLoadingScreen() throws RemoteException {
        return false;
    }

    @Override // com.alipay.android.app.IRemoteServiceCallback
    public void payEnd(boolean z, String str) throws RemoteException {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public h(e eVar) {
        this.a = eVar;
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
            aVar6 = this.a.h;
            com.alipay.sdk.app.statistic.a.a(aVar6, c.b, c.R, e);
        }
        intent.setClassName(str, str2);
        try {
            activity = this.a.c;
            if (activity != null) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                activity2 = this.a.c;
                activity2.startActivity(intent);
                aVar5 = this.a.h;
                com.alipay.sdk.app.statistic.a.b(aVar5, c.b, "stAct2", "" + (SystemClock.elapsedRealtime() - elapsedRealtime));
            } else {
                aVar3 = this.a.h;
                com.alipay.sdk.app.statistic.a.a(aVar3, c.b, "ErrActNull", "");
                aVar4 = this.a.h;
                Context b = aVar4.b();
                if (b != null) {
                    b.startActivity(intent);
                }
            }
            aVar2 = this.a.g;
            aVar2.b();
        } catch (Throwable th) {
            aVar = this.a.h;
            com.alipay.sdk.app.statistic.a.a(aVar, c.b, "ErrActNull", th);
            throw th;
        }
    }
}

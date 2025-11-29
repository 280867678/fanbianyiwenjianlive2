package com.alipay.sdk.util;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.SystemClock;
import com.alipay.android.app.IRemoteServiceCallback;
import com.alipay.sdk.app.statistic.C0944a;
import com.alipay.sdk.sys.C0978a;

/* access modifiers changed from: package-private */
/* renamed from: com.alipay.sdk.util.h */
public class BinderC0992h extends IRemoteServiceCallback.Stub {

    /* renamed from: a */
    final /* synthetic */ C0988e f1079a;

    @Override // com.alipay.android.app.IRemoteServiceCallback
    public boolean isHideLoadingScreen() throws RemoteException {
        return false;
    }

    @Override // com.alipay.android.app.IRemoteServiceCallback
    public void payEnd(boolean z, String str) throws RemoteException {
    }

    BinderC0992h(C0988e eVar) {
        this.f1079a = eVar;
    }

    @Override // com.alipay.android.app.IRemoteServiceCallback
    public void startActivity(String str, String str2, int i, Bundle bundle) throws RemoteException {
        Intent intent = new Intent("android.intent.action.MAIN", (Uri) null);
        if (bundle == null) {
            bundle = new Bundle();
        }
        try {
            bundle.putInt("CallingPid", i);
            intent.putExtras(bundle);
        } catch (Exception e) {
            C0944a.m1108a(this.f1079a.f1072h, "biz", "ErrIntentEx", e);
        }
        intent.setClassName(str, str2);
        try {
            if (this.f1079a.f1067c != null) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                this.f1079a.f1067c.startActivity(intent);
                C0978a aVar = this.f1079a.f1072h;
                C0944a.m1112b(aVar, "biz", "stAct2", "" + (SystemClock.elapsedRealtime() - elapsedRealtime));
            } else {
                C0944a.m1107a(this.f1079a.f1072h, "biz", "ErrActNull", "");
                Context b = this.f1079a.f1072h.mo12713b();
                if (b != null) {
                    b.startActivity(intent);
                }
            }
            this.f1079a.f1071g.mo12650b();
        } catch (Throwable th) {
            C0944a.m1108a(this.f1079a.f1072h, "biz", "ErrActNull", th);
            throw th;
        }
    }
}

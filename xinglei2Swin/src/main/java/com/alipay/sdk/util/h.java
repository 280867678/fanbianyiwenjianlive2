package com.alipay.sdk.util;

import android.content.Intent;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.SystemClock;
import com.alipay.android.app.IRemoteServiceCallback.Stub;
import com.alipay.sdk.app.statistic.a;
import com.alipay.sdk.app.statistic.c;

class h extends Stub {
    final /* synthetic */ e a;

    public boolean isHideLoadingScreen() throws RemoteException {
        return false;
    }

    public void payEnd(boolean z, String str) throws RemoteException {
    }

    h(e eVar) {
        this.a = eVar;
    }

    public void startActivity(String str, String str2, int i, Bundle bundle) throws RemoteException {
        String str3 = "ErrActNull";
        String str4 = c.b;
        Intent intent = new Intent("android.intent.action.MAIN", null);
        if (bundle == null) {
            bundle = new Bundle();
        }
        try {
            bundle.putInt("CallingPid", i);
            intent.putExtras(bundle);
        } catch (Throwable e) {
            a.a(this.a.h, str4, c.R, e);
        }
        intent.setClassName(str, str2);
        try {
            str2 = "";
            if (this.a.c != null) {
                i = SystemClock.elapsedRealtime();
                this.a.c.startActivity(intent);
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(str2);
                stringBuilder.append(SystemClock.elapsedRealtime() - i);
                a.b(this.a.h, str4, "stAct2", stringBuilder.toString());
            } else {
                a.a(this.a.h, str4, str3, str2);
                str = this.a.h.b();
                if (str != null) {
                    str.startActivity(intent);
                }
            }
            this.a.g.b();
        } catch (Throwable th) {
            a.a(this.a.h, str4, str3, th);
        }
    }
}

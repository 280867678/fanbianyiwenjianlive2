package com.alipay.sdk.util;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.SystemClock;
import com.alipay.android.app.IRemoteServiceCallback;
import com.alipay.sdk.app.statistic.C0994a;
import com.alipay.sdk.app.statistic.C1000c;
import com.alipay.sdk.sys.C1031a;
import com.alipay.sdk.util.C1042e;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.alipay.sdk.util.h */
/* loaded from: classes.dex */
public class BinderC1046h extends IRemoteServiceCallback.Stub {

    /* renamed from: a */
    final /* synthetic */ C1042e f647a;

    @Override // com.alipay.android.app.IRemoteServiceCallback
    public boolean isHideLoadingScreen() throws RemoteException {
        return false;
    }

    @Override // com.alipay.android.app.IRemoteServiceCallback
    public void payEnd(boolean z, String str) throws RemoteException {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public BinderC1046h(C1042e eVar) {
        this.f647a = eVar;
    }

    @Override // com.alipay.android.app.IRemoteServiceCallback
    public void startActivity(String str, String str2, int i, Bundle bundle) throws RemoteException {
        C1031a aVar;
        Activity activity;
        C1042e.AbstractC1043a aVar2;
        C1031a aVar3;
        C1031a aVar4;
        Activity activity2;
        C1031a aVar5;
        C1031a aVar6;
        Intent intent = new Intent("android.intent.action.MAIN", (Uri) null);
        if (bundle == null) {
            bundle = new Bundle();
        }
        try {
            bundle.putInt("CallingPid", i);
            intent.putExtras(bundle);
        } catch (Exception e) {
            aVar6 = this.f647a.f640h;
            C0994a.m2246a(aVar6, C1000c.f373b, C1000c.f345R, e);
        }
        intent.setClassName(str, str2);
        try {
            activity = this.f647a.f635c;
            if (activity != null) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                activity2 = this.f647a.f635c;
                activity2.startActivity(intent);
                aVar5 = this.f647a.f640h;
                C0994a.m2242b(aVar5, C1000c.f373b, "stAct2", "" + (SystemClock.elapsedRealtime() - elapsedRealtime));
            } else {
                aVar3 = this.f647a.f640h;
                C0994a.m2247a(aVar3, C1000c.f373b, "ErrActNull", "");
                aVar4 = this.f647a.f640h;
                Context b = aVar4.m2098b();
                if (b != null) {
                    b.startActivity(intent);
                }
            }
            aVar2 = this.f647a.f639g;
            aVar2.mo2009b();
        } catch (Throwable th) {
            aVar = this.f647a.f640h;
            C0994a.m2246a(aVar, C1000c.f373b, "ErrActNull", th);
            throw th;
        }
    }
}

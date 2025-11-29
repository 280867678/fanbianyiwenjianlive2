package com.p369ta.utdid2.device;

import android.app.Application;
import com.taobao.sophix.SophixManager;
import com.taobao.sophix.p380e.C6380e;
import p063c.p064a.p073b.p074a.p075a.EnumC1384d;
import p063c.p064a.p073b.p074a.p076b.C1385a;
import p063c.p064a.p073b.p074a.p076b.C1389b;
import p063c.p064a.p073b.p074a.p076b.C1390c;

/* renamed from: com.ta.utdid2.device.SophixInvoker */
/* loaded from: classes.dex */
public class SophixInvoker {
    private static final String TAG = "SophixInvoker";

    public static void invokeAlicloudReport(Application application, String str) {
        C1389b c1389b = new C1389b();
        c1389b.mo6719e("hotfix");
        c1389b.mo6720f(SophixManager.VERSION);
        c1389b.mo6718d(str);
        C1385a.m7233f(application, c1389b);
        C6380e.m27481a(TAG, "device is active.", new Object[0]);
    }

    public static void invokeAlicloudSenderDebug(boolean z) {
        C1390c.m7252b(z ? EnumC1384d.DEBUG : EnumC1384d.WARN);
    }
}

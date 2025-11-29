package com.p373ta.utdid2.device;

import android.app.Application;
import com.taobao.sophix.SophixManager;
import com.taobao.sophix.p384e.C6749e;
import p063c.p064a.p073b.p074a.p075a.EnumC1410d;
import p063c.p064a.p073b.p074a.p076b.C1411a;
import p063c.p064a.p073b.p074a.p076b.C1415b;
import p063c.p064a.p073b.p074a.p076b.C1416c;

/* renamed from: com.ta.utdid2.device.SophixInvoker */
/* loaded from: classes.dex */
public class SophixInvoker {
    private static final String TAG = "SophixInvoker";

    public static void invokeAlicloudReport(Application application, String str) {
        C1415b c1415b = new C1415b();
        c1415b.m21830e("hotfix");
        c1415b.m21829f(SophixManager.VERSION);
        c1415b.m21831d(str);
        C1411a.m21846f(application, c1415b);
        C6749e.m4749a(TAG, "device is active.", new Object[0]);
    }

    public static void invokeAlicloudSenderDebug(boolean z) {
        C1416c.m21827b(z ? EnumC1410d.DEBUG : EnumC1410d.WARN);
    }
}

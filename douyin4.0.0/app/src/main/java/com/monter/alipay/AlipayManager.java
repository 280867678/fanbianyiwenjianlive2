package com.monter.alipay;

import android.app.Activity;
import android.util.Log;
import com.alipay.sdk.app.PayTask;

/* renamed from: com.monter.alipay.a */
/* loaded from: classes2.dex */
public class AlipayManager {

    /* renamed from: a */
    private static final AlipayManager f28403a = new AlipayManager();

    /* compiled from: AlipayManager.java */
    /* renamed from: com.monter.alipay.a$a */
    /* loaded from: classes2.dex */
    public interface AbstractC5034a {
        /* renamed from: a */
        void mo6838a(String str);
    }

    /* renamed from: a */
    public static AlipayManager m12496a() {
        return f28403a;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.monter.alipay.a$1] */
    /* renamed from: a */
    public void m12495a(final String str, final Activity activity, final AbstractC5034a aVar) {
        new Thread() { // from class: com.monter.alipay.a.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                super.run();
                String pay = new PayTask(activity).pay(str, true);
                Log.d("AlipayManager", "AlipayManager = " + pay);
                AbstractC5034a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.mo6838a(pay);
                }
            }
        }.start();
    }
}

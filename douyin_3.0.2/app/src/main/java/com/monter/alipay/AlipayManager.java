package com.monter.alipay;

import android.app.Activity;
import android.util.Log;
import com.alipay.sdk.app.PayTask;

/* renamed from: com.monter.alipay.a */
/* loaded from: classes2.dex */
public class AlipayManager {

    /* renamed from: a */
    private static final AlipayManager f26219a = new AlipayManager();

    /* compiled from: AlipayManager.java */
    /* renamed from: com.monter.alipay.a$a */
    /* loaded from: classes2.dex */
    public interface AbstractC4645a {
        /* renamed from: a */
        void mo6662a(String str);
    }

    /* renamed from: a */
    public static AlipayManager m10084a() {
        return f26219a;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.monter.alipay.a$1] */
    /* renamed from: a */
    public void m10083a(final String str, final Activity activity, final AbstractC4645a aVar) {
        new Thread() { // from class: com.monter.alipay.a.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                super.run();
                String pay = new PayTask(activity).pay(str, true);
                Log.d("AlipayManager", "AlipayManager = " + pay);
                AbstractC4645a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.mo6662a(pay);
                }
            }
        }.start();
    }
}

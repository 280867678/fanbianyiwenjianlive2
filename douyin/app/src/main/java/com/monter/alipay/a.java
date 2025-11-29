package com.monter.alipay;

import android.app.Activity;
import android.util.Log;
import com.alipay.sdk.app.PayTask;

/* compiled from: AlipayManager.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private static final a f8153a = new a();

    /* compiled from: AlipayManager.java */
    /* renamed from: com.monter.alipay.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    class C0279a extends Thread {
        final /* synthetic */ Activity o0;
        final /* synthetic */ String p0;
        final /* synthetic */ b q0;

        C0279a(Activity activity, String str, b bVar) {
            this.o0 = activity;
            this.p0 = str;
            this.q0 = bVar;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            super.run();
            String pay = new PayTask(this.o0).pay(this.p0, true);
            Log.d("AlipayManager", "AlipayManager = " + pay);
            b bVar = this.q0;
            if (bVar != null) {
                bVar.a(pay);
            }
        }
    }

    /* compiled from: AlipayManager.java */
    /* loaded from: classes2.dex */
    public interface b {
        void a(String str);
    }

    public static a a() {
        return f8153a;
    }

    public void a(String str, Activity activity, b bVar) {
        new C0279a(activity, str, bVar).start();
    }
}

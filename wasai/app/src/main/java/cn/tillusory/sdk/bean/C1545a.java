package cn.tillusory.sdk.bean;

import android.widget.Toast;
import cn.tillusory.sdk.TiSDK;
import cn.tillusory.sdk.net.TiToast;

/* renamed from: cn.tillusory.sdk.bean.a */
/* loaded from: classes.dex */
public class C1545a {

    /* renamed from: c */
    private int f7355c;

    /* renamed from: d */
    private String f7356d;

    /* renamed from: e */
    private TiToast f7357e;

    /* renamed from: a */
    private final String f7353a = "InitStatus";

    /* renamed from: b */
    private final String f7354b = "--- 拓幻科技 --- ";

    /* renamed from: f */
    private boolean f7358f = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: cn.tillusory.sdk.bean.a$a */
    /* loaded from: classes.dex */
    public class RunnableC1546a implements Runnable {
        RunnableC1546a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Toast.makeText(TiSDK.getInstance().m17487b(), C1545a.this.f7356d, 1).show();
        }
    }

    /* renamed from: a */
    public int m17471a() {
        return this.f7355c;
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:67:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m17470a(int r3) {
        /*
            Method dump skipped, instructions count: 520
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.tillusory.sdk.bean.C1545a.m17470a(int):void");
    }

    /* renamed from: a */
    public void m17468a(TiToast tiToast) {
        this.f7357e = tiToast;
    }
}

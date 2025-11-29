package com.io.liquidlink.p070e;

import com.io.liquidlink.p072g.C2097b;
import com.pm.liquidlink.listener.GetUpdateApkListener;
import java.io.File;
import java.io.IOException;

/* access modifiers changed from: package-private */
/* renamed from: com.io.liquidlink.e.e */
public class RunnableC2076e implements Runnable {

    /* renamed from: a */
    final /* synthetic */ String f1461a;

    /* renamed from: b */
    final /* synthetic */ String f1462b;

    /* renamed from: c */
    final /* synthetic */ GetUpdateApkListener f1463c;

    RunnableC2076e(HandlerC2072a aVar, String str, String str2, GetUpdateApkListener getUpdateApkListener) {
        this.f1461a = str;
        this.f1462b = str2;
        this.f1463c = getUpdateApkListener;
    }

    public void run() {
        try {
            File file = new File(this.f1461a);
            File file2 = new File(this.f1462b);
            C2097b.m1895a((byte[]) null, file, file2);
            this.f1463c.onGetFinish(file2);
        } catch (IOException e) {
            e.printStackTrace();
            this.f1463c.onGetFinish(null);
        }
    }
}

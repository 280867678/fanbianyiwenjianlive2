package com.p037io.liquidlink.p042e;

import com.p037io.liquidlink.p044g.C3079b;
import com.p054pm.liquidlink.listener.GetUpdateApkListener;
import java.io.File;
import java.io.IOException;

/* renamed from: com.io.liquidlink.e.e */
/* loaded from: classes7.dex */
class RunnableC3058e implements Runnable {

    /* renamed from: a */
    final /* synthetic */ String f1293a;

    /* renamed from: b */
    final /* synthetic */ String f1294b;

    /* renamed from: c */
    final /* synthetic */ GetUpdateApkListener f1295c;

    /* renamed from: d */
    final /* synthetic */ HandlerC3054a f1296d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3058e(HandlerC3054a aVar, String str, String str2, GetUpdateApkListener getUpdateApkListener) {
        this.f1296d = aVar;
        this.f1293a = str;
        this.f1294b = str2;
        this.f1295c = getUpdateApkListener;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            File file = new File(this.f1293a);
            File file2 = new File(this.f1294b);
            C3079b.m1357a((byte[]) null, file, file2);
            this.f1295c.onGetFinish(file2);
        } catch (IOException e) {
            e.printStackTrace();
            this.f1295c.onGetFinish(null);
        }
    }
}

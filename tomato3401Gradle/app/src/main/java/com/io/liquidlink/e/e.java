package com.io.liquidlink.e;

import com.io.liquidlink.g.b;
import com.pm.liquidlink.listener.GetUpdateApkListener;
import java.io.File;
import java.io.IOException;

/* loaded from: classes3.dex */
class e implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ String f531a;

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ String f532b;
    final /* synthetic */ GetUpdateApkListener c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(a aVar, String str, String str2, GetUpdateApkListener getUpdateApkListener) {
        this.f531a = str;
        this.f532b = str2;
        this.c = getUpdateApkListener;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            File file = new File(this.f531a);
            File file2 = new File(this.f532b);
            b.a((byte[]) null, file, file2);
            this.c.onGetFinish(file2);
        } catch (IOException e) {
            e.printStackTrace();
            this.c.onGetFinish(null);
        }
    }
}

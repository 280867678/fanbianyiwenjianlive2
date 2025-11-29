package com.io.liquidlink.e;

import com.io.liquidlink.g.b;
import com.pm.liquidlink.listener.GetUpdateApkListener;
import java.io.File;
import java.io.IOException;

/* loaded from: classes6.dex */
class e implements Runnable {
    final /* synthetic */ String a;
    final /* synthetic */ String b;
    final /* synthetic */ GetUpdateApkListener c;
    final /* synthetic */ a d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(a aVar, String str, String str2, GetUpdateApkListener getUpdateApkListener) {
        this.d = aVar;
        this.a = str;
        this.b = str2;
        this.c = getUpdateApkListener;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            File file = new File(this.a);
            File file2 = new File(this.b);
            b.a((byte[]) null, file, file2);
            this.c.onGetFinish(file2);
        } catch (IOException e) {
            e.printStackTrace();
            this.c.onGetFinish(null);
        }
    }
}

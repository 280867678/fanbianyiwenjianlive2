package com.io.liquidlink.e;

import com.io.liquidlink.g.b;
import com.pm.liquidlink.listener.GetUpdateApkListener;
import java.io.File;
import java.io.IOException;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public class e implements Runnable {

    /* renamed from: a */
    final /* synthetic */ String f502a;

    /* renamed from: b */
    final /* synthetic */ String f503b;
    final /* synthetic */ GetUpdateApkListener c;

    public e(a aVar, String str, String str2, GetUpdateApkListener getUpdateApkListener) {
        this.f502a = str;
        this.f503b = str2;
        this.c = getUpdateApkListener;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            File file = new File(this.f502a);
            File file2 = new File(this.f503b);
            b.a((byte[]) null, file, file2);
            this.c.onGetFinish(file2);
        } catch (IOException e) {
            e.printStackTrace();
            this.c.onGetFinish(null);
        }
    }
}

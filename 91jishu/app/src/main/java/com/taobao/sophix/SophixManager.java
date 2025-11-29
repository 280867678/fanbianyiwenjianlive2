package com.taobao.sophix;

import android.app.Application;
import com.taobao.sophix.p369a.C6370e;

/* loaded from: classes.dex */
public class SophixApplication extends Application {
    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        ((C6370e) SophixManager.getInstance()).m4757b();
    }
}

package com.taobao.sophix;

import android.app.Application;
import com.taobao.sophix.p374a.C6712e;

/* loaded from: classes.dex */
public class SophixApplication extends Application {
    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        ((C6712e) SophixManager.getInstance()).m4886b();
    }
}

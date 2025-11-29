package com.taobao.sophix;

import android.app.Application;
import com.taobao.sophix.p370a.C6343e;

/* loaded from: classes.dex */
public class SophixApplication extends Application {
    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        ((C6343e) SophixManager.getInstance()).mo23302b();
    }
}

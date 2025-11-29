package com.junge.algorithmAide;

import android.app.Application;
import android.content.Context;
import b.a.a.a.a;
import com.junge.algorithmAide.bean.AppData;
import com.junge.algorithmAide.db.DaoMaster;
import com.junge.algorithmAide.db.DaoSession;
import com.junge.algorithmAide.db.DatabaseContext;

/* loaded from: classes.dex */
public class MyApplication extends Application {

    /* renamed from: c  reason: collision with root package name */
    public static MyApplication f2876c;

    /* renamed from: d  reason: collision with root package name */
    public static AppData f2877d;

    /* renamed from: b  reason: collision with root package name */
    public DaoSession f2878b;

    public DaoSession a(String str) {
        DaoSession daoSession = this.f2878b;
        if (daoSession != null) {
            daoSession.getDatabase().close();
        }
        DaoSession newSession = new DaoMaster(new DaoMaster.DevOpenHelper(new DatabaseContext(this), a.f("algorithmAide_", str, ".db")).getWritableDatabase()).newSession();
        this.f2878b = newSession;
        return newSession;
    }

    @Override // android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        f2876c = this;
    }
}

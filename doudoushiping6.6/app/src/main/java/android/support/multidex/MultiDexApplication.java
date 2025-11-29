package android.support.multidex;

import android.app.Application;
import android.content.Context;

/* loaded from: classes3.dex */
public class MultiDexApplication extends Application {
    @Override // android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(context);
        C0524b.m70903a(this);
    }
}

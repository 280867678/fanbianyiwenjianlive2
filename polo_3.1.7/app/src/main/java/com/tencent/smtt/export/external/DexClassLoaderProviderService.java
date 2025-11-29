package com.tencent.smtt.export.external;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.util.Log;
import java.io.File;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public class DexClassLoaderProviderService extends Service {
    public static final String LOGTAG = "dexloader";

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        Log.d("dexloader", "DexClassLoaderProviderService -- onCreate()");
        DexClassLoaderProvider.setForceLoadDexFlag(true, this);
    }

    @Override // android.app.Service
    public void onDestroy() {
        Log.d("dexloader", "DexClassLoaderProviderService -- onDestroy()");
        System.exit(0);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i2, int i3) {
        ArrayList<String> stringArrayListExtra;
        Log.d("dexloader", "DexClassLoaderProviderService -- onStartCommand(" + intent + ")");
        if (intent == null) {
            return 1;
        }
        try {
            stringArrayListExtra = intent.getStringArrayListExtra("dex2oat");
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        if (stringArrayListExtra == null) {
            return 1;
        }
        String str = stringArrayListExtra.get(1);
        String str2 = stringArrayListExtra.get(2);
        String str3 = stringArrayListExtra.get(3);
        Log.d("dexloader", "DexClassLoaderProviderService -- onStartCommand(" + stringArrayListExtra.get(0) + ")");
        ClassLoader classLoader = getClassLoader();
        File file = new File(str2);
        if (!file.exists()) {
            file.mkdirs();
        }
        DexClassLoaderProvider.createDexClassLoader(str, str2, str3, classLoader, getApplicationContext());
        return 1;
    }
}

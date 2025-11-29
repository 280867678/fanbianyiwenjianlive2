package com.tencent.smtt.export.external;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.util.Log;
import java.io.File;
import java.util.ArrayList;

public class DexClassLoaderProviderService extends Service {
    private static final String LOGTAG = "dexloader";

    public IBinder onBind(Intent intent) {
        return null;
    }

    public void onCreate() {
        super.onCreate();
        Log.d(LOGTAG, "DexClassLoaderProviderService -- onCreate()");
        DexClassLoaderProvider.setForceLoadDexFlag(true, this);
    }

    public void onDestroy() {
        Log.d(LOGTAG, "DexClassLoaderProviderService -- onDestroy()");
        System.exit(0);
    }

    public int onStartCommand(Intent intent, int i, int i2) {
        StringBuilder stringBuilder = new StringBuilder();
        String str = "DexClassLoaderProviderService -- onStartCommand(";
        stringBuilder.append(str);
        stringBuilder.append(intent);
        String str2 = ")";
        stringBuilder.append(str2);
        String stringBuilder2 = stringBuilder.toString();
        String str3 = LOGTAG;
        Log.d(str3, stringBuilder2);
        if (intent == null) {
            return 1;
        }
        try {
            ArrayList stringArrayListExtra = intent.getStringArrayListExtra("dex2oat");
            if (stringArrayListExtra == null) {
                return 1;
            }
            String str4 = (String) stringArrayListExtra.get(0);
            String str5 = (String) stringArrayListExtra.get(1);
            String str6 = (String) stringArrayListExtra.get(2);
            String str7 = (String) stringArrayListExtra.get(3);
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append(str);
            stringBuilder3.append(str4);
            stringBuilder3.append(str2);
            Log.d(str3, stringBuilder3.toString());
            ClassLoader classLoader = getClassLoader();
            File file = new File(str6);
            if (!file.exists()) {
                file.mkdirs();
            }
            DexClassLoaderProvider.createDexClassLoader(str5, str6, str7, classLoader, getApplicationContext());
            return 1;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

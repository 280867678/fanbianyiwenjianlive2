package com.tencent.smtt.sdk;

import android.content.Context;
import com.tencent.smtt.utils.TbsLog;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

/* loaded from: classes4.dex */
public abstract class TbsBaseConfig {
    public static final String TAG = "TbsBaseConfig";

    /* renamed from: a */
    public Map<String, String> f1429a;

    /* renamed from: b */
    public Context f1430b;

    /* renamed from: a */
    public static File m875a(Context context, String str) {
        C2626p.m563a();
        File t = C2626p.m495t(context);
        if (t == null) {
            return null;
        }
        File file = new File(t, str);
        if (file.exists()) {
            return file;
        }
        try {
            file.createNewFile();
            return file;
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    public void clear() {
        this.f1429a.clear();
        commit();
    }

    public synchronized void commit() {
        writeTbsDownloadInfo();
    }

    public abstract String getConfigFileName();

    public void init(Context context) {
        this.f1429a = new HashMap();
        Context applicationContext = context.getApplicationContext();
        this.f1430b = applicationContext;
        if (applicationContext == null) {
            this.f1430b = context;
        }
        refreshSyncMap(context);
    }

    public synchronized void refreshSyncMap(Context context) {
        Throwable th;
        File a;
        BufferedInputStream bufferedInputStream = null;
        try {
            a = m875a(this.f1430b, getConfigFileName());
        } catch (Throwable th2) {
            th = th2;
        }
        if (a != null) {
            this.f1429a.clear();
            bufferedInputStream = new BufferedInputStream(new FileInputStream(a));
            try {
                Properties properties = new Properties();
                properties.load(bufferedInputStream);
                for (String str : properties.stringPropertyNames()) {
                    this.f1429a.put(str, properties.getProperty(str));
                }
                try {
                    bufferedInputStream.close();
                } catch (Exception e) {
                    e = e;
                    e.printStackTrace();
                }
            } catch (Throwable th3) {
                th = th3;
                th.printStackTrace();
                if (bufferedInputStream != null) {
                    try {
                        bufferedInputStream.close();
                    } catch (Exception e2) {
                        e = e2;
                        e.printStackTrace();
                    }
                }
            }
        }
    }

    public synchronized void writeTbsDownloadInfo() {
        Throwable th;
        BufferedOutputStream bufferedOutputStream;
        File a;
        Properties properties;
        TbsLog.m215i(TAG, "writeTbsDownloadInfo #1");
        BufferedInputStream bufferedInputStream = null;
        try {
            a = m875a(this.f1430b, getConfigFileName());
        } catch (Throwable th2) {
            th = th2;
            bufferedOutputStream = null;
        }
        if (a != null) {
            BufferedInputStream bufferedInputStream2 = new BufferedInputStream(new FileInputStream(a));
            try {
                properties = new Properties();
                properties.load(bufferedInputStream2);
                properties.clear();
                for (String str : this.f1429a.keySet()) {
                    String str2 = this.f1429a.get(str);
                    properties.setProperty(str, "" + ((Object) str2));
                    TbsLog.m215i(TAG, "writeTbsDownloadInfo key is " + str + " value is " + ((Object) str2));
                }
                this.f1429a.clear();
                bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(a));
            } catch (Throwable th3) {
                th = th3;
                bufferedOutputStream = null;
            }
            try {
                properties.store(bufferedOutputStream, (String) null);
                try {
                    bufferedInputStream2.close();
                } catch (Exception e) {
                    e.printStackTrace();
                }
                try {
                    bufferedOutputStream.close();
                } catch (Exception e2) {
                    e = e2;
                    e.printStackTrace();
                }
            } catch (Throwable th4) {
                th = th4;
                bufferedInputStream = bufferedInputStream2;
                th.printStackTrace();
                if (bufferedInputStream != null) {
                    try {
                        bufferedInputStream.close();
                    } catch (Exception e3) {
                        e3.printStackTrace();
                    }
                }
                if (bufferedOutputStream != null) {
                    try {
                        bufferedOutputStream.close();
                    } catch (Exception e4) {
                        e = e4;
                        e.printStackTrace();
                    }
                }
            }
        }
    }
}

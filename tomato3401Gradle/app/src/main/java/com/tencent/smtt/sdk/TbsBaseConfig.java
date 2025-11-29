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

/* loaded from: classes3.dex */
public abstract class TbsBaseConfig {
    public static final String TAG = "TbsBaseConfig";

    /* renamed from: a  reason: collision with root package name */
    Map<String, String> f1699a;

    /* renamed from: b  reason: collision with root package name */
    private Context f1700b;

    private static File a(Context context, String str) {
        o.a();
        File s = o.s(context);
        if (s == null) {
            return null;
        }
        File file = new File(s, str);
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
        this.f1699a.clear();
        commit();
    }

    public synchronized void commit() {
        writeTbsDownloadInfo();
    }

    public abstract String getConfigFileName();

    public void init(Context context) {
        this.f1699a = new HashMap();
        this.f1700b = context.getApplicationContext();
        if (this.f1700b == null) {
            this.f1700b = context;
        }
        refreshSyncMap(context);
    }

    public synchronized void refreshSyncMap(Context context) {
        Throwable th;
        File a2;
        BufferedInputStream bufferedInputStream = null;
        try {
            a2 = a(this.f1700b, getConfigFileName());
        } catch (Throwable th2) {
            th = th2;
        }
        if (a2 != null) {
            this.f1699a.clear();
            bufferedInputStream = new BufferedInputStream(new FileInputStream(a2));
            try {
                Properties properties = new Properties();
                properties.load(bufferedInputStream);
                for (String str : properties.stringPropertyNames()) {
                    this.f1699a.put(str, properties.getProperty(str));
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
        BufferedInputStream bufferedInputStream;
        Throwable th;
        File a2;
        TbsLog.i(TAG, "writeTbsDownloadInfo #1");
        BufferedOutputStream bufferedOutputStream = null;
        try {
            a2 = a(this.f1700b, getConfigFileName());
        } catch (Throwable th2) {
            th = th2;
            bufferedInputStream = null;
        }
        if (a2 != null) {
            bufferedInputStream = new BufferedInputStream(new FileInputStream(a2));
            try {
                Properties properties = new Properties();
                properties.load(bufferedInputStream);
                properties.clear();
                for (String str : this.f1699a.keySet()) {
                    String str2 = this.f1699a.get(str);
                    properties.setProperty(str, "" + ((Object) str2));
                    TbsLog.i(TAG, "writeTbsDownloadInfo key is " + str + " value is " + ((Object) str2));
                }
                this.f1699a.clear();
                BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(new FileOutputStream(a2));
                try {
                    properties.store(bufferedOutputStream2, (String) null);
                    try {
                        bufferedInputStream.close();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    try {
                        bufferedOutputStream2.close();
                    } catch (Exception e2) {
                        e = e2;
                        e.printStackTrace();
                    }
                } catch (Throwable th3) {
                    th = th3;
                    bufferedOutputStream = bufferedOutputStream2;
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
            } catch (Throwable th4) {
                th = th4;
            }
        }
    }
}

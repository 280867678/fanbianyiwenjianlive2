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

public abstract class TbsBaseConfig {
    public static final String TAG = "TbsBaseConfig";

    /* renamed from: a */
    Map<String, String> f2219a;

    /* renamed from: b */
    private Context f2220b;

    /* renamed from: a */
    private static File m2340a(Context context, String str) {
        C4678o.m2633a();
        File s = C4678o.m2656s(context);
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
        this.f2219a.clear();
        commit();
    }

    public synchronized void commit() {
        writeTbsDownloadInfo();
    }

    public abstract String getConfigFileName();

    public void init(Context context) {
        this.f2219a = new HashMap();
        this.f2220b = context.getApplicationContext();
        if (this.f2220b == null) {
            this.f2220b = context;
        }
        refreshSyncMap(context);
    }

    /* JADX WARNING: Removed duplicated region for block: B:24:0x0059 A[SYNTHETIC, Splitter:B:24:0x0059] */
    public synchronized void refreshSyncMap(Context context) {
        Throwable th;
        BufferedInputStream bufferedInputStream;
        try {
            File a = m2340a(this.f2220b, getConfigFileName());
            if (a != null) {
                this.f2219a.clear();
                bufferedInputStream = new BufferedInputStream(new FileInputStream(a));
                try {
                    Properties properties = new Properties();
                    properties.load(bufferedInputStream);
                    for (String str : properties.stringPropertyNames()) {
                        this.f2219a.put(str, properties.getProperty(str));
                    }
                    try {
                        bufferedInputStream.close();
                    } catch (Exception e) {
                        e = e;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        th.printStackTrace();
                        if (bufferedInputStream != null) {
                        }
                    } catch (Throwable th3) {
                        if (bufferedInputStream != null) {
                            try {
                                bufferedInputStream.close();
                            } catch (Exception e2) {
                                e2.printStackTrace();
                            }
                        }
                        throw th3;
                    }
                }
            }
            return;
        } catch (Throwable th4) {
            bufferedInputStream = null;
            th = th4;
            th.printStackTrace();
            if (bufferedInputStream != null) {
                try {
                    bufferedInputStream.close();
                } catch (Exception e3) {
                    e = e3;
                }
            }
        }
        e.printStackTrace();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v3, resolved type: java.io.BufferedOutputStream */
    /* JADX DEBUG: Multi-variable search result rejected for r2v3, resolved type: java.util.Properties */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00b2 A[SYNTHETIC, Splitter:B:35:0x00b2] */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00bc A[SYNTHETIC, Splitter:B:40:0x00bc] */
    public synchronized void writeTbsDownloadInfo() {
        BufferedInputStream bufferedInputStream;
        Throwable th;
        Properties properties;
        BufferedOutputStream bufferedOutputStream;
        TbsLog.m2975i(TAG, "writeTbsDownloadInfo #1");
        BufferedOutputStream bufferedOutputStream2 = 0;
        bufferedOutputStream2 = 0;
        try {
            File a = m2340a(this.f2220b, getConfigFileName());
            if (a != null) {
                bufferedInputStream = new BufferedInputStream(new FileInputStream(a));
                try {
                    properties = new Properties();
                    properties.load(bufferedInputStream);
                    properties.clear();
                    for (String str : this.f2219a.keySet()) {
                        String str2 = this.f2219a.get(str);
                        properties.setProperty(str, "" + ((Object) str2));
                        TbsLog.m2975i(TAG, "writeTbsDownloadInfo key is " + str + " value is " + ((Object) str2));
                    }
                    this.f2219a.clear();
                    bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(a));
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        th.printStackTrace();
                    } finally {
                        if (bufferedInputStream != null) {
                            try {
                                bufferedInputStream.close();
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }
                        if (bufferedOutputStream2 != 0) {
                            try {
                                bufferedOutputStream2.close();
                            } catch (Exception e2) {
                                e2.printStackTrace();
                            }
                        }
                    }
                }
                try {
                    properties.store(bufferedOutputStream, (String) bufferedOutputStream2);
                    try {
                        bufferedInputStream.close();
                    } catch (Exception e3) {
                        e3.printStackTrace();
                    }
                    try {
                        bufferedOutputStream.close();
                    } catch (Exception e4) {
                        e = e4;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    bufferedOutputStream2 = bufferedOutputStream;
                    th.printStackTrace();
                }
            }
        } catch (Throwable th4) {
            th = th4;
            bufferedInputStream = bufferedOutputStream2;
            th.printStackTrace();
        }
    }
}

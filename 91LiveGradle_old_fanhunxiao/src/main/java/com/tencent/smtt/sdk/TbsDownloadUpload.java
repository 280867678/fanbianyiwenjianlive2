package com.tencent.smtt.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import com.tencent.smtt.sdk.TbsListener;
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

public class TbsDownloadUpload {

    /* renamed from: b */
    private static TbsDownloadUpload f2233b;

    /* renamed from: a */
    Map<String, Object> f2234a = new HashMap();

    /* renamed from: c */
    private Context f2235c;

    /* renamed from: d */
    private int f2236d;

    /* renamed from: e */
    private int f2237e;

    /* renamed from: f */
    private int f2238f;

    /* renamed from: g */
    private int f2239g;

    /* renamed from: h */
    private int f2240h;

    /* renamed from: i */
    private int f2241i;
    public SharedPreferences mPreferences;

    public interface TbsUploadKey {
        public static final String KEY_LOCAL_CORE_VERSION = "tbs_local_core_version";
        public static final String KEY_NEEDDOWNLOAD_CODE = "tbs_needdownload_code";
        public static final String KEY_NEEDDOWNLOAD_RETURN = "tbs_needdownload_return";
        public static final String KEY_NEEDDOWNLOAD_SENT = "tbs_needdownload_sent";
        public static final String KEY_STARTDOWNLOAD_CODE = "tbs_startdownload_code";
        public static final String KEY_STARTDOWNLOAD_SENT = "tbs_startdownload_sent";
    }

    public TbsDownloadUpload(Context context) {
        this.mPreferences = context.getSharedPreferences("tbs_download_upload", 4);
        this.f2235c = context.getApplicationContext();
        if (this.f2235c == null) {
            this.f2235c = context;
        }
    }

    /* renamed from: a */
    private static File m2344a(Context context, String str) {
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

    public static synchronized void clear() {
        synchronized (TbsDownloadUpload.class) {
            f2233b = null;
        }
    }

    public static synchronized TbsDownloadUpload getInstance() {
        TbsDownloadUpload tbsDownloadUpload;
        synchronized (TbsDownloadUpload.class) {
            tbsDownloadUpload = f2233b;
        }
        return tbsDownloadUpload;
    }

    public static synchronized TbsDownloadUpload getInstance(Context context) {
        TbsDownloadUpload tbsDownloadUpload;
        synchronized (TbsDownloadUpload.class) {
            if (f2233b == null) {
                f2233b = new TbsDownloadUpload(context);
            }
            tbsDownloadUpload = f2233b;
        }
        return tbsDownloadUpload;
    }

    public void clearUploadCode() {
        this.f2234a.put(TbsUploadKey.KEY_NEEDDOWNLOAD_CODE, 0);
        this.f2234a.put(TbsUploadKey.KEY_STARTDOWNLOAD_CODE, 0);
        this.f2234a.put(TbsUploadKey.KEY_NEEDDOWNLOAD_RETURN, 0);
        this.f2234a.put(TbsUploadKey.KEY_NEEDDOWNLOAD_SENT, 0);
        this.f2234a.put(TbsUploadKey.KEY_STARTDOWNLOAD_SENT, 0);
        this.f2234a.put(TbsUploadKey.KEY_LOCAL_CORE_VERSION, 0);
        writeTbsDownloadInfo();
    }

    public synchronized void commit() {
        writeTbsDownloadInfo();
    }

    public synchronized int getLocalCoreVersion() {
        return this.f2241i;
    }

    public synchronized int getNeedDownloadCode() {
        if (this.f2239g == 1) {
            return TbsListener.ErrorCode.NEEDDOWNLOAD_9;
        }
        return this.f2236d;
    }

    public synchronized int getNeedDownloadReturn() {
        return this.f2238f;
    }

    public synchronized int getStartDownloadCode() {
        if (this.f2240h == 1) {
            return TbsListener.ErrorCode.STARTDOWNLOAD_9;
        }
        return this.f2237e;
    }

    /* JADX WARNING: Removed duplicated region for block: B:38:0x00e4 A[SYNTHETIC, Splitter:B:38:0x00e4] */
    public synchronized void readTbsDownloadInfo(Context context) {
        Throwable th;
        BufferedInputStream bufferedInputStream;
        try {
            File a = m2344a(this.f2235c, "download_upload");
            if (a != null) {
                bufferedInputStream = new BufferedInputStream(new FileInputStream(a));
                try {
                    Properties properties = new Properties();
                    properties.load(bufferedInputStream);
                    String property = properties.getProperty(TbsUploadKey.KEY_NEEDDOWNLOAD_CODE, "");
                    if (!"".equals(property)) {
                        this.f2236d = Math.max(Integer.parseInt(property), 0);
                    }
                    String property2 = properties.getProperty(TbsUploadKey.KEY_STARTDOWNLOAD_CODE, "");
                    if (!"".equals(property2)) {
                        this.f2237e = Math.max(Integer.parseInt(property2), 0);
                    }
                    String property3 = properties.getProperty(TbsUploadKey.KEY_NEEDDOWNLOAD_RETURN, "");
                    if (!"".equals(property3)) {
                        this.f2238f = Math.max(Integer.parseInt(property3), 0);
                    }
                    String property4 = properties.getProperty(TbsUploadKey.KEY_NEEDDOWNLOAD_SENT, "");
                    if (!"".equals(property4)) {
                        this.f2239g = Math.max(Integer.parseInt(property4), 0);
                    }
                    String property5 = properties.getProperty(TbsUploadKey.KEY_STARTDOWNLOAD_SENT, "");
                    if (!"".equals(property5)) {
                        this.f2240h = Math.max(Integer.parseInt(property5), 0);
                    }
                    String property6 = properties.getProperty(TbsUploadKey.KEY_LOCAL_CORE_VERSION, "");
                    if (!"".equals(property6)) {
                        this.f2241i = Math.max(Integer.parseInt(property6), 0);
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
                            try {
                                bufferedInputStream.close();
                            } catch (Exception e2) {
                                e = e2;
                            }
                        }
                    } catch (Throwable th3) {
                        if (bufferedInputStream != null) {
                            try {
                                bufferedInputStream.close();
                            } catch (Exception e3) {
                                e3.printStackTrace();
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
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00ae A[SYNTHETIC, Splitter:B:35:0x00ae] */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00b8 A[SYNTHETIC, Splitter:B:40:0x00b8] */
    public synchronized void writeTbsDownloadInfo() {
        BufferedInputStream bufferedInputStream;
        Throwable th;
        TbsLog.m2975i("TbsDownloadUpload", "writeTbsDownloadInfo #1");
        BufferedOutputStream bufferedOutputStream = 0;
        bufferedOutputStream = 0;
        try {
            File a = m2344a(this.f2235c, "download_upload");
            if (a != null) {
                bufferedInputStream = new BufferedInputStream(new FileInputStream(a));
                try {
                    Properties properties = new Properties();
                    properties.load(bufferedInputStream);
                    for (String str : this.f2234a.keySet()) {
                        Object obj = this.f2234a.get(str);
                        properties.setProperty(str, "" + obj);
                        TbsLog.m2975i("TbsDownloadUpload", "writeTbsDownloadInfo key is " + str + " value is " + obj);
                    }
                    this.f2234a.clear();
                    BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(new FileOutputStream(a));
                    try {
                        properties.store(bufferedOutputStream2, (String) bufferedOutputStream);
                        try {
                            bufferedInputStream.close();
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        try {
                            bufferedOutputStream2.close();
                        } catch (Exception e2) {
                            e = e2;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        bufferedOutputStream = bufferedOutputStream2;
                        try {
                            th.printStackTrace();
                        } finally {
                            if (bufferedInputStream != null) {
                                try {
                                    bufferedInputStream.close();
                                } catch (Exception e3) {
                                    e3.printStackTrace();
                                }
                            }
                            if (bufferedOutputStream != 0) {
                                try {
                                    bufferedOutputStream.close();
                                } catch (Exception e4) {
                                    e4.printStackTrace();
                                }
                            }
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    th.printStackTrace();
                }
            }
        } catch (Throwable th4) {
            th = th4;
            bufferedInputStream = bufferedOutputStream;
            th.printStackTrace();
        }
    }
}

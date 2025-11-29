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

/* loaded from: classes2.dex */
public class TbsDownloadUpload {

    /* renamed from: b */
    public static TbsDownloadUpload f10888b;

    /* renamed from: a */
    public Map<String, Object> f10889a = new HashMap();

    /* renamed from: c */
    public Context f10890c;

    /* renamed from: d */
    public int f10891d;

    /* renamed from: e */
    public int f10892e;

    /* renamed from: f */
    public int f10893f;

    /* renamed from: g */
    public int f10894g;

    /* renamed from: h */
    public int f10895h;

    /* renamed from: i */
    public int f10896i;
    public SharedPreferences mPreferences;

    /* loaded from: classes2.dex */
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
        this.f10890c = context.getApplicationContext();
        if (this.f10890c == null) {
            this.f10890c = context;
        }
    }

    /* renamed from: a */
    public static File m11956a(Context context, String str) {
        C3741o.m11672a();
        File s = C3741o.m11606s(context);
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
            f10888b = null;
        }
    }

    public static synchronized TbsDownloadUpload getInstance() {
        TbsDownloadUpload tbsDownloadUpload;
        synchronized (TbsDownloadUpload.class) {
            tbsDownloadUpload = f10888b;
        }
        return tbsDownloadUpload;
    }

    public static synchronized TbsDownloadUpload getInstance(Context context) {
        TbsDownloadUpload tbsDownloadUpload;
        synchronized (TbsDownloadUpload.class) {
            if (f10888b == null) {
                f10888b = new TbsDownloadUpload(context);
            }
            tbsDownloadUpload = f10888b;
        }
        return tbsDownloadUpload;
    }

    public void clearUploadCode() {
        this.f10889a.put(TbsUploadKey.KEY_NEEDDOWNLOAD_CODE, 0);
        this.f10889a.put(TbsUploadKey.KEY_STARTDOWNLOAD_CODE, 0);
        this.f10889a.put(TbsUploadKey.KEY_NEEDDOWNLOAD_RETURN, 0);
        this.f10889a.put(TbsUploadKey.KEY_NEEDDOWNLOAD_SENT, 0);
        this.f10889a.put(TbsUploadKey.KEY_STARTDOWNLOAD_SENT, 0);
        this.f10889a.put(TbsUploadKey.KEY_LOCAL_CORE_VERSION, 0);
        writeTbsDownloadInfo();
    }

    public synchronized void commit() {
        writeTbsDownloadInfo();
    }

    public synchronized int getLocalCoreVersion() {
        return this.f10896i;
    }

    public synchronized int getNeedDownloadCode() {
        if (this.f10894g == 1) {
            return 148;
        }
        return this.f10891d;
    }

    public synchronized int getNeedDownloadReturn() {
        return this.f10893f;
    }

    public synchronized int getStartDownloadCode() {
        if (this.f10895h == 1) {
            return TbsListener.ErrorCode.STARTDOWNLOAD_9;
        }
        return this.f10892e;
    }

    public synchronized void readTbsDownloadInfo(Context context) {
        Throwable th;
        File a;
        BufferedInputStream bufferedInputStream = null;
        try {
            a = m11956a(this.f10890c, "download_upload");
        } catch (Throwable th2) {
            th = th2;
        }
        if (a != null) {
            bufferedInputStream = new BufferedInputStream(new FileInputStream(a));
            try {
                Properties properties = new Properties();
                properties.load(bufferedInputStream);
                String property = properties.getProperty(TbsUploadKey.KEY_NEEDDOWNLOAD_CODE, "");
                if (!"".equals(property)) {
                    this.f10891d = Math.max(Integer.parseInt(property), 0);
                }
                String property2 = properties.getProperty(TbsUploadKey.KEY_STARTDOWNLOAD_CODE, "");
                if (!"".equals(property2)) {
                    this.f10892e = Math.max(Integer.parseInt(property2), 0);
                }
                String property3 = properties.getProperty(TbsUploadKey.KEY_NEEDDOWNLOAD_RETURN, "");
                if (!"".equals(property3)) {
                    this.f10893f = Math.max(Integer.parseInt(property3), 0);
                }
                String property4 = properties.getProperty(TbsUploadKey.KEY_NEEDDOWNLOAD_SENT, "");
                if (!"".equals(property4)) {
                    this.f10894g = Math.max(Integer.parseInt(property4), 0);
                }
                String property5 = properties.getProperty(TbsUploadKey.KEY_STARTDOWNLOAD_SENT, "");
                if (!"".equals(property5)) {
                    this.f10895h = Math.max(Integer.parseInt(property5), 0);
                }
                String property6 = properties.getProperty(TbsUploadKey.KEY_LOCAL_CORE_VERSION, "");
                if (!"".equals(property6)) {
                    this.f10896i = Math.max(Integer.parseInt(property6), 0);
                }
            } catch (Throwable th3) {
                th = th3;
                th.printStackTrace();
                if (bufferedInputStream != null) {
                    try {
                        bufferedInputStream.close();
                    } catch (Exception e) {
                        e = e;
                        e.printStackTrace();
                    }
                }
            }
            try {
                bufferedInputStream.close();
            } catch (Exception e2) {
                e = e2;
                e.printStackTrace();
            }
        }
    }

    public synchronized void writeTbsDownloadInfo() {
        BufferedInputStream bufferedInputStream;
        Throwable th;
        File a;
        TbsLog.m11334i("TbsDownloadUpload", "writeTbsDownloadInfo #1");
        BufferedOutputStream bufferedOutputStream = null;
        try {
            a = m11956a(this.f10890c, "download_upload");
        } catch (Throwable th2) {
            th = th2;
            bufferedInputStream = null;
        }
        if (a != null) {
            bufferedInputStream = new BufferedInputStream(new FileInputStream(a));
            try {
                Properties properties = new Properties();
                properties.load(bufferedInputStream);
                for (String str : this.f10889a.keySet()) {
                    Object obj = this.f10889a.get(str);
                    properties.setProperty(str, "" + obj);
                    TbsLog.m11334i("TbsDownloadUpload", "writeTbsDownloadInfo key is " + str + " value is " + obj);
                }
                this.f10889a.clear();
                BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(new FileOutputStream(a));
                try {
                    properties.store(bufferedOutputStream2, (String) null);
                    try {
                        bufferedInputStream.close();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                } catch (Throwable th3) {
                    th = th3;
                    bufferedOutputStream = bufferedOutputStream2;
                    th.printStackTrace();
                    if (bufferedInputStream != null) {
                        try {
                            bufferedInputStream.close();
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                    }
                    if (bufferedOutputStream != null) {
                        try {
                            bufferedOutputStream.close();
                        } catch (Exception e3) {
                            e = e3;
                            e.printStackTrace();
                        }
                    }
                }
                try {
                    bufferedOutputStream2.close();
                } catch (Exception e4) {
                    e = e4;
                    e.printStackTrace();
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }
    }
}

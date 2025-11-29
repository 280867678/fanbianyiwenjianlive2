package com.tencent.smtt.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

/* loaded from: classes3.dex */
public class TbsDownloadUpload {

    /* renamed from: b */
    private static TbsDownloadUpload f45940b;

    /* renamed from: a */
    Map<String, Object> f45941a = new HashMap();

    /* renamed from: c */
    private Context f45942c;

    /* renamed from: d */
    private int f45943d;

    /* renamed from: e */
    private int f45944e;

    /* renamed from: f */
    private int f45945f;

    /* renamed from: g */
    private int f45946g;

    /* renamed from: h */
    private int f45947h;

    /* renamed from: i */
    private int f45948i;
    public SharedPreferences mPreferences;

    /* loaded from: classes5.dex */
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
        this.f45942c = context.getApplicationContext();
        if (this.f45942c == null) {
            this.f45942c = context;
        }
    }

    /* renamed from: a */
    private static File m27217a(Context context, String str) {
        C13217o.m26933a();
        File s = C13217o.m26867s(context);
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
            f45940b = null;
        }
    }

    public static synchronized TbsDownloadUpload getInstance() {
        TbsDownloadUpload tbsDownloadUpload;
        synchronized (TbsDownloadUpload.class) {
            tbsDownloadUpload = f45940b;
        }
        return tbsDownloadUpload;
    }

    public static synchronized TbsDownloadUpload getInstance(Context context) {
        TbsDownloadUpload tbsDownloadUpload;
        synchronized (TbsDownloadUpload.class) {
            if (f45940b == null) {
                f45940b = new TbsDownloadUpload(context);
            }
            tbsDownloadUpload = f45940b;
        }
        return tbsDownloadUpload;
    }

    public void clearUploadCode() {
        this.f45941a.put(TbsUploadKey.KEY_NEEDDOWNLOAD_CODE, 0);
        this.f45941a.put(TbsUploadKey.KEY_STARTDOWNLOAD_CODE, 0);
        this.f45941a.put(TbsUploadKey.KEY_NEEDDOWNLOAD_RETURN, 0);
        this.f45941a.put(TbsUploadKey.KEY_NEEDDOWNLOAD_SENT, 0);
        this.f45941a.put(TbsUploadKey.KEY_STARTDOWNLOAD_SENT, 0);
        this.f45941a.put(TbsUploadKey.KEY_LOCAL_CORE_VERSION, 0);
        writeTbsDownloadInfo();
    }

    public synchronized void commit() {
        writeTbsDownloadInfo();
    }

    public synchronized int getLocalCoreVersion() {
        return this.f45948i;
    }

    public synchronized int getNeedDownloadCode() {
        if (this.f45946g == 1) {
            return 148;
        }
        return this.f45943d;
    }

    public synchronized int getNeedDownloadReturn() {
        return this.f45945f;
    }

    public synchronized int getStartDownloadCode() {
        if (this.f45947h == 1) {
            return 168;
        }
        return this.f45944e;
    }

    public synchronized void readTbsDownloadInfo(Context context) {
        Throwable th;
        File a;
        BufferedInputStream bufferedInputStream = null;
        try {
            a = m27217a(this.f45942c, "download_upload");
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
                    this.f45943d = Math.max(Integer.parseInt(property), 0);
                }
                String property2 = properties.getProperty(TbsUploadKey.KEY_STARTDOWNLOAD_CODE, "");
                if (!"".equals(property2)) {
                    this.f45944e = Math.max(Integer.parseInt(property2), 0);
                }
                String property3 = properties.getProperty(TbsUploadKey.KEY_NEEDDOWNLOAD_RETURN, "");
                if (!"".equals(property3)) {
                    this.f45945f = Math.max(Integer.parseInt(property3), 0);
                }
                String property4 = properties.getProperty(TbsUploadKey.KEY_NEEDDOWNLOAD_SENT, "");
                if (!"".equals(property4)) {
                    this.f45946g = Math.max(Integer.parseInt(property4), 0);
                }
                String property5 = properties.getProperty(TbsUploadKey.KEY_STARTDOWNLOAD_SENT, "");
                if (!"".equals(property5)) {
                    this.f45947h = Math.max(Integer.parseInt(property5), 0);
                }
                String property6 = properties.getProperty(TbsUploadKey.KEY_LOCAL_CORE_VERSION, "");
                if (!"".equals(property6)) {
                    this.f45948i = Math.max(Integer.parseInt(property6), 0);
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

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:22:0x009b
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:92)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    public synchronized void writeTbsDownloadInfo() {
        /*
            Method dump skipped, instructions count: 227
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.TbsDownloadUpload.writeTbsDownloadInfo():void");
    }
}

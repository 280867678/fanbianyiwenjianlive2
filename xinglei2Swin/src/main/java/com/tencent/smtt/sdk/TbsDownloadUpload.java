package com.tencent.smtt.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import com.tencent.smtt.sdk.TbsListener.ErrorCode;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

public class TbsDownloadUpload {
    private static TbsDownloadUpload b;
    Map<String, Object> a = new HashMap();
    private Context c;
    private int d;
    private int e;
    private int f;
    private int g;
    private int h;
    private int i;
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
        this.c = context.getApplicationContext();
        if (this.c == null) {
            this.c = context;
        }
    }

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

    public static synchronized void clear() {
        synchronized (TbsDownloadUpload.class) {
            b = null;
        }
    }

    public static synchronized TbsDownloadUpload getInstance() {
        TbsDownloadUpload tbsDownloadUpload;
        synchronized (TbsDownloadUpload.class) {
            tbsDownloadUpload = b;
        }
        return tbsDownloadUpload;
    }

    public static synchronized TbsDownloadUpload getInstance(Context context) {
        TbsDownloadUpload tbsDownloadUpload;
        synchronized (TbsDownloadUpload.class) {
            if (b == null) {
                b = new TbsDownloadUpload(context);
            }
            tbsDownloadUpload = b;
        }
        return tbsDownloadUpload;
    }

    public void clearUploadCode() {
        Map map = this.a;
        Integer valueOf = Integer.valueOf(0);
        map.put(TbsUploadKey.KEY_NEEDDOWNLOAD_CODE, valueOf);
        this.a.put(TbsUploadKey.KEY_STARTDOWNLOAD_CODE, valueOf);
        this.a.put(TbsUploadKey.KEY_NEEDDOWNLOAD_RETURN, valueOf);
        this.a.put(TbsUploadKey.KEY_NEEDDOWNLOAD_SENT, valueOf);
        this.a.put(TbsUploadKey.KEY_STARTDOWNLOAD_SENT, valueOf);
        this.a.put(TbsUploadKey.KEY_LOCAL_CORE_VERSION, valueOf);
        writeTbsDownloadInfo();
    }

    public synchronized void commit() {
        writeTbsDownloadInfo();
    }

    public synchronized int getLocalCoreVersion() {
        return this.i;
    }

    public synchronized int getNeedDownloadCode() {
        if (this.g == 1) {
            return 148;
        }
        return this.d;
    }

    public synchronized int getNeedDownloadReturn() {
        return this.f;
    }

    public synchronized int getStartDownloadCode() {
        if (this.h == 1) {
            return ErrorCode.STARTDOWNLOAD_9;
        }
        return this.e;
    }

    public synchronized void readTbsDownloadInfo(Context context) {
        Exception e;
        Throwable th;
        BufferedInputStream bufferedInputStream;
        try {
            File a = a(this.c, "download_upload");
            if (a != null) {
                bufferedInputStream = new BufferedInputStream(new FileInputStream(a));
                try {
                    Properties properties = new Properties();
                    properties.load(bufferedInputStream);
                    String property = properties.getProperty(TbsUploadKey.KEY_NEEDDOWNLOAD_CODE, "");
                    if (!"".equals(property)) {
                        this.d = Math.max(Integer.parseInt(property), 0);
                    }
                    property = properties.getProperty(TbsUploadKey.KEY_STARTDOWNLOAD_CODE, "");
                    if (!"".equals(property)) {
                        this.e = Math.max(Integer.parseInt(property), 0);
                    }
                    property = properties.getProperty(TbsUploadKey.KEY_NEEDDOWNLOAD_RETURN, "");
                    if (!"".equals(property)) {
                        this.f = Math.max(Integer.parseInt(property), 0);
                    }
                    property = properties.getProperty(TbsUploadKey.KEY_NEEDDOWNLOAD_SENT, "");
                    if (!"".equals(property)) {
                        this.g = Math.max(Integer.parseInt(property), 0);
                    }
                    property = properties.getProperty(TbsUploadKey.KEY_STARTDOWNLOAD_SENT, "");
                    if (!"".equals(property)) {
                        this.h = Math.max(Integer.parseInt(property), 0);
                    }
                    String property2 = properties.getProperty(TbsUploadKey.KEY_LOCAL_CORE_VERSION, "");
                    if (!"".equals(property2)) {
                        this.i = Math.max(Integer.parseInt(property2), 0);
                    }
                    try {
                        bufferedInputStream.close();
                    } catch (Exception e2) {
                        e = e2;
                        e.printStackTrace();
                    }
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        th.printStackTrace();
                        if (bufferedInputStream != null) {
                            try {
                                bufferedInputStream.close();
                            } catch (Exception e3) {
                                e = e3;
                                e.printStackTrace();
                            }
                        }
                    } catch (Throwable th3) {
                        if (bufferedInputStream != null) {
                            try {
                                bufferedInputStream.close();
                            } catch (Exception e4) {
                                e4.printStackTrace();
                            }
                        }
                    }
                }
            }
        } catch (Throwable th4) {
            Throwable th5 = th4;
            bufferedInputStream = null;
            th = th5;
            th.printStackTrace();
            if (bufferedInputStream != null) {
                bufferedInputStream.close();
            }
        }
    }

    public synchronized void writeTbsDownloadInfo() {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxRuntimeException: Exception block dominator not found, method:com.tencent.smtt.sdk.TbsDownloadUpload.writeTbsDownloadInfo():void. bs: [B:19:0x0088, B:38:0x00a2]
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:86)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r11 = this;
        monitor-enter(r11);
        r0 = "TbsDownloadUpload";	 Catch:{ all -> 0x00cf }
        r1 = "writeTbsDownloadInfo #1";	 Catch:{ all -> 0x00cf }
        com.tencent.smtt.utils.TbsLog.i(r0, r1);	 Catch:{ all -> 0x00cf }
        r0 = 0;
        r1 = r11.c;	 Catch:{ all -> 0x00a0 }
        r2 = "download_upload";	 Catch:{ all -> 0x00a0 }
        r1 = a(r1, r2);	 Catch:{ all -> 0x00a0 }
        if (r1 != 0) goto L_0x0015;
    L_0x0013:
        monitor-exit(r11);
        return;
    L_0x0015:
        r2 = new java.io.FileInputStream;	 Catch:{ all -> 0x00a0 }
        r2.<init>(r1);	 Catch:{ all -> 0x00a0 }
        r3 = new java.io.BufferedInputStream;	 Catch:{ all -> 0x00a0 }
        r3.<init>(r2);	 Catch:{ all -> 0x00a0 }
        r2 = new java.util.Properties;	 Catch:{ all -> 0x009e }
        r2.<init>();	 Catch:{ all -> 0x009e }
        r2.load(r3);	 Catch:{ all -> 0x009e }
        r4 = r11.a;	 Catch:{ all -> 0x009e }
        r4 = r4.keySet();	 Catch:{ all -> 0x009e }
        r4 = r4.iterator();	 Catch:{ all -> 0x009e }
    L_0x0031:
        r5 = r4.hasNext();	 Catch:{ all -> 0x009e }
        if (r5 == 0) goto L_0x0076;	 Catch:{ all -> 0x009e }
    L_0x0037:
        r5 = r4.next();	 Catch:{ all -> 0x009e }
        r5 = (java.lang.String) r5;	 Catch:{ all -> 0x009e }
        r6 = r11.a;	 Catch:{ all -> 0x009e }
        r6 = r6.get(r5);	 Catch:{ all -> 0x009e }
        r7 = new java.lang.StringBuilder;	 Catch:{ all -> 0x009e }
        r7.<init>();	 Catch:{ all -> 0x009e }
        r8 = "";	 Catch:{ all -> 0x009e }
        r7.append(r8);	 Catch:{ all -> 0x009e }
        r7.append(r6);	 Catch:{ all -> 0x009e }
        r7 = r7.toString();	 Catch:{ all -> 0x009e }
        r2.setProperty(r5, r7);	 Catch:{ all -> 0x009e }
        r7 = "TbsDownloadUpload";	 Catch:{ all -> 0x009e }
        r8 = new java.lang.StringBuilder;	 Catch:{ all -> 0x009e }
        r8.<init>();	 Catch:{ all -> 0x009e }
        r9 = "writeTbsDownloadInfo key is ";	 Catch:{ all -> 0x009e }
        r8.append(r9);	 Catch:{ all -> 0x009e }
        r8.append(r5);	 Catch:{ all -> 0x009e }
        r5 = " value is ";	 Catch:{ all -> 0x009e }
        r8.append(r5);	 Catch:{ all -> 0x009e }
        r8.append(r6);	 Catch:{ all -> 0x009e }
        r5 = r8.toString();	 Catch:{ all -> 0x009e }
        com.tencent.smtt.utils.TbsLog.i(r7, r5);	 Catch:{ all -> 0x009e }
        goto L_0x0031;	 Catch:{ all -> 0x009e }
    L_0x0076:
        r4 = r11.a;	 Catch:{ all -> 0x009e }
        r4.clear();	 Catch:{ all -> 0x009e }
        r4 = new java.io.FileOutputStream;	 Catch:{ all -> 0x009e }
        r4.<init>(r1);	 Catch:{ all -> 0x009e }
        r1 = new java.io.BufferedOutputStream;	 Catch:{ all -> 0x009e }
        r1.<init>(r4);	 Catch:{ all -> 0x009e }
        r2.store(r1, r0);	 Catch:{ all -> 0x0099 }
        r3.close();	 Catch:{ Exception -> 0x008c }
        goto L_0x0090;
    L_0x008c:
        r0 = move-exception;
        r0.printStackTrace();	 Catch:{ all -> 0x00cf }
    L_0x0090:
        r1.close();	 Catch:{ Exception -> 0x0094 }
        goto L_0x00b7;
    L_0x0094:
        r0 = move-exception;
    L_0x0095:
        r0.printStackTrace();	 Catch:{ all -> 0x00cf }
        goto L_0x00b7;
    L_0x0099:
        r0 = move-exception;
        r10 = r1;
        r1 = r0;
        r0 = r10;
        goto L_0x00a2;
    L_0x009e:
        r1 = move-exception;
        goto L_0x00a2;
    L_0x00a0:
        r1 = move-exception;
        r3 = r0;
    L_0x00a2:
        r1.printStackTrace();	 Catch:{ all -> 0x00b9 }
        if (r3 == 0) goto L_0x00af;
    L_0x00a7:
        r3.close();	 Catch:{ Exception -> 0x00ab }
        goto L_0x00af;
    L_0x00ab:
        r1 = move-exception;
        r1.printStackTrace();	 Catch:{ all -> 0x00cf }
    L_0x00af:
        if (r0 == 0) goto L_0x00b7;
    L_0x00b1:
        r0.close();	 Catch:{ Exception -> 0x00b5 }
        goto L_0x00b7;
    L_0x00b5:
        r0 = move-exception;
        goto L_0x0095;
    L_0x00b7:
        monitor-exit(r11);
        return;
    L_0x00b9:
        r1 = move-exception;
        if (r3 == 0) goto L_0x00c4;
    L_0x00bc:
        r3.close();	 Catch:{ Exception -> 0x00c0 }
        goto L_0x00c4;
    L_0x00c0:
        r2 = move-exception;
        r2.printStackTrace();	 Catch:{ all -> 0x00cf }
    L_0x00c4:
        if (r0 == 0) goto L_0x00ce;
    L_0x00c6:
        r0.close();	 Catch:{ Exception -> 0x00ca }
        goto L_0x00ce;
    L_0x00ca:
        r0 = move-exception;
        r0.printStackTrace();	 Catch:{ all -> 0x00cf }
    L_0x00ce:
        throw r1;	 Catch:{ all -> 0x00cf }
    L_0x00cf:
        r0 = move-exception;
        monitor-exit(r11);
        goto L_0x00d3;
    L_0x00d2:
        throw r0;
    L_0x00d3:
        goto L_0x00d2;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.TbsDownloadUpload.writeTbsDownloadInfo():void");
    }
}

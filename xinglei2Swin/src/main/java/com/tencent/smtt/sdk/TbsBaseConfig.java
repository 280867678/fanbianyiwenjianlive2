package com.tencent.smtt.sdk;

import android.content.Context;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

public abstract class TbsBaseConfig {
    public static final String TAG = "TbsBaseConfig";
    Map<String, String> a;
    private Context b;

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
        this.a.clear();
        commit();
    }

    public synchronized void commit() {
        writeTbsDownloadInfo();
    }

    public abstract String getConfigFileName();

    public void init(Context context) {
        this.a = new HashMap();
        this.b = context.getApplicationContext();
        if (this.b == null) {
            this.b = context;
        }
        refreshSyncMap(context);
    }

    public synchronized void refreshSyncMap(Context context) {
        Throwable th;
        Exception e;
        BufferedInputStream bufferedInputStream;
        try {
            File a = a(this.b, getConfigFileName());
            if (a != null) {
                this.a.clear();
                bufferedInputStream = new BufferedInputStream(new FileInputStream(a));
                try {
                    Properties properties = new Properties();
                    properties.load(bufferedInputStream);
                    for (String str : properties.stringPropertyNames()) {
                        this.a.put(str, properties.getProperty(str));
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
                                e.printStackTrace();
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
                    }
                }
                try {
                    bufferedInputStream.close();
                } catch (Exception e4) {
                    e = e4;
                    e.printStackTrace();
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
Error: jadx.core.utils.exceptions.JadxRuntimeException: Exception block dominator not found, method:com.tencent.smtt.sdk.TbsBaseConfig.writeTbsDownloadInfo():void. bs: [B:19:0x008d, B:38:0x00a7]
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
        r0 = "TbsBaseConfig";	 Catch:{ all -> 0x00d4 }
        r1 = "writeTbsDownloadInfo #1";	 Catch:{ all -> 0x00d4 }
        com.tencent.smtt.utils.TbsLog.i(r0, r1);	 Catch:{ all -> 0x00d4 }
        r0 = 0;
        r1 = r11.b;	 Catch:{ all -> 0x00a5 }
        r2 = r11.getConfigFileName();	 Catch:{ all -> 0x00a5 }
        r1 = a(r1, r2);	 Catch:{ all -> 0x00a5 }
        if (r1 != 0) goto L_0x0017;
    L_0x0015:
        monitor-exit(r11);
        return;
    L_0x0017:
        r2 = new java.io.FileInputStream;	 Catch:{ all -> 0x00a5 }
        r2.<init>(r1);	 Catch:{ all -> 0x00a5 }
        r3 = new java.io.BufferedInputStream;	 Catch:{ all -> 0x00a5 }
        r3.<init>(r2);	 Catch:{ all -> 0x00a5 }
        r2 = new java.util.Properties;	 Catch:{ all -> 0x00a3 }
        r2.<init>();	 Catch:{ all -> 0x00a3 }
        r2.load(r3);	 Catch:{ all -> 0x00a3 }
        r2.clear();	 Catch:{ all -> 0x00a3 }
        r4 = r11.a;	 Catch:{ all -> 0x00a3 }
        r4 = r4.keySet();	 Catch:{ all -> 0x00a3 }
        r4 = r4.iterator();	 Catch:{ all -> 0x00a3 }
    L_0x0036:
        r5 = r4.hasNext();	 Catch:{ all -> 0x00a3 }
        if (r5 == 0) goto L_0x007b;	 Catch:{ all -> 0x00a3 }
    L_0x003c:
        r5 = r4.next();	 Catch:{ all -> 0x00a3 }
        r5 = (java.lang.String) r5;	 Catch:{ all -> 0x00a3 }
        r6 = r11.a;	 Catch:{ all -> 0x00a3 }
        r6 = r6.get(r5);	 Catch:{ all -> 0x00a3 }
        r7 = new java.lang.StringBuilder;	 Catch:{ all -> 0x00a3 }
        r7.<init>();	 Catch:{ all -> 0x00a3 }
        r8 = "";	 Catch:{ all -> 0x00a3 }
        r7.append(r8);	 Catch:{ all -> 0x00a3 }
        r7.append(r6);	 Catch:{ all -> 0x00a3 }
        r7 = r7.toString();	 Catch:{ all -> 0x00a3 }
        r2.setProperty(r5, r7);	 Catch:{ all -> 0x00a3 }
        r7 = "TbsBaseConfig";	 Catch:{ all -> 0x00a3 }
        r8 = new java.lang.StringBuilder;	 Catch:{ all -> 0x00a3 }
        r8.<init>();	 Catch:{ all -> 0x00a3 }
        r9 = "writeTbsDownloadInfo key is ";	 Catch:{ all -> 0x00a3 }
        r8.append(r9);	 Catch:{ all -> 0x00a3 }
        r8.append(r5);	 Catch:{ all -> 0x00a3 }
        r5 = " value is ";	 Catch:{ all -> 0x00a3 }
        r8.append(r5);	 Catch:{ all -> 0x00a3 }
        r8.append(r6);	 Catch:{ all -> 0x00a3 }
        r5 = r8.toString();	 Catch:{ all -> 0x00a3 }
        com.tencent.smtt.utils.TbsLog.i(r7, r5);	 Catch:{ all -> 0x00a3 }
        goto L_0x0036;	 Catch:{ all -> 0x00a3 }
    L_0x007b:
        r4 = r11.a;	 Catch:{ all -> 0x00a3 }
        r4.clear();	 Catch:{ all -> 0x00a3 }
        r4 = new java.io.FileOutputStream;	 Catch:{ all -> 0x00a3 }
        r4.<init>(r1);	 Catch:{ all -> 0x00a3 }
        r1 = new java.io.BufferedOutputStream;	 Catch:{ all -> 0x00a3 }
        r1.<init>(r4);	 Catch:{ all -> 0x00a3 }
        r2.store(r1, r0);	 Catch:{ all -> 0x009e }
        r3.close();	 Catch:{ Exception -> 0x0091 }
        goto L_0x0095;
    L_0x0091:
        r0 = move-exception;
        r0.printStackTrace();	 Catch:{ all -> 0x00d4 }
    L_0x0095:
        r1.close();	 Catch:{ Exception -> 0x0099 }
        goto L_0x00bc;
    L_0x0099:
        r0 = move-exception;
    L_0x009a:
        r0.printStackTrace();	 Catch:{ all -> 0x00d4 }
        goto L_0x00bc;
    L_0x009e:
        r0 = move-exception;
        r10 = r1;
        r1 = r0;
        r0 = r10;
        goto L_0x00a7;
    L_0x00a3:
        r1 = move-exception;
        goto L_0x00a7;
    L_0x00a5:
        r1 = move-exception;
        r3 = r0;
    L_0x00a7:
        r1.printStackTrace();	 Catch:{ all -> 0x00be }
        if (r3 == 0) goto L_0x00b4;
    L_0x00ac:
        r3.close();	 Catch:{ Exception -> 0x00b0 }
        goto L_0x00b4;
    L_0x00b0:
        r1 = move-exception;
        r1.printStackTrace();	 Catch:{ all -> 0x00d4 }
    L_0x00b4:
        if (r0 == 0) goto L_0x00bc;
    L_0x00b6:
        r0.close();	 Catch:{ Exception -> 0x00ba }
        goto L_0x00bc;
    L_0x00ba:
        r0 = move-exception;
        goto L_0x009a;
    L_0x00bc:
        monitor-exit(r11);
        return;
    L_0x00be:
        r1 = move-exception;
        if (r3 == 0) goto L_0x00c9;
    L_0x00c1:
        r3.close();	 Catch:{ Exception -> 0x00c5 }
        goto L_0x00c9;
    L_0x00c5:
        r2 = move-exception;
        r2.printStackTrace();	 Catch:{ all -> 0x00d4 }
    L_0x00c9:
        if (r0 == 0) goto L_0x00d3;
    L_0x00cb:
        r0.close();	 Catch:{ Exception -> 0x00cf }
        goto L_0x00d3;
    L_0x00cf:
        r0 = move-exception;
        r0.printStackTrace();	 Catch:{ all -> 0x00d4 }
    L_0x00d3:
        throw r1;	 Catch:{ all -> 0x00d4 }
    L_0x00d4:
        r0 = move-exception;
        monitor-exit(r11);
        goto L_0x00d8;
    L_0x00d7:
        throw r0;
    L_0x00d8:
        goto L_0x00d7;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.TbsBaseConfig.writeTbsDownloadInfo():void");
    }
}

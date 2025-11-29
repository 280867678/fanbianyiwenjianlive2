package com.tencent.smtt.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.SharedPreferences.Editor;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.util.Log;
import com.alipay.sdk.util.i;
import com.slzhibo.library.http.utils.EncryptUtil;
import com.tencent.smtt.sdk.TbsListener.ErrorCode;
import com.tencent.smtt.utils.TbsLog;
import com.tencent.smtt.utils.f;
import com.tencent.smtt.utils.m;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import org.json.JSONArray;

public class TbsLogReport {
    private static TbsLogReport a;
    private Handler b = null;
    private Context c;
    private boolean d = false;

    public enum EventType {
        TYPE_DOWNLOAD(0),
        TYPE_INSTALL(1),
        TYPE_LOAD(2),
        TYPE_DOWNLOAD_DECOUPLE(3),
        TYPE_INSTALL_DECOUPLE(4),
        TYPE_COOKIE_DB_SWITCH(5),
        TYPE_SDK_REPORT_INFO(6);
        
        int a;

        private EventType(int i) {
            this.a = i;
        }
    }

    public static class TbsLogInfo implements Cloneable {
        int a;
        private long b;
        private String c;
        private String d;
        private int e;
        private int f;
        private int g;
        private int h;
        private String i;
        private int j;
        private int k;
        private long l;
        private long m;
        private int n;
        private String o;
        private String p;
        private long q;

        private TbsLogInfo() {
            resetArgs();
        }

        protected java.lang.Object clone() {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r1 = this;
            r0 = super.clone();	 Catch:{ CloneNotSupportedException -> 0x0005 }
            return r0;
        L_0x0005:
            return r1;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.TbsLogReport.TbsLogInfo.clone():java.lang.Object");
        }

        public int getDownFinalFlag() {
            return this.k;
        }

        public void resetArgs() {
            this.b = 0;
            this.c = null;
            this.d = null;
            this.e = 0;
            this.f = 0;
            this.g = 0;
            this.h = 2;
            this.i = "unknown";
            this.j = 0;
            this.k = 2;
            this.l = 0;
            this.m = 0;
            this.n = 1;
            this.a = 0;
            this.o = null;
            this.p = null;
            this.q = 0;
        }

        public void setApn(String str) {
            this.i = str;
        }

        public void setCheckErrorDetail(String str) {
            setErrorCode(108);
            this.o = str;
        }

        public void setDownConsumeTime(long j) {
            this.m += j;
        }

        public void setDownFinalFlag(int i) {
            this.k = i;
        }

        public void setDownloadCancel(int i) {
            this.g = i;
        }

        public void setDownloadSize(long j) {
            this.q += j;
        }

        public void setDownloadUrl(String str) {
            if (this.c != null) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(this.c);
                stringBuilder.append(i.b);
                stringBuilder.append(str);
                str = stringBuilder.toString();
            }
            this.c = str;
        }

        public void setErrorCode(int i) {
            String str = TbsDownloader.LOGTAG;
            if (!(i == 100 || i == 110 || i == 120 || i == 111 || i >= 400)) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("error occured, errorCode:");
                stringBuilder.append(i);
                TbsLog.i(str, stringBuilder.toString(), true);
            }
            if (i == 111) {
                TbsLog.i(str, "you are not in wifi, downloading stoped", true);
            }
            this.a = i;
        }

        public void setEventTime(long j) {
            this.b = j;
        }

        public void setFailDetail(String str) {
            if (str != null) {
                if (str.length() > 1024) {
                    str = str.substring(0, 1024);
                }
                this.p = str;
            }
        }

        public void setFailDetail(Throwable th) {
            if (th == null) {
                this.p = "";
                return;
            }
            String stackTraceString = Log.getStackTraceString(th);
            if (stackTraceString.length() > 1024) {
                stackTraceString = stackTraceString.substring(0, 1024);
            }
            this.p = stackTraceString;
        }

        public void setHttpCode(int i) {
            this.e = i;
        }

        public void setNetworkChange(int i) {
            this.n = i;
        }

        public void setNetworkType(int i) {
            this.j = i;
        }

        public void setPatchUpdateFlag(int i) {
            this.f = i;
        }

        public void setPkgSize(long j) {
            this.l = j;
        }

        public void setResolveIp(String str) {
            this.d = str;
        }

        public void setUnpkgFlag(int i) {
            this.h = i;
        }
    }

    private static class a {
        private final String a;
        private final String b;

        public a(String str, String str2) {
            this.a = str;
            this.b = str2;
        }

        private static void a(File file) throws IOException {
            Exception e;
            Throwable th;
            RandomAccessFile randomAccessFile = null;
            try {
                RandomAccessFile randomAccessFile2 = new RandomAccessFile(file, "rw");
                try {
                    int parseInt = Integer.parseInt("00001000", 2);
                    randomAccessFile2.seek(7);
                    int read = randomAccessFile2.read();
                    if ((read & parseInt) > 0) {
                        randomAccessFile2.seek(7);
                        randomAccessFile2.write(((parseInt ^ -1) & 255) & read);
                    }
                    try {
                        randomAccessFile2.close();
                    } catch (IOException e2) {
                        e2.printStackTrace();
                    }
                } catch (Exception e3) {
                    e = e3;
                    randomAccessFile = randomAccessFile2;
                    try {
                        e.printStackTrace();
                        if (randomAccessFile != null) {
                            randomAccessFile.close();
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        randomAccessFile2 = randomAccessFile;
                        if (randomAccessFile2 != null) {
                            try {
                                randomAccessFile2.close();
                            } catch (IOException e4) {
                                e4.printStackTrace();
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    if (randomAccessFile2 != null) {
                        randomAccessFile2.close();
                    }
                    throw th;
                }
            } catch (Exception e5) {
                e = e5;
                e.printStackTrace();
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
            }
        }

        public void a() {
            FileOutputStream fileOutputStream;
            ZipOutputStream zipOutputStream;
            FileInputStream fileInputStream;
            BufferedInputStream bufferedInputStream;
            Exception e;
            Exception exception;
            IOException e2;
            Throwable th;
            Throwable th2;
            try {
                fileOutputStream = new FileOutputStream(this.b);
                try {
                    zipOutputStream = new ZipOutputStream(new BufferedOutputStream(fileOutputStream));
                    byte[] bArr = new byte[2048];
                    String str = this.a;
                    try {
                        fileInputStream = new FileInputStream(str);
                        try {
                            bufferedInputStream = new BufferedInputStream(fileInputStream, 2048);
                        } catch (Exception e3) {
                            e = e3;
                            bufferedInputStream = null;
                            exception = e;
                            try {
                                exception.printStackTrace();
                                if (bufferedInputStream != null) {
                                    try {
                                        bufferedInputStream.close();
                                    } catch (IOException e22) {
                                        e22.printStackTrace();
                                    }
                                }
                                if (fileInputStream != null) {
                                    try {
                                        fileInputStream.close();
                                    } catch (IOException e4) {
                                        e22 = e4;
                                        try {
                                            e22.printStackTrace();
                                            a(new File(this.b));
                                            zipOutputStream.close();
                                            fileOutputStream.close();
                                        } catch (Exception e5) {
                                            exception = e5;
                                            try {
                                                exception.printStackTrace();
                                                if (zipOutputStream != null) {
                                                    try {
                                                        zipOutputStream.close();
                                                    } catch (IOException e222) {
                                                        e222.printStackTrace();
                                                    }
                                                }
                                                if (fileOutputStream == null) {
                                                    fileOutputStream.close();
                                                }
                                            } catch (Throwable th3) {
                                                th = th3;
                                                if (zipOutputStream != null) {
                                                    try {
                                                        zipOutputStream.close();
                                                    } catch (IOException e6) {
                                                        e6.printStackTrace();
                                                    }
                                                }
                                                if (fileOutputStream != null) {
                                                    try {
                                                        fileOutputStream.close();
                                                    } catch (IOException e7) {
                                                        e7.printStackTrace();
                                                    }
                                                }
                                                throw th;
                                            }
                                        }
                                    }
                                }
                                a(new File(this.b));
                                zipOutputStream.close();
                                fileOutputStream.close();
                            } catch (Throwable th4) {
                                th = th4;
                                if (bufferedInputStream != null) {
                                    try {
                                        bufferedInputStream.close();
                                    } catch (IOException e8) {
                                        e8.printStackTrace();
                                    }
                                }
                                if (fileInputStream != null) {
                                    try {
                                        fileInputStream.close();
                                    } catch (IOException e82) {
                                        e82.printStackTrace();
                                    }
                                }
                                throw th;
                            }
                        } catch (Throwable th5) {
                            th2 = th5;
                            bufferedInputStream = null;
                            th = th2;
                            if (bufferedInputStream != null) {
                                bufferedInputStream.close();
                            }
                            if (fileInputStream != null) {
                                fileInputStream.close();
                            }
                            throw th;
                        }
                        try {
                            zipOutputStream.putNextEntry(new ZipEntry(str.substring(str.lastIndexOf("/") + 1)));
                            while (true) {
                                int read = bufferedInputStream.read(bArr, 0, 2048);
                                if (read == -1) {
                                    break;
                                }
                                zipOutputStream.write(bArr, 0, read);
                            }
                            zipOutputStream.flush();
                            zipOutputStream.closeEntry();
                            try {
                                bufferedInputStream.close();
                            } catch (IOException e2222) {
                                e2222.printStackTrace();
                            }
                            try {
                                fileInputStream.close();
                            } catch (IOException e9) {
                                e2222 = e9;
                                e2222.printStackTrace();
                                a(new File(this.b));
                                zipOutputStream.close();
                                fileOutputStream.close();
                            }
                        } catch (Exception e10) {
                            exception = e10;
                            exception.printStackTrace();
                            if (bufferedInputStream != null) {
                                bufferedInputStream.close();
                            }
                            if (fileInputStream != null) {
                                fileInputStream.close();
                            }
                            a(new File(this.b));
                            zipOutputStream.close();
                            fileOutputStream.close();
                        }
                    } catch (Exception e11) {
                        e = e11;
                        fileInputStream = null;
                        bufferedInputStream = fileInputStream;
                        exception = e;
                        exception.printStackTrace();
                        if (bufferedInputStream != null) {
                            bufferedInputStream.close();
                        }
                        if (fileInputStream != null) {
                            fileInputStream.close();
                        }
                        a(new File(this.b));
                        zipOutputStream.close();
                        fileOutputStream.close();
                    } catch (Throwable th6) {
                        th2 = th6;
                        fileInputStream = null;
                        bufferedInputStream = fileInputStream;
                        th = th2;
                        if (bufferedInputStream != null) {
                            bufferedInputStream.close();
                        }
                        if (fileInputStream != null) {
                            fileInputStream.close();
                        }
                        throw th;
                    }
                    a(new File(this.b));
                    try {
                        zipOutputStream.close();
                    } catch (IOException e22222) {
                        e22222.printStackTrace();
                    }
                    try {
                        fileOutputStream.close();
                    } catch (IOException e222222) {
                        e222222.printStackTrace();
                    }
                } catch (Exception e12) {
                    Exception exception2 = e12;
                    zipOutputStream = null;
                    exception = exception2;
                    exception.printStackTrace();
                    if (zipOutputStream != null) {
                        zipOutputStream.close();
                    }
                    if (fileOutputStream == null) {
                        fileOutputStream.close();
                    }
                } catch (Throwable th7) {
                    Throwable th8 = th7;
                    zipOutputStream = null;
                    th = th8;
                    if (zipOutputStream != null) {
                        zipOutputStream.close();
                    }
                    if (fileOutputStream != null) {
                        fileOutputStream.close();
                    }
                    throw th;
                }
            } catch (Exception e13) {
                zipOutputStream = null;
                exception = e13;
                fileOutputStream = zipOutputStream;
                exception.printStackTrace();
                if (zipOutputStream != null) {
                    zipOutputStream.close();
                }
                if (fileOutputStream == null) {
                    fileOutputStream.close();
                }
            } catch (Throwable th9) {
                zipOutputStream = null;
                th = th9;
                fileOutputStream = zipOutputStream;
                if (zipOutputStream != null) {
                    zipOutputStream.close();
                }
                if (fileOutputStream != null) {
                    fileOutputStream.close();
                }
                throw th;
            }
        }
    }

    private TbsLogReport(Context context) {
        this.c = context.getApplicationContext();
        HandlerThread handlerThread = new HandlerThread("TbsLogReportThread");
        handlerThread.start();
        this.b = new Handler(this, handlerThread.getLooper()) {
            final /* synthetic */ TbsLogReport a;

            public void handleMessage(Message message) {
                int i = message.what;
                if (i == 600) {
                    Object obj = message.obj;
                    if (obj instanceof TbsLogInfo) {
                        try {
                            TbsLogInfo tbsLogInfo = (TbsLogInfo) obj;
                            this.a.a(message.arg1, tbsLogInfo);
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                } else if (i == 601) {
                    this.a.b();
                }
            }
        };
    }

    private String a(int i) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(i);
        stringBuilder.append("|");
        return stringBuilder.toString();
    }

    private java.lang.String a(long r4) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r3 = this;
        r0 = new java.text.SimpleDateFormat;	 Catch:{ Exception -> 0x0015 }
        r1 = "yyyy-MM-dd HH:mm:ss";	 Catch:{ Exception -> 0x0015 }
        r2 = java.util.Locale.getDefault();	 Catch:{ Exception -> 0x0015 }
        r0.<init>(r1, r2);	 Catch:{ Exception -> 0x0015 }
        r1 = new java.util.Date;	 Catch:{ Exception -> 0x0015 }
        r1.<init>(r4);	 Catch:{ Exception -> 0x0015 }
        r4 = r0.format(r1);	 Catch:{ Exception -> 0x0015 }
        goto L_0x0016;
    L_0x0015:
        r4 = 0;
    L_0x0016:
        return r4;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.TbsLogReport.a(long):java.lang.String");
    }

    private String a(String str) {
        StringBuilder stringBuilder = new StringBuilder();
        if (str == null) {
            str = "";
        }
        stringBuilder.append(str);
        stringBuilder.append("|");
        return stringBuilder.toString();
    }

    private org.json.JSONArray a() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r5 = this;
        r0 = r5.d();
        r1 = "tbs_download_upload";
        r2 = 0;
        r0 = r0.getString(r1, r2);
        if (r0 != 0) goto L_0x0013;
    L_0x000d:
        r0 = new org.json.JSONArray;
        r0.<init>();
        goto L_0x0040;
    L_0x0013:
        r1 = new org.json.JSONArray;	 Catch:{ Exception -> 0x003b }
        r1.<init>(r0);	 Catch:{ Exception -> 0x003b }
        r0 = r1.length();	 Catch:{ Exception -> 0x003b }
        r2 = 5;	 Catch:{ Exception -> 0x003b }
        if (r0 <= r2) goto L_0x0039;	 Catch:{ Exception -> 0x003b }
    L_0x001f:
        r0 = new org.json.JSONArray;	 Catch:{ Exception -> 0x003b }
        r0.<init>();	 Catch:{ Exception -> 0x003b }
        r3 = r1.length();	 Catch:{ Exception -> 0x003b }
        r3 = r3 + -1;	 Catch:{ Exception -> 0x003b }
        r4 = r1.length();	 Catch:{ Exception -> 0x003b }
        r4 = r4 - r2;	 Catch:{ Exception -> 0x003b }
        if (r3 <= r4) goto L_0x0039;	 Catch:{ Exception -> 0x003b }
    L_0x0031:
        r1 = r1.get(r3);	 Catch:{ Exception -> 0x003b }
        r0.put(r1);	 Catch:{ Exception -> 0x003b }
        return r0;
    L_0x0039:
        r0 = r1;
        goto L_0x0040;
    L_0x003b:
        r0 = new org.json.JSONArray;
        r0.<init>();
    L_0x0040:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.TbsLogReport.a():org.json.JSONArray");
    }

    private void a(int r1, com.tencent.smtt.sdk.TbsLogReport.TbsLogInfo r2) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.tencent.smtt.sdk.TbsLogReport.a(int, com.tencent.smtt.sdk.TbsLogReport$TbsLogInfo):void
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r0 = this;
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r1 = r6.a(r7);
        r0.append(r1);
        r1 = r6.c;
        r1 = com.tencent.smtt.utils.b.f(r1);
        r1 = r6.a(r1);
        r0.append(r1);
        r1 = r6.c;
        r1 = com.tencent.smtt.utils.j.a(r1);
        r1 = r6.a(r1);
        r0.append(r1);
        r1 = com.tencent.smtt.sdk.o.a();
        r2 = r6.c;
        r1 = r1.i(r2);
        r1 = r6.a(r1);
        r0.append(r1);
        r1 = android.os.Build.MODEL;
        r2 = new java.lang.String;
        r3 = "UTF-8";
        r3 = r1.getBytes(r3);
        r4 = "ISO8859-1";
        r2.<init>(r3, r4);
        r1 = r2;
        goto L_0x0049;
        r1 = r6.a(r1);
        r0.append(r1);
        r1 = r6.c;
        r1 = r1.getPackageName();
        r2 = r6.a(r1);
        r0.append(r2);
        r2 = "com.tencent.mm";
        r1 = r2.equals(r1);
        if (r1 == 0) goto L_0x0072;
        r1 = r6.c;
        r2 = "com.tencent.mm.BuildInfo.CLIENT_VERSION";
        r1 = com.tencent.smtt.utils.b.a(r1, r2);
        r1 = r6.a(r1);
        goto L_0x007c;
        r1 = r6.c;
        r1 = com.tencent.smtt.utils.b.d(r1);
        r1 = r6.a(r1);
        r0.append(r1);
        r1 = r8.b;
        r1 = r6.a(r1);
        r1 = r6.a(r1);
        r0.append(r1);
        r1 = r8.c;
        r1 = r6.a(r1);
        r0.append(r1);
        r1 = r8.d;
        r1 = r6.a(r1);
        r0.append(r1);
        r1 = r8.e;
        r1 = r6.a(r1);
        r0.append(r1);
        r1 = r8.f;
        r1 = r6.a(r1);
        r0.append(r1);
        r1 = r8.g;
        r1 = r6.a(r1);
        r0.append(r1);
        r1 = r8.h;
        r1 = r6.a(r1);
        r0.append(r1);
        r1 = r8.i;
        r1 = r6.a(r1);
        r0.append(r1);
        r1 = r8.j;
        r1 = r6.a(r1);
        r0.append(r1);
        r1 = r8.k;
        r1 = r6.a(r1);
        r0.append(r1);
        r1 = r8.q;
        r1 = r6.b(r1);
        r0.append(r1);
        r1 = r8.l;
        r1 = r6.b(r1);
        r0.append(r1);
        r1 = r8.m;
        r1 = r6.b(r1);
        r0.append(r1);
        r1 = r8.n;
        r1 = r6.a(r1);
        r0.append(r1);
        r1 = r8.a;
        r1 = r6.a(r1);
        r0.append(r1);
        r1 = r8.o;
        r1 = r6.a(r1);
        r0.append(r1);
        r8 = r8.p;
        r8 = r6.a(r8);
        r0.append(r8);
        r8 = r6.c;
        r8 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r8);
        r8 = r8.mPreferences;
        r1 = 0;
        r2 = "tbs_download_version";
        r8 = r8.getInt(r2, r1);
        r8 = r6.a(r8);
        r0.append(r8);
        r8 = r6.c;
        r8 = com.tencent.smtt.utils.b.i(r8);
        r8 = r6.a(r8);
        r0.append(r8);
        r8 = "4.3.0.67_43967";
        r8 = r6.a(r8);
        r0.append(r8);
        r0.append(r1);
        r8 = r6.d();
        r1 = r6.a();
        r2 = new org.json.JSONArray;
        r2.<init>();
        r3 = r2.length();
        r4 = 5;
        if (r3 < r4) goto L_0x019b;
        r3 = 4;
        r4 = 1;
        if (r3 < r4) goto L_0x019a;
        r4 = r2.length();
        r4 = r4 - r3;
        r4 = r1.get(r4);
        r2.put(r4);
        goto L_0x0197;
        r4 = "upload";
        r5 = "JSONArray transform error!";
        com.tencent.smtt.utils.TbsLog.e(r4, r5);
        r3 = r3 + -1;
        goto L_0x0180;
        r1 = r2;
        r0 = r0.toString();
        r1.put(r0);
        r8 = r8.edit();
        r0 = r1.toString();
        r1 = "tbs_download_upload";
        r8.putString(r1, r0);
        r8.commit();
        r8 = r6.d;
        if (r8 != 0) goto L_0x01bc;
        r8 = com.tencent.smtt.sdk.TbsLogReport.EventType.TYPE_LOAD;
        r8 = r8.a;
        if (r7 == r8) goto L_0x01bf;
        r6.b();
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.TbsLogReport.a(int, com.tencent.smtt.sdk.TbsLogReport$TbsLogInfo):void");
    }

    private void a(int i, TbsLogInfo tbsLogInfo, EventType eventType) {
        tbsLogInfo.setErrorCode(i);
        tbsLogInfo.setEventTime(System.currentTimeMillis());
        QbSdk.m.onInstallFinish(i);
        eventReport(eventType, tbsLogInfo);
    }

    private String b(long j) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(j);
        stringBuilder.append("|");
        return stringBuilder.toString();
    }

    private void b() {
        String str;
        String str2;
        Map map = QbSdk.n;
        if (map != null) {
            str = QbSdk.KEY_SET_SENDREQUEST_AND_UPLOAD;
            if (map.containsKey(str) && QbSdk.n.get(str).equals("false")) {
                str2 = "upload";
                str = "[TbsLogReport.sendLogReportRequest] -- SET_SENDREQUEST_AND_UPLOAD is false";
                TbsLog.i(str2, str);
            }
        }
        str2 = TbsDownloader.LOGTAG;
        TbsLog.i(str2, "[TbsApkDownloadStat.reportDownloadStat]");
        JSONArray a = a();
        if (a != null) {
            if (a.length() != 0) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("[TbsApkDownloadStat.reportDownloadStat] jsonArray:");
                stringBuilder.append(a);
                TbsLog.i(str2, stringBuilder.toString());
                try {
                    str = f.a(m.a(this.c).c(), a.toString().getBytes(EncryptUtil.CHARSET), new com.tencent.smtt.utils.f.a(this) {
                        final /* synthetic */ TbsLogReport a;

                        {
                            this.a = r1;
                        }

                        public void a(int i) {
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("[TbsApkDownloadStat.reportDownloadStat] onHttpResponseCode:");
                            stringBuilder.append(i);
                            TbsLog.i(TbsDownloader.LOGTAG, stringBuilder.toString());
                            if (i < 300) {
                                this.a.c();
                            }
                        }
                    }, true);
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("[TbsApkDownloadStat.reportDownloadStat] response:");
                    stringBuilder.append(str);
                    stringBuilder.append(" testcase: ");
                    stringBuilder.append(-1);
                    TbsLog.i(str2, stringBuilder.toString());
                } catch (Throwable th) {
                    th.printStackTrace();
                }
                return;
            }
        }
        str = "[TbsApkDownloadStat.reportDownloadStat] no data";
        TbsLog.i(str2, str);
    }

    private void c() {
        Editor edit = d().edit();
        edit.remove("tbs_download_upload");
        edit.commit();
    }

    private SharedPreferences d() {
        return this.c.getSharedPreferences("tbs_download_stat", 4);
    }

    public static TbsLogReport getInstance(Context context) {
        if (a == null) {
            synchronized (TbsLogReport.class) {
                if (a == null) {
                    a = new TbsLogReport(context);
                }
            }
        }
        return a;
    }

    public void clear() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r1 = this;
        r0 = r1.d();	 Catch:{ Exception -> 0x000e }
        r0 = r0.edit();	 Catch:{ Exception -> 0x000e }
        r0.clear();	 Catch:{ Exception -> 0x000e }
        r0.commit();	 Catch:{ Exception -> 0x000e }
    L_0x000e:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.TbsLogReport.clear():void");
    }

    public void dailyReport() {
        this.b.sendEmptyMessage(601);
    }

    public void eventReport(EventType eventType, TbsLogInfo tbsLogInfo) {
        try {
            tbsLogInfo = (TbsLogInfo) tbsLogInfo.clone();
            Message obtainMessage = this.b.obtainMessage();
            obtainMessage.what = 600;
            obtainMessage.arg1 = eventType.a;
            obtainMessage.obj = tbsLogInfo;
            this.b.sendMessage(obtainMessage);
        } catch (Throwable th) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("[TbsLogReport.eventReport] error, message=");
            stringBuilder.append(th.getMessage());
            TbsLog.w("upload", stringBuilder.toString());
        }
    }

    public boolean getShouldUploadEventReport() {
        return this.d;
    }

    public void reportTbsLog() {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.tencent.smtt.sdk.TbsLogReport.reportTbsLog():void
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r0 = this;
        r0 = com.tencent.smtt.sdk.QbSdk.n;
        if (r0 == 0) goto L_0x0022;
        r1 = "SET_SENDREQUEST_AND_UPLOAD";
        r0 = r0.containsKey(r1);
        if (r0 == 0) goto L_0x0022;
        r0 = com.tencent.smtt.sdk.QbSdk.n;
        r0 = r0.get(r1);
        r1 = "false";
        r0 = r0.equals(r1);
        if (r0 == 0) goto L_0x0022;
        r0 = "upload";
        r1 = "[TbsLogReport.reportTbsLog] -- SET_SENDREQUEST_AND_UPLOAD is false";
        com.tencent.smtt.utils.TbsLog.i(r0, r1);
        return;
        r0 = r11.c;
        r0 = com.tencent.smtt.utils.Apn.getApnType(r0);
        r1 = 3;
        if (r0 == r1) goto L_0x002c;
        return;
        r0 = com.tencent.smtt.utils.TbsLog.getTbsLogFilePath();
        if (r0 != 0) goto L_0x0033;
        return;
        r1 = com.tencent.smtt.utils.g.a();
        r1 = r1.b();
        r2 = r11.c;
        r2 = com.tencent.smtt.utils.b.f(r2);
        r3 = r11.c;
        r3 = com.tencent.smtt.utils.b.i(r3);
        r2 = r2.getBytes();
        r3 = r3.getBytes();
        r4 = com.tencent.smtt.utils.g.a();
        r2 = r4.a(r2);
        r4 = com.tencent.smtt.utils.g.a();
        r3 = r4.a(r3);
    L_0x005f:
        r2 = com.tencent.smtt.utils.g.b(r2);
        r3 = com.tencent.smtt.utils.g.b(r3);
        r4 = new java.lang.StringBuilder;
        r4.<init>();
        r5 = r11.c;
        r5 = com.tencent.smtt.utils.m.a(r5);
        r5 = r5.e();
        r4.append(r5);
        r4.append(r2);
        r2 = "&aid=";
        r4.append(r2);
        r4.append(r3);
        r2 = r4.toString();
        r3 = new java.util.HashMap;
        r3.<init>();
        r4 = "Content-Type";
        r5 = "application/octet-stream";
        r3.put(r4, r5);
        r4 = "Charset";
        r5 = "UTF-8";
        r3.put(r4, r5);
        r4 = r11.c;
        r4 = com.tencent.smtt.utils.j.a(r4);
        r5 = "QUA2";
        r3.put(r5, r4);
        r4 = 0;
        r5 = 0;
        r6 = new java.io.File;
        r7 = com.tencent.smtt.utils.FileUtil.a;
        r6.<init>(r7);
        r6 = new com.tencent.smtt.sdk.TbsLogReport$a;
        r7 = new java.lang.StringBuilder;
        r7.<init>();
        r8 = com.tencent.smtt.utils.FileUtil.a;
        r7.append(r8);
        r8 = "/tbslog_temp.zip";
        r7.append(r8);
        r7 = r7.toString();
        r6.<init>(r0, r7);
        r6.a();
        r0 = new java.io.File;
        r6 = com.tencent.smtt.utils.FileUtil.a;
        r7 = "tbslog_temp.zip";
        r0.<init>(r6, r7);
        r6 = new java.io.FileInputStream;
        r6.<init>(r0);
        r7 = 8192; // 0x2000 float:1.14794E-41 double:4.0474E-320;
        r7 = new byte[r7];
        r8 = new java.io.ByteArrayOutputStream;
        r8.<init>();
        r9 = r6.read(r7);
        r10 = -1;
        if (r9 == r10) goto L_0x00ec;
        r8.write(r7, r4, r9);
        goto L_0x00e1;
        r8.flush();
        r7 = com.tencent.smtt.utils.g.a();
        r9 = r8.toByteArray();
        r5 = r7.a(r9);
        r6.close();
    L_0x00fe:
        r8.close();
    L_0x0101:
        r0.delete();
        goto L_0x012f;
    L_0x0105:
        r7 = move-exception;
        goto L_0x011b;
    L_0x0107:
        r1 = move-exception;
        r8 = r5;
        goto L_0x014d;
    L_0x010a:
        r7 = move-exception;
        r8 = r5;
        goto L_0x011b;
    L_0x010d:
        r1 = move-exception;
        r8 = r5;
        goto L_0x014e;
    L_0x0110:
        r7 = move-exception;
        r6 = r5;
        goto L_0x011a;
    L_0x0113:
        r1 = move-exception;
        r0 = r5;
        r8 = r0;
        goto L_0x014e;
    L_0x0117:
        r7 = move-exception;
        r0 = r5;
        r6 = r0;
        r8 = r6;
        r7.printStackTrace();
        if (r6 == 0) goto L_0x0125;
        r6.close();
        goto L_0x0125;
        if (r8 == 0) goto L_0x012c;
        r8.close();
        goto L_0x012c;
        if (r0 == 0) goto L_0x012f;
        goto L_0x0101;
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r0.append(r2);
        r2 = "&ek=";
        r0.append(r2);
        r0.append(r1);
        r0 = r0.toString();
        r1 = new com.tencent.smtt.sdk.TbsLogReport$2;
        r1.<init>(r11);
        com.tencent.smtt.utils.f.a(r0, r3, r5, r1, r4);
        return;
    L_0x014c:
        r1 = move-exception;
        r5 = r6;
        if (r5 == 0) goto L_0x0155;
        r5.close();
        goto L_0x0155;
        if (r8 == 0) goto L_0x015c;
        r8.close();
        goto L_0x015c;
        if (r0 == 0) goto L_0x0161;
        r0.delete();
        goto L_0x0163;
        throw r1;
        goto L_0x0162;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.TbsLogReport.reportTbsLog():void");
    }

    public void setInstallErrorCode(int i, String str) {
        setInstallErrorCode(i, str, EventType.TYPE_INSTALL);
    }

    public void setInstallErrorCode(int i, String str, EventType eventType) {
        if (!(i == 200 || i == ErrorCode.COPY_INSTALL_SUCCESS || i == ErrorCode.INCRUPDATE_INSTALL_SUCCESS)) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("error occured in installation, errorCode:");
            stringBuilder.append(i);
            TbsLog.i(TbsDownloader.LOGTAG, stringBuilder.toString(), true);
        }
        TbsLogInfo tbsLogInfo = tbsLogInfo();
        tbsLogInfo.setFailDetail(str);
        a(i, tbsLogInfo, eventType);
    }

    public void setInstallErrorCode(int i, Throwable th) {
        TbsLogInfo tbsLogInfo = tbsLogInfo();
        tbsLogInfo.setFailDetail(th);
        a(i, tbsLogInfo, EventType.TYPE_INSTALL);
    }

    public void setLoadErrorCode(int i, String str) {
        TbsLogInfo tbsLogInfo = tbsLogInfo();
        tbsLogInfo.setErrorCode(i);
        tbsLogInfo.setEventTime(System.currentTimeMillis());
        tbsLogInfo.setFailDetail(str);
        eventReport(EventType.TYPE_LOAD, tbsLogInfo);
    }

    public void setLoadErrorCode(int i, Throwable th) {
        String stringBuilder;
        if (th != null) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("msg: ");
            stringBuilder2.append(th.getMessage());
            stringBuilder2.append("; err: ");
            stringBuilder2.append(th);
            stringBuilder2.append("; cause: ");
            stringBuilder2.append(Log.getStackTraceString(th.getCause()));
            stringBuilder = stringBuilder2.toString();
            if (stringBuilder.length() > 1024) {
                stringBuilder = stringBuilder.substring(0, 1024);
            }
        } else {
            stringBuilder = "NULL";
        }
        setLoadErrorCode(i, stringBuilder);
    }

    public void setShouldUploadEventReport(boolean z) {
        this.d = z;
    }

    public TbsLogInfo tbsLogInfo() {
        return new TbsLogInfo();
    }
}

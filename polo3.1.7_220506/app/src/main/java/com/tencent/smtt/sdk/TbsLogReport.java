package com.tencent.smtt.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.util.Log;
import com.lzy.okgo.p016db.DBHelper;
import com.slzhibo.library.http.utils.EncryptUtil;
import com.tencent.cos.xml.common.COSRequestHeaderKey;
import com.tencent.smtt.sdk.TbsDownloadConfig;
import com.tencent.smtt.utils.Apn;
import com.tencent.smtt.utils.C3789b;
import com.tencent.smtt.utils.C3811f;
import com.tencent.smtt.utils.C3813g;
import com.tencent.smtt.utils.C3816j;
import com.tencent.smtt.utils.C3820m;
import com.tencent.smtt.utils.FileUtil;
import com.tencent.smtt.utils.TbsLog;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import org.json.JSONArray;

/* loaded from: classes2.dex */
public class TbsLogReport {

    /* renamed from: a */
    public static TbsLogReport f10916a;

    /* renamed from: b */
    public Handler f10917b;

    /* renamed from: c */
    public Context f10918c;

    /* renamed from: d */
    public boolean f10919d = false;

    /* loaded from: classes2.dex */
    public enum EventType {
        TYPE_DOWNLOAD(0),
        TYPE_INSTALL(1),
        TYPE_LOAD(2),
        TYPE_DOWNLOAD_DECOUPLE(3),
        TYPE_INSTALL_DECOUPLE(4),
        TYPE_COOKIE_DB_SWITCH(5),
        TYPE_SDK_REPORT_INFO(6);
        

        /* renamed from: a */
        public int f10924a;

        EventType(int i) {
            this.f10924a = i;
        }
    }

    /* loaded from: classes2.dex */
    public static class TbsLogInfo implements Cloneable {

        /* renamed from: a */
        public int f10925a;

        /* renamed from: b */
        public long f10926b;

        /* renamed from: c */
        public String f10927c;

        /* renamed from: d */
        public String f10928d;

        /* renamed from: e */
        public int f10929e;

        /* renamed from: f */
        public int f10930f;

        /* renamed from: g */
        public int f10931g;

        /* renamed from: h */
        public int f10932h;

        /* renamed from: i */
        public String f10933i;

        /* renamed from: j */
        public int f10934j;

        /* renamed from: k */
        public int f10935k;

        /* renamed from: l */
        public long f10936l;

        /* renamed from: m */
        public long f10937m;

        /* renamed from: n */
        public int f10938n;

        /* renamed from: o */
        public String f10939o;

        /* renamed from: p */
        public String f10940p;

        /* renamed from: q */
        public long f10941q;

        public TbsLogInfo() {
            resetArgs();
        }

        public Object clone() {
            try {
                return super.clone();
            } catch (CloneNotSupportedException unused) {
                return this;
            }
        }

        public int getDownFinalFlag() {
            return this.f10935k;
        }

        public void resetArgs() {
            this.f10926b = 0L;
            this.f10927c = null;
            this.f10928d = null;
            this.f10929e = 0;
            this.f10930f = 0;
            this.f10931g = 0;
            this.f10932h = 2;
            this.f10933i = "unknown";
            this.f10934j = 0;
            this.f10935k = 2;
            this.f10936l = 0L;
            this.f10937m = 0L;
            this.f10938n = 1;
            this.f10925a = 0;
            this.f10939o = null;
            this.f10940p = null;
            this.f10941q = 0L;
        }

        public void setApn(String str) {
            this.f10933i = str;
        }

        public void setCheckErrorDetail(String str) {
            setErrorCode(108);
            this.f10939o = str;
        }

        public void setDownConsumeTime(long j) {
            this.f10937m += j;
        }

        public void setDownFinalFlag(int i) {
            this.f10935k = i;
        }

        public void setDownloadCancel(int i) {
            this.f10931g = i;
        }

        public void setDownloadSize(long j) {
            this.f10941q += j;
        }

        public void setDownloadUrl(String str) {
            if (this.f10927c != null) {
                str = this.f10927c + ";" + str;
            }
            this.f10927c = str;
        }

        public void setErrorCode(int i) {
            if (!(i == 100 || i == 110 || i == 120 || i == 111 || i >= 400)) {
                TbsLog.m11333i(TbsDownloader.LOGTAG, "error occured, errorCode:" + i, true);
            }
            if (i == 111) {
                TbsLog.m11333i(TbsDownloader.LOGTAG, "you are not in wifi, downloading stoped", true);
            }
            this.f10925a = i;
        }

        public void setEventTime(long j) {
            this.f10926b = j;
        }

        public void setFailDetail(String str) {
            if (str != null) {
                if (str.length() > 1024) {
                    str = str.substring(0, 1024);
                }
                this.f10940p = str;
            }
        }

        public void setFailDetail(Throwable th) {
            if (th == null) {
                this.f10940p = "";
                return;
            }
            String stackTraceString = Log.getStackTraceString(th);
            if (stackTraceString.length() > 1024) {
                stackTraceString = stackTraceString.substring(0, 1024);
            }
            this.f10940p = stackTraceString;
        }

        public void setHttpCode(int i) {
            this.f10929e = i;
        }

        public void setNetworkChange(int i) {
            this.f10938n = i;
        }

        public void setNetworkType(int i) {
            this.f10934j = i;
        }

        public void setPatchUpdateFlag(int i) {
            this.f10930f = i;
        }

        public void setPkgSize(long j) {
            this.f10936l = j;
        }

        public void setResolveIp(String str) {
            this.f10928d = str;
        }

        public void setUnpkgFlag(int i) {
            this.f10932h = i;
        }
    }

    /* renamed from: com.tencent.smtt.sdk.TbsLogReport$a */
    /* loaded from: classes2.dex */
    public static class C3687a {

        /* renamed from: a */
        public final String f10942a;

        /* renamed from: b */
        public final String f10943b;

        public C3687a(String str, String str2) {
            this.f10942a = str;
            this.f10943b = str2;
        }

        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x003e -> B:29:0x0041). Please submit an issue!!! */
        /* renamed from: a */
        public static void m11897a(File file) throws IOException {
            Exception e;
            RandomAccessFile randomAccessFile = null;
            RandomAccessFile randomAccessFile2 = null;
            randomAccessFile = null;
            try {
                try {
                    try {
                        randomAccessFile = new RandomAccessFile(file, "rw");
                    } catch (Throwable th) {
                        th = th;
                    }
                } catch (Exception e2) {
                    e = e2;
                }
            } catch (IOException e3) {
                e3.printStackTrace();
                randomAccessFile = randomAccessFile;
            }
            try {
                int parseInt = Integer.parseInt("00001000", 2);
                randomAccessFile.seek(7L);
                int read = randomAccessFile.read();
                if ((read & parseInt) > 0) {
                    randomAccessFile.seek(7L);
                    randomAccessFile.write((parseInt ^ (-1)) & 255 & read);
                }
                randomAccessFile.close();
                randomAccessFile = read;
            } catch (Exception e4) {
                e = e4;
                randomAccessFile2 = randomAccessFile;
                e.printStackTrace();
                if (randomAccessFile2 != null) {
                    randomAccessFile2.close();
                    randomAccessFile = randomAccessFile2;
                }
            } catch (Throwable th2) {
                th = th2;
                if (randomAccessFile != null) {
                    try {
                        randomAccessFile.close();
                    } catch (IOException e5) {
                        e5.printStackTrace();
                    }
                }
                throw th;
            }
        }

        /* JADX WARN: Can't wrap try/catch for region: R(8:85|3|(7:112|4|5|83|6|110|7)|(10:114|8|101|9|(2:10|(1:12)(1:117))|13|93|14|89|17)|39|91|40|43) */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x008d, code lost:
            r0 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:42:0x008e, code lost:
            r0.printStackTrace();
         */
        /* JADX WARN: Removed duplicated region for block: B:106:0x0079 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:87:0x006f A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:71:0x00d4 -> B:84:0x00d7). Please submit an issue!!! */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void m11898a() {
            ZipOutputStream zipOutputStream;
            FileOutputStream fileOutputStream;
            Exception e;
            ZipOutputStream zipOutputStream2;
            Throwable th;
            byte[] bArr;
            String str;
            BufferedInputStream bufferedInputStream;
            FileInputStream fileInputStream;
            Exception e2;
            BufferedInputStream bufferedInputStream2;
            try {
                try {
                    try {
                        fileOutputStream = new FileOutputStream(this.f10943b);
                        try {
                            zipOutputStream = new ZipOutputStream(new BufferedOutputStream(fileOutputStream));
                            try {
                                try {
                                    bArr = new byte[2048];
                                    str = this.f10942a;
                                    try {
                                        fileInputStream = new FileInputStream(str);
                                    } catch (Exception e3) {
                                        e2 = e3;
                                        fileInputStream = null;
                                        bufferedInputStream = null;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        fileInputStream = null;
                                        bufferedInputStream2 = null;
                                    }
                                } catch (Exception e4) {
                                    e = e4;
                                    e.printStackTrace();
                                    if (zipOutputStream != null) {
                                        try {
                                            zipOutputStream.close();
                                        } catch (IOException e5) {
                                            e5.printStackTrace();
                                        }
                                    }
                                    if (fileOutputStream != null) {
                                        fileOutputStream.close();
                                    }
                                    return;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        } catch (Exception e6) {
                            e = e6;
                            zipOutputStream = null;
                        } catch (Throwable th4) {
                            th = th4;
                            zipOutputStream2 = null;
                            if (zipOutputStream2 != null) {
                                try {
                                    zipOutputStream2.close();
                                } catch (IOException e7) {
                                    e7.printStackTrace();
                                }
                            }
                            if (fileOutputStream != null) {
                                try {
                                    fileOutputStream.close();
                                } catch (IOException e8) {
                                    e8.printStackTrace();
                                }
                            }
                            throw th;
                        }
                    } catch (IOException e9) {
                        e9.printStackTrace();
                    }
                    try {
                        bufferedInputStream = new BufferedInputStream(fileInputStream, 2048);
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
                            } catch (IOException e10) {
                                e10.printStackTrace();
                            }
                            try {
                                fileInputStream.close();
                            } catch (IOException e11) {
                                e = e11;
                                e.printStackTrace();
                                m11897a(new File(this.f10943b));
                                zipOutputStream.close();
                                fileOutputStream.close();
                            }
                        } catch (Exception e12) {
                            e2 = e12;
                            e2.printStackTrace();
                            if (bufferedInputStream != null) {
                                try {
                                    bufferedInputStream.close();
                                } catch (IOException e13) {
                                    e13.printStackTrace();
                                }
                            }
                            if (fileInputStream != null) {
                                try {
                                    fileInputStream.close();
                                } catch (IOException e14) {
                                    e = e14;
                                    e.printStackTrace();
                                    m11897a(new File(this.f10943b));
                                    zipOutputStream.close();
                                    fileOutputStream.close();
                                }
                            }
                            m11897a(new File(this.f10943b));
                            zipOutputStream.close();
                            fileOutputStream.close();
                        }
                    } catch (Exception e15) {
                        e2 = e15;
                        bufferedInputStream = null;
                        e2.printStackTrace();
                        if (bufferedInputStream != null) {
                        }
                        if (fileInputStream != null) {
                        }
                        m11897a(new File(this.f10943b));
                        zipOutputStream.close();
                        fileOutputStream.close();
                    } catch (Throwable th5) {
                        th = th5;
                        bufferedInputStream2 = null;
                        if (bufferedInputStream2 != null) {
                            try {
                                bufferedInputStream2.close();
                            } catch (IOException e16) {
                                e16.printStackTrace();
                            }
                        }
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (IOException e17) {
                                e17.printStackTrace();
                            }
                        }
                        throw th;
                    }
                    m11897a(new File(this.f10943b));
                    zipOutputStream.close();
                    fileOutputStream.close();
                } catch (Exception e18) {
                    e = e18;
                    zipOutputStream = null;
                    fileOutputStream = null;
                } catch (Throwable th6) {
                    th = th6;
                    zipOutputStream2 = null;
                    fileOutputStream = null;
                }
            } catch (Throwable th7) {
                th = th7;
            }
        }
    }

    public TbsLogReport(Context context) {
        this.f10917b = null;
        this.f10918c = context.getApplicationContext();
        HandlerThread handlerThread = new HandlerThread("TbsLogReportThread");
        handlerThread.start();
        this.f10917b = new Handler(handlerThread.getLooper()) { // from class: com.tencent.smtt.sdk.TbsLogReport.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                int i = message.what;
                if (i == 600) {
                    Object obj = message.obj;
                    if (obj instanceof TbsLogInfo) {
                        try {
                            int i2 = message.arg1;
                            TbsLogReport.this.m11925a(i2, (TbsLogInfo) obj);
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                } else if (i == 601) {
                    TbsLogReport.this.m11919b();
                }
            }
        };
    }

    /* renamed from: a */
    private String m11926a(int i) {
        return i + "|";
    }

    /* renamed from: a */
    private String m11923a(long j) {
        try {
            return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(new Date(j));
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: a */
    private String m11920a(String str) {
        StringBuilder sb = new StringBuilder();
        if (str == null) {
            str = "";
        }
        sb.append(str);
        sb.append("|");
        return sb.toString();
    }

    /* renamed from: a */
    private JSONArray m11927a() {
        String string = m11915d().getString("tbs_download_upload", null);
        if (string == null) {
            return new JSONArray();
        }
        try {
            JSONArray jSONArray = new JSONArray(string);
            if (jSONArray.length() > 5) {
                JSONArray jSONArray2 = new JSONArray();
                int length = jSONArray.length() - 1;
                if (length > jSONArray.length() - 5) {
                    jSONArray2.put(jSONArray.get(length));
                    return jSONArray2;
                }
            }
            return jSONArray;
        } catch (Exception unused) {
            return new JSONArray();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m11925a(int i, TbsLogInfo tbsLogInfo) {
        StringBuilder sb = new StringBuilder();
        sb.append(m11926a(i));
        sb.append(m11920a(C3789b.m11297f(this.f10918c)));
        sb.append(m11920a(C3816j.m11234a(this.f10918c)));
        sb.append(m11926a(C3741o.m11672a().m11618i(this.f10918c)));
        String str = Build.MODEL;
        try {
            str = new String(str.getBytes("UTF-8"), "ISO8859-1");
        } catch (Exception unused) {
        }
        sb.append(m11920a(str));
        String packageName = this.f10918c.getPackageName();
        sb.append(m11920a(packageName));
        sb.append(TbsConfig.APP_WX.equals(packageName) ? m11920a(C3789b.m11311a(this.f10918c, TbsDownloader.TBS_METADATA)) : m11926a(C3789b.m11299d(this.f10918c)));
        sb.append(m11920a(m11923a(tbsLogInfo.f10926b)));
        sb.append(m11920a(tbsLogInfo.f10927c));
        sb.append(m11920a(tbsLogInfo.f10928d));
        sb.append(m11926a(tbsLogInfo.f10929e));
        sb.append(m11926a(tbsLogInfo.f10930f));
        sb.append(m11926a(tbsLogInfo.f10931g));
        sb.append(m11926a(tbsLogInfo.f10932h));
        sb.append(m11920a(tbsLogInfo.f10933i));
        sb.append(m11926a(tbsLogInfo.f10934j));
        sb.append(m11926a(tbsLogInfo.f10935k));
        sb.append(m11918b(tbsLogInfo.f10941q));
        sb.append(m11918b(tbsLogInfo.f10936l));
        sb.append(m11918b(tbsLogInfo.f10937m));
        sb.append(m11926a(tbsLogInfo.f10938n));
        sb.append(m11926a(tbsLogInfo.f10925a));
        sb.append(m11920a(tbsLogInfo.f10939o));
        sb.append(m11920a(tbsLogInfo.f10940p));
        sb.append(m11926a(TbsDownloadConfig.getInstance(this.f10918c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0)));
        sb.append(m11920a(C3789b.m11294i(this.f10918c)));
        sb.append(m11920a("4.3.0.67_43967"));
        sb.append(false);
        SharedPreferences d = m11915d();
        JSONArray a = m11927a();
        JSONArray jSONArray = new JSONArray();
        if (jSONArray.length() >= 5) {
            for (int i2 = 4; i2 >= 1; i2--) {
                try {
                    jSONArray.put(a.get(jSONArray.length() - i2));
                } catch (Exception unused2) {
                    TbsLog.m11336e(DBHelper.TABLE_UPLOAD, "JSONArray transform error!");
                }
            }
            a = jSONArray;
        }
        a.put(sb.toString());
        SharedPreferences.Editor edit = d.edit();
        edit.putString("tbs_download_upload", a.toString());
        edit.commit();
        if (this.f10919d || i != EventType.TYPE_LOAD.f10924a) {
            m11919b();
        }
    }

    /* renamed from: a */
    private void m11924a(int i, TbsLogInfo tbsLogInfo, EventType eventType) {
        tbsLogInfo.setErrorCode(i);
        tbsLogInfo.setEventTime(System.currentTimeMillis());
        QbSdk.f10791m.onInstallFinish(i);
        eventReport(eventType, tbsLogInfo);
    }

    /* renamed from: b */
    private String m11918b(long j) {
        return j + "|";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m11919b() {
        String str;
        String str2;
        Map<String, Object> map = QbSdk.f10792n;
        if (map == null || !map.containsKey(QbSdk.KEY_SET_SENDREQUEST_AND_UPLOAD) || !QbSdk.f10792n.get(QbSdk.KEY_SET_SENDREQUEST_AND_UPLOAD).equals("false")) {
            str = TbsDownloader.LOGTAG;
            TbsLog.m11334i(str, "[TbsApkDownloadStat.reportDownloadStat]");
            JSONArray a = m11927a();
            if (a == null || a.length() == 0) {
                str2 = "[TbsApkDownloadStat.reportDownloadStat] no data";
            } else {
                TbsLog.m11334i(str, "[TbsApkDownloadStat.reportDownloadStat] jsonArray:" + a);
                try {
                    String a2 = C3811f.m11260a(C3820m.m11215a(this.f10918c).m11213c(), a.toString().getBytes(EncryptUtil.CHARSET), new C3811f.AbstractC3812a() { // from class: com.tencent.smtt.sdk.TbsLogReport.3
                        @Override // com.tencent.smtt.utils.C3811f.AbstractC3812a
                        /* renamed from: a */
                        public void mo11256a(int i) {
                            TbsLog.m11334i(TbsDownloader.LOGTAG, "[TbsApkDownloadStat.reportDownloadStat] onHttpResponseCode:" + i);
                            if (i < 300) {
                                TbsLogReport.this.m11916c();
                            }
                        }
                    }, true);
                    TbsLog.m11334i(str, "[TbsApkDownloadStat.reportDownloadStat] response:" + a2 + " testcase: -1");
                    return;
                } catch (Throwable th) {
                    th.printStackTrace();
                    return;
                }
            }
        } else {
            str = DBHelper.TABLE_UPLOAD;
            str2 = "[TbsLogReport.sendLogReportRequest] -- SET_SENDREQUEST_AND_UPLOAD is false";
        }
        TbsLog.m11334i(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m11916c() {
        SharedPreferences.Editor edit = m11915d().edit();
        edit.remove("tbs_download_upload");
        edit.commit();
    }

    /* renamed from: d */
    private SharedPreferences m11915d() {
        return this.f10918c.getSharedPreferences("tbs_download_stat", 4);
    }

    public static TbsLogReport getInstance(Context context) {
        if (f10916a == null) {
            synchronized (TbsLogReport.class) {
                if (f10916a == null) {
                    f10916a = new TbsLogReport(context);
                }
            }
        }
        return f10916a;
    }

    public void clear() {
        try {
            SharedPreferences.Editor edit = m11915d().edit();
            edit.clear();
            edit.commit();
        } catch (Exception unused) {
        }
    }

    public void dailyReport() {
        this.f10917b.sendEmptyMessage(601);
    }

    public void eventReport(EventType eventType, TbsLogInfo tbsLogInfo) {
        try {
            Message obtainMessage = this.f10917b.obtainMessage();
            obtainMessage.what = 600;
            obtainMessage.arg1 = eventType.f10924a;
            obtainMessage.obj = (TbsLogInfo) tbsLogInfo.clone();
            this.f10917b.sendMessage(obtainMessage);
        } catch (Throwable th) {
            TbsLog.m11329w(DBHelper.TABLE_UPLOAD, "[TbsLogReport.eventReport] error, message=" + th.getMessage());
        }
    }

    public boolean getShouldUploadEventReport() {
        return this.f10919d;
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x012c, code lost:
        if (r0 != 0) goto L_0x0101;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:63:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0127 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0150 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0157 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0120 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v12, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r0v13, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r8v10, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Unknown variable types count: 2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void reportTbsLog() {
        ?? tbsLogFilePath;
        ByteArrayOutputStream byteArrayOutputStream;
        Throwable th;
        File file;
        ?? r8;
        Exception e;
        FileInputStream fileInputStream;
        Map<String, Object> map = QbSdk.f10792n;
        if (map != null && map.containsKey(QbSdk.KEY_SET_SENDREQUEST_AND_UPLOAD) && QbSdk.f10792n.get(QbSdk.KEY_SET_SENDREQUEST_AND_UPLOAD).equals("false")) {
            TbsLog.m11334i(DBHelper.TABLE_UPLOAD, "[TbsLogReport.reportTbsLog] -- SET_SENDREQUEST_AND_UPLOAD is false");
        } else if (Apn.getApnType(this.f10918c) == 3 && (tbsLogFilePath = TbsLog.getTbsLogFilePath()) != 0) {
            String b = C3813g.m11255a().m11252b();
            String f = C3789b.m11297f(this.f10918c);
            String i = C3789b.m11294i(this.f10918c);
            byte[] bytes = f.getBytes();
            byte[] bytes2 = i.getBytes();
            try {
                bytes = C3813g.m11255a().m11254a(bytes);
                bytes2 = C3813g.m11255a().m11254a(bytes2);
            } catch (Exception unused) {
            }
            String str = C3820m.m11215a(this.f10918c).m11211e() + C3813g.m11251b(bytes) + "&aid=" + C3813g.m11251b(bytes2);
            HashMap hashMap = new HashMap();
            hashMap.put("Content-Type", COSRequestHeaderKey.APPLICATION_OCTET_STREAM);
            hashMap.put("Charset", "UTF-8");
            hashMap.put("QUA2", C3816j.m11234a(this.f10918c));
            FileInputStream fileInputStream2 = null;
            r5 = null;
            byte[] bArr = null;
            fileInputStream2 = null;
            try {
                try {
                    new File(FileUtil.f11375a);
                    new C3687a(tbsLogFilePath, FileUtil.f11375a + "/tbslog_temp.zip").m11898a();
                    tbsLogFilePath = new File(FileUtil.f11375a, "tbslog_temp.zip");
                } catch (Throwable th2) {
                    th = th2;
                }
                try {
                    fileInputStream = new FileInputStream((File) tbsLogFilePath);
                } catch (Exception e2) {
                    e = e2;
                    fileInputStream = null;
                    tbsLogFilePath = tbsLogFilePath;
                    r8 = fileInputStream;
                    e.printStackTrace();
                    if (fileInputStream != null) {
                    }
                    if (r8 != null) {
                    }
                } catch (Throwable th3) {
                    th = th3;
                    byteArrayOutputStream = null;
                    file = tbsLogFilePath;
                    if (fileInputStream2 != null) {
                        try {
                            fileInputStream2.close();
                        } catch (Exception unused2) {
                        }
                    }
                    if (byteArrayOutputStream != null) {
                        try {
                            byteArrayOutputStream.close();
                        } catch (Exception unused3) {
                        }
                    }
                    if (file != null) {
                        file.delete();
                    }
                    throw th;
                }
                try {
                    byte[] bArr2 = new byte[8192];
                    r8 = new ByteArrayOutputStream();
                    while (true) {
                        try {
                            int read = fileInputStream.read(bArr2);
                            if (read == -1) {
                                break;
                            }
                            r8.write(bArr2, 0, read);
                        } catch (Exception e3) {
                            e = e3;
                            e.printStackTrace();
                            if (fileInputStream != null) {
                                try {
                                    fileInputStream.close();
                                } catch (Exception unused4) {
                                }
                            }
                            if (r8 != null) {
                                try {
                                    r8.close();
                                } catch (Exception unused5) {
                                }
                            }
                        }
                    }
                    r8.flush();
                    bArr = C3813g.m11255a().m11254a(r8.toByteArray());
                    try {
                        fileInputStream.close();
                    } catch (Exception unused6) {
                    }
                    try {
                        r8.close();
                    } catch (Exception unused7) {
                    }
                } catch (Exception e4) {
                    e = e4;
                    r8 = null;
                } catch (Throwable th4) {
                    th = th4;
                    byteArrayOutputStream = null;
                    fileInputStream2 = fileInputStream;
                    file = tbsLogFilePath;
                    if (fileInputStream2 != null) {
                    }
                    if (byteArrayOutputStream != null) {
                    }
                    if (file != null) {
                    }
                    throw th;
                }
            } catch (Exception e5) {
                e = e5;
                tbsLogFilePath = 0;
                fileInputStream = null;
            } catch (Throwable th5) {
                th = th5;
                file = null;
                byteArrayOutputStream = null;
            }
            tbsLogFilePath.delete();
            C3811f.m11261a(str + "&ek=" + b, hashMap, bArr, new C3811f.AbstractC3812a() { // from class: com.tencent.smtt.sdk.TbsLogReport.2
                @Override // com.tencent.smtt.utils.C3811f.AbstractC3812a
                /* renamed from: a */
                public void mo11256a(int i2) {
                    TbsLog.m11334i(TbsDownloader.LOGTAG, "[TbsApkDownloadStat.reportTbsLog] httpResponseCode=" + i2);
                }
            }, false);
        }
    }

    public void setInstallErrorCode(int i, String str) {
        setInstallErrorCode(i, str, EventType.TYPE_INSTALL);
    }

    public void setInstallErrorCode(int i, String str, EventType eventType) {
        if (!(i == 200 || i == 220 || i == 221)) {
            TbsLog.m11333i(TbsDownloader.LOGTAG, "error occured in installation, errorCode:" + i, true);
        }
        TbsLogInfo tbsLogInfo = tbsLogInfo();
        tbsLogInfo.setFailDetail(str);
        m11924a(i, tbsLogInfo, eventType);
    }

    public void setInstallErrorCode(int i, Throwable th) {
        TbsLogInfo tbsLogInfo = tbsLogInfo();
        tbsLogInfo.setFailDetail(th);
        m11924a(i, tbsLogInfo, EventType.TYPE_INSTALL);
    }

    public void setLoadErrorCode(int i, String str) {
        TbsLogInfo tbsLogInfo = tbsLogInfo();
        tbsLogInfo.setErrorCode(i);
        tbsLogInfo.setEventTime(System.currentTimeMillis());
        tbsLogInfo.setFailDetail(str);
        eventReport(EventType.TYPE_LOAD, tbsLogInfo);
    }

    public void setLoadErrorCode(int i, Throwable th) {
        String str;
        if (th != null) {
            str = "msg: " + th.getMessage() + "; err: " + th + "; cause: " + Log.getStackTraceString(th.getCause());
            if (str.length() > 1024) {
                str = str.substring(0, 1024);
            }
        } else {
            str = "NULL";
        }
        setLoadErrorCode(i, str);
    }

    public void setShouldUploadEventReport(boolean z) {
        this.f10919d = z;
    }

    public TbsLogInfo tbsLogInfo() {
        return new TbsLogInfo();
    }
}

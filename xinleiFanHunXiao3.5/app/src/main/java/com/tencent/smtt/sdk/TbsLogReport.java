package com.tencent.smtt.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.util.Log;
import com.alipay.sdk.util.C1047i;
import com.amazonaws.services.p025s3.util.Mimetypes;
import com.slzhibo.library.http.utils.EncryptUtil;
import com.slzhibo.library.utils.DateUtils;
import com.tencent.smtt.sdk.TbsDownloadConfig;
import com.tencent.smtt.utils.Apn;
import com.tencent.smtt.utils.C8627b;
import com.tencent.smtt.utils.C8649f;
import com.tencent.smtt.utils.C8651g;
import com.tencent.smtt.utils.C8654j;
import com.tencent.smtt.utils.C8658m;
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

/* loaded from: classes9.dex */
public class TbsLogReport {

    /* renamed from: a */
    private static TbsLogReport f3511a;

    /* renamed from: b */
    private Handler f3512b;

    /* renamed from: c */
    private Context f3513c;

    /* renamed from: d */
    private boolean f3514d = false;

    /* loaded from: classes9.dex */
    public enum EventType {
        TYPE_DOWNLOAD(0),
        TYPE_INSTALL(1),
        TYPE_LOAD(2),
        TYPE_DOWNLOAD_DECOUPLE(3),
        TYPE_INSTALL_DECOUPLE(4),
        TYPE_COOKIE_DB_SWITCH(5),
        TYPE_SDK_REPORT_INFO(6);
        

        /* renamed from: a */
        int f3519a;

        EventType(int i) {
            this.f3519a = i;
        }
    }

    /* loaded from: classes9.dex */
    public static class TbsLogInfo implements Cloneable {

        /* renamed from: a */
        int f3520a;

        /* renamed from: b */
        private long f3521b;

        /* renamed from: c */
        private String f3522c;

        /* renamed from: d */
        private String f3523d;

        /* renamed from: e */
        private int f3524e;

        /* renamed from: f */
        private int f3525f;

        /* renamed from: g */
        private int f3526g;

        /* renamed from: h */
        private int f3527h;

        /* renamed from: i */
        private String f3528i;

        /* renamed from: j */
        private int f3529j;

        /* renamed from: k */
        private int f3530k;

        /* renamed from: l */
        private long f3531l;

        /* renamed from: m */
        private long f3532m;

        /* renamed from: n */
        private int f3533n;

        /* renamed from: o */
        private String f3534o;

        /* renamed from: p */
        private String f3535p;

        /* renamed from: q */
        private long f3536q;

        private TbsLogInfo() {
            resetArgs();
        }

        protected Object clone() {
            try {
                return super.clone();
            } catch (CloneNotSupportedException unused) {
                return this;
            }
        }

        public int getDownFinalFlag() {
            return this.f3530k;
        }

        public void resetArgs() {
            this.f3521b = 0L;
            this.f3522c = null;
            this.f3523d = null;
            this.f3524e = 0;
            this.f3525f = 0;
            this.f3526g = 0;
            this.f3527h = 2;
            this.f3528i = "unknown";
            this.f3529j = 0;
            this.f3530k = 2;
            this.f3531l = 0L;
            this.f3532m = 0L;
            this.f3533n = 1;
            this.f3520a = 0;
            this.f3534o = null;
            this.f3535p = null;
            this.f3536q = 0L;
        }

        public void setApn(String str) {
            this.f3528i = str;
        }

        public void setCheckErrorDetail(String str) {
            setErrorCode(108);
            this.f3534o = str;
        }

        public void setDownConsumeTime(long j) {
            this.f3532m += j;
        }

        public void setDownFinalFlag(int i) {
            this.f3530k = i;
        }

        public void setDownloadCancel(int i) {
            this.f3526g = i;
        }

        public void setDownloadSize(long j) {
            this.f3536q += j;
        }

        public void setDownloadUrl(String str) {
            if (this.f3522c != null) {
                str = this.f3522c + C1047i.f649b + str;
            }
            this.f3522c = str;
        }

        public void setErrorCode(int i) {
            if (!(i == 100 || i == 110 || i == 120 || i == 111 || i >= 400)) {
                TbsLog.m393i(TbsDownloader.LOGTAG, "error occured, errorCode:" + i, true);
            }
            if (i == 111) {
                TbsLog.m393i(TbsDownloader.LOGTAG, "you are not in wifi, downloading stoped", true);
            }
            this.f3520a = i;
        }

        public void setEventTime(long j) {
            this.f3521b = j;
        }

        public void setFailDetail(String str) {
            if (str != null) {
                if (str.length() > 1024) {
                    str = str.substring(0, 1024);
                }
                this.f3535p = str;
            }
        }

        public void setFailDetail(Throwable th) {
            if (th == null) {
                this.f3535p = "";
                return;
            }
            String stackTraceString = Log.getStackTraceString(th);
            if (stackTraceString.length() > 1024) {
                stackTraceString = stackTraceString.substring(0, 1024);
            }
            this.f3535p = stackTraceString;
        }

        public void setHttpCode(int i) {
            this.f3524e = i;
        }

        public void setNetworkChange(int i) {
            this.f3533n = i;
        }

        public void setNetworkType(int i) {
            this.f3529j = i;
        }

        public void setPatchUpdateFlag(int i) {
            this.f3525f = i;
        }

        public void setPkgSize(long j) {
            this.f3531l = j;
        }

        public void setResolveIp(String str) {
            this.f3523d = str;
        }

        public void setUnpkgFlag(int i) {
            this.f3527h = i;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.tencent.smtt.sdk.TbsLogReport$a */
    /* loaded from: classes9.dex */
    public static class C8525a {

        /* renamed from: a */
        private final String f3537a;

        /* renamed from: b */
        private final String f3538b;

        public C8525a(String str, String str2) {
            this.f3537a = str;
            this.f3538b = str2;
        }

        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x003e -> B:29:0x0041). Please submit an issue!!! */
        /* renamed from: a */
        private static void m957a(File file) throws IOException {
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
        public void m958a() {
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
                        fileOutputStream = new FileOutputStream(this.f3538b);
                        try {
                            zipOutputStream = new ZipOutputStream(new BufferedOutputStream(fileOutputStream));
                            try {
                                try {
                                    bArr = new byte[2048];
                                    str = this.f3537a;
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
                                m957a(new File(this.f3538b));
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
                                    m957a(new File(this.f3538b));
                                    zipOutputStream.close();
                                    fileOutputStream.close();
                                }
                            }
                            m957a(new File(this.f3538b));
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
                        m957a(new File(this.f3538b));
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
                    m957a(new File(this.f3538b));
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

    private TbsLogReport(Context context) {
        this.f3512b = null;
        this.f3513c = context.getApplicationContext();
        HandlerThread handlerThread = new HandlerThread("TbsLogReportThread");
        handlerThread.start();
        this.f3512b = new Handler(handlerThread.getLooper()) { // from class: com.tencent.smtt.sdk.TbsLogReport.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                int i = message.what;
                if (i == 600) {
                    Object obj = message.obj;
                    if (obj instanceof TbsLogInfo) {
                        try {
                            int i2 = message.arg1;
                            TbsLogReport.this.m985a(i2, (TbsLogInfo) obj);
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                } else if (i == 601) {
                    TbsLogReport.this.m979b();
                }
            }
        };
    }

    /* renamed from: a */
    private String m986a(int i) {
        return i + "|";
    }

    /* renamed from: a */
    private String m983a(long j) {
        try {
            return new SimpleDateFormat(DateUtils.C_TIME_PATTON_DEFAULT, Locale.getDefault()).format(new Date(j));
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: a */
    private String m980a(String str) {
        StringBuilder sb = new StringBuilder();
        if (str == null) {
            str = "";
        }
        sb.append(str);
        sb.append("|");
        return sb.toString();
    }

    /* renamed from: a */
    private JSONArray m987a() {
        String string = m975d().getString("tbs_download_upload", null);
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
    public void m985a(int i, TbsLogInfo tbsLogInfo) {
        StringBuilder sb = new StringBuilder();
        sb.append(m986a(i));
        sb.append(m980a(C8627b.m357f(this.f3513c)));
        sb.append(m980a(C8654j.m294a(this.f3513c)));
        sb.append(m986a(C8579o.m732a().m678i(this.f3513c)));
        String str = Build.MODEL;
        try {
            str = new String(str.getBytes("UTF-8"), "ISO8859-1");
        } catch (Exception unused) {
        }
        sb.append(m980a(str));
        String packageName = this.f3513c.getPackageName();
        sb.append(m980a(packageName));
        sb.append(TbsConfig.APP_WX.equals(packageName) ? m980a(C8627b.m371a(this.f3513c, TbsDownloader.TBS_METADATA)) : m986a(C8627b.m359d(this.f3513c)));
        sb.append(m980a(m983a(tbsLogInfo.f3521b)));
        sb.append(m980a(tbsLogInfo.f3522c));
        sb.append(m980a(tbsLogInfo.f3523d));
        sb.append(m986a(tbsLogInfo.f3524e));
        sb.append(m986a(tbsLogInfo.f3525f));
        sb.append(m986a(tbsLogInfo.f3526g));
        sb.append(m986a(tbsLogInfo.f3527h));
        sb.append(m980a(tbsLogInfo.f3528i));
        sb.append(m986a(tbsLogInfo.f3529j));
        sb.append(m986a(tbsLogInfo.f3530k));
        sb.append(m978b(tbsLogInfo.f3536q));
        sb.append(m978b(tbsLogInfo.f3531l));
        sb.append(m978b(tbsLogInfo.f3532m));
        sb.append(m986a(tbsLogInfo.f3533n));
        sb.append(m986a(tbsLogInfo.f3520a));
        sb.append(m980a(tbsLogInfo.f3534o));
        sb.append(m980a(tbsLogInfo.f3535p));
        sb.append(m986a(TbsDownloadConfig.getInstance(this.f3513c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0)));
        sb.append(m980a(C8627b.m354i(this.f3513c)));
        sb.append(m980a("4.3.0.67_43967"));
        sb.append(false);
        SharedPreferences d = m975d();
        JSONArray a = m987a();
        JSONArray jSONArray = new JSONArray();
        if (jSONArray.length() >= 5) {
            for (int i2 = 4; i2 >= 1; i2--) {
                try {
                    jSONArray.put(a.get(jSONArray.length() - i2));
                } catch (Exception unused2) {
                    TbsLog.m396e("upload", "JSONArray transform error!");
                }
            }
            a = jSONArray;
        }
        a.put(sb.toString());
        SharedPreferences.Editor edit = d.edit();
        edit.putString("tbs_download_upload", a.toString());
        edit.commit();
        if (this.f3514d || i != EventType.TYPE_LOAD.f3519a) {
            m979b();
        }
    }

    /* renamed from: a */
    private void m984a(int i, TbsLogInfo tbsLogInfo, EventType eventType) {
        tbsLogInfo.setErrorCode(i);
        tbsLogInfo.setEventTime(System.currentTimeMillis());
        QbSdk.f3386m.onInstallFinish(i);
        eventReport(eventType, tbsLogInfo);
    }

    /* renamed from: b */
    private String m978b(long j) {
        return j + "|";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m979b() {
        String str;
        String str2;
        Map<String, Object> map = QbSdk.f3387n;
        if (map == null || !map.containsKey(QbSdk.KEY_SET_SENDREQUEST_AND_UPLOAD) || !QbSdk.f3387n.get(QbSdk.KEY_SET_SENDREQUEST_AND_UPLOAD).equals("false")) {
            str = TbsDownloader.LOGTAG;
            TbsLog.m394i(str, "[TbsApkDownloadStat.reportDownloadStat]");
            JSONArray a = m987a();
            if (a == null || a.length() == 0) {
                str2 = "[TbsApkDownloadStat.reportDownloadStat] no data";
            } else {
                TbsLog.m394i(str, "[TbsApkDownloadStat.reportDownloadStat] jsonArray:" + a);
                try {
                    String a2 = C8649f.m320a(C8658m.m275a(this.f3513c).m273c(), a.toString().getBytes(EncryptUtil.CHARSET), new C8649f.AbstractC8650a() { // from class: com.tencent.smtt.sdk.TbsLogReport.3
                        @Override // com.tencent.smtt.utils.C8649f.AbstractC8650a
                        /* renamed from: a */
                        public void mo316a(int i) {
                            TbsLog.m394i(TbsDownloader.LOGTAG, "[TbsApkDownloadStat.reportDownloadStat] onHttpResponseCode:" + i);
                            if (i < 300) {
                                TbsLogReport.this.m976c();
                            }
                        }
                    }, true);
                    TbsLog.m394i(str, "[TbsApkDownloadStat.reportDownloadStat] response:" + a2 + " testcase: -1");
                    return;
                } catch (Throwable th) {
                    th.printStackTrace();
                    return;
                }
            }
        } else {
            str = "upload";
            str2 = "[TbsLogReport.sendLogReportRequest] -- SET_SENDREQUEST_AND_UPLOAD is false";
        }
        TbsLog.m394i(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m976c() {
        SharedPreferences.Editor edit = m975d().edit();
        edit.remove("tbs_download_upload");
        edit.commit();
    }

    /* renamed from: d */
    private SharedPreferences m975d() {
        return this.f3513c.getSharedPreferences("tbs_download_stat", 4);
    }

    public static TbsLogReport getInstance(Context context) {
        if (f3511a == null) {
            synchronized (TbsLogReport.class) {
                if (f3511a == null) {
                    f3511a = new TbsLogReport(context);
                }
            }
        }
        return f3511a;
    }

    public void clear() {
        try {
            SharedPreferences.Editor edit = m975d().edit();
            edit.clear();
            edit.commit();
        } catch (Exception unused) {
        }
    }

    public void dailyReport() {
        this.f3512b.sendEmptyMessage(601);
    }

    public void eventReport(EventType eventType, TbsLogInfo tbsLogInfo) {
        try {
            Message obtainMessage = this.f3512b.obtainMessage();
            obtainMessage.what = 600;
            obtainMessage.arg1 = eventType.f3519a;
            obtainMessage.obj = (TbsLogInfo) tbsLogInfo.clone();
            this.f3512b.sendMessage(obtainMessage);
        } catch (Throwable th) {
            TbsLog.m389w("upload", "[TbsLogReport.eventReport] error, message=" + th.getMessage());
        }
    }

    public boolean getShouldUploadEventReport() {
        return this.f3514d;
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
        Map<String, Object> map = QbSdk.f3387n;
        if (map != null && map.containsKey(QbSdk.KEY_SET_SENDREQUEST_AND_UPLOAD) && QbSdk.f3387n.get(QbSdk.KEY_SET_SENDREQUEST_AND_UPLOAD).equals("false")) {
            TbsLog.m394i("upload", "[TbsLogReport.reportTbsLog] -- SET_SENDREQUEST_AND_UPLOAD is false");
        } else if (Apn.getApnType(this.f3513c) == 3 && (tbsLogFilePath = TbsLog.getTbsLogFilePath()) != 0) {
            String b = C8651g.m315a().m312b();
            String f = C8627b.m357f(this.f3513c);
            String i = C8627b.m354i(this.f3513c);
            byte[] bytes = f.getBytes();
            byte[] bytes2 = i.getBytes();
            try {
                bytes = C8651g.m315a().m314a(bytes);
                bytes2 = C8651g.m315a().m314a(bytes2);
            } catch (Exception unused) {
            }
            String str = C8658m.m275a(this.f3513c).m271e() + C8651g.m311b(bytes) + "&aid=" + C8651g.m311b(bytes2);
            HashMap hashMap = new HashMap();
            hashMap.put("Content-Type", Mimetypes.MIMETYPE_OCTET_STREAM);
            hashMap.put("Charset", "UTF-8");
            hashMap.put("QUA2", C8654j.m294a(this.f3513c));
            FileInputStream fileInputStream2 = null;
            r5 = null;
            byte[] bArr = null;
            fileInputStream2 = null;
            try {
                try {
                    new File(FileUtil.f3970a);
                    new C8525a(tbsLogFilePath, FileUtil.f3970a + "/tbslog_temp.zip").m958a();
                    tbsLogFilePath = new File(FileUtil.f3970a, "tbslog_temp.zip");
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
                    bArr = C8651g.m315a().m314a(r8.toByteArray());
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
            C8649f.m321a(str + "&ek=" + b, hashMap, bArr, new C8649f.AbstractC8650a() { // from class: com.tencent.smtt.sdk.TbsLogReport.2
                @Override // com.tencent.smtt.utils.C8649f.AbstractC8650a
                /* renamed from: a */
                public void mo316a(int i2) {
                    TbsLog.m394i(TbsDownloader.LOGTAG, "[TbsApkDownloadStat.reportTbsLog] httpResponseCode=" + i2);
                }
            }, false);
        }
    }

    public void setInstallErrorCode(int i, String str) {
        setInstallErrorCode(i, str, EventType.TYPE_INSTALL);
    }

    public void setInstallErrorCode(int i, String str, EventType eventType) {
        if (!(i == 200 || i == 220 || i == 221)) {
            TbsLog.m393i(TbsDownloader.LOGTAG, "error occured in installation, errorCode:" + i, true);
        }
        TbsLogInfo tbsLogInfo = tbsLogInfo();
        tbsLogInfo.setFailDetail(str);
        m984a(i, tbsLogInfo, eventType);
    }

    public void setInstallErrorCode(int i, Throwable th) {
        TbsLogInfo tbsLogInfo = tbsLogInfo();
        tbsLogInfo.setFailDetail(th);
        m984a(i, tbsLogInfo, EventType.TYPE_INSTALL);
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
        this.f3514d = z;
    }

    public TbsLogInfo tbsLogInfo() {
        return new TbsLogInfo();
    }
}

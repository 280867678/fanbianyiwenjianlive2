package com.tencent.smtt.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.util.Log;
import com.alipay.sdk.util.C2794j;
import com.tencent.bugly.Bugly;
import com.tencent.smtt.sdk.TbsDownloadConfig;
import com.tencent.smtt.utils.C13265b;
import com.tencent.smtt.utils.C13287f;
import com.tencent.smtt.utils.C13292j;
import com.tencent.smtt.utils.C13296m;
import com.tencent.smtt.utils.TbsLog;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import org.json.JSONArray;

/* loaded from: classes3.dex */
public class TbsLogReport {

    /* renamed from: a */
    private static TbsLogReport f45968a;

    /* renamed from: b */
    private Handler f45969b;

    /* renamed from: c */
    private Context f45970c;

    /* renamed from: d */
    private boolean f45971d = false;

    /* loaded from: classes3.dex */
    public enum EventType {
        TYPE_DOWNLOAD(0),
        TYPE_INSTALL(1),
        TYPE_LOAD(2),
        TYPE_DOWNLOAD_DECOUPLE(3),
        TYPE_INSTALL_DECOUPLE(4),
        TYPE_COOKIE_DB_SWITCH(5),
        TYPE_SDK_REPORT_INFO(6);
        

        /* renamed from: a */
        int f45976a;

        EventType(int i) {
            this.f45976a = i;
        }
    }

    /* loaded from: classes3.dex */
    public static class TbsLogInfo implements Cloneable {

        /* renamed from: a */
        int f45977a;

        /* renamed from: b */
        private long f45978b;

        /* renamed from: c */
        private String f45979c;

        /* renamed from: d */
        private String f45980d;

        /* renamed from: e */
        private int f45981e;

        /* renamed from: f */
        private int f45982f;

        /* renamed from: g */
        private int f45983g;

        /* renamed from: h */
        private int f45984h;

        /* renamed from: i */
        private String f45985i;

        /* renamed from: j */
        private int f45986j;

        /* renamed from: k */
        private int f45987k;

        /* renamed from: l */
        private long f45988l;

        /* renamed from: m */
        private long f45989m;

        /* renamed from: n */
        private int f45990n;

        /* renamed from: o */
        private String f45991o;

        /* renamed from: p */
        private String f45992p;

        /* renamed from: q */
        private long f45993q;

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
            return this.f45987k;
        }

        public void resetArgs() {
            this.f45978b = 0L;
            this.f45979c = null;
            this.f45980d = null;
            this.f45981e = 0;
            this.f45982f = 0;
            this.f45983g = 0;
            this.f45984h = 2;
            this.f45985i = "unknown";
            this.f45986j = 0;
            this.f45987k = 2;
            this.f45988l = 0L;
            this.f45989m = 0L;
            this.f45990n = 1;
            this.f45977a = 0;
            this.f45991o = null;
            this.f45992p = null;
            this.f45993q = 0L;
        }

        public void setApn(String str) {
            this.f45985i = str;
        }

        public void setCheckErrorDetail(String str) {
            setErrorCode(108);
            this.f45991o = str;
        }

        public void setDownConsumeTime(long j) {
            this.f45989m += j;
        }

        public void setDownFinalFlag(int i) {
            this.f45987k = i;
        }

        public void setDownloadCancel(int i) {
            this.f45983g = i;
        }

        public void setDownloadSize(long j) {
            this.f45993q += j;
        }

        public void setDownloadUrl(String str) {
            if (this.f45979c != null) {
                str = this.f45979c + C2794j.f5764b + str;
            }
            this.f45979c = str;
        }

        public void setErrorCode(int i) {
            if (!(i == 100 || i == 110 || i == 120 || i == 111 || i >= 400)) {
                TbsLog.m26594i(TbsDownloader.LOGTAG, "error occured, errorCode:" + i, true);
            }
            if (i == 111) {
                TbsLog.m26594i(TbsDownloader.LOGTAG, "you are not in wifi, downloading stoped", true);
            }
            this.f45977a = i;
        }

        public void setEventTime(long j) {
            this.f45978b = j;
        }

        public void setFailDetail(String str) {
            if (str != null) {
                if (str.length() > 1024) {
                    str = str.substring(0, 1024);
                }
                this.f45992p = str;
            }
        }

        public void setFailDetail(Throwable th) {
            if (th == null) {
                this.f45992p = "";
                return;
            }
            String stackTraceString = Log.getStackTraceString(th);
            if (stackTraceString.length() > 1024) {
                stackTraceString = stackTraceString.substring(0, 1024);
            }
            this.f45992p = stackTraceString;
        }

        public void setHttpCode(int i) {
            this.f45981e = i;
        }

        public void setNetworkChange(int i) {
            this.f45990n = i;
        }

        public void setNetworkType(int i) {
            this.f45986j = i;
        }

        public void setPatchUpdateFlag(int i) {
            this.f45982f = i;
        }

        public void setPkgSize(long j) {
            this.f45988l = j;
        }

        public void setResolveIp(String str) {
            this.f45980d = str;
        }

        public void setUnpkgFlag(int i) {
            this.f45984h = i;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.tencent.smtt.sdk.TbsLogReport$a */
    /* loaded from: classes3.dex */
    public static class C13163a {

        /* renamed from: a */
        private final String f45994a;

        /* renamed from: b */
        private final String f45995b;

        public C13163a(String str, String str2) {
            this.f45994a = str;
            this.f45995b = str2;
        }

        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x003e -> B:29:0x0041). Please submit an issue!!! */
        /* renamed from: a */
        private static void m27158a(File file) throws IOException {
            Exception e;
            RandomAccessFile randomAccessFile;
            RandomAccessFile randomAccessFile2 = null;
            RandomAccessFile randomAccessFile3 = null;
            randomAccessFile2 = null;
            try {
                try {
                    try {
                        randomAccessFile = new RandomAccessFile(file, "rw");
                    } catch (Throwable th) {
                        th = th;
                        randomAccessFile = randomAccessFile2;
                    }
                } catch (Exception e2) {
                    e = e2;
                }
            } catch (IOException e3) {
                e3.printStackTrace();
                randomAccessFile2 = randomAccessFile2;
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
                randomAccessFile2 = read;
            } catch (Exception e4) {
                e = e4;
                randomAccessFile3 = randomAccessFile;
                e.printStackTrace();
                if (randomAccessFile3 != null) {
                    randomAccessFile3.close();
                    randomAccessFile2 = randomAccessFile3;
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
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void m27159a() {
            /*
                Method dump skipped, instructions count: 240
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.TbsLogReport.C13163a.m27159a():void");
        }
    }

    private TbsLogReport(Context context) {
        this.f45969b = null;
        this.f45970c = context.getApplicationContext();
        HandlerThread handlerThread = new HandlerThread("TbsLogReportThread");
        handlerThread.start();
        this.f45969b = new Handler(handlerThread.getLooper()) { // from class: com.tencent.smtt.sdk.TbsLogReport.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                if (message.what == 600) {
                    if (message.obj instanceof TbsLogInfo) {
                        try {
                            int i = message.arg1;
                            TbsLogReport.this.m27186a(i, (TbsLogInfo) message.obj);
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                } else if (message.what == 601) {
                    TbsLogReport.this.m27180b();
                }
            }
        };
    }

    /* renamed from: a */
    private String m27187a(int i) {
        return i + "|";
    }

    /* renamed from: a */
    private String m27184a(long j) {
        try {
            return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(new Date(j));
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: a */
    private String m27181a(String str) {
        StringBuilder sb = new StringBuilder();
        if (str == null) {
            str = "";
        }
        sb.append(str);
        sb.append("|");
        return sb.toString();
    }

    /* renamed from: a */
    private JSONArray m27188a() {
        String string = m27176d().getString("tbs_download_upload", null);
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
    public void m27186a(int i, TbsLogInfo tbsLogInfo) {
        StringBuilder sb = new StringBuilder();
        sb.append(m27187a(i));
        sb.append(m27181a(C13265b.m26558f(this.f45970c)));
        sb.append(m27181a(C13292j.m26495a(this.f45970c)));
        sb.append(m27187a(C13217o.m26933a().m26879i(this.f45970c)));
        String str = Build.MODEL;
        try {
            str = new String(str.getBytes("UTF-8"), "ISO8859-1");
        } catch (Exception unused) {
        }
        sb.append(m27181a(str));
        String packageName = this.f45970c.getPackageName();
        sb.append(m27181a(packageName));
        sb.append("com.tencent.mm".equals(packageName) ? m27181a(C13265b.m26572a(this.f45970c, TbsDownloader.TBS_METADATA)) : m27187a(C13265b.m26560d(this.f45970c)));
        sb.append(m27181a(m27184a(tbsLogInfo.f45978b)));
        sb.append(m27181a(tbsLogInfo.f45979c));
        sb.append(m27181a(tbsLogInfo.f45980d));
        sb.append(m27187a(tbsLogInfo.f45981e));
        sb.append(m27187a(tbsLogInfo.f45982f));
        sb.append(m27187a(tbsLogInfo.f45983g));
        sb.append(m27187a(tbsLogInfo.f45984h));
        sb.append(m27181a(tbsLogInfo.f45985i));
        sb.append(m27187a(tbsLogInfo.f45986j));
        sb.append(m27187a(tbsLogInfo.f45987k));
        sb.append(m27179b(tbsLogInfo.f45993q));
        sb.append(m27179b(tbsLogInfo.f45988l));
        sb.append(m27179b(tbsLogInfo.f45989m));
        sb.append(m27187a(tbsLogInfo.f45990n));
        sb.append(m27187a(tbsLogInfo.f45977a));
        sb.append(m27181a(tbsLogInfo.f45991o));
        sb.append(m27181a(tbsLogInfo.f45992p));
        sb.append(m27187a(TbsDownloadConfig.getInstance(this.f45970c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0)));
        sb.append(m27181a(C13265b.m26555i(this.f45970c)));
        sb.append(m27181a("4.3.0.67_43967"));
        sb.append(false);
        SharedPreferences d = m27176d();
        JSONArray a = m27188a();
        JSONArray jSONArray = new JSONArray();
        if (jSONArray.length() >= 5) {
            for (int i2 = 4; i2 >= 1; i2--) {
                try {
                    jSONArray.put(a.get(jSONArray.length() - i2));
                } catch (Exception unused2) {
                    TbsLog.m26597e("upload", "JSONArray transform error!");
                }
            }
            a = jSONArray;
        }
        a.put(sb.toString());
        SharedPreferences.Editor edit = d.edit();
        edit.putString("tbs_download_upload", a.toString());
        edit.commit();
        if (this.f45971d || i != EventType.TYPE_LOAD.f45976a) {
            m27180b();
        }
    }

    /* renamed from: a */
    private void m27185a(int i, TbsLogInfo tbsLogInfo, EventType eventType) {
        tbsLogInfo.setErrorCode(i);
        tbsLogInfo.setEventTime(System.currentTimeMillis());
        QbSdk.f45843m.onInstallFinish(i);
        eventReport(eventType, tbsLogInfo);
    }

    /* renamed from: b */
    private String m27179b(long j) {
        return j + "|";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m27180b() {
        String str;
        String str2;
        if (QbSdk.f45844n == null || !QbSdk.f45844n.containsKey(QbSdk.KEY_SET_SENDREQUEST_AND_UPLOAD) || !QbSdk.f45844n.get(QbSdk.KEY_SET_SENDREQUEST_AND_UPLOAD).equals(Bugly.SDK_IS_DEV)) {
            str = TbsDownloader.LOGTAG;
            TbsLog.m26595i(str, "[TbsApkDownloadStat.reportDownloadStat]");
            JSONArray a = m27188a();
            if (a == null || a.length() == 0) {
                str2 = "[TbsApkDownloadStat.reportDownloadStat] no data";
            } else {
                TbsLog.m26595i(str, "[TbsApkDownloadStat.reportDownloadStat] jsonArray:" + a);
                try {
                    String a2 = C13287f.m26521a(C13296m.m26476a(this.f45970c).m26474c(), a.toString().getBytes("utf-8"), new C13287f.AbstractC13288a() { // from class: com.tencent.smtt.sdk.TbsLogReport.3
                        @Override // com.tencent.smtt.utils.C13287f.AbstractC13288a
                        /* renamed from: a */
                        public void mo26517a(int i) {
                            TbsLog.m26595i(TbsDownloader.LOGTAG, "[TbsApkDownloadStat.reportDownloadStat] onHttpResponseCode:" + i);
                            if (i < 300) {
                                TbsLogReport.this.m27177c();
                            }
                        }
                    }, true);
                    TbsLog.m26595i(str, "[TbsApkDownloadStat.reportDownloadStat] response:" + a2 + " testcase: -1");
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
        TbsLog.m26595i(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m27177c() {
        SharedPreferences.Editor edit = m27176d().edit();
        edit.remove("tbs_download_upload");
        edit.commit();
    }

    /* renamed from: d */
    private SharedPreferences m27176d() {
        return this.f45970c.getSharedPreferences("tbs_download_stat", 4);
    }

    public static TbsLogReport getInstance(Context context) {
        if (f45968a == null) {
            synchronized (TbsLogReport.class) {
                if (f45968a == null) {
                    f45968a = new TbsLogReport(context);
                }
            }
        }
        return f45968a;
    }

    public void clear() {
        try {
            SharedPreferences.Editor edit = m27176d().edit();
            edit.clear();
            edit.commit();
        } catch (Exception unused) {
        }
    }

    public void dailyReport() {
        this.f45969b.sendEmptyMessage(601);
    }

    public void eventReport(EventType eventType, TbsLogInfo tbsLogInfo) {
        try {
            Message obtainMessage = this.f45969b.obtainMessage();
            obtainMessage.what = 600;
            obtainMessage.arg1 = eventType.f45976a;
            obtainMessage.obj = (TbsLogInfo) tbsLogInfo.clone();
            this.f45969b.sendMessage(obtainMessage);
        } catch (Throwable th) {
            TbsLog.m26590w("upload", "[TbsLogReport.eventReport] error, message=" + th.getMessage());
        }
    }

    public boolean getShouldUploadEventReport() {
        return this.f45971d;
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x012a, code lost:
        if (r0 != 0) goto L29;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0127 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0153 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x014e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0122 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v12, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r0v13, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r8v10, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void reportTbsLog() {
        /*
            Method dump skipped, instructions count: 350
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.TbsLogReport.reportTbsLog():void");
    }

    public void setInstallErrorCode(int i, String str) {
        setInstallErrorCode(i, str, EventType.TYPE_INSTALL);
    }

    public void setInstallErrorCode(int i, String str, EventType eventType) {
        if (!(i == 200 || i == 220 || i == 221)) {
            TbsLog.m26594i(TbsDownloader.LOGTAG, "error occured in installation, errorCode:" + i, true);
        }
        TbsLogInfo tbsLogInfo = tbsLogInfo();
        tbsLogInfo.setFailDetail(str);
        m27185a(i, tbsLogInfo, eventType);
    }

    public void setInstallErrorCode(int i, Throwable th) {
        TbsLogInfo tbsLogInfo = tbsLogInfo();
        tbsLogInfo.setFailDetail(th);
        m27185a(i, tbsLogInfo, EventType.TYPE_INSTALL);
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
        this.f45971d = z;
    }

    public TbsLogInfo tbsLogInfo() {
        return new TbsLogInfo();
    }
}

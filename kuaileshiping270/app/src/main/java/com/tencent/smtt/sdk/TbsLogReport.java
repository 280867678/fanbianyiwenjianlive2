package com.tencent.smtt.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.util.Log;
import com.tencent.smtt.sdk.TbsDownloadConfig;
import com.tencent.smtt.utils.Base64;
import com.tencent.smtt.utils.C2674b;
import com.tencent.smtt.utils.C2701f;
import com.tencent.smtt.utils.C2708k;
import com.tencent.smtt.utils.C2712n;
import com.tencent.smtt.utils.C2717q;
import com.tencent.smtt.utils.TbsLog;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;

/* loaded from: classes4.dex */
public class TbsLogReport {

    /* renamed from: a */
    public static TbsLogReport f1480a;

    /* renamed from: b */
    public Handler f1481b;

    /* renamed from: c */
    public Context f1482c;

    /* renamed from: d */
    public boolean f1483d = false;

    /* loaded from: classes4.dex */
    public enum EventType {
        TYPE_DOWNLOAD(0),
        TYPE_INSTALL(1),
        TYPE_LOAD(2),
        TYPE_DOWNLOAD_DECOUPLE(3),
        TYPE_INSTALL_DECOUPLE(4),
        TYPE_COOKIE_DB_SWITCH(5),
        TYPE_SDK_REPORT_INFO(6);
        

        /* renamed from: a */
        public int f1488a;

        EventType(int i) {
            this.f1488a = i;
        }
    }

    /* loaded from: classes4.dex */
    public static class TbsLogInfo implements Cloneable {

        /* renamed from: a */
        public int f1489a;

        /* renamed from: b */
        public long f1490b;

        /* renamed from: c */
        public String f1491c;

        /* renamed from: d */
        public String f1492d;

        /* renamed from: e */
        public int f1493e;

        /* renamed from: f */
        public int f1494f;

        /* renamed from: g */
        public int f1495g;

        /* renamed from: h */
        public int f1496h;

        /* renamed from: i */
        public String f1497i;

        /* renamed from: j */
        public int f1498j;

        /* renamed from: k */
        public int f1499k;

        /* renamed from: l */
        public long f1500l;

        /* renamed from: m */
        public long f1501m;

        /* renamed from: n */
        public int f1502n;

        /* renamed from: o */
        public String f1503o;

        /* renamed from: p */
        public String f1504p;

        /* renamed from: q */
        public long f1505q;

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
            return this.f1499k;
        }

        public void resetArgs() {
            this.f1490b = 0L;
            this.f1491c = null;
            this.f1492d = null;
            this.f1493e = 0;
            this.f1494f = 0;
            this.f1495g = 0;
            this.f1496h = 2;
            this.f1497i = "unknown";
            this.f1498j = 0;
            this.f1499k = 2;
            this.f1500l = 0L;
            this.f1501m = 0L;
            this.f1502n = 1;
            this.f1489a = 0;
            this.f1503o = null;
            this.f1504p = null;
            this.f1505q = 0L;
        }

        public void setApn(String str) {
            this.f1497i = str;
        }

        public void setCheckErrorDetail(String str) {
            setErrorCode(108);
            this.f1503o = str;
        }

        public void setDownConsumeTime(long j) {
            this.f1501m += j;
        }

        public void setDownFinalFlag(int i) {
            this.f1499k = i;
        }

        public void setDownloadCancel(int i) {
            this.f1495g = i;
        }

        public void setDownloadSize(long j) {
            this.f1505q += j;
        }

        public void setDownloadUrl(String str) {
            if (this.f1491c != null) {
                str = this.f1491c + ";" + str;
            }
            this.f1491c = str;
        }

        public void setErrorCode(int i) {
            if (!(i == 100 || i == 110 || i == 120 || i == 111 || i >= 400)) {
                TbsLog.m213i(TbsDownloader.LOGTAG, "error occured, errorCode:" + i, true);
            }
            if (i == 111) {
                TbsLog.m213i(TbsDownloader.LOGTAG, "you are not in wifi, downloading stoped", true);
            }
            this.f1489a = i;
        }

        public void setEventTime(long j) {
            this.f1490b = j;
        }

        public void setFailDetail(String str) {
            if (str != null) {
                if (str.length() > 1024) {
                    str = str.substring(0, 1024);
                }
                this.f1504p = str;
            }
        }

        public void setFailDetail(Throwable th) {
            if (th == null) {
                this.f1504p = "";
                return;
            }
            String stackTraceString = Log.getStackTraceString(th);
            if (stackTraceString.length() > 1024) {
                stackTraceString = stackTraceString.substring(0, 1024);
            }
            this.f1504p = stackTraceString;
        }

        public void setHttpCode(int i) {
            this.f1493e = i;
        }

        public void setNetworkChange(int i) {
            this.f1502n = i;
        }

        public void setNetworkType(int i) {
            this.f1498j = i;
        }

        public void setPatchUpdateFlag(int i) {
            this.f1494f = i;
        }

        public void setPkgSize(long j) {
            this.f1500l = j;
        }

        public void setResolveIp(String str) {
            this.f1492d = str;
        }

        public void setUnpkgFlag(int i) {
            this.f1496h = i;
        }
    }

    /* renamed from: com.tencent.smtt.sdk.TbsLogReport$a */
    /* loaded from: classes4.dex */
    public static class C2571a {

        /* renamed from: a */
        public final String f1506a;

        /* renamed from: b */
        public final String f1507b;

        public C2571a(String str, String str2) {
            this.f1506a = str;
            this.f1507b = str2;
        }

        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x003d -> B:30:0x0040). Please submit an issue!!! */
        /* renamed from: a */
        public static void m809a(File file) throws IOException {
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
                    randomAccessFile.write((~parseInt) & 255 & read);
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
                randomAccessFile2 = randomAccessFile;
                if (randomAccessFile2 != null) {
                    try {
                        randomAccessFile2.close();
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
        public void m810a() {
            /*
                Method dump skipped, instructions count: 238
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.TbsLogReport.C2571a.m810a():void");
        }
    }

    public TbsLogReport(Context context) {
        this.f1481b = null;
        this.f1482c = context.getApplicationContext();
        HandlerThread handlerThread = new HandlerThread("TbsLogReportThread");
        handlerThread.start();
        this.f1481b = new Handler(handlerThread.getLooper()) { // from class: com.tencent.smtt.sdk.TbsLogReport.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                int i = message.what;
                if (i == 600) {
                    Object obj = message.obj;
                    if (obj instanceof TbsLogInfo) {
                        try {
                            int i2 = message.arg1;
                            TbsLogReport.this.m837a(i2, (TbsLogInfo) obj);
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                } else if (i == 601) {
                    TbsLogReport.this.m831b();
                }
            }
        };
    }

    /* renamed from: a */
    private String m838a(int i) {
        return i + "|";
    }

    /* renamed from: a */
    private String m835a(long j) {
        try {
            return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(new Date(j));
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: a */
    private String m832a(String str) {
        StringBuilder sb = new StringBuilder();
        if (str == null) {
            str = "";
        }
        sb.append(str);
        sb.append("|");
        return sb.toString();
    }

    /* renamed from: a */
    private JSONArray m839a() {
        String string = m827d().getString("tbs_download_upload", null);
        if (string != null) {
            try {
                string = new String(Base64.m279a(string, 2));
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        if (string == null) {
            return new JSONArray();
        }
        try {
            JSONArray jSONArray = new JSONArray(string);
            if (jSONArray.length() > 5) {
                JSONArray jSONArray2 = new JSONArray();
                int length = jSONArray.length() - 1;
                if (length >= jSONArray.length() - 5) {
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
    public void m837a(int i, TbsLogInfo tbsLogInfo) {
        Map<String, Object> map = QbSdk.f1348o;
        if (map == null || !map.containsKey(QbSdk.KEY_SET_SENDREQUEST_AND_UPLOAD) || !QbSdk.f1348o.get(QbSdk.KEY_SET_SENDREQUEST_AND_UPLOAD).equals("false")) {
            StringBuilder sb = new StringBuilder();
            sb.append(m838a(i));
            sb.append(m832a((String) null));
            sb.append(m832a(C2708k.m101a(this.f1482c)));
            sb.append(m838a(C2626p.m563a().m506j(this.f1482c)));
            String d = C2717q.m40d(this.f1482c);
            try {
                d = new String(d.getBytes("UTF-8"), "ISO8859-1");
            } catch (Exception unused) {
            }
            sb.append(m832a(d));
            String packageName = this.f1482c.getPackageName();
            sb.append(m832a(packageName));
            sb.append(TbsConfig.APP_WX.equals(packageName) ? m832a(C2674b.m188a(this.f1482c, TbsDownloader.TBS_METADATA)) : m838a(C2674b.m177e(this.f1482c)));
            sb.append(m832a(m835a(tbsLogInfo.f1490b)));
            sb.append(m832a(tbsLogInfo.f1491c));
            sb.append(m832a(tbsLogInfo.f1492d));
            sb.append(m838a(tbsLogInfo.f1493e));
            sb.append(m838a(tbsLogInfo.f1494f));
            sb.append(m838a(tbsLogInfo.f1495g));
            sb.append(m838a(tbsLogInfo.f1496h));
            sb.append(m832a(tbsLogInfo.f1497i));
            sb.append(m838a(tbsLogInfo.f1498j));
            sb.append(m838a(tbsLogInfo.f1499k));
            sb.append(m830b(tbsLogInfo.f1505q));
            sb.append(m830b(tbsLogInfo.f1500l));
            sb.append(m830b(tbsLogInfo.f1501m));
            sb.append(m838a(tbsLogInfo.f1502n));
            sb.append(m838a(tbsLogInfo.f1489a));
            sb.append(m832a(tbsLogInfo.f1503o));
            sb.append(m832a(tbsLogInfo.f1504p));
            sb.append(m838a(TbsDownloadConfig.getInstance(this.f1482c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0)));
            sb.append(m832a(C2674b.m171k(this.f1482c)));
            sb.append(m832a("4.3.0.185_44085"));
            sb.append(false);
            SharedPreferences d2 = m827d();
            JSONArray a = m839a();
            a.put(sb.toString());
            SharedPreferences.Editor edit = d2.edit();
            String jSONArray = a.toString();
            try {
                jSONArray = Base64.encodeToString(jSONArray.getBytes(), 2);
            } catch (Throwable th) {
                th.printStackTrace();
            }
            edit.putString("tbs_download_upload", jSONArray);
            edit.commit();
            if (this.f1483d || i != EventType.TYPE_LOAD.f1488a) {
                m831b();
                return;
            }
            return;
        }
        TbsLog.m215i("upload", "[TbsLogReport.sendLogReportRequest] -- SET_SENDREQUEST_AND_UPLOAD is false");
    }

    /* renamed from: a */
    private void m836a(int i, TbsLogInfo tbsLogInfo, EventType eventType) {
        tbsLogInfo.setErrorCode(i);
        tbsLogInfo.setEventTime(System.currentTimeMillis());
        QbSdk.f1347n.onInstallFinish(i);
        eventReport(eventType, tbsLogInfo);
    }

    /* renamed from: b */
    private String m830b(long j) {
        return j + "|";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m831b() {
        String str;
        String str2;
        Map<String, Object> map = QbSdk.f1348o;
        if (map == null || !map.containsKey(QbSdk.KEY_SET_SENDREQUEST_AND_UPLOAD) || !QbSdk.f1348o.get(QbSdk.KEY_SET_SENDREQUEST_AND_UPLOAD).equals("false")) {
            str = TbsDownloader.LOGTAG;
            TbsLog.m215i(str, "[TbsApkDownloadStat.reportDownloadStat]");
            JSONArray a = m839a();
            if (a == null || a.length() == 0) {
                str2 = "[TbsApkDownloadStat.reportDownloadStat] no data";
            } else {
                TbsLog.m215i(str, "[TbsApkDownloadStat.reportDownloadStat] jsonArray:" + a);
                try {
                    String a2 = C2701f.m134a(C2712n.m80a(this.f1482c).m78c(), a.toString().getBytes("utf-8"), new C2701f.AbstractC2702a() { // from class: com.tencent.smtt.sdk.TbsLogReport.3
                        @Override // com.tencent.smtt.utils.C2701f.AbstractC2702a
                        /* renamed from: a */
                        public void mo130a(int i) {
                            TbsLog.m215i(TbsDownloader.LOGTAG, "[TbsApkDownloadStat.reportDownloadStat] onHttpResponseCode:" + i);
                            if (i < 300) {
                                TbsLogReport.this.m828c();
                            }
                        }
                    }, true);
                    TbsLog.m215i(str, "[TbsApkDownloadStat.reportDownloadStat] response:" + a2 + " testcase: -1");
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
        TbsLog.m215i(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m828c() {
        SharedPreferences.Editor edit = m827d().edit();
        edit.remove("tbs_download_upload");
        edit.commit();
    }

    /* renamed from: d */
    private SharedPreferences m827d() {
        return this.f1482c.getSharedPreferences("tbs_download_stat", 4);
    }

    public static TbsLogReport getInstance(Context context) {
        if (f1480a == null) {
            synchronized (TbsLogReport.class) {
                if (f1480a == null) {
                    f1480a = new TbsLogReport(context);
                }
            }
        }
        return f1480a;
    }

    public void clear() {
        try {
            SharedPreferences.Editor edit = m827d().edit();
            edit.clear();
            edit.commit();
        } catch (Exception unused) {
        }
    }

    public void dailyReport() {
        this.f1481b.sendEmptyMessage(601);
    }

    public void eventReport(EventType eventType, TbsLogInfo tbsLogInfo) {
        try {
            Message obtainMessage = this.f1481b.obtainMessage();
            obtainMessage.what = 600;
            obtainMessage.arg1 = eventType.f1488a;
            obtainMessage.obj = (TbsLogInfo) tbsLogInfo.clone();
            this.f1481b.sendMessage(obtainMessage);
        } catch (Throwable th) {
            TbsLog.m208w("upload", "[TbsLogReport.eventReport] error, message=" + th.getMessage());
        }
    }

    public boolean getShouldUploadEventReport() {
        return this.f1483d;
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x0137, code lost:
        if (r0 != null) goto L33;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x012b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0132 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x015b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0162 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void reportTbsLog() {
        /*
            Method dump skipped, instructions count: 365
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.TbsLogReport.reportTbsLog():void");
    }

    public void setInstallErrorCode(int i, String str) {
        setInstallErrorCode(i, str, EventType.TYPE_INSTALL);
    }

    public void setInstallErrorCode(int i, String str, EventType eventType) {
        if (!(i == 200 || i == 220 || i == 221)) {
            TbsLog.m213i(TbsDownloader.LOGTAG, "error occured in installation, errorCode:" + i, true);
        }
        TbsLogInfo tbsLogInfo = tbsLogInfo();
        tbsLogInfo.setFailDetail(str);
        m836a(i, tbsLogInfo, eventType);
    }

    public void setInstallErrorCode(int i, Throwable th) {
        TbsLogInfo tbsLogInfo = tbsLogInfo();
        tbsLogInfo.setFailDetail(th);
        m836a(i, tbsLogInfo, EventType.TYPE_INSTALL);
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
        this.f1483d = z;
    }

    public TbsLogInfo tbsLogInfo() {
        return new TbsLogInfo();
    }
}

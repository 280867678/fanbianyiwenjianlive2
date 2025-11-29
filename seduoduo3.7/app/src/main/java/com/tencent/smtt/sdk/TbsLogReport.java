package com.tencent.smtt.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.util.Log;
import com.tencent.smtt.sdk.TbsDownloadConfig;
import com.tencent.smtt.utils.C4876b;
import com.tencent.smtt.utils.C4898f;
import com.tencent.smtt.utils.C4903j;
import com.tencent.smtt.utils.C4907m;
import com.tencent.smtt.utils.TbsLog;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* loaded from: classes2.dex */
public class TbsLogReport {

    /* renamed from: a */
    public static TbsLogReport f33331a;

    /* renamed from: b */
    public Handler f33332b;

    /* renamed from: c */
    public Context f33333c;

    /* renamed from: d */
    public boolean f33334d = false;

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
        public int f33339a;

        EventType(int i) {
            this.f33339a = i;
        }
    }

    /* loaded from: classes2.dex */
    public static class TbsLogInfo implements Cloneable {

        /* renamed from: a */
        public int f33340a;

        /* renamed from: b */
        public long f33341b;

        /* renamed from: c */
        public String f33342c;

        /* renamed from: d */
        public String f33343d;

        /* renamed from: e */
        public int f33344e;

        /* renamed from: f */
        public int f33345f;

        /* renamed from: g */
        public int f33346g;

        /* renamed from: h */
        public int f33347h;

        /* renamed from: i */
        public String f33348i;

        /* renamed from: j */
        public int f33349j;

        /* renamed from: k */
        public int f33350k;

        /* renamed from: l */
        public long f33351l;

        /* renamed from: m */
        public long f33352m;

        /* renamed from: n */
        public int f33353n;

        /* renamed from: o */
        public String f33354o;

        /* renamed from: p */
        public String f33355p;

        /* renamed from: q */
        public long f33356q;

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
            return this.f33350k;
        }

        public void resetArgs() {
            this.f33341b = 0L;
            this.f33342c = null;
            this.f33343d = null;
            this.f33344e = 0;
            this.f33345f = 0;
            this.f33346g = 0;
            this.f33347h = 2;
            this.f33348i = IjkMediaMeta.IJKM_VAL_TYPE__UNKNOWN;
            this.f33349j = 0;
            this.f33350k = 2;
            this.f33351l = 0L;
            this.f33352m = 0L;
            this.f33353n = 1;
            this.f33340a = 0;
            this.f33354o = null;
            this.f33355p = null;
            this.f33356q = 0L;
        }

        public void setApn(String str) {
            this.f33348i = str;
        }

        public void setCheckErrorDetail(String str) {
            setErrorCode(108);
            this.f33354o = str;
        }

        public void setDownConsumeTime(long j) {
            this.f33352m += j;
        }

        public void setDownFinalFlag(int i) {
            this.f33350k = i;
        }

        public void setDownloadCancel(int i) {
            this.f33346g = i;
        }

        public void setDownloadSize(long j) {
            this.f33356q += j;
        }

        public void setDownloadUrl(String str) {
            if (this.f33342c != null) {
                str = this.f33342c + ";" + str;
            }
            this.f33342c = str;
        }

        public void setErrorCode(int i) {
            if (!(i == 100 || i == 110 || i == 120 || i == 111 || i >= 400)) {
                TbsLog.m7611i(TbsDownloader.LOGTAG, "error occured, errorCode:" + i, true);
            }
            if (i == 111) {
                TbsLog.m7611i(TbsDownloader.LOGTAG, "you are not in wifi, downloading stoped", true);
            }
            this.f33340a = i;
        }

        public void setEventTime(long j) {
            this.f33341b = j;
        }

        public void setFailDetail(String str) {
            if (str != null) {
                if (str.length() > 1024) {
                    str = str.substring(0, 1024);
                }
                this.f33355p = str;
            }
        }

        public void setFailDetail(Throwable th) {
            if (th == null) {
                this.f33355p = "";
                return;
            }
            String stackTraceString = Log.getStackTraceString(th);
            if (stackTraceString.length() > 1024) {
                stackTraceString = stackTraceString.substring(0, 1024);
            }
            this.f33355p = stackTraceString;
        }

        public void setHttpCode(int i) {
            this.f33344e = i;
        }

        public void setNetworkChange(int i) {
            this.f33353n = i;
        }

        public void setNetworkType(int i) {
            this.f33349j = i;
        }

        public void setPatchUpdateFlag(int i) {
            this.f33345f = i;
        }

        public void setPkgSize(long j) {
            this.f33351l = j;
        }

        public void setResolveIp(String str) {
            this.f33343d = str;
        }

        public void setUnpkgFlag(int i) {
            this.f33347h = i;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.tencent.smtt.sdk.TbsLogReport$a */
    /* loaded from: classes2.dex */
    public static class C4788a {

        /* renamed from: a */
        public final String f33357a;

        /* renamed from: b */
        public final String f33358b;

        public C4788a(String str, String str2) {
            this.f33357a = str;
            this.f33358b = str2;
        }

        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x003d -> B:29:0x0040). Please submit an issue!!! */
        /* renamed from: a */
        public static void m8118a(File file) throws IOException {
            Throwable th;
            RandomAccessFile randomAccessFile;
            Exception e;
            RandomAccessFile randomAccessFile2 = null;
            try {
                try {
                    try {
                        randomAccessFile = new RandomAccessFile(file, "rw");
                    } catch (Exception e2) {
                        e = e2;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    randomAccessFile = randomAccessFile2;
                }
            } catch (IOException e3) {
                e3.printStackTrace();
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
            } catch (Exception e4) {
                e = e4;
                randomAccessFile2 = randomAccessFile;
                e.printStackTrace();
                if (randomAccessFile2 != null) {
                    randomAccessFile2.close();
                }
            } catch (Throwable th3) {
                th = th3;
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
        public void m8119a() {
            /*
                Method dump skipped, instructions count: 238
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.TbsLogReport.C4788a.m8119a():void");
        }
    }

    public TbsLogReport(Context context) {
        this.f33332b = null;
        this.f33333c = context.getApplicationContext();
        HandlerThread handlerThread = new HandlerThread("TbsLogReportThread");
        handlerThread.start();
        this.f33332b = new Handler(handlerThread.getLooper()) { // from class: com.tencent.smtt.sdk.TbsLogReport.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                int i = message.what;
                if (i == 600) {
                    Object obj = message.obj;
                    if (obj instanceof TbsLogInfo) {
                        try {
                            int i2 = message.arg1;
                            TbsLogReport.this.m8146a(i2, (TbsLogInfo) obj);
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                } else if (i == 601) {
                    TbsLogReport.this.m8140b();
                }
            }
        };
    }

    /* renamed from: a */
    private String m8147a(int i) {
        return i + "|";
    }

    /* renamed from: a */
    private String m8144a(long j) {
        try {
            return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(new Date(j));
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: a */
    private String m8141a(String str) {
        StringBuilder sb = new StringBuilder();
        if (str == null) {
            str = "";
        }
        sb.append(str);
        sb.append("|");
        return sb.toString();
    }

    /* renamed from: a */
    private JSONArray m8148a() {
        String string = m8136d().getString("tbs_download_upload", null);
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
    public void m8146a(int i, TbsLogInfo tbsLogInfo) {
        StringBuilder sb = new StringBuilder();
        sb.append(m8147a(i));
        sb.append(m8141a(C4876b.m7578d(this.f33333c)));
        sb.append(m8141a(C4903j.m7515a(this.f33333c)));
        sb.append(m8147a(C4828m.m7949a().m7895i(this.f33333c)));
        String str = Build.MODEL;
        try {
            str = new String(str.getBytes("UTF-8"), "ISO8859-1");
        } catch (Exception unused) {
        }
        sb.append(m8141a(str));
        String packageName = this.f33333c.getPackageName();
        sb.append(m8141a(packageName));
        sb.append(TbsConfig.APP_WX.equals(packageName) ? m8141a(C4876b.m7590a(this.f33333c, TbsDownloader.TBS_METADATA)) : m8147a(C4876b.m7582b(this.f33333c)));
        sb.append(m8141a(m8144a(tbsLogInfo.f33341b)));
        sb.append(m8141a(tbsLogInfo.f33342c));
        sb.append(m8141a(tbsLogInfo.f33343d));
        sb.append(m8147a(tbsLogInfo.f33344e));
        sb.append(m8147a(tbsLogInfo.f33345f));
        sb.append(m8147a(tbsLogInfo.f33346g));
        sb.append(m8147a(tbsLogInfo.f33347h));
        sb.append(m8141a(tbsLogInfo.f33348i));
        sb.append(m8147a(tbsLogInfo.f33349j));
        sb.append(m8147a(tbsLogInfo.f33350k));
        sb.append(m8139b(tbsLogInfo.f33356q));
        sb.append(m8139b(tbsLogInfo.f33351l));
        sb.append(m8139b(tbsLogInfo.f33352m));
        sb.append(m8147a(tbsLogInfo.f33353n));
        sb.append(m8147a(tbsLogInfo.f33340a));
        sb.append(m8141a(tbsLogInfo.f33354o));
        sb.append(m8141a(tbsLogInfo.f33355p));
        sb.append(m8147a(TbsDownloadConfig.getInstance(this.f33333c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0)));
        sb.append(m8141a(C4876b.m7575g(this.f33333c)));
        sb.append(m8141a("4.3.0.39_43939"));
        sb.append(false);
        SharedPreferences d = m8136d();
        JSONArray a = m8148a();
        JSONArray jSONArray = new JSONArray();
        if (jSONArray.length() >= 5) {
            for (int i2 = 4; i2 >= 1; i2--) {
                try {
                    jSONArray.put(a.get(jSONArray.length() - i2));
                } catch (Exception unused2) {
                    TbsLog.m7614e("upload", "JSONArray transform error!");
                }
            }
            a = jSONArray;
        }
        a.put(sb.toString());
        SharedPreferences.Editor edit = d.edit();
        edit.putString("tbs_download_upload", a.toString());
        edit.commit();
        if (this.f33334d || i != EventType.TYPE_LOAD.f33339a) {
            m8140b();
        }
    }

    /* renamed from: a */
    private void m8145a(int i, TbsLogInfo tbsLogInfo, EventType eventType) {
        tbsLogInfo.setErrorCode(i);
        tbsLogInfo.setEventTime(System.currentTimeMillis());
        QbSdk.f33206m.onInstallFinish(i);
        eventReport(eventType, tbsLogInfo);
    }

    /* renamed from: b */
    private String m8139b(long j) {
        return j + "|";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m8140b() {
        String str;
        String str2;
        Map<String, Object> map = QbSdk.f33207n;
        if (map == null || !map.containsKey(QbSdk.KEY_SET_SENDREQUEST_AND_UPLOAD) || !QbSdk.f33207n.get(QbSdk.KEY_SET_SENDREQUEST_AND_UPLOAD).equals("false")) {
            str = TbsDownloader.LOGTAG;
            TbsLog.m7612i(str, "[TbsApkDownloadStat.reportDownloadStat]");
            JSONArray a = m8148a();
            if (a == null || a.length() == 0) {
                str2 = "[TbsApkDownloadStat.reportDownloadStat] no data";
            } else {
                TbsLog.m7612i(str, "[TbsApkDownloadStat.reportDownloadStat] jsonArray:" + a);
                try {
                    String a2 = C4898f.m7541a(C4907m.m7496a(this.f33333c).m7494c(), a.toString().getBytes("utf-8"), new C4898f.AbstractC4899a() { // from class: com.tencent.smtt.sdk.TbsLogReport.3
                        @Override // com.tencent.smtt.utils.C4898f.AbstractC4899a
                        /* renamed from: a */
                        public void mo7537a(int i) {
                            TbsLog.m7612i(TbsDownloader.LOGTAG, "[TbsApkDownloadStat.reportDownloadStat] onHttpResponseCode:" + i);
                            if (i < 300) {
                                TbsLogReport.this.m8137c();
                            }
                        }
                    }, true);
                    TbsLog.m7612i(str, "[TbsApkDownloadStat.reportDownloadStat] response:" + a2 + " testcase: -1");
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
        TbsLog.m7612i(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m8137c() {
        SharedPreferences.Editor edit = m8136d().edit();
        edit.remove("tbs_download_upload");
        edit.commit();
    }

    /* renamed from: d */
    private SharedPreferences m8136d() {
        return this.f33333c.getSharedPreferences("tbs_download_stat", 4);
    }

    public static TbsLogReport getInstance(Context context) {
        if (f33331a == null) {
            synchronized (TbsLogReport.class) {
                if (f33331a == null) {
                    f33331a = new TbsLogReport(context);
                }
            }
        }
        return f33331a;
    }

    public void clear() {
        try {
            SharedPreferences.Editor edit = m8136d().edit();
            edit.clear();
            edit.commit();
        } catch (Exception unused) {
        }
    }

    public void dailyReport() {
        this.f33332b.sendEmptyMessage(601);
    }

    public void eventReport(EventType eventType, TbsLogInfo tbsLogInfo) {
        try {
            Message obtainMessage = this.f33332b.obtainMessage();
            obtainMessage.what = IjkMediaCodecInfo.RANK_LAST_CHANCE;
            obtainMessage.arg1 = eventType.f33339a;
            obtainMessage.obj = (TbsLogInfo) tbsLogInfo.clone();
            this.f33332b.sendMessage(obtainMessage);
        } catch (Throwable th) {
            TbsLog.m7608w("upload", "[TbsLogReport.eventReport] error, message=" + th.getMessage());
        }
    }

    public boolean getShouldUploadEventReport() {
        return this.f33334d;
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
    /* JADX WARN: Type inference failed for: r0v18 */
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
            Method dump skipped, instructions count: 348
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.TbsLogReport.reportTbsLog():void");
    }

    public void setInstallErrorCode(int i, String str) {
        setInstallErrorCode(i, str, EventType.TYPE_INSTALL);
    }

    public void setInstallErrorCode(int i, String str, EventType eventType) {
        if (!(i == 200 || i == 220 || i == 221)) {
            TbsLog.m7611i(TbsDownloader.LOGTAG, "error occured in installation, errorCode:" + i, true);
        }
        TbsLogInfo tbsLogInfo = tbsLogInfo();
        tbsLogInfo.setFailDetail(str);
        m8145a(i, tbsLogInfo, eventType);
    }

    public void setInstallErrorCode(int i, Throwable th) {
        TbsLogInfo tbsLogInfo = tbsLogInfo();
        tbsLogInfo.setFailDetail(th);
        m8145a(i, tbsLogInfo, EventType.TYPE_INSTALL);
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
        this.f33334d = z;
    }

    public TbsLogInfo tbsLogInfo() {
        return new TbsLogInfo();
    }
}

package com.tencent.smtt.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.util.Log;
import com.bumptech.glide.load.Key;
import com.slzhibo.library.http.utils.EncryptUtil;
import com.tencent.smtt.sdk.TbsDownloadConfig;
import com.tencent.smtt.utils.Apn;
import com.tencent.smtt.utils.C4726b;
import com.tencent.smtt.utils.C4748f;
import com.tencent.smtt.utils.C4750g;
import com.tencent.smtt.utils.C4753j;
import com.tencent.smtt.utils.C4757m;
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

public class TbsLogReport {

    /* renamed from: a */
    private static TbsLogReport f2261a;

    /* renamed from: b */
    private Handler f2262b = null;

    /* renamed from: c */
    private Context f2263c;

    /* renamed from: d */
    private boolean f2264d = false;

    public enum EventType {
        TYPE_DOWNLOAD(0),
        TYPE_INSTALL(1),
        TYPE_LOAD(2),
        TYPE_DOWNLOAD_DECOUPLE(3),
        TYPE_INSTALL_DECOUPLE(4),
        TYPE_COOKIE_DB_SWITCH(5),
        TYPE_SDK_REPORT_INFO(6);
        

        /* renamed from: a */
        int f2269a;

        private EventType(int i) {
            this.f2269a = i;
        }
    }

    public static class TbsLogInfo implements Cloneable {

        /* renamed from: a */
        int f2270a;

        /* renamed from: b */
        private long f2271b;

        /* renamed from: c */
        private String f2272c;

        /* renamed from: d */
        private String f2273d;

        /* renamed from: e */
        private int f2274e;

        /* renamed from: f */
        private int f2275f;

        /* renamed from: g */
        private int f2276g;

        /* renamed from: h */
        private int f2277h;

        /* renamed from: i */
        private String f2278i;

        /* renamed from: j */
        private int f2279j;

        /* renamed from: k */
        private int f2280k;

        /* renamed from: l */
        private long f2281l;

        /* renamed from: m */
        private long f2282m;

        /* renamed from: n */
        private int f2283n;

        /* renamed from: o */
        private String f2284o;

        /* renamed from: p */
        private String f2285p;

        /* renamed from: q */
        private long f2286q;

        private TbsLogInfo() {
            resetArgs();
        }

        /* access modifiers changed from: protected */
        @Override // java.lang.Object
        public Object clone() {
            try {
                return super.clone();
            } catch (CloneNotSupportedException unused) {
                return this;
            }
        }

        public int getDownFinalFlag() {
            return this.f2280k;
        }

        public void resetArgs() {
            this.f2271b = 0;
            this.f2272c = null;
            this.f2273d = null;
            this.f2274e = 0;
            this.f2275f = 0;
            this.f2276g = 0;
            this.f2277h = 2;
            this.f2278i = "unknown";
            this.f2279j = 0;
            this.f2280k = 2;
            this.f2281l = 0;
            this.f2282m = 0;
            this.f2283n = 1;
            this.f2270a = 0;
            this.f2284o = null;
            this.f2285p = null;
            this.f2286q = 0;
        }

        public void setApn(String str) {
            this.f2278i = str;
        }

        public void setCheckErrorDetail(String str) {
            setErrorCode(108);
            this.f2284o = str;
        }

        public void setDownConsumeTime(long j) {
            this.f2282m += j;
        }

        public void setDownFinalFlag(int i) {
            this.f2280k = i;
        }

        public void setDownloadCancel(int i) {
            this.f2276g = i;
        }

        public void setDownloadSize(long j) {
            this.f2286q += j;
        }

        public void setDownloadUrl(String str) {
            if (this.f2272c != null) {
                str = this.f2272c + ";" + str;
            }
            this.f2272c = str;
        }

        public void setErrorCode(int i) {
            if (!(i == 100 || i == 110 || i == 120 || i == 111 || i >= 400)) {
                TbsLog.m2976i(TbsDownloader.LOGTAG, "error occured, errorCode:" + i, true);
            }
            if (i == 111) {
                TbsLog.m2976i(TbsDownloader.LOGTAG, "you are not in wifi, downloading stoped", true);
            }
            this.f2270a = i;
        }

        public void setEventTime(long j) {
            this.f2271b = j;
        }

        public void setFailDetail(String str) {
            if (str != null) {
                if (str.length() > 1024) {
                    str = str.substring(0, 1024);
                }
                this.f2285p = str;
            }
        }

        public void setFailDetail(Throwable th) {
            if (th == null) {
                this.f2285p = "";
                return;
            }
            String stackTraceString = Log.getStackTraceString(th);
            if (stackTraceString.length() > 1024) {
                stackTraceString = stackTraceString.substring(0, 1024);
            }
            this.f2285p = stackTraceString;
        }

        public void setHttpCode(int i) {
            this.f2274e = i;
        }

        public void setNetworkChange(int i) {
            this.f2283n = i;
        }

        public void setNetworkType(int i) {
            this.f2279j = i;
        }

        public void setPatchUpdateFlag(int i) {
            this.f2275f = i;
        }

        public void setPkgSize(long j) {
            this.f2281l = j;
        }

        public void setResolveIp(String str) {
            this.f2273d = str;
        }

        public void setUnpkgFlag(int i) {
            this.f2277h = i;
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: com.tencent.smtt.sdk.TbsLogReport$a */
    public static class C4624a {

        /* renamed from: a */
        private final String f2287a;

        /* renamed from: b */
        private final String f2288b;

        public C4624a(String str, String str2) {
            this.f2287a = str;
            this.f2288b = str2;
        }

        /* JADX WARNING: Removed duplicated region for block: B:19:0x003a  */
        /* JADX WARNING: Removed duplicated region for block: B:23:0x0045 A[SYNTHETIC, Splitter:B:23:0x0045] */
        /* JADX WARNING: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
        /* renamed from: a */
        private static void m2406a(File file) throws IOException {
            Throwable th;
            Exception e;
            RandomAccessFile randomAccessFile = null;
            try {
                RandomAccessFile randomAccessFile2 = new RandomAccessFile(file, "rw");
                try {
                    int parseInt = Integer.parseInt("00001000", 2);
                    randomAccessFile2.seek(7);
                    int read = randomAccessFile2.read();
                    if ((read & parseInt) > 0) {
                        randomAccessFile2.seek(7);
                        randomAccessFile2.write((~parseInt) & 255 & read);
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
                        if (randomAccessFile == null) {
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
                    }
                    throw th;
                }
            } catch (Exception e5) {
                e = e5;
                e.printStackTrace();
                if (randomAccessFile == null) {
                }
            }
        }

        /* JADX WARNING: Removed duplicated region for block: B:101:? A[RETURN, SYNTHETIC] */
        /* JADX WARNING: Removed duplicated region for block: B:40:0x0070 A[SYNTHETIC, Splitter:B:40:0x0070] */
        /* JADX WARNING: Removed duplicated region for block: B:45:0x007a A[SYNTHETIC, Splitter:B:45:0x007a] */
        /* JADX WARNING: Removed duplicated region for block: B:57:0x0099 A[SYNTHETIC, Splitter:B:57:0x0099] */
        /* JADX WARNING: Removed duplicated region for block: B:62:0x00a3 A[SYNTHETIC, Splitter:B:62:0x00a3] */
        /* JADX WARNING: Removed duplicated region for block: B:79:0x00c6 A[SYNTHETIC, Splitter:B:79:0x00c6] */
        /* JADX WARNING: Removed duplicated region for block: B:84:0x00d0  */
        /* JADX WARNING: Removed duplicated region for block: B:89:0x00dc A[SYNTHETIC, Splitter:B:89:0x00dc] */
        /* JADX WARNING: Removed duplicated region for block: B:94:0x00e6 A[SYNTHETIC, Splitter:B:94:0x00e6] */
        /* renamed from: a */
        public void mo51826a() {
            ZipOutputStream zipOutputStream;
            FileOutputStream fileOutputStream;
            Throwable th;
            Exception e;
            BufferedInputStream bufferedInputStream;
            FileInputStream fileInputStream;
            Throwable th2;
            Exception e2;
            Exception e3;
            Throwable th3;
            try {
                fileOutputStream = new FileOutputStream(this.f2288b);
                try {
                    zipOutputStream = new ZipOutputStream(new BufferedOutputStream(fileOutputStream));
                    try {
                        byte[] bArr = new byte[2048];
                        String str = this.f2287a;
                        try {
                            fileInputStream = new FileInputStream(str);
                            try {
                                bufferedInputStream = new BufferedInputStream(fileInputStream, 2048);
                            } catch (Exception e4) {
                                e3 = e4;
                                bufferedInputStream = null;
                                e2 = e3;
                                try {
                                    e2.printStackTrace();
                                    if (bufferedInputStream != null) {
                                    }
                                    if (fileInputStream != null) {
                                    }
                                    m2406a(new File(this.f2288b));
                                    zipOutputStream.close();
                                    fileOutputStream.close();
                                } catch (Throwable th4) {
                                    th2 = th4;
                                    if (bufferedInputStream != null) {
                                    }
                                    if (fileInputStream != null) {
                                    }
                                    throw th2;
                                }
                            } catch (Throwable th5) {
                                th3 = th5;
                                bufferedInputStream = null;
                                th2 = th3;
                                if (bufferedInputStream != null) {
                                }
                                if (fileInputStream != null) {
                                }
                                throw th2;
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
                                } catch (IOException e5) {
                                    e5.printStackTrace();
                                }
                                try {
                                    fileInputStream.close();
                                } catch (IOException e6) {
                                    e = e6;
                                }
                            } catch (Exception e7) {
                                e2 = e7;
                                e2.printStackTrace();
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
                                    } catch (IOException e9) {
                                        e = e9;
                                    }
                                }
                                m2406a(new File(this.f2288b));
                                zipOutputStream.close();
                                fileOutputStream.close();
                            }
                        } catch (Exception e10) {
                            e3 = e10;
                            fileInputStream = null;
                            bufferedInputStream = null;
                            e2 = e3;
                            e2.printStackTrace();
                            if (bufferedInputStream != null) {
                            }
                            if (fileInputStream != null) {
                            }
                            m2406a(new File(this.f2288b));
                            zipOutputStream.close();
                            fileOutputStream.close();
                        } catch (Throwable th6) {
                            th3 = th6;
                            fileInputStream = null;
                            bufferedInputStream = null;
                            th2 = th3;
                            if (bufferedInputStream != null) {
                                try {
                                    bufferedInputStream.close();
                                } catch (IOException e11) {
                                    e11.printStackTrace();
                                }
                            }
                            if (fileInputStream != null) {
                                try {
                                    fileInputStream.close();
                                } catch (IOException e12) {
                                    e12.printStackTrace();
                                }
                            }
                            throw th2;
                        }
                        m2406a(new File(this.f2288b));
                        try {
                            zipOutputStream.close();
                        } catch (IOException e13) {
                            e13.printStackTrace();
                        }
                        try {
                            fileOutputStream.close();
                        } catch (IOException e14) {
                            e14.printStackTrace();
                            return;
                        }
                        e.printStackTrace();
                        m2406a(new File(this.f2288b));
                        zipOutputStream.close();
                        fileOutputStream.close();
                    } catch (Exception e15) {
                        e = e15;
                        try {
                            e.printStackTrace();
                            if (zipOutputStream != null) {
                                try {
                                    zipOutputStream.close();
                                } catch (IOException e16) {
                                    e16.printStackTrace();
                                }
                            }
                            if (fileOutputStream != null) {
                                fileOutputStream.close();
                            }
                        } catch (Throwable th7) {
                            th = th7;
                            if (zipOutputStream != null) {
                            }
                            if (fileOutputStream != null) {
                            }
                            throw th;
                        }
                    }
                } catch (Exception e17) {
                    zipOutputStream = null;
                    e = e17;
                    e.printStackTrace();
                    if (zipOutputStream != null) {
                    }
                    if (fileOutputStream != null) {
                    }
                } catch (Throwable th8) {
                    zipOutputStream = null;
                    th = th8;
                    if (zipOutputStream != null) {
                    }
                    if (fileOutputStream != null) {
                    }
                    throw th;
                }
            } catch (Exception e18) {
                zipOutputStream = null;
                e = e18;
                fileOutputStream = null;
                e.printStackTrace();
                if (zipOutputStream != null) {
                }
                if (fileOutputStream != null) {
                }
            } catch (Throwable th9) {
                zipOutputStream = null;
                th = th9;
                fileOutputStream = null;
                if (zipOutputStream != null) {
                    try {
                        zipOutputStream.close();
                    } catch (IOException e19) {
                        e19.printStackTrace();
                    }
                }
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                    } catch (IOException e20) {
                        e20.printStackTrace();
                    }
                }
                throw th;
            }
        }
    }

    private TbsLogReport(Context context) {
        this.f2263c = context.getApplicationContext();
        HandlerThread handlerThread = new HandlerThread("TbsLogReportThread");
        handlerThread.start();
        this.f2262b = new Handler(handlerThread.getLooper()) {
            /* class com.tencent.smtt.sdk.TbsLogReport.HandlerC46211 */

            public void handleMessage(Message message) {
                int i = message.what;
                if (i == 600) {
                    Object obj = message.obj;
                    if (obj instanceof TbsLogInfo) {
                        try {
                            int i2 = message.arg1;
                            TbsLogReport.this.m2379a(i2, (TbsLogInfo) obj);
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                } else if (i == 601) {
                    TbsLogReport.this.m2384b();
                }
            }
        };
    }

    /* renamed from: a */
    private String m2375a(int i) {
        return i + "|";
    }

    /* renamed from: a */
    private String m2376a(long j) {
        try {
            return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(new Date(j));
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: a */
    private String m2377a(String str) {
        StringBuilder sb = new StringBuilder();
        if (str == null) {
            str = "";
        }
        sb.append(str);
        sb.append("|");
        return sb.toString();
    }

    /* renamed from: a */
    private JSONArray m2378a() {
        String string = m2387d().getString("tbs_download_upload", null);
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

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    /* renamed from: a */
    private void m2379a(int i, TbsLogInfo tbsLogInfo) {
        StringBuilder sb = new StringBuilder();
        sb.append(m2375a(i));
        sb.append(m2377a(C4726b.m3012f(this.f2263c)));
        sb.append(m2377a(C4753j.m3086a(this.f2263c)));
        sb.append(m2375a(C4678o.m2633a().mo52385i(this.f2263c)));
        String str = Build.MODEL;
        try {
            str = new String(str.getBytes(Key.STRING_CHARSET_NAME), "ISO8859-1");
        } catch (Exception unused) {
        }
        sb.append(m2377a(str));
        String packageName = this.f2263c.getPackageName();
        sb.append(m2377a(packageName));
        sb.append(TbsConfig.APP_WX.equals(packageName) ? m2377a(C4726b.m2998a(this.f2263c, TbsDownloader.TBS_METADATA)) : m2375a(C4726b.m3009d(this.f2263c)));
        sb.append(m2377a(m2376a(tbsLogInfo.f2271b)));
        sb.append(m2377a(tbsLogInfo.f2272c));
        sb.append(m2377a(tbsLogInfo.f2273d));
        sb.append(m2375a(tbsLogInfo.f2274e));
        sb.append(m2375a(tbsLogInfo.f2275f));
        sb.append(m2375a(tbsLogInfo.f2276g));
        sb.append(m2375a(tbsLogInfo.f2277h));
        sb.append(m2377a(tbsLogInfo.f2278i));
        sb.append(m2375a(tbsLogInfo.f2279j));
        sb.append(m2375a(tbsLogInfo.f2280k));
        sb.append(m2383b(tbsLogInfo.f2286q));
        sb.append(m2383b(tbsLogInfo.f2281l));
        sb.append(m2383b(tbsLogInfo.f2282m));
        sb.append(m2375a(tbsLogInfo.f2283n));
        sb.append(m2375a(tbsLogInfo.f2270a));
        sb.append(m2377a(tbsLogInfo.f2284o));
        sb.append(m2377a(tbsLogInfo.f2285p));
        sb.append(m2375a(TbsDownloadConfig.getInstance(this.f2263c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0)));
        sb.append(m2377a(C4726b.m3015i(this.f2263c)));
        sb.append(m2377a("4.3.0.67_43967"));
        sb.append(false);
        SharedPreferences d = m2387d();
        JSONArray a = m2378a();
        JSONArray jSONArray = new JSONArray();
        if (jSONArray.length() >= 5) {
            for (int i2 = 4; i2 >= 1; i2--) {
                try {
                    jSONArray.put(a.get(jSONArray.length() - i2));
                } catch (Exception unused2) {
                    TbsLog.m2973e("upload", "JSONArray transform error!");
                }
            }
            a = jSONArray;
        }
        a.put(sb.toString());
        SharedPreferences.Editor edit = d.edit();
        edit.putString("tbs_download_upload", a.toString());
        edit.commit();
        if (this.f2264d || i != EventType.TYPE_LOAD.f2269a) {
            m2384b();
        }
    }

    /* renamed from: a */
    private void m2380a(int i, TbsLogInfo tbsLogInfo, EventType eventType) {
        tbsLogInfo.setErrorCode(i);
        tbsLogInfo.setEventTime(System.currentTimeMillis());
        QbSdk.f2136m.onInstallFinish(i);
        eventReport(eventType, tbsLogInfo);
    }

    /* renamed from: b */
    private String m2383b(long j) {
        return j + "|";
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    /* renamed from: b */
    private void m2384b() {
        String str;
        String str2;
        Map<String, Object> map = QbSdk.f2137n;
        if (map == null || !map.containsKey(QbSdk.KEY_SET_SENDREQUEST_AND_UPLOAD) || !QbSdk.f2137n.get(QbSdk.KEY_SET_SENDREQUEST_AND_UPLOAD).equals("false")) {
            str = TbsDownloader.LOGTAG;
            TbsLog.m2975i(str, "[TbsApkDownloadStat.reportDownloadStat]");
            JSONArray a = m2378a();
            if (a == null || a.length() == 0) {
                str2 = "[TbsApkDownloadStat.reportDownloadStat] no data";
            } else {
                TbsLog.m2975i(str, "[TbsApkDownloadStat.reportDownloadStat] jsonArray:" + a);
                try {
                    String a2 = C4748f.m3058a(C4757m.m3105a(this.f2263c).mo52639c(), a.toString().getBytes(EncryptUtil.CHARSET), new C4748f.AbstractC4749a() {
                        /* class com.tencent.smtt.sdk.TbsLogReport.C46233 */

                        @Override // com.tencent.smtt.utils.C4748f.AbstractC4749a
                        /* renamed from: a */
                        public void mo51786a(int i) {
                            TbsLog.m2975i(TbsDownloader.LOGTAG, "[TbsApkDownloadStat.reportDownloadStat] onHttpResponseCode:" + i);
                            if (i < 300) {
                                TbsLogReport.this.m2386c();
                            }
                        }
                    }, true);
                    TbsLog.m2975i(str, "[TbsApkDownloadStat.reportDownloadStat] response:" + a2 + " testcase: " + -1);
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
        TbsLog.m2975i(str, str2);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    /* renamed from: c */
    private void m2386c() {
        SharedPreferences.Editor edit = m2387d().edit();
        edit.remove("tbs_download_upload");
        edit.commit();
    }

    /* renamed from: d */
    private SharedPreferences m2387d() {
        return this.f2263c.getSharedPreferences("tbs_download_stat", 4);
    }

    public static TbsLogReport getInstance(Context context) {
        if (f2261a == null) {
            synchronized (TbsLogReport.class) {
                if (f2261a == null) {
                    f2261a = new TbsLogReport(context);
                }
            }
        }
        return f2261a;
    }

    public void clear() {
        try {
            SharedPreferences.Editor edit = m2387d().edit();
            edit.clear();
            edit.commit();
        } catch (Exception unused) {
        }
    }

    public void dailyReport() {
        this.f2262b.sendEmptyMessage(601);
    }

    public void eventReport(EventType eventType, TbsLogInfo tbsLogInfo) {
        try {
            Message obtainMessage = this.f2262b.obtainMessage();
            obtainMessage.what = 600;
            obtainMessage.arg1 = eventType.f2269a;
            obtainMessage.obj = (TbsLogInfo) tbsLogInfo.clone();
            this.f2262b.sendMessage(obtainMessage);
        } catch (Throwable th) {
            TbsLog.m2980w("upload", "[TbsLogReport.eventReport] error, message=" + th.getMessage());
        }
    }

    public boolean getShouldUploadEventReport() {
        return this.f2264d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARNING: Can't wrap try/catch for region: R(8:24|25|(3:26|27|(1:29)(1:77))|30|31|32|33|34) */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x0138, code lost:
        if (r0 != null) goto L_0x010d;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:33:0x010a */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x012c A[SYNTHETIC, Splitter:B:54:0x012c] */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x0133 A[SYNTHETIC, Splitter:B:58:0x0133] */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x015d A[SYNTHETIC, Splitter:B:67:0x015d] */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x0164 A[SYNTHETIC, Splitter:B:71:0x0164] */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x016b  */
    public void reportTbsLog() {
        String tbsLogFilePath;
        ByteArrayOutputStream byteArrayOutputStream;
        Throwable th;
        File file;
        FileInputStream fileInputStream;
        Exception e;
        FileInputStream fileInputStream2;
        ByteArrayOutputStream byteArrayOutputStream2;
        FileInputStream fileInputStream3;
        Map<String, Object> map = QbSdk.f2137n;
        if (map != null && map.containsKey(QbSdk.KEY_SET_SENDREQUEST_AND_UPLOAD) && QbSdk.f2137n.get(QbSdk.KEY_SET_SENDREQUEST_AND_UPLOAD).equals("false")) {
            TbsLog.m2975i("upload", "[TbsLogReport.reportTbsLog] -- SET_SENDREQUEST_AND_UPLOAD is false");
        } else if (Apn.getApnType(this.f2263c) == 3 && (tbsLogFilePath = TbsLog.getTbsLogFilePath()) != null) {
            String b = C4750g.m3065a().mo52625b();
            String f = C4726b.m3012f(this.f2263c);
            String i = C4726b.m3015i(this.f2263c);
            byte[] bytes = f.getBytes();
            byte[] bytes2 = i.getBytes();
            try {
                bytes = C4750g.m3065a().mo52624a(bytes);
                bytes2 = C4750g.m3065a().mo52624a(bytes2);
            } catch (Exception unused) {
            }
            String str = C4757m.m3105a(this.f2263c).mo52641e() + C4750g.m3067b(bytes) + "&aid=" + C4750g.m3067b(bytes2);
            HashMap hashMap = new HashMap();
            hashMap.put("Content-Type", "application/octet-stream");
            hashMap.put("Charset", Key.STRING_CHARSET_NAME);
            hashMap.put("QUA2", C4753j.m3086a(this.f2263c));
            byte[] bArr = null;
            r5 = null;
            FileInputStream fileInputStream4 = null;
            bArr = null;
            try {
                new File(FileUtil.f2720a);
                new C4624a(tbsLogFilePath, FileUtil.f2720a + "/tbslog_temp.zip").mo51826a();
                file = new File(FileUtil.f2720a, "tbslog_temp.zip");
                try {
                    fileInputStream3 = new FileInputStream(file);
                } catch (Exception e2) {
                    e = e2;
                    byteArrayOutputStream2 = null;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    fileInputStream2 = byteArrayOutputStream2;
                    try {
                        e.printStackTrace();
                        if (fileInputStream2 != 0) {
                        }
                        if (byteArrayOutputStream != null) {
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        fileInputStream = fileInputStream2;
                        fileInputStream4 = fileInputStream;
                        if (fileInputStream4 != null) {
                        }
                        if (byteArrayOutputStream != null) {
                        }
                        if (file != null) {
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    byteArrayOutputStream = null;
                    if (fileInputStream4 != null) {
                        try {
                            fileInputStream4.close();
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
                    byteArrayOutputStream = new ByteArrayOutputStream();
                    while (true) {
                        try {
                            int read = fileInputStream3.read(bArr2);
                            if (read == -1) {
                                break;
                            }
                            byteArrayOutputStream.write(bArr2, 0, read);
                        } catch (Exception e3) {
                            e = e3;
                            fileInputStream2 = fileInputStream3;
                            e.printStackTrace();
                            if (fileInputStream2 != 0) {
                                try {
                                    fileInputStream2.close();
                                } catch (Exception unused4) {
                                }
                            }
                            if (byteArrayOutputStream != null) {
                                try {
                                    byteArrayOutputStream.close();
                                } catch (Exception unused5) {
                                }
                            }
                        }
                    }
                    byteArrayOutputStream.flush();
                    bArr = C4750g.m3065a().mo52624a(byteArrayOutputStream.toByteArray());
                    fileInputStream3.close();
                    byteArrayOutputStream.close();
                } catch (Exception e4) {
                    e = e4;
                    byteArrayOutputStream = null;
                    fileInputStream2 = fileInputStream3;
                    e.printStackTrace();
                    if (fileInputStream2 != 0) {
                    }
                    if (byteArrayOutputStream != null) {
                    }
                } catch (Throwable th4) {
                    th = th4;
                    byteArrayOutputStream = null;
                    fileInputStream = fileInputStream3;
                    fileInputStream4 = fileInputStream;
                    if (fileInputStream4 != null) {
                    }
                    if (byteArrayOutputStream != null) {
                    }
                    if (file != null) {
                    }
                    throw th;
                }
            } catch (Exception e5) {
                e = e5;
                file = null;
                byteArrayOutputStream2 = null;
                byteArrayOutputStream = byteArrayOutputStream2;
                fileInputStream2 = byteArrayOutputStream2;
                e.printStackTrace();
                if (fileInputStream2 != 0) {
                }
                if (byteArrayOutputStream != null) {
                }
            } catch (Throwable th5) {
                th = th5;
                file = null;
                byteArrayOutputStream = null;
                if (fileInputStream4 != null) {
                }
                if (byteArrayOutputStream != null) {
                }
                if (file != null) {
                }
                throw th;
            }
            file.delete();
            C4748f.m3057a(str + "&ek=" + b, hashMap, bArr, new C4748f.AbstractC4749a() {
                /* class com.tencent.smtt.sdk.TbsLogReport.C46222 */

                @Override // com.tencent.smtt.utils.C4748f.AbstractC4749a
                /* renamed from: a */
                public void mo51786a(int i) {
                    TbsLog.m2975i(TbsDownloader.LOGTAG, "[TbsApkDownloadStat.reportTbsLog] httpResponseCode=" + i);
                }
            }, false);
        }
    }

    public void setInstallErrorCode(int i, String str) {
        setInstallErrorCode(i, str, EventType.TYPE_INSTALL);
    }

    public void setInstallErrorCode(int i, String str, EventType eventType) {
        if (!(i == 200 || i == 220 || i == 221)) {
            TbsLog.m2976i(TbsDownloader.LOGTAG, "error occured in installation, errorCode:" + i, true);
        }
        TbsLogInfo tbsLogInfo = tbsLogInfo();
        tbsLogInfo.setFailDetail(str);
        m2380a(i, tbsLogInfo, eventType);
    }

    public void setInstallErrorCode(int i, Throwable th) {
        TbsLogInfo tbsLogInfo = tbsLogInfo();
        tbsLogInfo.setFailDetail(th);
        m2380a(i, tbsLogInfo, EventType.TYPE_INSTALL);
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
        this.f2264d = z;
    }

    public TbsLogInfo tbsLogInfo() {
        return new TbsLogInfo();
    }
}

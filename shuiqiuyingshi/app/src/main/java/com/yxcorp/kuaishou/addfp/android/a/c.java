package com.yxcorp.kuaishou.addfp.android.a;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.Process;
import android.os.StatFs;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import com.kuaishou.weapon.p0.C0171;
import com.yxcorp.kuaishou.addfp.KWEGIDDFP;
import com.yxcorp.kuaishou.addfp.ResponseDfpCallback;
import com.yxcorp.kuaishou.addfp.android.Orange;
import com.yxcorp.kuaishou.addfp.android.b.g;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.URLEncoder;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import java.util.zip.CRC32;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    private String f5309a;

    /* renamed from: b  reason: collision with root package name */
    private String f5310b;
    private ReentrantLock c;

    private c() {
        this.f5310b = "";
        this.c = new ReentrantLock();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0047 A[Catch: all -> 0x00a0, TryCatch #3 {all -> 0x00a0, blocks: (B:8:0x0011, B:12:0x001c, B:14:0x0022, B:16:0x002a, B:18:0x0036, B:22:0x0047, B:24:0x0055, B:27:0x005e, B:39:0x0080, B:41:0x008a, B:44:0x0091, B:46:0x0099, B:3:0x0002), top: B:2:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0067 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0080 A[Catch: all -> 0x00a0, TRY_ENTER, TryCatch #3 {all -> 0x00a0, blocks: (B:8:0x0011, B:12:0x001c, B:14:0x0022, B:16:0x002a, B:18:0x0036, B:22:0x0047, B:24:0x0055, B:27:0x005e, B:39:0x0080, B:41:0x008a, B:44:0x0091, B:46:0x0099, B:3:0x0002), top: B:2:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0099 A[Catch: all -> 0x00a0, TRY_LEAVE, TryCatch #3 {all -> 0x00a0, blocks: (B:8:0x0011, B:12:0x001c, B:14:0x0022, B:16:0x002a, B:18:0x0036, B:22:0x0047, B:24:0x0055, B:27:0x005e, B:39:0x0080, B:41:0x008a, B:44:0x0091, B:46:0x0099, B:3:0x0002), top: B:2:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a4 A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String a(Context context) {
        boolean z;
        int i;
        boolean z2 = true;
        try {
            if (!(Build.VERSION.SDK_INT >= 26)) {
                String b2 = b();
                if (!TextUtils.isEmpty(b2)) {
                    return b2;
                }
            }
            if (Build.VERSION.SDK_INT >= 29) {
                String str = Build.MODEL;
                if (!TextUtils.isEmpty(str) && str.toLowerCase().contains("redmi") && str.toLowerCase().contains("note 7")) {
                    z = true;
                    if (!z) {
                        String gSer = Orange.getInstance().gSer();
                        if (!TextUtils.isEmpty(gSer) && !gSer.startsWith("KWE")) {
                            return gSer;
                        }
                    }
                    String[] strArr = {"android.permission.INTERNET"};
                    for (i = 0; i <= 0; i++) {
                        if (context.checkPermission(strArr[0], Process.myPid(), Process.myUid()) == -1) {
                            z2 = false;
                            break;
                        }
                    }
                    if (z2) {
                        String serial = Build.getSerial();
                        if (!TextUtils.isEmpty(serial) && !serial.equals("unknown")) {
                            return serial;
                        }
                    }
                    String str2 = Build.SERIAL;
                    return TextUtils.isEmpty(str2) ? !str2.equals("unknown") ? str2 : "KWE_N" : "KWE_N";
                }
            }
            z = false;
            if (!z) {
            }
            String[] strArr2 = {"android.permission.INTERNET"};
            while (i <= 0) {
            }
            if (z2) {
            }
            String str22 = Build.SERIAL;
            if (TextUtils.isEmpty(str22)) {
            }
        }
    }

    private static String a(String str) {
        return TextUtils.isEmpty(str) ? "KWE_N" : str.replace("=", "").replace("&", "");
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0032, code lost:
        if (r2 != null) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String b() {
        BufferedReader bufferedReader;
        try {
            File file = new File("/sys/class/android_usb/android0/iSerial");
            if (file.exists()) {
                bufferedReader = new BufferedReader(new FileReader(file));
                try {
                    String readLine = bufferedReader.readLine();
                    if (!TextUtils.isEmpty(readLine)) {
                        String trim = readLine.trim();
                        try {
                            bufferedReader.close();
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                        return trim;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        th.printStackTrace();
                    } finally {
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (Throwable th3) {
                                th3.printStackTrace();
                            }
                        }
                    }
                }
            } else {
                bufferedReader = null;
            }
        } catch (Throwable th4) {
            th = th4;
            bufferedReader = null;
        }
        return null;
    }

    public static c c() {
        return b.f5308a;
    }

    public String a() {
        try {
            return !TextUtils.isEmpty(this.f5309a) ? this.f5309a : "KWE_N";
        } catch (Throwable th) {
            th.printStackTrace();
            return "KWE_N";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x0362  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x025c A[Catch: all -> 0x0342, TryCatch #14 {all -> 0x0342, blocks: (B:64:0x01cc, B:71:0x01fd, B:73:0x020d, B:75:0x021a, B:77:0x022b, B:79:0x0240, B:81:0x024e, B:83:0x025c, B:85:0x0262, B:87:0x026a, B:89:0x0270, B:92:0x0278, B:93:0x0284, B:95:0x028d, B:107:0x02e8, B:116:0x027f, B:125:0x020a, B:96:0x0294, B:99:0x029e, B:101:0x02b2, B:103:0x02bd, B:106:0x02c0, B:123:0x0205), top: B:63:0x01cc }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x029e A[Catch: all -> 0x02e4, TryCatch #14 {all -> 0x0342, blocks: (B:64:0x01cc, B:71:0x01fd, B:73:0x020d, B:75:0x021a, B:77:0x022b, B:79:0x0240, B:81:0x024e, B:83:0x025c, B:85:0x0262, B:87:0x026a, B:89:0x0270, B:92:0x0278, B:93:0x0284, B:95:0x028d, B:107:0x02e8, B:116:0x027f, B:125:0x020a, B:96:0x0294, B:99:0x029e, B:101:0x02b2, B:103:0x02bd, B:106:0x02c0, B:123:0x0205), top: B:63:0x01cc }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String a(Context context, ResponseDfpCallback responseDfpCallback, boolean z) {
        String str;
        long j;
        int i;
        BufferedReader bufferedReader;
        StatFs statFs;
        long currentTimeMillis = System.currentTimeMillis();
        try {
            this.c.lock();
        } catch (Throwable th) {
            th = th;
            str = "KWE_N";
        }
        if (!TextUtils.isEmpty(this.f5310b)) {
            return this.f5310b;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("k23", g.a(a(Build.MANUFACTURER)));
        jSONObject.put("k61", g.a(a(Build.BRAND)));
        jSONObject.put("k27", g.a(a(Build.MODEL)));
        jSONObject.put("k64", g.a(a(context)));
        jSONObject.put("k31", g.a(com.yxcorp.kuaishou.addfp.android.b.d.c(false)));
        jSONObject.put("k117", g.a(com.yxcorp.kuaishou.addfp.android.b.d.c(true)));
        jSONObject.put("k66", g.a(com.yxcorp.kuaishou.addfp.android.b.d.a(false)));
        jSONObject.put("k116", g.a(com.yxcorp.kuaishou.addfp.android.b.d.a(true)));
        long j2 = 0;
        jSONObject.put("k39", g.a(Long.toString(System.currentTimeMillis() - SystemClock.elapsedRealtime())));
        jSONObject.put("k101", g.a(g.b(new String(Base64.decode("Y2F0IC9zeXMvZGV2aWNlcy9zb2MwL3NlcmlhbF9udW1iZXI=", 0)))));
        jSONObject.put("k102", g.a(g.b(new String(Base64.decode("Y2F0IC9wcm9jL3N5cy9rZXJuZWwvcmFuZG9tL2Jvb3RfaWQ=", 0)))));
        jSONObject.put("k57", g.a(com.yxcorp.kuaishou.addfp.android.b.d.b(false)));
        jSONObject.put("k118", g.a(com.yxcorp.kuaishou.addfp.android.b.d.b(true)));
        jSONObject.put("k68", g.a(com.yxcorp.kuaishou.addfp.android.b.d.e(false)));
        jSONObject.put("k120", g.a(com.yxcorp.kuaishou.addfp.android.b.d.e(true)));
        jSONObject.put("k105", g.a(Orange.getInstance().gRdi()));
        String eGidLocal = KWEGIDDFP.instance().getEGidLocal(context, c().a(), false);
        if (TextUtils.isEmpty(eGidLocal)) {
            eGidLocal = "KWE_N";
        }
        jSONObject.put("k83", g.a(eGidLocal));
        jSONObject.put("k86", g.a(com.yxcorp.kuaishou.addfp.c.a.a.a(context)));
        jSONObject.put("k3", g.a(context.getPackageName().replace("=", "").replace("&", "")));
        jSONObject.put("k109", g.a(Orange.getInstance().gProps()));
        jSONObject.put("k36", g.a("1.3.4.85.ee9555a2"));
        jSONObject.put("k14", g.a("AD_AND"));
        try {
            statFs = new StatFs(Environment.getDataDirectory().getPath());
            str = "KWE_N";
        } catch (Throwable unused) {
            str = "KWE_N";
        }
        try {
            j = statFs.getBlockCount() * statFs.getBlockSize();
        } catch (Throwable unused2) {
            j = 0;
            jSONObject.put("k5", g.a(Long.toString(j)));
            BufferedReader bufferedReader2 = null;
            try {
                bufferedReader = new BufferedReader(new FileReader("/proc/meminfo"), 8192);
            } catch (IOException unused3) {
            }
            try {
                j2 = Long.parseLong(bufferedReader.readLine().split("\\s+")[1]) * 1024;
                bufferedReader.close();
            } catch (Throwable th2) {
                th = th2;
                bufferedReader2 = bufferedReader;
                th.printStackTrace();
                if (bufferedReader2 != null) {
                    bufferedReader2.close();
                }
                jSONObject.put("k46", g.a(Long.toString(j2)));
                jSONObject.put("k110", g.a(Orange.getInstance().gKpsd()));
                jSONObject.put("k111", g.a("KWE_NPN"));
                jSONObject.put("k113", g.a(Orange.getInstance().gManu(context, com.yxcorp.kuaishou.addfp.c.a.a.a())));
                jSONObject.put("k115", g.a(com.yxcorp.kuaishou.addfp.android.b.d.d(true)));
                String d = com.yxcorp.kuaishou.addfp.android.b.d.d(false);
                if (!z) {
                }
                jSONObject.put("k97", g.a(d));
                CRC32 crc32 = new CRC32();
                while (i <= 120) {
                }
                jSONObject.put("k14", g.a("AD_AND:" + String.valueOf(crc32.getValue())));
                StringBuilder sb = new StringBuilder("mimi :");
                sb.append(jSONObject.toString());
                sb.append(" ");
                sb.append(jSONObject.toString().getBytes().length);
                sb.append(" ");
                sb.append(System.currentTimeMillis() - currentTimeMillis);
                byte[] magicWrapper = Orange.getInstance().getMagicWrapper(context, jSONObject.toString().getBytes(), 0);
                new StringBuilder("get mini lenth ").append(magicWrapper.length);
                this.f5310b = URLEncoder.encode(Base64.encodeToString(magicWrapper, 0), "utf-8");
                this.c.unlock();
                if (TextUtils.isEmpty(this.f5310b)) {
                }
                return this.f5310b;
            }
            jSONObject.put("k46", g.a(Long.toString(j2)));
            jSONObject.put("k110", g.a(Orange.getInstance().gKpsd()));
            jSONObject.put("k111", g.a("KWE_NPN"));
            jSONObject.put("k113", g.a(Orange.getInstance().gManu(context, com.yxcorp.kuaishou.addfp.c.a.a.a())));
            jSONObject.put("k115", g.a(com.yxcorp.kuaishou.addfp.android.b.d.d(true)));
            String d2 = com.yxcorp.kuaishou.addfp.android.b.d.d(false);
            if (!z) {
            }
            jSONObject.put("k97", g.a(d2));
            CRC32 crc322 = new CRC32();
            while (i <= 120) {
            }
            jSONObject.put("k14", g.a("AD_AND:" + String.valueOf(crc322.getValue())));
            StringBuilder sb2 = new StringBuilder("mimi :");
            sb2.append(jSONObject.toString());
            sb2.append(" ");
            sb2.append(jSONObject.toString().getBytes().length);
            sb2.append(" ");
            sb2.append(System.currentTimeMillis() - currentTimeMillis);
            byte[] magicWrapper2 = Orange.getInstance().getMagicWrapper(context, jSONObject.toString().getBytes(), 0);
            new StringBuilder("get mini lenth ").append(magicWrapper2.length);
            this.f5310b = URLEncoder.encode(Base64.encodeToString(magicWrapper2, 0), "utf-8");
            this.c.unlock();
            if (TextUtils.isEmpty(this.f5310b)) {
            }
            return this.f5310b;
        }
        try {
            jSONObject.put("k5", g.a(Long.toString(j)));
            BufferedReader bufferedReader22 = null;
            try {
                bufferedReader = new BufferedReader(new FileReader("/proc/meminfo"), 8192);
                j2 = Long.parseLong(bufferedReader.readLine().split("\\s+")[1]) * 1024;
                bufferedReader.close();
            } catch (Throwable th3) {
                th = th3;
            }
            jSONObject.put("k46", g.a(Long.toString(j2)));
            jSONObject.put("k110", g.a(Orange.getInstance().gKpsd()));
            jSONObject.put("k111", g.a("KWE_NPN"));
            jSONObject.put("k113", g.a(Orange.getInstance().gManu(context, com.yxcorp.kuaishou.addfp.c.a.a.a())));
            jSONObject.put("k115", g.a(com.yxcorp.kuaishou.addfp.android.b.d.d(true)));
            String d22 = com.yxcorp.kuaishou.addfp.android.b.d.d(false);
            if (!z && !d22.equals("KWE_NPN") && d22.startsWith("KWE")) {
                if (Build.VERSION.SDK_INT >= 29) {
                    try {
                        new CountDownLatch(1).await(1000L, TimeUnit.MILLISECONDS);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
                d22 = com.yxcorp.kuaishou.addfp.android.b.d.d(false);
            }
            jSONObject.put("k97", g.a(d22));
            CRC32 crc3222 = new CRC32();
            for (i = 1; i <= 120; i++) {
                String str2 = C0171.f403 + i;
                if (jSONObject.has(str2)) {
                    crc3222.update(jSONObject.optString(str2).getBytes());
                }
            }
            jSONObject.put("k14", g.a("AD_AND:" + String.valueOf(crc3222.getValue())));
            StringBuilder sb22 = new StringBuilder("mimi :");
            sb22.append(jSONObject.toString());
            sb22.append(" ");
            sb22.append(jSONObject.toString().getBytes().length);
            sb22.append(" ");
            sb22.append(System.currentTimeMillis() - currentTimeMillis);
            byte[] magicWrapper22 = Orange.getInstance().getMagicWrapper(context, jSONObject.toString().getBytes(), 0);
            new StringBuilder("get mini lenth ").append(magicWrapper22.length);
            this.f5310b = URLEncoder.encode(Base64.encodeToString(magicWrapper22, 0), "utf-8");
        } catch (Throwable th4) {
            th = th4;
            try {
                th.printStackTrace();
                this.f5310b = "KWE_PE";
                responseDfpCallback.onFailed(-1, g.a(th));
                this.c.unlock();
                if (TextUtils.isEmpty(this.f5310b)) {
                }
                return this.f5310b;
            } finally {
                this.c.unlock();
            }
        }
        this.c.unlock();
        if (TextUtils.isEmpty(this.f5310b)) {
            this.f5310b = str;
        }
        return this.f5310b;
    }

    public void b(String str) {
        this.f5309a = str;
    }
}

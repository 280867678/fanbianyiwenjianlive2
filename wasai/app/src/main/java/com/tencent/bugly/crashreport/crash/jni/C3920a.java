package com.tencent.bugly.crashreport.crash.jni;

import android.content.Context;
import com.tencent.bugly.crashreport.common.info.C3888a;
import com.tencent.bugly.crashreport.common.info.C3889b;
import com.tencent.bugly.crashreport.common.strategy.C3891a;
import com.tencent.bugly.crashreport.crash.C3908b;
import com.tencent.bugly.crashreport.crash.C3910c;
import com.tencent.bugly.crashreport.crash.CrashDetailBean;
import com.tencent.bugly.proguard.C3971x;
import com.tencent.bugly.proguard.C3972y;
import com.tencent.bugly.proguard.C3975z;
import java.util.Map;

/* compiled from: BUGLY */
/* renamed from: com.tencent.bugly.crashreport.crash.jni.a */
/* loaded from: classes.dex */
public final class C3920a implements NativeExceptionHandler {

    /* renamed from: a */
    private final Context f18358a;

    /* renamed from: b */
    private final C3908b f18359b;

    /* renamed from: c */
    private final C3888a f18360c;

    /* renamed from: d */
    private final C3891a f18361d;

    public C3920a(Context context, C3888a aVar, C3908b bVar, C3891a aVar2) {
        this.f18358a = context;
        this.f18359b = bVar;
        this.f18360c = aVar;
        this.f18361d = aVar2;
    }

    @Override // com.tencent.bugly.crashreport.crash.jni.NativeExceptionHandler
    public final CrashDetailBean packageCrashDatas(String str, String str2, long j, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, byte[] bArr, Map<String, String> map, boolean z, boolean z2) {
        int i;
        String str12;
        int indexOf;
        boolean m = C3910c.m6130a().m6108m();
        if (m) {
            C3971x.m5864e("This Crash Caused By ANR , PLS To Fix ANR , This Trace May Be Not Useful!", new Object[0]);
        }
        CrashDetailBean crashDetailBean = new CrashDetailBean();
        crashDetailBean.f18191b = 1;
        crashDetailBean.f18194e = this.f18360c.m6242h();
        crashDetailBean.f18195f = this.f18360c.f18108j;
        crashDetailBean.f18196g = this.f18360c.m6231r();
        crashDetailBean.f18202m = this.f18360c.m6244g();
        crashDetailBean.f18203n = str3;
        crashDetailBean.f18204o = m ? " This Crash Caused By ANR , PLS To Fix ANR , This Trace May Be Not Useful![Bugly]" : "";
        crashDetailBean.f18205p = str4;
        crashDetailBean.f18206q = str5 == null ? "" : str5;
        crashDetailBean.f18207r = j;
        crashDetailBean.f18210u = C3975z.m5822a(crashDetailBean.f18206q.getBytes());
        crashDetailBean.f18166A = str;
        crashDetailBean.f18167B = str2;
        crashDetailBean.f18174I = this.f18360c.m6229t();
        crashDetailBean.f18197h = this.f18360c.m6232q();
        crashDetailBean.f18198i = this.f18360c.m6268C();
        crashDetailBean.f18211v = str8;
        NativeCrashHandler instance = NativeCrashHandler.getInstance();
        String dumpFilePath = instance != null ? instance.getDumpFilePath() : null;
        String a = C3921b.m6064a(dumpFilePath, str8);
        if (!C3975z.m5828a(a)) {
            crashDetailBean.f18187V = a;
        }
        crashDetailBean.f18188W = C3921b.m6062b(dumpFilePath);
        crashDetailBean.f18212w = C3921b.m6065a(str9, C3910c.f18271e, null, false);
        crashDetailBean.f18213x = C3921b.m6065a(str10, C3910c.f18271e, null, true);
        crashDetailBean.f18175J = str7;
        crashDetailBean.f18176K = str6;
        crashDetailBean.f18177L = str11;
        crashDetailBean.f18171F = this.f18360c.m6237l();
        crashDetailBean.f18172G = this.f18360c.m6238k();
        crashDetailBean.f18173H = this.f18360c.m6236m();
        if (z) {
            crashDetailBean.f18168C = C3889b.m6209g();
            crashDetailBean.f18169D = C3889b.m6213e();
            crashDetailBean.f18170E = C3889b.m6205i();
            if (crashDetailBean.f18212w == null) {
                crashDetailBean.f18212w = C3975z.m5842a(this.f18358a, C3910c.f18271e, (String) null);
            }
            crashDetailBean.f18214y = C3972y.m5863a();
            crashDetailBean.f18178M = this.f18360c.f18084a;
            crashDetailBean.f18179N = this.f18360c.m6264a();
            crashDetailBean.f18215z = C3975z.m5845a(C3910c.f18272f, false);
            int indexOf2 = crashDetailBean.f18206q.indexOf("java:\n");
            if (indexOf2 > 0 && (i = indexOf2 + 6) < crashDetailBean.f18206q.length()) {
                String substring = crashDetailBean.f18206q.substring(i, crashDetailBean.f18206q.length() - 1);
                if (substring.length() > 0 && crashDetailBean.f18215z.containsKey(crashDetailBean.f18167B) && (indexOf = (str12 = crashDetailBean.f18215z.get(crashDetailBean.f18167B)).indexOf(substring)) > 0) {
                    String substring2 = str12.substring(indexOf);
                    crashDetailBean.f18215z.put(crashDetailBean.f18167B, substring2);
                    crashDetailBean.f18206q = crashDetailBean.f18206q.substring(0, i);
                    crashDetailBean.f18206q += substring2;
                }
            }
            if (str == null) {
                crashDetailBean.f18166A = this.f18360c.f18102d;
            }
            this.f18359b.m6134d(crashDetailBean);
            crashDetailBean.f18182Q = this.f18360c.m6270A();
            crashDetailBean.f18183R = this.f18360c.m6269B();
            crashDetailBean.f18184S = this.f18360c.m6228u();
            crashDetailBean.f18185T = this.f18360c.m6223z();
        } else {
            crashDetailBean.f18168C = -1L;
            crashDetailBean.f18169D = -1L;
            crashDetailBean.f18170E = -1L;
            if (crashDetailBean.f18212w == null) {
                crashDetailBean.f18212w = "this crash is occurred at last process! Log is miss, when get an terrible ABRT Native Exception etc.";
            }
            crashDetailBean.f18178M = -1L;
            crashDetailBean.f18182Q = -1;
            crashDetailBean.f18183R = -1;
            crashDetailBean.f18184S = map;
            crashDetailBean.f18185T = this.f18360c.m6223z();
            crashDetailBean.f18215z = null;
            if (str == null) {
                crashDetailBean.f18166A = "unknown(record)";
            }
            if (bArr != null) {
                crashDetailBean.f18214y = bArr;
            }
        }
        return crashDetailBean;
    }

    @Override // com.tencent.bugly.crashreport.crash.jni.NativeExceptionHandler
    public final void handleNativeException(int i, int i2, long j, long j2, String str, String str2, String str3, String str4, int i3, String str5, int i4, int i5, int i6, String str6, String str7) {
        C3971x.m5871a("Native Crash Happen v1", new Object[0]);
        handleNativeException2(i, i2, j, j2, str, str2, str3, str4, i3, str5, i4, i5, i6, str6, str7, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0153 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0123 A[Catch: Throwable -> 0x02b0, TryCatch #2 {Throwable -> 0x02b0, blocks: (B:3:0x0010, B:5:0x0018, B:8:0x0041, B:9:0x0047, B:11:0x0051, B:13:0x0071, B:16:0x007a, B:18:0x007d, B:20:0x0081, B:22:0x009a, B:23:0x00a2, B:24:0x00ab, B:25:0x00ae, B:26:0x00b5, B:28:0x00bf, B:30:0x00c7, B:32:0x00d3, B:34:0x00dd, B:37:0x00e4, B:38:0x00f0, B:39:0x00f6, B:41:0x0100, B:44:0x0108, B:45:0x011d, B:47:0x0123, B:49:0x0133, B:52:0x0157, B:54:0x0178, B:55:0x019f, B:57:0x01c2, B:58:0x01c9, B:60:0x01d3, B:62:0x01db), top: B:95:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0157 A[Catch: Throwable -> 0x02b0, TryCatch #2 {Throwable -> 0x02b0, blocks: (B:3:0x0010, B:5:0x0018, B:8:0x0041, B:9:0x0047, B:11:0x0051, B:13:0x0071, B:16:0x007a, B:18:0x007d, B:20:0x0081, B:22:0x009a, B:23:0x00a2, B:24:0x00ab, B:25:0x00ae, B:26:0x00b5, B:28:0x00bf, B:30:0x00c7, B:32:0x00d3, B:34:0x00dd, B:37:0x00e4, B:38:0x00f0, B:39:0x00f6, B:41:0x0100, B:44:0x0108, B:45:0x011d, B:47:0x0123, B:49:0x0133, B:52:0x0157, B:54:0x0178, B:55:0x019f, B:57:0x01c2, B:58:0x01c9, B:60:0x01d3, B:62:0x01db), top: B:95:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01c2 A[Catch: Throwable -> 0x02b0, TryCatch #2 {Throwable -> 0x02b0, blocks: (B:3:0x0010, B:5:0x0018, B:8:0x0041, B:9:0x0047, B:11:0x0051, B:13:0x0071, B:16:0x007a, B:18:0x007d, B:20:0x0081, B:22:0x009a, B:23:0x00a2, B:24:0x00ab, B:25:0x00ae, B:26:0x00b5, B:28:0x00bf, B:30:0x00c7, B:32:0x00d3, B:34:0x00dd, B:37:0x00e4, B:38:0x00f0, B:39:0x00f6, B:41:0x0100, B:44:0x0108, B:45:0x011d, B:47:0x0123, B:49:0x0133, B:52:0x0157, B:54:0x0178, B:55:0x019f, B:57:0x01c2, B:58:0x01c9, B:60:0x01d3, B:62:0x01db), top: B:95:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01d3 A[Catch: Throwable -> 0x02b0, TryCatch #2 {Throwable -> 0x02b0, blocks: (B:3:0x0010, B:5:0x0018, B:8:0x0041, B:9:0x0047, B:11:0x0051, B:13:0x0071, B:16:0x007a, B:18:0x007d, B:20:0x0081, B:22:0x009a, B:23:0x00a2, B:24:0x00ab, B:25:0x00ae, B:26:0x00b5, B:28:0x00bf, B:30:0x00c7, B:32:0x00d3, B:34:0x00dd, B:37:0x00e4, B:38:0x00f0, B:39:0x00f6, B:41:0x0100, B:44:0x0108, B:45:0x011d, B:47:0x0123, B:49:0x0133, B:52:0x0157, B:54:0x0178, B:55:0x019f, B:57:0x01c2, B:58:0x01c9, B:60:0x01d3, B:62:0x01db), top: B:95:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0239 A[Catch: Throwable -> 0x02ac, TryCatch #1 {Throwable -> 0x02ac, blocks: (B:65:0x0233, B:67:0x0239, B:69:0x0242), top: B:94:0x0233 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0242 A[Catch: Throwable -> 0x02ac, TRY_LEAVE, TryCatch #1 {Throwable -> 0x02ac, blocks: (B:65:0x0233, B:67:0x0239, B:69:0x0242), top: B:94:0x0233 }] */
    @Override // com.tencent.bugly.crashreport.crash.jni.NativeExceptionHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void handleNativeException2(int r26, int r27, long r28, long r30, java.lang.String r32, java.lang.String r33, java.lang.String r34, java.lang.String r35, int r36, java.lang.String r37, int r38, int r39, int r40, java.lang.String r41, java.lang.String r42, java.lang.String[] r43) {
        /*
            Method dump skipped, instructions count: 700
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.bugly.crashreport.crash.jni.C3920a.handleNativeException2(int, int, long, long, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, java.lang.String, int, int, int, java.lang.String, java.lang.String, java.lang.String[]):void");
    }
}

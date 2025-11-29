package com.tencent.bugly.crashreport.crash.jni;

import android.content.Context;
import com.tencent.bugly.crashreport.common.info.C12213a;
import com.tencent.bugly.crashreport.common.info.C12214b;
import com.tencent.bugly.crashreport.common.strategy.C12216a;
import com.tencent.bugly.crashreport.crash.C12229b;
import com.tencent.bugly.crashreport.crash.C12231c;
import com.tencent.bugly.crashreport.crash.CrashDetailBean;
import com.tencent.bugly.proguard.C12296x;
import com.tencent.bugly.proguard.C12297y;
import com.tencent.bugly.proguard.C12300z;
import java.util.Map;

/* renamed from: com.tencent.bugly.crashreport.crash.jni.a */
/* loaded from: classes5.dex */
public final class C12241a implements NativeExceptionHandler {

    /* renamed from: a */
    private final Context f41692a;

    /* renamed from: b */
    private final C12229b f41693b;

    /* renamed from: c */
    private final C12213a f41694c;

    /* renamed from: d */
    private final C12216a f41695d;

    public C12241a(Context context, C12213a aVar, C12229b bVar, C12216a aVar2) {
        this.f41692a = context;
        this.f41693b = bVar;
        this.f41694c = aVar;
        this.f41695d = aVar2;
    }

    @Override // com.tencent.bugly.crashreport.crash.jni.NativeExceptionHandler
    public final CrashDetailBean packageCrashDatas(String str, String str2, long j, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, byte[] bArr, Map<String, String> map, boolean z, boolean z2) {
        int i;
        String str12;
        int indexOf;
        boolean k = C12231c.m30856a().m30836k();
        if (k) {
            C12296x.m30569e("This Crash Caused By ANR , PLS To Fix ANR , This Trace May Be Not Useful!", new Object[0]);
        }
        CrashDetailBean crashDetailBean = new CrashDetailBean();
        crashDetailBean.f41531b = 1;
        crashDetailBean.f41534e = this.f41694c.m30973h();
        crashDetailBean.f41535f = this.f41694c.f41444k;
        crashDetailBean.f41536g = this.f41694c.m30958w();
        crashDetailBean.f41542m = this.f41694c.m30975g();
        crashDetailBean.f41543n = str3;
        String str13 = "";
        crashDetailBean.f41544o = k ? " This Crash Caused By ANR , PLS To Fix ANR , This Trace May Be Not Useful![Bugly]" : str13;
        crashDetailBean.f41545p = str4;
        if (str5 != null) {
            str13 = str5;
        }
        crashDetailBean.f41546q = str13;
        crashDetailBean.f41547r = j;
        crashDetailBean.f41550u = C12300z.m30512b(crashDetailBean.f41546q.getBytes());
        crashDetailBean.f41506A = str;
        crashDetailBean.f41507B = str2;
        crashDetailBean.f41514I = this.f41694c.m30956y();
        crashDetailBean.f41537h = this.f41694c.m30959v();
        crashDetailBean.f41538i = this.f41694c.m31006J();
        crashDetailBean.f41551v = str8;
        NativeCrashHandler nativeCrashHandler = NativeCrashHandler.getInstance();
        String dumpFilePath = nativeCrashHandler != null ? nativeCrashHandler.getDumpFilePath() : null;
        String a = C12242b.m30792a(dumpFilePath, str8);
        if (!C12300z.m30532a(a)) {
            crashDetailBean.f41527V = a;
        }
        crashDetailBean.f41528W = C12242b.m30790b(dumpFilePath);
        crashDetailBean.f41552w = C12242b.m30793a(str9, C12231c.f41606e, null, false);
        crashDetailBean.f41553x = C12242b.m30793a(str10, C12231c.f41606e, null, true);
        crashDetailBean.f41515J = str7;
        crashDetailBean.f41516K = str6;
        crashDetailBean.f41517L = str11;
        crashDetailBean.f41511F = this.f41694c.m30965p();
        crashDetailBean.f41512G = this.f41694c.m30966o();
        crashDetailBean.f41513H = this.f41694c.m30964q();
        if (z) {
            crashDetailBean.f41508C = C12214b.m30933k();
            crashDetailBean.f41509D = C12214b.m30937i();
            crashDetailBean.f41510E = C12214b.m30929m();
            if (crashDetailBean.f41552w == null) {
                crashDetailBean.f41552w = C12300z.m30545a(this.f41692a, C12231c.f41606e, (String) null);
            }
            crashDetailBean.f41554y = C12297y.m30568a();
            crashDetailBean.f41518M = this.f41694c.f41407a;
            crashDetailBean.f41519N = this.f41694c.m30995a();
            crashDetailBean.f41522Q = this.f41694c.m31008H();
            crashDetailBean.f41523R = this.f41694c.m31007I();
            crashDetailBean.f41524S = this.f41694c.m31014B();
            crashDetailBean.f41525T = this.f41694c.m31009G();
            crashDetailBean.f41555z = C12300z.m30549a(C12231c.f41607f, false);
            int indexOf2 = crashDetailBean.f41546q.indexOf("java:\n");
            if (indexOf2 > 0 && (i = indexOf2 + 6) < crashDetailBean.f41546q.length()) {
                String substring = crashDetailBean.f41546q.substring(i, crashDetailBean.f41546q.length() - 1);
                if (substring.length() > 0 && crashDetailBean.f41555z.containsKey(crashDetailBean.f41507B) && (indexOf = (str12 = crashDetailBean.f41555z.get(crashDetailBean.f41507B)).indexOf(substring)) > 0) {
                    String substring2 = str12.substring(indexOf);
                    crashDetailBean.f41555z.put(crashDetailBean.f41507B, substring2);
                    crashDetailBean.f41546q = crashDetailBean.f41546q.substring(0, i);
                    crashDetailBean.f41546q += substring2;
                }
            }
            if (str == null) {
                crashDetailBean.f41506A = this.f41694c.f41437d;
            }
            this.f41693b.m30860d(crashDetailBean);
        } else {
            crashDetailBean.f41508C = -1L;
            crashDetailBean.f41509D = -1L;
            crashDetailBean.f41510E = -1L;
            if (crashDetailBean.f41552w == null) {
                crashDetailBean.f41552w = "this crash is occurred at last process! Log is miss, when get an terrible ABRT Native Exception etc.";
            }
            crashDetailBean.f41518M = -1L;
            crashDetailBean.f41522Q = -1;
            crashDetailBean.f41523R = -1;
            crashDetailBean.f41524S = map;
            crashDetailBean.f41525T = this.f41694c.m31009G();
            crashDetailBean.f41555z = null;
            if (str == null) {
                crashDetailBean.f41506A = "unknown(record)";
            }
            if (bArr != null) {
                crashDetailBean.f41554y = bArr;
            }
        }
        return crashDetailBean;
    }

    @Override // com.tencent.bugly.crashreport.crash.jni.NativeExceptionHandler
    public final void handleNativeException(int i, int i2, long j, long j2, String str, String str2, String str3, String str4, int i3, String str5, int i4, int i5, int i6, String str6, String str7) {
        C12296x.m30576a("Native Crash Happen v1", new Object[0]);
        handleNativeException2(i, i2, j, j2, str, str2, str3, str4, i3, str5, i4, i5, i6, str6, str7, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x014b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x011f A[Catch: Throwable -> 0x0294, TryCatch #2 {Throwable -> 0x0294, blocks: (B:3:0x0010, B:6:0x001c, B:9:0x0041, B:10:0x0047, B:12:0x0051, B:15:0x006b, B:18:0x0073, B:20:0x0076, B:22:0x007a, B:24:0x0095, B:25:0x009e, B:26:0x00a8, B:27:0x00ab, B:28:0x00b2, B:30:0x00bc, B:32:0x00c4, B:34:0x00d0, B:36:0x00da, B:39:0x00e1, B:40:0x00ec, B:41:0x00f0, B:43:0x00fc, B:46:0x0103, B:47:0x0119, B:49:0x011f, B:51:0x012f, B:54:0x014f, B:56:0x016a, B:58:0x018e, B:60:0x01b1, B:61:0x01b8, B:64:0x01c4, B:66:0x01cc), top: B:98:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x014f A[Catch: Throwable -> 0x0294, TryCatch #2 {Throwable -> 0x0294, blocks: (B:3:0x0010, B:6:0x001c, B:9:0x0041, B:10:0x0047, B:12:0x0051, B:15:0x006b, B:18:0x0073, B:20:0x0076, B:22:0x007a, B:24:0x0095, B:25:0x009e, B:26:0x00a8, B:27:0x00ab, B:28:0x00b2, B:30:0x00bc, B:32:0x00c4, B:34:0x00d0, B:36:0x00da, B:39:0x00e1, B:40:0x00ec, B:41:0x00f0, B:43:0x00fc, B:46:0x0103, B:47:0x0119, B:49:0x011f, B:51:0x012f, B:54:0x014f, B:56:0x016a, B:58:0x018e, B:60:0x01b1, B:61:0x01b8, B:64:0x01c4, B:66:0x01cc), top: B:98:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01b1 A[Catch: Throwable -> 0x0294, TryCatch #2 {Throwable -> 0x0294, blocks: (B:3:0x0010, B:6:0x001c, B:9:0x0041, B:10:0x0047, B:12:0x0051, B:15:0x006b, B:18:0x0073, B:20:0x0076, B:22:0x007a, B:24:0x0095, B:25:0x009e, B:26:0x00a8, B:27:0x00ab, B:28:0x00b2, B:30:0x00bc, B:32:0x00c4, B:34:0x00d0, B:36:0x00da, B:39:0x00e1, B:40:0x00ec, B:41:0x00f0, B:43:0x00fc, B:46:0x0103, B:47:0x0119, B:49:0x011f, B:51:0x012f, B:54:0x014f, B:56:0x016a, B:58:0x018e, B:60:0x01b1, B:61:0x01b8, B:64:0x01c4, B:66:0x01cc), top: B:98:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01c4 A[Catch: Throwable -> 0x0294, TRY_ENTER, TryCatch #2 {Throwable -> 0x0294, blocks: (B:3:0x0010, B:6:0x001c, B:9:0x0041, B:10:0x0047, B:12:0x0051, B:15:0x006b, B:18:0x0073, B:20:0x0076, B:22:0x007a, B:24:0x0095, B:25:0x009e, B:26:0x00a8, B:27:0x00ab, B:28:0x00b2, B:30:0x00bc, B:32:0x00c4, B:34:0x00d0, B:36:0x00da, B:39:0x00e1, B:40:0x00ec, B:41:0x00f0, B:43:0x00fc, B:46:0x0103, B:47:0x0119, B:49:0x011f, B:51:0x012f, B:54:0x014f, B:56:0x016a, B:58:0x018e, B:60:0x01b1, B:61:0x01b8, B:64:0x01c4, B:66:0x01cc), top: B:98:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0228 A[Catch: Throwable -> 0x0290, TryCatch #1 {Throwable -> 0x0290, blocks: (B:69:0x0222, B:71:0x0228, B:73:0x0231), top: B:97:0x0222 }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0231 A[Catch: Throwable -> 0x0290, TRY_LEAVE, TryCatch #1 {Throwable -> 0x0290, blocks: (B:69:0x0222, B:71:0x0228, B:73:0x0231), top: B:97:0x0222 }] */
    @Override // com.tencent.bugly.crashreport.crash.jni.NativeExceptionHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void handleNativeException2(int r27, int r28, long r29, long r31, java.lang.String r33, java.lang.String r34, java.lang.String r35, java.lang.String r36, int r37, java.lang.String r38, int r39, int r40, int r41, java.lang.String r42, java.lang.String r43, java.lang.String[] r44) {
        /*
            Method dump skipped, instructions count: 672
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.bugly.crashreport.crash.jni.C12241a.handleNativeException2(int, int, long, long, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, java.lang.String, int, int, int, java.lang.String, java.lang.String, java.lang.String[]):void");
    }
}

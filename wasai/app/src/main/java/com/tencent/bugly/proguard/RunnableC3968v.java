package com.tencent.bugly.proguard;

import android.content.Context;
import com.tencent.bugly.crashreport.common.info.C3888a;
import com.tencent.bugly.crashreport.common.strategy.C3891a;
import java.util.Map;
import java.util.UUID;

/* compiled from: BUGLY */
/* renamed from: com.tencent.bugly.proguard.v */
/* loaded from: classes.dex */
public final class RunnableC3968v implements Runnable {

    /* renamed from: a */
    private int f18586a;

    /* renamed from: b */
    private int f18587b;

    /* renamed from: c */
    private final Context f18588c;

    /* renamed from: d */
    private final int f18589d;

    /* renamed from: e */
    private final byte[] f18590e;

    /* renamed from: f */
    private final C3888a f18591f;

    /* renamed from: g */
    private final C3891a f18592g;

    /* renamed from: h */
    private final C3962s f18593h;

    /* renamed from: i */
    private final C3965u f18594i;

    /* renamed from: j */
    private final int f18595j;

    /* renamed from: k */
    private final AbstractC3964t f18596k;

    /* renamed from: l */
    private final AbstractC3964t f18597l;

    /* renamed from: m */
    private String f18598m;

    /* renamed from: n */
    private final String f18599n;

    /* renamed from: o */
    private final Map<String, String> f18600o;

    /* renamed from: p */
    private int f18601p;

    /* renamed from: q */
    private long f18602q;

    /* renamed from: r */
    private long f18603r;

    /* renamed from: s */
    private boolean f18604s;

    public RunnableC3968v(Context context, int i, int i2, byte[] bArr, String str, String str2, AbstractC3964t tVar, boolean z, boolean z2) {
        this(context, i, i2, bArr, str, str2, tVar, 2, 30000, z2, null);
    }

    public RunnableC3968v(Context context, int i, int i2, byte[] bArr, String str, String str2, AbstractC3964t tVar, int i3, int i4, boolean z, Map<String, String> map) {
        this.f18586a = 2;
        this.f18587b = 30000;
        this.f18598m = null;
        this.f18601p = 0;
        this.f18602q = 0L;
        this.f18603r = 0L;
        this.f18604s = false;
        this.f18588c = context;
        this.f18591f = C3888a.m6262a(context);
        this.f18590e = bArr;
        this.f18592g = C3891a.m6196a();
        this.f18593h = C3962s.m5905a(context);
        this.f18594i = C3965u.m5898a();
        this.f18595j = i;
        this.f18598m = str;
        this.f18599n = str2;
        this.f18596k = tVar;
        C3965u uVar = this.f18594i;
        this.f18597l = null;
        this.f18589d = i2;
        if (i3 > 0) {
            this.f18586a = i3;
        }
        if (i4 > 0) {
            this.f18587b = i4;
        }
        this.f18604s = z;
        this.f18600o = map;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m5882a(com.tencent.bugly.proguard.C3936an r5, boolean r6, int r7, java.lang.String r8) {
        /*
            r4 = this;
            int r5 = r4.f18589d
            r0 = 630(0x276, float:8.83E-43)
            if (r5 == r0) goto L_0x001a
            r0 = 640(0x280, float:8.97E-43)
            if (r5 == r0) goto L_0x0017
            r0 = 830(0x33e, float:1.163E-42)
            if (r5 == r0) goto L_0x001a
            r0 = 840(0x348, float:1.177E-42)
            if (r5 == r0) goto L_0x0017
            java.lang.String r5 = java.lang.String.valueOf(r5)
            goto L_0x001c
        L_0x0017:
            java.lang.String r5 = "userinfo"
            goto L_0x001c
        L_0x001a:
            java.lang.String r5 = "crash"
        L_0x001c:
            r0 = 1
            r1 = 0
            if (r6 == 0) goto L_0x002a
            java.lang.String r7 = "[Upload] Success: %s"
            java.lang.Object[] r8 = new java.lang.Object[r0]
            r8[r1] = r5
            com.tencent.bugly.proguard.C3971x.m5871a(r7, r8)
            goto L_0x003d
        L_0x002a:
            java.lang.String r2 = "[Upload] Failed to upload(%d) %s: %s"
            r3 = 3
            java.lang.Object[] r3 = new java.lang.Object[r3]
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r3[r1] = r7
            r3[r0] = r5
            r5 = 2
            r3[r5] = r8
            com.tencent.bugly.proguard.C3971x.m5864e(r2, r3)
        L_0x003d:
            long r7 = r4.f18602q
            long r0 = r4.f18603r
            long r7 = r7 + r0
            r0 = 0
            int r5 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r5 <= 0) goto L_0x005d
            com.tencent.bugly.proguard.u r5 = r4.f18594i
            boolean r7 = r4.f18604s
            long r7 = r5.m5888a(r7)
            long r0 = r4.f18602q
            long r7 = r7 + r0
            long r0 = r4.f18603r
            long r7 = r7 + r0
            com.tencent.bugly.proguard.u r5 = r4.f18594i
            boolean r0 = r4.f18604s
            r5.m5893a(r7, r0)
        L_0x005d:
            com.tencent.bugly.proguard.t r5 = r4.f18596k
            if (r5 == 0) goto L_0x006a
            int r7 = r4.f18589d
            long r7 = r4.f18602q
            long r7 = r4.f18603r
            r5.mo5899a(r6)
        L_0x006a:
            com.tencent.bugly.proguard.t r5 = r4.f18597l
            if (r5 == 0) goto L_0x0077
            int r7 = r4.f18589d
            long r7 = r4.f18602q
            long r7 = r4.f18603r
            r5.mo5899a(r6)
        L_0x0077:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.bugly.proguard.RunnableC3968v.m5882a(com.tencent.bugly.proguard.an, boolean, int, java.lang.String):void");
    }

    /* renamed from: a */
    private static boolean m5883a(C3936an anVar, C3888a aVar, C3891a aVar2) {
        if (anVar == null) {
            C3971x.m5865d("resp == null!", new Object[0]);
            return false;
        } else if (anVar.f18450a != 0) {
            C3971x.m5864e("resp result error %d", Byte.valueOf(anVar.f18450a));
            return false;
        } else {
            try {
                if (!C3975z.m5828a(anVar.f18454e) && !C3888a.m6258b().m6239j().equals(anVar.f18454e)) {
                    C3958p.m5937a().m5931a(C3891a.f18150a, "device", anVar.f18454e.getBytes("UTF-8"), (AbstractC3957o) null, true);
                    aVar.m6245f(anVar.f18454e);
                }
            } catch (Throwable th) {
                C3971x.m5870a(th);
            }
            aVar.f18107i = anVar.f18453d;
            if (anVar.f18451b == 510) {
                if (anVar.f18452c == null) {
                    C3971x.m5864e("[Upload] Strategy data is null. Response cmd: %d", Integer.valueOf(anVar.f18451b));
                    return false;
                }
                C3938ap apVar = (C3938ap) C3922a.m6048a(anVar.f18452c, C3938ap.class);
                if (apVar == null) {
                    C3971x.m5864e("[Upload] Failed to decode strategy from server. Response cmd: %d", Integer.valueOf(anVar.f18451b));
                    return false;
                }
                aVar2.m6190a(apVar);
            }
            return true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x022a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01c3 A[Catch: Throwable -> 0x0331, TryCatch #1 {Throwable -> 0x0331, blocks: (B:3:0x0001, B:5:0x0014, B:8:0x001c, B:11:0x0021, B:13:0x0035, B:15:0x0039, B:17:0x003d, B:20:0x0043, B:22:0x004b, B:24:0x0051, B:26:0x007e, B:27:0x0083, B:29:0x00b2, B:32:0x00ba, B:34:0x00c0, B:36:0x00cf, B:37:0x00d3, B:39:0x00d7, B:40:0x00db, B:41:0x00e2, B:44:0x00ea, B:46:0x0101, B:47:0x010e, B:49:0x014f, B:50:0x0164, B:52:0x016a, B:55:0x0171, B:57:0x0179, B:58:0x0182, B:60:0x018a, B:61:0x0192, B:62:0x0196, B:64:0x01a6, B:65:0x01b0, B:66:0x01bb, B:69:0x01c3, B:71:0x01f1, B:72:0x01f9, B:74:0x01ff, B:75:0x021f, B:79:0x0259, B:81:0x026b, B:83:0x027c, B:84:0x0284, B:86:0x028a, B:87:0x02a4, B:90:0x02ac, B:92:0x02b2, B:96:0x02ba, B:98:0x02c0, B:100:0x02c6, B:103:0x02d8, B:104:0x02db, B:106:0x02ee, B:108:0x02f4, B:110:0x031f, B:112:0x0325, B:114:0x032b, B:77:0x022a), top: B:121:0x0001 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() {
        /*
            Method dump skipped, instructions count: 828
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.bugly.proguard.RunnableC3968v.run():void");
    }

    /* renamed from: a */
    public final void m5884a(long j) {
        this.f18601p++;
        this.f18602q += j;
    }

    /* renamed from: b */
    public final void m5880b(long j) {
        this.f18603r += j;
    }

    /* renamed from: a */
    private static String m5881a(String str) {
        if (C3975z.m5828a(str)) {
            return str;
        }
        try {
            return String.format("%s?aid=%s", str, UUID.randomUUID().toString());
        } catch (Throwable th) {
            C3971x.m5870a(th);
            return str;
        }
    }
}

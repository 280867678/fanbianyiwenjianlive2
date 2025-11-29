package com.tencent.bugly.proguard;

import android.content.Context;
import com.tencent.bugly.BuglyStrategy;
import com.tencent.bugly.crashreport.common.info.C12213a;
import com.tencent.bugly.crashreport.common.strategy.C12216a;
import java.util.Map;
import java.util.UUID;

/* renamed from: com.tencent.bugly.proguard.v */
/* loaded from: classes5.dex */
public final class RunnableC12293v implements Runnable {

    /* renamed from: a */
    private int f41936a;

    /* renamed from: b */
    private int f41937b;

    /* renamed from: c */
    private final Context f41938c;

    /* renamed from: d */
    private final int f41939d;

    /* renamed from: e */
    private final byte[] f41940e;

    /* renamed from: f */
    private final C12213a f41941f;

    /* renamed from: g */
    private final C12216a f41942g;

    /* renamed from: h */
    private final C12287s f41943h;

    /* renamed from: i */
    private final C12289u f41944i;

    /* renamed from: j */
    private final int f41945j;

    /* renamed from: k */
    private final AbstractC12288t f41946k;

    /* renamed from: l */
    private final AbstractC12288t f41947l;

    /* renamed from: m */
    private String f41948m;

    /* renamed from: n */
    private final String f41949n;

    /* renamed from: o */
    private final Map<String, String> f41950o;

    /* renamed from: p */
    private int f41951p;

    /* renamed from: q */
    private long f41952q;

    /* renamed from: r */
    private long f41953r;

    /* renamed from: s */
    private boolean f41954s;

    /* renamed from: t */
    private boolean f41955t;

    public RunnableC12293v(Context context, int i, int i2, byte[] bArr, String str, String str2, AbstractC12288t tVar, boolean z, boolean z2) {
        this(context, i, i2, bArr, str, str2, tVar, z, 2, BuglyStrategy.C12196a.MAX_USERDATA_VALUE_LENGTH, z2, null);
    }

    public RunnableC12293v(Context context, int i, int i2, byte[] bArr, String str, String str2, AbstractC12288t tVar, boolean z, int i3, int i4, boolean z2, Map<String, String> map) {
        this.f41936a = 2;
        this.f41937b = BuglyStrategy.C12196a.MAX_USERDATA_VALUE_LENGTH;
        this.f41948m = null;
        this.f41951p = 0;
        this.f41952q = 0L;
        this.f41953r = 0L;
        this.f41954s = true;
        this.f41955t = false;
        this.f41938c = context;
        this.f41941f = C12213a.m30993a(context);
        this.f41940e = bArr;
        this.f41942g = C12216a.m30917a();
        this.f41943h = C12287s.m30628a(context);
        this.f41944i = C12289u.m30621a();
        this.f41945j = i;
        this.f41948m = str;
        this.f41949n = str2;
        this.f41946k = tVar;
        C12289u uVar = this.f41944i;
        this.f41947l = null;
        this.f41954s = z;
        this.f41939d = i2;
        if (i3 > 0) {
            this.f41936a = i3;
        }
        if (i4 > 0) {
            this.f41937b = i4;
        }
        this.f41955t = z2;
        this.f41950o = map;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m30587a(com.tencent.bugly.proguard.C12261aq r4, boolean r5, int r6, java.lang.String r7, int r8) {
        /*
            r3 = this;
            int r4 = r3.f41939d
            r0 = 630(0x276, float:8.83E-43)
            if (r4 == r0) goto L1a
            r0 = 640(0x280, float:8.97E-43)
            if (r4 == r0) goto L17
            r0 = 830(0x33e, float:1.163E-42)
            if (r4 == r0) goto L1a
            r0 = 840(0x348, float:1.177E-42)
            if (r4 == r0) goto L17
            java.lang.String r4 = java.lang.String.valueOf(r4)
            goto L1c
        L17:
            java.lang.String r4 = "userinfo"
            goto L1c
        L1a:
            java.lang.String r4 = "crash"
        L1c:
            r0 = 1
            r1 = 0
            if (r5 == 0) goto L2a
            java.lang.Object[] r6 = new java.lang.Object[r0]
            r6[r1] = r4
            java.lang.String r4 = "[Upload] Success: %s"
            com.tencent.bugly.proguard.C12296x.m30576a(r4, r6)
            goto L47
        L2a:
            r2 = 3
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r2[r1] = r6
            r2[r0] = r4
            r4 = 2
            r2[r4] = r7
            java.lang.String r4 = "[Upload] Failed to upload(%d) %s: %s"
            com.tencent.bugly.proguard.C12296x.m30569e(r4, r2)
            boolean r4 = r3.f41954s
            if (r4 == 0) goto L47
            com.tencent.bugly.proguard.u r4 = r3.f41944i
            r6 = 0
            r4.m30615a(r8, r6)
        L47:
            long r6 = r3.f41952q
            long r0 = r3.f41953r
            long r6 = r6 + r0
            r0 = 0
            int r4 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r4 <= 0) goto L67
            com.tencent.bugly.proguard.u r4 = r3.f41944i
            boolean r6 = r3.f41955t
            long r6 = r4.m30603a(r6)
            long r0 = r3.f41952q
            long r6 = r6 + r0
            long r0 = r3.f41953r
            long r6 = r6 + r0
            com.tencent.bugly.proguard.u r4 = r3.f41944i
            boolean r8 = r3.f41955t
            r4.m30614a(r6, r8)
        L67:
            com.tencent.bugly.proguard.t r4 = r3.f41946k
            if (r4 == 0) goto L74
            int r6 = r3.f41939d
            long r6 = r3.f41952q
            long r6 = r3.f41953r
            r4.mo30622a(r5)
        L74:
            com.tencent.bugly.proguard.t r4 = r3.f41947l
            if (r4 == 0) goto L81
            int r6 = r3.f41939d
            long r6 = r3.f41952q
            long r6 = r3.f41953r
            r4.mo30622a(r5)
        L81:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.bugly.proguard.RunnableC12293v.m30587a(com.tencent.bugly.proguard.aq, boolean, int, java.lang.String, int):void");
    }

    /* renamed from: a */
    private static boolean m30588a(C12261aq aqVar, C12213a aVar, C12216a aVar2) {
        if (aqVar == null) {
            C12296x.m30570d("resp == null!", new Object[0]);
            return false;
        } else if (aqVar.f41785a != 0) {
            C12296x.m30569e("resp result error %d", Byte.valueOf(aqVar.f41785a));
            return false;
        } else {
            try {
                if (!C12300z.m30532a(aqVar.f41788d) && !C12213a.m30989b().m30972i().equals(aqVar.f41788d)) {
                    C12283p.m30661a().m30654a(C12216a.f41490a, "gateway", aqVar.f41788d.getBytes("UTF-8"), (AbstractC12282o) null, true);
                    aVar.m30980d(aqVar.f41788d);
                }
                if (!C12300z.m30532a(aqVar.f41790f) && !C12213a.m30989b().m30971j().equals(aqVar.f41790f)) {
                    C12283p.m30661a().m30654a(C12216a.f41490a, "device", aqVar.f41790f.getBytes("UTF-8"), (AbstractC12282o) null, true);
                    aVar.m30978e(aqVar.f41790f);
                }
            } catch (Throwable th) {
                C12296x.m30575a(th);
            }
            aVar.f41443j = aqVar.f41789e;
            if (aqVar.f41786b == 510) {
                if (aqVar.f41787c == null) {
                    C12296x.m30569e("[Upload] Strategy data is null. Response cmd: %d", Integer.valueOf(aqVar.f41786b));
                    return false;
                }
                C12263as asVar = (C12263as) C12244a.m30775a(aqVar.f41787c, C12263as.class);
                if (asVar == null) {
                    C12296x.m30569e("[Upload] Failed to decode strategy from server. Response cmd: %d", Integer.valueOf(aqVar.f41786b));
                    return false;
                }
                aVar2.m30911a(asVar);
            }
            return true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:153:0x026c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0205 A[Catch: Throwable -> 0x0439, TryCatch #2 {Throwable -> 0x0439, blocks: (B:3:0x0007, B:5:0x0019, B:8:0x0027, B:11:0x002c, B:13:0x0040, B:15:0x0044, B:17:0x0048, B:20:0x004e, B:22:0x0056, B:24:0x0062, B:26:0x0088, B:27:0x008d, B:29:0x0092, B:31:0x00c2, B:33:0x00ce, B:35:0x00d4, B:37:0x00e0, B:39:0x00e8, B:41:0x00f4, B:43:0x0103, B:44:0x0107, B:46:0x010b, B:47:0x010f, B:48:0x0116, B:51:0x011e, B:53:0x0135, B:54:0x0142, B:56:0x0154, B:57:0x0159, B:60:0x018a, B:61:0x019f, B:65:0x01ab, B:68:0x01b2, B:71:0x01ba, B:73:0x01c4, B:75:0x01ca, B:76:0x01d2, B:78:0x01e0, B:79:0x01ec, B:80:0x01f9, B:83:0x0205, B:85:0x0231, B:86:0x0239, B:88:0x023f, B:89:0x0260, B:95:0x029d, B:97:0x02a8, B:98:0x02bd, B:100:0x02ff, B:104:0x031d, B:107:0x0347, B:109:0x0359, B:111:0x035c, B:112:0x0364, B:114:0x036a, B:115:0x0385, B:117:0x0391, B:119:0x0399, B:121:0x03a5, B:123:0x03ac, B:125:0x03b8, B:127:0x03c0, B:129:0x03cc, B:131:0x03d0, B:132:0x03d5, B:135:0x03e7, B:136:0x03ea, B:138:0x03fd, B:140:0x0409, B:142:0x0415, B:144:0x0421, B:146:0x042d), top: B:157:0x0007 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() {
        /*
            Method dump skipped, instructions count: 1092
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.bugly.proguard.RunnableC12293v.run():void");
    }

    /* renamed from: a */
    public final void m30589a(long j) {
        this.f41951p++;
        this.f41952q += j;
    }

    /* renamed from: b */
    public final void m30585b(long j) {
        this.f41953r += j;
    }

    /* renamed from: a */
    private static String m30586a(String str) {
        if (C12300z.m30532a(str)) {
            return str;
        }
        try {
            return String.format("%s?aid=%s", str, UUID.randomUUID().toString());
        } catch (Throwable th) {
            C12296x.m30575a(th);
            return str;
        }
    }
}

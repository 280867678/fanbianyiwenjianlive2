package tencent.p678v3;

import android.os.Environment;
import android.provider.Settings;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.util.UUID;
import tencent.p283ib.SpecificConfig;
import tencent.p461o3.AbstractApplicationC3661k;
import tencent.p468oa.C4098j;
import tencent.p583s1.outline;
import tencent.p704vt.Okio;
import tencent.p704vt.RealBufferedSink;
import tencent.p704vt.Sink;
import tencent.p762xp.AbstractC6839c;

/* renamed from: tencent.v3.a */
/* loaded from: classes.dex */
public class DeviceUtil {

    /* renamed from: a */
    public static final String f21697a = "a";

    static {
        new C4098j();
    }

    /* renamed from: a */
    public static void m2852a(String str) {
        String b = SpecificConfig.m8125b();
        String f = SpecificConfig.m8121f();
        String d = SpecificConfig.m8123d();
        if (m2849d(b) == null) {
            m2850c(str, new File(b));
        }
        if (m2849d(f) == null) {
            m2850c(str, new File(f));
        }
        if (m2849d(d) == null) {
            m2850c(str, new File(d));
        }
    }

    /* renamed from: b */
    public static String m2851b() {
        String str;
        AbstractApplicationC3661k kVar = AbstractApplicationC3661k.f15444c;
        String d = m2849d(SpecificConfig.m8125b());
        if (d != null) {
            m2852a(d);
        } else {
            d = m2849d(SpecificConfig.m8121f());
            if (d != null) {
                m2852a(d);
            } else {
                d = m2849d(SpecificConfig.m8123d());
                if (d != null) {
                    m2852a(d);
                } else {
                    d = m2849d(AbstractC6839c.f25583a + "/.device_sdd");
                    if (d == null) {
                        d = m2849d(AbstractC6839c.f25584b + "/.device_sdd");
                        if (d == null) {
                            d = null;
                        }
                    }
                    if (d != null) {
                        m2852a(d);
                    } else {
                        d = m2849d(Environment.getExternalStorageDirectory() + "/hex/.device_ljr");
                        if (d == null) {
                            d = m2849d(AbstractC6839c.f25584b + "/.device_ljr");
                            if (d == null) {
                                d = null;
                            }
                        }
                        if (d != null) {
                            m2852a(d);
                        } else {
                            d = null;
                        }
                    }
                }
            }
        }
        if (d == null) {
            try {
                str = Settings.Secure.getString(kVar.getApplicationContext().getContentResolver(), "android_id");
            } catch (Exception unused) {
                str = "";
            }
            if (str.isEmpty()) {
                str = UUID.randomUUID().toString().replace("-", "");
            }
            d = str.trim();
            m2852a(d);
        }
        Log.d(f21697a, "final read device ID " + d);
        return d;
    }

    /* renamed from: c */
    public static void m2850c(String str, File file) {
        Sink c;
        RealBufferedSink sVar;
        try {
            if (!file.getParentFile().exists()) {
                file.getParentFile().mkdirs();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            c = Okio.m2099c(file);
            sVar = new RealBufferedSink(c);
        } catch (IOException e2) {
            e2.printStackTrace();
        }
        try {
            sVar.mo2088b0(str);
            sVar.close();
            ((Okio.C5971a) c).f22810b.close();
            String str2 = f21697a;
            StringBuilder T = outline.m3646T("save account to ");
            T.append(file.getAbsolutePath());
            T.append(" account info ");
            T.append(str);
            Log.d(str2, T.toString());
        } catch (Throwable th) {
            try {
                sVar.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0034, code lost:
        if (r4 == null) goto L17;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0066 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static synchronized java.lang.String m2849d(java.lang.String r6) {
        /*
            java.lang.Class<tencent.v3.a> r0 = tencent.p678v3.DeviceUtil.class
            monitor-enter(r0)
            java.lang.String r1 = ""
            r2 = 0
            java.io.File r3 = new java.io.File     // Catch: java.lang.Throwable -> L2d java.io.IOException -> L2f
            r3.<init>(r6)     // Catch: java.lang.Throwable -> L2d java.io.IOException -> L2f
            tencent.qt.a r4 = tencent.p549qt.FileSystem.f18432a     // Catch: java.lang.Throwable -> L2d java.io.IOException -> L2f
            tencent.qt.a$a r4 = (tencent.p549qt.FileSystem.C4717a) r4     // Catch: java.lang.Throwable -> L2d java.io.IOException -> L2f
            tencent.vt.y r3 = r4.m4468d(r3)     // Catch: java.lang.Throwable -> L2d java.io.IOException -> L2f
            tencent.vt.t r4 = new tencent.vt.t     // Catch: java.lang.Throwable -> L2d java.io.IOException -> L2f
            r4.<init>(r3)     // Catch: java.lang.Throwable -> L2d java.io.IOException -> L2f
            tencent.vt.f r3 = r4.f22820a     // Catch: java.io.IOException -> L2b java.lang.Throwable -> L62
            tencent.vt.y r5 = r4.f22821b     // Catch: java.io.IOException -> L2b java.lang.Throwable -> L62
            r3.mo2086k(r5)     // Catch: java.io.IOException -> L2b java.lang.Throwable -> L62
            tencent.vt.f r3 = r4.f22820a     // Catch: java.io.IOException -> L2b java.lang.Throwable -> L62
            java.lang.String r1 = r3.m2121q0()     // Catch: java.io.IOException -> L2b java.lang.Throwable -> L62
        L25:
            r4.close()     // Catch: java.io.IOException -> L29 java.lang.Throwable -> L6f
            goto L3a
        L29:
            r3 = move-exception
            goto L37
        L2b:
            r3 = move-exception
            goto L31
        L2d:
            r6 = move-exception
            goto L64
        L2f:
            r3 = move-exception
            r4 = r2
        L31:
            r3.printStackTrace()     // Catch: java.lang.Throwable -> L62
            if (r4 == 0) goto L3a
            goto L25
        L37:
            r3.printStackTrace()     // Catch: java.lang.Throwable -> L6f
        L3a:
            java.lang.String r3 = tencent.p678v3.DeviceUtil.f21697a     // Catch: java.lang.Throwable -> L6f
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L6f
            r4.<init>()     // Catch: java.lang.Throwable -> L6f
            java.lang.String r5 = "read deviceId from "
            r4.append(r5)     // Catch: java.lang.Throwable -> L6f
            r4.append(r6)     // Catch: java.lang.Throwable -> L6f
            java.lang.String r6 = " result "
            r4.append(r6)     // Catch: java.lang.Throwable -> L6f
            r4.append(r1)     // Catch: java.lang.Throwable -> L6f
            java.lang.String r6 = r4.toString()     // Catch: java.lang.Throwable -> L6f
            android.util.Log.d(r3, r6)     // Catch: java.lang.Throwable -> L6f
            boolean r6 = r1.isEmpty()     // Catch: java.lang.Throwable -> L6f
            if (r6 == 0) goto L5f
            goto L60
        L5f:
            r2 = r1
        L60:
            monitor-exit(r0)
            return r2
        L62:
            r6 = move-exception
            r2 = r4
        L64:
            if (r2 == 0) goto L6e
            r2.close()     // Catch: java.io.IOException -> L6a java.lang.Throwable -> L6f
            goto L6e
        L6a:
            r1 = move-exception
            r1.printStackTrace()     // Catch: java.lang.Throwable -> L6f
        L6e:
            throw r6     // Catch: java.lang.Throwable -> L6f
        L6f:
            r6 = move-exception
            monitor-exit(r0)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p678v3.DeviceUtil.m2849d(java.lang.String):java.lang.String");
    }
}

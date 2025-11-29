package com.xiaomi.push;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.C17088m;
import com.xiaomi.push.service.C17219s;

/* renamed from: com.xiaomi.push.cw */
/* loaded from: classes2.dex */
public abstract class AbstractC16870cw extends C17088m.AbstractRunnableC17089a {

    /* renamed from: a */
    protected int f52936a;

    /* renamed from: b */
    protected Context f52937b;

    public AbstractC16870cw(Context context, int i) {
        this.f52936a = i;
        this.f52937b = context;
    }

    /* renamed from: a */
    public static void m21089a(Context context, C17030hn hnVar) {
        AbstractC16862co b = C16863cp.m21105a().m21103b();
        String a = b == null ? "" : b.mo21107a();
        if (!TextUtils.isEmpty(a) && !TextUtils.isEmpty(hnVar.m20258a())) {
            m21088a(context, hnVar, a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0096 A[Catch: all -> 0x00a6, TRY_LEAVE, TryCatch #1 {, blocks: (B:14:0x0056, B:16:0x005c, B:17:0x005f, B:18:0x0062, B:35:0x0082, B:37:0x0088, B:38:0x008b, B:39:0x008f, B:45:0x0096, B:47:0x009c, B:48:0x009f, B:49:0x00a5), top: B:57:0x0013 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void m21088a(android.content.Context r6, com.xiaomi.push.C17030hn r7, java.lang.String r8) {
        /*
            byte[] r7 = com.xiaomi.push.C17001gp.m20341a(r7)
            byte[] r7 = com.xiaomi.push.C16865cr.m21098b(r8, r7)
            if (r7 == 0) goto La9
            int r8 = r7.length
            if (r8 != 0) goto Lf
            goto La9
        Lf:
            java.lang.Object r8 = com.xiaomi.push.C16866cs.f52929a
            monitor-enter(r8)
            r0 = 0
            java.io.File r1 = new java.io.File     // Catch: java.lang.Throwable -> L76 java.io.IOException -> L7a
            java.io.File r2 = r6.getExternalFilesDir(r0)     // Catch: java.lang.Throwable -> L76 java.io.IOException -> L7a
            java.lang.String r3 = "push_cdata.lock"
            r1.<init>(r2, r3)     // Catch: java.lang.Throwable -> L76 java.io.IOException -> L7a
            com.xiaomi.push.C17083jk.m19618c(r1)     // Catch: java.lang.Throwable -> L76 java.io.IOException -> L7a
            java.io.RandomAccessFile r2 = new java.io.RandomAccessFile     // Catch: java.lang.Throwable -> L76 java.io.IOException -> L7a
            java.lang.String r3 = "rw"
            r2.<init>(r1, r3)     // Catch: java.lang.Throwable -> L76 java.io.IOException -> L7a
            java.nio.channels.FileChannel r1 = r2.getChannel()     // Catch: java.lang.Throwable -> L70 java.io.IOException -> L73
            java.nio.channels.FileLock r1 = r1.lock()     // Catch: java.lang.Throwable -> L70 java.io.IOException -> L73
            java.io.File r3 = new java.io.File     // Catch: java.lang.Throwable -> L6a java.io.IOException -> L6c
            java.io.File r6 = r6.getExternalFilesDir(r0)     // Catch: java.lang.Throwable -> L6a java.io.IOException -> L6c
            java.lang.String r4 = "push_cdata.data"
            r3.<init>(r6, r4)     // Catch: java.lang.Throwable -> L6a java.io.IOException -> L6c
            java.io.BufferedOutputStream r6 = new java.io.BufferedOutputStream     // Catch: java.lang.Throwable -> L6a java.io.IOException -> L6c
            java.io.FileOutputStream r4 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L6a java.io.IOException -> L6c
            r5 = 1
            r4.<init>(r3, r5)     // Catch: java.lang.Throwable -> L6a java.io.IOException -> L6c
            r6.<init>(r4)     // Catch: java.lang.Throwable -> L6a java.io.IOException -> L6c
            int r0 = r7.length     // Catch: java.lang.Throwable -> L66 java.io.IOException -> L68
            byte[] r0 = com.xiaomi.push.C16948f.m20587a(r0)     // Catch: java.lang.Throwable -> L66 java.io.IOException -> L68
            r6.write(r0)     // Catch: java.lang.Throwable -> L66 java.io.IOException -> L68
            r6.write(r7)     // Catch: java.lang.Throwable -> L66 java.io.IOException -> L68
            r6.flush()     // Catch: java.lang.Throwable -> L66 java.io.IOException -> L68
            if (r1 == 0) goto L5f
            boolean r7 = r1.isValid()     // Catch: java.lang.Throwable -> La6
            if (r7 == 0) goto L5f
            r1.release()     // Catch: java.io.IOException -> L5f java.lang.Throwable -> La6
        L5f:
            com.xiaomi.push.C17083jk.m19626a(r6)     // Catch: java.lang.Throwable -> La6
        L62:
            com.xiaomi.push.C17083jk.m19626a(r2)     // Catch: java.lang.Throwable -> La6
            goto L8f
        L66:
            r7 = move-exception
            goto L93
        L68:
            r7 = move-exception
            goto L6e
        L6a:
            r7 = move-exception
            goto L94
        L6c:
            r7 = move-exception
            r6 = r0
        L6e:
            r0 = r1
            goto L7d
        L70:
            r7 = move-exception
            r1 = r0
            goto L94
        L73:
            r7 = move-exception
            r6 = r0
            goto L7d
        L76:
            r7 = move-exception
            r1 = r0
            r2 = r1
            goto L94
        L7a:
            r7 = move-exception
            r6 = r0
            r2 = r6
        L7d:
            r7.printStackTrace()     // Catch: java.lang.Throwable -> L91
            if (r0 == 0) goto L8b
            boolean r7 = r0.isValid()     // Catch: java.lang.Throwable -> La6
            if (r7 == 0) goto L8b
            r0.release()     // Catch: java.io.IOException -> L8b java.lang.Throwable -> La6
        L8b:
            com.xiaomi.push.C17083jk.m19626a(r6)     // Catch: java.lang.Throwable -> La6
            goto L62
        L8f:
            monitor-exit(r8)     // Catch: java.lang.Throwable -> La6
            return
        L91:
            r7 = move-exception
            r1 = r0
        L93:
            r0 = r6
        L94:
            if (r1 == 0) goto L9f
            boolean r6 = r1.isValid()     // Catch: java.lang.Throwable -> La6
            if (r6 == 0) goto L9f
            r1.release()     // Catch: java.io.IOException -> L9f java.lang.Throwable -> La6
        L9f:
            com.xiaomi.push.C17083jk.m19626a(r0)     // Catch: java.lang.Throwable -> La6
            com.xiaomi.push.C17083jk.m19626a(r2)     // Catch: java.lang.Throwable -> La6
            throw r7     // Catch: java.lang.Throwable -> La6
        La6:
            r6 = move-exception
            monitor-exit(r8)     // Catch: java.lang.Throwable -> La6
            throw r6
        La9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.AbstractC16870cw.m21088a(android.content.Context, com.xiaomi.push.hn, java.lang.String):void");
    }

    /* renamed from: g */
    private String m21084g() {
        return "dc_job_result_time_" + mo19187a();
    }

    /* renamed from: h */
    private String m21083h() {
        return "dc_job_result_" + mo19187a();
    }

    /* renamed from: b */
    public abstract String mo21082b();

    /* renamed from: c */
    public abstract EnumC17024hh mo21081c();

    /* renamed from: d */
    protected boolean m21087d() {
        return C16865cr.m21101a(this.f52937b, String.valueOf(mo19187a()), this.f52936a);
    }

    /* renamed from: e */
    protected boolean m21086e() {
        return true;
    }

    /* renamed from: f */
    protected boolean m21085f() {
        return false;
    }

    @Override // java.lang.Runnable
    public void run() {
        String b = mo21082b();
        if (!TextUtils.isEmpty(b)) {
            if (m21087d()) {
                AbstractC16662c.m22023a("DC run job mutual: " + mo19187a());
                return;
            }
            AbstractC16862co b2 = C16863cp.m21105a().m21103b();
            String a = b2 == null ? "" : b2.mo21107a();
            if (!TextUtils.isEmpty(a) && m21086e()) {
                if (m21085f()) {
                    SharedPreferences sharedPreferences = this.f52937b.getSharedPreferences("mipush_extra", 0);
                    if (C16800as.m21354a(b).equals(sharedPreferences.getString(m21083h(), null))) {
                        long j = sharedPreferences.getLong(m21084g(), 0L);
                        int a2 = C17219s.m19098a(this.f52937b).m19101a(EnumC17027hk.DCJobUploadRepeatedInterval.m20262a(), 604800);
                        if ((System.currentTimeMillis() - j) / 1000 >= this.f52936a) {
                            if ((System.currentTimeMillis() - j) / 1000 < a2) {
                                b = "same_" + j;
                            }
                        } else {
                            return;
                        }
                    }
                }
                C17030hn hnVar = new C17030hn();
                hnVar.m20251a(b);
                hnVar.m20255a(System.currentTimeMillis());
                hnVar.m20254a(mo21081c());
                m21088a(this.f52937b, hnVar, a);
            }
        }
    }
}

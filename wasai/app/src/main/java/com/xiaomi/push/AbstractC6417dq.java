package com.xiaomi.push;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.C6302ai;
import com.xiaomi.push.service.C6665aq;

/* renamed from: com.xiaomi.push.dq */
/* loaded from: classes2.dex */
public abstract class AbstractC6417dq extends C6302ai.AbstractRunnableC6303a {

    /* renamed from: a */
    protected int f24275a;

    /* renamed from: a */
    protected Context f24276a;

    public AbstractC6417dq(Context context, int i) {
        this.f24275a = i;
        this.f24276a = context;
    }

    /* renamed from: a */
    public static void m2258a(Context context, C6552hn hnVar) {
        AbstractC6409di a = C6410dj.m2273a().m2274a();
        String a2 = a == null ? "" : a.mo2276a();
        if (!TextUtils.isEmpty(a2) && !TextUtils.isEmpty(hnVar.m1592a())) {
            m2257a(context, hnVar, a2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0096 A[Catch: all -> 0x00a6, TRY_LEAVE, TryCatch #1 {, blocks: (B:14:0x0056, B:16:0x005c, B:17:0x005f, B:18:0x0062, B:35:0x0082, B:37:0x0088, B:38:0x008b, B:39:0x008f, B:45:0x0096, B:47:0x009c, B:48:0x009f, B:49:0x00a5), top: B:57:0x0013 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void m2257a(android.content.Context r6, com.xiaomi.push.C6552hn r7, java.lang.String r8) {
        /*
            byte[] r7 = com.xiaomi.push.C6581ip.m1017a(r7)
            byte[] r7 = com.xiaomi.push.C6412dl.m2267b(r8, r7)
            if (r7 == 0) goto L_0x00a9
            int r8 = r7.length
            if (r8 != 0) goto L_0x000f
            goto L_0x00a9
        L_0x000f:
            java.lang.Object r8 = com.xiaomi.push.C6413dm.f24268a
            monitor-enter(r8)
            r0 = 0
            java.io.File r1 = new java.io.File     // Catch: all -> 0x0076, IOException -> 0x007a
            java.io.File r2 = r6.getExternalFilesDir(r0)     // Catch: all -> 0x0076, IOException -> 0x007a
            java.lang.String r3 = "push_cdata.lock"
            r1.<init>(r2, r3)     // Catch: all -> 0x0076, IOException -> 0x007a
            com.xiaomi.push.C6754y.m404a(r1)     // Catch: all -> 0x0076, IOException -> 0x007a
            java.io.RandomAccessFile r2 = new java.io.RandomAccessFile     // Catch: all -> 0x0076, IOException -> 0x007a
            java.lang.String r3 = "rw"
            r2.<init>(r1, r3)     // Catch: all -> 0x0076, IOException -> 0x007a
            java.nio.channels.FileChannel r1 = r2.getChannel()     // Catch: all -> 0x0070, IOException -> 0x0073
            java.nio.channels.FileLock r1 = r1.lock()     // Catch: all -> 0x0070, IOException -> 0x0073
            java.io.File r3 = new java.io.File     // Catch: all -> 0x006a, IOException -> 0x006c
            java.io.File r6 = r6.getExternalFilesDir(r0)     // Catch: all -> 0x006a, IOException -> 0x006c
            java.lang.String r4 = "push_cdata.data"
            r3.<init>(r6, r4)     // Catch: all -> 0x006a, IOException -> 0x006c
            java.io.BufferedOutputStream r6 = new java.io.BufferedOutputStream     // Catch: all -> 0x006a, IOException -> 0x006c
            java.io.FileOutputStream r4 = new java.io.FileOutputStream     // Catch: all -> 0x006a, IOException -> 0x006c
            r5 = 1
            r4.<init>(r3, r5)     // Catch: all -> 0x006a, IOException -> 0x006c
            r6.<init>(r4)     // Catch: all -> 0x006a, IOException -> 0x006c
            int r0 = r7.length     // Catch: all -> 0x0066, IOException -> 0x0068
            byte[] r0 = com.xiaomi.push.C6296ac.m2696a(r0)     // Catch: all -> 0x0066, IOException -> 0x0068
            r6.write(r0)     // Catch: all -> 0x0066, IOException -> 0x0068
            r6.write(r7)     // Catch: all -> 0x0066, IOException -> 0x0068
            r6.flush()     // Catch: all -> 0x0066, IOException -> 0x0068
            if (r1 == 0) goto L_0x005f
            boolean r7 = r1.isValid()     // Catch: all -> 0x00a6
            if (r7 == 0) goto L_0x005f
            r1.release()     // Catch: IOException -> 0x005f, all -> 0x00a6
        L_0x005f:
            com.xiaomi.push.C6754y.m407a(r6)     // Catch: all -> 0x00a6
        L_0x0062:
            com.xiaomi.push.C6754y.m407a(r2)     // Catch: all -> 0x00a6
            goto L_0x008f
        L_0x0066:
            r7 = move-exception
            goto L_0x0093
        L_0x0068:
            r7 = move-exception
            goto L_0x006e
        L_0x006a:
            r7 = move-exception
            goto L_0x0094
        L_0x006c:
            r7 = move-exception
            r6 = r0
        L_0x006e:
            r0 = r1
            goto L_0x007d
        L_0x0070:
            r7 = move-exception
            r1 = r0
            goto L_0x0094
        L_0x0073:
            r7 = move-exception
            r6 = r0
            goto L_0x007d
        L_0x0076:
            r7 = move-exception
            r1 = r0
            r2 = r1
            goto L_0x0094
        L_0x007a:
            r7 = move-exception
            r6 = r0
            r2 = r6
        L_0x007d:
            r7.printStackTrace()     // Catch: all -> 0x0091
            if (r0 == 0) goto L_0x008b
            boolean r7 = r0.isValid()     // Catch: all -> 0x00a6
            if (r7 == 0) goto L_0x008b
            r0.release()     // Catch: IOException -> 0x008b, all -> 0x00a6
        L_0x008b:
            com.xiaomi.push.C6754y.m407a(r6)     // Catch: all -> 0x00a6
            goto L_0x0062
        L_0x008f:
            monitor-exit(r8)     // Catch: all -> 0x00a6
            return
        L_0x0091:
            r7 = move-exception
            r1 = r0
        L_0x0093:
            r0 = r6
        L_0x0094:
            if (r1 == 0) goto L_0x009f
            boolean r6 = r1.isValid()     // Catch: all -> 0x00a6
            if (r6 == 0) goto L_0x009f
            r1.release()     // Catch: IOException -> 0x009f, all -> 0x00a6
        L_0x009f:
            com.xiaomi.push.C6754y.m407a(r0)     // Catch: all -> 0x00a6
            com.xiaomi.push.C6754y.m407a(r2)     // Catch: all -> 0x00a6
            throw r7     // Catch: all -> 0x00a6
        L_0x00a6:
            r6 = move-exception
            monitor-exit(r8)     // Catch: all -> 0x00a6
            throw r6
        L_0x00a9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.AbstractC6417dq.m2257a(android.content.Context, com.xiaomi.push.hn, java.lang.String):void");
    }

    /* renamed from: c */
    private String m2255c() {
        return "dc_job_result_time_" + mo26299a();
    }

    /* renamed from: d */
    private String m2253d() {
        return "dc_job_result_" + mo26299a();
    }

    @Override // com.xiaomi.push.C6302ai.AbstractRunnableC6303a
    /* renamed from: a */
    public abstract EnumC6546hh mo26299a();

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xiaomi.push.C6302ai.AbstractRunnableC6303a
    /* renamed from: a  reason: collision with other method in class */
    public boolean mo26299a() {
        return C6412dl.m2270a(this.f24276a, String.valueOf(mo26299a()), this.f24275a);
    }

    /* renamed from: b */
    public abstract String mo2252b();

    /* renamed from: b */
    protected boolean m2256b() {
        return true;
    }

    /* renamed from: c */
    protected boolean m2254c() {
        return false;
    }

    @Override // java.lang.Runnable
    public void run() {
        String b = mo2252b();
        if (!TextUtils.isEmpty(b)) {
            if (mo26299a()) {
                AbstractC6188c.m3173a("DC run job mutual: " + mo26299a());
                return;
            }
            AbstractC6409di a = C6410dj.m2273a().m2274a();
            String a2 = a == null ? "" : a.mo2276a();
            if (!TextUtils.isEmpty(a2) && m2256b()) {
                if (m2254c()) {
                    SharedPreferences sharedPreferences = this.f24276a.getSharedPreferences("mipush_extra", 0);
                    if (C6347bm.m2521a(b).equals(sharedPreferences.getString(m2253d(), null))) {
                        long j = sharedPreferences.getLong(m2255c(), 0L);
                        int a3 = C6665aq.m676a(this.f24276a).m679a(EnumC6549hk.DCJobUploadRepeatedInterval.m1596a(), 604800);
                        if ((System.currentTimeMillis() - j) / 1000 >= this.f24275a) {
                            if ((System.currentTimeMillis() - j) / 1000 < a3) {
                                b = "same_" + j;
                            }
                        } else {
                            return;
                        }
                    }
                }
                C6552hn hnVar = new C6552hn();
                hnVar.m1585a(b);
                hnVar.m1589a(System.currentTimeMillis());
                hnVar.m1588a(mo26299a());
                m2257a(this.f24276a, hnVar, a2);
            }
        }
    }
}

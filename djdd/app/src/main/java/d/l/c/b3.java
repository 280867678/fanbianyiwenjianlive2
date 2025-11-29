package d.l.c;

import android.content.Context;
import android.text.TextUtils;
import d.l.c.j;

/* loaded from: classes.dex */
public abstract class b3 extends j.a {

    /* renamed from: c  reason: collision with root package name */
    protected int f10078c;

    /* renamed from: d  reason: collision with root package name */
    protected Context f10079d;

    public b3(Context context, int i2) {
        this.f10078c = i2;
        this.f10079d = context;
    }

    public static void a(Context context, w6 w6Var) {
        o2 a2 = p2.a().m5873a();
        String a3 = a2 == null ? "" : a2.a();
        if (!TextUtils.isEmpty(a3) && !TextUtils.isEmpty(w6Var.a())) {
            a(context, w6Var, a3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0096 A[Catch: all -> 0x00a6, TRY_LEAVE, TryCatch #1 {, blocks: (B:14:0x0056, B:16:0x005c, B:17:0x005f, B:18:0x0062, B:35:0x0082, B:37:0x0088, B:38:0x008b, B:39:0x008f, B:45:0x0096, B:47:0x009c, B:48:0x009f, B:49:0x00a5), top: B:57:0x0013 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(android.content.Context r6, d.l.c.w6 r7, java.lang.String r8) {
        /*
            byte[] r7 = d.l.c.z7.a(r7)
            byte[] r7 = d.l.c.t2.b(r8, r7)
            if (r7 == 0) goto L_0x00a9
            int r8 = r7.length
            if (r8 != 0) goto L_0x000f
            goto L_0x00a9
        L_0x000f:
            java.lang.Object r8 = d.l.c.u2.f10909a
            monitor-enter(r8)
            r0 = 0
            java.io.File r1 = new java.io.File     // Catch: all -> 0x0076, IOException -> 0x007a
            java.io.File r2 = r6.getExternalFilesDir(r0)     // Catch: all -> 0x0076, IOException -> 0x007a
            java.lang.String r3 = "push_cdata.lock"
            r1.<init>(r2, r3)     // Catch: all -> 0x0076, IOException -> 0x007a
            d.l.c.m9.m5857a(r1)     // Catch: all -> 0x0076, IOException -> 0x007a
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
            byte[] r0 = d.l.c.d.a(r0)     // Catch: all -> 0x0066, IOException -> 0x0068
            r6.write(r0)     // Catch: all -> 0x0066, IOException -> 0x0068
            r6.write(r7)     // Catch: all -> 0x0066, IOException -> 0x0068
            r6.flush()     // Catch: all -> 0x0066, IOException -> 0x0068
            if (r1 == 0) goto L_0x005f
            boolean r7 = r1.isValid()     // Catch: all -> 0x00a6
            if (r7 == 0) goto L_0x005f
            r1.release()     // Catch: IOException -> 0x005f, all -> 0x00a6
        L_0x005f:
            d.l.c.m9.a(r6)     // Catch: all -> 0x00a6
        L_0x0062:
            d.l.c.m9.a(r2)     // Catch: all -> 0x00a6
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
            d.l.c.m9.a(r6)     // Catch: all -> 0x00a6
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
            d.l.c.m9.a(r0)     // Catch: all -> 0x00a6
            d.l.c.m9.a(r2)     // Catch: all -> 0x00a6
            throw r7     // Catch: all -> 0x00a6
        L_0x00a6:
            r6 = move-exception
            monitor-exit(r8)     // Catch: all -> 0x00a6
            throw r6
        L_0x00a9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: d.l.c.b3.a(android.content.Context, d.l.c.w6, java.lang.String):void");
    }

    @Override // d.l.c.j.a
    /* renamed from: a */
    public abstract q6 mo6002a();

    @Override // d.l.c.j.a
    /* renamed from: a  reason: collision with other method in class */
    public abstract String mo6002a();

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.l.c.j.a
    /* renamed from: a */
    public boolean mo6002a() {
        return h.a(this.f10079d, String.valueOf(mo6002a()), this.f10078c);
    }

    protected boolean b() {
        return true;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (mo6002a()) {
            o2 a2 = p2.a().m5873a();
            String a3 = a2 == null ? "" : a2.a();
            if (!TextUtils.isEmpty(a3) && b()) {
                String a4 = mo6002a();
                if (!TextUtils.isEmpty(a4)) {
                    w6 w6Var = new w6();
                    w6Var.a(a4);
                    w6Var.a(System.currentTimeMillis());
                    w6Var.a(mo6002a());
                    a(this.f10079d, w6Var, a3);
                }
            }
        }
    }
}

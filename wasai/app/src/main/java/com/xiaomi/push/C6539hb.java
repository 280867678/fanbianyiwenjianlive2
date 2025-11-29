package com.xiaomi.push;

import android.content.Context;
import android.content.SharedPreferences;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;

/* renamed from: com.xiaomi.push.hb */
/* loaded from: classes2.dex */
public class C6539hb {

    /* renamed from: a */
    private static boolean f24835a = false;

    /* renamed from: com.xiaomi.push.hb$a */
    /* loaded from: classes2.dex */
    static class RunnableC6540a implements Runnable {

        /* renamed from: a */
        private Context f24836a;

        /* renamed from: a */
        private AbstractC6543he f24837a;

        public RunnableC6540a(Context context, AbstractC6543he heVar) {
            this.f24837a = heVar;
            this.f24836a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            C6539hb.m1655c(this.f24836a, this.f24837a);
        }
    }

    /* renamed from: a */
    private static void m1660a(Context context) {
        File file = new File(context.getFilesDir() + "/tdReadTemp");
        if (!file.exists()) {
            file.mkdirs();
        }
    }

    /* renamed from: a */
    public static void m1659a(Context context, AbstractC6543he heVar) {
        C6302ai.m2687a(context).m2678a(new RunnableC6540a(context, heVar));
    }

    /* renamed from: a */
    private static void m1658a(Context context, AbstractC6543he heVar, File file, byte[] bArr) {
        Throwable th;
        Exception e;
        String str;
        int a;
        ArrayList arrayList = new ArrayList();
        byte[] bArr2 = new byte[4];
        BufferedInputStream bufferedInputStream = null;
        try {
            try {
                bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
                loop0: while (true) {
                    int i = 0;
                    int i2 = 0;
                    while (true) {
                        try {
                            int read = bufferedInputStream.read(bArr2);
                            if (read != -1) {
                                if (read == 4) {
                                    a = C6296ac.m2695a(bArr2);
                                    if (a < 1 || a > 10240) {
                                        break loop0;
                                    }
                                    byte[] bArr3 = new byte[a];
                                    int read2 = bufferedInputStream.read(bArr3);
                                    if (read2 != a) {
                                        str = "TinyData read from cache file failed cause buffer size not equal length. size:" + read2 + "__length:" + a;
                                        break loop0;
                                    }
                                    byte[] a2 = C6537h.m1667a(bArr, bArr3);
                                    if (!(a2 == null || a2.length == 0)) {
                                        C6548hj hjVar = new C6548hj();
                                        C6581ip.m1016a(hjVar, a2);
                                        hjVar.m1623a("item_size", String.valueOf(a2.length));
                                        arrayList.add(hjVar);
                                        i++;
                                        i2 += a2.length;
                                        if (i >= 8 || i2 >= 10240) {
                                        }
                                    }
                                    AbstractC6188c.m3163d("TinyData read from cache file failed cause decrypt fail");
                                } else {
                                    str = "TinyData read from cache file failed cause lengthBuffer error. size:" + read;
                                    break loop0;
                                }
                            } else {
                                break loop0;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            bufferedInputStream = bufferedInputStream;
                            AbstractC6188c.m3170a(e);
                            C6754y.m407a(bufferedInputStream);
                            return;
                        } catch (Throwable th2) {
                            th = th2;
                            C6754y.m407a(bufferedInputStream);
                            throw th;
                        }
                    }
                    C6541hc.m1653a(context, heVar, arrayList);
                    arrayList.clear();
                }
                str = "TinyData read from cache file failed cause lengthBuffer < 1 || too big. length:" + a;
                AbstractC6188c.m3163d(str);
                C6541hc.m1653a(context, heVar, arrayList);
                if (file != null && file.exists() && !file.delete()) {
                    AbstractC6188c.m3173a("TinyData delete reading temp file failed");
                }
                C6754y.m407a(bufferedInputStream);
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception e3) {
            e = e3;
        }
    }

    /* renamed from: b */
    private static void m1657b(Context context) {
        SharedPreferences.Editor edit = context.getSharedPreferences("mipush_extra", 4).edit();
        edit.putLong("last_tiny_data_upload_timestamp", System.currentTimeMillis() / 1000);
        edit.commit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c5  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m1655c(android.content.Context r7, com.xiaomi.push.AbstractC6543he r8) {
        /*
            boolean r0 = com.xiaomi.push.C6539hb.f24835a
            if (r0 != 0) goto L_0x00e7
            r0 = 1
            com.xiaomi.push.C6539hb.f24835a = r0
            java.io.File r0 = new java.io.File
            java.io.File r1 = r7.getFilesDir()
            java.lang.String r2 = "tiny_data.data"
            r0.<init>(r1, r2)
            boolean r1 = r0.exists()
            if (r1 != 0) goto L_0x001e
            java.lang.String r7 = "TinyData no ready file to get data."
            com.xiaomi.p446a.p447a.p448a.AbstractC6188c.m3173a(r7)
            return
        L_0x001e:
            m1660a(r7)
            byte[] r1 = com.xiaomi.push.service.C6700bn.m563a(r7)
            r2 = 0
            java.io.File r3 = new java.io.File     // Catch: all -> 0x007a, Exception -> 0x007d
            java.io.File r4 = r7.getFilesDir()     // Catch: all -> 0x007a, Exception -> 0x007d
            java.lang.String r5 = "tiny_data.lock"
            r3.<init>(r4, r5)     // Catch: all -> 0x007a, Exception -> 0x007d
            com.xiaomi.push.C6754y.m404a(r3)     // Catch: all -> 0x007a, Exception -> 0x007d
            java.io.RandomAccessFile r4 = new java.io.RandomAccessFile     // Catch: all -> 0x007a, Exception -> 0x007d
            java.lang.String r5 = "rw"
            r4.<init>(r3, r5)     // Catch: all -> 0x007a, Exception -> 0x007d
            java.nio.channels.FileChannel r3 = r4.getChannel()     // Catch: Exception -> 0x0078, all -> 0x00d2
            java.nio.channels.FileLock r2 = r3.lock()     // Catch: Exception -> 0x0078, all -> 0x00d2
            java.io.File r3 = new java.io.File     // Catch: Exception -> 0x0078, all -> 0x00d2
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: Exception -> 0x0078, all -> 0x00d2
            r5.<init>()     // Catch: Exception -> 0x0078, all -> 0x00d2
            java.io.File r6 = r7.getFilesDir()     // Catch: Exception -> 0x0078, all -> 0x00d2
            r5.append(r6)     // Catch: Exception -> 0x0078, all -> 0x00d2
            java.lang.String r6 = "/tdReadTemp"
            r5.append(r6)     // Catch: Exception -> 0x0078, all -> 0x00d2
            java.lang.String r6 = "/"
            r5.append(r6)     // Catch: Exception -> 0x0078, all -> 0x00d2
            java.lang.String r6 = "tiny_data.data"
            r5.append(r6)     // Catch: Exception -> 0x0078, all -> 0x00d2
            java.lang.String r5 = r5.toString()     // Catch: Exception -> 0x0078, all -> 0x00d2
            r3.<init>(r5)     // Catch: Exception -> 0x0078, all -> 0x00d2
            r0.renameTo(r3)     // Catch: Exception -> 0x0078, all -> 0x00d2
            if (r2 == 0) goto L_0x0092
            boolean r0 = r2.isValid()
            if (r0 == 0) goto L_0x0092
            r2.release()     // Catch: IOException -> 0x0076
            goto L_0x0092
        L_0x0076:
            r0 = move-exception
            goto L_0x008f
        L_0x0078:
            r0 = move-exception
            goto L_0x007f
        L_0x007a:
            r7 = move-exception
            r4 = r2
            goto L_0x00d3
        L_0x007d:
            r0 = move-exception
            r4 = r2
        L_0x007f:
            com.xiaomi.p446a.p447a.p448a.AbstractC6188c.m3170a(r0)     // Catch: all -> 0x00d2
            if (r2 == 0) goto L_0x0092
            boolean r0 = r2.isValid()
            if (r0 == 0) goto L_0x0092
            r2.release()     // Catch: IOException -> 0x008e
            goto L_0x0092
        L_0x008e:
            r0 = move-exception
        L_0x008f:
            com.xiaomi.p446a.p447a.p448a.AbstractC6188c.m3170a(r0)
        L_0x0092:
            com.xiaomi.push.C6754y.m407a(r4)
            java.io.File r0 = new java.io.File
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.io.File r3 = r7.getFilesDir()
            r2.append(r3)
            java.lang.String r3 = "/tdReadTemp"
            r2.append(r3)
            java.lang.String r3 = "/"
            r2.append(r3)
            java.lang.String r3 = "tiny_data.data"
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r0.<init>(r2)
            boolean r2 = r0.exists()
            if (r2 != 0) goto L_0x00c5
            java.lang.String r7 = "TinyData no ready file to get data."
            com.xiaomi.p446a.p447a.p448a.AbstractC6188c.m3173a(r7)
            return
        L_0x00c5:
            m1658a(r7, r8, r0, r1)
            r8 = 0
            com.xiaomi.push.C6538ha.m1661a(r8)
            m1657b(r7)
            com.xiaomi.push.C6539hb.f24835a = r8
            return
        L_0x00d2:
            r7 = move-exception
        L_0x00d3:
            if (r2 == 0) goto L_0x00e3
            boolean r8 = r2.isValid()
            if (r8 == 0) goto L_0x00e3
            r2.release()     // Catch: IOException -> 0x00df
            goto L_0x00e3
        L_0x00df:
            r8 = move-exception
            com.xiaomi.p446a.p447a.p448a.AbstractC6188c.m3170a(r8)
        L_0x00e3:
            com.xiaomi.push.C6754y.m407a(r4)
            throw r7
        L_0x00e7:
            java.lang.String r7 = "TinyData extractTinyData is running"
            com.xiaomi.p446a.p447a.p448a.AbstractC6188c.m3173a(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.C6539hb.m1655c(android.content.Context, com.xiaomi.push.he):void");
    }
}

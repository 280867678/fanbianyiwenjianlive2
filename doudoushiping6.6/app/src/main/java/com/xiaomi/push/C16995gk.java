package com.xiaomi.push;

import android.content.Context;
import android.content.SharedPreferences;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;

/* renamed from: com.xiaomi.push.gk */
/* loaded from: classes5.dex */
public class C16995gk {

    /* renamed from: a */
    private static boolean f53505a;

    /* renamed from: com.xiaomi.push.gk$a */
    /* loaded from: classes5.dex */
    static class RunnableC16996a implements Runnable {

        /* renamed from: a */
        private Context f53506a;

        /* renamed from: b */
        private AbstractC16999gn f53507b;

        public RunnableC16996a(Context context, AbstractC16999gn gnVar) {
            this.f53507b = gnVar;
            this.f53506a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            C16995gk.m20392c(this.f53506a, this.f53507b);
        }
    }

    /* renamed from: a */
    private static void m20397a(Context context) {
        File file = new File(context.getFilesDir() + "/tdReadTemp");
        if (!file.exists()) {
            file.mkdirs();
        }
    }

    /* renamed from: a */
    public static void m20396a(Context context, AbstractC16999gn gnVar) {
        C17088m.m19613a(context).m19607a(new RunnableC16996a(context, gnVar));
    }

    /* renamed from: a */
    private static void m20395a(Context context, AbstractC16999gn gnVar, File file, byte[] bArr) {
        Throwable th;
        BufferedInputStream bufferedInputStream;
        Exception e;
        String str;
        int a;
        ArrayList arrayList = new ArrayList();
        byte[] bArr2 = new byte[4];
        BufferedInputStream bufferedInputStream2 = null;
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
                                    a = C16948f.m20586a(bArr2);
                                    if (a < 1 || a > 10240) {
                                        break loop0;
                                    }
                                    byte[] bArr3 = new byte[a];
                                    int read2 = bufferedInputStream.read(bArr3);
                                    if (read2 != a) {
                                        str = "TinyData read from cache file failed cause buffer size not equal length. size:" + read2 + "__length:" + a;
                                        break loop0;
                                    }
                                    byte[] a2 = C16993gi.m20404a(bArr, bArr3);
                                    if (!(a2 == null || a2.length == 0)) {
                                        C17026hj hjVar = new C17026hj();
                                        C17001gp.m20340a(hjVar, a2);
                                        hjVar.m20289a("item_size", String.valueOf(a2.length));
                                        arrayList.add(hjVar);
                                        i++;
                                        i2 += a2.length;
                                        if (i >= 8 || i2 >= 10240) {
                                        }
                                    }
                                    AbstractC16662c.m22013d("TinyData read from cache file failed cause decrypt fail");
                                } else {
                                    str = "TinyData read from cache file failed cause lengthBuffer error. size:" + read;
                                    break loop0;
                                }
                            } else {
                                break loop0;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            bufferedInputStream2 = bufferedInputStream;
                            AbstractC16662c.m22020a(e);
                            C17083jk.m19626a(bufferedInputStream2);
                            return;
                        } catch (Throwable th2) {
                            th = th2;
                            C17083jk.m19626a(bufferedInputStream);
                            throw th;
                        }
                    }
                    C16997gl.m20390a(context, gnVar, arrayList);
                    arrayList.clear();
                }
                str = "TinyData read from cache file failed cause lengthBuffer < 1 || too big. length:" + a;
                AbstractC16662c.m22013d(str);
                C16997gl.m20390a(context, gnVar, arrayList);
                if (file != null && file.exists() && !file.delete()) {
                    AbstractC16662c.m22023a("TinyData delete reading temp file failed");
                }
                C17083jk.m19626a(bufferedInputStream);
            } catch (Throwable th3) {
                th = th3;
                bufferedInputStream = bufferedInputStream2;
            }
        } catch (Exception e3) {
            e = e3;
        }
    }

    /* renamed from: b */
    private static void m20394b(Context context) {
        SharedPreferences.Editor edit = context.getSharedPreferences("mipush_extra", 4).edit();
        edit.putLong("last_tiny_data_upload_timestamp", System.currentTimeMillis() / 1000);
        edit.commit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00bb  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m20392c(android.content.Context r11, com.xiaomi.push.AbstractC16999gn r12) {
        /*
            java.lang.String r0 = "/"
            java.lang.String r1 = "/tdReadTemp"
            boolean r2 = com.xiaomi.push.C16995gk.f53505a
            if (r2 != 0) goto Ldd
            r2 = 1
            com.xiaomi.push.C16995gk.f53505a = r2
            java.io.File r2 = new java.io.File
            java.io.File r3 = r11.getFilesDir()
            java.lang.String r4 = "tiny_data.data"
            r2.<init>(r3, r4)
            boolean r3 = r2.exists()
            java.lang.String r5 = "TinyData no ready file to get data."
            if (r3 != 0) goto L22
            com.xiaomi.p442a.p443a.p444a.AbstractC16662c.m22023a(r5)
            return
        L22:
            m20397a(r11)
            byte[] r3 = com.xiaomi.push.service.C17139ap.m19418a(r11)
            r6 = 0
            java.io.File r7 = new java.io.File     // Catch: java.lang.Throwable -> L78 java.lang.Exception -> L7b
            java.io.File r8 = r11.getFilesDir()     // Catch: java.lang.Throwable -> L78 java.lang.Exception -> L7b
            java.lang.String r9 = "tiny_data.lock"
            r7.<init>(r8, r9)     // Catch: java.lang.Throwable -> L78 java.lang.Exception -> L7b
            com.xiaomi.push.C17083jk.m19618c(r7)     // Catch: java.lang.Throwable -> L78 java.lang.Exception -> L7b
            java.io.RandomAccessFile r8 = new java.io.RandomAccessFile     // Catch: java.lang.Throwable -> L78 java.lang.Exception -> L7b
            java.lang.String r9 = "rw"
            r8.<init>(r7, r9)     // Catch: java.lang.Throwable -> L78 java.lang.Exception -> L7b
            java.nio.channels.FileChannel r7 = r8.getChannel()     // Catch: java.lang.Exception -> L76 java.lang.Throwable -> Lc8
            java.nio.channels.FileLock r6 = r7.lock()     // Catch: java.lang.Exception -> L76 java.lang.Throwable -> Lc8
            java.io.File r7 = new java.io.File     // Catch: java.lang.Exception -> L76 java.lang.Throwable -> Lc8
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L76 java.lang.Throwable -> Lc8
            r9.<init>()     // Catch: java.lang.Exception -> L76 java.lang.Throwable -> Lc8
            java.io.File r10 = r11.getFilesDir()     // Catch: java.lang.Exception -> L76 java.lang.Throwable -> Lc8
            r9.append(r10)     // Catch: java.lang.Exception -> L76 java.lang.Throwable -> Lc8
            r9.append(r1)     // Catch: java.lang.Exception -> L76 java.lang.Throwable -> Lc8
            r9.append(r0)     // Catch: java.lang.Exception -> L76 java.lang.Throwable -> Lc8
            r9.append(r4)     // Catch: java.lang.Exception -> L76 java.lang.Throwable -> Lc8
            java.lang.String r9 = r9.toString()     // Catch: java.lang.Exception -> L76 java.lang.Throwable -> Lc8
            r7.<init>(r9)     // Catch: java.lang.Exception -> L76 java.lang.Throwable -> Lc8
            r2.renameTo(r7)     // Catch: java.lang.Exception -> L76 java.lang.Throwable -> Lc8
            if (r6 == 0) goto L90
            boolean r2 = r6.isValid()
            if (r2 == 0) goto L90
            r6.release()     // Catch: java.io.IOException -> L74
            goto L90
        L74:
            r2 = move-exception
            goto L8d
        L76:
            r2 = move-exception
            goto L7d
        L78:
            r11 = move-exception
            r8 = r6
            goto Lc9
        L7b:
            r2 = move-exception
            r8 = r6
        L7d:
            com.xiaomi.p442a.p443a.p444a.AbstractC16662c.m22020a(r2)     // Catch: java.lang.Throwable -> Lc8
            if (r6 == 0) goto L90
            boolean r2 = r6.isValid()
            if (r2 == 0) goto L90
            r6.release()     // Catch: java.io.IOException -> L8c
            goto L90
        L8c:
            r2 = move-exception
        L8d:
            com.xiaomi.p442a.p443a.p444a.AbstractC16662c.m22020a(r2)
        L90:
            com.xiaomi.push.C17083jk.m19626a(r8)
            java.io.File r2 = new java.io.File
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.io.File r7 = r11.getFilesDir()
            r6.append(r7)
            r6.append(r1)
            r6.append(r0)
            r6.append(r4)
            java.lang.String r0 = r6.toString()
            r2.<init>(r0)
            boolean r0 = r2.exists()
            if (r0 != 0) goto Lbb
            com.xiaomi.p442a.p443a.p444a.AbstractC16662c.m22023a(r5)
            return
        Lbb:
            m20395a(r11, r12, r2, r3)
            r12 = 0
            com.xiaomi.push.C16994gj.m20399a(r12)
            m20394b(r11)
            com.xiaomi.push.C16995gk.f53505a = r12
            return
        Lc8:
            r11 = move-exception
        Lc9:
            if (r6 == 0) goto Ld9
            boolean r12 = r6.isValid()
            if (r12 == 0) goto Ld9
            r6.release()     // Catch: java.io.IOException -> Ld5
            goto Ld9
        Ld5:
            r12 = move-exception
            com.xiaomi.p442a.p443a.p444a.AbstractC16662c.m22020a(r12)
        Ld9:
            com.xiaomi.push.C17083jk.m19626a(r8)
            throw r11
        Ldd:
            java.lang.String r11 = "TinyData extractTinyData is running"
            com.xiaomi.p442a.p443a.p444a.AbstractC16662c.m22023a(r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.C16995gk.m20392c(android.content.Context, com.xiaomi.push.gn):void");
    }
}

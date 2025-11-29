package com.xiaomi.push.service;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.C6347bm;
import com.xiaomi.push.C6753x;
import com.xiaomi.push.C6754y;
import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.xiaomi.push.service.an */
/* loaded from: classes2.dex */
public class C6660an {

    /* renamed from: a */
    private static long f25865a;

    /* renamed from: com.xiaomi.push.service.an$a */
    /* loaded from: classes2.dex */
    public static class C6661a {

        /* renamed from: a */
        int f25866a;

        /* renamed from: a */
        byte[] f25867a;

        public C6661a(byte[] bArr, int i) {
            this.f25867a = bArr;
            this.f25866a = i;
        }
    }

    /* renamed from: com.xiaomi.push.service.an$b */
    /* loaded from: classes2.dex */
    public static class C6662b {

        /* renamed from: a */
        public long f25868a;

        /* renamed from: a */
        public Bitmap f25869a;

        public C6662b(Bitmap bitmap, long j) {
            this.f25869a = bitmap;
            this.f25868a = j;
        }
    }

    /* renamed from: a */
    private static int m719a(Context context, InputStream inputStream) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeStream(inputStream, null, options);
        if (options.outWidth == -1 || options.outHeight == -1) {
            AbstractC6188c.m3173a("decode dimension failed for bitmap.");
            return 1;
        }
        int round = Math.round((context.getResources().getDisplayMetrics().densityDpi / 160.0f) * 48.0f);
        if (options.outWidth <= round || options.outHeight <= round) {
            return 1;
        }
        return Math.min(options.outWidth / round, options.outHeight / round);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* renamed from: a */
    public static Bitmap m718a(Context context, String str) {
        Throwable th;
        InputStream inputStream;
        IOException e;
        InputStream inputStream2;
        Uri parse = Uri.parse(str);
        try {
            try {
                inputStream = context.getContentResolver().openInputStream(parse);
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e2) {
            e = e2;
            inputStream2 = null;
            inputStream = null;
        } catch (Throwable th3) {
            th = th3;
            context = 0;
            inputStream = null;
        }
        try {
            int a = m719a((Context) context, inputStream);
            inputStream2 = context.getContentResolver().openInputStream(parse);
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inSampleSize = a;
                Bitmap decodeStream = BitmapFactory.decodeStream(inputStream2, null, options);
                C6754y.m407a(inputStream2);
                C6754y.m407a(inputStream);
                return decodeStream;
            } catch (IOException e3) {
                e = e3;
                AbstractC6188c.m3170a(e);
                C6754y.m407a(inputStream2);
                C6754y.m407a(inputStream);
                return null;
            }
        } catch (IOException e4) {
            e = e4;
            inputStream2 = null;
        } catch (Throwable th4) {
            th = th4;
            context = 0;
            C6754y.m407a((Closeable) context);
            C6754y.m407a(inputStream);
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x00dd, code lost:
        if (r1 == null) goto L_0x00ff;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00df, code lost:
        r1.disconnect();
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00fc, code lost:
        if (r1 == null) goto L_0x00ff;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00ff, code lost:
        return null;
     */
    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0101: MOVE  (r0 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:61:0x0101 */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static com.xiaomi.push.service.C6660an.C6661a m715a(java.lang.String r10, boolean r11) {
        /*
            Method dump skipped, instructions count: 267
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.service.C6660an.m715a(java.lang.String, boolean):com.xiaomi.push.service.an$a");
    }

    /* renamed from: a */
    public static C6662b m717a(Context context, String str, boolean z) {
        Throwable th;
        Exception e;
        C6661a a;
        ByteArrayInputStream byteArrayInputStream = null;
        C6662b bVar = new C6662b(null, 0L);
        Bitmap b = m714b(context, str);
        try {
            if (b != null) {
                bVar.f25869a = b;
                return bVar;
            }
            try {
                a = m715a(str, z);
            } catch (Exception e2) {
                e = e2;
            }
            if (a == null) {
                C6754y.m407a((Closeable) null);
                return bVar;
            }
            bVar.f25868a = a.f25866a;
            byte[] bArr = a.f25867a;
            if (bArr != null) {
                if (z) {
                    ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(bArr);
                    try {
                        int a2 = m719a(context, byteArrayInputStream2);
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inSampleSize = a2;
                        bVar.f25869a = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
                        byteArrayInputStream = byteArrayInputStream2;
                    } catch (Exception e3) {
                        e = e3;
                        byteArrayInputStream = byteArrayInputStream2;
                        AbstractC6188c.m3170a(e);
                        C6754y.m407a(byteArrayInputStream);
                        return bVar;
                    } catch (Throwable th2) {
                        th = th2;
                        byteArrayInputStream = byteArrayInputStream2;
                        C6754y.m407a(byteArrayInputStream);
                        throw th;
                    }
                } else {
                    bVar.f25869a = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
                }
            }
            m716a(context, a.f25867a, str);
            C6754y.m407a(byteArrayInputStream);
            return bVar;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* renamed from: a */
    private static void m720a(Context context) {
        File file = new File(context.getCacheDir().getPath() + File.separator + "mipush_icon");
        if (file.exists()) {
            if (f25865a == 0) {
                f25865a = C6753x.m408a(file);
            }
            if (f25865a > 15728640) {
                try {
                    File[] listFiles = file.listFiles();
                    for (int i = 0; i < listFiles.length; i++) {
                        if (!listFiles[i].isDirectory() && Math.abs(System.currentTimeMillis() - listFiles[i].lastModified()) > 1209600) {
                            listFiles[i].delete();
                        }
                    }
                } catch (Exception e) {
                    AbstractC6188c.m3170a(e);
                }
                f25865a = 0L;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v10, types: [java.io.OutputStream, java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Unknown variable types count: 1 */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void m716a(android.content.Context r4, byte[] r5, java.lang.String r6) {
        /*
            if (r5 != 0) goto L_0x0008
            java.lang.String r4 = "cannot save small icon cause bitmap is null"
            com.xiaomi.p446a.p447a.p448a.AbstractC6188c.m3173a(r4)
            return
        L_0x0008:
            m720a(r4)
            java.io.File r0 = new java.io.File
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.io.File r2 = r4.getCacheDir()
            java.lang.String r2 = r2.getPath()
            r1.append(r2)
            java.lang.String r2 = java.io.File.separator
            r1.append(r2)
            java.lang.String r2 = "mipush_icon"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            boolean r1 = r0.exists()
            if (r1 != 0) goto L_0x0037
            r0.mkdirs()
        L_0x0037:
            java.io.File r1 = new java.io.File
            java.lang.String r6 = com.xiaomi.push.C6347bm.m2521a(r6)
            r1.<init>(r0, r6)
            r6 = 0
            boolean r0 = r1.exists()     // Catch: all -> 0x0066, Exception -> 0x0069
            if (r0 != 0) goto L_0x004a
            r1.createNewFile()     // Catch: all -> 0x0066, Exception -> 0x0069
        L_0x004a:
            java.io.FileOutputStream r0 = new java.io.FileOutputStream     // Catch: all -> 0x0066, Exception -> 0x0069
            r0.<init>(r1)     // Catch: all -> 0x0066, Exception -> 0x0069
            java.io.BufferedOutputStream r2 = new java.io.BufferedOutputStream     // Catch: Exception -> 0x0064, all -> 0x00ab
            r2.<init>(r0)     // Catch: Exception -> 0x0064, all -> 0x00ab
            r2.write(r5)     // Catch: all -> 0x005e, Exception -> 0x0061
            r2.flush()     // Catch: all -> 0x005e, Exception -> 0x0061
            com.xiaomi.push.C6754y.m407a(r2)
            goto L_0x0071
        L_0x005e:
            r4 = move-exception
            r6 = r2
            goto L_0x00ac
        L_0x0061:
            r5 = move-exception
            r6 = r2
            goto L_0x006b
        L_0x0064:
            r5 = move-exception
            goto L_0x006b
        L_0x0066:
            r4 = move-exception
            r0 = r6
            goto L_0x00ac
        L_0x0069:
            r5 = move-exception
            r0 = r6
        L_0x006b:
            com.xiaomi.p446a.p447a.p448a.AbstractC6188c.m3170a(r5)     // Catch: all -> 0x00ab
            com.xiaomi.push.C6754y.m407a(r6)
        L_0x0071:
            com.xiaomi.push.C6754y.m407a(r0)
            long r5 = com.xiaomi.push.service.C6660an.f25865a
            r2 = 0
            int r0 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r0 != 0) goto L_0x00aa
            java.io.File r5 = new java.io.File
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.io.File r4 = r4.getCacheDir()
            java.lang.String r4 = r4.getPath()
            r6.append(r4)
            java.lang.String r4 = java.io.File.separator
            r6.append(r4)
            java.lang.String r4 = "mipush_icon"
            r6.append(r4)
            java.lang.String r4 = r6.toString()
            r5.<init>(r4)
            long r4 = com.xiaomi.push.C6753x.m408a(r5)
            long r0 = r1.length()
            long r4 = r4 + r0
            com.xiaomi.push.service.C6660an.f25865a = r4
        L_0x00aa:
            return
        L_0x00ab:
            r4 = move-exception
        L_0x00ac:
            com.xiaomi.push.C6754y.m407a(r6)
            com.xiaomi.push.C6754y.m407a(r0)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.service.C6660an.m716a(android.content.Context, byte[], java.lang.String):void");
    }

    /* renamed from: b */
    private static Bitmap m714b(Context context, String str) {
        Throwable th;
        Exception e;
        FileInputStream fileInputStream;
        File file = new File(context.getCacheDir().getPath() + File.separator + "mipush_icon", C6347bm.m2521a(str));
        FileInputStream fileInputStream2 = null;
        Bitmap bitmap = null;
        fileInputStream2 = null;
        if (!file.exists()) {
            return null;
        }
        try {
            try {
                fileInputStream = new FileInputStream(file);
            } catch (Exception e2) {
                e = e2;
                bitmap = null;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            bitmap = BitmapFactory.decodeStream(fileInputStream);
            file.setLastModified(System.currentTimeMillis());
            C6754y.m407a(fileInputStream);
            return bitmap;
        } catch (Exception e3) {
            e = e3;
            fileInputStream2 = fileInputStream;
            AbstractC6188c.m3170a(e);
            C6754y.m407a(fileInputStream2);
            return bitmap;
        } catch (Throwable th3) {
            th = th3;
            fileInputStream2 = fileInputStream;
            C6754y.m407a(fileInputStream2);
            throw th;
        }
    }
}

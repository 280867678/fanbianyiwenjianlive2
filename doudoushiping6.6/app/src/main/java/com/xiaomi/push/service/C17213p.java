package com.xiaomi.push.service;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.C16800as;
import com.xiaomi.push.C17082jj;
import com.xiaomi.push.C17083jk;
import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.xiaomi.push.service.p */
/* loaded from: classes3.dex */
public class C17213p {

    /* renamed from: a */
    private static long f54786a;

    /* renamed from: com.xiaomi.push.service.p$a */
    /* loaded from: classes3.dex */
    public static class C17214a {

        /* renamed from: a */
        byte[] f54787a;

        /* renamed from: b */
        int f54788b;

        public C17214a(byte[] bArr, int i) {
            this.f54787a = bArr;
            this.f54788b = i;
        }
    }

    /* renamed from: com.xiaomi.push.service.p$b */
    /* loaded from: classes3.dex */
    public static class C17215b {

        /* renamed from: a */
        public Bitmap f54789a;

        /* renamed from: b */
        public long f54790b;

        public C17215b(Bitmap bitmap, long j) {
            this.f54789a = bitmap;
            this.f54790b = j;
        }
    }

    /* renamed from: a */
    private static int m19144a(Context context, InputStream inputStream) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeStream(inputStream, null, options);
        if (options.outWidth == -1 || options.outHeight == -1) {
            AbstractC16662c.m22023a("decode dimension failed for bitmap.");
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
    public static Bitmap m19143a(Context context, String str) {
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
            int a = m19144a((Context) context, inputStream);
            inputStream2 = context.getContentResolver().openInputStream(parse);
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inSampleSize = a;
                Bitmap decodeStream = BitmapFactory.decodeStream(inputStream2, null, options);
                C17083jk.m19626a(inputStream2);
                C17083jk.m19626a(inputStream);
                return decodeStream;
            } catch (IOException e3) {
                e = e3;
                AbstractC16662c.m22020a(e);
                C17083jk.m19626a(inputStream2);
                C17083jk.m19626a(inputStream);
                return null;
            }
        } catch (IOException e4) {
            e = e4;
            inputStream2 = null;
        } catch (Throwable th4) {
            th = th4;
            context = 0;
            C17083jk.m19626a((Closeable) context);
            C17083jk.m19626a(inputStream);
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x00dd, code lost:
        if (r1 == null) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00df, code lost:
        r1.disconnect();
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00fc, code lost:
        if (r1 == null) goto L59;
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
    private static com.xiaomi.push.service.C17213p.C17214a m19140a(java.lang.String r10, boolean r11) {
        /*
            Method dump skipped, instructions count: 269
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.service.C17213p.m19140a(java.lang.String, boolean):com.xiaomi.push.service.p$a");
    }

    /* renamed from: a */
    public static C17215b m19142a(Context context, String str, boolean z) {
        Throwable th;
        Exception e;
        C17214a a;
        ByteArrayInputStream byteArrayInputStream = null;
        C17215b bVar = new C17215b(null, 0L);
        Bitmap b = m19139b(context, str);
        try {
            if (b != null) {
                bVar.f54789a = b;
                return bVar;
            }
            try {
                a = m19140a(str, z);
            } catch (Exception e2) {
                e = e2;
            }
            if (a == null) {
                C17083jk.m19626a((Closeable) null);
                return bVar;
            }
            bVar.f54790b = a.f54788b;
            byte[] bArr = a.f54787a;
            if (bArr != null) {
                if (z) {
                    ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(bArr);
                    try {
                        int a2 = m19144a(context, byteArrayInputStream2);
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inSampleSize = a2;
                        bVar.f54789a = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
                        byteArrayInputStream = byteArrayInputStream2;
                    } catch (Exception e3) {
                        e = e3;
                        byteArrayInputStream = byteArrayInputStream2;
                        AbstractC16662c.m22020a(e);
                        C17083jk.m19626a(byteArrayInputStream);
                        return bVar;
                    } catch (Throwable th2) {
                        th = th2;
                        byteArrayInputStream = byteArrayInputStream2;
                        C17083jk.m19626a(byteArrayInputStream);
                        throw th;
                    }
                } else {
                    bVar.f54789a = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
                }
            }
            m19141a(context, a.f54787a, str);
            C17083jk.m19626a(byteArrayInputStream);
            return bVar;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* renamed from: a */
    private static void m19145a(Context context) {
        File file = new File(context.getCacheDir().getPath() + File.separator + "mipush_icon");
        if (file.exists()) {
            if (f54786a == 0) {
                f54786a = C17082jj.m19627a(file);
            }
            if (f54786a > 15728640) {
                try {
                    File[] listFiles = file.listFiles();
                    for (int i = 0; i < listFiles.length; i++) {
                        if (!listFiles[i].isDirectory() && Math.abs(System.currentTimeMillis() - listFiles[i].lastModified()) > 1209600) {
                            listFiles[i].delete();
                        }
                    }
                } catch (Exception e) {
                    AbstractC16662c.m22020a(e);
                }
                f54786a = 0L;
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
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void m19141a(android.content.Context r5, byte[] r6, java.lang.String r7) {
        /*
            if (r6 != 0) goto L8
            java.lang.String r5 = "cannot save small icon cause bitmap is null"
            com.xiaomi.p442a.p443a.p444a.AbstractC16662c.m22023a(r5)
            return
        L8:
            m19145a(r5)
            java.io.File r0 = new java.io.File
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.io.File r2 = r5.getCacheDir()
            java.lang.String r2 = r2.getPath()
            r1.append(r2)
            java.lang.String r2 = java.io.File.separator
            r1.append(r2)
            java.lang.String r2 = "mipush_icon"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            boolean r1 = r0.exists()
            if (r1 != 0) goto L37
            r0.mkdirs()
        L37:
            java.io.File r1 = new java.io.File
            java.lang.String r7 = com.xiaomi.push.C16800as.m21354a(r7)
            r1.<init>(r0, r7)
            r7 = 0
            boolean r0 = r1.exists()     // Catch: java.lang.Throwable -> L66 java.lang.Exception -> L69
            if (r0 != 0) goto L4a
            r1.createNewFile()     // Catch: java.lang.Throwable -> L66 java.lang.Exception -> L69
        L4a:
            java.io.FileOutputStream r0 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L66 java.lang.Exception -> L69
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L66 java.lang.Exception -> L69
            java.io.BufferedOutputStream r3 = new java.io.BufferedOutputStream     // Catch: java.lang.Exception -> L64 java.lang.Throwable -> La9
            r3.<init>(r0)     // Catch: java.lang.Exception -> L64 java.lang.Throwable -> La9
            r3.write(r6)     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
            r3.flush()     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
            com.xiaomi.push.C17083jk.m19626a(r3)
            goto L71
        L5e:
            r5 = move-exception
            r7 = r3
            goto Laa
        L61:
            r6 = move-exception
            r7 = r3
            goto L6b
        L64:
            r6 = move-exception
            goto L6b
        L66:
            r5 = move-exception
            r0 = r7
            goto Laa
        L69:
            r6 = move-exception
            r0 = r7
        L6b:
            com.xiaomi.p442a.p443a.p444a.AbstractC16662c.m22020a(r6)     // Catch: java.lang.Throwable -> La9
            com.xiaomi.push.C17083jk.m19626a(r7)
        L71:
            com.xiaomi.push.C17083jk.m19626a(r0)
            long r6 = com.xiaomi.push.service.C17213p.f54786a
            r3 = 0
            int r0 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r0 != 0) goto La8
            java.io.File r6 = new java.io.File
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.io.File r5 = r5.getCacheDir()
            java.lang.String r5 = r5.getPath()
            r7.append(r5)
            java.lang.String r5 = java.io.File.separator
            r7.append(r5)
            r7.append(r2)
            java.lang.String r5 = r7.toString()
            r6.<init>(r5)
            long r5 = com.xiaomi.push.C17082jj.m19627a(r6)
            long r0 = r1.length()
            long r5 = r5 + r0
            com.xiaomi.push.service.C17213p.f54786a = r5
        La8:
            return
        La9:
            r5 = move-exception
        Laa:
            com.xiaomi.push.C17083jk.m19626a(r7)
            com.xiaomi.push.C17083jk.m19626a(r0)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.service.C17213p.m19141a(android.content.Context, byte[], java.lang.String):void");
    }

    /* renamed from: b */
    private static Bitmap m19139b(Context context, String str) {
        Throwable th;
        Bitmap bitmap;
        Exception e;
        FileInputStream fileInputStream;
        File file = new File(context.getCacheDir().getPath() + File.separator + "mipush_icon", C16800as.m21354a(str));
        FileInputStream fileInputStream2 = null;
        Bitmap bitmap2 = null;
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
            bitmap2 = BitmapFactory.decodeStream(fileInputStream);
            file.setLastModified(System.currentTimeMillis());
            C17083jk.m19626a(fileInputStream);
            return bitmap2;
        } catch (Exception e3) {
            e = e3;
            bitmap = bitmap2;
            fileInputStream2 = fileInputStream;
            AbstractC16662c.m22020a(e);
            C17083jk.m19626a(fileInputStream2);
            return bitmap;
        } catch (Throwable th3) {
            th = th3;
            fileInputStream2 = fileInputStream;
            C17083jk.m19626a(fileInputStream2);
            throw th;
        }
    }
}

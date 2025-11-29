package com.bytedance.sdk.openadsdk.g;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.widget.ImageView;
import com.bytedance.sdk.openadsdk.b.d;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.utils.j;
import com.bytedance.sdk.openadsdk.utils.s;
import d.c.b.a.c;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.WeakHashMap;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: DiskImageCache.java */
/* loaded from: classes.dex */
public class a extends d.c.b.a.b.a {

    /* renamed from: b  reason: collision with root package name */
    private static String f3073b;

    /* renamed from: c  reason: collision with root package name */
    private WeakHashMap<String, String> f3074c = new WeakHashMap<>();

    /* renamed from: d  reason: collision with root package name */
    private final com.bytedance.sdk.openadsdk.b.a f3075d = new d();

    private a() {
    }

    public static a a() {
        return new a();
    }

    private static String b() {
        if (TextUtils.isEmpty(f3073b)) {
            File file = new File(c.a(n.a()), "diskImage");
            file.mkdirs();
            f3073b = file.getAbsolutePath();
        }
        return f3073b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0037, code lost:
        if (r3 == null) goto L_0x0041;
     */
    @Override // d.c.b.a.b.a, d.c.b.a.b.d.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.graphics.Bitmap a(java.lang.String r5) {
        /*
            r4 = this;
            android.graphics.Bitmap r0 = super.a(r5)
            if (r0 != 0) goto L_0x0041
            java.io.File r1 = new java.io.File
            java.lang.String r2 = b()
            r1.<init>(r2, r5)
            boolean r2 = r1.exists()
            if (r2 == 0) goto L_0x0041
            r2 = 0
            java.io.FileInputStream r3 = new java.io.FileInputStream     // Catch: all -> 0x002e
            r3.<init>(r1)     // Catch: all -> 0x002e
            java.io.FileDescriptor r1 = r3.getFD()     // Catch: all -> 0x002c
            android.graphics.Bitmap r0 = android.graphics.BitmapFactory.decodeFileDescriptor(r1, r2, r2)     // Catch: all -> 0x002c
            if (r0 == 0) goto L_0x0028
            super.a(r5, r0)     // Catch: all -> 0x002c
        L_0x0028:
            r3.close()     // Catch: IOException -> 0x0041
            goto L_0x0041
        L_0x002c:
            r5 = move-exception
            goto L_0x0030
        L_0x002e:
            r5 = move-exception
            r3 = r2
        L_0x0030:
            java.lang.String r1 = "DiskImageCache"
            java.lang.String r2 = "diskImageCache getBitmap error "
            com.bytedance.sdk.openadsdk.utils.s.c(r1, r2, r5)     // Catch: all -> 0x003a
            if (r3 == 0) goto L_0x0041
            goto L_0x0028
        L_0x003a:
            r5 = move-exception
            if (r3 == 0) goto L_0x0040
            r3.close()     // Catch: IOException -> 0x0040
        L_0x0040:
            throw r5
        L_0x0041:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.g.a.a(java.lang.String):android.graphics.Bitmap");
    }

    @Override // d.c.b.a.b.a, d.c.b.a.b.d.g
    public void a(String str, Bitmap bitmap) {
        Throwable th;
        if (bitmap != null) {
            super.a(str, bitmap);
            File file = new File(b(), str);
            if (!file.exists() || !file.isFile() || file.length() <= 0) {
                File file2 = new File(file + ".tmp");
                file2.delete();
                FileOutputStream fileOutputStream = null;
                try {
                    file2.createNewFile();
                    fileOutputStream = new FileOutputStream(file2);
                    try {
                        bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                        fileOutputStream.flush();
                        if (file2.exists() && file2.length() > 0) {
                            file2.renameTo(file);
                        }
                        this.f3075d.a(file);
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            s.c("DiskImageCache", "diskImageCache putBitmap error ", th);
                            file2.delete();
                            file.delete();
                            if (fileOutputStream == null) {
                                return;
                            }
                            fileOutputStream.close();
                        } catch (Throwable th3) {
                            if (fileOutputStream != null) {
                                try {
                                    fileOutputStream.close();
                                } catch (IOException unused) {
                                }
                            }
                            throw th3;
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
                try {
                    fileOutputStream.close();
                } catch (IOException unused2) {
                }
            }
        }
    }

    @Override // d.c.b.a.b.a, d.c.b.a.b.d.g
    public String a(String str, int i2, int i3, ImageView.ScaleType scaleType) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String str2 = this.f3074c.get(str);
        if (!TextUtils.isEmpty(str2)) {
            return str2;
        }
        String a2 = j.a(str);
        this.f3074c.put(str, a2);
        return a2;
    }
}

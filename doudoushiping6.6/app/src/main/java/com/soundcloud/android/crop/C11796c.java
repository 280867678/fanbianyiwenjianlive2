package com.soundcloud.android.crop;

import android.app.ProgressDialog;
import android.content.ContentResolver;
import android.content.Context;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.Handler;
import android.support.annotation.AbstractC0209ag;
import android.support.p014f.C0460a;
import com.soundcloud.android.crop.AbstractActivityC11800e;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

/* renamed from: com.soundcloud.android.crop.c */
/* loaded from: classes5.dex */
class C11796c {

    /* renamed from: a */
    private static final String f40060a = "file";

    /* renamed from: b */
    private static final String f40061b = "content";

    C11796c() {
    }

    /* renamed from: a */
    public static void m32793a(@AbstractC0209ag Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: a */
    public static int m32792a(File file) {
        if (file == null) {
            return 0;
        }
        try {
            int attributeInt = new ExifInterface(file.getAbsolutePath()).getAttributeInt(C0460a.f1921f, 0);
            if (attributeInt == 3) {
                return 180;
            }
            if (attributeInt != 6) {
                return attributeInt != 8 ? 0 : 270;
            }
            return 90;
        } catch (IOException e) {
            C11799d.m32786a("Error getting Exif data", e);
            return 0;
        }
    }

    /* renamed from: a */
    public static boolean m32791a(File file, File file2) {
        if (!(file == null || file2 == null)) {
            try {
                ExifInterface exifInterface = new ExifInterface(file.getAbsolutePath());
                ExifInterface exifInterface2 = new ExifInterface(file2.getAbsolutePath());
                exifInterface2.setAttribute(C0460a.f1921f, exifInterface.getAttribute(C0460a.f1921f));
                exifInterface2.saveAttributes();
                return true;
            } catch (IOException e) {
                C11799d.m32786a("Error copying Exif data", e);
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0072, code lost:
        if (r3 != null) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0079, code lost:
        if (r3 == null) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x007b, code lost:
        r3.close();
     */
    @android.support.annotation.AbstractC0209ag
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.io.File m32795a(android.content.Context r9, android.content.ContentResolver r10, android.net.Uri r11) {
        /*
            r0 = 0
            if (r11 != 0) goto L4
            return r0
        L4:
            java.lang.String r1 = r11.getScheme()
            java.lang.String r2 = "file"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L1a
            java.io.File r9 = new java.io.File
            java.lang.String r10 = r11.getPath()
            r9.<init>(r10)
            return r9
        L1a:
            java.lang.String r1 = r11.getScheme()
            java.lang.String r2 = "content"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L8f
            java.lang.String r1 = "_display_name"
            java.lang.String r2 = "_data"
            java.lang.String[] r5 = new java.lang.String[]{r2, r1}
            r6 = 0
            r7 = 0
            r8 = 0
            r3 = r10
            r4 = r11
            android.database.Cursor r3 = r3.query(r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L75 java.lang.SecurityException -> L78 java.lang.IllegalArgumentException -> L7f
            if (r3 == 0) goto L72
            boolean r4 = r3.moveToFirst()     // Catch: java.lang.Throwable -> L6c java.lang.SecurityException -> L6e java.lang.IllegalArgumentException -> L70
            if (r4 == 0) goto L72
            java.lang.String r4 = r11.toString()     // Catch: java.lang.Throwable -> L6c java.lang.SecurityException -> L6e java.lang.IllegalArgumentException -> L70
            java.lang.String r5 = "content://com.google.android.gallery3d"
            boolean r4 = r4.startsWith(r5)     // Catch: java.lang.Throwable -> L6c java.lang.SecurityException -> L6e java.lang.IllegalArgumentException -> L70
            if (r4 == 0) goto L50
            int r1 = r3.getColumnIndex(r1)     // Catch: java.lang.Throwable -> L6c java.lang.SecurityException -> L6e java.lang.IllegalArgumentException -> L70
            goto L54
        L50:
            int r1 = r3.getColumnIndex(r2)     // Catch: java.lang.Throwable -> L6c java.lang.SecurityException -> L6e java.lang.IllegalArgumentException -> L70
        L54:
            r2 = -1
            if (r1 == r2) goto L72
            java.lang.String r1 = r3.getString(r1)     // Catch: java.lang.Throwable -> L6c java.lang.SecurityException -> L6e java.lang.IllegalArgumentException -> L70
            boolean r2 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Throwable -> L6c java.lang.SecurityException -> L6e java.lang.IllegalArgumentException -> L70
            if (r2 != 0) goto L72
            java.io.File r2 = new java.io.File     // Catch: java.lang.Throwable -> L6c java.lang.SecurityException -> L6e java.lang.IllegalArgumentException -> L70
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L6c java.lang.SecurityException -> L6e java.lang.IllegalArgumentException -> L70
            if (r3 == 0) goto L6b
            r3.close()
        L6b:
            return r2
        L6c:
            r9 = move-exception
            goto L89
        L6e:
            goto L79
        L70:
            r0 = r3
            goto L7f
        L72:
            if (r3 == 0) goto L8f
            goto L7b
        L75:
            r9 = move-exception
            r3 = r0
            goto L89
        L78:
            r3 = r0
        L79:
            if (r3 == 0) goto L8f
        L7b:
            r3.close()
            goto L8f
        L7f:
            java.io.File r9 = m32790b(r9, r10, r11)     // Catch: java.lang.Throwable -> L75
            if (r0 == 0) goto L88
            r0.close()
        L88:
            return r9
        L89:
            if (r3 == 0) goto L8e
            r3.close()
        L8e:
            throw r9
        L8f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.soundcloud.android.crop.C11796c.m32795a(android.content.Context, android.content.ContentResolver, android.net.Uri):java.io.File");
    }

    /* renamed from: a */
    private static String m32796a(Context context) throws IOException {
        return File.createTempFile("image", "tmp", context.getCacheDir()).getAbsolutePath();
    }

    @AbstractC0209ag
    /* renamed from: b */
    private static File m32790b(Context context, ContentResolver contentResolver, Uri uri) {
        FileInputStream fileInputStream;
        FileOutputStream fileOutputStream;
        Throwable th;
        FileOutputStream fileOutputStream2 = null;
        if (uri == null) {
            return null;
        }
        try {
            fileInputStream = new FileInputStream(contentResolver.openFileDescriptor(uri, "r").getFileDescriptor());
            try {
                String a = m32796a(context);
                fileOutputStream = new FileOutputStream(a);
                try {
                    byte[] bArr = new byte[4096];
                    while (true) {
                        int read = fileInputStream.read(bArr);
                        if (read != -1) {
                            fileOutputStream.write(bArr, 0, read);
                        } else {
                            File file = new File(a);
                            m32793a(fileInputStream);
                            m32793a(fileOutputStream);
                            return file;
                        }
                    }
                } catch (IOException unused) {
                    m32793a(fileInputStream);
                    m32793a(fileOutputStream);
                    return null;
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream2 = fileOutputStream;
                    m32793a(fileInputStream);
                    m32793a(fileOutputStream2);
                    throw th;
                }
            } catch (IOException unused2) {
                fileOutputStream = null;
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (IOException unused3) {
            fileOutputStream = null;
            fileInputStream = null;
        } catch (Throwable th4) {
            th = th4;
            fileInputStream = null;
        }
    }

    /* renamed from: a */
    public static void m32794a(AbstractActivityC11800e eVar, String str, String str2, Runnable runnable, Handler handler) {
        new Thread(new RunnableC11797a(eVar, runnable, ProgressDialog.show(eVar, str, str2, true, false), handler)).start();
    }

    /* renamed from: com.soundcloud.android.crop.c$a */
    /* loaded from: classes5.dex */
    private static class RunnableC11797a extends AbstractActivityC11800e.C11801a implements Runnable {

        /* renamed from: a */
        private final AbstractActivityC11800e f40062a;

        /* renamed from: b */
        private final ProgressDialog f40063b;

        /* renamed from: c */
        private final Runnable f40064c;

        /* renamed from: d */
        private final Handler f40065d;

        /* renamed from: e */
        private final Runnable f40066e = new Runnable() { // from class: com.soundcloud.android.crop.c.a.1
            @Override // java.lang.Runnable
            public void run() {
                RunnableC11797a.this.f40062a.mo32785a(RunnableC11797a.this);
                if (RunnableC11797a.this.f40063b.getWindow() != null) {
                    RunnableC11797a.this.f40063b.dismiss();
                }
            }
        };

        public RunnableC11797a(AbstractActivityC11800e eVar, Runnable runnable, ProgressDialog progressDialog, Handler handler) {
            this.f40062a = eVar;
            this.f40063b = progressDialog;
            this.f40064c = runnable;
            this.f40062a.mo32784b(this);
            this.f40065d = handler;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f40064c.run();
            } finally {
                this.f40065d.post(this.f40066e);
            }
        }

        @Override // com.soundcloud.android.crop.AbstractActivityC11800e.C11801a, com.soundcloud.android.crop.AbstractActivityC11800e.AbstractC11802b
        /* renamed from: a */
        public void mo32783a(AbstractActivityC11800e eVar) {
            this.f40066e.run();
            this.f40065d.removeCallbacks(this.f40066e);
        }

        @Override // com.soundcloud.android.crop.AbstractActivityC11800e.C11801a, com.soundcloud.android.crop.AbstractActivityC11800e.AbstractC11802b
        /* renamed from: b */
        public void mo32782b(AbstractActivityC11800e eVar) {
            this.f40063b.hide();
        }

        @Override // com.soundcloud.android.crop.AbstractActivityC11800e.C11801a, com.soundcloud.android.crop.AbstractActivityC11800e.AbstractC11802b
        /* renamed from: c */
        public void mo32781c(AbstractActivityC11800e eVar) {
            this.f40063b.show();
        }
    }
}

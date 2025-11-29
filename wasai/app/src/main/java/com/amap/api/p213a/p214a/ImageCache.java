package com.amap.api.p213a.p214a;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Environment;
import android.os.StatFs;
import android.text.TextUtils;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.security.MessageDigest;
import java.util.HashMap;
import org.apache.mina.proxy.handlers.socks.SocksProxyConstants;

/* renamed from: com.amap.api.a.a.er */
/* loaded from: classes.dex */
public class ImageCache {

    /* renamed from: a */
    private static final Bitmap.CompressFormat f9460a = Bitmap.CompressFormat.PNG;

    /* renamed from: b */
    private C2141iq f9461b;

    /* renamed from: c */
    private C2038dz<String, Bitmap> f9462c;

    /* renamed from: d */
    private C2049a f9463d;

    /* renamed from: e */
    private final Object f9464e = new Object();

    /* renamed from: f */
    private boolean f9465f = true;

    /* renamed from: g */
    private HashMap<String, WeakReference<Bitmap>> f9466g;

    private ImageCache(C2049a aVar) {
        m15323b(aVar);
    }

    /* renamed from: a */
    public static ImageCache m15331a(C2049a aVar) {
        return new ImageCache(aVar);
    }

    /* renamed from: b */
    private void m15323b(C2049a aVar) {
        this.f9463d = aVar;
        if (this.f9463d.f9473f) {
            if (C2050es.m15306a()) {
                this.f9466g = new HashMap<>(64);
            }
            this.f9462c = new C2038dz<String, Bitmap>(this.f9463d.f9468a) { // from class: com.amap.api.a.a.er.1
                /* JADX INFO: Access modifiers changed from: protected */
                /* renamed from: a  reason: avoid collision after fix types in other method */
                public void mo15315a(boolean z, String str, Bitmap bitmap, Bitmap bitmap2) {
                    if (C2044en.m15380c() && ImageCache.this.f9466g != null && bitmap != null && !bitmap.isRecycled()) {
                        ImageCache.this.f9466g.put(str, new WeakReference(bitmap));
                    }
                }

                /* JADX INFO: Access modifiers changed from: protected */
                /* renamed from: a */
                public int mo15313b(String str, Bitmap bitmap) {
                    int a = ImageCache.m15332a(bitmap);
                    if (a == 0) {
                        return 1;
                    }
                    return a;
                }
            };
        }
        if (aVar.f9475h) {
            m15335a();
        }
    }

    /* renamed from: a */
    public void m15335a() {
        synchronized (this.f9464e) {
            if (this.f9461b == null || this.f9461b.m14471d()) {
                File file = this.f9463d.f9470c;
                if (this.f9463d.f9474g && file != null) {
                    try {
                        if (!file.exists()) {
                            file.mkdirs();
                        } else if (this.f9463d.f9476i) {
                            m15322b(file);
                            file.mkdir();
                        }
                    } catch (Throwable unused) {
                    }
                    if (m15329a(file) > this.f9463d.f9469b) {
                        this.f9461b = C2141iq.m14481a(file, 1, 1, this.f9463d.f9469b);
                    }
                }
            }
            this.f9465f = false;
            this.f9464e.notifyAll();
        }
    }

    /* renamed from: b */
    private void m15322b(File file) throws IOException {
        File[] listFiles = file.listFiles();
        if (listFiles != null) {
            for (File file2 : listFiles) {
                if (file2.isDirectory()) {
                    m15322b(file2);
                }
                if (!file2.delete()) {
                    throw new IOException("failed to delete file: " + file2);
                }
            }
            return;
        }
        throw new IOException("not a readable directory: " + file);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x004c, code lost:
        if (r1 != null) goto L_0x004e;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m15327a(java.lang.String r5, android.graphics.Bitmap r6) {
        /*
            r4 = this;
            if (r5 == 0) goto L_0x0061
            if (r6 == 0) goto L_0x0061
            boolean r0 = r6.isRecycled()
            if (r0 == 0) goto L_0x000b
            goto L_0x0061
        L_0x000b:
            com.amap.api.a.a.dz<java.lang.String, android.graphics.Bitmap> r0 = r4.f9462c
            if (r0 == 0) goto L_0x0012
            r0.m15522a(r5, r6)
        L_0x0012:
            java.lang.Object r0 = r4.f9464e
            monitor-enter(r0)
            com.amap.api.a.a.iq r1 = r4.f9461b     // Catch: all -> 0x005e
            if (r1 == 0) goto L_0x005c
            java.lang.String r5 = m15319c(r5)     // Catch: all -> 0x005e
            r1 = 0
            com.amap.api.a.a.iq r2 = r4.f9461b     // Catch: Throwable -> 0x0059
            com.amap.api.a.a.iq$b r2 = r2.m14479a(r5)     // Catch: Throwable -> 0x0059
            r3 = 0
            if (r2 != 0) goto L_0x0045
            com.amap.api.a.a.iq r2 = r4.f9461b     // Catch: Throwable -> 0x0059
            com.amap.api.a.a.iq$a r5 = r2.m14475b(r5)     // Catch: Throwable -> 0x0059
            if (r5 == 0) goto L_0x004c
            java.io.OutputStream r1 = r5.m14454a(r3)     // Catch: Throwable -> 0x0059
            com.amap.api.a.a.er$a r2 = r4.f9463d     // Catch: Throwable -> 0x0059
            android.graphics.Bitmap$CompressFormat r2 = r2.f9471d     // Catch: Throwable -> 0x0059
            com.amap.api.a.a.er$a r3 = r4.f9463d     // Catch: Throwable -> 0x0059
            int r3 = r3.f9472e     // Catch: Throwable -> 0x0059
            r6.compress(r2, r3, r1)     // Catch: Throwable -> 0x0059
            r5.m14455a()     // Catch: Throwable -> 0x0059
            r1.close()     // Catch: Throwable -> 0x0059
            goto L_0x004c
        L_0x0045:
            java.io.InputStream r5 = r2.m14449a(r3)     // Catch: Throwable -> 0x0059
            r5.close()     // Catch: Throwable -> 0x0059
        L_0x004c:
            if (r1 == 0) goto L_0x005c
        L_0x004e:
            r1.close()     // Catch: Throwable -> 0x005c
            goto L_0x005c
        L_0x0052:
            r5 = move-exception
            if (r1 == 0) goto L_0x0058
            r1.close()     // Catch: Throwable -> 0x0058
        L_0x0058:
            throw r5     // Catch: all -> 0x005e
        L_0x0059:
            if (r1 == 0) goto L_0x005c
            goto L_0x004e
        L_0x005c:
            monitor-exit(r0)     // Catch: all -> 0x005e
            return
        L_0x005e:
            r5 = move-exception
            monitor-exit(r0)     // Catch: all -> 0x005e
            throw r5
        L_0x0061:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.p213a.p214a.ImageCache.m15327a(java.lang.String, android.graphics.Bitmap):void");
    }

    /* renamed from: a */
    public Bitmap m15328a(String str) {
        Bitmap bitmap;
        C2038dz<String, Bitmap> dzVar;
        HashMap<String, WeakReference<Bitmap>> hashMap;
        WeakReference<Bitmap> weakReference;
        if (!C2044en.m15380c() || (hashMap = this.f9466g) == null || (weakReference = hashMap.get(str)) == null) {
            bitmap = null;
        } else {
            bitmap = weakReference.get();
            if (bitmap == null || bitmap.isRecycled()) {
                bitmap = null;
            }
            this.f9466g.remove(str);
        }
        if (bitmap == null && (dzVar = this.f9462c) != null) {
            bitmap = dzVar.m15523a((C2038dz<String, Bitmap>) str);
        }
        if (bitmap == null || bitmap.isRecycled()) {
            return null;
        }
        return bitmap;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:16:0x0035
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:90)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    /* renamed from: b */
    public android.graphics.Bitmap m15321b(java.lang.String r5) {
        /*
            r4 = this;
            java.lang.String r5 = m15319c(r5)
            java.lang.Object r0 = r4.f9464e
            monitor-enter(r0)
        L_0x0007:
            boolean r1 = r4.f9465f     // Catch: all -> 0x004c
            if (r1 == 0) goto L_0x0011
            java.lang.Object r1 = r4.f9464e     // Catch: Throwable -> 0x0007
            r1.wait()     // Catch: Throwable -> 0x0007
            goto L_0x0007
        L_0x0011:
            com.amap.api.a.a.iq r1 = r4.f9461b     // Catch: all -> 0x004c
            r2 = 0
            if (r1 == 0) goto L_0x004a
            com.amap.api.a.a.iq r1 = r4.f9461b     // Catch: Throwable -> 0x0046
            com.amap.api.a.a.iq$b r5 = r1.m14479a(r5)     // Catch: Throwable -> 0x0046
            if (r5 == 0) goto L_0x0037
            r1 = 0
            java.io.InputStream r5 = r5.m14449a(r1)     // Catch: Throwable -> 0x0046
            if (r5 == 0) goto L_0x0038
            r1 = r5
            java.io.FileInputStream r1 = (java.io.FileInputStream) r1     // Catch: Throwable -> 0x0047
            java.io.FileDescriptor r1 = r1.getFD()     // Catch: Throwable -> 0x0047
            r3 = 2147483647(0x7fffffff, float:NaN)
            android.graphics.Bitmap r1 = com.amap.api.p213a.p214a.AbstractImageResizer.m15366a(r1, r3, r3, r4)     // Catch: Throwable -> 0x0047
            r2 = r1
            goto L_0x0038
        L_0x0035:
            r1 = move-exception
            goto L_0x0040
        L_0x0037:
            r5 = r2
        L_0x0038:
            if (r5 == 0) goto L_0x004a
        L_0x003a:
            r5.close()     // Catch: Throwable -> 0x004a
            goto L_0x004a
        L_0x003e:
            r1 = move-exception
            r5 = r2
        L_0x0040:
            if (r5 == 0) goto L_0x0045
            r5.close()     // Catch: Throwable -> 0x0045
        L_0x0045:
            throw r1     // Catch: all -> 0x004c
        L_0x0046:
            r5 = r2
        L_0x0047:
            if (r5 == 0) goto L_0x004a
            goto L_0x003a
        L_0x004a:
            monitor-exit(r0)     // Catch: all -> 0x004c
            return r2
        L_0x004c:
            r5 = move-exception
            monitor-exit(r0)     // Catch: all -> 0x004c
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.p213a.p214a.ImageCache.m15321b(java.lang.String):android.graphics.Bitmap");
    }

    /* renamed from: b */
    public void m15324b() {
        HashMap<String, WeakReference<Bitmap>> hashMap;
        if (C2044en.m15380c() && (hashMap = this.f9466g) != null) {
            hashMap.clear();
        }
        C2038dz<String, Bitmap> dzVar = this.f9462c;
        if (dzVar != null) {
            dzVar.m15525a();
        }
        synchronized (this.f9464e) {
            this.f9465f = true;
            if (this.f9461b != null && !this.f9461b.m14471d()) {
                try {
                    this.f9461b.close();
                    m15322b(m15333a(MapFragmentDelegateImp.f10817a, this.f9463d.f9477j, null));
                } catch (Throwable unused) {
                }
                this.f9461b = null;
                m15335a();
            }
        }
    }

    /* renamed from: c */
    public void m15320c() {
        synchronized (this.f9464e) {
            if (this.f9461b != null) {
                try {
                    this.f9461b.m14468e();
                } catch (Throwable unused) {
                }
            }
        }
    }

    /* renamed from: a */
    public void m15326a(boolean z) {
        HashMap<String, WeakReference<Bitmap>> hashMap;
        if (C2044en.m15380c() && (hashMap = this.f9466g) != null) {
            hashMap.clear();
        }
        C2038dz<String, Bitmap> dzVar = this.f9462c;
        if (dzVar != null) {
            dzVar.m15525a();
        }
        synchronized (this.f9464e) {
            if (this.f9461b != null) {
                try {
                    if (!this.f9461b.m14471d()) {
                        if (z) {
                            this.f9461b.m14465f();
                        } else {
                            this.f9461b.close();
                        }
                        this.f9461b = null;
                    }
                } catch (Throwable unused) {
                }
            }
        }
    }

    /* compiled from: ImageCache.java */
    /* renamed from: com.amap.api.a.a.er$a */
    /* loaded from: classes.dex */
    public static class C2049a {

        /* renamed from: c */
        public File f9470c;

        /* renamed from: j */
        public String f9477j;

        /* renamed from: a */
        public int f9468a = 5242880;

        /* renamed from: b */
        public long f9469b = 10485760;

        /* renamed from: d */
        public Bitmap.CompressFormat f9471d = ImageCache.f9460a;

        /* renamed from: e */
        public int f9472e = 100;

        /* renamed from: f */
        public boolean f9473f = true;

        /* renamed from: g */
        public boolean f9474g = true;

        /* renamed from: h */
        public boolean f9475h = false;

        /* renamed from: i */
        public boolean f9476i = true;

        public C2049a(Context context, String str) {
            this.f9477j = null;
            this.f9477j = str;
            this.f9470c = ImageCache.m15333a(context, str, null);
        }

        public C2049a(Context context, String str, String str2) {
            this.f9477j = null;
            this.f9477j = str;
            this.f9470c = ImageCache.m15333a(context, str, str2);
        }

        /* renamed from: a */
        public void m15312a(int i) {
            this.f9468a = i;
        }

        /* renamed from: a */
        public void m15311a(long j) {
            if (j <= 0) {
                this.f9474g = false;
            }
            this.f9469b = j;
        }

        /* renamed from: a */
        public void m15310a(String str) {
            this.f9470c = new File(str);
        }

        /* renamed from: a */
        public void m15309a(boolean z) {
            this.f9473f = z;
        }

        /* renamed from: b */
        public void m15307b(boolean z) {
            this.f9474g = z;
        }

        /* renamed from: b */
        public void m15308b(String str) {
            this.f9470c = ImageCache.m15333a(MapFragmentDelegateImp.f10817a, this.f9477j, str);
        }
    }

    /* renamed from: a */
    public static File m15333a(Context context, String str, String str2) {
        String str3;
        File a = m15334a(context);
        if (("mounted".equals(Environment.getExternalStorageState()) || !m15318d()) && a != null) {
            str3 = a.getPath();
        } else {
            str3 = context.getCacheDir().getPath();
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str3);
        sb.append(File.separator);
        sb.append(str);
        if (!TextUtils.isEmpty(str2)) {
            sb.append(File.separator);
            sb.append(str2);
        }
        return new File(sb.toString());
    }

    /* renamed from: c */
    public static String m15319c(String str) {
        try {
            MessageDigest instance = MessageDigest.getInstance("MD5");
            instance.update(str.getBytes("utf-8"));
            return m15325a(instance.digest());
        } catch (Throwable unused) {
            return String.valueOf(str.hashCode());
        }
    }

    /* renamed from: a */
    private static String m15325a(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bArr) {
            String hexString = Integer.toHexString(b & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD);
            if (hexString.length() == 1) {
                sb.append('0');
            }
            sb.append(hexString);
        }
        return sb.toString();
    }

    /* renamed from: a */
    public static int m15332a(Bitmap bitmap) {
        if (C2044en.m15378d()) {
            return bitmap.getByteCount();
        }
        return bitmap.getRowBytes() * bitmap.getHeight();
    }

    /* renamed from: d */
    public static boolean m15318d() {
        if (C2044en.m15394b()) {
            return Environment.isExternalStorageRemovable();
        }
        return true;
    }

    /* renamed from: a */
    public static File m15334a(Context context) {
        try {
            if (C2044en.m15448a()) {
                return context.getExternalCacheDir();
            }
            return new File(Environment.getExternalStorageDirectory().getPath() + ("/Android/data/" + context.getPackageName() + "/cache/"));
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public static long m15329a(File file) {
        if (C2044en.m15394b()) {
            return file.getUsableSpace();
        }
        StatFs statFs = new StatFs(file.getPath());
        return statFs.getBlockSize() * statFs.getAvailableBlocks();
    }
}

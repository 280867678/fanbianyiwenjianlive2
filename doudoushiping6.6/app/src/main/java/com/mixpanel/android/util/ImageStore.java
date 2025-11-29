package com.mixpanel.android.util;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Base64;
import android.util.LruCache;
import com.mixpanel.android.mpmetrics.C8368i;
import com.mixpanel.android.util.RemoteService;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes3.dex */
public class ImageStore {

    /* renamed from: e */
    private static LruCache<String, Bitmap> f27228e = null;

    /* renamed from: f */
    private static final String f27229f = "MixpanelAPI.Images.";

    /* renamed from: g */
    private static final int f27230g = 10000000;

    /* renamed from: h */
    private static final String f27231h = "MP_IMG_";

    /* renamed from: i */
    private static final String f27232i = "MixpanelAPI.ImageStore";

    /* renamed from: a */
    private final File f27233a;

    /* renamed from: b */
    private final RemoteService f27234b;

    /* renamed from: c */
    private final MessageDigest f27235c;

    /* renamed from: d */
    private final C8368i f27236d;

    /* loaded from: classes3.dex */
    public static class CantGetImageException extends Exception {
        public CantGetImageException(String str) {
            super(str);
        }

        public CantGetImageException(String str, Throwable th) {
            super(str, th);
        }
    }

    public ImageStore(Context context, String str) {
        this(context, f27229f + str, new C8430c());
    }

    public ImageStore(Context context, String str, RemoteService remoteService) {
        MessageDigest messageDigest;
        this.f27233a = context.getDir(str, 0);
        this.f27234b = remoteService;
        this.f27236d = C8368i.m42788a(context);
        try {
            messageDigest = MessageDigest.getInstance("SHA1");
        } catch (NoSuchAlgorithmException unused) {
            C8435f.m42387d(f27232i, "Images won't be stored because this platform doesn't supply a SHA1 hash function");
            messageDigest = null;
        }
        this.f27235c = messageDigest;
        if (f27228e == null) {
            synchronized (ImageStore.class) {
                if (f27228e == null) {
                    f27228e = new LruCache<String, Bitmap>(((int) (Runtime.getRuntime().maxMemory() / 1024)) / this.f27236d.m42790I()) { // from class: com.mixpanel.android.util.ImageStore.1
                        /* JADX INFO: Access modifiers changed from: protected */
                        /* renamed from: a */
                        public int sizeOf(String str2, Bitmap bitmap) {
                            return (bitmap.getRowBytes() * bitmap.getHeight()) / 1024;
                        }
                    };
                }
            }
        }
    }

    /* renamed from: a */
    public File m42423a(String str) throws CantGetImageException {
        Throwable th;
        FileNotFoundException e;
        IOException e2;
        FileOutputStream fileOutputStream;
        File f = m42415f(str);
        if (f == null || !f.exists()) {
            try {
                FileOutputStream fileOutputStream2 = null;
                byte[] a = this.f27234b.mo42399a(str, null, this.f27236d.m42792G());
                if (!(a == null || f == null)) {
                    try {
                        if (a.length < f27230g) {
                            try {
                                fileOutputStream = new FileOutputStream(f);
                            } catch (FileNotFoundException e3) {
                                e = e3;
                            } catch (IOException e4) {
                                e2 = e4;
                            }
                            try {
                                fileOutputStream.write(a);
                                try {
                                    fileOutputStream.close();
                                } catch (IOException e5) {
                                    C8435f.m42386d(f27232i, "Problem closing output file", e5);
                                }
                            } catch (FileNotFoundException e6) {
                                e = e6;
                                throw new CantGetImageException("It appears that ImageStore is misconfigured, or disk storage is unavailable- can't write to bitmap directory", e);
                            } catch (IOException e7) {
                                e2 = e7;
                                throw new CantGetImageException("Can't store bitmap", e2);
                            } catch (Throwable th2) {
                                th = th2;
                                fileOutputStream2 = fileOutputStream;
                                if (fileOutputStream2 != null) {
                                    try {
                                        fileOutputStream2.close();
                                    } catch (IOException e8) {
                                        C8435f.m42386d(f27232i, "Problem closing output file", e8);
                                    }
                                }
                                throw th;
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                }
            } catch (RemoteService.ServiceUnavailableException e9) {
                throw new CantGetImageException("Couldn't download image due to service availability", e9);
            } catch (IOException e10) {
                throw new CantGetImageException("Can't download bitmap", e10);
            }
        }
        return f;
    }

    /* renamed from: b */
    public Bitmap m42420b(String str) throws CantGetImageException {
        Bitmap d = m42417d(str);
        if (d != null) {
            return d;
        }
        Bitmap a = m42424a(m42423a(str));
        m42422a(str, a);
        return a;
    }

    /* renamed from: a */
    private static Bitmap m42424a(File file) throws CantGetImageException {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(file.getAbsolutePath(), options);
        if (options.outHeight * options.outWidth * 4.0f <= m42419c()) {
            Bitmap decodeFile = BitmapFactory.decodeFile(file.getAbsolutePath());
            if (decodeFile != null) {
                return decodeFile;
            }
            file.delete();
            throw new CantGetImageException("Bitmap on disk can't be opened or was corrupt");
        }
        throw new CantGetImageException("Do not have enough memory for the image");
    }

    /* renamed from: c */
    private static float m42419c() {
        Runtime runtime = Runtime.getRuntime();
        return ((float) runtime.maxMemory()) - ((float) (runtime.totalMemory() - runtime.freeMemory()));
    }

    /* renamed from: a */
    public void m42425a() {
        File[] listFiles;
        for (File file : this.f27233a.listFiles()) {
            if (file.getName().startsWith(f27231h)) {
                file.delete();
            }
        }
        m42421b();
    }

    /* renamed from: c */
    public void m42418c(String str) {
        File f = m42415f(str);
        if (f != null) {
            f.delete();
            m42416e(str);
        }
    }

    /* renamed from: f */
    private File m42415f(String str) {
        MessageDigest messageDigest = this.f27235c;
        if (messageDigest == null) {
            return null;
        }
        byte[] digest = messageDigest.digest(str.getBytes());
        return new File(this.f27233a, f27231h + Base64.encodeToString(digest, 10));
    }

    /* renamed from: a */
    public static void m42422a(String str, Bitmap bitmap) {
        if (m42417d(str) == null) {
            synchronized (f27228e) {
                f27228e.put(str, bitmap);
            }
        }
    }

    /* renamed from: d */
    public static Bitmap m42417d(String str) {
        Bitmap bitmap;
        synchronized (f27228e) {
            bitmap = f27228e.get(str);
        }
        return bitmap;
    }

    /* renamed from: e */
    public static void m42416e(String str) {
        synchronized (f27228e) {
            f27228e.remove(str);
        }
    }

    /* renamed from: b */
    public static void m42421b() {
        synchronized (f27228e) {
            f27228e.evictAll();
        }
    }
}

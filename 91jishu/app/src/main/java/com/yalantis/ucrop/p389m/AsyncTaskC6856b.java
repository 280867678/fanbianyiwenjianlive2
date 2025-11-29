package com.yalantis.ucrop.p389m;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.content.C0464b;
import com.yalantis.ucrop.p387k.AbstractC6847b;
import com.yalantis.ucrop.p388l.C6853c;
import com.yalantis.ucrop.p390n.C6858a;
import com.yalantis.ucrop.p390n.C6862e;
import java.io.Closeable;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Objects;
import p446h.C7292a0;
import p446h.C7308c0;
import p446h.C7320e0;
import p460i.AbstractC7588h;
import p460i.AbstractC7610z;
import p460i.C7597p;

/* renamed from: com.yalantis.ucrop.m.b */
/* loaded from: classes.dex */
public class AsyncTaskC6856b extends AsyncTask<Void, Void, C6857a> {

    /* renamed from: a */
    private final Context f28506a;

    /* renamed from: b */
    private Uri f28507b;

    /* renamed from: c */
    private Uri f28508c;

    /* renamed from: d */
    private final int f28509d;

    /* renamed from: e */
    private final int f28510e;

    /* renamed from: f */
    private final AbstractC6847b f28511f;

    /* renamed from: com.yalantis.ucrop.m.b$a */
    /* loaded from: classes.dex */
    public static class C6857a {

        /* renamed from: a */
        Bitmap f28512a;

        /* renamed from: b */
        C6853c f28513b;

        /* renamed from: c */
        Exception f28514c;

        public C6857a(Bitmap bitmap, C6853c c6853c) {
            this.f28512a = bitmap;
            this.f28513b = c6853c;
        }

        public C6857a(Exception exc) {
            this.f28514c = exc;
        }
    }

    public AsyncTaskC6856b(Context context, Uri uri, Uri uri2, int i, int i2, AbstractC6847b abstractC6847b) {
        this.f28506a = context;
        this.f28507b = uri;
        this.f28508c = uri2;
        this.f28509d = i;
        this.f28510e = i2;
        this.f28511f = abstractC6847b;
    }

    /* renamed from: a */
    private void m2689a(Uri uri, Uri uri2) {
        InputStream inputStream;
        Log.d("BitmapWorkerTask", "copyFile");
        Objects.requireNonNull(uri2, "Output Uri is null - cannot copy image");
        FileOutputStream fileOutputStream = null;
        try {
            inputStream = this.f28506a.getContentResolver().openInputStream(uri);
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(new File(uri2.getPath()));
                try {
                    if (inputStream == null) {
                        throw new NullPointerException("InputStream for given input Uri is null");
                    }
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int read = inputStream.read(bArr);
                        if (read <= 0) {
                            C6858a.m2681c(fileOutputStream2);
                            C6858a.m2681c(inputStream);
                            this.f28507b = this.f28508c;
                            return;
                        }
                        fileOutputStream2.write(bArr, 0, read);
                    }
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = fileOutputStream2;
                    C6858a.m2681c(fileOutputStream);
                    C6858a.m2681c(inputStream);
                    this.f28507b = this.f28508c;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            inputStream = null;
        }
    }

    /* renamed from: c */
    private void m2687c(Uri uri, Uri uri2) {
        Closeable closeable;
        C7320e0 c7320e0;
        Log.d("BitmapWorkerTask", "downloadFile");
        Objects.requireNonNull(uri2, "Output Uri is null - cannot download image");
        C7292a0 c7292a0 = new C7292a0();
        AbstractC7588h abstractC7588h = null;
        try {
            C7320e0 mo1337U = c7292a0.mo1622a(new C7308c0.C7309a().m1654i(uri.toString()).m1662a()).mo1337U();
            try {
                AbstractC7588h source = mo1337U.m1604b().source();
                try {
                    OutputStream openOutputStream = this.f28506a.getContentResolver().openOutputStream(uri2);
                    if (openOutputStream == null) {
                        throw new NullPointerException("OutputStream for given output Uri is null");
                    }
                    AbstractC7610z m565g = C7597p.m565g(openOutputStream);
                    source.mo512v(m565g);
                    C6858a.m2681c(source);
                    C6858a.m2681c(m565g);
                    C6858a.m2681c(mo1337U.m1604b());
                    c7292a0.m1757o().m828a();
                    this.f28507b = this.f28508c;
                } catch (Throwable th) {
                    th = th;
                    c7320e0 = mo1337U;
                    closeable = null;
                    abstractC7588h = source;
                    C6858a.m2681c(abstractC7588h);
                    C6858a.m2681c(closeable);
                    if (c7320e0 != null) {
                        C6858a.m2681c(c7320e0.m1604b());
                    }
                    c7292a0.m1757o().m828a();
                    this.f28507b = this.f28508c;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                c7320e0 = mo1337U;
                closeable = null;
            }
        } catch (Throwable th3) {
            th = th3;
            closeable = null;
            c7320e0 = null;
        }
    }

    /* renamed from: d */
    private String m2686d() {
        if (C0464b.m24648a(this.f28506a, "android.permission.READ_EXTERNAL_STORAGE") == 0) {
            return C6862e.m2666c(this.f28506a, this.f28507b);
        }
        return null;
    }

    /* renamed from: f */
    private void m2684f() {
        String scheme = this.f28507b.getScheme();
        Log.d("BitmapWorkerTask", "Uri scheme: " + scheme);
        if ("http".equals(scheme) || "https".equals(scheme)) {
            try {
                m2687c(this.f28507b, this.f28508c);
            } catch (IOException | NullPointerException e) {
                Log.e("BitmapWorkerTask", "Downloading failed", e);
                throw e;
            }
        } else if ("content".equals(scheme)) {
            String m2686d = m2686d();
            if (!TextUtils.isEmpty(m2686d) && new File(m2686d).exists()) {
                this.f28507b = Uri.fromFile(new File(m2686d));
                return;
            }
            try {
                m2689a(this.f28507b, this.f28508c);
            } catch (IOException | NullPointerException e2) {
                Log.e("BitmapWorkerTask", "Copying failed", e2);
                throw e2;
            }
        } else if ("file".equals(scheme)) {
        } else {
            Log.e("BitmapWorkerTask", "Invalid Uri scheme " + scheme);
            throw new IllegalArgumentException("Invalid Uri scheme" + scheme);
        }
    }

    @Override // android.os.AsyncTask
    /* renamed from: b */
    public C6857a doInBackground(Void... voidArr) {
        if (this.f28507b == null) {
            return new C6857a(new NullPointerException("Input Uri cannot be null"));
        }
        try {
            m2684f();
            try {
                ParcelFileDescriptor openFileDescriptor = this.f28506a.getContentResolver().openFileDescriptor(this.f28507b, "r");
                if (openFileDescriptor == null) {
                    return new C6857a(new NullPointerException("ParcelFileDescriptor was null for given Uri: [" + this.f28507b + "]"));
                }
                FileDescriptor fileDescriptor = openFileDescriptor.getFileDescriptor();
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeFileDescriptor(fileDescriptor, null, options);
                if (options.outWidth == -1 || options.outHeight == -1) {
                    return new C6857a(new IllegalArgumentException("Bounds for bitmap could not be retrieved from the Uri: [" + this.f28507b + "]"));
                }
                options.inSampleSize = C6858a.m2683a(options, this.f28509d, this.f28510e);
                boolean z = false;
                options.inJustDecodeBounds = false;
                Bitmap bitmap = null;
                while (!z) {
                    try {
                        bitmap = BitmapFactory.decodeFileDescriptor(fileDescriptor, null, options);
                        z = true;
                    } catch (OutOfMemoryError e) {
                        Log.e("BitmapWorkerTask", "doInBackground: BitmapFactory.decodeFileDescriptor: ", e);
                        options.inSampleSize *= 2;
                    }
                }
                if (bitmap == null) {
                    return new C6857a(new IllegalArgumentException("Bitmap could not be decoded from the Uri: [" + this.f28507b + "]"));
                }
                if (Build.VERSION.SDK_INT >= 16) {
                    C6858a.m2681c(openFileDescriptor);
                }
                int m2677g = C6858a.m2677g(this.f28506a, this.f28507b);
                int m2679e = C6858a.m2679e(m2677g);
                int m2678f = C6858a.m2678f(m2677g);
                C6853c c6853c = new C6853c(m2677g, m2679e, m2678f);
                Matrix matrix = new Matrix();
                if (m2679e != 0) {
                    matrix.preRotate(m2679e);
                }
                if (m2678f != 1) {
                    matrix.postScale(m2678f, 1.0f);
                }
                return !matrix.isIdentity() ? new C6857a(C6858a.m2676h(bitmap, matrix), c6853c) : new C6857a(bitmap, c6853c);
            } catch (FileNotFoundException e2) {
                return new C6857a(e2);
            }
        } catch (IOException | NullPointerException e3) {
            return new C6857a(e3);
        }
    }

    @Override // android.os.AsyncTask
    /* renamed from: e */
    public void onPostExecute(C6857a c6857a) {
        Exception exc = c6857a.f28514c;
        if (exc != null) {
            this.f28511f.mo2593b(exc);
            return;
        }
        AbstractC6847b abstractC6847b = this.f28511f;
        Bitmap bitmap = c6857a.f28512a;
        C6853c c6853c = c6857a.f28513b;
        String path = this.f28507b.getPath();
        Uri uri = this.f28508c;
        abstractC6847b.mo2594a(bitmap, c6853c, path, uri == null ? null : uri.getPath());
    }
}

package com.yalantis.ucrop.p394m;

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
import com.yalantis.ucrop.p392k.AbstractC7189b;
import com.yalantis.ucrop.p393l.C7195c;
import com.yalantis.ucrop.p395n.C7200a;
import com.yalantis.ucrop.p395n.C7204e;
import java.io.Closeable;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Objects;
import p451h.C7635a0;
import p451h.C7651c0;
import p451h.C7663e0;
import p466i.AbstractC7932a0;
import p466i.AbstractC7954h;
import p466i.C7964q;

/* renamed from: com.yalantis.ucrop.m.b */
/* loaded from: classes2.dex */
public class AsyncTaskC7198b extends AsyncTask<Void, Void, C7199a> {

    /* renamed from: a */
    private final Context f29264a;

    /* renamed from: b */
    private Uri f29265b;

    /* renamed from: c */
    private Uri f29266c;

    /* renamed from: d */
    private final int f29267d;

    /* renamed from: e */
    private final int f29268e;

    /* renamed from: f */
    private final AbstractC7189b f29269f;

    /* renamed from: com.yalantis.ucrop.m.b$a */
    /* loaded from: classes2.dex */
    public static class C7199a {

        /* renamed from: a */
        Bitmap f29270a;

        /* renamed from: b */
        C7195c f29271b;

        /* renamed from: c */
        Exception f29272c;

        public C7199a(Bitmap bitmap, C7195c c7195c) {
            this.f29270a = bitmap;
            this.f29271b = c7195c;
        }

        public C7199a(Exception exc) {
            this.f29272c = exc;
        }
    }

    public AsyncTaskC7198b(Context context, Uri uri, Uri uri2, int i, int i2, AbstractC7189b abstractC7189b) {
        this.f29264a = context;
        this.f29265b = uri;
        this.f29266c = uri2;
        this.f29267d = i;
        this.f29268e = i2;
        this.f29269f = abstractC7189b;
    }

    /* renamed from: a */
    private void m2818a(Uri uri, Uri uri2) {
        InputStream inputStream;
        Log.d("BitmapWorkerTask", "copyFile");
        Objects.requireNonNull(uri2, "Output Uri is null - cannot copy image");
        FileOutputStream fileOutputStream = null;
        try {
            inputStream = this.f29264a.getContentResolver().openInputStream(uri);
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
                            C7200a.m2810c(fileOutputStream2);
                            C7200a.m2810c(inputStream);
                            this.f29265b = this.f29266c;
                            return;
                        }
                        fileOutputStream2.write(bArr, 0, read);
                    }
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = fileOutputStream2;
                    C7200a.m2810c(fileOutputStream);
                    C7200a.m2810c(inputStream);
                    this.f29265b = this.f29266c;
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
    private void m2816c(Uri uri, Uri uri2) {
        Closeable closeable;
        C7663e0 c7663e0;
        Log.d("BitmapWorkerTask", "downloadFile");
        Objects.requireNonNull(uri2, "Output Uri is null - cannot download image");
        C7635a0 c7635a0 = new C7635a0();
        AbstractC7954h abstractC7954h = null;
        try {
            C7663e0 mo1437U = c7635a0.mo1733a(new C7651c0.C7652a().m1768i(uri.toString()).m1776a()).mo1437U();
            try {
                AbstractC7954h source = mo1437U.m1715b().source();
                try {
                    OutputStream openOutputStream = this.f29264a.getContentResolver().openOutputStream(uri2);
                    if (openOutputStream == null) {
                        throw new NullPointerException("OutputStream for given output Uri is null");
                    }
                    AbstractC7932a0 m600g = C7964q.m600g(openOutputStream);
                    source.mo541x(m600g);
                    C7200a.m2810c(source);
                    C7200a.m2810c(m600g);
                    C7200a.m2810c(mo1437U.m1715b());
                    c7635a0.m1873o().m876a();
                    this.f29265b = this.f29266c;
                } catch (Throwable th) {
                    th = th;
                    c7663e0 = mo1437U;
                    closeable = null;
                    abstractC7954h = source;
                    C7200a.m2810c(abstractC7954h);
                    C7200a.m2810c(closeable);
                    if (c7663e0 != null) {
                        C7200a.m2810c(c7663e0.m1715b());
                    }
                    c7635a0.m1873o().m876a();
                    this.f29265b = this.f29266c;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                c7663e0 = mo1437U;
                closeable = null;
            }
        } catch (Throwable th3) {
            th = th3;
            closeable = null;
            c7663e0 = null;
        }
    }

    /* renamed from: d */
    private String m2815d() {
        if (C0464b.m25683a(this.f29264a, "android.permission.READ_EXTERNAL_STORAGE") == 0) {
            return C7204e.m2795c(this.f29264a, this.f29265b);
        }
        return null;
    }

    /* renamed from: f */
    private void m2813f() {
        String scheme = this.f29265b.getScheme();
        Log.d("BitmapWorkerTask", "Uri scheme: " + scheme);
        if ("http".equals(scheme) || "https".equals(scheme)) {
            try {
                m2816c(this.f29265b, this.f29266c);
            } catch (IOException | NullPointerException e) {
                Log.e("BitmapWorkerTask", "Downloading failed", e);
                throw e;
            }
        } else if ("content".equals(scheme)) {
            String m2815d = m2815d();
            if (!TextUtils.isEmpty(m2815d) && new File(m2815d).exists()) {
                this.f29265b = Uri.fromFile(new File(m2815d));
                return;
            }
            try {
                m2818a(this.f29265b, this.f29266c);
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
    public C7199a doInBackground(Void... voidArr) {
        if (this.f29265b == null) {
            return new C7199a(new NullPointerException("Input Uri cannot be null"));
        }
        try {
            m2813f();
            try {
                ParcelFileDescriptor openFileDescriptor = this.f29264a.getContentResolver().openFileDescriptor(this.f29265b, "r");
                if (openFileDescriptor == null) {
                    return new C7199a(new NullPointerException("ParcelFileDescriptor was null for given Uri: [" + this.f29265b + "]"));
                }
                FileDescriptor fileDescriptor = openFileDescriptor.getFileDescriptor();
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeFileDescriptor(fileDescriptor, null, options);
                if (options.outWidth == -1 || options.outHeight == -1) {
                    return new C7199a(new IllegalArgumentException("Bounds for bitmap could not be retrieved from the Uri: [" + this.f29265b + "]"));
                }
                options.inSampleSize = C7200a.m2812a(options, this.f29267d, this.f29268e);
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
                    return new C7199a(new IllegalArgumentException("Bitmap could not be decoded from the Uri: [" + this.f29265b + "]"));
                }
                if (Build.VERSION.SDK_INT >= 16) {
                    C7200a.m2810c(openFileDescriptor);
                }
                int m2806g = C7200a.m2806g(this.f29264a, this.f29265b);
                int m2808e = C7200a.m2808e(m2806g);
                int m2807f = C7200a.m2807f(m2806g);
                C7195c c7195c = new C7195c(m2806g, m2808e, m2807f);
                Matrix matrix = new Matrix();
                if (m2808e != 0) {
                    matrix.preRotate(m2808e);
                }
                if (m2807f != 1) {
                    matrix.postScale(m2807f, 1.0f);
                }
                return !matrix.isIdentity() ? new C7199a(C7200a.m2805h(bitmap, matrix), c7195c) : new C7199a(bitmap, c7195c);
            } catch (FileNotFoundException e2) {
                return new C7199a(e2);
            }
        } catch (IOException | NullPointerException e3) {
            return new C7199a(e3);
        }
    }

    @Override // android.os.AsyncTask
    /* renamed from: e */
    public void onPostExecute(C7199a c7199a) {
        Exception exc = c7199a.f29272c;
        if (exc != null) {
            this.f29269f.mo2722b(exc);
            return;
        }
        AbstractC7189b abstractC7189b = this.f29269f;
        Bitmap bitmap = c7199a.f29270a;
        C7195c c7195c = c7199a.f29271b;
        String path = this.f29265b.getPath();
        Uri uri = this.f29266c;
        abstractC7189b.mo2723a(bitmap, c7195c, path, uri == null ? null : uri.getPath());
    }
}

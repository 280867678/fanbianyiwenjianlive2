package com.yalantis.ucrop.p390m;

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
import androidx.core.content.C0453b;
import com.yalantis.ucrop.p388k.AbstractC6820b;
import com.yalantis.ucrop.p389l.C6826c;
import com.yalantis.ucrop.p391n.C6831a;
import com.yalantis.ucrop.p391n.C6835e;
import java.io.Closeable;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Objects;
import p448h.C7265a0;
import p448h.C7281c0;
import p448h.C7293e0;
import p462i.AbstractC7561h;
import p462i.AbstractC7583z;
import p462i.C7570p;

/* renamed from: com.yalantis.ucrop.m.b */
/* loaded from: classes.dex */
public class AsyncTaskC6829b extends AsyncTask<Void, Void, C6830a> {

    /* renamed from: a */
    private final Context f25657a;

    /* renamed from: b */
    private Uri f25658b;

    /* renamed from: c */
    private Uri f25659c;

    /* renamed from: d */
    private final int f25660d;

    /* renamed from: e */
    private final int f25661e;

    /* renamed from: f */
    private final AbstractC6820b f25662f;

    /* renamed from: com.yalantis.ucrop.m.b$a */
    /* loaded from: classes.dex */
    public static class C6830a {

        /* renamed from: a */
        Bitmap f25663a;

        /* renamed from: b */
        C6826c f25664b;

        /* renamed from: c */
        Exception f25665c;

        public C6830a(Bitmap bitmap, C6826c c6826c) {
            this.f25663a = bitmap;
            this.f25664b = c6826c;
        }

        public C6830a(Exception exc) {
            this.f25665c = exc;
        }
    }

    public AsyncTaskC6829b(Context context, Uri uri, Uri uri2, int i, int i2, AbstractC6820b abstractC6820b) {
        this.f25657a = context;
        this.f25658b = uri;
        this.f25659c = uri2;
        this.f25660d = i;
        this.f25661e = i2;
        this.f25662f = abstractC6820b;
    }

    /* renamed from: a */
    private void m29654a(Uri uri, Uri uri2) {
        InputStream inputStream;
        Log.d("BitmapWorkerTask", "copyFile");
        Objects.requireNonNull(uri2, "Output Uri is null - cannot copy image");
        FileOutputStream fileOutputStream = null;
        try {
            inputStream = this.f25657a.getContentResolver().openInputStream(uri);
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
                            C6831a.m29662c(fileOutputStream2);
                            C6831a.m29662c(inputStream);
                            this.f25658b = this.f25659c;
                            return;
                        }
                        fileOutputStream2.write(bArr, 0, read);
                    }
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = fileOutputStream2;
                    C6831a.m29662c(fileOutputStream);
                    C6831a.m29662c(inputStream);
                    this.f25658b = this.f25659c;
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
    private void m29655c(Uri uri, Uri uri2) {
        Closeable closeable;
        C7293e0 c7293e0;
        Log.d("BitmapWorkerTask", "downloadFile");
        Objects.requireNonNull(uri2, "Output Uri is null - cannot download image");
        C7265a0 c7265a0 = new C7265a0();
        AbstractC7561h abstractC7561h = null;
        try {
            C7293e0 mo25234U = c7265a0.mo25087a(new C7281c0.C7282a().mo25203i(uri.toString()).mo25195a()).mo25234U();
            try {
                AbstractC7561h source = mo25234U.mo25253b().source();
                try {
                    OutputStream openOutputStream = this.f25657a.getContentResolver().openOutputStream(uri2);
                    if (openOutputStream == null) {
                        throw new NullPointerException("OutputStream for given output Uri is null");
                    }
                    AbstractC7583z m32197g = C7570p.m32197g(openOutputStream);
                    source.mo26031v(m32197g);
                    C6831a.m29662c(source);
                    C6831a.m29662c(m32197g);
                    C6831a.m29662c(mo25234U.mo25253b());
                    c7265a0.mo25098o().mo25830a();
                    this.f25658b = this.f25659c;
                } catch (Throwable th) {
                    th = th;
                    c7293e0 = mo25234U;
                    closeable = null;
                    abstractC7561h = source;
                    C6831a.m29662c(abstractC7561h);
                    C6831a.m29662c(closeable);
                    if (c7293e0 != null) {
                        C6831a.m29662c(c7293e0.mo25253b());
                    }
                    c7265a0.mo25098o().mo25830a();
                    this.f25658b = this.f25659c;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                c7293e0 = mo25234U;
                closeable = null;
            }
        } catch (Throwable th3) {
            th = th3;
            closeable = null;
            c7293e0 = null;
        }
    }

    /* renamed from: d */
    private String m29656d() {
        if (C0453b.m2465a(this.f25657a, "android.permission.READ_EXTERNAL_STORAGE") == 0) {
            return C6835e.m29677c(this.f25657a, this.f25658b);
        }
        return null;
    }

    /* renamed from: f */
    private void m29657f() {
        String scheme = this.f25658b.getScheme();
        Log.d("BitmapWorkerTask", "Uri scheme: " + scheme);
        if ("http".equals(scheme) || "https".equals(scheme)) {
            try {
                m29655c(this.f25658b, this.f25659c);
            } catch (IOException | NullPointerException e) {
                Log.e("BitmapWorkerTask", "Downloading failed", e);
                throw e;
            }
        } else if ("content".equals(scheme)) {
            String m29656d = m29656d();
            if (!TextUtils.isEmpty(m29656d) && new File(m29656d).exists()) {
                this.f25658b = Uri.fromFile(new File(m29656d));
                return;
            }
            try {
                m29654a(this.f25658b, this.f25659c);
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
    public C6830a doInBackground(Void... voidArr) {
        if (this.f25658b == null) {
            return new C6830a(new NullPointerException("Input Uri cannot be null"));
        }
        try {
            m29657f();
            try {
                ParcelFileDescriptor openFileDescriptor = this.f25657a.getContentResolver().openFileDescriptor(this.f25658b, "r");
                if (openFileDescriptor == null) {
                    return new C6830a(new NullPointerException("ParcelFileDescriptor was null for given Uri: [" + this.f25658b + "]"));
                }
                FileDescriptor fileDescriptor = openFileDescriptor.getFileDescriptor();
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeFileDescriptor(fileDescriptor, null, options);
                if (options.outWidth == -1 || options.outHeight == -1) {
                    return new C6830a(new IllegalArgumentException("Bounds for bitmap could not be retrieved from the Uri: [" + this.f25658b + "]"));
                }
                options.inSampleSize = C6831a.m29660a(options, this.f25660d, this.f25661e);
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
                    return new C6830a(new IllegalArgumentException("Bitmap could not be decoded from the Uri: [" + this.f25658b + "]"));
                }
                if (Build.VERSION.SDK_INT >= 16) {
                    C6831a.m29662c(openFileDescriptor);
                }
                int m29666g = C6831a.m29666g(this.f25657a, this.f25658b);
                int m29664e = C6831a.m29664e(m29666g);
                int m29665f = C6831a.m29665f(m29666g);
                C6826c c6826c = new C6826c(m29666g, m29664e, m29665f);
                Matrix matrix = new Matrix();
                if (m29664e != 0) {
                    matrix.preRotate(m29664e);
                }
                if (m29665f != 1) {
                    matrix.postScale(m29665f, 1.0f);
                }
                return !matrix.isIdentity() ? new C6830a(C6831a.m29667h(bitmap, matrix), c6826c) : new C6830a(bitmap, c6826c);
            } catch (FileNotFoundException e2) {
                return new C6830a(e2);
            }
        } catch (IOException | NullPointerException e3) {
            return new C6830a(e3);
        }
    }

    @Override // android.os.AsyncTask
    /* renamed from: e */
    public void onPostExecute(C6830a c6830a) {
        Exception exc = c6830a.f25665c;
        if (exc != null) {
            this.f25662f.mo24354b(exc);
            return;
        }
        AbstractC6820b abstractC6820b = this.f25662f;
        Bitmap bitmap = c6830a.f25663a;
        C6826c c6826c = c6830a.f25664b;
        String path = this.f25658b.getPath();
        Uri uri = this.f25659c;
        abstractC6820b.mo24353a(bitmap, c6826c, path, uri == null ? null : uri.getPath());
    }
}

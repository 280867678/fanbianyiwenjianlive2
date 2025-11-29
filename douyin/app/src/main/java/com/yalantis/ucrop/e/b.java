package com.yalantis.ucrop.e;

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
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.c;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.Closeable;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import okhttp3.b0;
import okhttp3.d0;
import okhttp3.z;
import okio.e;
import okio.o;
import okio.w;

/* compiled from: BitmapLoadTask.java */
/* loaded from: classes2.dex */
public class b extends AsyncTask<Void, Void, a> {
    private static final String g = "BitmapWorkerTask";

    /* renamed from: a  reason: collision with root package name */
    private final Context f9749a;

    /* renamed from: b  reason: collision with root package name */
    private Uri f9750b;

    /* renamed from: c  reason: collision with root package name */
    private Uri f9751c;

    /* renamed from: d  reason: collision with root package name */
    private final int f9752d;
    private final int e;
    private final com.yalantis.ucrop.d.b f;

    public b(@NonNull Context context, @NonNull Uri uri, @Nullable Uri uri2, int i, int i2, com.yalantis.ucrop.d.b bVar) {
        this.f9749a = context;
        this.f9750b = uri;
        this.f9751c = uri2;
        this.f9752d = i;
        this.e = i2;
        this.f = bVar;
    }

    private void b() throws NullPointerException, IOException {
        String scheme = this.f9750b.getScheme();
        Log.d(g, "Uri scheme: " + scheme);
        if ("http".equals(scheme) || c.a.b.c.b.f2582a.equals(scheme)) {
            try {
                b(this.f9750b, this.f9751c);
            } catch (IOException | NullPointerException e) {
                Log.e(g, "Downloading failed", e);
                throw e;
            }
        } else if (FirebaseAnalytics.b.N.equals(scheme)) {
            String a2 = a();
            if (TextUtils.isEmpty(a2) || !new File(a2).exists()) {
                try {
                    a(this.f9750b, this.f9751c);
                } catch (IOException | NullPointerException e2) {
                    Log.e(g, "Copying failed", e2);
                    throw e2;
                }
            } else {
                this.f9750b = Uri.fromFile(new File(a2));
            }
        } else if (!"file".equals(scheme)) {
            Log.e(g, "Invalid Uri scheme " + scheme);
            throw new IllegalArgumentException("Invalid Uri scheme" + scheme);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @NonNull
    /* renamed from: a */
    public a doInBackground(Void... voidArr) {
        if (this.f9750b == null) {
            return new a(new NullPointerException("Input Uri cannot be null"));
        }
        try {
            b();
            try {
                ParcelFileDescriptor openFileDescriptor = this.f9749a.getContentResolver().openFileDescriptor(this.f9750b, "r");
                if (openFileDescriptor != null) {
                    FileDescriptor fileDescriptor = openFileDescriptor.getFileDescriptor();
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = true;
                    BitmapFactory.decodeFileDescriptor(fileDescriptor, null, options);
                    if (options.outWidth == -1 || options.outHeight == -1) {
                        return new a(new IllegalArgumentException("Bounds for bitmap could not be retrieved from the Uri: [" + this.f9750b + "]"));
                    }
                    options.inSampleSize = com.yalantis.ucrop.f.a.a(options, this.f9752d, this.e);
                    boolean z = false;
                    options.inJustDecodeBounds = false;
                    Bitmap bitmap = null;
                    while (!z) {
                        try {
                            bitmap = BitmapFactory.decodeFileDescriptor(fileDescriptor, null, options);
                            z = true;
                        } catch (OutOfMemoryError e) {
                            Log.e(g, "doInBackground: BitmapFactory.decodeFileDescriptor: ", e);
                            options.inSampleSize *= 2;
                        }
                    }
                    if (bitmap == null) {
                        return new a(new IllegalArgumentException("Bitmap could not be decoded from the Uri: [" + this.f9750b + "]"));
                    }
                    if (Build.VERSION.SDK_INT >= 16) {
                        com.yalantis.ucrop.f.a.a(openFileDescriptor);
                    }
                    int a2 = com.yalantis.ucrop.f.a.a(this.f9749a, this.f9750b);
                    int a3 = com.yalantis.ucrop.f.a.a(a2);
                    int b2 = com.yalantis.ucrop.f.a.b(a2);
                    com.yalantis.ucrop.model.b bVar = new com.yalantis.ucrop.model.b(a2, a3, b2);
                    Matrix matrix = new Matrix();
                    if (a3 != 0) {
                        matrix.preRotate(a3);
                    }
                    if (b2 != 1) {
                        matrix.postScale(b2, 1.0f);
                    }
                    if (!matrix.isIdentity()) {
                        return new a(com.yalantis.ucrop.f.a.a(bitmap, matrix), bVar);
                    }
                    return new a(bitmap, bVar);
                }
                return new a(new NullPointerException("ParcelFileDescriptor was null for given Uri: [" + this.f9750b + "]"));
            } catch (FileNotFoundException e2) {
                return new a(e2);
            }
        } catch (IOException | NullPointerException e3) {
            return new a(e3);
        }
    }

    /* compiled from: BitmapLoadTask.java */
    /* loaded from: classes2.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        Bitmap f9753a;

        /* renamed from: b  reason: collision with root package name */
        com.yalantis.ucrop.model.b f9754b;

        /* renamed from: c  reason: collision with root package name */
        Exception f9755c;

        public a(@NonNull Bitmap bitmap, @NonNull com.yalantis.ucrop.model.b bVar) {
            this.f9753a = bitmap;
            this.f9754b = bVar;
        }

        public a(@NonNull Exception exc) {
            this.f9755c = exc;
        }
    }

    private void b(@NonNull Uri uri, @Nullable Uri uri2) throws NullPointerException, IOException {
        Throwable th;
        Closeable closeable;
        d0 d0Var;
        Log.d(g, "downloadFile");
        if (uri2 != null) {
            z zVar = new z();
            e eVar = null;
            try {
                d0 b2 = zVar.a(new b0.a().b(uri.toString()).a()).b();
                try {
                    e V = b2.Q().V();
                    try {
                        OutputStream openOutputStream = this.f9749a.getContentResolver().openOutputStream(uri2);
                        if (openOutputStream != null) {
                            w a2 = o.a(openOutputStream);
                            V.a(a2);
                            com.yalantis.ucrop.f.a.a(V);
                            com.yalantis.ucrop.f.a.a(a2);
                            if (b2 != null) {
                                com.yalantis.ucrop.f.a.a(b2.Q());
                            }
                            zVar.k().a();
                            this.f9750b = this.f9751c;
                            return;
                        }
                        throw new NullPointerException("OutputStream for given output Uri is null");
                    } catch (Throwable th2) {
                        th = th2;
                        d0Var = b2;
                        closeable = null;
                        eVar = V;
                        com.yalantis.ucrop.f.a.a(eVar);
                        com.yalantis.ucrop.f.a.a(closeable);
                        if (d0Var != null) {
                            com.yalantis.ucrop.f.a.a(d0Var.Q());
                        }
                        zVar.k().a();
                        this.f9750b = this.f9751c;
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    d0Var = b2;
                    closeable = null;
                }
            } catch (Throwable th4) {
                th = th4;
                closeable = null;
                d0Var = null;
            }
        } else {
            throw new NullPointerException("Output Uri is null - cannot download image");
        }
    }

    private String a() {
        if (c.a(this.f9749a, "android.permission.READ_EXTERNAL_STORAGE") == 0) {
            return com.yalantis.ucrop.f.e.a(this.f9749a, this.f9750b);
        }
        return null;
    }

    private void a(@NonNull Uri uri, @Nullable Uri uri2) throws NullPointerException, IOException {
        Throwable th;
        InputStream inputStream;
        FileOutputStream fileOutputStream;
        Log.d(g, "copyFile");
        if (uri2 != null) {
            FileOutputStream fileOutputStream2 = null;
            try {
                inputStream = this.f9749a.getContentResolver().openInputStream(uri);
                try {
                    fileOutputStream = new FileOutputStream(new File(uri2.getPath()));
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
                inputStream = null;
            }
            try {
                if (inputStream != null) {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int read = inputStream.read(bArr);
                        if (read > 0) {
                            fileOutputStream.write(bArr, 0, read);
                        } else {
                            com.yalantis.ucrop.f.a.a(fileOutputStream);
                            com.yalantis.ucrop.f.a.a(inputStream);
                            this.f9750b = this.f9751c;
                            return;
                        }
                    }
                } else {
                    throw new NullPointerException("InputStream for given input Uri is null");
                }
            } catch (Throwable th4) {
                th = th4;
                fileOutputStream2 = fileOutputStream;
                com.yalantis.ucrop.f.a.a(fileOutputStream2);
                com.yalantis.ucrop.f.a.a(inputStream);
                this.f9750b = this.f9751c;
                throw th;
            }
        } else {
            throw new NullPointerException("Output Uri is null - cannot copy image");
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onPostExecute(@NonNull a aVar) {
        Exception exc = aVar.f9755c;
        if (exc == null) {
            com.yalantis.ucrop.d.b bVar = this.f;
            Bitmap bitmap = aVar.f9753a;
            com.yalantis.ucrop.model.b bVar2 = aVar.f9754b;
            String path = this.f9750b.getPath();
            Uri uri = this.f9751c;
            bVar.a(bitmap, bVar2, path, uri == null ? null : uri.getPath());
            return;
        }
        this.f.a(exc);
    }
}

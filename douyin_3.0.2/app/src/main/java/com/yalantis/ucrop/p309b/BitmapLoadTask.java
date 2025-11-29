package com.yalantis.ucrop.p309b;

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
import androidx.core.content.ContextCompat;
import com.alipay.sdk.p106a.C1423b;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.yalantis.ucrop.model.ExifInfo;
import com.yalantis.ucrop.p308a.BitmapLoadCallback;
import com.yalantis.ucrop.p310c.BitmapLoadUtils;
import com.yalantis.ucrop.p310c.C5882e;
import java.io.Closeable;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import okhttp3.C6410ab;
import okhttp3.C6415ad;
import okhttp3.OkHttpClient;
import okio.BufferedSource;
import okio.Okio;
import okio.Sink;

/* renamed from: com.yalantis.ucrop.b.b */
/* loaded from: classes2.dex */
public class BitmapLoadTask extends AsyncTask<Void, Void, C5881a> {

    /* renamed from: a */
    private static final String f31377a = "BitmapWorkerTask";

    /* renamed from: b */
    private final Context f31378b;

    /* renamed from: c */
    private Uri f31379c;

    /* renamed from: d */
    private Uri f31380d;

    /* renamed from: e */
    private final int f31381e;

    /* renamed from: f */
    private final int f31382f;

    /* renamed from: g */
    private final BitmapLoadCallback f31383g;

    /* compiled from: BitmapLoadTask.java */
    /* renamed from: com.yalantis.ucrop.b.b$a */
    /* loaded from: classes2.dex */
    public static class C5881a {

        /* renamed from: a */
        Bitmap f31384a;

        /* renamed from: b */
        ExifInfo f31385b;

        /* renamed from: c */
        Exception f31386c;

        public C5881a(@NonNull Bitmap bitmap, @NonNull ExifInfo bVar) {
            this.f31384a = bitmap;
            this.f31385b = bVar;
        }

        public C5881a(@NonNull Exception exc) {
            this.f31386c = exc;
        }
    }

    public BitmapLoadTask(@NonNull Context context, @NonNull Uri uri, @Nullable Uri uri2, int i, int i2, BitmapLoadCallback bVar) {
        this.f31378b = context;
        this.f31379c = uri;
        this.f31380d = uri2;
        this.f31381e = i;
        this.f31382f = i2;
        this.f31383g = bVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @NonNull
    /* renamed from: a */
    public C5881a doInBackground(Void... voidArr) {
        if (this.f31379c == null) {
            return new C5881a(new NullPointerException("Input Uri cannot be null"));
        }
        try {
            m4244a();
            try {
                ParcelFileDescriptor openFileDescriptor = this.f31378b.getContentResolver().openFileDescriptor(this.f31379c, "r");
                if (openFileDescriptor != null) {
                    FileDescriptor fileDescriptor = openFileDescriptor.getFileDescriptor();
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = true;
                    BitmapFactory.decodeFileDescriptor(fileDescriptor, null, options);
                    if (options.outWidth == -1 || options.outHeight == -1) {
                        return new C5881a(new IllegalArgumentException("Bounds for bitmap could not be retrieved from the Uri: [" + this.f31379c + "]"));
                    }
                    options.inSampleSize = BitmapLoadUtils.m4231a(options, this.f31381e, this.f31382f);
                    boolean z = false;
                    options.inJustDecodeBounds = false;
                    Bitmap bitmap = null;
                    while (!z) {
                        try {
                            bitmap = BitmapFactory.decodeFileDescriptor(fileDescriptor, null, options);
                            z = true;
                        } catch (OutOfMemoryError e) {
                            Log.e(f31377a, "doInBackground: BitmapFactory.decodeFileDescriptor: ", e);
                            options.inSampleSize *= 2;
                        }
                    }
                    if (bitmap == null) {
                        return new C5881a(new IllegalArgumentException("Bitmap could not be decoded from the Uri: [" + this.f31379c + "]"));
                    }
                    if (Build.VERSION.SDK_INT >= 16) {
                        BitmapLoadUtils.m4230a(openFileDescriptor);
                    }
                    int a = BitmapLoadUtils.m4234a(this.f31378b, this.f31379c);
                    int a2 = BitmapLoadUtils.m4236a(a);
                    int b = BitmapLoadUtils.m4229b(a);
                    ExifInfo bVar = new ExifInfo(a, a2, b);
                    Matrix matrix = new Matrix();
                    if (a2 != 0) {
                        matrix.preRotate(a2);
                    }
                    if (b != 1) {
                        matrix.postScale(b, 1.0f);
                    }
                    if (!matrix.isIdentity()) {
                        return new C5881a(BitmapLoadUtils.m4232a(bitmap, matrix), bVar);
                    }
                    return new C5881a(bitmap, bVar);
                }
                return new C5881a(new NullPointerException("ParcelFileDescriptor was null for given Uri: [" + this.f31379c + "]"));
            } catch (FileNotFoundException e2) {
                return new C5881a(e2);
            }
        } catch (IOException | NullPointerException e3) {
            return new C5881a(e3);
        }
    }

    /* renamed from: a */
    private void m4244a() throws NullPointerException, IOException {
        String scheme = this.f31379c.getScheme();
        Log.d(f31377a, "Uri scheme: " + scheme);
        if ("http".equals(scheme) || C1423b.f9588a.equals(scheme)) {
            try {
                m4239b(this.f31379c, this.f31380d);
            } catch (IOException | NullPointerException e) {
                Log.e(f31377a, "Downloading failed", e);
                throw e;
            }
        } else if (FirebaseAnalytics.C4012b.f22900N.equals(scheme)) {
            String b = m4240b();
            if (TextUtils.isEmpty(b) || !new File(b).exists()) {
                try {
                    m4243a(this.f31379c, this.f31380d);
                } catch (IOException | NullPointerException e2) {
                    Log.e(f31377a, "Copying failed", e2);
                    throw e2;
                }
            } else {
                this.f31379c = Uri.fromFile(new File(b));
            }
        } else if (!"file".equals(scheme)) {
            Log.e(f31377a, "Invalid Uri scheme " + scheme);
            throw new IllegalArgumentException("Invalid Uri scheme" + scheme);
        }
    }

    /* renamed from: b */
    private String m4240b() {
        if (ContextCompat.m35930b(this.f31378b, "android.permission.READ_EXTERNAL_STORAGE") == 0) {
            return C5882e.m4220a(this.f31378b, this.f31379c);
        }
        return null;
    }

    /* renamed from: a */
    private void m4243a(@NonNull Uri uri, @Nullable Uri uri2) throws NullPointerException, IOException {
        Throwable th;
        InputStream inputStream;
        FileOutputStream fileOutputStream;
        Log.d(f31377a, "copyFile");
        if (uri2 != null) {
            FileOutputStream fileOutputStream2 = null;
            try {
                inputStream = this.f31378b.getContentResolver().openInputStream(uri);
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
                            BitmapLoadUtils.m4230a(fileOutputStream);
                            BitmapLoadUtils.m4230a(inputStream);
                            this.f31379c = this.f31380d;
                            return;
                        }
                    }
                } else {
                    throw new NullPointerException("InputStream for given input Uri is null");
                }
            } catch (Throwable th4) {
                th = th4;
                fileOutputStream2 = fileOutputStream;
                BitmapLoadUtils.m4230a(fileOutputStream2);
                BitmapLoadUtils.m4230a(inputStream);
                this.f31379c = this.f31380d;
                throw th;
            }
        } else {
            throw new NullPointerException("Output Uri is null - cannot copy image");
        }
    }

    /* renamed from: b */
    private void m4239b(@NonNull Uri uri, @Nullable Uri uri2) throws NullPointerException, IOException {
        Throwable th;
        Closeable closeable;
        C6415ad adVar;
        Log.d(f31377a, "downloadFile");
        if (uri2 != null) {
            OkHttpClient zVar = new OkHttpClient();
            BufferedSource eVar = null;
            try {
                C6415ad b = zVar.mo908a(new C6410ab.C6411a().m1878a(uri.toString()).m1864d()).mo1744b();
                try {
                    BufferedSource c = b.m1846h().mo1569c();
                    try {
                        OutputStream openOutputStream = this.f31378b.getContentResolver().openOutputStream(uri2);
                        if (openOutputStream != null) {
                            Sink a = Okio.m713a(openOutputStream);
                            c.mo661a(a);
                            BitmapLoadUtils.m4230a(c);
                            BitmapLoadUtils.m4230a(a);
                            if (b != null) {
                                BitmapLoadUtils.m4230a(b.m1846h());
                            }
                            zVar.m886v().m1111d();
                            this.f31379c = this.f31380d;
                            return;
                        }
                        throw new NullPointerException("OutputStream for given output Uri is null");
                    } catch (Throwable th2) {
                        th = th2;
                        adVar = b;
                        closeable = null;
                        eVar = c;
                        BitmapLoadUtils.m4230a(eVar);
                        BitmapLoadUtils.m4230a(closeable);
                        if (adVar != null) {
                            BitmapLoadUtils.m4230a(adVar.m1846h());
                        }
                        zVar.m886v().m1111d();
                        this.f31379c = this.f31380d;
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    adVar = b;
                    closeable = null;
                }
            } catch (Throwable th4) {
                th = th4;
                closeable = null;
                adVar = null;
            }
        } else {
            throw new NullPointerException("Output Uri is null - cannot download image");
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onPostExecute(@NonNull C5881a aVar) {
        if (aVar.f31386c == null) {
            BitmapLoadCallback bVar = this.f31383g;
            Bitmap bitmap = aVar.f31384a;
            ExifInfo bVar2 = aVar.f31385b;
            String path = this.f31379c.getPath();
            Uri uri = this.f31380d;
            bVar.mo4119a(bitmap, bVar2, path, uri == null ? null : uri.getPath());
            return;
        }
        this.f31383g.mo4118a(aVar.f31386c);
    }
}

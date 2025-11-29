package com.yalantis.ucrop.p338b;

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
import com.alipay.sdk.p113a.C1635b;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.yalantis.ucrop.model.ExifInfo;
import com.yalantis.ucrop.p337a.BitmapLoadCallback;
import com.yalantis.ucrop.p339c.BitmapLoadUtils;
import com.yalantis.ucrop.p339c.C6952e;
import java.io.Closeable;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import okhttp3.C7478ab;
import okhttp3.C7483ad;
import okhttp3.OkHttpClient;
import okio.BufferedSource;
import okio.Okio;
import okio.Sink;

/* renamed from: com.yalantis.ucrop.b.b */
/* loaded from: classes2.dex */
public class BitmapLoadTask extends AsyncTask<Void, Void, C6951a> {

    /* renamed from: a */
    private static final String f35003a = "BitmapWorkerTask";

    /* renamed from: b */
    private final Context f35004b;

    /* renamed from: c */
    private Uri f35005c;

    /* renamed from: d */
    private Uri f35006d;

    /* renamed from: e */
    private final int f35007e;

    /* renamed from: f */
    private final int f35008f;

    /* renamed from: g */
    private final BitmapLoadCallback f35009g;

    /* compiled from: BitmapLoadTask.java */
    /* renamed from: com.yalantis.ucrop.b.b$a */
    /* loaded from: classes2.dex */
    public static class C6951a {

        /* renamed from: a */
        Bitmap f35010a;

        /* renamed from: b */
        ExifInfo f35011b;

        /* renamed from: c */
        Exception f35012c;

        public C6951a(@NonNull Bitmap bitmap, @NonNull ExifInfo bVar) {
            this.f35010a = bitmap;
            this.f35011b = bVar;
        }

        public C6951a(@NonNull Exception exc) {
            this.f35012c = exc;
        }
    }

    public BitmapLoadTask(@NonNull Context context, @NonNull Uri uri, @Nullable Uri uri2, int i, int i2, BitmapLoadCallback bVar) {
        this.f35004b = context;
        this.f35005c = uri;
        this.f35006d = uri2;
        this.f35007e = i;
        this.f35008f = i2;
        this.f35009g = bVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @NonNull
    /* renamed from: a */
    public C6951a doInBackground(Void... voidArr) {
        if (this.f35005c == null) {
            return new C6951a(new NullPointerException("Input Uri cannot be null"));
        }
        try {
            m4171a();
            try {
                ParcelFileDescriptor openFileDescriptor = this.f35004b.getContentResolver().openFileDescriptor(this.f35005c, "r");
                if (openFileDescriptor != null) {
                    FileDescriptor fileDescriptor = openFileDescriptor.getFileDescriptor();
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = true;
                    BitmapFactory.decodeFileDescriptor(fileDescriptor, null, options);
                    if (options.outWidth == -1 || options.outHeight == -1) {
                        return new C6951a(new IllegalArgumentException("Bounds for bitmap could not be retrieved from the Uri: [" + this.f35005c + "]"));
                    }
                    options.inSampleSize = BitmapLoadUtils.m4158a(options, this.f35007e, this.f35008f);
                    boolean z = false;
                    options.inJustDecodeBounds = false;
                    Bitmap bitmap = null;
                    while (!z) {
                        try {
                            bitmap = BitmapFactory.decodeFileDescriptor(fileDescriptor, null, options);
                            z = true;
                        } catch (OutOfMemoryError e) {
                            Log.e(f35003a, "doInBackground: BitmapFactory.decodeFileDescriptor: ", e);
                            options.inSampleSize *= 2;
                        }
                    }
                    if (bitmap == null) {
                        return new C6951a(new IllegalArgumentException("Bitmap could not be decoded from the Uri: [" + this.f35005c + "]"));
                    }
                    if (Build.VERSION.SDK_INT >= 16) {
                        BitmapLoadUtils.m4157a(openFileDescriptor);
                    }
                    int a = BitmapLoadUtils.m4161a(this.f35004b, this.f35005c);
                    int a2 = BitmapLoadUtils.m4163a(a);
                    int b = BitmapLoadUtils.m4156b(a);
                    ExifInfo bVar = new ExifInfo(a, a2, b);
                    Matrix matrix = new Matrix();
                    if (a2 != 0) {
                        matrix.preRotate(a2);
                    }
                    if (b != 1) {
                        matrix.postScale(b, 1.0f);
                    }
                    if (!matrix.isIdentity()) {
                        return new C6951a(BitmapLoadUtils.m4159a(bitmap, matrix), bVar);
                    }
                    return new C6951a(bitmap, bVar);
                }
                return new C6951a(new NullPointerException("ParcelFileDescriptor was null for given Uri: [" + this.f35005c + "]"));
            } catch (FileNotFoundException e2) {
                return new C6951a(e2);
            }
        } catch (IOException | NullPointerException e3) {
            return new C6951a(e3);
        }
    }

    /* renamed from: a */
    private void m4171a() throws NullPointerException, IOException {
        String scheme = this.f35005c.getScheme();
        Log.d(f35003a, "Uri scheme: " + scheme);
        if ("http".equals(scheme) || C1635b.f11118a.equals(scheme)) {
            try {
                m4166b(this.f35005c, this.f35006d);
            } catch (IOException | NullPointerException e) {
                Log.e(f35003a, "Downloading failed", e);
                throw e;
            }
        } else if (FirebaseAnalytics.C4375b.f24926N.equals(scheme)) {
            String b = m4167b();
            if (TextUtils.isEmpty(b) || !new File(b).exists()) {
                try {
                    m4170a(this.f35005c, this.f35006d);
                } catch (IOException | NullPointerException e2) {
                    Log.e(f35003a, "Copying failed", e2);
                    throw e2;
                }
            } else {
                this.f35005c = Uri.fromFile(new File(b));
            }
        } else if (!"file".equals(scheme)) {
            Log.e(f35003a, "Invalid Uri scheme " + scheme);
            throw new IllegalArgumentException("Invalid Uri scheme" + scheme);
        }
    }

    /* renamed from: b */
    private String m4167b() {
        if (ContextCompat.m39726b(this.f35004b, "android.permission.READ_EXTERNAL_STORAGE") == 0) {
            return C6952e.m4147a(this.f35004b, this.f35005c);
        }
        return null;
    }

    /* renamed from: a */
    private void m4170a(@NonNull Uri uri, @Nullable Uri uri2) throws NullPointerException, IOException {
        Throwable th;
        InputStream inputStream;
        FileOutputStream fileOutputStream;
        Log.d(f35003a, "copyFile");
        if (uri2 != null) {
            FileOutputStream fileOutputStream2 = null;
            try {
                inputStream = this.f35004b.getContentResolver().openInputStream(uri);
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
                            BitmapLoadUtils.m4157a(fileOutputStream);
                            BitmapLoadUtils.m4157a(inputStream);
                            this.f35005c = this.f35006d;
                            return;
                        }
                    }
                } else {
                    throw new NullPointerException("InputStream for given input Uri is null");
                }
            } catch (Throwable th4) {
                th = th4;
                fileOutputStream2 = fileOutputStream;
                BitmapLoadUtils.m4157a(fileOutputStream2);
                BitmapLoadUtils.m4157a(inputStream);
                this.f35005c = this.f35006d;
                throw th;
            }
        } else {
            throw new NullPointerException("Output Uri is null - cannot copy image");
        }
    }

    /* renamed from: b */
    private void m4166b(@NonNull Uri uri, @Nullable Uri uri2) throws NullPointerException, IOException {
        Throwable th;
        Closeable closeable;
        C7483ad adVar;
        Log.d(f35003a, "downloadFile");
        if (uri2 != null) {
            OkHttpClient zVar = new OkHttpClient();
            BufferedSource eVar = null;
            try {
                C7483ad b = zVar.mo908a(new C7478ab.C7479a().m1878a(uri.toString()).m1864d()).mo1744b();
                try {
                    BufferedSource c = b.m1846h().mo1569c();
                    try {
                        OutputStream openOutputStream = this.f35004b.getContentResolver().openOutputStream(uri2);
                        if (openOutputStream != null) {
                            Sink a = Okio.m713a(openOutputStream);
                            c.mo661a(a);
                            BitmapLoadUtils.m4157a(c);
                            BitmapLoadUtils.m4157a(a);
                            if (b != null) {
                                BitmapLoadUtils.m4157a(b.m1846h());
                            }
                            zVar.m886v().m1111d();
                            this.f35005c = this.f35006d;
                            return;
                        }
                        throw new NullPointerException("OutputStream for given output Uri is null");
                    } catch (Throwable th2) {
                        th = th2;
                        adVar = b;
                        closeable = null;
                        eVar = c;
                        BitmapLoadUtils.m4157a(eVar);
                        BitmapLoadUtils.m4157a(closeable);
                        if (adVar != null) {
                            BitmapLoadUtils.m4157a(adVar.m1846h());
                        }
                        zVar.m886v().m1111d();
                        this.f35005c = this.f35006d;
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
    public void onPostExecute(@NonNull C6951a aVar) {
        if (aVar.f35012c == null) {
            BitmapLoadCallback bVar = this.f35009g;
            Bitmap bitmap = aVar.f35010a;
            ExifInfo bVar2 = aVar.f35011b;
            String path = this.f35005c.getPath();
            Uri uri = this.f35006d;
            bVar.mo4046a(bitmap, bVar2, path, uri == null ? null : uri.getPath());
            return;
        }
        this.f35009g.mo4045a(aVar.f35012c);
    }
}

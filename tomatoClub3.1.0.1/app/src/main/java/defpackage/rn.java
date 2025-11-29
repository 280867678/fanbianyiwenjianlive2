package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.v4.content.ContextCompat;
import android.text.TextUtils;
import android.util.Log;
import com.tomato.ucrop.model.b;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URL;

/* compiled from: BitmapLoadTask.java */
/* renamed from: rn  reason: default package */
/* loaded from: classes2.dex */
public class rn extends AsyncTask<Void, Void, a> {
    private final Context a;
    private Uri b;
    private Uri c;
    private final int d;
    private final int e;
    private final nn f;

    public rn(@NonNull Context context, @NonNull Uri uri, @Nullable Uri uri2, int i, int i2, nn nnVar) {
        this.a = context;
        this.b = uri;
        this.c = uri2;
        this.d = i;
        this.e = i2;
        this.f = nnVar;
    }

    private void b() throws NullPointerException, IOException {
        String uri = this.b.toString();
        Log.d("BitmapWorkerTask", "Uri scheme: " + uri);
        if (uri.startsWith("http") || uri.startsWith("https")) {
            try {
                b(this.b, this.c);
            } catch (IOException | NullPointerException e) {
                Log.e("BitmapWorkerTask", "Downloading failed", e);
                throw e;
            }
        } else {
            String a2 = a();
            if (TextUtils.isEmpty(a2) || !new File(a2).exists()) {
                try {
                    a(this.b, this.c);
                } catch (IOException | NullPointerException e2) {
                    Log.e("BitmapWorkerTask", "Copying failed", e2);
                    throw e2;
                }
            } else {
                this.b = Uri.fromFile(new File(a2));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @NonNull
    /* renamed from: a */
    public a doInBackground(Void... voidArr) {
        if (this.b == null) {
            return new a(new NullPointerException("Input Uri cannot be null"));
        }
        try {
            b();
            try {
                ParcelFileDescriptor openFileDescriptor = this.a.getContentResolver().openFileDescriptor(this.b, "r");
                if (openFileDescriptor != null) {
                    FileDescriptor fileDescriptor = openFileDescriptor.getFileDescriptor();
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = true;
                    BitmapFactory.decodeFileDescriptor(fileDescriptor, null, options);
                    if (options.outWidth == -1 || options.outHeight == -1) {
                        return new a(new IllegalArgumentException("Bounds for bitmap could not be retrieved from the Uri: [" + this.b + "]"));
                    }
                    options.inSampleSize = sn.a(options, this.d, this.e);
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
                        return new a(new IllegalArgumentException("Bitmap could not be decoded from the Uri: [" + this.b + "]"));
                    }
                    if (Build.VERSION.SDK_INT >= 16) {
                        sn.a(openFileDescriptor);
                    }
                    int a2 = sn.a(this.a, this.b);
                    int a3 = sn.a(a2);
                    int b = sn.b(a2);
                    b bVar = new b(a2, a3, b);
                    Matrix matrix = new Matrix();
                    if (a3 != 0) {
                        matrix.preRotate(a3);
                    }
                    if (b != 1) {
                        matrix.postScale(b, 1.0f);
                    }
                    if (!matrix.isIdentity()) {
                        return new a(sn.a(bitmap, matrix), bVar);
                    }
                    return new a(bitmap, bVar);
                }
                return new a(new NullPointerException("ParcelFileDescriptor was null for given Uri: [" + this.b + "]"));
            } catch (FileNotFoundException e2) {
                return new a(e2);
            }
        } catch (IOException | NullPointerException e3) {
            return new a(e3);
        }
    }

    /* compiled from: BitmapLoadTask.java */
    /* renamed from: rn$a */
    /* loaded from: classes2.dex */
    public static class a {
        Bitmap a;
        b b;
        Exception c;

        public a(@NonNull Bitmap bitmap, @NonNull b bVar) {
            this.a = bitmap;
            this.b = bVar;
        }

        public a(@NonNull Exception exc) {
            this.c = exc;
        }
    }

    private void b(@NonNull Uri uri, @Nullable Uri uri2) throws NullPointerException, IOException {
        Log.d("BitmapWorkerTask", "downloadFile");
        if (uri2 != null) {
            try {
                URL url = new URL(uri.toString());
                byte[] bArr = new byte[1024];
                BufferedInputStream bufferedInputStream = new BufferedInputStream(url.openStream());
                OutputStream openOutputStream = this.a.getContentResolver().openOutputStream(uri2);
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(openOutputStream);
                while (true) {
                    int read = bufferedInputStream.read(bArr);
                    if (read <= -1) {
                        break;
                    }
                    bufferedOutputStream.write(bArr, 0, read);
                }
                bufferedOutputStream.flush();
                bufferedOutputStream.close();
                bufferedInputStream.close();
                openOutputStream.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
            this.b = this.c;
            return;
        }
        throw new NullPointerException("Output Uri is null - cannot download image");
    }

    private String a() {
        if (ContextCompat.checkSelfPermission(this.a, "android.permission.READ_EXTERNAL_STORAGE") == 0) {
            return wn.a(this.a, this.b);
        }
        return null;
    }

    private void a(@NonNull Uri uri, @Nullable Uri uri2) throws NullPointerException, IOException {
        Throwable th;
        InputStream inputStream;
        FileOutputStream fileOutputStream;
        Log.d("BitmapWorkerTask", "copyFile");
        if (uri2 != null) {
            FileOutputStream fileOutputStream2 = null;
            try {
                inputStream = this.a.getContentResolver().openInputStream(uri);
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
                            sn.a(fileOutputStream);
                            sn.a(inputStream);
                            this.b = this.c;
                            return;
                        }
                    }
                } else {
                    throw new NullPointerException("InputStream for given input Uri is null");
                }
            } catch (Throwable th4) {
                th = th4;
                fileOutputStream2 = fileOutputStream;
                sn.a(fileOutputStream2);
                sn.a(inputStream);
                this.b = this.c;
                throw th;
            }
        } else {
            throw new NullPointerException("Output Uri is null - cannot copy image");
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onPostExecute(@NonNull a aVar) {
        Exception exc = aVar.c;
        if (exc == null) {
            nn nnVar = this.f;
            Bitmap bitmap = aVar.a;
            b bVar = aVar.b;
            String path = this.b.getPath();
            Uri uri = this.c;
            nnVar.a(bitmap, bVar, path, uri == null ? null : uri.getPath());
            return;
        }
        this.f.onFailure(exc);
    }
}

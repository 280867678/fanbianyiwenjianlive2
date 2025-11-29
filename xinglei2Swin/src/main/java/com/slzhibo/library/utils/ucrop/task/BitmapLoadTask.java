package com.slzhibo.library.utils.ucrop.task;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapFactory.Options;
import android.graphics.Matrix;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build.VERSION;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.facebook.common.util.UriUtil;
import com.slzhibo.library.utils.ucrop.callback.BitmapLoadCallback;
import com.slzhibo.library.utils.ucrop.model.ExifInfo;
import com.slzhibo.library.utils.ucrop.util.BitmapLoadUtils;
import com.slzhibo.library.utils.ucrop.util.FileUtils;
import com.yanzhenjie.permission.Permission;
import java.io.Closeable;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.IOException;
import okhttp3.OkHttpClient;
import okhttp3.Request$Builder;
import okhttp3.Response;
import okio.Okio;

public class BitmapLoadTask extends AsyncTask<Void, Void, BitmapWorkerResult> {
    private static final String TAG = "BitmapWorkerTask";
    private final BitmapLoadCallback mBitmapLoadCallback;
    private final Context mContext;
    private Uri mInputUri;
    private Uri mOutputUri;
    private final int mRequiredHeight;
    private final int mRequiredWidth;

    public static class BitmapWorkerResult {
        Bitmap mBitmapResult;
        Exception mBitmapWorkerException;
        ExifInfo mExifInfo;

        public BitmapWorkerResult(@NonNull Bitmap bitmap, @NonNull ExifInfo exifInfo) {
            this.mBitmapResult = bitmap;
            this.mExifInfo = exifInfo;
        }

        public BitmapWorkerResult(@NonNull Exception exception) {
            this.mBitmapWorkerException = exception;
        }
    }

    public BitmapLoadTask(@NonNull Context context, @NonNull Uri uri, @Nullable Uri uri2, int i, int i2, BitmapLoadCallback bitmapLoadCallback) {
        this.mContext = context;
        this.mInputUri = uri;
        this.mOutputUri = uri2;
        this.mRequiredWidth = i;
        this.mRequiredHeight = i2;
        this.mBitmapLoadCallback = bitmapLoadCallback;
    }

    @NonNull
    protected BitmapWorkerResult doInBackground(Void... voidArr) {
        if (this.mInputUri == null) {
            return new BitmapWorkerResult(new NullPointerException("Input Uri cannot be null"));
        }
        try {
            processInputUri();
            try {
                voidArr = this.mContext.getContentResolver().openFileDescriptor(this.mInputUri, "r");
                String str = "]";
                StringBuilder stringBuilder;
                if (voidArr != null) {
                    FileDescriptor fileDescriptor = voidArr.getFileDescriptor();
                    Options options = new Options();
                    options.inJustDecodeBounds = true;
                    BitmapFactory.decodeFileDescriptor(fileDescriptor, null, options);
                    if (options.outWidth != -1) {
                        if (options.outHeight != -1) {
                            options.inSampleSize = BitmapLoadUtils.calculateInSampleSize(options, this.mRequiredWidth, this.mRequiredHeight);
                            boolean z = false;
                            options.inJustDecodeBounds = false;
                            Bitmap bitmap = null;
                            while (!z) {
                                try {
                                    bitmap = BitmapFactory.decodeFileDescriptor(fileDescriptor, null, options);
                                    z = true;
                                } catch (Throwable e) {
                                    Log.e(TAG, "doInBackground: BitmapFactory.decodeFileDescriptor: ", e);
                                    options.inSampleSize *= 2;
                                }
                            }
                            if (bitmap == null) {
                                stringBuilder = new StringBuilder();
                                stringBuilder.append("Bitmap could not be decoded from the Uri: [");
                                stringBuilder.append(this.mInputUri);
                                stringBuilder.append(str);
                                return new BitmapWorkerResult(new IllegalArgumentException(stringBuilder.toString()));
                            }
                            if (VERSION.SDK_INT >= 16) {
                                BitmapLoadUtils.close(voidArr);
                            }
                            voidArr = BitmapLoadUtils.getExifOrientation(this.mContext, this.mInputUri);
                            int exifToDegrees = BitmapLoadUtils.exifToDegrees(voidArr);
                            int exifToTranslation = BitmapLoadUtils.exifToTranslation(voidArr);
                            ExifInfo exifInfo = new ExifInfo(voidArr, exifToDegrees, exifToTranslation);
                            voidArr = new Matrix();
                            if (exifToDegrees != 0) {
                                voidArr.preRotate((float) exifToDegrees);
                            }
                            if (exifToTranslation != 1) {
                                voidArr.postScale((float) exifToTranslation, 1.0f);
                            }
                            if (voidArr.isIdentity()) {
                                return new BitmapWorkerResult(bitmap, exifInfo);
                            }
                            return new BitmapWorkerResult(BitmapLoadUtils.transformBitmap(bitmap, voidArr), exifInfo);
                        }
                    }
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("Bounds for bitmap could not be retrieved from the Uri: [");
                    stringBuilder.append(this.mInputUri);
                    stringBuilder.append(str);
                    return new BitmapWorkerResult(new IllegalArgumentException(stringBuilder.toString()));
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("ParcelFileDescriptor was null for given Uri: [");
                stringBuilder.append(this.mInputUri);
                stringBuilder.append(str);
                return new BitmapWorkerResult(new NullPointerException(stringBuilder.toString()));
            } catch (Void[] voidArr2) {
                return new BitmapWorkerResult(voidArr2);
            }
        } catch (NullPointerException e2) {
            voidArr2 = e2;
            return new BitmapWorkerResult(voidArr2);
        } catch (IOException e3) {
            voidArr2 = e3;
            return new BitmapWorkerResult(voidArr2);
        }
    }

    private void processInputUri() throws NullPointerException, IOException {
        Throwable e;
        String scheme = this.mInputUri.getScheme();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Uri scheme: ");
        stringBuilder.append(scheme);
        String stringBuilder2 = stringBuilder.toString();
        String str = TAG;
        Log.d(str, stringBuilder2);
        if (!"http".equals(scheme)) {
            if (!"https".equals(scheme)) {
                if (UriUtil.LOCAL_CONTENT_SCHEME.equals(scheme)) {
                    scheme = getFilePath();
                    if (TextUtils.isEmpty(scheme) || !new File(scheme).exists()) {
                        try {
                            copyFile(this.mInputUri, this.mOutputUri);
                            return;
                        } catch (NullPointerException e2) {
                            e = e2;
                            Log.e(str, "Copying failed", e);
                            throw e;
                        } catch (IOException e3) {
                            e = e3;
                            Log.e(str, "Copying failed", e);
                            throw e;
                        }
                    }
                    this.mInputUri = Uri.fromFile(new File(scheme));
                    return;
                } else if (!"file".equals(scheme)) {
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("Invalid Uri scheme ");
                    stringBuilder.append(scheme);
                    Log.e(str, stringBuilder.toString());
                    StringBuilder stringBuilder3 = new StringBuilder();
                    stringBuilder3.append("Invalid Uri scheme");
                    stringBuilder3.append(scheme);
                    throw new IllegalArgumentException(stringBuilder3.toString());
                } else {
                    return;
                }
            }
        }
        try {
            downloadFile(this.mInputUri, this.mOutputUri);
            return;
        } catch (NullPointerException e4) {
            e = e4;
        } catch (IOException e5) {
            e = e5;
        }
        Log.e(str, "Downloading failed", e);
        throw e;
    }

    private String getFilePath() {
        return ContextCompat.checkSelfPermission(this.mContext, Permission.READ_EXTERNAL_STORAGE) == 0 ? FileUtils.getPath(this.mContext, this.mInputUri) : null;
    }

    private void copyFile(@NonNull Uri uri, @Nullable Uri uri2) throws NullPointerException, IOException {
        Log.d(TAG, "copyFile");
        if (uri2 != null) {
            Closeable closeable = null;
            try {
                uri = this.mContext.getContentResolver().openInputStream(uri);
                try {
                    Closeable fileOutputStream = new FileOutputStream(new File(uri2.getPath()));
                    if (uri != null) {
                        try {
                            uri2 = new byte[1024];
                            while (true) {
                                int read = uri.read(uri2);
                                if (read > 0) {
                                    fileOutputStream.write(uri2, 0, read);
                                } else {
                                    BitmapLoadUtils.close(fileOutputStream);
                                    BitmapLoadUtils.close(uri);
                                    this.mInputUri = this.mOutputUri;
                                    return;
                                }
                            }
                        } catch (Throwable th) {
                            uri2 = th;
                            closeable = fileOutputStream;
                            BitmapLoadUtils.close(closeable);
                            BitmapLoadUtils.close(uri);
                            this.mInputUri = this.mOutputUri;
                            throw uri2;
                        }
                    }
                    throw new NullPointerException("InputStream for given input Uri is null");
                } catch (Throwable th2) {
                    uri2 = th2;
                    BitmapLoadUtils.close(closeable);
                    BitmapLoadUtils.close(uri);
                    this.mInputUri = this.mOutputUri;
                    throw uri2;
                }
            } catch (Throwable th3) {
                uri2 = th3;
                uri = null;
                BitmapLoadUtils.close(closeable);
                BitmapLoadUtils.close(uri);
                this.mInputUri = this.mOutputUri;
                throw uri2;
            }
        }
        throw new NullPointerException("Output Uri is null - cannot copy image");
    }

    private void downloadFile(@NonNull Uri uri, @Nullable Uri uri2) throws NullPointerException, IOException {
        Closeable source;
        Response response;
        Log.d(TAG, "downloadFile");
        if (uri2 != null) {
            OkHttpClient okHttpClient = new OkHttpClient();
            Closeable closeable = null;
            try {
                uri = okHttpClient.newCall(new Request$Builder().url(uri.toString()).build()).execute();
                try {
                    source = uri.body().source();
                } catch (Throwable th) {
                    uri2 = th;
                    response = uri;
                    uri = null;
                    BitmapLoadUtils.close(closeable);
                    BitmapLoadUtils.close(uri);
                    if (response != null) {
                        BitmapLoadUtils.close(response.body());
                    }
                    okHttpClient.dispatcher().cancelAll();
                    this.mInputUri = this.mOutputUri;
                    throw uri2;
                }
                try {
                    uri2 = this.mContext.getContentResolver().openOutputStream(uri2);
                    if (uri2 != null) {
                        closeable = Okio.sink(uri2);
                        source.readAll(closeable);
                        BitmapLoadUtils.close(source);
                        BitmapLoadUtils.close(closeable);
                        if (uri != null) {
                            BitmapLoadUtils.close(uri.body());
                        }
                        okHttpClient.dispatcher().cancelAll();
                        this.mInputUri = this.mOutputUri;
                        return;
                    }
                    throw new NullPointerException("OutputStream for given output Uri is null");
                } catch (Throwable th2) {
                    uri2 = th2;
                    Closeable closeable2 = source;
                    response = uri;
                    uri = null;
                    closeable = closeable2;
                    BitmapLoadUtils.close(closeable);
                    BitmapLoadUtils.close(uri);
                    if (response != null) {
                        BitmapLoadUtils.close(response.body());
                    }
                    okHttpClient.dispatcher().cancelAll();
                    this.mInputUri = this.mOutputUri;
                    throw uri2;
                }
            } catch (Throwable th3) {
                uri2 = th3;
                uri = null;
                response = uri;
                BitmapLoadUtils.close(closeable);
                BitmapLoadUtils.close(uri);
                if (response != null) {
                    BitmapLoadUtils.close(response.body());
                }
                okHttpClient.dispatcher().cancelAll();
                this.mInputUri = this.mOutputUri;
                throw uri2;
            }
        }
        throw new NullPointerException("Output Uri is null - cannot download image");
    }

    protected void onPostExecute(@NonNull BitmapWorkerResult bitmapWorkerResult) {
        Exception exception = bitmapWorkerResult.mBitmapWorkerException;
        if (exception == null) {
            BitmapLoadCallback bitmapLoadCallback = this.mBitmapLoadCallback;
            Bitmap bitmap = bitmapWorkerResult.mBitmapResult;
            bitmapWorkerResult = bitmapWorkerResult.mExifInfo;
            String path = this.mInputUri.getPath();
            Uri uri = this.mOutputUri;
            bitmapLoadCallback.onBitmapLoaded(bitmap, bitmapWorkerResult, path, uri == null ? null : uri.getPath());
            return;
        }
        this.mBitmapLoadCallback.onFailure(exception);
    }
}

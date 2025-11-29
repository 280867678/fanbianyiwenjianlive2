package com.yalantis.ucrop.task;

import a.b.a.g0;
import a.b.a.h0;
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
import com.pgl.sys.ces.out.ISdkLite;
import com.yalantis.ucrop.callback.BitmapLoadCallback;
import com.yalantis.ucrop.model.ExifInfo;
import com.yalantis.ucrop.util.BitmapLoadUtils;
import com.yalantis.ucrop.util.FileUtils;
import g.c0;
import g.e0;
import g.z;
import h.e;
import h.p;
import h.x;
import java.io.Closeable;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* loaded from: classes.dex */
public class BitmapLoadTask extends AsyncTask<Void, Void, BitmapWorkerResult> {
    private static final String TAG = "BitmapWorkerTask";
    private final BitmapLoadCallback mBitmapLoadCallback;
    private final Context mContext;
    private Uri mInputUri;
    private Uri mOutputUri;
    private final int mRequiredHeight;
    private final int mRequiredWidth;

    public BitmapLoadTask(@g0 Context context, @g0 Uri uri, @h0 Uri uri2, int i2, int i3, BitmapLoadCallback bitmapLoadCallback) {
        this.mContext = context;
        this.mInputUri = uri;
        this.mOutputUri = uri2;
        this.mRequiredWidth = i2;
        this.mRequiredHeight = i3;
        this.mBitmapLoadCallback = bitmapLoadCallback;
    }

    private void copyFile(@g0 Uri uri, @h0 Uri uri2) throws NullPointerException, IOException {
        Throwable th;
        InputStream inputStream;
        FileOutputStream fileOutputStream;
        Log.d(m5293("淓\uf1a2姗ﾒ淰\uf1bb姴ﾐ淣\uf1a0姆ﾍ淅\uf1aa姐ﾔ").intern(), m5293("淲\uf1a4姓ﾆ淗\uf1a2姏ﾚ").intern());
        if (uri2 != null) {
            FileOutputStream fileOutputStream2 = null;
            try {
                inputStream = this.mContext.getContentResolver().openInputStream(uri);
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
                            BitmapLoadUtils.close(fileOutputStream);
                            BitmapLoadUtils.close(inputStream);
                            this.mInputUri = this.mOutputUri;
                            return;
                        }
                    }
                } else {
                    throw new NullPointerException(m5293("淘\uf1a5姓ﾊ淥\uf198姗ﾍ淴\uf1aa姎\uffdf混\uf1a4姑\uffdf淶\uf1a2姕ﾚ淿\uf1eb姊ﾑ淡\uf1be姗\uffdf淄\uf1b9姊\uffdf淸\uf1b8妃ﾑ淤\uf1a7姏").intern());
                }
            } catch (Throwable th4) {
                th = th4;
                fileOutputStream2 = fileOutputStream;
                BitmapLoadUtils.close(fileOutputStream2);
                BitmapLoadUtils.close(inputStream);
                this.mInputUri = this.mOutputUri;
                throw th;
            }
        } else {
            throw new NullPointerException(m5293("淞\uf1be姗ﾏ淤\uf1bf妃ﾪ淣\uf1a2妃ﾖ淢\uf1eb姍ﾊ淽\uf1a7妃ￒ涱\uf1a8姂ﾑ淿\uf1a4姗\uffdf淲\uf1a4姓ﾆ涱\uf1a2姎ﾞ淶\uf1ae").intern());
        }
    }

    private void downloadFile(@g0 Uri uri, @h0 Uri uri2) throws NullPointerException, IOException {
        Throwable th;
        Closeable closeable;
        e0 e0Var;
        e0 V;
        e E;
        Log.d(m5293("淓\uf1a2姗ﾒ淰\uf1bb姴ﾐ淣\uf1a0姆ﾍ淅\uf1aa姐ﾔ").intern(), m5293("淵\uf1a4委ﾑ淽\uf1a4姂ﾛ淗\uf1a2姏ﾚ").intern());
        if (uri2 != null) {
            z zVar = new z();
            e eVar = null;
            try {
                V = zVar.a(new c0.a().b(uri.toString()).a()).V();
                try {
                    E = V.z().E();
                } catch (Throwable th2) {
                    th = th2;
                    e0Var = V;
                    closeable = null;
                }
            } catch (Throwable th3) {
                th = th3;
                closeable = null;
                e0Var = null;
            }
            try {
                OutputStream openOutputStream = this.mContext.getContentResolver().openOutputStream(uri2);
                if (openOutputStream != null) {
                    x a2 = p.a(openOutputStream);
                    E.a(a2);
                    BitmapLoadUtils.close(E);
                    BitmapLoadUtils.close(a2);
                    if (V != null) {
                        BitmapLoadUtils.close(V.z());
                    }
                    zVar.i().a();
                    this.mInputUri = this.mOutputUri;
                    return;
                }
                throw new NullPointerException(m5293("淞\uf1be姗ﾏ淤\uf1bf姰ﾋ淣\uf1ae姂ﾒ涱\uf1ad姌ﾍ涱\uf1ac姊ﾉ淴\uf1a5妃ﾐ淤\uf1bf姓ﾊ淥\uf1eb姶ﾍ淸\uf1eb姊ﾌ涱\uf1a5姖ﾓ淽").intern());
            } catch (Throwable th4) {
                th = th4;
                e0Var = V;
                closeable = null;
                eVar = E;
                BitmapLoadUtils.close(eVar);
                BitmapLoadUtils.close(closeable);
                if (e0Var != null) {
                    BitmapLoadUtils.close(e0Var.z());
                }
                zVar.i().a();
                this.mInputUri = this.mOutputUri;
                throw th;
            }
        } else {
            throw new NullPointerException(m5293("淞\uf1be姗ﾏ淤\uf1bf妃ﾪ淣\uf1a2妃ﾖ淢\uf1eb姍ﾊ淽\uf1a7妃ￒ涱\uf1a8姂ﾑ淿\uf1a4姗\uffdf淵\uf1a4委ﾑ淽\uf1a4姂ﾛ涱\uf1a2姎ﾞ淶\uf1ae").intern());
        }
    }

    private void processInputUri() throws NullPointerException, IOException {
        String scheme = this.mInputUri.getScheme();
        String intern = m5293("淓\uf1a2姗ﾒ淰\uf1bb姴ﾐ淣\uf1a0姆ﾍ淅\uf1aa姐ﾔ").intern();
        Log.d(intern, m5293("淄\uf1b9姊\uffdf淢\uf1a8始ﾚ淼\uf1ae妙\uffdf").intern() + scheme);
        if (m5293("淹\uf1bf姗ﾏ").intern().equals(scheme) || m5293("淹\uf1bf姗ﾏ淢").intern().equals(scheme)) {
            try {
                downloadFile(this.mInputUri, this.mOutputUri);
            } catch (IOException | NullPointerException e2) {
                Log.e(intern, m5293("淕\uf1a4委ﾑ淽\uf1a4姂ﾛ淸\uf1a5姄\uffdf混\uf1aa姊ﾓ淴\uf1af").intern(), e2);
                throw e2;
            }
        } else if (m5293("淲\uf1a4姍ﾋ淴\uf1a5姗").intern().equals(scheme)) {
            String path = FileUtils.getPath(this.mContext, this.mInputUri);
            if (TextUtils.isEmpty(path) || !new File(path).exists()) {
                try {
                    copyFile(this.mInputUri, this.mOutputUri);
                } catch (IOException | NullPointerException e3) {
                    Log.e(intern, m5293("淒\uf1a4姓ﾆ淸\uf1a5姄\uffdf混\uf1aa姊ﾓ淴\uf1af").intern(), e3);
                    throw e3;
                }
            } else {
                this.mInputUri = Uri.fromFile(new File(path));
            }
        } else if (!m5293("混\uf1a2姏ﾚ").intern().equals(scheme)) {
            Log.e(intern, m5293("淘\uf1a5姕ﾞ淽\uf1a2姇\uffdf淄\uf1b9姊\uffdf淢\uf1a8始ﾚ淼\uf1ae妃").intern() + scheme);
            throw new IllegalArgumentException(m5293("淘\uf1a5姕ﾞ淽\uf1a2姇\uffdf淄\uf1b9姊\uffdf淢\uf1a8始ﾚ淼\uf1ae").intern() + scheme);
        }
    }

    /* renamed from: ًًًٌٌٍٍََِِّّْْٟٜٟٟٟٕٜٜٜٓٛٞٞٓٝٚٔٛٗٚٙٗٝٙٝ  reason: not valid java name and contains not printable characters */
    private static int m5292(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 505026004;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًًٌٌٌٌٍَََُِِّْْْٖٖٖٟٜٚٝٞٗٞٛ٘ٞٙ٘٘ٓٙٛٗٗ  reason: not valid java name and contains not printable characters */
    private static String m5293(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 28049));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 61899));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 22947));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @g0
    public BitmapWorkerResult doInBackground(Void... voidArr) {
        if (this.mInputUri == null) {
            return new BitmapWorkerResult(new NullPointerException(m5293("淘\uf1a5姓ﾊ淥\uf1eb姶ﾍ淸\uf1eb姀ﾞ淿\uf1a5姌ﾋ涱\uf1a9姆\uffdf淿\uf1be姏ﾓ").intern()));
        }
        try {
            processInputUri();
            try {
                ParcelFileDescriptor openFileDescriptor = this.mContext.getContentResolver().openFileDescriptor(this.mInputUri, m5293("淣").intern());
                String intern = m5293("淌").intern();
                if (openFileDescriptor != null) {
                    FileDescriptor fileDescriptor = openFileDescriptor.getFileDescriptor();
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = true;
                    BitmapFactory.decodeFileDescriptor(fileDescriptor, null, options);
                    if (options.outWidth == -1 || options.outHeight == -1) {
                        return new BitmapWorkerResult(new IllegalArgumentException(m5293("淓\uf1a4姖ﾑ淵\uf1b8妃ﾙ淾\uf1b9妃ﾝ淸\uf1bf姎ﾞ淡\uf1eb姀ﾐ淤\uf1a7姇\uffdf淿\uf1a4姗\uffdf淳\uf1ae妃ﾍ淴\uf1bf姑ﾖ淴\uf1bd姆ﾛ涱\uf1ad姑ﾐ淼\uf1eb姗ﾗ淴\uf1eb姶ﾍ淸\uf1f1妃ﾤ").intern() + this.mInputUri + intern));
                    }
                    options.inSampleSize = BitmapLoadUtils.calculateInSampleSize(options, this.mRequiredWidth, this.mRequiredHeight);
                    boolean z = false;
                    options.inJustDecodeBounds = false;
                    Bitmap bitmap = null;
                    while (!z) {
                        try {
                            bitmap = BitmapFactory.decodeFileDescriptor(fileDescriptor, null, options);
                            z = true;
                        } catch (OutOfMemoryError e2) {
                            Log.e(m5293("淓\uf1a2姗ﾒ淰\uf1bb姴ﾐ淣\uf1a0姆ﾍ淅\uf1aa姐ﾔ").intern(), m5293("淵\uf1a4姪ﾑ淓\uf1aa姀ﾔ淶\uf1b9姌ﾊ淿\uf1af妙\uffdf淓\uf1a2姗ﾒ淰\uf1bb姥ﾞ淲\uf1bf姌ﾍ淨\uf1e5姇ﾚ淲\uf1a4姇ﾚ淗\uf1a2姏ﾚ淕\uf1ae姐ﾜ淣\uf1a2姓ﾋ淾\uf1b9妙\uffdf").intern(), e2);
                            options.inSampleSize *= 2;
                        }
                    }
                    if (bitmap == null) {
                        return new BitmapWorkerResult(new IllegalArgumentException(m5293("淓\uf1a2姗ﾒ淰\uf1bb妃ﾜ淾\uf1be姏ﾛ涱\uf1a5姌ﾋ涱\uf1a9姆\uffdf淵\uf1ae姀ﾐ淵\uf1ae姇\uffdf混\uf1b9姌ﾒ涱\uf1bf始ﾚ涱\uf19e姑ﾖ涫\uf1eb姸").intern() + this.mInputUri + intern));
                    }
                    if (Build.VERSION.SDK_INT >= 16) {
                        BitmapLoadUtils.close(openFileDescriptor);
                    }
                    int exifOrientation = BitmapLoadUtils.getExifOrientation(this.mContext, this.mInputUri);
                    int exifToDegrees = BitmapLoadUtils.exifToDegrees(exifOrientation);
                    int exifToTranslation = BitmapLoadUtils.exifToTranslation(exifOrientation);
                    ExifInfo exifInfo = new ExifInfo(exifOrientation, exifToDegrees, exifToTranslation);
                    Matrix matrix = new Matrix();
                    if (exifToDegrees != 0) {
                        matrix.preRotate(exifToDegrees);
                    }
                    if (exifToTranslation != 1) {
                        matrix.postScale(exifToTranslation, 1.0f);
                    }
                    if (!matrix.isIdentity()) {
                        return new BitmapWorkerResult(BitmapLoadUtils.transformBitmap(bitmap, matrix), exifInfo);
                    }
                    return new BitmapWorkerResult(bitmap, exifInfo);
                }
                return new BitmapWorkerResult(new NullPointerException(m5293("淁\uf1aa姑ﾜ淴\uf1a7姥ﾖ淽\uf1ae姧ﾚ淢\uf1a8姑ﾖ淡\uf1bf姌ﾍ涱\uf1bc姂ﾌ涱\uf1a5姖ﾓ淽\uf1eb姅ﾐ淣\uf1eb姄ﾖ淧\uf1ae姍\uffdf淄\uf1b9姊ￅ涱\uf190").intern() + this.mInputUri + intern));
            } catch (FileNotFoundException e3) {
                return new BitmapWorkerResult(e3);
            }
        } catch (IOException | NullPointerException e4) {
            return new BitmapWorkerResult(e4);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void onPostExecute(@g0 BitmapWorkerResult bitmapWorkerResult) {
        Exception exc = bitmapWorkerResult.mBitmapWorkerException;
        if (exc == null) {
            BitmapLoadCallback bitmapLoadCallback = this.mBitmapLoadCallback;
            Bitmap bitmap = bitmapWorkerResult.mBitmapResult;
            ExifInfo exifInfo = bitmapWorkerResult.mExifInfo;
            String path = this.mInputUri.getPath();
            Uri uri = this.mOutputUri;
            bitmapLoadCallback.onBitmapLoaded(bitmap, exifInfo, path, uri == null ? null : uri.getPath());
            return;
        }
        this.mBitmapLoadCallback.onFailure(exc);
    }

    /* loaded from: classes.dex */
    public static class BitmapWorkerResult {
        Bitmap mBitmapResult;
        Exception mBitmapWorkerException;
        ExifInfo mExifInfo;

        public BitmapWorkerResult(@g0 Bitmap bitmap, @g0 ExifInfo exifInfo) {
            this.mBitmapResult = bitmap;
            this.mExifInfo = exifInfo;
        }

        /* renamed from: ًًًٌٌٌٌٌٍٍٍٍَُُِِْٜٕٕٟٜٜٟٞٙٙ٘ٝٝٓٛٛٛٛٗٙٗ٘  reason: not valid java name and contains not printable characters */
        private static String m5294(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 54874));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 25118));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 56625));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌَُِِّْٜٜٕٖٖٕٕٕٜٜٕٜٟ٘ٗٔٛ٘ٔٝٙ٘ٛٞ٘ٙٗ٘ٔٓٝ  reason: not valid java name and contains not printable characters */
        private static int m5295(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1185306017);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        public BitmapWorkerResult(@g0 Exception exc) {
            this.mBitmapWorkerException = exc;
        }
    }
}

package androidx.camera.core;

import android.content.ContentValues;
import android.net.Uri;
import android.os.Build.VERSION;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.core.ImageCapture.OutputFileOptions;
import androidx.camera.core.ImageCapture.OutputFileResults;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.concurrent.Executor;

final class ImageSaver implements Runnable {
    private static final int COPY_BUFFER_SIZE = 1024;
    private static final int NOT_PENDING = 0;
    private static final int PENDING = 1;
    private static final String TAG = "ImageSaver";
    private static final String TEMP_FILE_PREFIX = "CameraX";
    private static final String TEMP_FILE_SUFFIX = ".tmp";
    final OnImageSavedCallback mCallback;
    private final Executor mExecutor;
    private final ImageProxy mImage;
    private final int mOrientation;
    @NonNull
    private final OutputFileOptions mOutputFileOptions;

    public interface OnImageSavedCallback {
        void onError(SaveError saveError, String str, @Nullable Throwable th);

        void onImageSaved(@NonNull OutputFileResults outputFileResults);
    }

    /* renamed from: androidx.camera.core.ImageSaver$1 */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$androidx$camera$core$ImageUtil$CodecFailedException$FailureType = new int[FailureType.values().length];

        static {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r0 = androidx.camera.core.ImageUtil.CodecFailedException.FailureType.values();
            r0 = r0.length;
            r0 = new int[r0];
            $SwitchMap$androidx$camera$core$ImageUtil$CodecFailedException$FailureType = r0;
            r0 = $SwitchMap$androidx$camera$core$ImageUtil$CodecFailedException$FailureType;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = androidx.camera.core.ImageUtil.CodecFailedException.FailureType.ENCODE_FAILED;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0014 }
            r2 = 1;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0014 }
        L_0x0014:
            r0 = $SwitchMap$androidx$camera$core$ImageUtil$CodecFailedException$FailureType;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = androidx.camera.core.ImageUtil.CodecFailedException.FailureType.DECODE_FAILED;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x001f }
            r2 = 2;	 Catch:{ NoSuchFieldError -> 0x001f }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x001f }
        L_0x001f:
            r0 = $SwitchMap$androidx$camera$core$ImageUtil$CodecFailedException$FailureType;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = androidx.camera.core.ImageUtil.CodecFailedException.FailureType.UNKNOWN;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x002a }
            r2 = 3;	 Catch:{ NoSuchFieldError -> 0x002a }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x002a }
        L_0x002a:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.ImageSaver.1.<clinit>():void");
        }
    }

    public enum SaveError {
        FILE_IO_FAILED,
        ENCODE_FAILED,
        CROP_FAILED,
        UNKNOWN
    }

    ImageSaver(ImageProxy imageProxy, @NonNull OutputFileOptions outputFileOptions, int i, Executor executor, OnImageSavedCallback onImageSavedCallback) {
        this.mImage = imageProxy;
        this.mOutputFileOptions = outputFileOptions;
        this.mOrientation = i;
        this.mCallback = onImageSavedCallback;
        this.mExecutor = executor;
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void run() {
        /*
        r9 = this;
        r0 = r9.isSaveToFile();	 Catch:{ IOException -> 0x017e }
        if (r0 == 0) goto L_0x000d;
    L_0x0006:
        r0 = r9.mOutputFileOptions;	 Catch:{ IOException -> 0x017e }
        r0 = r0.getFile();	 Catch:{ IOException -> 0x017e }
        goto L_0x0015;
    L_0x000d:
        r0 = "CameraX";
        r1 = ".tmp";
        r0 = java.io.File.createTempFile(r0, r1);	 Catch:{ IOException -> 0x017e }
    L_0x0015:
        r1 = 1;
        r2 = 0;
        r3 = r9.mImage;	 Catch:{ IOException -> 0x015c, IllegalArgumentException -> 0x015a, CodecFailedException -> 0x012e }
        r4 = new java.io.FileOutputStream;	 Catch:{ all -> 0x0120 }
        r4.<init>(r0);	 Catch:{ all -> 0x0120 }
        r5 = r9.mImage;	 Catch:{ all -> 0x0116 }
        r5 = androidx.camera.core.ImageUtil.imageToJpegByteArray(r5);	 Catch:{ all -> 0x0116 }
        r4.write(r5);	 Catch:{ all -> 0x0116 }
        r5 = androidx.camera.core.impl.utils.Exif.createFromFile(r0);	 Catch:{ all -> 0x0116 }
        r5.attachTimestamp();	 Catch:{ all -> 0x0116 }
        r6 = r9.mImage;	 Catch:{ all -> 0x0116 }
        r6 = r6.getFormat();	 Catch:{ all -> 0x0116 }
        r7 = 256; // 0x100 float:3.59E-43 double:1.265E-321;
        if (r6 != r7) goto L_0x0062;
    L_0x0038:
        r6 = r9.mImage;	 Catch:{ all -> 0x0116 }
        r6 = r6.getPlanes();	 Catch:{ all -> 0x0116 }
        r7 = 0;
        r6 = r6[r7];	 Catch:{ all -> 0x0116 }
        r6 = r6.getBuffer();	 Catch:{ all -> 0x0116 }
        r6.rewind();	 Catch:{ all -> 0x0116 }
        r7 = r6.capacity();	 Catch:{ all -> 0x0116 }
        r7 = new byte[r7];	 Catch:{ all -> 0x0116 }
        r6.get(r7);	 Catch:{ all -> 0x0116 }
        r6 = new java.io.ByteArrayInputStream;	 Catch:{ all -> 0x0116 }
        r6.<init>(r7);	 Catch:{ all -> 0x0116 }
        r6 = androidx.camera.core.impl.utils.Exif.createFromInputStream(r6);	 Catch:{ all -> 0x0116 }
        r6 = r6.getOrientation();	 Catch:{ all -> 0x0116 }
        r5.setOrientation(r6);	 Catch:{ all -> 0x0116 }
        goto L_0x0067;
    L_0x0062:
        r6 = r9.mOrientation;	 Catch:{ all -> 0x0116 }
        r5.rotate(r6);	 Catch:{ all -> 0x0116 }
    L_0x0067:
        r6 = r9.mOutputFileOptions;	 Catch:{ all -> 0x0116 }
        r6 = r6.getMetadata();	 Catch:{ all -> 0x0116 }
        r7 = r6.isReversedHorizontal();	 Catch:{ all -> 0x0116 }
        if (r7 == 0) goto L_0x0076;
    L_0x0073:
        r5.flipHorizontally();	 Catch:{ all -> 0x0116 }
    L_0x0076:
        r7 = r6.isReversedVertical();	 Catch:{ all -> 0x0116 }
        if (r7 == 0) goto L_0x007f;
    L_0x007c:
        r5.flipVertically();	 Catch:{ all -> 0x0116 }
    L_0x007f:
        r6 = r6.getLocation();	 Catch:{ all -> 0x0116 }
        if (r6 == 0) goto L_0x0092;
    L_0x0085:
        r6 = r9.mOutputFileOptions;	 Catch:{ all -> 0x0116 }
        r6 = r6.getMetadata();	 Catch:{ all -> 0x0116 }
        r6 = r6.getLocation();	 Catch:{ all -> 0x0116 }
        r5.attachLocation(r6);	 Catch:{ all -> 0x0116 }
    L_0x0092:
        r5.save();	 Catch:{ all -> 0x0116 }
        r5 = r9.isSaveToMediaStore();	 Catch:{ all -> 0x0116 }
        if (r5 == 0) goto L_0x00e4;
    L_0x009b:
        r5 = r9.mOutputFileOptions;	 Catch:{ all -> 0x0116 }
        r5 = r5.getContentValues();	 Catch:{ all -> 0x0116 }
        if (r5 == 0) goto L_0x00af;
    L_0x00a3:
        r5 = new android.content.ContentValues;	 Catch:{ all -> 0x0116 }
        r6 = r9.mOutputFileOptions;	 Catch:{ all -> 0x0116 }
        r6 = r6.getContentValues();	 Catch:{ all -> 0x0116 }
        r5.<init>(r6);	 Catch:{ all -> 0x0116 }
        goto L_0x00b4;
    L_0x00af:
        r5 = new android.content.ContentValues;	 Catch:{ all -> 0x0116 }
        r5.<init>();	 Catch:{ all -> 0x0116 }
    L_0x00b4:
        r9.setContentValuePending(r5, r1);	 Catch:{ all -> 0x0116 }
        r6 = r9.mOutputFileOptions;	 Catch:{ all -> 0x0116 }
        r6 = r6.getContentResolver();	 Catch:{ all -> 0x0116 }
        r7 = r9.mOutputFileOptions;	 Catch:{ all -> 0x0116 }
        r7 = r7.getSaveCollection();	 Catch:{ all -> 0x0116 }
        r5 = r6.insert(r7, r5);	 Catch:{ all -> 0x0116 }
        if (r5 != 0) goto L_0x00ce;
    L_0x00c9:
        r6 = androidx.camera.core.ImageSaver.SaveError.FILE_IO_FAILED;	 Catch:{ all -> 0x00df }
        r7 = "Failed to insert URI.";
        goto L_0x00f6;
    L_0x00ce:
        r6 = r9.copyTempFileToUri(r0, r5);	 Catch:{ all -> 0x00df }
        if (r6 != 0) goto L_0x00d9;
    L_0x00d4:
        r6 = androidx.camera.core.ImageSaver.SaveError.FILE_IO_FAILED;	 Catch:{ all -> 0x00df }
        r7 = "Failed to save to URI.";
        goto L_0x00db;
    L_0x00d9:
        r6 = r2;
        r7 = r6;
    L_0x00db:
        r9.setUriNotPending(r5);	 Catch:{ all -> 0x00df }
        goto L_0x00f6;
    L_0x00df:
        r2 = move-exception;
        r8 = r5;
        r5 = r2;
        r2 = r8;
        goto L_0x0117;
    L_0x00e4:
        r5 = r9.isSaveToOutputStream();	 Catch:{ all -> 0x0116 }
        if (r5 == 0) goto L_0x00f3;
    L_0x00ea:
        r5 = r9.mOutputFileOptions;	 Catch:{ all -> 0x0116 }
        r5 = r5.getOutputStream();	 Catch:{ all -> 0x0116 }
        r9.copyTempFileToOutputStream(r0, r5);	 Catch:{ all -> 0x0116 }
    L_0x00f3:
        r5 = r2;
        r6 = r5;
        r7 = r6;
    L_0x00f6:
        r4.close();	 Catch:{ all -> 0x0112 }
        if (r3 == 0) goto L_0x0107;
    L_0x00fb:
        r3.close();	 Catch:{ IOException -> 0x0104, IllegalArgumentException -> 0x0101, CodecFailedException -> 0x00ff }
        goto L_0x0107;
    L_0x00ff:
        r2 = move-exception;
        goto L_0x0131;
    L_0x0101:
        r1 = move-exception;
        goto L_0x015e;
    L_0x0104:
        r1 = move-exception;
        goto L_0x015e;
    L_0x0107:
        r1 = r9.isSaveToFile();
        if (r1 != 0) goto L_0x016a;
    L_0x010d:
        r0.delete();
        goto L_0x016a;
    L_0x0112:
        r2 = move-exception;
        r4 = r2;
        r2 = r5;
        goto L_0x0121;
    L_0x0116:
        r5 = move-exception;
    L_0x0117:
        r4.close();	 Catch:{ all -> 0x011b }
        goto L_0x011f;
    L_0x011b:
        r4 = move-exception;
        r5.addSuppressed(r4);	 Catch:{ all -> 0x0120 }
    L_0x011f:
        throw r5;	 Catch:{ all -> 0x0120 }
    L_0x0120:
        r4 = move-exception;
    L_0x0121:
        if (r3 == 0) goto L_0x012b;
    L_0x0123:
        r3.close();	 Catch:{ all -> 0x0127 }
        goto L_0x012b;
    L_0x0127:
        r3 = move-exception;
        r4.addSuppressed(r3);	 Catch:{ IOException -> 0x015c, IllegalArgumentException -> 0x015a, CodecFailedException -> 0x012e }
    L_0x012b:
        throw r4;	 Catch:{ IOException -> 0x015c, IllegalArgumentException -> 0x015a, CodecFailedException -> 0x012e }
    L_0x012c:
        r1 = move-exception;
        goto L_0x0174;
    L_0x012e:
        r3 = move-exception;
        r5 = r2;
        r2 = r3;
    L_0x0131:
        r3 = androidx.camera.core.ImageSaver.AnonymousClass1.$SwitchMap$androidx$camera$core$ImageUtil$CodecFailedException$FailureType;	 Catch:{ all -> 0x012c }
        r4 = r2.getFailureType();	 Catch:{ all -> 0x012c }
        r4 = r4.ordinal();	 Catch:{ all -> 0x012c }
        r3 = r3[r4];	 Catch:{ all -> 0x012c }
        if (r3 == r1) goto L_0x014e;
    L_0x013f:
        r1 = 2;
        if (r3 == r1) goto L_0x0149;
    L_0x0142:
        r1 = androidx.camera.core.ImageSaver.SaveError.UNKNOWN;	 Catch:{ all -> 0x012c }
        r3 = "Failed to transcode mImage";
    L_0x0146:
        r6 = r1;
        r7 = r3;
        goto L_0x0153;
    L_0x0149:
        r1 = androidx.camera.core.ImageSaver.SaveError.CROP_FAILED;	 Catch:{ all -> 0x012c }
        r3 = "Failed to crop mImage";
        goto L_0x0146;
    L_0x014e:
        r1 = androidx.camera.core.ImageSaver.SaveError.ENCODE_FAILED;	 Catch:{ all -> 0x012c }
        r3 = "Failed to encode mImage";
        goto L_0x0146;
    L_0x0153:
        r1 = r9.isSaveToFile();
        if (r1 != 0) goto L_0x016a;
    L_0x0159:
        goto L_0x010d;
    L_0x015a:
        r1 = move-exception;
        goto L_0x015d;
    L_0x015c:
        r1 = move-exception;
    L_0x015d:
        r5 = r2;
    L_0x015e:
        r2 = r1;
        r6 = androidx.camera.core.ImageSaver.SaveError.FILE_IO_FAILED;	 Catch:{ all -> 0x012c }
        r7 = "Failed to write or close the file";
        r1 = r9.isSaveToFile();
        if (r1 != 0) goto L_0x016a;
    L_0x0169:
        goto L_0x010d;
    L_0x016a:
        if (r6 == 0) goto L_0x0170;
    L_0x016c:
        r9.postError(r6, r7, r2);
        goto L_0x0173;
    L_0x0170:
        r9.postSuccess(r5);
    L_0x0173:
        return;
    L_0x0174:
        r2 = r9.isSaveToFile();
        if (r2 != 0) goto L_0x017d;
    L_0x017a:
        r0.delete();
    L_0x017d:
        throw r1;
    L_0x017e:
        r0 = move-exception;
        r1 = androidx.camera.core.ImageSaver.SaveError.FILE_IO_FAILED;
        r2 = "Failed to create temp file";
        r9.postError(r1, r2, r0);
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.ImageSaver.run():void");
    }

    private boolean isSaveToMediaStore() {
        return (this.mOutputFileOptions.getSaveCollection() == null || this.mOutputFileOptions.getContentResolver() == null || this.mOutputFileOptions.getContentValues() == null) ? false : true;
    }

    private boolean isSaveToFile() {
        return this.mOutputFileOptions.getFile() != null;
    }

    private boolean isSaveToOutputStream() {
        return this.mOutputFileOptions.getOutputStream() != null;
    }

    private void setUriNotPending(@NonNull Uri uri) {
        if (VERSION.SDK_INT >= 29) {
            ContentValues contentValues = new ContentValues();
            setContentValuePending(contentValues, 0);
            this.mOutputFileOptions.getContentResolver().update(uri, contentValues, null, null);
        }
    }

    private void setContentValuePending(@NonNull ContentValues contentValues, int i) {
        if (VERSION.SDK_INT >= 29) {
            contentValues.put("is_pending", Integer.valueOf(i));
        }
    }

    private boolean copyTempFileToUri(@NonNull File file, @NonNull Uri uri) throws IOException {
        uri = this.mOutputFileOptions.getContentResolver().openOutputStream(uri);
        if (uri == null) {
            if (uri != null) {
                uri.close();
            }
            return null;
        }
        try {
            copyTempFileToOutputStream(file, uri);
            if (uri != null) {
                uri.close();
            }
            return true;
        } catch (Uri uri2) {
            file.addSuppressed(uri2);
        }
    }

    private void copyTempFileToOutputStream(@NonNull File file, @NonNull OutputStream outputStream) throws IOException {
        InputStream fileInputStream = new FileInputStream(file);
        try {
            file = new byte[1024];
            while (true) {
                int read = fileInputStream.read(file);
                if (read > 0) {
                    outputStream.write(file, 0, read);
                } else {
                    fileInputStream.close();
                    return;
                }
            }
        } catch (OutputStream outputStream2) {
            file.addSuppressed(outputStream2);
        }
    }

    private void postSuccess(@androidx.annotation.Nullable android.net.Uri r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r2 = this;
        r0 = r2.mExecutor;	 Catch:{ RejectedExecutionException -> 0x000b }
        r1 = new androidx.camera.core.-$$Lambda$ImageSaver$S9mrYGMPcUwPIjUa0oK9HMzbx_o;	 Catch:{ RejectedExecutionException -> 0x000b }
        r1.<init>(r2, r3);	 Catch:{ RejectedExecutionException -> 0x000b }
        r0.execute(r1);	 Catch:{ RejectedExecutionException -> 0x000b }
        goto L_0x0012;
    L_0x000b:
        r3 = "ImageSaver";
        r0 = "Application executor rejected executing OnImageSavedCallback.onImageSaved callback. Skipping.";
        android.util.Log.e(r3, r0);
    L_0x0012:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.ImageSaver.postSuccess(android.net.Uri):void");
    }

    public /* synthetic */ void lambda$postSuccess$0$ImageSaver(Uri uri) {
        this.mCallback.onImageSaved(new OutputFileResults(uri));
    }

    private void postError(androidx.camera.core.ImageSaver.SaveError r3, java.lang.String r4, @androidx.annotation.Nullable java.lang.Throwable r5) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r2 = this;
        r0 = r2.mExecutor;	 Catch:{ RejectedExecutionException -> 0x000b }
        r1 = new androidx.camera.core.-$$Lambda$ImageSaver$eAp-cZyzsEk-LVLazzLE-ezQzwo;	 Catch:{ RejectedExecutionException -> 0x000b }
        r1.<init>(r2, r3, r4, r5);	 Catch:{ RejectedExecutionException -> 0x000b }
        r0.execute(r1);	 Catch:{ RejectedExecutionException -> 0x000b }
        goto L_0x0012;
    L_0x000b:
        r3 = "ImageSaver";
        r4 = "Application executor rejected executing OnImageSavedCallback.onError callback. Skipping.";
        android.util.Log.e(r3, r4);
    L_0x0012:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.ImageSaver.postError(androidx.camera.core.ImageSaver$SaveError, java.lang.String, java.lang.Throwable):void");
    }

    public /* synthetic */ void lambda$postError$1$ImageSaver(SaveError saveError, String str, Throwable th) {
        this.mCallback.onError(saveError, str, th);
    }
}

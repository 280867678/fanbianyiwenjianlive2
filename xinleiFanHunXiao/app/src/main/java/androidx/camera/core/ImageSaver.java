package androidx.camera.core;

import android.content.ContentValues;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.core.ImageCapture;
import androidx.camera.core.ImageUtil;
import androidx.camera.core.impl.utils.Exif;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* loaded from: classes.dex */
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
    private final ImageCapture.OutputFileOptions mOutputFileOptions;

    /* loaded from: classes.dex */
    public interface OnImageSavedCallback {
        void onError(SaveError saveError, String str, @Nullable Throwable th);

        void onImageSaved(@NonNull ImageCapture.OutputFileResults outputFileResults);
    }

    /* loaded from: classes.dex */
    public enum SaveError {
        FILE_IO_FAILED,
        ENCODE_FAILED,
        CROP_FAILED,
        UNKNOWN
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ImageSaver(ImageProxy imageProxy, @NonNull ImageCapture.OutputFileOptions outputFileOptions, int i, Executor executor, OnImageSavedCallback onImageSavedCallback) {
        this.mImage = imageProxy;
        this.mOutputFileOptions = outputFileOptions;
        this.mOrientation = i;
        this.mCallback = onImageSavedCallback;
        this.mExecutor = executor;
    }

    /* JADX WARN: Code restructure failed: missing block: B:106:?, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0157, code lost:
        if (isSaveToFile() != false) goto L_0x016a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0167, code lost:
        if (isSaveToFile() == false) goto L_0x010d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x016a, code lost:
        if (r6 == null) goto L_0x0170;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x016c, code lost:
        postError(r6, r7, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0170, code lost:
        postSuccess(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0173, code lost:
        return;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() {
        String str;
        SaveError saveError;
        Throwable e;
        ImageUtil.CodecFailedException e2;
        Throwable th;
        Throwable th2;
        ContentValues contentValues;
        try {
            File file = isSaveToFile() ? this.mOutputFileOptions.getFile() : File.createTempFile(TEMP_FILE_PREFIX, ".tmp");
            Uri uri = null;
            ImageUtil.CodecFailedException codecFailedException = null;
            ImageUtil.CodecFailedException codecFailedException2 = null;
            uri = null;
            uri = null;
            uri = null;
            uri = null;
            try {
                try {
                    ImageProxy imageProxy = this.mImage;
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                        try {
                            fileOutputStream.write(ImageUtil.imageToJpegByteArray(this.mImage));
                            Exif createFromFile = Exif.createFromFile(file);
                            createFromFile.attachTimestamp();
                            if (this.mImage.getFormat() == 256) {
                                ByteBuffer buffer = this.mImage.getPlanes()[0].getBuffer();
                                buffer.rewind();
                                byte[] bArr = new byte[buffer.capacity()];
                                buffer.get(bArr);
                                createFromFile.setOrientation(Exif.createFromInputStream(new ByteArrayInputStream(bArr)).getOrientation());
                            } else {
                                createFromFile.rotate(this.mOrientation);
                            }
                            ImageCapture.Metadata metadata = this.mOutputFileOptions.getMetadata();
                            if (metadata.isReversedHorizontal()) {
                                createFromFile.flipHorizontally();
                            }
                            if (metadata.isReversedVertical()) {
                                createFromFile.flipVertically();
                            }
                            if (metadata.getLocation() != null) {
                                createFromFile.attachLocation(this.mOutputFileOptions.getMetadata().getLocation());
                            }
                            createFromFile.save();
                            if (isSaveToMediaStore()) {
                                if (this.mOutputFileOptions.getContentValues() != null) {
                                    contentValues = new ContentValues(this.mOutputFileOptions.getContentValues());
                                } else {
                                    contentValues = new ContentValues();
                                }
                                setContentValuePending(contentValues, 1);
                                uri = this.mOutputFileOptions.getContentResolver().insert(this.mOutputFileOptions.getSaveCollection(), contentValues);
                                try {
                                    if (uri == null) {
                                        saveError = SaveError.FILE_IO_FAILED;
                                        str = "Failed to insert URI.";
                                    } else {
                                        if (!copyTempFileToUri(file, uri)) {
                                            saveError = SaveError.FILE_IO_FAILED;
                                            str = "Failed to save to URI.";
                                        } else {
                                            saveError = null;
                                            str = null;
                                        }
                                        setUriNotPending(uri);
                                    }
                                } catch (Throwable th3) {
                                    th2 = th3;
                                    uri = uri;
                                    fileOutputStream.close();
                                    throw th2;
                                }
                            } else {
                                if (isSaveToOutputStream()) {
                                    copyTempFileToOutputStream(file, this.mOutputFileOptions.getOutputStream());
                                }
                                uri = null;
                                saveError = null;
                                str = null;
                            }
                            try {
                                fileOutputStream.close();
                                if (imageProxy != null) {
                                    try {
                                        imageProxy.close();
                                    } catch (ImageUtil.CodecFailedException e3) {
                                        e2 = e3;
                                        int i = AnonymousClass1.$SwitchMap$androidx$camera$core$ImageUtil$CodecFailedException$FailureType[e2.getFailureType().ordinal()];
                                        if (i == 1) {
                                            saveError = SaveError.ENCODE_FAILED;
                                            str = "Failed to encode mImage";
                                        } else if (i != 2) {
                                            saveError = SaveError.UNKNOWN;
                                            str = "Failed to transcode mImage";
                                        } else {
                                            saveError = SaveError.CROP_FAILED;
                                            str = "Failed to crop mImage";
                                        }
                                        codecFailedException2 = e2;
                                        codecFailedException = e2;
                                    } catch (IOException e4) {
                                        e = e4;
                                        saveError = SaveError.FILE_IO_FAILED;
                                        str = "Failed to write or close the file";
                                        codecFailedException2 = e;
                                        codecFailedException = e;
                                    } catch (IllegalArgumentException e5) {
                                        e = e5;
                                        saveError = SaveError.FILE_IO_FAILED;
                                        str = "Failed to write or close the file";
                                        codecFailedException2 = e;
                                        codecFailedException = e;
                                    }
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                uri = uri;
                                if (imageProxy != null) {
                                    try {
                                        imageProxy.close();
                                    } catch (Throwable th5) {
                                        th.addSuppressed(th5);
                                    }
                                }
                                throw th;
                            }
                        } catch (Throwable th6) {
                            th2 = th6;
                        }
                    } catch (Throwable th7) {
                        th = th7;
                    }
                } finally {
                    if (!isSaveToFile()) {
                        file.delete();
                    }
                }
            } catch (ImageUtil.CodecFailedException e6) {
                e2 = e6;
            } catch (IOException e7) {
                e = e7;
                saveError = SaveError.FILE_IO_FAILED;
                str = "Failed to write or close the file";
                codecFailedException2 = e;
                codecFailedException = e;
            } catch (IllegalArgumentException e8) {
                e = e8;
                saveError = SaveError.FILE_IO_FAILED;
                str = "Failed to write or close the file";
                codecFailedException2 = e;
                codecFailedException = e;
            }
        } catch (IOException e9) {
            postError(SaveError.FILE_IO_FAILED, "Failed to create temp file", e9);
        }
    }

    /* renamed from: androidx.camera.core.ImageSaver$1  reason: invalid class name */
    /* loaded from: classes.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$androidx$camera$core$ImageUtil$CodecFailedException$FailureType = new int[ImageUtil.CodecFailedException.FailureType.values().length];

        static {
            try {
                $SwitchMap$androidx$camera$core$ImageUtil$CodecFailedException$FailureType[ImageUtil.CodecFailedException.FailureType.ENCODE_FAILED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$androidx$camera$core$ImageUtil$CodecFailedException$FailureType[ImageUtil.CodecFailedException.FailureType.DECODE_FAILED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$androidx$camera$core$ImageUtil$CodecFailedException$FailureType[ImageUtil.CodecFailedException.FailureType.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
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
        if (Build.VERSION.SDK_INT >= 29) {
            ContentValues contentValues = new ContentValues();
            setContentValuePending(contentValues, 0);
            this.mOutputFileOptions.getContentResolver().update(uri, contentValues, null, null);
        }
    }

    private void setContentValuePending(@NonNull ContentValues contentValues, int i) {
        if (Build.VERSION.SDK_INT >= 29) {
            contentValues.put("is_pending", Integer.valueOf(i));
        }
    }

    private boolean copyTempFileToUri(@NonNull File file, @NonNull Uri uri) throws IOException {
        OutputStream openOutputStream = this.mOutputFileOptions.getContentResolver().openOutputStream(uri);
        if (openOutputStream == null) {
            if (openOutputStream != null) {
                openOutputStream.close();
            }
            return false;
        }
        try {
            copyTempFileToOutputStream(file, openOutputStream);
            if (openOutputStream == null) {
                return true;
            }
            openOutputStream.close();
            return true;
        } catch (Throwable th) {
            if (openOutputStream != null) {
                try {
                    openOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    private void copyTempFileToOutputStream(@NonNull File file, @NonNull OutputStream outputStream) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            byte[] bArr = new byte[1024];
            while (true) {
                int read = fileInputStream.read(bArr);
                if (read > 0) {
                    outputStream.write(bArr, 0, read);
                } else {
                    fileInputStream.close();
                    return;
                }
            }
        } catch (Throwable th) {
            try {
                fileInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    private void postSuccess(@Nullable final Uri uri) {
        try {
            this.mExecutor.execute(new Runnable() { // from class: androidx.camera.core.-$$Lambda$ImageSaver$S9mrYGMPcUwPIjUa0oK9HMzbx_o
                @Override // java.lang.Runnable
                public final void run() {
                    ImageSaver.this.lambda$postSuccess$0$ImageSaver(uri);
                }
            });
        } catch (RejectedExecutionException unused) {
            Log.e(TAG, "Application executor rejected executing OnImageSavedCallback.onImageSaved callback. Skipping.");
        }
    }

    public /* synthetic */ void lambda$postSuccess$0$ImageSaver(Uri uri) {
        this.mCallback.onImageSaved(new ImageCapture.OutputFileResults(uri));
    }

    private void postError(final SaveError saveError, final String str, @Nullable final Throwable th) {
        try {
            this.mExecutor.execute(new Runnable() { // from class: androidx.camera.core.-$$Lambda$ImageSaver$eAp-cZyzsEk-LVLazzLE-ezQzwo
                @Override // java.lang.Runnable
                public final void run() {
                    ImageSaver.this.lambda$postError$1$ImageSaver(saveError, str, th);
                }
            });
        } catch (RejectedExecutionException unused) {
            Log.e(TAG, "Application executor rejected executing OnImageSavedCallback.onError callback. Skipping.");
        }
    }

    public /* synthetic */ void lambda$postError$1$ImageSaver(SaveError saveError, String str, Throwable th) {
        this.mCallback.onError(saveError, str, th);
    }
}

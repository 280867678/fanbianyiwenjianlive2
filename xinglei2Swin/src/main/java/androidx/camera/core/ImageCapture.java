package androidx.camera.core;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.location.Location;
import android.net.Uri;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import android.util.Pair;
import android.util.Rational;
import android.util.Size;
import androidx.annotation.GuardedBy;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.RestrictTo.Scope;
import androidx.annotation.UiThread;
import androidx.camera.core.ImageSaver.SaveError;
import androidx.camera.core.UseCase.EventCallback;
import androidx.camera.core.impl.CameraCaptureCallback;
import androidx.camera.core.impl.CameraCaptureFailure;
import androidx.camera.core.impl.CameraCaptureMetaData.AeState;
import androidx.camera.core.impl.CameraCaptureMetaData.AfMode;
import androidx.camera.core.impl.CameraCaptureMetaData.AfState;
import androidx.camera.core.impl.CameraCaptureMetaData.AwbState;
import androidx.camera.core.impl.CameraCaptureResult;
import androidx.camera.core.impl.CameraCaptureResult.EmptyCameraCaptureResult;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.CaptureBundle;
import androidx.camera.core.impl.CaptureConfig;
import androidx.camera.core.impl.CaptureProcessor;
import androidx.camera.core.impl.CaptureStage;
import androidx.camera.core.impl.ConfigProvider;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.ImageCaptureConfig;
import androidx.camera.core.impl.ImageInputConfig;
import androidx.camera.core.impl.ImageOutputConfig;
import androidx.camera.core.impl.ImageReaderProxy;
import androidx.camera.core.impl.ImageReaderProxy.OnImageAvailableListener;
import androidx.camera.core.impl.ImmediateSurface;
import androidx.camera.core.impl.MutableConfig;
import androidx.camera.core.impl.MutableOptionsBundle;
import androidx.camera.core.impl.OptionsBundle;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.SessionConfig.OptionUnpacker;
import androidx.camera.core.impl.SessionConfig.SessionError;
import androidx.camera.core.impl.UseCaseConfig;
import androidx.camera.core.impl.utils.Threads;
import androidx.camera.core.impl.utils.executor.CameraXExecutors;
import androidx.camera.core.impl.utils.futures.FutureCallback;
import androidx.camera.core.impl.utils.futures.FutureChain;
import androidx.camera.core.impl.utils.futures.Futures;
import androidx.camera.core.internal.IoConfig;
import androidx.camera.core.internal.TargetConfig;
import androidx.camera.core.internal.UseCaseEventConfig;
import androidx.camera.core.internal.utils.UseCaseConfigUtil;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.concurrent.futures.CallbackToFutureAdapter.Completer;
import androidx.core.util.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.File;
import java.io.OutputStream;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Deque;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.apache.commons.cli.HelpFormatter;

public final class ImageCapture extends UseCase {
    public static final int CAPTURE_MODE_MAXIMIZE_QUALITY = 0;
    public static final int CAPTURE_MODE_MINIMIZE_LATENCY = 1;
    private static final long CHECK_3A_TIMEOUT_IN_MS = 1000;
    @RestrictTo({Scope.LIBRARY_GROUP})
    public static final Defaults DEFAULT_CONFIG = new Defaults();
    public static final int ERROR_CAMERA_CLOSED = 3;
    public static final int ERROR_CAPTURE_FAILED = 2;
    public static final int ERROR_FILE_IO = 1;
    public static final int ERROR_INVALID_CAMERA = 4;
    public static final int ERROR_UNKNOWN = 0;
    public static final int FLASH_MODE_AUTO = 0;
    public static final int FLASH_MODE_OFF = 2;
    public static final int FLASH_MODE_ON = 1;
    private static final byte JPEG_QUALITY_MAXIMIZE_QUALITY_MODE = (byte) 100;
    private static final byte JPEG_QUALITY_MINIMIZE_LATENCY_MODE = (byte) 95;
    private static final int MAX_IMAGES = 2;
    private static final String TAG = "ImageCapture";
    private final CaptureBundle mCaptureBundle;
    private final CaptureConfig mCaptureConfig;
    private final int mCaptureMode = this.mConfig.getCaptureMode();
    private final CaptureProcessor mCaptureProcessor = this.mConfig.getCaptureProcessor(null);
    private final OnImageAvailableListener mClosingListener = -$$Lambda$ImageCapture$-NPEX6f-pK2w8zMZHH6SI-c-xrU.INSTANCE;
    private ImageCaptureConfig mConfig = ((ImageCaptureConfig) getUseCaseConfig());
    private DeferrableSurface mDeferrableSurface;
    private boolean mEnableCheck3AConverged;
    private final ExecutorService mExecutor = Executors.newFixedThreadPool(1, new ThreadFactory() {
        private final AtomicInteger mId = new AtomicInteger(0);

        public Thread newThread(@NonNull Runnable runnable) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("CameraX-image_capture_");
            stringBuilder.append(this.mId.getAndIncrement());
            return new Thread(runnable, stringBuilder.toString());
        }
    });
    private int mFlashMode = this.mConfig.getFlashMode();
    ImageReaderProxy mImageReader;
    @NonNull
    final Executor mIoExecutor;
    private final int mMaxCaptureStages = this.mConfig.getMaxCaptureStages(2);
    private CameraCaptureCallback mMetadataMatchingCaptureCallback;
    final OnImageCloseListener mOnImageCloseListener = new OnImageCloseListener() {
        public void onImageClose(ImageProxy imageProxy) {
            if (Looper.getMainLooper() != Looper.myLooper()) {
                CameraXExecutors.mainThreadExecutor().execute(new -$$Lambda$ImageCapture$5$D4kGilBzCG3_Q3cVCqYA9kFIzJU(this, imageProxy));
            } else {
                ImageCapture.this.issueImageCaptureRequests();
            }
        }

        public /* synthetic */ void lambda$onImageClose$0$ImageCapture$5(ImageProxy imageProxy) {
            onImageClose(imageProxy);
        }
    };
    final Deque<ImageCaptureRequest> mPendingImageCaptureRequests = new ConcurrentLinkedDeque();
    private final CaptureCallbackChecker mSessionCallbackChecker = new CaptureCallbackChecker();
    androidx.camera.core.impl.SessionConfig.Builder mSessionConfigBuilder;
    @NonNull
    final TakePictureLock mTakePictureLock = new TakePictureLock(2, this);

    public static abstract class OnImageCapturedCallback {
        public void onError(@NonNull ImageCaptureException imageCaptureException) {
        }

        public void onCaptureSuccess(@NonNull ImageProxy imageProxy) {
            imageProxy.close();
        }
    }

    /* renamed from: androidx.camera.core.ImageCapture$9 */
    static /* synthetic */ class AnonymousClass9 {
        static final /* synthetic */ int[] $SwitchMap$androidx$camera$core$ImageSaver$SaveError = new int[SaveError.values().length];

        static {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r0 = androidx.camera.core.ImageSaver.SaveError.values();
            r0 = r0.length;
            r0 = new int[r0];
            $SwitchMap$androidx$camera$core$ImageSaver$SaveError = r0;
            r0 = $SwitchMap$androidx$camera$core$ImageSaver$SaveError;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = androidx.camera.core.ImageSaver.SaveError.FILE_IO_FAILED;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0014 }
            r2 = 1;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0014 }
        L_0x0014:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.ImageCapture.9.<clinit>():void");
        }
    }

    public static final class Builder implements androidx.camera.core.impl.UseCaseConfig.Builder<ImageCapture, ImageCaptureConfig, Builder>, androidx.camera.core.impl.ImageOutputConfig.Builder<Builder>, androidx.camera.core.internal.IoConfig.Builder<Builder> {
        private final MutableOptionsBundle mMutableConfig;

        public Builder() {
            this(MutableOptionsBundle.create());
        }

        private Builder(MutableOptionsBundle mutableOptionsBundle) {
            Class cls = ImageCapture.class;
            this.mMutableConfig = mutableOptionsBundle;
            Class cls2 = (Class) mutableOptionsBundle.retrieveOption(TargetConfig.OPTION_TARGET_CLASS, null);
            if (cls2 != null) {
                if (!cls2.equals(cls)) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Invalid target class configuration for ");
                    stringBuilder.append(this);
                    stringBuilder.append(": ");
                    stringBuilder.append(cls2);
                    throw new IllegalArgumentException(stringBuilder.toString());
                }
            }
            setTargetClass(cls);
        }

        @NonNull
        @RestrictTo({Scope.LIBRARY_GROUP})
        public static Builder fromConfig(@NonNull ImageCaptureConfig imageCaptureConfig) {
            return new Builder(MutableOptionsBundle.from(imageCaptureConfig));
        }

        @NonNull
        @RestrictTo({Scope.LIBRARY_GROUP})
        public MutableConfig getMutableConfig() {
            return this.mMutableConfig;
        }

        @NonNull
        @RestrictTo({Scope.LIBRARY_GROUP})
        public ImageCaptureConfig getUseCaseConfig() {
            return new ImageCaptureConfig(OptionsBundle.from(this.mMutableConfig));
        }

        @NonNull
        public ImageCapture build() {
            if (getMutableConfig().retrieveOption(ImageOutputConfig.OPTION_TARGET_ASPECT_RATIO, null) != null) {
                if (getMutableConfig().retrieveOption(ImageOutputConfig.OPTION_TARGET_RESOLUTION, null) != null) {
                    throw new IllegalArgumentException("Cannot use both setTargetResolution and setTargetAspectRatio on the same config.");
                }
            }
            Integer num = (Integer) getMutableConfig().retrieveOption(ImageCaptureConfig.OPTION_BUFFER_FORMAT, null);
            if (num != null) {
                Preconditions.checkArgument(getMutableConfig().retrieveOption(ImageCaptureConfig.OPTION_CAPTURE_PROCESSOR, null) == null, "Cannot set buffer format with CaptureProcessor defined.");
                getMutableConfig().insertOption(ImageInputConfig.OPTION_INPUT_FORMAT, num);
            } else if (getMutableConfig().retrieveOption(ImageCaptureConfig.OPTION_CAPTURE_PROCESSOR, null) != null) {
                getMutableConfig().insertOption(ImageInputConfig.OPTION_INPUT_FORMAT, Integer.valueOf(35));
            } else {
                getMutableConfig().insertOption(ImageInputConfig.OPTION_INPUT_FORMAT, Integer.valueOf(256));
            }
            return new ImageCapture(getUseCaseConfig());
        }

        @NonNull
        public Builder setCaptureMode(int i) {
            getMutableConfig().insertOption(ImageCaptureConfig.OPTION_IMAGE_CAPTURE_MODE, Integer.valueOf(i));
            return this;
        }

        @NonNull
        public Builder setFlashMode(int i) {
            getMutableConfig().insertOption(ImageCaptureConfig.OPTION_FLASH_MODE, Integer.valueOf(i));
            return this;
        }

        @NonNull
        @RestrictTo({Scope.LIBRARY_GROUP})
        public Builder setCaptureBundle(@NonNull CaptureBundle captureBundle) {
            getMutableConfig().insertOption(ImageCaptureConfig.OPTION_CAPTURE_BUNDLE, captureBundle);
            return this;
        }

        @NonNull
        @RestrictTo({Scope.LIBRARY_GROUP})
        public Builder setCaptureProcessor(@NonNull CaptureProcessor captureProcessor) {
            getMutableConfig().insertOption(ImageCaptureConfig.OPTION_CAPTURE_PROCESSOR, captureProcessor);
            return this;
        }

        @NonNull
        @RestrictTo({Scope.LIBRARY_GROUP})
        public Builder setBufferFormat(int i) {
            getMutableConfig().insertOption(ImageCaptureConfig.OPTION_BUFFER_FORMAT, Integer.valueOf(i));
            return this;
        }

        @NonNull
        @RestrictTo({Scope.LIBRARY_GROUP})
        public Builder setMaxCaptureStages(int i) {
            getMutableConfig().insertOption(ImageCaptureConfig.OPTION_MAX_CAPTURE_STAGES, Integer.valueOf(i));
            return this;
        }

        @NonNull
        @RestrictTo({Scope.LIBRARY_GROUP})
        public Builder setSupportedResolutions(@NonNull List<Pair<Integer, Size[]>> list) {
            getMutableConfig().insertOption(ImageOutputConfig.OPTION_SUPPORTED_RESOLUTIONS, list);
            return this;
        }

        @NonNull
        @RestrictTo({Scope.LIBRARY_GROUP})
        public Builder setTargetClass(@NonNull Class<ImageCapture> cls) {
            getMutableConfig().insertOption(TargetConfig.OPTION_TARGET_CLASS, cls);
            if (getMutableConfig().retrieveOption(TargetConfig.OPTION_TARGET_NAME, null) == null) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(cls.getCanonicalName());
                stringBuilder.append(HelpFormatter.DEFAULT_OPT_PREFIX);
                stringBuilder.append(UUID.randomUUID());
                setTargetName(stringBuilder.toString());
            }
            return this;
        }

        @NonNull
        public Builder setTargetName(@NonNull String str) {
            getMutableConfig().insertOption(TargetConfig.OPTION_TARGET_NAME, str);
            return this;
        }

        @NonNull
        @RestrictTo({Scope.LIBRARY_GROUP})
        public Builder setTargetAspectRatioCustom(@NonNull Rational rational) {
            getMutableConfig().insertOption(ImageOutputConfig.OPTION_TARGET_ASPECT_RATIO_CUSTOM, rational);
            getMutableConfig().removeOption(ImageOutputConfig.OPTION_TARGET_ASPECT_RATIO);
            return this;
        }

        @NonNull
        public Builder setTargetAspectRatio(int i) {
            getMutableConfig().insertOption(ImageOutputConfig.OPTION_TARGET_ASPECT_RATIO, Integer.valueOf(i));
            return this;
        }

        @NonNull
        public Builder setTargetRotation(int i) {
            getMutableConfig().insertOption(ImageOutputConfig.OPTION_TARGET_ROTATION, Integer.valueOf(i));
            return this;
        }

        @NonNull
        public Builder setTargetResolution(@NonNull Size size) {
            getMutableConfig().insertOption(ImageOutputConfig.OPTION_TARGET_RESOLUTION, size);
            if (size != null) {
                getMutableConfig().insertOption(ImageOutputConfig.OPTION_TARGET_ASPECT_RATIO_CUSTOM, new Rational(size.getWidth(), size.getHeight()));
            }
            return this;
        }

        @NonNull
        @RestrictTo({Scope.LIBRARY_GROUP})
        public Builder setDefaultResolution(@NonNull Size size) {
            getMutableConfig().insertOption(ImageOutputConfig.OPTION_DEFAULT_RESOLUTION, size);
            return this;
        }

        @NonNull
        @RestrictTo({Scope.LIBRARY_GROUP})
        public Builder setMaxResolution(@NonNull Size size) {
            getMutableConfig().insertOption(ImageOutputConfig.OPTION_MAX_RESOLUTION, size);
            return this;
        }

        @NonNull
        public Builder setIoExecutor(@NonNull Executor executor) {
            getMutableConfig().insertOption(IoConfig.OPTION_IO_EXECUTOR, executor);
            return this;
        }

        @NonNull
        @RestrictTo({Scope.LIBRARY_GROUP})
        public Builder setDefaultSessionConfig(@NonNull SessionConfig sessionConfig) {
            getMutableConfig().insertOption(UseCaseConfig.OPTION_DEFAULT_SESSION_CONFIG, sessionConfig);
            return this;
        }

        @NonNull
        @RestrictTo({Scope.LIBRARY_GROUP})
        public Builder setDefaultCaptureConfig(@NonNull CaptureConfig captureConfig) {
            getMutableConfig().insertOption(UseCaseConfig.OPTION_DEFAULT_CAPTURE_CONFIG, captureConfig);
            return this;
        }

        @NonNull
        @RestrictTo({Scope.LIBRARY_GROUP})
        public Builder setSessionOptionUnpacker(@NonNull OptionUnpacker optionUnpacker) {
            getMutableConfig().insertOption(UseCaseConfig.OPTION_SESSION_CONFIG_UNPACKER, optionUnpacker);
            return this;
        }

        @NonNull
        @RestrictTo({Scope.LIBRARY_GROUP})
        public Builder setCaptureOptionUnpacker(@NonNull CaptureConfig.OptionUnpacker optionUnpacker) {
            getMutableConfig().insertOption(UseCaseConfig.OPTION_CAPTURE_CONFIG_UNPACKER, optionUnpacker);
            return this;
        }

        @NonNull
        @RestrictTo({Scope.LIBRARY_GROUP})
        public Builder setCameraSelector(@NonNull CameraSelector cameraSelector) {
            getMutableConfig().insertOption(UseCaseConfig.OPTION_CAMERA_SELECTOR, cameraSelector);
            return this;
        }

        @NonNull
        @RestrictTo({Scope.LIBRARY_GROUP})
        public Builder setSurfaceOccupancyPriority(int i) {
            getMutableConfig().insertOption(UseCaseConfig.OPTION_SURFACE_OCCUPANCY_PRIORITY, Integer.valueOf(i));
            return this;
        }

        @NonNull
        @RestrictTo({Scope.LIBRARY_GROUP})
        public Builder setUseCaseEventCallback(@NonNull EventCallback eventCallback) {
            getMutableConfig().insertOption(UseCaseEventConfig.OPTION_USE_CASE_EVENT_CALLBACK, eventCallback);
            return this;
        }
    }

    static final class CaptureCallbackChecker extends CameraCaptureCallback {
        private static final long NO_TIMEOUT = 0;
        private final Set<CaptureResultListener> mCaptureResultListeners = new HashSet();

        public interface CaptureResultChecker<T> {
            @Nullable
            T check(@NonNull CameraCaptureResult cameraCaptureResult);
        }

        private interface CaptureResultListener {
            boolean onCaptureResult(@NonNull CameraCaptureResult cameraCaptureResult);
        }

        CaptureCallbackChecker() {
        }

        public void onCaptureCompleted(@NonNull CameraCaptureResult cameraCaptureResult) {
            deliverCaptureResultToListeners(cameraCaptureResult);
        }

        <T> ListenableFuture<T> checkCaptureResult(CaptureResultChecker<T> captureResultChecker) {
            return checkCaptureResult(captureResultChecker, 0, null);
        }

        <T> ListenableFuture<T> checkCaptureResult(CaptureResultChecker<T> captureResultChecker, long j, T t) {
            long j2 = 0;
            if (j >= 0) {
                if (j != 0) {
                    j2 = SystemClock.elapsedRealtime();
                }
                return CallbackToFutureAdapter.getFuture(new -$$Lambda$ImageCapture$CaptureCallbackChecker$RVxDy_zAdeqk9wi1C8KZybyVmF8(this, captureResultChecker, j2, j, t));
            }
            t = new StringBuilder();
            t.append("Invalid timeout value: ");
            t.append(j);
            throw new IllegalArgumentException(t.toString());
        }

        public /* synthetic */ Object lambda$checkCaptureResult$0$ImageCapture$CaptureCallbackChecker(CaptureResultChecker captureResultChecker, long j, long j2, Object obj, Completer completer) throws Exception {
            final CaptureResultChecker captureResultChecker2 = captureResultChecker;
            final Completer completer2 = completer;
            final long j3 = j;
            final long j4 = j2;
            final Object obj2 = obj;
            CaptureResultListener anonymousClass1 = new CaptureResultListener() {
                public boolean onCaptureResult(@NonNull CameraCaptureResult cameraCaptureResult) {
                    cameraCaptureResult = captureResultChecker2.check(cameraCaptureResult);
                    if (cameraCaptureResult != null) {
                        completer2.set(cameraCaptureResult);
                        return true;
                    } else if (j3 <= 0 || SystemClock.elapsedRealtime() - j3 <= j4) {
                        return null;
                    } else {
                        completer2.set(obj2);
                        return true;
                    }
                }
            };
            CaptureCallbackChecker captureCallbackChecker = this;
            addListener(anonymousClass1);
            return "checkCaptureResult";
        }

        private void deliverCaptureResultToListeners(@NonNull CameraCaptureResult cameraCaptureResult) {
            synchronized (this.mCaptureResultListeners) {
                Collection collection = null;
                Iterator it = new HashSet(this.mCaptureResultListeners).iterator();
                while (it.hasNext()) {
                    CaptureResultListener captureResultListener = (CaptureResultListener) it.next();
                    if (captureResultListener.onCaptureResult(cameraCaptureResult)) {
                        if (collection == null) {
                            collection = new HashSet();
                        }
                        collection.add(captureResultListener);
                    }
                }
                if (collection != null) {
                    this.mCaptureResultListeners.removeAll(collection);
                }
            }
        }

        void addListener(CaptureResultListener captureResultListener) {
            synchronized (this.mCaptureResultListeners) {
                this.mCaptureResultListeners.add(captureResultListener);
            }
        }
    }

    static final class CaptureFailedException extends RuntimeException {
        @RestrictTo({Scope.LIBRARY_GROUP})
        CaptureFailedException(String str, Throwable th) {
            super(str, th);
        }

        @RestrictTo({Scope.LIBRARY_GROUP})
        CaptureFailedException(String str) {
            super(str);
        }
    }

    @RestrictTo({Scope.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface CaptureMode {
    }

    @RestrictTo({Scope.LIBRARY_GROUP})
    public static final class Defaults implements ConfigProvider<ImageCaptureConfig> {
        private static final int DEFAULT_CAPTURE_MODE = 1;
        private static final ImageCaptureConfig DEFAULT_CONFIG = new Builder().setCaptureMode(1).setFlashMode(2).setSurfaceOccupancyPriority(4).getUseCaseConfig();
        private static final int DEFAULT_FLASH_MODE = 2;
        private static final int DEFAULT_SURFACE_OCCUPANCY_PRIORITY = 4;

        @NonNull
        public ImageCaptureConfig getConfig(@Nullable CameraInfo cameraInfo) {
            return DEFAULT_CONFIG;
        }
    }

    @RestrictTo({Scope.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface FlashMode {
    }

    @RestrictTo({Scope.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface ImageCaptureError {
    }

    private static final class ImageCaptureRequest {
        @NonNull
        private final OnImageCapturedCallback mCallback;
        AtomicBoolean mDispatched = new AtomicBoolean(false);
        @IntRange(from = 1, to = 100)
        final int mJpegQuality;
        @NonNull
        private final Executor mListenerExecutor;
        final int mRotationDegrees;
        private final Rational mTargetRatio;

        ImageCaptureRequest(int i, @IntRange(from = 1, to = 100) int i2, Rational rational, @NonNull Executor executor, @NonNull OnImageCapturedCallback onImageCapturedCallback) {
            this.mRotationDegrees = i;
            this.mJpegQuality = i2;
            if (rational != null) {
                i2 = 1;
                Preconditions.checkArgument(rational.isZero() ^ 1, "Target ratio cannot be zero");
                if (rational.floatValue() <= 0) {
                    i2 = 0;
                }
                Preconditions.checkArgument(i2, "Target ratio must be positive");
            }
            this.mTargetRatio = rational;
            this.mListenerExecutor = executor;
            this.mCallback = onImageCapturedCallback;
        }

        void dispatchImage(androidx.camera.core.ImageProxy r6) {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r5 = this;
            r0 = r5.mDispatched;
            r1 = 1;
            r2 = 0;
            r0 = r0.compareAndSet(r2, r1);
            if (r0 != 0) goto L_0x000b;
        L_0x000a:
            return;
        L_0x000b:
            r0 = 0;
            r3 = r6.getFormat();
            r4 = 256; // 0x100 float:3.59E-43 double:1.265E-321;
            if (r3 != r4) goto L_0x004f;
        L_0x0014:
            r0 = r6.getPlanes();	 Catch:{ IOException -> 0x0045 }
            r0 = r0[r2];	 Catch:{ IOException -> 0x0045 }
            r0 = r0.getBuffer();	 Catch:{ IOException -> 0x0045 }
            r0.rewind();	 Catch:{ IOException -> 0x0045 }
            r2 = r0.capacity();	 Catch:{ IOException -> 0x0045 }
            r2 = new byte[r2];	 Catch:{ IOException -> 0x0045 }
            r0.get(r2);	 Catch:{ IOException -> 0x0045 }
            r0 = new java.io.ByteArrayInputStream;	 Catch:{ IOException -> 0x0045 }
            r0.<init>(r2);	 Catch:{ IOException -> 0x0045 }
            r0 = androidx.camera.core.impl.utils.Exif.createFromInputStream(r0);	 Catch:{ IOException -> 0x0045 }
            r2 = new android.util.Size;	 Catch:{ IOException -> 0x0045 }
            r3 = r0.getWidth();	 Catch:{ IOException -> 0x0045 }
            r4 = r0.getHeight();	 Catch:{ IOException -> 0x0045 }
            r2.<init>(r3, r4);	 Catch:{ IOException -> 0x0045 }
            r0 = r0.getRotation();	 Catch:{ IOException -> 0x0045 }
            goto L_0x0053;
        L_0x0045:
            r0 = move-exception;
            r2 = "Unable to parse JPEG exif";
            r5.notifyCallbackError(r1, r2, r0);
            r6.close();
            return;
        L_0x004f:
            r1 = r5.mRotationDegrees;
            r2 = r0;
            r0 = r1;
        L_0x0053:
            r1 = r6.getImageInfo();
            r1 = r1.getTag();
            r3 = r6.getImageInfo();
            r3 = r3.getTimestamp();
            r1 = androidx.camera.core.ImmutableImageInfo.create(r1, r3, r0);
            r3 = new androidx.camera.core.SettableImageProxy;
            r3.<init>(r6, r2, r1);
            r1 = r5.mTargetRatio;
            if (r1 == 0) goto L_0x009f;
        L_0x0070:
            r0 = r0 % 180;
            if (r0 == 0) goto L_0x0084;
        L_0x0074:
            r0 = new android.util.Rational;
            r1 = r1.getDenominator();
            r2 = r5.mTargetRatio;
            r2 = r2.getNumerator();
            r0.<init>(r1, r2);
            goto L_0x0085;
        L_0x0084:
            r0 = r1;
        L_0x0085:
            r1 = new android.util.Size;
            r2 = r3.getWidth();
            r4 = r3.getHeight();
            r1.<init>(r2, r4);
            r2 = androidx.camera.core.ImageUtil.isAspectRatioValid(r1, r0);
            if (r2 == 0) goto L_0x009f;
        L_0x0098:
            r0 = androidx.camera.core.ImageUtil.computeCropRectFromAspectRatio(r1, r0);
            r3.setCropRect(r0);
        L_0x009f:
            r0 = r5.mListenerExecutor;	 Catch:{ RejectedExecutionException -> 0x00aa }
            r1 = new androidx.camera.core.-$$Lambda$ImageCapture$ImageCaptureRequest$E13UUGhRx8PID5WbaCuwcGP87BA;	 Catch:{ RejectedExecutionException -> 0x00aa }
            r1.<init>(r5, r3);	 Catch:{ RejectedExecutionException -> 0x00aa }
            r0.execute(r1);	 Catch:{ RejectedExecutionException -> 0x00aa }
            goto L_0x00b4;
        L_0x00aa:
            r0 = "ImageCapture";
            r1 = "Unable to post to the supplied executor.";
            android.util.Log.e(r0, r1);
            r6.close();
        L_0x00b4:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.ImageCapture.ImageCaptureRequest.dispatchImage(androidx.camera.core.ImageProxy):void");
        }

        public /* synthetic */ void lambda$dispatchImage$0$ImageCapture$ImageCaptureRequest(ImageProxy imageProxy) {
            this.mCallback.onCaptureSuccess(imageProxy);
        }

        void notifyCallbackError(int r4, java.lang.String r5, java.lang.Throwable r6) {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r3 = this;
            r0 = r3.mDispatched;
            r1 = 0;
            r2 = 1;
            r0 = r0.compareAndSet(r1, r2);
            if (r0 != 0) goto L_0x000b;
        L_0x000a:
            return;
        L_0x000b:
            r0 = r3.mListenerExecutor;	 Catch:{ RejectedExecutionException -> 0x0016 }
            r1 = new androidx.camera.core.-$$Lambda$ImageCapture$ImageCaptureRequest$1G7WSvt8TANxhZtOyewefm68pg4;	 Catch:{ RejectedExecutionException -> 0x0016 }
            r1.<init>(r3, r4, r5, r6);	 Catch:{ RejectedExecutionException -> 0x0016 }
            r0.execute(r1);	 Catch:{ RejectedExecutionException -> 0x0016 }
            goto L_0x001d;
        L_0x0016:
            r4 = "ImageCapture";
            r5 = "Unable to post to the supplied executor.";
            android.util.Log.e(r4, r5);
        L_0x001d:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.ImageCapture.ImageCaptureRequest.notifyCallbackError(int, java.lang.String, java.lang.Throwable):void");
        }

        public /* synthetic */ void lambda$notifyCallbackError$1$ImageCapture$ImageCaptureRequest(int i, String str, Throwable th) {
            this.mCallback.onError(new ImageCaptureException(i, str, th));
        }
    }

    public static final class Metadata {
        private boolean mIsReversedHorizontal;
        private boolean mIsReversedVertical;
        @Nullable
        private Location mLocation;

        public boolean isReversedHorizontal() {
            return this.mIsReversedHorizontal;
        }

        public void setReversedHorizontal(boolean z) {
            this.mIsReversedHorizontal = z;
        }

        public boolean isReversedVertical() {
            return this.mIsReversedVertical;
        }

        public void setReversedVertical(boolean z) {
            this.mIsReversedVertical = z;
        }

        @Nullable
        public Location getLocation() {
            return this.mLocation;
        }

        public void setLocation(@Nullable Location location) {
            this.mLocation = location;
        }
    }

    public interface OnImageSavedCallback {
        void onError(@NonNull ImageCaptureException imageCaptureException);

        void onImageSaved(@NonNull OutputFileResults outputFileResults);
    }

    public static final class OutputFileOptions {
        private static final Metadata EMPTY_METADATA = new Metadata();
        @Nullable
        private final ContentResolver mContentResolver;
        @Nullable
        private final ContentValues mContentValues;
        @Nullable
        private final File mFile;
        @NonNull
        private final Metadata mMetadata;
        @Nullable
        private final OutputStream mOutputStream;
        @Nullable
        private final Uri mSaveCollection;

        public static final class Builder {
            @Nullable
            private ContentResolver mContentResolver;
            @Nullable
            private ContentValues mContentValues;
            @Nullable
            private File mFile;
            @Nullable
            private Metadata mMetadata;
            @Nullable
            private OutputStream mOutputStream;
            @Nullable
            private Uri mSaveCollection;

            public Builder(@NonNull File file) {
                this.mFile = file;
            }

            public Builder(@NonNull ContentResolver contentResolver, @NonNull Uri uri, @NonNull ContentValues contentValues) {
                this.mContentResolver = contentResolver;
                this.mSaveCollection = uri;
                this.mContentValues = contentValues;
            }

            public Builder(@NonNull OutputStream outputStream) {
                this.mOutputStream = outputStream;
            }

            @NonNull
            public Builder setMetadata(@NonNull Metadata metadata) {
                this.mMetadata = metadata;
                return this;
            }

            @NonNull
            public OutputFileOptions build() {
                return new OutputFileOptions(this.mFile, this.mContentResolver, this.mSaveCollection, this.mContentValues, this.mOutputStream, this.mMetadata);
            }
        }

        OutputFileOptions(@Nullable File file, @Nullable ContentResolver contentResolver, @Nullable Uri uri, @Nullable ContentValues contentValues, @Nullable OutputStream outputStream, @Nullable Metadata metadata) {
            this.mFile = file;
            this.mContentResolver = contentResolver;
            this.mSaveCollection = uri;
            this.mContentValues = contentValues;
            this.mOutputStream = outputStream;
            if (metadata == null) {
                metadata = EMPTY_METADATA;
            }
            this.mMetadata = metadata;
        }

        @Nullable
        File getFile() {
            return this.mFile;
        }

        @Nullable
        ContentResolver getContentResolver() {
            return this.mContentResolver;
        }

        @Nullable
        Uri getSaveCollection() {
            return this.mSaveCollection;
        }

        @Nullable
        ContentValues getContentValues() {
            return this.mContentValues;
        }

        @Nullable
        OutputStream getOutputStream() {
            return this.mOutputStream;
        }

        @NonNull
        Metadata getMetadata() {
            return this.mMetadata;
        }
    }

    public static class OutputFileResults {
        @Nullable
        private Uri mSavedUri;

        OutputFileResults(@Nullable Uri uri) {
            this.mSavedUri = uri;
        }

        @Nullable
        public Uri getSavedUri() {
            return this.mSavedUri;
        }
    }

    private static class TakePictureLock implements OnImageCloseListener {
        @GuardedBy("mLock")
        private ImageCaptureRequest mCurrentRequest = null;
        @GuardedBy("mLock")
        private final ImageCapture mImageCapture;
        private final Object mLock = new Object();
        private final int mMaxImages;
        @GuardedBy("mLock")
        private int mOutstandingImages = 0;

        TakePictureLock(int i, ImageCapture imageCapture) {
            this.mMaxImages = i;
            this.mImageCapture = imageCapture;
        }

        boolean lockTakePicture(ImageCaptureRequest imageCaptureRequest) {
            synchronized (this.mLock) {
                if (this.mOutstandingImages < this.mMaxImages) {
                    if (this.mCurrentRequest == null) {
                        this.mCurrentRequest = imageCaptureRequest;
                        return true;
                    }
                }
                return null;
            }
        }

        @Nullable
        ImageProxy tryAcquireImage(ImageReaderProxy imageReaderProxy, ImageCaptureRequest imageCaptureRequest) {
            synchronized (this.mLock) {
                if (this.mCurrentRequest != imageCaptureRequest) {
                    Log.e(ImageCapture.TAG, "Attempting to acquire image with incorrect request");
                    return null;
                }
                try {
                    imageReaderProxy = imageReaderProxy.acquireLatestImage();
                    if (imageReaderProxy != null) {
                        imageCaptureRequest = new SingleCloseImageProxy(imageReaderProxy);
                        try {
                            imageCaptureRequest.addOnImageCloseListener(this);
                            this.mOutstandingImages++;
                        } catch (IllegalStateException e) {
                            imageReaderProxy = e;
                            Log.e(ImageCapture.TAG, "Failed to acquire latest image.", imageReaderProxy);
                            return imageCaptureRequest;
                        }
                    }
                    imageCaptureRequest = null;
                } catch (IllegalStateException e2) {
                    imageReaderProxy = e2;
                    imageCaptureRequest = null;
                    Log.e(ImageCapture.TAG, "Failed to acquire latest image.", imageReaderProxy);
                    return imageCaptureRequest;
                }
            }
        }

        public void onImageClose(ImageProxy imageProxy) {
            synchronized (this.mLock) {
                this.mOutstandingImages--;
                ScheduledExecutorService mainThreadExecutor = CameraXExecutors.mainThreadExecutor();
                ImageCapture imageCapture = this.mImageCapture;
                Objects.requireNonNull(imageCapture);
                mainThreadExecutor.execute(new -$$Lambda$yfOD6i21YfFnMd1B6A6ekn93X8I(imageCapture));
            }
        }

        boolean unlockTakePicture(ImageCaptureRequest imageCaptureRequest) {
            synchronized (this.mLock) {
                if (this.mCurrentRequest != imageCaptureRequest) {
                    return null;
                }
                this.mCurrentRequest = null;
                imageCaptureRequest = CameraXExecutors.mainThreadExecutor();
                ImageCapture imageCapture = this.mImageCapture;
                Objects.requireNonNull(imageCapture);
                imageCaptureRequest.execute(new -$$Lambda$yfOD6i21YfFnMd1B6A6ekn93X8I(imageCapture));
                return true;
            }
        }

        void cancelTakePicture(Throwable th) {
            synchronized (this.mLock) {
                if (this.mCurrentRequest != null) {
                    this.mCurrentRequest.notifyCallbackError(ImageCapture.getError(th), th.getMessage(), th);
                }
                this.mCurrentRequest = null;
            }
        }
    }

    static final class TakePictureState {
        boolean mIsAePrecaptureTriggered = false;
        boolean mIsAfTriggered = false;
        boolean mIsFlashTriggered = false;
        CameraCaptureResult mPreCaptureState = EmptyCameraCaptureResult.create();

        TakePictureState() {
        }
    }

    static /* synthetic */ void lambda$new$0(ImageReaderProxy imageReaderProxy) {
        String str = TAG;
        try {
            imageReaderProxy = imageReaderProxy.acquireLatestImage();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Discarding ImageProxy which was inadvertently acquired: ");
            stringBuilder.append(imageReaderProxy);
            Log.d(str, stringBuilder.toString());
            if (imageReaderProxy != null) {
                imageReaderProxy.close();
            }
        } catch (ImageReaderProxy imageReaderProxy2) {
            Log.e(str, "Failed to acquire latest image.", imageReaderProxy2);
        } catch (ImageReaderProxy imageReaderProxy22) {
            th.addSuppressed(imageReaderProxy22);
        }
    }

    ImageCapture(@NonNull ImageCaptureConfig imageCaptureConfig) {
        super(imageCaptureConfig);
        Preconditions.checkArgument(this.mMaxCaptureStages >= 1 ? true : null, "Maximum outstanding image count must be at least 1");
        this.mCaptureBundle = this.mConfig.getCaptureBundle(CaptureBundles.singleDefaultCaptureBundle());
        this.mIoExecutor = (Executor) Preconditions.checkNotNull(this.mConfig.getIoExecutor(CameraXExecutors.ioExecutor()));
        imageCaptureConfig = this.mCaptureMode;
        if (imageCaptureConfig == null) {
            this.mEnableCheck3AConverged = true;
        } else if (imageCaptureConfig == 1) {
            this.mEnableCheck3AConverged = false;
        }
        this.mCaptureConfig = androidx.camera.core.impl.CaptureConfig.Builder.createFrom(this.mConfig).build();
    }

    androidx.camera.core.impl.SessionConfig.Builder createPipeline(@NonNull String str, @NonNull ImageCaptureConfig imageCaptureConfig, @NonNull Size size) {
        ImageReaderProxy metadataImageReader;
        Threads.checkMainThread();
        androidx.camera.core.impl.SessionConfig.Builder createFrom = androidx.camera.core.impl.SessionConfig.Builder.createFrom(imageCaptureConfig);
        createFrom.addRepeatingCameraCaptureCallback(this.mSessionCallbackChecker);
        if (this.mCaptureProcessor != null) {
            ImageReaderProxy processingImageReader = new ProcessingImageReader(size.getWidth(), size.getHeight(), getImageFormat(), this.mMaxCaptureStages, this.mExecutor, getCaptureBundle(CaptureBundles.singleDefaultCaptureBundle()), this.mCaptureProcessor);
            this.mMetadataMatchingCaptureCallback = processingImageReader.getCameraCaptureCallback();
            this.mImageReader = processingImageReader;
        } else {
            metadataImageReader = new MetadataImageReader(size.getWidth(), size.getHeight(), getImageFormat(), 2);
            this.mMetadataMatchingCaptureCallback = metadataImageReader.getCameraCaptureCallback();
            this.mImageReader = metadataImageReader;
        }
        this.mImageReader.setOnImageAvailableListener(this.mClosingListener, CameraXExecutors.mainThreadExecutor());
        metadataImageReader = this.mImageReader;
        DeferrableSurface deferrableSurface = this.mDeferrableSurface;
        if (deferrableSurface != null) {
            deferrableSurface.close();
        }
        this.mDeferrableSurface = new ImmediateSurface(this.mImageReader.getSurface());
        this.mDeferrableSurface.getTerminationFuture().addListener(new -$$Lambda$ImageCapture$Vf5UkEeKzJ3gwBqrXHGUerqeM7c(metadataImageReader), CameraXExecutors.mainThreadExecutor());
        createFrom.addNonRepeatingSurface(this.mDeferrableSurface);
        createFrom.addErrorListener(new -$$Lambda$ImageCapture$vo2FN-NBh2zJowDghO6l4OnBl-M(this, str, imageCaptureConfig, size));
        return createFrom;
    }

    public /* synthetic */ void lambda$createPipeline$2$ImageCapture(String str, ImageCaptureConfig imageCaptureConfig, Size size, SessionConfig sessionConfig, SessionError sessionError) {
        clearPipeline();
        if (isCurrentlyBoundCamera(str) != null) {
            this.mSessionConfigBuilder = createPipeline(str, imageCaptureConfig, size);
            updateSessionConfig(this.mSessionConfigBuilder.build());
            notifyReset();
        }
    }

    void clearPipeline() {
        Threads.checkMainThread();
        DeferrableSurface deferrableSurface = this.mDeferrableSurface;
        this.mDeferrableSurface = null;
        this.mImageReader = null;
        if (deferrableSurface != null) {
            deferrableSurface.close();
        }
    }

    @Nullable
    @RestrictTo({Scope.LIBRARY_GROUP})
    protected androidx.camera.core.impl.UseCaseConfig.Builder<?, ?, ?> getDefaultBuilder(@Nullable CameraInfo cameraInfo) {
        ImageCaptureConfig imageCaptureConfig = (ImageCaptureConfig) CameraX.getDefaultUseCaseConfig(ImageCaptureConfig.class, cameraInfo);
        return imageCaptureConfig != null ? Builder.fromConfig(imageCaptureConfig) : null;
    }

    @RestrictTo({Scope.LIBRARY_GROUP})
    protected void onCameraControlReady() {
        getCameraControl().setFlashMode(this.mFlashMode);
    }

    public int getFlashMode() {
        return this.mFlashMode;
    }

    public void setFlashMode(int i) {
        this.mFlashMode = i;
        if (getBoundCamera() != null) {
            getCameraControl().setFlashMode(i);
        }
    }

    public void setCropAspectRatio(@NonNull Rational rational) {
        ImageCaptureConfig imageCaptureConfig = (ImageCaptureConfig) getUseCaseConfig();
        Builder fromConfig = Builder.fromConfig(imageCaptureConfig);
        if (!rational.equals(imageCaptureConfig.getTargetAspectRatioCustom(null))) {
            fromConfig.setTargetAspectRatioCustom(rational);
            updateUseCaseConfig(fromConfig.getUseCaseConfig());
            this.mConfig = (ImageCaptureConfig) getUseCaseConfig();
        }
    }

    public int getTargetRotation() {
        return ((ImageOutputConfig) getUseCaseConfig()).getTargetRotation();
    }

    public void setTargetRotation(int i) {
        ImageCaptureConfig imageCaptureConfig = (ImageCaptureConfig) getUseCaseConfig();
        Object fromConfig = Builder.fromConfig(imageCaptureConfig);
        int targetRotation = imageCaptureConfig.getTargetRotation(-1);
        if (targetRotation == -1 || targetRotation != i) {
            UseCaseConfigUtil.updateTargetRotationAndRelatedConfigs(fromConfig, i);
            updateUseCaseConfig(fromConfig.getUseCaseConfig());
            this.mConfig = (ImageCaptureConfig) getUseCaseConfig();
        }
    }

    public int getCaptureMode() {
        return this.mCaptureMode;
    }

    public void takePicture(@NonNull Executor executor, @NonNull OnImageCapturedCallback onImageCapturedCallback) {
        if (Looper.getMainLooper() != Looper.myLooper()) {
            CameraXExecutors.mainThreadExecutor().execute(new -$$Lambda$ImageCapture$3TBxQKmNJ9VTGCKo1ZKi7E3ESgI(this, executor, onImageCapturedCallback));
        } else {
            sendImageCaptureRequest(executor, onImageCapturedCallback);
        }
    }

    public /* synthetic */ void lambda$takePicture$3$ImageCapture(Executor executor, OnImageCapturedCallback onImageCapturedCallback) {
        takePicture(executor, onImageCapturedCallback);
    }

    public void takePicture(@NonNull OutputFileOptions outputFileOptions, @NonNull Executor executor, @NonNull final OnImageSavedCallback onImageSavedCallback) {
        if (Looper.getMainLooper() != Looper.myLooper()) {
            CameraXExecutors.mainThreadExecutor().execute(new -$$Lambda$ImageCapture$GKCJoIxQ7x6CHqe5VLbTJu0vu5E(this, outputFileOptions, executor, onImageSavedCallback));
            return;
        }
        final androidx.camera.core.ImageSaver.OnImageSavedCallback anonymousClass2 = new androidx.camera.core.ImageSaver.OnImageSavedCallback() {
            public void onImageSaved(@NonNull OutputFileResults outputFileResults) {
                onImageSavedCallback.onImageSaved(outputFileResults);
            }

            public void onError(SaveError saveError, String str, @Nullable Throwable th) {
                int i = 1;
                if (AnonymousClass9.$SwitchMap$androidx$camera$core$ImageSaver$SaveError[saveError.ordinal()] != 1) {
                    i = 0;
                }
                onImageSavedCallback.onError(new ImageCaptureException(i, str, th));
            }
        };
        final OutputFileOptions outputFileOptions2 = outputFileOptions;
        final Executor executor2 = executor;
        final OnImageSavedCallback onImageSavedCallback2 = onImageSavedCallback;
        sendImageCaptureRequest(CameraXExecutors.mainThreadExecutor(), new OnImageCapturedCallback() {
            public void onCaptureSuccess(@NonNull ImageProxy imageProxy) {
                ImageCapture.this.mIoExecutor.execute(new ImageSaver(imageProxy, outputFileOptions2, imageProxy.getImageInfo().getRotationDegrees(), executor2, anonymousClass2));
            }

            public void onError(@NonNull ImageCaptureException imageCaptureException) {
                onImageSavedCallback2.onError(imageCaptureException);
            }
        });
    }

    public /* synthetic */ void lambda$takePicture$4$ImageCapture(OutputFileOptions outputFileOptions, Executor executor, OnImageSavedCallback onImageSavedCallback) {
        takePicture(outputFileOptions, executor, onImageSavedCallback);
    }

    @UiThread
    @RestrictTo({Scope.LIBRARY_GROUP})
    public void onStateOffline() {
        abortImageCaptureRequests();
    }

    private void abortImageCaptureRequests() {
        Throwable cameraClosedException = new CameraClosedException("Camera is closed.");
        for (ImageCaptureRequest notifyCallbackError : this.mPendingImageCaptureRequests) {
            notifyCallbackError.notifyCallbackError(getError(cameraClosedException), cameraClosedException.getMessage(), cameraClosedException);
        }
        this.mPendingImageCaptureRequests.clear();
        this.mTakePictureLock.cancelTakePicture(cameraClosedException);
    }

    @UiThread
    private void sendImageCaptureRequest(@Nullable Executor executor, OnImageCapturedCallback onImageCapturedCallback) {
        CameraInternal boundCamera = getBoundCamera();
        if (boundCamera == null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Not bound to a valid Camera [");
            stringBuilder.append(this);
            stringBuilder.append("]");
            onImageCapturedCallback.onError(new ImageCaptureException(4, stringBuilder.toString(), null));
            return;
        }
        this.mPendingImageCaptureRequests.offer(new ImageCaptureRequest(boundCamera.getCameraInfoInternal().getSensorRotationDegrees(this.mConfig.getTargetRotation(0)), getJpegQuality(), this.mConfig.getTargetAspectRatioCustom(null), executor, onImageCapturedCallback));
        issueImageCaptureRequests();
    }

    @IntRange(from = 1, to = 100)
    private int getJpegQuality() {
        int i = this.mCaptureMode;
        if (i == 0) {
            return 100;
        }
        if (i == 1) {
            return 95;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("CaptureMode ");
        stringBuilder.append(this.mCaptureMode);
        stringBuilder.append(" is invalid");
        throw new IllegalStateException(stringBuilder.toString());
    }

    @UiThread
    void issueImageCaptureRequests() {
        ImageCaptureRequest imageCaptureRequest = (ImageCaptureRequest) this.mPendingImageCaptureRequests.poll();
        if (imageCaptureRequest != null) {
            boolean takePictureInternal = takePictureInternal(imageCaptureRequest);
            String str = TAG;
            if (!takePictureInternal) {
                Log.d(str, "Unable to issue take picture. Re-queuing image capture request");
                this.mPendingImageCaptureRequests.offerFirst(imageCaptureRequest);
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Size of image capture request queue: ");
            stringBuilder.append(this.mPendingImageCaptureRequests.size());
            Log.d(str, stringBuilder.toString());
        }
    }

    private boolean takePictureInternal(@NonNull final ImageCaptureRequest imageCaptureRequest) {
        if (!this.mTakePictureLock.lockTakePicture(imageCaptureRequest)) {
            return null;
        }
        this.mImageReader.setOnImageAvailableListener(new -$$Lambda$ImageCapture$Se2-g8H9Ol9SWt0Z5CI8LH4ED7w(this, imageCaptureRequest), CameraXExecutors.mainThreadExecutor());
        final TakePictureState takePictureState = new TakePictureState();
        FutureChain.from(preTakePicture(takePictureState)).transformAsync(new -$$Lambda$ImageCapture$FwmdWImX9Ye3d0zGMvHct0lO2Xk(this, imageCaptureRequest), this.mExecutor).addCallback(new FutureCallback<Void>() {
            public void onSuccess(Void voidR) {
                ImageCapture.this.postTakePicture(takePictureState);
            }

            public void onFailure(Throwable th) {
                Log.e(ImageCapture.TAG, "takePictureInternal onFailure", th);
                ImageCapture.this.postTakePicture(takePictureState);
                CameraXExecutors.mainThreadExecutor().execute(new -$$Lambda$ImageCapture$4$MTDpzzYIsR_R-GpGEj2QXeu1160(this, imageCaptureRequest, th));
            }

            public /* synthetic */ void lambda$onFailure$0$ImageCapture$4(ImageCaptureRequest imageCaptureRequest, Throwable th) {
                imageCaptureRequest.notifyCallbackError(ImageCapture.getError(th), th != null ? th.getMessage() : "Unknown error", th);
                if (ImageCapture.this.mTakePictureLock.unlockTakePicture(imageCaptureRequest) == null) {
                    Log.d(ImageCapture.TAG, "Error unlocking wrong request");
                }
            }
        }, this.mExecutor);
        return true;
    }

    public /* synthetic */ void lambda$takePictureInternal$5$ImageCapture(ImageCaptureRequest imageCaptureRequest, ImageReaderProxy imageReaderProxy) {
        imageReaderProxy = this.mTakePictureLock.tryAcquireImage(imageReaderProxy, imageCaptureRequest);
        if (imageReaderProxy != null) {
            imageCaptureRequest.dispatchImage(imageReaderProxy);
        }
        if (this.mTakePictureLock.unlockTakePicture(imageCaptureRequest) == null) {
            Log.d(TAG, "Error unlocking after dispatch");
        }
    }

    public /* synthetic */ ListenableFuture lambda$takePictureInternal$6$ImageCapture(ImageCaptureRequest imageCaptureRequest, Void voidR) throws Exception {
        return issueTakePicture(imageCaptureRequest);
    }

    @NonNull
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ImageCapture:");
        stringBuilder.append(getName());
        return stringBuilder.toString();
    }

    static int getError(Throwable th) {
        if (th instanceof CameraClosedException) {
            return 3;
        }
        return (th instanceof CaptureFailedException) != null ? 2 : null;
    }

    @RestrictTo({Scope.LIBRARY_GROUP})
    public void clear() {
        clearPipeline();
        this.mExecutor.shutdown();
    }

    @NonNull
    @RestrictTo({Scope.LIBRARY_GROUP})
    protected Size onSuggestedResolutionUpdated(@NonNull Size size) {
        this.mSessionConfigBuilder = createPipeline(getBoundCameraId(), this.mConfig, size);
        updateSessionConfig(this.mSessionConfigBuilder.build());
        notifyActive();
        return size;
    }

    private ListenableFuture<Void> preTakePicture(TakePictureState takePictureState) {
        return FutureChain.from(getPreCaptureStateIfNeeded()).transformAsync(new -$$Lambda$ImageCapture$titIgcLzCEMQ_nAX52EZpzdp7WA(this, takePictureState), this.mExecutor).transform(-$$Lambda$ImageCapture$C_GFpnhq4iWGnsxqH98jMkWKOWg.INSTANCE, this.mExecutor);
    }

    public /* synthetic */ ListenableFuture lambda$preTakePicture$7$ImageCapture(TakePictureState takePictureState, CameraCaptureResult cameraCaptureResult) throws Exception {
        takePictureState.mPreCaptureState = cameraCaptureResult;
        triggerAfIfNeeded(takePictureState);
        if (isFlashRequired(takePictureState) != null) {
            takePictureState.mIsFlashTriggered = true;
            triggerAePrecapture(takePictureState);
        }
        return check3AConverged(takePictureState);
    }

    public /* synthetic */ void lambda$postTakePicture$9$ImageCapture(TakePictureState takePictureState) {
        cancelAfAeTrigger(takePictureState);
    }

    void postTakePicture(TakePictureState takePictureState) {
        this.mExecutor.execute(new -$$Lambda$ImageCapture$ynb-pYfrtrQASytXNtToI3IXMF4(this, takePictureState));
    }

    private ListenableFuture<CameraCaptureResult> getPreCaptureStateIfNeeded() {
        if (!this.mEnableCheck3AConverged) {
            if (getFlashMode() != 0) {
                return Futures.immediateFuture(null);
            }
        }
        return this.mSessionCallbackChecker.checkCaptureResult(new CaptureResultChecker<CameraCaptureResult>() {
            public CameraCaptureResult check(@NonNull CameraCaptureResult cameraCaptureResult) {
                return cameraCaptureResult;
            }
        });
    }

    boolean isFlashRequired(TakePictureState takePictureState) {
        int flashMode = getFlashMode();
        boolean z = false;
        if (flashMode == 0) {
            if (takePictureState.mPreCaptureState.getAeState() == AeState.FLASH_REQUIRED) {
                z = true;
            }
            return z;
        } else if (flashMode == 1) {
            return true;
        } else {
            if (flashMode == 2) {
                return false;
            }
            throw new AssertionError(getFlashMode());
        }
    }

    ListenableFuture<Boolean> check3AConverged(TakePictureState takePictureState) {
        boolean z = this.mEnableCheck3AConverged;
        Boolean valueOf = Boolean.valueOf(false);
        if (!z && !takePictureState.mIsFlashTriggered) {
            return Futures.immediateFuture(valueOf);
        }
        if (is3AConverged(takePictureState.mPreCaptureState) != null) {
            return Futures.immediateFuture(Boolean.valueOf(true));
        }
        return this.mSessionCallbackChecker.checkCaptureResult(new CaptureResultChecker<Boolean>() {
            public Boolean check(@NonNull CameraCaptureResult cameraCaptureResult) {
                return ImageCapture.this.is3AConverged(cameraCaptureResult) != null ? Boolean.valueOf(true) : null;
            }
        }, 1000, valueOf);
    }

    boolean is3AConverged(CameraCaptureResult cameraCaptureResult) {
        boolean z = false;
        if (cameraCaptureResult == null) {
            return false;
        }
        Object obj;
        Object obj2;
        if (!(cameraCaptureResult.getAfMode() == AfMode.ON_CONTINUOUS_AUTO || cameraCaptureResult.getAfMode() == AfMode.OFF || cameraCaptureResult.getAfMode() == AfMode.UNKNOWN || cameraCaptureResult.getAfState() == AfState.FOCUSED || cameraCaptureResult.getAfState() == AfState.LOCKED_FOCUSED)) {
            if (cameraCaptureResult.getAfState() != AfState.LOCKED_NOT_FOCUSED) {
                obj = null;
                if (cameraCaptureResult.getAeState() != AeState.CONVERGED) {
                    if (cameraCaptureResult.getAeState() == AeState.UNKNOWN) {
                        obj2 = null;
                        if (cameraCaptureResult.getAwbState() != AwbState.CONVERGED) {
                            if (cameraCaptureResult.getAwbState() != AwbState.UNKNOWN) {
                                cameraCaptureResult = null;
                                if (!(obj == null || r2 == null || r7 == null)) {
                                    z = true;
                                }
                                return z;
                            }
                        }
                        cameraCaptureResult = true;
                        z = true;
                        return z;
                    }
                }
                obj2 = 1;
                if (cameraCaptureResult.getAwbState() != AwbState.CONVERGED) {
                    if (cameraCaptureResult.getAwbState() != AwbState.UNKNOWN) {
                        cameraCaptureResult = null;
                        z = true;
                        return z;
                    }
                }
                cameraCaptureResult = true;
                z = true;
                return z;
            }
        }
        obj = 1;
        if (cameraCaptureResult.getAeState() != AeState.CONVERGED) {
            if (cameraCaptureResult.getAeState() == AeState.UNKNOWN) {
                obj2 = null;
                if (cameraCaptureResult.getAwbState() != AwbState.CONVERGED) {
                    if (cameraCaptureResult.getAwbState() != AwbState.UNKNOWN) {
                        cameraCaptureResult = null;
                        z = true;
                        return z;
                    }
                }
                cameraCaptureResult = true;
                z = true;
                return z;
            }
        }
        obj2 = 1;
        if (cameraCaptureResult.getAwbState() != AwbState.CONVERGED) {
            if (cameraCaptureResult.getAwbState() != AwbState.UNKNOWN) {
                cameraCaptureResult = null;
                z = true;
                return z;
            }
        }
        cameraCaptureResult = true;
        z = true;
        return z;
    }

    void triggerAfIfNeeded(TakePictureState takePictureState) {
        if (this.mEnableCheck3AConverged && takePictureState.mPreCaptureState.getAfMode() == AfMode.ON_MANUAL_AUTO && takePictureState.mPreCaptureState.getAfState() == AfState.INACTIVE) {
            triggerAf(takePictureState);
        }
    }

    private void triggerAf(TakePictureState takePictureState) {
        takePictureState.mIsAfTriggered = true;
        getCameraControl().triggerAf();
    }

    void triggerAePrecapture(TakePictureState takePictureState) {
        takePictureState.mIsAePrecaptureTriggered = true;
        getCameraControl().triggerAePrecapture();
    }

    void cancelAfAeTrigger(TakePictureState takePictureState) {
        if (takePictureState.mIsAfTriggered || takePictureState.mIsAePrecaptureTriggered) {
            getCameraControl().cancelAfAeTrigger(takePictureState.mIsAfTriggered, takePictureState.mIsAePrecaptureTriggered);
            takePictureState.mIsAfTriggered = false;
            takePictureState.mIsAePrecaptureTriggered = false;
        }
    }

    ListenableFuture<Void> issueTakePicture(@NonNull ImageCaptureRequest imageCaptureRequest) {
        Collection arrayList = new ArrayList();
        List arrayList2 = new ArrayList();
        CaptureBundle captureBundle;
        if (this.mCaptureProcessor != null) {
            captureBundle = getCaptureBundle(null);
            if (captureBundle == null) {
                return Futures.immediateFailedFuture(new IllegalArgumentException("ImageCapture cannot set empty CaptureBundle."));
            }
            if (captureBundle.getCaptureStages().size() > this.mMaxCaptureStages) {
                return Futures.immediateFailedFuture(new IllegalArgumentException("ImageCapture has CaptureStages > Max CaptureStage size"));
            }
            ((ProcessingImageReader) this.mImageReader).setCaptureBundle(captureBundle);
        } else {
            captureBundle = getCaptureBundle(CaptureBundles.singleDefaultCaptureBundle());
            if (captureBundle.getCaptureStages().size() > 1) {
                return Futures.immediateFailedFuture(new IllegalArgumentException("ImageCapture have no CaptureProcess set with CaptureBundle size > 1."));
            }
        }
        for (CaptureStage captureStage : r2.getCaptureStages()) {
            androidx.camera.core.impl.CaptureConfig.Builder builder = new androidx.camera.core.impl.CaptureConfig.Builder();
            builder.setTemplateType(this.mCaptureConfig.getTemplateType());
            builder.addImplementationOptions(this.mCaptureConfig.getImplementationOptions());
            builder.addAllCameraCaptureCallbacks(this.mSessionConfigBuilder.getSingleCameraCaptureCallbacks());
            builder.addSurface(this.mDeferrableSurface);
            builder.addImplementationOption(CaptureConfig.OPTION_ROTATION, Integer.valueOf(imageCaptureRequest.mRotationDegrees));
            builder.addImplementationOption(CaptureConfig.OPTION_JPEG_QUALITY, Integer.valueOf(imageCaptureRequest.mJpegQuality));
            builder.addImplementationOptions(captureStage.getCaptureConfig().getImplementationOptions());
            builder.setTag(captureStage.getCaptureConfig().getTag());
            builder.addCameraCaptureCallback(this.mMetadataMatchingCaptureCallback);
            arrayList.add(CallbackToFutureAdapter.getFuture(new -$$Lambda$ImageCapture$5JLyPf4u5drRQ_HJ2fPCo738ics(this, builder, arrayList2, captureStage)));
        }
        getCameraControl().submitCaptureRequests(arrayList2);
        return Futures.transform(Futures.allAsList(arrayList), -$$Lambda$ImageCapture$WNq6-haNO4IMmVes0WnqB75kIGY.INSTANCE, CameraXExecutors.directExecutor());
    }

    public /* synthetic */ Object lambda$issueTakePicture$10$ImageCapture(androidx.camera.core.impl.CaptureConfig.Builder builder, List list, CaptureStage captureStage, final Completer completer) throws Exception {
        builder.addCameraCaptureCallback(new CameraCaptureCallback() {
            public void onCaptureCompleted(@NonNull CameraCaptureResult cameraCaptureResult) {
                completer.set(null);
            }

            public void onCaptureFailed(@NonNull CameraCaptureFailure cameraCaptureFailure) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Capture request failed with reason ");
                stringBuilder.append(cameraCaptureFailure.getReason());
                completer.setException(new CaptureFailedException(stringBuilder.toString()));
            }

            public void onCaptureCancelled() {
                completer.setException(new CameraClosedException("Capture request is cancelled because camera is closed"));
            }
        });
        list.add(builder.build());
        builder = new StringBuilder();
        builder.append("issueTakePicture[stage=");
        builder.append(captureStage.getId());
        builder.append("]");
        return builder.toString();
    }

    private CaptureBundle getCaptureBundle(CaptureBundle captureBundle) {
        List captureStages = this.mCaptureBundle.getCaptureStages();
        if (captureStages != null) {
            return captureStages.isEmpty() ? captureBundle : CaptureBundles.createCaptureBundle(captureStages);
        } else {
            return captureBundle;
        }
    }
}

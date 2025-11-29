package io.agora.rtc.video;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import android.view.Surface;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import io.agora.rtc.internal.Logging;
import io.agora.rtc.utils.ThreadUtils;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes11.dex */
public class MediaCodecVideoDecoder {
    private static final int DEQUEUE_INPUT_TIMEOUT = 100000;
    private static final String H264_MIME_TYPE = "video/avc";
    private static final String H265_MIME_TYPE = "video/hevc";
    private static final long MAX_DECODE_TIME_MS = 2000;
    private static final int MAX_QUEUED_OUTPUTBUFFERS = 3;
    private static final int MEDIA_CODEC_RELEASE_TIMEOUT_MS = 5000;
    private static final String TAG = "MediaCodecVideoDecoder";
    private static final String VP8_MIME_TYPE = "video/x-vnd.on2.vp8";
    private static final String VP9_MIME_TYPE = "video/x-vnd.on2.vp9";
    private static int codecErrors;
    private static MediaCodecVideoDecoderErrorCallback errorCallback;
    private static MediaCodecVideoDecoder runningInstance;
    private HandlerThread asyncHandlerThread;
    private String codecName;
    private int colorFormat;
    private int cropHeight;
    private int cropWidth;
    private MediaCodecDecoderCallback decoderCallback;
    private int droppedFrames;
    private boolean hasDecodedFirstFrame;
    private int height;
    @Deprecated
    ByteBuffer[] inputBuffers;
    private MediaCodec mediaCodec;
    private Thread mediaCodecThread;
    private long nativeHandle;
    @Deprecated
    ByteBuffer[] outputBuffers;
    private int sliceHeight;
    private int stride;
    private int supportCodecs;
    private boolean useSurface;
    private int width;
    private static Set<String> hwDecoderDisabledTypes = new HashSet();
    private static final String[] supportedVp8HwCodecPrefixes = {"OMX.qcom.", "OMX.Nvidia.", "OMX.Exynos.", "OMX.Intel."};
    private static final String[] supportedVp9HwCodecPrefixes = {"OMX.qcom.", "OMX.Exynos."};
    private static final String[] supportedH264HwCodecPrefixes = {"OMX.qcom.", "OMX.Exynos.", "OMX.rk.", "OMX.sprd.", "OMX.amlogic.", "OMX.IMG.TOPAZ.", "OMX.IMG.MSVDX.", "OMX.hisi.", "OMX.k3.", "OMX.allwinner.", "OMX.MTK.", "OMX.Nvidia.", "OMX.Intel.", "OMX.MS."};
    private static final String[] supportedH265HwCodecPrefixes = {"OMX.qcom.", "OMX.Exynos.", "OMX.rk.", "OMX.sprd.", "OMX.amlogic.", "OMX.IMG.TOPAZ.", "OMX.IMG.MSVDX.", "OMX.hisi.", "OMX.k3.", "OMX.allwinner.", "OMX.MTK.", "OMX.Nvidia.", "OMX.Intel.", "OMX.MS.", "OMX.google."};
    private static final int COLOR_QCOM_FORMATYUV420PackedSemiPlanar32m = 2141391876;
    private static final List<Integer> supportedColorList = Arrays.asList(19, 21, 2141391872, Integer.valueOf((int) COLOR_QCOM_FORMATYUV420PackedSemiPlanar32m));
    private static AtomicInteger currentInstances = new AtomicInteger(0);
    private static boolean preferGoogleSoftwareDecoder = false;
    private boolean useAsyncMode = false;
    private int supportInstances = 1;
    private final Queue<TimeStamps> decodeStartTimeMs = new LinkedList();
    private Surface surface = null;
    private final Queue<DecodedOutputBuffer> dequeuedSurfaceOutputBuffers = new LinkedList();

    /* loaded from: classes11.dex */
    public interface MediaCodecVideoDecoderErrorCallback {
        void onMediaCodecVideoDecoderCriticalError(int i);
    }

    /* loaded from: classes11.dex */
    public enum VideoCodecType {
        VIDEO_CODEC_VP8,
        VIDEO_CODEC_VP9,
        VIDEO_CODEC_H264,
        VIDEO_CODEC_H265
    }

    private void checkOnMediaCodecThread() throws IllegalStateException {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public native void deliverOutputBufferReady(DecodedOutputBuffer decodedOutputBuffer, long j);

    public static boolean isAsyncModeSupported() {
        return false;
    }

    public static void setErrorCallback(MediaCodecVideoDecoderErrorCallback mediaCodecVideoDecoderErrorCallback) {
        errorCallback = mediaCodecVideoDecoderErrorCallback;
    }

    public static void disableVp8HwCodec() {
        Logging.m120w(TAG, "VP8 decoding is disabled by application.");
        hwDecoderDisabledTypes.add("video/x-vnd.on2.vp8");
    }

    public static void disableVp9HwCodec() {
        Logging.m120w(TAG, "VP9 decoding is disabled by application.");
        hwDecoderDisabledTypes.add("video/x-vnd.on2.vp9");
    }

    public static void disableH264HwCodec() {
        Logging.m120w(TAG, "H.264 decoding is disabled by application.");
        hwDecoderDisabledTypes.add("video/avc");
    }

    public static void disableH265HwCodec() {
        Logging.m120w(TAG, "H.265 decoding is disabled by application.");
        hwDecoderDisabledTypes.add("video/hevc");
    }

    public static boolean isVp8HwSupported() {
        return !hwDecoderDisabledTypes.contains("video/x-vnd.on2.vp8") && findDecoder("video/x-vnd.on2.vp8", supportedVp8HwCodecPrefixes) != null;
    }

    public static boolean isVp9HwSupported() {
        return !hwDecoderDisabledTypes.contains("video/x-vnd.on2.vp9") && findDecoder("video/x-vnd.on2.vp9", supportedVp9HwCodecPrefixes) != null;
    }

    public static boolean isH264HwSupported() {
        return !hwDecoderDisabledTypes.contains("video/avc") && findDecoder("video/avc", supportedH264HwCodecPrefixes) != null;
    }

    public static boolean isH265HwSupported() {
        return !hwDecoderDisabledTypes.contains("video/hevc") && findDecoder("video/hevc", supportedH265HwCodecPrefixes) != null;
    }

    public static void printStackTrace() {
        Thread thread;
        MediaCodecVideoDecoder mediaCodecVideoDecoder = runningInstance;
        if (!(mediaCodecVideoDecoder == null || (thread = mediaCodecVideoDecoder.mediaCodecThread) == null)) {
            StackTraceElement[] stackTrace = thread.getStackTrace();
            if (stackTrace.length > 0) {
                Logging.m127d(TAG, "MediaCodecVideoDecoder stacks trace:");
                for (StackTraceElement stackTraceElement : stackTrace) {
                    Logging.m127d(TAG, stackTraceElement.toString());
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes11.dex */
    public static class DecoderProperties {
        public final String codecName;
        public final int colorFormat;

        public DecoderProperties(String str, int i) {
            this.codecName = str;
            this.colorFormat = i;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0078, code lost:
        if (r5.startsWith("OMX.google.") != false) goto L_0x008c;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static DecoderProperties findDecoder(String str, String[] strArr) {
        MediaCodecInfo mediaCodecInfo;
        String str2;
        int[] iArr;
        int[] iArr2;
        if (Build.VERSION.SDK_INT < 19) {
            return null;
        }
        Logging.m122i(TAG, "Trying to find HW decoder for mime " + str);
        for (int i = 0; i < MediaCodecList.getCodecCount(); i++) {
            try {
                mediaCodecInfo = MediaCodecList.getCodecInfoAt(i);
            } catch (IllegalArgumentException e) {
                Logging.m124e(TAG, "Cannot retrieve decoder codec info", e);
                mediaCodecInfo = null;
            }
            if (mediaCodecInfo != null && !mediaCodecInfo.isEncoder()) {
                String[] supportedTypes = mediaCodecInfo.getSupportedTypes();
                int length = supportedTypes.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        str2 = null;
                        break;
                    } else if (supportedTypes[i2].equals(str)) {
                        str2 = mediaCodecInfo.getName();
                        break;
                    } else {
                        i2++;
                    }
                }
                if (str2 == null) {
                    continue;
                } else {
                    Logging.m122i(TAG, "Found candidate decoder: " + str2);
                    boolean z = true;
                    if (!preferGoogleSoftwareDecoder) {
                        for (String str3 : strArr) {
                            if (str2.startsWith(str3)) {
                                break;
                            }
                        }
                        z = false;
                        if (!z) {
                            continue;
                        } else {
                            MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfo.getCapabilitiesForType(str);
                            for (int i3 : capabilitiesForType.colorFormats) {
                                Logging.m127d(TAG, "   Color: 0x" + Integer.toHexString(i3));
                            }
                            if (str2.startsWith("OMX.rk.")) {
                                return new DecoderProperties(str2, 21);
                            }
                            for (Integer num : supportedColorList) {
                                int intValue = num.intValue();
                                for (int i4 : capabilitiesForType.colorFormats) {
                                    if (i4 == intValue) {
                                        Logging.m122i(TAG, "Found target decoder " + str2 + ". Color: 0x" + Integer.toHexString(i4));
                                        return new DecoderProperties(str2, i4);
                                    }
                                }
                            }
                            continue;
                        }
                    }
                }
            }
        }
        Logging.m122i(TAG, "No HW decoder found for mime " + str);
        return null;
    }

    private void getDecoderProperties(int i) {
        MediaCodecInfo mediaCodecInfo;
        String[] supportedTypes;
        String[] strArr = {"video/x-vnd.on2.vp8", "video/x-vnd.on2.vp9", "video/avc", "video/hevc"};
        this.supportCodecs = 0;
        String str = null;
        for (int i2 = 0; i2 < MediaCodecList.getCodecCount(); i2++) {
            try {
                mediaCodecInfo = MediaCodecList.getCodecInfoAt(i2);
            } catch (IllegalArgumentException e) {
                Logging.m124e(TAG, "Cannot retrieve decoder codec info", e);
                mediaCodecInfo = null;
            }
            if (mediaCodecInfo != null && !mediaCodecInfo.isEncoder()) {
                String str2 = str;
                for (String str3 : mediaCodecInfo.getSupportedTypes()) {
                    if (str3.equals("video/x-vnd.on2.vp8")) {
                        this.supportCodecs |= 1;
                    } else if (str3.equals("video/avc")) {
                        this.supportCodecs |= 2;
                    } else if (str3.equals("video/hevc")) {
                        this.supportCodecs |= 4;
                    }
                    if (str2 == null && str3.equals(strArr[i])) {
                        str2 = mediaCodecInfo.getName();
                        this.codecName = str2;
                        MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfo.getCapabilitiesForType(strArr[i]);
                        if (Build.VERSION.SDK_INT >= 23) {
                            this.supportInstances = capabilitiesForType.getMaxSupportedInstances();
                        }
                    }
                }
                str = str2;
            }
        }
    }

    /* loaded from: classes11.dex */
    class SurfaceTextureHelper {
        SurfaceTextureHelper() {
        }
    }

    @SuppressLint({"NewApi"})
    private boolean initDecode(int i, int i2, int i3, SurfaceTextureHelper surfaceTextureHelper, boolean z, Looper looper, long j) {
        String[] strArr;
        String str;
        if (this.mediaCodecThread != null) {
            throw new RuntimeException("initDecode: Forgot to release()?");
        } else if (currentInstances.get() >= this.supportInstances) {
            return false;
        } else {
            currentInstances.incrementAndGet();
            this.useSurface = surfaceTextureHelper != null;
            VideoCodecType videoCodecType = VideoCodecType.values()[i];
            if (videoCodecType == VideoCodecType.VIDEO_CODEC_VP8) {
                strArr = supportedVp8HwCodecPrefixes;
                str = "video/x-vnd.on2.vp8";
            } else if (videoCodecType == VideoCodecType.VIDEO_CODEC_VP9) {
                strArr = supportedVp9HwCodecPrefixes;
                str = "video/x-vnd.on2.vp9";
            } else if (videoCodecType == VideoCodecType.VIDEO_CODEC_H264) {
                strArr = supportedH264HwCodecPrefixes;
                str = "video/avc";
            } else if (videoCodecType == VideoCodecType.VIDEO_CODEC_H265) {
                strArr = supportedH265HwCodecPrefixes;
                str = "video/hevc";
            } else {
                throw new RuntimeException("initDecode: Non-supported codec " + videoCodecType);
            }
            DecoderProperties findDecoder = findDecoder(str, strArr);
            if (findDecoder != null) {
                Logging.m127d(TAG, "Java initDecode: " + videoCodecType + " : " + i2 + " x " + i3 + ". Color: 0x" + Integer.toHexString(findDecoder.colorFormat) + ". Use Surface: " + this.useSurface + ". Use async mode: " + z + ". nativeHandle: " + j);
                runningInstance = this;
                this.mediaCodecThread = Thread.currentThread();
                try {
                    this.width = i2;
                    this.height = i3;
                    this.stride = i2;
                    this.sliceHeight = i3;
                    this.cropWidth = i2;
                    this.cropHeight = i3;
                    MediaFormat createVideoFormat = MediaFormat.createVideoFormat(str, i2, i3);
                    if (!this.useSurface) {
                        createVideoFormat.setInteger("color-format", findDecoder.colorFormat);
                    }
                    Logging.m127d(TAG, "  Format: " + createVideoFormat);
                    this.mediaCodec = MediaCodecVideoEncoder.createByCodecName(findDecoder.codecName);
                    if (this.mediaCodec == null) {
                        Logging.m125e(TAG, "Can not create media decoder");
                        return false;
                    }
                    this.nativeHandle = j;
                    this.useAsyncMode = z;
                    if (z) {
                        this.decoderCallback = new MediaCodecDecoderCallback();
                        if (looper == null) {
                            this.asyncHandlerThread = new HandlerThread("decoderAsyncHandler");
                            this.asyncHandlerThread.start();
                            looper = this.asyncHandlerThread.getLooper();
                        }
                        this.mediaCodec.setCallback(this.decoderCallback, new Handler(looper));
                    }
                    this.mediaCodec.configure(createVideoFormat, this.surface, (MediaCrypto) null, 0);
                    this.mediaCodec.start();
                    Logging.m127d(TAG, "MediaCodec started");
                    this.colorFormat = findDecoder.colorFormat;
                    if (!z) {
                        this.outputBuffers = this.mediaCodec.getOutputBuffers();
                        this.inputBuffers = this.mediaCodec.getInputBuffers();
                        Logging.m122i(TAG, "Input buffers: " + this.inputBuffers.length + ". Output buffers: " + this.outputBuffers.length);
                    }
                    this.decodeStartTimeMs.clear();
                    this.hasDecodedFirstFrame = false;
                    this.dequeuedSurfaceOutputBuffers.clear();
                    this.droppedFrames = 0;
                    return true;
                } catch (IllegalStateException e) {
                    Logging.m124e(TAG, "initDecode failed", e);
                    return false;
                }
            } else {
                throw new RuntimeException("Cannot find HW decoder for " + videoCodecType);
            }
        }
    }

    private void reset(int i, int i2) {
        if (this.mediaCodecThread == null || this.mediaCodec == null) {
            throw new RuntimeException("Incorrect reset call for non-initialized decoder.");
        }
        Logging.m122i(TAG, "Java reset: " + i + " x " + i2);
        if (this.useAsyncMode) {
            this.mediaCodec.flush();
            synchronized (this.decoderCallback.availableInputIndexes) {
                this.decoderCallback.availableInputIndexes.clear();
            }
            this.mediaCodec.start();
            Logging.m127d(TAG, "MediaCodec restarted");
        } else {
            this.mediaCodec.flush();
        }
        this.width = i;
        this.height = i2;
        this.decodeStartTimeMs.clear();
        this.dequeuedSurfaceOutputBuffers.clear();
        this.hasDecodedFirstFrame = false;
        this.droppedFrames = 0;
    }

    @SuppressLint({"NewApi"})
    private void release() {
        Logging.m122i(TAG, "Java releaseDecoder. Total number of dropped frames: " + this.droppedFrames);
        checkOnMediaCodecThread();
        if (this.useAsyncMode) {
            HandlerThread handlerThread = this.asyncHandlerThread;
            if (handlerThread != null) {
                handlerThread.quit();
                this.asyncHandlerThread = null;
            }
            synchronized (this.decoderCallback) {
                this.decoderCallback.isObsolete = true;
            }
            this.decoderCallback = null;
        }
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        new Thread(new Runnable() { // from class: io.agora.rtc.video.MediaCodecVideoDecoder.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    Logging.m122i(MediaCodecVideoDecoder.TAG, "Java releaseDecoder on release thread");
                    MediaCodecVideoDecoder.this.mediaCodec.stop();
                    MediaCodecVideoDecoder.this.mediaCodec.release();
                    Logging.m122i(MediaCodecVideoDecoder.TAG, "Java releaseDecoder on release thread done");
                } catch (Exception e) {
                    Logging.m124e(MediaCodecVideoDecoder.TAG, "Media decoder release failed", e);
                }
                countDownLatch.countDown();
            }
        }).start();
        if (!ThreadUtils.awaitUninterruptibly(countDownLatch, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS)) {
            Logging.m125e(TAG, "Media decoder release timeout");
            codecErrors++;
            if (errorCallback != null) {
                Logging.m125e(TAG, "Invoke codec error callback. Errors: " + codecErrors);
                errorCallback.onMediaCodecVideoDecoderCriticalError(codecErrors);
            }
        }
        this.mediaCodec = null;
        this.mediaCodecThread = null;
        runningInstance = null;
        currentInstances.decrementAndGet();
        Logging.m127d(TAG, "Java releaseDecoder done");
    }

    /* loaded from: classes11.dex */
    static class InputBufferInfo {
        public final ByteBuffer buffer;
        public final int index;

        public InputBufferInfo(int i, ByteBuffer byteBuffer) {
            this.index = i;
            this.buffer = byteBuffer;
        }
    }

    @TargetApi(21)
    private InputBufferInfo dequeueInputBufferAvailable() {
        InputBufferInfo inputBufferInfo;
        synchronized (this.decoderCallback.availableInputIndexes) {
            Iterator<Integer> it2 = this.decoderCallback.availableInputIndexes.iterator();
            if (!it2.hasNext()) {
                Logging.m125e(TAG, "no input buffer available");
                inputBufferInfo = new InputBufferInfo(-1, null);
            } else {
                int intValue = it2.next().intValue();
                it2.remove();
                try {
                    inputBufferInfo = new InputBufferInfo(intValue, this.mediaCodec.getInputBuffer(intValue));
                } catch (IllegalStateException e) {
                    Logging.m125e(TAG, "codec exception: " + e.getMessage());
                    inputBufferInfo = new InputBufferInfo(-2, null);
                }
            }
        }
        return inputBufferInfo;
    }

    @Deprecated
    private int dequeueInputBuffer() {
        checkOnMediaCodecThread();
        try {
            return this.mediaCodec.dequeueInputBuffer(100000L);
        } catch (IllegalStateException e) {
            Logging.m124e(TAG, "dequeueIntputBuffer failed", e);
            return -2;
        }
    }

    private boolean queueInputBuffer(int i, int i2, long j, long j2, long j3) {
        checkOnMediaCodecThread();
        try {
            if (!this.useAsyncMode) {
                this.inputBuffers[i].position(0);
                this.inputBuffers[i].limit(i2);
            }
            this.decodeStartTimeMs.add(new TimeStamps(SystemClock.elapsedRealtime(), j2, j3));
            this.mediaCodec.queueInputBuffer(i, 0, i2, j, 0);
            return true;
        } catch (IllegalStateException e) {
            Logging.m124e(TAG, "decode failed", e);
            return false;
        }
    }

    /* loaded from: classes11.dex */
    private static class TimeStamps {
        private final long decodeStartTimeMs;
        private final long ntpTimeStampMs;
        private final long timeStampMs;

        public TimeStamps(long j, long j2, long j3) {
            this.decodeStartTimeMs = j;
            this.timeStampMs = j2;
            this.ntpTimeStampMs = j3;
        }
    }

    /* loaded from: classes11.dex */
    private static class DecodedOutputBuffer {
        public final ByteBuffer buffer;
        private final long bufferedFrames;
        private final long decodeTimeMs;
        private final long endDecodeTimeMs;
        private final int index;
        private final long ntpTimeStampMs;
        private final int offset;
        private final long presentationTimeStampMs;
        private final int size;
        private final long timeStampMs;

        public DecodedOutputBuffer(int i, ByteBuffer byteBuffer, int i2, int i3, long j, long j2, long j3, long j4, long j5, long j6) {
            this.index = i;
            this.offset = i2;
            this.size = i3;
            this.buffer = byteBuffer;
            this.presentationTimeStampMs = j;
            this.timeStampMs = j2;
            this.ntpTimeStampMs = j3;
            this.decodeTimeMs = j4;
            this.endDecodeTimeMs = j5;
            this.bufferedFrames = j6;
        }
    }

    /* loaded from: classes11.dex */
    private static class DecodedTextureBuffer {
        private final long decodeTimeMs;
        private final long frameDelayMs;
        private final long ntpTimeStampMs;
        private final long presentationTimeStampMs;
        private final int textureID;
        private final long timeStampMs;
        private final float[] transformMatrix;

        public DecodedTextureBuffer(int i, float[] fArr, long j, long j2, long j3, long j4, long j5) {
            this.textureID = i;
            this.transformMatrix = fArr;
            this.presentationTimeStampMs = j;
            this.timeStampMs = j2;
            this.ntpTimeStampMs = j3;
            this.decodeTimeMs = j4;
            this.frameDelayMs = j5;
        }
    }

    private DecodedOutputBuffer dequeueOutputBuffer(int i) {
        long j;
        checkOnMediaCodecThread();
        if (this.decodeStartTimeMs.isEmpty()) {
            return null;
        }
        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
        while (true) {
            int dequeueOutputBuffer = this.mediaCodec.dequeueOutputBuffer(bufferInfo, TimeUnit.MILLISECONDS.toMicros(i));
            if (dequeueOutputBuffer == -3) {
                this.outputBuffers = this.mediaCodec.getOutputBuffers();
                Logging.m122i(TAG, "Decoder output buffers changed: " + this.outputBuffers.length);
                if (this.hasDecodedFirstFrame) {
                    throw new RuntimeException("Unexpected output buffer change event.");
                }
            } else if (dequeueOutputBuffer == -2) {
                handleOutputFormatChanged(this.mediaCodec.getOutputFormat());
            } else if (dequeueOutputBuffer == -1) {
                return null;
            } else {
                this.hasDecodedFirstFrame = true;
                long size = this.decodeStartTimeMs.size();
                TimeStamps remove = this.decodeStartTimeMs.remove();
                long elapsedRealtime = SystemClock.elapsedRealtime() - remove.decodeStartTimeMs;
                if (elapsedRealtime > 2000) {
                    Logging.m120w(TAG, "Very high decode time: " + elapsedRealtime + "ms.");
                    j = 2000L;
                } else {
                    j = elapsedRealtime;
                }
                return new DecodedOutputBuffer(dequeueOutputBuffer, this.outputBuffers[dequeueOutputBuffer], bufferInfo.offset, bufferInfo.size, TimeUnit.MICROSECONDS.toMillis(bufferInfo.presentationTimeUs), remove.timeStampMs, remove.ntpTimeStampMs, j, SystemClock.elapsedRealtime(), size);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleOutputFormatChanged(MediaFormat mediaFormat) {
        Logging.m122i(TAG, "Decoder format changed: " + mediaFormat.toString());
        int integer = mediaFormat.getInteger("width");
        int integer2 = mediaFormat.getInteger("height");
        if (this.hasDecodedFirstFrame && !(integer == this.width && integer2 == this.height)) {
            Logging.m120w(TAG, "Decoder format changed. Configured " + this.width + "*" + this.height + ". New " + integer + "*" + integer2);
        }
        this.width = mediaFormat.getInteger("width");
        this.height = mediaFormat.getInteger("height");
        if (mediaFormat.containsKey("stride")) {
            this.stride = mediaFormat.getInteger("stride");
        }
        if (mediaFormat.containsKey("slice-height")) {
            this.sliceHeight = mediaFormat.getInteger("slice-height");
        }
        if (!mediaFormat.containsKey("crop-left") || !mediaFormat.containsKey("crop-right")) {
            this.cropWidth = this.width;
        } else {
            this.cropWidth = (mediaFormat.getInteger("crop-right") - mediaFormat.getInteger("crop-left")) + 1;
        }
        if (!mediaFormat.containsKey("crop-bottom") || !mediaFormat.containsKey("crop-top")) {
            this.cropHeight = this.height;
        } else {
            this.cropHeight = (mediaFormat.getInteger("crop-bottom") - mediaFormat.getInteger("crop-top")) + 1;
        }
        Logging.m122i(TAG, "Frame stride and slice height: " + this.stride + " x " + this.sliceHeight);
        Logging.m122i(TAG, "Crop width and height: " + this.cropWidth + " x " + this.cropHeight);
        this.stride = Math.max(this.width, this.stride);
        this.sliceHeight = Math.max(this.height, this.sliceHeight);
    }

    private void returnDecodedOutputBuffer(int i) throws IllegalStateException, MediaCodec.CodecException {
        checkOnMediaCodecThread();
        if (!this.useSurface) {
            this.mediaCodec.releaseOutputBuffer(i, false);
            return;
        }
        throw new IllegalStateException("returnDecodedOutputBuffer() called for surface decoding.");
    }

    @TargetApi(21)
    /* loaded from: classes11.dex */
    class MediaCodecDecoderCallback extends MediaCodec.Callback {
        boolean isObsolete = false;
        final LinkedHashSet<Integer> availableInputIndexes = new LinkedHashSet<>();

        MediaCodecDecoderCallback() {
        }

        @Override // android.media.MediaCodec.Callback
        public void onInputBufferAvailable(MediaCodec mediaCodec, int i) {
            synchronized (this.availableInputIndexes) {
                this.availableInputIndexes.add(Integer.valueOf(i));
            }
        }

        @Override // android.media.MediaCodec.Callback
        public void onOutputBufferAvailable(MediaCodec mediaCodec, int i, MediaCodec.BufferInfo bufferInfo) {
            long j;
            synchronized (this) {
                if (this.isObsolete) {
                    Logging.m120w(MediaCodecVideoDecoder.TAG, "discarding output as this callback is obsolete.");
                    return;
                }
                try {
                    ByteBuffer outputBuffer = MediaCodecVideoDecoder.this.mediaCodec.getOutputBuffer(i);
                    if (outputBuffer == null) {
                        Logging.m125e(MediaCodecVideoDecoder.TAG, "failed to get output buffer, index: " + i);
                        return;
                    }
                    if (MediaCodecVideoDecoder.this.decodeStartTimeMs.isEmpty()) {
                        Logging.m125e(MediaCodecVideoDecoder.TAG, "decodeStartTimeMs empty, dropping decoded output");
                    } else {
                        TimeStamps timeStamps = (TimeStamps) MediaCodecVideoDecoder.this.decodeStartTimeMs.remove();
                        MediaCodecVideoDecoder.this.hasDecodedFirstFrame = true;
                        long size = MediaCodecVideoDecoder.this.decodeStartTimeMs.size();
                        long elapsedRealtime = SystemClock.elapsedRealtime() - timeStamps.decodeStartTimeMs;
                        if (elapsedRealtime > 2000) {
                            Logging.m120w(MediaCodecVideoDecoder.TAG, "Very high decode time: " + elapsedRealtime + "ms.");
                            j = 2000L;
                        } else {
                            j = elapsedRealtime;
                        }
                        MediaCodecVideoDecoder.this.deliverOutputBufferReady(new DecodedOutputBuffer(i, outputBuffer, bufferInfo.offset, bufferInfo.size, TimeUnit.MICROSECONDS.toMillis(bufferInfo.presentationTimeUs), timeStamps.timeStampMs, timeStamps.ntpTimeStampMs, j, SystemClock.elapsedRealtime(), size), MediaCodecVideoDecoder.this.nativeHandle);
                    }
                    MediaCodecVideoDecoder.this.mediaCodec.releaseOutputBuffer(i, false);
                } catch (IllegalStateException e) {
                    Logging.m124e(MediaCodecVideoDecoder.TAG, "getOutputBuffer exception, index: " + i, e);
                }
            }
        }

        @Override // android.media.MediaCodec.Callback
        public void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
            Logging.m125e(MediaCodecVideoDecoder.TAG, "onError " + codecException);
        }

        @Override // android.media.MediaCodec.Callback
        public void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
            Logging.m120w(MediaCodecVideoDecoder.TAG, "onOutputFormatChanged " + mediaFormat);
            MediaCodecVideoDecoder.this.handleOutputFormatChanged(mediaFormat);
        }
    }
}

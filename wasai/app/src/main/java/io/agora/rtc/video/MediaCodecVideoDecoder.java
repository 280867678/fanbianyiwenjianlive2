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
import android.text.TextUtils;
import android.util.Base64;
import android.view.Surface;
import io.agora.rtc.internal.Logging;
import io.agora.rtc.p468gl.EglBase;
import io.agora.rtc.p468gl.RendererCommon;
import io.agora.rtc.p468gl.SurfaceTextureHelper;
import io.agora.rtc.p468gl.VideoFrame;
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
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import org.slf4j.Marker;

/* loaded from: classes2.dex */
public class MediaCodecVideoDecoder extends MediaCodecBase {
    private static final int DEQUEUE_INPUT_TIMEOUT = 100000;
    private static final String H264_MIME_TYPE = "video/avc";
    private static final String H265_MIME_TYPE = "video/hevc";
    private static final long MAX_DECODE_TIME_MS = 2000;
    private static final int MAX_QUEUED_OUTPUTBUFFERS = 3;
    private static final int MAX_TEXTURE_BUFFER_COUNT = 16;
    private static final int MEDIA_CODEC_RELEASE_TIMEOUT_MS = 5000;
    private static final String TAG = "MediaCodecVideoDecoder";
    private static final boolean VERBOSE = false;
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
    private int droppedFrames;
    private boolean hasDecodedFirstFrame;
    private int height;
    ByteBuffer[] inputBuffers;
    private boolean isOMXHisi;
    private MediaCodec mediaCodec;
    private Thread mediaCodecThread;
    private long nativeHandle;
    ByteBuffer[] outputBuffers;
    private int sliceHeight;
    private int stride;
    private int supportCodecs;
    private SurfaceTextureHelper surfaceTextureHelper;
    private TextureListener textureListener;
    private boolean useSurface;
    private int width;
    private static Set<String> hwDecoderDisabledTypes = new HashSet();
    private static final String[] supportedVp8HwCodecPrefixes = {"OMX.qcom.", "OMX.Nvidia.", "OMX.Exynos.", "OMX.Intel."};
    private static final String[] supportedVp9HwCodecPrefixes = {"OMX.qcom.", "OMX.Exynos."};
    private static final String[] supportedH264HwCodecPrefixes = {"OMX.qcom.", "OMX.Exynos.", "OMX.rk.", "OMX.sprd.", "OMX.amlogic.", "OMX.IMG.TOPAZ.", "OMX.IMG.MSVDX.", "OMX.hisi.", "OMX.k3.", "OMX.allwinner.", "OMX.MTK.", "OMX.Nvidia.", "OMX.Intel.", "OMX.MS.", "OMX.NVT."};
    private static final String[] supportedH265HwCodecPrefixes = {"OMX.qcom.", "OMX.Exynos.", "OMX.rk.", "OMX.sprd.", "OMX.amlogic.", "OMX.IMG.TOPAZ.", "OMX.IMG.MSVDX.", "OMX.hisi.", "OMX.k3.", "OMX.allwinner.", "OMX.MTK.", "OMX.Nvidia.", "OMX.Intel.", "OMX.MS.", "OMX.google."};
    private static final int COLOR_QCOM_FORMATYUV420PackedSemiPlanar32m = 2141391876;
    private static final List<Integer> supportedColorList = Arrays.asList(19, 21, 2141391872, Integer.valueOf((int) COLOR_QCOM_FORMATYUV420PackedSemiPlanar32m));
    private static final List<Integer> supportedColorListAddOn = Arrays.asList(2135033992);
    private static AtomicInteger currentInstances = new AtomicInteger(0);
    private static boolean preferGoogleSoftwareDecoder = false;
    private boolean useAsyncMode = false;
    private MediaCodecDecoderCallback decoderCallback = null;
    private int supportInstances = 1;
    private final Queue<TimeStamps> decodeStartTimeMsQueue = new ConcurrentLinkedQueue();
    private Surface surface = null;
    private final Queue<DecodedOutputBuffer> dequeuedSurfaceOutputBuffers = new ConcurrentLinkedQueue();

    /* loaded from: classes2.dex */
    public interface MediaCodecVideoDecoderErrorCallback {
        void onMediaCodecVideoDecoderCriticalError(int i);
    }

    /* loaded from: classes2.dex */
    public enum VideoCodecType {
        VIDEO_CODEC_VP8,
        VIDEO_CODEC_VP9,
        VIDEO_CODEC_H264,
        VIDEO_CODEC_H265
    }

    /* JADX INFO: Access modifiers changed from: private */
    public native void deliverOutputTextureReady(DecodedTextureBuffer decodedTextureBuffer, long j);

    /* JADX INFO: Access modifiers changed from: private */
    public native void deliverOutputYuvReady(DecodedOutputBuffer decodedOutputBuffer, long j);

    public static void setErrorCallback(MediaCodecVideoDecoderErrorCallback mediaCodecVideoDecoderErrorCallback) {
        errorCallback = mediaCodecVideoDecoderErrorCallback;
    }

    public static boolean isAsyncModeSupported() {
        return Build.VERSION.SDK_INT >= 23;
    }

    public static void disableVp8HwCodec() {
        Logging.m110w(TAG, "VP8 decoding is disabled by application.");
        hwDecoderDisabledTypes.add(VP8_MIME_TYPE);
    }

    public static void disableVp9HwCodec() {
        Logging.m110w(TAG, "VP9 decoding is disabled by application.");
        hwDecoderDisabledTypes.add(VP9_MIME_TYPE);
    }

    public static void disableH264HwCodec() {
        Logging.m110w(TAG, "H.264 decoding is disabled by application.");
        hwDecoderDisabledTypes.add(H264_MIME_TYPE);
    }

    public static void disableH265HwCodec() {
        Logging.m110w(TAG, "H.265 decoding is disabled by application.");
        hwDecoderDisabledTypes.add(H265_MIME_TYPE);
    }

    public static boolean isVp8HwSupported() {
        return !hwDecoderDisabledTypes.contains(VP8_MIME_TYPE) && findDecoder(VP8_MIME_TYPE, supportedVp8HwCodecPrefixes) != null;
    }

    public static boolean isVp9HwSupported() {
        return !hwDecoderDisabledTypes.contains(VP9_MIME_TYPE) && findDecoder(VP9_MIME_TYPE, supportedVp9HwCodecPrefixes) != null;
    }

    public static boolean isH264HwSupported() {
        return !hwDecoderDisabledTypes.contains(H264_MIME_TYPE) && findDecoder(H264_MIME_TYPE, supportedH264HwCodecPrefixes) != null;
    }

    public static boolean isH265HwSupported() {
        return !hwDecoderDisabledTypes.contains(H265_MIME_TYPE) && findDecoder(H265_MIME_TYPE, supportedH265HwCodecPrefixes) != null;
    }

    public static void printStackTrace() {
        Thread thread;
        MediaCodecVideoDecoder mediaCodecVideoDecoder = runningInstance;
        if (!(mediaCodecVideoDecoder == null || (thread = mediaCodecVideoDecoder.mediaCodecThread) == null)) {
            StackTraceElement[] stackTrace = thread.getStackTrace();
            if (stackTrace.length > 0) {
                Logging.m117d(TAG, "MediaCodecVideoDecoder stacks trace:");
                for (StackTraceElement stackTraceElement : stackTrace) {
                    Logging.m117d(TAG, stackTraceElement.toString());
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class DecoderProperties {
        public final String codecName;
        public final int colorFormat;

        public DecoderProperties(String str, int i) {
            this.codecName = str;
            this.colorFormat = i;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x007c, code lost:
        if (r4.startsWith("OMX.google.") != false) goto L_0x0090;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static io.agora.rtc.video.MediaCodecVideoDecoder.DecoderProperties findDecoder(java.lang.String r12, java.lang.String[] r13) {
        /*
            Method dump skipped, instructions count: 386
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.video.MediaCodecVideoDecoder.findDecoder(java.lang.String, java.lang.String[]):io.agora.rtc.video.MediaCodecVideoDecoder$DecoderProperties");
    }

    private void getDecoderProperties(int i) {
        MediaCodecInfo mediaCodecInfo;
        String[] supportedTypes;
        String[] strArr = {VP8_MIME_TYPE, VP9_MIME_TYPE, H264_MIME_TYPE, H265_MIME_TYPE};
        this.supportCodecs = 0;
        String str = null;
        for (int i2 = 0; i2 < MediaCodecList.getCodecCount(); i2++) {
            try {
                mediaCodecInfo = MediaCodecList.getCodecInfoAt(i2);
            } catch (IllegalArgumentException e) {
                Logging.m114e(TAG, "Cannot retrieve decoder codec info", e);
                mediaCodecInfo = null;
            }
            if (mediaCodecInfo != null && !mediaCodecInfo.isEncoder()) {
                String str2 = str;
                for (String str3 : mediaCodecInfo.getSupportedTypes()) {
                    if (str3.equals(VP8_MIME_TYPE)) {
                        this.supportCodecs |= 1;
                    } else if (str3.equals(H264_MIME_TYPE)) {
                        this.supportCodecs |= 2;
                    } else if (str3.equals(H265_MIME_TYPE)) {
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

    @SuppressLint({"NewApi"})
    private boolean initDecode(int i, int i2, int i3, SurfaceTextureHelper surfaceTextureHelper, boolean z, Looper looper, long j, boolean z2, EglBase.Context context, String str) {
        String[] strArr;
        String str2;
        if (this.mediaCodecThread != null) {
            throw new RuntimeException("initDecode: Forgot to release()?");
        } else if (currentInstances.get() >= this.supportInstances) {
            return false;
        } else {
            currentInstances.incrementAndGet();
            if (z2) {
                if (surfaceTextureHelper == null) {
                    this.surfaceTextureHelper = SurfaceTextureHelper.create("ahwdectex", context, 16);
                } else {
                    this.surfaceTextureHelper = surfaceTextureHelper;
                }
                if (this.surfaceTextureHelper == null) {
                    Logging.m115e(TAG, "failed to init decoder for surface output");
                    return false;
                }
            }
            this.useSurface = z2;
            VideoCodecType videoCodecType = VideoCodecType.values()[i];
            if (videoCodecType == VideoCodecType.VIDEO_CODEC_VP8) {
                str2 = VP8_MIME_TYPE;
                strArr = supportedVp8HwCodecPrefixes;
            } else if (videoCodecType == VideoCodecType.VIDEO_CODEC_VP9) {
                str2 = VP9_MIME_TYPE;
                strArr = supportedVp9HwCodecPrefixes;
            } else if (videoCodecType == VideoCodecType.VIDEO_CODEC_H264) {
                str2 = H264_MIME_TYPE;
                strArr = supportedH264HwCodecPrefixes;
            } else if (videoCodecType == VideoCodecType.VIDEO_CODEC_H265) {
                str2 = H265_MIME_TYPE;
                strArr = supportedH265HwCodecPrefixes;
            } else {
                throw new RuntimeException("initDecode: Non-supported codec " + videoCodecType);
            }
            DecoderProperties findDecoder = findDecoder(str2, strArr);
            if (findDecoder != null) {
                Logging.m112i(TAG, "Java initDecode: " + videoCodecType + " : " + i2 + " x " + i3 + ". Color: 0x" + Integer.toHexString(findDecoder.colorFormat) + ". Use Surface: " + z2 + ". Use async mode: " + z + ". nativeHandle: " + j);
                runningInstance = this;
                this.mediaCodecThread = Thread.currentThread();
                try {
                    this.width = i2;
                    this.height = i3;
                    this.stride = i2;
                    this.sliceHeight = i3;
                    this.cropWidth = i2;
                    this.cropHeight = i3;
                    if (findDecoder.codecName == null || Build.HARDWARE == null || !findDecoder.codecName.startsWith("OMX.hisi.") || !Build.HARDWARE.startsWith("bigfish")) {
                        this.isOMXHisi = false;
                    } else {
                        this.isOMXHisi = true;
                        Logging.m117d(TAG, " bigfish isOMXHisi: " + this.isOMXHisi);
                    }
                    MediaFormat createVideoFormat = MediaFormat.createVideoFormat(str2, i2, i3);
                    if (!z2) {
                        createVideoFormat.setInteger("color-format", findDecoder.colorFormat);
                    }
                    if (!TextUtils.isEmpty(str)) {
                        applyCustomConfig(createVideoFormat, new String(Base64.decode(str, 0)));
                    }
                    Logging.m117d(TAG, "Format: " + createVideoFormat);
                    this.mediaCodec = MediaCodecVideoEncoder.createByCodecName(findDecoder.codecName);
                    if (this.mediaCodec == null) {
                        Logging.m115e(TAG, "Can not create media decoder");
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
                    if (z2) {
                        this.textureListener = new TextureListener(this.surfaceTextureHelper, this.decoderCallback);
                        this.surface = new Surface(this.surfaceTextureHelper.getSurfaceTexture());
                    }
                    this.mediaCodec.configure(createVideoFormat, this.surface, (MediaCrypto) null, 0);
                    this.mediaCodec.start();
                    Logging.m117d(TAG, "MediaCodec started");
                    this.colorFormat = findDecoder.colorFormat;
                    if (!z) {
                        this.outputBuffers = this.mediaCodec.getOutputBuffers();
                        this.inputBuffers = this.mediaCodec.getInputBuffers();
                        Logging.m112i(TAG, "Input buffers: " + this.inputBuffers.length + ". Output buffers: " + this.outputBuffers.length);
                    }
                    this.decodeStartTimeMsQueue.clear();
                    this.hasDecodedFirstFrame = false;
                    this.dequeuedSurfaceOutputBuffers.clear();
                    this.droppedFrames = 0;
                    return true;
                } catch (IllegalStateException e) {
                    Logging.m114e(TAG, "initDecode failed", e);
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
        Logging.m112i(TAG, "Java reset: " + i + " x " + i2);
        if (this.useAsyncMode) {
            this.mediaCodec.flush();
            synchronized (this.decoderCallback.availableInputIndexes) {
                this.decoderCallback.availableInputIndexes.clear();
            }
            this.mediaCodec.start();
            Logging.m117d(TAG, "MediaCodec restarted");
        } else {
            this.mediaCodec.flush();
        }
        this.width = i;
        this.height = i2;
        this.decodeStartTimeMsQueue.clear();
        this.dequeuedSurfaceOutputBuffers.clear();
        this.hasDecodedFirstFrame = false;
        this.droppedFrames = 0;
    }

    @SuppressLint({"NewApi"})
    private void release() {
        Logging.m112i(TAG, "Java releaseDecoder. Total number of dropped frames: " + this.droppedFrames);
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
        final MediaCodec mediaCodec = this.mediaCodec;
        new Thread(new Runnable() { // from class: io.agora.rtc.video.MediaCodecVideoDecoder.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    Logging.m112i(MediaCodecVideoDecoder.TAG, "Java releaseDecoder on release thread");
                    mediaCodec.stop();
                    mediaCodec.release();
                    Logging.m112i(MediaCodecVideoDecoder.TAG, "Java releaseDecoder on release thread done");
                } catch (Exception e) {
                    Logging.m114e(MediaCodecVideoDecoder.TAG, "Media decoder release failed", e);
                }
                countDownLatch.countDown();
            }
        }).start();
        if (!ThreadUtils.awaitUninterruptibly(countDownLatch, 5000L)) {
            Logging.m115e(TAG, "Media decoder release timeout");
            codecErrors++;
            if (errorCallback != null) {
                Logging.m115e(TAG, "Invoke codec error callback. Errors: " + codecErrors);
                errorCallback.onMediaCodecVideoDecoderCriticalError(codecErrors);
            }
        }
        this.mediaCodec = null;
        this.mediaCodecThread = null;
        runningInstance = null;
        currentInstances.decrementAndGet();
        if (this.useSurface) {
            this.surface.release();
            this.surface = null;
            this.textureListener.release();
            this.surfaceTextureHelper.dispose();
            this.surfaceTextureHelper = null;
        }
        Logging.m117d(TAG, "Java releaseDecoder done");
    }

    /* loaded from: classes2.dex */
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
            if (this.decoderCallback.availableInputIndexes.isEmpty()) {
                try {
                    this.decoderCallback.availableInputIndexes.wait(100000L);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
            Iterator<Integer> it2 = this.decoderCallback.availableInputIndexes.iterator();
            if (!it2.hasNext()) {
                Logging.m115e(TAG, "no input buffer available");
                inputBufferInfo = new InputBufferInfo(-1, null);
            } else {
                int intValue = it2.next().intValue();
                it2.remove();
                try {
                    inputBufferInfo = new InputBufferInfo(intValue, this.mediaCodec.getInputBuffer(intValue));
                } catch (IllegalStateException e2) {
                    Logging.m115e(TAG, "failed to get input buffer for index " + intValue + " : " + e2);
                    inputBufferInfo = new InputBufferInfo(-2, null);
                }
            }
        }
        return inputBufferInfo;
    }

    private int dequeueInputBuffer() {
        try {
            return this.mediaCodec.dequeueInputBuffer(100000L);
        } catch (IllegalStateException e) {
            Logging.m114e(TAG, "dequeueIntputBuffer failed", e);
            return -2;
        }
    }

    private boolean queueInputBuffer(int i, int i2, long j, long j2, long j3) {
        try {
            this.decodeStartTimeMsQueue.add(new TimeStamps(SystemClock.elapsedRealtime(), j2, j3));
            if (!this.useAsyncMode) {
                this.inputBuffers[i].position(0);
                this.inputBuffers[i].limit(i2);
            }
            this.mediaCodec.queueInputBuffer(i, 0, i2, j, 0);
            return true;
        } catch (IllegalStateException e) {
            Logging.m114e(TAG, "decode failed", e);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class TimeStamps {
        private final long decodeStartTimeMs;
        private final long ntpTimeStamp;
        private final long timeStamp;

        public TimeStamps(long j, long j2, long j3) {
            this.decodeStartTimeMs = j;
            this.timeStamp = j2;
            this.ntpTimeStamp = j3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class DecodedOutputBuffer {
        public final ByteBuffer buffer;
        private final long bufferedFrames;
        private final long decodeTimeMs;
        private final long endDecodeTimeMs;
        private final int imageFormat;
        private final int index;
        private final long ntpTimeStampMs;
        private final int offset;
        private final long presentationTimeStampMs;
        private final int size;
        private final long timeStamp;

        public DecodedOutputBuffer(int i, ByteBuffer byteBuffer, int i2, int i3, int i4, long j, long j2, long j3, long j4, long j5, long j6) {
            this.index = i;
            this.offset = i2;
            this.size = i3;
            this.buffer = byteBuffer;
            this.imageFormat = i4;
            this.presentationTimeStampMs = j;
            this.timeStamp = j2;
            this.ntpTimeStampMs = j3;
            this.decodeTimeMs = j4;
            this.endDecodeTimeMs = j5;
            this.bufferedFrames = j6;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class DecodedTextureBuffer {
        private final long bufferedFrames;
        private final long decodeTimeMs;
        private final long frameDelayMs;
        private final long ntpTimeStampMs;
        private final long presentationTimeStampMs;
        VideoFrame.TextureBuffer textureBuffer;
        private final long timeStamp;
        private final float[] transformMatrix;

        public DecodedTextureBuffer(float[] fArr, long j, long j2, long j3, long j4, long j5, VideoFrame.TextureBuffer textureBuffer, long j6) {
            this.transformMatrix = fArr;
            this.presentationTimeStampMs = j;
            this.timeStamp = j2;
            this.ntpTimeStampMs = j3;
            this.decodeTimeMs = j4;
            this.frameDelayMs = j5;
            this.textureBuffer = textureBuffer;
            this.bufferedFrames = j6;
        }
    }

    private DecodedOutputBuffer dequeueOutputBuffer(int i) {
        if (this.decodeStartTimeMsQueue.isEmpty()) {
            return null;
        }
        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
        while (true) {
            int dequeueOutputBuffer = this.mediaCodec.dequeueOutputBuffer(bufferInfo, TimeUnit.MILLISECONDS.toMicros(i));
            switch (dequeueOutputBuffer) {
                case -3:
                    this.outputBuffers = this.mediaCodec.getOutputBuffers();
                    Logging.m112i(TAG, "Decoder output buffers changed: " + this.outputBuffers.length);
                    if (!this.hasDecodedFirstFrame) {
                        break;
                    } else {
                        throw new RuntimeException("Unexpected output buffer change event.");
                    }
                case -2:
                    handleOutputFormatChanged(this.mediaCodec.getOutputFormat());
                    break;
                case -1:
                    return null;
                default:
                    return handleOutputBufferAvailable(dequeueOutputBuffer, this.outputBuffers[dequeueOutputBuffer], bufferInfo, getBufferColorFormat(dequeueOutputBuffer));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getBufferColorFormat(int i) {
        if (i < 0 || Build.VERSION.SDK_INT < 21 || this.colorFormat != 2135033992) {
            return 0;
        }
        int integer = this.mediaCodec.getOutputFormat(i).getInteger("color-format");
        if (!this.isOMXHisi || integer != 47) {
            return integer;
        }
        return 17;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public DecodedOutputBuffer handleOutputBufferAvailable(int i, ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo, int i2) {
        long j;
        TimeStamps poll = this.decodeStartTimeMsQueue.poll();
        if (poll == null) {
            Logging.m115e(TAG, "decodeStartTimeMs empty, dropping decoded output");
            return null;
        }
        this.hasDecodedFirstFrame = true;
        long elapsedRealtime = SystemClock.elapsedRealtime() - poll.decodeStartTimeMs;
        if (elapsedRealtime > MAX_DECODE_TIME_MS) {
            Logging.m110w(TAG, "Very high decode time: " + elapsedRealtime + "ms.");
            j = 2000L;
        } else {
            j = elapsedRealtime;
        }
        return new DecodedOutputBuffer(i, byteBuffer, bufferInfo.offset, bufferInfo.size, i2, TimeUnit.MICROSECONDS.toMillis(bufferInfo.presentationTimeUs), poll.timeStamp, poll.ntpTimeStamp, j, SystemClock.elapsedRealtime(), this.decodeStartTimeMsQueue.size());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleOutputFormatChanged(MediaFormat mediaFormat) {
        Logging.m112i(TAG, "Decoder format changed: " + mediaFormat.toString());
        int integer = mediaFormat.getInteger("width");
        int integer2 = mediaFormat.getInteger("height");
        if (this.hasDecodedFirstFrame && !(integer == this.width && integer2 == this.height)) {
            Logging.m110w(TAG, "Decoder format changed. Configured " + this.width + Marker.ANY_MARKER + this.height + ". New " + integer + Marker.ANY_MARKER + integer2);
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
        Logging.m112i(TAG, "Frame stride and slice height: " + this.stride + " x " + this.sliceHeight);
        Logging.m112i(TAG, "Crop width and height: " + this.cropWidth + " x " + this.cropHeight);
        this.stride = Math.max(this.width, this.stride);
        this.sliceHeight = Math.max(this.height, this.sliceHeight);
    }

    private void returnDecodedOutputBuffer(int i) throws IllegalStateException, MediaCodec.CodecException {
        if (!this.useSurface) {
            this.mediaCodec.releaseOutputBuffer(i, false);
            return;
        }
        throw new IllegalStateException("returnDecodedOutputBuffer() called for surface decoding.");
    }

    @TargetApi(21)
    /* loaded from: classes2.dex */
    class MediaCodecDecoderCallback extends MediaCodec.Callback implements TextureListener.DecodedTextureBufferCallback {
        boolean isObsolete = false;
        final LinkedHashSet<Integer> availableInputIndexes = new LinkedHashSet<>();

        MediaCodecDecoderCallback() {
        }

        @Override // android.media.MediaCodec.Callback
        public void onInputBufferAvailable(MediaCodec mediaCodec, int i) {
            synchronized (this.availableInputIndexes) {
                this.availableInputIndexes.add(Integer.valueOf(i));
                this.availableInputIndexes.notifyAll();
            }
        }

        @Override // android.media.MediaCodec.Callback
        public void onOutputBufferAvailable(MediaCodec mediaCodec, int i, MediaCodec.BufferInfo bufferInfo) {
            synchronized (this) {
                if (this.isObsolete) {
                    Logging.m110w(MediaCodecVideoDecoder.TAG, "discarding output as this callback is obsolete.");
                    return;
                }
                int bufferColorFormat = MediaCodecVideoDecoder.this.getBufferColorFormat(i);
                if (!MediaCodecVideoDecoder.this.useSurface) {
                    try {
                        ByteBuffer outputBuffer = MediaCodecVideoDecoder.this.mediaCodec.getOutputBuffer(i);
                        if (outputBuffer == null) {
                            Logging.m115e(MediaCodecVideoDecoder.TAG, "failed to get output buffer, index: " + i);
                            return;
                        }
                        DecodedOutputBuffer handleOutputBufferAvailable = MediaCodecVideoDecoder.this.handleOutputBufferAvailable(i, outputBuffer, bufferInfo, bufferColorFormat);
                        if (handleOutputBufferAvailable != null) {
                            MediaCodecVideoDecoder.this.deliverOutputYuvReady(handleOutputBufferAvailable, MediaCodecVideoDecoder.this.nativeHandle);
                        }
                        MediaCodecVideoDecoder.this.mediaCodec.releaseOutputBuffer(i, false);
                    } catch (IllegalStateException e) {
                        Logging.m114e(MediaCodecVideoDecoder.TAG, "getOutputBuffer exception, index: " + i, e);
                    }
                } else {
                    DecodedOutputBuffer handleOutputBufferAvailable2 = MediaCodecVideoDecoder.this.handleOutputBufferAvailable(i, null, bufferInfo, bufferColorFormat);
                    if (handleOutputBufferAvailable2 == null) {
                        MediaCodecVideoDecoder.this.mediaCodec.releaseOutputBuffer(i, false);
                    } else {
                        MediaCodecVideoDecoder.this.dequeuedSurfaceOutputBuffers.offer(handleOutputBufferAvailable2);
                        MediaCodecVideoDecoder.this.MaybeRenderDecodedTextureBuffer();
                    }
                }
            }
        }

        @Override // android.media.MediaCodec.Callback
        public void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
            Logging.m115e(MediaCodecVideoDecoder.TAG, "onError " + codecException);
        }

        @Override // android.media.MediaCodec.Callback
        public void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
            Logging.m110w(MediaCodecVideoDecoder.TAG, "onOutputFormatChanged " + mediaFormat);
            MediaCodecVideoDecoder.this.handleOutputFormatChanged(mediaFormat);
        }

        @Override // io.agora.rtc.video.MediaCodecVideoDecoder.TextureListener.DecodedTextureBufferCallback
        public void onDecodedTextureBufferAvailable(DecodedTextureBuffer decodedTextureBuffer) {
            MediaCodecVideoDecoder.this.MaybeRenderDecodedTextureBuffer();
            MediaCodecVideoDecoder mediaCodecVideoDecoder = MediaCodecVideoDecoder.this;
            mediaCodecVideoDecoder.deliverOutputTextureReady(decodedTextureBuffer, mediaCodecVideoDecoder.nativeHandle);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class TextureListener implements SurfaceTextureHelper.OnTextureFrameAvailableListener {
        private final DecodedTextureBufferCallback decodedTextureBufferCallback;
        private int height;
        private final SurfaceTextureHelper surfaceTextureHelper;
        private int width;
        private final Object newFrameLock = new Object();
        private final Queue<DecodedOutputBuffer> decodedOutputBuffers = new LinkedList();
        private final Queue<DecodedTextureBuffer> decodedTextureBuffers = new LinkedList();

        /* loaded from: classes2.dex */
        private interface DecodedTextureBufferCallback {
            void onDecodedTextureBufferAvailable(DecodedTextureBuffer decodedTextureBuffer);
        }

        public boolean isWaitingForTexture() {
            return false;
        }

        public TextureListener(SurfaceTextureHelper surfaceTextureHelper, DecodedTextureBufferCallback decodedTextureBufferCallback) {
            this.surfaceTextureHelper = surfaceTextureHelper;
            surfaceTextureHelper.startListening(this);
            this.decodedOutputBuffers.clear();
            this.decodedTextureBufferCallback = decodedTextureBufferCallback;
        }

        public void addBufferToRender(DecodedOutputBuffer decodedOutputBuffer) {
            synchronized (this.newFrameLock) {
                this.decodedOutputBuffers.offer(decodedOutputBuffer);
            }
        }

        public void updateResolution(int i, int i2) {
            this.width = i;
            this.height = i2;
        }

        @Override // io.agora.rtc.p468gl.SurfaceTextureHelper.OnTextureFrameAvailableListener
        public void onTextureFrameAvailable(int i, float[] fArr, long j) {
            synchronized (this.newFrameLock) {
                DecodedOutputBuffer poll = this.decodedOutputBuffers.poll();
                if (poll == null) {
                    Logging.m117d(MediaCodecVideoDecoder.TAG, "texture_dec:null output buffer.");
                    return;
                }
                VideoFrame.TextureBuffer createTextureBuffer = this.surfaceTextureHelper.createTextureBuffer(this.width, this.height, RendererCommon.convertMatrixToAndroidGraphicsMatrix(fArr));
                VideoFrame.TextureBuffer textureCopy = this.surfaceTextureHelper.textureCopy(createTextureBuffer);
                createTextureBuffer.release();
                DecodedTextureBuffer decodedTextureBuffer = new DecodedTextureBuffer(fArr, poll.presentationTimeStampMs, poll.timeStamp, poll.ntpTimeStampMs, poll.decodeTimeMs, SystemClock.elapsedRealtime() - poll.endDecodeTimeMs, textureCopy, poll.bufferedFrames);
                if (this.decodedTextureBufferCallback != null) {
                    this.decodedTextureBufferCallback.onDecodedTextureBufferAvailable(decodedTextureBuffer);
                } else {
                    this.decodedTextureBuffers.offer(decodedTextureBuffer);
                    this.newFrameLock.notifyAll();
                }
            }
        }

        public DecodedTextureBuffer dequeueTextureBuffer() {
            DecodedTextureBuffer poll;
            synchronized (this.newFrameLock) {
                if (this.decodedTextureBuffers.isEmpty() && !this.decodedOutputBuffers.isEmpty()) {
                    try {
                        this.newFrameLock.wait(6);
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
                poll = this.decodedTextureBuffers.poll();
            }
            return poll;
        }

        public void release() {
            this.surfaceTextureHelper.stopListening();
            synchronized (this.newFrameLock) {
                this.surfaceTextureHelper.returnTextureFrame();
                this.decodedOutputBuffers.clear();
                for (DecodedTextureBuffer decodedTextureBuffer : this.decodedTextureBuffers) {
                    if (decodedTextureBuffer.textureBuffer != null) {
                        decodedTextureBuffer.textureBuffer.release();
                    }
                }
                this.decodedTextureBuffers.clear();
            }
        }
    }

    private DecodedTextureBuffer dequeueTextureBuffer(int i) {
        if (this.useSurface) {
            DecodedOutputBuffer dequeueOutputBuffer = dequeueOutputBuffer(i);
            if (dequeueOutputBuffer != null) {
                this.dequeuedSurfaceOutputBuffers.offer(dequeueOutputBuffer);
            }
            MaybeRenderDecodedTextureBuffer();
            DecodedTextureBuffer dequeueTextureBuffer = this.textureListener.dequeueTextureBuffer();
            if (dequeueTextureBuffer != null) {
                MaybeRenderDecodedTextureBuffer();
                return dequeueTextureBuffer;
            } else if (this.dequeuedSurfaceOutputBuffers.size() < Math.min(3, this.outputBuffers.length)) {
                return null;
            } else {
                this.droppedFrames++;
                DecodedOutputBuffer poll = this.dequeuedSurfaceOutputBuffers.poll();
                this.mediaCodec.releaseOutputBuffer(poll.index, false);
                return new DecodedTextureBuffer(null, poll.presentationTimeStampMs, poll.timeStamp, poll.ntpTimeStampMs, poll.decodeTimeMs, SystemClock.elapsedRealtime() - poll.endDecodeTimeMs, null, poll.bufferedFrames);
            }
        } else {
            throw new IllegalStateException("dequeueTexture() called for byte buffer decoding.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void MaybeRenderDecodedTextureBuffer() {
        DecodedOutputBuffer poll;
        if (!this.textureListener.isWaitingForTexture() && (poll = this.dequeuedSurfaceOutputBuffers.poll()) != null) {
            this.textureListener.addBufferToRender(poll);
            this.textureListener.updateResolution(this.cropWidth, this.cropHeight);
            this.mediaCodec.releaseOutputBuffer(poll.index, true);
        }
    }
}

package io.agora.rtc.video;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaCodec.BufferInfo;
import android.media.MediaCodec.Callback;
import android.media.MediaCodec.CodecException;
import android.media.MediaCodecInfo;
import android.media.MediaCodecInfo.CodecCapabilities;
import android.media.MediaCodecList;
import android.media.MediaFormat;
import android.os.Build.VERSION;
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

public class MediaCodecVideoDecoder {
    private static final int COLOR_QCOM_FORMATYUV420PackedSemiPlanar32m = 2141391876;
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
    private static AtomicInteger currentInstances = new AtomicInteger(0);
    private static MediaCodecVideoDecoderErrorCallback errorCallback;
    private static Set<String> hwDecoderDisabledTypes = new HashSet();
    private static boolean preferGoogleSoftwareDecoder = false;
    private static MediaCodecVideoDecoder runningInstance;
    private static final List<Integer> supportedColorList = Arrays.asList(new Integer[]{Integer.valueOf(19), Integer.valueOf(21), Integer.valueOf(2141391872), Integer.valueOf(COLOR_QCOM_FORMATYUV420PackedSemiPlanar32m)});
    private static final String[] supportedH264HwCodecPrefixes = new String[]{"OMX.qcom.", "OMX.Exynos.", "OMX.rk.", "OMX.sprd.", "OMX.amlogic.", "OMX.IMG.TOPAZ.", "OMX.IMG.MSVDX.", "OMX.hisi.", "OMX.k3.", "OMX.allwinner.", "OMX.MTK.", "OMX.Nvidia.", "OMX.Intel.", "OMX.MS."};
    private static final String[] supportedH265HwCodecPrefixes = new String[]{"OMX.qcom.", "OMX.Exynos.", "OMX.rk.", "OMX.sprd.", "OMX.amlogic.", "OMX.IMG.TOPAZ.", "OMX.IMG.MSVDX.", "OMX.hisi.", "OMX.k3.", "OMX.allwinner.", "OMX.MTK.", "OMX.Nvidia.", "OMX.Intel.", "OMX.MS.", "OMX.google."};
    private static final String[] supportedVp8HwCodecPrefixes;
    private static final String[] supportedVp9HwCodecPrefixes;
    private HandlerThread asyncHandlerThread;
    private String codecName;
    private int colorFormat;
    private int cropHeight;
    private int cropWidth;
    private final Queue<TimeStamps> decodeStartTimeMs = new LinkedList();
    private MediaCodecDecoderCallback decoderCallback;
    private final Queue<DecodedOutputBuffer> dequeuedSurfaceOutputBuffers = new LinkedList();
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
    private int supportInstances = 1;
    private Surface surface = null;
    private boolean useAsyncMode = false;
    private boolean useSurface;
    private int width;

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

    private static class DecoderProperties {
        public final String codecName;
        public final int colorFormat;

        public DecoderProperties(String str, int i) {
            this.codecName = str;
            this.colorFormat = i;
        }
    }

    static class InputBufferInfo {
        public final ByteBuffer buffer;
        public final int index;

        public InputBufferInfo(int i, ByteBuffer byteBuffer) {
            this.index = i;
            this.buffer = byteBuffer;
        }
    }

    @TargetApi(21)
    class MediaCodecDecoderCallback extends Callback {
        final LinkedHashSet<Integer> availableInputIndexes = new LinkedHashSet();
        boolean isObsolete = null;

        MediaCodecDecoderCallback() {
        }

        public void onInputBufferAvailable(MediaCodec mediaCodec, int i) {
            synchronized (this.availableInputIndexes) {
                this.availableInputIndexes.add(Integer.valueOf(i));
            }
        }

        public void onOutputBufferAvailable(MediaCodec mediaCodec, int i, BufferInfo bufferInfo) {
            MediaCodecDecoderCallback mediaCodecDecoderCallback = this;
            int i2 = i;
            BufferInfo bufferInfo2 = bufferInfo;
            synchronized (this) {
                if (mediaCodecDecoderCallback.isObsolete) {
                    Logging.w(MediaCodecVideoDecoder.TAG, "discarding output as this callback is obsolete.");
                    return;
                }
                try {
                    ByteBuffer outputBuffer = MediaCodecVideoDecoder.this.mediaCodec.getOutputBuffer(i2);
                    if (outputBuffer == null) {
                        String str = MediaCodecVideoDecoder.TAG;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("failed to get output buffer, index: ");
                        stringBuilder.append(i2);
                        Logging.e(str, stringBuilder.toString());
                        return;
                    }
                    if (MediaCodecVideoDecoder.this.decodeStartTimeMs.isEmpty()) {
                        Logging.e(MediaCodecVideoDecoder.TAG, "decodeStartTimeMs empty, dropping decoded output");
                    } else {
                        long j;
                        TimeStamps timeStamps = (TimeStamps) MediaCodecVideoDecoder.this.decodeStartTimeMs.remove();
                        MediaCodecVideoDecoder.this.hasDecodedFirstFrame = true;
                        long size = (long) MediaCodecVideoDecoder.this.decodeStartTimeMs.size();
                        long elapsedRealtime = SystemClock.elapsedRealtime() - timeStamps.decodeStartTimeMs;
                        if (elapsedRealtime > 2000) {
                            String str2 = MediaCodecVideoDecoder.TAG;
                            StringBuilder stringBuilder2 = new StringBuilder();
                            stringBuilder2.append("Very high decode time: ");
                            stringBuilder2.append(elapsedRealtime);
                            stringBuilder2.append("ms.");
                            Logging.w(str2, stringBuilder2.toString());
                            j = 2000;
                        } else {
                            j = elapsedRealtime;
                        }
                        DecodedOutputBuffer decodedOutputBuffer = r2;
                        DecodedOutputBuffer decodedOutputBuffer2 = new DecodedOutputBuffer(i, outputBuffer, bufferInfo2.offset, bufferInfo2.size, TimeUnit.MICROSECONDS.toMillis(bufferInfo2.presentationTimeUs), timeStamps.timeStampMs, timeStamps.ntpTimeStampMs, j, SystemClock.elapsedRealtime(), size);
                        MediaCodecVideoDecoder.this.deliverOutputBufferReady(decodedOutputBuffer, MediaCodecVideoDecoder.this.nativeHandle);
                    }
                    MediaCodecVideoDecoder.this.mediaCodec.releaseOutputBuffer(i, false);
                } catch (Throwable e) {
                    int i3 = i2;
                    String str3 = MediaCodecVideoDecoder.TAG;
                    StringBuilder stringBuilder3 = new StringBuilder();
                    stringBuilder3.append("getOutputBuffer exception, index: ");
                    stringBuilder3.append(i3);
                    Logging.e(str3, stringBuilder3.toString(), e);
                }
            }
        }

        public void onError(MediaCodec mediaCodec, CodecException codecException) {
            mediaCodec = new StringBuilder();
            mediaCodec.append("onError ");
            mediaCodec.append(codecException);
            Logging.e(MediaCodecVideoDecoder.TAG, mediaCodec.toString());
        }

        public void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
            mediaCodec = new StringBuilder();
            mediaCodec.append("onOutputFormatChanged ");
            mediaCodec.append(mediaFormat);
            Logging.w(MediaCodecVideoDecoder.TAG, mediaCodec.toString());
            MediaCodecVideoDecoder.this.handleOutputFormatChanged(mediaFormat);
        }
    }

    public interface MediaCodecVideoDecoderErrorCallback {
        void onMediaCodecVideoDecoderCriticalError(int i);
    }

    class SurfaceTextureHelper {
        SurfaceTextureHelper() {
        }
    }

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

    public enum VideoCodecType {
        VIDEO_CODEC_VP8,
        VIDEO_CODEC_VP9,
        VIDEO_CODEC_H264,
        VIDEO_CODEC_H265
    }

    private void checkOnMediaCodecThread() throws IllegalStateException {
    }

    private native void deliverOutputBufferReady(DecodedOutputBuffer decodedOutputBuffer, long j);

    public static boolean isAsyncModeSupported() {
        return false;
    }

    static {
        String str = "OMX.Exynos.";
        String str2 = "OMX.qcom.";
        supportedVp8HwCodecPrefixes = new String[]{str2, "OMX.Nvidia.", str, "OMX.Intel."};
        supportedVp9HwCodecPrefixes = new String[]{str2, str};
    }

    public static void setErrorCallback(MediaCodecVideoDecoderErrorCallback mediaCodecVideoDecoderErrorCallback) {
        errorCallback = mediaCodecVideoDecoderErrorCallback;
    }

    public static void disableVp8HwCodec() {
        Logging.w(TAG, "VP8 decoding is disabled by application.");
        hwDecoderDisabledTypes.add("video/x-vnd.on2.vp8");
    }

    public static void disableVp9HwCodec() {
        Logging.w(TAG, "VP9 decoding is disabled by application.");
        hwDecoderDisabledTypes.add("video/x-vnd.on2.vp9");
    }

    public static void disableH264HwCodec() {
        Logging.w(TAG, "H.264 decoding is disabled by application.");
        hwDecoderDisabledTypes.add("video/avc");
    }

    public static void disableH265HwCodec() {
        Logging.w(TAG, "H.265 decoding is disabled by application.");
        hwDecoderDisabledTypes.add("video/hevc");
    }

    public static boolean isVp8HwSupported() {
        String str = "video/x-vnd.on2.vp8";
        return (hwDecoderDisabledTypes.contains(str) || findDecoder(str, supportedVp8HwCodecPrefixes) == null) ? false : true;
    }

    public static boolean isVp9HwSupported() {
        String str = "video/x-vnd.on2.vp9";
        return (hwDecoderDisabledTypes.contains(str) || findDecoder(str, supportedVp9HwCodecPrefixes) == null) ? false : true;
    }

    public static boolean isH264HwSupported() {
        String str = "video/avc";
        return (hwDecoderDisabledTypes.contains(str) || findDecoder(str, supportedH264HwCodecPrefixes) == null) ? false : true;
    }

    public static boolean isH265HwSupported() {
        String str = "video/hevc";
        return (hwDecoderDisabledTypes.contains(str) || findDecoder(str, supportedH265HwCodecPrefixes) == null) ? false : true;
    }

    public static void printStackTrace() {
        MediaCodecVideoDecoder mediaCodecVideoDecoder = runningInstance;
        if (mediaCodecVideoDecoder != null) {
            Thread thread = mediaCodecVideoDecoder.mediaCodecThread;
            if (thread != null) {
                StackTraceElement[] stackTrace = thread.getStackTrace();
                if (stackTrace.length > 0) {
                    String str = TAG;
                    Logging.d(str, "MediaCodecVideoDecoder stacks trace:");
                    for (StackTraceElement stackTraceElement : stackTrace) {
                        Logging.d(str, stackTraceElement.toString());
                    }
                }
            }
        }
    }

    private static DecoderProperties findDecoder(String str, String[] strArr) {
        if (VERSION.SDK_INT < 19) {
            return null;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Trying to find HW decoder for mime ");
        stringBuilder.append(str);
        String stringBuilder2 = stringBuilder.toString();
        String str2 = TAG;
        Logging.i(str2, stringBuilder2);
        for (int i = 0; i < MediaCodecList.getCodecCount(); i++) {
            MediaCodecInfo codecInfoAt;
            try {
                codecInfoAt = MediaCodecList.getCodecInfoAt(i);
            } catch (Throwable e) {
                Logging.e(str2, "Cannot retrieve decoder codec info", e);
                codecInfoAt = null;
            }
            if (codecInfoAt != null) {
                if (!codecInfoAt.isEncoder()) {
                    int intValue;
                    String name;
                    for (String equals : codecInfoAt.getSupportedTypes()) {
                        if (equals.equals(str)) {
                            name = codecInfoAt.getName();
                            break;
                        }
                    }
                    name = null;
                    if (name != null) {
                        int i2;
                        CodecCapabilities capabilitiesForType;
                        StringBuilder stringBuilder3;
                        StringBuilder stringBuilder4 = new StringBuilder();
                        stringBuilder4.append("Found candidate decoder: ");
                        stringBuilder4.append(name);
                        Logging.i(str2, stringBuilder4.toString());
                        Object obj = 1;
                        if (!preferGoogleSoftwareDecoder) {
                            for (String startsWith : strArr) {
                                if (name.startsWith(startsWith)) {
                                    break;
                                }
                            }
                        } else if (name.startsWith("OMX.google.")) {
                            if (obj == null) {
                                capabilitiesForType = codecInfoAt.getCapabilitiesForType(str);
                                for (int i3 : capabilitiesForType.colorFormats) {
                                    stringBuilder3 = new StringBuilder();
                                    stringBuilder3.append("   Color: 0x");
                                    stringBuilder3.append(Integer.toHexString(i3));
                                    Logging.d(str2, stringBuilder3.toString());
                                }
                                if (name.startsWith("OMX.rk.")) {
                                    return new DecoderProperties(name, 21);
                                }
                                for (Integer intValue2 : supportedColorList) {
                                    intValue = intValue2.intValue();
                                    for (int i4 : capabilitiesForType.colorFormats) {
                                        if (i4 != intValue) {
                                            str = new StringBuilder();
                                            str.append("Found target decoder ");
                                            str.append(name);
                                            str.append(". Color: 0x");
                                            str.append(Integer.toHexString(i4));
                                            Logging.i(str2, str.toString());
                                            return new DecoderProperties(name, i4);
                                        }
                                    }
                                }
                                continue;
                            }
                        }
                        obj = null;
                        if (obj == null) {
                            capabilitiesForType = codecInfoAt.getCapabilitiesForType(str);
                            for (i2 = 0; i2 < intValue; i2++) {
                                stringBuilder3 = new StringBuilder();
                                stringBuilder3.append("   Color: 0x");
                                stringBuilder3.append(Integer.toHexString(i3));
                                Logging.d(str2, stringBuilder3.toString());
                            }
                            if (name.startsWith("OMX.rk.")) {
                                return new DecoderProperties(name, 21);
                            }
                            while (r6.hasNext()) {
                                intValue = intValue2.intValue();
                                while (r10 < i3) {
                                    if (i4 != intValue) {
                                    } else {
                                        str = new StringBuilder();
                                        str.append("Found target decoder ");
                                        str.append(name);
                                        str.append(". Color: 0x");
                                        str.append(Integer.toHexString(i4));
                                        Logging.i(str2, str.toString());
                                        return new DecoderProperties(name, i4);
                                    }
                                }
                            }
                            continue;
                        }
                    }
                }
            }
        }
        strArr = new StringBuilder();
        strArr.append("No HW decoder found for mime ");
        strArr.append(str);
        Logging.i(str2, strArr.toString());
        return null;
    }

    private void getDecoderProperties(int i) {
        String str = "video/hevc";
        String str2 = "video/avc";
        String str3 = "video/x-vnd.on2.vp8";
        String[] strArr = new String[]{str3, "video/x-vnd.on2.vp9", str2, str};
        this.supportCodecs = 0;
        String str4 = null;
        for (int i2 = 0; i2 < MediaCodecList.getCodecCount(); i2++) {
            MediaCodecInfo codecInfoAt;
            try {
                codecInfoAt = MediaCodecList.getCodecInfoAt(i2);
            } catch (Throwable e) {
                Logging.e(TAG, "Cannot retrieve decoder codec info", e);
                codecInfoAt = null;
            }
            if (codecInfoAt != null) {
                if (!codecInfoAt.isEncoder()) {
                    String str5 = str4;
                    for (String str6 : codecInfoAt.getSupportedTypes()) {
                        if (str6.equals(str3)) {
                            r1.supportCodecs |= 1;
                        } else if (str6.equals(str2)) {
                            r1.supportCodecs |= 2;
                        } else if (str6.equals(str)) {
                            r1.supportCodecs |= 4;
                        }
                        if (str5 == null && str6.equals(strArr[i])) {
                            str5 = codecInfoAt.getName();
                            r1.codecName = str5;
                            CodecCapabilities capabilitiesForType = codecInfoAt.getCapabilitiesForType(strArr[i]);
                            if (VERSION.SDK_INT >= 23) {
                                r1.supportInstances = capabilitiesForType.getMaxSupportedInstances();
                            }
                        }
                    }
                    str4 = str5;
                }
            }
        }
    }

    @SuppressLint({"NewApi"})
    private boolean initDecode(int i, int i2, int i3, SurfaceTextureHelper surfaceTextureHelper, boolean z, Looper looper, long j) {
        if (this.mediaCodecThread != null) {
            throw new RuntimeException("initDecode: Forgot to release()?");
        } else if (currentInstances.get() >= this.supportInstances) {
            return false;
        } else {
            String str;
            currentInstances.incrementAndGet();
            this.useSurface = surfaceTextureHelper != null ? true : null;
            i = VideoCodecType.values()[i];
            if (i == VideoCodecType.VIDEO_CODEC_VP8) {
                surfaceTextureHelper = supportedVp8HwCodecPrefixes;
                str = "video/x-vnd.on2.vp8";
            } else if (i == VideoCodecType.VIDEO_CODEC_VP9) {
                surfaceTextureHelper = supportedVp9HwCodecPrefixes;
                str = "video/x-vnd.on2.vp9";
            } else if (i == VideoCodecType.VIDEO_CODEC_H264) {
                surfaceTextureHelper = supportedH264HwCodecPrefixes;
                str = "video/avc";
            } else if (i == VideoCodecType.VIDEO_CODEC_H265) {
                surfaceTextureHelper = supportedH265HwCodecPrefixes;
                str = "video/hevc";
            } else {
                i3 = new StringBuilder();
                i3.append("initDecode: Non-supported codec ");
                i3.append(i);
                throw new RuntimeException(i3.toString());
            }
            surfaceTextureHelper = findDecoder(str, surfaceTextureHelper);
            if (surfaceTextureHelper != null) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Java initDecode: ");
                stringBuilder.append(i);
                stringBuilder.append(" : ");
                stringBuilder.append(i2);
                stringBuilder.append(" x ");
                stringBuilder.append(i3);
                stringBuilder.append(". Color: 0x");
                stringBuilder.append(Integer.toHexString(surfaceTextureHelper.colorFormat));
                stringBuilder.append(". Use Surface: ");
                stringBuilder.append(this.useSurface);
                stringBuilder.append(". Use async mode: ");
                stringBuilder.append(z);
                stringBuilder.append(". nativeHandle: ");
                stringBuilder.append(j);
                i = stringBuilder.toString();
                String str2 = TAG;
                Logging.d(str2, i);
                runningInstance = this;
                this.mediaCodecThread = Thread.currentThread();
                try {
                    this.width = i2;
                    this.height = i3;
                    this.stride = i2;
                    this.sliceHeight = i3;
                    this.cropWidth = i2;
                    this.cropHeight = i3;
                    i = MediaFormat.createVideoFormat(str, i2, i3);
                    if (this.useSurface == 0) {
                        i.setInteger("color-format", surfaceTextureHelper.colorFormat);
                    }
                    i2 = new StringBuilder();
                    i2.append("  Format: ");
                    i2.append(i);
                    Logging.d(str2, i2.toString());
                    this.mediaCodec = MediaCodecVideoEncoder.createByCodecName(surfaceTextureHelper.codecName);
                    if (this.mediaCodec == 0) {
                        Logging.e(str2, "Can not create media decoder");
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
                    this.mediaCodec.configure(i, this.surface, null, 0);
                    this.mediaCodec.start();
                    Logging.d(str2, "MediaCodec started");
                    this.colorFormat = surfaceTextureHelper.colorFormat;
                    if (!z) {
                        this.outputBuffers = this.mediaCodec.getOutputBuffers();
                        this.inputBuffers = this.mediaCodec.getInputBuffers();
                        i = new StringBuilder();
                        i.append("Input buffers: ");
                        i.append(this.inputBuffers.length);
                        i.append(". Output buffers: ");
                        i.append(this.outputBuffers.length);
                        Logging.i(str2, i.toString());
                    }
                    this.decodeStartTimeMs.clear();
                    this.hasDecodedFirstFrame = false;
                    this.dequeuedSurfaceOutputBuffers.clear();
                    this.droppedFrames = 0;
                    return true;
                } catch (int i4) {
                    Logging.e(str2, "initDecode failed", i4);
                    return false;
                }
            }
            i3 = new StringBuilder();
            i3.append("Cannot find HW decoder for ");
            i3.append(i4);
            throw new RuntimeException(i3.toString());
        }
    }

    private void reset(int i, int i2) {
        if (this.mediaCodecThread == null || this.mediaCodec == null) {
            throw new RuntimeException("Incorrect reset call for non-initialized decoder.");
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Java reset: ");
        stringBuilder.append(i);
        stringBuilder.append(" x ");
        stringBuilder.append(i2);
        Logging.i(TAG, stringBuilder.toString());
        if (this.useAsyncMode) {
            this.mediaCodec.flush();
            synchronized (this.decoderCallback.availableInputIndexes) {
                this.decoderCallback.availableInputIndexes.clear();
            }
            this.mediaCodec.start();
            Logging.d(TAG, "MediaCodec restarted");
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
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Java releaseDecoder. Total number of dropped frames: ");
        stringBuilder.append(this.droppedFrames);
        Logging.i(TAG, stringBuilder.toString());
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
        new Thread(new Runnable() {
            public void run() {
                String str = MediaCodecVideoDecoder.TAG;
                try {
                    Logging.i(str, "Java releaseDecoder on release thread");
                    MediaCodecVideoDecoder.this.mediaCodec.stop();
                    MediaCodecVideoDecoder.this.mediaCodec.release();
                    Logging.i(str, "Java releaseDecoder on release thread done");
                } catch (Throwable e) {
                    Logging.e(str, "Media decoder release failed", e);
                }
                countDownLatch.countDown();
            }
        }).start();
        if (!ThreadUtils.awaitUninterruptibly(countDownLatch, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS)) {
            Logging.e(TAG, "Media decoder release timeout");
            codecErrors++;
            if (errorCallback != null) {
                stringBuilder = new StringBuilder();
                stringBuilder.append("Invoke codec error callback. Errors: ");
                stringBuilder.append(codecErrors);
                Logging.e(TAG, stringBuilder.toString());
                errorCallback.onMediaCodecVideoDecoderCriticalError(codecErrors);
            }
        }
        this.mediaCodec = null;
        this.mediaCodecThread = null;
        runningInstance = null;
        currentInstances.decrementAndGet();
        Logging.d(TAG, "Java releaseDecoder done");
    }

    @TargetApi(21)
    private InputBufferInfo dequeueInputBufferAvailable() {
        InputBufferInfo inputBufferInfo;
        synchronized (this.decoderCallback.availableInputIndexes) {
            Iterator it = this.decoderCallback.availableInputIndexes.iterator();
            if (it.hasNext()) {
                int intValue = ((Integer) it.next()).intValue();
                it.remove();
                try {
                    inputBufferInfo = new InputBufferInfo(intValue, this.mediaCodec.getInputBuffer(intValue));
                } catch (IllegalStateException e) {
                    String str = TAG;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("codec exception: ");
                    stringBuilder.append(e.getMessage());
                    Logging.e(str, stringBuilder.toString());
                    inputBufferInfo = new InputBufferInfo(-2, null);
                }
            } else {
                Logging.e(TAG, "no input buffer available");
                inputBufferInfo = new InputBufferInfo(-1, null);
            }
        }
        return inputBufferInfo;
    }

    @Deprecated
    private int dequeueInputBuffer() {
        checkOnMediaCodecThread();
        try {
            return this.mediaCodec.dequeueInputBuffer(100000);
        } catch (Throwable e) {
            Logging.e(TAG, "dequeueIntputBuffer failed", e);
            return -2;
        }
    }

    private boolean queueInputBuffer(int i, int i2, long j, long j2, long j3) {
        MediaCodecVideoDecoder mediaCodecVideoDecoder = this;
        checkOnMediaCodecThread();
        try {
            if (mediaCodecVideoDecoder.useAsyncMode) {
                int i3 = i2;
            } else {
                mediaCodecVideoDecoder.inputBuffers[i].position(0);
                mediaCodecVideoDecoder.inputBuffers[i].limit(i2);
            }
            mediaCodecVideoDecoder.decodeStartTimeMs.add(new TimeStamps(SystemClock.elapsedRealtime(), j2, j3));
            mediaCodecVideoDecoder.mediaCodec.queueInputBuffer(i, 0, i2, j, 0);
            return true;
        } catch (Throwable e) {
            Logging.e(TAG, "decode failed", e);
            return false;
        }
    }

    private DecodedOutputBuffer dequeueOutputBuffer(int i) {
        checkOnMediaCodecThread();
        if (this.decodeStartTimeMs.isEmpty()) {
            return null;
        }
        BufferInfo bufferInfo = new BufferInfo();
        while (true) {
            int dequeueOutputBuffer = r0.mediaCodec.dequeueOutputBuffer(bufferInfo, TimeUnit.MILLISECONDS.toMicros((long) i));
            String str = TAG;
            if (dequeueOutputBuffer == -3) {
                r0.outputBuffers = r0.mediaCodec.getOutputBuffers();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Decoder output buffers changed: ");
                stringBuilder.append(r0.outputBuffers.length);
                Logging.i(str, stringBuilder.toString());
                if (r0.hasDecodedFirstFrame) {
                    throw new RuntimeException("Unexpected output buffer change event.");
                }
            } else if (dequeueOutputBuffer != -2) {
                break;
            } else {
                handleOutputFormatChanged(r0.mediaCodec.getOutputFormat());
            }
        }
        if (dequeueOutputBuffer == -1) {
            return null;
        }
        long j;
        r0.hasDecodedFirstFrame = true;
        long size = (long) r0.decodeStartTimeMs.size();
        TimeStamps timeStamps = (TimeStamps) r0.decodeStartTimeMs.remove();
        long elapsedRealtime = SystemClock.elapsedRealtime() - timeStamps.decodeStartTimeMs;
        if (elapsedRealtime > 2000) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Very high decode time: ");
            stringBuilder2.append(elapsedRealtime);
            stringBuilder2.append("ms.");
            Logging.w(str, stringBuilder2.toString());
            j = 2000;
        } else {
            j = elapsedRealtime;
        }
        return new DecodedOutputBuffer(dequeueOutputBuffer, r0.outputBuffers[dequeueOutputBuffer], bufferInfo.offset, bufferInfo.size, TimeUnit.MICROSECONDS.toMillis(bufferInfo.presentationTimeUs), timeStamps.timeStampMs, timeStamps.ntpTimeStampMs, j, SystemClock.elapsedRealtime(), size);
    }

    private void handleOutputFormatChanged(MediaFormat mediaFormat) {
        String str;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Decoder format changed: ");
        stringBuilder.append(mediaFormat.toString());
        String stringBuilder2 = stringBuilder.toString();
        String str2 = TAG;
        Logging.i(str2, stringBuilder2);
        stringBuilder2 = "width";
        int integer = mediaFormat.getInteger(stringBuilder2);
        String str3 = "height";
        int integer2 = mediaFormat.getInteger(str3);
        if (this.hasDecodedFirstFrame && !(integer == this.width && integer2 == this.height)) {
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append("Decoder format changed. Configured ");
            stringBuilder3.append(this.width);
            String str4 = "*";
            stringBuilder3.append(str4);
            stringBuilder3.append(this.height);
            stringBuilder3.append(". New ");
            stringBuilder3.append(integer);
            stringBuilder3.append(str4);
            stringBuilder3.append(integer2);
            Logging.w(str2, stringBuilder3.toString());
        }
        this.width = mediaFormat.getInteger(stringBuilder2);
        this.height = mediaFormat.getInteger(str3);
        stringBuilder2 = "stride";
        if (mediaFormat.containsKey(stringBuilder2)) {
            this.stride = mediaFormat.getInteger(stringBuilder2);
        }
        stringBuilder2 = "slice-height";
        if (mediaFormat.containsKey(stringBuilder2)) {
            this.sliceHeight = mediaFormat.getInteger(stringBuilder2);
        }
        stringBuilder2 = "crop-left";
        if (mediaFormat.containsKey(stringBuilder2)) {
            str = "crop-right";
            if (mediaFormat.containsKey(str)) {
                this.cropWidth = (mediaFormat.getInteger(str) - mediaFormat.getInteger(stringBuilder2)) + 1;
                stringBuilder2 = "crop-bottom";
                if (mediaFormat.containsKey(stringBuilder2)) {
                    str = "crop-top";
                    if (mediaFormat.containsKey(str)) {
                        this.cropHeight = (mediaFormat.getInteger(stringBuilder2) - mediaFormat.getInteger(str)) + 1;
                        mediaFormat = new StringBuilder();
                        mediaFormat.append("Frame stride and slice height: ");
                        mediaFormat.append(this.stride);
                        stringBuilder2 = " x ";
                        mediaFormat.append(stringBuilder2);
                        mediaFormat.append(this.sliceHeight);
                        Logging.i(str2, mediaFormat.toString());
                        mediaFormat = new StringBuilder();
                        mediaFormat.append("Crop width and height: ");
                        mediaFormat.append(this.cropWidth);
                        mediaFormat.append(stringBuilder2);
                        mediaFormat.append(this.cropHeight);
                        Logging.i(str2, mediaFormat.toString());
                        this.stride = Math.max(this.width, this.stride);
                        this.sliceHeight = Math.max(this.height, this.sliceHeight);
                    }
                }
                this.cropHeight = this.height;
                mediaFormat = new StringBuilder();
                mediaFormat.append("Frame stride and slice height: ");
                mediaFormat.append(this.stride);
                stringBuilder2 = " x ";
                mediaFormat.append(stringBuilder2);
                mediaFormat.append(this.sliceHeight);
                Logging.i(str2, mediaFormat.toString());
                mediaFormat = new StringBuilder();
                mediaFormat.append("Crop width and height: ");
                mediaFormat.append(this.cropWidth);
                mediaFormat.append(stringBuilder2);
                mediaFormat.append(this.cropHeight);
                Logging.i(str2, mediaFormat.toString());
                this.stride = Math.max(this.width, this.stride);
                this.sliceHeight = Math.max(this.height, this.sliceHeight);
            }
        }
        this.cropWidth = this.width;
        stringBuilder2 = "crop-bottom";
        if (mediaFormat.containsKey(stringBuilder2)) {
            str = "crop-top";
            if (mediaFormat.containsKey(str)) {
                this.cropHeight = (mediaFormat.getInteger(stringBuilder2) - mediaFormat.getInteger(str)) + 1;
                mediaFormat = new StringBuilder();
                mediaFormat.append("Frame stride and slice height: ");
                mediaFormat.append(this.stride);
                stringBuilder2 = " x ";
                mediaFormat.append(stringBuilder2);
                mediaFormat.append(this.sliceHeight);
                Logging.i(str2, mediaFormat.toString());
                mediaFormat = new StringBuilder();
                mediaFormat.append("Crop width and height: ");
                mediaFormat.append(this.cropWidth);
                mediaFormat.append(stringBuilder2);
                mediaFormat.append(this.cropHeight);
                Logging.i(str2, mediaFormat.toString());
                this.stride = Math.max(this.width, this.stride);
                this.sliceHeight = Math.max(this.height, this.sliceHeight);
            }
        }
        this.cropHeight = this.height;
        mediaFormat = new StringBuilder();
        mediaFormat.append("Frame stride and slice height: ");
        mediaFormat.append(this.stride);
        stringBuilder2 = " x ";
        mediaFormat.append(stringBuilder2);
        mediaFormat.append(this.sliceHeight);
        Logging.i(str2, mediaFormat.toString());
        mediaFormat = new StringBuilder();
        mediaFormat.append("Crop width and height: ");
        mediaFormat.append(this.cropWidth);
        mediaFormat.append(stringBuilder2);
        mediaFormat.append(this.cropHeight);
        Logging.i(str2, mediaFormat.toString());
        this.stride = Math.max(this.width, this.stride);
        this.sliceHeight = Math.max(this.height, this.sliceHeight);
    }

    private void returnDecodedOutputBuffer(int i) throws IllegalStateException, CodecException {
        checkOnMediaCodecThread();
        if (this.useSurface) {
            throw new IllegalStateException("returnDecodedOutputBuffer() called for surface decoding.");
        }
        this.mediaCodec.releaseOutputBuffer(i, false);
    }
}

package io.agora.rtc.video;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.graphics.Matrix;
import android.media.MediaCodec;
import android.media.MediaCodec.BufferInfo;
import android.media.MediaCodec.Callback;
import android.media.MediaCodec.CodecException;
import android.media.MediaCodecInfo;
import android.media.MediaCodecInfo.CodecCapabilities;
import android.media.MediaCodecInfo.CodecProfileLevel;
import android.media.MediaCodecInfo.VideoCapabilities;
import android.media.MediaCodecList;
import android.media.MediaFormat;
import android.opengl.GLES20;
import android.os.Build;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.util.Range;
import android.view.Surface;
import com.alipay.sdk.util.e;
import io.agora.rtc.gl.EglBase;
import io.agora.rtc.gl.EglBase10;
import io.agora.rtc.gl.EglBase14;
import io.agora.rtc.gl.EglBase14.Context;
import io.agora.rtc.gl.GlRectDrawer;
import io.agora.rtc.gl.RendererCommon;
import io.agora.rtc.internal.Logging;
import io.agora.rtc.utils.ThreadUtils;
import java.io.FileOutputStream;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import javax.microedition.khronos.egl.EGLContext;

@TargetApi(19)
public class MediaCodecVideoEncoder {
    private static final int BASE_FRAME_RATE_FOR_AMLOGIC = 30;
    private static final int BASE_FRAME_RATE_FOR_EXYNOS = 30;
    private static final int BASE_FRAME_RATE_FOR_HIS_HISI = 30;
    private static final int BASE_FRAME_RATE_FOR_HIS_K3 = 30;
    private static final int BASE_FRAME_RATE_FOR_HIS_TOPAZ = 30;
    private static final int BASE_FRAME_RATE_FOR_MTK = 30;
    private static final int COLOR_QCOM_FORMATYUV420PackedSemiPlanar32m = 2141391876;
    private static final int DEQUEUE_TIMEOUT = 0;
    private static final boolean ENABLE_VERBOSE_LOG = false;
    private static final String[] H264_HW_EXCEPTION_MODELS = new String[]{"SAMSUNG-SGH-I337", "Nexus 7", "Nexus 4", "P6-C00", "HM 2A", "XT105", "XT109", "XT1060"};
    private static final String[] H264_HW_QCOM_EXCEPTION_MODELS = new String[]{"mi note lte", "redmi note 4x", "1605-a01", "aosp on hammerhead", "lm-x210", "oppo r9s"};
    private static final String H264_MIME_TYPE = "video/avc";
    private static final String[] H265_HW_EXCEPTION_HARDWARES = new String[]{"mt6771", "mt6762"};
    private static final String[] H265_HW_EXCEPTION_MODELS = new String[0];
    private static final String H265_MIME_TYPE = "video/hevc";
    private static final String[] INTERVAL_HW_EXCEPTION_MODELS = new String[]{"vivo X21A", "MI 8"};
    private static final int INT_INTERVAL_UPPER_LIMIT = 100;
    private static final int INT_SETTING_INTERVAL_VALUE = 10;
    private static final int KBPS_TO_BPS_FACTOR = 900;
    private static final int KBPS_TO_BPS_FACTOR_QCOM = 950;
    private static final int MEDIA_CODEC_RELEASE_TIMEOUT_MS = 3000;
    private static final String[] MTK_NO_ADJUSTMENT_MODELS = new String[]{"vivo y83a", "vivo x21i", "vivo X21i A"};
    private static final String TAG = "MediaCodecVideoEncoder";
    private static final int VIDEO_ControlRateConstant = 2;
    private static final int VIDEO_ControlRateVariable = 1;
    private static final String VP8_MIME_TYPE = "video/x-vnd.on2.vp8";
    private static final String VP9_MIME_TYPE = "video/x-vnd.on2.vp9";
    private static int codecErrors;
    private static String codecOmxName = null;
    private static MediaCodecVideoEncoderErrorCallback errorCallback;
    private static Set<String> hwEncoderDisabledTypes = new HashSet();
    private static int mH264SupportProfileHigh = 0;
    private static MediaCodecVideoEncoder runningInstance;
    private static final int[] supportedColorList = new int[]{19, 21, 2141391872, COLOR_QCOM_FORMATYUV420PackedSemiPlanar32m};
    private static final String[] supportedH264HwCodecPrefixes = new String[]{"OMX.qcom.", "OMX.Exynos.", "OMX.MTK.", "OMX.IMG.TOPAZ.", "OMX.hisi.", "OMX.k3.", "OMX.amlogic.", "OMX.rk.", "OMX.MS."};
    private static final String[] supportedH265HwCodecPrefixes = new String[]{"OMX.qcom.", "OMX.Exynos.", "OMX.MTK.", "OMX.IMG.TOPAZ.", "OMX.hisi.", "OMX.k3.", "OMX.amlogic.", "OMX.rk."};
    private static final int[] supportedSurfaceColorList = new int[]{2130708361};
    private static final String[] supportedVp8HwCodecPrefixes;
    private static final String[] supportedVp9HwCodecPrefixes;
    private int SDKVer;
    private MediaCodecEncoderCallback asyncEncoderCallback;
    private Handler asyncEncoderHandler;
    private HandlerThread asyncHandlerThread;
    private final LinkedHashSet<Integer> availableInputIndexes = new LinkedHashSet();
    private int bitrateAdjustmentType;
    private int bitrateMode = 2;
    private ChipProperties chipProperties = null;
    private String codecName;
    private int colorFormat;
    private ByteBuffer configData = null;
    private int converted_bps;
    private String cpuModel;
    private String deviceModel;
    private GlRectDrawer drawer;
    private EglBase eglBase;
    private FileOutputStream fos = null;
    private int height;
    private int heightAlignment = 4;
    private final Object inputBufferLock = new Object();
    private Surface inputSurface;
    private boolean isInitialized = false;
    private int keyFrameIntervalInMsec = 0;
    private long lastKeyFrameTimeMs = 0;
    private long lastResetForQcomTimeMs = 0;
    private int lastSetFps;
    private int maxSupportedBitrate = 0;
    private int maxSupportedHeight = 32768;
    private int maxSupportedWidth = 32768;
    private MediaCodec mediaCodec;
    private Thread mediaCodecThread;
    private int memoryType = 0;
    private int minSupportedBitrate = 0;
    private int minSupportedHeight = 2;
    private int minSupportedWidth = 2;
    private long nativeHandle;
    @Deprecated
    private ByteBuffer[] outputBuffers;
    private int outputFrameRotation;
    private int profile = 66;
    private boolean qcomExceptionModel = false;
    private final Matrix rotateMatrix = new Matrix();
    private String settingAdjustmentConfs = null;
    private int settingAdjustmentReset = -1;
    private int settingBitrateAdjustmentType = -1;
    private int settingBitrateBaseFPS = -1;
    private int settingBitrateFactor = -1;
    private int settingBitrateMode = -1;
    private int settingCodecParameterForExynos = -1;
    private int settingHighProfile = -1;
    private String settingInitConfs = null;
    private int settingMaxFPS = -1;
    private int settingMaxHeight = -1;
    private int settingMaxWidth = -1;
    private int supportCodecs = 0;
    private VideoCodecType type;
    private boolean useAsyncMode = false;
    private int width;
    private int widthAlignment = 16;

    public enum BitrateAdjustmentType {
        NO_ADJUSTMENT,
        FRAMERATE_ADJUSTMENT,
        ACTUAL_FRAMERATE_ADJUSTMENT,
        DYNAMIC_ADJUSTMENT
    }

    private static class ChipProperties {
        public int baseFrameRate;
        public BitrateAdjustmentType bitrateAdjustmentType;
        public String chipName;
        public int highProfileMinSdkVersion;
        public int initFrameRate;
        public boolean isNeedResetWhenDownBps;

        ChipProperties(String str, BitrateAdjustmentType bitrateAdjustmentType, boolean z, int i, int i2, int i3) {
            this.chipName = str;
            this.bitrateAdjustmentType = bitrateAdjustmentType;
            this.isNeedResetWhenDownBps = z;
            this.baseFrameRate = i;
            this.initFrameRate = i2;
            this.highProfileMinSdkVersion = i3;
        }
    }

    private static class EncoderProperties {
        public final String codecName;
        public final int colorFormat;
        public final boolean supportedList;

        public EncoderProperties(String str, int i, boolean z) {
            this.codecName = str;
            this.colorFormat = i;
            this.supportedList = z;
        }
    }

    public static class InitParameters {
        int bitrateKbps;
        int codec;
        boolean fallbackToBaselineProfile;
        int fps;
        int height;
        int init_fps;
        int keyInterval;
        int profile;
        EGLContext sharedEgl10Context;
        android.opengl.EGLContext sharedEgl14Context;
        boolean useAsyncMode;
        int width;

        public InitParameters(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z, boolean z2, android.opengl.EGLContext eGLContext, EGLContext eGLContext2) {
            this.codec = i;
            this.width = i2;
            this.height = i3;
            this.bitrateKbps = i4;
            this.fps = i5;
            this.init_fps = i6;
            this.keyInterval = i7;
            this.fallbackToBaselineProfile = z;
            this.profile = i8;
            this.useAsyncMode = z2;
            this.sharedEgl14Context = eGLContext;
            this.sharedEgl10Context = eGLContext2;
        }

        final boolean useSurface() {
            if (this.sharedEgl14Context == null) {
                if (this.sharedEgl10Context == null) {
                    return false;
                }
            }
            return true;
        }

        public String toString() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(VideoCodecType.values()[this.codec]);
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(" : ");
            stringBuilder2.append(this.width);
            stringBuilder2.append(" x ");
            stringBuilder2.append(this.height);
            stringBuilder.append(stringBuilder2.toString());
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append(" @ ");
            stringBuilder2.append(this.bitrateKbps);
            stringBuilder2.append(" Kbps,");
            stringBuilder.append(stringBuilder2.toString());
            stringBuilder.append(" Fps: ");
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append(this.fps);
            String str = ",";
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append(" Key interval: ");
            stringBuilder2.append(this.keyInterval);
            stringBuilder2.append("s,");
            stringBuilder.append(stringBuilder2.toString());
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append(" Encode from texture : ");
            stringBuilder2.append(useSurface());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append(" Async mode: ");
            stringBuilder2.append(this.useAsyncMode);
            stringBuilder2.append(".");
            stringBuilder.append(stringBuilder2.toString());
            return stringBuilder.toString();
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
    private class MediaCodecEncoderCallback extends Callback {
        boolean stale;

        private MediaCodecEncoderCallback() {
            this.stale = null;
        }

        public void onInputBufferAvailable(MediaCodec mediaCodec, int i) {
            if (MediaCodecVideoEncoder.this.isInitialized != null) {
                synchronized (MediaCodecVideoEncoder.this.inputBufferLock) {
                    if (!this.stale) {
                        MediaCodecVideoEncoder.this.availableInputIndexes.add(Integer.valueOf(i));
                    }
                }
            }
        }

        public void onOutputBufferAvailable(MediaCodec mediaCodec, int i, BufferInfo bufferInfo) {
            mediaCodec = MediaCodecVideoEncoder.this.isInitialized;
            String str = MediaCodecVideoEncoder.TAG;
            if (mediaCodec == null) {
                Logging.w(str, "discarding output since encoder is released!");
                return;
            }
            try {
                mediaCodec = MediaCodecVideoEncoder.this.mediaCodec.getOutputBuffer(i);
                if (mediaCodec == null) {
                    mediaCodec = new StringBuilder();
                    mediaCodec.append("failed to get output buffer, index: ");
                    mediaCodec.append(i);
                    Logging.e(str, mediaCodec.toString());
                    return;
                }
                try {
                    if (((bufferInfo.flags & 2) != 0 ? 1 : null) != null) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("[async] Config frame generated. Offset: ");
                        stringBuilder.append(bufferInfo.offset);
                        stringBuilder.append(". Size: ");
                        stringBuilder.append(bufferInfo.size);
                        Logging.d(str, stringBuilder.toString());
                        MediaCodecVideoEncoder.this.configData = ByteBuffer.allocateDirect(bufferInfo.size);
                        MediaCodecVideoEncoder.this.configData.put(mediaCodec);
                    } else {
                        MediaCodecVideoEncoder.this.onAsyncEncodeFrameResult(MediaCodecVideoEncoder.this.nativeHandle, true, MediaCodecVideoEncoder.this.createOutputBufferInfo(bufferInfo, i, mediaCodec));
                    }
                } catch (MediaCodec mediaCodec2) {
                    Logging.e(str, "handle output buffer error", mediaCodec2);
                }
                MediaCodecVideoEncoder.this.mediaCodec.releaseOutputBuffer(i, false);
            } catch (MediaCodec mediaCodec22) {
                bufferInfo = new StringBuilder();
                bufferInfo.append("getOutputBuffer exception, index: ");
                bufferInfo.append(i);
                Logging.e(str, bufferInfo.toString(), mediaCodec22);
            }
        }

        public void onError(MediaCodec mediaCodec, CodecException codecException) {
            mediaCodec = new StringBuilder();
            mediaCodec.append("onError ");
            mediaCodec.append(codecException);
            Logging.e(MediaCodecVideoEncoder.TAG, mediaCodec.toString());
        }

        public void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
            mediaCodec = new StringBuilder();
            mediaCodec.append("onOutputFormatChanged ");
            mediaCodec.append(mediaFormat);
            Logging.w(MediaCodecVideoEncoder.TAG, mediaCodec.toString());
        }
    }

    public interface MediaCodecVideoEncoderErrorCallback {
        void onMediaCodecVideoEncoderCriticalError(int i);
    }

    static class OutputBufferInfo {
        public final ByteBuffer buffer;
        public final int index;
        public final boolean isKeyFrame;
        public final long presentationTimestampUs;
        public final int size;

        public OutputBufferInfo(int i, ByteBuffer byteBuffer, boolean z, long j, int i2) {
            this.index = i;
            this.buffer = byteBuffer;
            this.isKeyFrame = z;
            this.presentationTimestampUs = j;
            this.size = i2;
        }
    }

    public enum VideoCodecType {
        VIDEO_CODEC_VP8,
        VIDEO_CODEC_VP9,
        VIDEO_CODEC_H264,
        VIDEO_CODEC_H265
    }

    private void checkOnMediaCodecThread() {
    }

    public static boolean isAsyncModeSupported() {
        return false;
    }

    private native void onAsyncEncodeFrameResult(long j, boolean z, OutputBufferInfo outputBufferInfo);

    private native void onAsyncInitEncoderResult(long j, boolean z);

    private native void onAsyncSetRatesResult(long j, int i);

    private int supportedEncoderConfig(int i, int i2, int i3, int i4) {
        return 0;
    }

    static {
        String str = "OMX.qcom.";
        supportedVp8HwCodecPrefixes = new String[]{str, "OMX.Intel."};
        supportedVp9HwCodecPrefixes = new String[]{str};
    }

    public static void setErrorCallback(MediaCodecVideoEncoderErrorCallback mediaCodecVideoEncoderErrorCallback) {
        Logging.d(TAG, "Set error callback");
        errorCallback = mediaCodecVideoEncoderErrorCallback;
    }

    public static void disableVp8HwCodec() {
        Logging.w(TAG, "VP8 encoding is disabled by application.");
        hwEncoderDisabledTypes.add("video/x-vnd.on2.vp8");
    }

    public static void disableVp9HwCodec() {
        Logging.w(TAG, "VP9 encoding is disabled by application.");
        hwEncoderDisabledTypes.add("video/x-vnd.on2.vp9");
    }

    public static void disableH264HwCodec() {
        Logging.w(TAG, "H.264 encoding is disabled by application.");
        hwEncoderDisabledTypes.add("video/avc");
    }

    public static void disableH265HwCodec() {
        Logging.w(TAG, "H.265 encoding is disabled by application.");
        hwEncoderDisabledTypes.add("video/hevc");
    }

    public static boolean isVp8HwSupported() {
        String str = "video/x-vnd.on2.vp8";
        return (hwEncoderDisabledTypes.contains(str) || findHwEncoder(str, supportedVp8HwCodecPrefixes, supportedColorList) == null) ? false : true;
    }

    public static boolean isVp9HwSupported() {
        String str = "video/x-vnd.on2.vp9";
        return (hwEncoderDisabledTypes.contains(str) || findHwEncoder(str, supportedVp9HwCodecPrefixes, supportedColorList) == null) ? false : true;
    }

    public static boolean isH264HwSupported() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = "video/avc";
        r1 = 0;
        r2 = hwEncoderDisabledTypes;	 Catch:{ Exception -> 0x0017 }
        r2 = r2.contains(r0);	 Catch:{ Exception -> 0x0017 }
        if (r2 != 0) goto L_0x0016;	 Catch:{ Exception -> 0x0017 }
    L_0x000b:
        r2 = supportedH264HwCodecPrefixes;	 Catch:{ Exception -> 0x0017 }
        r3 = supportedColorList;	 Catch:{ Exception -> 0x0017 }
        r0 = findHwEncoder(r0, r2, r3);	 Catch:{ Exception -> 0x0017 }
        if (r0 == 0) goto L_0x0016;
    L_0x0015:
        r1 = 1;
    L_0x0016:
        return r1;
    L_0x0017:
        r0 = "MediaCodecVideoEncoder";
        r2 = "isH264HwSupported failed!";
        io.agora.rtc.internal.Logging.e(r0, r2);
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.video.MediaCodecVideoEncoder.isH264HwSupported():boolean");
    }

    public static boolean isH265HwSupported() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = "video/hevc";
        r1 = 0;
        r2 = hwEncoderDisabledTypes;	 Catch:{ Exception -> 0x0017 }
        r2 = r2.contains(r0);	 Catch:{ Exception -> 0x0017 }
        if (r2 != 0) goto L_0x0016;	 Catch:{ Exception -> 0x0017 }
    L_0x000b:
        r2 = supportedH265HwCodecPrefixes;	 Catch:{ Exception -> 0x0017 }
        r3 = supportedColorList;	 Catch:{ Exception -> 0x0017 }
        r0 = findHwEncoder(r0, r2, r3);	 Catch:{ Exception -> 0x0017 }
        if (r0 == 0) goto L_0x0016;
    L_0x0015:
        r1 = 1;
    L_0x0016:
        return r1;
    L_0x0017:
        r0 = "MediaCodecVideoEncoder";
        r2 = "isH265HwSupported failed!";
        io.agora.rtc.internal.Logging.e(r0, r2);
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.video.MediaCodecVideoEncoder.isH265HwSupported():boolean");
    }

    public static boolean isVp8HwSupportedUsingTextures() {
        String str = "video/x-vnd.on2.vp8";
        return (hwEncoderDisabledTypes.contains(str) || findHwEncoder(str, supportedVp8HwCodecPrefixes, supportedSurfaceColorList) == null) ? false : true;
    }

    public static boolean isVp9HwSupportedUsingTextures() {
        String str = "video/x-vnd.on2.vp9";
        return (hwEncoderDisabledTypes.contains(str) || findHwEncoder(str, supportedVp9HwCodecPrefixes, supportedSurfaceColorList) == null) ? false : true;
    }

    public static boolean isH264HwSupportedUsingTextures() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = "video/avc";
        r1 = 0;
        r2 = hwEncoderDisabledTypes;	 Catch:{ Exception -> 0x0017 }
        r2 = r2.contains(r0);	 Catch:{ Exception -> 0x0017 }
        if (r2 != 0) goto L_0x0016;	 Catch:{ Exception -> 0x0017 }
    L_0x000b:
        r2 = supportedH264HwCodecPrefixes;	 Catch:{ Exception -> 0x0017 }
        r3 = supportedSurfaceColorList;	 Catch:{ Exception -> 0x0017 }
        r0 = findHwEncoder(r0, r2, r3);	 Catch:{ Exception -> 0x0017 }
        if (r0 == 0) goto L_0x0016;
    L_0x0015:
        r1 = 1;
    L_0x0016:
        return r1;
    L_0x0017:
        r0 = "MediaCodecVideoEncoder";
        r2 = "isH264HwSupportedUsingTextures failed!";
        io.agora.rtc.internal.Logging.e(r0, r2);
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.video.MediaCodecVideoEncoder.isH264HwSupportedUsingTextures():boolean");
    }

    public static boolean isH265HwSupportedUsingTextures() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = "video/hevc";
        r1 = 0;
        r2 = hwEncoderDisabledTypes;	 Catch:{ Exception -> 0x0017 }
        r2 = r2.contains(r0);	 Catch:{ Exception -> 0x0017 }
        if (r2 != 0) goto L_0x0016;	 Catch:{ Exception -> 0x0017 }
    L_0x000b:
        r2 = supportedH265HwCodecPrefixes;	 Catch:{ Exception -> 0x0017 }
        r3 = supportedSurfaceColorList;	 Catch:{ Exception -> 0x0017 }
        r0 = findHwEncoder(r0, r2, r3);	 Catch:{ Exception -> 0x0017 }
        if (r0 == 0) goto L_0x0016;
    L_0x0015:
        r1 = 1;
    L_0x0016:
        return r1;
    L_0x0017:
        r0 = "MediaCodecVideoEncoder";
        r2 = "isH265HwSupportedUsingTextures failed!";
        io.agora.rtc.internal.Logging.e(r0, r2);
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.video.MediaCodecVideoEncoder.isH265HwSupportedUsingTextures():boolean");
    }

    private static boolean isA50OrHigher() {
        return VERSION.SDK_INT >= 21;
    }

    public static int isH264HwHighProfileSupported() {
        return mH264SupportProfileHigh;
    }

    private static io.agora.rtc.video.MediaCodecVideoEncoder.EncoderProperties findHwEncoder(java.lang.String r0, java.lang.String[] r1, int[] r2) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = do_findHwEncoder(r0, r1, r2);	 Catch:{ Exception -> 0x0005 }
        return r0;
    L_0x0005:
        r0 = 0;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.video.MediaCodecVideoEncoder.findHwEncoder(java.lang.String, java.lang.String[], int[]):io.agora.rtc.video.MediaCodecVideoEncoder$EncoderProperties");
    }

    private static EncoderProperties do_findHwEncoder(String str, String[] strArr, int[] iArr) {
        String str2 = str;
        int[] iArr2 = iArr;
        EncoderProperties encoderProperties = null;
        if (VERSION.SDK_INT < 19) {
            return null;
        }
        int i = 2130708361;
        boolean z = true;
        boolean z2 = iArr2[0] == 2130708361;
        StringBuilder stringBuilder = new StringBuilder();
        String str3 = "Model: ";
        stringBuilder.append(str3);
        stringBuilder.append(Build.MODEL);
        String stringBuilder2 = stringBuilder.toString();
        String str4 = TAG;
        Logging.i(str4, stringBuilder2);
        stringBuilder = new StringBuilder();
        stringBuilder.append("hardware: ");
        stringBuilder.append(Build.HARDWARE);
        Logging.i(str4, stringBuilder.toString());
        stringBuilder2 = "video/avc";
        StringBuilder stringBuilder3;
        if (str2.equals(stringBuilder2)) {
            if (Arrays.asList(H264_HW_EXCEPTION_MODELS).contains(Build.MODEL)) {
                stringBuilder3 = new StringBuilder();
                stringBuilder3.append(str3);
                stringBuilder3.append(Build.MODEL);
                stringBuilder3.append(" has black listed H.264 encoder.");
                Logging.w(str4, stringBuilder3.toString());
                return null;
            } else if (Build.HARDWARE.equalsIgnoreCase("kirin970") && !z2) {
                return null;
            }
        } else if (str2.equals("video/hevc") && Arrays.asList(H265_HW_EXCEPTION_HARDWARES).contains(Build.HARDWARE)) {
            stringBuilder3 = new StringBuilder();
            stringBuilder3.append("Hardware: ");
            stringBuilder3.append(Build.HARDWARE);
            stringBuilder3.append(" has black listed H.265 encoder.");
            Logging.w(str4, stringBuilder3.toString());
            return null;
        }
        int i2 = 0;
        while (i2 < MediaCodecList.getCodecCount()) {
            MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i2);
            if (codecInfoAt.isEncoder()) {
                int i3;
                String name;
                for (String equals : codecInfoAt.getSupportedTypes()) {
                    if (equals.equals(str2)) {
                        name = codecInfoAt.getName();
                        break;
                    }
                }
                name = encoderProperties;
                if (name != null) {
                    if (checkMinSDKVersion(name, z2)) {
                        StringBuilder stringBuilder4 = new StringBuilder();
                        stringBuilder4.append("Found candidate encoder ");
                        stringBuilder4.append(name);
                        Logging.i(str4, stringBuilder4.toString());
                        if (name.startsWith("OMX.") || z2) {
                            StringBuilder stringBuilder5;
                            codecOmxName = name;
                            CodecCapabilities capabilitiesForType = codecInfoAt.getCapabilitiesForType(str2);
                            if (str2.equals(stringBuilder2)) {
                                for (CodecProfileLevel codecProfileLevel : capabilitiesForType.profileLevels) {
                                    stringBuilder5 = new StringBuilder();
                                    stringBuilder5.append("profiles: ");
                                    stringBuilder5.append(codecProfileLevel.profile);
                                    Logging.d(str4, stringBuilder5.toString());
                                    if (codecProfileLevel.profile == 8) {
                                        mH264SupportProfileHigh = z;
                                    }
                                }
                            }
                            if (!name.startsWith("OMX.amlogic.")) {
                                i3 = 0;
                                for (int i4 : capabilitiesForType.colorFormats) {
                                    if (21 == i4) {
                                        i3 = 1;
                                    }
                                    StringBuilder stringBuilder6 = new StringBuilder();
                                    stringBuilder6.append("   Color: 0x");
                                    stringBuilder6.append(Integer.toHexString(i4));
                                    Logging.d(str4, stringBuilder6.toString());
                                }
                                for (int i5 : iArr2) {
                                    for (int i6 : capabilitiesForType.colorFormats) {
                                        if (i6 == i5) {
                                            String str5 = ". Color: 0x";
                                            String str6 = " : ";
                                            String str7 = "Found target encoder for mime ";
                                            if (i6 == 19 && r13 == 1 && (name.startsWith("OMX.IMG.TOPAZ.") || name.startsWith("OMX.hisi.") || name.startsWith("OMX.k3."))) {
                                                Logging.i(str4, "TOPAZ,force use COLOR_FormatYUV420SemiPlanar");
                                                stringBuilder5 = new StringBuilder();
                                                stringBuilder5.append(str7);
                                                stringBuilder5.append(str2);
                                                stringBuilder5.append(str6);
                                                stringBuilder5.append(name);
                                                stringBuilder5.append(str5);
                                                stringBuilder5.append(Integer.toHexString(21));
                                                Logging.i(str4, stringBuilder5.toString());
                                                return new EncoderProperties(name, 21, true);
                                            }
                                            stringBuilder5 = new StringBuilder();
                                            stringBuilder5.append(str7);
                                            stringBuilder5.append(str2);
                                            stringBuilder5.append(str6);
                                            stringBuilder5.append(name);
                                            stringBuilder5.append(str5);
                                            stringBuilder5.append(Integer.toHexString(i6));
                                            Logging.i(str4, stringBuilder5.toString());
                                            return new EncoderProperties(name, i6, true);
                                        }
                                    }
                                }
                            } else if (z2) {
                                return new EncoderProperties(name, i, z);
                            } else {
                                return new EncoderProperties(name, 19, z);
                            }
                        }
                    } else {
                        StringBuilder stringBuilder7 = new StringBuilder();
                        stringBuilder7.append("Check min sdk version failed, ");
                        stringBuilder7.append(name);
                        Logging.e(str4, stringBuilder7.toString());
                    }
                }
            }
            i2++;
            encoderProperties = null;
            i = 2130708361;
            z = true;
        }
        return encoderProperties;
    }

    private void getEncoderProperties(int i) {
        String str = "video/hevc";
        String str2 = "video/avc";
        String str3 = "video/x-vnd.on2.vp8";
        String[] strArr = new String[]{str3, "video/x-vnd.on2.vp9", str2, str};
        this.supportCodecs = 0;
        String str4 = null;
        for (int i2 = 0; i2 < MediaCodecList.getCodecCount(); i2++) {
            MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i2);
            if (codecInfoAt.isEncoder()) {
                String str5 = str4;
                for (String str6 : codecInfoAt.getSupportedTypes()) {
                    if (str6.equals(str3)) {
                        r0.supportCodecs |= 1;
                    } else if (str6.equals(str2)) {
                        r0.supportCodecs |= 2;
                    } else if (str6.equals(str)) {
                        r0.supportCodecs |= 4;
                    }
                    if (str5 == null && str6.equals(strArr[i])) {
                        str5 = codecInfoAt.getName();
                        CodecCapabilities capabilitiesForType = codecInfoAt.getCapabilitiesForType(strArr[i]);
                        if (isA50OrHigher()) {
                            VideoCapabilities videoCapabilities = capabilitiesForType.getVideoCapabilities();
                            Range supportedWidths = videoCapabilities.getSupportedWidths();
                            Range supportedHeights = videoCapabilities.getSupportedHeights();
                            r0.maxSupportedWidth = ((Integer) supportedWidths.getUpper()).intValue();
                            r0.maxSupportedHeight = ((Integer) supportedHeights.getUpper()).intValue();
                            r0.minSupportedWidth = ((Integer) supportedWidths.getLower()).intValue();
                            r0.minSupportedHeight = ((Integer) supportedHeights.getLower()).intValue();
                            r0.widthAlignment = videoCapabilities.getWidthAlignment();
                            r0.heightAlignment = videoCapabilities.getHeightAlignment();
                            Range bitrateRange = videoCapabilities.getBitrateRange();
                            r0.maxSupportedBitrate = ((Integer) bitrateRange.getUpper()).intValue();
                            r0.minSupportedBitrate = ((Integer) bitrateRange.getLower()).intValue();
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("max supported size:");
                            stringBuilder.append(r0.maxSupportedWidth);
                            String str7 = "x";
                            stringBuilder.append(str7);
                            stringBuilder.append(r0.maxSupportedHeight);
                            stringBuilder.append(" min supported size:");
                            stringBuilder.append(r0.minSupportedWidth);
                            stringBuilder.append(str7);
                            stringBuilder.append(r0.minSupportedHeight);
                            stringBuilder.append(" align size: ");
                            stringBuilder.append(r0.widthAlignment);
                            stringBuilder.append(str7);
                            stringBuilder.append(r0.heightAlignment);
                            stringBuilder.append(" bitrate range: ");
                            stringBuilder.append(r0.maxSupportedBitrate);
                            stringBuilder.append(" -> ");
                            stringBuilder.append(r0.minSupportedBitrate);
                            Logging.i(TAG, stringBuilder.toString());
                        }
                    }
                }
                str4 = str5;
            }
        }
        r0.SDKVer = VERSION.SDK_INT;
        r0.deviceModel = Build.MODEL;
        r0.cpuModel = Build.HARDWARE;
    }

    public static void printStackTrace() {
        MediaCodecVideoEncoder mediaCodecVideoEncoder = runningInstance;
        if (mediaCodecVideoEncoder != null) {
            Thread thread = mediaCodecVideoEncoder.mediaCodecThread;
            if (thread != null) {
                StackTraceElement[] stackTrace = thread.getStackTrace();
                if (stackTrace.length > 0) {
                    String str = TAG;
                    Logging.d(str, "MediaCodecVideoEncoder stacks trace:");
                    for (StackTraceElement stackTraceElement : stackTrace) {
                        Logging.d(str, stackTraceElement.toString());
                    }
                }
            }
        }
    }

    static MediaCodec createByCodecName(String str) {
        try {
            return MediaCodec.createByCodecName(str);
        } catch (String str2) {
            Logging.e(TAG, "create media encoder failed, ", str2);
            return null;
        }
    }

    void nativeCreate(long j) {
        this.nativeHandle = j;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("nativeCreate handle: ");
        stringBuilder.append(j);
        Logging.i(TAG, stringBuilder.toString());
    }

    void nativeDestroy() {
        Logging.i(TAG, "nativeDestroy");
        HandlerThread handlerThread = this.asyncHandlerThread;
        if (handlerThread != null) {
            handlerThread.quit();
            this.asyncHandlerThread = null;
        }
        this.asyncEncoderHandler = null;
        this.nativeHandle = 0;
    }

    private boolean isOnAsyncHandlerThread() {
        HandlerThread handlerThread = this.asyncHandlerThread;
        return handlerThread != null && handlerThread.getId() == Thread.currentThread().getId();
    }

    boolean initEncoder(final InitParameters initParameters) {
        this.useAsyncMode = initParameters.useAsyncMode;
        if (this.useAsyncMode) {
            if (this.asyncHandlerThread == null) {
                this.asyncHandlerThread = new HandlerThread("encoderAsyncHandler");
                this.asyncHandlerThread.start();
            }
            this.asyncEncoderHandler = new Handler(this.asyncHandlerThread.getLooper());
            this.asyncEncoderHandler.post(new Runnable() {
                public void run() {
                    Logging.i(MediaCodecVideoEncoder.TAG, "Init encoder start, in async thread");
                    boolean access$000 = MediaCodecVideoEncoder.this.initEncoderWithRetryIfNeeded(initParameters);
                    MediaCodecVideoEncoder mediaCodecVideoEncoder = MediaCodecVideoEncoder.this;
                    mediaCodecVideoEncoder.onAsyncInitEncoderResult(mediaCodecVideoEncoder.nativeHandle, access$000);
                }
            });
            return true;
        }
        Logging.i(TAG, "Init encoder start, in caller thread");
        return initEncoderWithRetryIfNeeded(initParameters);
    }

    private boolean initEncoderWithRetryIfNeeded(InitParameters initParameters) {
        boolean initEncoderTask = initEncoderTask(initParameters);
        String str = TAG;
        if (!initEncoderTask && initParameters.fallbackToBaselineProfile) {
            initParameters.profile = 66;
            Logging.w(str, "Init encoder: retry with baseline profile");
            initEncoderTask = initEncoderTask(initParameters);
        }
        initParameters = new StringBuilder();
        initParameters.append("Init encoder done: ");
        initParameters.append(initEncoderTask ? "success" : e.a);
        Logging.i(str, initParameters.toString());
        return initEncoderTask;
    }

    private boolean initEncoderTask(InitParameters initParameters) {
        boolean z = this.isInitialized;
        String str = TAG;
        if (z) {
            Logging.w(str, "already initialized!");
            return true;
        }
        try {
            if (createEncoder(initParameters)) {
                initEglForEncoderIfNeeded(initParameters);
                this.mediaCodec.start();
                if (this.useAsyncMode == null) {
                    this.outputBuffers = this.mediaCodec.getOutputBuffers();
                    initParameters = new StringBuilder();
                    initParameters.append("Output buffers: ");
                    initParameters.append(this.outputBuffers.length);
                    Logging.d(str, initParameters.toString());
                }
                this.isInitialized = true;
                return true;
            }
            Logging.e(str, "failed to create hardware encoder!!");
            return false;
        } catch (InitParameters initParameters2) {
            Logging.e(str, "failed to create hardware encoder,", initParameters2);
            try {
                release();
            } catch (InitParameters initParameters22) {
                Logging.e(str, "failed to release hardware encoder,", initParameters22);
            }
            return false;
        }
    }

    @SuppressLint({"NewApi"})
    private boolean createEncoder(InitParameters initParameters) throws RuntimeException {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Java initEncode: ");
        stringBuilder.append(initParameters.toString());
        String stringBuilder2 = stringBuilder.toString();
        String str = TAG;
        Logging.i(str, stringBuilder2);
        this.width = initParameters.width;
        this.height = initParameters.height;
        if (this.width >= this.minSupportedWidth) {
            if (this.height >= this.minSupportedHeight) {
                if (this.mediaCodecThread == null) {
                    EncoderProperties findHwEncoder;
                    if (initParameters.fps < 1) {
                        initParameters.fps = 1;
                    }
                    if (initParameters.keyInterval < 1) {
                        initParameters.keyInterval = 1;
                    }
                    this.lastSetFps = initParameters.fps;
                    this.keyFrameIntervalInMsec = initParameters.keyInterval * 1000;
                    this.lastKeyFrameTimeMs = 0;
                    this.lastResetForQcomTimeMs = SystemClock.elapsedRealtime();
                    this.type = VideoCodecType.values()[initParameters.codec];
                    VideoCodecType videoCodecType = this.type;
                    String str2 = "video/hevc";
                    String str3 = "video/avc";
                    String str4 = "video/x-vnd.on2.vp9";
                    String str5 = "video/x-vnd.on2.vp8";
                    if (videoCodecType == VideoCodecType.VIDEO_CODEC_VP8) {
                        findHwEncoder = findHwEncoder(str5, supportedVp8HwCodecPrefixes, initParameters.useSurface() ? supportedSurfaceColorList : supportedColorList);
                        str2 = str5;
                    } else if (videoCodecType == VideoCodecType.VIDEO_CODEC_VP9) {
                        findHwEncoder = findHwEncoder(str4, supportedH264HwCodecPrefixes, initParameters.useSurface() ? supportedSurfaceColorList : supportedColorList);
                        str2 = str4;
                    } else if (videoCodecType == VideoCodecType.VIDEO_CODEC_H264) {
                        findHwEncoder = findHwEncoder(str3, supportedH264HwCodecPrefixes, initParameters.useSurface() ? supportedSurfaceColorList : supportedColorList);
                        str2 = str3;
                    } else if (videoCodecType == VideoCodecType.VIDEO_CODEC_H265) {
                        findHwEncoder = findHwEncoder(str2, supportedH265HwCodecPrefixes, initParameters.useSurface() ? supportedSurfaceColorList : supportedColorList);
                    } else {
                        findHwEncoder = null;
                        str2 = findHwEncoder;
                    }
                    if (findHwEncoder != null) {
                        String str6;
                        StringBuilder stringBuilder3;
                        runningInstance = this;
                        this.chipProperties = getChipProperties(findHwEncoder.codecName, initParameters.fps);
                        if (this.settingBitrateAdjustmentType > 0) {
                            this.chipProperties.bitrateAdjustmentType = BitrateAdjustmentType.values()[this.settingBitrateAdjustmentType];
                        }
                        int i = this.settingBitrateBaseFPS;
                        if (i > 0) {
                            ChipProperties chipProperties = this.chipProperties;
                            chipProperties.baseFrameRate = i;
                            chipProperties.initFrameRate = i;
                        }
                        this.converted_bps = convertBitRate(initParameters.bitrateKbps, initParameters.fps);
                        this.mediaCodecThread = Thread.currentThread();
                        MediaFormat createVideoFormat = MediaFormat.createVideoFormat(str2, this.width, this.height);
                        if ((this.settingHighProfile > 0 || VERSION.SDK_INT >= this.chipProperties.highProfileMinSdkVersion) && initParameters.profile == 100) {
                            Logging.i(str, "Set high profile and level");
                            VideoCodecType videoCodecType2 = this.type;
                            str5 = "level";
                            str6 = "profile";
                            if (videoCodecType2 == VideoCodecType.VIDEO_CODEC_H264) {
                                createVideoFormat.setInteger(str6, 8);
                                createVideoFormat.setInteger(str5, 512);
                            } else if (videoCodecType2 == VideoCodecType.VIDEO_CODEC_H265) {
                                createVideoFormat.setInteger(str6, 1);
                                createVideoFormat.setInteger(str5, 256);
                            }
                            this.profile = 100;
                        } else {
                            this.profile = 66;
                        }
                        createVideoFormat.setInteger("bitrate", this.converted_bps);
                        int i2 = this.settingBitrateMode;
                        if (i2 > 0) {
                            this.bitrateMode = i2;
                        } else {
                            if (!findHwEncoder.codecName.startsWith("OMX.rk.")) {
                                if (this.type != VideoCodecType.VIDEO_CODEC_H265) {
                                    if (!this.qcomExceptionModel) {
                                        this.bitrateMode = 1;
                                    }
                                }
                            }
                            this.bitrateMode = 2;
                        }
                        createVideoFormat.setInteger("bitrate-mode", this.bitrateMode);
                        createVideoFormat.setInteger("color-format", findHwEncoder.colorFormat);
                        ChipProperties chipProperties2 = this.chipProperties;
                        str6 = "frame-rate";
                        if (chipProperties2.bitrateAdjustmentType == BitrateAdjustmentType.NO_ADJUSTMENT) {
                            createVideoFormat.setInteger(str6, initParameters.init_fps);
                        } else {
                            createVideoFormat.setInteger(str6, chipProperties2.initFrameRate);
                        }
                        if (Arrays.asList(INTERVAL_HW_EXCEPTION_MODELS).contains(Build.MODEL) && initParameters.keyInterval >= 100) {
                            stringBuilder3 = new StringBuilder();
                            stringBuilder3.append("keyInterval: ");
                            stringBuilder3.append(initParameters.keyInterval);
                            Logging.i(str, stringBuilder3.toString());
                            stringBuilder3 = new StringBuilder();
                            stringBuilder3.append("Model: ");
                            stringBuilder3.append(Build.MODEL);
                            stringBuilder3.append(" ,need to modify interval.");
                            Logging.i(str, stringBuilder3.toString());
                            initParameters.keyInterval = 10;
                        }
                        str4 = "i-frame-interval";
                        if (this.chipProperties.bitrateAdjustmentType == BitrateAdjustmentType.ACTUAL_FRAMERATE_ADJUSTMENT) {
                            createVideoFormat.setInteger(str4, initParameters.keyInterval);
                        } else {
                            createVideoFormat.setInteger(str4, initParameters.keyInterval + 1);
                        }
                        stringBuilder3 = new StringBuilder();
                        stringBuilder3.append("  Format: ");
                        stringBuilder3.append(createVideoFormat);
                        Logging.d(str, stringBuilder3.toString());
                        this.mediaCodec = createByCodecName(findHwEncoder.codecName);
                        if (this.mediaCodec != null) {
                            if (this.useAsyncMode) {
                                this.asyncEncoderCallback = new MediaCodecEncoderCallback();
                                this.mediaCodec.setCallback(this.asyncEncoderCallback, new Handler(this.asyncHandlerThread.getLooper()));
                            }
                            this.mediaCodec.configure(createVideoFormat, null, null, 1);
                            this.codecName = findHwEncoder.codecName;
                            StringBuilder stringBuilder4 = new StringBuilder();
                            stringBuilder4.append("codecName: ");
                            stringBuilder4.append(this.codecName);
                            Logging.i(str, stringBuilder4.toString());
                            this.colorFormat = findHwEncoder.colorFormat;
                            if (initParameters.useSurface() != null) {
                                this.memoryType = 11;
                            } else {
                                this.memoryType = 0;
                            }
                            this.bitrateAdjustmentType = this.chipProperties.bitrateAdjustmentType.ordinal();
                            return true;
                        }
                        throw new RuntimeException("Can not create media encoder");
                    }
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("Can not find HW encoder for ");
                    stringBuilder.append(this.type);
                    throw new RuntimeException(stringBuilder.toString());
                }
                throw new RuntimeException("Forgot to release()?");
            }
        }
        initParameters = new StringBuilder();
        initParameters.append("Not supported size:");
        initParameters.append(this.width);
        initParameters.append("x");
        initParameters.append(this.height);
        Logging.w(str, initParameters.toString());
        return false;
    }

    private void initEglForEncoderIfNeeded(InitParameters initParameters) {
        if (initParameters.useSurface()) {
            android.opengl.EGLContext eGLContext = initParameters.sharedEgl14Context;
            if (eGLContext != null) {
                this.eglBase = new EglBase14(new Context(eGLContext), EglBase.CONFIG_RECORDABLE);
            } else {
                initParameters = initParameters.sharedEgl10Context;
                if (initParameters != null) {
                    this.eglBase = new EglBase10(new EglBase10.Context(initParameters), EglBase.CONFIG_RECORDABLE);
                }
            }
            if (this.eglBase != null) {
                this.inputSurface = this.mediaCodec.createInputSurface();
                this.eglBase.createSurface(this.inputSurface);
                this.drawer = new GlRectDrawer();
            }
        }
    }

    @Deprecated
    ByteBuffer[] getInputBuffers() {
        ByteBuffer[] inputBuffers = this.mediaCodec.getInputBuffers();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Input buffers: ");
        stringBuilder.append(inputBuffers.length);
        Logging.d(TAG, stringBuilder.toString());
        return inputBuffers;
    }

    int getOutputFrameRotation() {
        return this.outputFrameRotation;
    }

    boolean encodeBuffer(boolean z, int i, int i2, int i3, long j) {
        boolean z2 = this.useAsyncMode;
        String str = TAG;
        if (z2 && !isOnAsyncHandlerThread()) {
            Handler handler = r9.asyncEncoderHandler;
            if (handler == null) {
                Logging.e(str, "encodeBuffer: null async handler, not initialized?");
                return false;
            }
            final boolean z3 = z;
            final int i4 = i;
            final int i5 = i2;
            final int i6 = i3;
            final long j2 = j;
            handler.post(new Runnable() {
                public void run() {
                    if (!MediaCodecVideoEncoder.this.encodeBuffer(z3, i4, i5, i6, j2)) {
                        MediaCodecVideoEncoder mediaCodecVideoEncoder = MediaCodecVideoEncoder.this;
                        mediaCodecVideoEncoder.onAsyncEncodeFrameResult(mediaCodecVideoEncoder.nativeHandle, false, null);
                    }
                }
            });
            return true;
        } else if (r9.isInitialized) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (r9.lastKeyFrameTimeMs == 0) {
                r9.lastKeyFrameTimeMs = elapsedRealtime;
            }
            r9.outputFrameRotation = i3;
            if (!z) {
                try {
                    if (r9.chipProperties.bitrateAdjustmentType != BitrateAdjustmentType.ACTUAL_FRAMERATE_ADJUSTMENT && elapsedRealtime - r9.lastKeyFrameTimeMs >= ((long) r9.keyFrameIntervalInMsec)) {
                    }
                    r9.mediaCodec.queueInputBuffer(i, 0, i2, j, 0);
                    return true;
                } catch (Throwable e) {
                    Logging.e(str, "encodeBuffer failed", e);
                    return false;
                }
            }
            if (z) {
                Logging.i(str, "Sync frame request");
            }
            Bundle bundle = new Bundle();
            bundle.putInt("request-sync", 0);
            r9.mediaCodec.setParameters(bundle);
            r9.lastKeyFrameTimeMs = elapsedRealtime;
            r9.mediaCodec.queueInputBuffer(i, 0, i2, j, 0);
            return true;
        } else {
            Logging.e(str, "encodeBuffer: encoder is not initialized!");
            return false;
        }
    }

    boolean encodeTexture(boolean z, int i, int i2, float[] fArr, int i3, int i4, int i5, int i6, int i7, long j) {
        int i8 = i7;
        String str = "x";
        boolean z2 = this.useAsyncMode;
        String str2 = TAG;
        final int i9;
        if (z2 && !isOnAsyncHandlerThread()) {
            Handler handler = r14.asyncEncoderHandler;
            if (handler == null) {
                Logging.e(str2, "encodeTexture: null async handler, not initialized?");
                return false;
            }
            final boolean z3 = z;
            final int i10 = i;
            i9 = i2;
            final float[] fArr2 = fArr;
            final int i11 = i3;
            final int i12 = i4;
            final int i13 = i5;
            final int i14 = i6;
            final int i15 = i7;
            Handler handler2 = handler;
            AnonymousClass3 anonymousClass3 = r1;
            final long j2 = j;
            AnonymousClass3 anonymousClass32 = new Runnable() {
                public void run() {
                    if (!MediaCodecVideoEncoder.this.encodeTexture(z3, i10, i9, fArr2, i11, i12, i13, i14, i15, j2)) {
                        MediaCodecVideoEncoder mediaCodecVideoEncoder = MediaCodecVideoEncoder.this;
                        mediaCodecVideoEncoder.onAsyncEncodeFrameResult(mediaCodecVideoEncoder.nativeHandle, false, null);
                    }
                }
            };
            handler2.post(anonymousClass3);
            return true;
        } else if (r14.isInitialized) {
            StringBuilder stringBuilder;
            int i16;
            int i17;
            int i18;
            Matrix convertMatrixToAndroidGraphicsMatrix;
            float[] convertMatrixFromAndroidGraphicsMatrix;
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (r14.lastKeyFrameTimeMs == 0) {
                r14.lastKeyFrameTimeMs = elapsedRealtime;
            }
            if (!z) {
                try {
                    if (r14.chipProperties.bitrateAdjustmentType != BitrateAdjustmentType.ACTUAL_FRAMERATE_ADJUSTMENT && elapsedRealtime - r14.lastKeyFrameTimeMs >= ((long) r14.keyFrameIntervalInMsec)) {
                    }
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("enter encodeTexture:");
                    i9 = i3;
                    stringBuilder.append(i9);
                    stringBuilder.append(str);
                    i16 = i4;
                    stringBuilder.append(i16);
                    stringBuilder.append("->");
                    stringBuilder.append(r14.width);
                    stringBuilder.append(str);
                    stringBuilder.append(r14.height);
                    Logging.d(str2, stringBuilder.toString());
                    r14.eglBase.makeCurrent();
                    GLES20.glClear(16384);
                    if (i8 != 90) {
                        if (i8 == 270) {
                            i17 = i9;
                            i18 = i16;
                            r14.rotateMatrix.reset();
                            r14.rotateMatrix.preTranslate(0.5f, 0.5f);
                            r14.rotateMatrix.preRotate((float) i8);
                            r14.rotateMatrix.preTranslate(-0.5f, -0.5f);
                            convertMatrixToAndroidGraphicsMatrix = RendererCommon.convertMatrixToAndroidGraphicsMatrix(fArr);
                            convertMatrixToAndroidGraphicsMatrix.preConcat(r14.rotateMatrix);
                            convertMatrixFromAndroidGraphicsMatrix = RendererCommon.convertMatrixFromAndroidGraphicsMatrix(convertMatrixToAndroidGraphicsMatrix);
                            if (i2 != 10) {
                                r14.memoryType = 10;
                                r14.drawer.drawRgb(i, convertMatrixFromAndroidGraphicsMatrix, i17, i18, 0, 0, r14.width, r14.height, i5, i6);
                            } else {
                                r14.memoryType = 11;
                                r14.drawer.drawOes(i, convertMatrixFromAndroidGraphicsMatrix, i17, i18, 0, 0, r14.width, r14.height, i5, i6);
                            }
                            r14.outputFrameRotation = 0;
                            r14.eglBase.swapBuffers();
                            r14.eglBase.detachCurrent();
                            return true;
                        }
                    }
                    i18 = i9;
                    i17 = i16;
                    r14.rotateMatrix.reset();
                    r14.rotateMatrix.preTranslate(0.5f, 0.5f);
                    r14.rotateMatrix.preRotate((float) i8);
                    r14.rotateMatrix.preTranslate(-0.5f, -0.5f);
                    convertMatrixToAndroidGraphicsMatrix = RendererCommon.convertMatrixToAndroidGraphicsMatrix(fArr);
                    convertMatrixToAndroidGraphicsMatrix.preConcat(r14.rotateMatrix);
                    convertMatrixFromAndroidGraphicsMatrix = RendererCommon.convertMatrixFromAndroidGraphicsMatrix(convertMatrixToAndroidGraphicsMatrix);
                    if (i2 != 10) {
                        r14.memoryType = 11;
                        r14.drawer.drawOes(i, convertMatrixFromAndroidGraphicsMatrix, i17, i18, 0, 0, r14.width, r14.height, i5, i6);
                    } else {
                        r14.memoryType = 10;
                        r14.drawer.drawRgb(i, convertMatrixFromAndroidGraphicsMatrix, i17, i18, 0, 0, r14.width, r14.height, i5, i6);
                    }
                    r14.outputFrameRotation = 0;
                    r14.eglBase.swapBuffers();
                    r14.eglBase.detachCurrent();
                    return true;
                } catch (Throwable e) {
                    Logging.e(str2, "encodeTexture failed", e);
                    return false;
                }
            }
            if (z) {
                Logging.i(str2, "Sync frame request");
            }
            Bundle bundle = new Bundle();
            bundle.putInt("request-sync", 0);
            r14.mediaCodec.setParameters(bundle);
            r14.lastKeyFrameTimeMs = elapsedRealtime;
            stringBuilder = new StringBuilder();
            stringBuilder.append("enter encodeTexture:");
            i9 = i3;
            stringBuilder.append(i9);
            stringBuilder.append(str);
            i16 = i4;
            stringBuilder.append(i16);
            stringBuilder.append("->");
            stringBuilder.append(r14.width);
            stringBuilder.append(str);
            stringBuilder.append(r14.height);
            Logging.d(str2, stringBuilder.toString());
            r14.eglBase.makeCurrent();
            GLES20.glClear(16384);
            if (i8 != 90) {
                if (i8 == 270) {
                    i17 = i9;
                    i18 = i16;
                    r14.rotateMatrix.reset();
                    r14.rotateMatrix.preTranslate(0.5f, 0.5f);
                    r14.rotateMatrix.preRotate((float) i8);
                    r14.rotateMatrix.preTranslate(-0.5f, -0.5f);
                    convertMatrixToAndroidGraphicsMatrix = RendererCommon.convertMatrixToAndroidGraphicsMatrix(fArr);
                    convertMatrixToAndroidGraphicsMatrix.preConcat(r14.rotateMatrix);
                    convertMatrixFromAndroidGraphicsMatrix = RendererCommon.convertMatrixFromAndroidGraphicsMatrix(convertMatrixToAndroidGraphicsMatrix);
                    if (i2 != 10) {
                        r14.memoryType = 10;
                        r14.drawer.drawRgb(i, convertMatrixFromAndroidGraphicsMatrix, i17, i18, 0, 0, r14.width, r14.height, i5, i6);
                    } else {
                        r14.memoryType = 11;
                        r14.drawer.drawOes(i, convertMatrixFromAndroidGraphicsMatrix, i17, i18, 0, 0, r14.width, r14.height, i5, i6);
                    }
                    r14.outputFrameRotation = 0;
                    r14.eglBase.swapBuffers();
                    r14.eglBase.detachCurrent();
                    return true;
                }
            }
            i18 = i9;
            i17 = i16;
            r14.rotateMatrix.reset();
            r14.rotateMatrix.preTranslate(0.5f, 0.5f);
            r14.rotateMatrix.preRotate((float) i8);
            r14.rotateMatrix.preTranslate(-0.5f, -0.5f);
            convertMatrixToAndroidGraphicsMatrix = RendererCommon.convertMatrixToAndroidGraphicsMatrix(fArr);
            convertMatrixToAndroidGraphicsMatrix.preConcat(r14.rotateMatrix);
            convertMatrixFromAndroidGraphicsMatrix = RendererCommon.convertMatrixFromAndroidGraphicsMatrix(convertMatrixToAndroidGraphicsMatrix);
            if (i2 != 10) {
                r14.memoryType = 11;
                r14.drawer.drawOes(i, convertMatrixFromAndroidGraphicsMatrix, i17, i18, 0, 0, r14.width, r14.height, i5, i6);
            } else {
                r14.memoryType = 10;
                r14.drawer.drawRgb(i, convertMatrixFromAndroidGraphicsMatrix, i17, i18, 0, 0, r14.width, r14.height, i5, i6);
            }
            r14.outputFrameRotation = 0;
            r14.eglBase.swapBuffers();
            r14.eglBase.detachCurrent();
            return true;
        } else {
            Logging.e(str2, "encodeTexture: encoder is not initialized!");
            return false;
        }
    }

    void release() {
        Logging.i(TAG, "Java releaseEncoder");
        if (this.useAsyncMode) {
            synchronized (this.inputBufferLock) {
                this.availableInputIndexes.clear();
                if (this.asyncEncoderCallback != null) {
                    this.asyncEncoderCallback.stale = true;
                }
            }
            Handler handler = this.asyncEncoderHandler;
            if (handler == null) {
                Logging.e(TAG, "release: null async handler, not initialized?");
                return;
            }
            handler.post(new Runnable() {
                public void run() {
                    MediaCodecVideoEncoder.this.releaseEncoderTask();
                }
            });
        } else {
            releaseEncoderTask();
        }
    }

    private void releaseEncoderTask() {
        boolean z = this.isInitialized;
        String str = TAG;
        if (z) {
            Object obj;
            final AnonymousClass1CaughtException anonymousClass1CaughtException = new Object() {
                Exception e;
            };
            if (this.mediaCodec != null) {
                final CountDownLatch countDownLatch = new CountDownLatch(1);
                new Thread(new Runnable() {
                    public void run() {
                        String str = MediaCodecVideoEncoder.TAG;
                        Logging.i(str, "Java releaseEncoder on release thread");
                        try {
                            MediaCodecVideoEncoder.this.mediaCodec.stop();
                        } catch (Throwable e) {
                            Logging.e(str, "Media encoder stop failed", e);
                        }
                        try {
                            MediaCodecVideoEncoder.this.mediaCodec.release();
                        } catch (Throwable e2) {
                            Logging.e(str, "Media encoder release failed", e2);
                            anonymousClass1CaughtException.e = e2;
                        }
                        Logging.i(str, "Java releaseEncoder on release thread done");
                        countDownLatch.countDown();
                    }
                }).start();
                if (ThreadUtils.awaitUninterruptibly(countDownLatch, 3000)) {
                    obj = null;
                } else {
                    Logging.e(str, "Media encoder release timeout");
                    obj = 1;
                }
                this.mediaCodec = null;
            } else {
                obj = null;
            }
            this.mediaCodecThread = null;
            this.isInitialized = false;
            GlRectDrawer glRectDrawer = this.drawer;
            if (glRectDrawer != null) {
                glRectDrawer.release();
                this.drawer = null;
            }
            EglBase eglBase = this.eglBase;
            if (eglBase != null) {
                eglBase.release();
                this.eglBase = null;
            }
            Surface surface = this.inputSurface;
            if (surface != null) {
                surface.release();
                this.inputSurface = null;
            }
            runningInstance = null;
            if (obj != null) {
                codecErrors++;
                if (errorCallback != null) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Invoke codec error callback. Errors: ");
                    stringBuilder.append(codecErrors);
                    Logging.e(str, stringBuilder.toString());
                    errorCallback.onMediaCodecVideoEncoderCriticalError(codecErrors);
                }
                throw new RuntimeException("Media encoder release timeout.");
            }
            Throwable th = anonymousClass1CaughtException.e;
            if (th == null) {
                Logging.i(str, "Java releaseEncoder done");
                return;
            }
            RuntimeException runtimeException = new RuntimeException(th);
            runtimeException.setStackTrace(ThreadUtils.concatStackTraces(anonymousClass1CaughtException.e.getStackTrace(), runtimeException.getStackTrace()));
            throw runtimeException;
        }
        Logging.e(str, "releaseEncoderTask: encoder is not initialized!");
    }

    private static boolean checkMinSDKVersion(String str, boolean z) {
        boolean z2 = true;
        if (z) {
            if (VERSION.SDK_INT < 19) {
                z2 = false;
            }
            return z2;
        } else if (str.startsWith("OMX.qcom.")) {
            if (VERSION.SDK_INT < 19) {
                z2 = false;
            }
            return z2;
        } else if (str.startsWith("OMX.MTK.")) {
            if (VERSION.SDK_INT < 21) {
                z2 = false;
            }
            return z2;
        } else if (str.startsWith("OMX.Exynos.")) {
            if (VERSION.SDK_INT < 21) {
                z2 = false;
            }
            return z2;
        } else if (str.startsWith("OMX.IMG.TOPAZ.")) {
            if (VERSION.SDK_INT < 21) {
                z2 = false;
            }
            return z2;
        } else if (str.startsWith("OMX.k3.") != null) {
            if (VERSION.SDK_INT < 21) {
                z2 = false;
            }
            return z2;
        } else {
            if (VERSION.SDK_INT < 21) {
                z2 = false;
            }
            return z2;
        }
    }

    private ChipProperties getChipProperties(String str, int i) {
        boolean startsWith = str.startsWith("OMX.qcom.");
        String str2 = TAG;
        if (startsWith) {
            if (Arrays.asList(H264_HW_QCOM_EXCEPTION_MODELS).contains(Build.MODEL.toLowerCase())) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Qcom Exception Model: ");
                stringBuilder.append(Build.MODEL);
                Logging.w(str2, stringBuilder.toString());
                this.qcomExceptionModel = true;
                return new ChipProperties(str, BitrateAdjustmentType.NO_ADJUSTMENT, true, i, i, 21);
            }
            this.qcomExceptionModel = false;
            return new ChipProperties(str, BitrateAdjustmentType.NO_ADJUSTMENT, false, i, i, 21);
        } else if (str.startsWith("OMX.MTK.")) {
            String str3 = Build.HARDWARE;
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("MTK hardware: ");
            stringBuilder2.append(str3);
            Logging.i(str2, stringBuilder2.toString());
            if (!str3.equalsIgnoreCase("mt6763")) {
                if (!str3.equalsIgnoreCase("mt6763t")) {
                    if (Arrays.asList(MTK_NO_ADJUSTMENT_MODELS).contains(Build.MODEL)) {
                        return new ChipProperties(str, BitrateAdjustmentType.NO_ADJUSTMENT, false, i, i, 21);
                    } else if (str3.equalsIgnoreCase("mt6735")) {
                        return new ChipProperties(str, BitrateAdjustmentType.ACTUAL_FRAMERATE_ADJUSTMENT, false, i, i, Integer.MAX_VALUE);
                    } else {
                        return new ChipProperties(str, BitrateAdjustmentType.ACTUAL_FRAMERATE_ADJUSTMENT, false, i, i, 21);
                    }
                }
            }
            return new ChipProperties(str, BitrateAdjustmentType.NO_ADJUSTMENT, false, i, i, 21);
        } else if (str.startsWith("OMX.Exynos.")) {
            if (Build.MODEL.equalsIgnoreCase("MX4 Pro")) {
                return new ChipProperties(str, BitrateAdjustmentType.ACTUAL_FRAMERATE_ADJUSTMENT, false, i, i, Integer.MAX_VALUE);
            } else if (Build.MANUFACTURER.equalsIgnoreCase("vivo") && Build.MODEL.equalsIgnoreCase("V1938CT")) {
                return new ChipProperties(str, BitrateAdjustmentType.ACTUAL_FRAMERATE_ADJUSTMENT, false, i, i, 21);
            } else if (this.settingCodecParameterForExynos <= 0 || VERSION.SDK_INT <= 28) {
                return new ChipProperties(str, BitrateAdjustmentType.FRAMERATE_ADJUSTMENT, false, 30, 30, 21);
            } else {
                return new ChipProperties(str, BitrateAdjustmentType.ACTUAL_FRAMERATE_ADJUSTMENT, false, i, i, 21);
            }
        } else if (str.startsWith("OMX.IMG.TOPAZ.")) {
            if (Build.HARDWARE.equalsIgnoreCase("hi6250")) {
                return new ChipProperties(str, BitrateAdjustmentType.ACTUAL_FRAMERATE_ADJUSTMENT, false, i, i, Integer.MAX_VALUE);
            }
            return new ChipProperties(str, BitrateAdjustmentType.FRAMERATE_ADJUSTMENT, false, 30, 30, Integer.MAX_VALUE);
        } else if (str.startsWith("OMX.hisi.")) {
            return new ChipProperties(str, BitrateAdjustmentType.ACTUAL_FRAMERATE_ADJUSTMENT, false, i, i, Integer.MAX_VALUE);
        } else if (str.startsWith("OMX.k3.")) {
            return new ChipProperties(str, BitrateAdjustmentType.FRAMERATE_ADJUSTMENT, false, 30, 30, 21);
        } else if (str.startsWith("OMX.amlogic.")) {
            Logging.i(str2, "getChipProperties for amlogic");
            return new ChipProperties(str, BitrateAdjustmentType.FRAMERATE_ADJUSTMENT, false, 30, 30, Integer.MAX_VALUE);
        } else if (str.startsWith("OMX.rk.")) {
            return new ChipProperties(str, BitrateAdjustmentType.FRAMERATE_ADJUSTMENT, false, 30, 30, Integer.MAX_VALUE);
        } else {
            Logging.i(str2, "getChipProperties from unsupported chip list");
            return new ChipProperties(str, BitrateAdjustmentType.NO_ADJUSTMENT, false, i, i, 23);
        }
    }

    private int convertBitRate(int i, int i2) {
        ChipProperties chipProperties = this.chipProperties;
        if (chipProperties.bitrateAdjustmentType == BitrateAdjustmentType.FRAMERATE_ADJUSTMENT) {
            i = (i * chipProperties.baseFrameRate) / i2;
        }
        i2 = this.settingBitrateFactor;
        if (i2 <= 0) {
            if (this.chipProperties.chipName.startsWith("OMX.rk.") == 0) {
                if (this.type != VideoCodecType.VIDEO_CODEC_H265) {
                    i2 = this.chipProperties.chipName.startsWith("OMX.qcom.") != 0 ? KBPS_TO_BPS_FACTOR_QCOM : 900;
                }
            }
            i2 = 1000;
        }
        return i2 * i;
    }

    private int setRates(final int i, final int i2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Bwe setRates: ");
        stringBuilder.append(i);
        stringBuilder.append(" Kbps");
        String stringBuilder2 = stringBuilder.toString();
        String str = TAG;
        Logging.d(str, stringBuilder2);
        if (this.useAsyncMode && !isOnAsyncHandlerThread()) {
            Handler handler = this.asyncEncoderHandler;
            if (handler == null) {
                Logging.e(str, "setRates: null async handler, not initialized?");
                return 0;
            }
            handler.post(new Runnable() {
                public void run() {
                    int access$700 = MediaCodecVideoEncoder.this.setRates(i, i2);
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("setRates async, ret: ");
                    stringBuilder.append(access$700);
                    Logging.i(MediaCodecVideoEncoder.TAG, stringBuilder.toString());
                    MediaCodecVideoEncoder mediaCodecVideoEncoder = MediaCodecVideoEncoder.this;
                    mediaCodecVideoEncoder.onAsyncSetRatesResult(mediaCodecVideoEncoder.nativeHandle, access$700);
                }
            });
            return 1;
        } else if (this.isInitialized) {
            Object obj = (i2 <= 0 || i2 == this.lastSetFps) ? null : 1;
            if (i2 <= 0) {
                i2 = this.lastSetFps;
            }
            this.lastSetFps = i2;
            i = convertBitRate(i, this.lastSetFps);
            if (obj != null) {
                try {
                    if (this.settingAdjustmentReset > 0 || this.chipProperties.bitrateAdjustmentType == BitrateAdjustmentType.ACTUAL_FRAMERATE_ADJUSTMENT) {
                        this.converted_bps = i;
                        return 0;
                    }
                } catch (int i3) {
                    Logging.e(str, "setRates failed", i3);
                    return 0;
                }
            }
            stringBuilder2 = " fps";
            String str2 = " bps(converted) ";
            String str3 = "video-bitrate";
            if (i3 > this.converted_bps) {
                this.converted_bps = i3;
                i3 = new Bundle();
                i3.putInt(str3, this.converted_bps);
                this.mediaCodec.setParameters(i3);
                i3 = new StringBuilder();
                i3.append("setRates up to : ");
                i3.append(this.converted_bps);
                i3.append(str2);
                i3.append(this.lastSetFps);
                i3.append(stringBuilder2);
                Logging.i(str, i3.toString());
                return 1;
            }
            if (this.chipProperties.chipName.startsWith("OMX.qcom.") != 0) {
                if (this.qcomExceptionModel == 0) {
                    if (this.converted_bps <= 200000) {
                        i2 = 15000;
                    }
                }
                i2 = 25000;
            } else {
                i2 = 0;
            }
            if (i3 < this.converted_bps - i2) {
                this.converted_bps = i3;
                if (this.chipProperties.isNeedResetWhenDownBps != 0) {
                    i3 = SystemClock.elapsedRealtime();
                    if (i3 - this.lastResetForQcomTimeMs < 2000) {
                        return 2;
                    }
                    this.lastResetForQcomTimeMs = i3;
                    return 0;
                }
                i3 = new Bundle();
                i3.putInt(str3, this.converted_bps);
                this.mediaCodec.setParameters(i3);
                i3 = new StringBuilder();
                i3.append("setRates down to : ");
                i3.append(this.converted_bps);
                i3.append(str2);
                i3.append(this.lastSetFps);
                i3.append(stringBuilder2);
                Logging.i(str, i3.toString());
            }
            return 1;
        } else {
            Logging.e(str, "setRates: encoder is not initialized!");
            return 0;
        }
    }

    @TargetApi(21)
    InputBufferInfo dequeueInputBufferAvailable() {
        InputBufferInfo inputBufferInfo;
        synchronized (this.inputBufferLock) {
            Iterator it = this.availableInputIndexes.iterator();
            if (it.hasNext()) {
                try {
                    int intValue = ((Integer) it.next()).intValue();
                    it.remove();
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
    int dequeueInputBuffer() {
        try {
            return this.mediaCodec.dequeueInputBuffer(0);
        } catch (Throwable e) {
            Logging.e(TAG, "dequeueIntputBuffer failed", e);
            return -2;
        }
    }

    @Deprecated
    OutputBufferInfo dequeueOutputBuffer() {
        String str = TAG;
        try {
            BufferInfo bufferInfo = new BufferInfo();
            int dequeueOutputBuffer = this.mediaCodec.dequeueOutputBuffer(bufferInfo, 0);
            if (dequeueOutputBuffer >= 0) {
                if (((bufferInfo.flags & 2) != 0 ? 1 : null) != null) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Config frame generated. Offset: ");
                    stringBuilder.append(bufferInfo.offset);
                    stringBuilder.append(". Size: ");
                    stringBuilder.append(bufferInfo.size);
                    Logging.d(str, stringBuilder.toString());
                    this.configData = ByteBuffer.allocateDirect(bufferInfo.size);
                    this.outputBuffers[dequeueOutputBuffer].position(bufferInfo.offset);
                    this.outputBuffers[dequeueOutputBuffer].limit(bufferInfo.offset + bufferInfo.size);
                    this.configData.put(this.outputBuffers[dequeueOutputBuffer]);
                    this.mediaCodec.releaseOutputBuffer(dequeueOutputBuffer, false);
                    dequeueOutputBuffer = this.mediaCodec.dequeueOutputBuffer(bufferInfo, 0);
                }
            }
            if (dequeueOutputBuffer >= 0) {
                return createOutputBufferInfo(bufferInfo, dequeueOutputBuffer, this.outputBuffers[dequeueOutputBuffer].duplicate());
            }
            if (dequeueOutputBuffer == -3) {
                this.outputBuffers = this.mediaCodec.getOutputBuffers();
                return dequeueOutputBuffer();
            } else if (dequeueOutputBuffer == -2) {
                return dequeueOutputBuffer();
            } else {
                if (dequeueOutputBuffer == -1) {
                    return null;
                }
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("dequeueOutputBuffer: ");
                stringBuilder2.append(dequeueOutputBuffer);
                throw new RuntimeException(stringBuilder2.toString());
            }
        } catch (Throwable e) {
            Logging.e(str, "dequeueOutputBuffer failed", e);
            return new OutputBufferInfo(-1, null, false, -1, 0);
        }
    }

    private OutputBufferInfo createOutputBufferInfo(BufferInfo bufferInfo, int i, ByteBuffer byteBuffer) {
        byteBuffer.position(bufferInfo.offset);
        byteBuffer.limit(bufferInfo.offset + bufferInfo.size);
        boolean z = (bufferInfo.flags & 1) != 0;
        String str = TAG;
        if (z) {
            Logging.d(str, "Sync frame generated");
        }
        if (z) {
            VideoCodecType videoCodecType = this.type;
            if (videoCodecType == VideoCodecType.VIDEO_CODEC_H264 || videoCodecType == VideoCodecType.VIDEO_CODEC_H265) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Appending config frame of size ");
                stringBuilder.append(this.configData.capacity());
                stringBuilder.append(" to output buffer with offset ");
                stringBuilder.append(bufferInfo.offset);
                stringBuilder.append(", size ");
                stringBuilder.append(bufferInfo.size);
                Logging.d(str, stringBuilder.toString());
                ByteBuffer allocateDirect = ByteBuffer.allocateDirect(this.configData.capacity() + bufferInfo.size);
                this.configData.rewind();
                allocateDirect.put(this.configData);
                allocateDirect.put(byteBuffer);
                allocateDirect.position(0);
                return new OutputBufferInfo(i, allocateDirect, z, bufferInfo.presentationTimeUs, bufferInfo.size + this.configData.capacity());
            }
        }
        return new OutputBufferInfo(i, byteBuffer.slice(), z, bufferInfo.presentationTimeUs, bufferInfo.size);
    }

    @Deprecated
    boolean releaseOutputBuffer(int i) {
        try {
            this.mediaCodec.releaseOutputBuffer(i, false);
            return true;
        } catch (int i2) {
            Logging.e(TAG, "releaseOutputBuffer failed", i2);
            return false;
        }
    }

    void dumpIntoFile(io.agora.rtc.video.MediaCodecVideoEncoder.OutputBufferInfo r7, io.agora.rtc.video.MediaCodecVideoEncoder.VideoCodecType r8) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r6 = this;
        r0 = r6.fos;
        r1 = "MediaCodecVideoEncoder";
        r2 = 0;
        if (r0 != 0) goto L_0x007b;
    L_0x0007:
        r0 = 0;
        r3 = io.agora.rtc.video.MediaCodecVideoEncoder.VideoCodecType.VIDEO_CODEC_H264;	 Catch:{ Exception -> 0x0066 }
        r4 = 2;	 Catch:{ Exception -> 0x0066 }
        r5 = 1;	 Catch:{ Exception -> 0x0066 }
        if (r8 != r3) goto L_0x0028;	 Catch:{ Exception -> 0x0066 }
    L_0x000e:
        r8 = "/sdcard/java_dump_video_%d_%d.h264";	 Catch:{ Exception -> 0x0066 }
        r3 = new java.lang.Object[r4];	 Catch:{ Exception -> 0x0066 }
        r4 = r6.width;	 Catch:{ Exception -> 0x0066 }
        r4 = java.lang.Integer.valueOf(r4);	 Catch:{ Exception -> 0x0066 }
        r3[r2] = r4;	 Catch:{ Exception -> 0x0066 }
        r4 = r6.height;	 Catch:{ Exception -> 0x0066 }
        r4 = java.lang.Integer.valueOf(r4);	 Catch:{ Exception -> 0x0066 }
        r3[r5] = r4;	 Catch:{ Exception -> 0x0066 }
        r8 = java.lang.String.format(r8, r3);	 Catch:{ Exception -> 0x0066 }
    L_0x0026:
        r0 = r8;	 Catch:{ Exception -> 0x0066 }
        goto L_0x005e;	 Catch:{ Exception -> 0x0066 }
    L_0x0028:
        r3 = io.agora.rtc.video.MediaCodecVideoEncoder.VideoCodecType.VIDEO_CODEC_H265;	 Catch:{ Exception -> 0x0066 }
        if (r8 != r3) goto L_0x0045;	 Catch:{ Exception -> 0x0066 }
    L_0x002c:
        r8 = "/sdcard/java_dump_video_%d_%d.h265";	 Catch:{ Exception -> 0x0066 }
        r3 = new java.lang.Object[r4];	 Catch:{ Exception -> 0x0066 }
        r4 = r6.width;	 Catch:{ Exception -> 0x0066 }
        r4 = java.lang.Integer.valueOf(r4);	 Catch:{ Exception -> 0x0066 }
        r3[r2] = r4;	 Catch:{ Exception -> 0x0066 }
        r4 = r6.height;	 Catch:{ Exception -> 0x0066 }
        r4 = java.lang.Integer.valueOf(r4);	 Catch:{ Exception -> 0x0066 }
        r3[r5] = r4;	 Catch:{ Exception -> 0x0066 }
        r8 = java.lang.String.format(r8, r3);	 Catch:{ Exception -> 0x0066 }
        goto L_0x0026;	 Catch:{ Exception -> 0x0066 }
    L_0x0045:
        r8 = "/sdcard/java_dump_video_%d_%d.raw";	 Catch:{ Exception -> 0x0066 }
        r3 = new java.lang.Object[r4];	 Catch:{ Exception -> 0x0066 }
        r4 = r6.width;	 Catch:{ Exception -> 0x0066 }
        r4 = java.lang.Integer.valueOf(r4);	 Catch:{ Exception -> 0x0066 }
        r3[r2] = r4;	 Catch:{ Exception -> 0x0066 }
        r4 = r6.height;	 Catch:{ Exception -> 0x0066 }
        r4 = java.lang.Integer.valueOf(r4);	 Catch:{ Exception -> 0x0066 }
        r3[r5] = r4;	 Catch:{ Exception -> 0x0066 }
        r8 = java.lang.String.format(r8, r3);	 Catch:{ Exception -> 0x0066 }
        goto L_0x0026;	 Catch:{ Exception -> 0x0066 }
    L_0x005e:
        r8 = new java.io.FileOutputStream;	 Catch:{ Exception -> 0x0066 }
        r8.<init>(r0, r5);	 Catch:{ Exception -> 0x0066 }
        r6.fos = r8;	 Catch:{ Exception -> 0x0066 }
        goto L_0x007b;
    L_0x0066:
        r7 = new java.lang.StringBuilder;
        r7.<init>();
        r8 = "dumpIntoFile: failed to open ";
        r7.append(r8);
        r7.append(r0);
        r7 = r7.toString();
        io.agora.rtc.internal.Logging.i(r1, r7);
        return;
    L_0x007b:
        if (r7 == 0) goto L_0x00b2;
    L_0x007d:
        r8 = r7.index;
        if (r8 < 0) goto L_0x00b2;
    L_0x0081:
        r8 = new java.lang.StringBuilder;
        r8.<init>();
        r0 = "Dump nal: ";
        r8.append(r0);
        r0 = r7.buffer;
        r8.append(r0);
        r8 = r8.toString();
        io.agora.rtc.internal.Logging.i(r1, r8);
        r8 = r7.buffer;	 Catch:{ Exception -> 0x00ac }
        r8 = r8.remaining();	 Catch:{ Exception -> 0x00ac }
        r8 = new byte[r8];	 Catch:{ Exception -> 0x00ac }
        r0 = r7.buffer;	 Catch:{ Exception -> 0x00ac }
        r0.get(r8);	 Catch:{ Exception -> 0x00ac }
        r0 = r6.fos;	 Catch:{ Exception -> 0x00ac }
        r7 = r7.size;	 Catch:{ Exception -> 0x00ac }
        r0.write(r8, r2, r7);	 Catch:{ Exception -> 0x00ac }
        goto L_0x00b2;
    L_0x00ac:
        r7 = move-exception;
        r8 = "Run: 4.1 Exception ";
        io.agora.rtc.internal.Logging.e(r1, r8, r7);
    L_0x00b2:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.video.MediaCodecVideoEncoder.dumpIntoFile(io.agora.rtc.video.MediaCodecVideoEncoder$OutputBufferInfo, io.agora.rtc.video.MediaCodecVideoEncoder$VideoCodecType):void");
    }

    public static boolean isQcomHWEncoder() {
        String str = codecOmxName;
        String str2 = TAG;
        if (str == null || str.startsWith("OMX.qcom.")) {
            Logging.i(str2, "Qualcomm HW encoder true");
            return true;
        }
        Logging.i(str2, "Qualcomm HW encoder false");
        return false;
    }

    public static int getHWEncoderManufactor() {
        if (codecOmxName.startsWith("OMX.qcom.")) {
            return 0;
        }
        if (codecOmxName.startsWith("OMX.MTK.")) {
            return 1;
        }
        if (codecOmxName.startsWith("OMX.Exynos.")) {
            return 2;
        }
        if (codecOmxName.startsWith("OMX.IMG.TOPAZ.")) {
            return 3;
        }
        if (codecOmxName.startsWith("OMX.k3.")) {
            return 4;
        }
        if (codecOmxName.startsWith("OMX.hisi.")) {
            return 5;
        }
        if (codecOmxName.startsWith("OMX.amlogic.")) {
            return 6;
        }
        return codecOmxName.startsWith("OMX.rk.") ? 7 : -1;
    }
}

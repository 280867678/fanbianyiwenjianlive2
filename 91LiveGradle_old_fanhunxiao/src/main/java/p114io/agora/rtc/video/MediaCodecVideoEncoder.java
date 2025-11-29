package p114io.agora.rtc.video;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.graphics.Matrix;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.opengl.GLES20;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.util.Range;
import android.view.Surface;
import java.io.FileOutputStream;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import javax.microedition.khronos.egl.EGLContext;
import p114io.agora.rtc.internal.Logging;
import p114io.agora.rtc.p115gl.EglBase;
import p114io.agora.rtc.p115gl.EglBase10;
import p114io.agora.rtc.p115gl.EglBase14;
import p114io.agora.rtc.p115gl.GlRectDrawer;
import p114io.agora.rtc.p115gl.RendererCommon;
import p114io.agora.rtc.utils.ThreadUtils;

@TargetApi(19)
/* renamed from: io.agora.rtc.video.MediaCodecVideoEncoder */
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
    private static final String[] H264_HW_EXCEPTION_MODELS = {"SAMSUNG-SGH-I337", "Nexus 7", "Nexus 4", "P6-C00", "HM 2A", "XT105", "XT109", "XT1060"};
    private static final String[] H264_HW_QCOM_EXCEPTION_MODELS = {"mi note lte", "redmi note 4x", "1605-a01", "aosp on hammerhead", "lm-x210", "oppo r9s"};
    private static final String H264_MIME_TYPE = "video/avc";
    private static final String[] H265_HW_EXCEPTION_HARDWARES = {"mt6771", "mt6762"};
    private static final String[] H265_HW_EXCEPTION_MODELS = new String[0];
    private static final String H265_MIME_TYPE = "video/hevc";
    private static final String[] INTERVAL_HW_EXCEPTION_MODELS = {"vivo X21A", "MI 8"};
    private static final int INT_INTERVAL_UPPER_LIMIT = 100;
    private static final int INT_SETTING_INTERVAL_VALUE = 10;
    private static final int KBPS_TO_BPS_FACTOR = 900;
    private static final int KBPS_TO_BPS_FACTOR_QCOM = 950;
    private static final int MEDIA_CODEC_RELEASE_TIMEOUT_MS = 3000;
    private static final String[] MTK_NO_ADJUSTMENT_MODELS = {"vivo y83a", "vivo x21i", "vivo X21i A"};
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
    private static final int[] supportedColorList = {19, 21, 2141391872, COLOR_QCOM_FORMATYUV420PackedSemiPlanar32m};
    private static final String[] supportedH264HwCodecPrefixes = {"OMX.qcom.", "OMX.Exynos.", "OMX.MTK.", "OMX.IMG.TOPAZ.", "OMX.hisi.", "OMX.k3.", "OMX.amlogic.", "OMX.rk.", "OMX.MS."};
    private static final String[] supportedH265HwCodecPrefixes = {"OMX.qcom.", "OMX.Exynos.", "OMX.MTK.", "OMX.IMG.TOPAZ.", "OMX.hisi.", "OMX.k3.", "OMX.amlogic.", "OMX.rk."};
    private static final int[] supportedSurfaceColorList = {2130708361};
    private static final String[] supportedVp8HwCodecPrefixes = {"OMX.qcom.", "OMX.Intel."};
    private static final String[] supportedVp9HwCodecPrefixes = {"OMX.qcom."};
    private int SDKVer;
    private MediaCodecEncoderCallback asyncEncoderCallback;
    private Handler asyncEncoderHandler;
    private HandlerThread asyncHandlerThread;
    private final LinkedHashSet<Integer> availableInputIndexes = new LinkedHashSet<>();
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

    /* renamed from: io.agora.rtc.video.MediaCodecVideoEncoder$BitrateAdjustmentType */
    public enum BitrateAdjustmentType {
        NO_ADJUSTMENT,
        FRAMERATE_ADJUSTMENT,
        ACTUAL_FRAMERATE_ADJUSTMENT,
        DYNAMIC_ADJUSTMENT
    }

    /* renamed from: io.agora.rtc.video.MediaCodecVideoEncoder$MediaCodecVideoEncoderErrorCallback */
    public interface MediaCodecVideoEncoderErrorCallback {
        void onMediaCodecVideoEncoderCriticalError(int i);
    }

    /* renamed from: io.agora.rtc.video.MediaCodecVideoEncoder$VideoCodecType */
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

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private native void onAsyncEncodeFrameResult(long j, boolean z, OutputBufferInfo outputBufferInfo);

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private native void onAsyncInitEncoderResult(long j, boolean z);

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private native void onAsyncSetRatesResult(long j, int i);

    private int supportedEncoderConfig(int i, int i2, int i3, int i4) {
        return 0;
    }

    public static void setErrorCallback(MediaCodecVideoEncoderErrorCallback mediaCodecVideoEncoderErrorCallback) {
        Logging.m3298d(TAG, "Set error callback");
        errorCallback = mediaCodecVideoEncoderErrorCallback;
    }

    public static void disableVp8HwCodec() {
        Logging.m3305w(TAG, "VP8 encoding is disabled by application.");
        hwEncoderDisabledTypes.add(VP8_MIME_TYPE);
    }

    public static void disableVp9HwCodec() {
        Logging.m3305w(TAG, "VP9 encoding is disabled by application.");
        hwEncoderDisabledTypes.add(VP9_MIME_TYPE);
    }

    public static void disableH264HwCodec() {
        Logging.m3305w(TAG, "H.264 encoding is disabled by application.");
        hwEncoderDisabledTypes.add("video/avc");
    }

    public static void disableH265HwCodec() {
        Logging.m3305w(TAG, "H.265 encoding is disabled by application.");
        hwEncoderDisabledTypes.add(H265_MIME_TYPE);
    }

    public static boolean isVp8HwSupported() {
        return !hwEncoderDisabledTypes.contains(VP8_MIME_TYPE) && findHwEncoder(VP8_MIME_TYPE, supportedVp8HwCodecPrefixes, supportedColorList) != null;
    }

    public static boolean isVp9HwSupported() {
        return !hwEncoderDisabledTypes.contains(VP9_MIME_TYPE) && findHwEncoder(VP9_MIME_TYPE, supportedVp9HwCodecPrefixes, supportedColorList) != null;
    }

    public static boolean isH264HwSupported() {
        try {
            if (hwEncoderDisabledTypes.contains("video/avc") || findHwEncoder("video/avc", supportedH264HwCodecPrefixes, supportedColorList) == null) {
                return false;
            }
            return true;
        } catch (Exception unused) {
            Logging.m3300e(TAG, "isH264HwSupported failed!");
            return false;
        }
    }

    public static boolean isH265HwSupported() {
        try {
            if (hwEncoderDisabledTypes.contains(H265_MIME_TYPE) || findHwEncoder(H265_MIME_TYPE, supportedH265HwCodecPrefixes, supportedColorList) == null) {
                return false;
            }
            return true;
        } catch (Exception unused) {
            Logging.m3300e(TAG, "isH265HwSupported failed!");
            return false;
        }
    }

    public static boolean isVp8HwSupportedUsingTextures() {
        return !hwEncoderDisabledTypes.contains(VP8_MIME_TYPE) && findHwEncoder(VP8_MIME_TYPE, supportedVp8HwCodecPrefixes, supportedSurfaceColorList) != null;
    }

    public static boolean isVp9HwSupportedUsingTextures() {
        return !hwEncoderDisabledTypes.contains(VP9_MIME_TYPE) && findHwEncoder(VP9_MIME_TYPE, supportedVp9HwCodecPrefixes, supportedSurfaceColorList) != null;
    }

    public static boolean isH264HwSupportedUsingTextures() {
        try {
            return !hwEncoderDisabledTypes.contains("video/avc") && findHwEncoder("video/avc", supportedH264HwCodecPrefixes, supportedSurfaceColorList) != null;
        } catch (Exception unused) {
            Logging.m3300e(TAG, "isH264HwSupportedUsingTextures failed!");
            return false;
        }
    }

    public static boolean isH265HwSupportedUsingTextures() {
        try {
            return !hwEncoderDisabledTypes.contains(H265_MIME_TYPE) && findHwEncoder(H265_MIME_TYPE, supportedH265HwCodecPrefixes, supportedSurfaceColorList) != null;
        } catch (Exception unused) {
            Logging.m3300e(TAG, "isH265HwSupportedUsingTextures failed!");
            return false;
        }
    }

    private static boolean isA50OrHigher() {
        return Build.VERSION.SDK_INT >= 21;
    }

    public static int isH264HwHighProfileSupported() {
        return mH264SupportProfileHigh;
    }

    /* access modifiers changed from: private */
    /* renamed from: io.agora.rtc.video.MediaCodecVideoEncoder$EncoderProperties */
    public static class EncoderProperties {
        public final String codecName;
        public final int colorFormat;
        public final boolean supportedList;

        public EncoderProperties(String str, int i, boolean z) {
            this.codecName = str;
            this.colorFormat = i;
            this.supportedList = z;
        }
    }

    private static EncoderProperties findHwEncoder(String str, String[] strArr, int[] iArr) {
        try {
            return do_findHwEncoder(str, strArr, iArr);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r12v2, resolved type: java.lang.String */
    /* JADX DEBUG: Multi-variable search result rejected for r12v3, resolved type: java.lang.String */
    /* JADX WARN: Multi-variable type inference failed */
    private static EncoderProperties do_findHwEncoder(String str, String[] strArr, int[] iArr) {
        String str2;
        EncoderProperties encoderProperties = null;
        if (Build.VERSION.SDK_INT < 19) {
            return null;
        }
        int i = 2130708361;
        boolean z = true;
        boolean z2 = iArr[0] == 2130708361;
        Logging.m3303i(TAG, "Model: " + Build.MODEL);
        Logging.m3303i(TAG, "hardware: " + Build.HARDWARE);
        if (str.equals("video/avc")) {
            if (Arrays.asList(H264_HW_EXCEPTION_MODELS).contains(Build.MODEL)) {
                Logging.m3305w(TAG, "Model: " + Build.MODEL + " has black listed H.264 encoder.");
                return null;
            } else if (Build.HARDWARE.equalsIgnoreCase("kirin970") && !z2) {
                return null;
            }
        } else if (str.equals(H265_MIME_TYPE) && Arrays.asList(H265_HW_EXCEPTION_HARDWARES).contains(Build.HARDWARE)) {
            Logging.m3305w(TAG, "Hardware: " + Build.HARDWARE + " has black listed H.265 encoder.");
            return null;
        }
        int i2 = 0;
        while (i2 < MediaCodecList.getCodecCount()) {
            MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i2);
            if (codecInfoAt.isEncoder()) {
                String[] supportedTypes = codecInfoAt.getSupportedTypes();
                int length = supportedTypes.length;
                int i3 = 0;
                while (true) {
                    if (i3 >= length) {
                        str2 = encoderProperties;
                        break;
                    } else if (supportedTypes[i3].equals(str)) {
                        str2 = codecInfoAt.getName();
                        break;
                    } else {
                        i3++;
                    }
                }
                if (str2 != 0) {
                    if (!checkMinSDKVersion(str2, z2)) {
                        Logging.m3300e(TAG, "Check min sdk version failed, " + str2);
                    } else {
                        Logging.m3303i(TAG, "Found candidate encoder " + str2);
                        if (str2.startsWith("OMX.") || z2) {
                            codecOmxName = str2;
                            MediaCodecInfo.CodecCapabilities capabilitiesForType = codecInfoAt.getCapabilitiesForType(str);
                            if (str.equals("video/avc")) {
                                MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr = capabilitiesForType.profileLevels;
                                for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : codecProfileLevelArr) {
                                    Logging.m3298d(TAG, "profiles: " + codecProfileLevel.profile);
                                    if (codecProfileLevel.profile == 8) {
                                        int i4 = z ? 1 : 0;
                                        int i5 = z ? 1 : 0;
                                        int i6 = z ? 1 : 0;
                                        mH264SupportProfileHigh = i4;
                                    }
                                }
                            }
                            if (!str2.startsWith("OMX.amlogic.")) {
                                int[] iArr2 = capabilitiesForType.colorFormats;
                                boolean z3 = false;
                                for (int i7 : iArr2) {
                                    if (21 == i7) {
                                        z3 = true;
                                    }
                                    Logging.m3298d(TAG, "   Color: 0x" + Integer.toHexString(i7));
                                }
                                for (int i8 : iArr) {
                                    int[] iArr3 = capabilitiesForType.colorFormats;
                                    for (int i9 : iArr3) {
                                        if (i9 == i8) {
                                            if (i9 == 19 && z3 && (str2.startsWith("OMX.IMG.TOPAZ.") || str2.startsWith("OMX.hisi.") || str2.startsWith("OMX.k3."))) {
                                                Logging.m3303i(TAG, "TOPAZ,force use COLOR_FormatYUV420SemiPlanar");
                                                Logging.m3303i(TAG, "Found target encoder for mime " + str + " : " + str2 + ". Color: 0x" + Integer.toHexString(21));
                                                return new EncoderProperties(str2, 21, true);
                                            } else {
                                                Logging.m3303i(TAG, "Found target encoder for mime " + str + " : " + str2 + ". Color: 0x" + Integer.toHexString(i9));
                                                return new EncoderProperties(str2, i9, true);
                                            }
                                        }
                                    }
                                }
                            } else if (z2) {
                                return new EncoderProperties(str2, i, z);
                            } else {
                                return new EncoderProperties(str2, 19, z);
                            }
                        }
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
        String[] strArr = {VP8_MIME_TYPE, VP9_MIME_TYPE, "video/avc", H265_MIME_TYPE};
        this.supportCodecs = 0;
        String str = null;
        for (int i2 = 0; i2 < MediaCodecList.getCodecCount(); i2++) {
            MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i2);
            if (codecInfoAt.isEncoder()) {
                String[] supportedTypes = codecInfoAt.getSupportedTypes();
                String str2 = str;
                for (String str3 : supportedTypes) {
                    if (str3.equals(VP8_MIME_TYPE)) {
                        this.supportCodecs |= 1;
                    } else if (str3.equals("video/avc")) {
                        this.supportCodecs |= 2;
                    } else if (str3.equals(H265_MIME_TYPE)) {
                        this.supportCodecs |= 4;
                    }
                    if (str2 == null && str3.equals(strArr[i])) {
                        str2 = codecInfoAt.getName();
                        MediaCodecInfo.CodecCapabilities capabilitiesForType = codecInfoAt.getCapabilitiesForType(strArr[i]);
                        if (isA50OrHigher()) {
                            MediaCodecInfo.VideoCapabilities videoCapabilities = capabilitiesForType.getVideoCapabilities();
                            Range<Integer> supportedWidths = videoCapabilities.getSupportedWidths();
                            Range<Integer> supportedHeights = videoCapabilities.getSupportedHeights();
                            this.maxSupportedWidth = supportedWidths.getUpper().intValue();
                            this.maxSupportedHeight = supportedHeights.getUpper().intValue();
                            this.minSupportedWidth = supportedWidths.getLower().intValue();
                            this.minSupportedHeight = supportedHeights.getLower().intValue();
                            this.widthAlignment = videoCapabilities.getWidthAlignment();
                            this.heightAlignment = videoCapabilities.getHeightAlignment();
                            Range<Integer> bitrateRange = videoCapabilities.getBitrateRange();
                            this.maxSupportedBitrate = bitrateRange.getUpper().intValue();
                            this.minSupportedBitrate = bitrateRange.getLower().intValue();
                            Logging.m3303i(TAG, "max supported size:" + this.maxSupportedWidth + "x" + this.maxSupportedHeight + " min supported size:" + this.minSupportedWidth + "x" + this.minSupportedHeight + " align size: " + this.widthAlignment + "x" + this.heightAlignment + " bitrate range: " + this.maxSupportedBitrate + " -> " + this.minSupportedBitrate);
                        }
                    }
                }
                str = str2;
            }
        }
        this.SDKVer = Build.VERSION.SDK_INT;
        this.deviceModel = Build.MODEL;
        this.cpuModel = Build.HARDWARE;
    }

    public static void printStackTrace() {
        Thread thread;
        MediaCodecVideoEncoder mediaCodecVideoEncoder = runningInstance;
        if (!(mediaCodecVideoEncoder == null || (thread = mediaCodecVideoEncoder.mediaCodecThread) == null)) {
            StackTraceElement[] stackTrace = thread.getStackTrace();
            if (stackTrace.length > 0) {
                Logging.m3298d(TAG, "MediaCodecVideoEncoder stacks trace:");
                for (StackTraceElement stackTraceElement : stackTrace) {
                    Logging.m3298d(TAG, stackTraceElement.toString());
                }
            }
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: io.agora.rtc.video.MediaCodecVideoEncoder$ChipProperties */
    public static class ChipProperties {
        public int baseFrameRate;
        public BitrateAdjustmentType bitrateAdjustmentType;
        public String chipName;
        public int highProfileMinSdkVersion;
        public int initFrameRate;
        public boolean isNeedResetWhenDownBps;

        ChipProperties(String str, BitrateAdjustmentType bitrateAdjustmentType2, boolean z, int i, int i2, int i3) {
            this.chipName = str;
            this.bitrateAdjustmentType = bitrateAdjustmentType2;
            this.isNeedResetWhenDownBps = z;
            this.baseFrameRate = i;
            this.initFrameRate = i2;
            this.highProfileMinSdkVersion = i3;
        }
    }

    static MediaCodec createByCodecName(String str) {
        try {
            return MediaCodec.createByCodecName(str);
        } catch (Exception e) {
            Logging.m3301e(TAG, "create media encoder failed, ", e);
            return null;
        }
    }

    /* access modifiers changed from: package-private */
    public void nativeCreate(long j) {
        this.nativeHandle = j;
        Logging.m3303i(TAG, "nativeCreate handle: " + j);
    }

    /* access modifiers changed from: package-private */
    public void nativeDestroy() {
        Logging.m3303i(TAG, "nativeDestroy");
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

    /* renamed from: io.agora.rtc.video.MediaCodecVideoEncoder$InitParameters */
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

        /* access modifiers changed from: package-private */
        public final boolean useSurface() {
            return (this.sharedEgl14Context == null && this.sharedEgl10Context == null) ? false : true;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(VideoCodecType.values()[this.codec]);
            sb.append(" : " + this.width + " x " + this.height);
            StringBuilder sb2 = new StringBuilder();
            sb2.append(" @ ");
            sb2.append(this.bitrateKbps);
            sb2.append(" Kbps,");
            sb.append(sb2.toString());
            sb.append(" Fps: ");
            sb.append(this.fps + ",");
            sb.append(" Key interval: " + this.keyInterval + "s,");
            sb.append(" Encode from texture : " + useSurface() + ",");
            sb.append(" Async mode: " + this.useAsyncMode + ".");
            return sb.toString();
        }
    }

    /* access modifiers changed from: package-private */
    public boolean initEncoder(final InitParameters initParameters) {
        this.useAsyncMode = initParameters.useAsyncMode;
        if (!this.useAsyncMode) {
            Logging.m3303i(TAG, "Init encoder start, in caller thread");
            return initEncoderWithRetryIfNeeded(initParameters);
        }
        if (this.asyncHandlerThread == null) {
            this.asyncHandlerThread = new HandlerThread("encoderAsyncHandler");
            this.asyncHandlerThread.start();
        }
        this.asyncEncoderHandler = new Handler(this.asyncHandlerThread.getLooper());
        this.asyncEncoderHandler.post(new Runnable() {
            /* class p114io.agora.rtc.video.MediaCodecVideoEncoder.RunnableC49281 */

            public void run() {
                Logging.m3303i(MediaCodecVideoEncoder.TAG, "Init encoder start, in async thread");
                boolean initEncoderWithRetryIfNeeded = MediaCodecVideoEncoder.this.initEncoderWithRetryIfNeeded(initParameters);
                MediaCodecVideoEncoder mediaCodecVideoEncoder = MediaCodecVideoEncoder.this;
                mediaCodecVideoEncoder.onAsyncInitEncoderResult(mediaCodecVideoEncoder.nativeHandle, initEncoderWithRetryIfNeeded);
            }
        });
        return true;
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private boolean initEncoderWithRetryIfNeeded(InitParameters initParameters) {
        boolean initEncoderTask = initEncoderTask(initParameters);
        if (!initEncoderTask && initParameters.fallbackToBaselineProfile) {
            initParameters.profile = 66;
            Logging.m3305w(TAG, "Init encoder: retry with baseline profile");
            initEncoderTask = initEncoderTask(initParameters);
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Init encoder done: ");
        sb.append(initEncoderTask ? "success" : "failed");
        Logging.m3303i(TAG, sb.toString());
        return initEncoderTask;
    }

    private boolean initEncoderTask(InitParameters initParameters) {
        if (this.isInitialized) {
            Logging.m3305w(TAG, "already initialized!");
            return true;
        }
        try {
            if (!createEncoder(initParameters)) {
                Logging.m3300e(TAG, "failed to create hardware encoder!!");
                return false;
            }
            initEglForEncoderIfNeeded(initParameters);
            this.mediaCodec.start();
            if (!this.useAsyncMode) {
                this.outputBuffers = this.mediaCodec.getOutputBuffers();
                Logging.m3298d(TAG, "Output buffers: " + this.outputBuffers.length);
            }
            this.isInitialized = true;
            return true;
        } catch (Exception e) {
            Logging.m3301e(TAG, "failed to create hardware encoder,", e);
            try {
                release();
            } catch (Exception e2) {
                Logging.m3301e(TAG, "failed to release hardware encoder,", e2);
            }
            return false;
        }
    }

    @SuppressLint({"NewApi"})
    private boolean createEncoder(InitParameters initParameters) throws RuntimeException {
        EncoderProperties encoderProperties;
        Logging.m3303i(TAG, "Java initEncode: " + initParameters.toString());
        this.width = initParameters.width;
        this.height = initParameters.height;
        if (this.width < this.minSupportedWidth || this.height < this.minSupportedHeight) {
            Logging.m3305w(TAG, "Not supported size:" + this.width + "x" + this.height);
            return false;
        } else if (this.mediaCodecThread == null) {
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
            VideoCodecType videoCodecType2 = VideoCodecType.VIDEO_CODEC_VP8;
            String str = H265_MIME_TYPE;
            if (videoCodecType == videoCodecType2) {
                encoderProperties = findHwEncoder(VP8_MIME_TYPE, supportedVp8HwCodecPrefixes, initParameters.useSurface() ? supportedSurfaceColorList : supportedColorList);
                str = VP8_MIME_TYPE;
            } else if (videoCodecType == VideoCodecType.VIDEO_CODEC_VP9) {
                encoderProperties = findHwEncoder(VP9_MIME_TYPE, supportedH264HwCodecPrefixes, initParameters.useSurface() ? supportedSurfaceColorList : supportedColorList);
                str = VP9_MIME_TYPE;
            } else if (videoCodecType == VideoCodecType.VIDEO_CODEC_H264) {
                encoderProperties = findHwEncoder("video/avc", supportedH264HwCodecPrefixes, initParameters.useSurface() ? supportedSurfaceColorList : supportedColorList);
                str = "video/avc";
            } else if (videoCodecType == VideoCodecType.VIDEO_CODEC_H265) {
                encoderProperties = findHwEncoder(str, supportedH265HwCodecPrefixes, initParameters.useSurface() ? supportedSurfaceColorList : supportedColorList);
            } else {
                encoderProperties = null;
                str = null;
            }
            if (encoderProperties != null) {
                runningInstance = this;
                this.chipProperties = getChipProperties(encoderProperties.codecName, initParameters.fps);
                if (this.settingBitrateAdjustmentType > 0) {
                    this.chipProperties.bitrateAdjustmentType = BitrateAdjustmentType.values()[this.settingBitrateAdjustmentType];
                }
                int i = this.settingBitrateBaseFPS;
                if (i > 0) {
                    ChipProperties chipProperties2 = this.chipProperties;
                    chipProperties2.baseFrameRate = i;
                    chipProperties2.initFrameRate = i;
                }
                this.converted_bps = convertBitRate(initParameters.bitrateKbps, initParameters.fps);
                this.mediaCodecThread = Thread.currentThread();
                MediaFormat createVideoFormat = MediaFormat.createVideoFormat(str, this.width, this.height);
                if ((this.settingHighProfile > 0 || Build.VERSION.SDK_INT >= this.chipProperties.highProfileMinSdkVersion) && initParameters.profile == 100) {
                    Logging.m3303i(TAG, "Set high profile and level");
                    VideoCodecType videoCodecType3 = this.type;
                    if (videoCodecType3 == VideoCodecType.VIDEO_CODEC_H264) {
                        createVideoFormat.setInteger("profile", 8);
                        createVideoFormat.setInteger("level", 512);
                    } else if (videoCodecType3 == VideoCodecType.VIDEO_CODEC_H265) {
                        createVideoFormat.setInteger("profile", 1);
                        createVideoFormat.setInteger("level", 256);
                    }
                    this.profile = 100;
                } else {
                    this.profile = 66;
                }
                createVideoFormat.setInteger("bitrate", this.converted_bps);
                int i2 = this.settingBitrateMode;
                if (i2 > 0) {
                    this.bitrateMode = i2;
                } else if (encoderProperties.codecName.startsWith("OMX.rk.") || this.type == VideoCodecType.VIDEO_CODEC_H265) {
                    this.bitrateMode = 2;
                } else if (!this.qcomExceptionModel) {
                    this.bitrateMode = 1;
                }
                createVideoFormat.setInteger("bitrate-mode", this.bitrateMode);
                createVideoFormat.setInteger("color-format", encoderProperties.colorFormat);
                ChipProperties chipProperties3 = this.chipProperties;
                if (chipProperties3.bitrateAdjustmentType == BitrateAdjustmentType.NO_ADJUSTMENT) {
                    createVideoFormat.setInteger("frame-rate", initParameters.init_fps);
                } else {
                    createVideoFormat.setInteger("frame-rate", chipProperties3.initFrameRate);
                }
                if (Arrays.asList(INTERVAL_HW_EXCEPTION_MODELS).contains(Build.MODEL) && initParameters.keyInterval >= 100) {
                    Logging.m3303i(TAG, "keyInterval: " + initParameters.keyInterval);
                    Logging.m3303i(TAG, "Model: " + Build.MODEL + " ,need to modify interval.");
                    initParameters.keyInterval = 10;
                }
                if (this.chipProperties.bitrateAdjustmentType == BitrateAdjustmentType.ACTUAL_FRAMERATE_ADJUSTMENT) {
                    createVideoFormat.setInteger("i-frame-interval", initParameters.keyInterval);
                } else {
                    createVideoFormat.setInteger("i-frame-interval", initParameters.keyInterval + 1);
                }
                Logging.m3298d(TAG, "  Format: " + createVideoFormat);
                this.mediaCodec = createByCodecName(encoderProperties.codecName);
                if (this.mediaCodec != null) {
                    if (this.useAsyncMode) {
                        this.asyncEncoderCallback = new MediaCodecEncoderCallback();
                        this.mediaCodec.setCallback(this.asyncEncoderCallback, new Handler(this.asyncHandlerThread.getLooper()));
                    }
                    this.mediaCodec.configure(createVideoFormat, (Surface) null, (MediaCrypto) null, 1);
                    this.codecName = encoderProperties.codecName;
                    Logging.m3303i(TAG, "codecName: " + this.codecName);
                    this.colorFormat = encoderProperties.colorFormat;
                    if (initParameters.useSurface()) {
                        this.memoryType = 11;
                    } else {
                        this.memoryType = 0;
                    }
                    this.bitrateAdjustmentType = this.chipProperties.bitrateAdjustmentType.ordinal();
                    return true;
                }
                throw new RuntimeException("Can not create media encoder");
            }
            throw new RuntimeException("Can not find HW encoder for " + this.type);
        } else {
            throw new RuntimeException("Forgot to release()?");
        }
    }

    private void initEglForEncoderIfNeeded(InitParameters initParameters) {
        if (initParameters.useSurface()) {
            android.opengl.EGLContext eGLContext = initParameters.sharedEgl14Context;
            if (eGLContext != null) {
                this.eglBase = new EglBase14(new EglBase14.Context(eGLContext), EglBase.CONFIG_RECORDABLE);
            } else {
                EGLContext eGLContext2 = initParameters.sharedEgl10Context;
                if (eGLContext2 != null) {
                    this.eglBase = new EglBase10(new EglBase10.Context(eGLContext2), EglBase.CONFIG_RECORDABLE);
                }
            }
            if (this.eglBase != null) {
                this.inputSurface = this.mediaCodec.createInputSurface();
                this.eglBase.createSurface(this.inputSurface);
                this.drawer = new GlRectDrawer();
            }
        }
    }

    /* access modifiers changed from: package-private */
    @Deprecated
    public ByteBuffer[] getInputBuffers() {
        ByteBuffer[] inputBuffers = this.mediaCodec.getInputBuffers();
        Logging.m3298d(TAG, "Input buffers: " + inputBuffers.length);
        return inputBuffers;
    }

    /* access modifiers changed from: package-private */
    public int getOutputFrameRotation() {
        return this.outputFrameRotation;
    }

    /* access modifiers changed from: package-private */
    public boolean encodeBuffer(final boolean z, final int i, final int i2, final int i3, final long j) {
        if (this.useAsyncMode && !isOnAsyncHandlerThread()) {
            Handler handler = this.asyncEncoderHandler;
            if (handler == null) {
                Logging.m3300e(TAG, "encodeBuffer: null async handler, not initialized?");
                return false;
            }
            handler.post(new Runnable() {
                /* class p114io.agora.rtc.video.MediaCodecVideoEncoder.RunnableC49292 */

                public void run() {
                    if (!MediaCodecVideoEncoder.this.encodeBuffer(z, i, i2, i3, j)) {
                        MediaCodecVideoEncoder mediaCodecVideoEncoder = MediaCodecVideoEncoder.this;
                        mediaCodecVideoEncoder.onAsyncEncodeFrameResult(mediaCodecVideoEncoder.nativeHandle, false, null);
                    }
                }
            });
            return true;
        } else if (!this.isInitialized) {
            Logging.m3300e(TAG, "encodeBuffer: encoder is not initialized!");
            return false;
        } else {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (this.lastKeyFrameTimeMs == 0) {
                this.lastKeyFrameTimeMs = elapsedRealtime;
            }
            this.outputFrameRotation = i3;
            if (!z) {
                try {
                    if (this.chipProperties.bitrateAdjustmentType != BitrateAdjustmentType.ACTUAL_FRAMERATE_ADJUSTMENT && elapsedRealtime - this.lastKeyFrameTimeMs >= ((long) this.keyFrameIntervalInMsec)) {
                    }
                    this.mediaCodec.queueInputBuffer(i, 0, i2, j, 0);
                    return true;
                } catch (IllegalStateException e) {
                    Logging.m3301e(TAG, "encodeBuffer failed", e);
                    return false;
                }
            }
            if (z) {
                Logging.m3303i(TAG, "Sync frame request");
            }
            Bundle bundle = new Bundle();
            bundle.putInt("request-sync", 0);
            this.mediaCodec.setParameters(bundle);
            this.lastKeyFrameTimeMs = elapsedRealtime;
            this.mediaCodec.queueInputBuffer(i, 0, i2, j, 0);
            return true;
        }
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00c7 A[Catch:{ RuntimeException -> 0x006e }] */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x0101 A[Catch:{ RuntimeException -> 0x006e }] */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x011d A[Catch:{ RuntimeException -> 0x006e }] */
    public boolean encodeTexture(final boolean z, final int i, final int i2, final float[] fArr, final int i3, final int i4, final int i5, final int i6, final int i7, final long j) {
        int i8;
        int i9;
        if (this.useAsyncMode && !isOnAsyncHandlerThread()) {
            Handler handler = this.asyncEncoderHandler;
            if (handler == null) {
                Logging.m3300e(TAG, "encodeTexture: null async handler, not initialized?");
                return false;
            }
            handler.post(new Runnable() {
                /* class p114io.agora.rtc.video.MediaCodecVideoEncoder.RunnableC49303 */

                public void run() {
                    if (!MediaCodecVideoEncoder.this.encodeTexture(z, i, i2, fArr, i3, i4, i5, i6, i7, j)) {
                        MediaCodecVideoEncoder mediaCodecVideoEncoder = MediaCodecVideoEncoder.this;
                        mediaCodecVideoEncoder.onAsyncEncodeFrameResult(mediaCodecVideoEncoder.nativeHandle, false, null);
                    }
                }
            });
            return true;
        } else if (!this.isInitialized) {
            Logging.m3300e(TAG, "encodeTexture: encoder is not initialized!");
            return false;
        } else {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (this.lastKeyFrameTimeMs == 0) {
                this.lastKeyFrameTimeMs = elapsedRealtime;
            }
            if (!z) {
                try {
                    if (this.chipProperties.bitrateAdjustmentType != BitrateAdjustmentType.ACTUAL_FRAMERATE_ADJUSTMENT && elapsedRealtime - this.lastKeyFrameTimeMs >= ((long) this.keyFrameIntervalInMsec)) {
                    }
                    Logging.m3298d(TAG, "enter encodeTexture:" + i3 + "x" + i4 + "->" + this.width + "x" + this.height);
                    this.eglBase.makeCurrent();
                    GLES20.glClear(16384);
                    if (i7 != 90) {
                        if (i7 != 270) {
                            i9 = i3;
                            i8 = i4;
                            this.rotateMatrix.reset();
                            this.rotateMatrix.preTranslate(0.5f, 0.5f);
                            this.rotateMatrix.preRotate((float) i7);
                            this.rotateMatrix.preTranslate(-0.5f, -0.5f);
                            Matrix convertMatrixToAndroidGraphicsMatrix = RendererCommon.convertMatrixToAndroidGraphicsMatrix(fArr);
                            convertMatrixToAndroidGraphicsMatrix.preConcat(this.rotateMatrix);
                            float[] convertMatrixFromAndroidGraphicsMatrix = RendererCommon.convertMatrixFromAndroidGraphicsMatrix(convertMatrixToAndroidGraphicsMatrix);
                            if (i2 == 10) {
                                this.memoryType = 10;
                                this.drawer.drawRgb(i, convertMatrixFromAndroidGraphicsMatrix, i9, i8, 0, 0, this.width, this.height, i5, i6);
                            } else {
                                this.memoryType = 11;
                                this.drawer.drawOes(i, convertMatrixFromAndroidGraphicsMatrix, i9, i8, 0, 0, this.width, this.height, i5, i6);
                            }
                            this.outputFrameRotation = 0;
                            this.eglBase.swapBuffers();
                            this.eglBase.detachCurrent();
                            return true;
                        }
                    }
                    i8 = i3;
                    i9 = i4;
                    this.rotateMatrix.reset();
                    this.rotateMatrix.preTranslate(0.5f, 0.5f);
                    this.rotateMatrix.preRotate((float) i7);
                    this.rotateMatrix.preTranslate(-0.5f, -0.5f);
                    Matrix convertMatrixToAndroidGraphicsMatrix2 = RendererCommon.convertMatrixToAndroidGraphicsMatrix(fArr);
                    convertMatrixToAndroidGraphicsMatrix2.preConcat(this.rotateMatrix);
                    float[] convertMatrixFromAndroidGraphicsMatrix2 = RendererCommon.convertMatrixFromAndroidGraphicsMatrix(convertMatrixToAndroidGraphicsMatrix2);
                    if (i2 == 10) {
                    }
                    this.outputFrameRotation = 0;
                    this.eglBase.swapBuffers();
                    this.eglBase.detachCurrent();
                    return true;
                } catch (RuntimeException e) {
                    Logging.m3301e(TAG, "encodeTexture failed", e);
                    return false;
                }
            }
            if (z) {
                Logging.m3303i(TAG, "Sync frame request");
            }
            Bundle bundle = new Bundle();
            bundle.putInt("request-sync", 0);
            this.mediaCodec.setParameters(bundle);
            this.lastKeyFrameTimeMs = elapsedRealtime;
            Logging.m3298d(TAG, "enter encodeTexture:" + i3 + "x" + i4 + "->" + this.width + "x" + this.height);
            this.eglBase.makeCurrent();
            GLES20.glClear(16384);
            if (i7 != 90) {
            }
            i8 = i3;
            i9 = i4;
            this.rotateMatrix.reset();
            this.rotateMatrix.preTranslate(0.5f, 0.5f);
            this.rotateMatrix.preRotate((float) i7);
            this.rotateMatrix.preTranslate(-0.5f, -0.5f);
            Matrix convertMatrixToAndroidGraphicsMatrix22 = RendererCommon.convertMatrixToAndroidGraphicsMatrix(fArr);
            convertMatrixToAndroidGraphicsMatrix22.preConcat(this.rotateMatrix);
            float[] convertMatrixFromAndroidGraphicsMatrix22 = RendererCommon.convertMatrixFromAndroidGraphicsMatrix(convertMatrixToAndroidGraphicsMatrix22);
            if (i2 == 10) {
            }
            this.outputFrameRotation = 0;
            this.eglBase.swapBuffers();
            this.eglBase.detachCurrent();
            return true;
        }
    }

    /* access modifiers changed from: package-private */
    public void release() {
        Logging.m3303i(TAG, "Java releaseEncoder");
        if (!this.useAsyncMode) {
            releaseEncoderTask();
            return;
        }
        synchronized (this.inputBufferLock) {
            this.availableInputIndexes.clear();
            if (this.asyncEncoderCallback != null) {
                this.asyncEncoderCallback.stale = true;
            }
        }
        Handler handler = this.asyncEncoderHandler;
        if (handler == null) {
            Logging.m3300e(TAG, "release: null async handler, not initialized?");
        } else {
            handler.post(new Runnable() {
                /* class p114io.agora.rtc.video.MediaCodecVideoEncoder.RunnableC49314 */

                public void run() {
                    MediaCodecVideoEncoder.this.releaseEncoderTask();
                }
            });
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void releaseEncoderTask() {
        boolean z;
        if (!this.isInitialized) {
            Logging.m3300e(TAG, "releaseEncoderTask: encoder is not initialized!");
            return;
        }
        final AnonymousClass1CaughtException r0 = new Object() {
            /* class p114io.agora.rtc.video.MediaCodecVideoEncoder.AnonymousClass1CaughtException */

            /* renamed from: e */
            Exception f3011e;
        };
        if (this.mediaCodec != null) {
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            new Thread(new Runnable() {
                /* class p114io.agora.rtc.video.MediaCodecVideoEncoder.RunnableC49325 */

                public void run() {
                    Logging.m3303i(MediaCodecVideoEncoder.TAG, "Java releaseEncoder on release thread");
                    try {
                        MediaCodecVideoEncoder.this.mediaCodec.stop();
                    } catch (Exception e) {
                        Logging.m3301e(MediaCodecVideoEncoder.TAG, "Media encoder stop failed", e);
                    }
                    try {
                        MediaCodecVideoEncoder.this.mediaCodec.release();
                    } catch (Exception e2) {
                        Logging.m3301e(MediaCodecVideoEncoder.TAG, "Media encoder release failed", e2);
                        r0.f3011e = e2;
                    }
                    Logging.m3303i(MediaCodecVideoEncoder.TAG, "Java releaseEncoder on release thread done");
                    countDownLatch.countDown();
                }
            }).start();
            if (!ThreadUtils.awaitUninterruptibly(countDownLatch, 3000)) {
                Logging.m3300e(TAG, "Media encoder release timeout");
                z = true;
            } else {
                z = false;
            }
            this.mediaCodec = null;
        } else {
            z = false;
        }
        this.mediaCodecThread = null;
        this.isInitialized = false;
        GlRectDrawer glRectDrawer = this.drawer;
        if (glRectDrawer != null) {
            glRectDrawer.release();
            this.drawer = null;
        }
        EglBase eglBase2 = this.eglBase;
        if (eglBase2 != null) {
            eglBase2.release();
            this.eglBase = null;
        }
        Surface surface = this.inputSurface;
        if (surface != null) {
            surface.release();
            this.inputSurface = null;
        }
        runningInstance = null;
        if (z) {
            codecErrors++;
            if (errorCallback != null) {
                Logging.m3300e(TAG, "Invoke codec error callback. Errors: " + codecErrors);
                errorCallback.onMediaCodecVideoEncoderCriticalError(codecErrors);
            }
            throw new RuntimeException("Media encoder release timeout.");
        }
        Exception exc = r0.f3011e;
        if (exc == null) {
            Logging.m3303i(TAG, "Java releaseEncoder done");
            return;
        }
        RuntimeException runtimeException = new RuntimeException(exc);
        runtimeException.setStackTrace(ThreadUtils.concatStackTraces(r0.f3011e.getStackTrace(), runtimeException.getStackTrace()));
        throw runtimeException;
    }

    private static boolean checkMinSDKVersion(String str, boolean z) {
        if (z) {
            return Build.VERSION.SDK_INT >= 19;
        }
        if (str.startsWith("OMX.qcom.")) {
            if (Build.VERSION.SDK_INT >= 19) {
                return true;
            }
            return false;
        } else if (str.startsWith("OMX.MTK.")) {
            if (Build.VERSION.SDK_INT >= 21) {
                return true;
            }
            return false;
        } else if (str.startsWith("OMX.Exynos.")) {
            if (Build.VERSION.SDK_INT >= 21) {
                return true;
            }
            return false;
        } else if (str.startsWith("OMX.IMG.TOPAZ.")) {
            if (Build.VERSION.SDK_INT >= 21) {
                return true;
            }
            return false;
        } else if (str.startsWith("OMX.k3.")) {
            if (Build.VERSION.SDK_INT >= 21) {
                return true;
            }
            return false;
        } else if (Build.VERSION.SDK_INT >= 21) {
            return true;
        } else {
            return false;
        }
    }

    private ChipProperties getChipProperties(String str, int i) {
        if (str.startsWith("OMX.qcom.")) {
            if (Arrays.asList(H264_HW_QCOM_EXCEPTION_MODELS).contains(Build.MODEL.toLowerCase())) {
                Logging.m3305w(TAG, "Qcom Exception Model: " + Build.MODEL);
                this.qcomExceptionModel = true;
                return new ChipProperties(str, BitrateAdjustmentType.NO_ADJUSTMENT, true, i, i, 21);
            }
            this.qcomExceptionModel = false;
            return new ChipProperties(str, BitrateAdjustmentType.NO_ADJUSTMENT, false, i, i, 21);
        } else if (str.startsWith("OMX.MTK.")) {
            String str2 = Build.HARDWARE;
            Logging.m3303i(TAG, "MTK hardware: " + str2);
            if (str2.equalsIgnoreCase("mt6763") || str2.equalsIgnoreCase("mt6763t")) {
                return new ChipProperties(str, BitrateAdjustmentType.NO_ADJUSTMENT, false, i, i, 21);
            }
            if (Arrays.asList(MTK_NO_ADJUSTMENT_MODELS).contains(Build.MODEL)) {
                return new ChipProperties(str, BitrateAdjustmentType.NO_ADJUSTMENT, false, i, i, 21);
            }
            if (str2.equalsIgnoreCase("mt6735")) {
                return new ChipProperties(str, BitrateAdjustmentType.ACTUAL_FRAMERATE_ADJUSTMENT, false, i, i, Integer.MAX_VALUE);
            }
            return new ChipProperties(str, BitrateAdjustmentType.ACTUAL_FRAMERATE_ADJUSTMENT, false, i, i, 21);
        } else if (str.startsWith("OMX.Exynos.")) {
            if (Build.MODEL.equalsIgnoreCase("MX4 Pro")) {
                return new ChipProperties(str, BitrateAdjustmentType.ACTUAL_FRAMERATE_ADJUSTMENT, false, i, i, Integer.MAX_VALUE);
            }
            if (Build.MANUFACTURER.equalsIgnoreCase("vivo") && Build.MODEL.equalsIgnoreCase("V1938CT")) {
                return new ChipProperties(str, BitrateAdjustmentType.ACTUAL_FRAMERATE_ADJUSTMENT, false, i, i, 21);
            }
            if (this.settingCodecParameterForExynos <= 0 || Build.VERSION.SDK_INT <= 28) {
                return new ChipProperties(str, BitrateAdjustmentType.FRAMERATE_ADJUSTMENT, false, 30, 30, 21);
            }
            return new ChipProperties(str, BitrateAdjustmentType.ACTUAL_FRAMERATE_ADJUSTMENT, false, i, i, 21);
        } else if (str.startsWith("OMX.IMG.TOPAZ.")) {
            if (Build.HARDWARE.equalsIgnoreCase("hi6250")) {
                return new ChipProperties(str, BitrateAdjustmentType.ACTUAL_FRAMERATE_ADJUSTMENT, false, i, i, Integer.MAX_VALUE);
            }
            return new ChipProperties(str, BitrateAdjustmentType.FRAMERATE_ADJUSTMENT, false, 30, 30, Integer.MAX_VALUE);
        } else if (str.startsWith("OMX.hisi.")) {
            return new ChipProperties(str, BitrateAdjustmentType.ACTUAL_FRAMERATE_ADJUSTMENT, false, i, i, Integer.MAX_VALUE);
        } else {
            if (str.startsWith("OMX.k3.")) {
                return new ChipProperties(str, BitrateAdjustmentType.FRAMERATE_ADJUSTMENT, false, 30, 30, 21);
            }
            if (str.startsWith("OMX.amlogic.")) {
                Logging.m3303i(TAG, "getChipProperties for amlogic");
                return new ChipProperties(str, BitrateAdjustmentType.FRAMERATE_ADJUSTMENT, false, 30, 30, Integer.MAX_VALUE);
            } else if (str.startsWith("OMX.rk.")) {
                return new ChipProperties(str, BitrateAdjustmentType.FRAMERATE_ADJUSTMENT, false, 30, 30, Integer.MAX_VALUE);
            } else {
                Logging.m3303i(TAG, "getChipProperties from unsupported chip list");
                return new ChipProperties(str, BitrateAdjustmentType.NO_ADJUSTMENT, false, i, i, 23);
            }
        }
    }

    private int convertBitRate(int i, int i2) {
        ChipProperties chipProperties2 = this.chipProperties;
        if (chipProperties2.bitrateAdjustmentType == BitrateAdjustmentType.FRAMERATE_ADJUSTMENT) {
            i = (i * chipProperties2.baseFrameRate) / i2;
        }
        int i3 = this.settingBitrateFactor;
        if (i3 <= 0) {
            i3 = (this.chipProperties.chipName.startsWith("OMX.rk.") || this.type == VideoCodecType.VIDEO_CODEC_H265) ? 1000 : this.chipProperties.chipName.startsWith("OMX.qcom.") ? KBPS_TO_BPS_FACTOR_QCOM : 900;
        }
        return i3 * i;
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private int setRates(final int i, final int i2) {
        Logging.m3298d(TAG, "Bwe setRates: " + i + " Kbps");
        if (this.useAsyncMode && !isOnAsyncHandlerThread()) {
            Handler handler = this.asyncEncoderHandler;
            if (handler == null) {
                Logging.m3300e(TAG, "setRates: null async handler, not initialized?");
                return 0;
            }
            handler.post(new Runnable() {
                /* class p114io.agora.rtc.video.MediaCodecVideoEncoder.RunnableC49336 */

                public void run() {
                    int rates = MediaCodecVideoEncoder.this.setRates(i, i2);
                    Logging.m3303i(MediaCodecVideoEncoder.TAG, "setRates async, ret: " + rates);
                    MediaCodecVideoEncoder mediaCodecVideoEncoder = MediaCodecVideoEncoder.this;
                    mediaCodecVideoEncoder.onAsyncSetRatesResult(mediaCodecVideoEncoder.nativeHandle, rates);
                }
            });
            return 1;
        } else if (!this.isInitialized) {
            Logging.m3300e(TAG, "setRates: encoder is not initialized!");
            return 0;
        } else {
            boolean z = i2 > 0 && i2 != this.lastSetFps;
            if (i2 <= 0) {
                i2 = this.lastSetFps;
            }
            this.lastSetFps = i2;
            int convertBitRate = convertBitRate(i, this.lastSetFps);
            if (z) {
                try {
                    if (this.settingAdjustmentReset > 0 || this.chipProperties.bitrateAdjustmentType == BitrateAdjustmentType.ACTUAL_FRAMERATE_ADJUSTMENT) {
                        this.converted_bps = convertBitRate;
                        return 0;
                    }
                } catch (IllegalStateException e) {
                    Logging.m3301e(TAG, "setRates failed", e);
                    return 0;
                }
            }
            if (convertBitRate > this.converted_bps) {
                this.converted_bps = convertBitRate;
                Bundle bundle = new Bundle();
                bundle.putInt("video-bitrate", this.converted_bps);
                this.mediaCodec.setParameters(bundle);
                Logging.m3303i(TAG, "setRates up to : " + this.converted_bps + " bps(converted) " + this.lastSetFps + " fps");
                return 1;
            }
            if (convertBitRate < this.converted_bps - (this.chipProperties.chipName.startsWith("OMX.qcom.") ? (!this.qcomExceptionModel && this.converted_bps <= 200000) ? 15000 : 25000 : 0)) {
                this.converted_bps = convertBitRate;
                if (this.chipProperties.isNeedResetWhenDownBps) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    if (elapsedRealtime - this.lastResetForQcomTimeMs < 2000) {
                        return 2;
                    }
                    this.lastResetForQcomTimeMs = elapsedRealtime;
                    return 0;
                }
                Bundle bundle2 = new Bundle();
                bundle2.putInt("video-bitrate", this.converted_bps);
                this.mediaCodec.setParameters(bundle2);
                Logging.m3303i(TAG, "setRates down to : " + this.converted_bps + " bps(converted) " + this.lastSetFps + " fps");
            }
            return 1;
        }
    }

    /* renamed from: io.agora.rtc.video.MediaCodecVideoEncoder$InputBufferInfo */
    static class InputBufferInfo {
        public final ByteBuffer buffer;
        public final int index;

        public InputBufferInfo(int i, ByteBuffer byteBuffer) {
            this.index = i;
            this.buffer = byteBuffer;
        }
    }

    /* access modifiers changed from: package-private */
    @TargetApi(21)
    public InputBufferInfo dequeueInputBufferAvailable() {
        InputBufferInfo inputBufferInfo;
        synchronized (this.inputBufferLock) {
            Iterator<Integer> it = this.availableInputIndexes.iterator();
            if (!it.hasNext()) {
                Logging.m3300e(TAG, "no input buffer available");
                inputBufferInfo = new InputBufferInfo(-1, null);
            } else {
                try {
                    int intValue = it.next().intValue();
                    it.remove();
                    inputBufferInfo = new InputBufferInfo(intValue, this.mediaCodec.getInputBuffer(intValue));
                } catch (IllegalStateException e) {
                    Logging.m3300e(TAG, "codec exception: " + e.getMessage());
                    inputBufferInfo = new InputBufferInfo(-2, null);
                }
            }
        }
        return inputBufferInfo;
    }

    /* access modifiers changed from: package-private */
    @Deprecated
    public int dequeueInputBuffer() {
        try {
            return this.mediaCodec.dequeueInputBuffer(0);
        } catch (IllegalStateException e) {
            Logging.m3301e(TAG, "dequeueIntputBuffer failed", e);
            return -2;
        }
    }

    /* access modifiers changed from: package-private */
    /* renamed from: io.agora.rtc.video.MediaCodecVideoEncoder$OutputBufferInfo */
    public static class OutputBufferInfo {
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

    /* access modifiers changed from: package-private */
    @Deprecated
    public OutputBufferInfo dequeueOutputBuffer() {
        try {
            MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
            int dequeueOutputBuffer = this.mediaCodec.dequeueOutputBuffer(bufferInfo, 0);
            if (dequeueOutputBuffer >= 0) {
                if ((bufferInfo.flags & 2) != 0) {
                    Logging.m3298d(TAG, "Config frame generated. Offset: " + bufferInfo.offset + ". Size: " + bufferInfo.size);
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
                throw new RuntimeException("dequeueOutputBuffer: " + dequeueOutputBuffer);
            }
        } catch (IllegalStateException e) {
            Logging.m3301e(TAG, "dequeueOutputBuffer failed", e);
            return new OutputBufferInfo(-1, null, false, -1, 0);
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private OutputBufferInfo createOutputBufferInfo(MediaCodec.BufferInfo bufferInfo, int i, ByteBuffer byteBuffer) {
        VideoCodecType videoCodecType;
        byteBuffer.position(bufferInfo.offset);
        byteBuffer.limit(bufferInfo.offset + bufferInfo.size);
        boolean z = (bufferInfo.flags & 1) != 0;
        if (z) {
            Logging.m3298d(TAG, "Sync frame generated");
        }
        if (!z || ((videoCodecType = this.type) != VideoCodecType.VIDEO_CODEC_H264 && videoCodecType != VideoCodecType.VIDEO_CODEC_H265)) {
            return new OutputBufferInfo(i, byteBuffer.slice(), z, bufferInfo.presentationTimeUs, bufferInfo.size);
        }
        Logging.m3298d(TAG, "Appending config frame of size " + this.configData.capacity() + " to output buffer with offset " + bufferInfo.offset + ", size " + bufferInfo.size);
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(this.configData.capacity() + bufferInfo.size);
        this.configData.rewind();
        allocateDirect.put(this.configData);
        allocateDirect.put(byteBuffer);
        allocateDirect.position(0);
        return new OutputBufferInfo(i, allocateDirect, z, bufferInfo.presentationTimeUs, bufferInfo.size + this.configData.capacity());
    }

    /* access modifiers changed from: package-private */
    @Deprecated
    public boolean releaseOutputBuffer(int i) {
        try {
            this.mediaCodec.releaseOutputBuffer(i, false);
            return true;
        } catch (IllegalStateException e) {
            Logging.m3301e(TAG, "releaseOutputBuffer failed", e);
            return false;
        }
    }

    /* access modifiers changed from: package-private */
    public void dumpIntoFile(OutputBufferInfo outputBufferInfo, VideoCodecType videoCodecType) {
        String format;
        if (this.fos == null) {
            try {
                if (videoCodecType == VideoCodecType.VIDEO_CODEC_H264) {
                    format = String.format("/sdcard/java_dump_video_%d_%d.h264", Integer.valueOf(this.width), Integer.valueOf(this.height));
                } else if (videoCodecType == VideoCodecType.VIDEO_CODEC_H265) {
                    format = String.format("/sdcard/java_dump_video_%d_%d.h265", Integer.valueOf(this.width), Integer.valueOf(this.height));
                } else {
                    format = String.format("/sdcard/java_dump_video_%d_%d.raw", Integer.valueOf(this.width), Integer.valueOf(this.height));
                }
                this.fos = new FileOutputStream(format, true);
            } catch (Exception unused) {
                Logging.m3303i(TAG, "dumpIntoFile: failed to open " + ((String) null));
                return;
            }
        }
        if (outputBufferInfo != null && outputBufferInfo.index >= 0) {
            Logging.m3303i(TAG, "Dump nal: " + outputBufferInfo.buffer);
            try {
                byte[] bArr = new byte[outputBufferInfo.buffer.remaining()];
                outputBufferInfo.buffer.get(bArr);
                this.fos.write(bArr, 0, outputBufferInfo.size);
            } catch (Exception e) {
                Logging.m3301e(TAG, "Run: 4.1 Exception ", e);
            }
        }
    }

    /* access modifiers changed from: private */
    @TargetApi(21)
    /* renamed from: io.agora.rtc.video.MediaCodecVideoEncoder$MediaCodecEncoderCallback */
    public class MediaCodecEncoderCallback extends MediaCodec.Callback {
        boolean stale;

        private MediaCodecEncoderCallback() {
            this.stale = false;
        }

        public void onInputBufferAvailable(MediaCodec mediaCodec, int i) {
            if (MediaCodecVideoEncoder.this.isInitialized) {
                synchronized (MediaCodecVideoEncoder.this.inputBufferLock) {
                    if (!this.stale) {
                        MediaCodecVideoEncoder.this.availableInputIndexes.add(Integer.valueOf(i));
                    }
                }
            }
        }

        public void onOutputBufferAvailable(MediaCodec mediaCodec, int i, MediaCodec.BufferInfo bufferInfo) {
            if (!MediaCodecVideoEncoder.this.isInitialized) {
                Logging.m3305w(MediaCodecVideoEncoder.TAG, "discarding output since encoder is released!");
                return;
            }
            try {
                ByteBuffer outputBuffer = MediaCodecVideoEncoder.this.mediaCodec.getOutputBuffer(i);
                if (outputBuffer == null) {
                    Logging.m3300e(MediaCodecVideoEncoder.TAG, "failed to get output buffer, index: " + i);
                    return;
                }
                try {
                    if ((bufferInfo.flags & 2) != 0) {
                        Logging.m3298d(MediaCodecVideoEncoder.TAG, "[async] Config frame generated. Offset: " + bufferInfo.offset + ". Size: " + bufferInfo.size);
                        MediaCodecVideoEncoder.this.configData = ByteBuffer.allocateDirect(bufferInfo.size);
                        MediaCodecVideoEncoder.this.configData.put(outputBuffer);
                    } else {
                        MediaCodecVideoEncoder.this.onAsyncEncodeFrameResult(MediaCodecVideoEncoder.this.nativeHandle, true, MediaCodecVideoEncoder.this.createOutputBufferInfo(bufferInfo, i, outputBuffer));
                    }
                } catch (Exception e) {
                    Logging.m3301e(MediaCodecVideoEncoder.TAG, "handle output buffer error", e);
                }
                MediaCodecVideoEncoder.this.mediaCodec.releaseOutputBuffer(i, false);
            } catch (IllegalStateException e2) {
                Logging.m3301e(MediaCodecVideoEncoder.TAG, "getOutputBuffer exception, index: " + i, e2);
            }
        }

        public void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
            Logging.m3300e(MediaCodecVideoEncoder.TAG, "onError " + codecException);
        }

        public void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
            Logging.m3305w(MediaCodecVideoEncoder.TAG, "onOutputFormatChanged " + mediaFormat);
        }
    }

    public static boolean isQcomHWEncoder() {
        String str = codecOmxName;
        if (str == null || str.startsWith("OMX.qcom.")) {
            Logging.m3303i(TAG, "Qualcomm HW encoder true");
            return true;
        }
        Logging.m3303i(TAG, "Qualcomm HW encoder false");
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

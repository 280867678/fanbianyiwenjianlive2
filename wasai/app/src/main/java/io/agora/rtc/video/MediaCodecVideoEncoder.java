package io.agora.rtc.video;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.graphics.Matrix;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Range;
import android.view.Surface;
import com.p416ut.device.AidConstants;
import com.zhihu.matisse.filter.Filter;
import io.agora.rtc.internal.Logging;
import io.agora.rtc.p468gl.EglBase;
import io.agora.rtc.p468gl.EglBase10;
import io.agora.rtc.p468gl.EglBase14;
import io.agora.rtc.p468gl.GlRectDrawer;
import io.agora.rtc.p468gl.RendererCommon;
import io.agora.rtc.p468gl.VideoFrame;
import io.agora.rtc.utils.ThreadUtils;
import java.io.FileOutputStream;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import javax.microedition.khronos.egl.EGLContext;

@TargetApi(19)
/* loaded from: classes2.dex */
public class MediaCodecVideoEncoder extends MediaCodecBase {
    private static final int BASE_FRAME_RATE_FOR_AMLOGIC = 30;
    private static final int BASE_FRAME_RATE_FOR_EXYNOS = 30;
    private static final int BASE_FRAME_RATE_FOR_HIS_HISI = 30;
    private static final int BASE_FRAME_RATE_FOR_HIS_K3 = 30;
    private static final int BASE_FRAME_RATE_FOR_HIS_TOPAZ = 30;
    private static final int BASE_FRAME_RATE_FOR_MTK = 30;
    private static final int DEQUEUE_TIMEOUT = 0;
    private static final String H264_MIME_TYPE = "video/avc";
    private static final String H265_MIME_TYPE = "video/hevc";
    private static final int INT_INTERVAL_UPPER_LIMIT = 100;
    private static final int INT_SETTING_INTERVAL_VALUE = 10;
    private static final int KBPS_TO_BPS_FACTOR = 900;
    private static final int KBPS_TO_BPS_FACTOR_QCOM = 950;
    private static final int MEDIA_CODEC_RELEASE_TIMEOUT_MS = 3000;
    private static final String TAG = "MediaCodecVideoEncoder";
    private static final boolean VERBOSE = false;
    private static final int VIDEO_ControlRateConstant = 2;
    private static final int VIDEO_ControlRateVariable = 1;
    private static final String VP8_MIME_TYPE = "video/x-vnd.on2.vp8";
    private static final String VP9_MIME_TYPE = "video/x-vnd.on2.vp9";
    private static int codecErrors;
    private static MediaCodecVideoEncoderErrorCallback errorCallback;
    private int SDKVer;
    private MediaCodecEncoderCallback asyncEncoderCallback;
    private int bitrateAdjustmentType;
    private String codecName;
    private int colorFormat;
    private int converted_bps;
    private String cpuModel;
    private HandlerThread dedicatedHandlerThread;
    private String deviceModel;
    private GlRectDrawer drawer;
    private EglBase eglBase;
    private int height;
    private Surface inputSurface;
    private int lastSetFps;
    private MediaCodec mediaCodec;
    private long nativeHandle;
    @Deprecated
    private ByteBuffer[] outputBuffers;
    private int outputFrameRotation;
    private VideoCodecType type;
    private int width;
    private static Set<String> hwEncoderDisabledTypes = new HashSet();
    private static String codecOmxName = null;
    private static final String[] supportedVp8HwCodecPrefixes = {"OMX.qcom.", "OMX.Intel."};
    private static final String[] supportedVp9HwCodecPrefixes = {"OMX.qcom."};
    private static final String[] supportedH264HwCodecPrefixes = {"OMX.qcom.", "OMX.Exynos.", "OMX.MTK.", "OMX.IMG.TOPAZ.", "OMX.hisi.", "OMX.k3.", "OMX.amlogic.", "OMX.rk.", "OMX.MS."};
    private static final String[] supportedH265HwCodecPrefixes = {"OMX.qcom.", "OMX.Exynos.", "OMX.MTK.", "OMX.IMG.TOPAZ.", "OMX.hisi.", "OMX.k3.", "OMX.amlogic.", "OMX.rk."};
    private static final String[] H264_HW_EXCEPTION_MODELS = {"SAMSUNG-SGH-I337", "Nexus 7", "Nexus 4", "P6-C00", "HM 2A", "XT105", "XT109", "XT1060"};
    private static final String[] H264_HW_QCOM_EXCEPTION_MODELS = {"mi note lte", "redmi note 4x", "1605-a01", "aosp on hammerhead", "lm-x210", "oppo r9s"};
    private static final String[] MTK_NO_ADJUSTMENT_MODELS = {"vivo y83a", "vivo x21i", "vivo X21i A"};
    private static final String[] INTERVAL_HW_EXCEPTION_MODELS = {"vivo X21A", "MI 8", "MI 6"};
    private static final String[] H265_HW_EXCEPTION_MODELS = new String[0];
    private static final String[] H265_HW_EXCEPTION_HARDWARES = {"mt6771", "mt6762"};
    private static final String[] ASYNC_EXCLUDED_MODELS = {"SM-G7810"};
    private static final int COLOR_QCOM_FORMATYUV420PackedSemiPlanar32m = 2141391876;
    private static final int[] supportedColorList = {19, 21, 2141391872, COLOR_QCOM_FORMATYUV420PackedSemiPlanar32m};
    private static final int[] supportedSurfaceColorList = {2130708361};
    private static int mH264SupportProfileHigh = 0;
    private final Matrix rotateMatrix = new Matrix();
    private boolean useAsyncMode = false;
    private Handler dedicatedHandler = null;
    private boolean isInitialized = false;
    private final Object callbackLock = new Object();
    private final LinkedHashSet<Integer> availableInputIndexes = new LinkedHashSet<>();
    private ByteBuffer configData = null;
    private long lastKeyFrameTimeMs = 0;
    private int keyFrameIntervalInMsec = 0;
    private boolean hasPendingKeyFrame = false;
    private int keyFrameEncodeMinInterval = 100;
    private long lastResetForQcomTimeMs = 0;
    private boolean qcomExceptionModel = false;
    private int profile = 66;
    private int supportCodecs = 0;
    private int maxSupportedWidth = 32768;
    private int maxSupportedHeight = 32768;
    private int minSupportedWidth = 2;
    private int minSupportedHeight = 2;
    private int maxSupportedBitrate = 0;
    private int minSupportedBitrate = 0;
    private int widthAlignment = 16;
    private int heightAlignment = 4;
    private int memoryType = 0;
    private int bitrateMode = 2;
    private boolean eglAttachedOnDedicatedThread = false;
    private int settingMaxWidth = -1;
    private int settingMaxHeight = -1;
    private int settingMaxFPS = -1;
    private int settingHighProfile = -1;
    private int settingBitrateMode = -1;
    private int settingBitrateAdjustmentType = -1;
    private int settingBitrateBaseFPS = -1;
    private int settingBitrateFactor = -1;
    private int settingAdjustmentReset = -1;
    private String settingInitConfs = null;
    private String settingAdjustmentConfs = null;
    private int settingCodecParameterForExynos = -1;
    private ChipProperties chipProperties = null;
    private FileOutputStream fos = null;

    /* loaded from: classes2.dex */
    public enum BitrateAdjustmentType {
        NO_ADJUSTMENT,
        FRAMERATE_ADJUSTMENT,
        ACTUAL_FRAMERATE_ADJUSTMENT,
        DYNAMIC_ADJUSTMENT
    }

    /* loaded from: classes2.dex */
    public interface MediaCodecVideoEncoderErrorCallback {
        void onMediaCodecVideoEncoderCriticalError(int i);
    }

    /* loaded from: classes2.dex */
    public enum VideoCodecType {
        VIDEO_CODEC_VP8,
        VIDEO_CODEC_VP9,
        VIDEO_CODEC_H264,
        VIDEO_CODEC_H265
    }

    /* JADX INFO: Access modifiers changed from: private */
    public native void onAsyncEncodeFrameResult(long j, boolean z, OutputBufferInfo outputBufferInfo);

    private int supportedEncoderConfig(int i, int i2, int i3, int i4) {
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void verboseLog(String str) {
    }

    public static boolean isAsyncModeSupported() {
        return Build.VERSION.SDK_INT >= 23 && !Arrays.asList(ASYNC_EXCLUDED_MODELS).contains(Build.MODEL);
    }

    public static void setErrorCallback(MediaCodecVideoEncoderErrorCallback mediaCodecVideoEncoderErrorCallback) {
        Logging.m117d(TAG, "Set error callback");
        errorCallback = mediaCodecVideoEncoderErrorCallback;
    }

    public static void disableVp8HwCodec() {
        Logging.m110w(TAG, "VP8 encoding is disabled by application.");
        hwEncoderDisabledTypes.add(VP8_MIME_TYPE);
    }

    public static void disableVp9HwCodec() {
        Logging.m110w(TAG, "VP9 encoding is disabled by application.");
        hwEncoderDisabledTypes.add(VP9_MIME_TYPE);
    }

    public static void disableH264HwCodec() {
        Logging.m110w(TAG, "H.264 encoding is disabled by application.");
        hwEncoderDisabledTypes.add(H264_MIME_TYPE);
    }

    public static void disableH265HwCodec() {
        Logging.m110w(TAG, "H.265 encoding is disabled by application.");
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
            if (!hwEncoderDisabledTypes.contains(H264_MIME_TYPE)) {
                return findHwEncoder(H264_MIME_TYPE, supportedH264HwCodecPrefixes, supportedColorList) != null;
            }
            return false;
        } catch (Exception unused) {
            Logging.m115e(TAG, "isH264HwSupported failed!");
            return false;
        }
    }

    public static boolean isH265HwSupported() {
        try {
            if (!hwEncoderDisabledTypes.contains(H265_MIME_TYPE)) {
                return findHwEncoder(H265_MIME_TYPE, supportedH265HwCodecPrefixes, supportedColorList) != null;
            }
            return false;
        } catch (Exception unused) {
            Logging.m115e(TAG, "isH265HwSupported failed!");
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
            if (!hwEncoderDisabledTypes.contains(H264_MIME_TYPE)) {
                return findHwEncoder(H264_MIME_TYPE, supportedH264HwCodecPrefixes, supportedSurfaceColorList) != null;
            }
            return false;
        } catch (Exception unused) {
            Logging.m115e(TAG, "isH264HwSupportedUsingTextures failed!");
            return false;
        }
    }

    public static boolean isH265HwSupportedUsingTextures() {
        try {
            if (!hwEncoderDisabledTypes.contains(H265_MIME_TYPE)) {
                return findHwEncoder(H265_MIME_TYPE, supportedH265HwCodecPrefixes, supportedSurfaceColorList) != null;
            }
            return false;
        } catch (Exception unused) {
            Logging.m115e(TAG, "isH265HwSupportedUsingTextures failed!");
            return false;
        }
    }

    private static boolean isA50OrHigher() {
        return Build.VERSION.SDK_INT >= 21;
    }

    public static int isH264HwHighProfileSupported() {
        return mH264SupportProfileHigh;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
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

    /* JADX WARN: Multi-variable type inference failed */
    private static EncoderProperties do_findHwEncoder(String str, String[] strArr, int[] iArr) {
        String str2;
        int[] iArr2;
        EncoderProperties encoderProperties = null;
        if (Build.VERSION.SDK_INT < 19) {
            return null;
        }
        int i = 2130708361;
        boolean z = iArr[0] == 2130708361;
        Logging.m112i(TAG, "Model: " + Build.MODEL + ", hardware: " + Build.HARDWARE);
        if (str.equals(H264_MIME_TYPE)) {
            if (Arrays.asList(H264_HW_EXCEPTION_MODELS).contains(Build.MODEL)) {
                Logging.m110w(TAG, "Model: " + Build.MODEL + " has black listed H.264 encoder.");
                return null;
            } else if (Build.HARDWARE.equalsIgnoreCase("kirin970") && !z) {
                return null;
            }
        } else if (str.equals(H265_MIME_TYPE) && Arrays.asList(H265_HW_EXCEPTION_HARDWARES).contains(Build.HARDWARE)) {
            Logging.m110w(TAG, "Hardware: " + Build.HARDWARE + " has black listed H.265 encoder.");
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
                if (str2 == 0) {
                    continue;
                } else if (!checkMinSDKVersion(str2, z)) {
                    Logging.m115e(TAG, "Check min sdk version failed, " + str2);
                } else {
                    Logging.m112i(TAG, "Found candidate encoder " + str2);
                    if (str2.startsWith("OMX.") || z) {
                        codecOmxName = str2;
                        MediaCodecInfo.CodecCapabilities capabilitiesForType = codecInfoAt.getCapabilitiesForType(str);
                        if (str.equals(H264_MIME_TYPE)) {
                            for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : capabilitiesForType.profileLevels) {
                                if (codecProfileLevel.profile == 8) {
                                    mH264SupportProfileHigh = 1;
                                }
                            }
                        }
                        if (!str2.startsWith("OMX.amlogic.")) {
                            String str3 = "   Color:";
                            boolean z2 = false;
                            for (int i4 : capabilitiesForType.colorFormats) {
                                if (21 == i4) {
                                    z2 = true;
                                }
                                str3 = str3 + " 0x" + Integer.toHexString(i4) + ", ";
                            }
                            Logging.m117d(TAG, str3);
                            for (int i5 : iArr) {
                                for (int i6 : capabilitiesForType.colorFormats) {
                                    if (i6 == i5) {
                                        if (i6 == 19 && z2 && (str2.startsWith("OMX.IMG.TOPAZ.") || str2.startsWith("OMX.hisi.") || str2.startsWith("OMX.k3."))) {
                                            Logging.m112i(TAG, "TOPAZ,force use COLOR_FormatYUV420SemiPlanar");
                                            Logging.m112i(TAG, "Found target encoder for mime " + str + " : " + str2 + ". Color: 0x" + Integer.toHexString(21));
                                            return new EncoderProperties(str2, 21, true);
                                        } else {
                                            Logging.m112i(TAG, "Found target encoder for mime " + str + " : " + str2 + ". Color: 0x" + Integer.toHexString(i6));
                                            return new EncoderProperties(str2, i6, true);
                                        }
                                    }
                                }
                            }
                            continue;
                        } else if (z) {
                            return new EncoderProperties(str2, i, true);
                        } else {
                            return new EncoderProperties(str2, 19, true);
                        }
                    }
                }
            }
            i2++;
            encoderProperties = null;
            i = 2130708361;
        }
        return encoderProperties;
    }

    private void getEncoderProperties(int i) {
        String[] supportedTypes;
        String[] strArr = {VP8_MIME_TYPE, VP9_MIME_TYPE, H264_MIME_TYPE, H265_MIME_TYPE};
        this.supportCodecs = 0;
        String str = null;
        for (int i2 = 0; i2 < MediaCodecList.getCodecCount(); i2++) {
            MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i2);
            if (codecInfoAt.isEncoder()) {
                String str2 = str;
                for (String str3 : codecInfoAt.getSupportedTypes()) {
                    if (str3.equals(VP8_MIME_TYPE)) {
                        this.supportCodecs |= 1;
                    } else if (str3.equals(H264_MIME_TYPE)) {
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
                            Logging.m112i(TAG, "max supported size:" + this.maxSupportedWidth + "x" + this.maxSupportedHeight + " min supported size:" + this.minSupportedWidth + "x" + this.minSupportedHeight + " align size: " + this.widthAlignment + "x" + this.heightAlignment + " bitrate range: " + this.maxSupportedBitrate + " -> " + this.minSupportedBitrate);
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

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class ChipProperties {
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

    /* JADX INFO: Access modifiers changed from: package-private */
    public static MediaCodec createByCodecName(String str) {
        try {
            return MediaCodec.createByCodecName(str);
        } catch (Exception e) {
            Logging.m114e(TAG, "create media encoder failed, ", e);
            return null;
        }
    }

    void nativeCreate(long j) {
        this.nativeHandle = j;
        String str = TAG;
        Logging.m112i(str, "nativeCreate handle: " + j);
    }

    void nativeDestroy() {
        Logging.m112i(TAG, "nativeDestroy");
        HandlerThread handlerThread = this.dedicatedHandlerThread;
        if (handlerThread != null) {
            handlerThread.quit();
            this.dedicatedHandlerThread = null;
        }
        this.dedicatedHandler = null;
        this.nativeHandle = 0L;
    }

    private boolean isOnDedicatedHandlerThread() {
        HandlerThread handlerThread = this.dedicatedHandlerThread;
        return handlerThread != null && handlerThread.getId() == Thread.currentThread().getId();
    }

    /* loaded from: classes2.dex */
    public static class InitParameters {
        int bitrateKbps;
        int codec;
        String customConfigJson;
        boolean fallbackToBaselineProfile;
        int fps;
        int height;
        int init_fps;
        int keyInterval;
        int profile;
        EGLContext sharedEgl10Context;
        android.opengl.EGLContext sharedEgl14Context;
        boolean useAsyncMode;
        boolean useSurface;
        int width;

        public InitParameters(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z, boolean z2, boolean z3, android.opengl.EGLContext eGLContext, EGLContext eGLContext2, String str) {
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
            this.useSurface = z3;
            this.sharedEgl14Context = eGLContext;
            this.sharedEgl10Context = eGLContext2;
            if (!TextUtils.isEmpty(str)) {
                this.customConfigJson = new String(Base64.decode(str, 0));
            }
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
            sb.append(" Encode from texture : " + this.useSurface + ",");
            sb.append(" Async mode: " + this.useAsyncMode + ".");
            StringBuilder sb3 = new StringBuilder();
            sb3.append(" Shared ctx: ");
            Object obj = this.sharedEgl14Context;
            if (obj == null) {
                obj = this.sharedEgl10Context;
            }
            sb3.append(obj);
            sb3.append(".");
            sb.append(sb3.toString());
            sb.append(" Custom config: " + this.customConfigJson);
            return sb.toString();
        }
    }

    boolean initEncoder(final InitParameters initParameters) {
        this.useAsyncMode = initParameters.useAsyncMode;
        if (this.useAsyncMode || initParameters.useSurface) {
            if (this.dedicatedHandlerThread == null) {
                this.dedicatedHandlerThread = new HandlerThread("encodeHandler");
                this.dedicatedHandlerThread.start();
            }
            this.dedicatedHandler = new Handler(this.dedicatedHandlerThread.getLooper());
        }
        Callable<Boolean> callable = new Callable<Boolean>() { // from class: io.agora.rtc.video.MediaCodecVideoEncoder.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public Boolean call() throws Exception {
                boolean doInitEncoder = MediaCodecVideoEncoder.this.doInitEncoder(initParameters);
                if (!doInitEncoder && initParameters.fallbackToBaselineProfile && initParameters.profile != 66) {
                    initParameters.profile = 66;
                    Logging.m110w(MediaCodecVideoEncoder.TAG, "Init encoder: retry with baseline profile");
                    doInitEncoder = MediaCodecVideoEncoder.this.doInitEncoder(initParameters);
                }
                return Boolean.valueOf(doInitEncoder);
            }
        };
        boolean z = false;
        Handler handler = this.dedicatedHandler;
        if (handler != null) {
            z = ((Boolean) ThreadUtils.invokeAtFrontUninterruptibly(handler, callable)).booleanValue();
        } else {
            try {
                z = callable.call().booleanValue();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        String str = TAG;
        StringBuilder sb = new StringBuilder();
        sb.append("Init encoder done: ");
        sb.append(z ? "success" : "failed");
        Logging.m112i(str, sb.toString());
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean doInitEncoder(InitParameters initParameters) {
        if (this.isInitialized) {
            Logging.m110w(TAG, "already initialized!");
            return true;
        }
        try {
            if (!createEncoder(initParameters)) {
                Logging.m115e(TAG, "failed to create hardware encoder!!");
                return false;
            }
            this.isInitialized = true;
            initEglForEncoderIfNeeded(initParameters);
            this.mediaCodec.start();
            if (!this.useAsyncMode) {
                this.outputBuffers = this.mediaCodec.getOutputBuffers();
                String str = TAG;
                Logging.m117d(str, "Output buffers: " + this.outputBuffers.length);
            }
            return true;
        } catch (Exception e) {
            Logging.m114e(TAG, "failed to create hardware encoder,", e);
            try {
                release();
            } catch (Exception e2) {
                Logging.m114e(TAG, "failed to release hardware encoder,", e2);
            }
            return false;
        }
    }

    @SuppressLint({"NewApi"})
    private boolean createEncoder(InitParameters initParameters) throws RuntimeException {
        EncoderProperties encoderProperties;
        String str;
        Logging.m112i(TAG, "Java initEncode: " + initParameters.toString());
        this.width = initParameters.width;
        this.height = initParameters.height;
        if (this.width < this.minSupportedWidth || this.height < this.minSupportedHeight) {
            Logging.m110w(TAG, "Not supported size:" + this.width + "x" + this.height);
            return false;
        }
        if (initParameters.fps < 1) {
            initParameters.fps = 1;
        }
        if (initParameters.keyInterval < 1) {
            initParameters.keyInterval = 1;
        }
        this.lastSetFps = initParameters.fps;
        this.keyFrameIntervalInMsec = initParameters.keyInterval * AidConstants.EVENT_REQUEST_STARTED;
        this.lastKeyFrameTimeMs = 0L;
        this.lastResetForQcomTimeMs = SystemClock.elapsedRealtime();
        this.type = VideoCodecType.values()[initParameters.codec];
        if (this.type == VideoCodecType.VIDEO_CODEC_VP8) {
            str = VP8_MIME_TYPE;
            encoderProperties = findHwEncoder(VP8_MIME_TYPE, supportedVp8HwCodecPrefixes, initParameters.useSurface ? supportedSurfaceColorList : supportedColorList);
        } else if (this.type == VideoCodecType.VIDEO_CODEC_VP9) {
            str = VP9_MIME_TYPE;
            encoderProperties = findHwEncoder(VP9_MIME_TYPE, supportedH264HwCodecPrefixes, initParameters.useSurface ? supportedSurfaceColorList : supportedColorList);
        } else if (this.type == VideoCodecType.VIDEO_CODEC_H264) {
            str = H264_MIME_TYPE;
            encoderProperties = findHwEncoder(H264_MIME_TYPE, supportedH264HwCodecPrefixes, initParameters.useSurface ? supportedSurfaceColorList : supportedColorList);
        } else if (this.type == VideoCodecType.VIDEO_CODEC_H265) {
            str = H265_MIME_TYPE;
            encoderProperties = findHwEncoder(H265_MIME_TYPE, supportedH265HwCodecPrefixes, initParameters.useSurface ? supportedSurfaceColorList : supportedColorList);
        } else {
            str = null;
            encoderProperties = null;
        }
        if (encoderProperties != null) {
            this.chipProperties = getChipProperties(encoderProperties.codecName, initParameters.fps);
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
            MediaFormat createVideoFormat = MediaFormat.createVideoFormat(str, this.width, this.height);
            if ((this.settingHighProfile > 0 || Build.VERSION.SDK_INT >= this.chipProperties.highProfileMinSdkVersion) && initParameters.profile == 100) {
                Logging.m112i(TAG, "Set high profile and level");
                if (this.type == VideoCodecType.VIDEO_CODEC_H264) {
                    createVideoFormat.setInteger("profile", 8);
                    createVideoFormat.setInteger("level", 512);
                } else if (this.type == VideoCodecType.VIDEO_CODEC_H265) {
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
            if (this.chipProperties.bitrateAdjustmentType == BitrateAdjustmentType.NO_ADJUSTMENT) {
                createVideoFormat.setInteger("frame-rate", initParameters.init_fps);
            } else {
                createVideoFormat.setInteger("frame-rate", this.chipProperties.initFrameRate);
            }
            if (Arrays.asList(INTERVAL_HW_EXCEPTION_MODELS).contains(Build.MODEL) && initParameters.keyInterval >= 100) {
                Logging.m112i(TAG, "keyInterval: " + initParameters.keyInterval);
                Logging.m112i(TAG, "Model: " + Build.MODEL + " ,need to modify interval.");
                initParameters.keyInterval = 10;
            }
            if (this.chipProperties.bitrateAdjustmentType == BitrateAdjustmentType.ACTUAL_FRAMERATE_ADJUSTMENT) {
                createVideoFormat.setInteger("i-frame-interval", initParameters.keyInterval);
            } else {
                createVideoFormat.setInteger("i-frame-interval", initParameters.keyInterval + 1);
            }
            if (!TextUtils.isEmpty(initParameters.customConfigJson)) {
                applyCustomConfig(createVideoFormat, initParameters.customConfigJson);
            }
            Logging.m117d(TAG, "Format: " + createVideoFormat);
            this.mediaCodec = createByCodecName(encoderProperties.codecName);
            if (this.mediaCodec != null) {
                if (this.useAsyncMode) {
                    this.asyncEncoderCallback = new MediaCodecEncoderCallback();
                    this.mediaCodec.setCallback(this.asyncEncoderCallback, this.dedicatedHandler);
                }
                this.mediaCodec.configure(createVideoFormat, (Surface) null, (MediaCrypto) null, 1);
                this.codecName = encoderProperties.codecName;
                Logging.m112i(TAG, "codecName: " + this.codecName);
                this.colorFormat = encoderProperties.colorFormat;
                if (initParameters.useSurface) {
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
    }

    private void initEglForEncoderIfNeeded(InitParameters initParameters) {
        if (initParameters.useSurface) {
            this.eglAttachedOnDedicatedThread = false;
            if (initParameters.sharedEgl14Context != null) {
                this.eglBase = new EglBase14(new EglBase14.Context(initParameters.sharedEgl14Context), EglBase.CONFIG_RECORDABLE);
            } else if (initParameters.sharedEgl10Context != null) {
                this.eglBase = new EglBase10(new EglBase10.Context(initParameters.sharedEgl10Context), EglBase.CONFIG_RECORDABLE);
            }
            if (this.eglBase != null) {
                this.inputSurface = this.mediaCodec.createInputSurface();
                this.eglBase.createSurface(this.inputSurface);
                this.drawer = new GlRectDrawer();
                String str = TAG;
                Logging.m112i(str, "init egl done, ctx: " + this.eglBase.getEglBaseContext().getRealEglContext() + " hasSurface: " + this.eglBase.hasSurface());
                return;
            }
            Logging.m115e(TAG, "init egl failed, no shared context provided.");
        }
    }

    private void releaseEglForEncoderIfNeeded() {
        if (this.eglBase != null) {
            if (!isOnDedicatedHandlerThread() || !this.eglAttachedOnDedicatedThread) {
                this.eglBase.makeCurrent();
            }
            GlRectDrawer glRectDrawer = this.drawer;
            if (glRectDrawer != null) {
                glRectDrawer.release();
                this.drawer = null;
            }
            this.eglBase.release();
            this.eglBase = null;
        }
        Surface surface = this.inputSurface;
        if (surface != null) {
            surface.release();
            this.inputSurface = null;
        }
        this.eglAttachedOnDedicatedThread = false;
    }

    @Deprecated
    ByteBuffer[] getInputBuffers() {
        ByteBuffer[] inputBuffers = this.mediaCodec.getInputBuffers();
        String str = TAG;
        Logging.m117d(str, "Input buffers: " + inputBuffers.length);
        return inputBuffers;
    }

    int getOutputFrameRotation() {
        return this.outputFrameRotation;
    }

    boolean checkKeyFrame(boolean z) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (!this.hasPendingKeyFrame) {
            if (z) {
                long j = this.lastKeyFrameTimeMs;
                if (j != 0 && elapsedRealtime - j <= this.keyFrameEncodeMinInterval) {
                    this.hasPendingKeyFrame = true;
                    return false;
                }
            }
            return z;
        } else if (elapsedRealtime - this.lastKeyFrameTimeMs <= this.keyFrameEncodeMinInterval) {
            return false;
        } else {
            this.hasPendingKeyFrame = false;
            return true;
        }
    }

    boolean encodeBuffer(boolean z, int i, int i2, int i3, long j) {
        int i4;
        verboseLog("encodeBuffer isKeyframe: " + z + " index: " + i);
        if (!this.isInitialized) {
            Logging.m115e(TAG, "encodeBuffer: encoder is not initialized!");
            return false;
        }
        boolean checkKeyFrame = checkKeyFrame(z);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (this.lastKeyFrameTimeMs == 0) {
            this.lastKeyFrameTimeMs = elapsedRealtime;
            i4 = i3;
        } else {
            i4 = i3;
        }
        this.outputFrameRotation = i4;
        if (!checkKeyFrame) {
            try {
                if (this.chipProperties.bitrateAdjustmentType != BitrateAdjustmentType.ACTUAL_FRAMERATE_ADJUSTMENT && elapsedRealtime - this.lastKeyFrameTimeMs >= this.keyFrameIntervalInMsec) {
                }
                this.mediaCodec.queueInputBuffer(i, 0, i2, j, 0);
                return true;
            } catch (IllegalStateException e) {
                Logging.m114e(TAG, "encodeBuffer failed", e);
                return false;
            }
        }
        if (checkKeyFrame) {
            Logging.m112i(TAG, "Sync frame request");
        }
        Bundle bundle = new Bundle();
        bundle.putInt("request-sync", 0);
        this.mediaCodec.setParameters(bundle);
        this.lastKeyFrameTimeMs = elapsedRealtime;
        this.mediaCodec.queueInputBuffer(i, 0, i2, j, 0);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0080 A[Catch: all -> 0x0055, RuntimeException -> 0x0058, TryCatch #0 {RuntimeException -> 0x0058, blocks: (B:13:0x0041, B:15:0x0049, B:23:0x005d, B:24:0x0064, B:25:0x0075, B:27:0x0080, B:28:0x0086, B:30:0x008a, B:31:0x0091, B:41:0x00bb, B:44:0x00e0, B:46:0x00ef, B:47:0x0109, B:50:0x0127, B:52:0x0140, B:53:0x0145), top: B:65:0x0041, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0086 A[Catch: all -> 0x0055, RuntimeException -> 0x0058, TryCatch #0 {RuntimeException -> 0x0058, blocks: (B:13:0x0041, B:15:0x0049, B:23:0x005d, B:24:0x0064, B:25:0x0075, B:27:0x0080, B:28:0x0086, B:30:0x008a, B:31:0x0091, B:41:0x00bb, B:44:0x00e0, B:46:0x00ef, B:47:0x0109, B:50:0x0127, B:52:0x0140, B:53:0x0145), top: B:65:0x0041, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00bb A[Catch: all -> 0x0055, RuntimeException -> 0x0058, TryCatch #0 {RuntimeException -> 0x0058, blocks: (B:13:0x0041, B:15:0x0049, B:23:0x005d, B:24:0x0064, B:25:0x0075, B:27:0x0080, B:28:0x0086, B:30:0x008a, B:31:0x0091, B:41:0x00bb, B:44:0x00e0, B:46:0x00ef, B:47:0x0109, B:50:0x0127, B:52:0x0140, B:53:0x0145), top: B:65:0x0041, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ef A[Catch: all -> 0x0055, RuntimeException -> 0x0058, TryCatch #0 {RuntimeException -> 0x0058, blocks: (B:13:0x0041, B:15:0x0049, B:23:0x005d, B:24:0x0064, B:25:0x0075, B:27:0x0080, B:28:0x0086, B:30:0x008a, B:31:0x0091, B:41:0x00bb, B:44:0x00e0, B:46:0x00ef, B:47:0x0109, B:50:0x0127, B:52:0x0140, B:53:0x0145), top: B:65:0x0041, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0109 A[Catch: all -> 0x0055, RuntimeException -> 0x0058, TryCatch #0 {RuntimeException -> 0x0058, blocks: (B:13:0x0041, B:15:0x0049, B:23:0x005d, B:24:0x0064, B:25:0x0075, B:27:0x0080, B:28:0x0086, B:30:0x008a, B:31:0x0091, B:41:0x00bb, B:44:0x00e0, B:46:0x00ef, B:47:0x0109, B:50:0x0127, B:52:0x0140, B:53:0x0145), top: B:65:0x0041, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0140 A[Catch: all -> 0x0055, RuntimeException -> 0x0058, TryCatch #0 {RuntimeException -> 0x0058, blocks: (B:13:0x0041, B:15:0x0049, B:23:0x005d, B:24:0x0064, B:25:0x0075, B:27:0x0080, B:28:0x0086, B:30:0x008a, B:31:0x0091, B:41:0x00bb, B:44:0x00e0, B:46:0x00ef, B:47:0x0109, B:50:0x0127, B:52:0x0140, B:53:0x0145), top: B:65:0x0041, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x014a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    boolean encodeTexture(boolean r23, int r24, int r25, float[] r26, int r27, int r28, int r29, int r30, int r31, boolean r32, long r33, java.lang.Runnable r35) {
        /*
            Method dump skipped, instructions count: 374
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.video.MediaCodecVideoEncoder.encodeTexture(boolean, int, int, float[], int, int, int, int, int, boolean, long, java.lang.Runnable):boolean");
    }

    boolean encodeTexture(boolean z, int i, int i2, float[] fArr, int i3, int i4, int i5, int i6, int i7, long j) {
        return encodeTexture(z, i, i2, fArr, i3, i4, i5, i6, i7, true, j, null);
    }

    boolean encodeTextureBuffer(final VideoFrame.TextureBuffer textureBuffer, final boolean z, final int i, final int i2, final int i3, final boolean z2, final long j) {
        verboseLog("encodeTextureBuffer: " + textureBuffer + " isKeyframe: " + z + " rotation: " + i3 + " pts_us: " + j + " this: " + this);
        textureBuffer.retain();
        try {
            return ((Boolean) ThreadUtils.invokeAtFrontUninterruptibly(this.dedicatedHandler, new Callable<Boolean>() { // from class: io.agora.rtc.video.MediaCodecVideoEncoder.2
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // java.util.concurrent.Callable
                public Boolean call() throws Exception {
                    return Boolean.valueOf(MediaCodecVideoEncoder.this.encodeTexture(z, textureBuffer.getTextureId(), VideoFrame.getAgoraFormat(textureBuffer), RendererCommon.convertMatrixFromAndroidGraphicsMatrix(textureBuffer.getTransformMatrix()), textureBuffer.getWidth(), textureBuffer.getHeight(), i, i2, i3, z2, j, new Runnable() { // from class: io.agora.rtc.video.MediaCodecVideoEncoder.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            MediaCodecVideoEncoder mediaCodecVideoEncoder = MediaCodecVideoEncoder.this;
                            mediaCodecVideoEncoder.verboseLog("releasing " + textureBuffer);
                            textureBuffer.release();
                        }
                    }));
                }
            })).booleanValue();
        } catch (Exception e) {
            String str = TAG;
            Logging.m115e(str, "encode texture buffer exception: " + e);
            textureBuffer.release();
            return false;
        }
    }

    void release() {
        Logging.m112i(TAG, "Java releaseEncoder");
        Runnable runnable = new Runnable() { // from class: io.agora.rtc.video.MediaCodecVideoEncoder.3
            @Override // java.lang.Runnable
            public void run() {
                if (MediaCodecVideoEncoder.this.useAsyncMode) {
                    synchronized (MediaCodecVideoEncoder.this.callbackLock) {
                        MediaCodecVideoEncoder.this.availableInputIndexes.clear();
                        if (MediaCodecVideoEncoder.this.asyncEncoderCallback != null) {
                            MediaCodecVideoEncoder.this.asyncEncoderCallback.stale = true;
                        }
                        MediaCodecVideoEncoder.this.doReleaseEncoder();
                    }
                    return;
                }
                MediaCodecVideoEncoder.this.doReleaseEncoder();
            }
        };
        Handler handler = this.dedicatedHandler;
        if (handler != null) {
            ThreadUtils.invokeAtFrontUninterruptibly(handler, runnable);
        } else {
            runnable.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doReleaseEncoder() {
        if (!this.isInitialized) {
            Logging.m115e(TAG, "doReleaseEncoder: encoder is not initialized!");
            return;
        }
        boolean z = false;
        this.isInitialized = false;
        releaseEglForEncoderIfNeeded();
        final C1CaughtException r1 = new C1CaughtException();
        final MediaCodec mediaCodec = this.mediaCodec;
        if (mediaCodec != null) {
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            new Thread(new Runnable() { // from class: io.agora.rtc.video.MediaCodecVideoEncoder.4
                @Override // java.lang.Runnable
                public void run() {
                    Logging.m112i(MediaCodecVideoEncoder.TAG, "Java releaseEncoder on release thread");
                    try {
                        Logging.m112i(MediaCodecVideoEncoder.TAG, "Java releaseEncoder: MediaCodec.stop");
                        mediaCodec.stop();
                    } catch (Exception e) {
                        Logging.m114e(MediaCodecVideoEncoder.TAG, "Media encoder stop failed", e);
                    }
                    try {
                        Logging.m112i(MediaCodecVideoEncoder.TAG, "Java releaseEncoder: MediaCodec.release");
                        mediaCodec.release();
                    } catch (Exception e2) {
                        Logging.m114e(MediaCodecVideoEncoder.TAG, "Media encoder release failed", e2);
                        r1.f26327e = e2;
                    }
                    Logging.m112i(MediaCodecVideoEncoder.TAG, "Java releaseEncoder on release thread done");
                    countDownLatch.countDown();
                }
            }).start();
            if (!ThreadUtils.awaitUninterruptibly(countDownLatch, 3000L)) {
                Logging.m115e(TAG, "Media encoder release timeout");
                z = true;
            }
            this.mediaCodec = null;
        }
        if (z) {
            codecErrors++;
            if (errorCallback != null) {
                Logging.m115e(TAG, "Invoke codec error callback. Errors: " + codecErrors);
                errorCallback.onMediaCodecVideoEncoderCriticalError(codecErrors);
            }
            throw new RuntimeException("Media encoder release timeout.");
        } else if (r1.f26327e == null) {
            Logging.m112i(TAG, "Java releaseEncoder done");
        } else {
            RuntimeException runtimeException = new RuntimeException(r1.f26327e);
            runtimeException.setStackTrace(ThreadUtils.concatStackTraces(r1.f26327e.getStackTrace(), runtimeException.getStackTrace()));
            throw runtimeException;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.agora.rtc.video.MediaCodecVideoEncoder$1CaughtException  reason: invalid class name */
    /* loaded from: classes2.dex */
    public class C1CaughtException {

        /* renamed from: e */
        Exception f26327e;

        C1CaughtException() {
        }
    }

    private static boolean checkMinSDKVersion(String str, boolean z) {
        return z ? Build.VERSION.SDK_INT >= 19 : str.startsWith("OMX.qcom.") ? Build.VERSION.SDK_INT >= 19 : str.startsWith("OMX.MTK.") ? Build.VERSION.SDK_INT >= 21 : str.startsWith("OMX.Exynos.") ? Build.VERSION.SDK_INT >= 21 : str.startsWith("OMX.IMG.TOPAZ.") ? Build.VERSION.SDK_INT >= 21 : str.startsWith("OMX.k3.") ? Build.VERSION.SDK_INT >= 21 : Build.VERSION.SDK_INT >= 21;
    }

    private ChipProperties getChipProperties(String str, int i) {
        if (str.startsWith("OMX.qcom.")) {
            if (Arrays.asList(H264_HW_QCOM_EXCEPTION_MODELS).contains(Build.MODEL.toLowerCase())) {
                String str2 = TAG;
                Logging.m110w(str2, "Qcom Exception Model: " + Build.MODEL);
                this.qcomExceptionModel = true;
                return new ChipProperties(str, BitrateAdjustmentType.NO_ADJUSTMENT, true, i, i, 21);
            }
            this.qcomExceptionModel = false;
            return new ChipProperties(str, BitrateAdjustmentType.NO_ADJUSTMENT, false, i, i, 21);
        } else if (str.startsWith("OMX.MTK.")) {
            String str3 = Build.HARDWARE;
            String str4 = TAG;
            Logging.m112i(str4, "MTK hardware: " + str3);
            if (str3.equalsIgnoreCase("mt6763") || str3.equalsIgnoreCase("mt6763t")) {
                return new ChipProperties(str, BitrateAdjustmentType.NO_ADJUSTMENT, false, i, i, 21);
            }
            if (Arrays.asList(MTK_NO_ADJUSTMENT_MODELS).contains(Build.MODEL)) {
                return new ChipProperties(str, BitrateAdjustmentType.NO_ADJUSTMENT, false, i, i, 21);
            }
            if (str3.equalsIgnoreCase("mt6735") || str3.equalsIgnoreCase("mt8167")) {
                return new ChipProperties(str, BitrateAdjustmentType.ACTUAL_FRAMERATE_ADJUSTMENT, false, i, i, Filter.MAX);
            }
            return new ChipProperties(str, BitrateAdjustmentType.ACTUAL_FRAMERATE_ADJUSTMENT, false, i, i, 21);
        } else if (str.startsWith("OMX.Exynos.")) {
            if (Build.MODEL.equalsIgnoreCase("MX4 Pro")) {
                return new ChipProperties(str, BitrateAdjustmentType.ACTUAL_FRAMERATE_ADJUSTMENT, false, i, i, Filter.MAX);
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
                return new ChipProperties(str, BitrateAdjustmentType.ACTUAL_FRAMERATE_ADJUSTMENT, false, i, i, Filter.MAX);
            }
            return new ChipProperties(str, BitrateAdjustmentType.FRAMERATE_ADJUSTMENT, false, 30, 30, Filter.MAX);
        } else if (str.startsWith("OMX.hisi.")) {
            return new ChipProperties(str, BitrateAdjustmentType.ACTUAL_FRAMERATE_ADJUSTMENT, false, i, i, Filter.MAX);
        } else {
            if (str.startsWith("OMX.k3.")) {
                return new ChipProperties(str, BitrateAdjustmentType.FRAMERATE_ADJUSTMENT, false, 30, 30, 21);
            }
            if (str.startsWith("OMX.amlogic.")) {
                Logging.m112i(TAG, "getChipProperties for amlogic");
                return new ChipProperties(str, BitrateAdjustmentType.FRAMERATE_ADJUSTMENT, false, 30, 30, Filter.MAX);
            } else if (str.startsWith("OMX.rk.")) {
                return new ChipProperties(str, BitrateAdjustmentType.FRAMERATE_ADJUSTMENT, false, 30, 30, Filter.MAX);
            } else {
                Logging.m112i(TAG, "getChipProperties from unsupported chip list");
                return new ChipProperties(str, BitrateAdjustmentType.NO_ADJUSTMENT, false, i, i, 23);
            }
        }
    }

    private int convertBitRate(int i, int i2) {
        if (this.chipProperties.bitrateAdjustmentType == BitrateAdjustmentType.FRAMERATE_ADJUSTMENT) {
            i = (i * this.chipProperties.baseFrameRate) / i2;
        }
        int i3 = this.settingBitrateFactor;
        if (i3 <= 0) {
            if (this.chipProperties.chipName.startsWith("OMX.rk.") || this.type == VideoCodecType.VIDEO_CODEC_H265) {
                i3 = AidConstants.EVENT_REQUEST_STARTED;
            } else {
                i3 = this.chipProperties.chipName.startsWith("OMX.qcom.") ? KBPS_TO_BPS_FACTOR_QCOM : KBPS_TO_BPS_FACTOR;
            }
        }
        return i3 * i;
    }

    private int setRates(int i, int i2) {
        int i3;
        if (!this.isInitialized) {
            Logging.m115e(TAG, "setRates: encoder is not initialized!");
            return -1;
        }
        String str = TAG;
        Logging.m117d(str, "setRates: " + i + " Kbps " + i2 + " fps");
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
                Logging.m114e(TAG, "setRates failed", e);
                return 0;
            }
        }
        if (convertBitRate > this.converted_bps) {
            this.converted_bps = convertBitRate;
            Bundle bundle = new Bundle();
            bundle.putInt("video-bitrate", this.converted_bps);
            this.mediaCodec.setParameters(bundle);
            String str2 = TAG;
            StringBuilder sb = new StringBuilder();
            sb.append(this.useAsyncMode ? "[async] " : "");
            sb.append("setRates up to : ");
            sb.append(this.converted_bps);
            sb.append(" bps(converted) ");
            sb.append(this.lastSetFps);
            sb.append(" fps");
            Logging.m112i(str2, sb.toString());
            return 1;
        }
        if (!this.chipProperties.chipName.startsWith("OMX.qcom.")) {
            i3 = 0;
        } else if (this.qcomExceptionModel) {
            i3 = 25000;
        } else {
            i3 = this.converted_bps > 200000 ? 25000 : 15000;
        }
        if (convertBitRate < this.converted_bps - i3) {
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
            String str3 = TAG;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.useAsyncMode ? "[async] " : "");
            sb2.append("setRates down to : ");
            sb2.append(this.converted_bps);
            sb2.append(" bps(converted) ");
            sb2.append(this.lastSetFps);
            sb2.append(" fps");
            Logging.m112i(str3, sb2.toString());
        }
        return 1;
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
    InputBufferInfo dequeueInputBufferAvailable() {
        InputBufferInfo inputBufferInfo;
        synchronized (this.callbackLock) {
            Iterator<Integer> it2 = this.availableInputIndexes.iterator();
            if (!it2.hasNext()) {
                Logging.m115e(TAG, "no input buffer available");
                inputBufferInfo = new InputBufferInfo(-1, null);
            } else {
                try {
                    int intValue = it2.next().intValue();
                    it2.remove();
                    inputBufferInfo = new InputBufferInfo(intValue, this.mediaCodec.getInputBuffer(intValue));
                } catch (IllegalStateException e) {
                    String str = TAG;
                    Logging.m115e(str, "codec exception: " + e.getMessage());
                    inputBufferInfo = new InputBufferInfo(-2, null);
                }
            }
        }
        verboseLog("dequeueInputBufferAvailable index: " + inputBufferInfo.index);
        return inputBufferInfo;
    }

    @Deprecated
    int dequeueInputBuffer() {
        try {
            return this.mediaCodec.dequeueInputBuffer(0L);
        } catch (IllegalStateException e) {
            Logging.m114e(TAG, "dequeueIntputBuffer failed", e);
            return -2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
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

    @Deprecated
    OutputBufferInfo dequeueOutputBuffer() {
        try {
            MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
            int dequeueOutputBuffer = this.mediaCodec.dequeueOutputBuffer(bufferInfo, 0L);
            if (dequeueOutputBuffer >= 0) {
                if ((bufferInfo.flags & 2) != 0) {
                    String str = TAG;
                    Logging.m117d(str, "Config frame generated. Offset: " + bufferInfo.offset + ". Size: " + bufferInfo.size);
                    this.configData = ByteBuffer.allocateDirect(bufferInfo.size);
                    this.outputBuffers[dequeueOutputBuffer].position(bufferInfo.offset);
                    this.outputBuffers[dequeueOutputBuffer].limit(bufferInfo.offset + bufferInfo.size);
                    this.configData.put(this.outputBuffers[dequeueOutputBuffer]);
                    this.mediaCodec.releaseOutputBuffer(dequeueOutputBuffer, false);
                    dequeueOutputBuffer = this.mediaCodec.dequeueOutputBuffer(bufferInfo, 0L);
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
            Logging.m114e(TAG, "dequeueOutputBuffer failed", e);
            return new OutputBufferInfo(-1, null, false, -1L, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public OutputBufferInfo createOutputBufferInfo(MediaCodec.BufferInfo bufferInfo, int i, ByteBuffer byteBuffer) {
        byteBuffer.position(bufferInfo.offset);
        byteBuffer.limit(bufferInfo.offset + bufferInfo.size);
        boolean z = (bufferInfo.flags & 1) != 0;
        if (z) {
            Logging.m117d(TAG, "Sync frame generated");
        }
        if (!z || (this.type != VideoCodecType.VIDEO_CODEC_H264 && this.type != VideoCodecType.VIDEO_CODEC_H265)) {
            return new OutputBufferInfo(i, byteBuffer.slice(), z, bufferInfo.presentationTimeUs, bufferInfo.size);
        }
        String str = TAG;
        Logging.m117d(str, "Appending config frame of size " + this.configData.capacity() + " to output buffer with offset " + bufferInfo.offset + ", size " + bufferInfo.size);
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(this.configData.capacity() + bufferInfo.size);
        this.configData.rewind();
        allocateDirect.put(this.configData);
        allocateDirect.put(byteBuffer);
        allocateDirect.position(0);
        return new OutputBufferInfo(i, allocateDirect, z, bufferInfo.presentationTimeUs, bufferInfo.size + this.configData.capacity());
    }

    @Deprecated
    boolean releaseOutputBuffer(int i) {
        verboseLog("releaseOutputBuffer: " + i);
        try {
            this.mediaCodec.releaseOutputBuffer(i, false);
            return true;
        } catch (IllegalStateException e) {
            Logging.m114e(TAG, "releaseOutputBuffer failed", e);
            return false;
        }
    }

    void dumpIntoFile(OutputBufferInfo outputBufferInfo, VideoCodecType videoCodecType) {
        if (this.fos == null) {
            String str = null;
            try {
                if (videoCodecType == VideoCodecType.VIDEO_CODEC_H264) {
                    str = String.format("/sdcard/java_dump_video_%d_%d.h264", Integer.valueOf(this.width), Integer.valueOf(this.height));
                } else {
                    str = videoCodecType == VideoCodecType.VIDEO_CODEC_H265 ? String.format("/sdcard/java_dump_video_%d_%d.h265", Integer.valueOf(this.width), Integer.valueOf(this.height)) : String.format("/sdcard/java_dump_video_%d_%d.raw", Integer.valueOf(this.width), Integer.valueOf(this.height));
                }
                this.fos = new FileOutputStream(str, true);
            } catch (Exception unused) {
                String str2 = TAG;
                Logging.m112i(str2, "dumpIntoFile: failed to open " + str);
                return;
            }
        }
        if (outputBufferInfo != null && outputBufferInfo.index >= 0) {
            String str3 = TAG;
            Logging.m112i(str3, "Dump nal: " + outputBufferInfo.buffer);
            try {
                byte[] bArr = new byte[outputBufferInfo.buffer.remaining()];
                outputBufferInfo.buffer.get(bArr);
                this.fos.write(bArr, 0, outputBufferInfo.size);
            } catch (Exception e) {
                Logging.m114e(TAG, "Run: 4.1 Exception ", e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @TargetApi(21)
    /* loaded from: classes2.dex */
    public class MediaCodecEncoderCallback extends MediaCodec.Callback {
        boolean stale;

        private MediaCodecEncoderCallback() {
            this.stale = false;
        }

        @Override // android.media.MediaCodec.Callback
        public void onInputBufferAvailable(MediaCodec mediaCodec, int i) {
            MediaCodecVideoEncoder mediaCodecVideoEncoder = MediaCodecVideoEncoder.this;
            mediaCodecVideoEncoder.verboseLog("onInputBufferAvailable " + i);
            synchronized (MediaCodecVideoEncoder.this.callbackLock) {
                if (this.stale) {
                    Logging.m110w(MediaCodecVideoEncoder.TAG, "discard stale available input buffer");
                } else {
                    MediaCodecVideoEncoder.this.availableInputIndexes.add(Integer.valueOf(i));
                }
            }
        }

        @Override // android.media.MediaCodec.Callback
        public void onOutputBufferAvailable(MediaCodec mediaCodec, int i, MediaCodec.BufferInfo bufferInfo) {
            MediaCodecVideoEncoder mediaCodecVideoEncoder = MediaCodecVideoEncoder.this;
            mediaCodecVideoEncoder.verboseLog("onOutputBufferAvailable: " + i);
            synchronized (MediaCodecVideoEncoder.this.callbackLock) {
                if (this.stale) {
                    Logging.m110w(MediaCodecVideoEncoder.TAG, "discard stale available output buffer");
                    return;
                }
                try {
                    ByteBuffer outputBuffer = MediaCodecVideoEncoder.this.mediaCodec.getOutputBuffer(i);
                    if (outputBuffer == null) {
                        String str = MediaCodecVideoEncoder.TAG;
                        Logging.m115e(str, "failed to get output buffer, index: " + i);
                        return;
                    }
                    try {
                        if ((bufferInfo.flags & 2) != 0) {
                            String str2 = MediaCodecVideoEncoder.TAG;
                            Logging.m117d(str2, "[async] Config frame generated. Offset: " + bufferInfo.offset + ". Size: " + bufferInfo.size);
                            MediaCodecVideoEncoder.this.configData = ByteBuffer.allocateDirect(bufferInfo.size);
                            MediaCodecVideoEncoder.this.configData.put(outputBuffer);
                        } else {
                            MediaCodecVideoEncoder.this.onAsyncEncodeFrameResult(MediaCodecVideoEncoder.this.nativeHandle, true, MediaCodecVideoEncoder.this.createOutputBufferInfo(bufferInfo, i, outputBuffer));
                        }
                    } catch (Exception e) {
                        Logging.m114e(MediaCodecVideoEncoder.TAG, "handle output buffer error", e);
                    }
                    MediaCodecVideoEncoder mediaCodecVideoEncoder2 = MediaCodecVideoEncoder.this;
                    mediaCodecVideoEncoder2.verboseLog("releaseOutputBuffer: " + i);
                    MediaCodecVideoEncoder.this.mediaCodec.releaseOutputBuffer(i, false);
                    return;
                } catch (IllegalStateException e2) {
                    String str3 = MediaCodecVideoEncoder.TAG;
                    Logging.m114e(str3, "getOutputBuffer exception, index: " + i, e2);
                    return;
                }
            }
        }

        @Override // android.media.MediaCodec.Callback
        public void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
            String str = MediaCodecVideoEncoder.TAG;
            Logging.m115e(str, "onError " + codecException);
        }

        @Override // android.media.MediaCodec.Callback
        public void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
            String str = MediaCodecVideoEncoder.TAG;
            Logging.m110w(str, "onOutputFormatChanged " + mediaFormat);
        }
    }

    public static boolean isQcomHWEncoder() {
        String str = codecOmxName;
        if (str == null || str.startsWith("OMX.qcom.")) {
            Logging.m112i(TAG, "Qualcomm HW encoder true");
            return true;
        }
        Logging.m112i(TAG, "Qualcomm HW encoder false");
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

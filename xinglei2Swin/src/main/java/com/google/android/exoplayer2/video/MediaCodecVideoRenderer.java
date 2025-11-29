package com.google.android.exoplayer2.video;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Point;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Log;
import android.view.Surface;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.BaseRenderer;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.drm.DrmSessionManager;
import com.google.android.exoplayer2.drm.FrameworkMediaCrypto;
import com.google.android.exoplayer2.mediacodec.MediaCodecInfo;
import com.google.android.exoplayer2.mediacodec.MediaCodecRenderer;
import com.google.android.exoplayer2.mediacodec.MediaCodecSelector;
import com.google.android.exoplayer2.mediacodec.MediaCodecUtil;
import com.google.android.exoplayer2.mediacodec.MediaCodecUtil.DecoderQueryException;
import com.google.android.exoplayer2.mediacodec.MediaFormatUtil;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.TraceUtil;
import com.google.android.exoplayer2.util.Util;

@TargetApi(16)
public class MediaCodecVideoRenderer extends MediaCodecRenderer {
    private static final String KEY_CROP_BOTTOM = "crop-bottom";
    private static final String KEY_CROP_LEFT = "crop-left";
    private static final String KEY_CROP_RIGHT = "crop-right";
    private static final String KEY_CROP_TOP = "crop-top";
    private static final int MAX_PENDING_OUTPUT_STREAM_OFFSET_COUNT = 10;
    private static final int[] STANDARD_LONG_EDGE_VIDEO_PX = new int[]{1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};
    private static final String TAG = "MediaCodecVideoRenderer";
    private static boolean deviceNeedsSetOutputSurfaceWorkaround;
    private static boolean evaluatedDeviceNeedsSetOutputSurfaceWorkaround;
    private final long allowedJoiningTimeMs;
    private int buffersInCodecCount;
    private MediaCodecVideoRenderer$CodecMaxValues codecMaxValues;
    private boolean codecNeedsSetOutputSurfaceWorkaround;
    private int consecutiveDroppedFrameCount;
    private final Context context;
    private int currentHeight;
    private float currentPixelWidthHeightRatio;
    private int currentUnappliedRotationDegrees;
    private int currentWidth;
    private final boolean deviceNeedsAutoFrcWorkaround;
    private long droppedFrameAccumulationStartTimeMs;
    private int droppedFrames;
    private Surface dummySurface;
    private final VideoRendererEventListener$EventDispatcher eventDispatcher;
    private final VideoFrameReleaseTimeHelper frameReleaseTimeHelper;
    private long initialPositionUs;
    private long joiningDeadlineMs;
    private long lastInputTimeUs;
    private long lastRenderTimeUs;
    private final int maxDroppedFramesToNotify;
    private long outputStreamOffsetUs;
    private int pendingOutputStreamOffsetCount;
    private final long[] pendingOutputStreamOffsetsUs;
    private final long[] pendingOutputStreamSwitchTimesUs;
    private float pendingPixelWidthHeightRatio;
    private int pendingRotationDegrees;
    private boolean renderedFirstFrame;
    private int reportedHeight;
    private float reportedPixelWidthHeightRatio;
    private int reportedUnappliedRotationDegrees;
    private int reportedWidth;
    private int scalingMode;
    private Surface surface;
    private boolean tunneling;
    private int tunnelingAudioSessionId;
    MediaCodecVideoRenderer$OnFrameRenderedListenerV23 tunnelingOnFrameRenderedListener;

    private static boolean isBufferLate(long j) {
        return j < -30000;
    }

    private static boolean isBufferVeryLate(long j) {
        return j < -500000;
    }

    public MediaCodecVideoRenderer(Context context, MediaCodecSelector mediaCodecSelector) {
        this(context, mediaCodecSelector, 0);
    }

    public MediaCodecVideoRenderer(Context context, MediaCodecSelector mediaCodecSelector, long j) {
        this(context, mediaCodecSelector, j, null, null, -1);
    }

    public MediaCodecVideoRenderer(Context context, MediaCodecSelector mediaCodecSelector, long j, @Nullable Handler handler, @Nullable VideoRendererEventListener videoRendererEventListener, int i) {
        this(context, mediaCodecSelector, j, null, false, handler, videoRendererEventListener, i);
    }

    public MediaCodecVideoRenderer(Context context, MediaCodecSelector mediaCodecSelector, long j, @Nullable DrmSessionManager<FrameworkMediaCrypto> drmSessionManager, boolean z, @Nullable Handler handler, @Nullable VideoRendererEventListener videoRendererEventListener, int i) {
        super(2, mediaCodecSelector, drmSessionManager, z);
        this.allowedJoiningTimeMs = j;
        this.maxDroppedFramesToNotify = i;
        this.context = context.getApplicationContext();
        this.frameReleaseTimeHelper = new VideoFrameReleaseTimeHelper(this.context);
        this.eventDispatcher = new VideoRendererEventListener$EventDispatcher(handler, videoRendererEventListener);
        this.deviceNeedsAutoFrcWorkaround = deviceNeedsAutoFrcWorkaround();
        this.pendingOutputStreamOffsetsUs = new long[10];
        this.pendingOutputStreamSwitchTimesUs = new long[10];
        this.outputStreamOffsetUs = C.TIME_UNSET;
        this.lastInputTimeUs = C.TIME_UNSET;
        this.joiningDeadlineMs = C.TIME_UNSET;
        this.currentWidth = -1;
        this.currentHeight = -1;
        this.currentPixelWidthHeightRatio = -1.0f;
        this.pendingPixelWidthHeightRatio = -1.0f;
        this.scalingMode = 1;
        clearReportedVideoSize();
    }

    protected int supportsFormat(MediaCodecSelector mediaCodecSelector, DrmSessionManager<FrameworkMediaCrypto> drmSessionManager, Format format) throws DecoderQueryException {
        String str = format.sampleMimeType;
        int i = 0;
        if (!MimeTypes.isVideo(str)) {
            return 0;
        }
        boolean z;
        DrmInitData drmInitData = format.drmInitData;
        if (drmInitData != null) {
            z = false;
            for (int i2 = 0; i2 < drmInitData.schemeDataCount; i2++) {
                z |= drmInitData.get(i2).requiresSecureDecryption;
            }
        } else {
            z = false;
        }
        MediaCodecInfo decoderInfo = mediaCodecSelector.getDecoderInfo(str, z);
        int i3 = 2;
        if (decoderInfo == null) {
            if (!z || mediaCodecSelector.getDecoderInfo(str, false) == null) {
                i3 = 1;
            }
            return i3;
        } else if (BaseRenderer.supportsFormatDrm(drmSessionManager, drmInitData) == null) {
            return 2;
        } else {
            mediaCodecSelector = decoderInfo.isCodecSupported(format.codecs);
            if (mediaCodecSelector != null) {
                drmSessionManager = format.width;
                if (drmSessionManager > null) {
                    int i4 = format.height;
                    if (i4 > 0) {
                        if (Util.SDK_INT >= 21) {
                            mediaCodecSelector = decoderInfo.isVideoSizeAndRateSupportedV21(drmSessionManager, i4, (double) format.frameRate);
                        } else {
                            mediaCodecSelector = drmSessionManager * i4 <= MediaCodecUtil.maxH264DecodableFrameSize() ? true : null;
                            if (mediaCodecSelector == null) {
                                drmSessionManager = new StringBuilder();
                                drmSessionManager.append("FalseCheck [legacyFrameSize, ");
                                drmSessionManager.append(format.width);
                                drmSessionManager.append("x");
                                drmSessionManager.append(format.height);
                                drmSessionManager.append("] [");
                                drmSessionManager.append(Util.DEVICE_DEBUG_INFO);
                                drmSessionManager.append("]");
                                Log.d(TAG, drmSessionManager.toString());
                            }
                        }
                    }
                }
            }
            drmSessionManager = decoderInfo.adaptive != null ? 16 : 8;
            if (decoderInfo.tunneling != null) {
                i = 32;
            }
            return (mediaCodecSelector != null ? 4 : 3) | (drmSessionManager | i);
        }
    }

    protected void onEnabled(boolean z) throws ExoPlaybackException {
        super.onEnabled(z);
        this.tunnelingAudioSessionId = getConfiguration().tunnelingAudioSessionId;
        this.tunneling = this.tunnelingAudioSessionId;
        this.eventDispatcher.enabled(this.decoderCounters);
        this.frameReleaseTimeHelper.enable();
    }

    protected void onStreamChanged(Format[] formatArr, long j) throws ExoPlaybackException {
        if (this.outputStreamOffsetUs == C.TIME_UNSET) {
            this.outputStreamOffsetUs = j;
        } else {
            int i = this.pendingOutputStreamOffsetCount;
            if (i == this.pendingOutputStreamOffsetsUs.length) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Too many stream changes, so dropping offset: ");
                stringBuilder.append(this.pendingOutputStreamOffsetsUs[this.pendingOutputStreamOffsetCount - 1]);
                Log.w(TAG, stringBuilder.toString());
            } else {
                this.pendingOutputStreamOffsetCount = i + 1;
            }
            long[] jArr = this.pendingOutputStreamOffsetsUs;
            int i2 = this.pendingOutputStreamOffsetCount;
            jArr[i2 - 1] = j;
            this.pendingOutputStreamSwitchTimesUs[i2 - 1] = this.lastInputTimeUs;
        }
        super.onStreamChanged(formatArr, j);
    }

    protected void onPositionReset(long j, boolean z) throws ExoPlaybackException {
        super.onPositionReset(j, z);
        clearRenderedFirstFrame();
        this.initialPositionUs = C.TIME_UNSET;
        this.consecutiveDroppedFrameCount = 0;
        this.lastInputTimeUs = C.TIME_UNSET;
        int i = this.pendingOutputStreamOffsetCount;
        if (i != 0) {
            this.outputStreamOffsetUs = this.pendingOutputStreamOffsetsUs[i - 1];
            this.pendingOutputStreamOffsetCount = 0;
        }
        if (z) {
            setJoiningDeadlineMs();
        } else {
            this.joiningDeadlineMs = C.TIME_UNSET;
        }
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean isReady() {
        /*
        r9 = this;
        r0 = super.isReady();
        r1 = 1;
        r2 = -9223372036854775807; // 0x8000000000000001 float:1.4E-45 double:-4.9E-324;
        if (r0 == 0) goto L_0x0025;
    L_0x000c:
        r0 = r9.renderedFirstFrame;
        if (r0 != 0) goto L_0x0022;
    L_0x0010:
        r0 = r9.dummySurface;
        if (r0 == 0) goto L_0x0018;
    L_0x0014:
        r4 = r9.surface;
        if (r4 == r0) goto L_0x0022;
    L_0x0018:
        r0 = r9.getCodec();
        if (r0 == 0) goto L_0x0022;
    L_0x001e:
        r0 = r9.tunneling;
        if (r0 == 0) goto L_0x0025;
    L_0x0022:
        r9.joiningDeadlineMs = r2;
        return r1;
    L_0x0025:
        r4 = r9.joiningDeadlineMs;
        r0 = 0;
        r6 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1));
        if (r6 != 0) goto L_0x002d;
    L_0x002c:
        return r0;
    L_0x002d:
        r4 = android.os.SystemClock.elapsedRealtime();
        r6 = r9.joiningDeadlineMs;
        r8 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1));
        if (r8 >= 0) goto L_0x0038;
    L_0x0037:
        return r1;
    L_0x0038:
        r9.joiningDeadlineMs = r2;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.video.MediaCodecVideoRenderer.isReady():boolean");
    }

    protected void onStarted() {
        super.onStarted();
        this.droppedFrames = 0;
        this.droppedFrameAccumulationStartTimeMs = SystemClock.elapsedRealtime();
        this.lastRenderTimeUs = SystemClock.elapsedRealtime() * 1000;
    }

    protected void onStopped() {
        this.joiningDeadlineMs = C.TIME_UNSET;
        maybeNotifyDroppedFrames();
        super.onStopped();
    }

    protected void onDisabled() {
        this.currentWidth = -1;
        this.currentHeight = -1;
        this.currentPixelWidthHeightRatio = -1.0f;
        this.pendingPixelWidthHeightRatio = -1.0f;
        this.outputStreamOffsetUs = C.TIME_UNSET;
        this.lastInputTimeUs = C.TIME_UNSET;
        this.pendingOutputStreamOffsetCount = 0;
        clearReportedVideoSize();
        clearRenderedFirstFrame();
        this.frameReleaseTimeHelper.disable();
        this.tunnelingOnFrameRenderedListener = null;
        this.tunneling = false;
        try {
            super.onDisabled();
        } finally {
            this.decoderCounters.ensureUpdated();
            this.eventDispatcher.disabled(this.decoderCounters);
        }
    }

    public void handleMessage(int i, Object obj) throws ExoPlaybackException {
        if (i == 1) {
            setSurface((Surface) obj);
        } else if (i == 4) {
            this.scalingMode = ((Integer) obj).intValue();
            i = getCodec();
            if (i != 0) {
                i.setVideoScalingMode(this.scalingMode);
            }
        } else {
            super.handleMessage(i, obj);
        }
    }

    private void setSurface(Surface surface) throws ExoPlaybackException {
        if (surface == null) {
            Surface surface2 = this.dummySurface;
            if (surface2 != null) {
                surface = surface2;
            } else {
                MediaCodecInfo codecInfo = getCodecInfo();
                if (codecInfo != null && shouldUseDummySurface(codecInfo)) {
                    this.dummySurface = DummySurface.newInstanceV17(this.context, codecInfo.secure);
                    surface = this.dummySurface;
                }
            }
        }
        if (this.surface != surface) {
            this.surface = surface;
            int state = getState();
            if (state == 1 || state == 2) {
                MediaCodec codec = getCodec();
                if (Util.SDK_INT < 23 || codec == null || surface == null || this.codecNeedsSetOutputSurfaceWorkaround) {
                    releaseCodec();
                    maybeInitCodec();
                } else {
                    setOutputSurfaceV23(codec, surface);
                }
            }
            if (surface == null || surface == this.dummySurface) {
                clearReportedVideoSize();
                clearRenderedFirstFrame();
                return;
            }
            maybeRenotifyVideoSizeChanged();
            clearRenderedFirstFrame();
            if (state == 2) {
                setJoiningDeadlineMs();
            }
        } else if (surface != null && surface != this.dummySurface) {
            maybeRenotifyVideoSizeChanged();
            maybeRenotifyRenderedFirstFrame();
        }
    }

    protected boolean shouldInitCodec(MediaCodecInfo mediaCodecInfo) {
        if (this.surface == null) {
            if (shouldUseDummySurface(mediaCodecInfo) == null) {
                return null;
            }
        }
        return true;
    }

    protected void configureCodec(MediaCodecInfo mediaCodecInfo, MediaCodec mediaCodec, Format format, MediaCrypto mediaCrypto) throws DecoderQueryException {
        this.codecMaxValues = getCodecMaxValues(mediaCodecInfo, format, getStreamFormats());
        format = getMediaFormat(format, this.codecMaxValues, this.deviceNeedsAutoFrcWorkaround, this.tunnelingAudioSessionId);
        if (this.surface == null) {
            Assertions.checkState(shouldUseDummySurface(mediaCodecInfo));
            if (this.dummySurface == null) {
                this.dummySurface = DummySurface.newInstanceV17(this.context, mediaCodecInfo.secure);
            }
            this.surface = this.dummySurface;
        }
        mediaCodec.configure(format, this.surface, mediaCrypto, 0);
        if (Util.SDK_INT >= 23 && this.tunneling != null) {
            this.tunnelingOnFrameRenderedListener = new MediaCodecVideoRenderer$OnFrameRenderedListenerV23(this, mediaCodec, null);
        }
    }

    protected int canKeepCodec(MediaCodec mediaCodec, MediaCodecInfo mediaCodecInfo, Format format, Format format2) {
        if (areAdaptationCompatible(mediaCodecInfo.adaptive, format, format2) != null) {
            mediaCodec = format2.width;
            MediaCodecVideoRenderer$CodecMaxValues mediaCodecVideoRenderer$CodecMaxValues = this.codecMaxValues;
            if (mediaCodec <= mediaCodecVideoRenderer$CodecMaxValues.width && format2.height <= mediaCodecVideoRenderer$CodecMaxValues.height && getMaxInputSize(mediaCodecInfo, format2) <= this.codecMaxValues.inputSize) {
                return format.initializationDataEquals(format2) != null ? true : 3;
            }
        }
        return null;
    }

    @CallSuper
    protected void releaseCodec() {
        try {
            super.releaseCodec();
        } finally {
            this.buffersInCodecCount = 0;
            Surface surface = this.dummySurface;
            if (surface != null) {
                if (this.surface == surface) {
                    this.surface = null;
                }
                this.dummySurface.release();
                this.dummySurface = null;
            }
        }
    }

    @CallSuper
    protected void flushCodec() throws ExoPlaybackException {
        super.flushCodec();
        this.buffersInCodecCount = 0;
    }

    protected void onCodecInitialized(String str, long j, long j2) {
        this.eventDispatcher.decoderInitialized(str, j, j2);
        this.codecNeedsSetOutputSurfaceWorkaround = codecNeedsSetOutputSurfaceWorkaround(str);
    }

    protected void onInputFormatChanged(Format format) throws ExoPlaybackException {
        super.onInputFormatChanged(format);
        this.eventDispatcher.inputFormatChanged(format);
        this.pendingPixelWidthHeightRatio = format.pixelWidthHeightRatio;
        this.pendingRotationDegrees = format.rotationDegrees;
    }

    @CallSuper
    protected void onQueueInputBuffer(DecoderInputBuffer decoderInputBuffer) {
        this.buffersInCodecCount++;
        this.lastInputTimeUs = Math.max(decoderInputBuffer.timeUs, this.lastInputTimeUs);
        if (Util.SDK_INT < 23 && this.tunneling != null) {
            maybeNotifyRenderedFirstFrame();
        }
    }

    protected void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        int integer;
        String str = KEY_CROP_RIGHT;
        boolean containsKey = mediaFormat.containsKey(str);
        String str2 = KEY_CROP_TOP;
        String str3 = KEY_CROP_BOTTOM;
        String str4 = KEY_CROP_LEFT;
        Object obj = (containsKey && mediaFormat.containsKey(str4) && mediaFormat.containsKey(str3) && mediaFormat.containsKey(str2)) ? 1 : null;
        if (obj != null) {
            integer = (mediaFormat.getInteger(str) - mediaFormat.getInteger(str4)) + 1;
        } else {
            integer = mediaFormat.getInteger("width");
        }
        this.currentWidth = integer;
        if (obj != null) {
            integer = (mediaFormat.getInteger(str3) - mediaFormat.getInteger(str2)) + 1;
        } else {
            integer = mediaFormat.getInteger("height");
        }
        this.currentHeight = integer;
        this.currentPixelWidthHeightRatio = this.pendingPixelWidthHeightRatio;
        if (Util.SDK_INT >= 21) {
            mediaFormat = this.pendingRotationDegrees;
            if (mediaFormat == 90 || mediaFormat == 270) {
                mediaFormat = this.currentWidth;
                this.currentWidth = this.currentHeight;
                this.currentHeight = mediaFormat;
                this.currentPixelWidthHeightRatio = 1065353216 / this.currentPixelWidthHeightRatio;
            }
        } else {
            this.currentUnappliedRotationDegrees = this.pendingRotationDegrees;
        }
        mediaCodec.setVideoScalingMode(this.scalingMode);
    }

    protected boolean processOutputBuffer(long r22, long r24, android.media.MediaCodec r26, java.nio.ByteBuffer r27, int r28, int r29, long r30, boolean r32) throws com.google.android.exoplayer2.ExoPlaybackException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r21 = this;
        r7 = r21;
        r5 = r22;
        r8 = r24;
        r10 = r26;
        r11 = r28;
        r0 = r30;
        r2 = r7.initialPositionUs;
        r12 = -9223372036854775807; // 0x8000000000000001 float:1.4E-45 double:-4.9E-324;
        r4 = (r2 > r12 ? 1 : (r2 == r12 ? 0 : -1));
        if (r4 != 0) goto L_0x0019;
    L_0x0017:
        r7.initialPositionUs = r5;
    L_0x0019:
        r2 = r7.outputStreamOffsetUs;
        r12 = r0 - r2;
        r14 = 1;
        if (r32 == 0) goto L_0x0024;
    L_0x0020:
        r7.skipOutputBuffer(r10, r11, r12);
        return r14;
    L_0x0024:
        r2 = r0 - r5;
        r4 = r7.surface;
        r15 = r7.dummySurface;
        r16 = 0;
        if (r4 != r15) goto L_0x0039;
    L_0x002e:
        r0 = isBufferLate(r2);
        if (r0 == 0) goto L_0x0038;
    L_0x0034:
        r7.skipOutputBuffer(r10, r11, r12);
        return r14;
    L_0x0038:
        return r16;
    L_0x0039:
        r17 = android.os.SystemClock.elapsedRealtime();
        r19 = 1000; // 0x3e8 float:1.401E-42 double:4.94E-321;
        r17 = r17 * r19;
        r4 = r21.getState();
        r15 = 2;
        if (r4 != r15) goto L_0x004a;
    L_0x0048:
        r4 = 1;
        goto L_0x004b;
    L_0x004a:
        r4 = 0;
    L_0x004b:
        r15 = r7.renderedFirstFrame;
        if (r15 == 0) goto L_0x00d9;
    L_0x004f:
        if (r4 == 0) goto L_0x005d;
    L_0x0051:
        r14 = r7.lastRenderTimeUs;
        r14 = r17 - r14;
        r14 = r7.shouldForceRenderOutputBuffer(r2, r14);
        if (r14 == 0) goto L_0x005d;
    L_0x005b:
        goto L_0x00d9;
    L_0x005d:
        if (r4 == 0) goto L_0x00d8;
    L_0x005f:
        r14 = r7.initialPositionUs;
        r4 = (r5 > r14 ? 1 : (r5 == r14 ? 0 : -1));
        if (r4 != 0) goto L_0x0067;
    L_0x0065:
        goto L_0x00d8;
    L_0x0067:
        r17 = r17 - r8;
        r2 = r2 - r17;
        r14 = java.lang.System.nanoTime();
        r2 = r2 * r19;
        r2 = r2 + r14;
        r4 = r7.frameReleaseTimeHelper;
        r17 = r4.adjustReleaseTime(r0, r2);
        r0 = r17 - r14;
        r14 = r0 / r19;
        r0 = r7.shouldDropBuffersToKeyframe(r14, r8);
        if (r0 == 0) goto L_0x0092;
    L_0x0082:
        r0 = r21;
        r1 = r26;
        r2 = r28;
        r3 = r12;
        r5 = r22;
        r0 = r0.maybeDropBuffersToKeyframe(r1, r2, r3, r5);
        if (r0 == 0) goto L_0x0092;
    L_0x0091:
        return r16;
    L_0x0092:
        r0 = r7.shouldDropOutputBuffer(r14, r8);
        if (r0 == 0) goto L_0x009d;
    L_0x0098:
        r7.dropOutputBuffer(r10, r11, r12);
    L_0x009b:
        r0 = 1;
        return r0;
    L_0x009d:
        r0 = com.google.android.exoplayer2.util.Util.SDK_INT;
        r1 = 21;
        if (r0 < r1) goto L_0x00b7;
    L_0x00a3:
        r0 = 50000; // 0xc350 float:7.0065E-41 double:2.47033E-319;
        r2 = (r14 > r0 ? 1 : (r14 == r0 ? 0 : -1));
        if (r2 >= 0) goto L_0x00d8;
    L_0x00aa:
        r0 = r21;
        r1 = r26;
        r2 = r28;
        r3 = r12;
        r5 = r17;
        r0.renderOutputBufferV21(r1, r2, r3, r5);
        goto L_0x009b;
    L_0x00b7:
        r0 = 30000; // 0x7530 float:4.2039E-41 double:1.4822E-319;
        r2 = (r14 > r0 ? 1 : (r14 == r0 ? 0 : -1));
        if (r2 >= 0) goto L_0x00d8;
    L_0x00bd:
        r0 = 11000; // 0x2af8 float:1.5414E-41 double:5.4347E-320;
        r2 = (r14 > r0 ? 1 : (r14 == r0 ? 0 : -1));
        if (r2 <= 0) goto L_0x00d4;
    L_0x00c3:
        r0 = 10000; // 0x2710 float:1.4013E-41 double:4.9407E-320;
        r14 = r14 - r0;
        r14 = r14 / r19;	 Catch:{ InterruptedException -> 0x00cc }
        java.lang.Thread.sleep(r14);	 Catch:{ InterruptedException -> 0x00cc }
        goto L_0x00d4;
    L_0x00cc:
        r0 = java.lang.Thread.currentThread();
        r0.interrupt();
        return r16;
    L_0x00d4:
        r7.renderOutputBuffer(r10, r11, r12);
        goto L_0x009b;
    L_0x00d8:
        return r16;
    L_0x00d9:
        r0 = com.google.android.exoplayer2.util.Util.SDK_INT;
        r1 = 21;
        if (r0 < r1) goto L_0x00ee;
    L_0x00df:
        r5 = java.lang.System.nanoTime();
        r0 = r21;
        r1 = r26;
        r2 = r28;
        r3 = r12;
        r0.renderOutputBufferV21(r1, r2, r3, r5);
        goto L_0x00f1;
    L_0x00ee:
        r7.renderOutputBuffer(r10, r11, r12);
    L_0x00f1:
        r0 = 1;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.video.MediaCodecVideoRenderer.processOutputBuffer(long, long, android.media.MediaCodec, java.nio.ByteBuffer, int, int, long, boolean):boolean");
    }

    @CallSuper
    protected void onProcessedOutputBuffer(long j) {
        this.buffersInCodecCount--;
        while (true) {
            int i = this.pendingOutputStreamOffsetCount;
            if (i != 0 && j >= this.pendingOutputStreamSwitchTimesUs[0]) {
                Object obj = this.pendingOutputStreamOffsetsUs;
                this.outputStreamOffsetUs = obj[0];
                this.pendingOutputStreamOffsetCount = i - 1;
                System.arraycopy(obj, 1, obj, 0, this.pendingOutputStreamOffsetCount);
                Object obj2 = this.pendingOutputStreamSwitchTimesUs;
                System.arraycopy(obj2, 1, obj2, 0, this.pendingOutputStreamOffsetCount);
            } else {
                return;
            }
        }
    }

    protected boolean shouldDropOutputBuffer(long j, long j2) {
        return isBufferLate(j);
    }

    protected boolean shouldDropBuffersToKeyframe(long j, long j2) {
        return isBufferVeryLate(j);
    }

    protected boolean shouldForceRenderOutputBuffer(long j, long j2) {
        return (isBufferLate(j) == null || j2 <= 100000) ? 0 : 1;
    }

    protected void skipOutputBuffer(MediaCodec mediaCodec, int i, long j) {
        TraceUtil.beginSection("skipVideoBuffer");
        mediaCodec.releaseOutputBuffer(i, 0);
        TraceUtil.endSection();
        mediaCodec = this.decoderCounters;
        mediaCodec.skippedOutputBufferCount++;
    }

    protected void dropOutputBuffer(MediaCodec mediaCodec, int i, long j) {
        TraceUtil.beginSection("dropVideoBuffer");
        mediaCodec.releaseOutputBuffer(i, 0);
        TraceUtil.endSection();
        updateDroppedBufferCounters(1);
    }

    protected boolean maybeDropBuffersToKeyframe(MediaCodec mediaCodec, int i, long j, long j2) throws ExoPlaybackException {
        mediaCodec = skipSource(j2);
        if (mediaCodec == null) {
            return null;
        }
        i = this.decoderCounters;
        i.droppedToKeyframeCount++;
        updateDroppedBufferCounters(this.buffersInCodecCount + mediaCodec);
        flushCodec();
        return true;
    }

    protected void updateDroppedBufferCounters(int i) {
        DecoderCounters decoderCounters = this.decoderCounters;
        decoderCounters.droppedBufferCount += i;
        this.droppedFrames += i;
        this.consecutiveDroppedFrameCount += i;
        decoderCounters.maxConsecutiveDroppedBufferCount = Math.max(this.consecutiveDroppedFrameCount, decoderCounters.maxConsecutiveDroppedBufferCount);
        if (this.droppedFrames >= this.maxDroppedFramesToNotify) {
            maybeNotifyDroppedFrames();
        }
    }

    protected void renderOutputBuffer(MediaCodec mediaCodec, int i, long j) {
        maybeNotifyVideoSizeChanged();
        TraceUtil.beginSection("releaseOutputBuffer");
        mediaCodec.releaseOutputBuffer(i, true);
        TraceUtil.endSection();
        this.lastRenderTimeUs = SystemClock.elapsedRealtime() * 1000;
        mediaCodec = this.decoderCounters;
        mediaCodec.renderedOutputBufferCount++;
        this.consecutiveDroppedFrameCount = null;
        maybeNotifyRenderedFirstFrame();
    }

    @TargetApi(21)
    protected void renderOutputBufferV21(MediaCodec mediaCodec, int i, long j, long j2) {
        maybeNotifyVideoSizeChanged();
        TraceUtil.beginSection("releaseOutputBuffer");
        mediaCodec.releaseOutputBuffer(i, j2);
        TraceUtil.endSection();
        this.lastRenderTimeUs = SystemClock.elapsedRealtime() * 1000;
        mediaCodec = this.decoderCounters;
        mediaCodec.renderedOutputBufferCount++;
        this.consecutiveDroppedFrameCount = null;
        maybeNotifyRenderedFirstFrame();
    }

    private boolean shouldUseDummySurface(MediaCodecInfo mediaCodecInfo) {
        return (Util.SDK_INT < 23 || this.tunneling || codecNeedsSetOutputSurfaceWorkaround(mediaCodecInfo.name) || (mediaCodecInfo.secure != null && DummySurface.isSecureSupported(this.context) == null)) ? null : true;
    }

    private void setJoiningDeadlineMs() {
        this.joiningDeadlineMs = this.allowedJoiningTimeMs > 0 ? SystemClock.elapsedRealtime() + this.allowedJoiningTimeMs : C.TIME_UNSET;
    }

    private void clearRenderedFirstFrame() {
        this.renderedFirstFrame = false;
        if (Util.SDK_INT >= 23 && this.tunneling) {
            MediaCodec codec = getCodec();
            if (codec != null) {
                this.tunnelingOnFrameRenderedListener = new MediaCodecVideoRenderer$OnFrameRenderedListenerV23(this, codec, null);
            }
        }
    }

    void maybeNotifyRenderedFirstFrame() {
        if (!this.renderedFirstFrame) {
            this.renderedFirstFrame = true;
            this.eventDispatcher.renderedFirstFrame(this.surface);
        }
    }

    private void maybeRenotifyRenderedFirstFrame() {
        if (this.renderedFirstFrame) {
            this.eventDispatcher.renderedFirstFrame(this.surface);
        }
    }

    private void clearReportedVideoSize() {
        this.reportedWidth = -1;
        this.reportedHeight = -1;
        this.reportedPixelWidthHeightRatio = -1.0f;
        this.reportedUnappliedRotationDegrees = -1;
    }

    private void maybeNotifyVideoSizeChanged() {
        if (this.currentWidth != -1 || this.currentHeight != -1) {
            if (this.reportedWidth != this.currentWidth || this.reportedHeight != this.currentHeight || this.reportedUnappliedRotationDegrees != this.currentUnappliedRotationDegrees || this.reportedPixelWidthHeightRatio != this.currentPixelWidthHeightRatio) {
                this.eventDispatcher.videoSizeChanged(this.currentWidth, this.currentHeight, this.currentUnappliedRotationDegrees, this.currentPixelWidthHeightRatio);
                this.reportedWidth = this.currentWidth;
                this.reportedHeight = this.currentHeight;
                this.reportedUnappliedRotationDegrees = this.currentUnappliedRotationDegrees;
                this.reportedPixelWidthHeightRatio = this.currentPixelWidthHeightRatio;
            }
        }
    }

    private void maybeRenotifyVideoSizeChanged() {
        if (this.reportedWidth != -1 || this.reportedHeight != -1) {
            this.eventDispatcher.videoSizeChanged(this.reportedWidth, this.reportedHeight, this.reportedUnappliedRotationDegrees, this.reportedPixelWidthHeightRatio);
        }
    }

    private void maybeNotifyDroppedFrames() {
        if (this.droppedFrames > 0) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            this.eventDispatcher.droppedFrames(this.droppedFrames, elapsedRealtime - this.droppedFrameAccumulationStartTimeMs);
            this.droppedFrames = 0;
            this.droppedFrameAccumulationStartTimeMs = elapsedRealtime;
        }
    }

    @TargetApi(23)
    private static void setOutputSurfaceV23(MediaCodec mediaCodec, Surface surface) {
        mediaCodec.setOutputSurface(surface);
    }

    @TargetApi(21)
    private static void configureTunnelingV21(MediaFormat mediaFormat, int i) {
        mediaFormat.setFeatureEnabled("tunneled-playback", true);
        mediaFormat.setInteger("audio-session-id", i);
    }

    @SuppressLint({"InlinedApi"})
    protected MediaFormat getMediaFormat(Format format, MediaCodecVideoRenderer$CodecMaxValues mediaCodecVideoRenderer$CodecMaxValues, boolean z, int i) {
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", format.sampleMimeType);
        mediaFormat.setInteger("width", format.width);
        mediaFormat.setInteger("height", format.height);
        MediaFormatUtil.setCsdBuffers(mediaFormat, format.initializationData);
        MediaFormatUtil.maybeSetFloat(mediaFormat, "frame-rate", format.frameRate);
        MediaFormatUtil.maybeSetInteger(mediaFormat, "rotation-degrees", format.rotationDegrees);
        MediaFormatUtil.maybeSetColorInfo(mediaFormat, format.colorInfo);
        mediaFormat.setInteger("max-width", mediaCodecVideoRenderer$CodecMaxValues.width);
        mediaFormat.setInteger("max-height", mediaCodecVideoRenderer$CodecMaxValues.height);
        MediaFormatUtil.maybeSetInteger(mediaFormat, "max-input-size", mediaCodecVideoRenderer$CodecMaxValues.inputSize);
        if (Util.SDK_INT >= 23) {
            mediaFormat.setInteger("priority", 0);
        }
        if (z) {
            mediaFormat.setInteger("auto-frc", 0);
        }
        if (i != 0) {
            configureTunnelingV21(mediaFormat, i);
        }
        return mediaFormat;
    }

    protected MediaCodecVideoRenderer$CodecMaxValues getCodecMaxValues(MediaCodecInfo mediaCodecInfo, Format format, Format[] formatArr) throws DecoderQueryException {
        int i = format.width;
        int i2 = format.height;
        int maxInputSize = getMaxInputSize(mediaCodecInfo, format);
        if (formatArr.length == 1) {
            return new MediaCodecVideoRenderer$CodecMaxValues(i, i2, maxInputSize);
        }
        int i3 = i2;
        int i4 = maxInputSize;
        i2 = 0;
        maxInputSize = i;
        for (Format format2 : formatArr) {
            if (areAdaptationCompatible(mediaCodecInfo.adaptive, format, format2)) {
                int i5;
                if (format2.width != -1) {
                    if (format2.height != -1) {
                        i5 = 0;
                        i2 |= i5;
                        maxInputSize = Math.max(maxInputSize, format2.width);
                        i3 = Math.max(i3, format2.height);
                        i4 = Math.max(i4, getMaxInputSize(mediaCodecInfo, format2));
                    }
                }
                i5 = 1;
                i2 |= i5;
                maxInputSize = Math.max(maxInputSize, format2.width);
                i3 = Math.max(i3, format2.height);
                i4 = Math.max(i4, getMaxInputSize(mediaCodecInfo, format2));
            }
        }
        if (i2 != 0) {
            formatArr = new StringBuilder();
            formatArr.append("Resolutions unknown. Codec max resolution: ");
            formatArr.append(maxInputSize);
            String str = "x";
            formatArr.append(str);
            formatArr.append(i3);
            formatArr = formatArr.toString();
            String str2 = TAG;
            Log.w(str2, formatArr);
            formatArr = getCodecMaxSize(mediaCodecInfo, format);
            if (formatArr != null) {
                maxInputSize = Math.max(maxInputSize, formatArr.x);
                i3 = Math.max(i3, formatArr.y);
                i4 = Math.max(i4, getMaxInputSize(mediaCodecInfo, format.sampleMimeType, maxInputSize, i3));
                mediaCodecInfo = new StringBuilder();
                mediaCodecInfo.append("Codec max resolution adjusted to: ");
                mediaCodecInfo.append(maxInputSize);
                mediaCodecInfo.append(str);
                mediaCodecInfo.append(i3);
                Log.w(str2, mediaCodecInfo.toString());
            }
        }
        return new MediaCodecVideoRenderer$CodecMaxValues(maxInputSize, i3, i4);
    }

    private static Point getCodecMaxSize(MediaCodecInfo mediaCodecInfo, Format format) throws DecoderQueryException {
        int i = 0;
        Object obj = format.height > format.width ? 1 : null;
        int i2 = obj != null ? format.height : format.width;
        int i3 = obj != null ? format.width : format.height;
        float f = ((float) i3) / ((float) i2);
        int[] iArr = STANDARD_LONG_EDGE_VIDEO_PX;
        int length = iArr.length;
        while (i < length) {
            int i4 = iArr[i];
            int i5 = (int) (((float) i4) * f);
            if (i4 <= i2) {
                break;
            } else if (i5 <= i3) {
                break;
            } else {
                int i6;
                if (Util.SDK_INT >= 21) {
                    i6 = obj != null ? i5 : i4;
                    if (obj == null) {
                        i4 = i5;
                    }
                    Point alignVideoSizeV21 = mediaCodecInfo.alignVideoSizeV21(i6, i4);
                    if (mediaCodecInfo.isVideoSizeAndRateSupportedV21(alignVideoSizeV21.x, alignVideoSizeV21.y, (double) format.frameRate)) {
                        return alignVideoSizeV21;
                    }
                } else {
                    i4 = Util.ceilDivide(i4, 16) * 16;
                    i6 = Util.ceilDivide(i5, 16) * 16;
                    if (i4 * i6 <= MediaCodecUtil.maxH264DecodableFrameSize()) {
                        format = obj != null ? i6 : i4;
                        if (obj != null) {
                            i6 = i4;
                        }
                        return new Point(format, i6);
                    }
                }
                i++;
            }
        }
        return null;
    }

    private static int getMaxInputSize(MediaCodecInfo mediaCodecInfo, Format format) {
        if (format.maxInputSize == -1) {
            return getMaxInputSize(mediaCodecInfo, format.sampleMimeType, format.width, format.height);
        }
        int i = 0;
        for (int i2 = 0; i2 < format.initializationData.size(); i2++) {
            i += ((byte[]) format.initializationData.get(i2)).length;
        }
        return format.maxInputSize + i;
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static int getMaxInputSize(com.google.android.exoplayer2.mediacodec.MediaCodecInfo r7, java.lang.String r8, int r9, int r10) {
        /*
        r0 = -1;
        if (r9 == r0) goto L_0x00a9;
    L_0x0003:
        if (r10 != r0) goto L_0x0007;
    L_0x0005:
        goto L_0x00a9;
    L_0x0007:
        r1 = r8.hashCode();
        r2 = 5;
        r3 = 1;
        r4 = 4;
        r5 = 3;
        r6 = 2;
        switch(r1) {
            case -1664118616: goto L_0x0046;
            case -1662541442: goto L_0x003c;
            case 1187890754: goto L_0x0032;
            case 1331836730: goto L_0x0028;
            case 1599127256: goto L_0x001e;
            case 1599127257: goto L_0x0014;
            default: goto L_0x0013;
        };
    L_0x0013:
        goto L_0x0050;
    L_0x0014:
        r1 = "video/x-vnd.on2.vp9";
        r8 = r8.equals(r1);
        if (r8 == 0) goto L_0x0050;
    L_0x001c:
        r8 = 5;
        goto L_0x0051;
    L_0x001e:
        r1 = "video/x-vnd.on2.vp8";
        r8 = r8.equals(r1);
        if (r8 == 0) goto L_0x0050;
    L_0x0026:
        r8 = 3;
        goto L_0x0051;
    L_0x0028:
        r1 = "video/avc";
        r8 = r8.equals(r1);
        if (r8 == 0) goto L_0x0050;
    L_0x0030:
        r8 = 2;
        goto L_0x0051;
    L_0x0032:
        r1 = "video/mp4v-es";
        r8 = r8.equals(r1);
        if (r8 == 0) goto L_0x0050;
    L_0x003a:
        r8 = 1;
        goto L_0x0051;
    L_0x003c:
        r1 = "video/hevc";
        r8 = r8.equals(r1);
        if (r8 == 0) goto L_0x0050;
    L_0x0044:
        r8 = 4;
        goto L_0x0051;
    L_0x0046:
        r1 = "video/3gpp";
        r8 = r8.equals(r1);
        if (r8 == 0) goto L_0x0050;
    L_0x004e:
        r8 = 0;
        goto L_0x0051;
    L_0x0050:
        r8 = -1;
    L_0x0051:
        if (r8 == 0) goto L_0x00a0;
    L_0x0053:
        if (r8 == r3) goto L_0x00a0;
    L_0x0055:
        if (r8 == r6) goto L_0x0061;
    L_0x0057:
        if (r8 == r5) goto L_0x00a0;
    L_0x0059:
        if (r8 == r4) goto L_0x005e;
    L_0x005b:
        if (r8 == r2) goto L_0x005e;
    L_0x005d:
        return r0;
    L_0x005e:
        r9 = r9 * r10;
        goto L_0x00a3;
    L_0x0061:
        r8 = com.google.android.exoplayer2.util.Util.MODEL;
        r1 = "BRAVIA 4K 2015";
        r8 = r1.equals(r8);
        if (r8 != 0) goto L_0x009f;
    L_0x006b:
        r8 = com.google.android.exoplayer2.util.Util.MANUFACTURER;
        r1 = "Amazon";
        r8 = r1.equals(r8);
        if (r8 == 0) goto L_0x008e;
    L_0x0075:
        r8 = com.google.android.exoplayer2.util.Util.MODEL;
        r1 = "KFSOWI";
        r8 = r1.equals(r8);
        if (r8 != 0) goto L_0x009f;
    L_0x007f:
        r8 = com.google.android.exoplayer2.util.Util.MODEL;
        r1 = "AFTS";
        r8 = r1.equals(r8);
        if (r8 == 0) goto L_0x008e;
    L_0x0089:
        r7 = r7.secure;
        if (r7 == 0) goto L_0x008e;
    L_0x008d:
        goto L_0x009f;
    L_0x008e:
        r7 = 16;
        r8 = com.google.android.exoplayer2.util.Util.ceilDivide(r9, r7);
        r9 = com.google.android.exoplayer2.util.Util.ceilDivide(r10, r7);
        r8 = r8 * r9;
        r8 = r8 * 16;
        r9 = r8 * 16;
        goto L_0x00a2;
    L_0x009f:
        return r0;
    L_0x00a0:
        r9 = r9 * r10;
    L_0x00a2:
        r4 = 2;
    L_0x00a3:
        r9 = r9 * 3;
        r4 = r4 * 2;
        r9 = r9 / r4;
        return r9;
    L_0x00a9:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.video.MediaCodecVideoRenderer.getMaxInputSize(com.google.android.exoplayer2.mediacodec.MediaCodecInfo, java.lang.String, int, int):int");
    }

    private static boolean areAdaptationCompatible(boolean z, Format format, Format format2) {
        return format.sampleMimeType.equals(format2.sampleMimeType) && format.rotationDegrees == format2.rotationDegrees && ((z || (format.width == format2.width && format.height == format2.height)) && Util.areEqual(format.colorInfo, format2.colorInfo));
    }

    private static boolean deviceNeedsAutoFrcWorkaround() {
        if (Util.SDK_INT <= 22) {
            if ("foster".equals(Util.DEVICE)) {
                if ("NVIDIA".equals(Util.MANUFACTURER)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    protected boolean codecNeedsSetOutputSurfaceWorkaround(java.lang.String r7) {
        /*
        r6 = this;
        r0 = com.google.android.exoplayer2.util.Util.SDK_INT;
        r1 = 27;
        r2 = 0;
        if (r0 >= r1) goto L_0x05d9;
    L_0x0007:
        r0 = "OMX.google";
        r7 = r7.startsWith(r0);
        if (r7 == 0) goto L_0x0011;
    L_0x000f:
        goto L_0x05d9;
    L_0x0011:
        r7 = com.google.android.exoplayer2.video.MediaCodecVideoRenderer.class;
        monitor-enter(r7);
        r0 = evaluatedDeviceNeedsSetOutputSurfaceWorkaround;	 Catch:{ all -> 0x05d6 }
        if (r0 != 0) goto L_0x05d2;
    L_0x0018:
        r0 = com.google.android.exoplayer2.util.Util.DEVICE;	 Catch:{ all -> 0x05d6 }
        r3 = r0.hashCode();	 Catch:{ all -> 0x05d6 }
        r4 = -1;
        r5 = 1;
        switch(r3) {
            case -2144781245: goto L_0x0592;
            case -2144781185: goto L_0x0587;
            case -2144781160: goto L_0x057c;
            case -2097309513: goto L_0x0571;
            case -2022874474: goto L_0x0566;
            case -1978993182: goto L_0x055b;
            case -1978990237: goto L_0x0550;
            case -1936688988: goto L_0x0545;
            case -1936688066: goto L_0x053a;
            case -1936688065: goto L_0x052e;
            case -1931988508: goto L_0x0522;
            case -1696512866: goto L_0x0516;
            case -1680025915: goto L_0x050a;
            case -1615810839: goto L_0x04fe;
            case -1554255044: goto L_0x04f2;
            case -1481772737: goto L_0x04e6;
            case -1481772730: goto L_0x04da;
            case -1481772729: goto L_0x04ce;
            case -1320080169: goto L_0x04c2;
            case -1217592143: goto L_0x04b6;
            case -1180384755: goto L_0x04aa;
            case -1139198265: goto L_0x049e;
            case -1052835013: goto L_0x0492;
            case -993250464: goto L_0x0487;
            case -965403638: goto L_0x047b;
            case -958336948: goto L_0x046f;
            case -879245230: goto L_0x0463;
            case -842500323: goto L_0x0457;
            case -821392978: goto L_0x044c;
            case -797483286: goto L_0x0440;
            case -794946968: goto L_0x0434;
            case -788334647: goto L_0x0427;
            case -782144577: goto L_0x041b;
            case -575125681: goto L_0x040f;
            case -521118391: goto L_0x0403;
            case -430914369: goto L_0x03f7;
            case -290434366: goto L_0x03eb;
            case -282781963: goto L_0x03df;
            case -277133239: goto L_0x03d3;
            case -173639913: goto L_0x03c7;
            case -56598463: goto L_0x03ba;
            case 2126: goto L_0x03ae;
            case 2564: goto L_0x03a2;
            case 2715: goto L_0x0396;
            case 2719: goto L_0x038a;
            case 3483: goto L_0x037e;
            case 73405: goto L_0x0372;
            case 75739: goto L_0x0366;
            case 76779: goto L_0x035a;
            case 78669: goto L_0x034e;
            case 79305: goto L_0x0342;
            case 80618: goto L_0x0336;
            case 88274: goto L_0x032a;
            case 98846: goto L_0x031e;
            case 98848: goto L_0x0312;
            case 99329: goto L_0x0306;
            case 101481: goto L_0x02fa;
            case 1513190: goto L_0x02ef;
            case 1514184: goto L_0x02e4;
            case 1514185: goto L_0x02d9;
            case 2436959: goto L_0x02cd;
            case 2463773: goto L_0x02c1;
            case 2464648: goto L_0x02b5;
            case 2689555: goto L_0x02a9;
            case 3351335: goto L_0x029d;
            case 3386211: goto L_0x0291;
            case 41325051: goto L_0x0285;
            case 55178625: goto L_0x0279;
            case 61542055: goto L_0x026e;
            case 65355429: goto L_0x0262;
            case 66214468: goto L_0x0256;
            case 66214470: goto L_0x024a;
            case 66214473: goto L_0x023e;
            case 66215429: goto L_0x0232;
            case 66215431: goto L_0x0226;
            case 66215433: goto L_0x021a;
            case 66216390: goto L_0x020e;
            case 76402249: goto L_0x0202;
            case 76404105: goto L_0x01f6;
            case 76404911: goto L_0x01ea;
            case 80963634: goto L_0x01de;
            case 82882791: goto L_0x01d2;
            case 102844228: goto L_0x01c6;
            case 165221241: goto L_0x01bb;
            case 182191441: goto L_0x01af;
            case 245388979: goto L_0x01a3;
            case 287431619: goto L_0x0197;
            case 307593612: goto L_0x018b;
            case 308517133: goto L_0x017f;
            case 316215098: goto L_0x0173;
            case 316215116: goto L_0x0167;
            case 316246811: goto L_0x015b;
            case 316246818: goto L_0x014f;
            case 407160593: goto L_0x0143;
            case 507412548: goto L_0x0137;
            case 793982701: goto L_0x012b;
            case 794038622: goto L_0x011f;
            case 794040393: goto L_0x0113;
            case 835649806: goto L_0x0107;
            case 917340916: goto L_0x00fc;
            case 958008161: goto L_0x00f0;
            case 1060579533: goto L_0x00e4;
            case 1150207623: goto L_0x00d8;
            case 1176899427: goto L_0x00cc;
            case 1280332038: goto L_0x00c0;
            case 1306947716: goto L_0x00b6;
            case 1349174697: goto L_0x00aa;
            case 1522194893: goto L_0x009d;
            case 1691543273: goto L_0x0091;
            case 1709443163: goto L_0x0085;
            case 1865889110: goto L_0x0079;
            case 1906253259: goto L_0x006d;
            case 1977196784: goto L_0x0061;
            case 2029784656: goto L_0x0055;
            case 2030379515: goto L_0x0049;
            case 2047190025: goto L_0x003d;
            case 2047252157: goto L_0x0031;
            case 2048319463: goto L_0x0025;
            default: goto L_0x0023;
        };	 Catch:{ all -> 0x05d6 }
    L_0x0023:
        goto L_0x059d;
    L_0x0025:
        r1 = "HWVNS-H";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x002d:
        r1 = 50;
        goto L_0x059e;
    L_0x0031:
        r1 = "ELUGA_Prim";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x0039:
        r1 = 25;
        goto L_0x059e;
    L_0x003d:
        r1 = "ELUGA_Note";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x0045:
        r1 = 24;
        goto L_0x059e;
    L_0x0049:
        r1 = "HWCAM-H";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x0051:
        r1 = 49;
        goto L_0x059e;
    L_0x0055:
        r1 = "HWBLN-H";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x005d:
        r1 = 48;
        goto L_0x059e;
    L_0x0061:
        r1 = "Infinix-X572";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x0069:
        r1 = 52;
        goto L_0x059e;
    L_0x006d:
        r1 = "PB2-670M";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x0075:
        r1 = 79;
        goto L_0x059e;
    L_0x0079:
        r1 = "santoni";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x0081:
        r1 = 95;
        goto L_0x059e;
    L_0x0085:
        r1 = "iball8735_9806";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x008d:
        r1 = 51;
        goto L_0x059e;
    L_0x0091:
        r1 = "CPH1609";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x0099:
        r1 = 17;
        goto L_0x059e;
    L_0x009d:
        r1 = "woods_f";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x00a6:
        r1 = 111; // 0x6f float:1.56E-43 double:5.5E-322;
        goto L_0x059e;
    L_0x00aa:
        r1 = "htc_e56ml_dtul";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x00b2:
        r1 = 46;
        goto L_0x059e;
    L_0x00b6:
        r3 = "EverStar_S";
        r0 = r0.equals(r3);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x00be:
        goto L_0x059e;
    L_0x00c0:
        r1 = "hwALE-H";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x00c8:
        r1 = 47;
        goto L_0x059e;
    L_0x00cc:
        r1 = "itel_S41";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x00d4:
        r1 = 54;
        goto L_0x059e;
    L_0x00d8:
        r1 = "LS-5017";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x00e0:
        r1 = 59;
        goto L_0x059e;
    L_0x00e4:
        r1 = "panell_d";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x00ec:
        r1 = 75;
        goto L_0x059e;
    L_0x00f0:
        r1 = "j2xlteins";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x00f8:
        r1 = 55;
        goto L_0x059e;
    L_0x00fc:
        r1 = "A7000plus";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x0104:
        r1 = 7;
        goto L_0x059e;
    L_0x0107:
        r1 = "manning";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x010f:
        r1 = 61;
        goto L_0x059e;
    L_0x0113:
        r1 = "GIONEE_WBL7519";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x011b:
        r1 = 44;
        goto L_0x059e;
    L_0x011f:
        r1 = "GIONEE_WBL7365";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x0127:
        r1 = 43;
        goto L_0x059e;
    L_0x012b:
        r1 = "GIONEE_WBL5708";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x0133:
        r1 = 42;
        goto L_0x059e;
    L_0x0137:
        r1 = "QM16XE_U";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x013f:
        r1 = 93;
        goto L_0x059e;
    L_0x0143:
        r1 = "Pixi5-10_4G";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x014b:
        r1 = 85;
        goto L_0x059e;
    L_0x014f:
        r1 = "TB3-850M";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x0157:
        r1 = 103; // 0x67 float:1.44E-43 double:5.1E-322;
        goto L_0x059e;
    L_0x015b:
        r1 = "TB3-850F";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x0163:
        r1 = 102; // 0x66 float:1.43E-43 double:5.04E-322;
        goto L_0x059e;
    L_0x0167:
        r1 = "TB3-730X";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x016f:
        r1 = 101; // 0x65 float:1.42E-43 double:5.0E-322;
        goto L_0x059e;
    L_0x0173:
        r1 = "TB3-730F";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x017b:
        r1 = 100;
        goto L_0x059e;
    L_0x017f:
        r1 = "A7020a48";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x0187:
        r1 = 9;
        goto L_0x059e;
    L_0x018b:
        r1 = "A7010a48";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x0193:
        r1 = 8;
        goto L_0x059e;
    L_0x0197:
        r1 = "griffin";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x019f:
        r1 = 45;
        goto L_0x059e;
    L_0x01a3:
        r1 = "marino_f";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x01ab:
        r1 = 62;
        goto L_0x059e;
    L_0x01af:
        r1 = "CPY83_I00";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x01b7:
        r1 = 18;
        goto L_0x059e;
    L_0x01bb:
        r1 = "A2016a40";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x01c3:
        r1 = 5;
        goto L_0x059e;
    L_0x01c6:
        r1 = "le_x6";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x01ce:
        r1 = 58;
        goto L_0x059e;
    L_0x01d2:
        r1 = "X3_HK";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x01da:
        r1 = 113; // 0x71 float:1.58E-43 double:5.6E-322;
        goto L_0x059e;
    L_0x01de:
        r1 = "V23GB";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x01e6:
        r1 = 106; // 0x6a float:1.49E-43 double:5.24E-322;
        goto L_0x059e;
    L_0x01ea:
        r1 = "Q4310";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x01f2:
        r1 = 91;
        goto L_0x059e;
    L_0x01f6:
        r1 = "Q4260";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x01fe:
        r1 = 89;
        goto L_0x059e;
    L_0x0202:
        r1 = "PRO7S";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x020a:
        r1 = 87;
        goto L_0x059e;
    L_0x020e:
        r1 = "F3311";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x0216:
        r1 = 34;
        goto L_0x059e;
    L_0x021a:
        r1 = "F3215";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x0222:
        r1 = 33;
        goto L_0x059e;
    L_0x0226:
        r1 = "F3213";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x022e:
        r1 = 32;
        goto L_0x059e;
    L_0x0232:
        r1 = "F3211";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x023a:
        r1 = 31;
        goto L_0x059e;
    L_0x023e:
        r1 = "F3116";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x0246:
        r1 = 30;
        goto L_0x059e;
    L_0x024a:
        r1 = "F3113";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x0252:
        r1 = 29;
        goto L_0x059e;
    L_0x0256:
        r1 = "F3111";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x025e:
        r1 = 28;
        goto L_0x059e;
    L_0x0262:
        r1 = "E5643";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x026a:
        r1 = 22;
        goto L_0x059e;
    L_0x026e:
        r1 = "A1601";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x0276:
        r1 = 4;
        goto L_0x059e;
    L_0x0279:
        r1 = "Aura_Note_2";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x0281:
        r1 = 11;
        goto L_0x059e;
    L_0x0285:
        r1 = "MEIZU_M5";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x028d:
        r1 = 63;
        goto L_0x059e;
    L_0x0291:
        r1 = "p212";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x0299:
        r1 = 72;
        goto L_0x059e;
    L_0x029d:
        r1 = "mido";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x02a5:
        r1 = 65;
        goto L_0x059e;
    L_0x02a9:
        r1 = "XE2X";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x02b1:
        r1 = 114; // 0x72 float:1.6E-43 double:5.63E-322;
        goto L_0x059e;
    L_0x02b5:
        r1 = "Q427";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x02bd:
        r1 = 90;
        goto L_0x059e;
    L_0x02c1:
        r1 = "Q350";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x02c9:
        r1 = 88;
        goto L_0x059e;
    L_0x02cd:
        r1 = "P681";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x02d5:
        r1 = 73;
        goto L_0x059e;
    L_0x02d9:
        r1 = "1714";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x02e1:
        r1 = 2;
        goto L_0x059e;
    L_0x02e4:
        r1 = "1713";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x02ec:
        r1 = 1;
        goto L_0x059e;
    L_0x02ef:
        r1 = "1601";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x02f7:
        r1 = 0;
        goto L_0x059e;
    L_0x02fa:
        r1 = "flo";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x0302:
        r1 = 35;
        goto L_0x059e;
    L_0x0306:
        r1 = "deb";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x030e:
        r1 = 21;
        goto L_0x059e;
    L_0x0312:
        r1 = "cv3";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x031a:
        r1 = 20;
        goto L_0x059e;
    L_0x031e:
        r1 = "cv1";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x0326:
        r1 = 19;
        goto L_0x059e;
    L_0x032a:
        r1 = "Z80";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x0332:
        r1 = 117; // 0x75 float:1.64E-43 double:5.8E-322;
        goto L_0x059e;
    L_0x0336:
        r1 = "QX1";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x033e:
        r1 = 94;
        goto L_0x059e;
    L_0x0342:
        r1 = "PLE";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x034a:
        r1 = 86;
        goto L_0x059e;
    L_0x034e:
        r1 = "P85";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x0356:
        r1 = 74;
        goto L_0x059e;
    L_0x035a:
        r1 = "MX6";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x0362:
        r1 = 66;
        goto L_0x059e;
    L_0x0366:
        r1 = "M5c";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x036e:
        r1 = 60;
        goto L_0x059e;
    L_0x0372:
        r1 = "JGZ";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x037a:
        r1 = 56;
        goto L_0x059e;
    L_0x037e:
        r1 = "mh";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x0386:
        r1 = 64;
        goto L_0x059e;
    L_0x038a:
        r1 = "V5";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x0392:
        r1 = 107; // 0x6b float:1.5E-43 double:5.3E-322;
        goto L_0x059e;
    L_0x0396:
        r1 = "V1";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x039e:
        r1 = 105; // 0x69 float:1.47E-43 double:5.2E-322;
        goto L_0x059e;
    L_0x03a2:
        r1 = "Q5";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x03aa:
        r1 = 92;
        goto L_0x059e;
    L_0x03ae:
        r1 = "C1";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x03b6:
        r1 = 14;
        goto L_0x059e;
    L_0x03ba:
        r1 = "woods_fn";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x03c3:
        r1 = 112; // 0x70 float:1.57E-43 double:5.53E-322;
        goto L_0x059e;
    L_0x03c7:
        r1 = "ELUGA_A3_Pro";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x03cf:
        r1 = 23;
        goto L_0x059e;
    L_0x03d3:
        r1 = "Z12_PRO";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x03db:
        r1 = 116; // 0x74 float:1.63E-43 double:5.73E-322;
        goto L_0x059e;
    L_0x03df:
        r1 = "BLACK-1X";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x03e7:
        r1 = 12;
        goto L_0x059e;
    L_0x03eb:
        r1 = "taido_row";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x03f3:
        r1 = 99;
        goto L_0x059e;
    L_0x03f7:
        r1 = "Pixi4-7_3G";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x03ff:
        r1 = 84;
        goto L_0x059e;
    L_0x0403:
        r1 = "GIONEE_GBL7360";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x040b:
        r1 = 38;
        goto L_0x059e;
    L_0x040f:
        r1 = "GiONEE_CBL7513";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x0417:
        r1 = 36;
        goto L_0x059e;
    L_0x041b:
        r1 = "OnePlus5T";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x0423:
        r1 = 71;
        goto L_0x059e;
    L_0x0427:
        r1 = "whyred";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x0430:
        r1 = 110; // 0x6e float:1.54E-43 double:5.43E-322;
        goto L_0x059e;
    L_0x0434:
        r1 = "watson";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x043c:
        r1 = 109; // 0x6d float:1.53E-43 double:5.4E-322;
        goto L_0x059e;
    L_0x0440:
        r1 = "SVP-DTV15";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x0448:
        r1 = 97;
        goto L_0x059e;
    L_0x044c:
        r1 = "A7000-a";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x0454:
        r1 = 6;
        goto L_0x059e;
    L_0x0457:
        r1 = "nicklaus_f";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x045f:
        r1 = 68;
        goto L_0x059e;
    L_0x0463:
        r1 = "tcl_eu";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x046b:
        r1 = 104; // 0x68 float:1.46E-43 double:5.14E-322;
        goto L_0x059e;
    L_0x046f:
        r1 = "ELUGA_Ray_X";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x0477:
        r1 = 26;
        goto L_0x059e;
    L_0x047b:
        r1 = "s905x018";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x0483:
        r1 = 98;
        goto L_0x059e;
    L_0x0487:
        r1 = "A10-70F";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x048f:
        r1 = 3;
        goto L_0x059e;
    L_0x0492:
        r1 = "namath";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x049a:
        r1 = 67;
        goto L_0x059e;
    L_0x049e:
        r1 = "Slate_Pro";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x04a6:
        r1 = 96;
        goto L_0x059e;
    L_0x04aa:
        r1 = "iris60";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x04b2:
        r1 = 53;
        goto L_0x059e;
    L_0x04b6:
        r1 = "BRAVIA_ATV2";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x04be:
        r1 = 13;
        goto L_0x059e;
    L_0x04c2:
        r1 = "GiONEE_GBL7319";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x04ca:
        r1 = 37;
        goto L_0x059e;
    L_0x04ce:
        r1 = "panell_dt";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x04d6:
        r1 = 78;
        goto L_0x059e;
    L_0x04da:
        r1 = "panell_ds";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x04e2:
        r1 = 77;
        goto L_0x059e;
    L_0x04e6:
        r1 = "panell_dl";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x04ee:
        r1 = 76;
        goto L_0x059e;
    L_0x04f2:
        r1 = "vernee_M5";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x04fa:
        r1 = 108; // 0x6c float:1.51E-43 double:5.34E-322;
        goto L_0x059e;
    L_0x04fe:
        r1 = "Phantom6";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x0506:
        r1 = 83;
        goto L_0x059e;
    L_0x050a:
        r1 = "ComioS1";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x0512:
        r1 = 15;
        goto L_0x059e;
    L_0x0516:
        r1 = "XT1663";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x051e:
        r1 = 115; // 0x73 float:1.61E-43 double:5.7E-322;
        goto L_0x059e;
    L_0x0522:
        r1 = "AquaPowerM";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x052a:
        r1 = 10;
        goto L_0x059e;
    L_0x052e:
        r1 = "PGN611";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x0536:
        r1 = 82;
        goto L_0x059e;
    L_0x053a:
        r1 = "PGN610";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x0542:
        r1 = 81;
        goto L_0x059e;
    L_0x0545:
        r1 = "PGN528";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x054d:
        r1 = 80;
        goto L_0x059e;
    L_0x0550:
        r1 = "NX573J";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x0558:
        r1 = 70;
        goto L_0x059e;
    L_0x055b:
        r1 = "NX541J";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x0563:
        r1 = 69;
        goto L_0x059e;
    L_0x0566:
        r1 = "CP8676_I02";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x056e:
        r1 = 16;
        goto L_0x059e;
    L_0x0571:
        r1 = "K50a40";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x0579:
        r1 = 57;
        goto L_0x059e;
    L_0x057c:
        r1 = "GIONEE_SWW1631";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x0584:
        r1 = 41;
        goto L_0x059e;
    L_0x0587:
        r1 = "GIONEE_SWW1627";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x058f:
        r1 = 40;
        goto L_0x059e;
    L_0x0592:
        r1 = "GIONEE_SWW1609";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x059d;
    L_0x059a:
        r1 = 39;
        goto L_0x059e;
    L_0x059d:
        r1 = -1;
    L_0x059e:
        switch(r1) {
            case 0: goto L_0x05a2;
            case 1: goto L_0x05a2;
            case 2: goto L_0x05a2;
            case 3: goto L_0x05a2;
            case 4: goto L_0x05a2;
            case 5: goto L_0x05a2;
            case 6: goto L_0x05a2;
            case 7: goto L_0x05a2;
            case 8: goto L_0x05a2;
            case 9: goto L_0x05a2;
            case 10: goto L_0x05a2;
            case 11: goto L_0x05a2;
            case 12: goto L_0x05a2;
            case 13: goto L_0x05a2;
            case 14: goto L_0x05a2;
            case 15: goto L_0x05a2;
            case 16: goto L_0x05a2;
            case 17: goto L_0x05a2;
            case 18: goto L_0x05a2;
            case 19: goto L_0x05a2;
            case 20: goto L_0x05a2;
            case 21: goto L_0x05a2;
            case 22: goto L_0x05a2;
            case 23: goto L_0x05a2;
            case 24: goto L_0x05a2;
            case 25: goto L_0x05a2;
            case 26: goto L_0x05a2;
            case 27: goto L_0x05a2;
            case 28: goto L_0x05a2;
            case 29: goto L_0x05a2;
            case 30: goto L_0x05a2;
            case 31: goto L_0x05a2;
            case 32: goto L_0x05a2;
            case 33: goto L_0x05a2;
            case 34: goto L_0x05a2;
            case 35: goto L_0x05a2;
            case 36: goto L_0x05a2;
            case 37: goto L_0x05a2;
            case 38: goto L_0x05a2;
            case 39: goto L_0x05a2;
            case 40: goto L_0x05a2;
            case 41: goto L_0x05a2;
            case 42: goto L_0x05a2;
            case 43: goto L_0x05a2;
            case 44: goto L_0x05a2;
            case 45: goto L_0x05a2;
            case 46: goto L_0x05a2;
            case 47: goto L_0x05a2;
            case 48: goto L_0x05a2;
            case 49: goto L_0x05a2;
            case 50: goto L_0x05a2;
            case 51: goto L_0x05a2;
            case 52: goto L_0x05a2;
            case 53: goto L_0x05a2;
            case 54: goto L_0x05a2;
            case 55: goto L_0x05a2;
            case 56: goto L_0x05a2;
            case 57: goto L_0x05a2;
            case 58: goto L_0x05a2;
            case 59: goto L_0x05a2;
            case 60: goto L_0x05a2;
            case 61: goto L_0x05a2;
            case 62: goto L_0x05a2;
            case 63: goto L_0x05a2;
            case 64: goto L_0x05a2;
            case 65: goto L_0x05a2;
            case 66: goto L_0x05a2;
            case 67: goto L_0x05a2;
            case 68: goto L_0x05a2;
            case 69: goto L_0x05a2;
            case 70: goto L_0x05a2;
            case 71: goto L_0x05a2;
            case 72: goto L_0x05a2;
            case 73: goto L_0x05a2;
            case 74: goto L_0x05a2;
            case 75: goto L_0x05a2;
            case 76: goto L_0x05a2;
            case 77: goto L_0x05a2;
            case 78: goto L_0x05a2;
            case 79: goto L_0x05a2;
            case 80: goto L_0x05a2;
            case 81: goto L_0x05a2;
            case 82: goto L_0x05a2;
            case 83: goto L_0x05a2;
            case 84: goto L_0x05a2;
            case 85: goto L_0x05a2;
            case 86: goto L_0x05a2;
            case 87: goto L_0x05a2;
            case 88: goto L_0x05a2;
            case 89: goto L_0x05a2;
            case 90: goto L_0x05a2;
            case 91: goto L_0x05a2;
            case 92: goto L_0x05a2;
            case 93: goto L_0x05a2;
            case 94: goto L_0x05a2;
            case 95: goto L_0x05a2;
            case 96: goto L_0x05a2;
            case 97: goto L_0x05a2;
            case 98: goto L_0x05a2;
            case 99: goto L_0x05a2;
            case 100: goto L_0x05a2;
            case 101: goto L_0x05a2;
            case 102: goto L_0x05a2;
            case 103: goto L_0x05a2;
            case 104: goto L_0x05a2;
            case 105: goto L_0x05a2;
            case 106: goto L_0x05a2;
            case 107: goto L_0x05a2;
            case 108: goto L_0x05a2;
            case 109: goto L_0x05a2;
            case 110: goto L_0x05a2;
            case 111: goto L_0x05a2;
            case 112: goto L_0x05a2;
            case 113: goto L_0x05a2;
            case 114: goto L_0x05a2;
            case 115: goto L_0x05a2;
            case 116: goto L_0x05a2;
            case 117: goto L_0x05a2;
            default: goto L_0x05a1;
        };	 Catch:{ all -> 0x05d6 }
    L_0x05a1:
        goto L_0x05a4;
    L_0x05a2:
        deviceNeedsSetOutputSurfaceWorkaround = r5;	 Catch:{ all -> 0x05d6 }
    L_0x05a4:
        r0 = com.google.android.exoplayer2.util.Util.MODEL;	 Catch:{ all -> 0x05d6 }
        r1 = r0.hashCode();	 Catch:{ all -> 0x05d6 }
        r3 = 2006354; // 0x1e9d52 float:2.811501E-39 double:9.912706E-318;
        if (r1 == r3) goto L_0x05bf;
    L_0x05af:
        r2 = 2006367; // 0x1e9d5f float:2.811519E-39 double:9.91277E-318;
        if (r1 == r2) goto L_0x05b5;
    L_0x05b4:
        goto L_0x05c8;
    L_0x05b5:
        r1 = "AFTN";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x05c8;
    L_0x05bd:
        r2 = 1;
        goto L_0x05c9;
    L_0x05bf:
        r1 = "AFTA";
        r0 = r0.equals(r1);	 Catch:{ all -> 0x05d6 }
        if (r0 == 0) goto L_0x05c8;
    L_0x05c7:
        goto L_0x05c9;
    L_0x05c8:
        r2 = -1;
    L_0x05c9:
        if (r2 == 0) goto L_0x05ce;
    L_0x05cb:
        if (r2 == r5) goto L_0x05ce;
    L_0x05cd:
        goto L_0x05d0;
    L_0x05ce:
        deviceNeedsSetOutputSurfaceWorkaround = r5;	 Catch:{ all -> 0x05d6 }
    L_0x05d0:
        evaluatedDeviceNeedsSetOutputSurfaceWorkaround = r5;	 Catch:{ all -> 0x05d6 }
    L_0x05d2:
        monitor-exit(r7);	 Catch:{ all -> 0x05d6 }
        r7 = deviceNeedsSetOutputSurfaceWorkaround;
        return r7;
    L_0x05d6:
        r0 = move-exception;
        monitor-exit(r7);	 Catch:{ all -> 0x05d6 }
        throw r0;
    L_0x05d9:
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.video.MediaCodecVideoRenderer.codecNeedsSetOutputSurfaceWorkaround(java.lang.String):boolean");
    }
}

package com.google.android.exoplayer2.mediacodec;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaCodec.BufferInfo;
import android.media.MediaCodec.CryptoInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.BaseRenderer;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.drm.DrmSession;
import com.google.android.exoplayer2.drm.DrmSessionManager;
import com.google.android.exoplayer2.drm.FrameworkMediaCrypto;
import com.google.android.exoplayer2.mediacodec.MediaCodecUtil.DecoderQueryException;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.NalUnitUtil;
import com.google.android.exoplayer2.util.TraceUtil;
import com.google.android.exoplayer2.util.Util;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

@TargetApi(16)
public abstract class MediaCodecRenderer extends BaseRenderer {
    private static final byte[] ADAPTATION_WORKAROUND_BUFFER = Util.getBytesFromHexString("0000016742C00BDA259000000168CE0F13200000016588840DCE7118A0002FBF1C31C3275D78");
    private static final int ADAPTATION_WORKAROUND_MODE_ALWAYS = 2;
    private static final int ADAPTATION_WORKAROUND_MODE_NEVER = 0;
    private static final int ADAPTATION_WORKAROUND_MODE_SAME_RESOLUTION = 1;
    private static final int ADAPTATION_WORKAROUND_SLICE_WIDTH_HEIGHT = 32;
    protected static final int KEEP_CODEC_RESULT_NO = 0;
    protected static final int KEEP_CODEC_RESULT_YES_WITHOUT_RECONFIGURATION = 1;
    protected static final int KEEP_CODEC_RESULT_YES_WITH_RECONFIGURATION = 3;
    private static final long MAX_CODEC_HOTSWAP_TIME_MS = 1000;
    private static final int RECONFIGURATION_STATE_NONE = 0;
    private static final int RECONFIGURATION_STATE_QUEUE_PENDING = 2;
    private static final int RECONFIGURATION_STATE_WRITE_PENDING = 1;
    private static final int REINITIALIZATION_STATE_NONE = 0;
    private static final int REINITIALIZATION_STATE_SIGNAL_END_OF_STREAM = 1;
    private static final int REINITIALIZATION_STATE_WAIT_END_OF_STREAM = 2;
    private static final String TAG = "MediaCodecRenderer";
    private final DecoderInputBuffer buffer;
    private MediaCodec codec;
    private int codecAdaptationWorkaroundMode;
    private long codecHotswapDeadlineMs;
    private MediaCodecInfo codecInfo;
    private boolean codecNeedsAdaptationWorkaroundBuffer;
    private boolean codecNeedsDiscardToSpsWorkaround;
    private boolean codecNeedsEosFlushWorkaround;
    private boolean codecNeedsEosOutputExceptionWorkaround;
    private boolean codecNeedsEosPropagationWorkaround;
    private boolean codecNeedsFlushWorkaround;
    private boolean codecNeedsMonoChannelCountWorkaround;
    private boolean codecReceivedBuffers;
    private boolean codecReceivedEos;
    private int codecReconfigurationState;
    private boolean codecReconfigured;
    private int codecReinitializationState;
    private final List<Long> decodeOnlyPresentationTimestamps;
    protected DecoderCounters decoderCounters;
    private DrmSession<FrameworkMediaCrypto> drmSession;
    @Nullable
    private final DrmSessionManager<FrameworkMediaCrypto> drmSessionManager;
    private final DecoderInputBuffer flagsOnlyBuffer;
    private Format format;
    private final FormatHolder formatHolder;
    private ByteBuffer[] inputBuffers;
    private int inputIndex;
    private boolean inputStreamEnded;
    private final MediaCodecSelector mediaCodecSelector;
    private ByteBuffer outputBuffer;
    private final BufferInfo outputBufferInfo;
    private ByteBuffer[] outputBuffers;
    private int outputIndex;
    private boolean outputStreamEnded;
    private DrmSession<FrameworkMediaCrypto> pendingDrmSession;
    private final boolean playClearSamplesWithoutKeys;
    private boolean shouldSkipAdaptationWorkaroundOutputBuffer;
    private boolean shouldSkipOutputBuffer;
    private boolean waitingForFirstSyncFrame;
    private boolean waitingForKeys;

    private boolean drainOutputBuffer(long r1, long r3) throws com.google.android.exoplayer2.ExoPlaybackException {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.google.android.exoplayer2.mediacodec.MediaCodecRenderer.drainOutputBuffer(long, long):boolean
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r0 = this;
        r12 = r15;
        r0 = r15.hasOutputBuffer();
        r13 = 1;
        r14 = 0;
        if (r0 != 0) goto L_0x009d;
        r0 = r12.codecNeedsEosOutputExceptionWorkaround;
        if (r0 == 0) goto L_0x002a;
        r0 = r12.codecReceivedEos;
        if (r0 == 0) goto L_0x002a;
        r0 = r12.codec;
        r1 = r12.outputBufferInfo;
        r2 = r15.getDequeueOutputBufferTimeoutUs();
        r0 = r0.dequeueOutputBuffer(r1, r2);
        goto L_0x0036;
        r15.processEndOfStream();
        r0 = r12.outputStreamEnded;
        if (r0 == 0) goto L_0x0029;
        r15.releaseCodec();
        return r14;
        r0 = r12.codec;
        r1 = r12.outputBufferInfo;
        r2 = r15.getDequeueOutputBufferTimeoutUs();
        r0 = r0.dequeueOutputBuffer(r1, r2);
        if (r0 < 0) goto L_0x007e;
        r1 = r12.shouldSkipAdaptationWorkaroundOutputBuffer;
        if (r1 == 0) goto L_0x0044;
        r12.shouldSkipAdaptationWorkaroundOutputBuffer = r14;
        r1 = r12.codec;
        r1.releaseOutputBuffer(r0, r14);
        return r13;
        r1 = r12.outputBufferInfo;
        r2 = r1.size;
        if (r2 != 0) goto L_0x0054;
        r1 = r1.flags;
        r1 = r1 & 4;
        if (r1 == 0) goto L_0x0054;
        r15.processEndOfStream();
        return r14;
        r12.outputIndex = r0;
        r0 = r15.getOutputBuffer(r0);
        r12.outputBuffer = r0;
        r0 = r12.outputBuffer;
        if (r0 == 0) goto L_0x0073;
        r1 = r12.outputBufferInfo;
        r1 = r1.offset;
        r0.position(r1);
        r0 = r12.outputBuffer;
        r1 = r12.outputBufferInfo;
        r2 = r1.offset;
        r1 = r1.size;
        r2 = r2 + r1;
        r0.limit(r2);
        r0 = r12.outputBufferInfo;
        r0 = r0.presentationTimeUs;
        r0 = r15.shouldSkipOutputBuffer(r0);
        r12.shouldSkipOutputBuffer = r0;
        goto L_0x009d;
        r1 = -2;
        if (r0 != r1) goto L_0x0085;
        r15.processOutputFormat();
        return r13;
        r1 = -3;
        if (r0 != r1) goto L_0x008c;
        r15.processOutputBuffersChanged();
        return r13;
        r0 = r12.codecNeedsEosPropagationWorkaround;
        if (r0 == 0) goto L_0x009c;
        r0 = r12.inputStreamEnded;
        if (r0 != 0) goto L_0x0099;
        r0 = r12.codecReinitializationState;
        r1 = 2;
        if (r0 != r1) goto L_0x009c;
        r15.processEndOfStream();
        return r14;
        r0 = r12.codecNeedsEosOutputExceptionWorkaround;
        if (r0 == 0) goto L_0x00cb;
        r0 = r12.codecReceivedEos;
        if (r0 == 0) goto L_0x00cb;
        r5 = r12.codec;
        r6 = r12.outputBuffer;
        r7 = r12.outputIndex;
        r0 = r12.outputBufferInfo;
        r8 = r0.flags;
        r0 = r12.outputBufferInfo;
        r9 = r0.presentationTimeUs;
        r11 = r12.shouldSkipOutputBuffer;
        r0 = r15;
        r1 = r16;
        r3 = r18;
        r0 = r0.processOutputBuffer(r1, r3, r5, r6, r7, r8, r9, r11);
        goto L_0x00e2;
        r15.processEndOfStream();
        r0 = r12.outputStreamEnded;
        if (r0 == 0) goto L_0x00ca;
        r15.releaseCodec();
        return r14;
        r5 = r12.codec;
        r6 = r12.outputBuffer;
        r7 = r12.outputIndex;
        r0 = r12.outputBufferInfo;
        r8 = r0.flags;
        r9 = r0.presentationTimeUs;
        r11 = r12.shouldSkipOutputBuffer;
        r0 = r15;
        r1 = r16;
        r3 = r18;
        r0 = r0.processOutputBuffer(r1, r3, r5, r6, r7, r8, r9, r11);
        if (r0 == 0) goto L_0x00ff;
        r0 = r12.outputBufferInfo;
        r0 = r0.presentationTimeUs;
        r15.onProcessedOutputBuffer(r0);
        r0 = r12.outputBufferInfo;
        r0 = r0.flags;
        r0 = r0 & 4;
        if (r0 == 0) goto L_0x00f5;
        r0 = 1;
        goto L_0x00f6;
        r0 = 0;
        r15.resetOutputBuffer();
        if (r0 != 0) goto L_0x00fc;
        return r13;
        r15.processEndOfStream();
        return r14;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.mediacodec.MediaCodecRenderer.drainOutputBuffer(long, long):boolean");
    }

    protected int canKeepCodec(MediaCodec mediaCodec, MediaCodecInfo mediaCodecInfo, Format format, Format format2) {
        return 0;
    }

    protected abstract void configureCodec(MediaCodecInfo mediaCodecInfo, MediaCodec mediaCodec, Format format, MediaCrypto mediaCrypto) throws DecoderQueryException;

    protected long getDequeueOutputBufferTimeoutUs() {
        return 0;
    }

    protected void onCodecInitialized(String str, long j, long j2) {
    }

    protected void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) throws ExoPlaybackException {
    }

    protected void onProcessedOutputBuffer(long j) {
    }

    protected void onQueueInputBuffer(DecoderInputBuffer decoderInputBuffer) {
    }

    protected void onStarted() {
    }

    protected void onStopped() {
    }

    protected abstract boolean processOutputBuffer(long j, long j2, MediaCodec mediaCodec, ByteBuffer byteBuffer, int i, int i2, long j3, boolean z) throws ExoPlaybackException;

    protected void renderToEndOfStream() throws ExoPlaybackException {
    }

    protected boolean shouldInitCodec(MediaCodecInfo mediaCodecInfo) {
        return true;
    }

    protected abstract int supportsFormat(MediaCodecSelector mediaCodecSelector, DrmSessionManager<FrameworkMediaCrypto> drmSessionManager, Format format) throws DecoderQueryException;

    public final int supportsMixedMimeTypeAdaptation() {
        return 8;
    }

    public MediaCodecRenderer(int i, MediaCodecSelector mediaCodecSelector, @Nullable DrmSessionManager<FrameworkMediaCrypto> drmSessionManager, boolean z) {
        super(i);
        Assertions.checkState(Util.SDK_INT >= 16 ? 1 : 0);
        this.mediaCodecSelector = (MediaCodecSelector) Assertions.checkNotNull(mediaCodecSelector);
        this.drmSessionManager = drmSessionManager;
        this.playClearSamplesWithoutKeys = z;
        this.buffer = new DecoderInputBuffer(0);
        this.flagsOnlyBuffer = DecoderInputBuffer.newFlagsOnlyInstance();
        this.formatHolder = new FormatHolder();
        this.decodeOnlyPresentationTimestamps = new ArrayList();
        this.outputBufferInfo = new BufferInfo();
        this.codecReconfigurationState = 0;
        this.codecReinitializationState = 0;
    }

    public final int supportsFormat(Format format) throws ExoPlaybackException {
        try {
            return supportsFormat(this.mediaCodecSelector, this.drmSessionManager, format);
        } catch (Format format2) {
            throw ExoPlaybackException.createForRenderer(format2, getIndex());
        }
    }

    protected MediaCodecInfo getDecoderInfo(MediaCodecSelector mediaCodecSelector, Format format, boolean z) throws DecoderQueryException {
        return mediaCodecSelector.getDecoderInfo(format.sampleMimeType, z);
    }

    protected final void maybeInitCodec() throws ExoPlaybackException {
        boolean requiresSecureDecoderComponent;
        if (this.codec == null) {
            Format format = this.format;
            if (format != null) {
                MediaCrypto wrappedMediaCrypto;
                StringBuilder stringBuilder;
                this.drmSession = this.pendingDrmSession;
                String str = format.sampleMimeType;
                DrmSession drmSession = this.drmSession;
                if (drmSession != null) {
                    FrameworkMediaCrypto frameworkMediaCrypto = (FrameworkMediaCrypto) drmSession.getMediaCrypto();
                    if (frameworkMediaCrypto != null) {
                        wrappedMediaCrypto = frameworkMediaCrypto.getWrappedMediaCrypto();
                        requiresSecureDecoderComponent = frameworkMediaCrypto.requiresSecureDecoderComponent(str);
                    } else if (this.drmSession.getError() != null) {
                        wrappedMediaCrypto = null;
                        requiresSecureDecoderComponent = false;
                    } else {
                        return;
                    }
                    if (deviceNeedsDrmKeysToConfigureCodecWorkaround()) {
                        int state = this.drmSession.getState();
                        if (state == 1) {
                            throw ExoPlaybackException.createForRenderer(this.drmSession.getError(), getIndex());
                        } else if (state != 4) {
                            return;
                        }
                    }
                }
                wrappedMediaCrypto = null;
                requiresSecureDecoderComponent = false;
                if (this.codecInfo == null) {
                    try {
                        this.codecInfo = getDecoderInfo(this.mediaCodecSelector, this.format, requiresSecureDecoderComponent);
                        if (this.codecInfo == null && requiresSecureDecoderComponent) {
                            this.codecInfo = getDecoderInfo(this.mediaCodecSelector, this.format, false);
                            if (this.codecInfo != null) {
                                String str2 = TAG;
                                stringBuilder = new StringBuilder();
                                stringBuilder.append("Drm session requires secure decoder for ");
                                stringBuilder.append(str);
                                stringBuilder.append(", but no secure decoder available. Trying to proceed with ");
                                stringBuilder.append(this.codecInfo.name);
                                stringBuilder.append(".");
                                Log.w(str2, stringBuilder.toString());
                            }
                        }
                    } catch (Throwable e) {
                        throwDecoderInitError(new MediaCodecRenderer$DecoderInitializationException(this.format, e, requiresSecureDecoderComponent, -49998));
                    }
                    if (this.codecInfo == null) {
                        throwDecoderInitError(new MediaCodecRenderer$DecoderInitializationException(this.format, null, requiresSecureDecoderComponent, -49999));
                    }
                }
                if (shouldInitCodec(this.codecInfo)) {
                    str = this.codecInfo.name;
                    this.codecAdaptationWorkaroundMode = codecAdaptationWorkaroundMode(str);
                    this.codecNeedsDiscardToSpsWorkaround = codecNeedsDiscardToSpsWorkaround(str, this.format);
                    this.codecNeedsFlushWorkaround = codecNeedsFlushWorkaround(str);
                    this.codecNeedsEosPropagationWorkaround = codecNeedsEosPropagationWorkaround(this.codecInfo);
                    this.codecNeedsEosFlushWorkaround = codecNeedsEosFlushWorkaround(str);
                    this.codecNeedsEosOutputExceptionWorkaround = codecNeedsEosOutputExceptionWorkaround(str);
                    this.codecNeedsMonoChannelCountWorkaround = codecNeedsMonoChannelCountWorkaround(str, this.format);
                    try {
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("createCodec:");
                        stringBuilder.append(str);
                        TraceUtil.beginSection(stringBuilder.toString());
                        this.codec = MediaCodec.createByCodecName(str);
                        TraceUtil.endSection();
                        TraceUtil.beginSection("configureCodec");
                        configureCodec(this.codecInfo, this.codec, this.format, wrappedMediaCrypto);
                        TraceUtil.endSection();
                        TraceUtil.beginSection("startCodec");
                        this.codec.start();
                        TraceUtil.endSection();
                        long elapsedRealtime2 = SystemClock.elapsedRealtime();
                        onCodecInitialized(str, elapsedRealtime2, elapsedRealtime2 - elapsedRealtime);
                        getCodecBuffers();
                    } catch (Throwable e2) {
                        throwDecoderInitError(new MediaCodecRenderer$DecoderInitializationException(this.format, e2, requiresSecureDecoderComponent, str));
                    }
                    this.codecHotswapDeadlineMs = getState() == 2 ? SystemClock.elapsedRealtime() + 1000 : C.TIME_UNSET;
                    resetInputBuffer();
                    resetOutputBuffer();
                    this.waitingForFirstSyncFrame = true;
                    DecoderCounters decoderCounters = this.decoderCounters;
                    decoderCounters.decoderInitCount++;
                }
            }
        }
    }

    private void throwDecoderInitError(MediaCodecRenderer$DecoderInitializationException mediaCodecRenderer$DecoderInitializationException) throws ExoPlaybackException {
        throw ExoPlaybackException.createForRenderer(mediaCodecRenderer$DecoderInitializationException, getIndex());
    }

    protected final MediaCodec getCodec() {
        return this.codec;
    }

    protected final MediaCodecInfo getCodecInfo() {
        return this.codecInfo;
    }

    protected void onEnabled(boolean z) throws ExoPlaybackException {
        this.decoderCounters = new DecoderCounters();
    }

    protected void onPositionReset(long j, boolean z) throws ExoPlaybackException {
        this.inputStreamEnded = false;
        this.outputStreamEnded = false;
        if (this.codec != null) {
            flushCodec();
        }
    }

    protected void onDisabled() {
        this.format = null;
        try {
            releaseCodec();
            try {
                if (this.drmSession != null) {
                    this.drmSessionManager.releaseSession(this.drmSession);
                }
                try {
                    if (!(this.pendingDrmSession == null || this.pendingDrmSession == this.drmSession)) {
                        this.drmSessionManager.releaseSession(this.pendingDrmSession);
                    }
                    this.drmSession = null;
                    this.pendingDrmSession = null;
                } catch (Throwable th) {
                    this.drmSession = null;
                    this.pendingDrmSession = null;
                }
            } catch (Throwable th2) {
                this.drmSession = null;
                this.pendingDrmSession = null;
            }
        } catch (Throwable th3) {
            this.drmSession = null;
            this.pendingDrmSession = null;
        }
    }

    protected void releaseCodec() {
        DrmSession drmSession;
        this.codecHotswapDeadlineMs = C.TIME_UNSET;
        resetInputBuffer();
        resetOutputBuffer();
        this.waitingForKeys = false;
        this.shouldSkipOutputBuffer = false;
        this.decodeOnlyPresentationTimestamps.clear();
        resetCodecBuffers();
        this.codecInfo = null;
        this.codecReconfigured = false;
        this.codecReceivedBuffers = false;
        this.codecNeedsDiscardToSpsWorkaround = false;
        this.codecNeedsFlushWorkaround = false;
        this.codecAdaptationWorkaroundMode = 0;
        this.codecNeedsEosPropagationWorkaround = false;
        this.codecNeedsEosFlushWorkaround = false;
        this.codecNeedsMonoChannelCountWorkaround = false;
        this.codecNeedsAdaptationWorkaroundBuffer = false;
        this.shouldSkipAdaptationWorkaroundOutputBuffer = false;
        this.codecReceivedEos = false;
        this.codecReconfigurationState = 0;
        this.codecReinitializationState = 0;
        MediaCodec mediaCodec = this.codec;
        if (mediaCodec != null) {
            DecoderCounters decoderCounters = this.decoderCounters;
            decoderCounters.decoderReleaseCount++;
            try {
                mediaCodec.stop();
                try {
                    this.codec.release();
                    this.codec = null;
                    DrmSession drmSession2 = this.drmSession;
                    if (drmSession2 != null && this.pendingDrmSession != drmSession2) {
                        try {
                            this.drmSessionManager.releaseSession(drmSession2);
                        } finally {
                            this.drmSession = null;
                        }
                    }
                } catch (Throwable th) {
                    this.codec = null;
                    drmSession = this.drmSession;
                    if (!(drmSession == null || this.pendingDrmSession == drmSession)) {
                        this.drmSessionManager.releaseSession(drmSession);
                    }
                } finally {
                    this.drmSession = null;
                }
            } catch (Throwable th2) {
                this.codec = null;
                drmSession = this.drmSession;
                if (!(drmSession == null || this.pendingDrmSession == drmSession)) {
                    try {
                        this.drmSessionManager.releaseSession(drmSession);
                    } finally {
                        this.drmSession = null;
                    }
                }
            } finally {
                this.drmSession = null;
            }
        }
    }

    public void render(long j, long j2) throws ExoPlaybackException {
        if (this.outputStreamEnded) {
            renderToEndOfStream();
            return;
        }
        if (this.format == null) {
            this.flagsOnlyBuffer.clear();
            int readSource = readSource(this.formatHolder, this.flagsOnlyBuffer, true);
            if (readSource == -5) {
                onInputFormatChanged(this.formatHolder.format);
            } else {
                if (readSource == -4) {
                    Assertions.checkState(this.flagsOnlyBuffer.isEndOfStream());
                    this.inputStreamEnded = true;
                    processEndOfStream();
                }
                return;
            }
        }
        maybeInitCodec();
        if (this.codec != null) {
            TraceUtil.beginSection("drainAndFeed");
            while (drainOutputBuffer(j, j2)) {
            }
            while (feedInputBuffer() != null) {
            }
            TraceUtil.endSection();
        } else {
            j2 = this.decoderCounters;
            j2.skippedInputBufferCount += skipSource(j);
            this.flagsOnlyBuffer.clear();
            j = readSource(this.formatHolder, this.flagsOnlyBuffer, 0);
            if (j == -5) {
                onInputFormatChanged(this.formatHolder.format);
            } else if (j == -4) {
                Assertions.checkState(this.flagsOnlyBuffer.isEndOfStream());
                this.inputStreamEnded = true;
                processEndOfStream();
            }
        }
        this.decoderCounters.ensureUpdated();
    }

    protected void flushCodec() throws ExoPlaybackException {
        this.codecHotswapDeadlineMs = C.TIME_UNSET;
        resetInputBuffer();
        resetOutputBuffer();
        this.waitingForFirstSyncFrame = true;
        this.waitingForKeys = false;
        this.shouldSkipOutputBuffer = false;
        this.decodeOnlyPresentationTimestamps.clear();
        this.codecNeedsAdaptationWorkaroundBuffer = false;
        this.shouldSkipAdaptationWorkaroundOutputBuffer = false;
        if (!this.codecNeedsFlushWorkaround) {
            if (!this.codecNeedsEosFlushWorkaround || !this.codecReceivedEos) {
                if (this.codecReinitializationState != 0) {
                    releaseCodec();
                    maybeInitCodec();
                } else {
                    this.codec.flush();
                    this.codecReceivedBuffers = false;
                }
                if (this.codecReconfigured && this.format != null) {
                    this.codecReconfigurationState = 1;
                    return;
                }
            }
        }
        releaseCodec();
        maybeInitCodec();
        if (this.codecReconfigured) {
        }
    }

    private boolean feedInputBuffer() throws ExoPlaybackException {
        MediaCodec mediaCodec = this.codec;
        if (!(mediaCodec == null || this.codecReinitializationState == 2)) {
            if (!this.inputStreamEnded) {
                int i;
                if (this.inputIndex < 0) {
                    this.inputIndex = mediaCodec.dequeueInputBuffer(0);
                    i = this.inputIndex;
                    if (i < 0) {
                        return false;
                    }
                    this.buffer.data = getInputBuffer(i);
                    this.buffer.clear();
                }
                if (this.codecReinitializationState == 1) {
                    if (!this.codecNeedsEosPropagationWorkaround) {
                        this.codecReceivedEos = true;
                        this.codec.queueInputBuffer(this.inputIndex, 0, 0, 0, 4);
                        resetInputBuffer();
                    }
                    this.codecReinitializationState = 2;
                    return false;
                } else if (this.codecNeedsAdaptationWorkaroundBuffer) {
                    this.codecNeedsAdaptationWorkaroundBuffer = false;
                    this.buffer.data.put(ADAPTATION_WORKAROUND_BUFFER);
                    this.codec.queueInputBuffer(this.inputIndex, 0, ADAPTATION_WORKAROUND_BUFFER.length, 0, 0);
                    resetInputBuffer();
                    this.codecReceivedBuffers = true;
                    return true;
                } else {
                    int i2;
                    if (this.waitingForKeys) {
                        i = -4;
                        i2 = 0;
                    } else {
                        if (this.codecReconfigurationState == 1) {
                            for (i = 0; i < this.format.initializationData.size(); i++) {
                                this.buffer.data.put((byte[]) this.format.initializationData.get(i));
                            }
                            this.codecReconfigurationState = 2;
                        }
                        i = this.buffer.data.position();
                        i2 = i;
                        i = readSource(this.formatHolder, this.buffer, false);
                    }
                    if (i == -3) {
                        return false;
                    }
                    if (i == -5) {
                        if (this.codecReconfigurationState == 2) {
                            this.buffer.clear();
                            this.codecReconfigurationState = 1;
                        }
                        onInputFormatChanged(this.formatHolder.format);
                        return true;
                    } else if (this.buffer.isEndOfStream()) {
                        if (this.codecReconfigurationState == 2) {
                            this.buffer.clear();
                            this.codecReconfigurationState = 1;
                        }
                        this.inputStreamEnded = true;
                        if (this.codecReceivedBuffers) {
                            try {
                                if (!this.codecNeedsEosPropagationWorkaround) {
                                    this.codecReceivedEos = true;
                                    this.codec.queueInputBuffer(this.inputIndex, 0, 0, 0, 4);
                                    resetInputBuffer();
                                }
                                return false;
                            } catch (Exception e) {
                                throw ExoPlaybackException.createForRenderer(e, getIndex());
                            }
                        }
                        processEndOfStream();
                        return false;
                    } else if (!this.waitingForFirstSyncFrame || this.buffer.isKeyFrame()) {
                        this.waitingForFirstSyncFrame = false;
                        boolean isEncrypted = this.buffer.isEncrypted();
                        this.waitingForKeys = shouldWaitForKeys(isEncrypted);
                        if (this.waitingForKeys) {
                            return false;
                        }
                        if (this.codecNeedsDiscardToSpsWorkaround && !isEncrypted) {
                            NalUnitUtil.discardToSps(this.buffer.data);
                            if (this.buffer.data.position() == 0) {
                                return true;
                            }
                            this.codecNeedsDiscardToSpsWorkaround = false;
                        }
                        try {
                            long j = this.buffer.timeUs;
                            if (this.buffer.isDecodeOnly()) {
                                this.decodeOnlyPresentationTimestamps.add(Long.valueOf(j));
                            }
                            this.buffer.flip();
                            onQueueInputBuffer(this.buffer);
                            if (isEncrypted) {
                                this.codec.queueSecureInputBuffer(this.inputIndex, 0, getFrameworkCryptoInfo(this.buffer, i2), j, 0);
                            } else {
                                this.codec.queueInputBuffer(this.inputIndex, 0, this.buffer.data.limit(), j, 0);
                            }
                            resetInputBuffer();
                            this.codecReceivedBuffers = true;
                            this.codecReconfigurationState = 0;
                            DecoderCounters decoderCounters = this.decoderCounters;
                            decoderCounters.inputBufferCount++;
                            return true;
                        } catch (Exception e2) {
                            throw ExoPlaybackException.createForRenderer(e2, getIndex());
                        }
                    } else {
                        this.buffer.clear();
                        if (this.codecReconfigurationState == 2) {
                            this.codecReconfigurationState = 1;
                        }
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private void getCodecBuffers() {
        if (Util.SDK_INT < 21) {
            this.inputBuffers = this.codec.getInputBuffers();
            this.outputBuffers = this.codec.getOutputBuffers();
        }
    }

    private void resetCodecBuffers() {
        if (Util.SDK_INT < 21) {
            this.inputBuffers = null;
            this.outputBuffers = null;
        }
    }

    private ByteBuffer getInputBuffer(int i) {
        if (Util.SDK_INT >= 21) {
            return this.codec.getInputBuffer(i);
        }
        return this.inputBuffers[i];
    }

    private ByteBuffer getOutputBuffer(int i) {
        if (Util.SDK_INT >= 21) {
            return this.codec.getOutputBuffer(i);
        }
        return this.outputBuffers[i];
    }

    private boolean hasOutputBuffer() {
        return this.outputIndex >= 0;
    }

    private void resetInputBuffer() {
        this.inputIndex = -1;
        this.buffer.data = null;
    }

    private void resetOutputBuffer() {
        this.outputIndex = -1;
        this.outputBuffer = null;
    }

    private static CryptoInfo getFrameworkCryptoInfo(DecoderInputBuffer decoderInputBuffer, int i) {
        decoderInputBuffer = decoderInputBuffer.cryptoInfo.getFrameworkCryptoInfoV16();
        if (i == 0) {
            return decoderInputBuffer;
        }
        if (decoderInputBuffer.numBytesOfClearData == null) {
            decoderInputBuffer.numBytesOfClearData = new int[1];
        }
        int[] iArr = decoderInputBuffer.numBytesOfClearData;
        iArr[0] = iArr[0] + i;
        return decoderInputBuffer;
    }

    private boolean shouldWaitForKeys(boolean z) throws ExoPlaybackException {
        if (this.drmSession != null) {
            if (z || !this.playClearSamplesWithoutKeys) {
                z = this.drmSession.getState();
                boolean z2 = true;
                if (!z) {
                    if (z) {
                        z2 = false;
                    }
                    return z2;
                }
                throw ExoPlaybackException.createForRenderer(this.drmSession.getError(), getIndex());
            }
        }
        return false;
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    protected void onInputFormatChanged(com.google.android.exoplayer2.Format r6) throws com.google.android.exoplayer2.ExoPlaybackException {
        /*
        r5 = this;
        r0 = r5.format;
        r5.format = r6;
        r6 = r5.format;
        r6 = r6.drmInitData;
        r1 = 0;
        if (r0 != 0) goto L_0x000d;
    L_0x000b:
        r2 = r1;
        goto L_0x000f;
    L_0x000d:
        r2 = r0.drmInitData;
    L_0x000f:
        r6 = com.google.android.exoplayer2.util.Util.areEqual(r6, r2);
        r2 = 1;
        r6 = r6 ^ r2;
        if (r6 == 0) goto L_0x004d;
    L_0x0017:
        r6 = r5.format;
        r6 = r6.drmInitData;
        if (r6 == 0) goto L_0x004b;
    L_0x001d:
        r6 = r5.drmSessionManager;
        if (r6 == 0) goto L_0x003b;
    L_0x0021:
        r1 = android.os.Looper.myLooper();
        r3 = r5.format;
        r3 = r3.drmInitData;
        r6 = r6.acquireSession(r1, r3);
        r5.pendingDrmSession = r6;
        r6 = r5.pendingDrmSession;
        r1 = r5.drmSession;
        if (r6 != r1) goto L_0x004d;
    L_0x0035:
        r1 = r5.drmSessionManager;
        r1.releaseSession(r6);
        goto L_0x004d;
    L_0x003b:
        r6 = new java.lang.IllegalStateException;
        r0 = "Media requires a DrmSessionManager";
        r6.<init>(r0);
        r0 = r5.getIndex();
        r6 = com.google.android.exoplayer2.ExoPlaybackException.createForRenderer(r6, r0);
        throw r6;
    L_0x004b:
        r5.pendingDrmSession = r1;
    L_0x004d:
        r6 = r5.pendingDrmSession;
        r1 = r5.drmSession;
        r3 = 0;
        if (r6 != r1) goto L_0x008b;
    L_0x0054:
        r6 = r5.codec;
        if (r6 == 0) goto L_0x008b;
    L_0x0058:
        r1 = r5.codecInfo;
        r4 = r5.format;
        r6 = r5.canKeepCodec(r6, r1, r0, r4);
        if (r6 == 0) goto L_0x008b;
    L_0x0062:
        if (r6 == r2) goto L_0x008a;
    L_0x0064:
        r1 = 3;
        if (r6 != r1) goto L_0x0084;
    L_0x0067:
        r5.codecReconfigured = r2;
        r5.codecReconfigurationState = r2;
        r6 = r5.codecAdaptationWorkaroundMode;
        r1 = 2;
        if (r6 == r1) goto L_0x0080;
    L_0x0070:
        if (r6 != r2) goto L_0x0081;
    L_0x0072:
        r6 = r5.format;
        r1 = r6.width;
        r4 = r0.width;
        if (r1 != r4) goto L_0x0081;
    L_0x007a:
        r6 = r6.height;
        r0 = r0.height;
        if (r6 != r0) goto L_0x0081;
    L_0x0080:
        r3 = 1;
    L_0x0081:
        r5.codecNeedsAdaptationWorkaroundBuffer = r3;
        goto L_0x008a;
    L_0x0084:
        r6 = new java.lang.IllegalStateException;
        r6.<init>();
        throw r6;
    L_0x008a:
        r3 = 1;
    L_0x008b:
        if (r3 != 0) goto L_0x009a;
    L_0x008d:
        r6 = r5.codecReceivedBuffers;
        if (r6 == 0) goto L_0x0094;
    L_0x0091:
        r5.codecReinitializationState = r2;
        goto L_0x009a;
    L_0x0094:
        r5.releaseCodec();
        r5.maybeInitCodec();
    L_0x009a:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.mediacodec.MediaCodecRenderer.onInputFormatChanged(com.google.android.exoplayer2.Format):void");
    }

    public boolean isEnded() {
        return this.outputStreamEnded;
    }

    public boolean isReady() {
        return (this.format == null || this.waitingForKeys || (!isSourceReady() && !hasOutputBuffer() && (this.codecHotswapDeadlineMs == C.TIME_UNSET || SystemClock.elapsedRealtime() >= this.codecHotswapDeadlineMs))) ? false : true;
    }

    private void processOutputFormat() throws ExoPlaybackException {
        MediaFormat outputFormat = this.codec.getOutputFormat();
        if (this.codecAdaptationWorkaroundMode != 0 && outputFormat.getInteger("width") == 32 && outputFormat.getInteger("height") == 32) {
            this.shouldSkipAdaptationWorkaroundOutputBuffer = true;
            return;
        }
        if (this.codecNeedsMonoChannelCountWorkaround) {
            outputFormat.setInteger("channel-count", 1);
        }
        onOutputFormatChanged(this.codec, outputFormat);
    }

    private void processOutputBuffersChanged() {
        if (Util.SDK_INT < 21) {
            this.outputBuffers = this.codec.getOutputBuffers();
        }
    }

    private void processEndOfStream() throws ExoPlaybackException {
        if (this.codecReinitializationState == 2) {
            releaseCodec();
            maybeInitCodec();
            return;
        }
        this.outputStreamEnded = true;
        renderToEndOfStream();
    }

    private boolean shouldSkipOutputBuffer(long j) {
        int size = this.decodeOnlyPresentationTimestamps.size();
        for (int i = 0; i < size; i++) {
            if (((Long) this.decodeOnlyPresentationTimestamps.get(i)).longValue() == j) {
                this.decodeOnlyPresentationTimestamps.remove(i);
                return 1;
            }
        }
        return false;
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean deviceNeedsDrmKeysToConfigureCodecWorkaround() {
        /*
        r2 = this;
        r0 = com.google.android.exoplayer2.util.Util.MANUFACTURER;
        r1 = "Amazon";
        r0 = r1.equals(r0);
        if (r0 == 0) goto L_0x0020;
    L_0x000a:
        r0 = com.google.android.exoplayer2.util.Util.MODEL;
        r1 = "AFTM";
        r0 = r1.equals(r0);
        if (r0 != 0) goto L_0x001e;
    L_0x0014:
        r0 = com.google.android.exoplayer2.util.Util.MODEL;
        r1 = "AFTB";
        r0 = r1.equals(r0);
        if (r0 == 0) goto L_0x0020;
    L_0x001e:
        r0 = 1;
        goto L_0x0021;
    L_0x0020:
        r0 = 0;
    L_0x0021:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.mediacodec.MediaCodecRenderer.deviceNeedsDrmKeysToConfigureCodecWorkaround():boolean");
    }

    private static boolean codecNeedsFlushWorkaround(String str) {
        int i = Util.SDK_INT;
        if (i >= 18 && !(i == 18 && ("OMX.SEC.avc.dec".equals(str) || "OMX.SEC.avc.dec.secure".equals(str)))) {
            if (Util.SDK_INT == 19 && Util.MODEL.startsWith("SM-G800")) {
                if (!"OMX.Exynos.avc.dec".equals(str)) {
                    if ("OMX.Exynos.avc.dec.secure".equals(str) != null) {
                    }
                }
            }
            return null;
        }
        return true;
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private int codecAdaptationWorkaroundMode(java.lang.String r3) {
        /*
        r2 = this;
        r0 = com.google.android.exoplayer2.util.Util.SDK_INT;
        r1 = 25;
        if (r0 > r1) goto L_0x0038;
    L_0x0006:
        r0 = "OMX.Exynos.avc.dec.secure";
        r0 = r0.equals(r3);
        if (r0 == 0) goto L_0x0038;
    L_0x000e:
        r0 = com.google.android.exoplayer2.util.Util.MODEL;
        r1 = "SM-T585";
        r0 = r0.startsWith(r1);
        if (r0 != 0) goto L_0x0036;
    L_0x0018:
        r0 = com.google.android.exoplayer2.util.Util.MODEL;
        r1 = "SM-A510";
        r0 = r0.startsWith(r1);
        if (r0 != 0) goto L_0x0036;
    L_0x0022:
        r0 = com.google.android.exoplayer2.util.Util.MODEL;
        r1 = "SM-A520";
        r0 = r0.startsWith(r1);
        if (r0 != 0) goto L_0x0036;
    L_0x002c:
        r0 = com.google.android.exoplayer2.util.Util.MODEL;
        r1 = "SM-J700";
        r0 = r0.startsWith(r1);
        if (r0 == 0) goto L_0x0038;
    L_0x0036:
        r3 = 2;
        return r3;
    L_0x0038:
        r0 = com.google.android.exoplayer2.util.Util.SDK_INT;
        r1 = 24;
        if (r0 >= r1) goto L_0x0078;
    L_0x003e:
        r0 = "OMX.Nvidia.h264.decode";
        r0 = r0.equals(r3);
        if (r0 != 0) goto L_0x004e;
    L_0x0046:
        r0 = "OMX.Nvidia.h264.decode.secure";
        r3 = r0.equals(r3);
        if (r3 == 0) goto L_0x0078;
    L_0x004e:
        r3 = com.google.android.exoplayer2.util.Util.DEVICE;
        r0 = "flounder";
        r3 = r0.equals(r3);
        if (r3 != 0) goto L_0x0076;
    L_0x0058:
        r3 = com.google.android.exoplayer2.util.Util.DEVICE;
        r0 = "flounder_lte";
        r3 = r0.equals(r3);
        if (r3 != 0) goto L_0x0076;
    L_0x0062:
        r3 = com.google.android.exoplayer2.util.Util.DEVICE;
        r0 = "grouper";
        r3 = r0.equals(r3);
        if (r3 != 0) goto L_0x0076;
    L_0x006c:
        r3 = com.google.android.exoplayer2.util.Util.DEVICE;
        r0 = "tilapia";
        r3 = r0.equals(r3);
        if (r3 == 0) goto L_0x0078;
    L_0x0076:
        r3 = 1;
        return r3;
    L_0x0078:
        r3 = 0;
        return r3;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.mediacodec.MediaCodecRenderer.codecAdaptationWorkaroundMode(java.lang.String):int");
    }

    private static boolean codecNeedsDiscardToSpsWorkaround(String str, Format format) {
        return (Util.SDK_INT >= 21 || format.initializationData.isEmpty() == null || "OMX.MTK.VIDEO.DECODER.AVC".equals(str) == null) ? null : true;
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static boolean codecNeedsEosPropagationWorkaround(com.google.android.exoplayer2.mediacodec.MediaCodecInfo r3) {
        /*
        r0 = r3.name;
        r1 = com.google.android.exoplayer2.util.Util.SDK_INT;
        r2 = 17;
        if (r1 > r2) goto L_0x0018;
    L_0x0008:
        r1 = "OMX.rk.video_decoder.avc";
        r1 = r1.equals(r0);
        if (r1 != 0) goto L_0x0030;
    L_0x0010:
        r1 = "OMX.allwinner.video.decoder.avc";
        r0 = r1.equals(r0);
        if (r0 != 0) goto L_0x0030;
    L_0x0018:
        r0 = com.google.android.exoplayer2.util.Util.MANUFACTURER;
        r1 = "Amazon";
        r0 = r1.equals(r0);
        if (r0 == 0) goto L_0x0032;
    L_0x0022:
        r0 = com.google.android.exoplayer2.util.Util.MODEL;
        r1 = "AFTS";
        r0 = r1.equals(r0);
        if (r0 == 0) goto L_0x0032;
    L_0x002c:
        r3 = r3.secure;
        if (r3 == 0) goto L_0x0032;
    L_0x0030:
        r3 = 1;
        goto L_0x0033;
    L_0x0032:
        r3 = 0;
    L_0x0033:
        return r3;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.mediacodec.MediaCodecRenderer.codecNeedsEosPropagationWorkaround(com.google.android.exoplayer2.mediacodec.MediaCodecInfo):boolean");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static boolean codecNeedsEosFlushWorkaround(java.lang.String r2) {
        /*
        r0 = com.google.android.exoplayer2.util.Util.SDK_INT;
        r1 = 23;
        if (r0 > r1) goto L_0x000e;
    L_0x0006:
        r0 = "OMX.google.vorbis.decoder";
        r0 = r0.equals(r2);
        if (r0 != 0) goto L_0x002e;
    L_0x000e:
        r0 = com.google.android.exoplayer2.util.Util.SDK_INT;
        r1 = 19;
        if (r0 > r1) goto L_0x0030;
    L_0x0014:
        r0 = com.google.android.exoplayer2.util.Util.DEVICE;
        r1 = "hb2000";
        r0 = r1.equals(r0);
        if (r0 == 0) goto L_0x0030;
    L_0x001e:
        r0 = "OMX.amlogic.avc.decoder.awesome";
        r0 = r0.equals(r2);
        if (r0 != 0) goto L_0x002e;
    L_0x0026:
        r0 = "OMX.amlogic.avc.decoder.awesome.secure";
        r2 = r0.equals(r2);
        if (r2 == 0) goto L_0x0030;
    L_0x002e:
        r2 = 1;
        goto L_0x0031;
    L_0x0030:
        r2 = 0;
    L_0x0031:
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.mediacodec.MediaCodecRenderer.codecNeedsEosFlushWorkaround(java.lang.String):boolean");
    }

    private static boolean codecNeedsEosOutputExceptionWorkaround(String str) {
        return (Util.SDK_INT != 21 || "OMX.google.aac.decoder".equals(str) == null) ? null : true;
    }

    private static boolean codecNeedsMonoChannelCountWorkaround(String str, Format format) {
        if (Util.SDK_INT > 18 || format.channelCount != 1 || "OMX.MTK.AUDIO.DECODER.MP3".equals(str) == null) {
            return false;
        }
        return true;
    }
}

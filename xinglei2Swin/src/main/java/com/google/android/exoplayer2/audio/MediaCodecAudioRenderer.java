package com.google.android.exoplayer2.audio;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.pm.PackageManager;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.PlaybackParameters;
import com.google.android.exoplayer2.audio.AudioSink.InitializationException;
import com.google.android.exoplayer2.audio.AudioSink.Listener;
import com.google.android.exoplayer2.audio.AudioSink.WriteException;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.drm.DrmSessionManager;
import com.google.android.exoplayer2.drm.FrameworkMediaCrypto;
import com.google.android.exoplayer2.mediacodec.MediaCodecInfo;
import com.google.android.exoplayer2.mediacodec.MediaCodecRenderer;
import com.google.android.exoplayer2.mediacodec.MediaCodecSelector;
import com.google.android.exoplayer2.mediacodec.MediaCodecUtil.DecoderQueryException;
import com.google.android.exoplayer2.mediacodec.MediaFormatUtil;
import com.google.android.exoplayer2.util.MediaClock;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.Util;
import java.nio.ByteBuffer;

@TargetApi(16)
public class MediaCodecAudioRenderer extends MediaCodecRenderer implements MediaClock {
    private boolean allowFirstBufferPositionDiscontinuity;
    private boolean allowPositionDiscontinuity;
    private final AudioSink audioSink;
    private int channelCount;
    private int codecMaxInputSize;
    private boolean codecNeedsDiscardChannelsWorkaround;
    private final Context context;
    private long currentPositionUs;
    private int encoderDelay;
    private int encoderPadding;
    private final AudioRendererEventListener$EventDispatcher eventDispatcher;
    private boolean passthroughEnabled;
    private MediaFormat passthroughMediaFormat;
    private int pcmEncoding;

    private final class AudioSinkListener implements Listener {
        private AudioSinkListener() {
        }

        public void onAudioSessionId(int i) {
            MediaCodecAudioRenderer.this.eventDispatcher.audioSessionId(i);
            MediaCodecAudioRenderer.this.onAudioSessionId(i);
        }

        public void onPositionDiscontinuity() {
            MediaCodecAudioRenderer.this.onAudioTrackPositionDiscontinuity();
            MediaCodecAudioRenderer.this.allowPositionDiscontinuity = true;
        }

        public void onUnderrun(int i, long j, long j2) {
            MediaCodecAudioRenderer.this.eventDispatcher.audioTrackUnderrun(i, j, j2);
            MediaCodecAudioRenderer.this.onAudioTrackUnderrun(i, j, j2);
        }
    }

    protected int canKeepCodec(MediaCodec mediaCodec, MediaCodecInfo mediaCodecInfo, Format format, Format format2) {
        return 0;
    }

    public MediaClock getMediaClock() {
        return this;
    }

    protected void onAudioSessionId(int i) {
    }

    protected void onAudioTrackPositionDiscontinuity() {
    }

    protected void onAudioTrackUnderrun(int i, long j, long j2) {
    }

    public MediaCodecAudioRenderer(Context context, MediaCodecSelector mediaCodecSelector) {
        this(context, mediaCodecSelector, null, false);
    }

    public MediaCodecAudioRenderer(Context context, MediaCodecSelector mediaCodecSelector, @Nullable DrmSessionManager<FrameworkMediaCrypto> drmSessionManager, boolean z) {
        this(context, mediaCodecSelector, drmSessionManager, z, null, null);
    }

    public MediaCodecAudioRenderer(Context context, MediaCodecSelector mediaCodecSelector, @Nullable Handler handler, @Nullable AudioRendererEventListener audioRendererEventListener) {
        this(context, mediaCodecSelector, null, false, handler, audioRendererEventListener);
    }

    public MediaCodecAudioRenderer(Context context, MediaCodecSelector mediaCodecSelector, @Nullable DrmSessionManager<FrameworkMediaCrypto> drmSessionManager, boolean z, @Nullable Handler handler, @Nullable AudioRendererEventListener audioRendererEventListener) {
        this(context, mediaCodecSelector, drmSessionManager, z, handler, audioRendererEventListener, null, new AudioProcessor[0]);
    }

    public MediaCodecAudioRenderer(Context context, MediaCodecSelector mediaCodecSelector, @Nullable DrmSessionManager<FrameworkMediaCrypto> drmSessionManager, boolean z, @Nullable Handler handler, @Nullable AudioRendererEventListener audioRendererEventListener, @Nullable AudioCapabilities audioCapabilities, AudioProcessor... audioProcessorArr) {
        AudioCapabilities audioCapabilities2 = audioCapabilities;
        this(context, mediaCodecSelector, drmSessionManager, z, handler, audioRendererEventListener, new DefaultAudioSink(audioCapabilities, audioProcessorArr));
    }

    public MediaCodecAudioRenderer(Context context, MediaCodecSelector mediaCodecSelector, @Nullable DrmSessionManager<FrameworkMediaCrypto> drmSessionManager, boolean z, @Nullable Handler handler, @Nullable AudioRendererEventListener audioRendererEventListener, AudioSink audioSink) {
        super(1, mediaCodecSelector, drmSessionManager, z);
        this.context = context.getApplicationContext();
        this.audioSink = audioSink;
        this.eventDispatcher = new AudioRendererEventListener$EventDispatcher(handler, audioRendererEventListener);
        audioSink.setListener(new AudioSinkListener());
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    protected int supportsFormat(com.google.android.exoplayer2.mediacodec.MediaCodecSelector r12, com.google.android.exoplayer2.drm.DrmSessionManager<com.google.android.exoplayer2.drm.FrameworkMediaCrypto> r13, com.google.android.exoplayer2.Format r14) throws com.google.android.exoplayer2.mediacodec.MediaCodecUtil.DecoderQueryException {
        /*
        r11 = this;
        r0 = r14.sampleMimeType;
        r1 = com.google.android.exoplayer2.util.MimeTypes.isAudio(r0);
        r2 = 0;
        if (r1 != 0) goto L_0x000a;
    L_0x0009:
        return r2;
    L_0x000a:
        r1 = com.google.android.exoplayer2.util.Util.SDK_INT;
        r3 = 21;
        if (r1 < r3) goto L_0x0013;
    L_0x0010:
        r1 = 32;
        goto L_0x0014;
    L_0x0013:
        r1 = 0;
    L_0x0014:
        r4 = r14.drmInitData;
        r13 = com.google.android.exoplayer2.BaseRenderer.supportsFormatDrm(r13, r4);
        r4 = 4;
        if (r13 == 0) goto L_0x002d;
    L_0x001d:
        r5 = r11.allowPassthrough(r0);
        if (r5 == 0) goto L_0x002d;
    L_0x0023:
        r5 = r12.getPassthroughDecoderInfo();
        if (r5 == 0) goto L_0x002d;
    L_0x0029:
        r12 = r1 | 8;
        r12 = r12 | r4;
        return r12;
    L_0x002d:
        r5 = "audio/raw";
        r5 = r5.equals(r0);
        r6 = 1;
        if (r5 == 0) goto L_0x0040;
    L_0x0036:
        r5 = r11.audioSink;
        r7 = r14.pcmEncoding;
        r5 = r5.isEncodingSupported(r7);
        if (r5 == 0) goto L_0x0049;
    L_0x0040:
        r5 = r11.audioSink;
        r7 = 2;
        r5 = r5.isEncodingSupported(r7);
        if (r5 != 0) goto L_0x004a;
    L_0x0049:
        return r6;
    L_0x004a:
        r5 = r14.drmInitData;
        if (r5 == 0) goto L_0x005e;
    L_0x004e:
        r8 = 0;
        r9 = 0;
    L_0x0050:
        r10 = r5.schemeDataCount;
        if (r8 >= r10) goto L_0x005f;
    L_0x0054:
        r10 = r5.get(r8);
        r10 = r10.requiresSecureDecryption;
        r9 = r9 | r10;
        r8 = r8 + 1;
        goto L_0x0050;
    L_0x005e:
        r9 = 0;
    L_0x005f:
        r5 = r12.getDecoderInfo(r0, r9);
        if (r5 != 0) goto L_0x006f;
    L_0x0065:
        if (r9 == 0) goto L_0x006e;
    L_0x0067:
        r12 = r12.getDecoderInfo(r0, r2);
        if (r12 == 0) goto L_0x006e;
    L_0x006d:
        r6 = 2;
    L_0x006e:
        return r6;
    L_0x006f:
        if (r13 != 0) goto L_0x0072;
    L_0x0071:
        return r7;
    L_0x0072:
        r12 = com.google.android.exoplayer2.util.Util.SDK_INT;
        if (r12 < r3) goto L_0x008b;
    L_0x0076:
        r12 = r14.sampleRate;
        r13 = -1;
        if (r12 == r13) goto L_0x0081;
    L_0x007b:
        r12 = r5.isAudioSampleRateSupportedV21(r12);
        if (r12 == 0) goto L_0x008c;
    L_0x0081:
        r12 = r14.channelCount;
        if (r12 == r13) goto L_0x008b;
    L_0x0085:
        r12 = r5.isAudioChannelCountSupportedV21(r12);
        if (r12 == 0) goto L_0x008c;
    L_0x008b:
        r2 = 1;
    L_0x008c:
        if (r2 == 0) goto L_0x008f;
    L_0x008e:
        goto L_0x0090;
    L_0x008f:
        r4 = 3;
    L_0x0090:
        r12 = r1 | 8;
        r12 = r12 | r4;
        return r12;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.audio.MediaCodecAudioRenderer.supportsFormat(com.google.android.exoplayer2.mediacodec.MediaCodecSelector, com.google.android.exoplayer2.drm.DrmSessionManager, com.google.android.exoplayer2.Format):int");
    }

    protected MediaCodecInfo getDecoderInfo(MediaCodecSelector mediaCodecSelector, Format format, boolean z) throws DecoderQueryException {
        if (allowPassthrough(format.sampleMimeType)) {
            MediaCodecInfo passthroughDecoderInfo = mediaCodecSelector.getPassthroughDecoderInfo();
            if (passthroughDecoderInfo != null) {
                return passthroughDecoderInfo;
            }
        }
        return super.getDecoderInfo(mediaCodecSelector, format, z);
    }

    protected boolean allowPassthrough(String str) {
        str = MimeTypes.getEncoding(str);
        return (str == null || this.audioSink.isEncodingSupported(str) == null) ? null : true;
    }

    protected void configureCodec(MediaCodecInfo mediaCodecInfo, MediaCodec mediaCodec, Format format, MediaCrypto mediaCrypto) {
        this.codecMaxInputSize = getCodecMaxInputSize(mediaCodecInfo, format, getStreamFormats());
        this.codecNeedsDiscardChannelsWorkaround = codecNeedsDiscardChannelsWorkaround(mediaCodecInfo.name);
        this.passthroughEnabled = mediaCodecInfo.passthrough;
        mediaCodecInfo = mediaCodecInfo.mimeType;
        if (mediaCodecInfo == null) {
            mediaCodecInfo = MimeTypes.AUDIO_RAW;
        }
        mediaCodecInfo = getMediaFormat(format, mediaCodecInfo, this.codecMaxInputSize);
        mediaCodec.configure(mediaCodecInfo, null, mediaCrypto, 0);
        if (this.passthroughEnabled != null) {
            this.passthroughMediaFormat = mediaCodecInfo;
            this.passthroughMediaFormat.setString("mime", format.sampleMimeType);
            return;
        }
        this.passthroughMediaFormat = null;
    }

    protected void onCodecInitialized(String str, long j, long j2) {
        this.eventDispatcher.decoderInitialized(str, j, j2);
    }

    protected void onInputFormatChanged(Format format) throws ExoPlaybackException {
        super.onInputFormatChanged(format);
        this.eventDispatcher.inputFormatChanged(format);
        this.pcmEncoding = MimeTypes.AUDIO_RAW.equals(format.sampleMimeType) ? format.pcmEncoding : 2;
        this.channelCount = format.channelCount;
        this.encoderDelay = format.encoderDelay;
        this.encoderPadding = format.encoderPadding;
    }

    protected void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) throws ExoPlaybackException {
        mediaCodec = this.passthroughMediaFormat;
        if (mediaCodec != null) {
            mediaCodec = MimeTypes.getEncoding(mediaCodec.getString("mime"));
            mediaFormat = this.passthroughMediaFormat;
        } else {
            mediaCodec = this.pcmEncoding;
        }
        int i = mediaCodec;
        int integer = mediaFormat.getInteger("channel-count");
        int integer2 = mediaFormat.getInteger("sample-rate");
        if (this.codecNeedsDiscardChannelsWorkaround != null && integer == 6) {
            mediaFormat = this.channelCount;
            if (mediaFormat < 6) {
                mediaCodec = new int[mediaFormat];
                for (mediaFormat = null; mediaFormat < this.channelCount; mediaFormat++) {
                    mediaCodec[mediaFormat] = mediaFormat;
                }
                this.audioSink.configure(i, integer, integer2, 0, mediaCodec, this.encoderDelay, this.encoderPadding);
            }
        }
        mediaCodec = null;
        try {
            this.audioSink.configure(i, integer, integer2, 0, mediaCodec, this.encoderDelay, this.encoderPadding);
        } catch (MediaCodec mediaCodec2) {
            throw ExoPlaybackException.createForRenderer(mediaCodec2, getIndex());
        }
    }

    protected void onEnabled(boolean z) throws ExoPlaybackException {
        super.onEnabled(z);
        this.eventDispatcher.enabled(this.decoderCounters);
        z = getConfiguration().tunnelingAudioSessionId;
        if (z) {
            this.audioSink.enableTunnelingV21(z);
        } else {
            this.audioSink.disableTunneling();
        }
    }

    protected void onPositionReset(long j, boolean z) throws ExoPlaybackException {
        super.onPositionReset(j, z);
        this.audioSink.reset();
        this.currentPositionUs = j;
        this.allowFirstBufferPositionDiscontinuity = true;
        this.allowPositionDiscontinuity = true;
    }

    protected void onStarted() {
        super.onStarted();
        this.audioSink.play();
    }

    protected void onStopped() {
        updateCurrentPosition();
        this.audioSink.pause();
        super.onStopped();
    }

    protected void onDisabled() {
        try {
            this.audioSink.release();
            try {
                super.onDisabled();
            } finally {
                this.decoderCounters.ensureUpdated();
                this.eventDispatcher.disabled(this.decoderCounters);
            }
        } catch (Throwable th) {
            super.onDisabled();
        } finally {
            this.decoderCounters.ensureUpdated();
            this.eventDispatcher.disabled(this.decoderCounters);
        }
    }

    public boolean isEnded() {
        return super.isEnded() && this.audioSink.isEnded();
    }

    public boolean isReady() {
        if (!this.audioSink.hasPendingData()) {
            if (!super.isReady()) {
                return false;
            }
        }
        return true;
    }

    public long getPositionUs() {
        if (getState() == 2) {
            updateCurrentPosition();
        }
        return this.currentPositionUs;
    }

    public PlaybackParameters setPlaybackParameters(PlaybackParameters playbackParameters) {
        return this.audioSink.setPlaybackParameters(playbackParameters);
    }

    public PlaybackParameters getPlaybackParameters() {
        return this.audioSink.getPlaybackParameters();
    }

    protected void onQueueInputBuffer(DecoderInputBuffer decoderInputBuffer) {
        if (this.allowFirstBufferPositionDiscontinuity && !decoderInputBuffer.isDecodeOnly()) {
            if (Math.abs(decoderInputBuffer.timeUs - this.currentPositionUs) > 500000) {
                this.currentPositionUs = decoderInputBuffer.timeUs;
            }
            this.allowFirstBufferPositionDiscontinuity = null;
        }
    }

    protected boolean processOutputBuffer(long j, long j2, MediaCodec mediaCodec, ByteBuffer byteBuffer, int i, int i2, long j3, boolean z) throws ExoPlaybackException {
        if (this.passthroughEnabled != null && (i2 & 2) != null) {
            mediaCodec.releaseOutputBuffer(i, false);
            return true;
        } else if (z) {
            mediaCodec.releaseOutputBuffer(i, false);
            j = this.decoderCounters;
            j.skippedOutputBufferCount++;
            this.audioSink.handleDiscontinuity();
            return true;
        } else {
            try {
                if (this.audioSink.handleBuffer(byteBuffer, j3) == null) {
                    return false;
                }
                mediaCodec.releaseOutputBuffer(i, false);
                j = this.decoderCounters;
                j.renderedOutputBufferCount++;
                return true;
            } catch (InitializationException e) {
                j = e;
                throw ExoPlaybackException.createForRenderer(j, getIndex());
            } catch (WriteException e2) {
                j = e2;
                throw ExoPlaybackException.createForRenderer(j, getIndex());
            }
        }
    }

    protected void renderToEndOfStream() throws ExoPlaybackException {
        try {
            this.audioSink.playToEndOfStream();
        } catch (Exception e) {
            throw ExoPlaybackException.createForRenderer(e, getIndex());
        }
    }

    public void handleMessage(int i, Object obj) throws ExoPlaybackException {
        if (i == 2) {
            this.audioSink.setVolume(((Float) obj).floatValue());
        } else if (i != 3) {
            super.handleMessage(i, obj);
        } else {
            this.audioSink.setAudioAttributes((AudioAttributes) obj);
        }
    }

    protected int getCodecMaxInputSize(MediaCodecInfo mediaCodecInfo, Format format, Format[] formatArr) {
        return getCodecMaxInputSize(mediaCodecInfo, format);
    }

    private int getCodecMaxInputSize(MediaCodecInfo mediaCodecInfo, Format format) {
        if (Util.SDK_INT < 24) {
            if ("OMX.google.raw.decoder".equals(mediaCodecInfo.name) != null) {
                mediaCodecInfo = true;
                if (Util.SDK_INT == 23) {
                    PackageManager packageManager = this.context.getPackageManager();
                    if (packageManager != null && packageManager.hasSystemFeature("android.software.leanback")) {
                        mediaCodecInfo = null;
                    }
                }
                if (mediaCodecInfo != null) {
                    return -1;
                }
            }
        }
        return format.maxInputSize;
    }

    @SuppressLint({"InlinedApi"})
    protected MediaFormat getMediaFormat(Format format, String str, int i) {
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger("channel-count", format.channelCount);
        mediaFormat.setInteger("sample-rate", format.sampleRate);
        MediaFormatUtil.setCsdBuffers(mediaFormat, format.initializationData);
        MediaFormatUtil.maybeSetInteger(mediaFormat, "max-input-size", i);
        if (Util.SDK_INT >= 23) {
            mediaFormat.setInteger("priority", null);
        }
        return mediaFormat;
    }

    private void updateCurrentPosition() {
        long currentPositionUs = this.audioSink.getCurrentPositionUs(isEnded());
        if (currentPositionUs != Long.MIN_VALUE) {
            if (!this.allowPositionDiscontinuity) {
                currentPositionUs = Math.max(this.currentPositionUs, currentPositionUs);
            }
            this.currentPositionUs = currentPositionUs;
            this.allowPositionDiscontinuity = false;
        }
    }

    private static boolean areAdaptationCompatible(Format format, Format format2) {
        return (format.sampleMimeType.equals(format2.sampleMimeType) && format.channelCount == format2.channelCount && format.sampleRate == format2.sampleRate && format.encoderDelay == 0 && format.encoderPadding == 0 && format2.encoderDelay == 0 && format2.encoderPadding == 0 && format.initializationDataEquals(format2) != null) ? true : null;
    }

    private static boolean codecNeedsDiscardChannelsWorkaround(String str) {
        if (Util.SDK_INT < 24 && "OMX.SEC.aac.dec".equals(str) != null) {
            if (!("samsung".equals(Util.MANUFACTURER) == null || (Util.DEVICE.startsWith("zeroflte") == null && Util.DEVICE.startsWith("herolte") == null && Util.DEVICE.startsWith("heroqlte") == null))) {
                return true;
            }
        }
        return null;
    }
}

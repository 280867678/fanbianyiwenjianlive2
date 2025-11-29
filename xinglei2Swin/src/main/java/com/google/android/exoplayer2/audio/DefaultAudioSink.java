package com.google.android.exoplayer2.audio;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.media.AudioAttributes;
import android.media.AudioAttributes.Builder;
import android.media.AudioFormat;
import android.media.AudioTrack;
import android.os.ConditionVariable;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.PlaybackParameters;
import com.google.android.exoplayer2.audio.AudioSink.ConfigurationException;
import com.google.android.exoplayer2.audio.AudioSink.InitializationException;
import com.google.android.exoplayer2.audio.AudioSink.Listener;
import com.google.android.exoplayer2.audio.AudioSink.WriteException;
import com.google.android.exoplayer2.upstream.cache.CacheDataSink;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.tencent.smtt.sdk.TbsListener.ErrorCode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

public final class DefaultAudioSink implements AudioSink {
    private static final int BUFFER_MULTIPLICATION_FACTOR = 4;
    private static final int ERROR_BAD_VALUE = -2;
    private static final long MAX_BUFFER_DURATION_US = 750000;
    private static final long MIN_BUFFER_DURATION_US = 250000;
    private static final int MODE_STATIC = 0;
    private static final int MODE_STREAM = 1;
    private static final long PASSTHROUGH_BUFFER_DURATION_US = 250000;
    private static final int START_IN_SYNC = 1;
    private static final int START_NEED_SYNC = 2;
    private static final int START_NOT_SET = 0;
    private static final int STATE_INITIALIZED = 1;
    private static final String TAG = "AudioTrack";
    @SuppressLint({"InlinedApi"})
    private static final int WRITE_NON_BLOCKING = 1;
    public static boolean enablePreV21AudioSessionWorkaround;
    public static boolean failOnSpuriousAudioTimestamp;
    private AudioProcessor[] activeAudioProcessors;
    @Nullable
    private PlaybackParameters afterDrainPlaybackParameters;
    private AudioAttributes audioAttributes;
    @Nullable
    private final AudioCapabilities audioCapabilities;
    private final DefaultAudioSink$AudioProcessorChain audioProcessorChain;
    private int audioSessionId;
    private AudioTrack audioTrack;
    private final AudioTrackPositionTracker audioTrackPositionTracker;
    @Nullable
    private ByteBuffer avSyncHeader;
    private int bufferSize;
    private int bytesUntilNextAvSync;
    private boolean canApplyPlaybackParameters;
    private final ChannelMappingAudioProcessor channelMappingAudioProcessor;
    private int drainingAudioProcessorIndex;
    private final boolean enableConvertHighResIntPcmToFloat;
    private int framesPerEncodedSample;
    private boolean handledEndOfStream;
    @Nullable
    private ByteBuffer inputBuffer;
    private int inputSampleRate;
    private boolean isInputPcm;
    @Nullable
    private AudioTrack keepSessionIdAudioTrack;
    private long lastFeedElapsedRealtimeMs;
    @Nullable
    private Listener listener;
    @Nullable
    private ByteBuffer outputBuffer;
    private ByteBuffer[] outputBuffers;
    private int outputChannelConfig;
    private int outputEncoding;
    private int outputPcmFrameSize;
    private int outputSampleRate;
    private int pcmFrameSize;
    private PlaybackParameters playbackParameters;
    private final ArrayDeque<DefaultAudioSink$PlaybackParametersCheckpoint> playbackParametersCheckpoints;
    private long playbackParametersOffsetUs;
    private long playbackParametersPositionUs;
    private boolean playing;
    private byte[] preV21OutputBuffer;
    private int preV21OutputBufferOffset;
    private boolean processingEnabled;
    private final ConditionVariable releasingConditionVariable;
    private boolean shouldConvertHighResIntPcmToFloat;
    private int startMediaTimeState;
    private long startMediaTimeUs;
    private long submittedEncodedFrames;
    private long submittedPcmBytes;
    private final AudioProcessor[] toFloatPcmAvailableAudioProcessors;
    private final AudioProcessor[] toIntPcmAvailableAudioProcessors;
    private final TrimmingAudioProcessor trimmingAudioProcessor;
    private boolean tunneling;
    private float volume;
    private long writtenEncodedFrames;
    private long writtenPcmBytes;

    public static class DefaultAudioProcessorChain implements DefaultAudioSink$AudioProcessorChain {
        private final AudioProcessor[] audioProcessors;
        private final SilenceSkippingAudioProcessor silenceSkippingAudioProcessor = new SilenceSkippingAudioProcessor();
        private final SonicAudioProcessor sonicAudioProcessor = new SonicAudioProcessor();

        public DefaultAudioProcessorChain(AudioProcessor... audioProcessorArr) {
            this.audioProcessors = (AudioProcessor[]) Arrays.copyOf(audioProcessorArr, audioProcessorArr.length + 2);
            AudioProcessor[] audioProcessorArr2 = this.audioProcessors;
            audioProcessorArr2[audioProcessorArr.length] = this.silenceSkippingAudioProcessor;
            audioProcessorArr2[audioProcessorArr.length + 1] = this.sonicAudioProcessor;
        }

        public AudioProcessor[] getAudioProcessors() {
            return this.audioProcessors;
        }

        public PlaybackParameters applyPlaybackParameters(PlaybackParameters playbackParameters) {
            this.silenceSkippingAudioProcessor.setEnabled(playbackParameters.skipSilence);
            return new PlaybackParameters(this.sonicAudioProcessor.setSpeed(playbackParameters.speed), this.sonicAudioProcessor.setPitch(playbackParameters.pitch), playbackParameters.skipSilence);
        }

        public long getMediaDuration(long j) {
            return this.sonicAudioProcessor.scaleDurationForSpeedup(j);
        }

        public long getSkippedOutputFrameCount() {
            return this.silenceSkippingAudioProcessor.getSkippedFrames();
        }
    }

    private final class PositionTrackerListener implements AudioTrackPositionTracker.Listener {
        private PositionTrackerListener() {
        }

        public void onPositionFramesMismatch(long j, long j2, long j3, long j4) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Spurious audio timestamp (frame position mismatch): ");
            stringBuilder.append(j);
            j = ", ";
            stringBuilder.append(j);
            stringBuilder.append(j2);
            stringBuilder.append(j);
            stringBuilder.append(j3);
            stringBuilder.append(j);
            stringBuilder.append(j4);
            stringBuilder.append(j);
            stringBuilder.append(DefaultAudioSink.this.getSubmittedFrames());
            stringBuilder.append(j);
            stringBuilder.append(DefaultAudioSink.this.getWrittenFrames());
            j = stringBuilder.toString();
            if (DefaultAudioSink.failOnSpuriousAudioTimestamp) {
                throw new DefaultAudioSink$InvalidAudioTrackTimestampException(j, 0);
            }
            Log.w(DefaultAudioSink.TAG, j);
        }

        public void onSystemTimeUsMismatch(long j, long j2, long j3, long j4) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Spurious audio timestamp (system clock mismatch): ");
            stringBuilder.append(j);
            j = ", ";
            stringBuilder.append(j);
            stringBuilder.append(j2);
            stringBuilder.append(j);
            stringBuilder.append(j3);
            stringBuilder.append(j);
            stringBuilder.append(j4);
            stringBuilder.append(j);
            stringBuilder.append(DefaultAudioSink.this.getSubmittedFrames());
            stringBuilder.append(j);
            stringBuilder.append(DefaultAudioSink.this.getWrittenFrames());
            j = stringBuilder.toString();
            if (DefaultAudioSink.failOnSpuriousAudioTimestamp) {
                throw new DefaultAudioSink$InvalidAudioTrackTimestampException(j, 0);
            }
            Log.w(DefaultAudioSink.TAG, j);
        }

        public void onInvalidLatency(long j) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Ignoring impossibly large audio latency: ");
            stringBuilder.append(j);
            Log.w(DefaultAudioSink.TAG, stringBuilder.toString());
        }

        public void onUnderrun(int i, long j) {
            if (DefaultAudioSink.this.listener != null) {
                DefaultAudioSink.this.listener.onUnderrun(i, j, SystemClock.elapsedRealtime() - DefaultAudioSink.this.lastFeedElapsedRealtimeMs);
            }
        }
    }

    public DefaultAudioSink(@Nullable AudioCapabilities audioCapabilities, AudioProcessor[] audioProcessorArr) {
        this(audioCapabilities, audioProcessorArr, false);
    }

    public DefaultAudioSink(@Nullable AudioCapabilities audioCapabilities, AudioProcessor[] audioProcessorArr, boolean z) {
        this(audioCapabilities, new DefaultAudioProcessorChain(audioProcessorArr), z);
    }

    public DefaultAudioSink(@Nullable AudioCapabilities audioCapabilities, DefaultAudioSink$AudioProcessorChain defaultAudioSink$AudioProcessorChain, boolean z) {
        this.audioCapabilities = audioCapabilities;
        this.audioProcessorChain = (DefaultAudioSink$AudioProcessorChain) Assertions.checkNotNull(defaultAudioSink$AudioProcessorChain);
        this.enableConvertHighResIntPcmToFloat = z;
        this.releasingConditionVariable = new ConditionVariable(true);
        this.audioTrackPositionTracker = new AudioTrackPositionTracker(new PositionTrackerListener());
        this.channelMappingAudioProcessor = new ChannelMappingAudioProcessor();
        this.trimmingAudioProcessor = new TrimmingAudioProcessor();
        audioCapabilities = new ArrayList();
        Collections.addAll(audioCapabilities, new AudioProcessor[]{new ResamplingAudioProcessor(), this.channelMappingAudioProcessor, this.trimmingAudioProcessor});
        Collections.addAll(audioCapabilities, defaultAudioSink$AudioProcessorChain.getAudioProcessors());
        this.toIntPcmAvailableAudioProcessors = (AudioProcessor[]) audioCapabilities.toArray(new AudioProcessor[audioCapabilities.size()]);
        this.toFloatPcmAvailableAudioProcessors = new AudioProcessor[]{new FloatResamplingAudioProcessor()};
        this.volume = 1.0f;
        this.startMediaTimeState = 0;
        this.audioAttributes = AudioAttributes.DEFAULT;
        this.audioSessionId = 0;
        this.playbackParameters = PlaybackParameters.DEFAULT;
        this.drainingAudioProcessorIndex = -1;
        this.activeAudioProcessors = new AudioProcessor[0];
        this.outputBuffers = new ByteBuffer[0];
        this.playbackParametersCheckpoints = new ArrayDeque();
    }

    public void setListener(Listener listener) {
        this.listener = listener;
    }

    public boolean isEncodingSupported(int i) {
        boolean z = true;
        if (Util.isEncodingPcm(i)) {
            if (i == 4) {
                if (Util.SDK_INT < 21) {
                    z = false;
                }
            }
            return z;
        }
        AudioCapabilities audioCapabilities = this.audioCapabilities;
        if (audioCapabilities == null || audioCapabilities.supportsEncoding(i) == 0) {
            z = false;
        }
        return z;
    }

    public long getCurrentPositionUs(boolean z) {
        if (isInitialized()) {
            if (this.startMediaTimeState != 0) {
                return this.startMediaTimeUs + applySkipping(applySpeedup(Math.min(this.audioTrackPositionTracker.getCurrentPositionUs(z), framesToDurationUs(getWrittenFrames()))));
            }
        }
        return Long.MIN_VALUE;
    }

    public void configure(int i, int i2, int i3, int i4, @Nullable int[] iArr, int i5, int i6) throws ConfigurationException {
        this.inputSampleRate = i3;
        this.isInputPcm = Util.isEncodingPcm(i);
        boolean z = true;
        boolean z2 = this.enableConvertHighResIntPcmToFloat && isEncodingSupported(1073741824) && Util.isEncodingHighResolutionIntegerPcm(i);
        this.shouldConvertHighResIntPcmToFloat = z2;
        if (this.isInputPcm) {
            this.pcmFrameSize = Util.getPcmFrameSize(i, i2);
        }
        int i7 = 4;
        z2 = this.isInputPcm && i != 4;
        boolean z3 = z2 && !this.shouldConvertHighResIntPcmToFloat;
        this.canApplyPlaybackParameters = z3;
        if (z2) {
            this.trimmingAudioProcessor.setTrimFrameCount(i5, i6);
            this.channelMappingAudioProcessor.setChannelMap(iArr);
            iArr = getAvailableAudioProcessors();
            i5 = iArr.length;
            int i8 = i;
            i6 = i3;
            i = 0;
            i3 = 0;
            while (i < i5) {
                AudioProcessor audioProcessor = iArr[i];
                try {
                    i3 |= audioProcessor.configure(i6, i2, i8);
                    if (audioProcessor.isActive()) {
                        i2 = audioProcessor.getOutputChannelCount();
                        i6 = audioProcessor.getOutputSampleRateHz();
                        i8 = audioProcessor.getOutputEncoding();
                    }
                    i++;
                } catch (int i9) {
                    throw new ConfigurationException(i9);
                }
            }
            i9 = i8;
        } else {
            i6 = i3;
            i3 = 0;
        }
        iArr = 252;
        switch (i2) {
            case 1:
                break;
            case 2:
                i7 = 12;
                break;
            case 3:
                i7 = 28;
                break;
            case 4:
                i7 = 204;
                break;
            case 5:
                i7 = ErrorCode.COPY_INSTALL_SUCCESS;
                break;
            case 6:
                i7 = 252;
                break;
            case 7:
                i7 = 1276;
                break;
            case 8:
                i7 = C.CHANNEL_OUT_7POINT1_SURROUND;
                break;
            default:
                i3 = new StringBuilder();
                i3.append("Unsupported channel count: ");
                i3.append(i2);
                throw new ConfigurationException(i3.toString());
        }
        if (Util.SDK_INT <= 23) {
            if ("foster".equals(Util.DEVICE)) {
                if ("NVIDIA".equals(Util.MANUFACTURER)) {
                    if (!(i2 == 3 || i2 == 5)) {
                        if (i2 == 7) {
                            iArr = C.CHANNEL_OUT_7POINT1_SURROUND;
                        }
                    }
                    if (Util.SDK_INT <= 25) {
                        if ("fugu".equals(Util.DEVICE) && !this.isInputPcm && i2 == 1) {
                            iArr = 12;
                        }
                    }
                    if (i3 == 0 || isInitialized() == 0 || this.outputEncoding != i9 || this.outputSampleRate != i6 || this.outputChannelConfig != iArr) {
                        reset();
                        this.processingEnabled = z2;
                        this.outputSampleRate = i6;
                        this.outputChannelConfig = iArr;
                        this.outputEncoding = i9;
                        this.outputPcmFrameSize = this.isInputPcm == 0 ? Util.getPcmFrameSize(this.outputEncoding, i2) : -1;
                        if (i4 != 0) {
                            this.bufferSize = i4;
                        } else if (this.isInputPcm == 0) {
                            i9 = AudioTrack.getMinBufferSize(i6, iArr, this.outputEncoding);
                            if (i9 != -2) {
                                z = false;
                            }
                            Assertions.checkState(z);
                            this.bufferSize = Util.constrainValue(i9 * 4, ((int) durationUsToFrames(250000)) * this.outputPcmFrameSize, (int) Math.max((long) i9, durationUsToFrames(MAX_BUFFER_DURATION_US) * ((long) this.outputPcmFrameSize)));
                        } else {
                            i9 = this.outputEncoding;
                            if (i9 != 5) {
                                if (i9 == 6) {
                                    if (i9 != 7) {
                                        this.bufferSize = CpioConstants.C_ISSOCK;
                                    } else {
                                        this.bufferSize = 294912;
                                    }
                                }
                            }
                            this.bufferSize = CacheDataSink.DEFAULT_BUFFER_SIZE;
                        }
                    }
                    return;
                }
            }
        }
        iArr = i7;
        if (Util.SDK_INT <= 25) {
            iArr = 12;
        }
        if (i3 == 0) {
        }
        reset();
        this.processingEnabled = z2;
        this.outputSampleRate = i6;
        this.outputChannelConfig = iArr;
        this.outputEncoding = i9;
        if (this.isInputPcm == 0) {
        }
        this.outputPcmFrameSize = this.isInputPcm == 0 ? Util.getPcmFrameSize(this.outputEncoding, i2) : -1;
        if (i4 != 0) {
            this.bufferSize = i4;
        } else if (this.isInputPcm == 0) {
            i9 = this.outputEncoding;
            if (i9 != 5) {
                if (i9 == 6) {
                    if (i9 != 7) {
                        this.bufferSize = 294912;
                    } else {
                        this.bufferSize = CpioConstants.C_ISSOCK;
                    }
                }
            }
            this.bufferSize = CacheDataSink.DEFAULT_BUFFER_SIZE;
        } else {
            i9 = AudioTrack.getMinBufferSize(i6, iArr, this.outputEncoding);
            if (i9 != -2) {
                z = false;
            }
            Assertions.checkState(z);
            this.bufferSize = Util.constrainValue(i9 * 4, ((int) durationUsToFrames(250000)) * this.outputPcmFrameSize, (int) Math.max((long) i9, durationUsToFrames(MAX_BUFFER_DURATION_US) * ((long) this.outputPcmFrameSize)));
        }
    }

    private void setupAudioProcessors() {
        ArrayList arrayList = new ArrayList();
        for (AudioProcessor audioProcessor : getAvailableAudioProcessors()) {
            if (audioProcessor.isActive()) {
                arrayList.add(audioProcessor);
            } else {
                audioProcessor.flush();
            }
        }
        int size = arrayList.size();
        this.activeAudioProcessors = (AudioProcessor[]) arrayList.toArray(new AudioProcessor[size]);
        this.outputBuffers = new ByteBuffer[size];
        flushAudioProcessors();
    }

    private void flushAudioProcessors() {
        int i = 0;
        while (true) {
            AudioProcessor[] audioProcessorArr = this.activeAudioProcessors;
            if (i < audioProcessorArr.length) {
                AudioProcessor audioProcessor = audioProcessorArr[i];
                audioProcessor.flush();
                this.outputBuffers[i] = audioProcessor.getOutput();
                i++;
            } else {
                return;
            }
        }
    }

    private void initialize() throws InitializationException {
        this.releasingConditionVariable.block();
        this.audioTrack = initializeAudioTrack();
        int audioSessionId = this.audioTrack.getAudioSessionId();
        if (enablePreV21AudioSessionWorkaround && Util.SDK_INT < 21) {
            AudioTrack audioTrack = this.keepSessionIdAudioTrack;
            if (!(audioTrack == null || audioSessionId == audioTrack.getAudioSessionId())) {
                releaseKeepSessionIdAudioTrack();
            }
            if (this.keepSessionIdAudioTrack == null) {
                this.keepSessionIdAudioTrack = initializeKeepSessionIdAudioTrack(audioSessionId);
            }
        }
        if (this.audioSessionId != audioSessionId) {
            this.audioSessionId = audioSessionId;
            Listener listener = this.listener;
            if (listener != null) {
                listener.onAudioSessionId(audioSessionId);
            }
        }
        this.playbackParameters = this.canApplyPlaybackParameters ? this.audioProcessorChain.applyPlaybackParameters(this.playbackParameters) : PlaybackParameters.DEFAULT;
        setupAudioProcessors();
        this.audioTrackPositionTracker.setAudioTrack(this.audioTrack, this.outputEncoding, this.outputPcmFrameSize, this.bufferSize);
        setVolumeInternal();
    }

    public void play() {
        this.playing = true;
        if (isInitialized()) {
            this.audioTrackPositionTracker.start();
            this.audioTrack.play();
        }
    }

    public void handleDiscontinuity() {
        if (this.startMediaTimeState == 1) {
            this.startMediaTimeState = 2;
        }
    }

    public boolean handleBuffer(ByteBuffer byteBuffer, long j) throws InitializationException, WriteException {
        boolean z;
        String str;
        long inputFramesToDurationUs;
        Listener listener;
        ByteBuffer byteBuffer2 = byteBuffer;
        long j2 = j;
        ByteBuffer byteBuffer3 = this.inputBuffer;
        if (byteBuffer3 != null) {
            if (byteBuffer2 != byteBuffer3) {
                z = false;
                Assertions.checkArgument(z);
                if (!isInitialized()) {
                    initialize();
                    if (r0.playing) {
                        play();
                    }
                }
                if (!r0.audioTrackPositionTracker.mayHandleBuffer(getWrittenFrames())) {
                    return false;
                }
                byteBuffer3 = r0.inputBuffer;
                str = TAG;
                if (byteBuffer3 == null) {
                    if (!byteBuffer.hasRemaining()) {
                        return true;
                    }
                    if (!r0.isInputPcm && r0.framesPerEncodedSample == 0) {
                        r0.framesPerEncodedSample = getFramesPerEncodedSample(r0.outputEncoding, byteBuffer2);
                        if (r0.framesPerEncodedSample == 0) {
                            return true;
                        }
                    }
                    if (r0.afterDrainPlaybackParameters != null) {
                        if (!drainAudioProcessorsToEndOfStream()) {
                            return false;
                        }
                        PlaybackParameters playbackParameters = r0.afterDrainPlaybackParameters;
                        r0.afterDrainPlaybackParameters = null;
                        r0.playbackParametersCheckpoints.add(new DefaultAudioSink$PlaybackParametersCheckpoint(r0.audioProcessorChain.applyPlaybackParameters(playbackParameters), Math.max(0, j2), framesToDurationUs(getWrittenFrames()), null));
                        setupAudioProcessors();
                    }
                    if (r0.startMediaTimeState != 0) {
                        r0.startMediaTimeUs = Math.max(0, j2);
                        r0.startMediaTimeState = 1;
                    } else {
                        inputFramesToDurationUs = r0.startMediaTimeUs + inputFramesToDurationUs(getSubmittedFrames());
                        if (r0.startMediaTimeState == 1 && Math.abs(inputFramesToDurationUs - j2) > 200000) {
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("Discontinuity detected [expected ");
                            stringBuilder.append(inputFramesToDurationUs);
                            stringBuilder.append(", got ");
                            stringBuilder.append(j2);
                            stringBuilder.append("]");
                            Log.e(str, stringBuilder.toString());
                            r0.startMediaTimeState = 2;
                        }
                        if (r0.startMediaTimeState == 2) {
                            r0.startMediaTimeUs += j2 - inputFramesToDurationUs;
                            r0.startMediaTimeState = 1;
                            listener = r0.listener;
                            if (listener != null) {
                                listener.onPositionDiscontinuity();
                            }
                        }
                    }
                    if (r0.isInputPcm) {
                        r0.submittedEncodedFrames += (long) r0.framesPerEncodedSample;
                    } else {
                        r0.submittedPcmBytes += (long) byteBuffer.remaining();
                    }
                    r0.inputBuffer = byteBuffer2;
                }
                if (r0.processingEnabled) {
                    writeBuffer(r0.inputBuffer, j2);
                } else {
                    processBuffers(j2);
                }
                if (!r0.inputBuffer.hasRemaining()) {
                    r0.inputBuffer = null;
                    return true;
                } else if (r0.audioTrackPositionTracker.isStalled(getWrittenFrames())) {
                    return false;
                } else {
                    Log.w(str, "Resetting stalled audio track");
                    reset();
                    return true;
                }
            }
        }
        z = true;
        Assertions.checkArgument(z);
        if (isInitialized()) {
            initialize();
            if (r0.playing) {
                play();
            }
        }
        if (!r0.audioTrackPositionTracker.mayHandleBuffer(getWrittenFrames())) {
            return false;
        }
        byteBuffer3 = r0.inputBuffer;
        str = TAG;
        if (byteBuffer3 == null) {
            if (!byteBuffer.hasRemaining()) {
                return true;
            }
            r0.framesPerEncodedSample = getFramesPerEncodedSample(r0.outputEncoding, byteBuffer2);
            if (r0.framesPerEncodedSample == 0) {
                return true;
            }
            if (r0.afterDrainPlaybackParameters != null) {
                if (!drainAudioProcessorsToEndOfStream()) {
                    return false;
                }
                PlaybackParameters playbackParameters2 = r0.afterDrainPlaybackParameters;
                r0.afterDrainPlaybackParameters = null;
                r0.playbackParametersCheckpoints.add(new DefaultAudioSink$PlaybackParametersCheckpoint(r0.audioProcessorChain.applyPlaybackParameters(playbackParameters2), Math.max(0, j2), framesToDurationUs(getWrittenFrames()), null));
                setupAudioProcessors();
            }
            if (r0.startMediaTimeState != 0) {
                inputFramesToDurationUs = r0.startMediaTimeUs + inputFramesToDurationUs(getSubmittedFrames());
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("Discontinuity detected [expected ");
                stringBuilder2.append(inputFramesToDurationUs);
                stringBuilder2.append(", got ");
                stringBuilder2.append(j2);
                stringBuilder2.append("]");
                Log.e(str, stringBuilder2.toString());
                r0.startMediaTimeState = 2;
                if (r0.startMediaTimeState == 2) {
                    r0.startMediaTimeUs += j2 - inputFramesToDurationUs;
                    r0.startMediaTimeState = 1;
                    listener = r0.listener;
                    if (listener != null) {
                        listener.onPositionDiscontinuity();
                    }
                }
            } else {
                r0.startMediaTimeUs = Math.max(0, j2);
                r0.startMediaTimeState = 1;
            }
            if (r0.isInputPcm) {
                r0.submittedEncodedFrames += (long) r0.framesPerEncodedSample;
            } else {
                r0.submittedPcmBytes += (long) byteBuffer.remaining();
            }
            r0.inputBuffer = byteBuffer2;
        }
        if (r0.processingEnabled) {
            writeBuffer(r0.inputBuffer, j2);
        } else {
            processBuffers(j2);
        }
        if (!r0.inputBuffer.hasRemaining()) {
            r0.inputBuffer = null;
            return true;
        } else if (r0.audioTrackPositionTracker.isStalled(getWrittenFrames())) {
            return false;
        } else {
            Log.w(str, "Resetting stalled audio track");
            reset();
            return true;
        }
    }

    private void processBuffers(long j) throws WriteException {
        int length = this.activeAudioProcessors.length;
        int i = length;
        while (i >= 0) {
            ByteBuffer byteBuffer;
            if (i > 0) {
                byteBuffer = this.outputBuffers[i - 1];
            } else {
                byteBuffer = this.inputBuffer;
                if (byteBuffer == null) {
                    byteBuffer = AudioProcessor.EMPTY_BUFFER;
                }
            }
            if (i == length) {
                writeBuffer(byteBuffer, j);
            } else {
                AudioProcessor audioProcessor = this.activeAudioProcessors[i];
                audioProcessor.queueInput(byteBuffer);
                ByteBuffer output = audioProcessor.getOutput();
                this.outputBuffers[i] = output;
                if (output.hasRemaining()) {
                    i++;
                }
            }
            if (!byteBuffer.hasRemaining()) {
                i--;
            } else {
                return;
            }
        }
    }

    private void writeBuffer(ByteBuffer byteBuffer, long j) throws WriteException {
        if (byteBuffer.hasRemaining()) {
            int remaining;
            ByteBuffer byteBuffer2 = this.outputBuffer;
            boolean z = true;
            int i = 0;
            if (byteBuffer2 != null) {
                Assertions.checkArgument(byteBuffer2 == byteBuffer);
            } else {
                this.outputBuffer = byteBuffer;
                if (Util.SDK_INT < 21) {
                    remaining = byteBuffer.remaining();
                    byte[] bArr = this.preV21OutputBuffer;
                    if (bArr == null || bArr.length < remaining) {
                        this.preV21OutputBuffer = new byte[remaining];
                    }
                    int position = byteBuffer.position();
                    byteBuffer.get(this.preV21OutputBuffer, 0, remaining);
                    byteBuffer.position(position);
                    this.preV21OutputBufferOffset = 0;
                }
            }
            remaining = byteBuffer.remaining();
            if (Util.SDK_INT < 21) {
                j = this.audioTrackPositionTracker.getAvailableBufferSize(this.writtenPcmBytes);
                if (j > null) {
                    i = this.audioTrack.write(this.preV21OutputBuffer, this.preV21OutputBufferOffset, Math.min(remaining, j));
                    if (i > 0) {
                        this.preV21OutputBufferOffset += i;
                        byteBuffer.position(byteBuffer.position() + i);
                    }
                }
            } else if (this.tunneling) {
                if (j == C.TIME_UNSET) {
                    z = false;
                }
                Assertions.checkState(z);
                i = writeNonBlockingWithAvSyncV21(this.audioTrack, byteBuffer, remaining, j);
            } else {
                i = writeNonBlockingV21(this.audioTrack, byteBuffer, remaining);
            }
            this.lastFeedElapsedRealtimeMs = SystemClock.elapsedRealtime();
            if (i >= 0) {
                if (this.isInputPcm != null) {
                    this.writtenPcmBytes += (long) i;
                }
                if (i == remaining) {
                    if (this.isInputPcm == null) {
                        this.writtenEncodedFrames += (long) this.framesPerEncodedSample;
                    }
                    this.outputBuffer = null;
                }
                return;
            }
            throw new WriteException(i);
        }
    }

    public void playToEndOfStream() throws WriteException {
        if (!this.handledEndOfStream) {
            if (!isInitialized()) {
                return;
            }
            if (drainAudioProcessorsToEndOfStream()) {
                this.audioTrackPositionTracker.handleEndOfStream(getWrittenFrames());
                this.audioTrack.stop();
                this.bytesUntilNextAvSync = 0;
                this.handledEndOfStream = true;
            }
        }
    }

    private boolean drainAudioProcessorsToEndOfStream() throws com.google.android.exoplayer2.audio.AudioSink.WriteException {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:37)
	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:61)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:33)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r9 = this;
        r0 = r9.drainingAudioProcessorIndex;
        r1 = -1;
        r2 = 1;
        r3 = 0;
        if (r0 != r1) goto L_0x0014;
    L_0x0007:
        r0 = r9.processingEnabled;
        if (r0 == 0) goto L_0x000d;
    L_0x000b:
        r0 = 0;
        goto L_0x0010;
    L_0x000d:
        r0 = r9.activeAudioProcessors;
        r0 = r0.length;
    L_0x0010:
        r9.drainingAudioProcessorIndex = r0;
    L_0x0012:
        r0 = 1;
        goto L_0x0015;
    L_0x0014:
        r0 = 0;
    L_0x0015:
        r4 = r9.drainingAudioProcessorIndex;
        r5 = r9.activeAudioProcessors;
        r6 = r5.length;
        r7 = -9223372036854775807; // 0x8000000000000001 float:1.4E-45 double:-4.9E-324;
        if (r4 >= r6) goto L_0x0038;
    L_0x0021:
        r4 = r5[r4];
        if (r0 == 0) goto L_0x0028;
    L_0x0025:
        r4.queueEndOfStream();
    L_0x0028:
        r9.processBuffers(r7);
        r0 = r4.isEnded();
        if (r0 != 0) goto L_0x0032;
    L_0x0031:
        return r3;
    L_0x0032:
        r0 = r9.drainingAudioProcessorIndex;
        r0 = r0 + r2;
        r9.drainingAudioProcessorIndex = r0;
        goto L_0x0012;
    L_0x0038:
        r0 = r9.outputBuffer;
        if (r0 == 0) goto L_0x0044;
    L_0x003c:
        r9.writeBuffer(r0, r7);
        r0 = r9.outputBuffer;
        if (r0 == 0) goto L_0x0044;
    L_0x0043:
        return r3;
    L_0x0044:
        r9.drainingAudioProcessorIndex = r1;
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.audio.DefaultAudioSink.drainAudioProcessorsToEndOfStream():boolean");
    }

    public boolean isEnded() {
        if (isInitialized()) {
            if (!this.handledEndOfStream || hasPendingData()) {
                return false;
            }
        }
        return true;
    }

    public boolean hasPendingData() {
        return isInitialized() && this.audioTrackPositionTracker.hasPendingData(getWrittenFrames());
    }

    public PlaybackParameters setPlaybackParameters(PlaybackParameters playbackParameters) {
        if (!isInitialized() || this.canApplyPlaybackParameters) {
            Object obj = this.afterDrainPlaybackParameters;
            if (obj == null) {
                obj = !this.playbackParametersCheckpoints.isEmpty() ? DefaultAudioSink$PlaybackParametersCheckpoint.access$200((DefaultAudioSink$PlaybackParametersCheckpoint) this.playbackParametersCheckpoints.getLast()) : this.playbackParameters;
            }
            if (!playbackParameters.equals(obj)) {
                if (isInitialized()) {
                    this.afterDrainPlaybackParameters = playbackParameters;
                } else {
                    this.playbackParameters = this.audioProcessorChain.applyPlaybackParameters(playbackParameters);
                }
            }
            return this.playbackParameters;
        }
        this.playbackParameters = PlaybackParameters.DEFAULT;
        return this.playbackParameters;
    }

    public PlaybackParameters getPlaybackParameters() {
        return this.playbackParameters;
    }

    public void setAudioAttributes(AudioAttributes audioAttributes) {
        if (!this.audioAttributes.equals(audioAttributes)) {
            this.audioAttributes = audioAttributes;
            if (this.tunneling == null) {
                reset();
                this.audioSessionId = null;
            }
        }
    }

    public void setAudioSessionId(int i) {
        if (this.audioSessionId != i) {
            this.audioSessionId = i;
            reset();
        }
    }

    public void enableTunnelingV21(int i) {
        Assertions.checkState(Util.SDK_INT >= 21);
        if (!this.tunneling || this.audioSessionId != i) {
            this.tunneling = true;
            this.audioSessionId = i;
            reset();
        }
    }

    public void disableTunneling() {
        if (this.tunneling) {
            this.tunneling = false;
            this.audioSessionId = 0;
            reset();
        }
    }

    public void setVolume(float f) {
        if (this.volume != f) {
            this.volume = f;
            setVolumeInternal();
        }
    }

    private void setVolumeInternal() {
        if (!isInitialized()) {
            return;
        }
        if (Util.SDK_INT >= 21) {
            setVolumeInternalV21(this.audioTrack, this.volume);
        } else {
            setVolumeInternalV3(this.audioTrack, this.volume);
        }
    }

    public void pause() {
        this.playing = false;
        if (isInitialized() && this.audioTrackPositionTracker.pause()) {
            this.audioTrack.pause();
        }
    }

    public void reset() {
        if (isInitialized()) {
            this.submittedPcmBytes = 0;
            this.submittedEncodedFrames = 0;
            this.writtenPcmBytes = 0;
            this.writtenEncodedFrames = 0;
            this.framesPerEncodedSample = 0;
            PlaybackParameters playbackParameters = this.afterDrainPlaybackParameters;
            if (playbackParameters != null) {
                this.playbackParameters = playbackParameters;
                this.afterDrainPlaybackParameters = null;
            } else if (!this.playbackParametersCheckpoints.isEmpty()) {
                this.playbackParameters = DefaultAudioSink$PlaybackParametersCheckpoint.access$200((DefaultAudioSink$PlaybackParametersCheckpoint) this.playbackParametersCheckpoints.getLast());
            }
            this.playbackParametersCheckpoints.clear();
            this.playbackParametersOffsetUs = 0;
            this.playbackParametersPositionUs = 0;
            this.inputBuffer = null;
            this.outputBuffer = null;
            flushAudioProcessors();
            this.handledEndOfStream = false;
            this.drainingAudioProcessorIndex = -1;
            this.avSyncHeader = null;
            this.bytesUntilNextAvSync = 0;
            this.startMediaTimeState = 0;
            if (this.audioTrackPositionTracker.isPlaying()) {
                this.audioTrack.pause();
            }
            AudioTrack audioTrack = this.audioTrack;
            this.audioTrack = null;
            this.audioTrackPositionTracker.reset();
            this.releasingConditionVariable.close();
            new DefaultAudioSink$1(this, audioTrack).start();
        }
    }

    public void release() {
        reset();
        releaseKeepSessionIdAudioTrack();
        for (AudioProcessor reset : this.toIntPcmAvailableAudioProcessors) {
            reset.reset();
        }
        for (AudioProcessor reset2 : this.toFloatPcmAvailableAudioProcessors) {
            reset2.reset();
        }
        this.audioSessionId = 0;
        this.playing = false;
    }

    private void releaseKeepSessionIdAudioTrack() {
        AudioTrack audioTrack = this.keepSessionIdAudioTrack;
        if (audioTrack != null) {
            this.keepSessionIdAudioTrack = null;
            new DefaultAudioSink$2(this, audioTrack).start();
        }
    }

    private long applySpeedup(long j) {
        DefaultAudioSink$PlaybackParametersCheckpoint defaultAudioSink$PlaybackParametersCheckpoint = null;
        while (!this.playbackParametersCheckpoints.isEmpty() && j >= DefaultAudioSink$PlaybackParametersCheckpoint.access$400((DefaultAudioSink$PlaybackParametersCheckpoint) this.playbackParametersCheckpoints.getFirst())) {
            defaultAudioSink$PlaybackParametersCheckpoint = (DefaultAudioSink$PlaybackParametersCheckpoint) this.playbackParametersCheckpoints.remove();
        }
        if (defaultAudioSink$PlaybackParametersCheckpoint != null) {
            this.playbackParameters = DefaultAudioSink$PlaybackParametersCheckpoint.access$200(defaultAudioSink$PlaybackParametersCheckpoint);
            this.playbackParametersPositionUs = DefaultAudioSink$PlaybackParametersCheckpoint.access$400(defaultAudioSink$PlaybackParametersCheckpoint);
            this.playbackParametersOffsetUs = DefaultAudioSink$PlaybackParametersCheckpoint.access$500(defaultAudioSink$PlaybackParametersCheckpoint) - this.startMediaTimeUs;
        }
        if (this.playbackParameters.speed == 1.0f) {
            return (j + this.playbackParametersOffsetUs) - this.playbackParametersPositionUs;
        }
        long j2;
        if (this.playbackParametersCheckpoints.isEmpty()) {
            j2 = this.playbackParametersOffsetUs;
            j = this.audioProcessorChain.getMediaDuration(j - this.playbackParametersPositionUs);
        } else {
            j2 = this.playbackParametersOffsetUs;
            j = Util.getMediaDurationForPlayoutDuration(j - this.playbackParametersPositionUs, this.playbackParameters.speed);
        }
        return j2 + j;
    }

    private long applySkipping(long j) {
        return j + framesToDurationUs(this.audioProcessorChain.getSkippedOutputFrameCount());
    }

    private boolean isInitialized() {
        return this.audioTrack != null;
    }

    private long inputFramesToDurationUs(long j) {
        return (j * 1000000) / ((long) this.inputSampleRate);
    }

    private long framesToDurationUs(long j) {
        return (j * 1000000) / ((long) this.outputSampleRate);
    }

    private long durationUsToFrames(long j) {
        return (j * ((long) this.outputSampleRate)) / 1000000;
    }

    private long getSubmittedFrames() {
        return this.isInputPcm ? this.submittedPcmBytes / ((long) this.pcmFrameSize) : this.submittedEncodedFrames;
    }

    private long getWrittenFrames() {
        return this.isInputPcm ? this.writtenPcmBytes / ((long) this.outputPcmFrameSize) : this.writtenEncodedFrames;
    }

    private android.media.AudioTrack initializeAudioTrack() throws com.google.android.exoplayer2.audio.AudioSink.InitializationException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r9 = this;
        r0 = com.google.android.exoplayer2.util.Util.SDK_INT;
        r1 = 21;
        if (r0 < r1) goto L_0x000b;
    L_0x0006:
        r0 = r9.createAudioTrackV21();
        goto L_0x0036;
    L_0x000b:
        r0 = r9.audioAttributes;
        r0 = r0.usage;
        r2 = com.google.android.exoplayer2.util.Util.getStreamTypeForAudioUsage(r0);
        r8 = r9.audioSessionId;
        if (r8 != 0) goto L_0x0027;
    L_0x0017:
        r0 = new android.media.AudioTrack;
        r3 = r9.outputSampleRate;
        r4 = r9.outputChannelConfig;
        r5 = r9.outputEncoding;
        r6 = r9.bufferSize;
        r7 = 1;
        r1 = r0;
        r1.<init>(r2, r3, r4, r5, r6, r7);
        goto L_0x0036;
    L_0x0027:
        r0 = new android.media.AudioTrack;
        r3 = r9.outputSampleRate;
        r4 = r9.outputChannelConfig;
        r5 = r9.outputEncoding;
        r6 = r9.bufferSize;
        r7 = 1;
        r1 = r0;
        r1.<init>(r2, r3, r4, r5, r6, r7, r8);
    L_0x0036:
        r1 = r0.getState();
        r2 = 1;
        if (r1 != r2) goto L_0x003e;
    L_0x003d:
        return r0;
    L_0x003e:
        r0.release();	 Catch:{ Exception -> 0x0041 }
    L_0x0041:
        r0 = new com.google.android.exoplayer2.audio.AudioSink$InitializationException;
        r2 = r9.outputSampleRate;
        r3 = r9.outputChannelConfig;
        r4 = r9.bufferSize;
        r0.<init>(r1, r2, r3, r4);
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.audio.DefaultAudioSink.initializeAudioTrack():android.media.AudioTrack");
    }

    @TargetApi(21)
    private AudioTrack createAudioTrackV21() {
        AudioAttributes build;
        if (this.tunneling) {
            build = new Builder().setContentType(3).setFlags(16).setUsage(1).build();
        } else {
            build = this.audioAttributes.getAudioAttributesV21();
        }
        AudioAttributes audioAttributes = build;
        AudioFormat build2 = new AudioFormat.Builder().setChannelMask(this.outputChannelConfig).setEncoding(this.outputEncoding).setSampleRate(this.outputSampleRate).build();
        int i = this.audioSessionId;
        return new AudioTrack(audioAttributes, build2, this.bufferSize, 1, i != 0 ? i : 0);
    }

    private AudioTrack initializeKeepSessionIdAudioTrack(int i) {
        return new AudioTrack(3, 4000, 4, 2, 2, 0, i);
    }

    private AudioProcessor[] getAvailableAudioProcessors() {
        return this.shouldConvertHighResIntPcmToFloat ? this.toFloatPcmAvailableAudioProcessors : this.toIntPcmAvailableAudioProcessors;
    }

    private static int getFramesPerEncodedSample(int i, ByteBuffer byteBuffer) {
        if (i != 7) {
            if (i != 8) {
                if (i == 5) {
                    return Ac3Util.getAc3SyncframeAudioSampleCount();
                }
                if (i == 6) {
                    return Ac3Util.parseEAc3SyncframeAudioSampleCount(byteBuffer);
                }
                if (i == 14) {
                    i = Ac3Util.findTrueHdSyncframeOffset(byteBuffer);
                    if (i == -1) {
                        i = 0;
                    } else {
                        i = Ac3Util.parseTrueHdSyncframeAudioSampleCount(byteBuffer, i) * 16;
                    }
                    return i;
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unexpected audio encoding: ");
                stringBuilder.append(i);
                throw new IllegalStateException(stringBuilder.toString());
            }
        }
        return DtsUtil.parseDtsAudioSampleCount(byteBuffer);
    }

    @TargetApi(21)
    private static int writeNonBlockingV21(AudioTrack audioTrack, ByteBuffer byteBuffer, int i) {
        return audioTrack.write(byteBuffer, i, 1);
    }

    @TargetApi(21)
    private int writeNonBlockingWithAvSyncV21(AudioTrack audioTrack, ByteBuffer byteBuffer, int i, long j) {
        if (this.avSyncHeader == null) {
            this.avSyncHeader = ByteBuffer.allocate(16);
            this.avSyncHeader.order(ByteOrder.BIG_ENDIAN);
            this.avSyncHeader.putInt(1431633921);
        }
        if (this.bytesUntilNextAvSync == 0) {
            this.avSyncHeader.putInt(4, i);
            this.avSyncHeader.putLong(8, j * 1000);
            this.avSyncHeader.position(0);
            this.bytesUntilNextAvSync = i;
        }
        j = this.avSyncHeader.remaining();
        if (j > null) {
            int write = audioTrack.write(this.avSyncHeader, j, 1);
            if (write < 0) {
                this.bytesUntilNextAvSync = 0;
                return write;
            } else if (write < j) {
                return 0;
            }
        }
        audioTrack = writeNonBlockingV21(audioTrack, byteBuffer, i);
        if (audioTrack < null) {
            this.bytesUntilNextAvSync = 0;
            return audioTrack;
        }
        this.bytesUntilNextAvSync -= audioTrack;
        return audioTrack;
    }

    @TargetApi(21)
    private static void setVolumeInternalV21(AudioTrack audioTrack, float f) {
        audioTrack.setVolume(f);
    }

    private static void setVolumeInternalV3(AudioTrack audioTrack, float f) {
        audioTrack.setStereoVolume(f, f);
    }
}

package io.agora.rtc.audio;

import android.annotation.TargetApi;
import android.content.Context;
import android.media.AudioManager;
import android.media.AudioRecord;
import android.media.AudioRecordingConfiguration;
import android.media.AudioTimestamp;
import android.media.AudioTrack;
import android.media.audiofx.AcousticEchoCanceler;
import android.media.audiofx.AudioEffect;
import android.os.Build;
import android.os.Process;
import com.tencent.ugc.TXRecordCommon;
import io.agora.rtc.Constants;
import io.agora.rtc.internal.Logging;
import java.nio.ByteBuffer;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes5.dex */
class AudioDevice {
    private AudioManager _audioManager;
    private Context _context;
    private ByteBuffer _playBuffer;
    private ByteBuffer _recBuffer;
    private byte[] _tempBufPlay;
    private byte[] _tempBufRec;
    final String TAG = "AudioDevice Java";
    private final int _MaxRecPlay10msBlocks = 4;
    private AudioTrack _audioTrack = null;
    private AudioRecord _audioRecord = null;
    private final ReentrantLock _playLock = new ReentrantLock();
    private final ReentrantLock _recLock = new ReentrantLock();
    private boolean _doPlayInit = true;
    private boolean _doRecInit = true;
    private boolean _isRecording = false;
    private boolean _isPlaying = false;
    private int _bufferedRecSamples = 0;
    private int _bufferedPlaySamples = 0;
    private int _playPosition = 0;
    private int _playbackSampleRate = 0;
    private int _playBufSize = 0;
    private int _playbackRestartCount = 0;
    private int _recordSampleRate = 0;
    private int _recordChannel = 0;
    private int _playChannel = 0;
    private int _recordBufSize = 0;
    private int _recordSource = 0;
    private int _recordRestartCount = 0;
    private boolean _renderStart = false;
    private long _firstRenderTS = 0;
    private int _playPreviousUnderrun = 0;
    private long _recDelay = 10;
    private long _lastRecDelay = 0;
    private long _recStartTS = 0;
    private int _recStartDelay = 0;
    private AcousticEchoCanceler aec = null;
    private boolean useBuiltInAEC = false;
    private int _streamType = 0;
    private int playWriten = 0;
    private int maxDelay = 0;
    private int totalDelay = 0;

    private int GetUnderrunCountOnLowerThanNougat() {
        return -1;
    }

    AudioDevice() {
        try {
            this._playBuffer = ByteBuffer.allocateDirect(7680);
            this._recBuffer = ByteBuffer.allocateDirect(7680);
        } catch (Exception e) {
            Logging.m18102e("AudioDevice Java", "failed to allocate bytebuffer", e);
        }
        this._tempBufPlay = new byte[7680];
        this._tempBufRec = new byte[7680];
        Context context = this._context;
        if (context != null) {
            HardwareEarbackController.getInstance(context);
        }
    }

    private boolean BuiltInAECIsAvailable() {
        try {
            if (Build.VERSION.SDK_INT >= 17) {
                return AcousticEchoCanceler.isAvailable();
            }
            return false;
        } catch (Exception unused) {
            Logging.m18103e("AudioDevice Java", "Unable to query Audio Effect: Acoustic Echo Cancellation");
            return false;
        } catch (ExceptionInInitializerError e) {
            Logging.m18102e("AudioDevice Java", "Unable to create AEC object ", e);
            return false;
        }
    }

    private int GetPreferedSampleRate() {
        int i;
        try {
            if (this._audioManager == null && this._context != null) {
                this._audioManager = (AudioManager) this._context.getSystemService("audio");
            }
            i = Integer.parseInt(this._audioManager.getProperty("android.media.property.OUTPUT_SAMPLE_RATE"));
        } catch (Exception e) {
            Logging.m18102e("AudioDevice Java", "GetPreferedSampleRate error", e);
            i = 0;
        }
        return i == 0 ? TXRecordCommon.AUDIO_SAMPLERATE_16000 : i;
    }

    private boolean EnableBuiltInAEC(boolean z) {
        if (Build.VERSION.SDK_INT <= 18) {
            return false;
        }
        this.useBuiltInAEC = z;
        AcousticEchoCanceler acousticEchoCanceler = this.aec;
        if (acousticEchoCanceler == null) {
            return true;
        }
        if (acousticEchoCanceler.setEnabled(z) != 0) {
            Logging.m18103e("AudioDevice Java", "AcousticEchoCanceler.setEnabled failed");
            return false;
        }
        Logging.m18103e("AudioDevice Java", "AcousticEchoCanceler.getEnabled: " + this.aec.getEnabled());
        return true;
    }

    private boolean BuiltInAECIsEnabled() {
        return this.useBuiltInAEC;
    }

    private int InitRecording(int i, int i2, int i3) {
        int minBufferSize = AudioRecord.getMinBufferSize(i2, i3 == 2 ? 12 : 16, 2);
        Logging.m18105d("AudioDevice Java", "Java minimum recording buffer size is " + minBufferSize);
        this._bufferedRecSamples = (i2 * 5) / 200;
        AcousticEchoCanceler acousticEchoCanceler = this.aec;
        if (acousticEchoCanceler != null) {
            acousticEchoCanceler.release();
            this.aec = null;
        }
        AudioRecord audioRecord = this._audioRecord;
        if (audioRecord != null) {
            audioRecord.release();
            this._audioRecord = null;
        }
        try {
            this._audioRecord = new AudioRecord(i, i2, i3 == 2 ? 12 : 16, 2, minBufferSize);
            if (this._audioRecord.getState() != 1) {
                Logging.m18103e("AudioDevice Java", "Java recording not initialized " + i2);
                return -2;
            }
            this._recordSampleRate = i2;
            this._recordChannel = i3;
            this._recordSource = i;
            this._recordBufSize = minBufferSize;
            this._recordRestartCount = 0;
            Logging.m18105d("AudioDevice Java", "Java recording sample rate set to " + i2);
            Logging.m18105d("AudioDevice Java", "AcousticEchoCanceler.isAvailable: " + BuiltInAECIsAvailable());
            if (!BuiltInAECIsAvailable()) {
                return this._bufferedRecSamples;
            }
            this.aec = AcousticEchoCanceler.create(this._audioRecord.getAudioSessionId());
            AcousticEchoCanceler acousticEchoCanceler2 = this.aec;
            if (acousticEchoCanceler2 == null) {
                Logging.m18103e("AudioDevice Java", "AcousticEchoCanceler.create failed");
            } else {
                AudioEffect.Descriptor descriptor = acousticEchoCanceler2.getDescriptor();
                if (descriptor == null) {
                    Logging.m18103e("AudioDevice Java", "getDescriptor() failed");
                } else {
                    Logging.m18105d("AudioDevice Java", "AcousticEchoCanceler name: " + descriptor.name + ", implementor: " + descriptor.implementor + ", uuid: " + descriptor.uuid);
                }
                EnableBuiltInAEC(this.useBuiltInAEC);
            }
            return this._bufferedRecSamples;
        } catch (Exception e) {
            Logging.m18102e("AudioDevice Java", "Unable to new AudioRecord: ", e);
            return -1;
        }
    }

    private int StartRecording() {
        try {
            if (this._audioRecord == null) {
                return -2;
            }
            this._audioRecord.startRecording();
            Logging.m18103e("AudioDevice Java", "Recording start time " + System.nanoTime());
            this._recStartTS = System.nanoTime();
            this._recStartDelay = 0;
            this._recDelay = 10L;
            this._isRecording = true;
            return 0;
        } catch (IllegalStateException e) {
            Logging.m18102e("AudioDevice Java", "failed to startRecording", e);
            return -1;
        } catch (Exception e2) {
            Logging.m18102e("AudioDevice Java", "failed to startRecording Exception", e2);
            return -2;
        }
    }

    private int CheckAudioStatus(int i) {
        int i2 = 0;
        if (Build.VERSION.SDK_INT >= 24) {
            int i3 = -1;
            if (this._audioManager == null) {
                Context context = this._context;
                if (context != null) {
                    this._audioManager = (AudioManager) context.getSystemService("audio");
                } else {
                    Logging.m18103e("AudioDevice Java", "CheckAudioStatus error");
                    return -1;
                }
            }
            if (i == 0) {
                if (this._context.checkPermission("android.permission.RECORD_AUDIO", Process.myPid(), Process.myUid()) != 0) {
                    Logging.m18103e("AudioDevice Java", "CheckAudioStatus Microphone Permission denied");
                    return Constants.WARN_ADM_MICROPHONE_IS_DENIED;
                } else if (this._audioManager != null) {
                    AudioRecord audioRecord = this._audioRecord;
                    if (audioRecord != null) {
                        i3 = audioRecord.getAudioSessionId();
                    }
                    for (AudioRecordingConfiguration audioRecordingConfiguration : this._audioManager.getActiveRecordingConfigurations()) {
                        if (audioRecordingConfiguration.getClientAudioSessionId() != i3) {
                            i2 = 1033;
                        }
                    }
                } else {
                    Logging.m18103e("AudioDevice Java", "CheckAudioStatus unkonwn error");
                    return -1;
                }
            }
        }
        return i2;
    }

    private int InitPlayback(int i, int i2, int i3, int i4) {
        Context context;
        this._streamType = i3;
        int i5 = (((i4 * i) * i2) * 2) / 1000;
        int i6 = 4;
        int minBufferSize = AudioTrack.getMinBufferSize(i, i2 == 2 ? 12 : 4, 2);
        Logging.m18105d("AudioDevice Java", "Java minimum playback buffer size is " + minBufferSize + ", profiledMiniOutBufferSize is " + i5 + " stream type " + this._streamType);
        int i7 = minBufferSize < i5 ? i5 : minBufferSize;
        this._bufferedPlaySamples = 0;
        Logging.m18105d("AudioDevice Java", "Java playback buffer size is " + i7 + ", duration is " + ((i7 * 1000) / ((i * i2) * 2)) + " ms");
        AudioTrack audioTrack = this._audioTrack;
        if (audioTrack != null) {
            audioTrack.release();
            this._audioTrack = null;
        }
        try {
            int i8 = this._streamType;
            if (i2 == 2) {
                i6 = 12;
            }
            this._audioTrack = new AudioTrack(i8, i, i6, 2, i7, 1);
            this._playbackSampleRate = i;
            this._playChannel = i2;
            this._playBufSize = i7;
            this._playbackRestartCount = 0;
            if (this._audioTrack.getState() != 1) {
                Logging.m18103e("AudioDevice Java", "Java playback not initialized " + i);
                return -1;
            }
            Logging.m18105d("AudioDevice Java", "Java play sample rate is set to " + i);
            if (this._audioManager == null && (context = this._context) != null) {
                this._audioManager = (AudioManager) context.getSystemService("audio");
            }
            AudioManager audioManager = this._audioManager;
            if (audioManager == null) {
                return 0;
            }
            return audioManager.getStreamMaxVolume(this._streamType);
        } catch (Exception e) {
            Logging.m18102e("AudioDevice Java", "Unable to new AudioTrack: ", e);
            return -1;
        }
    }

    private int StartPlayback() {
        this._firstRenderTS = 0L;
        this._renderStart = false;
        try {
            this.playWriten = 0;
            this._audioTrack.play();
            this.maxDelay = 0;
            this.totalDelay = 0;
            this._isPlaying = true;
            return 0;
        } catch (IllegalStateException e) {
            e.printStackTrace();
            return -1;
        } catch (Exception e2) {
            Logging.m18102e("AudioDevice Java", "startplayback fail", e2);
            return -1;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0029, code lost:
        if (r2 != null) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0038, code lost:
        if (r2 == null) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003a, code lost:
        r2.release();
        r5._audioRecord = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003f, code lost:
        r5._doRecInit = true;
        r5._recLock.unlock();
        r5._isRecording = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0049, code lost:
        return 0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int StopRecording() {
        /*
            r5 = this;
            java.util.concurrent.locks.ReentrantLock r0 = r5._recLock
            r0.lock()
            r0 = 1
            r1 = 0
            android.media.AudioRecord r2 = r5._audioRecord     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L2e
            int r2 = r2.getRecordingState()     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L2e
            r3 = 3
            if (r2 != r3) goto L15
            android.media.AudioRecord r2 = r5._audioRecord     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L2e
            r2.stop()     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L2e
        L15:
            android.media.audiofx.AcousticEchoCanceler r2 = r5.aec     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L2e
            if (r2 == 0) goto L20
            android.media.audiofx.AcousticEchoCanceler r2 = r5.aec     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L2e
            r2.release()     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L2e
            r5.aec = r1     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L2e
        L20:
            android.media.AudioRecord r2 = r5._audioRecord     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L2e
            r2.release()     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L2e
            r5._audioRecord = r1     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L2e
            android.media.AudioRecord r2 = r5._audioRecord
            if (r2 == 0) goto L3f
            goto L3a
        L2c:
            r2 = move-exception
            goto L4a
        L2e:
            r2 = move-exception
            java.lang.String r3 = "AudioDevice Java"
            java.lang.String r4 = "error in StopRecording "
            io.agora.rtc.internal.Logging.m18102e(r3, r4, r2)     // Catch: java.lang.Throwable -> L2c
            android.media.AudioRecord r2 = r5._audioRecord
            if (r2 == 0) goto L3f
        L3a:
            r2.release()
            r5._audioRecord = r1
        L3f:
            r5._doRecInit = r0
            java.util.concurrent.locks.ReentrantLock r0 = r5._recLock
            r0.unlock()
            r0 = 0
            r5._isRecording = r0
            return r0
        L4a:
            android.media.AudioRecord r3 = r5._audioRecord
            if (r3 == 0) goto L53
            r3.release()
            r5._audioRecord = r1
        L53:
            r5._doRecInit = r0
            java.util.concurrent.locks.ReentrantLock r0 = r5._recLock
            r0.unlock()
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.audio.AudioDevice.StopRecording():int");
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x003b, code lost:
        if (r0 != null) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0048, code lost:
        if (r0 == null) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x004a, code lost:
        r0.flush();
        r6._audioTrack.release();
        r6._audioTrack = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0054, code lost:
        r6._doPlayInit = true;
        r6._playLock.unlock();
        r6._isPlaying = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x005e, code lost:
        return 0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int StopPlayback() {
        /*
            r6 = this;
            java.lang.String r0 = "AudioDevice Java"
            r1 = 0
            r6._firstRenderTS = r1
            java.util.concurrent.locks.ReentrantLock r1 = r6._playLock
            r1.lock()
            r1 = 1
            r2 = 0
            int r3 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> L3e java.lang.Exception -> L40 java.lang.IllegalStateException -> L5f
            r4 = 21
            r5 = 0
            if (r3 < r4) goto L1a
            android.media.AudioTrack r3 = r6._audioTrack     // Catch: java.lang.Throwable -> L3e java.lang.Exception -> L40 java.lang.IllegalStateException -> L5f
            r3.setVolume(r5)     // Catch: java.lang.Throwable -> L3e java.lang.Exception -> L40 java.lang.IllegalStateException -> L5f
            goto L1f
        L1a:
            android.media.AudioTrack r3 = r6._audioTrack     // Catch: java.lang.Throwable -> L3e java.lang.Exception -> L40 java.lang.IllegalStateException -> L5f
            r3.setStereoVolume(r5, r5)     // Catch: java.lang.Throwable -> L3e java.lang.Exception -> L40 java.lang.IllegalStateException -> L5f
        L1f:
            android.media.AudioTrack r3 = r6._audioTrack     // Catch: java.lang.Throwable -> L3e java.lang.Exception -> L40 java.lang.IllegalStateException -> L5f
            int r3 = r3.getPlayState()     // Catch: java.lang.Throwable -> L3e java.lang.Exception -> L40 java.lang.IllegalStateException -> L5f
            r4 = 3
            if (r3 != r4) goto L32
            android.media.AudioTrack r3 = r6._audioTrack     // Catch: java.lang.Throwable -> L3e java.lang.Exception -> L40 java.lang.IllegalStateException -> L5f
            r3.stop()     // Catch: java.lang.Throwable -> L3e java.lang.Exception -> L40 java.lang.IllegalStateException -> L5f
            android.media.AudioTrack r3 = r6._audioTrack     // Catch: java.lang.Throwable -> L3e java.lang.Exception -> L40 java.lang.IllegalStateException -> L5f
            r3.flush()     // Catch: java.lang.Throwable -> L3e java.lang.Exception -> L40 java.lang.IllegalStateException -> L5f
        L32:
            android.media.AudioTrack r3 = r6._audioTrack     // Catch: java.lang.Throwable -> L3e java.lang.Exception -> L40 java.lang.IllegalStateException -> L5f
            r3.release()     // Catch: java.lang.Throwable -> L3e java.lang.Exception -> L40 java.lang.IllegalStateException -> L5f
            r6._audioTrack = r2     // Catch: java.lang.Throwable -> L3e java.lang.Exception -> L40 java.lang.IllegalStateException -> L5f
            android.media.AudioTrack r0 = r6._audioTrack
            if (r0 == 0) goto L54
            goto L4a
        L3e:
            r0 = move-exception
            goto L7c
        L40:
            r3 = move-exception
            java.lang.String r4 = "Stop playback fail"
            io.agora.rtc.internal.Logging.m18102e(r0, r4, r3)     // Catch: java.lang.Throwable -> L3e
            android.media.AudioTrack r0 = r6._audioTrack
            if (r0 == 0) goto L54
        L4a:
            r0.flush()
            android.media.AudioTrack r0 = r6._audioTrack
            r0.release()
            r6._audioTrack = r2
        L54:
            r6._doPlayInit = r1
            java.util.concurrent.locks.ReentrantLock r0 = r6._playLock
            r0.unlock()
            r0 = 0
            r6._isPlaying = r0
            return r0
        L5f:
            r3 = move-exception
            java.lang.String r4 = "Unable to stop playback: "
            io.agora.rtc.internal.Logging.m18102e(r0, r4, r3)     // Catch: java.lang.Throwable -> L3e
            r0 = -1
            android.media.AudioTrack r3 = r6._audioTrack
            if (r3 == 0) goto L74
            r3.flush()
            android.media.AudioTrack r3 = r6._audioTrack
            r3.release()
            r6._audioTrack = r2
        L74:
            r6._doPlayInit = r1
            java.util.concurrent.locks.ReentrantLock r1 = r6._playLock
            r1.unlock()
            return r0
        L7c:
            android.media.AudioTrack r3 = r6._audioTrack
            if (r3 == 0) goto L8a
            r3.flush()
            android.media.AudioTrack r3 = r6._audioTrack
            r3.release()
            r6._audioTrack = r2
        L8a:
            r6._doPlayInit = r1
            java.util.concurrent.locks.ReentrantLock r1 = r6._playLock
            r1.unlock()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.audio.AudioDevice.StopPlayback():int");
    }

    private int PlayAudio(int i) {
        this._playLock.lock();
        int i2 = 0;
        try {
            try {
            } catch (Exception e) {
                Logging.m18102e("AudioDevice Java", "PlayAudio got fatal error ", e);
            }
            if (this._audioTrack == null) {
                return -2;
            }
            if (this._doPlayInit) {
                try {
                    Process.setThreadPriority(-19);
                } catch (Exception e2) {
                    Logging.m18102e("AudioDevice Java", "Set play thread priority failed: ", e2);
                }
                this._doPlayInit = false;
            }
            this._playBuffer.get(this._tempBufPlay);
            int write = this._audioTrack.write(this._tempBufPlay, 0, i);
            this._playBuffer.rewind();
            this._bufferedPlaySamples += write >> 1;
            this.playWriten += write;
            int playbackHeadPosition = this._audioTrack.getPlaybackHeadPosition() * this._playChannel;
            this.maxDelay = (((this.playWriten / 2) - playbackHeadPosition) / 2) / 48 > this.maxDelay ? (((this.playWriten / 2) - playbackHeadPosition) / 2) / 48 : this.maxDelay;
            if (this._firstRenderTS == 0) {
                this._firstRenderTS = System.currentTimeMillis();
            }
            if (playbackHeadPosition > 0 && !this._renderStart) {
                this._firstRenderTS = System.currentTimeMillis() - this._firstRenderTS;
                Logging.m18103e("AudioDevice Java", "caculated the first render TS = " + this._firstRenderTS + " pos = " + ((playbackHeadPosition / 2) / 48) + "ms delay " + (this._firstRenderTS + this.maxDelay));
                this._renderStart = true;
            }
            if (this._renderStart) {
                this.totalDelay = ((int) this._firstRenderTS) + this.maxDelay;
            }
            if (playbackHeadPosition < this._playPosition) {
                this._playPosition = 0;
            }
            this._bufferedPlaySamples -= playbackHeadPosition - this._playPosition;
            this._playPosition = playbackHeadPosition;
            if (!this._isRecording) {
                i2 = this._bufferedPlaySamples;
            }
            if (write != i) {
                if (this._playbackRestartCount <= 20) {
                    Logging.m18103e("AudioDevice Java", "Error writing AudioTrack! Restart AudioTrack " + this._playbackRestartCount);
                    this._playbackRestartCount = this._playbackRestartCount + 1;
                    this._audioTrack.stop();
                    this._audioTrack.release();
                    this._audioTrack = null;
                    try {
                        this._audioTrack = new AudioTrack(this._streamType, this._playbackSampleRate, this._playChannel == 2 ? 12 : 4, 2, this._playBufSize, 1);
                        this._audioTrack.play();
                    } catch (Exception e3) {
                        Logging.m18102e("AudioDevice Java", "restart audio fail", e3);
                    }
                }
                return write;
            }
            return i2;
        } finally {
            this._playLock.unlock();
        }
    }

    private int RecordAudio(int i) {
        int bufferSizeInFrames;
        this._recLock.lock();
        int i2 = this._bufferedPlaySamples;
        try {
            try {
            } catch (Exception e) {
                i2 = -10;
                Logging.m18102e("AudioDevice Java", "RecordAudio try failed: ", e);
            }
            if (this._audioRecord == null) {
                return -4;
            }
            if (this._doRecInit) {
                try {
                    Process.setThreadPriority(-19);
                } catch (Exception e2) {
                    Logging.m18102e("AudioDevice Java", "Set rec thread priority failed: ", e2);
                }
                this._doRecInit = false;
            }
            this._recBuffer.rewind();
            int read = this._audioRecord.read(this._tempBufRec, 0, i);
            this._recBuffer.put(this._tempBufRec);
            if (this._recDelay == 10) {
                if (Build.VERSION.SDK_INT >= 24) {
                    AudioTimestamp audioTimestamp = new AudioTimestamp();
                    this._audioRecord.getTimestamp(audioTimestamp, 0);
                    this._recDelay = ((System.nanoTime() - audioTimestamp.nanoTime) / 1000) / 1000;
                    if (this._recDelay > 50) {
                        this._recDelay = 10L;
                    }
                } else {
                    this._recDelay = 10L;
                }
                if (this._recStartDelay == 0) {
                    this._recStartDelay = (((int) (System.nanoTime() - this._recStartTS)) / 1000) / 1000;
                }
                this._recDelay += this._recStartDelay;
            }
            if (this._lastRecDelay != this._recDelay) {
                if (Build.VERSION.SDK_INT >= 23) {
                    Logging.m18100i("AudioDevice Java", "frames  " + this._audioRecord.getBufferSizeInFrames() + " recDelay " + this._recDelay + " caculated frames delay " + (bufferSizeInFrames / (this._audioRecord.getSampleRate() / 1000)));
                } else {
                    Logging.m18100i("AudioDevice Java", "_recDelay: " + this._recDelay);
                }
                this._lastRecDelay = this._recDelay;
            }
            if (read != i) {
                if (this._recordRestartCount % 10 == 0) {
                    Logging.m18103e("AudioDevice Java", "Error reading AudioRecord! AudioRecord.read returns " + read);
                }
                this._recordRestartCount++;
                this._audioRecord.stop();
                this._audioRecord.release();
                this._audioRecord = null;
                this._audioRecord = new AudioRecord(this._recordSource, this._recordSampleRate, this._recordChannel == 2 ? 12 : 16, 2, this._recordBufSize);
                this._audioRecord.startRecording();
                this._recStartTS = System.nanoTime();
                this._recStartDelay = 0;
                return read;
            }
            return i2;
        } finally {
            this._recLock.unlock();
        }
    }

    private int GetUnderrunCount() {
        if (Build.VERSION.SDK_INT >= 24) {
            return GetUnderrunCountOnNougatOrHigher();
        }
        return GetUnderrunCountOnLowerThanNougat();
    }

    @TargetApi(24)
    private int GetUnderrunCountOnNougatOrHigher() {
        int i;
        int i2 = 0;
        if (Build.VERSION.SDK_INT >= 24) {
            try {
                i = this._audioTrack.getUnderrunCount();
            } catch (Exception e) {
                Logging.m18102e("AudioDevice Java", "getUnderrun fail ", e);
                i = 0;
            }
            int i3 = i - this._playPreviousUnderrun;
            if (i3 >= 0) {
                i2 = i3;
            }
            this._playPreviousUnderrun = i;
            if (i2 > 0) {
                Logging.m18105d("AudioDevice Java", "Android AudioTrack underrun count: " + i2);
            }
        }
        return i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00b2 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int QuerySpeakerStatus() {
        /*
            r13 = this;
            java.lang.String r0 = "bluetooth"
            java.lang.String r1 = "headset"
            java.lang.String r2 = "phone"
            java.lang.String r3 = "AudioDevice Java"
            android.media.AudioManager r4 = r13._audioManager
            if (r4 != 0) goto L1a
            android.content.Context r4 = r13._context
            if (r4 == 0) goto L1a
            java.lang.String r5 = "audio"
            java.lang.Object r4 = r4.getSystemService(r5)
            android.media.AudioManager r4 = (android.media.AudioManager) r4
            r13._audioManager = r4
        L1a:
            r4 = 0
            r5 = 1
            r6 = 5
            r7 = -1
            int r8 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Exception -> Lb3
            r9 = 26
            if (r8 < r9) goto Lbc
            android.content.Context r8 = r13._context     // Catch: java.lang.Exception -> Lb3
            java.lang.String r9 = "media_router"
            java.lang.Object r8 = r8.getSystemService(r9)     // Catch: java.lang.Exception -> Lb3
            android.media.MediaRouter r8 = (android.media.MediaRouter) r8     // Catch: java.lang.Exception -> Lb3
            android.media.MediaRouter$RouteInfo r8 = r8.getSelectedRoute(r5)     // Catch: java.lang.Exception -> Lb3
            java.lang.CharSequence r9 = r8.getName()     // Catch: java.lang.Exception -> Lb3
            java.lang.String r9 = r9.toString()     // Catch: java.lang.Exception -> Lb3
            r9.compareToIgnoreCase(r2)     // Catch: java.lang.Exception -> Lb3
            android.content.Context r9 = r13._context     // Catch: java.lang.Exception -> Lb3
            android.content.res.Resources r9 = r9.getResources()     // Catch: java.lang.Exception -> Lb3
            android.content.res.Configuration r9 = r9.getConfiguration()     // Catch: java.lang.Exception -> Lb3
            android.os.LocaleList r10 = r9.getLocales()     // Catch: java.lang.Exception -> Lb3
            android.content.Context r11 = r13._context     // Catch: java.lang.Exception -> Lb3
            android.content.res.Resources r11 = r11.getResources()     // Catch: java.lang.Exception -> Lb3
            android.util.DisplayMetrics r11 = r11.getDisplayMetrics()     // Catch: java.lang.Exception -> Lb3
            java.util.Locale r12 = java.util.Locale.ENGLISH     // Catch: java.lang.Exception -> Lb3
            r9.setLocale(r12)     // Catch: java.lang.Exception -> Lb3
            android.content.Context r12 = r13._context     // Catch: java.lang.Exception -> Lb3
            android.content.res.Resources r12 = r12.getResources()     // Catch: java.lang.Exception -> Lb3
            r12.updateConfiguration(r9, r11)     // Catch: java.lang.Exception -> Lb3
            android.content.Context r12 = r13._context     // Catch: java.lang.Exception -> Lb3
            java.lang.CharSequence r12 = r8.getName(r12)     // Catch: java.lang.Exception -> Lb3
            java.lang.String r12 = r12.toString()     // Catch: java.lang.Exception -> Lb3
            int r2 = r12.compareToIgnoreCase(r2)     // Catch: java.lang.Exception -> Lb3
            if (r2 != 0) goto L79
            java.lang.String r0 = "speaker"
            io.agora.rtc.internal.Logging.m18103e(r3, r0)     // Catch: java.lang.Exception -> Lb3
            goto La3
        L79:
            android.content.Context r2 = r13._context     // Catch: java.lang.Exception -> Lb3
            java.lang.CharSequence r2 = r8.getName(r2)     // Catch: java.lang.Exception -> Lb3
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Exception -> Lb3
            int r2 = r2.compareToIgnoreCase(r1)     // Catch: java.lang.Exception -> Lb3
            if (r2 != 0) goto L8e
            io.agora.rtc.internal.Logging.m18103e(r3, r1)     // Catch: java.lang.Exception -> Lb3
            r0 = 0
            goto La4
        L8e:
            android.content.Context r1 = r13._context     // Catch: java.lang.Exception -> Lb3
            java.lang.CharSequence r1 = r8.getName(r1)     // Catch: java.lang.Exception -> Lb3
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Exception -> Lb3
            int r1 = r1.compareToIgnoreCase(r0)     // Catch: java.lang.Exception -> Lb3
            if (r1 != 0) goto La3
            io.agora.rtc.internal.Logging.m18103e(r3, r0)     // Catch: java.lang.Exception -> Lb3
            r0 = 5
            goto La4
        La3:
            r0 = -1
        La4:
            r9.setLocales(r10)     // Catch: java.lang.Exception -> Lb3
            android.content.Context r1 = r13._context     // Catch: java.lang.Exception -> Lb3
            android.content.res.Resources r1 = r1.getResources()     // Catch: java.lang.Exception -> Lb3
            r1.updateConfiguration(r9, r11)     // Catch: java.lang.Exception -> Lb3
            if (r0 == r7) goto Lbc
            return r0
        Lb3:
            r0 = move-exception
            java.lang.String r1 = "error in Query audio route "
            io.agora.rtc.internal.Logging.m18104e(r1)
            r0.printStackTrace()
        Lbc:
            android.media.AudioManager r0 = r13._audioManager
            if (r0 != 0) goto Lc6
            java.lang.String r0 = "Could not get audio routing - no audio manager"
            io.agora.rtc.internal.Logging.m18103e(r3, r0)
            return r7
        Lc6:
            boolean r0 = r0.isBluetoothA2dpOn()
            if (r0 == 0) goto Lcd
            return r6
        Lcd:
            android.media.AudioManager r0 = r13._audioManager
            boolean r0 = r0.isSpeakerphoneOn()
            if (r0 == 0) goto Ld7
            r0 = 3
            return r0
        Ld7:
            android.media.AudioManager r0 = r13._audioManager
            boolean r0 = r0.isBluetoothScoOn()
            if (r0 == 0) goto Le0
            return r6
        Le0:
            android.media.AudioManager r0 = r13._audioManager
            boolean r0 = r0.isWiredHeadsetOn()
            if (r0 == 0) goto Le9
            return r4
        Le9:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.audio.AudioDevice.QuerySpeakerStatus():int");
    }

    private int SetPlayoutSpeaker(boolean z) {
        Context context;
        if (this._audioManager == null && (context = this._context) != null) {
            this._audioManager = (AudioManager) context.getSystemService("audio");
        }
        AudioManager audioManager = this._audioManager;
        if (audioManager == null) {
            Logging.m18103e("AudioDevice Java", "Could not change audio routing - no audio manager");
            return -1;
        }
        audioManager.setSpeakerphoneOn(z);
        return 0;
    }

    private int SetPlayoutVolume(int i) {
        Context context;
        if (this._audioManager == null && (context = this._context) != null) {
            this._audioManager = (AudioManager) context.getSystemService("audio");
        }
        AudioManager audioManager = this._audioManager;
        if (audioManager == null) {
            return -1;
        }
        int streamMaxVolume = audioManager.getStreamMaxVolume(this._streamType);
        if (i < 255) {
            streamMaxVolume = (i * streamMaxVolume) / 255;
        }
        this._audioManager.setStreamVolume(this._streamType, streamMaxVolume, 0);
        return 0;
    }

    private int GetPlayoutVolume() {
        Context context;
        if (this._audioManager == null && (context = this._context) != null) {
            this._audioManager = (AudioManager) context.getSystemService("audio");
        }
        AudioManager audioManager = this._audioManager;
        if (audioManager != null) {
            return audioManager.getStreamVolume(this._streamType);
        }
        return -1;
    }

    private int GetPlayoutMaxVolume() {
        Context context;
        if (this._audioManager == null && (context = this._context) != null) {
            this._audioManager = (AudioManager) context.getSystemService("audio");
        }
        AudioManager audioManager = this._audioManager;
        if (audioManager != null) {
            return audioManager.getStreamMaxVolume(this._streamType);
        }
        return -1;
    }

    private int SetAudioMode(int i) {
        int i2;
        try {
            if (this._audioManager == null && this._context != null) {
                this._audioManager = (AudioManager) this._context.getSystemService("audio");
            }
        } catch (Exception unused) {
            Logging.m18103e("AudioDevice Java", "set audio mode failed! ");
        }
        if (this._audioManager == null) {
            Logging.m18103e("AudioDevice Java", "Could not change audio routing - no audio manager");
            return -1;
        }
        int streamMaxVolume = this._audioManager.getStreamMaxVolume(3);
        int streamVolume = this._audioManager.getStreamVolume(3);
        int streamMaxVolume2 = this._audioManager.getStreamMaxVolume(0);
        int streamVolume2 = this._audioManager.getStreamVolume(0);
        int i3 = streamMaxVolume - streamMaxVolume2;
        double d = streamMaxVolume2;
        double d2 = streamMaxVolume;
        Double.isNaN(d);
        Double.isNaN(d2);
        double d3 = d / d2;
        if (this._audioManager.getMode() == i) {
            return 0;
        }
        if (this._isPlaying) {
            Logging.m18103e("AudioDevice Java", "_audioManager.getMode() = " + this._audioManager.getMode() + " target mode = " + i + "factorX = " + i3 + "mMediaMaxVolume=" + streamMaxVolume + "mCommMaxVolume=" + streamMaxVolume2 + "mCurrMediaVolume=" + streamVolume + "mCurrCommVolume=" + streamVolume2 + "delta" + d3);
            if (i == 3) {
                if (i3 < 12) {
                    i2 = streamVolume - i3;
                    if (i2 < 1) {
                        i2 = 1;
                    }
                } else {
                    double d4 = streamVolume;
                    Double.isNaN(d4);
                    i2 = (int) ((d4 * d3) + 0.5d);
                }
                if (i2 < 1) {
                    i2 = 1;
                }
                Logging.m18106d("[Java AudioDevice] set voice call vol = " + i2);
                this._audioManager.setStreamVolume(0, i2, 0);
            } else if (i == 0) {
                if (i3 < 12) {
                    int i4 = streamVolume2 + i3;
                    if (i4 < streamMaxVolume) {
                        streamMaxVolume = i4;
                    }
                } else {
                    double d5 = streamVolume2;
                    Double.isNaN(d5);
                    streamMaxVolume = (int) ((d5 / d3) + 0.5d);
                }
                if (streamMaxVolume < 1) {
                    streamMaxVolume = 1;
                }
                this._audioManager.setStreamVolume(3, streamMaxVolume, 0);
                Logging.m18106d("[Java AudioDevice] set music vol = " + streamMaxVolume);
            }
        }
        if (i == 0) {
            this._audioManager.setMode(0);
        } else if (i == 1) {
            this._audioManager.setMode(1);
        } else if (i == 2) {
            this._audioManager.setMode(2);
        } else if (i != 3) {
            this._audioManager.setMode(0);
        } else {
            this._audioManager.setMode(3);
        }
        return 0;
    }

    private int GetAudioMode() {
        Context context;
        if (this._audioManager == null && (context = this._context) != null) {
            this._audioManager = (AudioManager) context.getSystemService("audio");
        }
        AudioManager audioManager = this._audioManager;
        if (audioManager != null) {
            return audioManager.getMode();
        }
        Logging.m18103e("AudioDevice Java", "Could not change audio routing - no audio manager");
        return -1;
    }

    private int GetNativeSampleRate() {
        String property;
        Context context;
        if (this._audioManager == null && (context = this._context) != null) {
            this._audioManager = (AudioManager) context.getSystemService("audio");
        }
        if (this._audioManager != null) {
            return (Build.VERSION.SDK_INT < 17 || (property = this._audioManager.getProperty("android.media.property.OUTPUT_SAMPLE_RATE")) == null) ? TXRecordCommon.AUDIO_SAMPLERATE_44100 : Integer.parseInt(property);
        }
        Logging.m18098w("AudioDevice Java", "Could not set audio mode - no audio manager");
        return TXRecordCommon.AUDIO_SAMPLERATE_44100;
    }

    private int GetNativePlayDelay() {
        if (this._recDelay < 0) {
            this._recDelay = -1L;
        }
        if (this.totalDelay < 0) {
            this.totalDelay = -1;
        }
        return this.totalDelay + ((int) this._recDelay);
    }

    private boolean isHardwareEarbackSupported() {
        Context context = this._context;
        if (context != null) {
            return HardwareEarbackController.getInstance(context).isHardwareEarbackSupported();
        }
        return false;
    }

    private int enableHardwareEarback(boolean z) {
        Logging.m18100i("AudioDevice Java", "enableHardwareEarback " + z);
        int enableHardwareEarback = HardwareEarbackController.getInstance(this._context).enableHardwareEarback(z);
        Logging.m18100i("AudioDevice Java", "enableHardwareEarback " + z + " ret " + enableHardwareEarback);
        return enableHardwareEarback;
    }

    private int setHardwareEarbackVolume(int i) {
        Context context = this._context;
        if (context != null) {
            return HardwareEarbackController.getInstance(context).setHardwareEarbackVolume(i);
        }
        return -1;
    }
}

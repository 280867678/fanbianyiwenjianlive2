package p114io.agora.rtc.audio;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Configuration;
import android.media.AudioManager;
import android.media.AudioRecord;
import android.media.AudioRecordingConfiguration;
import android.media.AudioTimestamp;
import android.media.AudioTrack;
import android.media.MediaRouter;
import android.media.audiofx.AcousticEchoCanceler;
import android.media.audiofx.AudioEffect;
import android.os.Build;
import android.os.LocaleList;
import android.os.Process;
import android.util.DisplayMetrics;
import java.nio.ByteBuffer;
import java.util.Locale;
import java.util.concurrent.locks.ReentrantLock;
import p114io.agora.rtc.Constants;
import p114io.agora.rtc.internal.Logging;

/* renamed from: io.agora.rtc.audio.AudioDevice */
class AudioDevice {
    final String TAG = "AudioDevice Java";
    private final int _MaxRecPlay10msBlocks = 4;
    private AudioManager _audioManager;
    private AudioRecord _audioRecord = null;
    private AudioTrack _audioTrack = null;
    private int _bufferedPlaySamples = 0;
    private int _bufferedRecSamples = 0;
    private Context _context;
    private boolean _doPlayInit = true;
    private boolean _doRecInit = true;
    private long _firstRenderTS = 0;
    private boolean _isPlaying = false;
    private boolean _isRecording = false;
    private long _lastRecDelay = 0;
    private int _playBufSize = 0;
    private ByteBuffer _playBuffer;
    private int _playChannel = 0;
    private final ReentrantLock _playLock = new ReentrantLock();
    private int _playPosition = 0;
    private int _playPreviousUnderrun = 0;
    private int _playbackRestartCount = 0;
    private int _playbackSampleRate = 0;
    private ByteBuffer _recBuffer;
    private long _recDelay = 10;
    private final ReentrantLock _recLock = new ReentrantLock();
    private int _recStartDelay = 0;
    private long _recStartTS = 0;
    private int _recordBufSize = 0;
    private int _recordChannel = 0;
    private int _recordRestartCount = 0;
    private int _recordSampleRate = 0;
    private int _recordSource = 0;
    private boolean _renderStart = false;
    private int _streamType = 0;
    private byte[] _tempBufPlay;
    private byte[] _tempBufRec;
    private AcousticEchoCanceler aec = null;
    private int maxDelay = 0;
    private int playWriten = 0;
    private int totalDelay = 0;
    private boolean useBuiltInAEC = false;

    private int GetUnderrunCountOnLowerThanNougat() {
        return -1;
    }

    AudioDevice() {
        try {
            this._playBuffer = ByteBuffer.allocateDirect(7680);
            this._recBuffer = ByteBuffer.allocateDirect(7680);
        } catch (Exception e) {
            Logging.m3301e("AudioDevice Java", "failed to allocate bytebuffer", e);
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
        } catch (ExceptionInInitializerError e) {
            Logging.m3301e("AudioDevice Java", "Unable to create AEC object ", e);
            return false;
        } catch (Exception unused) {
            Logging.m3300e("AudioDevice Java", "Unable to query Audio Effect: Acoustic Echo Cancellation");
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
            Logging.m3301e("AudioDevice Java", "GetPreferedSampleRate error", e);
            i = 0;
        }
        if (i == 0) {
            return 16000;
        }
        return i;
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
            Logging.m3300e("AudioDevice Java", "AcousticEchoCanceler.setEnabled failed");
            return false;
        }
        Logging.m3300e("AudioDevice Java", "AcousticEchoCanceler.getEnabled: " + this.aec.getEnabled());
        return true;
    }

    private boolean BuiltInAECIsEnabled() {
        return this.useBuiltInAEC;
    }

    private int InitRecording(int i, int i2, int i3) {
        int minBufferSize = AudioRecord.getMinBufferSize(i2, i3 == 2 ? 12 : 16, 2);
        Logging.m3298d("AudioDevice Java", "Java minimum recording buffer size is " + minBufferSize);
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
                Logging.m3300e("AudioDevice Java", "Java recording not initialized " + i2);
                return -2;
            }
            this._recordSampleRate = i2;
            this._recordChannel = i3;
            this._recordSource = i;
            this._recordBufSize = minBufferSize;
            this._recordRestartCount = 0;
            Logging.m3298d("AudioDevice Java", "Java recording sample rate set to " + i2);
            Logging.m3298d("AudioDevice Java", "AcousticEchoCanceler.isAvailable: " + BuiltInAECIsAvailable());
            if (!BuiltInAECIsAvailable()) {
                return this._bufferedRecSamples;
            }
            this.aec = AcousticEchoCanceler.create(this._audioRecord.getAudioSessionId());
            AcousticEchoCanceler acousticEchoCanceler2 = this.aec;
            if (acousticEchoCanceler2 == null) {
                Logging.m3300e("AudioDevice Java", "AcousticEchoCanceler.create failed");
            } else {
                AudioEffect.Descriptor descriptor = acousticEchoCanceler2.getDescriptor();
                if (descriptor == null) {
                    Logging.m3300e("AudioDevice Java", "getDescriptor() failed");
                } else {
                    Logging.m3298d("AudioDevice Java", "AcousticEchoCanceler name: " + descriptor.name + ", implementor: " + descriptor.implementor + ", uuid: " + descriptor.uuid);
                }
                EnableBuiltInAEC(this.useBuiltInAEC);
            }
            return this._bufferedRecSamples;
        } catch (Exception e) {
            Logging.m3301e("AudioDevice Java", "Unable to new AudioRecord: ", e);
            return -1;
        }
    }

    private int StartRecording() {
        try {
            if (this._audioRecord == null) {
                return -2;
            }
            this._audioRecord.startRecording();
            Logging.m3300e("AudioDevice Java", "Recording start time " + System.nanoTime());
            this._recStartTS = System.nanoTime();
            this._recStartDelay = 0;
            this._recDelay = 10;
            this._isRecording = true;
            return 0;
        } catch (IllegalStateException e) {
            Logging.m3301e("AudioDevice Java", "failed to startRecording", e);
            return -1;
        } catch (Exception e2) {
            Logging.m3301e("AudioDevice Java", "failed to startRecording Exception", e2);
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
                    Logging.m3300e("AudioDevice Java", "CheckAudioStatus error");
                    return -1;
                }
            }
            if (i == 0) {
                if (this._context.checkPermission("android.permission.RECORD_AUDIO", Process.myPid(), Process.myUid()) != 0) {
                    Logging.m3300e("AudioDevice Java", "CheckAudioStatus Microphone Permission denied");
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
                    Logging.m3300e("AudioDevice Java", "CheckAudioStatus unkonwn error");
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
        Logging.m3298d("AudioDevice Java", "Java minimum playback buffer size is " + minBufferSize + ", profiledMiniOutBufferSize is " + i5 + " stream type " + this._streamType);
        int i7 = minBufferSize < i5 ? i5 : minBufferSize;
        this._bufferedPlaySamples = 0;
        Logging.m3298d("AudioDevice Java", "Java playback buffer size is " + i7 + ", duration is " + ((i7 * 1000) / ((i * i2) * 2)) + " ms");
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
                Logging.m3300e("AudioDevice Java", "Java playback not initialized " + i);
                return -1;
            }
            Logging.m3298d("AudioDevice Java", "Java play sample rate is set to " + i);
            if (this._audioManager == null && (context = this._context) != null) {
                this._audioManager = (AudioManager) context.getSystemService("audio");
            }
            AudioManager audioManager = this._audioManager;
            if (audioManager == null) {
                return 0;
            }
            return audioManager.getStreamMaxVolume(this._streamType);
        } catch (Exception e) {
            Logging.m3301e("AudioDevice Java", "Unable to new AudioTrack: ", e);
            return -1;
        }
    }

    private int StartPlayback() {
        this._firstRenderTS = 0;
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
            Logging.m3301e("AudioDevice Java", "startplayback fail", e2);
            return -1;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0029, code lost:
        if (r2 != null) goto L_0x003a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0038, code lost:
        if (r2 == null) goto L_0x003f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x003a, code lost:
        r2.release();
        r5._audioRecord = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x003f, code lost:
        r5._doRecInit = true;
        r5._recLock.unlock();
        r5._isRecording = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0049, code lost:
        return 0;
     */
    private int StopRecording() {
        AudioRecord audioRecord;
        this._recLock.lock();
        try {
            if (this._audioRecord.getRecordingState() == 3) {
                this._audioRecord.stop();
            }
            if (this.aec != null) {
                this.aec.release();
                this.aec = null;
            }
            this._audioRecord.release();
            this._audioRecord = null;
            audioRecord = this._audioRecord;
        } catch (Exception e) {
            Logging.m3301e("AudioDevice Java", "error in StopRecording ", e);
            audioRecord = this._audioRecord;
        } catch (Throwable th) {
            AudioRecord audioRecord2 = this._audioRecord;
            if (audioRecord2 != null) {
                audioRecord2.release();
                this._audioRecord = null;
            }
            this._doRecInit = true;
            this._recLock.unlock();
            throw th;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x003b, code lost:
        if (r0 != null) goto L_0x004a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0048, code lost:
        if (r0 == null) goto L_0x0054;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x004a, code lost:
        r0.flush();
        r6._audioTrack.release();
        r6._audioTrack = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0054, code lost:
        r6._doPlayInit = true;
        r6._playLock.unlock();
        r6._isPlaying = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x005e, code lost:
        return 0;
     */
    private int StopPlayback() {
        AudioTrack audioTrack;
        this._firstRenderTS = 0;
        this._playLock.lock();
        try {
            if (Build.VERSION.SDK_INT >= 21) {
                this._audioTrack.setVolume(0.0f);
            } else {
                this._audioTrack.setStereoVolume(0.0f, 0.0f);
            }
            if (this._audioTrack.getPlayState() == 3) {
                this._audioTrack.stop();
                this._audioTrack.flush();
            }
            this._audioTrack.release();
            this._audioTrack = null;
            audioTrack = this._audioTrack;
        } catch (IllegalStateException e) {
            Logging.m3301e("AudioDevice Java", "Unable to stop playback: ", e);
            AudioTrack audioTrack2 = this._audioTrack;
            if (audioTrack2 != null) {
                audioTrack2.flush();
                this._audioTrack.release();
                this._audioTrack = null;
            }
            this._doPlayInit = true;
            this._playLock.unlock();
            return -1;
        } catch (Exception e2) {
            Logging.m3301e("AudioDevice Java", "Stop playback fail", e2);
            audioTrack = this._audioTrack;
        } catch (Throwable th) {
            AudioTrack audioTrack3 = this._audioTrack;
            if (audioTrack3 != null) {
                audioTrack3.flush();
                this._audioTrack.release();
                this._audioTrack = null;
            }
            this._doPlayInit = true;
            this._playLock.unlock();
            throw th;
        }
    }

    private int PlayAudio(int i) {
        this._playLock.lock();
        int i2 = 0;
        try {
            if (this._audioTrack == null) {
                this._playLock.unlock();
                return -2;
            }
            if (this._doPlayInit) {
                try {
                    Process.setThreadPriority(-19);
                } catch (Exception e) {
                    Logging.m3301e("AudioDevice Java", "Set play thread priority failed: ", e);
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
                Logging.m3300e("AudioDevice Java", "caculated the first render TS = " + this._firstRenderTS + " pos = " + ((playbackHeadPosition / 2) / 48) + "ms delay " + (this._firstRenderTS + ((long) this.maxDelay)));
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
                    Logging.m3300e("AudioDevice Java", "Error writing AudioTrack! Restart AudioTrack " + this._playbackRestartCount);
                    this._playbackRestartCount = this._playbackRestartCount + 1;
                    this._audioTrack.stop();
                    this._audioTrack.release();
                    this._audioTrack = null;
                    try {
                        this._audioTrack = new AudioTrack(this._streamType, this._playbackSampleRate, this._playChannel == 2 ? 12 : 4, 2, this._playBufSize, 1);
                        this._audioTrack.play();
                    } catch (Exception e2) {
                        Logging.m3301e("AudioDevice Java", "restart audio fail", e2);
                    }
                }
                this._playLock.unlock();
                return write;
            }
            this._playLock.unlock();
            return i2;
        } catch (Exception e3) {
            Logging.m3301e("AudioDevice Java", "PlayAudio got fatal error ", e3);
        } catch (Throwable th) {
            this._playLock.unlock();
            throw th;
        }
    }

    private int RecordAudio(int i) {
        this._recLock.lock();
        int i2 = this._bufferedPlaySamples;
        try {
            if (this._audioRecord == null) {
                this._recLock.unlock();
                return -4;
            }
            if (this._doRecInit) {
                try {
                    Process.setThreadPriority(-19);
                } catch (Exception e) {
                    Logging.m3301e("AudioDevice Java", "Set rec thread priority failed: ", e);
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
                        this._recDelay = 10;
                    }
                } else {
                    this._recDelay = 10;
                }
                if (this._recStartDelay == 0) {
                    this._recStartDelay = (((int) (System.nanoTime() - this._recStartTS)) / 1000) / 1000;
                }
                this._recDelay += (long) this._recStartDelay;
            }
            if (this._lastRecDelay != this._recDelay) {
                if (Build.VERSION.SDK_INT >= 23) {
                    int bufferSizeInFrames = this._audioRecord.getBufferSizeInFrames();
                    Logging.m3303i("AudioDevice Java", "frames  " + bufferSizeInFrames + " recDelay " + this._recDelay + " caculated frames delay " + (bufferSizeInFrames / (this._audioRecord.getSampleRate() / 1000)));
                } else {
                    Logging.m3303i("AudioDevice Java", "_recDelay: " + this._recDelay);
                }
                this._lastRecDelay = this._recDelay;
            }
            if (read != i) {
                if (this._recordRestartCount % 10 == 0) {
                    Logging.m3300e("AudioDevice Java", "Error reading AudioRecord! AudioRecord.read returns " + read);
                }
                this._recordRestartCount++;
                this._audioRecord.stop();
                this._audioRecord.release();
                this._audioRecord = null;
                this._audioRecord = new AudioRecord(this._recordSource, this._recordSampleRate, this._recordChannel == 2 ? 12 : 16, 2, this._recordBufSize);
                this._audioRecord.startRecording();
                this._recStartTS = System.nanoTime();
                this._recStartDelay = 0;
                this._recLock.unlock();
                return read;
            }
            this._recLock.unlock();
            return i2;
        } catch (Exception e2) {
            i2 = -10;
            Logging.m3301e("AudioDevice Java", "RecordAudio try failed: ", e2);
        } catch (Throwable th) {
            this._recLock.unlock();
            throw th;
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
                Logging.m3301e("AudioDevice Java", "getUnderrun fail ", e);
                i = 0;
            }
            int i3 = i - this._playPreviousUnderrun;
            if (i3 >= 0) {
                i2 = i3;
            }
            this._playPreviousUnderrun = i;
            if (i2 > 0) {
                Logging.m3298d("AudioDevice Java", "Android AudioTrack underrun count: " + i2);
            }
        }
        return i2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x00b2 A[RETURN] */
    private int QuerySpeakerStatus() {
        int i;
        Context context;
        if (this._audioManager == null && (context = this._context) != null) {
            this._audioManager = (AudioManager) context.getSystemService("audio");
        }
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                MediaRouter.RouteInfo selectedRoute = ((MediaRouter) this._context.getSystemService("media_router")).getSelectedRoute(1);
                selectedRoute.getName().toString().compareToIgnoreCase("phone");
                Configuration configuration = this._context.getResources().getConfiguration();
                LocaleList locales = configuration.getLocales();
                DisplayMetrics displayMetrics = this._context.getResources().getDisplayMetrics();
                configuration.setLocale(Locale.ENGLISH);
                this._context.getResources().updateConfiguration(configuration, displayMetrics);
                if (selectedRoute.getName(this._context).toString().compareToIgnoreCase("phone") == 0) {
                    Logging.m3300e("AudioDevice Java", "speaker");
                } else {
                    if (selectedRoute.getName(this._context).toString().compareToIgnoreCase("headset") == 0) {
                        Logging.m3300e("AudioDevice Java", "headset");
                        i = 0;
                    } else if (selectedRoute.getName(this._context).toString().compareToIgnoreCase("bluetooth") == 0) {
                        Logging.m3300e("AudioDevice Java", "bluetooth");
                        i = 5;
                    }
                    configuration.setLocales(locales);
                    this._context.getResources().updateConfiguration(configuration, displayMetrics);
                    if (i != -1) {
                        return i;
                    }
                }
                i = -1;
                configuration.setLocales(locales);
                this._context.getResources().updateConfiguration(configuration, displayMetrics);
                if (i != -1) {
                }
            }
        } catch (Exception e) {
            Logging.m3299e("error in Query audio route ");
            e.printStackTrace();
        }
        AudioManager audioManager = this._audioManager;
        if (audioManager == null) {
            Logging.m3300e("AudioDevice Java", "Could not get audio routing - no audio manager");
            return -1;
        } else if (audioManager.isBluetoothA2dpOn()) {
            return 5;
        } else {
            if (this._audioManager.isSpeakerphoneOn()) {
                return 3;
            }
            if (this._audioManager.isBluetoothScoOn()) {
                return 5;
            }
            return this._audioManager.isWiredHeadsetOn() ? 0 : 1;
        }
    }

    private int SetPlayoutSpeaker(boolean z) {
        Context context;
        if (this._audioManager == null && (context = this._context) != null) {
            this._audioManager = (AudioManager) context.getSystemService("audio");
        }
        AudioManager audioManager = this._audioManager;
        if (audioManager == null) {
            Logging.m3300e("AudioDevice Java", "Could not change audio routing - no audio manager");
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
            if (this._audioManager == null) {
                Logging.m3300e("AudioDevice Java", "Could not change audio routing - no audio manager");
                return -1;
            }
            int streamMaxVolume = this._audioManager.getStreamMaxVolume(3);
            int streamVolume = this._audioManager.getStreamVolume(3);
            int streamMaxVolume2 = this._audioManager.getStreamMaxVolume(0);
            int streamVolume2 = this._audioManager.getStreamVolume(0);
            int i3 = streamMaxVolume - streamMaxVolume2;
            double d = ((double) streamMaxVolume2) / ((double) streamMaxVolume);
            if (this._audioManager.getMode() == i) {
                return 0;
            }
            if (this._isPlaying) {
                Logging.m3300e("AudioDevice Java", "_audioManager.getMode() = " + this._audioManager.getMode() + " target mode = " + i + "factorX = " + i3 + "mMediaMaxVolume=" + streamMaxVolume + "mCommMaxVolume=" + streamMaxVolume2 + "mCurrMediaVolume=" + streamVolume + "mCurrCommVolume=" + streamVolume2 + "delta" + d);
                if (i == 3) {
                    if (i3 < 12) {
                        i2 = streamVolume - i3;
                        if (i2 < 1) {
                            i2 = 1;
                        }
                    } else {
                        i2 = (int) ((((double) streamVolume) * d) + 0.5d);
                    }
                    if (i2 < 1) {
                        i2 = 1;
                    }
                    Logging.m3297d("[Java AudioDevice] set voice call vol = " + i2);
                    this._audioManager.setStreamVolume(0, i2, 0);
                } else if (i == 0) {
                    if (i3 < 12) {
                        int i4 = streamVolume2 + i3;
                        if (i4 < streamMaxVolume) {
                            streamMaxVolume = i4;
                        }
                    } else {
                        streamMaxVolume = (int) ((((double) streamVolume2) / d) + 0.5d);
                    }
                    if (streamMaxVolume < 1) {
                        streamMaxVolume = 1;
                    }
                    this._audioManager.setStreamVolume(3, streamMaxVolume, 0);
                    Logging.m3297d("[Java AudioDevice] set music vol = " + streamMaxVolume);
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
        } catch (Exception unused) {
            Logging.m3300e("AudioDevice Java", "set audio mode failed! ");
        }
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
        Logging.m3300e("AudioDevice Java", "Could not change audio routing - no audio manager");
        return -1;
    }

    private int GetNativeSampleRate() {
        String property;
        Context context;
        if (this._audioManager == null && (context = this._context) != null) {
            this._audioManager = (AudioManager) context.getSystemService("audio");
        }
        AudioManager audioManager = this._audioManager;
        if (audioManager == null) {
            Logging.m3305w("AudioDevice Java", "Could not set audio mode - no audio manager");
            return 44100;
        } else if (Build.VERSION.SDK_INT < 17 || (property = audioManager.getProperty("android.media.property.OUTPUT_SAMPLE_RATE")) == null) {
            return 44100;
        } else {
            return Integer.parseInt(property);
        }
    }

    private int GetNativePlayDelay() {
        if (this._recDelay < 0) {
            this._recDelay = -1;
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
        Logging.m3303i("AudioDevice Java", "enableHardwareEarback " + z);
        int enableHardwareEarback = HardwareEarbackController.getInstance(this._context).enableHardwareEarback(z);
        Logging.m3303i("AudioDevice Java", "enableHardwareEarback " + z + " ret " + enableHardwareEarback);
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

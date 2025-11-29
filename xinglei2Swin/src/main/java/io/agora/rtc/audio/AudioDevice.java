package io.agora.rtc.audio;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Configuration;
import android.media.AudioManager;
import android.media.AudioRecord;
import android.media.AudioRecordingConfiguration;
import android.media.AudioTimestamp;
import android.media.AudioTrack;
import android.media.MediaRouter;
import android.media.MediaRouter.RouteInfo;
import android.media.audiofx.AcousticEchoCanceler;
import android.os.Build.VERSION;
import android.os.LocaleList;
import android.os.Process;
import android.util.DisplayMetrics;
import com.yanzhenjie.permission.Permission;
import io.agora.rtc.Constants;
import io.agora.rtc.internal.Logging;
import java.nio.ByteBuffer;
import java.util.Locale;
import java.util.concurrent.locks.ReentrantLock;

class AudioDevice {
    final String TAG;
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
        String str = "AudioDevice Java";
        this.TAG = str;
        try {
            this._playBuffer = ByteBuffer.allocateDirect(7680);
            this._recBuffer = ByteBuffer.allocateDirect(7680);
        } catch (Throwable e) {
            Logging.e(str, "failed to allocate bytebuffer", e);
        }
        this._tempBufPlay = new byte[7680];
        this._tempBufRec = new byte[7680];
        Context context = this._context;
        if (context != null) {
            HardwareEarbackController.getInstance(context);
        }
    }

    private boolean BuiltInAECIsAvailable() {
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
        r3 = this;
        r0 = "AudioDevice Java";
        r1 = android.os.Build.VERSION.SDK_INT;	 Catch:{ ExceptionInInitializerError -> 0x0013, Exception -> 0x000d }
        r2 = 17;	 Catch:{ ExceptionInInitializerError -> 0x0013, Exception -> 0x000d }
        if (r1 < r2) goto L_0x0019;	 Catch:{ ExceptionInInitializerError -> 0x0013, Exception -> 0x000d }
    L_0x0008:
        r0 = android.media.audiofx.AcousticEchoCanceler.isAvailable();	 Catch:{ ExceptionInInitializerError -> 0x0013, Exception -> 0x000d }
        return r0;
    L_0x000d:
        r1 = "Unable to query Audio Effect: Acoustic Echo Cancellation";
        io.agora.rtc.internal.Logging.e(r0, r1);
        goto L_0x0019;
    L_0x0013:
        r1 = move-exception;
        r2 = "Unable to create AEC object ";
        io.agora.rtc.internal.Logging.e(r0, r2, r1);
    L_0x0019:
        r0 = 0;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.audio.AudioDevice.BuiltInAECIsAvailable():boolean");
    }

    private int GetPreferedSampleRate() {
        int parseInt;
        try {
            if (this._audioManager == null && this._context != null) {
                this._audioManager = (AudioManager) this._context.getSystemService("audio");
            }
            parseInt = Integer.parseInt(this._audioManager.getProperty("android.media.property.OUTPUT_SAMPLE_RATE"));
        } catch (Throwable e) {
            Logging.e("AudioDevice Java", "GetPreferedSampleRate error", e);
            parseInt = 0;
        }
        return parseInt == 0 ? 16000 : parseInt;
    }

    private boolean EnableBuiltInAEC(boolean z) {
        if (VERSION.SDK_INT <= 18) {
            return false;
        }
        this.useBuiltInAEC = z;
        AcousticEchoCanceler acousticEchoCanceler = this.aec;
        if (acousticEchoCanceler != null) {
            z = acousticEchoCanceler.setEnabled(z);
            String str = "AudioDevice Java";
            if (z) {
                Logging.e(str, "AcousticEchoCanceler.setEnabled failed");
                return false;
            }
            z = new StringBuilder();
            z.append("AcousticEchoCanceler.getEnabled: ");
            z.append(this.aec.getEnabled());
            Logging.e(str, z.toString());
        }
        return true;
    }

    private boolean BuiltInAECIsEnabled() {
        return this.useBuiltInAEC;
    }

    private int InitRecording(int i, int i2, int i3) {
        int minBufferSize = AudioRecord.getMinBufferSize(i2, i3 == 2 ? 12 : 16, 2);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Java minimum recording buffer size is ");
        stringBuilder.append(minBufferSize);
        String str = "AudioDevice Java";
        Logging.d(str, stringBuilder.toString());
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
                i = new StringBuilder();
                i.append("Java recording not initialized ");
                i.append(i2);
                Logging.e(str, i.toString());
                return -2;
            }
            this._recordSampleRate = i2;
            this._recordChannel = i3;
            this._recordSource = i;
            this._recordBufSize = minBufferSize;
            this._recordRestartCount = 0;
            i = new StringBuilder();
            i.append("Java recording sample rate set to ");
            i.append(i2);
            Logging.d(str, i.toString());
            i = new StringBuilder();
            i.append("AcousticEchoCanceler.isAvailable: ");
            i.append(BuiltInAECIsAvailable());
            Logging.d(str, i.toString());
            if (BuiltInAECIsAvailable() == 0) {
                return this._bufferedRecSamples;
            }
            this.aec = AcousticEchoCanceler.create(this._audioRecord.getAudioSessionId());
            i = this.aec;
            if (i == 0) {
                Logging.e(str, "AcousticEchoCanceler.create failed");
            } else {
                i = i.getDescriptor();
                if (i == 0) {
                    Logging.e(str, "getDescriptor() failed");
                } else {
                    i2 = new StringBuilder();
                    i2.append("AcousticEchoCanceler name: ");
                    i2.append(i.name);
                    i2.append(", implementor: ");
                    i2.append(i.implementor);
                    i2.append(", uuid: ");
                    i2.append(i.uuid);
                    Logging.d(str, i2.toString());
                }
                EnableBuiltInAEC(this.useBuiltInAEC);
            }
            return this._bufferedRecSamples;
        } catch (int i4) {
            Logging.e(str, "Unable to new AudioRecord: ", i4);
            return -1;
        }
    }

    private int StartRecording() {
        String str = "AudioDevice Java";
        try {
            if (this._audioRecord == null) {
                return -2;
            }
            this._audioRecord.startRecording();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Recording start time ");
            stringBuilder.append(System.nanoTime());
            Logging.e(str, stringBuilder.toString());
            this._recStartTS = System.nanoTime();
            this._recStartDelay = 0;
            this._recDelay = 10;
            this._isRecording = true;
            return 0;
        } catch (Throwable e) {
            Logging.e(str, "failed to startRecording", e);
            return -1;
        } catch (Throwable e2) {
            Logging.e(str, "failed to startRecording Exception", e2);
            return -2;
        }
    }

    private int CheckAudioStatus(int i) {
        int i2 = 0;
        if (VERSION.SDK_INT >= 24) {
            int i3 = -1;
            String str = "AudioDevice Java";
            if (this._audioManager == null) {
                Context context = this._context;
                if (context != null) {
                    this._audioManager = (AudioManager) context.getSystemService("audio");
                } else {
                    Logging.e(str, "CheckAudioStatus error");
                    return -1;
                }
            }
            if (i == 0) {
                if (this._context.checkPermission(Permission.RECORD_AUDIO, Process.myPid(), Process.myUid()) != 0) {
                    Logging.e(str, "CheckAudioStatus Microphone Permission denied");
                    return Constants.WARN_ADM_MICROPHONE_IS_DENIED;
                } else if (this._audioManager != 0) {
                    i = this._audioRecord;
                    if (i != 0) {
                        i3 = i.getAudioSessionId();
                    }
                    for (AudioRecordingConfiguration clientAudioSessionId : this._audioManager.getActiveRecordingConfigurations()) {
                        if (clientAudioSessionId.getClientAudioSessionId() != i3) {
                            i2 = 1033;
                        }
                    }
                } else {
                    Logging.e(str, "CheckAudioStatus unkonwn error");
                    return -1;
                }
            }
        }
        return i2;
    }

    private int InitPlayback(int i, int i2, int i3, int i4) {
        int i5 = i;
        int i6 = i2;
        this._streamType = i3;
        int i7 = (((i4 * i5) * i6) * 2) / 1000;
        int i8 = 4;
        int minBufferSize = AudioTrack.getMinBufferSize(i5, i6 == 2 ? 12 : 4, 2);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Java minimum playback buffer size is ");
        stringBuilder.append(minBufferSize);
        stringBuilder.append(", profiledMiniOutBufferSize is ");
        stringBuilder.append(i7);
        stringBuilder.append(" stream type ");
        stringBuilder.append(r1._streamType);
        String str = "AudioDevice Java";
        Logging.d(str, stringBuilder.toString());
        int i9 = minBufferSize < i7 ? i7 : minBufferSize;
        r1._bufferedPlaySamples = 0;
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("Java playback buffer size is ");
        stringBuilder2.append(i9);
        stringBuilder2.append(", duration is ");
        stringBuilder2.append((i9 * 1000) / ((i5 * i6) * 2));
        stringBuilder2.append(" ms");
        Logging.d(str, stringBuilder2.toString());
        AudioTrack audioTrack = r1._audioTrack;
        if (audioTrack != null) {
            audioTrack.release();
            r1._audioTrack = null;
        }
        try {
            minBufferSize = r1._streamType;
            if (i6 == 2) {
                i8 = 12;
            }
            r1._audioTrack = new AudioTrack(minBufferSize, i, i8, 2, i9, 1);
            r1._playbackSampleRate = i5;
            r1._playChannel = i6;
            r1._playBufSize = i9;
            r1._playbackRestartCount = 0;
            if (r1._audioTrack.getState() != 1) {
                stringBuilder2 = new StringBuilder();
                stringBuilder2.append("Java playback not initialized ");
                stringBuilder2.append(i5);
                Logging.e(str, stringBuilder2.toString());
                return -1;
            }
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Java play sample rate is set to ");
            stringBuilder2.append(i5);
            Logging.d(str, stringBuilder2.toString());
            if (r1._audioManager == null) {
                Context context = r1._context;
                if (context != null) {
                    r1._audioManager = (AudioManager) context.getSystemService("audio");
                }
            }
            AudioManager audioManager = r1._audioManager;
            if (audioManager == null) {
                return 0;
            }
            return audioManager.getStreamMaxVolume(r1._streamType);
        } catch (Throwable e) {
            Logging.e(str, "Unable to new AudioTrack: ", e);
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
        } catch (Throwable e2) {
            Logging.e("AudioDevice Java", "startplayback fail", e2);
            return -1;
        }
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private int StopRecording() {
        /*
        r5 = this;
        r0 = r5._recLock;
        r0.lock();
        r0 = 1;
        r1 = 0;
        r2 = r5._audioRecord;	 Catch:{ Exception -> 0x002e }
        r2 = r2.getRecordingState();	 Catch:{ Exception -> 0x002e }
        r3 = 3;
        if (r2 != r3) goto L_0x0015;
    L_0x0010:
        r2 = r5._audioRecord;	 Catch:{ Exception -> 0x002e }
        r2.stop();	 Catch:{ Exception -> 0x002e }
    L_0x0015:
        r2 = r5.aec;	 Catch:{ Exception -> 0x002e }
        if (r2 == 0) goto L_0x0020;
    L_0x0019:
        r2 = r5.aec;	 Catch:{ Exception -> 0x002e }
        r2.release();	 Catch:{ Exception -> 0x002e }
        r5.aec = r1;	 Catch:{ Exception -> 0x002e }
    L_0x0020:
        r2 = r5._audioRecord;	 Catch:{ Exception -> 0x002e }
        r2.release();	 Catch:{ Exception -> 0x002e }
        r5._audioRecord = r1;	 Catch:{ Exception -> 0x002e }
        r2 = r5._audioRecord;
        if (r2 == 0) goto L_0x003f;
    L_0x002b:
        goto L_0x003a;
    L_0x002c:
        r2 = move-exception;
        goto L_0x004a;
    L_0x002e:
        r2 = move-exception;
        r3 = "AudioDevice Java";
        r4 = "error in StopRecording ";
        io.agora.rtc.internal.Logging.e(r3, r4, r2);	 Catch:{ all -> 0x002c }
        r2 = r5._audioRecord;
        if (r2 == 0) goto L_0x003f;
    L_0x003a:
        r2.release();
        r5._audioRecord = r1;
    L_0x003f:
        r5._doRecInit = r0;
        r0 = r5._recLock;
        r0.unlock();
        r0 = 0;
        r5._isRecording = r0;
        return r0;
    L_0x004a:
        r3 = r5._audioRecord;
        if (r3 == 0) goto L_0x0053;
    L_0x004e:
        r3.release();
        r5._audioRecord = r1;
    L_0x0053:
        r5._doRecInit = r0;
        r0 = r5._recLock;
        r0.unlock();
        throw r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.audio.AudioDevice.StopRecording():int");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private int StopPlayback() {
        /*
        r6 = this;
        r0 = "AudioDevice Java";
        r1 = 0;
        r6._firstRenderTS = r1;
        r1 = r6._playLock;
        r1.lock();
        r1 = 1;
        r2 = 0;
        r3 = android.os.Build.VERSION.SDK_INT;	 Catch:{ IllegalStateException -> 0x005f, Exception -> 0x0040 }
        r4 = 21;
        r5 = 0;
        if (r3 < r4) goto L_0x001a;
    L_0x0014:
        r3 = r6._audioTrack;	 Catch:{ IllegalStateException -> 0x005f, Exception -> 0x0040 }
        r3.setVolume(r5);	 Catch:{ IllegalStateException -> 0x005f, Exception -> 0x0040 }
        goto L_0x001f;
    L_0x001a:
        r3 = r6._audioTrack;	 Catch:{ IllegalStateException -> 0x005f, Exception -> 0x0040 }
        r3.setStereoVolume(r5, r5);	 Catch:{ IllegalStateException -> 0x005f, Exception -> 0x0040 }
    L_0x001f:
        r3 = r6._audioTrack;	 Catch:{ IllegalStateException -> 0x005f, Exception -> 0x0040 }
        r3 = r3.getPlayState();	 Catch:{ IllegalStateException -> 0x005f, Exception -> 0x0040 }
        r4 = 3;
        if (r3 != r4) goto L_0x0032;
    L_0x0028:
        r3 = r6._audioTrack;	 Catch:{ IllegalStateException -> 0x005f, Exception -> 0x0040 }
        r3.stop();	 Catch:{ IllegalStateException -> 0x005f, Exception -> 0x0040 }
        r3 = r6._audioTrack;	 Catch:{ IllegalStateException -> 0x005f, Exception -> 0x0040 }
        r3.flush();	 Catch:{ IllegalStateException -> 0x005f, Exception -> 0x0040 }
    L_0x0032:
        r3 = r6._audioTrack;	 Catch:{ IllegalStateException -> 0x005f, Exception -> 0x0040 }
        r3.release();	 Catch:{ IllegalStateException -> 0x005f, Exception -> 0x0040 }
        r6._audioTrack = r2;	 Catch:{ IllegalStateException -> 0x005f, Exception -> 0x0040 }
        r0 = r6._audioTrack;
        if (r0 == 0) goto L_0x0054;
    L_0x003d:
        goto L_0x004a;
    L_0x003e:
        r0 = move-exception;
        goto L_0x007c;
    L_0x0040:
        r3 = move-exception;
        r4 = "Stop playback fail";
        io.agora.rtc.internal.Logging.e(r0, r4, r3);	 Catch:{ all -> 0x003e }
        r0 = r6._audioTrack;
        if (r0 == 0) goto L_0x0054;
    L_0x004a:
        r0.flush();
        r0 = r6._audioTrack;
        r0.release();
        r6._audioTrack = r2;
    L_0x0054:
        r6._doPlayInit = r1;
        r0 = r6._playLock;
        r0.unlock();
        r0 = 0;
        r6._isPlaying = r0;
        return r0;
    L_0x005f:
        r3 = move-exception;
        r4 = "Unable to stop playback: ";
        io.agora.rtc.internal.Logging.e(r0, r4, r3);	 Catch:{ all -> 0x003e }
        r0 = -1;
        r3 = r6._audioTrack;
        if (r3 == 0) goto L_0x0074;
    L_0x006a:
        r3.flush();
        r3 = r6._audioTrack;
        r3.release();
        r6._audioTrack = r2;
    L_0x0074:
        r6._doPlayInit = r1;
        r1 = r6._playLock;
        r1.unlock();
        return r0;
    L_0x007c:
        r3 = r6._audioTrack;
        if (r3 == 0) goto L_0x008a;
    L_0x0080:
        r3.flush();
        r3 = r6._audioTrack;
        r3.release();
        r6._audioTrack = r2;
    L_0x008a:
        r6._doPlayInit = r1;
        r1 = r6._playLock;
        r1.unlock();
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.audio.AudioDevice.StopPlayback():int");
    }

    private int PlayAudio(int i) {
        String str = "AudioDevice Java";
        this._playLock.lock();
        int i2 = false;
        try {
            if (this._audioTrack == null) {
                this._playLock.unlock();
                return -2;
            }
            if (this._doPlayInit) {
                try {
                    Process.setThreadPriority(-19);
                } catch (Throwable e) {
                    Logging.e(str, "Set play thread priority failed: ", e);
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
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("caculated the first render TS = ");
                stringBuilder.append(this._firstRenderTS);
                stringBuilder.append(" pos = ");
                stringBuilder.append((playbackHeadPosition / 2) / 48);
                stringBuilder.append("ms delay ");
                stringBuilder.append(this._firstRenderTS + ((long) this.maxDelay));
                Logging.e(str, stringBuilder.toString());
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
                    i = new StringBuilder();
                    i.append("Error writing AudioTrack! Restart AudioTrack ");
                    i.append(this._playbackRestartCount);
                    Logging.e(str, i.toString());
                    this._playbackRestartCount++;
                    this._audioTrack.stop();
                    this._audioTrack.release();
                    this._audioTrack = 0;
                    try {
                        this._audioTrack = new AudioTrack(this._streamType, this._playbackSampleRate, this._playChannel == 2 ? 12 : 4, 2, this._playBufSize, 1);
                        this._audioTrack.play();
                    } catch (int i3) {
                        Logging.e(str, "restart audio fail", i3);
                    }
                }
                this._playLock.unlock();
                return write;
            }
            this._playLock.unlock();
            return i2;
        } catch (int i32) {
            Logging.e(str, "PlayAudio got fatal error ", i32);
        } catch (Throwable th) {
            this._playLock.unlock();
        }
    }

    private int RecordAudio(int i) {
        String str = "AudioDevice Java";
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
                } catch (Throwable e) {
                    Logging.e(str, "Set rec thread priority failed: ", e);
                }
                this._doRecInit = false;
            }
            this._recBuffer.rewind();
            int read = this._audioRecord.read(this._tempBufRec, 0, i);
            this._recBuffer.put(this._tempBufRec);
            if (this._recDelay == 10) {
                if (VERSION.SDK_INT >= 24) {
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
                if (VERSION.SDK_INT >= 23) {
                    int bufferSizeInFrames = this._audioRecord.getBufferSizeInFrames();
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("frames  ");
                    stringBuilder.append(bufferSizeInFrames);
                    stringBuilder.append(" recDelay ");
                    stringBuilder.append(this._recDelay);
                    stringBuilder.append(" caculated frames delay ");
                    stringBuilder.append(bufferSizeInFrames / (this._audioRecord.getSampleRate() / 1000));
                    Logging.i(str, stringBuilder.toString());
                } else {
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("_recDelay: ");
                    stringBuilder2.append(this._recDelay);
                    Logging.i(str, stringBuilder2.toString());
                }
                this._lastRecDelay = this._recDelay;
            }
            if (read != i) {
                if (this._recordRestartCount % 10 == 0) {
                    i = new StringBuilder();
                    i.append("Error reading AudioRecord! AudioRecord.read returns ");
                    i.append(read);
                    Logging.e(str, i.toString());
                }
                this._recordRestartCount++;
                this._audioRecord.stop();
                this._audioRecord.release();
                this._audioRecord = 0;
                this._audioRecord = new AudioRecord(this._recordSource, this._recordSampleRate, this._recordChannel == 2 ? 12 : 16, 2, this._recordBufSize);
                this._audioRecord.startRecording();
                this._recStartTS = System.nanoTime();
                this._recStartDelay = 0;
                this._recLock.unlock();
                return read;
            }
            this._recLock.unlock();
            return i2;
        } catch (int i3) {
            i2 = -10;
            Logging.e(str, "RecordAudio try failed: ", i3);
        } catch (Throwable th) {
            this._recLock.unlock();
        }
    }

    private int GetUnderrunCount() {
        if (VERSION.SDK_INT >= 24) {
            return GetUnderrunCountOnNougatOrHigher();
        }
        return GetUnderrunCountOnLowerThanNougat();
    }

    @TargetApi(24)
    private int GetUnderrunCountOnNougatOrHigher() {
        String str = "AudioDevice Java";
        int i = 0;
        if (VERSION.SDK_INT >= 24) {
            int underrunCount;
            try {
                underrunCount = this._audioTrack.getUnderrunCount();
            } catch (Throwable e) {
                Logging.e(str, "getUnderrun fail ", e);
                underrunCount = 0;
            }
            int i2 = underrunCount - this._playPreviousUnderrun;
            if (i2 >= 0) {
                i = i2;
            }
            this._playPreviousUnderrun = underrunCount;
            if (i > 0) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Android AudioTrack underrun count: ");
                stringBuilder.append(i);
                Logging.d(str, stringBuilder.toString());
            }
        }
        return i;
    }

    private int QuerySpeakerStatus() {
        String str = "bluetooth";
        String str2 = "headset";
        String str3 = "phone";
        String str4 = "AudioDevice Java";
        if (this._audioManager == null) {
            Context context = this._context;
            if (context != null) {
                this._audioManager = (AudioManager) context.getSystemService("audio");
            }
        }
        try {
            if (VERSION.SDK_INT >= 26) {
                int i;
                RouteInfo selectedRoute = ((MediaRouter) this._context.getSystemService("media_router")).getSelectedRoute(1);
                selectedRoute.getName().toString().compareToIgnoreCase(str3);
                Configuration configuration = this._context.getResources().getConfiguration();
                LocaleList locales = configuration.getLocales();
                DisplayMetrics displayMetrics = this._context.getResources().getDisplayMetrics();
                configuration.setLocale(Locale.ENGLISH);
                this._context.getResources().updateConfiguration(configuration, displayMetrics);
                if (selectedRoute.getName(this._context).toString().compareToIgnoreCase(str3) == 0) {
                    Logging.e(str4, "speaker");
                } else {
                    if (selectedRoute.getName(this._context).toString().compareToIgnoreCase(str2) == 0) {
                        Logging.e(str4, str2);
                        i = 0;
                    } else if (selectedRoute.getName(this._context).toString().compareToIgnoreCase(str) == 0) {
                        Logging.e(str4, str);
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
                    return i;
                }
            }
        } catch (Exception e) {
            Logging.e("error in Query audio route ");
            e.printStackTrace();
        }
        AudioManager audioManager = this._audioManager;
        if (audioManager == null) {
            Logging.e(str4, "Could not get audio routing - no audio manager");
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
        if (this._audioManager == null) {
            Context context = this._context;
            if (context != null) {
                this._audioManager = (AudioManager) context.getSystemService("audio");
            }
        }
        AudioManager audioManager = this._audioManager;
        if (audioManager == null) {
            Logging.e("AudioDevice Java", "Could not change audio routing - no audio manager");
            return true;
        }
        audioManager.setSpeakerphoneOn(z);
        return false;
    }

    private int SetPlayoutVolume(int i) {
        if (this._audioManager == null) {
            Context context = this._context;
            if (context != null) {
                this._audioManager = (AudioManager) context.getSystemService("audio");
            }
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
        if (this._audioManager == null) {
            Context context = this._context;
            if (context != null) {
                this._audioManager = (AudioManager) context.getSystemService("audio");
            }
        }
        AudioManager audioManager = this._audioManager;
        if (audioManager != null) {
            return audioManager.getStreamVolume(this._streamType);
        }
        return -1;
    }

    private int GetPlayoutMaxVolume() {
        if (this._audioManager == null) {
            Context context = this._context;
            if (context != null) {
                this._audioManager = (AudioManager) context.getSystemService("audio");
            }
        }
        AudioManager audioManager = this._audioManager;
        if (audioManager != null) {
            return audioManager.getStreamMaxVolume(this._streamType);
        }
        return -1;
    }

    private int SetAudioMode(int r15) {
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
        r14 = this;
        r0 = "AudioDevice Java";
        r1 = 0;
        r2 = r14._audioManager;	 Catch:{ Exception -> 0x012d }
        if (r2 != 0) goto L_0x0017;	 Catch:{ Exception -> 0x012d }
    L_0x0007:
        r2 = r14._context;	 Catch:{ Exception -> 0x012d }
        if (r2 == 0) goto L_0x0017;	 Catch:{ Exception -> 0x012d }
    L_0x000b:
        r2 = r14._context;	 Catch:{ Exception -> 0x012d }
        r3 = "audio";	 Catch:{ Exception -> 0x012d }
        r2 = r2.getSystemService(r3);	 Catch:{ Exception -> 0x012d }
        r2 = (android.media.AudioManager) r2;	 Catch:{ Exception -> 0x012d }
        r14._audioManager = r2;	 Catch:{ Exception -> 0x012d }
    L_0x0017:
        r2 = r14._audioManager;	 Catch:{ Exception -> 0x012d }
        if (r2 != 0) goto L_0x0022;	 Catch:{ Exception -> 0x012d }
    L_0x001b:
        r15 = "Could not change audio routing - no audio manager";	 Catch:{ Exception -> 0x012d }
        io.agora.rtc.internal.Logging.e(r0, r15);	 Catch:{ Exception -> 0x012d }
        r15 = -1;	 Catch:{ Exception -> 0x012d }
        return r15;	 Catch:{ Exception -> 0x012d }
    L_0x0022:
        r2 = r14._audioManager;	 Catch:{ Exception -> 0x012d }
        r3 = 3;	 Catch:{ Exception -> 0x012d }
        r2 = r2.getStreamMaxVolume(r3);	 Catch:{ Exception -> 0x012d }
        r4 = r14._audioManager;	 Catch:{ Exception -> 0x012d }
        r4 = r4.getStreamVolume(r3);	 Catch:{ Exception -> 0x012d }
        r5 = r14._audioManager;	 Catch:{ Exception -> 0x012d }
        r5 = r5.getStreamMaxVolume(r1);	 Catch:{ Exception -> 0x012d }
        r6 = r14._audioManager;	 Catch:{ Exception -> 0x012d }
        r6 = r6.getStreamVolume(r1);	 Catch:{ Exception -> 0x012d }
        r7 = r2 - r5;
        r8 = (double) r5;
        r10 = (double) r2;
        java.lang.Double.isNaN(r8);
        java.lang.Double.isNaN(r10);
        r8 = r8 / r10;
        r10 = r14._audioManager;	 Catch:{ Exception -> 0x012d }
        r10 = r10.getMode();	 Catch:{ Exception -> 0x012d }
        if (r10 != r15) goto L_0x004f;	 Catch:{ Exception -> 0x012d }
    L_0x004e:
        return r1;	 Catch:{ Exception -> 0x012d }
    L_0x004f:
        r10 = r14._isPlaying;	 Catch:{ Exception -> 0x012d }
        r11 = 1;	 Catch:{ Exception -> 0x012d }
        if (r10 == 0) goto L_0x0106;	 Catch:{ Exception -> 0x012d }
    L_0x0054:
        r10 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x012d }
        r10.<init>();	 Catch:{ Exception -> 0x012d }
        r12 = "_audioManager.getMode() = ";	 Catch:{ Exception -> 0x012d }
        r10.append(r12);	 Catch:{ Exception -> 0x012d }
        r12 = r14._audioManager;	 Catch:{ Exception -> 0x012d }
        r12 = r12.getMode();	 Catch:{ Exception -> 0x012d }
        r10.append(r12);	 Catch:{ Exception -> 0x012d }
        r12 = " target mode = ";	 Catch:{ Exception -> 0x012d }
        r10.append(r12);	 Catch:{ Exception -> 0x012d }
        r10.append(r15);	 Catch:{ Exception -> 0x012d }
        r12 = "factorX = ";	 Catch:{ Exception -> 0x012d }
        r10.append(r12);	 Catch:{ Exception -> 0x012d }
        r10.append(r7);	 Catch:{ Exception -> 0x012d }
        r12 = "mMediaMaxVolume=";	 Catch:{ Exception -> 0x012d }
        r10.append(r12);	 Catch:{ Exception -> 0x012d }
        r10.append(r2);	 Catch:{ Exception -> 0x012d }
        r12 = "mCommMaxVolume=";	 Catch:{ Exception -> 0x012d }
        r10.append(r12);	 Catch:{ Exception -> 0x012d }
        r10.append(r5);	 Catch:{ Exception -> 0x012d }
        r5 = "mCurrMediaVolume=";	 Catch:{ Exception -> 0x012d }
        r10.append(r5);	 Catch:{ Exception -> 0x012d }
        r10.append(r4);	 Catch:{ Exception -> 0x012d }
        r5 = "mCurrCommVolume=";	 Catch:{ Exception -> 0x012d }
        r10.append(r5);	 Catch:{ Exception -> 0x012d }
        r10.append(r6);	 Catch:{ Exception -> 0x012d }
        r5 = "delta";	 Catch:{ Exception -> 0x012d }
        r10.append(r5);	 Catch:{ Exception -> 0x012d }
        r10.append(r8);	 Catch:{ Exception -> 0x012d }
        r5 = r10.toString();	 Catch:{ Exception -> 0x012d }
        io.agora.rtc.internal.Logging.e(r0, r5);	 Catch:{ Exception -> 0x012d }
        r12 = 4602678819172646912; // 0x3fe0000000000000 float:0.0 double:0.5;
        r5 = 12;
        if (r15 != r3) goto L_0x00d9;
    L_0x00ac:
        if (r7 >= r5) goto L_0x00b4;
    L_0x00ae:
        r2 = r4 - r7;
        if (r2 >= r11) goto L_0x00bc;
    L_0x00b2:
        r2 = 1;
        goto L_0x00bc;
    L_0x00b4:
        r4 = (double) r4;
        java.lang.Double.isNaN(r4);
        r4 = r4 * r8;
        r4 = r4 + r12;
        r2 = (int) r4;
    L_0x00bc:
        if (r2 >= r11) goto L_0x00bf;
    L_0x00be:
        r2 = 1;
    L_0x00bf:
        r4 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x012d }
        r4.<init>();	 Catch:{ Exception -> 0x012d }
        r5 = "[Java AudioDevice] set voice call vol = ";	 Catch:{ Exception -> 0x012d }
        r4.append(r5);	 Catch:{ Exception -> 0x012d }
        r4.append(r2);	 Catch:{ Exception -> 0x012d }
        r4 = r4.toString();	 Catch:{ Exception -> 0x012d }
        io.agora.rtc.internal.Logging.d(r4);	 Catch:{ Exception -> 0x012d }
        r4 = r14._audioManager;	 Catch:{ Exception -> 0x012d }
        r4.setStreamVolume(r1, r2, r1);	 Catch:{ Exception -> 0x012d }
        goto L_0x0106;
    L_0x00d9:
        if (r15 != 0) goto L_0x0106;
    L_0x00db:
        if (r7 >= r5) goto L_0x00e3;
    L_0x00dd:
        r4 = r6 + r7;
        if (r4 >= r2) goto L_0x00ea;
    L_0x00e1:
        r2 = r4;
        goto L_0x00ea;
    L_0x00e3:
        r4 = (double) r6;
        java.lang.Double.isNaN(r4);
        r4 = r4 / r8;
        r4 = r4 + r12;
        r2 = (int) r4;
    L_0x00ea:
        if (r2 >= r11) goto L_0x00ed;
    L_0x00ec:
        r2 = 1;
    L_0x00ed:
        r4 = r14._audioManager;	 Catch:{ Exception -> 0x012d }
        r4.setStreamVolume(r3, r2, r1);	 Catch:{ Exception -> 0x012d }
        r4 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x012d }
        r4.<init>();	 Catch:{ Exception -> 0x012d }
        r5 = "[Java AudioDevice] set music vol = ";	 Catch:{ Exception -> 0x012d }
        r4.append(r5);	 Catch:{ Exception -> 0x012d }
        r4.append(r2);	 Catch:{ Exception -> 0x012d }
        r2 = r4.toString();	 Catch:{ Exception -> 0x012d }
        io.agora.rtc.internal.Logging.d(r2);	 Catch:{ Exception -> 0x012d }
    L_0x0106:
        if (r15 == 0) goto L_0x0127;	 Catch:{ Exception -> 0x012d }
    L_0x0108:
        if (r15 == r11) goto L_0x0121;	 Catch:{ Exception -> 0x012d }
    L_0x010a:
        r2 = 2;	 Catch:{ Exception -> 0x012d }
        if (r15 == r2) goto L_0x011b;	 Catch:{ Exception -> 0x012d }
    L_0x010d:
        if (r15 == r3) goto L_0x0115;	 Catch:{ Exception -> 0x012d }
    L_0x010f:
        r15 = r14._audioManager;	 Catch:{ Exception -> 0x012d }
        r15.setMode(r1);	 Catch:{ Exception -> 0x012d }
        goto L_0x0132;	 Catch:{ Exception -> 0x012d }
    L_0x0115:
        r15 = r14._audioManager;	 Catch:{ Exception -> 0x012d }
        r15.setMode(r3);	 Catch:{ Exception -> 0x012d }
        goto L_0x0132;	 Catch:{ Exception -> 0x012d }
    L_0x011b:
        r15 = r14._audioManager;	 Catch:{ Exception -> 0x012d }
        r15.setMode(r2);	 Catch:{ Exception -> 0x012d }
        goto L_0x0132;	 Catch:{ Exception -> 0x012d }
    L_0x0121:
        r15 = r14._audioManager;	 Catch:{ Exception -> 0x012d }
        r15.setMode(r11);	 Catch:{ Exception -> 0x012d }
        goto L_0x0132;	 Catch:{ Exception -> 0x012d }
    L_0x0127:
        r15 = r14._audioManager;	 Catch:{ Exception -> 0x012d }
        r15.setMode(r1);	 Catch:{ Exception -> 0x012d }
        goto L_0x0132;
    L_0x012d:
        r15 = "set audio mode failed! ";
        io.agora.rtc.internal.Logging.e(r0, r15);
    L_0x0132:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.audio.AudioDevice.SetAudioMode(int):int");
    }

    private int GetAudioMode() {
        if (this._audioManager == null) {
            Context context = this._context;
            if (context != null) {
                this._audioManager = (AudioManager) context.getSystemService("audio");
            }
        }
        AudioManager audioManager = this._audioManager;
        if (audioManager != null) {
            return audioManager.getMode();
        }
        Logging.e("AudioDevice Java", "Could not change audio routing - no audio manager");
        return -1;
    }

    private int GetNativeSampleRate() {
        if (this._audioManager == null) {
            Context context = this._context;
            if (context != null) {
                this._audioManager = (AudioManager) context.getSystemService("audio");
            }
        }
        AudioManager audioManager = this._audioManager;
        int i = 44100;
        if (audioManager == null) {
            Logging.w("AudioDevice Java", "Could not set audio mode - no audio manager");
            return 44100;
        }
        if (VERSION.SDK_INT >= 17) {
            String property = audioManager.getProperty("android.media.property.OUTPUT_SAMPLE_RATE");
            if (property != null) {
                i = Integer.parseInt(property);
            }
        }
        return i;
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
        return context != null ? HardwareEarbackController.getInstance(context).isHardwareEarbackSupported() : false;
    }

    private int enableHardwareEarback(boolean z) {
        StringBuilder stringBuilder = new StringBuilder();
        String str = "enableHardwareEarback ";
        stringBuilder.append(str);
        stringBuilder.append(z);
        String str2 = "AudioDevice Java";
        Logging.i(str2, stringBuilder.toString());
        int enableHardwareEarback = HardwareEarbackController.getInstance(this._context).enableHardwareEarback(z);
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append(str);
        stringBuilder2.append(z);
        stringBuilder2.append(" ret ");
        stringBuilder2.append(enableHardwareEarback);
        Logging.i(str2, stringBuilder2.toString());
        return enableHardwareEarback;
    }

    private int setHardwareEarbackVolume(int i) {
        Context context = this._context;
        return context != null ? HardwareEarbackController.getInstance(context).setHardwareEarbackVolume(i) : -1;
    }
}

package com.tencent.liteav.audio.impl.Play;

import android.content.Context;
import com.tencent.liteav.audio.TXEAudioDef;
import com.tencent.liteav.audio.c;
import com.tencent.liteav.basic.g.a;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.ugc.TXRecordCommon;
import java.lang.ref.WeakReference;

/* compiled from: TXCAudioSysPlayController.java */
/* loaded from: classes3.dex */
public class b extends TXCAudioBasePlayController {

    /* renamed from: a  reason: collision with root package name */
    public static final String f708a = "AudioCenter:" + b.class.getSimpleName();

    /* renamed from: b  reason: collision with root package name */
    private a f709b;
    private a c;

    public b(Context context) {
        super(context);
    }

    protected void finalize() {
        long j = this.mJitterBuffer;
        if (j != 0) {
            nativeDestoryJitterBuffer(j);
            this.mJitterBuffer = 0L;
        }
    }

    public static void a(Context context, int i) {
        d.a().a(context, i);
    }

    @Override // com.tencent.liteav.audio.impl.Play.TXCAudioBasePlayController
    public long getCacheDuration() {
        return this.mIsHWAcceleration ? this.f709b.a() + nativeGetCacheDuration(this.mJitterBuffer) : nativeGetCacheDuration(this.mJitterBuffer);
    }

    @Override // com.tencent.liteav.audio.impl.Play.TXCAudioBasePlayController
    public int startPlay() {
        TXCLog.i(f708a, "start play audio!");
        if (!this.mIsPlaying) {
            if (this.mIsHWAcceleration) {
                this.f709b = new a();
                this.f709b.a(new WeakReference<>(this));
            }
            this.mIsPlaying = true;
            TXCLog.i(f708a, "finish start play audio!");
            return TXEAudioDef.TXE_AUDIO_PLAY_ERR_OK;
        }
        TXCLog.e(f708a, "repeat start play audio, ignore it!");
        return TXEAudioDef.TXE_AUDIO_PLAY_ERR_REPEAT_OPTION;
    }

    @Override // com.tencent.liteav.audio.impl.Play.TXCAudioBasePlayController
    public int stopPlay() {
        TXCLog.i(f708a, "stop play audio!");
        if (this.mIsPlaying) {
            super.stopPlay();
            long j = this.mJitterBuffer;
            if (j != 0) {
                nativeDestoryJitterBuffer(j);
                this.mJitterBuffer = 0L;
            }
            if (TXCAudioBasePlayController.nativeIsTracksEmpty()) {
                d.a().c();
            }
            a aVar = this.f709b;
            if (aVar != null) {
                aVar.b();
                this.f709b = null;
            }
            this.c = null;
            TXCLog.i(f708a, "finish stop play audio!");
            return TXEAudioDef.TXE_AUDIO_PLAY_ERR_OK;
        }
        TXCLog.e(f708a, "repeat stop play audio, ignore it!");
        return TXEAudioDef.TXE_AUDIO_PLAY_ERR_REPEAT_OPTION;
    }

    @Override // com.tencent.liteav.audio.impl.Play.TXCAudioBasePlayController
    public int playData(a aVar) {
        if (this.mIsHWAcceleration) {
            return b(aVar);
        }
        return a(aVar);
    }

    private int a(a aVar) {
        if (aVar == null) {
            return TXEAudioDef.TXE_AUDIO_COMMON_ERR_INVALID_PARAMS;
        }
        int i = com.tencent.liteav.basic.a.a.k;
        int i2 = aVar.packetType;
        if (i != i2 && com.tencent.liteav.basic.a.a.l != i2 && com.tencent.liteav.basic.a.a.m != i2) {
            String str = f708a;
            TXCLog.e(str, "soft dec, not support audio type , packet type : " + aVar.packetType);
            int i3 = TXEAudioDef.TXE_AUDIO_PLAY_ERR_AUDIO_TYPE_NOT_SUPPORT;
            onPlayError(i3, "解码器不支持当前音频格式，包类型:" + aVar.packetType);
            return TXEAudioDef.TXE_AUDIO_PLAY_ERR_AUDIO_TYPE_NOT_SUPPORT;
        } else if (!this.mIsPlaying) {
            onPlayError(TXEAudioDef.TXE_AUDIO_PLAY_ERR_INVALID_STATE, "播放器还没有启动");
            TXCLog.w(f708a, "sotf dec, invalid state. player not started yet!");
            return TXEAudioDef.TXE_AUDIO_PLAY_ERR_INVALID_STATE;
        } else {
            if (this.mJitterBuffer == 0) {
                this.mJitterBuffer = nativeCreateJitterBuffer(false, this);
                long j = this.mJitterBuffer;
                if (j != 0) {
                    nativeSetSmoothMode(j, this.mSmoothMode);
                    nativeSetSmoothAdjust(this.mJitterBuffer, com.tencent.liteav.basic.f.b.a().a("Audio", "SmoothAdjust"));
                    nativeSetCacheTime(this.mJitterBuffer, this.mCacheTime);
                    nativeSetMute(this.mJitterBuffer, this.mIsMute);
                    nativeEnableRealTimePlay(this.mJitterBuffer, this.mIsRealTimePlay);
                    nativeEnableAutoAdjustCache(this.mJitterBuffer, this.mIsAutoAdjustCache);
                    nativeSetAutoAdjustMaxCache(this.mJitterBuffer, this.mAutoAdjustMaxCache);
                    nativeSetAutoAdjustMinCache(this.mJitterBuffer, this.mAutoAdjustMinCache);
                    nativeSetSmoothSpeed(this.mJitterBuffer, com.tencent.liteav.basic.f.b.a().b("Audio", "SmoothSpeed"));
                    nativeSetJitterCycle(this.mJitterBuffer, com.tencent.liteav.basic.f.b.a().a("Audio", "LIVE_JitterCycle"));
                    nativeSetRealtimeJitterCycle(this.mJitterBuffer, com.tencent.liteav.basic.f.b.a().a("Audio", "RTC_JitterCycle"));
                    nativeSetLoadingThreshold(this.mJitterBuffer, com.tencent.liteav.basic.f.b.a().a("Audio", "LoadingThreshold"));
                    nativeSetRTCPlayHungryTimeThreshold(this.mJitterBuffer, (int) com.tencent.liteav.basic.f.b.a().a("Audio", "RtcPlayHungryTimeThreshold"));
                } else {
                    TXCLog.e(f708a, "soft dec, create jitterbuffer failed!!");
                }
                String str2 = f708a;
                TXCLog.e(str2, "soft dec, create jitterbuffer with id " + this.mJitterBuffer);
            }
            if (com.tencent.liteav.basic.a.a.k == aVar.packetType) {
                String str3 = f708a;
                TXCLog.i(str3, "soft dec, recv aac seq " + com.tencent.liteav.audio.impl.b.a(aVar.audioData));
            }
            long j2 = this.mJitterBuffer;
            if (j2 != 0) {
                nativeAddData(j2, aVar.audioData, aVar.packetType, aVar.timestamp);
                int i4 = com.tencent.liteav.basic.a.a.k;
                int i5 = aVar.packetType;
                if (i4 == i5) {
                    this.c = new a();
                    this.c.sampleRate = nativeGetSamplerate(this.mJitterBuffer);
                    this.c.channelsPerSample = nativeGetChannel(this.mJitterBuffer);
                    a aVar2 = this.c;
                    aVar2.bitsPerChannel = com.tencent.liteav.audio.b.c;
                    aVar2.packetType = com.tencent.liteav.basic.a.a.k;
                    a aVar3 = new a();
                    aVar3.sampleRate = TXRecordCommon.AUDIO_SAMPLERATE_48000;
                    aVar3.channelsPerSample = 2;
                    aVar3.bitsPerChannel = 16;
                    aVar3.packetType = com.tencent.liteav.basic.a.a.k;
                    onPlayAudioInfoChanged(this.c, aVar3);
                } else if (com.tencent.liteav.basic.a.a.m == i5 && this.c == null) {
                    this.c = new a();
                    this.c.sampleRate = nativeGetSamplerate(this.mJitterBuffer);
                    this.c.channelsPerSample = nativeGetChannel(this.mJitterBuffer);
                    a aVar4 = this.c;
                    aVar4.bitsPerChannel = com.tencent.liteav.audio.b.c;
                    aVar4.packetType = com.tencent.liteav.basic.a.a.k;
                    a aVar5 = new a();
                    aVar5.sampleRate = TXRecordCommon.AUDIO_SAMPLERATE_48000;
                    aVar5.channelsPerSample = 2;
                    aVar5.bitsPerChannel = 16;
                    aVar5.packetType = com.tencent.liteav.basic.a.a.k;
                    onPlayAudioInfoChanged(this.c, aVar5);
                }
                return TXEAudioDef.TXE_AUDIO_PLAY_ERR_OK;
            }
            onPlayError(TXEAudioDef.TXE_AUDIO_PLAY_ERR_NOT_CREATE_JIT, "jitterbuf 还未创建");
            TXCLog.e(f708a, "soft dec, jitterbuffer not created yet!!");
            return TXEAudioDef.TXE_AUDIO_PLAY_ERR_NOT_CREATE_JIT;
        }
    }

    private int b(a aVar) {
        if (aVar == null) {
            return TXEAudioDef.TXE_AUDIO_COMMON_ERR_INVALID_PARAMS;
        }
        int i = com.tencent.liteav.basic.a.a.k;
        int i2 = aVar.packetType;
        if (i != i2 && com.tencent.liteav.basic.a.a.l != i2 && com.tencent.liteav.basic.a.a.m != i2) {
            String str = f708a;
            TXCLog.e(str, "hw dec, not support audio type , packet type : " + aVar.packetType);
            int i3 = TXEAudioDef.TXE_AUDIO_PLAY_ERR_AUDIO_TYPE_NOT_SUPPORT;
            onPlayError(i3, "解码器不支持当前音频格式，包类型:" + aVar.packetType);
            return TXEAudioDef.TXE_AUDIO_PLAY_ERR_AUDIO_TYPE_NOT_SUPPORT;
        } else if (!this.mIsPlaying) {
            onPlayError(TXEAudioDef.TXE_AUDIO_PLAY_ERR_INVALID_STATE, "播放器还没有启动");
            TXCLog.w(f708a, "hw dec, invalid state. player not started yet!");
            return TXEAudioDef.TXE_AUDIO_PLAY_ERR_INVALID_STATE;
        } else {
            if (this.mJitterBuffer == 0) {
                this.mJitterBuffer = nativeCreateJitterBuffer(true, this);
                long j = this.mJitterBuffer;
                if (j != 0) {
                    nativeSetSmoothMode(j, this.mSmoothMode);
                    nativeSetSmoothAdjust(this.mJitterBuffer, com.tencent.liteav.basic.f.b.a().a("Audio", "SmoothAdjust"));
                    nativeSetCacheTime(this.mJitterBuffer, this.mCacheTime);
                    nativeSetMute(this.mJitterBuffer, this.mIsMute);
                    nativeEnableRealTimePlay(this.mJitterBuffer, this.mIsRealTimePlay);
                    nativeEnableAutoAdjustCache(this.mJitterBuffer, this.mIsAutoAdjustCache);
                    nativeSetAutoAdjustMaxCache(this.mJitterBuffer, this.mAutoAdjustMaxCache);
                    nativeSetAutoAdjustMinCache(this.mJitterBuffer, this.mAutoAdjustMinCache);
                    nativeSetSmoothSpeed(this.mJitterBuffer, com.tencent.liteav.basic.f.b.a().b("Audio", "SmoothSpeed"));
                    nativeSetJitterCycle(this.mJitterBuffer, com.tencent.liteav.basic.f.b.a().a("Audio", "LIVE_JitterCycle"));
                    nativeSetRealtimeJitterCycle(this.mJitterBuffer, com.tencent.liteav.basic.f.b.a().a("Audio", "RTC_JitterCycle"));
                    nativeSetLoadingThreshold(this.mJitterBuffer, com.tencent.liteav.basic.f.b.a().a("Audio", "LoadingThreshold"));
                    nativeSetRTCPlayHungryTimeThreshold(this.mJitterBuffer, (int) com.tencent.liteav.basic.f.b.a().a("Audio", "RtcPlayHungryTimeThreshold"));
                } else {
                    TXCLog.e(f708a, "hw dec, create jitterbuffer failed!!");
                }
                String str2 = f708a;
                TXCLog.e(str2, "hw dec, create jitterbuffer with id " + this.mJitterBuffer);
            }
            if (com.tencent.liteav.basic.a.a.k == aVar.packetType) {
                String str3 = f708a;
                TXCLog.i(str3, "soft dec, recv aac seq " + com.tencent.liteav.audio.impl.b.a(aVar.audioData));
            }
            a aVar2 = this.f709b;
            if (aVar2 != null) {
                aVar2.a(aVar);
            }
            return TXEAudioDef.TXE_AUDIO_PLAY_ERR_OK;
        }
    }

    @Override // com.tencent.liteav.audio.impl.Play.TXCAudioBasePlayController, com.tencent.liteav.audio.c
    public void onPlayAudioInfoChanged(a aVar, a aVar2) {
        if (this.c == null) {
            this.c = aVar;
        }
        c cVar = this.mListener;
        if (cVar != null) {
            cVar.onPlayAudioInfoChanged(aVar, aVar2);
        }
        if (!TXCAudioBasePlayController.nativeIsTracksEmpty()) {
            d.a().b();
        }
    }

    @Override // com.tencent.liteav.audio.impl.Play.TXCAudioBasePlayController, com.tencent.liteav.audio.c
    public void onPlayPcmData(byte[] bArr, long j) {
        super.onPlayPcmData(bArr, j);
        long j2 = this.mJitterBuffer;
        if (j2 != 0 && this.mIsHWAcceleration) {
            nativeAddData(j2, bArr, com.tencent.liteav.basic.a.a.n, j);
        }
    }
}

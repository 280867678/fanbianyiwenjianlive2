package com.tencent.liteav.audio.impl.Play;

import android.content.Context;
import com.tencent.liteav.audio.TXEAudioDef;
import com.tencent.liteav.audio.impl.TXCTraeJNI;
import com.tencent.liteav.basic.f.b;
import com.tencent.liteav.basic.g.a;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.ugc.TXRecordCommon;

/* compiled from: TXCAudioTraePlayController.java */
/* loaded from: classes3.dex */
public class c extends TXCAudioBasePlayController implements com.tencent.liteav.audio.c {

    /* renamed from: a  reason: collision with root package name */
    private static final String f710a = "AudioCenter:" + c.class.getSimpleName();

    /* renamed from: b  reason: collision with root package name */
    private a f711b;

    public c(Context context) {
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
        TXCTraeJNI.setContext(context);
        TXCTraeJNI.nativeSetAudioMode(i);
    }

    @Override // com.tencent.liteav.audio.impl.Play.TXCAudioBasePlayController
    public int startPlay() {
        TXCLog.i(f710a, "start play audio!");
        if (!this.mIsPlaying) {
            super.startPlay();
            TXCLog.i(f710a, "finish start play audio!");
            return TXEAudioDef.TXE_AUDIO_PLAY_ERR_OK;
        }
        TXCLog.e(f710a, "repeat start play audio, ignore it!");
        return TXEAudioDef.TXE_AUDIO_PLAY_ERR_REPEAT_OPTION;
    }

    @Override // com.tencent.liteav.audio.impl.Play.TXCAudioBasePlayController
    public int stopPlay() {
        TXCLog.i(f710a, "stop play audio!");
        if (this.mIsPlaying) {
            super.stopPlay();
            long j = this.mJitterBuffer;
            if (j != 0) {
                nativeDestoryJitterBuffer(j);
                this.mJitterBuffer = 0L;
            }
            TXCTraeJNI.traeStopPlay();
            this.f711b = null;
            TXCLog.i(f710a, "finish stop play audio!");
            return TXEAudioDef.TXE_AUDIO_PLAY_ERR_OK;
        }
        TXCLog.e(f710a, "repeat stop play audio, ignore it!");
        return TXEAudioDef.TXE_AUDIO_PLAY_ERR_REPEAT_OPTION;
    }

    @Override // com.tencent.liteav.audio.impl.Play.TXCAudioBasePlayController
    public int playData(a aVar) {
        if (aVar == null) {
            return TXEAudioDef.TXE_AUDIO_COMMON_ERR_INVALID_PARAMS;
        }
        int i = com.tencent.liteav.basic.a.a.k;
        int i2 = aVar.packetType;
        if (i == i2 || com.tencent.liteav.basic.a.a.l == i2 || com.tencent.liteav.basic.a.a.m == i2) {
            if (com.tencent.liteav.basic.a.a.k == aVar.packetType) {
                String str = f710a;
                TXCLog.i(str, "soft dec, recv aac seq " + aVar.audioData);
            }
            if (!this.mIsPlaying) {
                onPlayError(TXEAudioDef.TXE_AUDIO_PLAY_ERR_INVALID_STATE, "播放器还没有启动");
                TXCLog.w(f710a, "sotf dec, invalid state. player not started yet!");
                return TXEAudioDef.TXE_AUDIO_PLAY_ERR_INVALID_STATE;
            }
            if (this.mJitterBuffer == 0) {
                this.mJitterBuffer = nativeCreateJitterBuffer(false, this);
                long j = this.mJitterBuffer;
                if (j != 0) {
                    nativeSetSmoothMode(j, this.mSmoothMode);
                    nativeSetSmoothAdjust(this.mJitterBuffer, b.a().a("Audio", "SmoothAdjust"));
                    nativeSetCacheTime(this.mJitterBuffer, this.mCacheTime);
                    nativeSetMute(this.mJitterBuffer, this.mIsMute);
                    nativeEnableRealTimePlay(this.mJitterBuffer, this.mIsRealTimePlay);
                    nativeEnableAutoAdjustCache(this.mJitterBuffer, this.mIsAutoAdjustCache);
                    nativeSetAutoAdjustMaxCache(this.mJitterBuffer, this.mAutoAdjustMaxCache);
                    nativeSetAutoAdjustMinCache(this.mJitterBuffer, this.mAutoAdjustMinCache);
                    nativeSetSmoothSpeed(this.mJitterBuffer, b.a().b("Audio", "SmoothSpeed"));
                    nativeSetJitterCycle(this.mJitterBuffer, b.a().a("Audio", "LIVE_JitterCycle"));
                    nativeSetRealtimeJitterCycle(this.mJitterBuffer, b.a().a("Audio", "RTC_JitterCycle"));
                    nativeSetLoadingThreshold(this.mJitterBuffer, b.a().a("Audio", "LoadingThreshold"));
                    nativeSetRTCPlayHungryTimeThreshold(this.mJitterBuffer, (int) b.a().a("Audio", "RtcPlayHungryTimeThreshold"));
                } else {
                    TXCLog.e(f710a, "soft dec, create jitterbuffer failed!!");
                }
                String str2 = f710a;
                TXCLog.e(str2, "soft dec, create jitterbuffer with id " + this.mJitterBuffer);
            }
            long j2 = this.mJitterBuffer;
            if (j2 != 0) {
                nativeAddData(j2, aVar.audioData, aVar.packetType, aVar.timestamp);
                int i3 = com.tencent.liteav.basic.a.a.k;
                int i4 = aVar.packetType;
                if (i3 == i4) {
                    this.f711b = new a();
                    this.f711b.sampleRate = nativeGetSamplerate(this.mJitterBuffer);
                    this.f711b.channelsPerSample = nativeGetChannel(this.mJitterBuffer);
                    a aVar2 = this.f711b;
                    aVar2.bitsPerChannel = com.tencent.liteav.audio.b.c;
                    aVar2.packetType = com.tencent.liteav.basic.a.a.k;
                    a aVar3 = new a();
                    aVar3.sampleRate = TXRecordCommon.AUDIO_SAMPLERATE_48000;
                    aVar3.channelsPerSample = 2;
                    aVar3.bitsPerChannel = 16;
                    aVar3.packetType = com.tencent.liteav.basic.a.a.k;
                    onPlayAudioInfoChanged(this.f711b, aVar3);
                } else if (com.tencent.liteav.basic.a.a.m == i4 && this.f711b == null) {
                    this.f711b = new a();
                    this.f711b.sampleRate = nativeGetSamplerate(this.mJitterBuffer);
                    this.f711b.channelsPerSample = nativeGetChannel(this.mJitterBuffer);
                    a aVar4 = this.f711b;
                    aVar4.bitsPerChannel = com.tencent.liteav.audio.b.c;
                    aVar4.packetType = com.tencent.liteav.basic.a.a.k;
                    a aVar5 = new a();
                    aVar5.sampleRate = TXRecordCommon.AUDIO_SAMPLERATE_48000;
                    aVar5.channelsPerSample = 2;
                    aVar5.bitsPerChannel = 16;
                    aVar5.packetType = com.tencent.liteav.basic.a.a.k;
                    onPlayAudioInfoChanged(this.f711b, aVar5);
                }
                return TXEAudioDef.TXE_AUDIO_PLAY_ERR_OK;
            }
            onPlayError(TXEAudioDef.TXE_AUDIO_PLAY_ERR_NOT_CREATE_JIT, "jitterbuf 还未创建");
            TXCLog.e(f710a, "soft dec, jitterbuffer not created yet!!");
            return TXEAudioDef.TXE_AUDIO_PLAY_ERR_NOT_CREATE_JIT;
        }
        String str3 = f710a;
        TXCLog.e(str3, "soft dec, not support audio type , packet type : " + aVar.packetType);
        int i5 = TXEAudioDef.TXE_AUDIO_PLAY_ERR_AUDIO_TYPE_NOT_SUPPORT;
        onPlayError(i5, "解码器不支持当前音频格式，包类型:" + aVar.packetType);
        return TXEAudioDef.TXE_AUDIO_PLAY_ERR_AUDIO_TYPE_NOT_SUPPORT;
    }

    @Override // com.tencent.liteav.audio.impl.Play.TXCAudioBasePlayController, com.tencent.liteav.audio.c
    public void onPlayAudioInfoChanged(a aVar, a aVar2) {
        if (this.f711b == null) {
            this.f711b = aVar;
        }
        com.tencent.liteav.audio.c cVar = this.mListener;
        if (cVar != null) {
            cVar.onPlayAudioInfoChanged(aVar, aVar2);
        }
        TXCTraeJNI.traeStartPlay(this.mContext);
    }
}

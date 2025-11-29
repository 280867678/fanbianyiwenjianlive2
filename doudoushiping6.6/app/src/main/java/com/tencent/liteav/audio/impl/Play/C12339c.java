package com.tencent.liteav.audio.impl.Play;

import android.content.Context;
import com.tencent.liteav.audio.AbstractC12334c;
import com.tencent.liteav.audio.C12333b;
import com.tencent.liteav.audio.TXEAudioDef;
import com.tencent.liteav.audio.impl.TXCTraeJNI;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.p359a.C12398a;
import com.tencent.liteav.basic.p364f.C12451b;
import com.tencent.liteav.basic.p365g.C12454a;
import com.tencent.ugc.TXRecordCommon;

/* renamed from: com.tencent.liteav.audio.impl.Play.c */
/* loaded from: classes5.dex */
public class C12339c extends TXCAudioBasePlayController implements AbstractC12334c {

    /* renamed from: a */
    private static final String f42065a = "AudioCenter:" + C12339c.class.getSimpleName();

    /* renamed from: b */
    private C12454a f42066b;

    public C12339c(Context context) {
        super(context);
    }

    protected void finalize() {
        if (this.mJitterBuffer != 0) {
            nativeDestoryJitterBuffer(this.mJitterBuffer);
            this.mJitterBuffer = 0L;
        }
    }

    /* renamed from: a */
    public static void m30428a(Context context, int i) {
        TXCTraeJNI.setContext(context);
        TXCTraeJNI.nativeSetAudioMode(i);
    }

    @Override // com.tencent.liteav.audio.impl.Play.TXCAudioBasePlayController
    public int startPlay() {
        TXCLog.m29915i(f42065a, "start play audio!");
        if (!this.mIsPlaying) {
            super.startPlay();
            TXCLog.m29915i(f42065a, "finish start play audio!");
            return TXEAudioDef.TXE_AUDIO_PLAY_ERR_OK;
        }
        TXCLog.m29916e(f42065a, "repeat start play audio, ignore it!");
        return TXEAudioDef.TXE_AUDIO_PLAY_ERR_REPEAT_OPTION;
    }

    @Override // com.tencent.liteav.audio.impl.Play.TXCAudioBasePlayController
    public int stopPlay() {
        TXCLog.m29915i(f42065a, "stop play audio!");
        if (this.mIsPlaying) {
            super.stopPlay();
            if (this.mJitterBuffer != 0) {
                nativeDestoryJitterBuffer(this.mJitterBuffer);
                this.mJitterBuffer = 0L;
            }
            TXCTraeJNI.traeStopPlay();
            this.f42066b = null;
            TXCLog.m29915i(f42065a, "finish stop play audio!");
            return TXEAudioDef.TXE_AUDIO_PLAY_ERR_OK;
        }
        TXCLog.m29916e(f42065a, "repeat stop play audio, ignore it!");
        return TXEAudioDef.TXE_AUDIO_PLAY_ERR_REPEAT_OPTION;
    }

    @Override // com.tencent.liteav.audio.impl.Play.TXCAudioBasePlayController
    public int playData(C12454a aVar) {
        if (aVar == null) {
            return TXEAudioDef.TXE_AUDIO_COMMON_ERR_INVALID_PARAMS;
        }
        if (C12398a.f42312k == aVar.packetType || C12398a.f42313l == aVar.packetType || C12398a.f42314m == aVar.packetType) {
            if (C12398a.f42312k == aVar.packetType) {
                String str = f42065a;
                TXCLog.m29915i(str, "soft dec, recv aac seq " + aVar.audioData);
            }
            if (!this.mIsPlaying) {
                onPlayError(TXEAudioDef.TXE_AUDIO_PLAY_ERR_INVALID_STATE, "播放器还没有启动");
                TXCLog.m29913w(f42065a, "sotf dec, invalid state. player not started yet!");
                return TXEAudioDef.TXE_AUDIO_PLAY_ERR_INVALID_STATE;
            }
            if (this.mJitterBuffer == 0) {
                this.mJitterBuffer = nativeCreateJitterBuffer(false, this);
                if (this.mJitterBuffer != 0) {
                    nativeSetSmoothMode(this.mJitterBuffer, this.mSmoothMode);
                    nativeSetSmoothAdjust(this.mJitterBuffer, C12451b.m29990a().m29981a("Audio", "SmoothAdjust"));
                    nativeSetCacheTime(this.mJitterBuffer, this.mCacheTime);
                    nativeSetMute(this.mJitterBuffer, this.mIsMute);
                    nativeEnableRealTimePlay(this.mJitterBuffer, this.mIsRealTimePlay);
                    nativeEnableAutoAdjustCache(this.mJitterBuffer, this.mIsAutoAdjustCache);
                    nativeSetAutoAdjustMaxCache(this.mJitterBuffer, this.mAutoAdjustMaxCache);
                    nativeSetAutoAdjustMinCache(this.mJitterBuffer, this.mAutoAdjustMinCache);
                    nativeSetSmoothSpeed(this.mJitterBuffer, C12451b.m29990a().m29974b("Audio", "SmoothSpeed"));
                    nativeSetJitterCycle(this.mJitterBuffer, C12451b.m29990a().m29981a("Audio", "LIVE_JitterCycle"));
                    nativeSetRealtimeJitterCycle(this.mJitterBuffer, C12451b.m29990a().m29981a("Audio", "RTC_JitterCycle"));
                    nativeSetLoadingThreshold(this.mJitterBuffer, C12451b.m29990a().m29981a("Audio", "LoadingThreshold"));
                    nativeSetRTCPlayHungryTimeThreshold(this.mJitterBuffer, (int) C12451b.m29990a().m29981a("Audio", "RtcPlayHungryTimeThreshold"));
                } else {
                    TXCLog.m29916e(f42065a, "soft dec, create jitterbuffer failed!!");
                }
                String str2 = f42065a;
                TXCLog.m29916e(str2, "soft dec, create jitterbuffer with id " + this.mJitterBuffer);
            }
            if (this.mJitterBuffer != 0) {
                nativeAddData(this.mJitterBuffer, aVar.audioData, aVar.packetType, aVar.timestamp);
                if (C12398a.f42312k == aVar.packetType) {
                    this.f42066b = new C12454a();
                    this.f42066b.sampleRate = nativeGetSamplerate(this.mJitterBuffer);
                    this.f42066b.channelsPerSample = nativeGetChannel(this.mJitterBuffer);
                    this.f42066b.bitsPerChannel = C12333b.f42032c;
                    this.f42066b.packetType = C12398a.f42312k;
                    C12454a aVar2 = new C12454a();
                    aVar2.sampleRate = TXRecordCommon.AUDIO_SAMPLERATE_48000;
                    aVar2.channelsPerSample = 2;
                    aVar2.bitsPerChannel = 16;
                    aVar2.packetType = C12398a.f42312k;
                    onPlayAudioInfoChanged(this.f42066b, aVar2);
                } else if (C12398a.f42314m == aVar.packetType && this.f42066b == null) {
                    this.f42066b = new C12454a();
                    this.f42066b.sampleRate = nativeGetSamplerate(this.mJitterBuffer);
                    this.f42066b.channelsPerSample = nativeGetChannel(this.mJitterBuffer);
                    this.f42066b.bitsPerChannel = C12333b.f42032c;
                    this.f42066b.packetType = C12398a.f42312k;
                    C12454a aVar3 = new C12454a();
                    aVar3.sampleRate = TXRecordCommon.AUDIO_SAMPLERATE_48000;
                    aVar3.channelsPerSample = 2;
                    aVar3.bitsPerChannel = 16;
                    aVar3.packetType = C12398a.f42312k;
                    onPlayAudioInfoChanged(this.f42066b, aVar3);
                }
                return TXEAudioDef.TXE_AUDIO_PLAY_ERR_OK;
            }
            onPlayError(TXEAudioDef.TXE_AUDIO_PLAY_ERR_NOT_CREATE_JIT, "jitterbuf 还未创建");
            TXCLog.m29916e(f42065a, "soft dec, jitterbuffer not created yet!!");
            return TXEAudioDef.TXE_AUDIO_PLAY_ERR_NOT_CREATE_JIT;
        }
        String str3 = f42065a;
        TXCLog.m29916e(str3, "soft dec, not support audio type , packet type : " + aVar.packetType);
        int i = TXEAudioDef.TXE_AUDIO_PLAY_ERR_AUDIO_TYPE_NOT_SUPPORT;
        onPlayError(i, "解码器不支持当前音频格式，包类型:" + aVar.packetType);
        return TXEAudioDef.TXE_AUDIO_PLAY_ERR_AUDIO_TYPE_NOT_SUPPORT;
    }

    @Override // com.tencent.liteav.audio.impl.Play.TXCAudioBasePlayController, com.tencent.liteav.audio.AbstractC12334c
    public void onPlayAudioInfoChanged(C12454a aVar, C12454a aVar2) {
        if (this.f42066b == null) {
            this.f42066b = aVar;
        }
        if (this.mListener != null) {
            this.mListener.onPlayAudioInfoChanged(aVar, aVar2);
        }
        TXCTraeJNI.traeStartPlay(this.mContext);
    }
}

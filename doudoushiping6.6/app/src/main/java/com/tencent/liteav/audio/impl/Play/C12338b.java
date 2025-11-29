package com.tencent.liteav.audio.impl.Play;

import android.content.Context;
import com.tencent.liteav.audio.C12333b;
import com.tencent.liteav.audio.TXEAudioDef;
import com.tencent.liteav.audio.impl.C12357b;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.p359a.C12398a;
import com.tencent.liteav.basic.p364f.C12451b;
import com.tencent.liteav.basic.p365g.C12454a;
import com.tencent.ugc.TXRecordCommon;
import java.lang.ref.WeakReference;

/* renamed from: com.tencent.liteav.audio.impl.Play.b */
/* loaded from: classes5.dex */
public class C12338b extends TXCAudioBasePlayController {

    /* renamed from: a */
    public static final String f42062a = "AudioCenter:" + C12338b.class.getSimpleName();

    /* renamed from: b */
    private RunnableC12337a f42063b;

    /* renamed from: c */
    private C12454a f42064c;

    public C12338b(Context context) {
        super(context);
    }

    protected void finalize() {
        if (this.mJitterBuffer != 0) {
            nativeDestoryJitterBuffer(this.mJitterBuffer);
            this.mJitterBuffer = 0L;
        }
    }

    /* renamed from: a */
    public static void m30431a(Context context, int i) {
        C12340d.m30427a().m30426a(context, i);
    }

    @Override // com.tencent.liteav.audio.impl.Play.TXCAudioBasePlayController
    public long getCacheDuration() {
        return this.mIsHWAcceleration ? this.f42063b.m30438a() + nativeGetCacheDuration(this.mJitterBuffer) : nativeGetCacheDuration(this.mJitterBuffer);
    }

    @Override // com.tencent.liteav.audio.impl.Play.TXCAudioBasePlayController
    public int startPlay() {
        TXCLog.m29915i(f42062a, "start play audio!");
        if (!this.mIsPlaying) {
            if (this.mIsHWAcceleration) {
                this.f42063b = new RunnableC12337a();
                this.f42063b.m30435a(new WeakReference<>(this));
            }
            this.mIsPlaying = true;
            TXCLog.m29915i(f42062a, "finish start play audio!");
            return TXEAudioDef.TXE_AUDIO_PLAY_ERR_OK;
        }
        TXCLog.m29916e(f42062a, "repeat start play audio, ignore it!");
        return TXEAudioDef.TXE_AUDIO_PLAY_ERR_REPEAT_OPTION;
    }

    @Override // com.tencent.liteav.audio.impl.Play.TXCAudioBasePlayController
    public int stopPlay() {
        TXCLog.m29915i(f42062a, "stop play audio!");
        if (this.mIsPlaying) {
            super.stopPlay();
            if (this.mJitterBuffer != 0) {
                nativeDestoryJitterBuffer(this.mJitterBuffer);
                this.mJitterBuffer = 0L;
            }
            if (nativeIsTracksEmpty()) {
                C12340d.m30427a().m30421c();
            }
            RunnableC12337a aVar = this.f42063b;
            if (aVar != null) {
                aVar.m30434b();
                this.f42063b = null;
            }
            this.f42064c = null;
            TXCLog.m29915i(f42062a, "finish stop play audio!");
            return TXEAudioDef.TXE_AUDIO_PLAY_ERR_OK;
        }
        TXCLog.m29916e(f42062a, "repeat stop play audio, ignore it!");
        return TXEAudioDef.TXE_AUDIO_PLAY_ERR_REPEAT_OPTION;
    }

    @Override // com.tencent.liteav.audio.impl.Play.TXCAudioBasePlayController
    public int playData(C12454a aVar) {
        if (this.mIsHWAcceleration) {
            return m30429b(aVar);
        }
        return m30430a(aVar);
    }

    /* renamed from: a */
    private int m30430a(C12454a aVar) {
        if (aVar == null) {
            return TXEAudioDef.TXE_AUDIO_COMMON_ERR_INVALID_PARAMS;
        }
        int i = TXEAudioDef.TXE_AUDIO_TYPE_INVALID;
        if (C12398a.f42312k == aVar.packetType || C12398a.f42313l == aVar.packetType) {
            int i2 = TXEAudioDef.TXE_AUDIO_TYPE_AAC;
        } else if (C12398a.f42314m == aVar.packetType) {
            int i3 = TXEAudioDef.TXE_AUDIO_TYPE_MP3;
        } else {
            String str = f42062a;
            TXCLog.m29916e(str, "soft dec, not support audio type , packet type : " + aVar.packetType);
            int i4 = TXEAudioDef.TXE_AUDIO_PLAY_ERR_AUDIO_TYPE_NOT_SUPPORT;
            onPlayError(i4, "解码器不支持当前音频格式，包类型:" + aVar.packetType);
            return TXEAudioDef.TXE_AUDIO_PLAY_ERR_AUDIO_TYPE_NOT_SUPPORT;
        }
        if (!this.mIsPlaying) {
            onPlayError(TXEAudioDef.TXE_AUDIO_PLAY_ERR_INVALID_STATE, "播放器还没有启动");
            TXCLog.m29913w(f42062a, "sotf dec, invalid state. player not started yet!");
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
                TXCLog.m29916e(f42062a, "soft dec, create jitterbuffer failed!!");
            }
            String str2 = f42062a;
            TXCLog.m29916e(str2, "soft dec, create jitterbuffer with id " + this.mJitterBuffer);
        }
        if (C12398a.f42312k == aVar.packetType) {
            String str3 = f42062a;
            TXCLog.m29915i(str3, "soft dec, recv aac seq " + C12357b.m30351a(aVar.audioData));
        }
        if (this.mJitterBuffer != 0) {
            nativeAddData(this.mJitterBuffer, aVar.audioData, aVar.packetType, aVar.timestamp);
            if (C12398a.f42312k == aVar.packetType) {
                this.f42064c = new C12454a();
                this.f42064c.sampleRate = nativeGetSamplerate(this.mJitterBuffer);
                this.f42064c.channelsPerSample = nativeGetChannel(this.mJitterBuffer);
                this.f42064c.bitsPerChannel = C12333b.f42032c;
                this.f42064c.packetType = C12398a.f42312k;
                C12454a aVar2 = new C12454a();
                aVar2.sampleRate = TXRecordCommon.AUDIO_SAMPLERATE_48000;
                aVar2.channelsPerSample = 2;
                aVar2.bitsPerChannel = 16;
                aVar2.packetType = C12398a.f42312k;
                onPlayAudioInfoChanged(this.f42064c, aVar2);
            } else if (C12398a.f42314m == aVar.packetType && this.f42064c == null) {
                this.f42064c = new C12454a();
                this.f42064c.sampleRate = nativeGetSamplerate(this.mJitterBuffer);
                this.f42064c.channelsPerSample = nativeGetChannel(this.mJitterBuffer);
                this.f42064c.bitsPerChannel = C12333b.f42032c;
                this.f42064c.packetType = C12398a.f42312k;
                C12454a aVar3 = new C12454a();
                aVar3.sampleRate = TXRecordCommon.AUDIO_SAMPLERATE_48000;
                aVar3.channelsPerSample = 2;
                aVar3.bitsPerChannel = 16;
                aVar3.packetType = C12398a.f42312k;
                onPlayAudioInfoChanged(this.f42064c, aVar3);
            }
            return TXEAudioDef.TXE_AUDIO_PLAY_ERR_OK;
        }
        onPlayError(TXEAudioDef.TXE_AUDIO_PLAY_ERR_NOT_CREATE_JIT, "jitterbuf 还未创建");
        TXCLog.m29916e(f42062a, "soft dec, jitterbuffer not created yet!!");
        return TXEAudioDef.TXE_AUDIO_PLAY_ERR_NOT_CREATE_JIT;
    }

    /* renamed from: b */
    private int m30429b(C12454a aVar) {
        if (aVar == null) {
            return TXEAudioDef.TXE_AUDIO_COMMON_ERR_INVALID_PARAMS;
        }
        int i = TXEAudioDef.TXE_AUDIO_TYPE_INVALID;
        if (C12398a.f42312k == aVar.packetType || C12398a.f42313l == aVar.packetType) {
            int i2 = TXEAudioDef.TXE_AUDIO_TYPE_AAC;
        } else if (C12398a.f42314m == aVar.packetType) {
            int i3 = TXEAudioDef.TXE_AUDIO_TYPE_MP3;
        } else {
            String str = f42062a;
            TXCLog.m29916e(str, "hw dec, not support audio type , packet type : " + aVar.packetType);
            int i4 = TXEAudioDef.TXE_AUDIO_PLAY_ERR_AUDIO_TYPE_NOT_SUPPORT;
            onPlayError(i4, "解码器不支持当前音频格式，包类型:" + aVar.packetType);
            return TXEAudioDef.TXE_AUDIO_PLAY_ERR_AUDIO_TYPE_NOT_SUPPORT;
        }
        if (!this.mIsPlaying) {
            onPlayError(TXEAudioDef.TXE_AUDIO_PLAY_ERR_INVALID_STATE, "播放器还没有启动");
            TXCLog.m29913w(f42062a, "hw dec, invalid state. player not started yet!");
            return TXEAudioDef.TXE_AUDIO_PLAY_ERR_INVALID_STATE;
        }
        if (this.mJitterBuffer == 0) {
            this.mJitterBuffer = nativeCreateJitterBuffer(true, this);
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
                TXCLog.m29916e(f42062a, "hw dec, create jitterbuffer failed!!");
            }
            String str2 = f42062a;
            TXCLog.m29916e(str2, "hw dec, create jitterbuffer with id " + this.mJitterBuffer);
        }
        if (C12398a.f42312k == aVar.packetType) {
            String str3 = f42062a;
            TXCLog.m29915i(str3, "soft dec, recv aac seq " + C12357b.m30351a(aVar.audioData));
        }
        RunnableC12337a aVar2 = this.f42063b;
        if (aVar2 != null) {
            aVar2.m30437a(aVar);
        }
        return TXEAudioDef.TXE_AUDIO_PLAY_ERR_OK;
    }

    @Override // com.tencent.liteav.audio.impl.Play.TXCAudioBasePlayController, com.tencent.liteav.audio.AbstractC12334c
    public void onPlayAudioInfoChanged(C12454a aVar, C12454a aVar2) {
        if (this.f42064c == null) {
            this.f42064c = aVar;
        }
        if (this.mListener != null) {
            this.mListener.onPlayAudioInfoChanged(aVar, aVar2);
        }
        if (!nativeIsTracksEmpty()) {
            C12340d.m30427a().m30423b();
        }
    }

    @Override // com.tencent.liteav.audio.impl.Play.TXCAudioBasePlayController, com.tencent.liteav.audio.AbstractC12334c
    public void onPlayPcmData(byte[] bArr, long j) {
        super.onPlayPcmData(bArr, j);
        if (this.mJitterBuffer != 0 && this.mIsHWAcceleration) {
            nativeAddData(this.mJitterBuffer, bArr, C12398a.f42315n, j);
        }
    }
}

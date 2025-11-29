package io.agora.rtc.audio;

import com.tencent.ugc.TXRecordCommon;

/* loaded from: classes5.dex */
public class AgoraAudioFrame {
    public byte[] pcm;
    public int type = 0;
    public int channels = 2;
    public int frequency = TXRecordCommon.AUDIO_SAMPLERATE_44100;
}

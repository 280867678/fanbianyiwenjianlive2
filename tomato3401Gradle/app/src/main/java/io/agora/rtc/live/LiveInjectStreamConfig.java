package io.agora.rtc.live;

import com.tencent.ugc.TXRecordCommon;

/* loaded from: classes4.dex */
public class LiveInjectStreamConfig {
    public int width = 0;
    public int height = 0;
    public int videoGop = 30;
    public int videoFramerate = 15;
    public int videoBitrate = 400;
    public AudioSampleRateType audioSampleRate = AudioSampleRateType.TYPE_44100;
    public int audioBitrate = 48;
    public int audioChannels = 1;

    /* loaded from: classes4.dex */
    public enum AudioSampleRateType {
        TYPE_32000(TXRecordCommon.AUDIO_SAMPLERATE_32000),
        TYPE_44100(TXRecordCommon.AUDIO_SAMPLERATE_44100),
        TYPE_48000(TXRecordCommon.AUDIO_SAMPLERATE_48000);
        
        private int value;

        AudioSampleRateType(int i) {
            this.value = i;
        }

        public static int getValue(AudioSampleRateType audioSampleRateType) {
            return audioSampleRateType.value;
        }
    }
}

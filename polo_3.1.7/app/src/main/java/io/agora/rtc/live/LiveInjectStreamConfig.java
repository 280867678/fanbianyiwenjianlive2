package io.agora.rtc.live;

import io.agora.rtc.audio.AudioManagerAndroid;

/* loaded from: classes2.dex */
public class LiveInjectStreamConfig {
    public int width = 0;
    public int height = 0;
    public int videoGop = 30;
    public int videoFramerate = 15;
    public int videoBitrate = 400;
    public AudioSampleRateType audioSampleRate = AudioSampleRateType.TYPE_44100;
    public int audioBitrate = 48;
    public int audioChannels = 1;

    /* loaded from: classes2.dex */
    public enum AudioSampleRateType {
        TYPE_32000(32000),
        TYPE_44100(AudioManagerAndroid.DEFAULT_SAMPLING_RATE),
        TYPE_48000(48000);
        
        public int value;

        AudioSampleRateType(int i2) {
            this.value = i2;
        }

        public static int getValue(AudioSampleRateType audioSampleRateType) {
            return audioSampleRateType.value;
        }
    }
}

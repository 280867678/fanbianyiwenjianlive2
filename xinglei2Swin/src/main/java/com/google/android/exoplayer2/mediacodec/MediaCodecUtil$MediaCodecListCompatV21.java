package com.google.android.exoplayer2.mediacodec;

import android.annotation.TargetApi;
import android.media.MediaCodecInfo;
import android.media.MediaCodecInfo.CodecCapabilities;
import android.media.MediaCodecList;
import com.google.android.exoplayer2.mediacodec.MediaCodecUtil.MediaCodecListCompat;

@TargetApi(21)
final class MediaCodecUtil$MediaCodecListCompatV21 implements MediaCodecListCompat {
    private final int codecKind;
    private MediaCodecInfo[] mediaCodecInfos;

    public boolean secureDecodersExplicit() {
        return true;
    }

    public MediaCodecUtil$MediaCodecListCompatV21(boolean z) {
        this.codecKind = z;
    }

    public int getCodecCount() {
        ensureMediaCodecInfosInitialized();
        return this.mediaCodecInfos.length;
    }

    public MediaCodecInfo getCodecInfoAt(int i) {
        ensureMediaCodecInfosInitialized();
        return this.mediaCodecInfos[i];
    }

    public boolean isSecurePlaybackSupported(String str, CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("secure-playback");
    }

    private void ensureMediaCodecInfosInitialized() {
        if (this.mediaCodecInfos == null) {
            this.mediaCodecInfos = new MediaCodecList(this.codecKind).getCodecInfos();
        }
    }
}

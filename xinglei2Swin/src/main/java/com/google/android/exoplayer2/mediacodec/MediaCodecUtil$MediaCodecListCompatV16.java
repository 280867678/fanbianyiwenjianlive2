package com.google.android.exoplayer2.mediacodec;

import android.media.MediaCodecInfo;
import android.media.MediaCodecInfo.CodecCapabilities;
import android.media.MediaCodecList;
import com.google.android.exoplayer2.mediacodec.MediaCodecUtil.MediaCodecListCompat;

final class MediaCodecUtil$MediaCodecListCompatV16 implements MediaCodecListCompat {
    public boolean secureDecodersExplicit() {
        return false;
    }

    private MediaCodecUtil$MediaCodecListCompatV16() {
    }

    public int getCodecCount() {
        return MediaCodecList.getCodecCount();
    }

    public MediaCodecInfo getCodecInfoAt(int i) {
        return MediaCodecList.getCodecInfoAt(i);
    }

    public boolean isSecurePlaybackSupported(String str, CodecCapabilities codecCapabilities) {
        return "video/avc".equals(str);
    }
}

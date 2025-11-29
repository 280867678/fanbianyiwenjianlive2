package com.tomato.ijk.media.player.misc;

import android.text.TextUtils;
import com.alipay.sdk.util.i;
import com.google.android.exoplayer2.C;
import com.tomato.ijk.media.player.IjkMediaMeta.IjkStreamMeta;

public class IjkTrackInfo implements ITrackInfo {
    private IjkStreamMeta mStreamMeta;
    private int mTrackType = 0;

    public IjkTrackInfo(IjkStreamMeta ijkStreamMeta) {
        this.mStreamMeta = ijkStreamMeta;
    }

    public void setMediaMeta(IjkStreamMeta ijkStreamMeta) {
        this.mStreamMeta = ijkStreamMeta;
    }

    public IMediaFormat getFormat() {
        return new IjkMediaFormat(this.mStreamMeta);
    }

    public String getLanguage() {
        IjkStreamMeta ijkStreamMeta = this.mStreamMeta;
        if (ijkStreamMeta != null) {
            if (!TextUtils.isEmpty(ijkStreamMeta.mLanguage)) {
                return this.mStreamMeta.mLanguage;
            }
        }
        return C.LANGUAGE_UNDETERMINED;
    }

    public int getTrackType() {
        return this.mTrackType;
    }

    public void setTrackType(int i) {
        this.mTrackType = i;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(IjkTrackInfo.class.getSimpleName());
        stringBuilder.append('{');
        stringBuilder.append(getInfoInline());
        stringBuilder.append(i.d);
        return stringBuilder.toString();
    }

    public String getInfoInline() {
        StringBuilder stringBuilder = new StringBuilder(128);
        int i = this.mTrackType;
        String str = ", ";
        if (i == 1) {
            stringBuilder.append("VIDEO");
            stringBuilder.append(str);
            stringBuilder.append(this.mStreamMeta.getCodecShortNameInline());
            stringBuilder.append(str);
            stringBuilder.append(this.mStreamMeta.getBitrateInline());
            stringBuilder.append(str);
            stringBuilder.append(this.mStreamMeta.getResolutionInline());
        } else if (i == 2) {
            stringBuilder.append("AUDIO");
            stringBuilder.append(str);
            stringBuilder.append(this.mStreamMeta.getCodecShortNameInline());
            stringBuilder.append(str);
            stringBuilder.append(this.mStreamMeta.getBitrateInline());
            stringBuilder.append(str);
            stringBuilder.append(this.mStreamMeta.getSampleRateInline());
        } else if (i == 3) {
            stringBuilder.append("TIMEDTEXT");
            stringBuilder.append(str);
            stringBuilder.append(this.mStreamMeta.mLanguage);
        } else if (i != 4) {
            stringBuilder.append("UNKNOWN");
        } else {
            stringBuilder.append("SUBTITLE");
        }
        return stringBuilder.toString();
    }
}

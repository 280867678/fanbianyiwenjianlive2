package com.tomato.ijk.media.player.misc;

import android.annotation.TargetApi;
import android.media.MediaFormat;
import com.amazonaws.services.s3.internal.Constants;

public class AndroidMediaFormat implements IMediaFormat {
    private final MediaFormat mMediaFormat;

    public AndroidMediaFormat(MediaFormat mediaFormat) {
        this.mMediaFormat = mediaFormat;
    }

    @TargetApi(16)
    public int getInteger(String str) {
        MediaFormat mediaFormat = this.mMediaFormat;
        if (mediaFormat == null) {
            return null;
        }
        return mediaFormat.getInteger(str);
    }

    @TargetApi(16)
    public String getString(String str) {
        MediaFormat mediaFormat = this.mMediaFormat;
        if (mediaFormat == null) {
            return null;
        }
        return mediaFormat.getString(str);
    }

    @TargetApi(16)
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder(128);
        stringBuilder.append(AndroidMediaFormat.class.getName());
        stringBuilder.append('{');
        MediaFormat mediaFormat = this.mMediaFormat;
        if (mediaFormat != null) {
            stringBuilder.append(mediaFormat.toString());
        } else {
            stringBuilder.append(Constants.NULL_VERSION_ID);
        }
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}

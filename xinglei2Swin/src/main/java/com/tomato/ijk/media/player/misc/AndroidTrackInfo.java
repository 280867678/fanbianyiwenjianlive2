package com.tomato.ijk.media.player.misc;

import android.annotation.TargetApi;
import android.media.MediaFormat;
import android.media.MediaPlayer;
import android.media.MediaPlayer.TrackInfo;
import android.os.Build.VERSION;
import com.amazonaws.services.s3.internal.Constants;
import com.google.android.exoplayer2.C;

public class AndroidTrackInfo implements ITrackInfo {
    private final TrackInfo mTrackInfo;

    public static AndroidTrackInfo[] fromMediaPlayer(MediaPlayer mediaPlayer) {
        return VERSION.SDK_INT >= 16 ? fromTrackInfo(mediaPlayer.getTrackInfo()) : null;
    }

    private static AndroidTrackInfo[] fromTrackInfo(TrackInfo[] trackInfoArr) {
        if (trackInfoArr == null) {
            return null;
        }
        AndroidTrackInfo[] androidTrackInfoArr = new AndroidTrackInfo[trackInfoArr.length];
        for (int i = 0; i < trackInfoArr.length; i++) {
            androidTrackInfoArr[i] = new AndroidTrackInfo(trackInfoArr[i]);
        }
        return androidTrackInfoArr;
    }

    private AndroidTrackInfo(TrackInfo trackInfo) {
        this.mTrackInfo = trackInfo;
    }

    @TargetApi(19)
    public IMediaFormat getFormat() {
        TrackInfo trackInfo = this.mTrackInfo;
        if (trackInfo == null || VERSION.SDK_INT < 19) {
            return null;
        }
        MediaFormat format = trackInfo.getFormat();
        if (format == null) {
            return null;
        }
        return new AndroidMediaFormat(format);
    }

    @TargetApi(16)
    public String getLanguage() {
        TrackInfo trackInfo = this.mTrackInfo;
        if (trackInfo == null) {
            return C.LANGUAGE_UNDETERMINED;
        }
        return trackInfo.getLanguage();
    }

    @TargetApi(16)
    public int getTrackType() {
        TrackInfo trackInfo = this.mTrackInfo;
        if (trackInfo == null) {
            return 0;
        }
        return trackInfo.getTrackType();
    }

    @TargetApi(16)
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder(128);
        stringBuilder.append(AndroidTrackInfo.class.getSimpleName());
        stringBuilder.append('{');
        TrackInfo trackInfo = this.mTrackInfo;
        if (trackInfo != null) {
            stringBuilder.append(trackInfo.toString());
        } else {
            stringBuilder.append(Constants.NULL_VERSION_ID);
        }
        stringBuilder.append('}');
        return stringBuilder.toString();
    }

    @TargetApi(16)
    public String getInfoInline() {
        TrackInfo trackInfo = this.mTrackInfo;
        return trackInfo != null ? trackInfo.toString() : Constants.NULL_VERSION_ID;
    }
}

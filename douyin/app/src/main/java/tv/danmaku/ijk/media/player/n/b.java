package tv.danmaku.ijk.media.player.n;

import android.annotation.TargetApi;
import android.media.MediaFormat;
import android.media.MediaPlayer;
import android.os.Build;
import com.google.android.exoplayer2.C;

/* compiled from: AndroidTrackInfo.java */
/* loaded from: classes2.dex */
public class b implements f {
    private final MediaPlayer.TrackInfo g;

    private b(MediaPlayer.TrackInfo trackInfo) {
        this.g = trackInfo;
    }

    public static b[] a(MediaPlayer mediaPlayer) {
        if (Build.VERSION.SDK_INT >= 16) {
            return a(mediaPlayer.getTrackInfo());
        }
        return null;
    }

    @Override // tv.danmaku.ijk.media.player.n.f
    @TargetApi(16)
    public String b() {
        MediaPlayer.TrackInfo trackInfo = this.g;
        return trackInfo == null ? C.r0 : trackInfo.getLanguage();
    }

    @Override // tv.danmaku.ijk.media.player.n.f
    @TargetApi(19)
    public e c() {
        MediaFormat format;
        MediaPlayer.TrackInfo trackInfo = this.g;
        if (trackInfo == null || Build.VERSION.SDK_INT < 19 || (format = trackInfo.getFormat()) == null) {
            return null;
        }
        return new a(format);
    }

    @Override // tv.danmaku.ijk.media.player.n.f
    @TargetApi(16)
    public int d() {
        MediaPlayer.TrackInfo trackInfo = this.g;
        if (trackInfo == null) {
            return 0;
        }
        return trackInfo.getTrackType();
    }

    @TargetApi(16)
    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append(b.class.getSimpleName());
        sb.append('{');
        MediaPlayer.TrackInfo trackInfo = this.g;
        if (trackInfo != null) {
            sb.append(trackInfo.toString());
        } else {
            sb.append("null");
        }
        sb.append('}');
        return sb.toString();
    }

    private static b[] a(MediaPlayer.TrackInfo[] trackInfoArr) {
        if (trackInfoArr == null) {
            return null;
        }
        b[] bVarArr = new b[trackInfoArr.length];
        for (int i = 0; i < trackInfoArr.length; i++) {
            bVarArr[i] = new b(trackInfoArr[i]);
        }
        return bVarArr;
    }

    @Override // tv.danmaku.ijk.media.player.n.f
    @TargetApi(16)
    public String a() {
        MediaPlayer.TrackInfo trackInfo = this.g;
        return trackInfo != null ? trackInfo.toString() : "null";
    }
}

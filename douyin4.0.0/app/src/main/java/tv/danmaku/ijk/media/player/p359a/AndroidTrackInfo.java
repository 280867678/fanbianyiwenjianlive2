package tv.danmaku.ijk.media.player.p359a;

import android.annotation.TargetApi;
import android.media.MediaFormat;
import android.media.MediaPlayer;
import android.os.Build;
import com.google.android.exoplayer2.C2423C;

/* renamed from: tv.danmaku.ijk.media.player.a.b */
/* loaded from: classes2.dex */
public class AndroidTrackInfo implements ITrackInfo {

    /* renamed from: g */
    private final MediaPlayer.TrackInfo f37816g;

    /* renamed from: a */
    public static AndroidTrackInfo[] m222a(MediaPlayer mediaPlayer) {
        if (Build.VERSION.SDK_INT >= 16) {
            return m221a(mediaPlayer.getTrackInfo());
        }
        return null;
    }

    /* renamed from: a */
    private static AndroidTrackInfo[] m221a(MediaPlayer.TrackInfo[] trackInfoArr) {
        if (trackInfoArr == null) {
            return null;
        }
        AndroidTrackInfo[] bVarArr = new AndroidTrackInfo[trackInfoArr.length];
        for (int i = 0; i < trackInfoArr.length; i++) {
            bVarArr[i] = new AndroidTrackInfo(trackInfoArr[i]);
        }
        return bVarArr;
    }

    private AndroidTrackInfo(MediaPlayer.TrackInfo trackInfo) {
        this.f37816g = trackInfo;
    }

    @Override // tv.danmaku.ijk.media.player.p359a.ITrackInfo
    @TargetApi(19)
    /* renamed from: a */
    public IMediaFormat mo208a() {
        MediaFormat format;
        if (this.f37816g == null || Build.VERSION.SDK_INT < 19 || (format = this.f37816g.getFormat()) == null) {
            return null;
        }
        return new AndroidMediaFormat(format);
    }

    @Override // tv.danmaku.ijk.media.player.p359a.ITrackInfo
    @TargetApi(16)
    /* renamed from: b */
    public String mo205b() {
        MediaPlayer.TrackInfo trackInfo = this.f37816g;
        return trackInfo == null ? C2423C.f15128ar : trackInfo.getLanguage();
    }

    @Override // tv.danmaku.ijk.media.player.p359a.ITrackInfo
    @TargetApi(16)
    /* renamed from: c */
    public int mo204c() {
        MediaPlayer.TrackInfo trackInfo = this.f37816g;
        if (trackInfo == null) {
            return 0;
        }
        return trackInfo.getTrackType();
    }

    @TargetApi(16)
    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append(getClass().getSimpleName());
        sb.append('{');
        MediaPlayer.TrackInfo trackInfo = this.f37816g;
        if (trackInfo != null) {
            sb.append(trackInfo.toString());
        } else {
            sb.append("null");
        }
        sb.append('}');
        return sb.toString();
    }

    @Override // tv.danmaku.ijk.media.player.p359a.ITrackInfo
    @TargetApi(16)
    /* renamed from: d */
    public String mo203d() {
        MediaPlayer.TrackInfo trackInfo = this.f37816g;
        return trackInfo != null ? trackInfo.toString() : "null";
    }
}

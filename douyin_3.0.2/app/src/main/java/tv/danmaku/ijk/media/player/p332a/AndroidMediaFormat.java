package tv.danmaku.ijk.media.player.p332a;

import android.annotation.TargetApi;
import android.media.MediaFormat;

/* renamed from: tv.danmaku.ijk.media.player.a.a */
/* loaded from: classes2.dex */
public class AndroidMediaFormat implements IMediaFormat {

    /* renamed from: d */
    private final MediaFormat f34297d;

    public AndroidMediaFormat(MediaFormat mediaFormat) {
        this.f34297d = mediaFormat;
    }

    @Override // tv.danmaku.ijk.media.player.p332a.IMediaFormat
    @TargetApi(16)
    /* renamed from: a */
    public int mo213a(String str) {
        MediaFormat mediaFormat = this.f34297d;
        if (mediaFormat == null) {
            return 0;
        }
        return mediaFormat.getInteger(str);
    }

    @Override // tv.danmaku.ijk.media.player.p332a.IMediaFormat
    @TargetApi(16)
    /* renamed from: b */
    public String mo212b(String str) {
        MediaFormat mediaFormat = this.f34297d;
        if (mediaFormat == null) {
            return null;
        }
        return mediaFormat.getString(str);
    }

    @TargetApi(16)
    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append(getClass().getName());
        sb.append('{');
        MediaFormat mediaFormat = this.f34297d;
        if (mediaFormat != null) {
            sb.append(mediaFormat.toString());
        } else {
            sb.append("null");
        }
        sb.append('}');
        return sb.toString();
    }
}

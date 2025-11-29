package tv.danmaku.ijk.media.player.n;

import android.annotation.TargetApi;
import android.media.MediaFormat;

/* compiled from: AndroidMediaFormat.java */
/* loaded from: classes2.dex */
public class a implements e {

    /* renamed from: d  reason: collision with root package name */
    private final MediaFormat f10709d;

    public a(MediaFormat mediaFormat) {
        this.f10709d = mediaFormat;
    }

    @Override // tv.danmaku.ijk.media.player.n.e
    @TargetApi(16)
    public String a(String str) {
        MediaFormat mediaFormat = this.f10709d;
        if (mediaFormat == null) {
            return null;
        }
        return mediaFormat.getString(str);
    }

    @Override // tv.danmaku.ijk.media.player.n.e
    @TargetApi(16)
    public int b(String str) {
        MediaFormat mediaFormat = this.f10709d;
        if (mediaFormat == null) {
            return 0;
        }
        return mediaFormat.getInteger(str);
    }

    @TargetApi(16)
    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append(a.class.getName());
        sb.append('{');
        MediaFormat mediaFormat = this.f10709d;
        if (mediaFormat != null) {
            sb.append(mediaFormat.toString());
        } else {
            sb.append("null");
        }
        sb.append('}');
        return sb.toString();
    }
}

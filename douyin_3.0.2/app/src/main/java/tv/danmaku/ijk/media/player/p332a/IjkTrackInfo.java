package tv.danmaku.ijk.media.player.p332a;

import android.text.TextUtils;
import com.alipay.sdk.util.C1493g;
import com.google.android.exoplayer2.C2061C;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: tv.danmaku.ijk.media.player.a.h */
/* loaded from: classes2.dex */
public class IjkTrackInfo implements ITrackInfo {

    /* renamed from: g */
    private int f34329g = 0;

    /* renamed from: h */
    private IjkMediaMeta.C6604a f34330h;

    public IjkTrackInfo(IjkMediaMeta.C6604a aVar) {
        this.f34330h = aVar;
    }

    /* renamed from: a */
    public void m206a(IjkMediaMeta.C6604a aVar) {
        this.f34330h = aVar;
    }

    @Override // tv.danmaku.ijk.media.player.p332a.ITrackInfo
    /* renamed from: a */
    public IMediaFormat mo208a() {
        return new IjkMediaFormat(this.f34330h);
    }

    @Override // tv.danmaku.ijk.media.player.p332a.ITrackInfo
    /* renamed from: b */
    public String mo205b() {
        IjkMediaMeta.C6604a aVar = this.f34330h;
        return (aVar == null || TextUtils.isEmpty(aVar.f34504d)) ? C2061C.f13102ar : this.f34330h.f34504d;
    }

    @Override // tv.danmaku.ijk.media.player.p332a.ITrackInfo
    /* renamed from: c */
    public int mo204c() {
        return this.f34329g;
    }

    /* renamed from: a */
    public void m207a(int i) {
        this.f34329g = i;
    }

    public String toString() {
        return getClass().getSimpleName() + '{' + mo203d() + C1493g.f10008d;
    }

    @Override // tv.danmaku.ijk.media.player.p332a.ITrackInfo
    /* renamed from: d */
    public String mo203d() {
        StringBuilder sb = new StringBuilder(128);
        switch (this.f34329g) {
            case 1:
                sb.append("VIDEO");
                sb.append(", ");
                sb.append(this.f34330h.m162b());
                sb.append(", ");
                sb.append(this.f34330h.m157e());
                sb.append(", ");
                sb.append(this.f34330h.m160c());
                break;
            case 2:
                sb.append("AUDIO");
                sb.append(", ");
                sb.append(this.f34330h.m162b());
                sb.append(", ");
                sb.append(this.f34330h.m157e());
                sb.append(", ");
                sb.append(this.f34330h.m156f());
                break;
            case 3:
                sb.append("TIMEDTEXT");
                sb.append(", ");
                sb.append(this.f34330h.f34504d);
                break;
            case 4:
                sb.append("SUBTITLE");
                break;
            default:
                sb.append("UNKNOWN");
                break;
        }
        return sb.toString();
    }
}

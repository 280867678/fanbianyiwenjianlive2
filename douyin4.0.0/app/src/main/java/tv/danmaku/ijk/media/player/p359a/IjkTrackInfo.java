package tv.danmaku.ijk.media.player.p359a;

import android.text.TextUtils;
import com.alipay.sdk.util.C1705g;
import com.google.android.exoplayer2.C2423C;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: tv.danmaku.ijk.media.player.a.h */
/* loaded from: classes2.dex */
public class IjkTrackInfo implements ITrackInfo {

    /* renamed from: g */
    private int f37847g = 0;

    /* renamed from: h */
    private IjkMediaMeta.C7672a f37848h;

    public IjkTrackInfo(IjkMediaMeta.C7672a aVar) {
        this.f37848h = aVar;
    }

    /* renamed from: a */
    public void m206a(IjkMediaMeta.C7672a aVar) {
        this.f37848h = aVar;
    }

    @Override // tv.danmaku.ijk.media.player.p359a.ITrackInfo
    /* renamed from: a */
    public IMediaFormat mo208a() {
        return new IjkMediaFormat(this.f37848h);
    }

    @Override // tv.danmaku.ijk.media.player.p359a.ITrackInfo
    /* renamed from: b */
    public String mo205b() {
        IjkMediaMeta.C7672a aVar = this.f37848h;
        return (aVar == null || TextUtils.isEmpty(aVar.f38022d)) ? C2423C.f15128ar : this.f37848h.f38022d;
    }

    @Override // tv.danmaku.ijk.media.player.p359a.ITrackInfo
    /* renamed from: c */
    public int mo204c() {
        return this.f37847g;
    }

    /* renamed from: a */
    public void m207a(int i) {
        this.f37847g = i;
    }

    public String toString() {
        return getClass().getSimpleName() + '{' + mo203d() + C1705g.f11538d;
    }

    @Override // tv.danmaku.ijk.media.player.p359a.ITrackInfo
    /* renamed from: d */
    public String mo203d() {
        StringBuilder sb = new StringBuilder(128);
        switch (this.f37847g) {
            case 1:
                sb.append("VIDEO");
                sb.append(", ");
                sb.append(this.f37848h.m162b());
                sb.append(", ");
                sb.append(this.f37848h.m157e());
                sb.append(", ");
                sb.append(this.f37848h.m160c());
                break;
            case 2:
                sb.append("AUDIO");
                sb.append(", ");
                sb.append(this.f37848h.m162b());
                sb.append(", ");
                sb.append(this.f37848h.m157e());
                sb.append(", ");
                sb.append(this.f37848h.m156f());
                break;
            case 3:
                sb.append("TIMEDTEXT");
                sb.append(", ");
                sb.append(this.f37848h.f38022d);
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

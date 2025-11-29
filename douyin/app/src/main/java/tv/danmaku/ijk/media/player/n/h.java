package tv.danmaku.ijk.media.player.n;

import android.text.TextUtils;
import com.alipay.sdk.util.g;
import com.google.android.exoplayer2.C;
import tv.danmaku.ijk.media.player.i;

/* compiled from: IjkTrackInfo.java */
/* loaded from: classes2.dex */
public class h implements f {
    private int g = 0;
    private i.a h;

    public h(i.a aVar) {
        this.h = aVar;
    }

    public void a(i.a aVar) {
        this.h = aVar;
    }

    @Override // tv.danmaku.ijk.media.player.n.f
    public String b() {
        i.a aVar = this.h;
        return (aVar == null || TextUtils.isEmpty(aVar.f10686d)) ? C.r0 : this.h.f10686d;
    }

    @Override // tv.danmaku.ijk.media.player.n.f
    public e c() {
        return new g(this.h);
    }

    @Override // tv.danmaku.ijk.media.player.n.f
    public int d() {
        return this.g;
    }

    public String toString() {
        return h.class.getSimpleName() + '{' + a() + g.f3195d;
    }

    public void a(int i) {
        this.g = i;
    }

    @Override // tv.danmaku.ijk.media.player.n.f
    public String a() {
        StringBuilder sb = new StringBuilder(128);
        int i = this.g;
        if (i == 1) {
            sb.append("VIDEO");
            sb.append(", ");
            sb.append(this.h.d());
            sb.append(", ");
            sb.append(this.h.a());
            sb.append(", ");
            sb.append(this.h.f());
        } else if (i == 2) {
            sb.append("AUDIO");
            sb.append(", ");
            sb.append(this.h.d());
            sb.append(", ");
            sb.append(this.h.a());
            sb.append(", ");
            sb.append(this.h.g());
        } else if (i == 3) {
            sb.append("TIMEDTEXT");
            sb.append(", ");
            sb.append(this.h.f10686d);
        } else if (i != 4) {
            sb.append("UNKNOWN");
        } else {
            sb.append("SUBTITLE");
        }
        return sb.toString();
    }
}

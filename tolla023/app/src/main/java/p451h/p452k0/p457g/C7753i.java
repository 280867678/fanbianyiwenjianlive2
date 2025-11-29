package p451h.p452k0.p457g;

import java.net.Proxy;
import p426f.p440x.p442c.C7603l;
import p451h.C7651c0;
import p451h.C7917w;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: h.k0.g.i */
/* loaded from: classes2.dex */
public final class C7753i {

    /* renamed from: a */
    public static final C7753i f30561a = new C7753i();

    private C7753i() {
    }

    /* renamed from: b */
    private final boolean m1320b(C7651c0 c7651c0, Proxy.Type type) {
        return !c7651c0.m1781g() && type == Proxy.Type.HTTP;
    }

    /* renamed from: a */
    public final String m1321a(C7651c0 c7651c0, Proxy.Type type) {
        C7603l.m1980e(c7651c0, "request");
        C7603l.m1980e(type, "proxyType");
        StringBuilder sb = new StringBuilder();
        sb.append(c7651c0.m1780h());
        sb.append(' ');
        C7753i c7753i = f30561a;
        boolean m1320b = c7753i.m1320b(c7651c0, type);
        C7917w m1777k = c7651c0.m1777k();
        if (m1320b) {
            sb.append(m1777k);
        } else {
            sb.append(c7753i.m1319c(m1777k));
        }
        sb.append(" HTTP/1.1");
        String sb2 = sb.toString();
        C7603l.m1981d(sb2, "StringBuilder().apply(builderAction).toString()");
        return sb2;
    }

    /* renamed from: c */
    public final String m1319c(C7917w c7917w) {
        C7603l.m1980e(c7917w, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        String m823d = c7917w.m823d();
        String m821f = c7917w.m821f();
        if (m821f != null) {
            return m823d + '?' + m821f;
        }
        return m823d;
    }
}

package p446h.p447i0.p452g;

import java.net.Proxy;
import p421f.p435x.p437c.C7261l;
import p446h.C7308c0;
import p446h.C7553w;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: h.i0.g.i */
/* loaded from: classes2.dex */
public final class C7405i {

    /* renamed from: a */
    public static final C7405i f29798a = new C7405i();

    private C7405i() {
    }

    /* renamed from: b */
    private final boolean m1221b(C7308c0 c7308c0, Proxy.Type type) {
        return !c7308c0.m1667g() && type == Proxy.Type.HTTP;
    }

    /* renamed from: a */
    public final String m1222a(C7308c0 c7308c0, Proxy.Type type) {
        C7261l.m1863e(c7308c0, "request");
        C7261l.m1863e(type, "proxyType");
        StringBuilder sb = new StringBuilder();
        sb.append(c7308c0.m1666h());
        sb.append(' ');
        C7405i c7405i = f29798a;
        boolean m1221b = c7405i.m1221b(c7308c0, type);
        C7553w m1663k = c7308c0.m1663k();
        if (m1221b) {
            sb.append(m1663k);
        } else {
            sb.append(c7405i.m1220c(m1663k));
        }
        sb.append(" HTTP/1.1");
        String sb2 = sb.toString();
        C7261l.m1864d(sb2, "StringBuilder().apply(builderAction).toString()");
        return sb2;
    }

    /* renamed from: c */
    public final String m1220c(C7553w c7553w) {
        C7261l.m1863e(c7553w, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        String m775d = c7553w.m775d();
        String m773f = c7553w.m773f();
        if (m773f != null) {
            return m775d + '?' + m773f;
        }
        return m775d;
    }
}

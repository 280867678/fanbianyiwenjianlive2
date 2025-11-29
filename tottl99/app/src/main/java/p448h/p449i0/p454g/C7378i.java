package p448h.p449i0.p454g;

import java.net.Proxy;
import p423f.p437x.p439c.C7234l;
import p448h.C7281c0;
import p448h.C7526w;
import p485tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: h.i0.g.i */
/* loaded from: classes2.dex */
public final class C7378i {

    /* renamed from: a */
    public static final C7378i f26949a = new C7378i();

    private C7378i() {
    }

    /* renamed from: b */
    private final boolean m31323b(C7281c0 c7281c0, Proxy.Type type) {
        return !c7281c0.mo25189g() && type == Proxy.Type.HTTP;
    }

    /* renamed from: a */
    public final String mo25540a(C7281c0 c7281c0, Proxy.Type type) {
        C7234l.m30617e(c7281c0, "request");
        C7234l.m30617e(type, "proxyType");
        StringBuilder sb = new StringBuilder();
        sb.append(c7281c0.mo25190h());
        sb.append(' ');
        C7378i c7378i = f26949a;
        boolean m31323b = c7378i.m31323b(c7281c0, type);
        C7526w mo25193k = c7281c0.mo25193k();
        if (m31323b) {
            sb.append(mo25193k);
        } else {
            sb.append(c7378i.mo25541c(mo25193k));
        }
        sb.append(" HTTP/1.1");
        String sb2 = sb.toString();
        C7234l.m30616d(sb2, "StringBuilder().apply(builderAction).toString()");
        return sb2;
    }

    /* renamed from: c */
    public final String mo25541c(C7526w c7526w) {
        C7234l.m30617e(c7526w, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        String mo25887d = c7526w.mo25887d();
        String mo25890f = c7526w.mo25890f();
        if (mo25890f != null) {
            return mo25887d + '?' + mo25890f;
        }
        return mo25887d;
    }
}

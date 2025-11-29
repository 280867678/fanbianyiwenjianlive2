package p451h.p452k0.p457g;

import com.arialyy.aria.core.inf.IOptionConstant;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p426f.p429c0.C7464p;
import p426f.p430s.C7498c0;
import p426f.p440x.p442c.C7603l;
import p451h.AbstractC7894o;
import p451h.C7663e0;
import p451h.C7676h;
import p451h.C7891m;
import p451h.C7914v;
import p451h.C7917w;
import p451h.p452k0.C7687b;
import p451h.p452k0.p461k.C7837h;
import p466i.C7949f;
import p466i.C7955i;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: h.k0.g.e */
/* loaded from: classes2.dex */
public final class C7749e {

    /* renamed from: a */
    private static final C7955i f30546a;

    /* renamed from: b */
    private static final C7955i f30547b;

    static {
        C7955i.C7956a c7956a = C7955i.f31122b;
        f30546a = c7956a.m629d("\"\\");
        f30547b = c7956a.m629d("\t ,=");
    }

    /* renamed from: a */
    public static final List<C7676h> m1343a(C7914v c7914v, String str) {
        boolean m2271m;
        C7603l.m1980e(c7914v, "$this$parseChallenges");
        C7603l.m1980e(str, "headerName");
        ArrayList arrayList = new ArrayList();
        int size = c7914v.size();
        for (int i = 0; i < size; i++) {
            m2271m = C7464p.m2271m(str, c7914v.m848c(i), true);
            if (m2271m) {
                try {
                    m1341c(new C7949f().mo567o(c7914v.m845f(i)), arrayList);
                } catch (EOFException e) {
                    C7837h.f30844c.m1008g().m1020k("Unable to parse challenge", 5, e);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: b */
    public static final boolean m1342b(C7663e0 c7663e0) {
        boolean m2271m;
        C7603l.m1980e(c7663e0, "$this$promisesBody");
        if (C7603l.m1984a(c7663e0.m1717S().m1780h(), "HEAD")) {
            return false;
        }
        int m1731E = c7663e0.m1731E();
        if (((m1731E >= 100 && m1731E < 200) || m1731E == 204 || m1731E == 304) && C7687b.m1599s(c7663e0) == -1) {
            m2271m = C7464p.m2271m("chunked", C7663e0.m1726J(c7663e0, "Transfer-Encoding", null, 2, null), true);
            if (!m2271m) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0085, code lost:
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0085, code lost:
        continue;
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void m1341c(C7949f c7949f, List<C7676h> list) {
        String m1339e;
        Map m2180d;
        int m1634H;
        String m2265s;
        while (true) {
            String str = null;
            while (true) {
                if (str == null) {
                    m1337g(c7949f);
                    str = m1339e(c7949f);
                    if (str == null) {
                        return;
                    }
                }
                boolean m1337g = m1337g(c7949f);
                m1339e = m1339e(c7949f);
                if (m1339e == null) {
                    if (!c7949f.mo550i()) {
                        return;
                    }
                    m2180d = C7498c0.m2180d();
                    list.add(new C7676h(str, m2180d));
                    return;
                }
                byte b = (byte) 61;
                m1634H = C7687b.m1634H(c7949f, b);
                boolean m1337g2 = m1337g(c7949f);
                if (m1337g || (!m1337g2 && !c7949f.mo550i())) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    int m1634H2 = m1634H + C7687b.m1634H(c7949f, b);
                    while (true) {
                        if (m1339e == null) {
                            m1339e = m1339e(c7949f);
                            if (m1337g(c7949f)) {
                                break;
                            }
                            m1634H2 = C7687b.m1634H(c7949f, b);
                        }
                        if (m1634H2 == 0) {
                            break;
                        } else if (m1634H2 > 1 || m1337g(c7949f)) {
                            return;
                        } else {
                            String m1340d = m1336h(c7949f, (byte) 34) ? m1340d(c7949f) : m1339e(c7949f);
                            if (m1340d == null || ((String) linkedHashMap.put(m1339e, m1340d)) != null) {
                                return;
                            }
                            if (!m1337g(c7949f) && !c7949f.mo550i()) {
                                return;
                            }
                            m1339e = null;
                        }
                    }
                    list.add(new C7676h(str, linkedHashMap));
                    str = m1339e;
                }
            }
            StringBuilder sb = new StringBuilder();
            sb.append(m1339e);
            m2265s = C7464p.m2265s("=", m1634H);
            sb.append(m2265s);
            Map singletonMap = Collections.singletonMap(null, sb.toString());
            C7603l.m1981d(singletonMap, "Collections.singletonMap…ek + \"=\".repeat(eqCount))");
            list.add(new C7676h(str, singletonMap));
        }
    }

    /* renamed from: d */
    private static final String m1340d(C7949f c7949f) {
        byte b = (byte) 34;
        if (c7949f.readByte() == b) {
            C7949f c7949f2 = new C7949f();
            while (true) {
                long m682K = c7949f.m682K(f30546a);
                if (m682K == -1) {
                    return null;
                }
                if (c7949f.m684I(m682K) == b) {
                    c7949f2.mo566q(c7949f, m682K);
                    c7949f.readByte();
                    return c7949f2.m671a0();
                } else if (c7949f.m666d0() == m682K + 1) {
                    return null;
                } else {
                    c7949f2.mo566q(c7949f, m682K);
                    c7949f.readByte();
                    c7949f2.mo566q(c7949f, 1L);
                }
            }
        } else {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
    }

    /* renamed from: e */
    private static final String m1339e(C7949f c7949f) {
        long m682K = c7949f.m682K(f30547b);
        if (m682K == -1) {
            m682K = c7949f.m666d0();
        }
        if (m682K != 0) {
            return c7949f.m669b0(m682K);
        }
        return null;
    }

    /* renamed from: f */
    public static final void m1338f(AbstractC7894o abstractC7894o, C7917w c7917w, C7914v c7914v) {
        C7603l.m1980e(abstractC7894o, "$this$receiveHeaders");
        C7603l.m1980e(c7917w, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        C7603l.m1980e(c7914v, IOptionConstant.headers);
        if (abstractC7894o == AbstractC7894o.f31009a) {
            return;
        }
        List<C7891m> m884e = C7891m.f30999e.m884e(c7917w, c7914v);
        if (m884e.isEmpty()) {
            return;
        }
        abstractC7894o.mo879a(c7917w, m884e);
    }

    /* renamed from: g */
    private static final boolean m1337g(C7949f c7949f) {
        boolean z = false;
        while (!c7949f.mo550i()) {
            byte m684I = c7949f.m684I(0L);
            if (m684I == 9 || m684I == 32) {
                c7949f.readByte();
            } else if (m684I != 44) {
                break;
            } else {
                c7949f.readByte();
                z = true;
            }
        }
        return z;
    }

    /* renamed from: h */
    private static final boolean m1336h(C7949f c7949f, byte b) {
        return !c7949f.mo550i() && c7949f.m684I(0L) == b;
    }
}

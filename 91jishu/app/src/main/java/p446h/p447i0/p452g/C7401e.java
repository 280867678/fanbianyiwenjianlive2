package p446h.p447i0.p452g;

import com.arialyy.aria.core.inf.IOptionConstant;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p421f.p424c0.C7122p;
import p421f.p425s.C7156c0;
import p421f.p435x.p437c.C7261l;
import p446h.AbstractC7530o;
import p446h.C7320e0;
import p446h.C7333h;
import p446h.C7527m;
import p446h.C7550v;
import p446h.C7553w;
import p446h.p447i0.C7340b;
import p446h.p447i0.p456k.C7489h;
import p460i.C7584f;
import p460i.C7589i;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: h.i0.g.e */
/* loaded from: classes2.dex */
public final class C7401e {

    /* renamed from: a */
    private static final C7589i f29783a;

    /* renamed from: b */
    private static final C7589i f29784b;

    static {
        C7589i.C7590a c7590a = C7589i.f30253b;
        f29783a = c7590a.m591d("\"\\");
        f29784b = c7590a.m591d("\t ,=");
    }

    /* renamed from: a */
    public static final List<C7333h> m1244a(C7550v c7550v, String str) {
        boolean m2145m;
        C7261l.m1863e(c7550v, "$this$parseChallenges");
        C7261l.m1863e(str, "headerName");
        ArrayList arrayList = new ArrayList();
        int size = c7550v.size();
        for (int i = 0; i < size; i++) {
            m2145m = C7122p.m2145m(str, c7550v.m800c(i), true);
            if (m2145m) {
                try {
                    m1242c(new C7584f().mo534m(c7550v.m797f(i)), arrayList);
                } catch (EOFException e) {
                    C7489h.f30081c.m908g().m920k("Unable to parse challenge", 5, e);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: b */
    public static final boolean m1243b(C7320e0 c7320e0) {
        boolean m2145m;
        C7261l.m1863e(c7320e0, "$this$promisesBody");
        if (C7261l.m1867a(c7320e0.m1606Q().m1666h(), "HEAD")) {
            return false;
        }
        int m1620C = c7320e0.m1620C();
        if (((m1620C >= 100 && m1620C < 200) || m1620C == 204 || m1620C == 304) && C7340b.m1497s(c7320e0) == -1) {
            m2145m = C7122p.m2145m("chunked", C7320e0.m1615H(c7320e0, "Transfer-Encoding", null, 2, null), true);
            if (!m2145m) {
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
    private static final void m1242c(C7584f c7584f, List<C7333h> list) {
        String m1240e;
        Map m2056d;
        int m1530H;
        String m2140r;
        while (true) {
            String str = null;
            while (true) {
                if (str == null) {
                    m1238g(c7584f);
                    str = m1240e(c7584f);
                    if (str == null) {
                        return;
                    }
                }
                boolean m1238g = m1238g(c7584f);
                m1240e = m1240e(c7584f);
                if (m1240e == null) {
                    if (!c7584f.mo520h()) {
                        return;
                    }
                    m2056d = C7156c0.m2056d();
                    list.add(new C7333h(str, m2056d));
                    return;
                }
                byte b = (byte) 61;
                m1530H = C7340b.m1530H(c7584f, b);
                boolean m1238g2 = m1238g(c7584f);
                if (m1238g || (!m1238g2 && !c7584f.mo520h())) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    int m1530H2 = m1530H + C7340b.m1530H(c7584f, b);
                    while (true) {
                        if (m1240e == null) {
                            m1240e = m1240e(c7584f);
                            if (m1238g(c7584f)) {
                                break;
                            }
                            m1530H2 = C7340b.m1530H(c7584f, b);
                        }
                        if (m1530H2 == 0) {
                            break;
                        } else if (m1530H2 > 1 || m1238g(c7584f)) {
                            return;
                        } else {
                            String m1241d = m1237h(c7584f, (byte) 34) ? m1241d(c7584f) : m1240e(c7584f);
                            if (m1241d == null || ((String) linkedHashMap.put(m1240e, m1241d)) != null) {
                                return;
                            }
                            if (!m1238g(c7584f) && !c7584f.mo520h()) {
                                return;
                            }
                            m1240e = null;
                        }
                    }
                    list.add(new C7333h(str, linkedHashMap));
                    str = m1240e;
                }
            }
            StringBuilder sb = new StringBuilder();
            sb.append(m1240e);
            m2140r = C7122p.m2140r("=", m1530H);
            sb.append(m2140r);
            Map singletonMap = Collections.singletonMap(null, sb.toString());
            C7261l.m1864d(singletonMap, "Collections.singletonMap…ek + \"=\".repeat(eqCount))");
            list.add(new C7333h(str, singletonMap));
        }
    }

    /* renamed from: d */
    private static final String m1241d(C7584f c7584f) {
        byte b = (byte) 34;
        if (c7584f.readByte() == b) {
            C7584f c7584f2 = new C7584f();
            while (true) {
                long m637H = c7584f.m637H(f29783a);
                if (m637H == -1) {
                    return null;
                }
                if (c7584f.m639F(m637H) == b) {
                    c7584f2.mo484o(c7584f, m637H);
                    c7584f.readByte();
                    return c7584f2.m629P();
                } else if (c7584f.m626X() == m637H + 1) {
                    return null;
                } else {
                    c7584f2.mo484o(c7584f, m637H);
                    c7584f.readByte();
                    c7584f2.mo484o(c7584f, 1L);
                }
            }
        } else {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
    }

    /* renamed from: e */
    private static final String m1240e(C7584f c7584f) {
        long m637H = c7584f.m637H(f29784b);
        if (m637H == -1) {
            m637H = c7584f.m626X();
        }
        if (m637H != 0) {
            return c7584f.m628Q(m637H);
        }
        return null;
    }

    /* renamed from: f */
    public static final void m1239f(AbstractC7530o abstractC7530o, C7553w c7553w, C7550v c7550v) {
        C7261l.m1863e(abstractC7530o, "$this$receiveHeaders");
        C7261l.m1863e(c7553w, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        C7261l.m1863e(c7550v, IOptionConstant.headers);
        if (abstractC7530o == AbstractC7530o.f30147a) {
            return;
        }
        List<C7527m> m836e = C7527m.f30137e.m836e(c7553w, c7550v);
        if (m836e.isEmpty()) {
            return;
        }
        abstractC7530o.mo831a(c7553w, m836e);
    }

    /* renamed from: g */
    private static final boolean m1238g(C7584f c7584f) {
        boolean z = false;
        while (!c7584f.mo520h()) {
            byte m639F = c7584f.m639F(0L);
            if (m639F == 9 || m639F == 32) {
                c7584f.readByte();
            } else if (m639F != 44) {
                break;
            } else {
                c7584f.readByte();
                z = true;
            }
        }
        return z;
    }

    /* renamed from: h */
    private static final boolean m1237h(C7584f c7584f, byte b) {
        return !c7584f.mo520h() && c7584f.m639F(0L) == b;
    }
}

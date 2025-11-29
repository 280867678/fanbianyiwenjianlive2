package p448h.p449i0.p454g;

import com.arialyy.aria.core.inf.IOptionConstant;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p423f.p426c0.C7095p;
import p423f.p427s.C7129c0;
import p423f.p437x.p439c.C7234l;
import p448h.AbstractC7503o;
import p448h.C7293e0;
import p448h.C7306h;
import p448h.C7500m;
import p448h.C7523v;
import p448h.C7526w;
import p448h.p449i0.C7313b;
import p448h.p449i0.p458k.C7462h;
import p462i.C7557f;
import p462i.C7562i;
import p485tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: h.i0.g.e */
/* loaded from: classes2.dex */
public final class C7374e {

    /* renamed from: a */
    private static final C7562i f26934a;

    /* renamed from: b */
    private static final C7562i f26935b;

    static {
        C7562i.C7563a c7563a = C7562i.f27404b;
        f26934a = c7563a.mo26082d("\"\\");
        f26935b = c7563a.mo26082d("\t ,=");
    }

    /* renamed from: a */
    public static final List<C7306h> m31298a(C7523v c7523v, String str) {
        boolean m30315m;
        C7234l.m30617e(c7523v, "$this$parseChallenges");
        C7234l.m30617e(str, "headerName");
        ArrayList arrayList = new ArrayList();
        int size = c7523v.size();
        for (int i = 0; i < size; i++) {
            m30315m = C7095p.m30315m(str, c7523v.mo25865c(i), true);
            if (m30315m) {
                try {
                    m31300c(new C7557f().mo26015m(c7523v.mo25868f(i)), arrayList);
                } catch (EOFException e) {
                    C7462h.f27232c.mo25766g().mo25762k("Unable to parse challenge", 5, e);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: b */
    public static final boolean m31299b(C7293e0 c7293e0) {
        boolean m30315m;
        C7234l.m30617e(c7293e0, "$this$promisesBody");
        if (C7234l.m30613a(c7293e0.mo25251Q().mo25190h(), "HEAD")) {
            return false;
        }
        int mo25238C = c7293e0.mo25238C();
        if (((mo25238C >= 100 && mo25238C < 200) || mo25238C == 204 || mo25238C == 304) && C7313b.m31017s(c7293e0) == -1) {
            m30315m = C7095p.m30315m("chunked", C7293e0.m30890H(c7293e0, "Transfer-Encoding", null, 2, null), true);
            if (!m30315m) {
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
    private static final void m31300c(C7557f c7557f, List<C7306h> list) {
        String m31302e;
        Map m30410d;
        int m30984H;
        String m30320r;
        while (true) {
            String str = null;
            while (true) {
                if (str == null) {
                    m31304g(c7557f);
                    str = m31302e(c7557f);
                    if (str == null) {
                        return;
                    }
                }
                boolean m31304g = m31304g(c7557f);
                m31302e = m31302e(c7557f);
                if (m31302e == null) {
                    if (!c7557f.mo26004h()) {
                        return;
                    }
                    m30410d = C7129c0.m30410d();
                    list.add(new C7306h(str, m30410d));
                    return;
                }
                byte b = (byte) 61;
                m30984H = C7313b.m30984H(c7557f, b);
                boolean m31304g2 = m31304g(c7557f);
                if (m31304g || (!m31304g2 && !c7557f.mo26004h())) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    int m30984H2 = m30984H + C7313b.m30984H(c7557f, b);
                    while (true) {
                        if (m31302e == null) {
                            m31302e = m31302e(c7557f);
                            if (m31304g(c7557f)) {
                                break;
                            }
                            m30984H2 = C7313b.m30984H(c7557f, b);
                        }
                        if (m30984H2 == 0) {
                            break;
                        } else if (m30984H2 > 1 || m31304g(c7557f)) {
                            return;
                        } else {
                            String m31301d = m31305h(c7557f, (byte) 34) ? m31301d(c7557f) : m31302e(c7557f);
                            if (m31301d == null || ((String) linkedHashMap.put(m31302e, m31301d)) != null) {
                                return;
                            }
                            if (!m31304g(c7557f) && !c7557f.mo26004h()) {
                                return;
                            }
                            m31302e = null;
                        }
                    }
                    list.add(new C7306h(str, linkedHashMap));
                    str = m31302e;
                }
            }
            StringBuilder sb = new StringBuilder();
            sb.append(m31302e);
            m30320r = C7095p.m30320r("=", m30984H);
            sb.append(m30320r);
            Map singletonMap = Collections.singletonMap(null, sb.toString());
            C7234l.m30616d(singletonMap, "Collections.singletonMap…ek + \"=\".repeat(eqCount))");
            list.add(new C7306h(str, singletonMap));
        }
    }

    /* renamed from: d */
    private static final String m31301d(C7557f c7557f) {
        byte b = (byte) 34;
        if (c7557f.readByte() == b) {
            C7557f c7557f2 = new C7557f();
            while (true) {
                long mo25976H = c7557f.mo25976H(f26934a);
                if (mo25976H == -1) {
                    return null;
                }
                if (c7557f.mo25974F(mo25976H) == b) {
                    c7557f2.mo25384o(c7557f, mo25976H);
                    c7557f.readByte();
                    return c7557f2.mo25984P();
                } else if (c7557f.mo25987X() == mo25976H + 1) {
                    return null;
                } else {
                    c7557f2.mo25384o(c7557f, mo25976H);
                    c7557f.readByte();
                    c7557f2.mo25384o(c7557f, 1L);
                }
            }
        } else {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
    }

    /* renamed from: e */
    private static final String m31302e(C7557f c7557f) {
        long mo25976H = c7557f.mo25976H(f26935b);
        if (mo25976H == -1) {
            mo25976H = c7557f.mo25987X();
        }
        if (mo25976H != 0) {
            return c7557f.mo25985Q(mo25976H);
        }
        return null;
    }

    /* renamed from: f */
    public static final void m31303f(AbstractC7503o abstractC7503o, C7526w c7526w, C7523v c7523v) {
        C7234l.m30617e(abstractC7503o, "$this$receiveHeaders");
        C7234l.m30617e(c7526w, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        C7234l.m30617e(c7523v, IOptionConstant.headers);
        if (abstractC7503o == AbstractC7503o.f27298a) {
            return;
        }
        List<C7500m> mo25827e = C7500m.f27288e.mo25827e(c7526w, c7523v);
        if (mo25827e.isEmpty()) {
            return;
        }
        abstractC7503o.mo25828a(c7526w, mo25827e);
    }

    /* renamed from: g */
    private static final boolean m31304g(C7557f c7557f) {
        boolean z = false;
        while (!c7557f.mo26004h()) {
            byte mo25974F = c7557f.mo25974F(0L);
            if (mo25974F == 9 || mo25974F == 32) {
                c7557f.readByte();
            } else if (mo25974F != 44) {
                break;
            } else {
                c7557f.readByte();
                z = true;
            }
        }
        return z;
    }

    /* renamed from: h */
    private static final boolean m31305h(C7557f c7557f, byte b) {
        return !c7557f.mo26004h() && c7557f.mo25974F(0L) == b;
    }
}

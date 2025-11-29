package p448h.p449i0.p456i;

import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p423f.p427s.C7136g;
import p423f.p427s.C7151t;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;
import p448h.p449i0.C7313b;
import p462i.AbstractC7543b0;
import p462i.AbstractC7561h;
import p462i.C7557f;
import p462i.C7562i;
import p462i.C7570p;

/* renamed from: h.i0.i.d */
/* loaded from: classes2.dex */
public final class C7398d {

    /* renamed from: a */
    private static final C7396c[] f26994a;

    /* renamed from: b */
    private static final Map<C7562i, Integer> f26995b;

    /* renamed from: c */
    public static final C7398d f26996c;

    /* renamed from: h.i0.i.d$a */
    /* loaded from: classes2.dex */
    public static final class C7399a {

        /* renamed from: a */
        private final List<C7396c> f26997a;

        /* renamed from: b */
        private final AbstractC7561h f26998b;

        /* renamed from: c */
        public C7396c[] f26999c;

        /* renamed from: d */
        private int f27000d;

        /* renamed from: e */
        public int f27001e;

        /* renamed from: f */
        public int f27002f;

        /* renamed from: g */
        private final int f27003g;

        /* renamed from: h */
        private int f27004h;

        public C7399a(AbstractC7543b0 abstractC7543b0, int i, int i2) {
            C7234l.m30617e(abstractC7543b0, "source");
            this.f27003g = i;
            this.f27004h = i2;
            this.f26997a = new ArrayList();
            this.f26998b = C7570p.m32194d(abstractC7543b0);
            C7396c[] c7396cArr = new C7396c[8];
            this.f26999c = c7396cArr;
            this.f27000d = c7396cArr.length - 1;
        }

        public /* synthetic */ C7399a(AbstractC7543b0 abstractC7543b0, int i, int i2, int i3, C7229g c7229g) {
            this(abstractC7543b0, i, (i3 & 4) != 0 ? i : i2);
        }

        /* renamed from: a */
        private final void m31382a() {
            int i = this.f27004h;
            int i2 = this.f27002f;
            if (i < i2) {
                if (i == 0) {
                    m31383b();
                } else {
                    m31385d(i2 - i);
                }
            }
        }

        /* renamed from: b */
        private final void m31383b() {
            C7136g.m30437g(this.f26999c, null, 0, 0, 6, null);
            this.f27000d = this.f26999c.length - 1;
            this.f27001e = 0;
            this.f27002f = 0;
        }

        /* renamed from: c */
        private final int m31384c(int i) {
            return this.f27000d + 1 + i;
        }

        /* renamed from: d */
        private final int m31385d(int i) {
            int i2;
            int i3 = 0;
            if (i > 0) {
                int length = this.f26999c.length;
                while (true) {
                    length--;
                    i2 = this.f27000d;
                    if (length < i2 || i <= 0) {
                        break;
                    }
                    C7396c c7396c = this.f26999c[length];
                    C7234l.m30615c(c7396c);
                    int i4 = c7396c.f26991h;
                    i -= i4;
                    this.f27002f -= i4;
                    this.f27001e--;
                    i3++;
                }
                C7396c[] c7396cArr = this.f26999c;
                System.arraycopy(c7396cArr, i2 + 1, c7396cArr, i2 + 1 + i3, this.f27001e);
                this.f27000d += i3;
            }
            return i3;
        }

        /* renamed from: f */
        private final C7562i m31386f(int i) {
            C7396c c7396c;
            if (!m31388h(i)) {
                int m31384c = m31384c(i - C7398d.f26996c.mo25561c().length);
                if (m31384c >= 0) {
                    C7396c[] c7396cArr = this.f26999c;
                    if (m31384c < c7396cArr.length) {
                        c7396c = c7396cArr[m31384c];
                        C7234l.m30615c(c7396c);
                    }
                }
                throw new IOException("Header index too large " + (i + 1));
            }
            c7396c = C7398d.f26996c.mo25561c()[i];
            return c7396c.f26992i;
        }

        /* renamed from: g */
        private final void m31387g(int i, C7396c c7396c) {
            this.f26997a.add(c7396c);
            int i2 = c7396c.f26991h;
            if (i != -1) {
                C7396c c7396c2 = this.f26999c[m31384c(i)];
                C7234l.m30615c(c7396c2);
                i2 -= c7396c2.f26991h;
            }
            int i3 = this.f27004h;
            if (i2 > i3) {
                m31383b();
                return;
            }
            int m31385d = m31385d((this.f27002f + i2) - i3);
            if (i == -1) {
                int i4 = this.f27001e + 1;
                C7396c[] c7396cArr = this.f26999c;
                if (i4 > c7396cArr.length) {
                    C7396c[] c7396cArr2 = new C7396c[c7396cArr.length * 2];
                    System.arraycopy(c7396cArr, 0, c7396cArr2, c7396cArr.length, c7396cArr.length);
                    this.f27000d = this.f26999c.length - 1;
                    this.f26999c = c7396cArr2;
                }
                int i5 = this.f27000d;
                this.f27000d = i5 - 1;
                this.f26999c[i5] = c7396c;
                this.f27001e++;
            } else {
                this.f26999c[i + m31384c(i) + m31385d] = c7396c;
            }
            this.f27002f += i2;
        }

        /* renamed from: h */
        private final boolean m31388h(int i) {
            return i >= 0 && i <= C7398d.f26996c.mo25561c().length - 1;
        }

        /* renamed from: i */
        private final int m31389i() {
            return C7313b.m31000b(this.f26998b.readByte(), 255);
        }

        /* renamed from: l */
        private final void m31390l(int i) {
            if (m31388h(i)) {
                this.f26997a.add(C7398d.f26996c.mo25561c()[i]);
                return;
            }
            int m31384c = m31384c(i - C7398d.f26996c.mo25561c().length);
            if (m31384c >= 0) {
                C7396c[] c7396cArr = this.f26999c;
                if (m31384c < c7396cArr.length) {
                    List<C7396c> list = this.f26997a;
                    C7396c c7396c = c7396cArr[m31384c];
                    C7234l.m30615c(c7396c);
                    list.add(c7396c);
                    return;
                }
            }
            throw new IOException("Header index too large " + (i + 1));
        }

        /* renamed from: n */
        private final void m31391n(int i) {
            m31387g(-1, new C7396c(m31386f(i), mo25563j()));
        }

        /* renamed from: o */
        private final void m31392o() {
            m31387g(-1, new C7396c(C7398d.f26996c.mo25559a(mo25563j()), mo25563j()));
        }

        /* renamed from: p */
        private final void m31393p(int i) {
            this.f26997a.add(new C7396c(m31386f(i), mo25563j()));
        }

        /* renamed from: q */
        private final void m31394q() {
            this.f26997a.add(new C7396c(C7398d.f26996c.mo25559a(mo25563j()), mo25563j()));
        }

        /* renamed from: e */
        public final List<C7396c> mo25562e() {
            List<C7396c> m30508J;
            m30508J = C7151t.m30508J(this.f26997a);
            this.f26997a.clear();
            return m30508J;
        }

        /* renamed from: j */
        public final C7562i mo25563j() {
            int m31389i = m31389i();
            boolean z = (m31389i & 128) == 128;
            long mo25565m = mo25565m(m31389i, 127);
            if (z) {
                C7557f c7557f = new C7557f();
                C7434k.f27188d.mo25700b(this.f26998b, mo25565m, c7557f);
                return c7557f.mo26021r();
            }
            return this.f26998b.mo25990a(mo25565m);
        }

        /* renamed from: k */
        public final void mo25564k() {
            while (!this.f26998b.mo26004h()) {
                int m31000b = C7313b.m31000b(this.f26998b.readByte(), 255);
                if (m31000b == 128) {
                    throw new IOException("index == 0");
                }
                if ((m31000b & 128) == 128) {
                    m31390l(mo25565m(m31000b, 127) - 1);
                } else if (m31000b == 64) {
                    m31392o();
                } else if ((m31000b & 64) == 64) {
                    m31391n(mo25565m(m31000b, 63) - 1);
                } else if ((m31000b & 32) == 32) {
                    int mo25565m = mo25565m(m31000b, 31);
                    this.f27004h = mo25565m;
                    if (mo25565m < 0 || mo25565m > this.f27003g) {
                        throw new IOException("Invalid dynamic table size update " + this.f27004h);
                    }
                    m31382a();
                } else if (m31000b == 16 || m31000b == 0) {
                    m31394q();
                } else {
                    m31393p(mo25565m(m31000b, 15) - 1);
                }
            }
        }

        /* renamed from: m */
        public final int mo25565m(int i, int i2) {
            int i3 = i & i2;
            if (i3 < i2) {
                return i3;
            }
            int i4 = 0;
            while (true) {
                int m31389i = m31389i();
                if ((m31389i & 128) == 0) {
                    return i2 + (m31389i << i4);
                }
                i2 += (m31389i & 127) << i4;
                i4 += 7;
            }
        }
    }

    /* renamed from: h.i0.i.d$b */
    /* loaded from: classes2.dex */
    public static final class C7400b {

        /* renamed from: a */
        private int f27005a;

        /* renamed from: b */
        private boolean f27006b;

        /* renamed from: c */
        public int f27007c;

        /* renamed from: d */
        public C7396c[] f27008d;

        /* renamed from: e */
        private int f27009e;

        /* renamed from: f */
        public int f27010f;

        /* renamed from: g */
        public int f27011g;

        /* renamed from: h */
        public int f27012h;

        /* renamed from: i */
        private final boolean f27013i;

        /* renamed from: j */
        private final C7557f f27014j;

        public C7400b(int i, boolean z, C7557f c7557f) {
            C7234l.m30617e(c7557f, "out");
            this.f27012h = i;
            this.f27013i = z;
            this.f27014j = c7557f;
            this.f27005a = SubsamplingScaleImageView.TILE_SIZE_AUTO;
            this.f27007c = i;
            C7396c[] c7396cArr = new C7396c[8];
            this.f27008d = c7396cArr;
            this.f27009e = c7396cArr.length - 1;
        }

        public /* synthetic */ C7400b(int i, boolean z, C7557f c7557f, int i2, C7229g c7229g) {
            this((i2 & 1) != 0 ? 4096 : i, (i2 & 2) != 0 ? true : z, c7557f);
        }

        /* renamed from: a */
        private final void m31399a() {
            int i = this.f27007c;
            int i2 = this.f27011g;
            if (i < i2) {
                if (i == 0) {
                    m31400b();
                } else {
                    m31401c(i2 - i);
                }
            }
        }

        /* renamed from: b */
        private final void m31400b() {
            C7136g.m30437g(this.f27008d, null, 0, 0, 6, null);
            this.f27009e = this.f27008d.length - 1;
            this.f27010f = 0;
            this.f27011g = 0;
        }

        /* renamed from: c */
        private final int m31401c(int i) {
            int i2;
            int i3 = 0;
            if (i > 0) {
                int length = this.f27008d.length;
                while (true) {
                    length--;
                    i2 = this.f27009e;
                    if (length < i2 || i <= 0) {
                        break;
                    }
                    C7396c c7396c = this.f27008d[length];
                    C7234l.m30615c(c7396c);
                    i -= c7396c.f26991h;
                    int i4 = this.f27011g;
                    C7396c c7396c2 = this.f27008d[length];
                    C7234l.m30615c(c7396c2);
                    this.f27011g = i4 - c7396c2.f26991h;
                    this.f27010f--;
                    i3++;
                }
                C7396c[] c7396cArr = this.f27008d;
                System.arraycopy(c7396cArr, i2 + 1, c7396cArr, i2 + 1 + i3, this.f27010f);
                C7396c[] c7396cArr2 = this.f27008d;
                int i5 = this.f27009e;
                Arrays.fill(c7396cArr2, i5 + 1, i5 + 1 + i3, (Object) null);
                this.f27009e += i3;
            }
            return i3;
        }

        /* renamed from: d */
        private final void m31402d(C7396c c7396c) {
            int i = c7396c.f26991h;
            int i2 = this.f27007c;
            if (i > i2) {
                m31400b();
                return;
            }
            m31401c((this.f27011g + i) - i2);
            int i3 = this.f27010f + 1;
            C7396c[] c7396cArr = this.f27008d;
            if (i3 > c7396cArr.length) {
                C7396c[] c7396cArr2 = new C7396c[c7396cArr.length * 2];
                System.arraycopy(c7396cArr, 0, c7396cArr2, c7396cArr.length, c7396cArr.length);
                this.f27009e = this.f27008d.length - 1;
                this.f27008d = c7396cArr2;
            }
            int i4 = this.f27009e;
            this.f27009e = i4 - 1;
            this.f27008d[i4] = c7396c;
            this.f27010f++;
            this.f27011g += i;
        }

        /* renamed from: e */
        public final void mo25566e(int i) {
            this.f27012h = i;
            int min = Math.min(i, 16384);
            int i2 = this.f27007c;
            if (i2 == min) {
                return;
            }
            if (min < i2) {
                this.f27005a = Math.min(this.f27005a, min);
            }
            this.f27006b = true;
            this.f27007c = min;
            m31399a();
        }

        /* renamed from: f */
        public final void mo25567f(C7562i c7562i) {
            int mo26073s;
            int i;
            C7234l.m30617e(c7562i, "data");
            if (this.f27013i) {
                C7434k c7434k = C7434k.f27188d;
                if (c7434k.mo25702d(c7562i) < c7562i.mo26073s()) {
                    C7557f c7557f = new C7557f();
                    c7434k.mo25701c(c7562i, c7557f);
                    c7562i = c7557f.mo26021r();
                    mo26073s = c7562i.mo26073s();
                    i = 128;
                    mo25569h(mo26073s, 127, i);
                    this.f27014j.mo26030u(c7562i);
                }
            }
            mo26073s = c7562i.mo26073s();
            i = 0;
            mo25569h(mo26073s, 127, i);
            this.f27014j.mo26030u(c7562i);
        }

        /* JADX WARN: Removed duplicated region for block: B:18:0x0080  */
        /* JADX WARN: Removed duplicated region for block: B:34:0x00c6  */
        /* JADX WARN: Removed duplicated region for block: B:37:0x00ce  */
        /* renamed from: g */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void mo25568g(List<C7396c> list) {
            int i;
            int i2;
            C7234l.m30617e(list, "headerBlock");
            if (this.f27006b) {
                int i3 = this.f27005a;
                if (i3 < this.f27007c) {
                    mo25569h(i3, 31, 32);
                }
                this.f27006b = false;
                this.f27005a = SubsamplingScaleImageView.TILE_SIZE_AUTO;
                mo25569h(this.f27007c, 31, 32);
            }
            int size = list.size();
            for (int i4 = 0; i4 < size; i4++) {
                C7396c c7396c = list.get(i4);
                C7562i mo26076u = c7396c.f26992i.mo26076u();
                C7562i c7562i = c7396c.f26993j;
                C7398d c7398d = C7398d.f26996c;
                Integer num = c7398d.mo25560b().get(mo26076u);
                if (num != null) {
                    i2 = num.intValue() + 1;
                    if (2 <= i2 && 7 >= i2) {
                        if (C7234l.m30613a(c7398d.mo25561c()[i2 - 1].f26993j, c7562i)) {
                            i = i2;
                        } else if (C7234l.m30613a(c7398d.mo25561c()[i2].f26993j, c7562i)) {
                            i2++;
                            i = i2;
                        }
                        if (i2 == -1) {
                            int i5 = this.f27009e + 1;
                            int length = this.f27008d.length;
                            while (true) {
                                if (i5 >= length) {
                                    break;
                                }
                                C7396c c7396c2 = this.f27008d[i5];
                                C7234l.m30615c(c7396c2);
                                if (C7234l.m30613a(c7396c2.f26992i, mo26076u)) {
                                    C7396c c7396c3 = this.f27008d[i5];
                                    C7234l.m30615c(c7396c3);
                                    if (C7234l.m30613a(c7396c3.f26993j, c7562i)) {
                                        i2 = C7398d.f26996c.mo25561c().length + (i5 - this.f27009e);
                                        break;
                                    } else if (i == -1) {
                                        i = (i5 - this.f27009e) + C7398d.f26996c.mo25561c().length;
                                    }
                                }
                                i5++;
                            }
                        }
                        if (i2 == -1) {
                            mo25569h(i2, 127, 128);
                        } else {
                            if (i == -1) {
                                this.f27014j.writeByte(64);
                                mo25567f(mo26076u);
                            } else if (!mo26076u.mo26074t(C7396c.f26984a) || !(!C7234l.m30613a(C7396c.f26989f, mo26076u))) {
                                mo25569h(i, 63, 64);
                            } else {
                                mo25569h(i, 15, 0);
                                mo25567f(c7562i);
                            }
                            mo25567f(c7562i);
                            m31402d(c7396c);
                        }
                    }
                    i = i2;
                } else {
                    i = -1;
                }
                i2 = -1;
                if (i2 == -1) {
                }
                if (i2 == -1) {
                }
            }
        }

        /* renamed from: h */
        public final void mo25569h(int i, int i2, int i3) {
            int i4;
            C7557f c7557f;
            if (i < i2) {
                c7557f = this.f27014j;
                i4 = i | i3;
            } else {
                this.f27014j.writeByte(i3 | i2);
                i4 = i - i2;
                while (i4 >= 128) {
                    this.f27014j.writeByte(128 | (i4 & 127));
                    i4 >>>= 7;
                }
                c7557f = this.f27014j;
            }
            c7557f.writeByte(i4);
        }
    }

    static {
        C7398d c7398d = new C7398d();
        f26996c = c7398d;
        C7562i c7562i = C7396c.f26986c;
        C7562i c7562i2 = C7396c.f26987d;
        C7562i c7562i3 = C7396c.f26988e;
        C7562i c7562i4 = C7396c.f26985b;
        f26994a = new C7396c[]{new C7396c(C7396c.f26989f, ""), new C7396c(c7562i, "GET"), new C7396c(c7562i, "POST"), new C7396c(c7562i2, "/"), new C7396c(c7562i2, "/index.html"), new C7396c(c7562i3, "http"), new C7396c(c7562i3, "https"), new C7396c(c7562i4, "200"), new C7396c(c7562i4, "204"), new C7396c(c7562i4, "206"), new C7396c(c7562i4, "304"), new C7396c(c7562i4, "400"), new C7396c(c7562i4, "404"), new C7396c(c7562i4, "500"), new C7396c("accept-charset", ""), new C7396c("accept-encoding", "gzip, deflate"), new C7396c("accept-language", ""), new C7396c("accept-ranges", ""), new C7396c("accept", ""), new C7396c("access-control-allow-origin", ""), new C7396c("age", ""), new C7396c("allow", ""), new C7396c("authorization", ""), new C7396c("cache-control", ""), new C7396c("content-disposition", ""), new C7396c("content-encoding", ""), new C7396c("content-language", ""), new C7396c("content-length", ""), new C7396c("content-location", ""), new C7396c("content-range", ""), new C7396c("content-type", ""), new C7396c("cookie", ""), new C7396c("date", ""), new C7396c("etag", ""), new C7396c("expect", ""), new C7396c("expires", ""), new C7396c("from", ""), new C7396c("host", ""), new C7396c("if-match", ""), new C7396c("if-modified-since", ""), new C7396c("if-none-match", ""), new C7396c("if-range", ""), new C7396c("if-unmodified-since", ""), new C7396c("last-modified", ""), new C7396c("link", ""), new C7396c("location", ""), new C7396c("max-forwards", ""), new C7396c("proxy-authenticate", ""), new C7396c("proxy-authorization", ""), new C7396c("range", ""), new C7396c("referer", ""), new C7396c("refresh", ""), new C7396c("retry-after", ""), new C7396c("server", ""), new C7396c("set-cookie", ""), new C7396c("strict-transport-security", ""), new C7396c("transfer-encoding", ""), new C7396c("user-agent", ""), new C7396c("vary", ""), new C7396c("via", ""), new C7396c("www-authenticate", "")};
        f26995b = c7398d.m31378d();
    }

    private C7398d() {
    }

    /* renamed from: d */
    private final Map<C7562i, Integer> m31378d() {
        C7396c[] c7396cArr = f26994a;
        LinkedHashMap linkedHashMap = new LinkedHashMap(c7396cArr.length);
        int length = c7396cArr.length;
        for (int i = 0; i < length; i++) {
            C7396c[] c7396cArr2 = f26994a;
            if (!linkedHashMap.containsKey(c7396cArr2[i].f26992i)) {
                linkedHashMap.put(c7396cArr2[i].f26992i, Integer.valueOf(i));
            }
        }
        Map<C7562i, Integer> unmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        C7234l.m30616d(unmodifiableMap, "Collections.unmodifiableMap(result)");
        return unmodifiableMap;
    }

    /* renamed from: a */
    public final C7562i mo25559a(C7562i c7562i) {
        C7234l.m30617e(c7562i, "name");
        int mo26073s = c7562i.mo26073s();
        for (int i = 0; i < mo26073s; i++) {
            byte b = (byte) 65;
            byte b2 = (byte) 90;
            byte mo26056d = c7562i.mo26056d(i);
            if (b <= mo26056d && b2 >= mo26056d) {
                throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: " + c7562i.mo26077v());
            }
        }
        return c7562i;
    }

    /* renamed from: b */
    public final Map<C7562i, Integer> mo25560b() {
        return f26995b;
    }

    /* renamed from: c */
    public final C7396c[] mo25561c() {
        return f26994a;
    }
}

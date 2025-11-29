package b.c.a;

import android.support.v4.app.NotificationCompat;
import b.b.a.c.b;
import b.c.a.a.a;
import b.c.a.d.d;
import b.c.a.d.f;
import b.c.a.d.h;
import b.c.a.d.i;
import com.gen.mh.webapp_extensions.fragments.MainFragment;
import com.j256.ormlite.field.DatabaseFieldConfigLoader;
import com.slzhibo.library.utils.ConstantUtils;
import com.zzz.ipfssdk.LogUtil;
import com.zzz.ipfssdk.P2PUdpUtil;
import com.zzz.ipfssdk.callback.exception.CodeState;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: b.c.a.g  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public class RunnableC0098g implements Runnable {
    public double A;
    public ha B;
    public aa V;
    public int f;
    public String g;
    public byte[] h;
    public String i;
    public String j;
    public ArrayList<String> k;
    public ArrayList<M> l;
    public M m;
    public String n;
    public int o;
    public String p;
    public long r;
    public int s;
    public int t;
    public int u;
    public long v;
    public boolean w;
    public String x;
    public String y;
    public int z;
    public BlockingQueue<C0101j> e = new LinkedBlockingDeque();

    /* renamed from: b  reason: collision with root package name */
    public AtomicBoolean f211b = new AtomicBoolean(false);

    /* renamed from: a  reason: collision with root package name */
    public AtomicBoolean f210a = new AtomicBoolean(false);
    public AtomicBoolean c = new AtomicBoolean(false);
    public boolean d = true;
    public C0094c G = new C0094c(this);
    public L F = new L(this);
    public Y C = new Y();
    public Y D = new Y();
    public Y E = new Y();
    public long H = -1;
    public long I = -1;
    public N J = new N();
    public C0095d K = new C0095d();
    public la L = new la(5);
    public la M = new la(5);
    public la N = new la(50);
    public I P = null;
    public long R = -1;
    public long Q = -1;
    public long S = -1;
    public long T = -1;
    public byte[] U = new byte[65536];
    public i W = null;

    public RunnableC0098g(aa aaVar) {
        this.V = aaVar;
    }

    public int a(byte[] bArr, int i) {
        synchronized (this) {
            if (this.f210a.get()) {
                return -1;
            }
            if (this.B != null && this.B.f216a < this.B.f217b + 1) {
                int i2 = (this.B.f217b - this.B.f216a) + 1;
                if (i > i2) {
                    i = i2;
                }
                int a2 = this.C.a(bArr, i);
                this.N.a(a2);
                this.B.f216a += a2;
                return a2;
            }
            return -1;
        }
    }

    public int a(byte[] bArr, int i, int i2) {
        int b2;
        String str;
        if (i2 == 0) {
            b2 = this.D.b(bArr, i);
            if (!this.D.a()) {
                return b2;
            }
            str = "CDN buf is full!!!!!!!!!!!";
        } else if (i2 != 1) {
            return 0;
        } else {
            b2 = this.E.b(bArr, i);
            if (!this.E.a()) {
                return b2;
            }
            str = "P2P buf is full!!!!!!!!!!!";
        }
        LogUtil.d(LogUtil.TAG_IPFS_SDK, str);
        b(i2);
        return b2;
    }

    public b a(int i, int i2) {
        I i3;
        int i4 = this.f;
        if (i4 == 0) {
            b bVar = new b();
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("E, d MMM yyyy HH:mm:ss 'GMT'", Locale.CHINA);
            if (i2 == -1) {
                i2 = this.o - 1;
            }
            String format = String.format("bytes %d-%d/%d", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(this.o));
            bVar.a("Content-Length", String.valueOf((i2 - i) + 1));
            bVar.a("Content-Range", format);
            bVar.a("Accept-Ranges", "bytes");
            bVar.a("Date", simpleDateFormat.format(new Date()));
            return bVar;
        } else if (i4 != 1 || (i3 = this.P) == null) {
            return null;
        } else {
            return i3.a(this.x, i, i2);
        }
    }

    public b a(String str, int i, int i2, boolean z) {
        String str2;
        if (!this.d || (str2 = this.j) == null || str2.length() == 0) {
            return null;
        }
        this.W.f().c(0);
        c(str);
        this.I = fa.a(0L, Long.MAX_VALUE);
        Map<String, List<String>> a2 = this.G.a(this.I, str, i, i2, z);
        if (a2 == null) {
            return null;
        }
        return new b(a2);
    }

    public void a() {
        String str;
        int i;
        long time = new Date().getTime();
        this.R = time;
        if (this.P != null && this.x != null && this.y != null && this.J.f146a != 6) {
            int i2 = ia.f220a;
            int i3 = i2 / 2;
            int i4 = i2 / 10;
            int d = this.E.d();
            int d2 = this.D.d();
            int d3 = this.C.d();
            if (this.m != null || !this.w) {
                LogUtil.d(LogUtil.TAG_IPFS_SDK, "CheckDataBuffer--->" + d + ConstantUtils.PLACEHOLDER_STR_ONE + d2 + ConstantUtils.PLACEHOLDER_STR_ONE + d3 + ConstantUtils.PLACEHOLDER_STR_ONE + this.C.c() + ConstantUtils.PLACEHOLDER_STR_ONE + this.E.b() + ConstantUtils.PLACEHOLDER_STR_ONE + this.D.b() + ConstantUtils.PLACEHOLDER_STR_ONE + this.J.f146a + ConstantUtils.PLACEHOLDER_STR_ONE + this.K.f178a);
                if (!(this.C.c() == this.E.b() || this.C.c() == this.D.b())) {
                    LogUtil.e(LogUtil.TAG_IPFS_SDK, "=====================================================>ERROR!!!!!!!!!!!!!!");
                    a.a().onException(new CodeState(CodeState.CODES.CODE_PACKAGE_ERROR, CodeState.MSGS.MSG_PACKAGE_ERROR, null));
                    int c = this.C.c();
                    this.E.a(c);
                    this.D.a(c);
                    ma b2 = this.P.b(this.y, c);
                    if (b2 != null) {
                        int b3 = c - b2.b();
                        int c2 = b2.c() - 1;
                        a(b2.e(), b3, c2, false);
                        b(b2.e(), c, this.z, false);
                        C0095d dVar = this.K;
                        dVar.f179b = b3;
                        dVar.c = c2;
                        dVar.d = b2;
                        dVar.a(1);
                        this.J.a(1);
                    }
                }
                if (this.z > 0 && (this.E.c() >= this.z || this.D.c() >= this.z)) {
                    r();
                    s();
                    this.J.a(6);
                    this.K.a(0);
                } else if (d <= i3 || this.K.f178a == 0) {
                    if (d3 < i3) {
                        if (this.K.f178a == 2) {
                            d(0);
                        }
                        if (this.J.f146a == 3) {
                            d(1);
                        }
                    }
                    if (d3 < i4 && this.J.f146a == 2 && this.K.f178a != 1 && (str = this.j) != null && str.length() != 0 && time >= this.v) {
                        double a2 = this.L.a();
                        LogUtil.d(LogUtil.TAG_IPFS_SDK, String.format("p2pLength under lowWater, check Speed: %.2fKB/s %.2fKB/s", Double.valueOf(a2), Double.valueOf(this.A)));
                        if (a2 < this.A) {
                            if (this.E.b() == this.C.c()) {
                                i = this.E.c();
                                this.D.a(i);
                            } else {
                                i = this.D.c();
                            }
                            ma b4 = this.P.b(this.y, i);
                            if (b4 != null) {
                                int b5 = i - b4.b();
                                int c3 = b4.c() - 1;
                                a(b4.e(), b5, c3, false);
                                C0095d dVar2 = this.K;
                                dVar2.f179b = b5;
                                dVar2.c = c3;
                                dVar2.d = b4;
                                dVar2.a(1);
                                this.J.a(1);
                                this.W.e();
                            }
                        }
                    }
                } else {
                    if (this.K.f178a == 1) {
                        r();
                    }
                    this.K.a(0);
                    this.J.a(2);
                }
            } else if (this.K.f178a == 0 && time >= this.v && d3 < i4) {
                int c4 = (this.E.b() == this.C.c() ? this.E : this.D).c();
                ma b6 = this.P.b(this.y, c4);
                if (b6 != null) {
                    int b7 = c4 - b6.b();
                    int c5 = b6.c() - 1;
                    this.D.a(c4);
                    a(b6.e(), b7, c5, false);
                    C0095d dVar3 = this.K;
                    dVar3.f179b = b7;
                    dVar3.c = c5;
                    dVar3.d = b6;
                    dVar3.a(1);
                }
            }
        }
    }

    public void a(int i) {
        h g = this.W.g();
        if (g != null) {
            g.a(3, System.currentTimeMillis());
            g.a(3, 0);
            this.W.j();
        }
        this.W.b(i);
    }

    public void a(long j) {
        b(new C0101j(16, Long.valueOf(j)));
    }

    public void a(long j, byte[] bArr, int i) {
        b(new C0101j(13, new C0100i(j, bArr, i)));
    }

    public void a(J j) {
        ArrayList<M> arrayList = this.l;
        if (!(arrayList == null || arrayList.size() == 0)) {
            for (int i = 0; i < this.l.size(); i++) {
                M m = this.l.get(i);
                if (m.f144a.compareTo(j.f138a) == 0) {
                    m.j = j.f139b;
                    m.k = j.c;
                    m.l = new Date().getTime();
                    return;
                }
            }
        }
    }

    public void a(M m) {
        int i;
        N n;
        ArrayList<M> arrayList = this.l;
        if (arrayList != null && arrayList.size() != 0) {
            long currentTimeMillis = System.currentTimeMillis();
            this.W.a(m.f144a, currentTimeMillis);
            this.W.b(m.g);
            h g = this.W.g();
            if (g != null) {
                g.a(1, currentTimeMillis);
                g.a(1, 0);
            }
            synchronized (this) {
                int i2 = this.J.f146a;
                s();
                this.m = m;
                this.F.a(m);
                this.J.g = -1L;
                this.J.e = currentTimeMillis;
                this.J.f = 0L;
                StringBuilder sb = new StringBuilder();
                sb.append("Nodehole Over!!!!");
                sb.append(this.m.toString());
                LogUtil.d(LogUtil.TAG_IPFS_SDK, sb.toString());
                if (this.P != null) {
                    if (!(this.x == null || this.x.length() == 0)) {
                        if (this.E.b() == this.C.c()) {
                            i = this.E.c();
                        } else {
                            i = this.D.c();
                            this.E.a(i);
                        }
                        int i3 = this.z;
                        int i4 = 2;
                        if (this.K.f178a == 1) {
                            b(this.x, i, i3, false);
                            n = this.J;
                            i4 = 1;
                        } else {
                            if (!(i2 == 5 || i2 == 2 || i2 == 3)) {
                                if (i2 == 0 && this.K.f178a == 0) {
                                    b(this.x, i, i3, false);
                                    n = this.J;
                                }
                            }
                            b(this.x, i, i3, false);
                            n = this.J;
                        }
                        n.a(i4);
                    }
                }
            }
        }
    }

    public void a(O o) {
        if (o.c == 2222) {
            String str = new String(o.d);
            LogUtil.d(LogUtil.TAG_IPFS_SDK, "Recv kcp msg!--->" + o.f148b + ConstantUtils.PLACEHOLDER_STR_ONE + str);
            try {
                JSONObject jSONObject = new JSONObject(str);
                jSONObject.getString("err_msg");
                if (jSONObject.getInt(NotificationCompat.CATEGORY_STATUS) != 0) {
                    s();
                    this.J.a(0);
                    int i = 0;
                    while (true) {
                        if (i >= this.l.size()) {
                            break;
                        }
                        M m = this.l.get(i);
                        if (m.f144a.compareTo(o.f148b) == 0) {
                            m.h = false;
                            break;
                        }
                        i++;
                    }
                    l();
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
    }

    public void a(U u, i iVar) {
        b(new C0101j(2, new C0099h(u, iVar)));
    }

    public void a(da daVar) {
        b(new C0101j(3, daVar));
    }

    public void a(C0099h hVar) {
        U u = hVar.f214a;
        this.f = u.i();
        this.j = u.a();
        this.n = u.c();
        this.o = (int) u.d();
        this.p = u.h();
        this.P = u.e();
        this.i = u.n();
        this.g = u.l();
        int length = this.g.length();
        if (length >= 12) {
            String substring = this.g.substring(12, length);
            String substring2 = this.g.substring(0, 12);
            this.h = (substring + substring2).getBytes();
        } else {
            this.h = this.g.getBytes();
        }
        this.r = u.j();
        this.s = u.g();
        this.t = u.k();
        this.u = u.b();
        this.W = hVar.f215b;
        this.l = u.f();
        this.k = new ArrayList<>();
        for (int i = 0; i < this.l.size(); i++) {
            M m = this.l.get(i);
            this.k.add(m.g.substring(m.g.lastIndexOf("_") + 1));
        }
        this.G.a(this.j, this.p);
        this.F.a(this.i, this.f, this.n, this.g, this.p);
        this.J.f = 0L;
        l();
        this.W.f().f(System.currentTimeMillis());
        long time = new Date().getTime();
        if (this.o >= this.r || this.l.size() == 0) {
            this.v = time;
            this.w = false;
            return;
        }
        this.v = time + (this.s * 1000);
        this.w = true;
    }

    public void a(C0100i iVar) {
        String str;
        this.W.a(iVar.c);
        if (this.I != iVar.f218a) {
            str = "Error cdn fetch ID:" + this.I + ConstantUtils.PLACEHOLDER_STR_ONE + iVar.f218a;
        } else if (this.K.f178a != 1) {
            str = "CDN not Running, Return directly!--------->" + this.K.f178a;
        } else {
            int a2 = a(iVar.f219b, iVar.c, 0);
            this.K.f179b += iVar.c;
            this.M.a(a2);
            synchronized (this) {
                e();
                a();
                d();
            }
            return;
        }
        LogUtil.i(LogUtil.TAG_IPFS_SDK, str);
    }

    public void a(C0101j jVar) {
        LogUtil.d(LogUtil.TAG_IPFS_SDK, "handleFetcherCmd-------------->" + jVar.f222a + ConstantUtils.PLACEHOLDER_STR_ONE + jVar.f223b + ConstantUtils.PLACEHOLDER_STR_ONE + this.J.f146a + ConstantUtils.PLACEHOLDER_STR_ONE + this.K.f178a);
        if (!jVar.f223b) {
            int i = jVar.f222a;
            if (i == 0) {
                i();
            } else if (i == 1) {
                h();
            } else if (i == 2) {
                a((C0099h) jVar.c);
            } else if (i == 3) {
                b((da) jVar.c);
            } else if (i == 5) {
                a((J) jVar.c);
            } else if (i != 7) {
                switch (i) {
                    case 11:
                        a((String) jVar.c);
                        return;
                    case 12:
                        a((C0102k) jVar.c);
                        return;
                    case 13:
                        a((C0100i) jVar.c);
                        return;
                    case 14:
                        b((C0100i) jVar.c);
                        return;
                    case 15:
                        a(((Integer) jVar.c).intValue());
                        return;
                    case 16:
                        b(((Long) jVar.c).longValue());
                        return;
                    case 17:
                        c(((Long) jVar.c).longValue());
                        return;
                    case 18:
                        g();
                        return;
                    case 19:
                        d(((Long) jVar.c).longValue());
                        return;
                    case 20:
                        a((O) jVar.c);
                        return;
                    case 21:
                        a((Boolean) jVar.c);
                        return;
                    default:
                        return;
                }
            } else {
                j();
            }
        }
    }

    public void a(C0102k kVar) {
        N n;
        synchronized (this) {
            if (this.d) {
                if (this.V.b(kVar.f224a)) {
                    int i = 1;
                    if (this.f != 1 || this.P != null) {
                        this.B = null;
                        a(kVar.f225b);
                        if (this.B == null) {
                            this.V.a((String) null, (b) null);
                            return;
                        }
                        this.x = kVar.f224a;
                        ma d = this.P.d(this.x);
                        if (d != null) {
                            String d2 = d.d();
                            int b2 = this.P.b(d2).b();
                            if (this.y == null || !this.y.equals(d2)) {
                                this.z = b2;
                                this.y = d2;
                                this.A = (this.z / this.P.c(this.y)) / 1024.0d;
                            }
                            StringBuilder sb = new StringBuilder();
                            sb.append("resourceName = ");
                            sb.append(this.x);
                            sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
                            sb.append(this.B.toString());
                            LogUtil.i(LogUtil.TAG_IPFS_SDK, sb.toString());
                            b a2 = a(this.B.f216a, this.B.f217b);
                            if (a2 == null) {
                                this.V.a(kVar.f224a, (b) null);
                            }
                            this.V.a(kVar.f224a, a2);
                            String b3 = a2.b("Content-Range");
                            int parseInt = Integer.parseInt(b3.substring(b3.indexOf(47) + 1));
                            if (this.B.f217b == -1) {
                                this.B.f217b = parseInt - 1;
                            }
                            int b4 = d.b() + this.B.f216a;
                            int b5 = this.B.f217b == -1 ? (d.b() + d.c()) - 1 : this.B.f217b + d.b();
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("request Info: ");
                            sb2.append(this.z);
                            sb2.append(ConstantUtils.PLACEHOLDER_STR_ONE);
                            sb2.append(parseInt);
                            sb2.append(ConstantUtils.PLACEHOLDER_STR_ONE);
                            sb2.append(b4);
                            sb2.append(ConstantUtils.PLACEHOLDER_STR_ONE);
                            sb2.append(b5);
                            sb2.append(ConstantUtils.PLACEHOLDER_STR_ONE);
                            sb2.append(this.C.b());
                            sb2.append(ConstantUtils.PLACEHOLDER_STR_ONE);
                            sb2.append(this.C.c());
                            LogUtil.d(LogUtil.TAG_IPFS_SDK, sb2.toString());
                            if (this.C.d() != 0 || this.C.b() != b4 || (this.J.f146a != 2 && this.K.f178a != 1)) {
                                e();
                                if (!this.C.b(b4)) {
                                    this.C.a(b4);
                                    e();
                                    if (!this.C.b(b4)) {
                                        this.C.a(b4);
                                        this.D.a(b4);
                                        this.E.a(b4);
                                        int b6 = b4 - d.b();
                                        int b7 = b5 - d.b();
                                        if (!(this.j == null || this.j.length() == 0)) {
                                            long time = new Date().getTime();
                                            if (time < this.v) {
                                                if (this.m != null) {
                                                    b(this.x, b4, b5, false);
                                                    this.J.a(2);
                                                }
                                                return;
                                            } else if (this.J.f146a == 0) {
                                                if (time >= this.v) {
                                                    a(this.x, b6, b7, false);
                                                    this.K.f179b = b6;
                                                    this.K.c = b7;
                                                    this.K.d = d;
                                                    this.K.a(1);
                                                }
                                                if (this.m != null) {
                                                    b(this.x, b4, b5, false);
                                                    n = this.J;
                                                    n.a(i);
                                                }
                                                return;
                                            } else {
                                                if (this.J.f146a == 1) {
                                                    if (time >= this.v) {
                                                        a(this.x, b6, b7, false);
                                                        this.K.f179b = b6;
                                                        this.K.c = b7;
                                                        this.K.d = d;
                                                        this.K.a(1);
                                                    }
                                                    b(this.x, b4, b5, false);
                                                } else {
                                                    if (!(this.J.f146a == 4 || this.J.f146a == 5)) {
                                                        b(this.x, b4, b5, false);
                                                        n = this.J;
                                                        i = 2;
                                                        n.a(i);
                                                    }
                                                    if (time >= this.v) {
                                                        a(this.x, b6, b7, false);
                                                        this.K.f179b = b6;
                                                        this.K.c = b7;
                                                        this.K.d = d;
                                                        this.K.a(1);
                                                    }
                                                }
                                                return;
                                            }
                                        }
                                        b(this.x, b4, b5, false);
                                        this.J.a(2);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public void a(Boolean bool) {
        this.d = bool.booleanValue();
        if (!this.d) {
            if (this.J.f146a == 2 || this.J.f146a == 1) {
                s();
                this.J.a(0);
            }
            if (this.K.f178a == 1) {
                r();
                this.K.a(0);
            }
            this.W.i();
            this.W.j();
        }
    }

    public void a(String str) {
        if (!this.d) {
            this.V.a(str, "");
        }
        I i = this.P;
        if (i == null) {
            try {
                Thread.sleep(500L);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            LogUtil.d(LogUtil.TAG_IPFS_SDK, "HlsList is null");
            b(str);
            return;
        }
        i.a(str, this.j);
        this.V.a(str, this.P.a(str));
        this.W.f().f(System.currentTimeMillis());
    }

    public void a(String str, int i, int i2, long j) {
        b(new C0101j(5, new J(str, i, i2, j)));
    }

    public void a(String str, Map<String, List<String>> map) {
        b(new C0101j(12, new C0102k(str, map)));
    }

    public void a(Map<String, List<String>> map) {
        List<String> list = map.get("range");
        List<String> list2 = map.get("Range");
        if (list != null) {
            list2 = list;
        }
        if (list2 == null || list2.size() == 0) {
            this.B = new ha(0, -1);
            return;
        }
        String[] split = list2.get(0).substring(6).trim().split(",");
        ha haVar = null;
        if (split.length > 0) {
            String[] split2 = split[0].split("-");
            haVar = new ha();
            if (split2.length == 2) {
                haVar.f216a = Integer.parseInt(split2[0]);
                haVar.f217b = Integer.parseInt(split2[1]);
            } else {
                haVar.f216a = Integer.parseInt(split2[0]);
                haVar.f217b = -1;
            }
        }
        this.B = haVar;
        LogUtil.d(LogUtil.TAG_IPFS_SDK_CZ, "currentRdRange = " + this.B);
    }

    public void a(boolean z) {
        b(new C0101j(21, Boolean.valueOf(z)));
    }

    public void b() {
        ArrayList<M> arrayList;
        if (this.m == null && !this.J.i && (arrayList = this.l) != null && arrayList.size() != 0) {
            long time = new Date().getTime();
            N n = this.J;
            long j = time - n.g;
            long j2 = time - n.h;
            boolean z = true;
            if (this.m != null || n.f < 9 || j2 <= 2000) {
                M m = null;
                M m2 = null;
                boolean z2 = true;
                for (int i = 0; i < this.l.size(); i++) {
                    M m3 = this.l.get(i);
                    if (m3.h) {
                        if (m3.l == 0) {
                            z = false;
                            z2 = false;
                        } else if (m3.j >= this.t || m3.k >= this.u) {
                            int i2 = m3.j;
                            if (i2 >= this.t * 2 || m3.k >= this.u) {
                                long j3 = m3.l;
                                if (j3 != 0 && (m == null || m.l > j3)) {
                                    m = m3;
                                }
                            } else if (m2 == null || m2.j > i2) {
                                m2 = m3;
                            }
                            z = false;
                        } else {
                            LogUtil.d(LogUtil.TAG_IPFS_SDK, "CheckP2P, set targetNode!-------------->1");
                            a(m3);
                            return;
                        }
                    }
                }
                if (z && j2 > 2000) {
                    this.J.h = time;
                    n();
                } else if (z2 || j > 1000) {
                    if (m2 != null) {
                        LogUtil.d(LogUtil.TAG_IPFS_SDK, "CheckP2P, set targetNode!---------------->2");
                        a(m2);
                    } else if (m != null) {
                        LogUtil.d(LogUtil.TAG_IPFS_SDK, "CheckP2P, set targetNode!---------------->3");
                        a(m);
                    } else if (j > 1000) {
                        N n2 = this.J;
                        long j4 = n2.f;
                        if (j4 < 9) {
                            n2.f = j4 + 1;
                            LogUtil.d(LogUtil.TAG_IPFS_SDK, "nodehole failed, try again!---->" + this.J.f);
                            l();
                        }
                    }
                }
            } else {
                h g = this.W.g();
                if (g != null) {
                    g.a(1, System.currentTimeMillis());
                    g.a(1, 1);
                    this.W.j();
                }
                this.J.h = time;
                n();
            }
        }
    }

    public void b(int i) {
        if (i == 0) {
            r();
            this.K.a(2);
        } else if (i == 1) {
            m();
            this.J.a(3);
        }
    }

    public void b(long j) {
        synchronized (this) {
            if (j == this.I) {
                if (this.K.f179b < this.K.c + 1) {
                    a(this.x, this.K.f179b, this.K.c, false);
                }
                ma maVar = this.K.d;
                if (this.K.f179b >= this.K.c + 1) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("This is cdn, Get Next TS!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!------>");
                    sb.append(this.K.d.e());
                    LogUtil.d(LogUtil.TAG_IPFS_SDK, sb.toString());
                    ma b2 = this.D.c() < this.E.c() ? this.P.b(this.y, this.E.c()) : this.P.a(this.y, maVar.a() + 1);
                    if (b2 != null) {
                        a(b2.e(), 0, b2.c() - 1, false);
                        this.K.d = b2;
                        this.K.f179b = 0;
                        this.K.c = b2.c() - 1;
                    }
                    if (b2 == null && maVar.a() + 1 == this.P.b(this.y).a()) {
                        s();
                        this.J.a(0);
                    }
                }
            }
        }
    }

    public void b(long j, byte[] bArr, int i) {
        b(new C0101j(14, new C0100i(j, bArr, i)));
    }

    public void b(da daVar) {
        i iVar;
        int i;
        d f = this.W.f();
        if (f != null) {
            int i2 = daVar.f198a;
            if (3004 == i2) {
                iVar = this.W;
                i = 3;
            } else if (3014 == i2) {
                iVar = this.W;
                i = 6;
            } else if (3006 == i2) {
                iVar = this.W;
                i = 2;
            }
            iVar.b(i);
        }
        String str = "";
        String str2 = str;
        String str3 = str2;
        String str4 = str3;
        String str5 = str4;
        for (int i3 = 0; i3 < this.l.size(); i3++) {
            f a2 = this.W.a(this.l.get(i3).f144a);
            if (a2 != null) {
                str = a2.f();
                str2 = a2.h();
                str3 = a2.b();
                str4 = a2.g();
                str5 = a2.a();
            }
        }
        this.l = daVar.f199b;
        this.W.c();
        if (this.l.size() == 0) {
            s();
            this.J.a(0);
            this.J.i = true;
            this.W.a(0);
            f.d(f.p() + 1);
            f.f(1);
            f.e(7);
            return;
        }
        this.k = new ArrayList<>();
        for (int i4 = 0; i4 < this.l.size(); i4++) {
            M m = this.l.get(i4);
            this.k.add(m.g.substring(m.g.lastIndexOf("_") + 1));
            f fVar = new f();
            fVar.c(str);
            fVar.e(str2);
            fVar.b(str3);
            fVar.d(str4);
            fVar.a(str5);
            fVar.f(m.g);
            fVar.g(m.f);
            this.W.a(m.f144a, fVar);
        }
        this.J.f = 0L;
        l();
    }

    public void b(C0100i iVar) {
        this.m.i = 0;
        this.J.e = new Date().getTime();
        if (iVar.f218a != this.H) {
            LogUtil.d(LogUtil.TAG_IPFS_SDK, "Error p2p fetch ID:" + this.H + ConstantUtils.PLACEHOLDER_STR_ONE + iVar.f218a);
        } else if (this.J.f146a != 2 && this.J.f146a != 1) {
            LogUtil.d(LogUtil.TAG_IPFS_SDK, "P2P Not Running, Return directly!------------>" + this.J.f146a);
        } else if (this.J.f146a == 3) {
            LogUtil.d(LogUtil.TAG_IPFS_SDK, "P2P paused, Return directly!");
        } else if (this.J.f146a == 5) {
            LogUtil.d(LogUtil.TAG_IPFS_SDK, "P2P lost, Return directly!");
        } else {
            this.L.a(a(iVar.f219b, iVar.c, 1));
            synchronized (this) {
                e();
                a();
                d();
            }
        }
    }

    public void b(C0101j jVar) {
        try {
            this.e.put(jVar);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public void b(String str) {
        b(new C0101j(11, str));
    }

    public void b(String str, int i, int i2, boolean z) {
        if (this.d) {
            if (this.m == null) {
                LogUtil.d(LogUtil.TAG_IPFS_SDK, "P2P No targetNode!!");
                return;
            }
            s();
            this.H = fa.a(0L, Long.MAX_VALUE);
            this.F.a(this.H, str, i, i2, z);
            this.J.e = new Date().getTime();
            h g = this.W.g();
            if (g != null) {
                g.b(3, System.currentTimeMillis());
            }
        }
    }

    public void c() {
        ArrayList<M> arrayList;
        long time = new Date().getTime();
        this.Q = time;
        if (this.P != null && (arrayList = this.l) != null && arrayList.size() != 0 && this.m != null && this.x != null && this.J.f146a != 6) {
            N n = this.J;
            if (time - n.e <= 4000) {
                return;
            }
            if (n.f146a != 2 && this.J.f146a != 3 && this.J.f146a != 1) {
                return;
            }
            if (this.E.c() < this.z) {
                s();
                this.J.a(5);
                LogUtil.d(LogUtil.TAG_IPFS_SDK, "P2P Lost Active!!!!!!!!!!!!!");
                d f = this.W.f();
                if (f != null) {
                    f.d(f.p() + 1);
                    f.f(1);
                    f.e(5);
                }
                h g = this.W.g();
                if (g != null) {
                    g.a(3, System.currentTimeMillis());
                    g.a(3, 1);
                    this.W.j();
                }
                M m = this.m;
                m.i++;
                if (m.i >= 5) {
                    m.h = false;
                }
                this.J.f = 0L;
                l();
                return;
            }
            this.J.a(6);
        }
    }

    public void c(int i) {
        b(new C0101j(15, Integer.valueOf(i)));
    }

    public void c(long j) {
        synchronized (this) {
            LogUtil.d(LogUtil.TAG_IPFS_SDK, "FetchDone!!!!!!!!!");
        }
    }

    public void c(String str) {
        this.I = -1L;
        this.G.a(str);
        for (C0101j jVar : this.e) {
            int i = jVar.f222a;
            if (i == 13 || i == 16) {
                jVar.f223b = true;
            }
        }
    }

    public void d() {
        if (this.m != null) {
            long time = new Date().getTime();
            this.S = time;
            N n = this.J;
            long j = time - n.d;
            if (n.f146a == 1 && j > 5000) {
                double a2 = this.L.a();
                double a3 = this.M.a();
                LogUtil.d(LogUtil.TAG_IPFS_SDK, String.format("P2PProbe-----------> s = %.2fKB/s, p = %.2fKB/s, c = %.2fKB/s", Double.valueOf(this.A), Double.valueOf(a2), Double.valueOf(a3)));
                double d = this.A;
                if (a2 >= d || a2 >= a3) {
                    r();
                    this.K.a(0);
                    this.J.a(2);
                    this.J.c = 0L;
                    this.W.d();
                    this.W.a(1);
                    this.W.f().c(1);
                    return;
                }
                int i = (a2 > a3 ? 1 : (a2 == a3 ? 0 : -1));
                if (i >= 0 || a3 < d) {
                    if (i < 0 && a3 < this.A) {
                        s();
                        this.J.a(4);
                        this.J.c++;
                        return;
                    }
                    return;
                }
            } else if (this.J.f146a == 4) {
                N n2 = this.J;
                if (j > n2.f147b * ((n2.c / 2) + 1)) {
                    int c = this.D.c();
                    this.E.a(c);
                    b(this.x, c, this.z, false);
                } else {
                    return;
                }
            } else {
                return;
            }
            this.J.a(1);
        }
    }

    public void d(int i) {
        int i2;
        LogUtil.d(LogUtil.TAG_IPFS_SDK, "Resume!!!!!!!!!!!----->" + i);
        if (i == 0) {
            if (this.E.b() == this.C.c()) {
                i2 = this.E.c();
                this.D.a(i2);
            } else {
                i2 = this.D.c();
            }
            ma b2 = this.P.b(this.y, i2);
            if (b2 != null) {
                int b3 = i2 - b2.b();
                int c = b2.c() - 1;
                a(b2.e(), b3, c, false);
                C0095d dVar = this.K;
                dVar.f179b = b3;
                dVar.c = c;
                dVar.d = b2;
                dVar.a(1);
            }
        }
        if (i == 1) {
            b(this.x, this.E.c(), this.z, false);
            this.J.a(2);
        }
    }

    public void d(long j) {
        if (this.H == j) {
            long time = new Date().getTime();
            this.J.e = time;
            LogUtil.d(LogUtil.TAG_IPFS_SDK, "Recv Heart!--->" + this.H + ConstantUtils.PLACEHOLDER_STR_ONE + j + ConstantUtils.PLACEHOLDER_STR_ONE + time + ConstantUtils.PLACEHOLDER_STR_ONE + this.J.e);
            if (time - this.T > 5000) {
                this.F.a();
                this.T = time;
            }
        }
    }

    public void e() {
        boolean z;
        if (!this.E.b(this.C.c())) {
            if (this.E.b() < this.C.c()) {
                Y y = this.E;
                y.a(y.c());
            }
            z = false;
        } else {
            z = true;
        }
        while (true) {
            int e = this.U.length > this.C.e() ? this.C.e() : this.U.length;
            if (e != 0) {
                int a2 = z ? this.E.a(this.U, e) : 0;
                if (a2 != 0) {
                    this.C.b(this.U, a2);
                } else {
                    if (this.D.b(this.C.c())) {
                        this.C.b(this.U, this.D.a(this.U, e));
                    } else if (this.D.b() < this.C.c()) {
                        Y y2 = this.D;
                        y2.a(y2.c());
                        return;
                    } else {
                        return;
                    }
                }
            } else {
                return;
            }
        }
    }

    public void e(long j) {
        b(new C0101j(17, Long.valueOf(j)));
    }

    public int f() {
        if (this.K.f178a == 1 && (this.J.f146a == 2 || this.J.f146a == 1 || this.J.f146a == 3 || this.J.f146a == 5)) {
            return 2;
        }
        if (this.K.f178a == 1) {
            return 0;
        }
        return (this.J.f146a == 2 || this.J.f146a == 3 || this.J.f146a == 5) ? 1 : 3;
    }

    public void f(long j) {
        b(new C0101j(19, Long.valueOf(j)));
    }

    public void g() {
        LogUtil.d(LogUtil.TAG_IPFS_SDK, "NetworkChange!!!!!!!!!!!!!!");
        n();
    }

    public void h() {
        if (!this.J.i) {
            LogUtil.d(LogUtil.TAG_IPFS_SDK, "handleQueryResource2!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
            M b2 = P2PUdpUtil.a().b();
            if (b2 == null) {
                LogUtil.i(LogUtil.TAG_IPFS_SDK, "P2P not ready!!!!!!!!!!");
                try {
                    Thread.sleep(300L);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                b(new C0101j(1, null));
                return;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(DatabaseFieldConfigLoader.FIELD_NAME_VERSION, "v2");
            linkedHashMap.put("url", this.i);
            linkedHashMap.put("token", this.g);
            linkedHashMap.put("p2pID", b2.f144a);
            linkedHashMap.put("localIP", b2.f145b);
            linkedHashMap.put("localPort", Integer.valueOf(b2.c));
            linkedHashMap.put("natIP", b2.d);
            linkedHashMap.put("natPort", Integer.valueOf(b2.e));
            linkedHashMap.put("filterNodes", this.k);
            String jSONObject = new JSONObject(linkedHashMap).toString();
            LogUtil.d(LogUtil.TAG_IPFS_SDK, "QueryResource: " + jSONObject);
            byte[] a2 = C0092a.a(jSONObject.getBytes(), this.h);
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put(DatabaseFieldConfigLoader.FIELD_NAME_VERSION, "v2");
            linkedHashMap2.put("token", this.g);
            linkedHashMap2.put("data", new String(a2));
            String jSONObject2 = new JSONObject(linkedHashMap2).toString();
            HashMap hashMap = new HashMap();
            hashMap.put("Content-Type", "application/json; charset=UTF-8");
            hashMap.put("Connection", MainFragment.CLOSE_EVENT);
            C0107p.a().a(0, H.c, "POST", hashMap, jSONObject2, new C0096e(this));
        }
    }

    public void i() {
        this.J.a();
        this.K.a();
        this.D.a(0);
        this.E.a(0);
        this.C.a(0);
        this.L.b();
        this.M.b();
        this.N.b();
        this.P = null;
        this.k = null;
        this.l = null;
        this.m = null;
        this.x = null;
        this.y = null;
        this.z = 0;
        this.A = 0.0d;
    }

    public void j() {
        synchronized (this) {
            this.f210a.set(true);
            if (this.K.f178a != 0) {
                r();
            }
            if (this.J.f146a != 0) {
                s();
            }
            if (this.W != null) {
                this.W.i();
                this.W.j();
                this.W.h();
            }
            i();
            StringBuilder sb = new StringBuilder();
            sb.append("Play stop!!!");
            sb.append(toString());
            sb.append(",this.needExit = ");
            sb.append(this.f210a);
            LogUtil.d(LogUtil.TAG_IPFS_SDK_CZ, sb.toString());
            this.c.set(false);
        }
    }

    public void k() {
        b(new C0101j(18, null));
    }

    public void l() {
        ArrayList<M> arrayList = this.l;
        if (!(arrayList == null || arrayList.size() == 0)) {
            this.m = null;
            long currentTimeMillis = System.currentTimeMillis();
            h g = this.W.g();
            if (g != null) {
                g.b(1, currentTimeMillis);
            }
            LogUtil.d(LogUtil.TAG_IPFS_SDK, "Nodehole Begin!!!!!");
            this.J.g = new Date().getTime();
            for (int i = 0; i < this.l.size(); i++) {
                M m = this.l.get(i);
                m.l = 0L;
                if (m.h) {
                    P2PUdpUtil.a().a(m.f144a, new C0097f(this));
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("type", 0);
                    linkedHashMap.put(DatabaseFieldConfigLoader.FIELD_NAME_ID, P2PUdpUtil.a().c());
                    linkedHashMap.put("verify", "");
                    linkedHashMap.put("data", "");
                    linkedHashMap.put("targetId", m.f144a);
                    String jSONObject = new JSONObject(linkedHashMap).toString();
                    this.W.b(m.f144a, currentTimeMillis);
                    P2PUdpUtil.a().a(jSONObject.getBytes(), m);
                }
            }
        }
    }

    public void m() {
        LogUtil.d(LogUtil.TAG_IPFS_SDK, "puaseP2PFetchter");
        this.F.b();
    }

    public void n() {
        b(new C0101j(1, null));
    }

    public void o() {
        b(new C0101j(0, null));
    }

    public void p() {
        while (this.c.get()) {
            try {
                Thread.sleep(20L);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        this.e.clear();
        new Thread(this).start();
        LogUtil.i(LogUtil.TAG_IPFS_SDK, "DataFetcherWapper start!!!!!!!!!!!");
    }

    public void q() {
        this.c.set(true);
        this.e.clear();
        b(new C0101j(7, null));
    }

    public void r() {
        this.I = -1L;
        this.G.b();
        for (C0101j jVar : this.e) {
            int i = jVar.f222a;
            if (i == 13 || i == 16) {
                jVar.f223b = true;
            }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.Q = new Date().getTime();
            this.R = new Date().getTime();
            while (!this.f210a.get()) {
                if (this.f211b.get()) {
                    i();
                    this.f211b.set(false);
                }
                if (this.W != null && this.d) {
                    this.W.b();
                }
                b();
                C0101j jVar = null;
                try {
                    jVar = this.e.poll(100L, TimeUnit.MILLISECONDS);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                if (jVar != null) {
                    a(jVar);
                }
                synchronized (this) {
                    long time = new Date().getTime();
                    if (time - this.Q > 100) {
                        c();
                    }
                    if (time - this.R > 100) {
                        e();
                        a();
                    }
                    if (time - this.S > 50) {
                        d();
                    }
                }
            }
            this.f210a.set(false);
            LogUtil.i(LogUtil.TAG_IPFS_SDK, "DataFetcherWapper exit!!!!!!!!!");
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void s() {
        this.H = -1L;
        this.F.c();
        for (C0101j jVar : this.e) {
            int i = jVar.f222a;
            if (i == 14 || i == 17) {
                jVar.f223b = true;
            }
        }
    }
}

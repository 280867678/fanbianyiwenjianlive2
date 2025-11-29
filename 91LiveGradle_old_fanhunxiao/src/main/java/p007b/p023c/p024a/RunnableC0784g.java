package p007b.p023c.p024a;

import android.support.p002v4.app.NotificationCompat;
import com.gen.p060mh.webapp_extensions.fragments.MainFragment;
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
import p007b.p012b.p013a.p016c.C0642b;
import p007b.p023c.p024a.p025a.C0749a;
import p007b.p023c.p024a.p028d.C0763d;
import p007b.p023c.p024a.p028d.C0765f;
import p007b.p023c.p024a.p028d.C0767h;
import p007b.p023c.p024a.p028d.C0768i;

/* renamed from: b.c.a.g */
public class RunnableC0784g implements Runnable {

    /* renamed from: A */
    public double f636A;

    /* renamed from: B */
    public C0787ha f637B;

    /* renamed from: C */
    public C0746Y f638C;

    /* renamed from: D */
    public C0746Y f639D;

    /* renamed from: E */
    public C0746Y f640E;

    /* renamed from: F */
    public C0734L f641F = new C0734L(this);

    /* renamed from: G */
    public C0754c f642G = new C0754c(this);

    /* renamed from: H */
    public long f643H;

    /* renamed from: I */
    public long f644I;

    /* renamed from: J */
    public C0736N f645J;

    /* renamed from: K */
    public C0758d f646K;

    /* renamed from: L */
    public C0795la f647L;

    /* renamed from: M */
    public C0795la f648M;

    /* renamed from: N */
    public C0795la f649N;

    /* renamed from: P */
    public C0731I f650P;

    /* renamed from: Q */
    public long f651Q;

    /* renamed from: R */
    public long f652R;

    /* renamed from: S */
    public long f653S;

    /* renamed from: T */
    public long f654T;

    /* renamed from: U */
    public byte[] f655U;

    /* renamed from: V */
    public C0750aa f656V;

    /* renamed from: W */
    public C0768i f657W;

    /* renamed from: a */
    public AtomicBoolean f658a = new AtomicBoolean(false);

    /* renamed from: b */
    public AtomicBoolean f659b = new AtomicBoolean(false);

    /* renamed from: c */
    public AtomicBoolean f660c = new AtomicBoolean(false);

    /* renamed from: d */
    public boolean f661d = true;

    /* renamed from: e */
    public BlockingQueue<C0790j> f662e = new LinkedBlockingDeque();

    /* renamed from: f */
    public int f663f;

    /* renamed from: g */
    public String f664g;

    /* renamed from: h */
    public byte[] f665h;

    /* renamed from: i */
    public String f666i;

    /* renamed from: j */
    public String f667j;

    /* renamed from: k */
    public ArrayList<String> f668k;

    /* renamed from: l */
    public ArrayList<C0735M> f669l;

    /* renamed from: m */
    public C0735M f670m;

    /* renamed from: n */
    public String f671n;

    /* renamed from: o */
    public int f672o;

    /* renamed from: p */
    public String f673p;

    /* renamed from: r */
    public long f674r;

    /* renamed from: s */
    public int f675s;

    /* renamed from: t */
    public int f676t;

    /* renamed from: u */
    public int f677u;

    /* renamed from: v */
    public long f678v;

    /* renamed from: w */
    public boolean f679w;

    /* renamed from: x */
    public String f680x;

    /* renamed from: y */
    public String f681y;

    /* renamed from: z */
    public int f682z;

    public RunnableC0784g(C0750aa aaVar) {
        this.f656V = aaVar;
        this.f638C = new C0746Y();
        this.f639D = new C0746Y();
        this.f640E = new C0746Y();
        this.f643H = -1;
        this.f644I = -1;
        this.f645J = new C0736N();
        this.f646K = new C0758d();
        this.f647L = new C0795la(5);
        this.f648M = new C0795la(5);
        this.f649N = new C0795la(50);
        this.f650P = null;
        this.f652R = -1;
        this.f651Q = -1;
        this.f653S = -1;
        this.f654T = -1;
        this.f655U = new byte[65536];
        this.f657W = null;
    }

    /* renamed from: a */
    public int mo11725a(byte[] bArr, int i) {
        synchronized (this) {
            if (this.f658a.get()) {
                return -1;
            }
            if (this.f637B != null) {
                if (this.f637B.f688a < this.f637B.f689b + 1) {
                    int i2 = (this.f637B.f689b - this.f637B.f688a) + 1;
                    if (i > i2) {
                        i = i2;
                    }
                    int a = this.f638C.mo11558a(bArr, i);
                    this.f649N.mo11793a(a);
                    this.f637B.f688a += a;
                    return a;
                }
            }
            return -1;
        }
    }

    /* renamed from: a */
    public int mo11726a(byte[] bArr, int i, int i2) {
        int b;
        String str;
        if (i2 == 0) {
            b = this.f639D.mo11562b(bArr, i);
            if (!this.f639D.mo11560a()) {
                return b;
            }
            str = "CDN buf is full!!!!!!!!!!!";
        } else if (i2 != 1) {
            return 0;
        } else {
            b = this.f640E.mo11562b(bArr, i);
            if (!this.f640E.mo11560a()) {
                return b;
            }
            str = "P2P buf is full!!!!!!!!!!!";
        }
        LogUtil.m3267d(LogUtil.TAG_IPFS_SDK, str);
        mo11749b(i2);
        return b;
    }

    /* renamed from: a */
    public C0642b mo11727a(int i, int i2) {
        C0731I i3;
        int i4 = this.f663f;
        if (i4 == 0) {
            C0642b bVar = new C0642b();
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("E, d MMM yyyy HH:mm:ss 'GMT'", Locale.CHINA);
            if (i2 == -1) {
                i2 = this.f672o - 1;
            }
            String format = String.format("bytes %d-%d/%d", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(this.f672o));
            bVar.mo11329a("Content-Length", String.valueOf((i2 - i) + 1));
            bVar.mo11329a("Content-Range", format);
            bVar.mo11329a("Accept-Ranges", "bytes");
            bVar.mo11329a("Date", simpleDateFormat.format(new Date()));
            return bVar;
        } else if (i4 != 1 || (i3 = this.f650P) == null) {
            return null;
        } else {
            return i3.mo11500a(this.f680x, i, i2);
        }
    }

    /* renamed from: a */
    public C0642b mo11728a(String str, int i, int i2, boolean z) {
        String str2;
        if (!this.f661d || (str2 = this.f667j) == null || str2.length() == 0) {
            return null;
        }
        this.f657W.mo11700f().mo11626c(0);
        mo11760c(str);
        this.f644I = C0783fa.m706a(0, Long.MAX_VALUE);
        Map<String, List<String>> a = this.f642G.mo11577a(this.f644I, str, i, i2, z);
        if (a == null) {
            return null;
        }
        return new C0642b(a);
    }

    /* renamed from: a */
    public void mo11729a() {
        String str;
        int i;
        long time = new Date().getTime();
        this.f652R = time;
        if (this.f650P != null && this.f680x != null && this.f681y != null && this.f645J.f412a != 6) {
            int i2 = C0789ia.f693a;
            int i3 = i2 / 2;
            int i4 = i2 / 10;
            int d = this.f640E.mo11565d();
            int d2 = this.f639D.mo11565d();
            int d3 = this.f638C.mo11565d();
            if (this.f670m != null || !this.f679w) {
                LogUtil.m3267d(LogUtil.TAG_IPFS_SDK, "CheckDataBuffer--->" + d + ConstantUtils.PLACEHOLDER_STR_ONE + d2 + ConstantUtils.PLACEHOLDER_STR_ONE + d3 + ConstantUtils.PLACEHOLDER_STR_ONE + this.f638C.mo11564c() + ConstantUtils.PLACEHOLDER_STR_ONE + this.f640E.mo11561b() + ConstantUtils.PLACEHOLDER_STR_ONE + this.f639D.mo11561b() + ConstantUtils.PLACEHOLDER_STR_ONE + this.f645J.f412a + ConstantUtils.PLACEHOLDER_STR_ONE + this.f646K.f515a);
                if (!(this.f638C.mo11564c() == this.f640E.mo11561b() || this.f638C.mo11564c() == this.f639D.mo11561b())) {
                    LogUtil.m3268e(LogUtil.TAG_IPFS_SDK, "=====================================================>ERROR!!!!!!!!!!!!!!");
                    C0749a.m517a().onException(new CodeState(CodeState.CODES.CODE_PACKAGE_ERROR, CodeState.MSGS.MSG_PACKAGE_ERROR, null));
                    int c = this.f638C.mo11564c();
                    this.f640E.mo11559a(c);
                    this.f639D.mo11559a(c);
                    C0797ma b = this.f650P.mo11506b(this.f681y, c);
                    if (b != null) {
                        int b2 = c - b.mo11804b();
                        int c2 = b.mo11805c() - 1;
                        mo11728a(b.mo11807e(), b2, c2, false);
                        mo11756b(b.mo11807e(), c, this.f682z, false);
                        C0758d dVar = this.f646K;
                        dVar.f516b = b2;
                        dVar.f517c = c2;
                        dVar.f518d = b;
                        dVar.mo11600a(1);
                        this.f645J.mo11525a(1);
                    }
                }
                if (this.f682z > 0 && (this.f640E.mo11564c() >= this.f682z || this.f639D.mo11564c() >= this.f682z)) {
                    mo11779r();
                    mo11781s();
                    this.f645J.mo11525a(6);
                    this.f646K.mo11600a(0);
                } else if (d <= i3 || this.f646K.f515a == 0) {
                    if (d3 < i3) {
                        if (this.f646K.f515a == 2) {
                            mo11762d(0);
                        }
                        if (this.f645J.f412a == 3) {
                            mo11762d(1);
                        }
                    }
                    if (d3 < i4 && this.f645J.f412a == 2 && this.f646K.f515a != 1 && (str = this.f667j) != null && str.length() != 0 && time >= this.f678v) {
                        double a = this.f647L.mo11792a();
                        LogUtil.m3267d(LogUtil.TAG_IPFS_SDK, String.format("p2pLength under lowWater, check Speed: %.2fKB/s %.2fKB/s", Double.valueOf(a), Double.valueOf(this.f636A)));
                        if (a < this.f636A) {
                            if (this.f640E.mo11561b() == this.f638C.mo11564c()) {
                                i = this.f640E.mo11564c();
                                this.f639D.mo11559a(i);
                            } else {
                                i = this.f639D.mo11564c();
                            }
                            C0797ma b3 = this.f650P.mo11506b(this.f681y, i);
                            if (b3 != null) {
                                int b4 = i - b3.mo11804b();
                                int c3 = b3.mo11805c() - 1;
                                mo11728a(b3.mo11807e(), b4, c3, false);
                                C0758d dVar2 = this.f646K;
                                dVar2.f516b = b4;
                                dVar2.f517c = c3;
                                dVar2.f518d = b3;
                                dVar2.mo11600a(1);
                                this.f645J.mo11525a(1);
                                this.f657W.mo11699e();
                            }
                        }
                    }
                } else {
                    if (this.f646K.f515a == 1) {
                        mo11779r();
                    }
                    this.f646K.mo11600a(0);
                    this.f645J.mo11525a(2);
                }
            } else if (this.f646K.f515a == 0 && time >= this.f678v && d3 < i4) {
                int c4 = (this.f640E.mo11561b() == this.f638C.mo11564c() ? this.f640E : this.f639D).mo11564c();
                C0797ma b5 = this.f650P.mo11506b(this.f681y, c4);
                if (b5 != null) {
                    int b6 = c4 - b5.mo11804b();
                    int c5 = b5.mo11805c() - 1;
                    this.f639D.mo11559a(c4);
                    mo11728a(b5.mo11807e(), b6, c5, false);
                    C0758d dVar3 = this.f646K;
                    dVar3.f516b = b6;
                    dVar3.f517c = c5;
                    dVar3.f518d = b5;
                    dVar3.mo11600a(1);
                }
            }
        }
    }

    /* renamed from: a */
    public void mo11730a(int i) {
        C0767h g = this.f657W.mo11701g();
        if (g != null) {
            g.mo11672a(3, System.currentTimeMillis());
            g.mo11671a(3, 0);
            this.f657W.mo11704j();
        }
        this.f657W.mo11692b((long) i);
    }

    /* renamed from: a */
    public void mo11731a(long j) {
        mo11754b(new C0790j(16, Long.valueOf(j)));
    }

    /* renamed from: a */
    public void mo11732a(long j, byte[] bArr, int i) {
        mo11754b(new C0790j(13, new C0788i(j, bArr, i)));
    }

    /* renamed from: a */
    public void mo11733a(C0732J j) {
        ArrayList<C0735M> arrayList = this.f669l;
        if (!(arrayList == null || arrayList.size() == 0)) {
            for (int i = 0; i < this.f669l.size(); i++) {
                C0735M m = this.f669l.get(i);
                if (m.f400a.compareTo(j.f380a) == 0) {
                    m.f409j = j.f381b;
                    m.f410k = j.f382c;
                    m.f411l = new Date().getTime();
                    return;
                }
            }
        }
    }

    /* renamed from: a */
    public void mo11734a(C0735M m) {
        int i;
        C0736N n;
        ArrayList<C0735M> arrayList = this.f669l;
        if (arrayList != null && arrayList.size() != 0) {
            long currentTimeMillis = System.currentTimeMillis();
            this.f657W.mo11688a(m.f400a, currentTimeMillis);
            this.f657W.mo11693b(m.f406g);
            C0767h g = this.f657W.mo11701g();
            if (g != null) {
                g.mo11672a(1, currentTimeMillis);
                g.mo11671a(1, 0);
            }
            synchronized (this) {
                int i2 = this.f645J.f412a;
                mo11781s();
                this.f670m = m;
                this.f641F.mo11518a(m);
                this.f645J.f418g = -1;
                this.f645J.f416e = currentTimeMillis;
                this.f645J.f417f = 0;
                LogUtil.m3267d(LogUtil.TAG_IPFS_SDK, "Nodehole Over!!!!" + this.f670m.toString());
                if (this.f650P != null) {
                    if (this.f680x != null && this.f680x.length() != 0) {
                        if (this.f640E.mo11561b() == this.f638C.mo11564c()) {
                            i = this.f640E.mo11564c();
                        } else {
                            i = this.f639D.mo11564c();
                            this.f640E.mo11559a(i);
                        }
                        int i3 = this.f682z;
                        int i4 = 2;
                        if (this.f646K.f515a == 1) {
                            mo11756b(this.f680x, i, i3, false);
                            n = this.f645J;
                            i4 = 1;
                        } else {
                            if (i2 == 5 || i2 == 2 || i2 == 3) {
                                mo11756b(this.f680x, i, i3, false);
                            } else {
                                if (i2 == 0 && this.f646K.f515a == 0) {
                                    mo11756b(this.f680x, i, i3, false);
                                }
                            }
                            n = this.f645J;
                        }
                        n.mo11525a(i4);
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public void mo11735a(C0737O o) {
        if (o.f422c == 2222) {
            String str = new String(o.f423d);
            LogUtil.m3267d(LogUtil.TAG_IPFS_SDK, "Recv kcp msg!--->" + o.f421b + ConstantUtils.PLACEHOLDER_STR_ONE + str);
            try {
                JSONObject jSONObject = new JSONObject(str);
                jSONObject.getString("err_msg");
                if (jSONObject.getInt(NotificationCompat.CATEGORY_STATUS) != 0) {
                    mo11781s();
                    this.f645J.mo11525a(0);
                    int i = 0;
                    while (true) {
                        if (i >= this.f669l.size()) {
                            break;
                        }
                        C0735M m = this.f669l.get(i);
                        if (m.f400a.compareTo(o.f421b) == 0) {
                            m.f407h = false;
                            break;
                        }
                        i++;
                    }
                    mo11773l();
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public void mo11736a(C0742U u, C0768i iVar) {
        mo11754b(new C0790j(2, new C0786h(u, iVar)));
    }

    /* renamed from: a */
    public void mo11737a(C0772da daVar) {
        mo11754b(new C0790j(3, daVar));
    }

    /* renamed from: a */
    public void mo11738a(C0786h hVar) {
        C0742U u = hVar.f686a;
        this.f663f = u.mo11539i();
        this.f667j = u.mo11531a();
        this.f671n = u.mo11533c();
        this.f672o = (int) u.mo11534d();
        this.f673p = u.mo11538h();
        this.f650P = u.mo11535e();
        this.f666i = u.mo11544n();
        this.f664g = u.mo11542l();
        int length = this.f664g.length();
        if (length >= 12) {
            String substring = this.f664g.substring(12, length);
            String substring2 = this.f664g.substring(0, 12);
            this.f665h = (substring + substring2).getBytes();
        } else {
            this.f665h = this.f664g.getBytes();
        }
        this.f674r = u.mo11540j();
        this.f675s = u.mo11537g();
        this.f676t = u.mo11541k();
        this.f677u = u.mo11532b();
        this.f657W = hVar.f687b;
        this.f669l = u.mo11536f();
        this.f668k = new ArrayList<>();
        for (int i = 0; i < this.f669l.size(); i++) {
            C0735M m = this.f669l.get(i);
            this.f668k.add(m.f406g.substring(m.f406g.lastIndexOf("_") + 1));
        }
        this.f642G.mo11582a(this.f667j, this.f673p);
        this.f641F.mo11519a(this.f666i, this.f663f, this.f671n, this.f664g, this.f673p);
        this.f645J.f417f = 0;
        mo11773l();
        this.f657W.mo11700f().mo11633f(System.currentTimeMillis());
        long time = new Date().getTime();
        if (((long) this.f672o) >= this.f674r || this.f669l.size() == 0) {
            this.f678v = time;
            this.f679w = false;
            return;
        }
        this.f678v = time + ((long) (this.f675s * 1000));
        this.f679w = true;
    }

    /* renamed from: a */
    public void mo11739a(C0788i iVar) {
        String str;
        this.f657W.mo11687a((long) iVar.f692c);
        if (this.f644I != iVar.f690a) {
            str = "Error cdn fetch ID:" + this.f644I + ConstantUtils.PLACEHOLDER_STR_ONE + iVar.f690a;
        } else if (this.f646K.f515a != 1) {
            str = "CDN not Running, Return directly!--------->" + this.f646K.f515a;
        } else {
            int a = mo11726a(iVar.f691b, iVar.f692c, 0);
            this.f646K.f516b += iVar.f692c;
            this.f648M.mo11793a(a);
            synchronized (this) {
                mo11764e();
                mo11729a();
                mo11761d();
            }
            return;
        }
        LogUtil.m3269i(LogUtil.TAG_IPFS_SDK, str);
    }

    /* renamed from: a */
    public void mo11740a(C0790j jVar) {
        LogUtil.m3267d(LogUtil.TAG_IPFS_SDK, "handleFetcherCmd-------------->" + jVar.f699a + ConstantUtils.PLACEHOLDER_STR_ONE + jVar.f700b + ConstantUtils.PLACEHOLDER_STR_ONE + this.f645J.f412a + ConstantUtils.PLACEHOLDER_STR_ONE + this.f646K.f515a);
        if (!jVar.f700b) {
            int i = jVar.f699a;
            if (i == 0) {
                mo11770i();
            } else if (i == 1) {
                mo11769h();
            } else if (i == 2) {
                mo11738a((C0786h) jVar.f701c);
            } else if (i == 3) {
                mo11752b((C0772da) jVar.f701c);
            } else if (i == 5) {
                mo11733a((C0732J) jVar.f701c);
            } else if (i != 7) {
                switch (i) {
                    case 11:
                        mo11743a((String) jVar.f701c);
                        return;
                    case 12:
                        mo11741a((C0792k) jVar.f701c);
                        return;
                    case 13:
                        mo11739a((C0788i) jVar.f701c);
                        return;
                    case 14:
                        mo11753b((C0788i) jVar.f701c);
                        return;
                    case 15:
                        mo11730a(((Integer) jVar.f701c).intValue());
                        return;
                    case 16:
                        mo11750b(((Long) jVar.f701c).longValue());
                        return;
                    case 17:
                        mo11759c(((Long) jVar.f701c).longValue());
                        return;
                    case 18:
                        mo11768g();
                        return;
                    case 19:
                        mo11763d(((Long) jVar.f701c).longValue());
                        return;
                    case 20:
                        mo11735a((C0737O) jVar.f701c);
                        return;
                    case 21:
                        mo11742a((Boolean) jVar.f701c);
                        return;
                    default:
                        return;
                }
            } else {
                mo11771j();
            }
        }
    }

    /* renamed from: a */
    public void mo11741a(C0792k kVar) {
        C0736N n;
        synchronized (this) {
            if (this.f661d) {
                if (this.f656V.mo11575b(kVar.f702a)) {
                    int i = 1;
                    if (this.f663f != 1 || this.f650P != null) {
                        this.f637B = null;
                        mo11746a(kVar.f703b);
                        if (this.f637B == null) {
                            this.f656V.mo11570a((String) null, (C0642b) null);
                            return;
                        }
                        this.f680x = kVar.f702a;
                        C0797ma d = this.f650P.mo11508d(this.f680x);
                        if (d != null) {
                            String d2 = d.mo11806d();
                            int b = this.f650P.mo11505b(d2).mo11813b();
                            if (this.f681y == null || !this.f681y.equals(d2)) {
                                this.f682z = b;
                                this.f681y = d2;
                                this.f636A = ((double) (((float) this.f682z) / this.f650P.mo11507c(this.f681y))) / 1024.0d;
                            }
                            LogUtil.m3269i(LogUtil.TAG_IPFS_SDK, "resourceName = " + this.f680x + ConstantUtils.PLACEHOLDER_STR_ONE + this.f637B.toString());
                            C0642b a = mo11727a(this.f637B.f688a, this.f637B.f689b);
                            if (a == null) {
                                this.f656V.mo11570a(kVar.f702a, (C0642b) null);
                            }
                            this.f656V.mo11570a(kVar.f702a, a);
                            String b2 = a.mo11333b("Content-Range");
                            int parseInt = Integer.parseInt(b2.substring(b2.indexOf(47) + 1));
                            if (this.f637B.f689b == -1) {
                                this.f637B.f689b = parseInt - 1;
                            }
                            int b3 = d.mo11804b() + this.f637B.f688a;
                            int b4 = this.f637B.f689b == -1 ? (d.mo11804b() + d.mo11805c()) - 1 : this.f637B.f689b + d.mo11804b();
                            LogUtil.m3267d(LogUtil.TAG_IPFS_SDK, "request Info: " + this.f682z + ConstantUtils.PLACEHOLDER_STR_ONE + parseInt + ConstantUtils.PLACEHOLDER_STR_ONE + b3 + ConstantUtils.PLACEHOLDER_STR_ONE + b4 + ConstantUtils.PLACEHOLDER_STR_ONE + this.f638C.mo11561b() + ConstantUtils.PLACEHOLDER_STR_ONE + this.f638C.mo11564c());
                            if (this.f638C.mo11565d() != 0 || this.f638C.mo11561b() != b3 || (this.f645J.f412a != 2 && this.f646K.f515a != 1)) {
                                mo11764e();
                                if (!this.f638C.mo11563b(b3)) {
                                    this.f638C.mo11559a(b3);
                                    mo11764e();
                                    if (!this.f638C.mo11563b(b3)) {
                                        this.f638C.mo11559a(b3);
                                        this.f639D.mo11559a(b3);
                                        this.f640E.mo11559a(b3);
                                        int b5 = b3 - d.mo11804b();
                                        int b6 = b4 - d.mo11804b();
                                        if (this.f667j == null || this.f667j.length() == 0) {
                                            mo11756b(this.f680x, b3, b4, false);
                                            this.f645J.mo11525a(2);
                                            return;
                                        }
                                        long time = new Date().getTime();
                                        if (time < this.f678v) {
                                            if (this.f670m != null) {
                                                mo11756b(this.f680x, b3, b4, false);
                                                this.f645J.mo11525a(2);
                                            }
                                            return;
                                        }
                                        if (this.f645J.f412a == 0) {
                                            if (time >= this.f678v) {
                                                mo11728a(this.f680x, b5, b6, false);
                                                this.f646K.f516b = b5;
                                                this.f646K.f517c = b6;
                                                this.f646K.f518d = d;
                                                this.f646K.mo11600a(1);
                                            }
                                            if (this.f670m != null) {
                                                mo11756b(this.f680x, b3, b4, false);
                                                n = this.f645J;
                                            }
                                        }
                                        if (this.f645J.f412a == 1) {
                                            if (time >= this.f678v) {
                                                mo11728a(this.f680x, b5, b6, false);
                                                this.f646K.f516b = b5;
                                                this.f646K.f517c = b6;
                                                this.f646K.f518d = d;
                                                this.f646K.mo11600a(1);
                                            }
                                            mo11756b(this.f680x, b3, b4, false);
                                        } else if (this.f645J.f412a != 4 && this.f645J.f412a != 5) {
                                            mo11756b(this.f680x, b3, b4, false);
                                            n = this.f645J;
                                            i = 2;
                                        } else if (time >= this.f678v) {
                                            mo11728a(this.f680x, b5, b6, false);
                                            this.f646K.f516b = b5;
                                            this.f646K.f517c = b6;
                                            this.f646K.f518d = d;
                                            this.f646K.mo11600a(1);
                                        }
                                        n.mo11525a(i);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public void mo11742a(Boolean bool) {
        this.f661d = bool.booleanValue();
        if (!this.f661d) {
            if (this.f645J.f412a == 2 || this.f645J.f412a == 1) {
                mo11781s();
                this.f645J.mo11525a(0);
            }
            if (this.f646K.f515a == 1) {
                mo11779r();
                this.f646K.mo11600a(0);
            }
            this.f657W.mo11703i();
            this.f657W.mo11704j();
        }
    }

    /* renamed from: a */
    public void mo11743a(String str) {
        if (!this.f661d) {
            this.f656V.mo11571a(str, "");
        }
        C0731I i = this.f650P;
        if (i == null) {
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            LogUtil.m3267d(LogUtil.TAG_IPFS_SDK, "HlsList is null");
            mo11755b(str);
            return;
        }
        i.mo11504a(str, this.f667j);
        this.f656V.mo11571a(str, this.f650P.mo11502a(str));
        this.f657W.mo11700f().mo11633f(System.currentTimeMillis());
    }

    /* renamed from: a */
    public void mo11744a(String str, int i, int i2, long j) {
        mo11754b(new C0790j(5, new C0732J(str, i, i2, j)));
    }

    /* renamed from: a */
    public void mo11745a(String str, Map<String, List<String>> map) {
        mo11754b(new C0790j(12, new C0792k(str, map)));
    }

    /* renamed from: a */
    public void mo11746a(Map<String, List<String>> map) {
        List<String> list = map.get("range");
        List<String> list2 = map.get("Range");
        if (list != null) {
            list2 = list;
        }
        if (list2 == null || list2.size() == 0) {
            this.f637B = new C0787ha(0, -1);
            return;
        }
        String[] split = list2.get(0).substring(6).trim().split(",");
        C0787ha haVar = null;
        if (split.length > 0) {
            String[] split2 = split[0].split("-");
            haVar = new C0787ha();
            if (split2.length == 2) {
                haVar.f688a = Integer.parseInt(split2[0]);
                haVar.f689b = Integer.parseInt(split2[1]);
            } else {
                haVar.f688a = Integer.parseInt(split2[0]);
                haVar.f689b = -1;
            }
        }
        this.f637B = haVar;
        LogUtil.m3267d(LogUtil.TAG_IPFS_SDK_CZ, "currentRdRange = " + this.f637B);
    }

    /* renamed from: a */
    public void mo11747a(boolean z) {
        mo11754b(new C0790j(21, Boolean.valueOf(z)));
    }

    /* renamed from: b */
    public void mo11748b() {
        ArrayList<C0735M> arrayList;
        if (this.f670m == null && !this.f645J.f420i && (arrayList = this.f669l) != null && arrayList.size() != 0) {
            long time = new Date().getTime();
            C0736N n = this.f645J;
            long j = time - n.f418g;
            long j2 = time - n.f419h;
            boolean z = true;
            if (this.f670m != null || n.f417f < 9 || j2 <= 2000) {
                C0735M m = null;
                C0735M m2 = null;
                boolean z2 = true;
                for (int i = 0; i < this.f669l.size(); i++) {
                    C0735M m3 = this.f669l.get(i);
                    if (m3.f407h) {
                        if (m3.f411l == 0) {
                            z = false;
                            z2 = false;
                        } else if (m3.f409j >= this.f676t || m3.f410k >= this.f677u) {
                            int i2 = m3.f409j;
                            if (i2 >= this.f676t * 2 || m3.f410k >= this.f677u) {
                                long j3 = m3.f411l;
                                if (j3 != 0 && (m == null || m.f411l > j3)) {
                                    m = m3;
                                }
                            } else if (m2 == null || m2.f409j > i2) {
                                m2 = m3;
                            }
                            z = false;
                        } else {
                            LogUtil.m3267d(LogUtil.TAG_IPFS_SDK, "CheckP2P, set targetNode!-------------->1");
                            mo11734a(m3);
                            return;
                        }
                    }
                }
                if (z && j2 > 2000) {
                    this.f645J.f419h = time;
                    mo11775n();
                } else if (z2 || j > 1000) {
                    if (m2 != null) {
                        LogUtil.m3267d(LogUtil.TAG_IPFS_SDK, "CheckP2P, set targetNode!---------------->2");
                        mo11734a(m2);
                    } else if (m != null) {
                        LogUtil.m3267d(LogUtil.TAG_IPFS_SDK, "CheckP2P, set targetNode!---------------->3");
                        mo11734a(m);
                    } else if (j > 1000) {
                        C0736N n2 = this.f645J;
                        long j4 = n2.f417f;
                        if (j4 < 9) {
                            n2.f417f = j4 + 1;
                            LogUtil.m3267d(LogUtil.TAG_IPFS_SDK, "nodehole failed, try again!---->" + this.f645J.f417f);
                            mo11773l();
                        }
                    }
                }
            } else {
                C0767h g = this.f657W.mo11701g();
                if (g != null) {
                    g.mo11672a(1, System.currentTimeMillis());
                    g.mo11671a(1, 1);
                    this.f657W.mo11704j();
                }
                this.f645J.f419h = time;
                mo11775n();
            }
        }
    }

    /* renamed from: b */
    public void mo11749b(int i) {
        if (i == 0) {
            mo11779r();
            this.f646K.mo11600a(2);
        } else if (i == 1) {
            mo11774m();
            this.f645J.mo11525a(3);
        }
    }

    /* renamed from: b */
    public void mo11750b(long j) {
        synchronized (this) {
            if (j == this.f644I) {
                if (this.f646K.f516b < this.f646K.f517c + 1) {
                    mo11728a(this.f680x, this.f646K.f516b, this.f646K.f517c, false);
                }
                C0797ma maVar = this.f646K.f518d;
                if (this.f646K.f516b >= this.f646K.f517c + 1) {
                    LogUtil.m3267d(LogUtil.TAG_IPFS_SDK, "This is cdn, Get Next TS!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!------>" + this.f646K.f518d.mo11807e());
                    C0797ma b = this.f639D.mo11564c() < this.f640E.mo11564c() ? this.f650P.mo11506b(this.f681y, this.f640E.mo11564c()) : this.f650P.mo11501a(this.f681y, maVar.mo11803a() + 1);
                    if (b != null) {
                        mo11728a(b.mo11807e(), 0, b.mo11805c() - 1, false);
                        this.f646K.f518d = b;
                        this.f646K.f516b = 0;
                        this.f646K.f517c = b.mo11805c() - 1;
                    }
                    if (b == null && maVar.mo11803a() + 1 == this.f650P.mo11505b(this.f681y).mo11808a()) {
                        mo11781s();
                        this.f645J.mo11525a(0);
                    }
                }
            }
        }
    }

    /* renamed from: b */
    public void mo11751b(long j, byte[] bArr, int i) {
        mo11754b(new C0790j(14, new C0788i(j, bArr, i)));
    }

    /* renamed from: b */
    public void mo11752b(C0772da daVar) {
        C0768i iVar;
        int i;
        C0763d f = this.f657W.mo11700f();
        if (f != null) {
            int i2 = daVar.f605a;
            if (3004 == i2) {
                iVar = this.f657W;
                i = 3;
            } else if (3014 == i2) {
                iVar = this.f657W;
                i = 6;
            } else if (3006 == i2) {
                iVar = this.f657W;
                i = 2;
            }
            iVar.mo11691b(i);
        }
        String str = "";
        String str2 = str;
        String str3 = str2;
        String str4 = str3;
        String str5 = str4;
        for (int i3 = 0; i3 < this.f669l.size(); i3++) {
            C0765f a = this.f657W.mo11683a(this.f669l.get(i3).f400a);
            if (a != null) {
                str = a.mo11612f();
                str2 = a.mo11614h();
                str3 = a.mo11603b();
                str4 = a.mo11613g();
                str5 = a.mo11601a();
            }
        }
        this.f669l = daVar.f606b;
        this.f657W.mo11695c();
        if (this.f669l.size() == 0) {
            mo11781s();
            this.f645J.mo11525a(0);
            this.f645J.f420i = true;
            this.f657W.mo11685a(0);
            f.mo11628d(f.mo11642p() + 1);
            f.mo11632f(1);
            f.mo11630e(7);
            return;
        }
        this.f668k = new ArrayList<>();
        for (int i4 = 0; i4 < this.f669l.size(); i4++) {
            C0735M m = this.f669l.get(i4);
            this.f668k.add(m.f406g.substring(m.f406g.lastIndexOf("_") + 1));
            C0765f fVar = new C0765f();
            fVar.mo11606c(str);
            fVar.mo11611e(str2);
            fVar.mo11604b(str3);
            fVar.mo11609d(str4);
            fVar.mo11602a(str5);
            fVar.mo11660f(m.f406g);
            fVar.mo11661g(m.f405f);
            this.f657W.mo11689a(m.f400a, fVar);
        }
        this.f645J.f417f = 0;
        mo11773l();
    }

    /* renamed from: b */
    public void mo11753b(C0788i iVar) {
        this.f670m.f408i = 0;
        this.f645J.f416e = new Date().getTime();
        if (iVar.f690a != this.f643H) {
            LogUtil.m3267d(LogUtil.TAG_IPFS_SDK, "Error p2p fetch ID:" + this.f643H + ConstantUtils.PLACEHOLDER_STR_ONE + iVar.f690a);
        } else if (this.f645J.f412a != 2 && this.f645J.f412a != 1) {
            LogUtil.m3267d(LogUtil.TAG_IPFS_SDK, "P2P Not Running, Return directly!------------>" + this.f645J.f412a);
        } else if (this.f645J.f412a == 3) {
            LogUtil.m3267d(LogUtil.TAG_IPFS_SDK, "P2P paused, Return directly!");
        } else if (this.f645J.f412a == 5) {
            LogUtil.m3267d(LogUtil.TAG_IPFS_SDK, "P2P lost, Return directly!");
        } else {
            this.f647L.mo11793a(mo11726a(iVar.f691b, iVar.f692c, 1));
            synchronized (this) {
                mo11764e();
                mo11729a();
                mo11761d();
            }
        }
    }

    /* renamed from: b */
    public void mo11754b(C0790j jVar) {
        try {
            this.f662e.put(jVar);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    /* renamed from: b */
    public void mo11755b(String str) {
        mo11754b(new C0790j(11, str));
    }

    /* renamed from: b */
    public void mo11756b(String str, int i, int i2, boolean z) {
        if (this.f661d) {
            if (this.f670m == null) {
                LogUtil.m3267d(LogUtil.TAG_IPFS_SDK, "P2P No targetNode!!");
                return;
            }
            mo11781s();
            this.f643H = C0783fa.m706a(0, Long.MAX_VALUE);
            this.f641F.mo11513a(this.f643H, str, i, i2, z);
            this.f645J.f416e = new Date().getTime();
            C0767h g = this.f657W.mo11701g();
            if (g != null) {
                g.mo11673b(3, System.currentTimeMillis());
            }
        }
    }

    /* renamed from: c */
    public void mo11757c() {
        ArrayList<C0735M> arrayList;
        long time = new Date().getTime();
        this.f651Q = time;
        if (this.f650P != null && (arrayList = this.f669l) != null && arrayList.size() != 0 && this.f670m != null && this.f680x != null && this.f645J.f412a != 6) {
            C0736N n = this.f645J;
            if (time - n.f416e <= 4000) {
                return;
            }
            if (n.f412a != 2 && this.f645J.f412a != 3 && this.f645J.f412a != 1) {
                return;
            }
            if (this.f640E.mo11564c() < this.f682z) {
                mo11781s();
                this.f645J.mo11525a(5);
                LogUtil.m3267d(LogUtil.TAG_IPFS_SDK, "P2P Lost Active!!!!!!!!!!!!!");
                C0763d f = this.f657W.mo11700f();
                if (f != null) {
                    f.mo11628d(f.mo11642p() + 1);
                    f.mo11632f(1);
                    f.mo11630e(5);
                }
                C0767h g = this.f657W.mo11701g();
                if (g != null) {
                    g.mo11672a(3, System.currentTimeMillis());
                    g.mo11671a(3, 1);
                    this.f657W.mo11704j();
                }
                C0735M m = this.f670m;
                m.f408i++;
                if (m.f408i >= 5) {
                    m.f407h = false;
                }
                this.f645J.f417f = 0;
                mo11773l();
                return;
            }
            this.f645J.mo11525a(6);
        }
    }

    /* renamed from: c */
    public void mo11758c(int i) {
        mo11754b(new C0790j(15, Integer.valueOf(i)));
    }

    /* renamed from: c */
    public void mo11759c(long j) {
        synchronized (this) {
            LogUtil.m3267d(LogUtil.TAG_IPFS_SDK, "FetchDone!!!!!!!!!");
        }
    }

    /* renamed from: c */
    public void mo11760c(String str) {
        this.f644I = -1;
        this.f642G.mo11581a(str);
        for (C0790j jVar : this.f662e) {
            int i = jVar.f699a;
            if (i == 13 || i == 16) {
                jVar.f700b = true;
            }
        }
    }

    /* renamed from: d */
    public void mo11761d() {
        if (this.f670m != null) {
            long time = new Date().getTime();
            this.f653S = time;
            C0736N n = this.f645J;
            long j = time - n.f415d;
            if (n.f412a == 1 && j > 5000) {
                double a = this.f647L.mo11792a();
                double a2 = this.f648M.mo11792a();
                LogUtil.m3267d(LogUtil.TAG_IPFS_SDK, String.format("P2PProbe-----------> s = %.2fKB/s, p = %.2fKB/s, c = %.2fKB/s", Double.valueOf(this.f636A), Double.valueOf(a), Double.valueOf(a2)));
                double d = this.f636A;
                if (a >= d || a >= a2) {
                    mo11779r();
                    this.f646K.mo11600a(0);
                    this.f645J.mo11525a(2);
                    this.f645J.f414c = 0;
                    this.f657W.mo11697d();
                    this.f657W.mo11685a(1);
                    this.f657W.mo11700f().mo11626c(1);
                    return;
                }
                int i = (a > a2 ? 1 : (a == a2 ? 0 : -1));
                if (i >= 0 || a2 < d) {
                    if (i < 0 && a2 < this.f636A) {
                        mo11781s();
                        this.f645J.mo11525a(4);
                        this.f645J.f414c++;
                        return;
                    }
                    return;
                }
            } else if (this.f645J.f412a == 4) {
                C0736N n2 = this.f645J;
                if (j > n2.f413b * ((n2.f414c / 2) + 1)) {
                    int c = this.f639D.mo11564c();
                    this.f640E.mo11559a(c);
                    mo11756b(this.f680x, c, this.f682z, false);
                } else {
                    return;
                }
            } else {
                return;
            }
            this.f645J.mo11525a(1);
        }
    }

    /* renamed from: d */
    public void mo11762d(int i) {
        int i2;
        LogUtil.m3267d(LogUtil.TAG_IPFS_SDK, "Resume!!!!!!!!!!!----->" + i);
        if (i == 0) {
            if (this.f640E.mo11561b() == this.f638C.mo11564c()) {
                i2 = this.f640E.mo11564c();
                this.f639D.mo11559a(i2);
            } else {
                i2 = this.f639D.mo11564c();
            }
            C0797ma b = this.f650P.mo11506b(this.f681y, i2);
            if (b != null) {
                int b2 = i2 - b.mo11804b();
                int c = b.mo11805c() - 1;
                mo11728a(b.mo11807e(), b2, c, false);
                C0758d dVar = this.f646K;
                dVar.f516b = b2;
                dVar.f517c = c;
                dVar.f518d = b;
                dVar.mo11600a(1);
            }
        }
        if (i == 1) {
            mo11756b(this.f680x, this.f640E.mo11564c(), this.f682z, false);
            this.f645J.mo11525a(2);
        }
    }

    /* renamed from: d */
    public void mo11763d(long j) {
        if (this.f643H == j) {
            long time = new Date().getTime();
            this.f645J.f416e = time;
            LogUtil.m3267d(LogUtil.TAG_IPFS_SDK, "Recv Heart!--->" + this.f643H + ConstantUtils.PLACEHOLDER_STR_ONE + j + ConstantUtils.PLACEHOLDER_STR_ONE + time + ConstantUtils.PLACEHOLDER_STR_ONE + this.f645J.f416e);
            if (time - this.f654T > 5000) {
                this.f641F.mo11514a();
                this.f654T = time;
            }
        }
    }

    /* renamed from: e */
    public void mo11764e() {
        boolean z;
        if (!this.f640E.mo11563b(this.f638C.mo11564c())) {
            if (this.f640E.mo11561b() < this.f638C.mo11564c()) {
                C0746Y y = this.f640E;
                y.mo11559a(y.mo11564c());
            }
            z = false;
        } else {
            z = true;
        }
        while (true) {
            int e = this.f655U.length > this.f638C.mo11566e() ? this.f638C.mo11566e() : this.f655U.length;
            if (e != 0) {
                int a = z ? this.f640E.mo11558a(this.f655U, e) : 0;
                if (a != 0) {
                    this.f638C.mo11562b(this.f655U, a);
                } else {
                    if (this.f639D.mo11563b(this.f638C.mo11564c())) {
                        this.f638C.mo11562b(this.f655U, this.f639D.mo11558a(this.f655U, e));
                    } else if (this.f639D.mo11561b() < this.f638C.mo11564c()) {
                        C0746Y y2 = this.f639D;
                        y2.mo11559a(y2.mo11564c());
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

    /* renamed from: e */
    public void mo11765e(long j) {
        mo11754b(new C0790j(17, Long.valueOf(j)));
    }

    /* renamed from: f */
    public int mo11766f() {
        if (this.f646K.f515a == 1 && (this.f645J.f412a == 2 || this.f645J.f412a == 1 || this.f645J.f412a == 3 || this.f645J.f412a == 5)) {
            return 2;
        }
        if (this.f646K.f515a == 1) {
            return 0;
        }
        return (this.f645J.f412a == 2 || this.f645J.f412a == 3 || this.f645J.f412a == 5) ? 1 : 3;
    }

    /* renamed from: f */
    public void mo11767f(long j) {
        mo11754b(new C0790j(19, Long.valueOf(j)));
    }

    /* renamed from: g */
    public void mo11768g() {
        LogUtil.m3267d(LogUtil.TAG_IPFS_SDK, "NetworkChange!!!!!!!!!!!!!!");
        mo11775n();
    }

    /* renamed from: h */
    public void mo11769h() {
        if (!this.f645J.f420i) {
            LogUtil.m3267d(LogUtil.TAG_IPFS_SDK, "handleQueryResource2!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
            C0735M b = P2PUdpUtil.m3273a().mo53755b();
            if (b == null) {
                LogUtil.m3269i(LogUtil.TAG_IPFS_SDK, "P2P not ready!!!!!!!!!!");
                try {
                    Thread.sleep(300);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                mo11754b(new C0790j(1, null));
                return;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(DatabaseFieldConfigLoader.FIELD_NAME_VERSION, "v2");
            linkedHashMap.put("url", this.f666i);
            linkedHashMap.put("token", this.f664g);
            linkedHashMap.put("p2pID", b.f400a);
            linkedHashMap.put("localIP", b.f401b);
            linkedHashMap.put("localPort", Integer.valueOf(b.f402c));
            linkedHashMap.put("natIP", b.f403d);
            linkedHashMap.put("natPort", Integer.valueOf(b.f404e));
            linkedHashMap.put("filterNodes", this.f668k);
            String jSONObject = new JSONObject(linkedHashMap).toString();
            LogUtil.m3267d(LogUtil.TAG_IPFS_SDK, "QueryResource: " + jSONObject);
            byte[] a = C0748a.m516a(jSONObject.getBytes(), this.f665h);
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put(DatabaseFieldConfigLoader.FIELD_NAME_VERSION, "v2");
            linkedHashMap2.put("token", this.f664g);
            linkedHashMap2.put("data", new String(a));
            String jSONObject2 = new JSONObject(linkedHashMap2).toString();
            HashMap hashMap = new HashMap();
            hashMap.put("Content-Type", "application/json; charset=UTF-8");
            hashMap.put("Connection", MainFragment.CLOSE_EVENT);
            C0801p.m798a().mo11820a(0, C0730H.f367c, "POST", hashMap, jSONObject2, new C0773e(this));
        }
    }

    /* renamed from: i */
    public void mo11770i() {
        this.f645J.mo11524a();
        this.f646K.mo11599a();
        this.f639D.mo11559a(0);
        this.f640E.mo11559a(0);
        this.f638C.mo11559a(0);
        this.f647L.mo11795b();
        this.f648M.mo11795b();
        this.f649N.mo11795b();
        this.f650P = null;
        this.f668k = null;
        this.f669l = null;
        this.f670m = null;
        this.f680x = null;
        this.f681y = null;
        this.f682z = 0;
        this.f636A = 0.0d;
    }

    /* renamed from: j */
    public void mo11771j() {
        synchronized (this) {
            this.f658a.set(true);
            if (this.f646K.f515a != 0) {
                mo11779r();
            }
            if (this.f645J.f412a != 0) {
                mo11781s();
            }
            if (this.f657W != null) {
                this.f657W.mo11703i();
                this.f657W.mo11704j();
                this.f657W.mo11702h();
            }
            mo11770i();
            LogUtil.m3267d(LogUtil.TAG_IPFS_SDK_CZ, "Play stop!!!" + toString() + ",this.needExit = " + this.f658a);
            this.f660c.set(false);
        }
    }

    /* renamed from: k */
    public void mo11772k() {
        mo11754b(new C0790j(18, null));
    }

    /* renamed from: l */
    public void mo11773l() {
        ArrayList<C0735M> arrayList = this.f669l;
        if (!(arrayList == null || arrayList.size() == 0)) {
            this.f670m = null;
            long currentTimeMillis = System.currentTimeMillis();
            C0767h g = this.f657W.mo11701g();
            if (g != null) {
                g.mo11673b(1, currentTimeMillis);
            }
            LogUtil.m3267d(LogUtil.TAG_IPFS_SDK, "Nodehole Begin!!!!!");
            this.f645J.f418g = new Date().getTime();
            for (int i = 0; i < this.f669l.size(); i++) {
                C0735M m = this.f669l.get(i);
                m.f411l = 0;
                if (m.f407h) {
                    P2PUdpUtil.m3273a().mo53750a(m.f400a, new C0782f(this));
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("type", 0);
                    linkedHashMap.put(DatabaseFieldConfigLoader.FIELD_NAME_ID, P2PUdpUtil.m3273a().mo53756c());
                    linkedHashMap.put("verify", "");
                    linkedHashMap.put("data", "");
                    linkedHashMap.put("targetId", m.f400a);
                    String jSONObject = new JSONObject(linkedHashMap).toString();
                    this.f657W.mo11694b(m.f400a, currentTimeMillis);
                    P2PUdpUtil.m3273a().mo53752a(jSONObject.getBytes(), m);
                }
            }
        }
    }

    /* renamed from: m */
    public void mo11774m() {
        LogUtil.m3267d(LogUtil.TAG_IPFS_SDK, "puaseP2PFetchter");
        this.f641F.mo11520b();
    }

    /* renamed from: n */
    public void mo11775n() {
        mo11754b(new C0790j(1, null));
    }

    /* renamed from: o */
    public void mo11776o() {
        mo11754b(new C0790j(0, null));
    }

    /* renamed from: p */
    public void mo11777p() {
        while (this.f660c.get()) {
            try {
                Thread.sleep(20);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        this.f662e.clear();
        new Thread(this).start();
        LogUtil.m3269i(LogUtil.TAG_IPFS_SDK, "DataFetcherWapper start!!!!!!!!!!!");
    }

    /* renamed from: q */
    public void mo11778q() {
        this.f660c.set(true);
        this.f662e.clear();
        mo11754b(new C0790j(7, null));
    }

    /* renamed from: r */
    public void mo11779r() {
        this.f644I = -1;
        this.f642G.mo11583b();
        for (C0790j jVar : this.f662e) {
            int i = jVar.f699a;
            if (i == 13 || i == 16) {
                jVar.f700b = true;
            }
        }
    }

    public void run() {
        try {
            this.f651Q = new Date().getTime();
            this.f652R = new Date().getTime();
            while (!this.f658a.get()) {
                if (this.f659b.get()) {
                    mo11770i();
                    this.f659b.set(false);
                }
                if (this.f657W != null && this.f661d) {
                    this.f657W.mo11690b();
                }
                mo11748b();
                C0790j jVar = null;
                try {
                    jVar = this.f662e.poll(100, TimeUnit.MILLISECONDS);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                if (jVar != null) {
                    mo11740a(jVar);
                }
                synchronized (this) {
                    long time = new Date().getTime();
                    if (time - this.f651Q > 100) {
                        mo11757c();
                    }
                    if (time - this.f652R > 100) {
                        mo11764e();
                        mo11729a();
                    }
                    if (time - this.f653S > 50) {
                        mo11761d();
                    }
                }
            }
            this.f658a.set(false);
            LogUtil.m3269i(LogUtil.TAG_IPFS_SDK, "DataFetcherWapper exit!!!!!!!!!");
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: s */
    public void mo11781s() {
        this.f643H = -1;
        this.f641F.mo11522c();
        for (C0790j jVar : this.f662e) {
            int i = jVar.f699a;
            if (i == 14 || i == 17) {
                jVar.f700b = true;
            }
        }
    }
}

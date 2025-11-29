package com.duoduo.media;

import android.annotation.SuppressLint;
import android.media.AudioManager;
import com.duoduo.data.model.j;
import com.duoduo.data.model.r;
import com.duoduo.data.model.t;
import com.duoduo.dj.App;
import com.duoduo.media.b;
import com.duoduo.media.e;
import com.duoduo.util.NetworkStateUtil;
import com.duoduo.util.c0;
import com.duoduo.util.f0;
import com.duoduo.util.k0;
import com.duoduo.util.o0;
import com.duoduo.util.p;
import com.duoduo.util.p0;
import com.duoduo.util.w;
import com.pgl.sys.ces.out.ISdkLite;
import d.e.b.f.a0.e;
import d.e.b.g.h;
import d.e.c.f;
import i.b.a.o;
import java.util.Timer;
import java.util.TimerTask;

/* compiled from: AudioPlayerImpl.java */
@SuppressLint({"NewApi"})
/* loaded from: classes.dex */
public class a implements h {
    private static a A = null;
    private static boolean B = false;
    private static String x = "播放";
    private static final long y = 30;
    private static final long z = 524288;

    /* renamed from: c  reason: collision with root package name */
    private String f3985c;

    /* renamed from: d  reason: collision with root package name */
    private Timer f3986d;

    /* renamed from: e  reason: collision with root package name */
    private TimerTask f3987e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f3988f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f3989g;

    /* renamed from: h  reason: collision with root package name */
    private long f3990h;

    /* renamed from: i  reason: collision with root package name */
    private long f3991i;

    /* renamed from: j  reason: collision with root package name */
    private long f3992j;

    /* renamed from: k  reason: collision with root package name */
    private long f3993k;
    private long l;
    private com.duoduo.media.c n;
    private boolean o;
    private boolean p;
    private AudioManager q;
    private int t;
    private int u;
    private d w;

    /* renamed from: a  reason: collision with root package name */
    private long f3983a = 245760;
    private j m = j.STOPPED;
    private int r = 0;
    private int s = 0;
    private b.AbstractC0085b v = new c(this, null);

    /* renamed from: b  reason: collision with root package name */
    private com.duoduo.media.b f3984b = new k();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AudioPlayerImpl.java */
    /* renamed from: com.duoduo.media.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0084a extends TimerTask {
        C0084a() {
        }

        /* renamed from: ًًًٌٍٍَُِِِِّّٕٖٜٟٕٟٟٖٕٟٕٕٙٚٝٔٙٚ٘ٝٗٞٞٚٚٞ  reason: not valid java name and contains not printable characters */
        private static int m2905(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 2049836561;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌَُُُِّّْْْْٜٜٖٜٟٓٝٞٔ٘ٔٔٞ٘ٚٙٞٓٞٓٚٛٚٞٚٛٛ  reason: not valid java name and contains not printable characters */
        private static String m2906(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 16192));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 24965));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 31301));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            int d2;
            try {
                if (a.this.m == j.PLAYING) {
                    if (a.this.f3984b != null && a.this.n.c() != null && (d2 = a.this.f3984b.d()) != 0) {
                        a.this.n.f4005a = d2;
                        int duration = a.this.getDuration();
                        a.this.a(duration, d2);
                        a.this.f3993k = a.this.a(a.this.n.c().p, d2, duration, a.this.f3992j);
                    } else {
                        return;
                    }
                }
                if (a.this.f3991i != 0 && a.this.f3991i != a.this.f3992j && a.this.f3991i - a.this.f3993k < a.z && a.this.f3989g) {
                    com.duoduo.util.v0.a.a(a.x, m2906("㼮懪稱ﾖ㼦懼穥ﾛ㼯懲稫ﾓ㼯懤稡\uffdf㼢懪稩ﾜ㼫憥稬ﾑ㽠懱稬ﾒ㼥懷穫").intern());
                    d.e.c.c.e().b(a.this.k());
                }
                if (a.this.f3991i - a.this.f3993k > a.this.f3983a && a.this.f3989g) {
                    if (a.this.m == j.BUFFERING) {
                        a.this.a(j.PREPARING);
                        a.this.f3984b.m();
                        a.this.f3990h = a.this.f3991i;
                        com.duoduo.util.v0.a.c(a.x, m2906("淠\ueef8㑎뇿煪Ђ㒳趸哵憤穤\uffde㽡憤穤\uffde㽡憤穤\uffde㽡憤穤\uffde㽡").intern());
                    } else if (a.this.m == j.SEEKING) {
                        a.this.a(j.PREPARING);
                        a.this.f3984b.a((int) a.this.l);
                        a.this.l = 0L;
                        a.this.f3990h = a.this.f3991i;
                        com.duoduo.util.v0.a.c(a.x, m2906("㼳懠稠ﾔ㽠㨉ᡕó淠\ueef8㑎뇿煪Ђ㒳趸哵憤穤\uffde㽡憤穤\uffde㽡憤穤\uffde㽡憤穤\uffde㽡").intern());
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AudioPlayerImpl.java */
    /* loaded from: classes.dex */
    public class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ j f3995a;

        b(j jVar) {
            this.f3995a = jVar;
        }

        /* renamed from: ًٌٍٍَََُِِّْٜٖٕٟٖٜٔ٘ٓٓٛٔٝٓٛٔ٘ٞٙ٘ٓٗٛٗٔٚٛٔ  reason: not valid java name and contains not printable characters */
        private static int m2907(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 427289176;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٌٌٍٍََُُُُِِّّْْْْٖٕٜٜٖٜٖٜٟٜٓٗٝٝٔٛٛٗٚٛ  reason: not valid java name and contains not printable characters */
        private static String m2908(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 38355));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 32195));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 7013));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // java.lang.Runnable
        public void run() {
            h.c().a(this.f3995a);
        }
    }

    /* compiled from: AudioPlayerImpl.java */
    /* loaded from: classes.dex */
    private class c implements b.AbstractC0085b {
        private c() {
        }

        /* renamed from: ًٌٌٌٍٍَََُِّّّٖٖٜٜٟٕٕٖ٘ٙٗٛٚٚٙٔٝٙٛٓ٘ٗٙٓ٘ٚ  reason: not valid java name and contains not printable characters */
        private static int m2909(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-273649872);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ٌٍٍَََُُُُِِّّّّْٟٜٖٜٜٕٙٙٙٙٝٞٓٝٙٞٚٙٞٞٞٔٚ  reason: not valid java name and contains not printable characters */
        private static String m2910(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 21098));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 14337));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 56818));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // com.duoduo.media.b.AbstractC0085b
        public void a(j jVar) {
            com.duoduo.util.v0.a.a(m2910("㛇崿\uddb6ﾚ刈㡴\udd95").intern(), "" + jVar);
            if (jVar != j.PAUSED) {
                a.this.a(jVar);
                if (jVar == j.ERROR) {
                    a aVar = a.this;
                    i iVar = i.MEDIA_PLAYER_ERROR;
                    Exception exc = new Exception(m2910("刅㡯\udda1ﾋ刋㡵\udd97ﾼ刂㡠\udd9cﾘ刏").intern());
                    aVar.a(iVar, exc, m2910("刹㡵\udd93ﾋ刏㠻").intern() + jVar.toString());
                }
            }
            if (jVar == j.PLAYING) {
                com.duoduo.util.v0.a.c(a.x, m2910("刺㡍\uddb3ﾦ刣㡏\uddb5").intern());
                a.this.f3989g = true;
                a.this.r = 0;
                a aVar2 = a.this;
                aVar2.b(aVar2.t, a.this.u);
            } else if (jVar == j.PAUSED || jVar == j.BUFFERING) {
                a.this.f3989g = false;
            }
        }

        /* synthetic */ c(a aVar, C0084a aVar2) {
            this();
        }

        @Override // com.duoduo.media.b.AbstractC0085b
        public boolean a(Exception exc) {
            if (exc != null) {
                exc.printStackTrace();
            }
            String message = exc == null ? "" : exc.getMessage();
            o0.c(m2910("刧㡤\udd96ﾖ刋㡑\udd9eﾞ刓㡤\udd80ﾺ刘㡳\udd9dﾍ").intern(), message);
            String str = a.x;
            com.duoduo.util.v0.a.c(str, m2910("刅㡯\uddb7ﾍ刘㡮\udd80ￎ").intern() + message);
            if (a.this.q()) {
                return false;
            }
            com.duoduo.util.v0.a.a(exc);
            com.duoduo.util.v0.a.b(a.x, m2910("刅㡯\uddb7ﾍ刘㡮\udd80ￗ刯㡹\udd91ﾚ刚㡵\udd9bﾐ刄㠡\udd97ￖ").intern());
            a aVar = a.this;
            i iVar = i.MEDIA_PLAYER_ERROR;
            aVar.a(iVar, exc, m2910("券㡤\udd86ﾍ刓㠡\udd94ﾞ刃㡭\udd97ﾛ剐㠡").intern() + message);
            return true;
        }

        @Override // com.duoduo.media.b.AbstractC0085b
        public boolean a(int i2, int i3) {
            t k2 = a.this.k();
            String str = m2910("刺㡭\udd93ﾆ削㡮\udd9cﾺ刘㡳\udd9dﾍ削㡶\udd9aﾞ刞㠼").intern() + i2 + m2910("剆㠡\udd97ﾇ刞㡳\udd93ￂ").intern() + i3 + m2910("剆㠡\udd9bﾛ剗").intern() + k2.f3709a;
            com.duoduo.util.v0.a.b(a.x, str);
            boolean n = NetworkStateUtil.n();
            String intern = m2910("刺㡭\udd93ﾆ刏㡳\uddbdﾑ刯㡳\udd80ﾐ刘").intern();
            if (!n) {
                a.this.a(i.NETWORK_UNAVAILABLE, new Exception(intern), str);
                return true;
            } else if (!com.duoduo.util.c.c()) {
                a.this.a(i.SDCARD_ERROR, new Exception(intern), str);
                return true;
            } else if (com.duoduo.util.c.a() > 15) {
                return false;
            } else {
                a.this.a(i.NOT_ENOUGH_SPACE, new Exception(intern), str);
                return true;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AudioPlayerImpl.java */
    /* loaded from: classes.dex */
    public class d implements AudioManager.OnAudioFocusChangeListener {
        private d() {
        }

        /* renamed from: ًًًٌٌٌٍٍٍَََّْٜٜٕٜٕٟٟٜٞٓٗٔٔٓٔٗٙٔٓٙٔٗٔٓٔٗ  reason: not valid java name and contains not printable characters */
        private static String m2911(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 33783));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 32432));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 32187));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًٌٍٍََُِّّْْْٟٟٕٖٖٖٖٕٚٔٓٗٛٔٛٝ٘ٝٔٞٓٓٙٗٛ  reason: not valid java name and contains not printable characters */
        private static int m2912(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-694607309);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(int i2) {
            if (i2 == -3) {
                return;
            }
            if (i2 == -2 || i2 == -1) {
                if (e.x().q()) {
                    boolean unused = a.B = true;
                    e.x().v();
                }
            } else if ((i2 == 1 || i2 == 2 || i2 == 3) && a.B && !e.x().q()) {
                e.x().v();
                boolean unused2 = a.B = false;
            }
        }

        /* synthetic */ d(a aVar, C0084a aVar2) {
            this();
        }
    }

    private a() {
        i.b.a.c.e().e(this);
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [android.app.Application, com.duoduo.dj.App] */
    @SuppressLint({"NewApi"})
    private void n() {
        if (this.q == null) {
            this.q = (AudioManager) App.d().getSystemService(m2904("⛵勇䙥ﾖ⛻").intern());
            if (this.q == null) {
                return;
            }
        }
        if (this.w == null) {
            this.w = new d(this, null);
        }
        int requestAudioFocus = this.q.requestAudioFocus(this.w, 3, 1);
        if (requestAudioFocus != 1) {
            String str = x;
            com.duoduo.util.v0.a.b(str, m2904("굣㻰㜧轆羥\udf97䘯\uffdf").intern() + requestAudioFocus);
            return;
        }
        String str2 = x;
        com.duoduo.util.v0.a.b(str2, m2904("届᰻쭅酯굣㻰㜧轆塇㔮䘯").intern() + requestAudioFocus);
    }

    private void o() {
        com.duoduo.media.b bVar = this.f3984b;
        if (bVar != null) {
            bVar.k();
            this.f3984b = null;
            a(j.STOPPED);
        }
        p();
        j();
    }

    private void p() {
        this.f3988f = false;
        this.f3989g = false;
        this.t = 0;
        this.u = 0;
        this.f3991i = 0L;
        this.f3992j = 0L;
        this.f3993k = 0L;
        this.l = 0L;
        this.f3990h = 0L;
        this.o = false;
        this.p = false;
        this.r = 0;
        this.s = 0;
        this.f3985c = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean q() {
        j jVar;
        j jVar2;
        this.r++;
        this.s++;
        if (this.r <= 2 && this.s <= 10) {
            if (this.f3991i - this.f3993k > this.f3983a) {
                if (this.f3984b.d() == 0) {
                    this.f3984b.a(this.n.f4005a);
                } else {
                    this.f3984b.m();
                }
                this.f3990h = this.f3991i;
                com.duoduo.util.v0.a.c(x, m2904("琴\uddcfࠊ뇿梾㜵ࣷ趸䴡劓䘠\uffde⚵劓䘠\uffde⚵劓䘠\uffde⚵劓䘠\uffde⚵").intern());
            } else if (!(this.o || (jVar = this.m) == j.SEEKING || jVar == (jVar2 = j.BUFFERING))) {
                a(jVar2);
                com.duoduo.util.v0.a.c(x, m2904("梟\uddcfἰ狚꥓궾ឌ渲굁").intern());
            }
            return true;
        }
        return false;
    }

    private void r() {
        j k2;
        if (this.n != null) {
            if (!m2904("⛜勛䙲ﾋ⛻勀䙸ￅ⛙勛䙯ﾚ⚮勺䙨ﾌ⛠勝䙳ﾆ⚮劃䘳").intern().equals(e.x().j()) && (k2 = this.n.k()) != null) {
                String str = x;
                com.duoduo.util.v0.a.b(str, m2904("⛧勓䙷ﾚ⚴勀䙤ﾜ⛱勜䙵ￅ").intern() + k2.f3688b + m2904("⛋勭").intern() + k2.f3687a);
                w.a(w.b.NORMAL, new b(k2));
            }
        }
    }

    private void s() {
    }

    private synchronized void t() {
        if (this.f3986d == null || this.f3987e == null) {
            if (this.f3986d == null) {
                this.f3986d = new Timer();
            }
            if (this.f3987e == null) {
                this.f3987e = new C0084a();
            }
            if (!(this.f3986d == null || this.f3987e == null)) {
                this.f3986d.schedule(this.f3987e, 0L, 1000L);
            }
        }
    }

    private synchronized void u() {
        if (this.f3986d != null) {
            this.f3986d.cancel();
            this.f3986d.purge();
            this.f3986d = null;
        }
        if (this.f3987e != null) {
            this.f3987e.cancel();
            this.f3987e = null;
        }
    }

    /* renamed from: ًًًٌٌٌٍََُُُُّّّْْٜٖٖٖٕٕٖٖٞ٘٘ٔٝٛ٘ٗٓٗٝ٘ٙٔ  reason: not valid java name and contains not printable characters */
    private static int m2903(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1966105455;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌٍٍَُُِِِْْْٜٟٟٟٜٖٟٖٖ٘ٙٗٗٞٞٗٓٙٝٛٙٞٗٚٚ٘  reason: not valid java name and contains not printable characters */
    private static String m2904(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 9876));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 21170));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 17921));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // com.duoduo.media.h
    public int getAudioSessionId() {
        com.duoduo.media.b bVar = this.f3984b;
        if (bVar == null) {
            return 0;
        }
        return bVar.a();
    }

    @Override // com.duoduo.media.h
    public int getDuration() {
        int i2;
        r c2;
        try {
            i2 = this.f3984b.b();
        } catch (Exception unused) {
            i2 = 0;
        }
        if (i2 > 10800000) {
            i2 = 0;
        }
        com.duoduo.media.c cVar = this.n;
        if (cVar == null || (c2 = cVar.c()) == null) {
            return 0;
        }
        int i3 = c2.f3695i * 1000;
        return (i3 == 0 || i2 == 0) ? i2 + i3 : i3 - i2 > 120000 ? i3 : i2;
    }

    @Override // com.duoduo.media.h
    public int getPosition() {
        com.duoduo.media.c cVar = this.n;
        if (cVar != null) {
            return cVar.f4005a;
        }
        com.duoduo.media.b bVar = this.f3984b;
        if (bVar != null) {
            return bVar.d();
        }
        return 0;
    }

    @Override // com.duoduo.media.h
    public boolean isPlaying() {
        return this.m == j.PLAYING;
    }

    @Override // com.duoduo.media.h
    public boolean next() {
        return b(true);
    }

    @Override // com.duoduo.media.h
    public void onDestroy() {
        r();
        i.b.a.c.e().g(this);
    }

    @i.b.a.j(threadMode = o.MAIN)
    public void onEventDownloadDataChanged(d.e.b.f.a0.a aVar) {
        com.duoduo.data.model.h c2;
        if (this.n != null && aVar != null && (c2 = d.e.c.c.e().c(this.n.l())) != null && c2.f3641k == d.e.c.d.FAILED) {
            a(c2.m, c2);
        }
    }

    @i.b.a.j(threadMode = o.MAIN)
    public void onEventDownloadProgressChanged(d.e.b.f.a0.c cVar) {
        com.duoduo.data.model.h hVar = cVar.f7816a;
        if (hVar != null && hVar.f3640j.c() && this.n != null && cVar.f7816a.a().equals(this.n.l())) {
            this.p = true;
            com.duoduo.data.model.h hVar2 = cVar.f7816a;
            this.f3991i = hVar2.f3635e;
            if (this.f3992j != 0) {
                a(hVar2.f3632b, this.f3991i);
            }
            long j2 = this.f3991i - this.f3993k;
            if (j2 >= this.f3983a) {
                if (!this.f3988f) {
                    com.duoduo.data.model.h hVar3 = cVar.f7816a;
                    a(hVar3.f3638h, hVar3.c(), (int) this.l, false);
                    this.l = 0L;
                    this.f3990h = this.f3991i;
                } else if (!this.f3989g && this.l != 0) {
                    if (!g()) {
                        this.f3984b.a((int) this.l);
                    }
                    this.f3990h = this.f3991i;
                }
            }
            if ((!g() && !this.f3989g) || j2 < z || j2 < this.f3983a) {
                d.e.c.c.e().b(k());
            }
        }
    }

    @i.b.a.j(threadMode = o.MAIN)
    public void onEventDownloadStateChanged(d.e.b.f.a0.d dVar) {
        com.duoduo.data.model.h hVar = dVar.f7816a;
        if (hVar != null && hVar.f3640j.c() && this.n != null && dVar.f7816a.a().equals(this.n.l())) {
            d.e.c.d dVar2 = dVar.f7818c;
            if (dVar2 == d.e.c.d.COMPLETED) {
                this.o = true;
                this.p = false;
                if (!this.f3988f) {
                    String a2 = a(dVar.f7816a);
                    if (a2 != null) {
                        String str = x;
                        com.duoduo.util.v0.a.b(str, m2904("⛗勝䙬ﾏ⛸勗䙵ﾚ⛰劈䘡").intern() + this.l);
                        a(a2, dVar.f7816a.c(), (int) this.l, false);
                        this.l = 0L;
                        this.f3990h = dVar.f7816a.f3632b;
                    }
                } else {
                    if (!g()) {
                        this.f3984b.a((int) this.l);
                    }
                    this.l = 0L;
                }
                long j2 = dVar.f7816a.f3632b;
                this.f3992j = j2;
                this.f3991i = j2;
                a(this.f3992j, this.f3991i);
            } else if (dVar2 == d.e.c.d.FAILED) {
                com.duoduo.data.model.h hVar2 = dVar.f7816a;
                a(hVar2.m, hVar2);
            }
        }
    }

    @i.b.a.j(threadMode = o.MAIN)
    public void onEventFileLength(e eVar) {
        com.duoduo.data.model.h hVar = eVar.f7816a;
        if (hVar != null && hVar.f3640j.c() && this.n != null && eVar.f7816a.a().equals(this.n.l())) {
            this.f3992j = eVar.f7819d;
            String str = x;
            com.duoduo.util.v0.a.b(str, m2904("⛒勻䙍ﾺ⛋勾䙄ﾱ⛓勦䙉ￅ").intern() + eVar.f7819d);
            r rVar = eVar.f7816a.f3631a;
            this.t = rVar.p;
            this.u = rVar.f3695i;
            b(this.t, this.u);
            long j2 = this.l;
            if (j2 != 0) {
                this.f3993k = a(eVar.f7816a.f3631a.p, j2);
            }
        }
    }

    @Override // com.duoduo.media.h
    public void pause() {
        if (this.m == j.PLAYING) {
            this.f3984b.j();
            a(j.PAUSED);
        }
    }

    private void j() {
        com.duoduo.data.model.h d2;
        if (this.n != null && (d2 = d.e.c.c.e().d(this.n.l())) != null && d2.f3641k == d.e.c.d.COMPLETED && d2.f3640j == f.CAndD && p.p(d2.f3637g)) {
            com.duoduo.util.v0.a.c(x, m2904("䈹ाᨰ귟⚵劓䘠\uffde⚵劓䘠\uffde").intern());
            p.d(d2.f3638h);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public t k() {
        com.duoduo.media.c d2 = d();
        if (d2 != null) {
            return d2.l();
        }
        return new t(0, 0);
    }

    public static synchronized a l() {
        a aVar;
        synchronized (a.class) {
            if (A == null) {
                A = new a();
            }
            aVar = A;
        }
        return aVar;
    }

    private boolean m() {
        com.duoduo.media.b bVar = this.f3984b;
        if (bVar == null) {
            return true;
        }
        int d2 = bVar.d();
        int duration = getDuration();
        String str = x;
        com.duoduo.util.v0.a.d(str, m2904("⛽勁䙓ﾚ⛵勞䙂ﾐ⛹勂䙭ﾚ⛠勗䘭\uffdf⛸勗䙯ￎ⚮").intern() + d2 + m2904("⚴勞䙤ﾑ⚦劈").intern() + duration);
        boolean z2 = Math.abs(d2 - duration) < 10000;
        if (this.o) {
            if (z2) {
                return true;
            }
            if (d2 == 0 && this.m != j.SEEKING) {
                return true;
            }
        }
        return false;
    }

    @Override // com.duoduo.media.h
    public com.duoduo.media.c d() {
        return this.n;
    }

    @Override // com.duoduo.media.h
    public String e() {
        return this.f3985c;
    }

    @Override // com.duoduo.media.h
    public boolean f() {
        com.duoduo.util.v0.a.c(x, m2904("梞\u1cb2\udf97").intern());
        com.duoduo.media.c cVar = this.n;
        if (cVar == null || cVar.o()) {
            return false;
        }
        o();
        r i2 = this.n.i();
        a(j.PREPARING);
        c(i2, 0);
        return true;
    }

    @Override // com.duoduo.media.h
    public boolean g() {
        return this.m == j.PAUSED;
    }

    @Override // com.duoduo.media.h
    public void c() {
        if (this.n != null) {
            com.duoduo.media.b bVar = this.f3984b;
            if (bVar == null || this.m != j.PLAYING) {
                j jVar = this.m;
                if (jVar == j.STOPPED) {
                    o();
                    c(this.n.c(), this.n.f4005a);
                } else if (jVar == j.TRACK_END || jVar == j.ERROR) {
                    p();
                    c(this.n.c(), 0);
                } else {
                    com.duoduo.media.b bVar2 = this.f3984b;
                    if (bVar2 != null && !bVar2.m()) {
                        p();
                        c(this.n.c(), 0);
                    }
                }
            } else {
                bVar.j();
                a(j.PAUSED);
            }
        }
    }

    @Override // com.duoduo.media.h
    public float b() {
        long j2 = this.f3992j;
        if (j2 == 0) {
            return 1.0f;
        }
        long j3 = this.f3991i;
        if (j3 != 0) {
            return ((float) j3) / ((float) j2);
        }
        return 1.0f;
    }

    @Override // com.duoduo.media.h
    public void b(com.duoduo.media.c cVar) {
        if (cVar == null) {
            s();
            return;
        }
        this.n = cVar;
        if (cVar.m() != 3) {
            this.l = cVar.f4005a;
            com.duoduo.data.model.h c2 = d.e.c.c.e().c(cVar.l());
            if (c2 != null) {
                this.f3991i = c2.f3635e;
                this.f3992j = c2.f3632b;
            }
        }
        a(getDuration(), this.n.f4005a);
    }

    @Override // com.duoduo.media.h
    public void a(com.duoduo.media.c cVar) {
        if (cVar != null) {
            o();
            this.n = cVar;
            a(j.PREPARING);
            r c2 = this.n.c();
            if (c2 != null) {
                c(c2, cVar.f4005a);
            }
        }
    }

    private boolean b(boolean z2) {
        com.duoduo.util.v0.a.c(x, m2904("梟\u1cb2\udf97").intern());
        o();
        if (this.n == null) {
            com.duoduo.util.v0.a.c(x, m2904("䆔ڼࠁ晩").intern());
            return false;
        }
        r rVar = null;
        int a2 = f0.a(m2904("⛧勂䙞ﾏ⛸勓䙸ﾠ⛹勝䙥ﾚ").intern(), 0);
        if (a2 == e.d.Queue.ordinal()) {
            rVar = this.n.f();
        } else if (a2 == e.d.Single.ordinal()) {
            if (z2) {
                rVar = this.n.f();
            } else {
                rVar = this.n.c();
            }
        } else if (a2 == e.d.Random.ordinal()) {
            rVar = this.n.j();
        }
        String intern = m2904("梟\u1cb2\udf97å").intern();
        if (rVar != null) {
            intern = intern + rVar.f3688b;
        }
        com.duoduo.util.v0.a.c(x, intern);
        a(j.PREPARING);
        c(rVar, 0);
        return true;
    }

    @Override // com.duoduo.media.h
    public boolean a() {
        j jVar = this.m;
        return jVar == j.STOPPED || jVar == j.ERROR;
    }

    private void c(r rVar, int i2) {
        j k2;
        if (rVar == null) {
            o0.d(m2904("⛄勞䙠ﾆ⚦").intern(), m2904("⛇勝䙯ﾘ⚴勼䙴ﾓ⛸").intern());
            return;
        }
        String str = x;
        com.duoduo.util.v0.a.c(str, m2904("䎢\u0082ቼ넛\ud998㘟⌿钳䁦궨").intern() + rVar.f3688b);
        int i3 = -1;
        com.duoduo.media.c cVar = this.n;
        if (!(cVar == null || (k2 = cVar.k()) == null)) {
            i3 = k2.f3687a;
        }
        i.b.a.c.e().c(new d.e.b.f.b0.d(i3));
        c0.b(this.n.e(), this.n.a());
        if (i2 < 0) {
            i2 = 0;
        }
        n();
        if (rVar.f3687a < 0) {
            a(rVar, i2);
            o0.e(m2904("⛄勞䙠ﾆ⛘勝䙢ﾞ⛸勱䙮ﾊ⛺勆").intern());
            return;
        }
        b(rVar, i2);
    }

    @Override // com.duoduo.media.h
    public boolean a(int i2) {
        if (this.f3992j == 0 || a() || this.f3984b == null) {
            return false;
        }
        int duration = getDuration();
        long j2 = i2;
        long a2 = a(this.n.c().p, j2, duration, this.f3992j);
        long j3 = this.f3990h;
        long j4 = this.f3983a;
        if (a2 >= j3 - j4) {
            long j5 = this.f3992j;
            if (j3 != j5) {
                if (a2 < this.f3991i - j4) {
                    com.duoduo.util.v0.a.b(x, m2904("⛧勗䙤ﾔ倐᷿㥯瀧䨵ⶡឳ귏").intern());
                    u();
                    this.f3984b.j();
                    this.f3984b.a(j.BUFFERING);
                    this.f3990h = this.f3991i;
                    a(duration, i2);
                    com.duoduo.util.v0.a.c(x, m2904("⛇勗䙤ﾔ⛋勭⊬髁梟\u1cb2ࠫ趸䴡").intern());
                    return true;
                } else if (a2 < j5) {
                    com.duoduo.util.v0.a.b(x, m2904("⛧勗䙤ﾔ⛘勗䙯\uffdf⚨劒䙬ﾹ⛽勞䙤ﾳ⛱勜").intern());
                    this.f3984b.j();
                    a(j.SEEKING);
                    this.l = j2;
                    this.f3993k = a2;
                    return true;
                } else {
                    com.duoduo.util.v0.a.c(x, m2904("⛧勗䙤ﾔ⚴ஃ쬤").intern() + a2);
                    return false;
                }
            }
        }
        this.f3984b.b(Math.min(i2, duration));
        com.duoduo.util.v0.a.b(x, m2904("⛧勗䙤ﾔ璤\u2436ौ肑筦ⱽ㤒깍翩ᰴ").intern());
        com.duoduo.util.v0.a.b(x, m2904("⛧勗䙤ﾔ⛄勞䙠ﾆ⛇勆䙠ﾋ⛱劏").intern() + this.f3984b.c());
        if (this.f3984b.c() == j.PAUSED || this.f3984b.c() == j.BUFFERING || this.f3984b.c() == j.SEEKING) {
            this.f3984b.a(j.PAUSED);
            this.f3984b.m();
        }
        com.duoduo.util.v0.a.c(x, m2904("⛇勗䙤ﾔ⛋勭␑굠").intern());
        return true;
    }

    @Override // com.duoduo.media.h
    public boolean b(int i2) {
        long a2 = a(this.n.c().p, i2, getDuration(), this.f3992j);
        long j2 = this.f3990h;
        long j3 = this.f3992j;
        if (!(j2 == j3 || this.f3991i == j3)) {
            long j4 = this.f3990h;
            long j5 = this.f3983a;
            if (a2 >= j4 - j5 && a2 >= this.f3991i - j5) {
                return false;
            }
        }
        return true;
    }

    private void b(r rVar, int i2) {
        String str = x;
        com.duoduo.util.v0.a.c(str, m2904("睒வ⊬髁姅Ɱⵍ餍⚮劒").intern() + rVar.f3688b);
        com.duoduo.data.model.h d2 = d.e.c.c.e().d(rVar.f3687a);
        if (d2 == null) {
            this.l = i2;
            a(j.BUFFERING);
            return;
        }
        r rVar2 = d2.f3631a;
        this.t = rVar2.p;
        this.u = rVar2.f3695i;
        b(this.t, this.u);
        if (d2.f3641k == d.e.c.d.COMPLETED) {
            rVar.F = a(d2);
            if (p.i(rVar.F) == d2.f3632b) {
                a(rVar, i2);
                return;
            }
            String str2 = x;
            com.duoduo.util.v0.a.c(str2, m2904("䩼㎽뤍뇴\ua9e9ा␑襻䌓᱄℈樑브劈䘡").intern() + rVar.f3688b);
        }
        boolean e2 = k0.e(d2.f3638h);
        String intern = m2904("睒வ㴭뇿䶵ⶡឳ肮塈㧾\u20f3ￅ⚴").intern();
        if (e2 || !p.p(d2.f3638h)) {
            String str3 = x;
            com.duoduo.util.v0.a.c(str3, intern + rVar.f3688b);
            a(j.BUFFERING);
            return;
        }
        this.f3991i = p.i(d2.f3638h);
        this.f3992j = d2.f3632b;
        r rVar3 = d2.f3631a;
        int i3 = rVar3.f3695i;
        if (i3 != 0) {
            this.f3993k = a(rVar3.p, i2, i3 * 1000, this.f3992j);
        }
        long j2 = this.f3991i;
        this.f3990h = j2;
        if (j2 - this.f3993k > this.f3983a) {
            String str4 = x;
            com.duoduo.util.v0.a.c(str4, m2904("睒வ㤒깍姅Ɱⵍ餍⚮劒").intern() + rVar.f3688b);
            a(d2.f3638h, d2.c(), i2, false);
            d.e.c.c.e().a(d2);
            a(this.f3992j, this.f3991i);
            return;
        }
        String str5 = x;
        com.duoduo.util.v0.a.c(str5, intern + rVar.f3688b);
        a(j.BUFFERING);
    }

    private void a(r rVar, int i2) {
        String str;
        String intern = m2904("⛇勝䙯ﾘ⚴勝䙣ﾕ⚴勛䙲\uffdf⛺勇䙭ﾓ").intern();
        String intern2 = m2904("⛒勛䙭ﾚ⛄勓䙵ﾗ⚮").intern();
        if (rVar != null) {
            try {
                if (p.p(rVar.F)) {
                    com.duoduo.util.v0.a.c(x, m2904("睒வ⊬髁䆸ւⵍ餍⚮劒").intern() + rVar.f3688b);
                    this.f3992j = p.i(rVar.F);
                    this.f3990h = this.f3992j;
                    a(this.f3992j, this.f3992j);
                    this.o = true;
                    a(rVar.F, rVar.e(), i2, true);
                    return;
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                i iVar = i.MEDIA_TYPE_NOT_SUPPORTED;
                if (rVar != null) {
                    intern = intern2 + rVar.F;
                }
                a(iVar, e2, intern);
                return;
            }
        }
        i iVar2 = i.FILE_NOT_FOUND;
        Exception exc = new Exception(m2904("⛤勞䙠ﾆ⛘勝䙢ﾞ⛸").intern());
        if (rVar == null) {
            str = intern;
        } else {
            str = intern2 + rVar.F;
        }
        a(iVar2, exc, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i2, int i3) {
        i.b.a.c.e().c(new d.e.b.f.b0.e(i2, i3));
    }

    private void a(i iVar, com.duoduo.data.model.h hVar) {
        this.p = false;
        Exception exc = hVar.l;
        String str = (exc == null ? iVar.toString() : exc.getMessage()) + m2904("⚸劒䙔ﾍ⛸劈").intern() + hVar.f3639i + m2904("⚸劒䙂ﾞ⛷勚䙤ﾯ⛵勆䙩ￅ").intern() + hVar.f3638h;
        j jVar = this.m;
        if (jVar == j.BUFFERING || jVar == j.PREPARING) {
            b(m2904("⛐勝䙶ﾑ⛸勝䙠ﾛ⛑勀䙳ﾐ⛦").intern(), iVar, hVar.l, str);
        }
    }

    private synchronized void a(String str, String str2, int i2, boolean z2) {
        String str3 = x;
        com.duoduo.util.v0.a.c(str3, m2904("⛝勜䙯ﾚ⛦勢䙭ﾞ⛭勴䙨ﾓ⛱劈䘡").intern() + str);
        if (!p.p(str)) {
            a(i.FILE_NOT_FOUND, new Exception(m2904("⛽勜䙯ﾚ⛦勢䙭ﾞ⛭勴䙨ﾓ⛱").intern()), m2904("⛒勛䙭ﾚ⛄勓䙵ﾗ⚮").intern() + str + m2904("⚸劒䙧ﾐ⛦募䙠ﾋ⚮").intern() + str2 + m2904("⚸劒䙨ﾌ⛘勝䙢ﾞ⛸劈").intern() + z2);
            return;
        }
        boolean a2 = com.duoduo.util.r.a();
        if (str.toLowerCase().contains(m2904("⚻勖䙠ﾋ⛵劝䙥ﾞ⛠勓䘮").intern()) || str.toLowerCase().contains(m2904("⚻勓䙯ﾛ⛦勝䙨ﾛ⚻勖䙠ﾋ⛵劝").intern()) || a2) {
            if (this.f3984b == null) {
                if (z2) {
                    this.f3984b = new k();
                } else {
                    this.f3984b = new g();
                }
            }
            this.f3984b.a(this.v);
            if (this.f3984b == null) {
                a(i.MEDIA_PLAYER_ERROR, new Exception(m2904("⛽勜䙯ﾚ⛦勢䙭ﾞ⛭勴䙨ﾓ⛱").intern()), m2904("⛙勗䙥ﾖ⛵勢䙭ﾞ⛭勗䙳\uffdf⛽勁䘡ﾑ⛡勞䙭").intern());
                return;
            }
            this.f3985c = str;
            this.f3988f = this.f3984b.a(str, str2);
            if (!this.f3988f) {
                String str4 = x;
                com.duoduo.util.v0.a.b(str4, m2904("䈹㞌ἰ狚\ud98eŝ웼駐䨵㖻ሉ濽倐\udb51㸀ꦗ\ud998").intern() + str);
            }
            r();
            return;
        }
        a(i.NO_SDCARD_PERMISSION, new Exception(m2904("⛽勜䙯ﾚ⛦勢䙭ﾞ⛭勴䙨ﾓ⛱").intern()), m2904("⛚勽䙞ﾬ⛐勱䙠ﾍ⛰勢䙤ﾍ⛹勛䙲ﾌ⛽勝䙯ￓ⚴勴䙨ﾓ⛱勢䙠ﾋ⛼劈").intern() + str + m2904("⚸劒䙧ﾐ⛦募䙠ﾋ⚮").intern() + str2 + m2904("⚸劒䙨ﾌ⛘勝䙢ﾞ⛸劈").intern() + z2);
    }

    private boolean b(String str, i iVar, Exception exc, String str2) {
        if ((iVar == i.MEDIA_PLAYER_ERROR || iVar == i.RETRY_FAILED) && this.p) {
            long j2 = this.f3983a;
            long j3 = this.f3992j;
            if (j2 < j3 || j3 == 0) {
                this.f3983a *= 2;
                return false;
            }
            this.f3983a = j3;
            return false;
        }
        u();
        com.duoduo.util.v0.a.c(x, m2904("䈹㞌ἰ狚\ud98e").intern() + iVar.toString());
        this.m = j.ERROR;
        r();
        o0.d(m2904("⛄勞䙠ﾆ⚦").intern(), iVar.toString());
        a(str, iVar, exc, str2);
        i.b.a.c.e().c(new d.e.b.f.b0.b(iVar, str2));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(int i2, int i3) {
        if (i2 == 0) {
            i2 = 64;
        }
        this.f3983a = ((i2 * 1024) / 8) * y;
        if (!this.f3989g) {
            if (i3 > 6000) {
                this.f3983a *= 4;
            } else if (i3 > 600) {
                this.f3983a *= 2;
            }
        } else if (i3 > 4200) {
            this.f3983a *= 10;
        } else if (i3 > 3000) {
            this.f3983a *= 8;
        } else if (i3 > 1800) {
            this.f3983a *= 6;
        } else if (i3 > 480) {
            this.f3983a *= 4;
        } else if (i3 > 240) {
            this.f3983a *= 2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(j jVar) {
        String str = x;
        com.duoduo.util.v0.a.c(str, m2904("괪ⷜ⊬髁吢㊳뤛").intern() + jVar.toString());
        if (jVar != j.TRACK_END) {
            if (jVar == j.PLAYING) {
                t();
            } else if (jVar == j.BUFFERING || jVar == j.SEEKING) {
                a(this.n.g(), jVar);
                return;
            } else if (jVar == j.PREPARING) {
                t();
            } else if (jVar == j.STOPPED) {
                u();
            }
            a(this.m, jVar);
        } else if (m()) {
            com.duoduo.util.v0.a.c(x, m2904("䈹㞌ᶍ鐪\ud998\u1cb9ࠁ晩").intern());
            a(this.m, j.COMPLETED);
            b(false);
        } else if (!q()) {
            a(i.RETRY_FAILED, new Exception(m2904("⛧勗䙵ﾯ⛸勓䙸ﾬ⛠勓䙵ﾚ").intern()), m2904("⛆勗䙵ﾍ⛭勷䙳ﾍ⛻勀").intern());
        }
    }

    private void a(long j2, long j3) {
        i.b.a.c.e().c(new d.e.b.f.b0.a(j2, j3));
    }

    private void a(j jVar, j jVar2) {
        String str = x;
        com.duoduo.util.v0.a.c(str, m2904("畅슳㒷\u9ffe䎭Ū뤛").intern() + jVar2.toString());
        this.m = jVar2;
        i.b.a.c.e().c(new d.e.b.f.b0.f(jVar, jVar2));
    }

    private void a(String str, i iVar, Exception exc, String str2) {
        p0.a(str, iVar.toString(), str2, exc);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(i iVar, Exception exc, String str) {
        return b(m2904("⛄勞䙠ﾆ⛑勀䙳ﾐ⛦").intern(), iVar, exc, str);
    }

    private void a(com.duoduo.data.model.h hVar, j jVar) {
        String str = x;
        com.duoduo.util.v0.a.c(str, m2904("⛲勝䙳ﾜ⛱勶䙮ﾈ⛺勞䙮ﾞ⛰궾䙒ﾋ⛵勆䙤ￅ⚴").intern() + jVar);
        d.e.c.c.e().a(hVar);
        a(this.m, j.BUFFERING);
    }

    private String a(com.duoduo.data.model.h hVar) {
        if (p.p(hVar.f3637g)) {
            return hVar.f3637g;
        }
        if (p.p(hVar.f3638h)) {
            return hVar.f3638h;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long a(int i2, long j2, long j3, long j4) {
        if (j3 == 0 || j4 == 0) {
            return a(i2, j2);
        }
        return ((float) j4) * (((float) j2) / ((float) j3));
    }

    private long a(int i2, long j2) {
        if (i2 == 0) {
            i2 = 64;
        }
        return ((i2 * 1024) * j2) / 8000;
    }
}

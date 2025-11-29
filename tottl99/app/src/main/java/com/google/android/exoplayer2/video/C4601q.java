package com.google.android.exoplayer2.video;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Point;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import android.view.Surface;
import com.google.android.exoplayer2.video.AbstractC4614z;
import com.p381uc.crashsdk.export.LogType;
import com.taobao.sophix.PatchStatus;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;
import p063c.p118i.p119a.p120a.C2414p0;
import p063c.p118i.p119a.p120a.C2484r1;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.C2508w0;
import p063c.p118i.p119a.p120a.p124e2.C1746d;
import p063c.p118i.p119a.p120a.p124e2.C1748f;
import p063c.p118i.p119a.p120a.p124e2.C1750g;
import p063c.p118i.p119a.p120a.p141j2.AbstractC2069q;
import p063c.p118i.p119a.p120a.p141j2.AbstractC2074t;
import p063c.p118i.p119a.p120a.p141j2.AbstractC2076u;
import p063c.p118i.p119a.p120a.p141j2.C2072r;
import p063c.p118i.p119a.p120a.p141j2.C2073s;
import p063c.p118i.p119a.p120a.p141j2.C2077v;
import p063c.p118i.p119a.p120a.p141j2.C2085w;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2454n0;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;
import p063c.p118i.p119a.p120a.p165p2.C2467u;
import p063c.p118i.p119a.p120a.p165p2.C2470x;
import p485tv.danmaku.ijk.media.player.misc.IMediaFormat;

/* renamed from: com.google.android.exoplayer2.video.q */
/* loaded from: classes.dex */
public class C4601q extends AbstractC2074t {

    /* renamed from: K0 */
    private static final int[] f17722K0 = {1920, 1600, 1440, LogType.UNEXP_ANR, 960, 854, 640, 540, 480};

    /* renamed from: L0 */
    private static boolean f17723L0;

    /* renamed from: M0 */
    private static boolean f17724M0;

    /* renamed from: N0 */
    private final Context f17725N0;

    /* renamed from: O0 */
    private final C4608v f17726O0;

    /* renamed from: P0 */
    private final AbstractC4614z.C4615a f17727P0;

    /* renamed from: Q0 */
    private final long f17728Q0;

    /* renamed from: R0 */
    private final int f17729R0;

    /* renamed from: S0 */
    private final boolean f17730S0;

    /* renamed from: T0 */
    private C4602a f17731T0;

    /* renamed from: U0 */
    private boolean f17732U0;

    /* renamed from: V0 */
    private boolean f17733V0;

    /* renamed from: W0 */
    private Surface f17734W0;

    /* renamed from: X0 */
    private Surface f17735X0;

    /* renamed from: Y0 */
    private boolean f17736Y0;

    /* renamed from: Z0 */
    private int f17737Z0;

    /* renamed from: a1 */
    private boolean f17738a1;

    /* renamed from: b1 */
    private boolean f17739b1;

    /* renamed from: c1 */
    private boolean f17740c1;

    /* renamed from: d1 */
    private long f17741d1;

    /* renamed from: e1 */
    private long f17742e1;

    /* renamed from: f1 */
    private long f17743f1;

    /* renamed from: g1 */
    private int f17744g1;

    /* renamed from: h1 */
    private int f17745h1;

    /* renamed from: i1 */
    private int f17746i1;

    /* renamed from: j1 */
    private long f17747j1;

    /* renamed from: k1 */
    private long f17748k1;

    /* renamed from: l1 */
    private long f17749l1;

    /* renamed from: m1 */
    private int f17750m1;

    /* renamed from: n1 */
    private int f17751n1;

    /* renamed from: o1 */
    private int f17752o1;

    /* renamed from: p1 */
    private int f17753p1;

    /* renamed from: q1 */
    private float f17754q1;

    /* renamed from: r1 */
    private int f17755r1;

    /* renamed from: s1 */
    private int f17756s1;

    /* renamed from: t1 */
    private int f17757t1;

    /* renamed from: u1 */
    private float f17758u1;

    /* renamed from: v1 */
    private boolean f17759v1;

    /* renamed from: w1 */
    private int f17760w1;

    /* renamed from: x1 */
    C4603b f17761x1;

    /* renamed from: y1 */
    private AbstractC4607u f17762y1;

    /* renamed from: com.google.android.exoplayer2.video.q$a */
    /* loaded from: classes.dex */
    public static final class C4602a {

        /* renamed from: a */
        public final int f17763a;

        /* renamed from: b */
        public final int f17764b;

        /* renamed from: c */
        public final int f17765c;

        public C4602a(int i, int i2, int i3) {
            this.f17763a = i;
            this.f17764b = i2;
            this.f17765c = i3;
        }
    }

    /* renamed from: com.google.android.exoplayer2.video.q$b */
    /* loaded from: classes.dex */
    public final class C4603b implements AbstractC2069q.AbstractC2071b, Handler.Callback {

        /* renamed from: a */
        private final Handler f17766a;

        public C4603b(AbstractC2069q abstractC2069q) {
            C4601q.this = r1;
            Handler m11992x = C2458p0.m11992x(this);
            this.f17766a = m11992x;
            abstractC2069q.mo7878h(this, m11992x);
        }

        /* renamed from: b */
        private void m19956b(long j) {
            C4601q c4601q = C4601q.this;
            if (this != c4601q.f17761x1) {
                return;
            }
            if (j == Long.MAX_VALUE) {
                c4601q.m19898M1();
                return;
            }
            try {
                c4601q.mo15935L1(j);
            } catch (C2414p0 e) {
                C4601q.this.mo7939c1(e);
            }
        }

        @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2069q.AbstractC2071b
        /* renamed from: a */
        public void mo7918a(AbstractC2069q abstractC2069q, long j, long j2) {
            if (C2458p0.f10466a >= 30) {
                m19956b(j);
                return;
            }
            this.f17766a.sendMessageAtFrontOfQueue(Message.obtain(this.f17766a, 0, (int) (j >> 32), (int) j));
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            m19956b(C2458p0.m11933T0(message.arg1, message.arg2));
            return true;
        }
    }

    public C4601q(Context context, AbstractC2069q.AbstractC2070a abstractC2070a, AbstractC2076u abstractC2076u, long j, boolean z, Handler handler, AbstractC4614z abstractC4614z, int i) {
        super(2, abstractC2070a, abstractC2076u, z, 30.0f);
        this.f17728Q0 = j;
        this.f17729R0 = i;
        Context applicationContext = context.getApplicationContext();
        this.f17725N0 = applicationContext;
        this.f17726O0 = new C4608v(applicationContext);
        this.f17727P0 = new AbstractC4614z.C4615a(handler, abstractC4614z);
        this.f17730S0 = m19908s1();
        this.f17742e1 = -9223372036854775807L;
        this.f17751n1 = -1;
        this.f17752o1 = -1;
        this.f17754q1 = -1.0f;
        this.f17737Z0 = 1;
        this.f17760w1 = 0;
        m19906p1();
    }

    public C4601q(Context context, AbstractC2076u abstractC2076u, long j, boolean z, Handler handler, AbstractC4614z abstractC4614z, int i) {
        this(context, AbstractC2069q.AbstractC2070a.f9093a, abstractC2076u, j, z, handler, abstractC4614z, i);
    }

    /* renamed from: B1 */
    private static boolean m19890B1(long j) {
        return j < -30000;
    }

    /* renamed from: C1 */
    private static boolean m19891C1(long j) {
        return j < -500000;
    }

    /* renamed from: E1 */
    private void m19892E1() {
        if (this.f17744g1 > 0) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            this.f17727P0.mo15975d(this.f17744g1, elapsedRealtime - this.f17743f1);
            this.f17744g1 = 0;
            this.f17743f1 = elapsedRealtime;
        }
    }

    /* renamed from: G1 */
    private void m19893G1() {
        int i = this.f17750m1;
        if (i != 0) {
            this.f17727P0.mo15988z(this.f17749l1, i);
            this.f17749l1 = 0L;
            this.f17750m1 = 0;
        }
    }

    /* renamed from: H1 */
    private void m19894H1() {
        int i = this.f17751n1;
        if (i == -1 && this.f17752o1 == -1) {
            return;
        }
        if (this.f17755r1 == i && this.f17756s1 == this.f17752o1 && this.f17757t1 == this.f17753p1 && this.f17758u1 == this.f17754q1) {
            return;
        }
        this.f17727P0.mo15971A(i, this.f17752o1, this.f17753p1, this.f17754q1);
        this.f17755r1 = this.f17751n1;
        this.f17756s1 = this.f17752o1;
        this.f17757t1 = this.f17753p1;
        this.f17758u1 = this.f17754q1;
    }

    /* renamed from: I1 */
    private void m19895I1() {
        if (this.f17736Y0) {
            this.f17727P0.mo15987y(this.f17734W0);
        }
    }

    /* renamed from: J1 */
    private void m19896J1() {
        int i = this.f17755r1;
        if (i == -1 && this.f17756s1 == -1) {
            return;
        }
        this.f17727P0.mo15971A(i, this.f17756s1, this.f17757t1, this.f17758u1);
    }

    /* renamed from: K1 */
    private void m19897K1(long j, long j2, C2503v0 c2503v0) {
        AbstractC4607u abstractC4607u = this.f17762y1;
        if (abstractC4607u != null) {
            abstractC4607u.mo15689c(j, j2, c2503v0, mo7951s0());
        }
    }

    /* renamed from: M1 */
    public void m19898M1() {
        mo7938b1();
    }

    /* renamed from: P1 */
    private static void m19899P1(AbstractC2069q abstractC2069q, byte[] bArr) {
        Bundle bundle = new Bundle();
        bundle.putByteArray("hdr10-plus-info", bArr);
        abstractC2069q.mo7873d(bundle);
    }

    /* renamed from: Q1 */
    private void m19900Q1() {
        this.f17742e1 = this.f17728Q0 > 0 ? SystemClock.elapsedRealtime() + this.f17728Q0 : -9223372036854775807L;
    }

    /* renamed from: S1 */
    private void m19901S1(Surface surface) {
        if (surface == null) {
            Surface surface2 = this.f17735X0;
            if (surface2 != null) {
                surface = surface2;
            } else {
                C2073s mo7949p0 = mo7949p0();
                if (mo7949p0 != null && m19902W1(mo7949p0)) {
                    surface = C4594m.m19869D(this.f17725N0, mo7949p0.f9102g);
                    this.f17735X0 = surface;
                }
            }
        }
        if (this.f17734W0 == surface) {
            if (surface == null || surface == this.f17735X0) {
                return;
            }
            m19896J1();
            m19895I1();
            return;
        }
        this.f17734W0 = surface;
        this.f17726O0.mo15961o(surface);
        this.f17736Y0 = false;
        int state = getState();
        AbstractC2069q mo7948o0 = mo7948o0();
        if (mo7948o0 != null) {
            if (C2458p0.f10466a < 23 || surface == null || this.f17732U0) {
                mo7933U0();
                mo7931F0();
            } else {
                mo15938R1(mo7948o0, surface);
            }
        }
        if (surface == null || surface == this.f17735X0) {
            m19906p1();
            m19905o1();
            return;
        }
        m19896J1();
        m19905o1();
        if (state != 2) {
            return;
        }
        m19900Q1();
    }

    /* renamed from: W1 */
    private boolean m19902W1(C2073s c2073s) {
        return C2458p0.f10466a >= 23 && !this.f17759v1 && !mo15945q1(c2073s.f9096a) && (!c2073s.f9102g || C4594m.m19868C(this.f17725N0));
    }

    /* renamed from: o1 */
    private void m19905o1() {
        AbstractC2069q mo7948o0;
        this.f17738a1 = false;
        if (C2458p0.f10466a < 23 || !this.f17759v1 || (mo7948o0 = mo7948o0()) == null) {
            return;
        }
        this.f17761x1 = new C4603b(mo7948o0);
    }

    /* renamed from: p1 */
    private void m19906p1() {
        this.f17755r1 = -1;
        this.f17756s1 = -1;
        this.f17758u1 = -1.0f;
        this.f17757t1 = -1;
    }

    /* renamed from: r1 */
    private static void m19907r1(MediaFormat mediaFormat, int i) {
        mediaFormat.setFeatureEnabled("tunneled-playback", true);
        mediaFormat.setInteger("audio-session-id", i);
    }

    /* renamed from: s1 */
    private static boolean m19908s1() {
        return "NVIDIA".equals(C2458p0.f10468c);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0825, code lost:
        if (r0.equals("AFTN") == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:454:0x07cf, code lost:
        if (r0.equals("NX541J") == false) goto L36;
     */
    /* renamed from: u1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean m19909u1() {
        char c;
        int i = C2458p0.f10466a;
        char c2 = 5;
        char c3 = 2;
        if (i <= 28) {
            String str = C2458p0.f10467b;
            str.hashCode();
            switch (str.hashCode()) {
                case -1339091551:
                    if (str.equals("dangal")) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case -1220081023:
                    if (str.equals("dangalFHD")) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case -1220066608:
                    if (str.equals("dangalUHD")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case -1012436106:
                    if (str.equals("oneday")) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case -64886864:
                    if (str.equals("magnolia")) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                case 825323514:
                    if (str.equals("machuca")) {
                        c = 5;
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            switch (c) {
                case 0:
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                    return true;
            }
        }
        if (i > 27 || !"HWEML".equals(C2458p0.f10467b)) {
            if (i <= 26) {
                String str2 = C2458p0.f10467b;
                str2.hashCode();
                switch (str2.hashCode()) {
                    case -2144781245:
                        if (str2.equals("GIONEE_SWW1609")) {
                            c2 = 0;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case -2144781185:
                        if (str2.equals("GIONEE_SWW1627")) {
                            c2 = 1;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case -2144781160:
                        if (str2.equals("GIONEE_SWW1631")) {
                            c2 = 2;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case -2097309513:
                        if (str2.equals("K50a40")) {
                            c2 = 3;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case -2022874474:
                        if (str2.equals("CP8676_I02")) {
                            c2 = 4;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case -1978993182:
                        break;
                    case -1978990237:
                        if (str2.equals("NX573J")) {
                            c2 = 6;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case -1936688988:
                        if (str2.equals("PGN528")) {
                            c2 = 7;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case -1936688066:
                        if (str2.equals("PGN610")) {
                            c2 = '\b';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case -1936688065:
                        if (str2.equals("PGN611")) {
                            c2 = '\t';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case -1931988508:
                        if (str2.equals("AquaPowerM")) {
                            c2 = '\n';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case -1885099851:
                        if (str2.equals("RAIJIN")) {
                            c2 = 11;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case -1696512866:
                        if (str2.equals("XT1663")) {
                            c2 = '\f';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case -1680025915:
                        if (str2.equals("ComioS1")) {
                            c2 = '\r';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case -1615810839:
                        if (str2.equals("Phantom6")) {
                            c2 = 14;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case -1600724499:
                        if (str2.equals("pacificrim")) {
                            c2 = 15;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case -1554255044:
                        if (str2.equals("vernee_M5")) {
                            c2 = 16;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case -1481772737:
                        if (str2.equals("panell_dl")) {
                            c2 = 17;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case -1481772730:
                        if (str2.equals("panell_ds")) {
                            c2 = 18;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case -1481772729:
                        if (str2.equals("panell_dt")) {
                            c2 = 19;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case -1320080169:
                        if (str2.equals("GiONEE_GBL7319")) {
                            c2 = 20;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case -1217592143:
                        if (str2.equals("BRAVIA_ATV2")) {
                            c2 = 21;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case -1180384755:
                        if (str2.equals("iris60")) {
                            c2 = 22;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case -1139198265:
                        if (str2.equals("Slate_Pro")) {
                            c2 = 23;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case -1052835013:
                        if (str2.equals("namath")) {
                            c2 = 24;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case -993250464:
                        if (str2.equals("A10-70F")) {
                            c2 = 25;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case -993250458:
                        if (str2.equals("A10-70L")) {
                            c2 = 26;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case -965403638:
                        if (str2.equals("s905x018")) {
                            c2 = 27;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case -958336948:
                        if (str2.equals("ELUGA_Ray_X")) {
                            c2 = 28;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case -879245230:
                        if (str2.equals("tcl_eu")) {
                            c2 = 29;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case -842500323:
                        if (str2.equals("nicklaus_f")) {
                            c2 = 30;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case -821392978:
                        if (str2.equals("A7000-a")) {
                            c2 = 31;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case -797483286:
                        if (str2.equals("SVP-DTV15")) {
                            c2 = ' ';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case -794946968:
                        if (str2.equals("watson")) {
                            c2 = '!';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case -788334647:
                        if (str2.equals("whyred")) {
                            c2 = '\"';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case -782144577:
                        if (str2.equals("OnePlus5T")) {
                            c2 = '#';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case -575125681:
                        if (str2.equals("GiONEE_CBL7513")) {
                            c2 = '$';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case -521118391:
                        if (str2.equals("GIONEE_GBL7360")) {
                            c2 = '%';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case -430914369:
                        if (str2.equals("Pixi4-7_3G")) {
                            c2 = '&';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case -290434366:
                        if (str2.equals("taido_row")) {
                            c2 = '\'';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case -282781963:
                        if (str2.equals("BLACK-1X")) {
                            c2 = '(';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case -277133239:
                        if (str2.equals("Z12_PRO")) {
                            c2 = ')';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case -173639913:
                        if (str2.equals("ELUGA_A3_Pro")) {
                            c2 = '*';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case -56598463:
                        if (str2.equals("woods_fn")) {
                            c2 = '+';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 2126:
                        if (str2.equals("C1")) {
                            c2 = ',';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 2564:
                        if (str2.equals("Q5")) {
                            c2 = '-';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 2715:
                        if (str2.equals("V1")) {
                            c2 = '.';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 2719:
                        if (str2.equals("V5")) {
                            c2 = '/';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 3091:
                        if (str2.equals("b5")) {
                            c2 = '0';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 3483:
                        if (str2.equals("mh")) {
                            c2 = '1';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 73405:
                        if (str2.equals("JGZ")) {
                            c2 = '2';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 75537:
                        if (str2.equals("M04")) {
                            c2 = '3';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 75739:
                        if (str2.equals("M5c")) {
                            c2 = '4';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 76779:
                        if (str2.equals("MX6")) {
                            c2 = '5';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 78669:
                        if (str2.equals("P85")) {
                            c2 = '6';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 79305:
                        if (str2.equals("PLE")) {
                            c2 = '7';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 80618:
                        if (str2.equals("QX1")) {
                            c2 = '8';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 88274:
                        if (str2.equals("Z80")) {
                            c2 = '9';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 98846:
                        if (str2.equals("cv1")) {
                            c2 = ':';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 98848:
                        if (str2.equals("cv3")) {
                            c2 = ';';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 99329:
                        if (str2.equals("deb")) {
                            c2 = '<';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 101481:
                        if (str2.equals("flo")) {
                            c2 = '=';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 1513190:
                        if (str2.equals("1601")) {
                            c2 = '>';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 1514184:
                        if (str2.equals("1713")) {
                            c2 = '?';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 1514185:
                        if (str2.equals("1714")) {
                            c2 = '@';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 2133089:
                        if (str2.equals("F01H")) {
                            c2 = 'A';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 2133091:
                        if (str2.equals("F01J")) {
                            c2 = 'B';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 2133120:
                        if (str2.equals("F02H")) {
                            c2 = 'C';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 2133151:
                        if (str2.equals("F03H")) {
                            c2 = 'D';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 2133182:
                        if (str2.equals("F04H")) {
                            c2 = 'E';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 2133184:
                        if (str2.equals("F04J")) {
                            c2 = 'F';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 2436959:
                        if (str2.equals("P681")) {
                            c2 = 'G';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 2463773:
                        if (str2.equals("Q350")) {
                            c2 = 'H';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 2464648:
                        if (str2.equals("Q427")) {
                            c2 = 'I';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 2689555:
                        if (str2.equals("XE2X")) {
                            c2 = 'J';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 3154429:
                        if (str2.equals("fugu")) {
                            c2 = 'K';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 3284551:
                        if (str2.equals("kate")) {
                            c2 = 'L';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 3351335:
                        if (str2.equals("mido")) {
                            c2 = 'M';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 3386211:
                        if (str2.equals("p212")) {
                            c2 = 'N';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 41325051:
                        if (str2.equals("MEIZU_M5")) {
                            c2 = 'O';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 51349633:
                        if (str2.equals("601LV")) {
                            c2 = 'P';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 51350594:
                        if (str2.equals("602LV")) {
                            c2 = 'Q';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 55178625:
                        if (str2.equals("Aura_Note_2")) {
                            c2 = 'R';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 61542055:
                        if (str2.equals("A1601")) {
                            c2 = 'S';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 65355429:
                        if (str2.equals("E5643")) {
                            c2 = 'T';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 66214468:
                        if (str2.equals("F3111")) {
                            c2 = 'U';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 66214470:
                        if (str2.equals("F3113")) {
                            c2 = 'V';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 66214473:
                        if (str2.equals("F3116")) {
                            c2 = 'W';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 66215429:
                        if (str2.equals("F3211")) {
                            c2 = 'X';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 66215431:
                        if (str2.equals("F3213")) {
                            c2 = 'Y';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 66215433:
                        if (str2.equals("F3215")) {
                            c2 = 'Z';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 66216390:
                        if (str2.equals("F3311")) {
                            c2 = '[';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 76402249:
                        if (str2.equals("PRO7S")) {
                            c2 = '\\';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 76404105:
                        if (str2.equals("Q4260")) {
                            c2 = ']';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 76404911:
                        if (str2.equals("Q4310")) {
                            c2 = '^';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 80963634:
                        if (str2.equals("V23GB")) {
                            c2 = '_';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 82882791:
                        if (str2.equals("X3_HK")) {
                            c2 = '`';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 98715550:
                        if (str2.equals("i9031")) {
                            c2 = 'a';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 101370885:
                        if (str2.equals("l5460")) {
                            c2 = 'b';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 102844228:
                        if (str2.equals("le_x6")) {
                            c2 = 'c';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 165221241:
                        if (str2.equals("A2016a40")) {
                            c2 = 'd';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 182191441:
                        if (str2.equals("CPY83_I00")) {
                            c2 = 'e';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 245388979:
                        if (str2.equals("marino_f")) {
                            c2 = 'f';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 287431619:
                        if (str2.equals("griffin")) {
                            c2 = 'g';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 307593612:
                        if (str2.equals("A7010a48")) {
                            c2 = 'h';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 308517133:
                        if (str2.equals("A7020a48")) {
                            c2 = 'i';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 316215098:
                        if (str2.equals("TB3-730F")) {
                            c2 = 'j';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 316215116:
                        if (str2.equals("TB3-730X")) {
                            c2 = 'k';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 316246811:
                        if (str2.equals("TB3-850F")) {
                            c2 = 'l';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 316246818:
                        if (str2.equals("TB3-850M")) {
                            c2 = 'm';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 407160593:
                        if (str2.equals("Pixi5-10_4G")) {
                            c2 = 'n';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 507412548:
                        if (str2.equals("QM16XE_U")) {
                            c2 = 'o';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 793982701:
                        if (str2.equals("GIONEE_WBL5708")) {
                            c2 = 'p';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 794038622:
                        if (str2.equals("GIONEE_WBL7365")) {
                            c2 = 'q';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 794040393:
                        if (str2.equals("GIONEE_WBL7519")) {
                            c2 = 'r';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 835649806:
                        if (str2.equals("manning")) {
                            c2 = 's';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 917340916:
                        if (str2.equals("A7000plus")) {
                            c2 = 't';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 958008161:
                        if (str2.equals("j2xlteins")) {
                            c2 = 'u';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 1060579533:
                        if (str2.equals("panell_d")) {
                            c2 = 'v';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 1150207623:
                        if (str2.equals("LS-5017")) {
                            c2 = 'w';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 1176899427:
                        if (str2.equals("itel_S41")) {
                            c2 = 'x';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 1280332038:
                        if (str2.equals("hwALE-H")) {
                            c2 = 'y';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 1306947716:
                        if (str2.equals("EverStar_S")) {
                            c2 = 'z';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 1349174697:
                        if (str2.equals("htc_e56ml_dtul")) {
                            c2 = '{';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 1522194893:
                        if (str2.equals("woods_f")) {
                            c2 = '|';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 1691543273:
                        if (str2.equals("CPH1609")) {
                            c2 = '}';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 1691544261:
                        if (str2.equals("CPH1715")) {
                            c2 = '~';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 1709443163:
                        if (str2.equals("iball8735_9806")) {
                            c2 = 127;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 1865889110:
                        if (str2.equals("santoni")) {
                            c2 = 128;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 1906253259:
                        if (str2.equals("PB2-670M")) {
                            c2 = 129;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 1977196784:
                        if (str2.equals("Infinix-X572")) {
                            c2 = 130;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 2006372676:
                        if (str2.equals("BRAVIA_ATV3_4K")) {
                            c2 = 131;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 2019281702:
                        if (str2.equals("DM-01K")) {
                            c2 = 132;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 2029784656:
                        if (str2.equals("HWBLN-H")) {
                            c2 = 133;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 2030379515:
                        if (str2.equals("HWCAM-H")) {
                            c2 = 134;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 2033393791:
                        if (str2.equals("ASUS_X00AD_2")) {
                            c2 = 135;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 2047190025:
                        if (str2.equals("ELUGA_Note")) {
                            c2 = 136;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 2047252157:
                        if (str2.equals("ELUGA_Prim")) {
                            c2 = 137;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 2048319463:
                        if (str2.equals("HWVNS-H")) {
                            c2 = 138;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 2048855701:
                        if (str2.equals("HWWAS-H")) {
                            c2 = 139;
                            break;
                        }
                        c2 = 65535;
                        break;
                    default:
                        c2 = 65535;
                        break;
                }
                switch (c2) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case '\b':
                    case '\t':
                    case '\n':
                    case 11:
                    case '\f':
                    case '\r':
                    case 14:
                    case 15:
                    case 16:
                    case 17:
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                    case 29:
                    case 30:
                    case 31:
                    case ' ':
                    case '!':
                    case '\"':
                    case '#':
                    case '$':
                    case '%':
                    case '&':
                    case '\'':
                    case '(':
                    case ')':
                    case '*':
                    case '+':
                    case ',':
                    case '-':
                    case '.':
                    case '/':
                    case '0':
                    case '1':
                    case '2':
                    case '3':
                    case '4':
                    case '5':
                    case '6':
                    case '7':
                    case '8':
                    case '9':
                    case ':':
                    case ';':
                    case '<':
                    case '=':
                    case '>':
                    case '?':
                    case '@':
                    case 'A':
                    case 'B':
                    case 'C':
                    case 'D':
                    case 'E':
                    case 'F':
                    case 'G':
                    case 'H':
                    case 'I':
                    case 'J':
                    case 'K':
                    case 'L':
                    case 'M':
                    case 'N':
                    case 'O':
                    case 'P':
                    case 'Q':
                    case 'R':
                    case 'S':
                    case 'T':
                    case 'U':
                    case 'V':
                    case 'W':
                    case 'X':
                    case 'Y':
                    case 'Z':
                    case '[':
                    case '\\':
                    case ']':
                    case '^':
                    case '_':
                    case '`':
                    case 'a':
                    case 'b':
                    case 'c':
                    case 'd':
                    case 'e':
                    case 'f':
                    case 'g':
                    case 'h':
                    case 'i':
                    case 'j':
                    case 'k':
                    case 'l':
                    case 'm':
                    case 'n':
                    case 'o':
                    case 'p':
                    case 'q':
                    case 'r':
                    case 's':
                    case 't':
                    case 'u':
                    case 'v':
                    case 'w':
                    case 'x':
                    case 'y':
                    case 'z':
                    case '{':
                    case '|':
                    case '}':
                    case '~':
                    case 127:
                    case 128:
                    case 129:
                    case 130:
                    case PatchStatus.CODE_LOAD_LIB_UNDEFINED /* 131 */:
                    case PatchStatus.CODE_LOAD_LIB_CPUABIS /* 132 */:
                    case PatchStatus.CODE_LOAD_LIB_JSON /* 133 */:
                    case PatchStatus.CODE_LOAD_LIB_LOST /* 134 */:
                    case PatchStatus.CODE_LOAD_LIB_UNZIP /* 135 */:
                    case PatchStatus.CODE_LOAD_LIB_INJECT /* 136 */:
                    case PatchStatus.CODE_LOAD_LIB_NS /* 137 */:
                    case 138:
                    case 139:
                        break;
                    default:
                        String str3 = C2458p0.f10469d;
                        str3.hashCode();
                        switch (str3.hashCode()) {
                            case -594534941:
                                if (str3.equals("JSN-L21")) {
                                    c3 = 0;
                                    break;
                                }
                                c3 = 65535;
                                break;
                            case 2006354:
                                if (str3.equals("AFTA")) {
                                    c3 = 1;
                                    break;
                                }
                                c3 = 65535;
                                break;
                            case 2006367:
                                break;
                            default:
                                c3 = 65535;
                                break;
                        }
                        switch (c3) {
                        }
                }
                return true;
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: v1 */
    private static int m19910v1(C2073s c2073s, String str, int i, int i2) {
        char c;
        int i3;
        if (i == -1 || i2 == -1) {
            return -1;
        }
        str.hashCode();
        int i4 = 4;
        switch (str.hashCode()) {
            case -1664118616:
                if (str.equals("video/3gpp")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case -1662541442:
                if (str.equals("video/hevc")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 1187890754:
                if (str.equals("video/mp4v-es")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 1331836730:
                if (str.equals("video/avc")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 1599127256:
                if (str.equals("video/x-vnd.on2.vp8")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case 1599127257:
                if (str.equals("video/x-vnd.on2.vp9")) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        switch (c) {
            case 0:
            case 2:
            case 4:
                i3 = i * i2;
                i4 = 2;
                break;
            case 1:
            case 5:
                i3 = i * i2;
                break;
            case 3:
                String str2 = C2458p0.f10469d;
                if (!"BRAVIA 4K 2015".equals(str2) && (!"Amazon".equals(C2458p0.f10468c) || (!"KFSOWI".equals(str2) && (!"AFTS".equals(str2) || !c2073s.f9102g)))) {
                    i3 = C2458p0.m11966k(i, 16) * C2458p0.m11966k(i2, 16) * 16 * 16;
                    i4 = 2;
                    break;
                } else {
                    return -1;
                }
                break;
            default:
                return -1;
        }
        return (i3 * 3) / (i4 * 2);
    }

    /* renamed from: w1 */
    private static Point m19911w1(C2073s c2073s, C2503v0 c2503v0) {
        int[] iArr;
        int i = c2503v0.f10668r;
        int i2 = c2503v0.f10667q;
        boolean z = i > i2;
        int i3 = z ? i : i2;
        if (z) {
            i = i2;
        }
        float f = i / i3;
        for (int i4 : f17722K0) {
            int i5 = (int) (i4 * f);
            if (i4 <= i3 || i5 <= i) {
                break;
            }
            if (C2458p0.f10466a >= 21) {
                int i6 = z ? i5 : i4;
                if (!z) {
                    i4 = i5;
                }
                Point mo7919b = c2073s.mo7919b(i6, i4);
                if (c2073s.mo7928t(mo7919b.x, mo7919b.y, c2503v0.f10669s)) {
                    return mo7919b;
                }
            } else {
                try {
                    int m11966k = C2458p0.m11966k(i4, 16) * 16;
                    int m11966k2 = C2458p0.m11966k(i5, 16) * 16;
                    if (m11966k * m11966k2 <= C2077v.m10106I()) {
                        int i7 = z ? m11966k2 : m11966k;
                        if (!z) {
                            m11966k = m11966k2;
                        }
                        return new Point(i7, m11966k);
                    }
                } catch (C2077v.C2080c unused) {
                }
            }
        }
        return null;
    }

    /* renamed from: y1 */
    private static List<C2073s> m19912y1(AbstractC2076u abstractC2076u, C2503v0 c2503v0, boolean z, boolean z2) {
        Pair<Integer, Integer> m10122l;
        String str;
        String str2 = c2503v0.f10662l;
        if (str2 == null) {
            return Collections.emptyList();
        }
        List<C2073s> m10126p = C2077v.m10126p(abstractC2076u.mo7869a(str2, z, z2), c2503v0);
        if ("video/dolby-vision".equals(str2) && (m10122l = C2077v.m10122l(c2503v0)) != null) {
            int intValue = ((Integer) m10122l.first).intValue();
            if (intValue == 16 || intValue == 256) {
                str = "video/hevc";
            } else if (intValue == 512) {
                str = "video/avc";
            }
            m10126p.addAll(abstractC2076u.mo7869a(str, z, z2));
        }
        return Collections.unmodifiableList(m10126p);
    }

    /* renamed from: z1 */
    protected static int m19913z1(C2073s c2073s, C2503v0 c2503v0) {
        if (c2503v0.f10663m != -1) {
            int size = c2503v0.f10664n.size();
            int i = 0;
            for (int i2 = 0; i2 < size; i2++) {
                i += c2503v0.f10664n.get(i2).length;
            }
            return c2503v0.f10663m + i;
        }
        return m19910v1(c2073s, c2503v0.f10662l, c2503v0.f10667q, c2503v0.f10668r);
    }

    @SuppressLint({"InlinedApi"})
    @TargetApi(21)
    /* renamed from: A1 */
    protected MediaFormat mo15932A1(C2503v0 c2503v0, String str, C4602a c4602a, float f, boolean z, int i) {
        Pair<Integer, Integer> m10122l;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString(IMediaFormat.KEY_MIME, str);
        mediaFormat.setInteger("width", c2503v0.f10667q);
        mediaFormat.setInteger("height", c2503v0.f10668r);
        C2085w.m10158e(mediaFormat, c2503v0.f10664n);
        C2085w.m10156c(mediaFormat, "frame-rate", c2503v0.f10669s);
        C2085w.m10157d(mediaFormat, "rotation-degrees", c2503v0.f10670t);
        C2085w.m10155b(mediaFormat, c2503v0.f10674x);
        if ("video/dolby-vision".equals(c2503v0.f10662l) && (m10122l = C2077v.m10122l(c2503v0)) != null) {
            C2085w.m10157d(mediaFormat, "profile", ((Integer) m10122l.first).intValue());
        }
        mediaFormat.setInteger("max-width", c4602a.f17763a);
        mediaFormat.setInteger("max-height", c4602a.f17764b);
        C2085w.m10157d(mediaFormat, "max-input-size", c4602a.f17765c);
        if (C2458p0.f10466a >= 23) {
            mediaFormat.setInteger("priority", 0);
            if (f != -1.0f) {
                mediaFormat.setFloat("operating-rate", f);
            }
        }
        if (z) {
            mediaFormat.setInteger("no-post-process", 1);
            mediaFormat.setInteger("auto-frc", 0);
        }
        if (i != 0) {
            m19907r1(mediaFormat, i);
        }
        return mediaFormat;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2074t, p063c.p118i.p119a.p120a.AbstractC1833h0
    /* renamed from: D */
    public void mo7156D() {
        m19906p1();
        m19905o1();
        this.f17736Y0 = false;
        this.f17726O0.mo15953g();
        this.f17761x1 = null;
        try {
            super.mo7156D();
        } finally {
            this.f17727P0.mo15974c(this.f9119G0);
        }
    }

    /* renamed from: D1 */
    protected boolean mo15933D1(long j, boolean z) {
        int mo7564L = mo7564L(j);
        if (mo7564L == 0) {
            return false;
        }
        C1746d c1746d = this.f9119G0;
        c1746d.f7719i++;
        int i = this.f17746i1 + mo7564L;
        if (z) {
            c1746d.f7716f += i;
        } else {
            mo15943Y1(i);
        }
        mo7944l0();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2074t, p063c.p118i.p119a.p120a.AbstractC1833h0
    /* renamed from: E */
    public void mo7157E(boolean z, boolean z2) {
        super.mo7157E(z, z2);
        boolean z3 = mo7586y().f10640b;
        C2427f.m11767f(!z3 || this.f17760w1 != 0);
        if (this.f17759v1 != z3) {
            this.f17759v1 = z3;
            mo7933U0();
        }
        this.f17727P0.mo15976e(this.f9119G0);
        this.f17726O0.mo15954h();
        this.f17739b1 = z2;
        this.f17740c1 = false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2074t, p063c.p118i.p119a.p120a.AbstractC1833h0
    /* renamed from: F */
    public void mo7158F(long j, boolean z) {
        super.mo7158F(j, z);
        m19905o1();
        this.f17726O0.mo15958l();
        this.f17747j1 = -9223372036854775807L;
        this.f17741d1 = -9223372036854775807L;
        this.f17745h1 = 0;
        if (z) {
            m19900Q1();
        } else {
            this.f17742e1 = -9223372036854775807L;
        }
    }

    /* renamed from: F1 */
    void mo15934F1() {
        this.f17740c1 = true;
        if (!this.f17738a1) {
            this.f17738a1 = true;
            this.f17727P0.mo15987y(this.f17734W0);
            this.f17736Y0 = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2074t, p063c.p118i.p119a.p120a.AbstractC1833h0
    /* renamed from: G */
    public void mo7159G() {
        try {
            super.mo7159G();
            Surface surface = this.f17735X0;
            if (surface == null) {
                return;
            }
            if (this.f17734W0 == surface) {
                this.f17734W0 = null;
            }
            surface.release();
            this.f17735X0 = null;
        } catch (Throwable th) {
            if (this.f17735X0 != null) {
                Surface surface2 = this.f17734W0;
                Surface surface3 = this.f17735X0;
                if (surface2 == surface3) {
                    this.f17734W0 = null;
                }
                surface3.release();
                this.f17735X0 = null;
            }
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2074t, p063c.p118i.p119a.p120a.AbstractC1833h0
    /* renamed from: H */
    public void mo7160H() {
        super.mo7160H();
        this.f17744g1 = 0;
        this.f17743f1 = SystemClock.elapsedRealtime();
        this.f17748k1 = SystemClock.elapsedRealtime() * 1000;
        this.f17749l1 = 0L;
        this.f17750m1 = 0;
        this.f17726O0.mo15959m();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2074t, p063c.p118i.p119a.p120a.AbstractC1833h0
    /* renamed from: I */
    public void mo7161I() {
        this.f17742e1 = -9223372036854775807L;
        m19892E1();
        m19893G1();
        this.f17726O0.mo15960n();
        super.mo7161I();
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2074t
    /* renamed from: I0 */
    protected void mo7162I0(String str, long j, long j2) {
        this.f17727P0.mo15972a(str, j, j2);
        this.f17732U0 = mo15945q1(str);
        this.f17733V0 = ((C2073s) C2427f.m11766e(mo7949p0())).mo7926n();
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2074t
    /* renamed from: J0 */
    protected void mo7163J0(String str) {
        this.f17727P0.mo15973b(str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2074t
    /* renamed from: K0 */
    public C1750g mo7164K0(C2508w0 c2508w0) {
        C1750g mo7164K0 = super.mo7164K0(c2508w0);
        this.f17727P0.mo15977f(c2508w0.f10716b, mo7164K0);
        return mo7164K0;
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2074t
    /* renamed from: L0 */
    protected void mo7165L0(C2503v0 c2503v0, MediaFormat mediaFormat) {
        AbstractC2069q mo7948o0 = mo7948o0();
        if (mo7948o0 != null) {
            mo7948o0.mo7880j(this.f17737Z0);
        }
        if (this.f17759v1) {
            this.f17751n1 = c2503v0.f10667q;
            this.f17752o1 = c2503v0.f10668r;
        } else {
            C2427f.m11766e(mediaFormat);
            boolean z = mediaFormat.containsKey("crop-right") && mediaFormat.containsKey("crop-left") && mediaFormat.containsKey("crop-bottom") && mediaFormat.containsKey("crop-top");
            this.f17751n1 = z ? (mediaFormat.getInteger("crop-right") - mediaFormat.getInteger("crop-left")) + 1 : mediaFormat.getInteger("width");
            this.f17752o1 = z ? (mediaFormat.getInteger("crop-bottom") - mediaFormat.getInteger("crop-top")) + 1 : mediaFormat.getInteger("height");
        }
        float f = c2503v0.f10671u;
        this.f17754q1 = f;
        if (C2458p0.f10466a >= 21) {
            int i = c2503v0.f10670t;
            if (i == 90 || i == 270) {
                int i2 = this.f17751n1;
                this.f17751n1 = this.f17752o1;
                this.f17752o1 = i2;
                this.f17754q1 = 1.0f / f;
            }
        } else {
            this.f17753p1 = c2503v0.f10670t;
        }
        this.f17726O0.mo15955i(c2503v0.f10669s);
    }

    /* renamed from: L1 */
    protected void mo15935L1(long j) {
        mo7945l1(j);
        m19894H1();
        this.f9119G0.f7715e++;
        mo15934F1();
        mo7932M0(j);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2074t
    /* renamed from: M0 */
    public void mo7932M0(long j) {
        super.mo7932M0(j);
        if (!this.f17759v1) {
            this.f17746i1--;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2074t
    /* renamed from: N0 */
    public void mo7166N0() {
        super.mo7166N0();
        m19905o1();
    }

    /* renamed from: N1 */
    protected void mo15936N1(AbstractC2069q abstractC2069q, int i, long j) {
        m19894H1();
        C2454n0.m11882a("releaseOutputBuffer");
        abstractC2069q.mo7879i(i, true);
        C2454n0.m11884c();
        this.f17748k1 = SystemClock.elapsedRealtime() * 1000;
        this.f9119G0.f7715e++;
        this.f17745h1 = 0;
        mo15934F1();
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2074t
    /* renamed from: O */
    protected C1750g mo7167O(C2073s c2073s, C2503v0 c2503v0, C2503v0 c2503v02) {
        C1750g mo7920e = c2073s.mo7920e(c2503v0, c2503v02);
        int i = mo7920e.f7735e;
        int i2 = c2503v02.f10667q;
        C4602a c4602a = this.f17731T0;
        if (i2 > c4602a.f17763a || c2503v02.f10668r > c4602a.f17764b) {
            i |= LogType.UNEXP;
        }
        if (m19913z1(c2073s, c2503v02) > this.f17731T0.f17765c) {
            i |= 64;
        }
        int i3 = i;
        return new C1750g(c2073s.f9096a, c2503v0, c2503v02, i3 != 0 ? 0 : mo7920e.f7734d, i3);
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2074t
    /* renamed from: O0 */
    protected void mo7168O0(C1748f c1748f) {
        boolean z = this.f17759v1;
        if (!z) {
            this.f17746i1++;
        }
        if (C2458p0.f10466a >= 23 || !z) {
            return;
        }
        mo15935L1(c1748f.f7725e);
    }

    /* renamed from: O1 */
    protected void mo15937O1(AbstractC2069q abstractC2069q, int i, long j, long j2) {
        m19894H1();
        C2454n0.m11882a("releaseOutputBuffer");
        abstractC2069q.mo7874e(i, j2);
        C2454n0.m11884c();
        this.f17748k1 = SystemClock.elapsedRealtime() * 1000;
        this.f9119G0.f7715e++;
        this.f17745h1 = 0;
        mo15934F1();
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2074t
    /* renamed from: Q0 */
    protected boolean mo7169Q0(long j, long j2, AbstractC2069q abstractC2069q, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, C2503v0 c2503v0) {
        long j4;
        boolean z3;
        C4601q c4601q;
        AbstractC2069q abstractC2069q2;
        int i4;
        long j5;
        long j6;
        C2427f.m11766e(abstractC2069q);
        if (this.f17741d1 == -9223372036854775807L) {
            this.f17741d1 = j;
        }
        if (j3 != this.f17747j1) {
            this.f17726O0.mo15956j(j3);
            this.f17747j1 = j3;
        }
        long mo7952v0 = mo7952v0();
        long j7 = j3 - mo7952v0;
        if (z && !z2) {
            mo15942X1(abstractC2069q, i, j7);
            return true;
        }
        double mo7953w0 = mo7953w0();
        boolean z4 = getState() == 2;
        long elapsedRealtime = SystemClock.elapsedRealtime() * 1000;
        long j8 = (long) ((j3 - j) / mo7953w0);
        if (z4) {
            j8 -= elapsedRealtime - j2;
        }
        if (this.f17734W0 == this.f17735X0) {
            if (!m19890B1(j8)) {
                return false;
            }
            mo15942X1(abstractC2069q, i, j7);
            mo15944Z1(j8);
            return true;
        }
        long j9 = elapsedRealtime - this.f17748k1;
        if (this.f17740c1 ? this.f17738a1 : !z4 && !this.f17739b1) {
            j4 = j9;
            z3 = false;
        } else {
            j4 = j9;
            z3 = true;
        }
        if (!(this.f17742e1 == -9223372036854775807L && j >= mo7952v0 && (z3 || (z4 && mo15941V1(j8, j4))))) {
            if (z4 && j != this.f17741d1) {
                long nanoTime = System.nanoTime();
                long mo15952b = this.f17726O0.mo15952b((j8 * 1000) + nanoTime);
                long j10 = (mo15952b - nanoTime) / 1000;
                boolean z5 = this.f17742e1 != -9223372036854775807L;
                if (mo15939T1(j10, j2, z2) && mo15933D1(j, z5)) {
                    return false;
                }
                if (mo15940U1(j10, j2, z2)) {
                    if (z5) {
                        mo15942X1(abstractC2069q, i, j7);
                    } else {
                        mo15946t1(abstractC2069q, i, j7);
                    }
                    j8 = j10;
                } else {
                    j8 = j10;
                    if (C2458p0.f10466a >= 21) {
                        if (j8 < 50000) {
                            c4601q = this;
                            c4601q.m19897K1(j7, mo15952b, c2503v0);
                            abstractC2069q2 = abstractC2069q;
                            i4 = i;
                            j5 = j7;
                            j6 = mo15952b;
                            c4601q.mo15937O1(abstractC2069q2, i4, j5, j6);
                        }
                    } else if (j8 < 30000) {
                        if (j8 > 11000) {
                            try {
                                Thread.sleep((j8 - 10000) / 1000);
                            } catch (InterruptedException unused) {
                                Thread.currentThread().interrupt();
                                return false;
                            }
                        }
                        m19897K1(j7, mo15952b, c2503v0);
                        mo15936N1(abstractC2069q, i, j7);
                    }
                }
            }
            return false;
        }
        long nanoTime2 = System.nanoTime();
        m19897K1(j7, nanoTime2, c2503v0);
        if (C2458p0.f10466a >= 21) {
            c4601q = this;
            abstractC2069q2 = abstractC2069q;
            i4 = i;
            j5 = j7;
            j6 = nanoTime2;
            c4601q.mo15937O1(abstractC2069q2, i4, j5, j6);
        }
        mo15936N1(abstractC2069q, i, j7);
        mo15944Z1(j8);
        return true;
    }

    /* renamed from: R1 */
    protected void mo15938R1(AbstractC2069q abstractC2069q, Surface surface) {
        abstractC2069q.mo7882l(surface);
    }

    /* renamed from: T1 */
    protected boolean mo15939T1(long j, long j2, boolean z) {
        return m19891C1(j) && !z;
    }

    /* renamed from: U1 */
    protected boolean mo15940U1(long j, long j2, boolean z) {
        return m19890B1(j) && !z;
    }

    /* renamed from: V1 */
    protected boolean mo15941V1(long j, long j2) {
        return m19890B1(j) && j2 > 100000;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2074t
    /* renamed from: W0 */
    public void mo7934W0() {
        super.mo7934W0();
        this.f17746i1 = 0;
    }

    /* renamed from: X1 */
    protected void mo15942X1(AbstractC2069q abstractC2069q, int i, long j) {
        C2454n0.m11882a("skipVideoBuffer");
        abstractC2069q.mo7879i(i, false);
        C2454n0.m11884c();
        this.f9119G0.f7716f++;
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2074t
    /* renamed from: Y */
    protected void mo7171Y(C2073s c2073s, AbstractC2069q abstractC2069q, C2503v0 c2503v0, MediaCrypto mediaCrypto, float f) {
        String str = c2073s.f9098c;
        C4602a mo15947x1 = mo15947x1(c2073s, c2503v0, mo7560B());
        this.f17731T0 = mo15947x1;
        MediaFormat mo15932A1 = mo15932A1(c2503v0, str, mo15947x1, f, this.f17730S0, this.f17759v1 ? this.f17760w1 : 0);
        if (this.f17734W0 == null) {
            if (!m19902W1(c2073s)) {
                throw new IllegalStateException();
            }
            if (this.f17735X0 == null) {
                this.f17735X0 = C4594m.m19869D(this.f17725N0, c2073s.f9102g);
            }
            this.f17734W0 = this.f17735X0;
        }
        abstractC2069q.mo7870a(mo15932A1, this.f17734W0, mediaCrypto, 0);
        if (C2458p0.f10466a < 23 || !this.f17759v1) {
            return;
        }
        this.f17761x1 = new C4603b(abstractC2069q);
    }

    /* renamed from: Y1 */
    protected void mo15943Y1(int i) {
        C1746d c1746d = this.f9119G0;
        c1746d.f7717g += i;
        this.f17744g1 += i;
        int i2 = this.f17745h1 + i;
        this.f17745h1 = i2;
        c1746d.f7718h = Math.max(i2, c1746d.f7718h);
        int i3 = this.f17729R0;
        if (i3 <= 0 || this.f17744g1 < i3) {
            return;
        }
        m19892E1();
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2074t
    /* renamed from: Z */
    protected C2072r mo7936Z(Throwable th, C2073s c2073s) {
        return new C4600p(th, c2073s, this.f17734W0);
    }

    /* renamed from: Z1 */
    protected void mo15944Z1(long j) {
        this.f9119G0.mo7393a(j);
        this.f17749l1 += j;
        this.f17750m1++;
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2074t
    /* renamed from: f1 */
    protected boolean mo7940f1(C2073s c2073s) {
        return this.f17734W0 != null || m19902W1(c2073s);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2479q1, p063c.p118i.p119a.p120a.AbstractC2495s1
    public String getName() {
        return "MediaCodecVideoRenderer";
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2074t
    /* renamed from: h1 */
    protected int mo7177h1(AbstractC2076u abstractC2076u, C2503v0 c2503v0) {
        int i = 0;
        if (!C2470x.m12081s(c2503v0.f10662l)) {
            return C2484r1.m12204a(0);
        }
        boolean z = c2503v0.f10665o != null;
        List<C2073s> m19912y1 = m19912y1(abstractC2076u, c2503v0, z, false);
        if (z && m19912y1.isEmpty()) {
            m19912y1 = m19912y1(abstractC2076u, c2503v0, false, false);
        }
        if (m19912y1.isEmpty()) {
            return C2484r1.m12204a(1);
        }
        if (!AbstractC2074t.m10035i1(c2503v0)) {
            return C2484r1.m12204a(2);
        }
        C2073s c2073s = m19912y1.get(0);
        boolean mo7925m = c2073s.mo7925m(c2503v0);
        int i2 = c2073s.mo7927o(c2503v0) ? 16 : 8;
        if (mo7925m) {
            List<C2073s> m19912y12 = m19912y1(abstractC2076u, c2503v0, z, true);
            if (!m19912y12.isEmpty()) {
                C2073s c2073s2 = m19912y12.get(0);
                if (c2073s2.mo7925m(c2503v0) && c2073s2.mo7927o(c2503v0)) {
                    i = 32;
                }
            }
        }
        return C2484r1.m12205b(mo7925m ? 4 : 3, i2, i);
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2074t, p063c.p118i.p119a.p120a.AbstractC2479q1
    public boolean isReady() {
        Surface surface;
        if (super.isReady() && (this.f17738a1 || (((surface = this.f17735X0) != null && this.f17734W0 == surface) || mo7948o0() == null || this.f17759v1))) {
            this.f17742e1 = -9223372036854775807L;
            return true;
        } else if (this.f17742e1 == -9223372036854775807L) {
            return false;
        } else {
            if (SystemClock.elapsedRealtime() < this.f17742e1) {
                return true;
            }
            this.f17742e1 = -9223372036854775807L;
            return false;
        }
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2074t, p063c.p118i.p119a.p120a.AbstractC1833h0, p063c.p118i.p119a.p120a.AbstractC2479q1
    /* renamed from: k */
    public void mo7572k(float f, float f2) {
        super.mo7572k(f, f2);
        this.f17726O0.mo15957k(f);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC1833h0, p063c.p118i.p119a.p120a.C2291n1.AbstractC2293b
    /* renamed from: p */
    public void mo7180p(int i, Object obj) {
        if (i == 1) {
            m19901S1((Surface) obj);
        } else if (i == 4) {
            this.f17737Z0 = ((Integer) obj).intValue();
            AbstractC2069q mo7948o0 = mo7948o0();
            if (mo7948o0 == null) {
                return;
            }
            mo7948o0.mo7880j(this.f17737Z0);
        } else if (i == 6) {
            this.f17762y1 = (AbstractC4607u) obj;
        } else if (i != 102) {
            super.mo7180p(i, obj);
        } else {
            int intValue = ((Integer) obj).intValue();
            if (this.f17760w1 == intValue) {
                return;
            }
            this.f17760w1 = intValue;
            if (!this.f17759v1) {
                return;
            }
            mo7933U0();
        }
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2074t
    /* renamed from: q0 */
    protected boolean mo7950q0() {
        return this.f17759v1 && C2458p0.f10466a < 23;
    }

    /* renamed from: q1 */
    protected boolean mo15945q1(String str) {
        if (str.startsWith("OMX.google")) {
            return false;
        }
        synchronized (C4601q.class) {
            if (!f17723L0) {
                f17724M0 = m19909u1();
                f17723L0 = true;
            }
        }
        return f17724M0;
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2074t
    /* renamed from: r0 */
    protected float mo7181r0(float f, C2503v0 c2503v0, C2503v0[] c2503v0Arr) {
        float f2 = -1.0f;
        for (C2503v0 c2503v02 : c2503v0Arr) {
            float f3 = c2503v02.f10669s;
            if (f3 != -1.0f) {
                f2 = Math.max(f2, f3);
            }
        }
        if (f2 == -1.0f) {
            return -1.0f;
        }
        return f2 * f;
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2074t
    /* renamed from: t0 */
    protected List<C2073s> mo7184t0(AbstractC2076u abstractC2076u, C2503v0 c2503v0, boolean z) {
        return m19912y1(abstractC2076u, c2503v0, z, this.f17759v1);
    }

    /* renamed from: t1 */
    protected void mo15946t1(AbstractC2069q abstractC2069q, int i, long j) {
        C2454n0.m11882a("dropVideoBuffer");
        abstractC2069q.mo7879i(i, false);
        C2454n0.m11884c();
        mo15943Y1(1);
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2074t
    @TargetApi(29)
    /* renamed from: x0 */
    protected void mo7954x0(C1748f c1748f) {
        if (!this.f17733V0) {
            return;
        }
        ByteBuffer byteBuffer = (ByteBuffer) C2427f.m11766e(c1748f.f7726f);
        if (byteBuffer.remaining() < 7) {
            return;
        }
        byte b = byteBuffer.get();
        short s = byteBuffer.getShort();
        short s2 = byteBuffer.getShort();
        byte b2 = byteBuffer.get();
        byte b3 = byteBuffer.get();
        byteBuffer.position(0);
        if (b != -75 || s != 60 || s2 != 1 || b2 != 4 || b3 != 0) {
            return;
        }
        byte[] bArr = new byte[byteBuffer.remaining()];
        byteBuffer.get(bArr);
        byteBuffer.position(0);
        m19899P1(mo7948o0(), bArr);
    }

    /* renamed from: x1 */
    protected C4602a mo15947x1(C2073s c2073s, C2503v0 c2503v0, C2503v0[] c2503v0Arr) {
        int m19910v1;
        int i = c2503v0.f10667q;
        int i2 = c2503v0.f10668r;
        int m19913z1 = m19913z1(c2073s, c2503v0);
        if (c2503v0Arr.length == 1) {
            if (m19913z1 != -1 && (m19910v1 = m19910v1(c2073s, c2503v0.f10662l, c2503v0.f10667q, c2503v0.f10668r)) != -1) {
                m19913z1 = Math.min((int) (m19913z1 * 1.5f), m19910v1);
            }
            return new C4602a(i, i2, m19913z1);
        }
        int length = c2503v0Arr.length;
        boolean z = false;
        for (int i3 = 0; i3 < length; i3++) {
            C2503v0 c2503v02 = c2503v0Arr[i3];
            if (c2503v0.f10674x != null && c2503v02.f10674x == null) {
                c2503v02 = c2503v02.mo9043l().mo9055J(c2503v0.f10674x).mo9050E();
            }
            if (c2073s.mo7920e(c2503v0, c2503v02).f7734d != 0) {
                int i4 = c2503v02.f10667q;
                z |= i4 == -1 || c2503v02.f10668r == -1;
                i = Math.max(i, i4);
                i2 = Math.max(i2, c2503v02.f10668r);
                m19913z1 = Math.max(m19913z1, m19913z1(c2073s, c2503v02));
            }
        }
        if (z) {
            StringBuilder sb = new StringBuilder(66);
            sb.append("Resolutions unknown. Codec max resolution: ");
            sb.append(i);
            sb.append("x");
            sb.append(i2);
            C2467u.m12054h("MediaCodecVideoRenderer", sb.toString());
            Point m19911w1 = m19911w1(c2073s, c2503v0);
            if (m19911w1 != null) {
                i = Math.max(i, m19911w1.x);
                i2 = Math.max(i2, m19911w1.y);
                m19913z1 = Math.max(m19913z1, m19910v1(c2073s, c2503v0.f10662l, i, i2));
                StringBuilder sb2 = new StringBuilder(57);
                sb2.append("Codec max resolution adjusted to: ");
                sb2.append(i);
                sb2.append("x");
                sb2.append(i2);
                C2467u.m12054h("MediaCodecVideoRenderer", sb2.toString());
            }
        }
        return new C4602a(i, i2, m19913z1);
    }
}

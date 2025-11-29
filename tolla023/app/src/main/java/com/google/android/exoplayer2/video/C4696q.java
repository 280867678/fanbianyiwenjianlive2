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
import com.google.android.exoplayer2.video.AbstractC4709z;
import com.p385uc.crashsdk.export.LogType;
import com.taobao.sophix.PatchStatus;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;
import p063c.p120j.p121a.p122a.C2456p0;
import p063c.p120j.p121a.p122a.C2526r1;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.C2550w0;
import p063c.p120j.p121a.p122a.p126e2.C1788d;
import p063c.p120j.p121a.p122a.p126e2.C1790f;
import p063c.p120j.p121a.p122a.p126e2.C1792g;
import p063c.p120j.p121a.p122a.p143j2.AbstractC2111q;
import p063c.p120j.p121a.p122a.p143j2.AbstractC2116t;
import p063c.p120j.p121a.p122a.p143j2.AbstractC2118u;
import p063c.p120j.p121a.p122a.p143j2.C2114r;
import p063c.p120j.p121a.p122a.p143j2.C2115s;
import p063c.p120j.p121a.p122a.p143j2.C2119v;
import p063c.p120j.p121a.p122a.p143j2.C2127w;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2496n0;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;
import p063c.p120j.p121a.p122a.p167p2.C2509u;
import p063c.p120j.p121a.p122a.p167p2.C2512x;
import tv.danmaku.ijk.media.player.misc.IMediaFormat;

/* renamed from: com.google.android.exoplayer2.video.q */
/* loaded from: classes.dex */
public class C4696q extends AbstractC2116t {

    /* renamed from: K0 */
    private static final int[] f17908K0 = {1920, 1600, 1440, LogType.UNEXP_ANR, 960, 854, 640, 540, 480};

    /* renamed from: L0 */
    private static boolean f17909L0;

    /* renamed from: M0 */
    private static boolean f17910M0;

    /* renamed from: N0 */
    private final Context f17911N0;

    /* renamed from: O0 */
    private final C4703v f17912O0;

    /* renamed from: P0 */
    private final AbstractC4709z.C4710a f17913P0;

    /* renamed from: Q0 */
    private final long f17914Q0;

    /* renamed from: R0 */
    private final int f17915R0;

    /* renamed from: S0 */
    private final boolean f17916S0;

    /* renamed from: T0 */
    private C4697a f17917T0;

    /* renamed from: U0 */
    private boolean f17918U0;

    /* renamed from: V0 */
    private boolean f17919V0;

    /* renamed from: W0 */
    private Surface f17920W0;

    /* renamed from: X0 */
    private Surface f17921X0;

    /* renamed from: Y0 */
    private boolean f17922Y0;

    /* renamed from: Z0 */
    private int f17923Z0;

    /* renamed from: a1 */
    private boolean f17924a1;

    /* renamed from: b1 */
    private boolean f17925b1;

    /* renamed from: c1 */
    private boolean f17926c1;

    /* renamed from: d1 */
    private long f17927d1;

    /* renamed from: e1 */
    private long f17928e1;

    /* renamed from: f1 */
    private long f17929f1;

    /* renamed from: g1 */
    private int f17930g1;

    /* renamed from: h1 */
    private int f17931h1;

    /* renamed from: i1 */
    private int f17932i1;

    /* renamed from: j1 */
    private long f17933j1;

    /* renamed from: k1 */
    private long f17934k1;

    /* renamed from: l1 */
    private long f17935l1;

    /* renamed from: m1 */
    private int f17936m1;

    /* renamed from: n1 */
    private int f17937n1;

    /* renamed from: o1 */
    private int f17938o1;

    /* renamed from: p1 */
    private int f17939p1;

    /* renamed from: q1 */
    private float f17940q1;

    /* renamed from: r1 */
    private int f17941r1;

    /* renamed from: s1 */
    private int f17942s1;

    /* renamed from: t1 */
    private int f17943t1;

    /* renamed from: u1 */
    private float f17944u1;

    /* renamed from: v1 */
    private boolean f17945v1;

    /* renamed from: w1 */
    private int f17946w1;

    /* renamed from: x1 */
    C4698b f17947x1;

    /* renamed from: y1 */
    private AbstractC4702u f17948y1;

    /* renamed from: com.google.android.exoplayer2.video.q$a */
    /* loaded from: classes.dex */
    public static final class C4697a {

        /* renamed from: a */
        public final int f17949a;

        /* renamed from: b */
        public final int f17950b;

        /* renamed from: c */
        public final int f17951c;

        public C4697a(int i, int i2, int i3) {
            this.f17949a = i;
            this.f17950b = i2;
            this.f17951c = i3;
        }
    }

    /* renamed from: com.google.android.exoplayer2.video.q$b */
    /* loaded from: classes.dex */
    public final class C4698b implements AbstractC2111q.AbstractC2113b, Handler.Callback {

        /* renamed from: a */
        private final Handler f17952a;

        public C4698b(AbstractC2111q abstractC2111q) {
            C4696q.this = r1;
            Handler m18364x = C2500p0.m18364x(this);
            this.f17952a = m18364x;
            abstractC2111q.mo19675h(this, m18364x);
        }

        /* renamed from: b */
        private void m11735b(long j) {
            C4696q c4696q = C4696q.this;
            if (this != c4696q.f17947x1) {
                return;
            }
            if (j == Long.MAX_VALUE) {
                c4696q.m11779M1();
                return;
            }
            try {
                c4696q.m11781L1(j);
            } catch (C2456p0 e) {
                C4696q.this.m19765c1(e);
            }
        }

        @Override // p063c.p120j.p121a.p122a.p143j2.AbstractC2111q.AbstractC2113b
        /* renamed from: a */
        public void mo11736a(AbstractC2111q abstractC2111q, long j, long j2) {
            if (C2500p0.f10500a >= 30) {
                m11735b(j);
                return;
            }
            this.f17952a.sendMessageAtFrontOfQueue(Message.obtain(this.f17952a, 0, (int) (j >> 32), (int) j));
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            m11735b(C2500p0.m18423T0(message.arg1, message.arg2));
            return true;
        }
    }

    public C4696q(Context context, AbstractC2111q.AbstractC2112a abstractC2112a, AbstractC2118u abstractC2118u, long j, boolean z, Handler handler, AbstractC4709z abstractC4709z, int i) {
        super(2, abstractC2112a, abstractC2118u, z, 30.0f);
        this.f17914Q0 = j;
        this.f17915R0 = i;
        Context applicationContext = context.getApplicationContext();
        this.f17911N0 = applicationContext;
        this.f17912O0 = new C4703v(applicationContext);
        this.f17913P0 = new AbstractC4709z.C4710a(handler, abstractC4709z);
        this.f17916S0 = m11746s1();
        this.f17928e1 = -9223372036854775807L;
        this.f17937n1 = -1;
        this.f17938o1 = -1;
        this.f17940q1 = -1.0f;
        this.f17923Z0 = 1;
        this.f17946w1 = 0;
        m11751p1();
    }

    public C4696q(Context context, AbstractC2118u abstractC2118u, long j, boolean z, Handler handler, AbstractC4709z abstractC4709z, int i) {
        this(context, AbstractC2111q.AbstractC2112a.f9127a, abstractC2118u, j, z, handler, abstractC4709z, i);
    }

    /* renamed from: B1 */
    private static boolean m11801B1(long j) {
        return j < -30000;
    }

    /* renamed from: C1 */
    private static boolean m11800C1(long j) {
        return j < -500000;
    }

    /* renamed from: E1 */
    private void m11796E1() {
        if (this.f17930g1 > 0) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            this.f17913P0.m11692d(this.f17930g1, elapsedRealtime - this.f17929f1);
            this.f17930g1 = 0;
            this.f17929f1 = elapsedRealtime;
        }
    }

    /* renamed from: G1 */
    private void m11792G1() {
        int i = this.f17936m1;
        if (i != 0) {
            this.f17913P0.m11670z(this.f17935l1, i);
            this.f17935l1 = 0L;
            this.f17936m1 = 0;
        }
    }

    /* renamed from: H1 */
    private void m11790H1() {
        int i = this.f17937n1;
        if (i == -1 && this.f17938o1 == -1) {
            return;
        }
        if (this.f17941r1 == i && this.f17942s1 == this.f17938o1 && this.f17943t1 == this.f17939p1 && this.f17944u1 == this.f17940q1) {
            return;
        }
        this.f17913P0.m11696A(i, this.f17938o1, this.f17939p1, this.f17940q1);
        this.f17941r1 = this.f17937n1;
        this.f17942s1 = this.f17938o1;
        this.f17943t1 = this.f17939p1;
        this.f17944u1 = this.f17940q1;
    }

    /* renamed from: I1 */
    private void m11787I1() {
        if (this.f17922Y0) {
            this.f17913P0.m11671y(this.f17920W0);
        }
    }

    /* renamed from: J1 */
    private void m11785J1() {
        int i = this.f17941r1;
        if (i == -1 && this.f17942s1 == -1) {
            return;
        }
        this.f17913P0.m11696A(i, this.f17942s1, this.f17943t1, this.f17944u1);
    }

    /* renamed from: K1 */
    private void m11783K1(long j, long j2, C2545v0 c2545v0) {
        AbstractC4702u abstractC4702u = this.f17948y1;
        if (abstractC4702u != null) {
            abstractC4702u.mo11732c(j, j2, c2545v0, m19744s0());
        }
    }

    /* renamed from: M1 */
    public void m11779M1() {
        m19767b1();
    }

    /* renamed from: P1 */
    private static void m11773P1(AbstractC2111q abstractC2111q, byte[] bArr) {
        Bundle bundle = new Bundle();
        bundle.putByteArray("hdr10-plus-info", bArr);
        abstractC2111q.mo19679d(bundle);
    }

    /* renamed from: Q1 */
    private void m11771Q1() {
        this.f17928e1 = this.f17914Q0 > 0 ? SystemClock.elapsedRealtime() + this.f17914Q0 : -9223372036854775807L;
    }

    /* renamed from: S1 */
    private void m11769S1(Surface surface) {
        if (surface == null) {
            Surface surface2 = this.f17921X0;
            if (surface2 != null) {
                surface = surface2;
            } else {
                C2115s m19745p0 = m19745p0();
                if (m19745p0 != null && m11764W1(m19745p0)) {
                    surface = C4689m.m11823D(this.f17911N0, m19745p0.f9136g);
                    this.f17921X0 = surface;
                }
            }
        }
        if (this.f17920W0 == surface) {
            if (surface == null || surface == this.f17921X0) {
                return;
            }
            m11785J1();
            m11787I1();
            return;
        }
        this.f17920W0 = surface;
        this.f17912O0.m11717o(surface);
        this.f17922Y0 = false;
        int state = getState();
        AbstractC2111q m19746o0 = m19746o0();
        if (m19746o0 != null) {
            if (C2500p0.f10500a < 23 || surface == null || this.f17918U0) {
                m19778U0();
                m19793F0();
            } else {
                m11770R1(m19746o0, surface);
            }
        }
        if (surface == null || surface == this.f17921X0) {
            m11751p1();
            m11753o1();
            return;
        }
        m11785J1();
        m11753o1();
        if (state != 2) {
            return;
        }
        m11771Q1();
    }

    /* renamed from: W1 */
    private boolean m11764W1(C2115s c2115s) {
        return C2500p0.f10500a >= 23 && !this.f17945v1 && !m11749q1(c2115s.f9130a) && (!c2115s.f9136g || C4689m.m11824C(this.f17911N0));
    }

    /* renamed from: o1 */
    private void m11753o1() {
        AbstractC2111q m19746o0;
        this.f17924a1 = false;
        if (C2500p0.f10500a < 23 || !this.f17945v1 || (m19746o0 = m19746o0()) == null) {
            return;
        }
        this.f17947x1 = new C4698b(m19746o0);
    }

    /* renamed from: p1 */
    private void m11751p1() {
        this.f17941r1 = -1;
        this.f17942s1 = -1;
        this.f17944u1 = -1.0f;
        this.f17943t1 = -1;
    }

    /* renamed from: r1 */
    private static void m11747r1(MediaFormat mediaFormat, int i) {
        mediaFormat.setFeatureEnabled("tunneled-playback", true);
        mediaFormat.setInteger("audio-session-id", i);
    }

    /* renamed from: s1 */
    private static boolean m11746s1() {
        return "NVIDIA".equals(C2500p0.f10502c);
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
    private static boolean m11743u1() {
        char c;
        int i = C2500p0.f10500a;
        char c2 = 5;
        char c3 = 2;
        if (i <= 28) {
            String str = C2500p0.f10501b;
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
        if (i > 27 || !"HWEML".equals(C2500p0.f10501b)) {
            if (i <= 26) {
                String str2 = C2500p0.f10501b;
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
                        String str3 = C2500p0.f10503d;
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
    private static int m11742v1(C2115s c2115s, String str, int i, int i2) {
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
                String str2 = C2500p0.f10503d;
                if (!"BRAVIA 4K 2015".equals(str2) && (!"Amazon".equals(C2500p0.f10502c) || (!"KFSOWI".equals(str2) && (!"AFTS".equals(str2) || !c2115s.f9136g)))) {
                    i3 = C2500p0.m18390k(i, 16) * C2500p0.m18390k(i2, 16) * 16 * 16;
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
    private static Point m11741w1(C2115s c2115s, C2545v0 c2545v0) {
        int[] iArr;
        int i = c2545v0.f10702r;
        int i2 = c2545v0.f10701q;
        boolean z = i > i2;
        int i3 = z ? i : i2;
        if (z) {
            i = i2;
        }
        float f = i / i3;
        for (int i4 : f17908K0) {
            int i5 = (int) (i4 * f);
            if (i4 <= i3 || i5 <= i) {
                break;
            }
            if (C2500p0.f10500a >= 21) {
                int i6 = z ? i5 : i4;
                if (!z) {
                    i4 = i5;
                }
                Point m19823b = c2115s.m19823b(i6, i4);
                if (c2115s.m19805t(m19823b.x, m19823b.y, c2545v0.f10703s)) {
                    return m19823b;
                }
            } else {
                try {
                    int m18390k = C2500p0.m18390k(i4, 16) * 16;
                    int m18390k2 = C2500p0.m18390k(i5, 16) * 16;
                    if (m18390k * m18390k2 <= C2119v.m19725I()) {
                        int i7 = z ? m18390k2 : m18390k;
                        if (!z) {
                            m18390k = m18390k2;
                        }
                        return new Point(i7, m18390k);
                    }
                } catch (C2119v.C2122c unused) {
                }
            }
        }
        return null;
    }

    /* renamed from: y1 */
    private static List<C2115s> m11738y1(AbstractC2118u abstractC2118u, C2545v0 c2545v0, boolean z, boolean z2) {
        Pair<Integer, Integer> m19709l;
        String str;
        String str2 = c2545v0.f10696l;
        if (str2 == null) {
            return Collections.emptyList();
        }
        List<C2115s> m19705p = C2119v.m19705p(abstractC2118u.mo19734a(str2, z, z2), c2545v0);
        if ("video/dolby-vision".equals(str2) && (m19709l = C2119v.m19709l(c2545v0)) != null) {
            int intValue = ((Integer) m19709l.first).intValue();
            if (intValue == 16 || intValue == 256) {
                str = "video/hevc";
            } else if (intValue == 512) {
                str = "video/avc";
            }
            m19705p.addAll(abstractC2118u.mo19734a(str, z, z2));
        }
        return Collections.unmodifiableList(m19705p);
    }

    /* renamed from: z1 */
    protected static int m11737z1(C2115s c2115s, C2545v0 c2545v0) {
        if (c2545v0.f10697m != -1) {
            int size = c2545v0.f10698n.size();
            int i = 0;
            for (int i2 = 0; i2 < size; i2++) {
                i += c2545v0.f10698n.get(i2).length;
            }
            return c2545v0.f10697m + i;
        }
        return m11742v1(c2115s, c2545v0.f10696l, c2545v0.f10701q, c2545v0.f10702r);
    }

    @SuppressLint({"InlinedApi"})
    @TargetApi(21)
    /* renamed from: A1 */
    protected MediaFormat m11802A1(C2545v0 c2545v0, String str, C4697a c4697a, float f, boolean z, int i) {
        Pair<Integer, Integer> m19709l;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString(IMediaFormat.KEY_MIME, str);
        mediaFormat.setInteger("width", c2545v0.f10701q);
        mediaFormat.setInteger("height", c2545v0.f10702r);
        C2127w.m19683e(mediaFormat, c2545v0.f10698n);
        C2127w.m19685c(mediaFormat, "frame-rate", c2545v0.f10703s);
        C2127w.m19684d(mediaFormat, "rotation-degrees", c2545v0.f10704t);
        C2127w.m19686b(mediaFormat, c2545v0.f10708x);
        if ("video/dolby-vision".equals(c2545v0.f10696l) && (m19709l = C2119v.m19709l(c2545v0)) != null) {
            C2127w.m19684d(mediaFormat, "profile", ((Integer) m19709l.first).intValue());
        }
        mediaFormat.setInteger("max-width", c4697a.f17949a);
        mediaFormat.setInteger("max-height", c4697a.f17950b);
        C2127w.m19684d(mediaFormat, "max-input-size", c4697a.f17951c);
        if (C2500p0.f10500a >= 23) {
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
            m11747r1(mediaFormat, i);
        }
        return mediaFormat;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p120j.p121a.p122a.p143j2.AbstractC2116t, p063c.p120j.p121a.p122a.AbstractC1875h0
    /* renamed from: D */
    public void mo11799D() {
        m11751p1();
        m11753o1();
        this.f17922Y0 = false;
        this.f17912O0.m11725g();
        this.f17947x1 = null;
        try {
            super.mo11799D();
        } finally {
            this.f17913P0.m11693c(this.f9153G0);
        }
    }

    /* renamed from: D1 */
    protected boolean m11798D1(long j, boolean z) {
        int m20614L = m20614L(j);
        if (m20614L == 0) {
            return false;
        }
        C1788d c1788d = this.f9153G0;
        c1788d.f7753i++;
        int i = this.f17932i1 + m20614L;
        if (z) {
            c1788d.f7750f += i;
        } else {
            m11761Y1(i);
        }
        m19750l0();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p120j.p121a.p122a.p143j2.AbstractC2116t, p063c.p120j.p121a.p122a.AbstractC1875h0
    /* renamed from: E */
    public void mo11797E(boolean z, boolean z2) {
        super.mo11797E(z, z2);
        boolean z3 = m20611y().f10674b;
        C2469f.m18566f(!z3 || this.f17946w1 != 0);
        if (this.f17945v1 != z3) {
            this.f17945v1 = z3;
            m19778U0();
        }
        this.f17913P0.m11691e(this.f9153G0);
        this.f17912O0.m11724h();
        this.f17925b1 = z2;
        this.f17926c1 = false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p120j.p121a.p122a.p143j2.AbstractC2116t, p063c.p120j.p121a.p122a.AbstractC1875h0
    /* renamed from: F */
    public void mo11795F(long j, boolean z) {
        super.mo11795F(j, z);
        m11753o1();
        this.f17912O0.m11720l();
        this.f17933j1 = -9223372036854775807L;
        this.f17927d1 = -9223372036854775807L;
        this.f17931h1 = 0;
        if (z) {
            m11771Q1();
        } else {
            this.f17928e1 = -9223372036854775807L;
        }
    }

    /* renamed from: F1 */
    void m11794F1() {
        this.f17926c1 = true;
        if (!this.f17924a1) {
            this.f17924a1 = true;
            this.f17913P0.m11671y(this.f17920W0);
            this.f17922Y0 = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p120j.p121a.p122a.p143j2.AbstractC2116t, p063c.p120j.p121a.p122a.AbstractC1875h0
    /* renamed from: G */
    public void mo11793G() {
        try {
            super.mo11793G();
            Surface surface = this.f17921X0;
            if (surface == null) {
                return;
            }
            if (this.f17920W0 == surface) {
                this.f17920W0 = null;
            }
            surface.release();
            this.f17921X0 = null;
        } catch (Throwable th) {
            if (this.f17921X0 != null) {
                Surface surface2 = this.f17920W0;
                Surface surface3 = this.f17921X0;
                if (surface2 == surface3) {
                    this.f17920W0 = null;
                }
                surface3.release();
                this.f17921X0 = null;
            }
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p120j.p121a.p122a.p143j2.AbstractC2116t, p063c.p120j.p121a.p122a.AbstractC1875h0
    /* renamed from: H */
    public void mo11791H() {
        super.mo11791H();
        this.f17930g1 = 0;
        this.f17929f1 = SystemClock.elapsedRealtime();
        this.f17934k1 = SystemClock.elapsedRealtime() * 1000;
        this.f17935l1 = 0L;
        this.f17936m1 = 0;
        this.f17912O0.m11719m();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p120j.p121a.p122a.p143j2.AbstractC2116t, p063c.p120j.p121a.p122a.AbstractC1875h0
    /* renamed from: I */
    public void mo11789I() {
        this.f17928e1 = -9223372036854775807L;
        m11796E1();
        m11792G1();
        this.f17912O0.m11718n();
        super.mo11789I();
    }

    @Override // p063c.p120j.p121a.p122a.p143j2.AbstractC2116t
    /* renamed from: I0 */
    protected void mo11788I0(String str, long j, long j2) {
        this.f17913P0.m11695a(str, j, j2);
        this.f17918U0 = m11749q1(str);
        this.f17919V0 = ((C2115s) C2469f.m18567e(m19745p0())).m19811n();
    }

    @Override // p063c.p120j.p121a.p122a.p143j2.AbstractC2116t
    /* renamed from: J0 */
    protected void mo11786J0(String str) {
        this.f17913P0.m11694b(str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p120j.p121a.p122a.p143j2.AbstractC2116t
    /* renamed from: K0 */
    public C1792g mo11784K0(C2550w0 c2550w0) {
        C1792g mo11784K0 = super.mo11784K0(c2550w0);
        this.f17913P0.m11690f(c2550w0.f10750b, mo11784K0);
        return mo11784K0;
    }

    @Override // p063c.p120j.p121a.p122a.p143j2.AbstractC2116t
    /* renamed from: L0 */
    protected void mo11782L0(C2545v0 c2545v0, MediaFormat mediaFormat) {
        AbstractC2111q m19746o0 = m19746o0();
        if (m19746o0 != null) {
            m19746o0.mo19673j(this.f17923Z0);
        }
        if (this.f17945v1) {
            this.f17937n1 = c2545v0.f10701q;
            this.f17938o1 = c2545v0.f10702r;
        } else {
            C2469f.m18567e(mediaFormat);
            boolean z = mediaFormat.containsKey("crop-right") && mediaFormat.containsKey("crop-left") && mediaFormat.containsKey("crop-bottom") && mediaFormat.containsKey("crop-top");
            this.f17937n1 = z ? (mediaFormat.getInteger("crop-right") - mediaFormat.getInteger("crop-left")) + 1 : mediaFormat.getInteger("width");
            this.f17938o1 = z ? (mediaFormat.getInteger("crop-bottom") - mediaFormat.getInteger("crop-top")) + 1 : mediaFormat.getInteger("height");
        }
        float f = c2545v0.f10705u;
        this.f17940q1 = f;
        if (C2500p0.f10500a >= 21) {
            int i = c2545v0.f10704t;
            if (i == 90 || i == 270) {
                int i2 = this.f17937n1;
                this.f17937n1 = this.f17938o1;
                this.f17938o1 = i2;
                this.f17940q1 = 1.0f / f;
            }
        } else {
            this.f17939p1 = c2545v0.f10704t;
        }
        this.f17912O0.m11723i(c2545v0.f10703s);
    }

    /* renamed from: L1 */
    protected void m11781L1(long j) {
        m19749l1(j);
        m11790H1();
        this.f9153G0.f7749e++;
        m11794F1();
        mo11780M0(j);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p120j.p121a.p122a.p143j2.AbstractC2116t
    /* renamed from: M0 */
    public void mo11780M0(long j) {
        super.mo11780M0(j);
        if (!this.f17945v1) {
            this.f17932i1--;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p120j.p121a.p122a.p143j2.AbstractC2116t
    /* renamed from: N0 */
    public void mo11778N0() {
        super.mo11778N0();
        m11753o1();
    }

    /* renamed from: N1 */
    protected void m11777N1(AbstractC2111q abstractC2111q, int i, long j) {
        m11790H1();
        C2496n0.m18474a("releaseOutputBuffer");
        abstractC2111q.mo19674i(i, true);
        C2496n0.m18472c();
        this.f17934k1 = SystemClock.elapsedRealtime() * 1000;
        this.f9153G0.f7749e++;
        this.f17931h1 = 0;
        m11794F1();
    }

    @Override // p063c.p120j.p121a.p122a.p143j2.AbstractC2116t
    /* renamed from: O */
    protected C1792g mo11776O(C2115s c2115s, C2545v0 c2545v0, C2545v0 c2545v02) {
        C1792g m19820e = c2115s.m19820e(c2545v0, c2545v02);
        int i = m19820e.f7769e;
        int i2 = c2545v02.f10701q;
        C4697a c4697a = this.f17917T0;
        if (i2 > c4697a.f17949a || c2545v02.f10702r > c4697a.f17950b) {
            i |= LogType.UNEXP;
        }
        if (m11737z1(c2115s, c2545v02) > this.f17917T0.f17951c) {
            i |= 64;
        }
        int i3 = i;
        return new C1792g(c2115s.f9130a, c2545v0, c2545v02, i3 != 0 ? 0 : m19820e.f7768d, i3);
    }

    @Override // p063c.p120j.p121a.p122a.p143j2.AbstractC2116t
    /* renamed from: O0 */
    protected void mo11775O0(C1790f c1790f) {
        boolean z = this.f17945v1;
        if (!z) {
            this.f17932i1++;
        }
        if (C2500p0.f10500a >= 23 || !z) {
            return;
        }
        m11781L1(c1790f.f7759e);
    }

    /* renamed from: O1 */
    protected void m11774O1(AbstractC2111q abstractC2111q, int i, long j, long j2) {
        m11790H1();
        C2496n0.m18474a("releaseOutputBuffer");
        abstractC2111q.mo19678e(i, j2);
        C2496n0.m18472c();
        this.f17934k1 = SystemClock.elapsedRealtime() * 1000;
        this.f9153G0.f7749e++;
        this.f17931h1 = 0;
        m11794F1();
    }

    @Override // p063c.p120j.p121a.p122a.p143j2.AbstractC2116t
    /* renamed from: Q0 */
    protected boolean mo11772Q0(long j, long j2, AbstractC2111q abstractC2111q, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, C2545v0 c2545v0) {
        long j4;
        boolean z3;
        C4696q c4696q;
        AbstractC2111q abstractC2111q2;
        int i4;
        long j5;
        long j6;
        C2469f.m18567e(abstractC2111q);
        if (this.f17927d1 == -9223372036854775807L) {
            this.f17927d1 = j;
        }
        if (j3 != this.f17933j1) {
            this.f17912O0.m11722j(j3);
            this.f17933j1 = j3;
        }
        long m19742v0 = m19742v0();
        long j7 = j3 - m19742v0;
        if (z && !z2) {
            m11763X1(abstractC2111q, i, j7);
            return true;
        }
        double m19741w0 = m19741w0();
        boolean z4 = getState() == 2;
        long elapsedRealtime = SystemClock.elapsedRealtime() * 1000;
        long j8 = (long) ((j3 - j) / m19741w0);
        if (z4) {
            j8 -= elapsedRealtime - j2;
        }
        if (this.f17920W0 == this.f17921X0) {
            if (!m11801B1(j8)) {
                return false;
            }
            m11763X1(abstractC2111q, i, j7);
            m11759Z1(j8);
            return true;
        }
        long j9 = elapsedRealtime - this.f17934k1;
        if (this.f17926c1 ? this.f17924a1 : !z4 && !this.f17925b1) {
            j4 = j9;
            z3 = false;
        } else {
            j4 = j9;
            z3 = true;
        }
        if (!(this.f17928e1 == -9223372036854775807L && j >= m19742v0 && (z3 || (z4 && m11766V1(j8, j4))))) {
            if (z4 && j != this.f17927d1) {
                long nanoTime = System.nanoTime();
                long m11730b = this.f17912O0.m11730b((j8 * 1000) + nanoTime);
                long j10 = (m11730b - nanoTime) / 1000;
                boolean z5 = this.f17928e1 != -9223372036854775807L;
                if (m11768T1(j10, j2, z2) && m11798D1(j, z5)) {
                    return false;
                }
                if (m11767U1(j10, j2, z2)) {
                    if (z5) {
                        m11763X1(abstractC2111q, i, j7);
                    } else {
                        m11744t1(abstractC2111q, i, j7);
                    }
                    j8 = j10;
                } else {
                    j8 = j10;
                    if (C2500p0.f10500a >= 21) {
                        if (j8 < 50000) {
                            c4696q = this;
                            c4696q.m11783K1(j7, m11730b, c2545v0);
                            abstractC2111q2 = abstractC2111q;
                            i4 = i;
                            j5 = j7;
                            j6 = m11730b;
                            c4696q.m11774O1(abstractC2111q2, i4, j5, j6);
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
                        m11783K1(j7, m11730b, c2545v0);
                        m11777N1(abstractC2111q, i, j7);
                    }
                }
            }
            return false;
        }
        long nanoTime2 = System.nanoTime();
        m11783K1(j7, nanoTime2, c2545v0);
        if (C2500p0.f10500a >= 21) {
            c4696q = this;
            abstractC2111q2 = abstractC2111q;
            i4 = i;
            j5 = j7;
            j6 = nanoTime2;
            c4696q.m11774O1(abstractC2111q2, i4, j5, j6);
        }
        m11777N1(abstractC2111q, i, j7);
        m11759Z1(j8);
        return true;
    }

    /* renamed from: R1 */
    protected void m11770R1(AbstractC2111q abstractC2111q, Surface surface) {
        abstractC2111q.mo19671l(surface);
    }

    /* renamed from: T1 */
    protected boolean m11768T1(long j, long j2, boolean z) {
        return m11800C1(j) && !z;
    }

    /* renamed from: U1 */
    protected boolean m11767U1(long j, long j2, boolean z) {
        return m11801B1(j) && !z;
    }

    /* renamed from: V1 */
    protected boolean m11766V1(long j, long j2) {
        return m11801B1(j) && j2 > 100000;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p120j.p121a.p122a.p143j2.AbstractC2116t
    /* renamed from: W0 */
    public void mo11765W0() {
        super.mo11765W0();
        this.f17932i1 = 0;
    }

    /* renamed from: X1 */
    protected void m11763X1(AbstractC2111q abstractC2111q, int i, long j) {
        C2496n0.m18474a("skipVideoBuffer");
        abstractC2111q.mo19674i(i, false);
        C2496n0.m18472c();
        this.f9153G0.f7750f++;
    }

    @Override // p063c.p120j.p121a.p122a.p143j2.AbstractC2116t
    /* renamed from: Y */
    protected void mo11762Y(C2115s c2115s, AbstractC2111q abstractC2111q, C2545v0 c2545v0, MediaCrypto mediaCrypto, float f) {
        String str = c2115s.f9132c;
        C4697a m11739x1 = m11739x1(c2115s, c2545v0, m20617B());
        this.f17917T0 = m11739x1;
        MediaFormat m11802A1 = m11802A1(c2545v0, str, m11739x1, f, this.f17916S0, this.f17945v1 ? this.f17946w1 : 0);
        if (this.f17920W0 == null) {
            if (!m11764W1(c2115s)) {
                throw new IllegalStateException();
            }
            if (this.f17921X0 == null) {
                this.f17921X0 = C4689m.m11823D(this.f17911N0, c2115s.f9136g);
            }
            this.f17920W0 = this.f17921X0;
        }
        abstractC2111q.mo19682a(m11802A1, this.f17920W0, mediaCrypto, 0);
        if (C2500p0.f10500a < 23 || !this.f17945v1) {
            return;
        }
        this.f17947x1 = new C4698b(abstractC2111q);
    }

    /* renamed from: Y1 */
    protected void m11761Y1(int i) {
        C1788d c1788d = this.f9153G0;
        c1788d.f7751g += i;
        this.f17930g1 += i;
        int i2 = this.f17931h1 + i;
        this.f17931h1 = i2;
        c1788d.f7752h = Math.max(i2, c1788d.f7752h);
        int i3 = this.f17915R0;
        if (i3 <= 0 || this.f17930g1 < i3) {
            return;
        }
        m11796E1();
    }

    @Override // p063c.p120j.p121a.p122a.p143j2.AbstractC2116t
    /* renamed from: Z */
    protected C2114r mo11760Z(Throwable th, C2115s c2115s) {
        return new C4695p(th, c2115s, this.f17920W0);
    }

    /* renamed from: Z1 */
    protected void m11759Z1(long j) {
        this.f9153G0.m20842a(j);
        this.f17935l1 += j;
        this.f17936m1++;
    }

    @Override // p063c.p120j.p121a.p122a.p143j2.AbstractC2116t
    /* renamed from: f1 */
    protected boolean mo11758f1(C2115s c2115s) {
        return this.f17920W0 != null || m11764W1(c2115s);
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2521q1, p063c.p120j.p121a.p122a.AbstractC2537s1
    public String getName() {
        return "MediaCodecVideoRenderer";
    }

    @Override // p063c.p120j.p121a.p122a.p143j2.AbstractC2116t
    /* renamed from: h1 */
    protected int mo11757h1(AbstractC2118u abstractC2118u, C2545v0 c2545v0) {
        int i = 0;
        if (!C2512x.m18276s(c2545v0.f10696l)) {
            return C2526r1.m18195a(0);
        }
        boolean z = c2545v0.f10699o != null;
        List<C2115s> m11738y1 = m11738y1(abstractC2118u, c2545v0, z, false);
        if (z && m11738y1.isEmpty()) {
            m11738y1 = m11738y1(abstractC2118u, c2545v0, false, false);
        }
        if (m11738y1.isEmpty()) {
            return C2526r1.m18195a(1);
        }
        if (!AbstractC2116t.m19755i1(c2545v0)) {
            return C2526r1.m18195a(2);
        }
        C2115s c2115s = m11738y1.get(0);
        boolean m19812m = c2115s.m19812m(c2545v0);
        int i2 = c2115s.m19810o(c2545v0) ? 16 : 8;
        if (m19812m) {
            List<C2115s> m11738y12 = m11738y1(abstractC2118u, c2545v0, z, true);
            if (!m11738y12.isEmpty()) {
                C2115s c2115s2 = m11738y12.get(0);
                if (c2115s2.m19812m(c2545v0) && c2115s2.m19810o(c2545v0)) {
                    i = 32;
                }
            }
        }
        return C2526r1.m18194b(m19812m ? 4 : 3, i2, i);
    }

    @Override // p063c.p120j.p121a.p122a.p143j2.AbstractC2116t, p063c.p120j.p121a.p122a.AbstractC2521q1
    public boolean isReady() {
        Surface surface;
        if (super.isReady() && (this.f17924a1 || (((surface = this.f17921X0) != null && this.f17920W0 == surface) || m19746o0() == null || this.f17945v1))) {
            this.f17928e1 = -9223372036854775807L;
            return true;
        } else if (this.f17928e1 == -9223372036854775807L) {
            return false;
        } else {
            if (SystemClock.elapsedRealtime() < this.f17928e1) {
                return true;
            }
            this.f17928e1 = -9223372036854775807L;
            return false;
        }
    }

    @Override // p063c.p120j.p121a.p122a.p143j2.AbstractC2116t, p063c.p120j.p121a.p122a.AbstractC1875h0, p063c.p120j.p121a.p122a.AbstractC2521q1
    /* renamed from: k */
    public void mo11756k(float f, float f2) {
        super.mo11756k(f, f2);
        this.f17912O0.m11721k(f);
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC1875h0, p063c.p120j.p121a.p122a.C2333n1.AbstractC2335b
    /* renamed from: p */
    public void mo11752p(int i, Object obj) {
        if (i == 1) {
            m11769S1((Surface) obj);
        } else if (i == 4) {
            this.f17923Z0 = ((Integer) obj).intValue();
            AbstractC2111q m19746o0 = m19746o0();
            if (m19746o0 == null) {
                return;
            }
            m19746o0.mo19673j(this.f17923Z0);
        } else if (i == 6) {
            this.f17948y1 = (AbstractC4702u) obj;
        } else if (i != 102) {
            super.mo11752p(i, obj);
        } else {
            int intValue = ((Integer) obj).intValue();
            if (this.f17946w1 == intValue) {
                return;
            }
            this.f17946w1 = intValue;
            if (!this.f17945v1) {
                return;
            }
            m19778U0();
        }
    }

    @Override // p063c.p120j.p121a.p122a.p143j2.AbstractC2116t
    /* renamed from: q0 */
    protected boolean mo11750q0() {
        return this.f17945v1 && C2500p0.f10500a < 23;
    }

    /* renamed from: q1 */
    protected boolean m11749q1(String str) {
        if (str.startsWith("OMX.google")) {
            return false;
        }
        synchronized (C4696q.class) {
            if (!f17909L0) {
                f17910M0 = m11743u1();
                f17909L0 = true;
            }
        }
        return f17910M0;
    }

    @Override // p063c.p120j.p121a.p122a.p143j2.AbstractC2116t
    /* renamed from: r0 */
    protected float mo11748r0(float f, C2545v0 c2545v0, C2545v0[] c2545v0Arr) {
        float f2 = -1.0f;
        for (C2545v0 c2545v02 : c2545v0Arr) {
            float f3 = c2545v02.f10703s;
            if (f3 != -1.0f) {
                f2 = Math.max(f2, f3);
            }
        }
        if (f2 == -1.0f) {
            return -1.0f;
        }
        return f2 * f;
    }

    @Override // p063c.p120j.p121a.p122a.p143j2.AbstractC2116t
    /* renamed from: t0 */
    protected List<C2115s> mo11745t0(AbstractC2118u abstractC2118u, C2545v0 c2545v0, boolean z) {
        return m11738y1(abstractC2118u, c2545v0, z, this.f17945v1);
    }

    /* renamed from: t1 */
    protected void m11744t1(AbstractC2111q abstractC2111q, int i, long j) {
        C2496n0.m18474a("dropVideoBuffer");
        abstractC2111q.mo19674i(i, false);
        C2496n0.m18472c();
        m11761Y1(1);
    }

    @Override // p063c.p120j.p121a.p122a.p143j2.AbstractC2116t
    @TargetApi(29)
    /* renamed from: x0 */
    protected void mo11740x0(C1790f c1790f) {
        if (!this.f17919V0) {
            return;
        }
        ByteBuffer byteBuffer = (ByteBuffer) C2469f.m18567e(c1790f.f7760f);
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
        m11773P1(m19746o0(), bArr);
    }

    /* renamed from: x1 */
    protected C4697a m11739x1(C2115s c2115s, C2545v0 c2545v0, C2545v0[] c2545v0Arr) {
        int m11742v1;
        int i = c2545v0.f10701q;
        int i2 = c2545v0.f10702r;
        int m11737z1 = m11737z1(c2115s, c2545v0);
        if (c2545v0Arr.length == 1) {
            if (m11737z1 != -1 && (m11742v1 = m11742v1(c2115s, c2545v0.f10696l, c2545v0.f10701q, c2545v0.f10702r)) != -1) {
                m11737z1 = Math.min((int) (m11737z1 * 1.5f), m11742v1);
            }
            return new C4697a(i, i2, m11737z1);
        }
        int length = c2545v0Arr.length;
        boolean z = false;
        for (int i3 = 0; i3 < length; i3++) {
            C2545v0 c2545v02 = c2545v0Arr[i3];
            if (c2545v0.f10708x != null && c2545v02.f10708x == null) {
                c2545v02 = c2545v02.m18052n().m18040J(c2545v0.f10708x).m18045E();
            }
            if (c2115s.m19820e(c2545v0, c2545v02).f7768d != 0) {
                int i4 = c2545v02.f10701q;
                z |= i4 == -1 || c2545v02.f10702r == -1;
                i = Math.max(i, i4);
                i2 = Math.max(i2, c2545v02.f10702r);
                m11737z1 = Math.max(m11737z1, m11737z1(c2115s, c2545v02));
            }
        }
        if (z) {
            StringBuilder sb = new StringBuilder(66);
            sb.append("Resolutions unknown. Codec max resolution: ");
            sb.append(i);
            sb.append("x");
            sb.append(i2);
            C2509u.m18303h("MediaCodecVideoRenderer", sb.toString());
            Point m11741w1 = m11741w1(c2115s, c2545v0);
            if (m11741w1 != null) {
                i = Math.max(i, m11741w1.x);
                i2 = Math.max(i2, m11741w1.y);
                m11737z1 = Math.max(m11737z1, m11742v1(c2115s, c2545v0.f10696l, i, i2));
                StringBuilder sb2 = new StringBuilder(57);
                sb2.append("Codec max resolution adjusted to: ");
                sb2.append(i);
                sb2.append("x");
                sb2.append(i2);
                C2509u.m18303h("MediaCodecVideoRenderer", sb2.toString());
            }
        }
        return new C4697a(i, i2, m11737z1);
    }
}

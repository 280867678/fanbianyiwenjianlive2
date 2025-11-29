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
import com.google.android.exoplayer2.video.AbstractC4636z;
import com.p380uc.crashsdk.export.LogType;
import com.taobao.sophix.PatchStatus;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;
import p063c.p118i.p119a.p120a.C2432p0;
import p063c.p118i.p119a.p120a.C2502r1;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.C2526w0;
import p063c.p118i.p119a.p120a.p124e2.C1764d;
import p063c.p118i.p119a.p120a.p124e2.C1766f;
import p063c.p118i.p119a.p120a.p124e2.C1768g;
import p063c.p118i.p119a.p120a.p141j2.AbstractC2087q;
import p063c.p118i.p119a.p120a.p141j2.AbstractC2092t;
import p063c.p118i.p119a.p120a.p141j2.AbstractC2094u;
import p063c.p118i.p119a.p120a.p141j2.C2090r;
import p063c.p118i.p119a.p120a.p141j2.C2091s;
import p063c.p118i.p119a.p120a.p141j2.C2095v;
import p063c.p118i.p119a.p120a.p141j2.C2103w;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2472n0;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;
import p063c.p118i.p119a.p120a.p165p2.C2485u;
import p063c.p118i.p119a.p120a.p165p2.C2488x;
import tv.danmaku.ijk.media.player.misc.IMediaFormat;

/* renamed from: com.google.android.exoplayer2.video.q */
/* loaded from: classes.dex */
public class C4623q extends AbstractC2092t {

    /* renamed from: K0 */
    private static final int[] f17735K0 = {1920, 1600, 1440, LogType.UNEXP_ANR, 960, 854, 640, 540, 480};

    /* renamed from: L0 */
    private static boolean f17736L0;

    /* renamed from: M0 */
    private static boolean f17737M0;

    /* renamed from: N0 */
    private final Context f17738N0;

    /* renamed from: O0 */
    private final C4630v f17739O0;

    /* renamed from: P0 */
    private final AbstractC4636z.C4637a f17740P0;

    /* renamed from: Q0 */
    private final long f17741Q0;

    /* renamed from: R0 */
    private final int f17742R0;

    /* renamed from: S0 */
    private final boolean f17743S0;

    /* renamed from: T0 */
    private C4624a f17744T0;

    /* renamed from: U0 */
    private boolean f17745U0;

    /* renamed from: V0 */
    private boolean f17746V0;

    /* renamed from: W0 */
    private Surface f17747W0;

    /* renamed from: X0 */
    private Surface f17748X0;

    /* renamed from: Y0 */
    private boolean f17749Y0;

    /* renamed from: Z0 */
    private int f17750Z0;

    /* renamed from: a1 */
    private boolean f17751a1;

    /* renamed from: b1 */
    private boolean f17752b1;

    /* renamed from: c1 */
    private boolean f17753c1;

    /* renamed from: d1 */
    private long f17754d1;

    /* renamed from: e1 */
    private long f17755e1;

    /* renamed from: f1 */
    private long f17756f1;

    /* renamed from: g1 */
    private int f17757g1;

    /* renamed from: h1 */
    private int f17758h1;

    /* renamed from: i1 */
    private int f17759i1;

    /* renamed from: j1 */
    private long f17760j1;

    /* renamed from: k1 */
    private long f17761k1;

    /* renamed from: l1 */
    private long f17762l1;

    /* renamed from: m1 */
    private int f17763m1;

    /* renamed from: n1 */
    private int f17764n1;

    /* renamed from: o1 */
    private int f17765o1;

    /* renamed from: p1 */
    private int f17766p1;

    /* renamed from: q1 */
    private float f17767q1;

    /* renamed from: r1 */
    private int f17768r1;

    /* renamed from: s1 */
    private int f17769s1;

    /* renamed from: t1 */
    private int f17770t1;

    /* renamed from: u1 */
    private float f17771u1;

    /* renamed from: v1 */
    private boolean f17772v1;

    /* renamed from: w1 */
    private int f17773w1;

    /* renamed from: x1 */
    C4625b f17774x1;

    /* renamed from: y1 */
    private AbstractC4629u f17775y1;

    /* renamed from: com.google.android.exoplayer2.video.q$a */
    /* loaded from: classes.dex */
    public static final class C4624a {

        /* renamed from: a */
        public final int f17776a;

        /* renamed from: b */
        public final int f17777b;

        /* renamed from: c */
        public final int f17778c;

        public C4624a(int i, int i2, int i3) {
            this.f17776a = i;
            this.f17777b = i2;
            this.f17778c = i3;
        }
    }

    /* renamed from: com.google.android.exoplayer2.video.q$b */
    /* loaded from: classes.dex */
    public final class C4625b implements AbstractC2087q.AbstractC2089b, Handler.Callback {

        /* renamed from: a */
        private final Handler f17779a;

        public C4625b(AbstractC2087q abstractC2087q) {
            C4623q.this = r1;
            Handler m17357x = C2476p0.m17357x(this);
            this.f17779a = m17357x;
            abstractC2087q.mo18668h(this, m17357x);
        }

        /* renamed from: b */
        private void m10825b(long j) {
            C4623q c4623q = C4623q.this;
            if (this != c4623q.f17774x1) {
                return;
            }
            if (j == Long.MAX_VALUE) {
                c4623q.m10869M1();
                return;
            }
            try {
                c4623q.m10871L1(j);
            } catch (C2432p0 e) {
                C4623q.this.m18758c1(e);
            }
        }

        @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2087q.AbstractC2089b
        /* renamed from: a */
        public void mo10826a(AbstractC2087q abstractC2087q, long j, long j2) {
            if (C2476p0.f10472a >= 30) {
                m10825b(j);
                return;
            }
            this.f17779a.sendMessageAtFrontOfQueue(Message.obtain(this.f17779a, 0, (int) (j >> 32), (int) j));
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            m10825b(C2476p0.m17416T0(message.arg1, message.arg2));
            return true;
        }
    }

    public C4623q(Context context, AbstractC2087q.AbstractC2088a abstractC2088a, AbstractC2094u abstractC2094u, long j, boolean z, Handler handler, AbstractC4636z abstractC4636z, int i) {
        super(2, abstractC2088a, abstractC2094u, z, 30.0f);
        this.f17741Q0 = j;
        this.f17742R0 = i;
        Context applicationContext = context.getApplicationContext();
        this.f17738N0 = applicationContext;
        this.f17739O0 = new C4630v(applicationContext);
        this.f17740P0 = new AbstractC4636z.C4637a(handler, abstractC4636z);
        this.f17743S0 = m10836s1();
        this.f17755e1 = -9223372036854775807L;
        this.f17764n1 = -1;
        this.f17765o1 = -1;
        this.f17767q1 = -1.0f;
        this.f17750Z0 = 1;
        this.f17773w1 = 0;
        m10841p1();
    }

    public C4623q(Context context, AbstractC2094u abstractC2094u, long j, boolean z, Handler handler, AbstractC4636z abstractC4636z, int i) {
        this(context, AbstractC2087q.AbstractC2088a.f9099a, abstractC2094u, j, z, handler, abstractC4636z, i);
    }

    /* renamed from: B1 */
    private static boolean m10891B1(long j) {
        return j < -30000;
    }

    /* renamed from: C1 */
    private static boolean m10890C1(long j) {
        return j < -500000;
    }

    /* renamed from: E1 */
    private void m10886E1() {
        if (this.f17757g1 > 0) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            this.f17740P0.m10782d(this.f17757g1, elapsedRealtime - this.f17756f1);
            this.f17757g1 = 0;
            this.f17756f1 = elapsedRealtime;
        }
    }

    /* renamed from: G1 */
    private void m10882G1() {
        int i = this.f17763m1;
        if (i != 0) {
            this.f17740P0.m10760z(this.f17762l1, i);
            this.f17762l1 = 0L;
            this.f17763m1 = 0;
        }
    }

    /* renamed from: H1 */
    private void m10880H1() {
        int i = this.f17764n1;
        if (i == -1 && this.f17765o1 == -1) {
            return;
        }
        if (this.f17768r1 == i && this.f17769s1 == this.f17765o1 && this.f17770t1 == this.f17766p1 && this.f17771u1 == this.f17767q1) {
            return;
        }
        this.f17740P0.m10786A(i, this.f17765o1, this.f17766p1, this.f17767q1);
        this.f17768r1 = this.f17764n1;
        this.f17769s1 = this.f17765o1;
        this.f17770t1 = this.f17766p1;
        this.f17771u1 = this.f17767q1;
    }

    /* renamed from: I1 */
    private void m10877I1() {
        if (this.f17749Y0) {
            this.f17740P0.m10761y(this.f17747W0);
        }
    }

    /* renamed from: J1 */
    private void m10875J1() {
        int i = this.f17768r1;
        if (i == -1 && this.f17769s1 == -1) {
            return;
        }
        this.f17740P0.m10786A(i, this.f17769s1, this.f17770t1, this.f17771u1);
    }

    /* renamed from: K1 */
    private void m10873K1(long j, long j2, C2521v0 c2521v0) {
        AbstractC4629u abstractC4629u = this.f17775y1;
        if (abstractC4629u != null) {
            abstractC4629u.mo10822c(j, j2, c2521v0, m18737s0());
        }
    }

    /* renamed from: M1 */
    public void m10869M1() {
        m18760b1();
    }

    /* renamed from: P1 */
    private static void m10863P1(AbstractC2087q abstractC2087q, byte[] bArr) {
        Bundle bundle = new Bundle();
        bundle.putByteArray("hdr10-plus-info", bArr);
        abstractC2087q.mo18672d(bundle);
    }

    /* renamed from: Q1 */
    private void m10861Q1() {
        this.f17755e1 = this.f17741Q0 > 0 ? SystemClock.elapsedRealtime() + this.f17741Q0 : -9223372036854775807L;
    }

    /* renamed from: S1 */
    private void m10859S1(Surface surface) {
        if (surface == null) {
            Surface surface2 = this.f17748X0;
            if (surface2 != null) {
                surface = surface2;
            } else {
                C2091s m18738p0 = m18738p0();
                if (m18738p0 != null && m10854W1(m18738p0)) {
                    surface = C4616m.m10913D(this.f17738N0, m18738p0.f9108g);
                    this.f17748X0 = surface;
                }
            }
        }
        if (this.f17747W0 == surface) {
            if (surface == null || surface == this.f17748X0) {
                return;
            }
            m10875J1();
            m10877I1();
            return;
        }
        this.f17747W0 = surface;
        this.f17739O0.m10807o(surface);
        this.f17749Y0 = false;
        int state = getState();
        AbstractC2087q m18739o0 = m18739o0();
        if (m18739o0 != null) {
            if (C2476p0.f10472a < 23 || surface == null || this.f17745U0) {
                m18771U0();
                m18786F0();
            } else {
                m10860R1(m18739o0, surface);
            }
        }
        if (surface == null || surface == this.f17748X0) {
            m10841p1();
            m10843o1();
            return;
        }
        m10875J1();
        m10843o1();
        if (state != 2) {
            return;
        }
        m10861Q1();
    }

    /* renamed from: W1 */
    private boolean m10854W1(C2091s c2091s) {
        return C2476p0.f10472a >= 23 && !this.f17772v1 && !m10839q1(c2091s.f9102a) && (!c2091s.f9108g || C4616m.m10914C(this.f17738N0));
    }

    /* renamed from: o1 */
    private void m10843o1() {
        AbstractC2087q m18739o0;
        this.f17751a1 = false;
        if (C2476p0.f10472a < 23 || !this.f17772v1 || (m18739o0 = m18739o0()) == null) {
            return;
        }
        this.f17774x1 = new C4625b(m18739o0);
    }

    /* renamed from: p1 */
    private void m10841p1() {
        this.f17768r1 = -1;
        this.f17769s1 = -1;
        this.f17771u1 = -1.0f;
        this.f17770t1 = -1;
    }

    /* renamed from: r1 */
    private static void m10837r1(MediaFormat mediaFormat, int i) {
        mediaFormat.setFeatureEnabled("tunneled-playback", true);
        mediaFormat.setInteger("audio-session-id", i);
    }

    /* renamed from: s1 */
    private static boolean m10836s1() {
        return "NVIDIA".equals(C2476p0.f10474c);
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
    private static boolean m10833u1() {
        char c;
        int i = C2476p0.f10472a;
        char c2 = 5;
        char c3 = 2;
        if (i <= 28) {
            String str = C2476p0.f10473b;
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
        if (i > 27 || !"HWEML".equals(C2476p0.f10473b)) {
            if (i <= 26) {
                String str2 = C2476p0.f10473b;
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
                        String str3 = C2476p0.f10475d;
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
    private static int m10832v1(C2091s c2091s, String str, int i, int i2) {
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
                String str2 = C2476p0.f10475d;
                if (!"BRAVIA 4K 2015".equals(str2) && (!"Amazon".equals(C2476p0.f10474c) || (!"KFSOWI".equals(str2) && (!"AFTS".equals(str2) || !c2091s.f9108g)))) {
                    i3 = C2476p0.m17383k(i, 16) * C2476p0.m17383k(i2, 16) * 16 * 16;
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
    private static Point m10831w1(C2091s c2091s, C2521v0 c2521v0) {
        int[] iArr;
        int i = c2521v0.f10674r;
        int i2 = c2521v0.f10673q;
        boolean z = i > i2;
        int i3 = z ? i : i2;
        if (z) {
            i = i2;
        }
        float f = i / i3;
        for (int i4 : f17735K0) {
            int i5 = (int) (i4 * f);
            if (i4 <= i3 || i5 <= i) {
                break;
            }
            if (C2476p0.f10472a >= 21) {
                int i6 = z ? i5 : i4;
                if (!z) {
                    i4 = i5;
                }
                Point m18816b = c2091s.m18816b(i6, i4);
                if (c2091s.m18798t(m18816b.x, m18816b.y, c2521v0.f10675s)) {
                    return m18816b;
                }
            } else {
                try {
                    int m17383k = C2476p0.m17383k(i4, 16) * 16;
                    int m17383k2 = C2476p0.m17383k(i5, 16) * 16;
                    if (m17383k * m17383k2 <= C2095v.m18718I()) {
                        int i7 = z ? m17383k2 : m17383k;
                        if (!z) {
                            m17383k = m17383k2;
                        }
                        return new Point(i7, m17383k);
                    }
                } catch (C2095v.C2098c unused) {
                }
            }
        }
        return null;
    }

    /* renamed from: y1 */
    private static List<C2091s> m10828y1(AbstractC2094u abstractC2094u, C2521v0 c2521v0, boolean z, boolean z2) {
        Pair<Integer, Integer> m18702l;
        String str;
        String str2 = c2521v0.f10668l;
        if (str2 == null) {
            return Collections.emptyList();
        }
        List<C2091s> m18698p = C2095v.m18698p(abstractC2094u.mo18727a(str2, z, z2), c2521v0);
        if ("video/dolby-vision".equals(str2) && (m18702l = C2095v.m18702l(c2521v0)) != null) {
            int intValue = ((Integer) m18702l.first).intValue();
            if (intValue == 16 || intValue == 256) {
                str = "video/hevc";
            } else if (intValue == 512) {
                str = "video/avc";
            }
            m18698p.addAll(abstractC2094u.mo18727a(str, z, z2));
        }
        return Collections.unmodifiableList(m18698p);
    }

    /* renamed from: z1 */
    protected static int m10827z1(C2091s c2091s, C2521v0 c2521v0) {
        if (c2521v0.f10669m != -1) {
            int size = c2521v0.f10670n.size();
            int i = 0;
            for (int i2 = 0; i2 < size; i2++) {
                i += c2521v0.f10670n.get(i2).length;
            }
            return c2521v0.f10669m + i;
        }
        return m10832v1(c2091s, c2521v0.f10668l, c2521v0.f10673q, c2521v0.f10674r);
    }

    @SuppressLint({"InlinedApi"})
    @TargetApi(21)
    /* renamed from: A1 */
    protected MediaFormat m10892A1(C2521v0 c2521v0, String str, C4624a c4624a, float f, boolean z, int i) {
        Pair<Integer, Integer> m18702l;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString(IMediaFormat.KEY_MIME, str);
        mediaFormat.setInteger("width", c2521v0.f10673q);
        mediaFormat.setInteger("height", c2521v0.f10674r);
        C2103w.m18676e(mediaFormat, c2521v0.f10670n);
        C2103w.m18678c(mediaFormat, "frame-rate", c2521v0.f10675s);
        C2103w.m18677d(mediaFormat, "rotation-degrees", c2521v0.f10676t);
        C2103w.m18679b(mediaFormat, c2521v0.f10680x);
        if ("video/dolby-vision".equals(c2521v0.f10668l) && (m18702l = C2095v.m18702l(c2521v0)) != null) {
            C2103w.m18677d(mediaFormat, "profile", ((Integer) m18702l.first).intValue());
        }
        mediaFormat.setInteger("max-width", c4624a.f17776a);
        mediaFormat.setInteger("max-height", c4624a.f17777b);
        C2103w.m18677d(mediaFormat, "max-input-size", c4624a.f17778c);
        if (C2476p0.f10472a >= 23) {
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
            m10837r1(mediaFormat, i);
        }
        return mediaFormat;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2092t, p063c.p118i.p119a.p120a.AbstractC1851h0
    /* renamed from: D */
    public void mo10889D() {
        m10841p1();
        m10843o1();
        this.f17749Y0 = false;
        this.f17739O0.m10815g();
        this.f17774x1 = null;
        try {
            super.mo10889D();
        } finally {
            this.f17740P0.m10783c(this.f9125G0);
        }
    }

    /* renamed from: D1 */
    protected boolean m10888D1(long j, boolean z) {
        int m19607L = m19607L(j);
        if (m19607L == 0) {
            return false;
        }
        C1764d c1764d = this.f9125G0;
        c1764d.f7725i++;
        int i = this.f17759i1 + m19607L;
        if (z) {
            c1764d.f7722f += i;
        } else {
            m10851Y1(i);
        }
        m18743l0();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2092t, p063c.p118i.p119a.p120a.AbstractC1851h0
    /* renamed from: E */
    public void mo10887E(boolean z, boolean z2) {
        super.mo10887E(z, z2);
        boolean z3 = m19604y().f10646b;
        C2445f.m17559f(!z3 || this.f17773w1 != 0);
        if (this.f17772v1 != z3) {
            this.f17772v1 = z3;
            m18771U0();
        }
        this.f17740P0.m10781e(this.f9125G0);
        this.f17739O0.m10814h();
        this.f17752b1 = z2;
        this.f17753c1 = false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2092t, p063c.p118i.p119a.p120a.AbstractC1851h0
    /* renamed from: F */
    public void mo10885F(long j, boolean z) {
        super.mo10885F(j, z);
        m10843o1();
        this.f17739O0.m10810l();
        this.f17760j1 = -9223372036854775807L;
        this.f17754d1 = -9223372036854775807L;
        this.f17758h1 = 0;
        if (z) {
            m10861Q1();
        } else {
            this.f17755e1 = -9223372036854775807L;
        }
    }

    /* renamed from: F1 */
    void m10884F1() {
        this.f17753c1 = true;
        if (!this.f17751a1) {
            this.f17751a1 = true;
            this.f17740P0.m10761y(this.f17747W0);
            this.f17749Y0 = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2092t, p063c.p118i.p119a.p120a.AbstractC1851h0
    /* renamed from: G */
    public void mo10883G() {
        try {
            super.mo10883G();
            Surface surface = this.f17748X0;
            if (surface == null) {
                return;
            }
            if (this.f17747W0 == surface) {
                this.f17747W0 = null;
            }
            surface.release();
            this.f17748X0 = null;
        } catch (Throwable th) {
            if (this.f17748X0 != null) {
                Surface surface2 = this.f17747W0;
                Surface surface3 = this.f17748X0;
                if (surface2 == surface3) {
                    this.f17747W0 = null;
                }
                surface3.release();
                this.f17748X0 = null;
            }
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2092t, p063c.p118i.p119a.p120a.AbstractC1851h0
    /* renamed from: H */
    public void mo10881H() {
        super.mo10881H();
        this.f17757g1 = 0;
        this.f17756f1 = SystemClock.elapsedRealtime();
        this.f17761k1 = SystemClock.elapsedRealtime() * 1000;
        this.f17762l1 = 0L;
        this.f17763m1 = 0;
        this.f17739O0.m10809m();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2092t, p063c.p118i.p119a.p120a.AbstractC1851h0
    /* renamed from: I */
    public void mo10879I() {
        this.f17755e1 = -9223372036854775807L;
        m10886E1();
        m10882G1();
        this.f17739O0.m10808n();
        super.mo10879I();
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2092t
    /* renamed from: I0 */
    protected void mo10878I0(String str, long j, long j2) {
        this.f17740P0.m10785a(str, j, j2);
        this.f17745U0 = m10839q1(str);
        this.f17746V0 = ((C2091s) C2445f.m17560e(m18738p0())).m18804n();
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2092t
    /* renamed from: J0 */
    protected void mo10876J0(String str) {
        this.f17740P0.m10784b(str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2092t
    /* renamed from: K0 */
    public C1768g mo10874K0(C2526w0 c2526w0) {
        C1768g mo10874K0 = super.mo10874K0(c2526w0);
        this.f17740P0.m10780f(c2526w0.f10722b, mo10874K0);
        return mo10874K0;
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2092t
    /* renamed from: L0 */
    protected void mo10872L0(C2521v0 c2521v0, MediaFormat mediaFormat) {
        AbstractC2087q m18739o0 = m18739o0();
        if (m18739o0 != null) {
            m18739o0.mo18666j(this.f17750Z0);
        }
        if (this.f17772v1) {
            this.f17764n1 = c2521v0.f10673q;
            this.f17765o1 = c2521v0.f10674r;
        } else {
            C2445f.m17560e(mediaFormat);
            boolean z = mediaFormat.containsKey("crop-right") && mediaFormat.containsKey("crop-left") && mediaFormat.containsKey("crop-bottom") && mediaFormat.containsKey("crop-top");
            this.f17764n1 = z ? (mediaFormat.getInteger("crop-right") - mediaFormat.getInteger("crop-left")) + 1 : mediaFormat.getInteger("width");
            this.f17765o1 = z ? (mediaFormat.getInteger("crop-bottom") - mediaFormat.getInteger("crop-top")) + 1 : mediaFormat.getInteger("height");
        }
        float f = c2521v0.f10677u;
        this.f17767q1 = f;
        if (C2476p0.f10472a >= 21) {
            int i = c2521v0.f10676t;
            if (i == 90 || i == 270) {
                int i2 = this.f17764n1;
                this.f17764n1 = this.f17765o1;
                this.f17765o1 = i2;
                this.f17767q1 = 1.0f / f;
            }
        } else {
            this.f17766p1 = c2521v0.f10676t;
        }
        this.f17739O0.m10813i(c2521v0.f10675s);
    }

    /* renamed from: L1 */
    protected void m10871L1(long j) {
        m18742l1(j);
        m10880H1();
        this.f9125G0.f7721e++;
        m10884F1();
        mo10870M0(j);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2092t
    /* renamed from: M0 */
    public void mo10870M0(long j) {
        super.mo10870M0(j);
        if (!this.f17772v1) {
            this.f17759i1--;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2092t
    /* renamed from: N0 */
    public void mo10868N0() {
        super.mo10868N0();
        m10843o1();
    }

    /* renamed from: N1 */
    protected void m10867N1(AbstractC2087q abstractC2087q, int i, long j) {
        m10880H1();
        C2472n0.m17467a("releaseOutputBuffer");
        abstractC2087q.mo18667i(i, true);
        C2472n0.m17465c();
        this.f17761k1 = SystemClock.elapsedRealtime() * 1000;
        this.f9125G0.f7721e++;
        this.f17758h1 = 0;
        m10884F1();
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2092t
    /* renamed from: O */
    protected C1768g mo10866O(C2091s c2091s, C2521v0 c2521v0, C2521v0 c2521v02) {
        C1768g m18813e = c2091s.m18813e(c2521v0, c2521v02);
        int i = m18813e.f7741e;
        int i2 = c2521v02.f10673q;
        C4624a c4624a = this.f17744T0;
        if (i2 > c4624a.f17776a || c2521v02.f10674r > c4624a.f17777b) {
            i |= LogType.UNEXP;
        }
        if (m10827z1(c2091s, c2521v02) > this.f17744T0.f17778c) {
            i |= 64;
        }
        int i3 = i;
        return new C1768g(c2091s.f9102a, c2521v0, c2521v02, i3 != 0 ? 0 : m18813e.f7740d, i3);
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2092t
    /* renamed from: O0 */
    protected void mo10865O0(C1766f c1766f) {
        boolean z = this.f17772v1;
        if (!z) {
            this.f17759i1++;
        }
        if (C2476p0.f10472a >= 23 || !z) {
            return;
        }
        m10871L1(c1766f.f7731e);
    }

    /* renamed from: O1 */
    protected void m10864O1(AbstractC2087q abstractC2087q, int i, long j, long j2) {
        m10880H1();
        C2472n0.m17467a("releaseOutputBuffer");
        abstractC2087q.mo18671e(i, j2);
        C2472n0.m17465c();
        this.f17761k1 = SystemClock.elapsedRealtime() * 1000;
        this.f9125G0.f7721e++;
        this.f17758h1 = 0;
        m10884F1();
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2092t
    /* renamed from: Q0 */
    protected boolean mo10862Q0(long j, long j2, AbstractC2087q abstractC2087q, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, C2521v0 c2521v0) {
        long j4;
        boolean z3;
        C4623q c4623q;
        AbstractC2087q abstractC2087q2;
        int i4;
        long j5;
        long j6;
        C2445f.m17560e(abstractC2087q);
        if (this.f17754d1 == -9223372036854775807L) {
            this.f17754d1 = j;
        }
        if (j3 != this.f17760j1) {
            this.f17739O0.m10812j(j3);
            this.f17760j1 = j3;
        }
        long m18735v0 = m18735v0();
        long j7 = j3 - m18735v0;
        if (z && !z2) {
            m10853X1(abstractC2087q, i, j7);
            return true;
        }
        double m18734w0 = m18734w0();
        boolean z4 = getState() == 2;
        long elapsedRealtime = SystemClock.elapsedRealtime() * 1000;
        long j8 = (long) ((j3 - j) / m18734w0);
        if (z4) {
            j8 -= elapsedRealtime - j2;
        }
        if (this.f17747W0 == this.f17748X0) {
            if (!m10891B1(j8)) {
                return false;
            }
            m10853X1(abstractC2087q, i, j7);
            m10849Z1(j8);
            return true;
        }
        long j9 = elapsedRealtime - this.f17761k1;
        if (this.f17753c1 ? this.f17751a1 : !z4 && !this.f17752b1) {
            j4 = j9;
            z3 = false;
        } else {
            j4 = j9;
            z3 = true;
        }
        if (!(this.f17755e1 == -9223372036854775807L && j >= m18735v0 && (z3 || (z4 && m10856V1(j8, j4))))) {
            if (z4 && j != this.f17754d1) {
                long nanoTime = System.nanoTime();
                long m10820b = this.f17739O0.m10820b((j8 * 1000) + nanoTime);
                long j10 = (m10820b - nanoTime) / 1000;
                boolean z5 = this.f17755e1 != -9223372036854775807L;
                if (m10858T1(j10, j2, z2) && m10888D1(j, z5)) {
                    return false;
                }
                if (m10857U1(j10, j2, z2)) {
                    if (z5) {
                        m10853X1(abstractC2087q, i, j7);
                    } else {
                        m10834t1(abstractC2087q, i, j7);
                    }
                    j8 = j10;
                } else {
                    j8 = j10;
                    if (C2476p0.f10472a >= 21) {
                        if (j8 < 50000) {
                            c4623q = this;
                            c4623q.m10873K1(j7, m10820b, c2521v0);
                            abstractC2087q2 = abstractC2087q;
                            i4 = i;
                            j5 = j7;
                            j6 = m10820b;
                            c4623q.m10864O1(abstractC2087q2, i4, j5, j6);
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
                        m10873K1(j7, m10820b, c2521v0);
                        m10867N1(abstractC2087q, i, j7);
                    }
                }
            }
            return false;
        }
        long nanoTime2 = System.nanoTime();
        m10873K1(j7, nanoTime2, c2521v0);
        if (C2476p0.f10472a >= 21) {
            c4623q = this;
            abstractC2087q2 = abstractC2087q;
            i4 = i;
            j5 = j7;
            j6 = nanoTime2;
            c4623q.m10864O1(abstractC2087q2, i4, j5, j6);
        }
        m10867N1(abstractC2087q, i, j7);
        m10849Z1(j8);
        return true;
    }

    /* renamed from: R1 */
    protected void m10860R1(AbstractC2087q abstractC2087q, Surface surface) {
        abstractC2087q.mo18664l(surface);
    }

    /* renamed from: T1 */
    protected boolean m10858T1(long j, long j2, boolean z) {
        return m10890C1(j) && !z;
    }

    /* renamed from: U1 */
    protected boolean m10857U1(long j, long j2, boolean z) {
        return m10891B1(j) && !z;
    }

    /* renamed from: V1 */
    protected boolean m10856V1(long j, long j2) {
        return m10891B1(j) && j2 > 100000;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2092t
    /* renamed from: W0 */
    public void mo10855W0() {
        super.mo10855W0();
        this.f17759i1 = 0;
    }

    /* renamed from: X1 */
    protected void m10853X1(AbstractC2087q abstractC2087q, int i, long j) {
        C2472n0.m17467a("skipVideoBuffer");
        abstractC2087q.mo18667i(i, false);
        C2472n0.m17465c();
        this.f9125G0.f7722f++;
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2092t
    /* renamed from: Y */
    protected void mo10852Y(C2091s c2091s, AbstractC2087q abstractC2087q, C2521v0 c2521v0, MediaCrypto mediaCrypto, float f) {
        String str = c2091s.f9104c;
        C4624a m10829x1 = m10829x1(c2091s, c2521v0, m19610B());
        this.f17744T0 = m10829x1;
        MediaFormat m10892A1 = m10892A1(c2521v0, str, m10829x1, f, this.f17743S0, this.f17772v1 ? this.f17773w1 : 0);
        if (this.f17747W0 == null) {
            if (!m10854W1(c2091s)) {
                throw new IllegalStateException();
            }
            if (this.f17748X0 == null) {
                this.f17748X0 = C4616m.m10913D(this.f17738N0, c2091s.f9108g);
            }
            this.f17747W0 = this.f17748X0;
        }
        abstractC2087q.mo18675a(m10892A1, this.f17747W0, mediaCrypto, 0);
        if (C2476p0.f10472a < 23 || !this.f17772v1) {
            return;
        }
        this.f17774x1 = new C4625b(abstractC2087q);
    }

    /* renamed from: Y1 */
    protected void m10851Y1(int i) {
        C1764d c1764d = this.f9125G0;
        c1764d.f7723g += i;
        this.f17757g1 += i;
        int i2 = this.f17758h1 + i;
        this.f17758h1 = i2;
        c1764d.f7724h = Math.max(i2, c1764d.f7724h);
        int i3 = this.f17742R0;
        if (i3 <= 0 || this.f17757g1 < i3) {
            return;
        }
        m10886E1();
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2092t
    /* renamed from: Z */
    protected C2090r mo10850Z(Throwable th, C2091s c2091s) {
        return new C4622p(th, c2091s, this.f17747W0);
    }

    /* renamed from: Z1 */
    protected void m10849Z1(long j) {
        this.f9125G0.m19835a(j);
        this.f17762l1 += j;
        this.f17763m1++;
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2092t
    /* renamed from: f1 */
    protected boolean mo10848f1(C2091s c2091s) {
        return this.f17747W0 != null || m10854W1(c2091s);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2497q1, p063c.p118i.p119a.p120a.AbstractC2513s1
    public String getName() {
        return "MediaCodecVideoRenderer";
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2092t
    /* renamed from: h1 */
    protected int mo10847h1(AbstractC2094u abstractC2094u, C2521v0 c2521v0) {
        int i = 0;
        if (!C2488x.m17269s(c2521v0.f10668l)) {
            return C2502r1.m17188a(0);
        }
        boolean z = c2521v0.f10671o != null;
        List<C2091s> m10828y1 = m10828y1(abstractC2094u, c2521v0, z, false);
        if (z && m10828y1.isEmpty()) {
            m10828y1 = m10828y1(abstractC2094u, c2521v0, false, false);
        }
        if (m10828y1.isEmpty()) {
            return C2502r1.m17188a(1);
        }
        if (!AbstractC2092t.m18748i1(c2521v0)) {
            return C2502r1.m17188a(2);
        }
        C2091s c2091s = m10828y1.get(0);
        boolean m18805m = c2091s.m18805m(c2521v0);
        int i2 = c2091s.m18803o(c2521v0) ? 16 : 8;
        if (m18805m) {
            List<C2091s> m10828y12 = m10828y1(abstractC2094u, c2521v0, z, true);
            if (!m10828y12.isEmpty()) {
                C2091s c2091s2 = m10828y12.get(0);
                if (c2091s2.m18805m(c2521v0) && c2091s2.m18803o(c2521v0)) {
                    i = 32;
                }
            }
        }
        return C2502r1.m17187b(m18805m ? 4 : 3, i2, i);
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2092t, p063c.p118i.p119a.p120a.AbstractC2497q1
    public boolean isReady() {
        Surface surface;
        if (super.isReady() && (this.f17751a1 || (((surface = this.f17748X0) != null && this.f17747W0 == surface) || m18739o0() == null || this.f17772v1))) {
            this.f17755e1 = -9223372036854775807L;
            return true;
        } else if (this.f17755e1 == -9223372036854775807L) {
            return false;
        } else {
            if (SystemClock.elapsedRealtime() < this.f17755e1) {
                return true;
            }
            this.f17755e1 = -9223372036854775807L;
            return false;
        }
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2092t, p063c.p118i.p119a.p120a.AbstractC1851h0, p063c.p118i.p119a.p120a.AbstractC2497q1
    /* renamed from: k */
    public void mo10846k(float f, float f2) {
        super.mo10846k(f, f2);
        this.f17739O0.m10811k(f);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC1851h0, p063c.p118i.p119a.p120a.C2309n1.AbstractC2311b
    /* renamed from: p */
    public void mo10842p(int i, Object obj) {
        if (i == 1) {
            m10859S1((Surface) obj);
        } else if (i == 4) {
            this.f17750Z0 = ((Integer) obj).intValue();
            AbstractC2087q m18739o0 = m18739o0();
            if (m18739o0 == null) {
                return;
            }
            m18739o0.mo18666j(this.f17750Z0);
        } else if (i == 6) {
            this.f17775y1 = (AbstractC4629u) obj;
        } else if (i != 102) {
            super.mo10842p(i, obj);
        } else {
            int intValue = ((Integer) obj).intValue();
            if (this.f17773w1 == intValue) {
                return;
            }
            this.f17773w1 = intValue;
            if (!this.f17772v1) {
                return;
            }
            m18771U0();
        }
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2092t
    /* renamed from: q0 */
    protected boolean mo10840q0() {
        return this.f17772v1 && C2476p0.f10472a < 23;
    }

    /* renamed from: q1 */
    protected boolean m10839q1(String str) {
        if (str.startsWith("OMX.google")) {
            return false;
        }
        synchronized (C4623q.class) {
            if (!f17736L0) {
                f17737M0 = m10833u1();
                f17736L0 = true;
            }
        }
        return f17737M0;
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2092t
    /* renamed from: r0 */
    protected float mo10838r0(float f, C2521v0 c2521v0, C2521v0[] c2521v0Arr) {
        float f2 = -1.0f;
        for (C2521v0 c2521v02 : c2521v0Arr) {
            float f3 = c2521v02.f10675s;
            if (f3 != -1.0f) {
                f2 = Math.max(f2, f3);
            }
        }
        if (f2 == -1.0f) {
            return -1.0f;
        }
        return f2 * f;
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2092t
    /* renamed from: t0 */
    protected List<C2091s> mo10835t0(AbstractC2094u abstractC2094u, C2521v0 c2521v0, boolean z) {
        return m10828y1(abstractC2094u, c2521v0, z, this.f17772v1);
    }

    /* renamed from: t1 */
    protected void m10834t1(AbstractC2087q abstractC2087q, int i, long j) {
        C2472n0.m17467a("dropVideoBuffer");
        abstractC2087q.mo18667i(i, false);
        C2472n0.m17465c();
        m10851Y1(1);
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2092t
    @TargetApi(29)
    /* renamed from: x0 */
    protected void mo10830x0(C1766f c1766f) {
        if (!this.f17746V0) {
            return;
        }
        ByteBuffer byteBuffer = (ByteBuffer) C2445f.m17560e(c1766f.f7732f);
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
        m10863P1(m18739o0(), bArr);
    }

    /* renamed from: x1 */
    protected C4624a m10829x1(C2091s c2091s, C2521v0 c2521v0, C2521v0[] c2521v0Arr) {
        int m10832v1;
        int i = c2521v0.f10673q;
        int i2 = c2521v0.f10674r;
        int m10827z1 = m10827z1(c2091s, c2521v0);
        if (c2521v0Arr.length == 1) {
            if (m10827z1 != -1 && (m10832v1 = m10832v1(c2091s, c2521v0.f10668l, c2521v0.f10673q, c2521v0.f10674r)) != -1) {
                m10827z1 = Math.min((int) (m10827z1 * 1.5f), m10832v1);
            }
            return new C4624a(i, i2, m10827z1);
        }
        int length = c2521v0Arr.length;
        boolean z = false;
        for (int i3 = 0; i3 < length; i3++) {
            C2521v0 c2521v02 = c2521v0Arr[i3];
            if (c2521v0.f10680x != null && c2521v02.f10680x == null) {
                c2521v02 = c2521v02.m17045l().m17033J(c2521v0.f10680x).m17038E();
            }
            if (c2091s.m18813e(c2521v0, c2521v02).f7740d != 0) {
                int i4 = c2521v02.f10673q;
                z |= i4 == -1 || c2521v02.f10674r == -1;
                i = Math.max(i, i4);
                i2 = Math.max(i2, c2521v02.f10674r);
                m10827z1 = Math.max(m10827z1, m10827z1(c2091s, c2521v02));
            }
        }
        if (z) {
            StringBuilder sb = new StringBuilder(66);
            sb.append("Resolutions unknown. Codec max resolution: ");
            sb.append(i);
            sb.append("x");
            sb.append(i2);
            C2485u.m17296h("MediaCodecVideoRenderer", sb.toString());
            Point m10831w1 = m10831w1(c2091s, c2521v0);
            if (m10831w1 != null) {
                i = Math.max(i, m10831w1.x);
                i2 = Math.max(i2, m10831w1.y);
                m10827z1 = Math.max(m10827z1, m10832v1(c2091s, c2521v0.f10668l, i, i2));
                StringBuilder sb2 = new StringBuilder(57);
                sb2.append("Codec max resolution adjusted to: ");
                sb2.append(i);
                sb2.append("x");
                sb2.append(i2);
                C2485u.m17296h("MediaCodecVideoRenderer", sb2.toString());
            }
        }
        return new C4624a(i, i2, m10827z1);
    }
}

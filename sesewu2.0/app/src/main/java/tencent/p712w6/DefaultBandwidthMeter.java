package tencent.p712w6;

import android.content.Context;
import android.os.Handler;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import tencent.p092c9.ImmutableList;
import tencent.p092c9.ImmutableListMultimap;
import tencent.p092c9.ImmutableMap;
import tencent.p681v6.C5817h0;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p710w4.AnalyticsCollector;
import tencent.p710w4.AnalyticsListener;
import tencent.p712w6.BandwidthMeter;
import tencent.p774y6.AbstractC6953h;
import tencent.p774y6.ListenerSet;
import tencent.p774y6.NetworkTypeObserver;
import tencent.p774y6.SlidingPercentile;
import tencent.p804z5.AbstractC7134d0;

/* renamed from: tencent.w6.o */
/* loaded from: classes.dex */
public final class DefaultBandwidthMeter implements BandwidthMeter, TransferListener {

    /* renamed from: n */
    public static final ImmutableListMultimap<String, Integer> f23501n = m1867j();

    /* renamed from: o */
    public static final ImmutableList<Long> f23502o = ImmutableList.m9422x(6200000L, 3900000L, 2300000L, 1300000L, 620000L);

    /* renamed from: p */
    public static final ImmutableList<Long> f23503p = ImmutableList.m9422x(248000L, 160000L, 142000L, 127000L, 113000L);

    /* renamed from: q */
    public static final ImmutableList<Long> f23504q = ImmutableList.m9422x(2200000L, 1300000L, 950000L, 760000L, 520000L);

    /* renamed from: r */
    public static final ImmutableList<Long> f23505r = ImmutableList.m9422x(4400000L, 2300000L, 1500000L, 1100000L, 640000L);

    /* renamed from: s */
    public static final ImmutableList<Long> f23506s = ImmutableList.m9422x(10000000L, 7200000L, 5000000L, 2700000L, 1600000L);

    /* renamed from: t */
    public static final ImmutableList<Long> f23507t = ImmutableList.m9422x(2600000L, 2200000L, 2000000L, 1500000L, 470000L);

    /* renamed from: u */
    public static DefaultBandwidthMeter f23508u;

    /* renamed from: a */
    public final ImmutableMap<Integer, Long> f23509a;

    /* renamed from: b */
    public final BandwidthMeter.AbstractC6122a.C6123a f23510b = new BandwidthMeter.AbstractC6122a.C6123a();

    /* renamed from: c */
    public final SlidingPercentile f23511c;

    /* renamed from: d */
    public final AbstractC6953h f23512d;

    /* renamed from: e */
    public final boolean f23513e;

    /* renamed from: f */
    public int f23514f;

    /* renamed from: g */
    public long f23515g;

    /* renamed from: h */
    public long f23516h;

    /* renamed from: i */
    public int f23517i;

    /* renamed from: j */
    public long f23518j;

    /* renamed from: k */
    public long f23519k;

    /* renamed from: l */
    public long f23520l;

    /* renamed from: m */
    public long f23521m;

    /* compiled from: DefaultBandwidthMeter.java */
    /* renamed from: tencent.w6.o$b */
    /* loaded from: classes.dex */
    public static final class C6132b {

        /* renamed from: a */
        public final Context f23522a;

        /* renamed from: b */
        public Map<Integer, Long> f23523b;

        /* renamed from: c */
        public int f23524c;

        /* renamed from: d */
        public AbstractC6953h f23525d;

        /* renamed from: e */
        public boolean f23526e;

        /* JADX WARN: Removed duplicated region for block: B:16:0x0048  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public C6132b(android.content.Context r13) {
            /*
                Method dump skipped, instructions count: 327
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: tencent.p712w6.DefaultBandwidthMeter.C6132b.<init>(android.content.Context):void");
        }

        /* renamed from: a */
        public DefaultBandwidthMeter m1862a() {
            return new DefaultBandwidthMeter(this.f23522a, this.f23523b, this.f23524c, this.f23525d, this.f23526e, null);
        }
    }

    public DefaultBandwidthMeter(Context context, Map map, int i, AbstractC6953h hVar, boolean z, C6131a aVar) {
        final NetworkTypeObserver zVar;
        int i2;
        this.f23509a = ImmutableMap.m9411a(map);
        this.f23511c = new SlidingPercentile(i);
        this.f23512d = hVar;
        this.f23513e = z;
        if (context != null) {
            synchronized (NetworkTypeObserver.class) {
                if (NetworkTypeObserver.f26417e == null) {
                    NetworkTypeObserver.f26417e = new NetworkTypeObserver(context);
                }
                zVar = NetworkTypeObserver.f26417e;
            }
            synchronized (zVar.f26420c) {
                i2 = zVar.f26421d;
            }
            this.f23517i = i2;
            this.f23520l = m1866k(i2);
            final NetworkTypeObserver.AbstractC6972b bVar = new NetworkTypeObserver.AbstractC6972b() { // from class: tencent.w6.b
                @Override // tencent.p774y6.NetworkTypeObserver.AbstractC6972b
                /* renamed from: a */
                public final void mo558a(int i3) {
                    DefaultBandwidthMeter oVar = DefaultBandwidthMeter.this;
                    synchronized (oVar) {
                        int i4 = oVar.f23517i;
                        if (i4 != 0 && !oVar.f23513e) {
                            return;
                        }
                        if (i4 != i3) {
                            oVar.f23517i = i3;
                            if (!(i3 == 1 || i3 == 0 || i3 == 8)) {
                                oVar.f23520l = oVar.m1866k(i3);
                                long d = oVar.f23512d.mo675d();
                                oVar.m1863n(oVar.f23514f > 0 ? (int) (d - oVar.f23515g) : 0, oVar.f23516h, oVar.f23520l);
                                oVar.f23515g = d;
                                oVar.f23516h = 0L;
                                oVar.f23519k = 0L;
                                oVar.f23518j = 0L;
                                SlidingPercentile f0Var = oVar.f23511c;
                                f0Var.f26298b.clear();
                                f0Var.f26300d = -1;
                                f0Var.f26301e = 0;
                                f0Var.f26302f = 0;
                            }
                        }
                    }
                }
            };
            Iterator<WeakReference<NetworkTypeObserver.AbstractC6972b>> it = zVar.f26419b.iterator();
            while (it.hasNext()) {
                WeakReference<NetworkTypeObserver.AbstractC6972b> next = it.next();
                if (next.get() == null) {
                    zVar.f26419b.remove(next);
                }
            }
            zVar.f26419b.add(new WeakReference<>(bVar));
            zVar.f26418a.post(new Runnable() { // from class: tencent.y6.c
                @Override // java.lang.Runnable
                public final void run() {
                    int i3;
                    NetworkTypeObserver zVar2 = NetworkTypeObserver.this;
                    NetworkTypeObserver.AbstractC6972b bVar2 = bVar;
                    synchronized (zVar2.f26420c) {
                        i3 = zVar2.f26421d;
                    }
                    bVar2.mo558a(i3);
                }
            });
            return;
        }
        this.f23517i = 0;
        this.f23520l = m1866k(0);
    }

    /* renamed from: j */
    public static ImmutableListMultimap<String, Integer> m1867j() {
        ImmutableListMultimap.C1325a f = ImmutableListMultimap.m9415f();
        f.m9412b("AD", 1, 2, 0, 0, 2, 2);
        f.m9412b("AE", 1, 4, 4, 4, 2, 2);
        f.m9412b("AF", 4, 4, 3, 4, 2, 2);
        f.m9412b("AG", 4, 2, 1, 4, 2, 2);
        f.m9412b("AI", 1, 2, 2, 2, 2, 2);
        f.m9412b("AL", 1, 1, 1, 1, 2, 2);
        f.m9412b("AM", 2, 2, 1, 3, 2, 2);
        f.m9412b("AO", 3, 4, 3, 1, 2, 2);
        f.m9412b("AR", 2, 4, 2, 1, 2, 2);
        f.m9412b("AS", 2, 2, 3, 3, 2, 2);
        f.m9412b("AT", 0, 1, 0, 0, 0, 2);
        f.m9412b("AU", 0, 2, 0, 1, 1, 2);
        f.m9412b("AW", 1, 2, 0, 4, 2, 2);
        f.m9412b("AX", 0, 2, 2, 2, 2, 2);
        f.m9412b("AZ", 3, 3, 3, 4, 4, 2);
        f.m9412b("BA", 1, 1, 0, 1, 2, 2);
        f.m9412b("BB", 0, 2, 0, 0, 2, 2);
        f.m9412b("BD", 2, 0, 3, 3, 2, 2);
        f.m9412b("BE", 0, 0, 2, 3, 2, 2);
        f.m9412b("BF", 4, 4, 4, 2, 2, 2);
        f.m9412b("BG", 0, 1, 0, 0, 2, 2);
        f.m9412b("BH", 1, 0, 2, 4, 2, 2);
        f.m9412b("BI", 4, 4, 4, 4, 2, 2);
        f.m9412b("BJ", 4, 4, 4, 4, 2, 2);
        f.m9412b("BL", 1, 2, 2, 2, 2, 2);
        f.m9412b("BM", 0, 2, 0, 0, 2, 2);
        f.m9412b("BN", 3, 2, 1, 0, 2, 2);
        f.m9412b("BO", 1, 2, 4, 2, 2, 2);
        f.m9412b("BQ", 1, 2, 1, 2, 2, 2);
        f.m9412b("BR", 2, 4, 3, 2, 2, 2);
        f.m9412b("BS", 2, 2, 1, 3, 2, 2);
        f.m9412b("BT", 3, 0, 3, 2, 2, 2);
        f.m9412b("BW", 3, 4, 1, 1, 2, 2);
        f.m9412b("BY", 1, 1, 1, 2, 2, 2);
        f.m9412b("BZ", 2, 2, 2, 2, 2, 2);
        f.m9412b("CA", 0, 3, 1, 2, 4, 2);
        f.m9412b("CD", 4, 2, 2, 1, 2, 2);
        f.m9412b("CF", 4, 2, 3, 2, 2, 2);
        f.m9412b("CG", 3, 4, 2, 2, 2, 2);
        f.m9412b("CH", 0, 0, 0, 0, 1, 2);
        f.m9412b("CI", 3, 3, 3, 3, 2, 2);
        f.m9412b("CK", 2, 2, 3, 0, 2, 2);
        f.m9412b("CL", 1, 1, 2, 2, 2, 2);
        f.m9412b("CM", 3, 4, 3, 2, 2, 2);
        f.m9412b("CN", 2, 2, 2, 1, 3, 2);
        f.m9412b("CO", 2, 3, 4, 2, 2, 2);
        f.m9412b("CR", 2, 3, 4, 4, 2, 2);
        f.m9412b("CU", 4, 4, 2, 2, 2, 2);
        f.m9412b("CV", 2, 3, 1, 0, 2, 2);
        f.m9412b("CW", 1, 2, 0, 0, 2, 2);
        f.m9412b("CY", 1, 1, 0, 0, 2, 2);
        f.m9412b("CZ", 0, 1, 0, 0, 1, 2);
        f.m9412b("DE", 0, 0, 1, 1, 0, 2);
        f.m9412b("DJ", 4, 0, 4, 4, 2, 2);
        f.m9412b("DK", 0, 0, 1, 0, 0, 2);
        f.m9412b("DM", 1, 2, 2, 2, 2, 2);
        f.m9412b("DO", 3, 4, 4, 4, 2, 2);
        f.m9412b("DZ", 3, 3, 4, 4, 2, 4);
        f.m9412b("EC", 2, 4, 3, 1, 2, 2);
        f.m9412b("EE", 0, 1, 0, 0, 2, 2);
        f.m9412b("EG", 3, 4, 3, 3, 2, 2);
        f.m9412b("EH", 2, 2, 2, 2, 2, 2);
        f.m9412b("ER", 4, 2, 2, 2, 2, 2);
        f.m9412b("ES", 0, 1, 1, 1, 2, 2);
        f.m9412b("ET", 4, 4, 4, 1, 2, 2);
        f.m9412b("FI", 0, 0, 0, 0, 0, 2);
        f.m9412b("FJ", 3, 0, 2, 3, 2, 2);
        f.m9412b("FK", 4, 2, 2, 2, 2, 2);
        f.m9412b("FM", 3, 2, 4, 4, 2, 2);
        f.m9412b("FO", 1, 2, 0, 1, 2, 2);
        f.m9412b("FR", 1, 1, 2, 0, 1, 2);
        f.m9412b("GA", 3, 4, 1, 1, 2, 2);
        f.m9412b("GB", 0, 0, 1, 1, 1, 2);
        f.m9412b("GD", 1, 2, 2, 2, 2, 2);
        f.m9412b("GE", 1, 1, 1, 2, 2, 2);
        f.m9412b("GF", 2, 2, 2, 3, 2, 2);
        f.m9412b("GG", 1, 2, 0, 0, 2, 2);
        f.m9412b("GH", 3, 1, 3, 2, 2, 2);
        f.m9412b("GI", 0, 2, 0, 0, 2, 2);
        f.m9412b("GL", 1, 2, 0, 0, 2, 2);
        f.m9412b("GM", 4, 3, 2, 4, 2, 2);
        f.m9412b("GN", 4, 3, 4, 2, 2, 2);
        f.m9412b("GP", 2, 1, 2, 3, 2, 2);
        f.m9412b("GQ", 4, 2, 2, 4, 2, 2);
        f.m9412b("GR", 1, 2, 0, 0, 2, 2);
        f.m9412b("GT", 3, 2, 3, 1, 2, 2);
        f.m9412b("GU", 1, 2, 3, 4, 2, 2);
        f.m9412b("GW", 4, 4, 4, 4, 2, 2);
        f.m9412b("GY", 3, 3, 3, 4, 2, 2);
        f.m9412b("HK", 0, 1, 2, 3, 2, 0);
        f.m9412b("HN", 3, 1, 3, 3, 2, 2);
        f.m9412b("HR", 1, 1, 0, 0, 3, 2);
        f.m9412b("HT", 4, 4, 4, 4, 2, 2);
        f.m9412b("HU", 0, 0, 0, 0, 0, 2);
        f.m9412b("ID", 3, 2, 3, 3, 2, 2);
        f.m9412b("IE", 0, 0, 1, 1, 3, 2);
        f.m9412b("IL", 1, 0, 2, 3, 4, 2);
        f.m9412b("IM", 0, 2, 0, 1, 2, 2);
        f.m9412b("IN", 2, 1, 3, 3, 2, 2);
        f.m9412b("IO", 4, 2, 2, 4, 2, 2);
        f.m9412b("IQ", 3, 3, 4, 4, 2, 2);
        f.m9412b("IR", 3, 2, 3, 2, 2, 2);
        f.m9412b("IS", 0, 2, 0, 0, 2, 2);
        f.m9412b("IT", 0, 4, 0, 1, 2, 2);
        f.m9412b("JE", 2, 2, 1, 2, 2, 2);
        f.m9412b("JM", 3, 3, 4, 4, 2, 2);
        f.m9412b("JO", 2, 2, 1, 1, 2, 2);
        f.m9412b("JP", 0, 0, 0, 0, 2, 1);
        f.m9412b("KE", 3, 4, 2, 2, 2, 2);
        f.m9412b("KG", 2, 0, 1, 1, 2, 2);
        f.m9412b("KH", 1, 0, 4, 3, 2, 2);
        f.m9412b("KI", 4, 2, 4, 3, 2, 2);
        f.m9412b("KM", 4, 3, 2, 3, 2, 2);
        f.m9412b("KN", 1, 2, 2, 2, 2, 2);
        f.m9412b("KP", 4, 2, 2, 2, 2, 2);
        f.m9412b("KR", 0, 0, 1, 3, 1, 2);
        f.m9412b("KW", 1, 3, 1, 1, 1, 2);
        f.m9412b("KY", 1, 2, 0, 2, 2, 2);
        f.m9412b("KZ", 2, 2, 2, 3, 2, 2);
        f.m9412b("LA", 1, 2, 1, 1, 2, 2);
        f.m9412b("LB", 3, 2, 0, 0, 2, 2);
        f.m9412b("LC", 1, 2, 0, 0, 2, 2);
        f.m9412b("LI", 0, 2, 2, 2, 2, 2);
        f.m9412b("LK", 2, 0, 2, 3, 2, 2);
        f.m9412b("LR", 3, 4, 4, 3, 2, 2);
        f.m9412b("LS", 3, 3, 2, 3, 2, 2);
        f.m9412b("LT", 0, 0, 0, 0, 2, 2);
        f.m9412b("LU", 1, 0, 1, 1, 2, 2);
        f.m9412b("LV", 0, 0, 0, 0, 2, 2);
        f.m9412b("LY", 4, 2, 4, 3, 2, 2);
        f.m9412b("MA", 3, 2, 2, 1, 2, 2);
        f.m9412b("MC", 0, 2, 0, 0, 2, 2);
        f.m9412b("MD", 1, 2, 0, 0, 2, 2);
        f.m9412b("ME", 1, 2, 0, 1, 2, 2);
        f.m9412b("MF", 2, 2, 1, 1, 2, 2);
        f.m9412b("MG", 3, 4, 2, 2, 2, 2);
        f.m9412b("MH", 4, 2, 2, 4, 2, 2);
        f.m9412b("MK", 1, 1, 0, 0, 2, 2);
        f.m9412b("ML", 4, 4, 2, 2, 2, 2);
        f.m9412b("MM", 2, 3, 3, 3, 2, 2);
        f.m9412b("MN", 2, 4, 2, 2, 2, 2);
        f.m9412b("MO", 0, 2, 4, 4, 2, 2);
        f.m9412b("MP", 0, 2, 2, 2, 2, 2);
        f.m9412b("MQ", 2, 2, 2, 3, 2, 2);
        f.m9412b("MR", 3, 0, 4, 3, 2, 2);
        f.m9412b("MS", 1, 2, 2, 2, 2, 2);
        f.m9412b("MT", 0, 2, 0, 0, 2, 2);
        f.m9412b("MU", 2, 1, 1, 2, 2, 2);
        f.m9412b("MV", 4, 3, 2, 4, 2, 2);
        f.m9412b("MW", 4, 2, 1, 0, 2, 2);
        f.m9412b("MX", 2, 4, 4, 4, 4, 2);
        f.m9412b("MY", 1, 0, 3, 2, 2, 2);
        f.m9412b("MZ", 3, 3, 2, 1, 2, 2);
        f.m9412b("NA", 4, 3, 3, 2, 2, 2);
        f.m9412b("NC", 3, 0, 4, 4, 2, 2);
        f.m9412b("NE", 4, 4, 4, 4, 2, 2);
        f.m9412b("NF", 2, 2, 2, 2, 2, 2);
        f.m9412b("NG", 3, 3, 2, 3, 2, 2);
        f.m9412b("NI", 2, 1, 4, 4, 2, 2);
        f.m9412b("NL", 0, 2, 3, 2, 0, 2);
        f.m9412b("NO", 0, 1, 2, 0, 0, 2);
        f.m9412b("NP", 2, 0, 4, 2, 2, 2);
        f.m9412b("NR", 3, 2, 3, 1, 2, 2);
        f.m9412b("NU", 4, 2, 2, 2, 2, 2);
        f.m9412b("NZ", 0, 2, 1, 2, 4, 2);
        f.m9412b("OM", 2, 2, 1, 3, 3, 2);
        f.m9412b("PA", 1, 3, 3, 3, 2, 2);
        f.m9412b("PE", 2, 3, 4, 4, 2, 2);
        f.m9412b("PF", 2, 2, 2, 1, 2, 2);
        f.m9412b("PG", 4, 4, 3, 2, 2, 2);
        f.m9412b("PH", 2, 1, 3, 3, 3, 2);
        f.m9412b("PK", 3, 2, 3, 3, 2, 2);
        f.m9412b("PL", 1, 0, 1, 2, 3, 2);
        f.m9412b("PM", 0, 2, 2, 2, 2, 2);
        f.m9412b("PR", 2, 1, 2, 2, 4, 3);
        f.m9412b("PS", 3, 3, 2, 2, 2, 2);
        f.m9412b("PT", 0, 1, 1, 0, 2, 2);
        f.m9412b("PW", 1, 2, 4, 1, 2, 2);
        f.m9412b("PY", 2, 0, 3, 2, 2, 2);
        f.m9412b("QA", 2, 3, 1, 2, 3, 2);
        f.m9412b("RE", 1, 0, 2, 2, 2, 2);
        f.m9412b("RO", 0, 1, 0, 1, 0, 2);
        f.m9412b("RS", 1, 2, 0, 0, 2, 2);
        f.m9412b("RU", 0, 1, 0, 1, 4, 2);
        f.m9412b("RW", 3, 3, 3, 1, 2, 2);
        f.m9412b("SA", 2, 2, 2, 1, 1, 2);
        f.m9412b("SB", 4, 2, 3, 2, 2, 2);
        f.m9412b("SC", 4, 2, 1, 3, 2, 2);
        f.m9412b("SD", 4, 4, 4, 4, 2, 2);
        f.m9412b("SE", 0, 0, 0, 0, 0, 2);
        f.m9412b("SG", 1, 0, 1, 2, 3, 2);
        f.m9412b("SH", 4, 2, 2, 2, 2, 2);
        f.m9412b("SI", 0, 0, 0, 0, 2, 2);
        f.m9412b("SJ", 2, 2, 2, 2, 2, 2);
        f.m9412b("SK", 0, 1, 0, 0, 2, 2);
        f.m9412b("SL", 4, 3, 4, 0, 2, 2);
        f.m9412b("SM", 0, 2, 2, 2, 2, 2);
        f.m9412b("SN", 4, 4, 4, 4, 2, 2);
        f.m9412b("SO", 3, 3, 3, 4, 2, 2);
        f.m9412b("SR", 3, 2, 2, 2, 2, 2);
        f.m9412b("SS", 4, 4, 3, 3, 2, 2);
        f.m9412b("ST", 2, 2, 1, 2, 2, 2);
        f.m9412b("SV", 2, 1, 4, 3, 2, 2);
        f.m9412b("SX", 2, 2, 1, 0, 2, 2);
        f.m9412b("SY", 4, 3, 3, 2, 2, 2);
        f.m9412b("SZ", 3, 3, 2, 4, 2, 2);
        f.m9412b("TC", 2, 2, 2, 0, 2, 2);
        f.m9412b("TD", 4, 3, 4, 4, 2, 2);
        f.m9412b("TG", 3, 2, 2, 4, 2, 2);
        f.m9412b("TH", 0, 3, 2, 3, 2, 2);
        f.m9412b("TJ", 4, 4, 4, 4, 2, 2);
        f.m9412b("TL", 4, 0, 4, 4, 2, 2);
        f.m9412b("TM", 4, 2, 4, 3, 2, 2);
        f.m9412b("TN", 2, 1, 1, 2, 2, 2);
        f.m9412b("TO", 3, 3, 4, 3, 2, 2);
        f.m9412b("TR", 1, 2, 1, 1, 2, 2);
        f.m9412b("TT", 1, 4, 0, 1, 2, 2);
        f.m9412b("TV", 3, 2, 2, 4, 2, 2);
        f.m9412b("TW", 0, 0, 0, 0, 1, 0);
        f.m9412b("TZ", 3, 3, 3, 2, 2, 2);
        f.m9412b("UA", 0, 3, 1, 1, 2, 2);
        f.m9412b("UG", 3, 2, 3, 3, 2, 2);
        f.m9412b("US", 1, 1, 2, 2, 4, 2);
        f.m9412b("UY", 2, 2, 1, 1, 2, 2);
        f.m9412b("UZ", 2, 1, 3, 4, 2, 2);
        f.m9412b("VC", 1, 2, 2, 2, 2, 2);
        f.m9412b("VE", 4, 4, 4, 4, 2, 2);
        f.m9412b("VG", 2, 2, 1, 1, 2, 2);
        f.m9412b("VI", 1, 2, 1, 2, 2, 2);
        f.m9412b("VN", 0, 1, 3, 4, 2, 2);
        f.m9412b("VU", 4, 0, 3, 1, 2, 2);
        f.m9412b("WF", 4, 2, 2, 4, 2, 2);
        f.m9412b("WS", 3, 1, 3, 1, 2, 2);
        f.m9412b("XK", 0, 1, 1, 0, 2, 2);
        f.m9412b("YE", 4, 4, 4, 3, 2, 2);
        f.m9412b("YT", 4, 2, 2, 3, 2, 2);
        f.m9412b("ZA", 3, 3, 2, 1, 2, 2);
        f.m9412b("ZM", 3, 2, 3, 3, 2, 2);
        f.m9412b("ZW", 3, 2, 4, 3, 2, 2);
        return f.m9413a();
    }

    /* renamed from: l */
    public static synchronized DefaultBandwidthMeter m1865l(Context context) {
        DefaultBandwidthMeter oVar;
        synchronized (DefaultBandwidthMeter.class) {
            if (f23508u == null) {
                f23508u = new C6132b(context).m1862a();
            }
            oVar = f23508u;
        }
        return oVar;
    }

    /* renamed from: m */
    public static boolean m1864m(DataSpec mVar, boolean z) {
        return z && !mVar.m1882c(8);
    }

    @Override // tencent.p712w6.BandwidthMeter
    /* renamed from: a */
    public TransferListener mo1875a() {
        return this;
    }

    @Override // tencent.p712w6.BandwidthMeter
    /* renamed from: b */
    public void mo1874b(BandwidthMeter.AbstractC6122a aVar) {
        this.f23510b.m1889a(aVar);
    }

    @Override // tencent.p712w6.BandwidthMeter
    /* renamed from: d */
    public synchronized long mo1873d() {
        return this.f23520l;
    }

    @Override // tencent.p712w6.TransferListener
    /* renamed from: e */
    public synchronized void mo1872e(AbstractC6127k kVar, DataSpec mVar, boolean z) {
        if (m1864m(mVar, z)) {
            C5817h0.m2426r(this.f23514f > 0);
            long d = this.f23512d.mo675d();
            int i = (int) (d - this.f23515g);
            this.f23518j += i;
            long j = this.f23519k;
            long j2 = this.f23516h;
            this.f23519k = j + j2;
            if (i > 0) {
                this.f23511c.m692a((int) Math.sqrt(j2), (((float) j2) * 8000.0f) / i);
                if (this.f23518j >= 2000 || this.f23519k >= 524288) {
                    this.f23520l = this.f23511c.m691b(0.5f);
                }
                m1863n(i, this.f23516h, this.f23520l);
                this.f23515g = d;
                this.f23516h = 0L;
            }
            this.f23514f--;
        }
    }

    @Override // tencent.p712w6.TransferListener
    /* renamed from: f */
    public synchronized void mo1871f(AbstractC6127k kVar, DataSpec mVar, boolean z, int i) {
        if (m1864m(mVar, z)) {
            this.f23516h += i;
        }
    }

    @Override // tencent.p712w6.TransferListener
    /* renamed from: g */
    public synchronized void mo1870g(AbstractC6127k kVar, DataSpec mVar, boolean z) {
        if (m1864m(mVar, z)) {
            if (this.f23514f == 0) {
                this.f23515g = this.f23512d.mo675d();
            }
            this.f23514f++;
        }
    }

    @Override // tencent.p712w6.BandwidthMeter
    /* renamed from: h */
    public void mo1869h(Handler handler, BandwidthMeter.AbstractC6122a aVar) {
        BandwidthMeter.AbstractC6122a.C6123a aVar2 = this.f23510b;
        Objects.requireNonNull(aVar2);
        aVar2.m1889a(aVar);
        aVar2.f23446a.add(new BandwidthMeter.AbstractC6122a.C6123a.C6124a(handler, aVar));
    }

    @Override // tencent.p712w6.TransferListener
    /* renamed from: i */
    public void mo1868i(AbstractC6127k kVar, DataSpec mVar, boolean z) {
    }

    /* renamed from: k */
    public final long m1866k(int i) {
        Long l = this.f23509a.get(Integer.valueOf(i));
        if (l == null) {
            l = this.f23509a.get(0);
        }
        if (l == null) {
            l = 1000000L;
        }
        return l.longValue();
    }

    /* renamed from: n */
    public final void m1863n(final int i, final long j, final long j2) {
        if (i != 0 || j != 0 || j2 != this.f23521m) {
            this.f23521m = j2;
            Iterator<BandwidthMeter.AbstractC6122a.C6123a.C6124a> it = this.f23510b.f23446a.iterator();
            while (it.hasNext()) {
                final BandwidthMeter.AbstractC6122a.C6123a.C6124a next = it.next();
                if (!next.f23449c) {
                    next.f23447a.post(new Runnable() { // from class: tencent.w6.a
                        @Override // java.lang.Runnable
                        public final void run() {
                            BandwidthMeter.AbstractC6122a.C6123a.C6124a aVar = BandwidthMeter.AbstractC6122a.C6123a.C6124a.this;
                            final int i2 = i;
                            final long j3 = j;
                            final long j4 = j2;
                            AnalyticsCollector f1Var = (AnalyticsCollector) aVar.f23448b;
                            AnalyticsCollector.C6069a aVar2 = f1Var.f23288d;
                            final AnalyticsListener.C6072a i3 = f1Var.m1898i(aVar2.f23294b.isEmpty() ? null : (AbstractC7134d0.C7135a) AnimatorSetCompat.m2361T(aVar2.f23294b));
                            ListenerSet.AbstractC6964a<AnalyticsListener> d0Var = new ListenerSet.AbstractC6964a() { // from class: tencent.w4.d0
                                @Override // tencent.p774y6.ListenerSet.AbstractC6964a
                                /* renamed from: a */
                                public final void mo588a(Object obj) {
                                    ((AnalyticsListener) obj).onBandwidthEstimate(AnalyticsListener.C6072a.this, i2, j3, j4);
                                }
                            };
                            f1Var.f23289e.put(1006, i3);
                            ListenerSet<AnalyticsListener> tVar = f1Var.f23290f;
                            tVar.m590b(1006, d0Var);
                            tVar.m591a();
                        }
                    });
                }
            }
        }
    }
}

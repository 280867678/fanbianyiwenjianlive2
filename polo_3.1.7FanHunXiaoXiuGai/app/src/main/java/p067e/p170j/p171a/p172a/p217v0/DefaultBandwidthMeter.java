package p067e.p170j.p171a.p172a.p217v0;

import android.content.Context;
import android.os.Handler;
import android.support.annotation.Nullable;
import android.support.p001v4.media.session.PlaybackStateCompat;
import android.util.SparseArray;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p067e.p170j.p171a.p172a.p217v0.BandwidthMeter;
import p067e.p170j.p171a.p172a.p219w0.Assertions;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;
import p067e.p170j.p171a.p172a.p219w0.Clock;
import p067e.p170j.p171a.p172a.p219w0.EventDispatcher;
import p067e.p170j.p171a.p172a.p219w0.SlidingPercentile;

/* renamed from: e.j.a.a.v0.n */
/* loaded from: classes.dex */
public final class DefaultBandwidthMeter implements BandwidthMeter, AbstractC4617a0 {

    /* renamed from: j */
    public static final Map<String, int[]> f16311j = m6440c();

    /* renamed from: k */
    public static final long[] f16312k = {5700000, 3400000, 1900000, 1000000, 400000};

    /* renamed from: l */
    public static final long[] f16313l = {169000, 129000, 114000, 102000, 87000};

    /* renamed from: m */
    public static final long[] f16314m = {2100000, 1300000, 950000, 700000, 400000};

    /* renamed from: n */
    public static final long[] f16315n = {6900000, 4300000, 2700000, 1600000, 450000};

    /* renamed from: a */
    public final EventDispatcher<BandwidthMeter.AbstractC4623a> f16316a;

    /* renamed from: b */
    public final SlidingPercentile f16317b;

    /* renamed from: c */
    public final Clock f16318c;

    /* renamed from: d */
    public int f16319d;

    /* renamed from: e */
    public long f16320e;

    /* renamed from: f */
    public long f16321f;

    /* renamed from: g */
    public long f16322g;

    /* renamed from: h */
    public long f16323h;

    /* renamed from: i */
    public long f16324i;

    /* compiled from: DefaultBandwidthMeter.java */
    /* renamed from: e.j.a.a.v0.n$b */
    /* loaded from: classes.dex */
    public static final class C4628b {
        @Nullable

        /* renamed from: a */
        public final Context f16325a;
        @Nullable

        /* renamed from: b */
        public Handler f16326b;
        @Nullable

        /* renamed from: c */
        public BandwidthMeter.AbstractC4623a f16327c;

        /* renamed from: d */
        public SparseArray<Long> f16328d;

        /* renamed from: e */
        public int f16329e;

        /* renamed from: f */
        public Clock f16330f;

        @Deprecated
        public C4628b() {
            this(null);
        }

        /* renamed from: b */
        public static SparseArray<Long> m6436b(String str) {
            int[] a = m6437a(str);
            SparseArray<Long> sparseArray = new SparseArray<>(6);
            sparseArray.append(0, 1000000L);
            sparseArray.append(2, Long.valueOf(DefaultBandwidthMeter.f16312k[a[0]]));
            sparseArray.append(3, Long.valueOf(DefaultBandwidthMeter.f16313l[a[1]]));
            sparseArray.append(4, Long.valueOf(DefaultBandwidthMeter.f16314m[a[2]]));
            sparseArray.append(5, Long.valueOf(DefaultBandwidthMeter.f16315n[a[3]]));
            sparseArray.append(7, Long.valueOf(DefaultBandwidthMeter.f16312k[a[0]]));
            return sparseArray;
        }

        /* renamed from: a */
        public DefaultBandwidthMeter m6438a() {
            BandwidthMeter.AbstractC4623a aVar;
            Long l = this.f16328d.get(C4643i0.m6240b(this.f16325a));
            if (l == null) {
                l = this.f16328d.get(0);
            }
            DefaultBandwidthMeter nVar = new DefaultBandwidthMeter(l.longValue(), this.f16329e, this.f16330f);
            Handler handler = this.f16326b;
            if (!(handler == null || (aVar = this.f16327c) == null)) {
                nVar.mo6446a(handler, aVar);
            }
            return nVar;
        }

        public C4628b(@Nullable Context context) {
            this.f16325a = context == null ? null : context.getApplicationContext();
            this.f16328d = m6436b(C4643i0.m6278a(context));
            this.f16329e = 2000;
            this.f16330f = Clock.f16415a;
        }

        /* renamed from: a */
        public static int[] m6437a(String str) {
            int[] iArr = DefaultBandwidthMeter.f16311j.get(str);
            return iArr == null ? new int[]{2, 2, 2, 2} : iArr;
        }
    }

    /* renamed from: c */
    public static Map<String, int[]> m6440c() {
        HashMap hashMap = new HashMap();
        hashMap.put("AD", new int[]{1, 0, 0, 0});
        hashMap.put("AE", new int[]{1, 3, 4, 4});
        hashMap.put("AF", new int[]{4, 4, 3, 2});
        hashMap.put("AG", new int[]{3, 2, 1, 2});
        hashMap.put("AI", new int[]{1, 0, 0, 2});
        hashMap.put("AL", new int[]{1, 1, 1, 1});
        hashMap.put("AM", new int[]{2, 2, 4, 3});
        hashMap.put("AO", new int[]{2, 4, 2, 0});
        hashMap.put("AR", new int[]{2, 3, 2, 3});
        hashMap.put("AS", new int[]{3, 4, 4, 1});
        hashMap.put("AT", new int[]{0, 1, 0, 0});
        hashMap.put("AU", new int[]{0, 3, 0, 0});
        hashMap.put("AW", new int[]{1, 1, 0, 4});
        hashMap.put("AX", new int[]{0, 1, 0, 0});
        hashMap.put("AZ", new int[]{3, 3, 2, 2});
        hashMap.put("BA", new int[]{1, 1, 1, 2});
        hashMap.put("BB", new int[]{0, 1, 0, 0});
        hashMap.put("BD", new int[]{2, 1, 3, 2});
        hashMap.put("BE", new int[]{0, 0, 0, 0});
        hashMap.put("BF", new int[]{4, 4, 4, 1});
        hashMap.put("BG", new int[]{0, 0, 0, 1});
        hashMap.put("BH", new int[]{2, 1, 3, 4});
        hashMap.put("BI", new int[]{4, 3, 4, 4});
        hashMap.put("BJ", new int[]{4, 3, 4, 3});
        hashMap.put("BL", new int[]{1, 0, 1, 2});
        hashMap.put("BM", new int[]{1, 0, 0, 0});
        hashMap.put("BN", new int[]{4, 3, 3, 3});
        hashMap.put("BO", new int[]{2, 2, 1, 2});
        hashMap.put("BQ", new int[]{1, 1, 2, 4});
        hashMap.put("BR", new int[]{2, 3, 2, 2});
        hashMap.put("BS", new int[]{1, 1, 0, 2});
        hashMap.put("BT", new int[]{3, 0, 2, 1});
        hashMap.put("BW", new int[]{4, 4, 2, 3});
        hashMap.put("BY", new int[]{1, 1, 1, 1});
        hashMap.put("BZ", new int[]{2, 3, 3, 1});
        hashMap.put("CA", new int[]{0, 2, 2, 3});
        hashMap.put("CD", new int[]{4, 4, 2, 1});
        hashMap.put("CF", new int[]{4, 4, 3, 3});
        hashMap.put("CG", new int[]{4, 4, 4, 4});
        hashMap.put("CH", new int[]{0, 0, 0, 0});
        hashMap.put("CI", new int[]{4, 4, 4, 4});
        hashMap.put("CK", new int[]{2, 4, 2, 0});
        hashMap.put("CL", new int[]{2, 2, 2, 3});
        hashMap.put("CM", new int[]{3, 4, 3, 1});
        hashMap.put("CN", new int[]{2, 0, 1, 2});
        hashMap.put("CO", new int[]{2, 3, 2, 1});
        hashMap.put("CR", new int[]{2, 2, 4, 4});
        hashMap.put("CU", new int[]{4, 4, 4, 1});
        hashMap.put("CV", new int[]{2, 2, 2, 4});
        hashMap.put("CW", new int[]{1, 1, 0, 0});
        hashMap.put("CX", new int[]{1, 2, 2, 2});
        hashMap.put("CY", new int[]{1, 1, 0, 0});
        hashMap.put("CZ", new int[]{0, 1, 0, 0});
        hashMap.put("DE", new int[]{0, 2, 2, 2});
        hashMap.put("DJ", new int[]{3, 4, 4, 0});
        hashMap.put("DK", new int[]{0, 0, 0, 0});
        hashMap.put("DM", new int[]{2, 0, 3, 4});
        hashMap.put("DO", new int[]{3, 3, 4, 4});
        hashMap.put("DZ", new int[]{3, 3, 4, 4});
        hashMap.put("EC", new int[]{2, 3, 3, 1});
        hashMap.put("EE", new int[]{0, 0, 0, 0});
        hashMap.put("EG", new int[]{3, 3, 1, 1});
        hashMap.put("EH", new int[]{2, 0, 2, 3});
        hashMap.put("ER", new int[]{4, 2, 2, 2});
        hashMap.put("ES", new int[]{0, 0, 1, 1});
        hashMap.put("ET", new int[]{4, 4, 4, 0});
        hashMap.put("FI", new int[]{0, 0, 1, 0});
        hashMap.put("FJ", new int[]{3, 2, 3, 3});
        hashMap.put("FK", new int[]{3, 4, 2, 1});
        hashMap.put("FM", new int[]{4, 2, 4, 0});
        hashMap.put("FO", new int[]{0, 0, 0, 1});
        hashMap.put("FR", new int[]{1, 0, 2, 1});
        hashMap.put("GA", new int[]{3, 3, 2, 1});
        hashMap.put("GB", new int[]{0, 1, 3, 2});
        hashMap.put("GD", new int[]{2, 0, 3, 0});
        hashMap.put("GE", new int[]{1, 1, 0, 3});
        hashMap.put("GF", new int[]{1, 2, 4, 4});
        hashMap.put("GG", new int[]{0, 1, 0, 0});
        hashMap.put("GH", new int[]{3, 2, 2, 2});
        hashMap.put("GI", new int[]{0, 0, 0, 1});
        hashMap.put("GL", new int[]{2, 4, 1, 4});
        hashMap.put("GM", new int[]{4, 3, 3, 0});
        hashMap.put("GN", new int[]{4, 4, 3, 4});
        hashMap.put("GP", new int[]{2, 2, 1, 3});
        hashMap.put("GQ", new int[]{4, 4, 3, 1});
        hashMap.put("GR", new int[]{1, 1, 0, 1});
        hashMap.put("GT", new int[]{3, 2, 3, 4});
        hashMap.put("GU", new int[]{1, 0, 4, 4});
        hashMap.put("GW", new int[]{4, 4, 4, 0});
        hashMap.put("GY", new int[]{3, 4, 1, 0});
        hashMap.put("HK", new int[]{0, 2, 3, 4});
        hashMap.put("HN", new int[]{3, 3, 2, 2});
        hashMap.put("HR", new int[]{1, 0, 0, 2});
        hashMap.put("HT", new int[]{3, 3, 3, 3});
        hashMap.put("HU", new int[]{0, 0, 1, 0});
        hashMap.put("ID", new int[]{2, 3, 3, 4});
        hashMap.put("IE", new int[]{0, 0, 1, 1});
        hashMap.put("IL", new int[]{0, 1, 1, 3});
        hashMap.put("IM", new int[]{0, 1, 0, 1});
        hashMap.put("IN", new int[]{2, 3, 3, 4});
        hashMap.put("IO", new int[]{4, 2, 2, 2});
        hashMap.put("IQ", new int[]{3, 3, 4, 3});
        hashMap.put("IR", new int[]{3, 2, 4, 4});
        hashMap.put("IS", new int[]{0, 0, 0, 0});
        hashMap.put("IT", new int[]{1, 0, 1, 3});
        hashMap.put("JE", new int[]{0, 0, 0, 1});
        hashMap.put("JM", new int[]{3, 3, 3, 2});
        hashMap.put("JO", new int[]{1, 1, 1, 2});
        hashMap.put("JP", new int[]{0, 1, 1, 2});
        hashMap.put("KE", new int[]{3, 3, 3, 3});
        hashMap.put("KG", new int[]{2, 2, 3, 3});
        hashMap.put("KH", new int[]{1, 0, 4, 4});
        hashMap.put("KI", new int[]{4, 4, 4, 4});
        hashMap.put("KM", new int[]{4, 4, 2, 2});
        hashMap.put("KN", new int[]{1, 0, 1, 3});
        hashMap.put("KP", new int[]{1, 2, 2, 2});
        hashMap.put("KR", new int[]{0, 4, 0, 2});
        hashMap.put("KW", new int[]{1, 2, 1, 2});
        hashMap.put("KY", new int[]{1, 1, 0, 2});
        hashMap.put("KZ", new int[]{1, 2, 2, 3});
        hashMap.put("LA", new int[]{3, 2, 2, 2});
        hashMap.put("LB", new int[]{3, 2, 0, 0});
        hashMap.put("LC", new int[]{2, 2, 1, 0});
        hashMap.put("LI", new int[]{0, 0, 1, 2});
        hashMap.put("LK", new int[]{1, 1, 2, 2});
        hashMap.put("LR", new int[]{3, 4, 3, 1});
        hashMap.put("LS", new int[]{3, 3, 2, 0});
        hashMap.put("LT", new int[]{0, 0, 0, 1});
        hashMap.put("LU", new int[]{0, 0, 1, 0});
        hashMap.put("LV", new int[]{0, 0, 0, 0});
        hashMap.put("LY", new int[]{4, 4, 4, 4});
        hashMap.put("MA", new int[]{2, 1, 2, 2});
        hashMap.put("MC", new int[]{1, 0, 1, 0});
        hashMap.put("MD", new int[]{1, 1, 0, 0});
        hashMap.put("ME", new int[]{1, 2, 2, 3});
        hashMap.put("MF", new int[]{1, 4, 3, 3});
        hashMap.put("MG", new int[]{3, 4, 1, 2});
        hashMap.put("MH", new int[]{4, 0, 2, 3});
        hashMap.put("MK", new int[]{1, 0, 0, 1});
        hashMap.put("ML", new int[]{4, 4, 4, 4});
        hashMap.put("MM", new int[]{2, 3, 1, 2});
        hashMap.put("MN", new int[]{2, 2, 2, 4});
        hashMap.put("MO", new int[]{0, 1, 4, 4});
        hashMap.put("MP", new int[]{0, 0, 4, 4});
        hashMap.put("MQ", new int[]{1, 1, 1, 3});
        hashMap.put("MR", new int[]{4, 2, 4, 2});
        hashMap.put("MS", new int[]{1, 2, 1, 2});
        hashMap.put("MT", new int[]{0, 0, 0, 0});
        hashMap.put("MU", new int[]{2, 2, 4, 4});
        hashMap.put("MV", new int[]{4, 2, 0, 1});
        hashMap.put("MW", new int[]{3, 2, 1, 1});
        hashMap.put("MX", new int[]{2, 4, 3, 1});
        hashMap.put("MY", new int[]{2, 3, 3, 3});
        hashMap.put("MZ", new int[]{3, 3, 2, 4});
        hashMap.put("NA", new int[]{4, 2, 1, 1});
        hashMap.put("NC", new int[]{2, 1, 3, 3});
        hashMap.put("NE", new int[]{4, 4, 4, 4});
        hashMap.put("NF", new int[]{0, 2, 2, 2});
        hashMap.put("NG", new int[]{3, 4, 2, 2});
        hashMap.put("NI", new int[]{3, 4, 3, 3});
        hashMap.put("NL", new int[]{0, 1, 3, 2});
        hashMap.put("NO", new int[]{0, 0, 1, 0});
        hashMap.put("NP", new int[]{2, 3, 2, 2});
        hashMap.put("NR", new int[]{4, 3, 4, 1});
        hashMap.put("NU", new int[]{4, 2, 2, 2});
        hashMap.put("NZ", new int[]{0, 0, 0, 1});
        hashMap.put("OM", new int[]{2, 2, 1, 3});
        hashMap.put("PA", new int[]{1, 3, 2, 3});
        hashMap.put("PE", new int[]{2, 2, 4, 4});
        hashMap.put("PF", new int[]{2, 2, 0, 1});
        hashMap.put("PG", new int[]{4, 4, 4, 4});
        hashMap.put("PH", new int[]{3, 0, 4, 4});
        hashMap.put("PK", new int[]{3, 3, 3, 3});
        hashMap.put("PL", new int[]{1, 0, 1, 3});
        hashMap.put("PM", new int[]{0, 2, 2, 3});
        hashMap.put("PR", new int[]{2, 3, 4, 3});
        hashMap.put("PS", new int[]{2, 3, 0, 4});
        hashMap.put("PT", new int[]{1, 1, 1, 1});
        hashMap.put("PW", new int[]{3, 2, 3, 0});
        hashMap.put("PY", new int[]{2, 1, 3, 3});
        hashMap.put("QA", new int[]{2, 3, 1, 2});
        hashMap.put("RE", new int[]{1, 1, 2, 2});
        hashMap.put("RO", new int[]{0, 1, 1, 3});
        hashMap.put("RS", new int[]{1, 1, 0, 0});
        hashMap.put("RU", new int[]{0, 1, 1, 1});
        hashMap.put("RW", new int[]{3, 4, 3, 1});
        hashMap.put("SA", new int[]{3, 2, 2, 3});
        hashMap.put("SB", new int[]{4, 4, 3, 0});
        hashMap.put("SC", new int[]{4, 2, 0, 1});
        hashMap.put("SD", new int[]{3, 4, 4, 4});
        hashMap.put("SE", new int[]{0, 0, 0, 0});
        hashMap.put("SG", new int[]{1, 2, 3, 3});
        hashMap.put("SH", new int[]{4, 2, 2, 2});
        hashMap.put("SI", new int[]{0, 1, 0, 0});
        hashMap.put("SJ", new int[]{3, 2, 0, 2});
        hashMap.put("SK", new int[]{0, 1, 0, 1});
        hashMap.put("SL", new int[]{4, 3, 2, 4});
        hashMap.put("SM", new int[]{1, 0, 1, 1});
        hashMap.put("SN", new int[]{4, 4, 4, 2});
        hashMap.put("SO", new int[]{4, 4, 4, 3});
        hashMap.put("SR", new int[]{3, 2, 2, 3});
        hashMap.put("SS", new int[]{4, 3, 4, 2});
        hashMap.put("ST", new int[]{3, 2, 2, 2});
        hashMap.put("SV", new int[]{2, 3, 2, 3});
        hashMap.put("SX", new int[]{2, 4, 2, 0});
        hashMap.put("SY", new int[]{4, 4, 2, 0});
        hashMap.put("SZ", new int[]{3, 4, 1, 1});
        hashMap.put("TC", new int[]{2, 1, 2, 1});
        hashMap.put("TD", new int[]{4, 4, 4, 3});
        hashMap.put("TG", new int[]{3, 2, 2, 0});
        hashMap.put("TH", new int[]{1, 3, 4, 4});
        hashMap.put("TJ", new int[]{4, 4, 4, 4});
        hashMap.put("TL", new int[]{4, 2, 4, 4});
        hashMap.put("TM", new int[]{4, 1, 3, 3});
        hashMap.put("TN", new int[]{2, 2, 1, 2});
        hashMap.put("TO", new int[]{2, 3, 3, 1});
        hashMap.put("TR", new int[]{1, 2, 0, 2});
        hashMap.put("TT", new int[]{2, 1, 1, 0});
        hashMap.put("TV", new int[]{4, 2, 2, 4});
        hashMap.put("TW", new int[]{0, 0, 0, 1});
        hashMap.put("TZ", new int[]{3, 3, 3, 2});
        hashMap.put("UA", new int[]{0, 2, 1, 3});
        hashMap.put("UG", new int[]{4, 3, 2, 2});
        hashMap.put("US", new int[]{0, 1, 3, 3});
        hashMap.put("UY", new int[]{2, 1, 2, 2});
        hashMap.put("UZ", new int[]{4, 3, 2, 4});
        hashMap.put("VA", new int[]{1, 2, 2, 2});
        hashMap.put("VC", new int[]{2, 0, 3, 2});
        hashMap.put("VE", new int[]{3, 4, 4, 3});
        hashMap.put("VG", new int[]{3, 1, 3, 4});
        hashMap.put("VI", new int[]{1, 0, 2, 4});
        hashMap.put("VN", new int[]{0, 2, 4, 4});
        hashMap.put("VU", new int[]{4, 1, 3, 2});
        hashMap.put("WS", new int[]{3, 2, 3, 0});
        hashMap.put("XK", new int[]{1, 2, 1, 0});
        hashMap.put("YE", new int[]{4, 4, 4, 2});
        hashMap.put("YT", new int[]{3, 1, 1, 2});
        hashMap.put("ZA", new int[]{2, 3, 1, 2});
        hashMap.put("ZM", new int[]{3, 3, 3, 1});
        hashMap.put("ZW", new int[]{3, 3, 2, 1});
        return Collections.unmodifiableMap(hashMap);
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.BandwidthMeter
    @Nullable
    /* renamed from: a */
    public AbstractC4617a0 mo6449a() {
        return this;
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.BandwidthMeter
    /* renamed from: a */
    public void mo6446a(Handler handler, BandwidthMeter.AbstractC4623a aVar) {
        this.f16316a.m6204a(handler, aVar);
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.BandwidthMeter
    /* renamed from: b */
    public synchronized long mo6442b() {
        return this.f16324i;
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.AbstractC4617a0
    /* renamed from: c */
    public void mo6439c(AbstractC4625j jVar, DataSpec lVar, boolean z) {
    }

    public DefaultBandwidthMeter() {
        this(1000000L, 2000, Clock.f16415a);
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.BandwidthMeter
    /* renamed from: a */
    public void mo6445a(BandwidthMeter.AbstractC4623a aVar) {
        this.f16316a.m6202a((EventDispatcher<BandwidthMeter.AbstractC4623a>) aVar);
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.AbstractC4617a0
    /* renamed from: b */
    public synchronized void mo6441b(AbstractC4625j jVar, DataSpec lVar, boolean z) {
        if (z) {
            if (this.f16319d == 0) {
                this.f16320e = this.f16318c.mo6313b();
            }
            this.f16319d++;
        }
    }

    public DefaultBandwidthMeter(long j, int i, Clock gVar) {
        this.f16316a = new EventDispatcher<>();
        this.f16317b = new SlidingPercentile(i);
        this.f16318c = gVar;
        this.f16324i = j;
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.AbstractC4617a0
    /* renamed from: a */
    public synchronized void mo6443a(AbstractC4625j jVar, DataSpec lVar, boolean z, int i) {
        if (z) {
            this.f16321f += i;
        }
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.AbstractC4617a0
    /* renamed from: a */
    public synchronized void mo6444a(AbstractC4625j jVar, DataSpec lVar, boolean z) {
        if (z) {
            Assertions.m6341b(this.f16319d > 0);
            long b = this.f16318c.mo6313b();
            int i = (int) (b - this.f16320e);
            long j = i;
            this.f16322g += j;
            this.f16323h += this.f16321f;
            if (i > 0) {
                this.f16317b.m6353a((int) Math.sqrt(this.f16321f), (float) ((this.f16321f * 8000) / j));
                if (this.f16322g >= 2000 || this.f16323h >= PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED) {
                    this.f16324i = this.f16317b.m6354a(0.5f);
                }
            }
            m6448a(i, this.f16321f, this.f16324i);
            int i2 = this.f16319d - 1;
            this.f16319d = i2;
            if (i2 > 0) {
                this.f16320e = b;
            }
            this.f16321f = 0L;
        }
    }

    /* renamed from: a */
    public final void m6448a(final int i, final long j, final long j2) {
        this.f16316a.m6203a(new EventDispatcher.AbstractC4644a() { // from class: e.j.a.a.v0.a
            @Override // p067e.p170j.p171a.p172a.p219w0.EventDispatcher.AbstractC4644a
            /* renamed from: a */
            public final void mo6201a(Object obj) {
                ((BandwidthMeter.AbstractC4623a) obj).onBandwidthSample(i, j, j2);
            }
        });
    }
}

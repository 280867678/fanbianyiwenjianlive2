package com.google.android.exoplayer2.upstream;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import com.google.android.exoplayer2.upstream.AbstractC4525h;
import com.google.android.exoplayer2.upstream.C4584t;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import p063c.p118i.p119a.p120a.p165p2.AbstractC2452h;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2449g0;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;
import p063c.p118i.p182b.p184b.AbstractC2734q;
import p063c.p118i.p182b.p184b.AbstractC2742s;
import p063c.p118i.p182b.p184b.C2739r;

/* renamed from: com.google.android.exoplayer2.upstream.t */
/* loaded from: classes.dex */
public final class C4584t implements AbstractC4525h, AbstractC4539l0 {

    /* renamed from: a */
    public static final C2739r<String, Integer> f17570a = m10990j();

    /* renamed from: b */
    public static final AbstractC2734q<Long> f17571b = AbstractC2734q.m16196s(6100000L, 3800000L, 2100000L, 1300000L, 590000L);

    /* renamed from: c */
    public static final AbstractC2734q<Long> f17572c = AbstractC2734q.m16196s(218000L, 159000L, 145000L, 130000L, 112000L);

    /* renamed from: d */
    public static final AbstractC2734q<Long> f17573d = AbstractC2734q.m16196s(2200000L, 1300000L, 930000L, 730000L, 530000L);

    /* renamed from: e */
    public static final AbstractC2734q<Long> f17574e = AbstractC2734q.m16196s(4800000L, 2700000L, 1800000L, 1200000L, 630000L);

    /* renamed from: f */
    public static final AbstractC2734q<Long> f17575f = AbstractC2734q.m16196s(12000000L, 8800000L, 5900000L, 3500000L, 1800000L);

    /* renamed from: g */
    private static C4584t f17576g;

    /* renamed from: h */
    private final Context f17577h;

    /* renamed from: i */
    private final AbstractC2742s<Integer, Long> f17578i;

    /* renamed from: j */
    private final AbstractC4525h.AbstractC4526a.C4527a f17579j;

    /* renamed from: k */
    private final C2449g0 f17580k;

    /* renamed from: l */
    private final AbstractC2452h f17581l;

    /* renamed from: m */
    private int f17582m;

    /* renamed from: n */
    private long f17583n;

    /* renamed from: o */
    private long f17584o;

    /* renamed from: p */
    private int f17585p;

    /* renamed from: q */
    private long f17586q;

    /* renamed from: r */
    private long f17587r;

    /* renamed from: s */
    private long f17588s;

    /* renamed from: t */
    private long f17589t;

    /* renamed from: u */
    private boolean f17590u;

    /* renamed from: v */
    private int f17591v;

    /* renamed from: com.google.android.exoplayer2.upstream.t$b */
    /* loaded from: classes.dex */
    public static final class C4586b {

        /* renamed from: a */
        private final Context f17592a;

        /* renamed from: b */
        private Map<Integer, Long> f17593b;

        /* renamed from: c */
        private int f17594c;

        /* renamed from: d */
        private AbstractC2452h f17595d;

        /* renamed from: e */
        private boolean f17596e;

        public C4586b(Context context) {
            this.f17592a = context == null ? null : context.getApplicationContext();
            this.f17593b = m10982c(C2476p0.m17433L(context));
            this.f17594c = GSYVideoView.CHANGE_DELAY_TIME;
            this.f17595d = AbstractC2452h.f10432a;
            this.f17596e = true;
        }

        /* renamed from: b */
        private static AbstractC2734q<Integer> m10983b(String str) {
            AbstractC2734q<Integer> m16184n = C4584t.f17570a.m16184n(str);
            return m16184n.isEmpty() ? AbstractC2734q.m16196s(2, 2, 2, 2, 2) : m16184n;
        }

        /* renamed from: c */
        private static Map<Integer, Long> m10982c(String str) {
            AbstractC2734q<Integer> m10983b = m10983b(str);
            HashMap hashMap = new HashMap(6);
            hashMap.put(0, 1000000L);
            AbstractC2734q<Long> abstractC2734q = C4584t.f17571b;
            hashMap.put(2, abstractC2734q.get(m10983b.get(0).intValue()));
            hashMap.put(3, C4584t.f17572c.get(m10983b.get(1).intValue()));
            hashMap.put(4, C4584t.f17573d.get(m10983b.get(2).intValue()));
            hashMap.put(5, C4584t.f17574e.get(m10983b.get(3).intValue()));
            hashMap.put(9, C4584t.f17575f.get(m10983b.get(4).intValue()));
            hashMap.put(7, abstractC2734q.get(m10983b.get(0).intValue()));
            return hashMap;
        }

        /* renamed from: a */
        public C4584t m10984a() {
            return new C4584t(this.f17592a, this.f17593b, this.f17594c, this.f17595d, this.f17596e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.upstream.t$c */
    /* loaded from: classes.dex */
    public static class C4587c extends BroadcastReceiver {

        /* renamed from: a */
        private static C4587c f17597a;

        /* renamed from: b */
        private final Handler f17598b = new Handler(Looper.getMainLooper());

        /* renamed from: c */
        private final ArrayList<WeakReference<C4584t>> f17599c = new ArrayList<>();

        private C4587c() {
        }

        /* renamed from: a */
        public static synchronized C4587c m10981a(Context context) {
            C4587c c4587c;
            synchronized (C4587c.class) {
                if (f17597a == null) {
                    f17597a = new C4587c();
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                    context.registerReceiver(f17597a, intentFilter);
                }
                c4587c = f17597a;
            }
            return c4587c;
        }

        /* renamed from: e */
        private void m10977e() {
            for (int size = this.f17599c.size() - 1; size >= 0; size--) {
                if (this.f17599c.get(size).get() == null) {
                    this.f17599c.remove(size);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: f */
        public void m10979c(C4584t c4584t) {
            c4584t.m10985o();
        }

        /* renamed from: d */
        public synchronized void m10978d(final C4584t c4584t) {
            m10977e();
            this.f17599c.add(new WeakReference<>(c4584t));
            this.f17598b.post(new Runnable() { // from class: com.google.android.exoplayer2.upstream.b
                @Override // java.lang.Runnable
                public final void run() {
                    C4584t.C4587c.this.m10979c(c4584t);
                }
            });
        }

        @Override // android.content.BroadcastReceiver
        public synchronized void onReceive(Context context, Intent intent) {
            if (isInitialStickyBroadcast()) {
                return;
            }
            m10977e();
            for (int i = 0; i < this.f17599c.size(); i++) {
                C4584t c4584t = this.f17599c.get(i).get();
                if (c4584t != null) {
                    m10980b(c4584t);
                }
            }
        }
    }

    @Deprecated
    public C4584t() {
        this(null, AbstractC2742s.m16169j(), GSYVideoView.CHANGE_DELAY_TIME, AbstractC2452h.f10432a, false);
    }

    private C4584t(Context context, Map<Integer, Long> map, int i, AbstractC2452h abstractC2452h, boolean z) {
        this.f17577h = context == null ? null : context.getApplicationContext();
        this.f17578i = AbstractC2742s.m16176c(map);
        this.f17579j = new AbstractC4525h.AbstractC4526a.C4527a();
        this.f17580k = new C2449g0(i);
        this.f17581l = abstractC2452h;
        int m17411W = context == null ? 0 : C2476p0.m17411W(context);
        this.f17585p = m17411W;
        this.f17588s = m10989k(m17411W);
        if (context == null || !z) {
            return;
        }
        C4587c.m10981a(context).m10978d(this);
    }

    /* renamed from: j */
    private static C2739r<String, Integer> m10990j() {
        C2739r.C2740a m16186l = C2739r.m16186l();
        m16186l.m16180g("AD", 1, 2, 0, 0, 2);
        m16186l.m16180g("AE", 1, 4, 4, 4, 1);
        m16186l.m16180g("AF", 4, 4, 3, 4, 2);
        m16186l.m16180g("AG", 2, 2, 1, 1, 2);
        m16186l.m16180g("AI", 1, 2, 2, 2, 2);
        m16186l.m16180g("AL", 1, 1, 0, 1, 2);
        m16186l.m16180g("AM", 2, 2, 1, 2, 2);
        m16186l.m16180g("AO", 3, 4, 4, 2, 2);
        m16186l.m16180g("AR", 2, 4, 2, 2, 2);
        m16186l.m16180g("AS", 2, 2, 4, 3, 2);
        m16186l.m16180g("AT", 0, 3, 0, 0, 2);
        m16186l.m16180g("AU", 0, 2, 0, 1, 1);
        m16186l.m16180g("AW", 1, 2, 0, 4, 2);
        m16186l.m16180g("AX", 0, 2, 2, 2, 2);
        m16186l.m16180g("AZ", 3, 3, 3, 4, 2);
        m16186l.m16180g("BA", 1, 1, 0, 1, 2);
        m16186l.m16180g("BB", 0, 2, 0, 0, 2);
        m16186l.m16180g("BD", 2, 0, 3, 3, 2);
        m16186l.m16180g("BE", 0, 1, 2, 3, 2);
        m16186l.m16180g("BF", 4, 4, 4, 2, 2);
        m16186l.m16180g("BG", 0, 1, 0, 0, 2);
        m16186l.m16180g("BH", 1, 0, 2, 4, 2);
        m16186l.m16180g("BI", 4, 4, 4, 4, 2);
        m16186l.m16180g("BJ", 4, 4, 3, 4, 2);
        m16186l.m16180g("BL", 1, 2, 2, 2, 2);
        m16186l.m16180g("BM", 1, 2, 0, 0, 2);
        m16186l.m16180g("BN", 4, 0, 1, 1, 2);
        m16186l.m16180g("BO", 2, 3, 3, 2, 2);
        m16186l.m16180g("BQ", 1, 2, 1, 2, 2);
        m16186l.m16180g("BR", 2, 4, 2, 1, 2);
        m16186l.m16180g("BS", 3, 2, 2, 3, 2);
        m16186l.m16180g("BT", 3, 0, 3, 2, 2);
        m16186l.m16180g("BW", 3, 4, 2, 2, 2);
        m16186l.m16180g("BY", 1, 0, 2, 1, 2);
        m16186l.m16180g("BZ", 2, 2, 2, 1, 2);
        m16186l.m16180g("CA", 0, 3, 1, 2, 3);
        m16186l.m16180g("CD", 4, 3, 2, 2, 2);
        m16186l.m16180g("CF", 4, 2, 2, 2, 2);
        m16186l.m16180g("CG", 3, 4, 1, 1, 2);
        m16186l.m16180g("CH", 0, 1, 0, 0, 0);
        m16186l.m16180g("CI", 3, 3, 3, 3, 2);
        m16186l.m16180g("CK", 3, 2, 1, 0, 2);
        m16186l.m16180g("CL", 1, 1, 2, 3, 2);
        m16186l.m16180g("CM", 3, 4, 3, 2, 2);
        m16186l.m16180g("CN", 2, 2, 2, 1, 3);
        m16186l.m16180g("CO", 2, 4, 3, 2, 2);
        m16186l.m16180g("CR", 2, 3, 4, 4, 2);
        m16186l.m16180g("CU", 4, 4, 2, 1, 2);
        m16186l.m16180g("CV", 2, 3, 3, 3, 2);
        m16186l.m16180g("CW", 1, 2, 0, 0, 2);
        m16186l.m16180g("CY", 1, 2, 0, 0, 2);
        m16186l.m16180g("CZ", 0, 1, 0, 0, 2);
        m16186l.m16180g("DE", 0, 1, 1, 2, 0);
        m16186l.m16180g("DJ", 4, 1, 4, 4, 2);
        m16186l.m16180g("DK", 0, 0, 1, 0, 2);
        m16186l.m16180g("DM", 1, 2, 2, 2, 2);
        m16186l.m16180g("DO", 3, 4, 4, 4, 2);
        m16186l.m16180g("DZ", 3, 2, 4, 4, 2);
        m16186l.m16180g("EC", 2, 4, 3, 2, 2);
        m16186l.m16180g("EE", 0, 0, 0, 0, 2);
        m16186l.m16180g("EG", 3, 4, 2, 1, 2);
        m16186l.m16180g("EH", 2, 2, 2, 2, 2);
        m16186l.m16180g("ER", 4, 2, 2, 2, 2);
        m16186l.m16180g("ES", 0, 1, 2, 1, 2);
        m16186l.m16180g("ET", 4, 4, 4, 1, 2);
        m16186l.m16180g("FI", 0, 0, 1, 0, 0);
        m16186l.m16180g("FJ", 3, 0, 3, 3, 2);
        m16186l.m16180g("FK", 2, 2, 2, 2, 2);
        m16186l.m16180g("FM", 4, 2, 4, 3, 2);
        m16186l.m16180g("FO", 0, 2, 0, 0, 2);
        m16186l.m16180g("FR", 1, 0, 2, 1, 2);
        m16186l.m16180g("GA", 3, 3, 1, 0, 2);
        m16186l.m16180g("GB", 0, 0, 1, 2, 2);
        m16186l.m16180g("GD", 1, 2, 2, 2, 2);
        m16186l.m16180g("GE", 1, 0, 1, 3, 2);
        m16186l.m16180g("GF", 2, 2, 2, 4, 2);
        m16186l.m16180g("GG", 0, 2, 0, 0, 2);
        m16186l.m16180g("GH", 3, 2, 3, 2, 2);
        m16186l.m16180g("GI", 0, 2, 0, 0, 2);
        m16186l.m16180g("GL", 1, 2, 2, 1, 2);
        m16186l.m16180g("GM", 4, 3, 2, 4, 2);
        m16186l.m16180g("GN", 4, 3, 4, 2, 2);
        m16186l.m16180g("GP", 2, 2, 3, 4, 2);
        m16186l.m16180g("GQ", 4, 2, 3, 4, 2);
        m16186l.m16180g("GR", 1, 1, 0, 1, 2);
        m16186l.m16180g("GT", 3, 2, 3, 2, 2);
        m16186l.m16180g("GU", 1, 2, 4, 4, 2);
        m16186l.m16180g("GW", 3, 4, 4, 3, 2);
        m16186l.m16180g("GY", 3, 3, 1, 0, 2);
        m16186l.m16180g("HK", 0, 2, 3, 4, 2);
        m16186l.m16180g("HN", 3, 0, 3, 3, 2);
        m16186l.m16180g("HR", 1, 1, 0, 1, 2);
        m16186l.m16180g("HT", 4, 3, 4, 4, 2);
        m16186l.m16180g("HU", 0, 1, 0, 0, 2);
        m16186l.m16180g("ID", 3, 2, 2, 3, 2);
        m16186l.m16180g("IE", 0, 0, 1, 1, 2);
        m16186l.m16180g("IL", 1, 0, 2, 3, 2);
        m16186l.m16180g("IM", 0, 2, 0, 1, 2);
        m16186l.m16180g("IN", 2, 1, 3, 3, 2);
        m16186l.m16180g("IO", 4, 2, 2, 4, 2);
        m16186l.m16180g("IQ", 3, 2, 4, 3, 2);
        m16186l.m16180g("IR", 4, 2, 3, 4, 2);
        m16186l.m16180g("IS", 0, 2, 0, 0, 2);
        m16186l.m16180g("IT", 0, 0, 1, 1, 2);
        m16186l.m16180g("JE", 2, 2, 0, 2, 2);
        m16186l.m16180g("JM", 3, 3, 4, 4, 2);
        m16186l.m16180g("JO", 1, 2, 1, 1, 2);
        m16186l.m16180g("JP", 0, 2, 0, 1, 3);
        m16186l.m16180g("KE", 3, 4, 2, 2, 2);
        m16186l.m16180g("KG", 1, 0, 2, 2, 2);
        m16186l.m16180g("KH", 2, 0, 4, 3, 2);
        m16186l.m16180g("KI", 4, 2, 3, 1, 2);
        m16186l.m16180g("KM", 4, 2, 2, 3, 2);
        m16186l.m16180g("KN", 1, 2, 2, 2, 2);
        m16186l.m16180g("KP", 4, 2, 2, 2, 2);
        m16186l.m16180g("KR", 0, 2, 1, 1, 1);
        m16186l.m16180g("KW", 2, 3, 1, 1, 1);
        m16186l.m16180g("KY", 1, 2, 0, 0, 2);
        m16186l.m16180g("KZ", 1, 2, 2, 3, 2);
        m16186l.m16180g("LA", 2, 2, 1, 1, 2);
        m16186l.m16180g("LB", 3, 2, 0, 0, 2);
        m16186l.m16180g("LC", 1, 1, 0, 0, 2);
        m16186l.m16180g("LI", 0, 2, 2, 2, 2);
        m16186l.m16180g("LK", 2, 0, 2, 3, 2);
        m16186l.m16180g("LR", 3, 4, 3, 2, 2);
        m16186l.m16180g("LS", 3, 3, 2, 3, 2);
        m16186l.m16180g("LT", 0, 0, 0, 0, 2);
        m16186l.m16180g("LU", 0, 0, 0, 0, 2);
        m16186l.m16180g("LV", 0, 0, 0, 0, 2);
        m16186l.m16180g("LY", 4, 2, 4, 3, 2);
        m16186l.m16180g("MA", 2, 1, 2, 1, 2);
        m16186l.m16180g("MC", 0, 2, 2, 2, 2);
        m16186l.m16180g("MD", 1, 2, 0, 0, 2);
        m16186l.m16180g("ME", 1, 2, 1, 2, 2);
        m16186l.m16180g("MF", 1, 2, 1, 0, 2);
        m16186l.m16180g("MG", 3, 4, 3, 3, 2);
        m16186l.m16180g("MH", 4, 2, 2, 4, 2);
        m16186l.m16180g("MK", 1, 0, 0, 0, 2);
        m16186l.m16180g("ML", 4, 4, 1, 1, 2);
        m16186l.m16180g("MM", 2, 3, 2, 2, 2);
        m16186l.m16180g("MN", 2, 4, 1, 1, 2);
        m16186l.m16180g("MO", 0, 2, 4, 4, 2);
        m16186l.m16180g("MP", 0, 2, 2, 2, 2);
        m16186l.m16180g("MQ", 2, 2, 2, 3, 2);
        m16186l.m16180g("MR", 3, 0, 4, 2, 2);
        m16186l.m16180g("MS", 1, 2, 2, 2, 2);
        m16186l.m16180g("MT", 0, 2, 0, 1, 2);
        m16186l.m16180g("MU", 3, 1, 2, 3, 2);
        m16186l.m16180g("MV", 4, 3, 1, 4, 2);
        m16186l.m16180g("MW", 4, 1, 1, 0, 2);
        m16186l.m16180g("MX", 2, 4, 3, 3, 2);
        m16186l.m16180g("MY", 2, 0, 3, 3, 2);
        m16186l.m16180g("MZ", 3, 3, 2, 3, 2);
        m16186l.m16180g("NA", 4, 3, 2, 2, 2);
        m16186l.m16180g("NC", 2, 0, 4, 4, 2);
        m16186l.m16180g("NE", 4, 4, 4, 4, 2);
        m16186l.m16180g("NF", 2, 2, 2, 2, 2);
        m16186l.m16180g("NG", 3, 3, 2, 2, 2);
        m16186l.m16180g("NI", 3, 1, 4, 4, 2);
        m16186l.m16180g("NL", 0, 2, 4, 2, 0);
        m16186l.m16180g("NO", 0, 1, 1, 0, 2);
        m16186l.m16180g("NP", 2, 0, 4, 3, 2);
        m16186l.m16180g("NR", 4, 2, 3, 1, 2);
        m16186l.m16180g("NU", 4, 2, 2, 2, 2);
        m16186l.m16180g("NZ", 0, 2, 1, 2, 4);
        m16186l.m16180g("OM", 2, 2, 0, 2, 2);
        m16186l.m16180g("PA", 1, 3, 3, 4, 2);
        m16186l.m16180g("PE", 2, 4, 4, 4, 2);
        m16186l.m16180g("PF", 2, 2, 1, 1, 2);
        m16186l.m16180g("PG", 4, 3, 3, 2, 2);
        m16186l.m16180g("PH", 3, 0, 3, 4, 4);
        m16186l.m16180g("PK", 3, 2, 3, 3, 2);
        m16186l.m16180g("PL", 1, 0, 2, 2, 2);
        m16186l.m16180g("PM", 0, 2, 2, 2, 2);
        m16186l.m16180g("PR", 1, 2, 2, 3, 4);
        m16186l.m16180g("PS", 3, 3, 2, 2, 2);
        m16186l.m16180g("PT", 1, 1, 0, 0, 2);
        m16186l.m16180g("PW", 1, 2, 3, 0, 2);
        m16186l.m16180g("PY", 2, 0, 3, 3, 2);
        m16186l.m16180g("QA", 2, 3, 1, 2, 2);
        m16186l.m16180g("RE", 1, 0, 2, 1, 2);
        m16186l.m16180g("RO", 1, 1, 1, 2, 2);
        m16186l.m16180g("RS", 1, 2, 0, 0, 2);
        m16186l.m16180g("RU", 0, 1, 0, 1, 2);
        m16186l.m16180g("RW", 4, 3, 3, 4, 2);
        m16186l.m16180g("SA", 2, 2, 2, 1, 2);
        m16186l.m16180g("SB", 4, 2, 4, 2, 2);
        m16186l.m16180g("SC", 4, 2, 0, 1, 2);
        m16186l.m16180g("SD", 4, 4, 4, 3, 2);
        m16186l.m16180g("SE", 0, 0, 0, 0, 2);
        m16186l.m16180g("SG", 0, 0, 3, 3, 4);
        m16186l.m16180g("SH", 4, 2, 2, 2, 2);
        m16186l.m16180g("SI", 0, 1, 0, 0, 2);
        m16186l.m16180g("SJ", 2, 2, 2, 2, 2);
        m16186l.m16180g("SK", 0, 1, 0, 0, 2);
        m16186l.m16180g("SL", 4, 3, 3, 1, 2);
        m16186l.m16180g("SM", 0, 2, 2, 2, 2);
        m16186l.m16180g("SN", 4, 4, 4, 3, 2);
        m16186l.m16180g("SO", 3, 4, 4, 4, 2);
        m16186l.m16180g("SR", 3, 2, 3, 1, 2);
        m16186l.m16180g("SS", 4, 1, 4, 2, 2);
        m16186l.m16180g("ST", 2, 2, 1, 2, 2);
        m16186l.m16180g("SV", 2, 1, 4, 4, 2);
        m16186l.m16180g("SX", 2, 2, 1, 0, 2);
        m16186l.m16180g("SY", 4, 3, 2, 2, 2);
        m16186l.m16180g("SZ", 3, 4, 3, 4, 2);
        m16186l.m16180g("TC", 1, 2, 1, 0, 2);
        m16186l.m16180g("TD", 4, 4, 4, 4, 2);
        m16186l.m16180g("TG", 3, 2, 1, 0, 2);
        m16186l.m16180g("TH", 1, 3, 4, 3, 0);
        m16186l.m16180g("TJ", 4, 4, 4, 4, 2);
        m16186l.m16180g("TL", 4, 1, 4, 4, 2);
        m16186l.m16180g("TM", 4, 2, 1, 2, 2);
        m16186l.m16180g("TN", 2, 1, 1, 1, 2);
        m16186l.m16180g("TO", 3, 3, 4, 2, 2);
        m16186l.m16180g("TR", 1, 2, 1, 1, 2);
        m16186l.m16180g("TT", 1, 3, 1, 3, 2);
        m16186l.m16180g("TV", 3, 2, 2, 4, 2);
        m16186l.m16180g("TW", 0, 0, 0, 0, 1);
        m16186l.m16180g("TZ", 3, 3, 3, 2, 2);
        m16186l.m16180g("UA", 0, 3, 0, 0, 2);
        m16186l.m16180g("UG", 3, 2, 2, 3, 2);
        m16186l.m16180g("US", 0, 1, 3, 3, 3);
        m16186l.m16180g("UY", 2, 1, 1, 1, 2);
        m16186l.m16180g("UZ", 2, 0, 3, 2, 2);
        m16186l.m16180g("VC", 2, 2, 2, 2, 2);
        m16186l.m16180g("VE", 4, 4, 4, 4, 2);
        m16186l.m16180g("VG", 2, 2, 1, 2, 2);
        m16186l.m16180g("VI", 1, 2, 2, 4, 2);
        m16186l.m16180g("VN", 0, 1, 4, 4, 2);
        m16186l.m16180g("VU", 4, 1, 3, 1, 2);
        m16186l.m16180g("WS", 3, 1, 4, 2, 2);
        m16186l.m16180g("XK", 1, 1, 1, 0, 2);
        m16186l.m16180g("YE", 4, 4, 4, 4, 2);
        m16186l.m16180g("YT", 3, 2, 1, 3, 2);
        m16186l.m16180g("ZA", 2, 3, 2, 2, 2);
        m16186l.m16180g("ZM", 3, 2, 2, 3, 2);
        m16186l.m16180g("ZW", 3, 3, 3, 3, 2);
        return m16186l.m16182e();
    }

    /* renamed from: k */
    private long m10989k(int i) {
        Long l = this.f17578i.get(Integer.valueOf(i));
        if (l == null) {
            l = this.f17578i.get(0);
        }
        if (l == null) {
            l = 1000000L;
        }
        return l.longValue();
    }

    /* renamed from: l */
    public static synchronized C4584t m10988l(Context context) {
        C4584t c4584t;
        synchronized (C4584t.class) {
            if (f17576g == null) {
                f17576g = new C4586b(context).m10984a();
            }
            c4584t = f17576g;
        }
        return c4584t;
    }

    /* renamed from: m */
    private static boolean m10987m(C4580r c4580r, boolean z) {
        return z && !c4580r.m11021d(8);
    }

    /* renamed from: n */
    private void m10986n(int i, long j, long j2) {
        if (i == 0 && j == 0 && j2 == this.f17589t) {
            return;
        }
        this.f17589t = j2;
        this.f17579j.m11206b(i, j, j2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public synchronized void m10985o() {
        int m17411W;
        if (this.f17590u) {
            m17411W = this.f17591v;
        } else {
            Context context = this.f17577h;
            m17411W = context == null ? 0 : C2476p0.m17411W(context);
        }
        if (this.f17585p == m17411W) {
            return;
        }
        this.f17585p = m17411W;
        if (m17411W != 1 && m17411W != 0 && m17411W != 8) {
            this.f17588s = m10989k(m17411W);
            long mo17509c = this.f17581l.mo17509c();
            m10986n(this.f17582m > 0 ? (int) (mo17509c - this.f17583n) : 0, this.f17584o, this.f17588s);
            this.f17583n = mo17509c;
            this.f17584o = 0L;
            this.f17587r = 0L;
            this.f17586q = 0L;
            this.f17580k.m17542g();
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4539l0
    /* renamed from: a */
    public synchronized void mo10999a(AbstractC4576o abstractC4576o, C4580r c4580r, boolean z) {
        if (!m10987m(c4580r, z)) {
            return;
        }
        C2445f.m17559f(this.f17582m > 0);
        long mo17509c = this.f17581l.mo17509c();
        int i = (int) (mo17509c - this.f17583n);
        this.f17586q += i;
        long j = this.f17587r;
        long j2 = this.f17584o;
        this.f17587r = j + j2;
        if (i > 0) {
            this.f17580k.m17548a((int) Math.sqrt(j2), (((float) j2) * 8000.0f) / i);
            if (this.f17586q >= 2000 || this.f17587r >= 524288) {
                this.f17588s = this.f17580k.m17545d(0.5f);
            }
            m10986n(i, this.f17584o, this.f17588s);
            this.f17583n = mo17509c;
            this.f17584o = 0L;
        }
        this.f17582m--;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4539l0
    /* renamed from: b */
    public synchronized void mo10998b(AbstractC4576o abstractC4576o, C4580r c4580r, boolean z) {
        if (!m10987m(c4580r, z)) {
            return;
        }
        if (this.f17582m == 0) {
            this.f17583n = this.f17581l.mo17509c();
        }
        this.f17582m++;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4525h
    /* renamed from: c */
    public AbstractC4539l0 mo10997c() {
        return this;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4525h
    /* renamed from: d */
    public void mo10996d(AbstractC4525h.AbstractC4526a abstractC4526a) {
        this.f17579j.m11204d(abstractC4526a);
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4525h
    /* renamed from: e */
    public synchronized long mo10995e() {
        return this.f17588s;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4539l0
    /* renamed from: f */
    public synchronized void mo10994f(AbstractC4576o abstractC4576o, C4580r c4580r, boolean z, int i) {
        if (!m10987m(c4580r, z)) {
            return;
        }
        this.f17584o += i;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4525h
    /* renamed from: g */
    public void mo10993g(Handler handler, AbstractC4525h.AbstractC4526a abstractC4526a) {
        C2445f.m17560e(handler);
        C2445f.m17560e(abstractC4526a);
        this.f17579j.m11207a(handler, abstractC4526a);
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4539l0
    /* renamed from: h */
    public void mo10992h(AbstractC4576o abstractC4576o, C4580r c4580r, boolean z) {
    }
}

package com.google.android.exoplayer2.upstream;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import com.google.android.exoplayer2.upstream.AbstractC4503h;
import com.google.android.exoplayer2.upstream.C4562t;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import p063c.p118i.p119a.p120a.p165p2.AbstractC2434h;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2431g0;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;
import p063c.p118i.p182b.p184b.AbstractC2716q;
import p063c.p118i.p182b.p184b.AbstractC2724s;
import p063c.p118i.p182b.p184b.C2721r;

/* renamed from: com.google.android.exoplayer2.upstream.t */
/* loaded from: classes.dex */
public final class C4562t implements AbstractC4503h, AbstractC4517l0 {

    /* renamed from: a */
    public static final C2721r<String, Integer> f17557a = m19771j();

    /* renamed from: b */
    public static final AbstractC2716q<Long> f17558b = AbstractC2716q.m13331s(6100000L, 3800000L, 2100000L, 1300000L, 590000L);

    /* renamed from: c */
    public static final AbstractC2716q<Long> f17559c = AbstractC2716q.m13331s(218000L, 159000L, 145000L, 130000L, 112000L);

    /* renamed from: d */
    public static final AbstractC2716q<Long> f17560d = AbstractC2716q.m13331s(2200000L, 1300000L, 930000L, 730000L, 530000L);

    /* renamed from: e */
    public static final AbstractC2716q<Long> f17561e = AbstractC2716q.m13331s(4800000L, 2700000L, 1800000L, 1200000L, 630000L);

    /* renamed from: f */
    public static final AbstractC2716q<Long> f17562f = AbstractC2716q.m13331s(12000000L, 8800000L, 5900000L, 3500000L, 1800000L);

    /* renamed from: g */
    private static C4562t f17563g;

    /* renamed from: h */
    private final Context f17564h;

    /* renamed from: i */
    private final AbstractC2724s<Integer, Long> f17565i;

    /* renamed from: j */
    private final AbstractC4503h.AbstractC4504a.C4505a f17566j;

    /* renamed from: k */
    private final C2431g0 f17567k;

    /* renamed from: l */
    private final AbstractC2434h f17568l;

    /* renamed from: m */
    private int f17569m;

    /* renamed from: n */
    private long f17570n;

    /* renamed from: o */
    private long f17571o;

    /* renamed from: p */
    private int f17572p;

    /* renamed from: q */
    private long f17573q;

    /* renamed from: r */
    private long f17574r;

    /* renamed from: s */
    private long f17575s;

    /* renamed from: t */
    private long f17576t;

    /* renamed from: u */
    private boolean f17577u;

    /* renamed from: v */
    private int f17578v;

    /* renamed from: com.google.android.exoplayer2.upstream.t$b */
    /* loaded from: classes.dex */
    public static final class C4564b {

        /* renamed from: a */
        private final Context f17579a;

        /* renamed from: b */
        private Map<Integer, Long> f17580b;

        /* renamed from: c */
        private int f17581c;

        /* renamed from: d */
        private AbstractC2434h f17582d;

        /* renamed from: e */
        private boolean f17583e;

        public C4564b(Context context) {
            this.f17579a = context == null ? null : context.getApplicationContext();
            this.f17580b = m19786c(C2458p0.m11916L(context));
            this.f17581c = GSYVideoView.CHANGE_DELAY_TIME;
            this.f17582d = AbstractC2434h.f10426a;
            this.f17583e = true;
        }

        /* renamed from: b */
        private static AbstractC2716q<Integer> m19785b(String str) {
            AbstractC2716q<Integer> mo9753n = C4562t.f17557a.mo9753n(str);
            return mo9753n.isEmpty() ? AbstractC2716q.m13331s(2, 2, 2, 2, 2) : mo9753n;
        }

        /* renamed from: c */
        private static Map<Integer, Long> m19786c(String str) {
            AbstractC2716q<Integer> m19785b = m19785b(str);
            HashMap hashMap = new HashMap(6);
            hashMap.put(0, 1000000L);
            AbstractC2716q<Long> abstractC2716q = C4562t.f17558b;
            hashMap.put(2, abstractC2716q.get(m19785b.get(0).intValue()));
            hashMap.put(3, C4562t.f17559c.get(m19785b.get(1).intValue()));
            hashMap.put(4, C4562t.f17560d.get(m19785b.get(2).intValue()));
            hashMap.put(5, C4562t.f17561e.get(m19785b.get(3).intValue()));
            hashMap.put(9, C4562t.f17562f.get(m19785b.get(4).intValue()));
            hashMap.put(7, abstractC2716q.get(m19785b.get(0).intValue()));
            return hashMap;
        }

        /* renamed from: a */
        public C4562t mo15880a() {
            return new C4562t(this.f17579a, this.f17580b, this.f17581c, this.f17582d, this.f17583e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.upstream.t$c */
    /* loaded from: classes.dex */
    public static class C4565c extends BroadcastReceiver {

        /* renamed from: a */
        private static C4565c f17584a;

        /* renamed from: b */
        private final Handler f17585b = new Handler(Looper.getMainLooper());

        /* renamed from: c */
        private final ArrayList<WeakReference<C4562t>> f17586c = new ArrayList<>();

        private C4565c() {
        }

        /* renamed from: a */
        public static synchronized C4565c m19788a(Context context) {
            C4565c c4565c;
            synchronized (C4565c.class) {
                if (f17584a == null) {
                    f17584a = new C4565c();
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                    context.registerReceiver(f17584a, intentFilter);
                }
                c4565c = f17584a;
            }
            return c4565c;
        }

        /* renamed from: e */
        private void m19790e() {
            for (int size = this.f17586c.size() - 1; size >= 0; size--) {
                if (this.f17586c.get(size).get() == null) {
                    this.f17586c.remove(size);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: f */
        public void mo15881c(C4562t c4562t) {
            c4562t.m19776o();
        }

        /* renamed from: d */
        public synchronized void mo15882d(final C4562t c4562t) {
            m19790e();
            this.f17586c.add(new WeakReference<>(c4562t));
            this.f17585b.post(new Runnable() { // from class: com.google.android.exoplayer2.upstream.b
                @Override // java.lang.Runnable
                public final void run() {
                    C4562t.C4565c.this.mo15881c(c4562t);
                }
            });
        }

        @Override // android.content.BroadcastReceiver
        public synchronized void onReceive(Context context, Intent intent) {
            if (isInitialStickyBroadcast()) {
                return;
            }
            m19790e();
            for (int i = 0; i < this.f17586c.size(); i++) {
                C4562t c4562t = this.f17586c.get(i).get();
                if (c4562t != null) {
                    m19789b(c4562t);
                }
            }
        }
    }

    @Deprecated
    public C4562t() {
        this(null, AbstractC2724s.m13365j(), GSYVideoView.CHANGE_DELAY_TIME, AbstractC2434h.f10426a, false);
    }

    private C4562t(Context context, Map<Integer, Long> map, int i, AbstractC2434h abstractC2434h, boolean z) {
        this.f17564h = context == null ? null : context.getApplicationContext();
        this.f17565i = AbstractC2724s.m13364c(map);
        this.f17566j = new AbstractC4503h.AbstractC4504a.C4505a();
        this.f17567k = new C2431g0(i);
        this.f17568l = abstractC2434h;
        int m11938W = context == null ? 0 : C2458p0.m11938W(context);
        this.f17572p = m11938W;
        this.f17575s = m19772k(m11938W);
        if (context == null || !z) {
            return;
        }
        C4565c.m19788a(context).mo15882d(this);
    }

    /* renamed from: j */
    private static C2721r<String, Integer> m19771j() {
        C2721r.C2722a m13353l = C2721r.m13353l();
        m13353l.mo9757g("AD", 1, 2, 0, 0, 2);
        m13353l.mo9757g("AE", 1, 4, 4, 4, 1);
        m13353l.mo9757g("AF", 4, 4, 3, 4, 2);
        m13353l.mo9757g("AG", 2, 2, 1, 1, 2);
        m13353l.mo9757g("AI", 1, 2, 2, 2, 2);
        m13353l.mo9757g("AL", 1, 1, 0, 1, 2);
        m13353l.mo9757g("AM", 2, 2, 1, 2, 2);
        m13353l.mo9757g("AO", 3, 4, 4, 2, 2);
        m13353l.mo9757g("AR", 2, 4, 2, 2, 2);
        m13353l.mo9757g("AS", 2, 2, 4, 3, 2);
        m13353l.mo9757g("AT", 0, 3, 0, 0, 2);
        m13353l.mo9757g("AU", 0, 2, 0, 1, 1);
        m13353l.mo9757g("AW", 1, 2, 0, 4, 2);
        m13353l.mo9757g("AX", 0, 2, 2, 2, 2);
        m13353l.mo9757g("AZ", 3, 3, 3, 4, 2);
        m13353l.mo9757g("BA", 1, 1, 0, 1, 2);
        m13353l.mo9757g("BB", 0, 2, 0, 0, 2);
        m13353l.mo9757g("BD", 2, 0, 3, 3, 2);
        m13353l.mo9757g("BE", 0, 1, 2, 3, 2);
        m13353l.mo9757g("BF", 4, 4, 4, 2, 2);
        m13353l.mo9757g("BG", 0, 1, 0, 0, 2);
        m13353l.mo9757g("BH", 1, 0, 2, 4, 2);
        m13353l.mo9757g("BI", 4, 4, 4, 4, 2);
        m13353l.mo9757g("BJ", 4, 4, 3, 4, 2);
        m13353l.mo9757g("BL", 1, 2, 2, 2, 2);
        m13353l.mo9757g("BM", 1, 2, 0, 0, 2);
        m13353l.mo9757g("BN", 4, 0, 1, 1, 2);
        m13353l.mo9757g("BO", 2, 3, 3, 2, 2);
        m13353l.mo9757g("BQ", 1, 2, 1, 2, 2);
        m13353l.mo9757g("BR", 2, 4, 2, 1, 2);
        m13353l.mo9757g("BS", 3, 2, 2, 3, 2);
        m13353l.mo9757g("BT", 3, 0, 3, 2, 2);
        m13353l.mo9757g("BW", 3, 4, 2, 2, 2);
        m13353l.mo9757g("BY", 1, 0, 2, 1, 2);
        m13353l.mo9757g("BZ", 2, 2, 2, 1, 2);
        m13353l.mo9757g("CA", 0, 3, 1, 2, 3);
        m13353l.mo9757g("CD", 4, 3, 2, 2, 2);
        m13353l.mo9757g("CF", 4, 2, 2, 2, 2);
        m13353l.mo9757g("CG", 3, 4, 1, 1, 2);
        m13353l.mo9757g("CH", 0, 1, 0, 0, 0);
        m13353l.mo9757g("CI", 3, 3, 3, 3, 2);
        m13353l.mo9757g("CK", 3, 2, 1, 0, 2);
        m13353l.mo9757g("CL", 1, 1, 2, 3, 2);
        m13353l.mo9757g("CM", 3, 4, 3, 2, 2);
        m13353l.mo9757g("CN", 2, 2, 2, 1, 3);
        m13353l.mo9757g("CO", 2, 4, 3, 2, 2);
        m13353l.mo9757g("CR", 2, 3, 4, 4, 2);
        m13353l.mo9757g("CU", 4, 4, 2, 1, 2);
        m13353l.mo9757g("CV", 2, 3, 3, 3, 2);
        m13353l.mo9757g("CW", 1, 2, 0, 0, 2);
        m13353l.mo9757g("CY", 1, 2, 0, 0, 2);
        m13353l.mo9757g("CZ", 0, 1, 0, 0, 2);
        m13353l.mo9757g("DE", 0, 1, 1, 2, 0);
        m13353l.mo9757g("DJ", 4, 1, 4, 4, 2);
        m13353l.mo9757g("DK", 0, 0, 1, 0, 2);
        m13353l.mo9757g("DM", 1, 2, 2, 2, 2);
        m13353l.mo9757g("DO", 3, 4, 4, 4, 2);
        m13353l.mo9757g("DZ", 3, 2, 4, 4, 2);
        m13353l.mo9757g("EC", 2, 4, 3, 2, 2);
        m13353l.mo9757g("EE", 0, 0, 0, 0, 2);
        m13353l.mo9757g("EG", 3, 4, 2, 1, 2);
        m13353l.mo9757g("EH", 2, 2, 2, 2, 2);
        m13353l.mo9757g("ER", 4, 2, 2, 2, 2);
        m13353l.mo9757g("ES", 0, 1, 2, 1, 2);
        m13353l.mo9757g("ET", 4, 4, 4, 1, 2);
        m13353l.mo9757g("FI", 0, 0, 1, 0, 0);
        m13353l.mo9757g("FJ", 3, 0, 3, 3, 2);
        m13353l.mo9757g("FK", 2, 2, 2, 2, 2);
        m13353l.mo9757g("FM", 4, 2, 4, 3, 2);
        m13353l.mo9757g("FO", 0, 2, 0, 0, 2);
        m13353l.mo9757g("FR", 1, 0, 2, 1, 2);
        m13353l.mo9757g("GA", 3, 3, 1, 0, 2);
        m13353l.mo9757g("GB", 0, 0, 1, 2, 2);
        m13353l.mo9757g("GD", 1, 2, 2, 2, 2);
        m13353l.mo9757g("GE", 1, 0, 1, 3, 2);
        m13353l.mo9757g("GF", 2, 2, 2, 4, 2);
        m13353l.mo9757g("GG", 0, 2, 0, 0, 2);
        m13353l.mo9757g("GH", 3, 2, 3, 2, 2);
        m13353l.mo9757g("GI", 0, 2, 0, 0, 2);
        m13353l.mo9757g("GL", 1, 2, 2, 1, 2);
        m13353l.mo9757g("GM", 4, 3, 2, 4, 2);
        m13353l.mo9757g("GN", 4, 3, 4, 2, 2);
        m13353l.mo9757g("GP", 2, 2, 3, 4, 2);
        m13353l.mo9757g("GQ", 4, 2, 3, 4, 2);
        m13353l.mo9757g("GR", 1, 1, 0, 1, 2);
        m13353l.mo9757g("GT", 3, 2, 3, 2, 2);
        m13353l.mo9757g("GU", 1, 2, 4, 4, 2);
        m13353l.mo9757g("GW", 3, 4, 4, 3, 2);
        m13353l.mo9757g("GY", 3, 3, 1, 0, 2);
        m13353l.mo9757g("HK", 0, 2, 3, 4, 2);
        m13353l.mo9757g("HN", 3, 0, 3, 3, 2);
        m13353l.mo9757g("HR", 1, 1, 0, 1, 2);
        m13353l.mo9757g("HT", 4, 3, 4, 4, 2);
        m13353l.mo9757g("HU", 0, 1, 0, 0, 2);
        m13353l.mo9757g("ID", 3, 2, 2, 3, 2);
        m13353l.mo9757g("IE", 0, 0, 1, 1, 2);
        m13353l.mo9757g("IL", 1, 0, 2, 3, 2);
        m13353l.mo9757g("IM", 0, 2, 0, 1, 2);
        m13353l.mo9757g("IN", 2, 1, 3, 3, 2);
        m13353l.mo9757g("IO", 4, 2, 2, 4, 2);
        m13353l.mo9757g("IQ", 3, 2, 4, 3, 2);
        m13353l.mo9757g("IR", 4, 2, 3, 4, 2);
        m13353l.mo9757g("IS", 0, 2, 0, 0, 2);
        m13353l.mo9757g("IT", 0, 0, 1, 1, 2);
        m13353l.mo9757g("JE", 2, 2, 0, 2, 2);
        m13353l.mo9757g("JM", 3, 3, 4, 4, 2);
        m13353l.mo9757g("JO", 1, 2, 1, 1, 2);
        m13353l.mo9757g("JP", 0, 2, 0, 1, 3);
        m13353l.mo9757g("KE", 3, 4, 2, 2, 2);
        m13353l.mo9757g("KG", 1, 0, 2, 2, 2);
        m13353l.mo9757g("KH", 2, 0, 4, 3, 2);
        m13353l.mo9757g("KI", 4, 2, 3, 1, 2);
        m13353l.mo9757g("KM", 4, 2, 2, 3, 2);
        m13353l.mo9757g("KN", 1, 2, 2, 2, 2);
        m13353l.mo9757g("KP", 4, 2, 2, 2, 2);
        m13353l.mo9757g("KR", 0, 2, 1, 1, 1);
        m13353l.mo9757g("KW", 2, 3, 1, 1, 1);
        m13353l.mo9757g("KY", 1, 2, 0, 0, 2);
        m13353l.mo9757g("KZ", 1, 2, 2, 3, 2);
        m13353l.mo9757g("LA", 2, 2, 1, 1, 2);
        m13353l.mo9757g("LB", 3, 2, 0, 0, 2);
        m13353l.mo9757g("LC", 1, 1, 0, 0, 2);
        m13353l.mo9757g("LI", 0, 2, 2, 2, 2);
        m13353l.mo9757g("LK", 2, 0, 2, 3, 2);
        m13353l.mo9757g("LR", 3, 4, 3, 2, 2);
        m13353l.mo9757g("LS", 3, 3, 2, 3, 2);
        m13353l.mo9757g("LT", 0, 0, 0, 0, 2);
        m13353l.mo9757g("LU", 0, 0, 0, 0, 2);
        m13353l.mo9757g("LV", 0, 0, 0, 0, 2);
        m13353l.mo9757g("LY", 4, 2, 4, 3, 2);
        m13353l.mo9757g("MA", 2, 1, 2, 1, 2);
        m13353l.mo9757g("MC", 0, 2, 2, 2, 2);
        m13353l.mo9757g("MD", 1, 2, 0, 0, 2);
        m13353l.mo9757g("ME", 1, 2, 1, 2, 2);
        m13353l.mo9757g("MF", 1, 2, 1, 0, 2);
        m13353l.mo9757g("MG", 3, 4, 3, 3, 2);
        m13353l.mo9757g("MH", 4, 2, 2, 4, 2);
        m13353l.mo9757g("MK", 1, 0, 0, 0, 2);
        m13353l.mo9757g("ML", 4, 4, 1, 1, 2);
        m13353l.mo9757g("MM", 2, 3, 2, 2, 2);
        m13353l.mo9757g("MN", 2, 4, 1, 1, 2);
        m13353l.mo9757g("MO", 0, 2, 4, 4, 2);
        m13353l.mo9757g("MP", 0, 2, 2, 2, 2);
        m13353l.mo9757g("MQ", 2, 2, 2, 3, 2);
        m13353l.mo9757g("MR", 3, 0, 4, 2, 2);
        m13353l.mo9757g("MS", 1, 2, 2, 2, 2);
        m13353l.mo9757g("MT", 0, 2, 0, 1, 2);
        m13353l.mo9757g("MU", 3, 1, 2, 3, 2);
        m13353l.mo9757g("MV", 4, 3, 1, 4, 2);
        m13353l.mo9757g("MW", 4, 1, 1, 0, 2);
        m13353l.mo9757g("MX", 2, 4, 3, 3, 2);
        m13353l.mo9757g("MY", 2, 0, 3, 3, 2);
        m13353l.mo9757g("MZ", 3, 3, 2, 3, 2);
        m13353l.mo9757g("NA", 4, 3, 2, 2, 2);
        m13353l.mo9757g("NC", 2, 0, 4, 4, 2);
        m13353l.mo9757g("NE", 4, 4, 4, 4, 2);
        m13353l.mo9757g("NF", 2, 2, 2, 2, 2);
        m13353l.mo9757g("NG", 3, 3, 2, 2, 2);
        m13353l.mo9757g("NI", 3, 1, 4, 4, 2);
        m13353l.mo9757g("NL", 0, 2, 4, 2, 0);
        m13353l.mo9757g("NO", 0, 1, 1, 0, 2);
        m13353l.mo9757g("NP", 2, 0, 4, 3, 2);
        m13353l.mo9757g("NR", 4, 2, 3, 1, 2);
        m13353l.mo9757g("NU", 4, 2, 2, 2, 2);
        m13353l.mo9757g("NZ", 0, 2, 1, 2, 4);
        m13353l.mo9757g("OM", 2, 2, 0, 2, 2);
        m13353l.mo9757g("PA", 1, 3, 3, 4, 2);
        m13353l.mo9757g("PE", 2, 4, 4, 4, 2);
        m13353l.mo9757g("PF", 2, 2, 1, 1, 2);
        m13353l.mo9757g("PG", 4, 3, 3, 2, 2);
        m13353l.mo9757g("PH", 3, 0, 3, 4, 4);
        m13353l.mo9757g("PK", 3, 2, 3, 3, 2);
        m13353l.mo9757g("PL", 1, 0, 2, 2, 2);
        m13353l.mo9757g("PM", 0, 2, 2, 2, 2);
        m13353l.mo9757g("PR", 1, 2, 2, 3, 4);
        m13353l.mo9757g("PS", 3, 3, 2, 2, 2);
        m13353l.mo9757g("PT", 1, 1, 0, 0, 2);
        m13353l.mo9757g("PW", 1, 2, 3, 0, 2);
        m13353l.mo9757g("PY", 2, 0, 3, 3, 2);
        m13353l.mo9757g("QA", 2, 3, 1, 2, 2);
        m13353l.mo9757g("RE", 1, 0, 2, 1, 2);
        m13353l.mo9757g("RO", 1, 1, 1, 2, 2);
        m13353l.mo9757g("RS", 1, 2, 0, 0, 2);
        m13353l.mo9757g("RU", 0, 1, 0, 1, 2);
        m13353l.mo9757g("RW", 4, 3, 3, 4, 2);
        m13353l.mo9757g("SA", 2, 2, 2, 1, 2);
        m13353l.mo9757g("SB", 4, 2, 4, 2, 2);
        m13353l.mo9757g("SC", 4, 2, 0, 1, 2);
        m13353l.mo9757g("SD", 4, 4, 4, 3, 2);
        m13353l.mo9757g("SE", 0, 0, 0, 0, 2);
        m13353l.mo9757g("SG", 0, 0, 3, 3, 4);
        m13353l.mo9757g("SH", 4, 2, 2, 2, 2);
        m13353l.mo9757g("SI", 0, 1, 0, 0, 2);
        m13353l.mo9757g("SJ", 2, 2, 2, 2, 2);
        m13353l.mo9757g("SK", 0, 1, 0, 0, 2);
        m13353l.mo9757g("SL", 4, 3, 3, 1, 2);
        m13353l.mo9757g("SM", 0, 2, 2, 2, 2);
        m13353l.mo9757g("SN", 4, 4, 4, 3, 2);
        m13353l.mo9757g("SO", 3, 4, 4, 4, 2);
        m13353l.mo9757g("SR", 3, 2, 3, 1, 2);
        m13353l.mo9757g("SS", 4, 1, 4, 2, 2);
        m13353l.mo9757g("ST", 2, 2, 1, 2, 2);
        m13353l.mo9757g("SV", 2, 1, 4, 4, 2);
        m13353l.mo9757g("SX", 2, 2, 1, 0, 2);
        m13353l.mo9757g("SY", 4, 3, 2, 2, 2);
        m13353l.mo9757g("SZ", 3, 4, 3, 4, 2);
        m13353l.mo9757g("TC", 1, 2, 1, 0, 2);
        m13353l.mo9757g("TD", 4, 4, 4, 4, 2);
        m13353l.mo9757g("TG", 3, 2, 1, 0, 2);
        m13353l.mo9757g("TH", 1, 3, 4, 3, 0);
        m13353l.mo9757g("TJ", 4, 4, 4, 4, 2);
        m13353l.mo9757g("TL", 4, 1, 4, 4, 2);
        m13353l.mo9757g("TM", 4, 2, 1, 2, 2);
        m13353l.mo9757g("TN", 2, 1, 1, 1, 2);
        m13353l.mo9757g("TO", 3, 3, 4, 2, 2);
        m13353l.mo9757g("TR", 1, 2, 1, 1, 2);
        m13353l.mo9757g("TT", 1, 3, 1, 3, 2);
        m13353l.mo9757g("TV", 3, 2, 2, 4, 2);
        m13353l.mo9757g("TW", 0, 0, 0, 0, 1);
        m13353l.mo9757g("TZ", 3, 3, 3, 2, 2);
        m13353l.mo9757g("UA", 0, 3, 0, 0, 2);
        m13353l.mo9757g("UG", 3, 2, 2, 3, 2);
        m13353l.mo9757g("US", 0, 1, 3, 3, 3);
        m13353l.mo9757g("UY", 2, 1, 1, 1, 2);
        m13353l.mo9757g("UZ", 2, 0, 3, 2, 2);
        m13353l.mo9757g("VC", 2, 2, 2, 2, 2);
        m13353l.mo9757g("VE", 4, 4, 4, 4, 2);
        m13353l.mo9757g("VG", 2, 2, 1, 2, 2);
        m13353l.mo9757g("VI", 1, 2, 2, 4, 2);
        m13353l.mo9757g("VN", 0, 1, 4, 4, 2);
        m13353l.mo9757g("VU", 4, 1, 3, 1, 2);
        m13353l.mo9757g("WS", 3, 1, 4, 2, 2);
        m13353l.mo9757g("XK", 1, 1, 1, 0, 2);
        m13353l.mo9757g("YE", 4, 4, 4, 4, 2);
        m13353l.mo9757g("YT", 3, 2, 1, 3, 2);
        m13353l.mo9757g("ZA", 2, 3, 2, 2, 2);
        m13353l.mo9757g("ZM", 3, 2, 2, 3, 2);
        m13353l.mo9757g("ZW", 3, 3, 3, 3, 2);
        return m13353l.mo9755e();
    }

    /* renamed from: k */
    private long m19772k(int i) {
        Long l = this.f17565i.get(Integer.valueOf(i));
        if (l == null) {
            l = this.f17565i.get(0);
        }
        if (l == null) {
            l = 1000000L;
        }
        return l.longValue();
    }

    /* renamed from: l */
    public static synchronized C4562t m19773l(Context context) {
        C4562t c4562t;
        synchronized (C4562t.class) {
            if (f17563g == null) {
                f17563g = new C4564b(context).mo15880a();
            }
            c4562t = f17563g;
        }
        return c4562t;
    }

    /* renamed from: m */
    private static boolean m19774m(C4558r c4558r, boolean z) {
        return z && !c4558r.mo15862d(8);
    }

    /* renamed from: n */
    private void m19775n(int i, long j, long j2) {
        if (i == 0 && j == 0 && j2 == this.f17576t) {
            return;
        }
        this.f17576t = j2;
        this.f17566j.mo15746b(i, j, j2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public synchronized void m19776o() {
        int m11938W;
        if (this.f17577u) {
            m11938W = this.f17578v;
        } else {
            Context context = this.f17564h;
            m11938W = context == null ? 0 : C2458p0.m11938W(context);
        }
        if (this.f17572p == m11938W) {
            return;
        }
        this.f17572p = m11938W;
        if (m11938W != 1 && m11938W != 0 && m11938W != 8) {
            this.f17575s = m19772k(m11938W);
            long mo8925c = this.f17568l.mo8925c();
            m19775n(this.f17569m > 0 ? (int) (mo8925c - this.f17570n) : 0, this.f17571o, this.f17575s);
            this.f17570n = mo8925c;
            this.f17571o = 0L;
            this.f17574r = 0L;
            this.f17573q = 0L;
            this.f17567k.mo8922g();
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4517l0
    /* renamed from: a */
    public synchronized void mo15761a(AbstractC4554o abstractC4554o, C4558r c4558r, boolean z) {
        if (!m19774m(c4558r, z)) {
            return;
        }
        C2427f.m11767f(this.f17569m > 0);
        long mo8925c = this.f17568l.mo8925c();
        int i = (int) (mo8925c - this.f17570n);
        this.f17573q += i;
        long j = this.f17574r;
        long j2 = this.f17571o;
        this.f17574r = j + j2;
        if (i > 0) {
            this.f17567k.mo8920a((int) Math.sqrt(j2), (((float) j2) * 8000.0f) / i);
            if (this.f17573q >= 2000 || this.f17574r >= 524288) {
                this.f17575s = this.f17567k.mo8921d(0.5f);
            }
            m19775n(i, this.f17571o, this.f17575s);
            this.f17570n = mo8925c;
            this.f17571o = 0L;
        }
        this.f17569m--;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4517l0
    /* renamed from: b */
    public synchronized void mo15762b(AbstractC4554o abstractC4554o, C4558r c4558r, boolean z) {
        if (!m19774m(c4558r, z)) {
            return;
        }
        if (this.f17569m == 0) {
            this.f17570n = this.f17568l.mo8925c();
        }
        this.f17569m++;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4503h
    /* renamed from: c */
    public AbstractC4517l0 mo15741c() {
        return this;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4503h
    /* renamed from: d */
    public void mo15742d(AbstractC4503h.AbstractC4504a abstractC4504a) {
        this.f17566j.mo15747d(abstractC4504a);
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4503h
    /* renamed from: e */
    public synchronized long mo15743e() {
        return this.f17575s;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4517l0
    /* renamed from: f */
    public synchronized void mo15763f(AbstractC4554o abstractC4554o, C4558r c4558r, boolean z, int i) {
        if (!m19774m(c4558r, z)) {
            return;
        }
        this.f17571o += i;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4503h
    /* renamed from: g */
    public void mo15744g(Handler handler, AbstractC4503h.AbstractC4504a abstractC4504a) {
        C2427f.m11766e(handler);
        C2427f.m11766e(abstractC4504a);
        this.f17566j.mo15745a(handler, abstractC4504a);
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4517l0
    /* renamed from: h */
    public void mo15764h(AbstractC4554o abstractC4554o, C4558r c4558r, boolean z) {
    }
}

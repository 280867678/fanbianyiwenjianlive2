package com.google.android.exoplayer2.upstream;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import com.google.android.exoplayer2.upstream.AbstractC4598h;
import com.google.android.exoplayer2.upstream.C4657t;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import p063c.p120j.p121a.p122a.p167p2.AbstractC2476h;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2473g0;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;
import p063c.p120j.p184b.p186b.AbstractC2758q;
import p063c.p120j.p184b.p186b.AbstractC2766s;
import p063c.p120j.p184b.p186b.C2763r;

/* renamed from: com.google.android.exoplayer2.upstream.t */
/* loaded from: classes.dex */
public final class C4657t implements AbstractC4598h, AbstractC4612l0 {

    /* renamed from: a */
    public static final C2763r<String, Integer> f17743a = m11900j();

    /* renamed from: b */
    public static final AbstractC2758q<Long> f17744b = AbstractC2758q.m17203s(6100000L, 3800000L, 2100000L, 1300000L, 590000L);

    /* renamed from: c */
    public static final AbstractC2758q<Long> f17745c = AbstractC2758q.m17203s(218000L, 159000L, 145000L, 130000L, 112000L);

    /* renamed from: d */
    public static final AbstractC2758q<Long> f17746d = AbstractC2758q.m17203s(2200000L, 1300000L, 930000L, 730000L, 530000L);

    /* renamed from: e */
    public static final AbstractC2758q<Long> f17747e = AbstractC2758q.m17203s(4800000L, 2700000L, 1800000L, 1200000L, 630000L);

    /* renamed from: f */
    public static final AbstractC2758q<Long> f17748f = AbstractC2758q.m17203s(12000000L, 8800000L, 5900000L, 3500000L, 1800000L);

    /* renamed from: g */
    private static C4657t f17749g;

    /* renamed from: h */
    private final Context f17750h;

    /* renamed from: i */
    private final AbstractC2766s<Integer, Long> f17751i;

    /* renamed from: j */
    private final AbstractC4598h.AbstractC4599a.C4600a f17752j;

    /* renamed from: k */
    private final C2473g0 f17753k;

    /* renamed from: l */
    private final AbstractC2476h f17754l;

    /* renamed from: m */
    private int f17755m;

    /* renamed from: n */
    private long f17756n;

    /* renamed from: o */
    private long f17757o;

    /* renamed from: p */
    private int f17758p;

    /* renamed from: q */
    private long f17759q;

    /* renamed from: r */
    private long f17760r;

    /* renamed from: s */
    private long f17761s;

    /* renamed from: t */
    private long f17762t;

    /* renamed from: u */
    private boolean f17763u;

    /* renamed from: v */
    private int f17764v;

    /* renamed from: com.google.android.exoplayer2.upstream.t$b */
    /* loaded from: classes.dex */
    public static final class C4659b {

        /* renamed from: a */
        private final Context f17765a;

        /* renamed from: b */
        private Map<Integer, Long> f17766b;

        /* renamed from: c */
        private int f17767c;

        /* renamed from: d */
        private AbstractC2476h f17768d;

        /* renamed from: e */
        private boolean f17769e;

        public C4659b(Context context) {
            this.f17765a = context == null ? null : context.getApplicationContext();
            this.f17766b = m11892c(C2500p0.m18440L(context));
            this.f17767c = GSYVideoView.CHANGE_DELAY_TIME;
            this.f17768d = AbstractC2476h.f10460a;
            this.f17769e = true;
        }

        /* renamed from: b */
        private static AbstractC2758q<Integer> m11893b(String str) {
            AbstractC2758q<Integer> m17191n = C4657t.f17743a.m17191n(str);
            return m17191n.isEmpty() ? AbstractC2758q.m17203s(2, 2, 2, 2, 2) : m17191n;
        }

        /* renamed from: c */
        private static Map<Integer, Long> m11892c(String str) {
            AbstractC2758q<Integer> m11893b = m11893b(str);
            HashMap hashMap = new HashMap(6);
            hashMap.put(0, 1000000L);
            AbstractC2758q<Long> abstractC2758q = C4657t.f17744b;
            hashMap.put(2, abstractC2758q.get(m11893b.get(0).intValue()));
            hashMap.put(3, C4657t.f17745c.get(m11893b.get(1).intValue()));
            hashMap.put(4, C4657t.f17746d.get(m11893b.get(2).intValue()));
            hashMap.put(5, C4657t.f17747e.get(m11893b.get(3).intValue()));
            hashMap.put(9, C4657t.f17748f.get(m11893b.get(4).intValue()));
            hashMap.put(7, abstractC2758q.get(m11893b.get(0).intValue()));
            return hashMap;
        }

        /* renamed from: a */
        public C4657t m11894a() {
            return new C4657t(this.f17765a, this.f17766b, this.f17767c, this.f17768d, this.f17769e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.upstream.t$c */
    /* loaded from: classes.dex */
    public static class C4660c extends BroadcastReceiver {

        /* renamed from: a */
        private static C4660c f17770a;

        /* renamed from: b */
        private final Handler f17771b = new Handler(Looper.getMainLooper());

        /* renamed from: c */
        private final ArrayList<WeakReference<C4657t>> f17772c = new ArrayList<>();

        private C4660c() {
        }

        /* renamed from: a */
        public static synchronized C4660c m11891a(Context context) {
            C4660c c4660c;
            synchronized (C4660c.class) {
                if (f17770a == null) {
                    f17770a = new C4660c();
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                    context.registerReceiver(f17770a, intentFilter);
                }
                c4660c = f17770a;
            }
            return c4660c;
        }

        /* renamed from: e */
        private void m11887e() {
            for (int size = this.f17772c.size() - 1; size >= 0; size--) {
                if (this.f17772c.get(size).get() == null) {
                    this.f17772c.remove(size);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: f */
        public void m11889c(C4657t c4657t) {
            c4657t.m11895o();
        }

        /* renamed from: d */
        public synchronized void m11888d(final C4657t c4657t) {
            m11887e();
            this.f17772c.add(new WeakReference<>(c4657t));
            this.f17771b.post(new Runnable() { // from class: com.google.android.exoplayer2.upstream.b
                @Override // java.lang.Runnable
                public final void run() {
                    C4657t.C4660c.this.m11889c(c4657t);
                }
            });
        }

        @Override // android.content.BroadcastReceiver
        public synchronized void onReceive(Context context, Intent intent) {
            if (isInitialStickyBroadcast()) {
                return;
            }
            m11887e();
            for (int i = 0; i < this.f17772c.size(); i++) {
                C4657t c4657t = this.f17772c.get(i).get();
                if (c4657t != null) {
                    m11890b(c4657t);
                }
            }
        }
    }

    @Deprecated
    public C4657t() {
        this(null, AbstractC2766s.m17176j(), GSYVideoView.CHANGE_DELAY_TIME, AbstractC2476h.f10460a, false);
    }

    private C4657t(Context context, Map<Integer, Long> map, int i, AbstractC2476h abstractC2476h, boolean z) {
        this.f17750h = context == null ? null : context.getApplicationContext();
        this.f17751i = AbstractC2766s.m17183c(map);
        this.f17752j = new AbstractC4598h.AbstractC4599a.C4600a();
        this.f17753k = new C2473g0(i);
        this.f17754l = abstractC2476h;
        int m18418W = context == null ? 0 : C2500p0.m18418W(context);
        this.f17758p = m18418W;
        this.f17761s = m11899k(m18418W);
        if (context == null || !z) {
            return;
        }
        C4660c.m11891a(context).m11888d(this);
    }

    /* renamed from: j */
    private static C2763r<String, Integer> m11900j() {
        C2763r.C2764a m17193l = C2763r.m17193l();
        m17193l.m17187g("AD", 1, 2, 0, 0, 2);
        m17193l.m17187g("AE", 1, 4, 4, 4, 1);
        m17193l.m17187g("AF", 4, 4, 3, 4, 2);
        m17193l.m17187g("AG", 2, 2, 1, 1, 2);
        m17193l.m17187g("AI", 1, 2, 2, 2, 2);
        m17193l.m17187g("AL", 1, 1, 0, 1, 2);
        m17193l.m17187g("AM", 2, 2, 1, 2, 2);
        m17193l.m17187g("AO", 3, 4, 4, 2, 2);
        m17193l.m17187g("AR", 2, 4, 2, 2, 2);
        m17193l.m17187g("AS", 2, 2, 4, 3, 2);
        m17193l.m17187g("AT", 0, 3, 0, 0, 2);
        m17193l.m17187g("AU", 0, 2, 0, 1, 1);
        m17193l.m17187g("AW", 1, 2, 0, 4, 2);
        m17193l.m17187g("AX", 0, 2, 2, 2, 2);
        m17193l.m17187g("AZ", 3, 3, 3, 4, 2);
        m17193l.m17187g("BA", 1, 1, 0, 1, 2);
        m17193l.m17187g("BB", 0, 2, 0, 0, 2);
        m17193l.m17187g("BD", 2, 0, 3, 3, 2);
        m17193l.m17187g("BE", 0, 1, 2, 3, 2);
        m17193l.m17187g("BF", 4, 4, 4, 2, 2);
        m17193l.m17187g("BG", 0, 1, 0, 0, 2);
        m17193l.m17187g("BH", 1, 0, 2, 4, 2);
        m17193l.m17187g("BI", 4, 4, 4, 4, 2);
        m17193l.m17187g("BJ", 4, 4, 3, 4, 2);
        m17193l.m17187g("BL", 1, 2, 2, 2, 2);
        m17193l.m17187g("BM", 1, 2, 0, 0, 2);
        m17193l.m17187g("BN", 4, 0, 1, 1, 2);
        m17193l.m17187g("BO", 2, 3, 3, 2, 2);
        m17193l.m17187g("BQ", 1, 2, 1, 2, 2);
        m17193l.m17187g("BR", 2, 4, 2, 1, 2);
        m17193l.m17187g("BS", 3, 2, 2, 3, 2);
        m17193l.m17187g("BT", 3, 0, 3, 2, 2);
        m17193l.m17187g("BW", 3, 4, 2, 2, 2);
        m17193l.m17187g("BY", 1, 0, 2, 1, 2);
        m17193l.m17187g("BZ", 2, 2, 2, 1, 2);
        m17193l.m17187g("CA", 0, 3, 1, 2, 3);
        m17193l.m17187g("CD", 4, 3, 2, 2, 2);
        m17193l.m17187g("CF", 4, 2, 2, 2, 2);
        m17193l.m17187g("CG", 3, 4, 1, 1, 2);
        m17193l.m17187g("CH", 0, 1, 0, 0, 0);
        m17193l.m17187g("CI", 3, 3, 3, 3, 2);
        m17193l.m17187g("CK", 3, 2, 1, 0, 2);
        m17193l.m17187g("CL", 1, 1, 2, 3, 2);
        m17193l.m17187g("CM", 3, 4, 3, 2, 2);
        m17193l.m17187g("CN", 2, 2, 2, 1, 3);
        m17193l.m17187g("CO", 2, 4, 3, 2, 2);
        m17193l.m17187g("CR", 2, 3, 4, 4, 2);
        m17193l.m17187g("CU", 4, 4, 2, 1, 2);
        m17193l.m17187g("CV", 2, 3, 3, 3, 2);
        m17193l.m17187g("CW", 1, 2, 0, 0, 2);
        m17193l.m17187g("CY", 1, 2, 0, 0, 2);
        m17193l.m17187g("CZ", 0, 1, 0, 0, 2);
        m17193l.m17187g("DE", 0, 1, 1, 2, 0);
        m17193l.m17187g("DJ", 4, 1, 4, 4, 2);
        m17193l.m17187g("DK", 0, 0, 1, 0, 2);
        m17193l.m17187g("DM", 1, 2, 2, 2, 2);
        m17193l.m17187g("DO", 3, 4, 4, 4, 2);
        m17193l.m17187g("DZ", 3, 2, 4, 4, 2);
        m17193l.m17187g("EC", 2, 4, 3, 2, 2);
        m17193l.m17187g("EE", 0, 0, 0, 0, 2);
        m17193l.m17187g("EG", 3, 4, 2, 1, 2);
        m17193l.m17187g("EH", 2, 2, 2, 2, 2);
        m17193l.m17187g("ER", 4, 2, 2, 2, 2);
        m17193l.m17187g("ES", 0, 1, 2, 1, 2);
        m17193l.m17187g("ET", 4, 4, 4, 1, 2);
        m17193l.m17187g("FI", 0, 0, 1, 0, 0);
        m17193l.m17187g("FJ", 3, 0, 3, 3, 2);
        m17193l.m17187g("FK", 2, 2, 2, 2, 2);
        m17193l.m17187g("FM", 4, 2, 4, 3, 2);
        m17193l.m17187g("FO", 0, 2, 0, 0, 2);
        m17193l.m17187g("FR", 1, 0, 2, 1, 2);
        m17193l.m17187g("GA", 3, 3, 1, 0, 2);
        m17193l.m17187g("GB", 0, 0, 1, 2, 2);
        m17193l.m17187g("GD", 1, 2, 2, 2, 2);
        m17193l.m17187g("GE", 1, 0, 1, 3, 2);
        m17193l.m17187g("GF", 2, 2, 2, 4, 2);
        m17193l.m17187g("GG", 0, 2, 0, 0, 2);
        m17193l.m17187g("GH", 3, 2, 3, 2, 2);
        m17193l.m17187g("GI", 0, 2, 0, 0, 2);
        m17193l.m17187g("GL", 1, 2, 2, 1, 2);
        m17193l.m17187g("GM", 4, 3, 2, 4, 2);
        m17193l.m17187g("GN", 4, 3, 4, 2, 2);
        m17193l.m17187g("GP", 2, 2, 3, 4, 2);
        m17193l.m17187g("GQ", 4, 2, 3, 4, 2);
        m17193l.m17187g("GR", 1, 1, 0, 1, 2);
        m17193l.m17187g("GT", 3, 2, 3, 2, 2);
        m17193l.m17187g("GU", 1, 2, 4, 4, 2);
        m17193l.m17187g("GW", 3, 4, 4, 3, 2);
        m17193l.m17187g("GY", 3, 3, 1, 0, 2);
        m17193l.m17187g("HK", 0, 2, 3, 4, 2);
        m17193l.m17187g("HN", 3, 0, 3, 3, 2);
        m17193l.m17187g("HR", 1, 1, 0, 1, 2);
        m17193l.m17187g("HT", 4, 3, 4, 4, 2);
        m17193l.m17187g("HU", 0, 1, 0, 0, 2);
        m17193l.m17187g("ID", 3, 2, 2, 3, 2);
        m17193l.m17187g("IE", 0, 0, 1, 1, 2);
        m17193l.m17187g("IL", 1, 0, 2, 3, 2);
        m17193l.m17187g("IM", 0, 2, 0, 1, 2);
        m17193l.m17187g("IN", 2, 1, 3, 3, 2);
        m17193l.m17187g("IO", 4, 2, 2, 4, 2);
        m17193l.m17187g("IQ", 3, 2, 4, 3, 2);
        m17193l.m17187g("IR", 4, 2, 3, 4, 2);
        m17193l.m17187g("IS", 0, 2, 0, 0, 2);
        m17193l.m17187g("IT", 0, 0, 1, 1, 2);
        m17193l.m17187g("JE", 2, 2, 0, 2, 2);
        m17193l.m17187g("JM", 3, 3, 4, 4, 2);
        m17193l.m17187g("JO", 1, 2, 1, 1, 2);
        m17193l.m17187g("JP", 0, 2, 0, 1, 3);
        m17193l.m17187g("KE", 3, 4, 2, 2, 2);
        m17193l.m17187g("KG", 1, 0, 2, 2, 2);
        m17193l.m17187g("KH", 2, 0, 4, 3, 2);
        m17193l.m17187g("KI", 4, 2, 3, 1, 2);
        m17193l.m17187g("KM", 4, 2, 2, 3, 2);
        m17193l.m17187g("KN", 1, 2, 2, 2, 2);
        m17193l.m17187g("KP", 4, 2, 2, 2, 2);
        m17193l.m17187g("KR", 0, 2, 1, 1, 1);
        m17193l.m17187g("KW", 2, 3, 1, 1, 1);
        m17193l.m17187g("KY", 1, 2, 0, 0, 2);
        m17193l.m17187g("KZ", 1, 2, 2, 3, 2);
        m17193l.m17187g("LA", 2, 2, 1, 1, 2);
        m17193l.m17187g("LB", 3, 2, 0, 0, 2);
        m17193l.m17187g("LC", 1, 1, 0, 0, 2);
        m17193l.m17187g("LI", 0, 2, 2, 2, 2);
        m17193l.m17187g("LK", 2, 0, 2, 3, 2);
        m17193l.m17187g("LR", 3, 4, 3, 2, 2);
        m17193l.m17187g("LS", 3, 3, 2, 3, 2);
        m17193l.m17187g("LT", 0, 0, 0, 0, 2);
        m17193l.m17187g("LU", 0, 0, 0, 0, 2);
        m17193l.m17187g("LV", 0, 0, 0, 0, 2);
        m17193l.m17187g("LY", 4, 2, 4, 3, 2);
        m17193l.m17187g("MA", 2, 1, 2, 1, 2);
        m17193l.m17187g("MC", 0, 2, 2, 2, 2);
        m17193l.m17187g("MD", 1, 2, 0, 0, 2);
        m17193l.m17187g("ME", 1, 2, 1, 2, 2);
        m17193l.m17187g("MF", 1, 2, 1, 0, 2);
        m17193l.m17187g("MG", 3, 4, 3, 3, 2);
        m17193l.m17187g("MH", 4, 2, 2, 4, 2);
        m17193l.m17187g("MK", 1, 0, 0, 0, 2);
        m17193l.m17187g("ML", 4, 4, 1, 1, 2);
        m17193l.m17187g("MM", 2, 3, 2, 2, 2);
        m17193l.m17187g("MN", 2, 4, 1, 1, 2);
        m17193l.m17187g("MO", 0, 2, 4, 4, 2);
        m17193l.m17187g("MP", 0, 2, 2, 2, 2);
        m17193l.m17187g("MQ", 2, 2, 2, 3, 2);
        m17193l.m17187g("MR", 3, 0, 4, 2, 2);
        m17193l.m17187g("MS", 1, 2, 2, 2, 2);
        m17193l.m17187g("MT", 0, 2, 0, 1, 2);
        m17193l.m17187g("MU", 3, 1, 2, 3, 2);
        m17193l.m17187g("MV", 4, 3, 1, 4, 2);
        m17193l.m17187g("MW", 4, 1, 1, 0, 2);
        m17193l.m17187g("MX", 2, 4, 3, 3, 2);
        m17193l.m17187g("MY", 2, 0, 3, 3, 2);
        m17193l.m17187g("MZ", 3, 3, 2, 3, 2);
        m17193l.m17187g("NA", 4, 3, 2, 2, 2);
        m17193l.m17187g("NC", 2, 0, 4, 4, 2);
        m17193l.m17187g("NE", 4, 4, 4, 4, 2);
        m17193l.m17187g("NF", 2, 2, 2, 2, 2);
        m17193l.m17187g("NG", 3, 3, 2, 2, 2);
        m17193l.m17187g("NI", 3, 1, 4, 4, 2);
        m17193l.m17187g("NL", 0, 2, 4, 2, 0);
        m17193l.m17187g("NO", 0, 1, 1, 0, 2);
        m17193l.m17187g("NP", 2, 0, 4, 3, 2);
        m17193l.m17187g("NR", 4, 2, 3, 1, 2);
        m17193l.m17187g("NU", 4, 2, 2, 2, 2);
        m17193l.m17187g("NZ", 0, 2, 1, 2, 4);
        m17193l.m17187g("OM", 2, 2, 0, 2, 2);
        m17193l.m17187g("PA", 1, 3, 3, 4, 2);
        m17193l.m17187g("PE", 2, 4, 4, 4, 2);
        m17193l.m17187g("PF", 2, 2, 1, 1, 2);
        m17193l.m17187g("PG", 4, 3, 3, 2, 2);
        m17193l.m17187g("PH", 3, 0, 3, 4, 4);
        m17193l.m17187g("PK", 3, 2, 3, 3, 2);
        m17193l.m17187g("PL", 1, 0, 2, 2, 2);
        m17193l.m17187g("PM", 0, 2, 2, 2, 2);
        m17193l.m17187g("PR", 1, 2, 2, 3, 4);
        m17193l.m17187g("PS", 3, 3, 2, 2, 2);
        m17193l.m17187g("PT", 1, 1, 0, 0, 2);
        m17193l.m17187g("PW", 1, 2, 3, 0, 2);
        m17193l.m17187g("PY", 2, 0, 3, 3, 2);
        m17193l.m17187g("QA", 2, 3, 1, 2, 2);
        m17193l.m17187g("RE", 1, 0, 2, 1, 2);
        m17193l.m17187g("RO", 1, 1, 1, 2, 2);
        m17193l.m17187g("RS", 1, 2, 0, 0, 2);
        m17193l.m17187g("RU", 0, 1, 0, 1, 2);
        m17193l.m17187g("RW", 4, 3, 3, 4, 2);
        m17193l.m17187g("SA", 2, 2, 2, 1, 2);
        m17193l.m17187g("SB", 4, 2, 4, 2, 2);
        m17193l.m17187g("SC", 4, 2, 0, 1, 2);
        m17193l.m17187g("SD", 4, 4, 4, 3, 2);
        m17193l.m17187g("SE", 0, 0, 0, 0, 2);
        m17193l.m17187g("SG", 0, 0, 3, 3, 4);
        m17193l.m17187g("SH", 4, 2, 2, 2, 2);
        m17193l.m17187g("SI", 0, 1, 0, 0, 2);
        m17193l.m17187g("SJ", 2, 2, 2, 2, 2);
        m17193l.m17187g("SK", 0, 1, 0, 0, 2);
        m17193l.m17187g("SL", 4, 3, 3, 1, 2);
        m17193l.m17187g("SM", 0, 2, 2, 2, 2);
        m17193l.m17187g("SN", 4, 4, 4, 3, 2);
        m17193l.m17187g("SO", 3, 4, 4, 4, 2);
        m17193l.m17187g("SR", 3, 2, 3, 1, 2);
        m17193l.m17187g("SS", 4, 1, 4, 2, 2);
        m17193l.m17187g("ST", 2, 2, 1, 2, 2);
        m17193l.m17187g("SV", 2, 1, 4, 4, 2);
        m17193l.m17187g("SX", 2, 2, 1, 0, 2);
        m17193l.m17187g("SY", 4, 3, 2, 2, 2);
        m17193l.m17187g("SZ", 3, 4, 3, 4, 2);
        m17193l.m17187g("TC", 1, 2, 1, 0, 2);
        m17193l.m17187g("TD", 4, 4, 4, 4, 2);
        m17193l.m17187g("TG", 3, 2, 1, 0, 2);
        m17193l.m17187g("TH", 1, 3, 4, 3, 0);
        m17193l.m17187g("TJ", 4, 4, 4, 4, 2);
        m17193l.m17187g("TL", 4, 1, 4, 4, 2);
        m17193l.m17187g("TM", 4, 2, 1, 2, 2);
        m17193l.m17187g("TN", 2, 1, 1, 1, 2);
        m17193l.m17187g("TO", 3, 3, 4, 2, 2);
        m17193l.m17187g("TR", 1, 2, 1, 1, 2);
        m17193l.m17187g("TT", 1, 3, 1, 3, 2);
        m17193l.m17187g("TV", 3, 2, 2, 4, 2);
        m17193l.m17187g("TW", 0, 0, 0, 0, 1);
        m17193l.m17187g("TZ", 3, 3, 3, 2, 2);
        m17193l.m17187g("UA", 0, 3, 0, 0, 2);
        m17193l.m17187g("UG", 3, 2, 2, 3, 2);
        m17193l.m17187g("US", 0, 1, 3, 3, 3);
        m17193l.m17187g("UY", 2, 1, 1, 1, 2);
        m17193l.m17187g("UZ", 2, 0, 3, 2, 2);
        m17193l.m17187g("VC", 2, 2, 2, 2, 2);
        m17193l.m17187g("VE", 4, 4, 4, 4, 2);
        m17193l.m17187g("VG", 2, 2, 1, 2, 2);
        m17193l.m17187g("VI", 1, 2, 2, 4, 2);
        m17193l.m17187g("VN", 0, 1, 4, 4, 2);
        m17193l.m17187g("VU", 4, 1, 3, 1, 2);
        m17193l.m17187g("WS", 3, 1, 4, 2, 2);
        m17193l.m17187g("XK", 1, 1, 1, 0, 2);
        m17193l.m17187g("YE", 4, 4, 4, 4, 2);
        m17193l.m17187g("YT", 3, 2, 1, 3, 2);
        m17193l.m17187g("ZA", 2, 3, 2, 2, 2);
        m17193l.m17187g("ZM", 3, 2, 2, 3, 2);
        m17193l.m17187g("ZW", 3, 3, 3, 3, 2);
        return m17193l.m17189e();
    }

    /* renamed from: k */
    private long m11899k(int i) {
        Long l = this.f17751i.get(Integer.valueOf(i));
        if (l == null) {
            l = this.f17751i.get(0);
        }
        if (l == null) {
            l = 1000000L;
        }
        return l.longValue();
    }

    /* renamed from: l */
    public static synchronized C4657t m11898l(Context context) {
        C4657t c4657t;
        synchronized (C4657t.class) {
            if (f17749g == null) {
                f17749g = new C4659b(context).m11894a();
            }
            c4657t = f17749g;
        }
        return c4657t;
    }

    /* renamed from: m */
    private static boolean m11897m(C4653r c4653r, boolean z) {
        return z && !c4653r.m11931d(8);
    }

    /* renamed from: n */
    private void m11896n(int i, long j, long j2) {
        if (i == 0 && j == 0 && j2 == this.f17762t) {
            return;
        }
        this.f17762t = j2;
        this.f17752j.m12116b(i, j, j2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public synchronized void m11895o() {
        int m18418W;
        if (this.f17763u) {
            m18418W = this.f17764v;
        } else {
            Context context = this.f17750h;
            m18418W = context == null ? 0 : C2500p0.m18418W(context);
        }
        if (this.f17758p == m18418W) {
            return;
        }
        this.f17758p = m18418W;
        if (m18418W != 1 && m18418W != 0 && m18418W != 8) {
            this.f17761s = m11899k(m18418W);
            long mo18516c = this.f17754l.mo18516c();
            m11896n(this.f17755m > 0 ? (int) (mo18516c - this.f17756n) : 0, this.f17757o, this.f17761s);
            this.f17756n = mo18516c;
            this.f17757o = 0L;
            this.f17760r = 0L;
            this.f17759q = 0L;
            this.f17753k.m18549g();
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4612l0
    /* renamed from: a */
    public synchronized void mo11909a(AbstractC4649o abstractC4649o, C4653r c4653r, boolean z) {
        if (!m11897m(c4653r, z)) {
            return;
        }
        C2469f.m18566f(this.f17755m > 0);
        long mo18516c = this.f17754l.mo18516c();
        int i = (int) (mo18516c - this.f17756n);
        this.f17759q += i;
        long j = this.f17760r;
        long j2 = this.f17757o;
        this.f17760r = j + j2;
        if (i > 0) {
            this.f17753k.m18555a((int) Math.sqrt(j2), (((float) j2) * 8000.0f) / i);
            if (this.f17759q >= 2000 || this.f17760r >= 524288) {
                this.f17761s = this.f17753k.m18552d(0.5f);
            }
            m11896n(i, this.f17757o, this.f17761s);
            this.f17756n = mo18516c;
            this.f17757o = 0L;
        }
        this.f17755m--;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4612l0
    /* renamed from: b */
    public synchronized void mo11908b(AbstractC4649o abstractC4649o, C4653r c4653r, boolean z) {
        if (!m11897m(c4653r, z)) {
            return;
        }
        if (this.f17755m == 0) {
            this.f17756n = this.f17754l.mo18516c();
        }
        this.f17755m++;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4598h
    /* renamed from: c */
    public AbstractC4612l0 mo11907c() {
        return this;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4598h
    /* renamed from: d */
    public void mo11906d(AbstractC4598h.AbstractC4599a abstractC4599a) {
        this.f17752j.m12114d(abstractC4599a);
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4598h
    /* renamed from: e */
    public synchronized long mo11905e() {
        return this.f17761s;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4612l0
    /* renamed from: f */
    public synchronized void mo11904f(AbstractC4649o abstractC4649o, C4653r c4653r, boolean z, int i) {
        if (!m11897m(c4653r, z)) {
            return;
        }
        this.f17757o += i;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4598h
    /* renamed from: g */
    public void mo11903g(Handler handler, AbstractC4598h.AbstractC4599a abstractC4599a) {
        C2469f.m18567e(handler);
        C2469f.m18567e(abstractC4599a);
        this.f17752j.m12117a(handler, abstractC4599a);
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4612l0
    /* renamed from: h */
    public void mo11902h(AbstractC4649o abstractC4649o, C4653r c4653r, boolean z) {
    }
}

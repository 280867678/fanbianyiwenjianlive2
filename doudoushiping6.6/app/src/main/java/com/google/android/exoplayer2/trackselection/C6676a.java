package com.google.android.exoplayer2.trackselection;

import android.support.annotation.AbstractC0209ag;
import com.google.android.exoplayer2.C6011c;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.p204a.AbstractC6371l;
import com.google.android.exoplayer2.trackselection.AbstractC6687f;
import com.google.android.exoplayer2.upstream.AbstractC6751c;
import com.google.android.exoplayer2.util.AbstractC6817c;
import com.google.android.exoplayer2.util.C6812ad;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.trackselection.a */
/* loaded from: classes4.dex */
public class C6676a extends AbstractC6678b {

    /* renamed from: a */
    public static final int f21788a = 10000;

    /* renamed from: b */
    public static final int f21789b = 25000;

    /* renamed from: c */
    public static final int f21790c = 25000;

    /* renamed from: d */
    public static final float f21791d = 0.75f;

    /* renamed from: e */
    public static final float f21792e = 0.75f;

    /* renamed from: f */
    public static final long f21793f = 2000;

    /* renamed from: j */
    private final AbstractC6751c f21794j;

    /* renamed from: k */
    private final long f21795k;

    /* renamed from: l */
    private final long f21796l;

    /* renamed from: m */
    private final long f21797m;

    /* renamed from: n */
    private final float f21798n;

    /* renamed from: o */
    private final float f21799o;

    /* renamed from: p */
    private final long f21800p;

    /* renamed from: q */
    private final AbstractC6817c f21801q;

    /* renamed from: r */
    private float f21802r;

    /* renamed from: s */
    private int f21803s;

    /* renamed from: t */
    private int f21804t;

    /* renamed from: u */
    private long f21805u;

    @Override // com.google.android.exoplayer2.trackselection.AbstractC6687f
    @AbstractC0209ag
    /* renamed from: c */
    public Object mo48330c() {
        return null;
    }

    /* renamed from: com.google.android.exoplayer2.trackselection.a$a */
    /* loaded from: classes4.dex */
    public static final class C6677a implements AbstractC6687f.AbstractC6688a {

        /* renamed from: a */
        private final AbstractC6751c f21806a;

        /* renamed from: b */
        private final int f21807b;

        /* renamed from: c */
        private final int f21808c;

        /* renamed from: d */
        private final int f21809d;

        /* renamed from: e */
        private final float f21810e;

        /* renamed from: f */
        private final float f21811f;

        /* renamed from: g */
        private final long f21812g;

        /* renamed from: h */
        private final AbstractC6817c f21813h;

        public C6677a(AbstractC6751c cVar) {
            this(cVar, 10000, 25000, 25000, 0.75f, 0.75f, C6676a.f21793f, AbstractC6817c.f22495a);
        }

        public C6677a(AbstractC6751c cVar, int i, int i2, int i3, float f) {
            this(cVar, i, i2, i3, f, 0.75f, C6676a.f21793f, AbstractC6817c.f22495a);
        }

        public C6677a(AbstractC6751c cVar, int i, int i2, int i3, float f, float f2, long j, AbstractC6817c cVar2) {
            this.f21806a = cVar;
            this.f21807b = i;
            this.f21808c = i2;
            this.f21809d = i3;
            this.f21810e = f;
            this.f21811f = f2;
            this.f21812g = j;
            this.f21813h = cVar2;
        }

        /* renamed from: a */
        public C6676a mo48322b(TrackGroup trackGroup, int... iArr) {
            return new C6676a(trackGroup, iArr, this.f21806a, this.f21807b, this.f21808c, this.f21809d, this.f21810e, this.f21811f, this.f21812g, this.f21813h);
        }
    }

    public C6676a(TrackGroup trackGroup, int[] iArr, AbstractC6751c cVar) {
        this(trackGroup, iArr, cVar, 10000L, 25000L, 25000L, 0.75f, 0.75f, f21793f, AbstractC6817c.f22495a);
    }

    public C6676a(TrackGroup trackGroup, int[] iArr, AbstractC6751c cVar, long j, long j2, long j3, float f, float f2, long j4, AbstractC6817c cVar2) {
        super(trackGroup, iArr);
        this.f21794j = cVar;
        this.f21795k = j * 1000;
        this.f21796l = j2 * 1000;
        this.f21797m = j3 * 1000;
        this.f21798n = f;
        this.f21799o = f2;
        this.f21800p = j4;
        this.f21801q = cVar2;
        this.f21802r = 1.0f;
        this.f21804t = 1;
        this.f21805u = C6011c.f17743b;
        this.f21803s = m48363a(Long.MIN_VALUE);
    }

    @Override // com.google.android.exoplayer2.trackselection.AbstractC6678b, com.google.android.exoplayer2.trackselection.AbstractC6687f
    /* renamed from: d */
    public void mo48328d() {
        this.f21805u = C6011c.f17743b;
    }

    @Override // com.google.android.exoplayer2.trackselection.AbstractC6678b, com.google.android.exoplayer2.trackselection.AbstractC6687f
    /* renamed from: a */
    public void mo48338a(float f) {
        this.f21802r = f;
    }

    @Override // com.google.android.exoplayer2.trackselection.AbstractC6687f
    /* renamed from: a */
    public void mo48335a(long j, long j2, long j3) {
        long a = this.f21801q.mo47541a();
        int i = this.f21803s;
        this.f21803s = m48363a(a);
        if (this.f21803s != i) {
            if (!m48360b(i, a)) {
                Format a2 = mo48337a(i);
                Format a3 = mo48337a(this.f21803s);
                if (a3.f17195d > a2.f17195d && j2 < m48362b(j3)) {
                    this.f21803s = i;
                } else if (a3.f17195d < a2.f17195d && j2 >= this.f21796l) {
                    this.f21803s = i;
                }
            }
            if (this.f21803s != i) {
                this.f21804t = 3;
            }
        }
    }

    @Override // com.google.android.exoplayer2.trackselection.AbstractC6687f
    /* renamed from: a */
    public int mo48339a() {
        return this.f21803s;
    }

    @Override // com.google.android.exoplayer2.trackselection.AbstractC6687f
    /* renamed from: b */
    public int mo48332b() {
        return this.f21804t;
    }

    @Override // com.google.android.exoplayer2.trackselection.AbstractC6678b, com.google.android.exoplayer2.trackselection.AbstractC6687f
    /* renamed from: a */
    public int mo48334a(long j, List<? extends AbstractC6371l> list) {
        long a = this.f21801q.mo47541a();
        long j2 = this.f21805u;
        if (j2 != C6011c.f17743b && a - j2 < this.f21800p) {
            return list.size();
        }
        this.f21805u = a;
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        if (C6812ad.m47756b(list.get(size - 1).f19921g - j, this.f21802r) < this.f21797m) {
            return size;
        }
        Format a2 = mo48337a(m48363a(a));
        for (int i = 0; i < size; i++) {
            AbstractC6371l lVar = list.get(i);
            Format format = lVar.f19918d;
            if (C6812ad.m47756b(lVar.f19921g - j, this.f21802r) >= this.f21797m && format.f17195d < a2.f17195d && format.f17205n != -1 && format.f17205n < 720 && format.f17204m != -1 && format.f17204m < 1280 && format.f17205n < a2.f17205n) {
                return i;
            }
        }
        return size;
    }

    /* renamed from: a */
    private int m48363a(long j) {
        long a = ((float) this.f21794j.mo47893a()) * this.f21798n;
        int i = 0;
        for (int i2 = 0; i2 < this.f21818h; i2++) {
            if (j == Long.MIN_VALUE || !m48360b(i2, j)) {
                if (Math.round(mo48337a(i2).f17195d * this.f21802r) <= a) {
                    return i2;
                }
                i = i2;
            }
        }
        return i;
    }

    /* renamed from: b */
    private long m48362b(long j) {
        return (j > C6011c.f17743b ? 1 : (j == C6011c.f17743b ? 0 : -1)) != 0 && (j > this.f21795k ? 1 : (j == this.f21795k ? 0 : -1)) <= 0 ? ((float) j) * this.f21799o : this.f21795k;
    }
}

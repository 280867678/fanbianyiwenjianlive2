package p067e.p170j.p171a.p172a.p205s0.p213s;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import p067e.p170j.p171a.p172a.p205s0.Cue;
import p067e.p170j.p171a.p172a.p219w0.C4646o;

/* renamed from: e.j.a.a.s0.s.e */
/* loaded from: classes.dex */
public final class WebvttCue extends Cue {

    /* renamed from: p */
    public final long f16021p;

    /* renamed from: q */
    public final long f16022q;

    /* compiled from: WebvttCue.java */
    /* renamed from: e.j.a.a.s0.s.e$a */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C4596a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f16023a = new int[Layout.Alignment.values().length];

        static {
            try {
                f16023a[Layout.Alignment.ALIGN_NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f16023a[Layout.Alignment.ALIGN_CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f16023a[Layout.Alignment.ALIGN_OPPOSITE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* compiled from: WebvttCue.java */
    /* renamed from: e.j.a.a.s0.s.e$b */
    /* loaded from: classes.dex */
    public static class C4597b {

        /* renamed from: a */
        public long f16024a;

        /* renamed from: b */
        public long f16025b;

        /* renamed from: c */
        public SpannableStringBuilder f16026c;

        /* renamed from: d */
        public Layout.Alignment f16027d;

        /* renamed from: e */
        public float f16028e;

        /* renamed from: f */
        public int f16029f;

        /* renamed from: g */
        public int f16030g;

        /* renamed from: h */
        public float f16031h;

        /* renamed from: i */
        public int f16032i;

        /* renamed from: j */
        public float f16033j;

        public C4597b() {
            m6716c();
        }

        /* renamed from: a */
        public WebvttCue m6726a() {
            if (this.f16031h != Float.MIN_VALUE && this.f16032i == Integer.MIN_VALUE) {
                m6720b();
            }
            return new WebvttCue(this.f16024a, this.f16025b, this.f16026c, this.f16027d, this.f16028e, this.f16029f, this.f16030g, this.f16031h, this.f16032i, this.f16033j);
        }

        /* renamed from: b */
        public C4597b m6717b(long j) {
            this.f16024a = j;
            return this;
        }

        /* renamed from: c */
        public void m6716c() {
            this.f16024a = 0L;
            this.f16025b = 0L;
            this.f16026c = null;
            this.f16027d = null;
            this.f16028e = Float.MIN_VALUE;
            this.f16029f = Integer.MIN_VALUE;
            this.f16030g = Integer.MIN_VALUE;
            this.f16031h = Float.MIN_VALUE;
            this.f16032i = Integer.MIN_VALUE;
            this.f16033j = Float.MIN_VALUE;
        }

        /* renamed from: b */
        public C4597b m6718b(int i) {
            this.f16029f = i;
            return this;
        }

        /* renamed from: b */
        public C4597b m6719b(float f) {
            this.f16031h = f;
            return this;
        }

        /* renamed from: a */
        public C4597b m6723a(long j) {
            this.f16025b = j;
            return this;
        }

        /* renamed from: b */
        public final C4597b m6720b() {
            Layout.Alignment alignment = this.f16027d;
            if (alignment == null) {
                this.f16032i = Integer.MIN_VALUE;
            } else {
                int i = C4596a.f16023a[alignment.ordinal()];
                if (i == 1) {
                    this.f16032i = 0;
                } else if (i == 2) {
                    this.f16032i = 1;
                } else if (i != 3) {
                    C4646o.m6182d("WebvttCueBuilder", "Unrecognized alignment: " + this.f16027d);
                    this.f16032i = 0;
                } else {
                    this.f16032i = 2;
                }
            }
            return this;
        }

        /* renamed from: a */
        public C4597b m6721a(SpannableStringBuilder spannableStringBuilder) {
            this.f16026c = spannableStringBuilder;
            return this;
        }

        /* renamed from: a */
        public C4597b m6722a(Layout.Alignment alignment) {
            this.f16027d = alignment;
            return this;
        }

        /* renamed from: a */
        public C4597b m6725a(float f) {
            this.f16028e = f;
            return this;
        }

        /* renamed from: a */
        public C4597b m6724a(int i) {
            this.f16030g = i;
            return this;
        }

        /* renamed from: c */
        public C4597b m6714c(int i) {
            this.f16032i = i;
            return this;
        }

        /* renamed from: c */
        public C4597b m6715c(float f) {
            this.f16033j = f;
            return this;
        }
    }

    public WebvttCue(CharSequence charSequence) {
        this(0L, 0L, charSequence);
    }

    /* renamed from: a */
    public boolean m6727a() {
        return this.f15735e == Float.MIN_VALUE && this.f15738h == Float.MIN_VALUE;
    }

    public WebvttCue(long j, long j2, CharSequence charSequence) {
        this(j, j2, charSequence, null, Float.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Float.MIN_VALUE, Integer.MIN_VALUE, Float.MIN_VALUE);
    }

    public WebvttCue(long j, long j2, CharSequence charSequence, Layout.Alignment alignment, float f, int i, int i2, float f2, int i3, float f3) {
        super(charSequence, alignment, f, i, i2, f2, i3, f3);
        this.f16021p = j;
        this.f16022q = j2;
    }
}

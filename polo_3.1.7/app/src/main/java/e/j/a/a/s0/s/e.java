package e.j.a.a.s0.s;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import e.j.a.a.w0.o;

/* compiled from: WebvttCue.java */
/* loaded from: classes.dex */
public final class e extends e.j.a.a.s0.b {
    public final long p;
    public final long q;

    /* compiled from: WebvttCue.java */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f10551a = new int[Layout.Alignment.values().length];

        static {
            try {
                f10551a[Layout.Alignment.ALIGN_NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10551a[Layout.Alignment.ALIGN_CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f10551a[Layout.Alignment.ALIGN_OPPOSITE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* compiled from: WebvttCue.java */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public long f10552a;

        /* renamed from: b  reason: collision with root package name */
        public long f10553b;

        /* renamed from: c  reason: collision with root package name */
        public SpannableStringBuilder f10554c;

        /* renamed from: d  reason: collision with root package name */
        public Layout.Alignment f10555d;

        /* renamed from: e  reason: collision with root package name */
        public float f10556e;

        /* renamed from: f  reason: collision with root package name */
        public int f10557f;

        /* renamed from: g  reason: collision with root package name */
        public int f10558g;

        /* renamed from: h  reason: collision with root package name */
        public float f10559h;

        /* renamed from: i  reason: collision with root package name */
        public int f10560i;
        public float j;

        public b() {
            c();
        }

        public e a() {
            if (this.f10559h != Float.MIN_VALUE && this.f10560i == Integer.MIN_VALUE) {
                b();
            }
            return new e(this.f10552a, this.f10553b, this.f10554c, this.f10555d, this.f10556e, this.f10557f, this.f10558g, this.f10559h, this.f10560i, this.j);
        }

        public b b(long j) {
            this.f10552a = j;
            return this;
        }

        public void c() {
            this.f10552a = 0L;
            this.f10553b = 0L;
            this.f10554c = null;
            this.f10555d = null;
            this.f10556e = Float.MIN_VALUE;
            this.f10557f = Integer.MIN_VALUE;
            this.f10558g = Integer.MIN_VALUE;
            this.f10559h = Float.MIN_VALUE;
            this.f10560i = Integer.MIN_VALUE;
            this.j = Float.MIN_VALUE;
        }

        public b b(int i2) {
            this.f10557f = i2;
            return this;
        }

        public b b(float f2) {
            this.f10559h = f2;
            return this;
        }

        public b a(long j) {
            this.f10553b = j;
            return this;
        }

        public final b b() {
            Layout.Alignment alignment = this.f10555d;
            if (alignment == null) {
                this.f10560i = Integer.MIN_VALUE;
            } else {
                int i2 = a.f10551a[alignment.ordinal()];
                if (i2 == 1) {
                    this.f10560i = 0;
                } else if (i2 == 2) {
                    this.f10560i = 1;
                } else if (i2 != 3) {
                    o.d("WebvttCueBuilder", "Unrecognized alignment: " + this.f10555d);
                    this.f10560i = 0;
                } else {
                    this.f10560i = 2;
                }
            }
            return this;
        }

        public b a(SpannableStringBuilder spannableStringBuilder) {
            this.f10554c = spannableStringBuilder;
            return this;
        }

        public b a(Layout.Alignment alignment) {
            this.f10555d = alignment;
            return this;
        }

        public b a(float f2) {
            this.f10556e = f2;
            return this;
        }

        public b a(int i2) {
            this.f10558g = i2;
            return this;
        }

        public b c(int i2) {
            this.f10560i = i2;
            return this;
        }

        public b c(float f2) {
            this.j = f2;
            return this;
        }
    }

    public e(CharSequence charSequence) {
        this(0L, 0L, charSequence);
    }

    public boolean a() {
        return this.f10386e == Float.MIN_VALUE && this.f10389h == Float.MIN_VALUE;
    }

    public e(long j, long j2, CharSequence charSequence) {
        this(j, j2, charSequence, null, Float.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Float.MIN_VALUE, Integer.MIN_VALUE, Float.MIN_VALUE);
    }

    public e(long j, long j2, CharSequence charSequence, Layout.Alignment alignment, float f2, int i2, int i3, float f3, int i4, float f4) {
        super(charSequence, alignment, f2, i2, i3, f3, i4, f4);
        this.p = j;
        this.q = j2;
    }
}

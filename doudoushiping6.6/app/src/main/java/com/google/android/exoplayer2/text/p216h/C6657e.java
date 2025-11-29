package com.google.android.exoplayer2.text.p216h;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.util.Log;
import com.google.android.exoplayer2.text.C6610b;

/* renamed from: com.google.android.exoplayer2.text.h.e */
/* loaded from: classes4.dex */
public final class C6657e extends C6610b {

    /* renamed from: y */
    public final long f21653y;

    /* renamed from: z */
    public final long f21654z;

    public C6657e(CharSequence charSequence) {
        this(0L, 0L, charSequence);
    }

    public C6657e(long j, long j2, CharSequence charSequence) {
        this(j, j2, charSequence, null, Float.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Float.MIN_VALUE, Integer.MIN_VALUE, Float.MIN_VALUE);
    }

    public C6657e(long j, long j2, CharSequence charSequence, Layout.Alignment alignment, float f, int i, int i2, float f2, int i3, float f3) {
        super(charSequence, alignment, f, i, i2, f2, i3, f3);
        this.f21653y = j;
        this.f21654z = j2;
    }

    /* renamed from: a */
    public boolean m48496a() {
        return this.f21345n == Float.MIN_VALUE && this.f21348q == Float.MIN_VALUE;
    }

    /* renamed from: com.google.android.exoplayer2.text.h.e$a */
    /* loaded from: classes4.dex */
    public static class C6659a {

        /* renamed from: a */
        private static final String f21656a = "WebvttCueBuilder";

        /* renamed from: b */
        private long f21657b;

        /* renamed from: c */
        private long f21658c;

        /* renamed from: d */
        private SpannableStringBuilder f21659d;

        /* renamed from: e */
        private Layout.Alignment f21660e;

        /* renamed from: f */
        private float f21661f;

        /* renamed from: g */
        private int f21662g;

        /* renamed from: h */
        private int f21663h;

        /* renamed from: i */
        private float f21664i;

        /* renamed from: j */
        private int f21665j;

        /* renamed from: k */
        private float f21666k;

        public C6659a() {
            m48495a();
        }

        /* renamed from: a */
        public void m48495a() {
            this.f21657b = 0L;
            this.f21658c = 0L;
            this.f21659d = null;
            this.f21660e = null;
            this.f21661f = Float.MIN_VALUE;
            this.f21662g = Integer.MIN_VALUE;
            this.f21663h = Integer.MIN_VALUE;
            this.f21664i = Float.MIN_VALUE;
            this.f21665j = Integer.MIN_VALUE;
            this.f21666k = Float.MIN_VALUE;
        }

        /* renamed from: b */
        public C6657e m48489b() {
            if (this.f21664i != Float.MIN_VALUE && this.f21665j == Integer.MIN_VALUE) {
                m48485c();
            }
            return new C6657e(this.f21657b, this.f21658c, this.f21659d, this.f21660e, this.f21661f, this.f21662g, this.f21663h, this.f21664i, this.f21665j, this.f21666k);
        }

        /* renamed from: a */
        public C6659a m48492a(long j) {
            this.f21657b = j;
            return this;
        }

        /* renamed from: b */
        public C6659a m48486b(long j) {
            this.f21658c = j;
            return this;
        }

        /* renamed from: a */
        public C6659a m48490a(SpannableStringBuilder spannableStringBuilder) {
            this.f21659d = spannableStringBuilder;
            return this;
        }

        /* renamed from: a */
        public C6659a m48491a(Layout.Alignment alignment) {
            this.f21660e = alignment;
            return this;
        }

        /* renamed from: a */
        public C6659a m48494a(float f) {
            this.f21661f = f;
            return this;
        }

        /* renamed from: a */
        public C6659a m48493a(int i) {
            this.f21662g = i;
            return this;
        }

        /* renamed from: b */
        public C6659a m48487b(int i) {
            this.f21663h = i;
            return this;
        }

        /* renamed from: b */
        public C6659a m48488b(float f) {
            this.f21664i = f;
            return this;
        }

        /* renamed from: c */
        public C6659a m48483c(int i) {
            this.f21665j = i;
            return this;
        }

        /* renamed from: c */
        public C6659a m48484c(float f) {
            this.f21666k = f;
            return this;
        }

        /* renamed from: c */
        private C6659a m48485c() {
            if (this.f21660e == null) {
                this.f21665j = Integer.MIN_VALUE;
            } else {
                int i = C66581.f21655a[this.f21660e.ordinal()];
                if (i == 1) {
                    this.f21665j = 0;
                } else if (i == 2) {
                    this.f21665j = 1;
                } else if (i != 3) {
                    Log.w(f21656a, "Unrecognized alignment: " + this.f21660e);
                    this.f21665j = 0;
                } else {
                    this.f21665j = 2;
                }
            }
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.exoplayer2.text.h.e$1 */
    /* loaded from: classes4.dex */
    public static /* synthetic */ class C66581 {

        /* renamed from: a */
        static final /* synthetic */ int[] f21655a = new int[Layout.Alignment.values().length];

        static {
            try {
                f21655a[Layout.Alignment.ALIGN_NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f21655a[Layout.Alignment.ALIGN_CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f21655a[Layout.Alignment.ALIGN_OPPOSITE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }
}

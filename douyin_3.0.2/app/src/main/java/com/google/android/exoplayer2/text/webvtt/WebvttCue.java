package com.google.android.exoplayer2.text.webvtt;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.util.Log;
import com.google.android.exoplayer2.text.Cue;

/* renamed from: com.google.android.exoplayer2.text.webvtt.d */
/* loaded from: classes.dex */
public final class WebvttCue extends Cue {

    /* renamed from: y */
    public final long f17529y;

    /* renamed from: z */
    public final long f17530z;

    public WebvttCue(CharSequence charSequence) {
        this(0L, 0L, charSequence);
    }

    public WebvttCue(long j, long j2, CharSequence charSequence) {
        this(j, j2, charSequence, null, Float.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Float.MIN_VALUE, Integer.MIN_VALUE, Float.MIN_VALUE);
    }

    public WebvttCue(long j, long j2, CharSequence charSequence, Layout.Alignment alignment, float f, int i, int i2, float f2, int i3, float f3) {
        super(charSequence, alignment, f, i, i2, f2, i3, f3);
        this.f17529y = j;
        this.f17530z = j2;
    }

    /* renamed from: a */
    public boolean m21061a() {
        return this.f16977n == Float.MIN_VALUE && this.f16980q == Float.MIN_VALUE;
    }

    /* compiled from: WebvttCue.java */
    /* renamed from: com.google.android.exoplayer2.text.webvtt.d$a */
    /* loaded from: classes.dex */
    public static class C2423a {

        /* renamed from: a */
        private static final String f17532a = "WebvttCueBuilder";

        /* renamed from: b */
        private long f17533b;

        /* renamed from: c */
        private long f17534c;

        /* renamed from: d */
        private SpannableStringBuilder f17535d;

        /* renamed from: e */
        private Layout.Alignment f17536e;

        /* renamed from: f */
        private float f17537f;

        /* renamed from: g */
        private int f17538g;

        /* renamed from: h */
        private int f17539h;

        /* renamed from: i */
        private float f17540i;

        /* renamed from: j */
        private int f17541j;

        /* renamed from: k */
        private float f17542k;

        public C2423a() {
            m21060a();
        }

        /* renamed from: a */
        public void m21060a() {
            this.f17533b = 0L;
            this.f17534c = 0L;
            this.f17535d = null;
            this.f17536e = null;
            this.f17537f = Float.MIN_VALUE;
            this.f17538g = Integer.MIN_VALUE;
            this.f17539h = Integer.MIN_VALUE;
            this.f17540i = Float.MIN_VALUE;
            this.f17541j = Integer.MIN_VALUE;
            this.f17542k = Float.MIN_VALUE;
        }

        /* renamed from: b */
        public WebvttCue m21054b() {
            if (this.f17540i != Float.MIN_VALUE && this.f17541j == Integer.MIN_VALUE) {
                m21050c();
            }
            return new WebvttCue(this.f17533b, this.f17534c, this.f17535d, this.f17536e, this.f17537f, this.f17538g, this.f17539h, this.f17540i, this.f17541j, this.f17542k);
        }

        /* renamed from: a */
        public C2423a m21057a(long j) {
            this.f17533b = j;
            return this;
        }

        /* renamed from: b */
        public C2423a m21051b(long j) {
            this.f17534c = j;
            return this;
        }

        /* renamed from: a */
        public C2423a m21055a(SpannableStringBuilder spannableStringBuilder) {
            this.f17535d = spannableStringBuilder;
            return this;
        }

        /* renamed from: a */
        public C2423a m21056a(Layout.Alignment alignment) {
            this.f17536e = alignment;
            return this;
        }

        /* renamed from: a */
        public C2423a m21059a(float f) {
            this.f17537f = f;
            return this;
        }

        /* renamed from: a */
        public C2423a m21058a(int i) {
            this.f17538g = i;
            return this;
        }

        /* renamed from: b */
        public C2423a m21052b(int i) {
            this.f17539h = i;
            return this;
        }

        /* renamed from: b */
        public C2423a m21053b(float f) {
            this.f17540i = f;
            return this;
        }

        /* renamed from: c */
        public C2423a m21048c(int i) {
            this.f17541j = i;
            return this;
        }

        /* renamed from: c */
        public C2423a m21049c(float f) {
            this.f17542k = f;
            return this;
        }

        /* renamed from: c */
        private C2423a m21050c() {
            if (this.f17536e != null) {
                switch (C24221.f17531a[this.f17536e.ordinal()]) {
                    case 1:
                        this.f17541j = 0;
                        break;
                    case 2:
                        this.f17541j = 1;
                        break;
                    case 3:
                        this.f17541j = 2;
                        break;
                    default:
                        Log.w(f17532a, "Unrecognized alignment: " + this.f17536e);
                        this.f17541j = 0;
                        break;
                }
            } else {
                this.f17541j = Integer.MIN_VALUE;
            }
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: WebvttCue.java */
    /* renamed from: com.google.android.exoplayer2.text.webvtt.d$1 */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C24221 {

        /* renamed from: a */
        static final /* synthetic */ int[] f17531a = new int[Layout.Alignment.values().length];

        static {
            try {
                f17531a[Layout.Alignment.ALIGN_NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f17531a[Layout.Alignment.ALIGN_CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f17531a[Layout.Alignment.ALIGN_OPPOSITE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }
}

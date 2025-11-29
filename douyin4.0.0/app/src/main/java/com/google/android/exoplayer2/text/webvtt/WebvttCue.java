package com.google.android.exoplayer2.text.webvtt;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.util.Log;
import com.google.android.exoplayer2.text.Cue;

/* renamed from: com.google.android.exoplayer2.text.webvtt.d */
/* loaded from: classes.dex */
public final class WebvttCue extends Cue {

    /* renamed from: y */
    public final long f19555y;

    /* renamed from: z */
    public final long f19556z;

    public WebvttCue(CharSequence charSequence) {
        this(0L, 0L, charSequence);
    }

    public WebvttCue(long j, long j2, CharSequence charSequence) {
        this(j, j2, charSequence, null, Float.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Float.MIN_VALUE, Integer.MIN_VALUE, Float.MIN_VALUE);
    }

    public WebvttCue(long j, long j2, CharSequence charSequence, Layout.Alignment alignment, float f, int i, int i2, float f2, int i3, float f3) {
        super(charSequence, alignment, f, i, i2, f2, i3, f3);
        this.f19555y = j;
        this.f19556z = j2;
    }

    /* renamed from: a */
    public boolean m23646a() {
        return this.f19003n == Float.MIN_VALUE && this.f19006q == Float.MIN_VALUE;
    }

    /* compiled from: WebvttCue.java */
    /* renamed from: com.google.android.exoplayer2.text.webvtt.d$a */
    /* loaded from: classes.dex */
    public static class C2785a {

        /* renamed from: a */
        private static final String f19558a = "WebvttCueBuilder";

        /* renamed from: b */
        private long f19559b;

        /* renamed from: c */
        private long f19560c;

        /* renamed from: d */
        private SpannableStringBuilder f19561d;

        /* renamed from: e */
        private Layout.Alignment f19562e;

        /* renamed from: f */
        private float f19563f;

        /* renamed from: g */
        private int f19564g;

        /* renamed from: h */
        private int f19565h;

        /* renamed from: i */
        private float f19566i;

        /* renamed from: j */
        private int f19567j;

        /* renamed from: k */
        private float f19568k;

        public C2785a() {
            m23645a();
        }

        /* renamed from: a */
        public void m23645a() {
            this.f19559b = 0L;
            this.f19560c = 0L;
            this.f19561d = null;
            this.f19562e = null;
            this.f19563f = Float.MIN_VALUE;
            this.f19564g = Integer.MIN_VALUE;
            this.f19565h = Integer.MIN_VALUE;
            this.f19566i = Float.MIN_VALUE;
            this.f19567j = Integer.MIN_VALUE;
            this.f19568k = Float.MIN_VALUE;
        }

        /* renamed from: b */
        public WebvttCue m23639b() {
            if (this.f19566i != Float.MIN_VALUE && this.f19567j == Integer.MIN_VALUE) {
                m23635c();
            }
            return new WebvttCue(this.f19559b, this.f19560c, this.f19561d, this.f19562e, this.f19563f, this.f19564g, this.f19565h, this.f19566i, this.f19567j, this.f19568k);
        }

        /* renamed from: a */
        public C2785a m23642a(long j) {
            this.f19559b = j;
            return this;
        }

        /* renamed from: b */
        public C2785a m23636b(long j) {
            this.f19560c = j;
            return this;
        }

        /* renamed from: a */
        public C2785a m23640a(SpannableStringBuilder spannableStringBuilder) {
            this.f19561d = spannableStringBuilder;
            return this;
        }

        /* renamed from: a */
        public C2785a m23641a(Layout.Alignment alignment) {
            this.f19562e = alignment;
            return this;
        }

        /* renamed from: a */
        public C2785a m23644a(float f) {
            this.f19563f = f;
            return this;
        }

        /* renamed from: a */
        public C2785a m23643a(int i) {
            this.f19564g = i;
            return this;
        }

        /* renamed from: b */
        public C2785a m23637b(int i) {
            this.f19565h = i;
            return this;
        }

        /* renamed from: b */
        public C2785a m23638b(float f) {
            this.f19566i = f;
            return this;
        }

        /* renamed from: c */
        public C2785a m23633c(int i) {
            this.f19567j = i;
            return this;
        }

        /* renamed from: c */
        public C2785a m23634c(float f) {
            this.f19568k = f;
            return this;
        }

        /* renamed from: c */
        private C2785a m23635c() {
            if (this.f19562e != null) {
                switch (C27841.f19557a[this.f19562e.ordinal()]) {
                    case 1:
                        this.f19567j = 0;
                        break;
                    case 2:
                        this.f19567j = 1;
                        break;
                    case 3:
                        this.f19567j = 2;
                        break;
                    default:
                        Log.w(f19558a, "Unrecognized alignment: " + this.f19562e);
                        this.f19567j = 0;
                        break;
                }
            } else {
                this.f19567j = Integer.MIN_VALUE;
            }
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: WebvttCue.java */
    /* renamed from: com.google.android.exoplayer2.text.webvtt.d$1 */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C27841 {

        /* renamed from: a */
        static final /* synthetic */ int[] f19557a = new int[Layout.Alignment.values().length];

        static {
            try {
                f19557a[Layout.Alignment.ALIGN_NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f19557a[Layout.Alignment.ALIGN_CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f19557a[Layout.Alignment.ALIGN_OPPOSITE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }
}

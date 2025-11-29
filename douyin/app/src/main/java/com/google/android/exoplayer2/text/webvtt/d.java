package com.google.android.exoplayer2.text.webvtt;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.util.Log;
import com.google.android.exoplayer2.text.Cue;

/* compiled from: WebvttCue.java */
/* loaded from: classes.dex */
public final class d extends Cue {
    public final long M0;
    public final long N0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: WebvttCue.java */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f5424a = new int[Layout.Alignment.values().length];

        static {
            try {
                f5424a[Layout.Alignment.ALIGN_NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5424a[Layout.Alignment.ALIGN_CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f5424a[Layout.Alignment.ALIGN_OPPOSITE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* compiled from: WebvttCue.java */
    /* loaded from: classes.dex */
    public static class b {
        private static final String k = "WebvttCueBuilder";

        /* renamed from: a  reason: collision with root package name */
        private long f5425a;

        /* renamed from: b  reason: collision with root package name */
        private long f5426b;

        /* renamed from: c  reason: collision with root package name */
        private SpannableStringBuilder f5427c;

        /* renamed from: d  reason: collision with root package name */
        private Layout.Alignment f5428d;
        private float e;
        private int f;
        private int g;
        private float h;
        private int i;
        private float j;

        public b() {
            b();
        }

        public d a() {
            if (this.h != Float.MIN_VALUE && this.i == Integer.MIN_VALUE) {
                c();
            }
            return new d(this.f5425a, this.f5426b, this.f5427c, this.f5428d, this.e, this.f, this.g, this.h, this.i, this.j);
        }

        public void b() {
            this.f5425a = 0L;
            this.f5426b = 0L;
            this.f5427c = null;
            this.f5428d = null;
            this.e = Float.MIN_VALUE;
            this.f = Integer.MIN_VALUE;
            this.g = Integer.MIN_VALUE;
            this.h = Float.MIN_VALUE;
            this.i = Integer.MIN_VALUE;
            this.j = Float.MIN_VALUE;
        }

        public b c(int i) {
            this.i = i;
            return this;
        }

        public b c(float f) {
            this.j = f;
            return this;
        }

        private b c() {
            Layout.Alignment alignment = this.f5428d;
            if (alignment == null) {
                this.i = Integer.MIN_VALUE;
            } else {
                int i = a.f5424a[alignment.ordinal()];
                if (i == 1) {
                    this.i = 0;
                } else if (i == 2) {
                    this.i = 1;
                } else if (i != 3) {
                    Log.w(k, "Unrecognized alignment: " + this.f5428d);
                    this.i = 0;
                } else {
                    this.i = 2;
                }
            }
            return this;
        }

        public b a(long j) {
            this.f5426b = j;
            return this;
        }

        public b a(SpannableStringBuilder spannableStringBuilder) {
            this.f5427c = spannableStringBuilder;
            return this;
        }

        public b a(Layout.Alignment alignment) {
            this.f5428d = alignment;
            return this;
        }

        public b a(float f) {
            this.e = f;
            return this;
        }

        public b a(int i) {
            this.g = i;
            return this;
        }

        public b b(long j) {
            this.f5425a = j;
            return this;
        }

        public b b(int i) {
            this.f = i;
            return this;
        }

        public b b(float f) {
            this.h = f;
            return this;
        }
    }

    public d(CharSequence charSequence) {
        this(0L, 0L, charSequence);
    }

    public boolean a() {
        return this.r0 == Float.MIN_VALUE && this.u0 == Float.MIN_VALUE;
    }

    public d(long j, long j2, CharSequence charSequence) {
        this(j, j2, charSequence, null, Float.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Float.MIN_VALUE, Integer.MIN_VALUE, Float.MIN_VALUE);
    }

    public d(long j, long j2, CharSequence charSequence, Layout.Alignment alignment, float f, int i, int i2, float f2, int i3, float f3) {
        super(charSequence, alignment, f, i, i2, f2, i3, f3);
        this.M0 = j;
        this.N0 = j2;
    }
}

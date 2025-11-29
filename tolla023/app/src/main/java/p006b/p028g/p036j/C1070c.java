package p006b.p028g.p036j;

import android.annotation.SuppressLint;
import android.os.Build;
import android.text.PrecomputedText;
import android.text.Spannable;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.MetricAffectingSpan;
import p006b.p028g.p037k.C1084c;

/* renamed from: b.g.j.c */
/* loaded from: classes.dex */
public class C1070c implements Spannable {

    /* renamed from: a */
    private static final Object f5597a = new Object();

    /* renamed from: b */
    private final Spannable f5598b;

    /* renamed from: c */
    private final C1071a f5599c;

    /* renamed from: d */
    private final PrecomputedText f5600d;

    /* renamed from: b.g.j.c$a */
    /* loaded from: classes.dex */
    public static final class C1071a {

        /* renamed from: a */
        private final TextPaint f5601a;

        /* renamed from: b */
        private final TextDirectionHeuristic f5602b;

        /* renamed from: c */
        private final int f5603c;

        /* renamed from: d */
        private final int f5604d;

        /* renamed from: e */
        final PrecomputedText.Params f5605e;

        /* renamed from: b.g.j.c$a$a */
        /* loaded from: classes.dex */
        public static class C1072a {

            /* renamed from: a */
            private final TextPaint f5606a;

            /* renamed from: b */
            private TextDirectionHeuristic f5607b;

            /* renamed from: c */
            private int f5608c;

            /* renamed from: d */
            private int f5609d;

            public C1072a(TextPaint textPaint) {
                this.f5606a = textPaint;
                int i = Build.VERSION.SDK_INT;
                if (i >= 23) {
                    this.f5608c = 1;
                    this.f5609d = 1;
                } else {
                    this.f5609d = 0;
                    this.f5608c = 0;
                }
                this.f5607b = i >= 18 ? TextDirectionHeuristics.FIRSTSTRONG_LTR : null;
            }

            /* renamed from: a */
            public C1071a m22915a() {
                return new C1071a(this.f5606a, this.f5607b, this.f5608c, this.f5609d);
            }

            /* renamed from: b */
            public C1072a m22914b(int i) {
                this.f5608c = i;
                return this;
            }

            /* renamed from: c */
            public C1072a m22913c(int i) {
                this.f5609d = i;
                return this;
            }

            /* renamed from: d */
            public C1072a m22912d(TextDirectionHeuristic textDirectionHeuristic) {
                this.f5607b = textDirectionHeuristic;
                return this;
            }
        }

        public C1071a(PrecomputedText.Params params) {
            this.f5601a = params.getTextPaint();
            this.f5602b = params.getTextDirection();
            this.f5603c = params.getBreakStrategy();
            this.f5604d = params.getHyphenationFrequency();
            this.f5605e = Build.VERSION.SDK_INT < 29 ? null : params;
        }

        @SuppressLint({"NewApi"})
        C1071a(TextPaint textPaint, TextDirectionHeuristic textDirectionHeuristic, int i, int i2) {
            this.f5605e = Build.VERSION.SDK_INT >= 29 ? new PrecomputedText.Params.Builder(textPaint).setBreakStrategy(i).setHyphenationFrequency(i2).setTextDirection(textDirectionHeuristic).build() : null;
            this.f5601a = textPaint;
            this.f5602b = textDirectionHeuristic;
            this.f5603c = i;
            this.f5604d = i2;
        }

        /* renamed from: a */
        public boolean m22920a(C1071a c1071a) {
            int i = Build.VERSION.SDK_INT;
            if ((i < 23 || (this.f5603c == c1071a.m22919b() && this.f5604d == c1071a.m22918c())) && this.f5601a.getTextSize() == c1071a.m22916e().getTextSize() && this.f5601a.getTextScaleX() == c1071a.m22916e().getTextScaleX() && this.f5601a.getTextSkewX() == c1071a.m22916e().getTextSkewX()) {
                if ((i >= 21 && (this.f5601a.getLetterSpacing() != c1071a.m22916e().getLetterSpacing() || !TextUtils.equals(this.f5601a.getFontFeatureSettings(), c1071a.m22916e().getFontFeatureSettings()))) || this.f5601a.getFlags() != c1071a.m22916e().getFlags()) {
                    return false;
                }
                if (i >= 24) {
                    if (!this.f5601a.getTextLocales().equals(c1071a.m22916e().getTextLocales())) {
                        return false;
                    }
                } else if (i >= 17 && !this.f5601a.getTextLocale().equals(c1071a.m22916e().getTextLocale())) {
                    return false;
                }
                return this.f5601a.getTypeface() == null ? c1071a.m22916e().getTypeface() == null : this.f5601a.getTypeface().equals(c1071a.m22916e().getTypeface());
            }
            return false;
        }

        /* renamed from: b */
        public int m22919b() {
            return this.f5603c;
        }

        /* renamed from: c */
        public int m22918c() {
            return this.f5604d;
        }

        /* renamed from: d */
        public TextDirectionHeuristic m22917d() {
            return this.f5602b;
        }

        /* renamed from: e */
        public TextPaint m22916e() {
            return this.f5601a;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof C1071a)) {
                return false;
            }
            C1071a c1071a = (C1071a) obj;
            if (!m22920a(c1071a)) {
                return false;
            }
            return Build.VERSION.SDK_INT < 18 || this.f5602b == c1071a.m22917d();
        }

        public int hashCode() {
            int i = Build.VERSION.SDK_INT;
            if (i >= 24) {
                return C1084c.m22900b(Float.valueOf(this.f5601a.getTextSize()), Float.valueOf(this.f5601a.getTextScaleX()), Float.valueOf(this.f5601a.getTextSkewX()), Float.valueOf(this.f5601a.getLetterSpacing()), Integer.valueOf(this.f5601a.getFlags()), this.f5601a.getTextLocales(), this.f5601a.getTypeface(), Boolean.valueOf(this.f5601a.isElegantTextHeight()), this.f5602b, Integer.valueOf(this.f5603c), Integer.valueOf(this.f5604d));
            }
            if (i >= 21) {
                return C1084c.m22900b(Float.valueOf(this.f5601a.getTextSize()), Float.valueOf(this.f5601a.getTextScaleX()), Float.valueOf(this.f5601a.getTextSkewX()), Float.valueOf(this.f5601a.getLetterSpacing()), Integer.valueOf(this.f5601a.getFlags()), this.f5601a.getTextLocale(), this.f5601a.getTypeface(), Boolean.valueOf(this.f5601a.isElegantTextHeight()), this.f5602b, Integer.valueOf(this.f5603c), Integer.valueOf(this.f5604d));
            }
            if (i < 18 && i < 17) {
                return C1084c.m22900b(Float.valueOf(this.f5601a.getTextSize()), Float.valueOf(this.f5601a.getTextScaleX()), Float.valueOf(this.f5601a.getTextSkewX()), Integer.valueOf(this.f5601a.getFlags()), this.f5601a.getTypeface(), this.f5602b, Integer.valueOf(this.f5603c), Integer.valueOf(this.f5604d));
            }
            return C1084c.m22900b(Float.valueOf(this.f5601a.getTextSize()), Float.valueOf(this.f5601a.getTextScaleX()), Float.valueOf(this.f5601a.getTextSkewX()), Integer.valueOf(this.f5601a.getFlags()), this.f5601a.getTextLocale(), this.f5601a.getTypeface(), this.f5602b, Integer.valueOf(this.f5603c), Integer.valueOf(this.f5604d));
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x00df  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public String toString() {
            StringBuilder sb;
            Object textLocale;
            StringBuilder sb2 = new StringBuilder("{");
            sb2.append("textSize=" + this.f5601a.getTextSize());
            sb2.append(", textScaleX=" + this.f5601a.getTextScaleX());
            sb2.append(", textSkewX=" + this.f5601a.getTextSkewX());
            int i = Build.VERSION.SDK_INT;
            if (i >= 21) {
                sb2.append(", letterSpacing=" + this.f5601a.getLetterSpacing());
                sb2.append(", elegantTextHeight=" + this.f5601a.isElegantTextHeight());
            }
            if (i < 24) {
                if (i >= 17) {
                    sb = new StringBuilder();
                    sb.append(", textLocale=");
                    textLocale = this.f5601a.getTextLocale();
                }
                sb2.append(", typeface=" + this.f5601a.getTypeface());
                if (i >= 26) {
                    sb2.append(", variationSettings=" + this.f5601a.getFontVariationSettings());
                }
                sb2.append(", textDir=" + this.f5602b);
                sb2.append(", breakStrategy=" + this.f5603c);
                sb2.append(", hyphenationFrequency=" + this.f5604d);
                sb2.append("}");
                return sb2.toString();
            }
            sb = new StringBuilder();
            sb.append(", textLocale=");
            textLocale = this.f5601a.getTextLocales();
            sb.append(textLocale);
            sb2.append(sb.toString());
            sb2.append(", typeface=" + this.f5601a.getTypeface());
            if (i >= 26) {
            }
            sb2.append(", textDir=" + this.f5602b);
            sb2.append(", breakStrategy=" + this.f5603c);
            sb2.append(", hyphenationFrequency=" + this.f5604d);
            sb2.append("}");
            return sb2.toString();
        }
    }

    /* renamed from: a */
    public C1071a m22922a() {
        return this.f5599c;
    }

    /* renamed from: b */
    public PrecomputedText m22921b() {
        Spannable spannable = this.f5598b;
        if (spannable instanceof PrecomputedText) {
            return (PrecomputedText) spannable;
        }
        return null;
    }

    @Override // java.lang.CharSequence
    public char charAt(int i) {
        return this.f5598b.charAt(i);
    }

    @Override // android.text.Spanned
    public int getSpanEnd(Object obj) {
        return this.f5598b.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public int getSpanFlags(Object obj) {
        return this.f5598b.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public int getSpanStart(Object obj) {
        return this.f5598b.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    @SuppressLint({"NewApi"})
    public <T> T[] getSpans(int i, int i2, Class<T> cls) {
        return Build.VERSION.SDK_INT >= 29 ? (T[]) this.f5600d.getSpans(i, i2, cls) : (T[]) this.f5598b.getSpans(i, i2, cls);
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.f5598b.length();
    }

    @Override // android.text.Spanned
    public int nextSpanTransition(int i, int i2, Class cls) {
        return this.f5598b.nextSpanTransition(i, i2, cls);
    }

    @Override // android.text.Spannable
    @SuppressLint({"NewApi"})
    public void removeSpan(Object obj) {
        if (!(obj instanceof MetricAffectingSpan)) {
            if (Build.VERSION.SDK_INT >= 29) {
                this.f5600d.removeSpan(obj);
                return;
            } else {
                this.f5598b.removeSpan(obj);
                return;
            }
        }
        throw new IllegalArgumentException("MetricAffectingSpan can not be removed from PrecomputedText.");
    }

    @Override // android.text.Spannable
    @SuppressLint({"NewApi"})
    public void setSpan(Object obj, int i, int i2, int i3) {
        if (!(obj instanceof MetricAffectingSpan)) {
            if (Build.VERSION.SDK_INT >= 29) {
                this.f5600d.setSpan(obj, i, i2, i3);
                return;
            } else {
                this.f5598b.setSpan(obj, i, i2, i3);
                return;
            }
        }
        throw new IllegalArgumentException("MetricAffectingSpan can not be set to PrecomputedText.");
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i, int i2) {
        return this.f5598b.subSequence(i, i2);
    }

    @Override // java.lang.CharSequence
    public String toString() {
        return this.f5598b.toString();
    }
}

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
import p006b.p028g.p037k.C1076c;

/* renamed from: b.g.j.c */
/* loaded from: classes.dex */
public class C1062c implements Spannable {

    /* renamed from: a */
    private static final Object f5612a = new Object();

    /* renamed from: b */
    private final Spannable f5613b;

    /* renamed from: c */
    private final C1063a f5614c;

    /* renamed from: d */
    private final PrecomputedText f5615d;

    /* renamed from: b.g.j.c$a */
    /* loaded from: classes.dex */
    public static final class C1063a {

        /* renamed from: a */
        private final TextPaint f5616a;

        /* renamed from: b */
        private final TextDirectionHeuristic f5617b;

        /* renamed from: c */
        private final int f5618c;

        /* renamed from: d */
        private final int f5619d;

        /* renamed from: e */
        final PrecomputedText.Params f5620e;

        /* renamed from: b.g.j.c$a$a */
        /* loaded from: classes.dex */
        public static class C1064a {

            /* renamed from: a */
            private final TextPaint f5621a;

            /* renamed from: b */
            private TextDirectionHeuristic f5622b;

            /* renamed from: c */
            private int f5623c;

            /* renamed from: d */
            private int f5624d;

            public C1064a(TextPaint textPaint) {
                this.f5621a = textPaint;
                int i = Build.VERSION.SDK_INT;
                if (i >= 23) {
                    this.f5623c = 1;
                    this.f5624d = 1;
                } else {
                    this.f5624d = 0;
                    this.f5623c = 0;
                }
                this.f5622b = i >= 18 ? TextDirectionHeuristics.FIRSTSTRONG_LTR : null;
            }

            /* renamed from: a */
            public C1063a m21870a() {
                return new C1063a(this.f5621a, this.f5622b, this.f5623c, this.f5624d);
            }

            /* renamed from: b */
            public C1064a m21869b(int i) {
                this.f5623c = i;
                return this;
            }

            /* renamed from: c */
            public C1064a m21868c(int i) {
                this.f5624d = i;
                return this;
            }

            /* renamed from: d */
            public C1064a m21867d(TextDirectionHeuristic textDirectionHeuristic) {
                this.f5622b = textDirectionHeuristic;
                return this;
            }
        }

        public C1063a(PrecomputedText.Params params) {
            this.f5616a = params.getTextPaint();
            this.f5617b = params.getTextDirection();
            this.f5618c = params.getBreakStrategy();
            this.f5619d = params.getHyphenationFrequency();
            this.f5620e = Build.VERSION.SDK_INT < 29 ? null : params;
        }

        @SuppressLint({"NewApi"})
        C1063a(TextPaint textPaint, TextDirectionHeuristic textDirectionHeuristic, int i, int i2) {
            this.f5620e = Build.VERSION.SDK_INT >= 29 ? new PrecomputedText.Params.Builder(textPaint).setBreakStrategy(i).setHyphenationFrequency(i2).setTextDirection(textDirectionHeuristic).build() : null;
            this.f5616a = textPaint;
            this.f5617b = textDirectionHeuristic;
            this.f5618c = i;
            this.f5619d = i2;
        }

        /* renamed from: a */
        public boolean m21875a(C1063a c1063a) {
            int i = Build.VERSION.SDK_INT;
            if ((i < 23 || (this.f5618c == c1063a.m21874b() && this.f5619d == c1063a.m21873c())) && this.f5616a.getTextSize() == c1063a.m21871e().getTextSize() && this.f5616a.getTextScaleX() == c1063a.m21871e().getTextScaleX() && this.f5616a.getTextSkewX() == c1063a.m21871e().getTextSkewX()) {
                if ((i >= 21 && (this.f5616a.getLetterSpacing() != c1063a.m21871e().getLetterSpacing() || !TextUtils.equals(this.f5616a.getFontFeatureSettings(), c1063a.m21871e().getFontFeatureSettings()))) || this.f5616a.getFlags() != c1063a.m21871e().getFlags()) {
                    return false;
                }
                if (i >= 24) {
                    if (!this.f5616a.getTextLocales().equals(c1063a.m21871e().getTextLocales())) {
                        return false;
                    }
                } else if (i >= 17 && !this.f5616a.getTextLocale().equals(c1063a.m21871e().getTextLocale())) {
                    return false;
                }
                return this.f5616a.getTypeface() == null ? c1063a.m21871e().getTypeface() == null : this.f5616a.getTypeface().equals(c1063a.m21871e().getTypeface());
            }
            return false;
        }

        /* renamed from: b */
        public int m21874b() {
            return this.f5618c;
        }

        /* renamed from: c */
        public int m21873c() {
            return this.f5619d;
        }

        /* renamed from: d */
        public TextDirectionHeuristic m21872d() {
            return this.f5617b;
        }

        /* renamed from: e */
        public TextPaint m21871e() {
            return this.f5616a;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof C1063a)) {
                return false;
            }
            C1063a c1063a = (C1063a) obj;
            if (!m21875a(c1063a)) {
                return false;
            }
            return Build.VERSION.SDK_INT < 18 || this.f5617b == c1063a.m21872d();
        }

        public int hashCode() {
            int i = Build.VERSION.SDK_INT;
            if (i >= 24) {
                return C1076c.m21855b(Float.valueOf(this.f5616a.getTextSize()), Float.valueOf(this.f5616a.getTextScaleX()), Float.valueOf(this.f5616a.getTextSkewX()), Float.valueOf(this.f5616a.getLetterSpacing()), Integer.valueOf(this.f5616a.getFlags()), this.f5616a.getTextLocales(), this.f5616a.getTypeface(), Boolean.valueOf(this.f5616a.isElegantTextHeight()), this.f5617b, Integer.valueOf(this.f5618c), Integer.valueOf(this.f5619d));
            }
            if (i >= 21) {
                return C1076c.m21855b(Float.valueOf(this.f5616a.getTextSize()), Float.valueOf(this.f5616a.getTextScaleX()), Float.valueOf(this.f5616a.getTextSkewX()), Float.valueOf(this.f5616a.getLetterSpacing()), Integer.valueOf(this.f5616a.getFlags()), this.f5616a.getTextLocale(), this.f5616a.getTypeface(), Boolean.valueOf(this.f5616a.isElegantTextHeight()), this.f5617b, Integer.valueOf(this.f5618c), Integer.valueOf(this.f5619d));
            }
            if (i < 18 && i < 17) {
                return C1076c.m21855b(Float.valueOf(this.f5616a.getTextSize()), Float.valueOf(this.f5616a.getTextScaleX()), Float.valueOf(this.f5616a.getTextSkewX()), Integer.valueOf(this.f5616a.getFlags()), this.f5616a.getTypeface(), this.f5617b, Integer.valueOf(this.f5618c), Integer.valueOf(this.f5619d));
            }
            return C1076c.m21855b(Float.valueOf(this.f5616a.getTextSize()), Float.valueOf(this.f5616a.getTextScaleX()), Float.valueOf(this.f5616a.getTextSkewX()), Integer.valueOf(this.f5616a.getFlags()), this.f5616a.getTextLocale(), this.f5616a.getTypeface(), this.f5617b, Integer.valueOf(this.f5618c), Integer.valueOf(this.f5619d));
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x00df  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public String toString() {
            StringBuilder sb;
            Object textLocale;
            StringBuilder sb2 = new StringBuilder("{");
            sb2.append("textSize=" + this.f5616a.getTextSize());
            sb2.append(", textScaleX=" + this.f5616a.getTextScaleX());
            sb2.append(", textSkewX=" + this.f5616a.getTextSkewX());
            int i = Build.VERSION.SDK_INT;
            if (i >= 21) {
                sb2.append(", letterSpacing=" + this.f5616a.getLetterSpacing());
                sb2.append(", elegantTextHeight=" + this.f5616a.isElegantTextHeight());
            }
            if (i < 24) {
                if (i >= 17) {
                    sb = new StringBuilder();
                    sb.append(", textLocale=");
                    textLocale = this.f5616a.getTextLocale();
                }
                sb2.append(", typeface=" + this.f5616a.getTypeface());
                if (i >= 26) {
                    sb2.append(", variationSettings=" + this.f5616a.getFontVariationSettings());
                }
                sb2.append(", textDir=" + this.f5617b);
                sb2.append(", breakStrategy=" + this.f5618c);
                sb2.append(", hyphenationFrequency=" + this.f5619d);
                sb2.append("}");
                return sb2.toString();
            }
            sb = new StringBuilder();
            sb.append(", textLocale=");
            textLocale = this.f5616a.getTextLocales();
            sb.append(textLocale);
            sb2.append(sb.toString());
            sb2.append(", typeface=" + this.f5616a.getTypeface());
            if (i >= 26) {
            }
            sb2.append(", textDir=" + this.f5617b);
            sb2.append(", breakStrategy=" + this.f5618c);
            sb2.append(", hyphenationFrequency=" + this.f5619d);
            sb2.append("}");
            return sb2.toString();
        }
    }

    /* renamed from: a */
    public C1063a m21877a() {
        return this.f5614c;
    }

    /* renamed from: b */
    public PrecomputedText m21876b() {
        Spannable spannable = this.f5613b;
        if (spannable instanceof PrecomputedText) {
            return (PrecomputedText) spannable;
        }
        return null;
    }

    @Override // java.lang.CharSequence
    public char charAt(int i) {
        return this.f5613b.charAt(i);
    }

    @Override // android.text.Spanned
    public int getSpanEnd(Object obj) {
        return this.f5613b.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public int getSpanFlags(Object obj) {
        return this.f5613b.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public int getSpanStart(Object obj) {
        return this.f5613b.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    @SuppressLint({"NewApi"})
    public <T> T[] getSpans(int i, int i2, Class<T> cls) {
        return Build.VERSION.SDK_INT >= 29 ? (T[]) this.f5615d.getSpans(i, i2, cls) : (T[]) this.f5613b.getSpans(i, i2, cls);
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.f5613b.length();
    }

    @Override // android.text.Spanned
    public int nextSpanTransition(int i, int i2, Class cls) {
        return this.f5613b.nextSpanTransition(i, i2, cls);
    }

    @Override // android.text.Spannable
    @SuppressLint({"NewApi"})
    public void removeSpan(Object obj) {
        if (!(obj instanceof MetricAffectingSpan)) {
            if (Build.VERSION.SDK_INT >= 29) {
                this.f5615d.removeSpan(obj);
                return;
            } else {
                this.f5613b.removeSpan(obj);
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
                this.f5615d.setSpan(obj, i, i2, i3);
                return;
            } else {
                this.f5613b.setSpan(obj, i, i2, i3);
                return;
            }
        }
        throw new IllegalArgumentException("MetricAffectingSpan can not be set to PrecomputedText.");
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i, int i2) {
        return this.f5613b.subSequence(i, i2);
    }

    @Override // java.lang.CharSequence
    public String toString() {
        return this.f5613b.toString();
    }
}

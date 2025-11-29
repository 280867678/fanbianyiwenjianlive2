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
import p006b.p028g.p037k.C1058c;

/* renamed from: b.g.j.c */
/* loaded from: classes.dex */
public class C1044c implements Spannable {

    /* renamed from: a */
    private static final Object f5606a = new Object();

    /* renamed from: b */
    private final Spannable f5607b;

    /* renamed from: c */
    private final C1045a f5608c;

    /* renamed from: d */
    private final PrecomputedText f5609d;

    /* renamed from: b.g.j.c$a */
    /* loaded from: classes.dex */
    public static final class C1045a {

        /* renamed from: a */
        private final TextPaint f5610a;

        /* renamed from: b */
        private final TextDirectionHeuristic f5611b;

        /* renamed from: c */
        private final int f5612c;

        /* renamed from: d */
        private final int f5613d;

        /* renamed from: e */
        final PrecomputedText.Params f5614e;

        /* renamed from: b.g.j.c$a$a */
        /* loaded from: classes.dex */
        public static class C1046a {

            /* renamed from: a */
            private final TextPaint f5615a;

            /* renamed from: b */
            private TextDirectionHeuristic f5616b;

            /* renamed from: c */
            private int f5617c;

            /* renamed from: d */
            private int f5618d;

            public C1046a(TextPaint textPaint) {
                this.f5615a = textPaint;
                int i = Build.VERSION.SDK_INT;
                if (i >= 23) {
                    this.f5617c = 1;
                    this.f5618d = 1;
                } else {
                    this.f5618d = 0;
                    this.f5617c = 0;
                }
                this.f5616b = i >= 18 ? TextDirectionHeuristics.FIRSTSTRONG_LTR : null;
            }

            /* renamed from: a */
            public C1045a mo5901a() {
                return new C1045a(this.f5615a, this.f5616b, this.f5617c, this.f5618d);
            }

            /* renamed from: b */
            public C1046a mo5902b(int i) {
                this.f5617c = i;
                return this;
            }

            /* renamed from: c */
            public C1046a mo5903c(int i) {
                this.f5618d = i;
                return this;
            }

            /* renamed from: d */
            public C1046a mo5904d(TextDirectionHeuristic textDirectionHeuristic) {
                this.f5616b = textDirectionHeuristic;
                return this;
            }
        }

        public C1045a(PrecomputedText.Params params) {
            this.f5610a = params.getTextPaint();
            this.f5611b = params.getTextDirection();
            this.f5612c = params.getBreakStrategy();
            this.f5613d = params.getHyphenationFrequency();
            this.f5614e = Build.VERSION.SDK_INT < 29 ? null : params;
        }

        @SuppressLint({"NewApi"})
        C1045a(TextPaint textPaint, TextDirectionHeuristic textDirectionHeuristic, int i, int i2) {
            this.f5614e = Build.VERSION.SDK_INT >= 29 ? new PrecomputedText.Params.Builder(textPaint).setBreakStrategy(i).setHyphenationFrequency(i2).setTextDirection(textDirectionHeuristic).build() : null;
            this.f5610a = textPaint;
            this.f5611b = textDirectionHeuristic;
            this.f5612c = i;
            this.f5613d = i2;
        }

        /* renamed from: a */
        public boolean mo5893a(C1045a c1045a) {
            int i = Build.VERSION.SDK_INT;
            if ((i < 23 || (this.f5612c == c1045a.mo5894b() && this.f5613d == c1045a.mo5895c())) && this.f5610a.getTextSize() == c1045a.mo5897e().getTextSize() && this.f5610a.getTextScaleX() == c1045a.mo5897e().getTextScaleX() && this.f5610a.getTextSkewX() == c1045a.mo5897e().getTextSkewX()) {
                if ((i >= 21 && (this.f5610a.getLetterSpacing() != c1045a.mo5897e().getLetterSpacing() || !TextUtils.equals(this.f5610a.getFontFeatureSettings(), c1045a.mo5897e().getFontFeatureSettings()))) || this.f5610a.getFlags() != c1045a.mo5897e().getFlags()) {
                    return false;
                }
                if (i >= 24) {
                    if (!this.f5610a.getTextLocales().equals(c1045a.mo5897e().getTextLocales())) {
                        return false;
                    }
                } else if (i >= 17 && !this.f5610a.getTextLocale().equals(c1045a.mo5897e().getTextLocale())) {
                    return false;
                }
                return this.f5610a.getTypeface() == null ? c1045a.mo5897e().getTypeface() == null : this.f5610a.getTypeface().equals(c1045a.mo5897e().getTypeface());
            }
            return false;
        }

        /* renamed from: b */
        public int mo5894b() {
            return this.f5612c;
        }

        /* renamed from: c */
        public int mo5895c() {
            return this.f5613d;
        }

        /* renamed from: d */
        public TextDirectionHeuristic mo5896d() {
            return this.f5611b;
        }

        /* renamed from: e */
        public TextPaint mo5897e() {
            return this.f5610a;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof C1045a)) {
                return false;
            }
            C1045a c1045a = (C1045a) obj;
            if (!mo5893a(c1045a)) {
                return false;
            }
            return Build.VERSION.SDK_INT < 18 || this.f5611b == c1045a.mo5896d();
        }

        public int hashCode() {
            int i = Build.VERSION.SDK_INT;
            if (i >= 24) {
                return C1058c.m5955b(Float.valueOf(this.f5610a.getTextSize()), Float.valueOf(this.f5610a.getTextScaleX()), Float.valueOf(this.f5610a.getTextSkewX()), Float.valueOf(this.f5610a.getLetterSpacing()), Integer.valueOf(this.f5610a.getFlags()), this.f5610a.getTextLocales(), this.f5610a.getTypeface(), Boolean.valueOf(this.f5610a.isElegantTextHeight()), this.f5611b, Integer.valueOf(this.f5612c), Integer.valueOf(this.f5613d));
            }
            if (i >= 21) {
                return C1058c.m5955b(Float.valueOf(this.f5610a.getTextSize()), Float.valueOf(this.f5610a.getTextScaleX()), Float.valueOf(this.f5610a.getTextSkewX()), Float.valueOf(this.f5610a.getLetterSpacing()), Integer.valueOf(this.f5610a.getFlags()), this.f5610a.getTextLocale(), this.f5610a.getTypeface(), Boolean.valueOf(this.f5610a.isElegantTextHeight()), this.f5611b, Integer.valueOf(this.f5612c), Integer.valueOf(this.f5613d));
            }
            if (i < 18 && i < 17) {
                return C1058c.m5955b(Float.valueOf(this.f5610a.getTextSize()), Float.valueOf(this.f5610a.getTextScaleX()), Float.valueOf(this.f5610a.getTextSkewX()), Integer.valueOf(this.f5610a.getFlags()), this.f5610a.getTypeface(), this.f5611b, Integer.valueOf(this.f5612c), Integer.valueOf(this.f5613d));
            }
            return C1058c.m5955b(Float.valueOf(this.f5610a.getTextSize()), Float.valueOf(this.f5610a.getTextScaleX()), Float.valueOf(this.f5610a.getTextSkewX()), Integer.valueOf(this.f5610a.getFlags()), this.f5610a.getTextLocale(), this.f5610a.getTypeface(), this.f5611b, Integer.valueOf(this.f5612c), Integer.valueOf(this.f5613d));
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x00df  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public String toString() {
            StringBuilder sb;
            Object textLocale;
            StringBuilder sb2 = new StringBuilder("{");
            sb2.append("textSize=" + this.f5610a.getTextSize());
            sb2.append(", textScaleX=" + this.f5610a.getTextScaleX());
            sb2.append(", textSkewX=" + this.f5610a.getTextSkewX());
            int i = Build.VERSION.SDK_INT;
            if (i >= 21) {
                sb2.append(", letterSpacing=" + this.f5610a.getLetterSpacing());
                sb2.append(", elegantTextHeight=" + this.f5610a.isElegantTextHeight());
            }
            if (i < 24) {
                if (i >= 17) {
                    sb = new StringBuilder();
                    sb.append(", textLocale=");
                    textLocale = this.f5610a.getTextLocale();
                }
                sb2.append(", typeface=" + this.f5610a.getTypeface());
                if (i >= 26) {
                    sb2.append(", variationSettings=" + this.f5610a.getFontVariationSettings());
                }
                sb2.append(", textDir=" + this.f5611b);
                sb2.append(", breakStrategy=" + this.f5612c);
                sb2.append(", hyphenationFrequency=" + this.f5613d);
                sb2.append("}");
                return sb2.toString();
            }
            sb = new StringBuilder();
            sb.append(", textLocale=");
            textLocale = this.f5610a.getTextLocales();
            sb.append(textLocale);
            sb2.append(sb.toString());
            sb2.append(", typeface=" + this.f5610a.getTypeface());
            if (i >= 26) {
            }
            sb2.append(", textDir=" + this.f5611b);
            sb2.append(", breakStrategy=" + this.f5612c);
            sb2.append(", hyphenationFrequency=" + this.f5613d);
            sb2.append("}");
            return sb2.toString();
        }
    }

    /* renamed from: a */
    public C1045a mo5880a() {
        return this.f5608c;
    }

    /* renamed from: b */
    public PrecomputedText mo5881b() {
        Spannable spannable = this.f5607b;
        if (spannable instanceof PrecomputedText) {
            return (PrecomputedText) spannable;
        }
        return null;
    }

    @Override // java.lang.CharSequence
    public char charAt(int i) {
        return this.f5607b.charAt(i);
    }

    @Override // android.text.Spanned
    public int getSpanEnd(Object obj) {
        return this.f5607b.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public int getSpanFlags(Object obj) {
        return this.f5607b.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public int getSpanStart(Object obj) {
        return this.f5607b.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    @SuppressLint({"NewApi"})
    public <T> T[] getSpans(int i, int i2, Class<T> cls) {
        return Build.VERSION.SDK_INT >= 29 ? (T[]) this.f5609d.getSpans(i, i2, cls) : (T[]) this.f5607b.getSpans(i, i2, cls);
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.f5607b.length();
    }

    @Override // android.text.Spanned
    public int nextSpanTransition(int i, int i2, Class cls) {
        return this.f5607b.nextSpanTransition(i, i2, cls);
    }

    @Override // android.text.Spannable
    @SuppressLint({"NewApi"})
    public void removeSpan(Object obj) {
        if (!(obj instanceof MetricAffectingSpan)) {
            if (Build.VERSION.SDK_INT >= 29) {
                this.f5609d.removeSpan(obj);
                return;
            } else {
                this.f5607b.removeSpan(obj);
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
                this.f5609d.setSpan(obj, i, i2, i3);
                return;
            } else {
                this.f5607b.setSpan(obj, i, i2, i3);
                return;
            }
        }
        throw new IllegalArgumentException("MetricAffectingSpan can not be set to PrecomputedText.");
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i, int i2) {
        return this.f5607b.subSequence(i, i2);
    }

    @Override // java.lang.CharSequence
    public String toString() {
        return this.f5607b.toString();
    }
}

package android.support.p025v4.p032e;

import android.os.Build;
import android.support.p025v4.p033f.ObjectsCompat;
import android.text.PrecomputedText;
import android.text.Spannable;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.MetricAffectingSpan;
import java.util.concurrent.Executor;

/* renamed from: android.support.v4.e.b */
/* loaded from: classes.dex */
public class PrecomputedTextCompat implements Spannable {

    /* renamed from: a */
    private static final Object f2004a = new Object();

    /* renamed from: b */
    private static Executor f2005b = null;

    /* renamed from: c */
    private final Spannable f2006c;

    /* renamed from: d */
    private final C0342a f2007d;

    /* renamed from: e */
    private final PrecomputedText f2008e;

    /* compiled from: PrecomputedTextCompat.java */
    /* renamed from: android.support.v4.e.b$a */
    /* loaded from: classes.dex */
    public static final class C0342a {

        /* renamed from: a */
        final PrecomputedText.Params f2009a;

        /* renamed from: b */
        private final TextPaint f2010b;

        /* renamed from: c */
        private final TextDirectionHeuristic f2011c;

        /* renamed from: d */
        private final int f2012d;

        /* renamed from: e */
        private final int f2013e;

        /* compiled from: PrecomputedTextCompat.java */
        /* renamed from: android.support.v4.e.b$a$a */
        /* loaded from: classes.dex */
        public static class C0343a {

            /* renamed from: a */
            private final TextPaint f2014a;

            /* renamed from: b */
            private TextDirectionHeuristic f2015b;

            /* renamed from: c */
            private int f2016c;

            /* renamed from: d */
            private int f2017d;

            public C0343a(TextPaint textPaint) {
                this.f2014a = textPaint;
                if (Build.VERSION.SDK_INT >= 23) {
                    this.f2016c = 1;
                    this.f2017d = 1;
                } else {
                    this.f2017d = 0;
                    this.f2016c = 0;
                }
                if (Build.VERSION.SDK_INT >= 18) {
                    this.f2015b = TextDirectionHeuristics.FIRSTSTRONG_LTR;
                } else {
                    this.f2015b = null;
                }
            }

            /* renamed from: a */
            public C0343a m24339a(int i) {
                this.f2016c = i;
                return this;
            }

            /* renamed from: b */
            public C0343a m24337b(int i) {
                this.f2017d = i;
                return this;
            }

            /* renamed from: a */
            public C0343a m24338a(TextDirectionHeuristic textDirectionHeuristic) {
                this.f2015b = textDirectionHeuristic;
                return this;
            }

            /* renamed from: a */
            public C0342a m24340a() {
                return new C0342a(this.f2014a, this.f2015b, this.f2016c, this.f2017d);
            }
        }

        C0342a(TextPaint textPaint, TextDirectionHeuristic textDirectionHeuristic, int i, int i2) {
            if (Build.VERSION.SDK_INT >= 28) {
                this.f2009a = new PrecomputedText.Params.Builder(textPaint).setBreakStrategy(i).setHyphenationFrequency(i2).setTextDirection(textDirectionHeuristic).build();
            } else {
                this.f2009a = null;
            }
            this.f2010b = textPaint;
            this.f2011c = textDirectionHeuristic;
            this.f2012d = i;
            this.f2013e = i2;
        }

        public C0342a(PrecomputedText.Params params) {
            this.f2010b = params.getTextPaint();
            this.f2011c = params.getTextDirection();
            this.f2012d = params.getBreakStrategy();
            this.f2013e = params.getHyphenationFrequency();
            this.f2009a = params;
        }

        /* renamed from: a */
        public TextPaint m24344a() {
            return this.f2010b;
        }

        /* renamed from: b */
        public TextDirectionHeuristic m24343b() {
            return this.f2011c;
        }

        /* renamed from: c */
        public int m24342c() {
            return this.f2012d;
        }

        /* renamed from: d */
        public int m24341d() {
            return this.f2013e;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj == null || !(obj instanceof C0342a)) {
                return false;
            }
            C0342a aVar = (C0342a) obj;
            PrecomputedText.Params params = this.f2009a;
            if (params != null) {
                return params.equals(aVar.f2009a);
            }
            if (Build.VERSION.SDK_INT >= 23 && (this.f2012d != aVar.m24342c() || this.f2013e != aVar.m24341d())) {
                return false;
            }
            if ((Build.VERSION.SDK_INT >= 18 && this.f2011c != aVar.m24343b()) || this.f2010b.getTextSize() != aVar.m24344a().getTextSize() || this.f2010b.getTextScaleX() != aVar.m24344a().getTextScaleX() || this.f2010b.getTextSkewX() != aVar.m24344a().getTextSkewX()) {
                return false;
            }
            if ((Build.VERSION.SDK_INT >= 21 && (this.f2010b.getLetterSpacing() != aVar.m24344a().getLetterSpacing() || !TextUtils.equals(this.f2010b.getFontFeatureSettings(), aVar.m24344a().getFontFeatureSettings()))) || this.f2010b.getFlags() != aVar.m24344a().getFlags()) {
                return false;
            }
            if (Build.VERSION.SDK_INT >= 24) {
                if (!this.f2010b.getTextLocales().equals(aVar.m24344a().getTextLocales())) {
                    return false;
                }
            } else if (Build.VERSION.SDK_INT >= 17 && !this.f2010b.getTextLocale().equals(aVar.m24344a().getTextLocale())) {
                return false;
            }
            if (this.f2010b.getTypeface() == null) {
                if (aVar.m24344a().getTypeface() != null) {
                    return false;
                }
            } else if (!this.f2010b.getTypeface().equals(aVar.m24344a().getTypeface())) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            if (Build.VERSION.SDK_INT >= 24) {
                return ObjectsCompat.m24268a(Float.valueOf(this.f2010b.getTextSize()), Float.valueOf(this.f2010b.getTextScaleX()), Float.valueOf(this.f2010b.getTextSkewX()), Float.valueOf(this.f2010b.getLetterSpacing()), Integer.valueOf(this.f2010b.getFlags()), this.f2010b.getTextLocales(), this.f2010b.getTypeface(), Boolean.valueOf(this.f2010b.isElegantTextHeight()), this.f2011c, Integer.valueOf(this.f2012d), Integer.valueOf(this.f2013e));
            }
            if (Build.VERSION.SDK_INT >= 21) {
                return ObjectsCompat.m24268a(Float.valueOf(this.f2010b.getTextSize()), Float.valueOf(this.f2010b.getTextScaleX()), Float.valueOf(this.f2010b.getTextSkewX()), Float.valueOf(this.f2010b.getLetterSpacing()), Integer.valueOf(this.f2010b.getFlags()), this.f2010b.getTextLocale(), this.f2010b.getTypeface(), Boolean.valueOf(this.f2010b.isElegantTextHeight()), this.f2011c, Integer.valueOf(this.f2012d), Integer.valueOf(this.f2013e));
            }
            if (Build.VERSION.SDK_INT >= 18) {
                return ObjectsCompat.m24268a(Float.valueOf(this.f2010b.getTextSize()), Float.valueOf(this.f2010b.getTextScaleX()), Float.valueOf(this.f2010b.getTextSkewX()), Integer.valueOf(this.f2010b.getFlags()), this.f2010b.getTextLocale(), this.f2010b.getTypeface(), this.f2011c, Integer.valueOf(this.f2012d), Integer.valueOf(this.f2013e));
            }
            if (Build.VERSION.SDK_INT >= 17) {
                return ObjectsCompat.m24268a(Float.valueOf(this.f2010b.getTextSize()), Float.valueOf(this.f2010b.getTextScaleX()), Float.valueOf(this.f2010b.getTextSkewX()), Integer.valueOf(this.f2010b.getFlags()), this.f2010b.getTextLocale(), this.f2010b.getTypeface(), this.f2011c, Integer.valueOf(this.f2012d), Integer.valueOf(this.f2013e));
            }
            return ObjectsCompat.m24268a(Float.valueOf(this.f2010b.getTextSize()), Float.valueOf(this.f2010b.getTextScaleX()), Float.valueOf(this.f2010b.getTextSkewX()), Integer.valueOf(this.f2010b.getFlags()), this.f2010b.getTypeface(), this.f2011c, Integer.valueOf(this.f2012d), Integer.valueOf(this.f2013e));
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("{");
            sb.append("textSize=" + this.f2010b.getTextSize());
            sb.append(", textScaleX=" + this.f2010b.getTextScaleX());
            sb.append(", textSkewX=" + this.f2010b.getTextSkewX());
            if (Build.VERSION.SDK_INT >= 21) {
                sb.append(", letterSpacing=" + this.f2010b.getLetterSpacing());
                sb.append(", elegantTextHeight=" + this.f2010b.isElegantTextHeight());
            }
            if (Build.VERSION.SDK_INT >= 24) {
                sb.append(", textLocale=" + this.f2010b.getTextLocales());
            } else if (Build.VERSION.SDK_INT >= 17) {
                sb.append(", textLocale=" + this.f2010b.getTextLocale());
            }
            sb.append(", typeface=" + this.f2010b.getTypeface());
            if (Build.VERSION.SDK_INT >= 26) {
                sb.append(", variationSettings=" + this.f2010b.getFontVariationSettings());
            }
            sb.append(", textDir=" + this.f2011c);
            sb.append(", breakStrategy=" + this.f2012d);
            sb.append(", hyphenationFrequency=" + this.f2013e);
            sb.append("}");
            return sb.toString();
        }
    }

    /* renamed from: a */
    public PrecomputedText m24346a() {
        Spannable spannable = this.f2006c;
        if (spannable instanceof PrecomputedText) {
            return (PrecomputedText) spannable;
        }
        return null;
    }

    /* renamed from: b */
    public C0342a m24345b() {
        return this.f2007d;
    }

    @Override // android.text.Spannable
    public void setSpan(Object obj, int i, int i2, int i3) {
        if (obj instanceof MetricAffectingSpan) {
            throw new IllegalArgumentException("MetricAffectingSpan can not be set to PrecomputedText.");
        } else if (Build.VERSION.SDK_INT >= 28) {
            this.f2008e.setSpan(obj, i, i2, i3);
        } else {
            this.f2006c.setSpan(obj, i, i2, i3);
        }
    }

    @Override // android.text.Spannable
    public void removeSpan(Object obj) {
        if (obj instanceof MetricAffectingSpan) {
            throw new IllegalArgumentException("MetricAffectingSpan can not be removed from PrecomputedText.");
        } else if (Build.VERSION.SDK_INT >= 28) {
            this.f2008e.removeSpan(obj);
        } else {
            this.f2006c.removeSpan(obj);
        }
    }

    @Override // android.text.Spanned
    public <T> T[] getSpans(int i, int i2, Class<T> cls) {
        if (Build.VERSION.SDK_INT >= 28) {
            return (T[]) this.f2008e.getSpans(i, i2, cls);
        }
        return (T[]) this.f2006c.getSpans(i, i2, cls);
    }

    @Override // android.text.Spanned
    public int getSpanStart(Object obj) {
        return this.f2006c.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public int getSpanEnd(Object obj) {
        return this.f2006c.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public int getSpanFlags(Object obj) {
        return this.f2006c.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public int nextSpanTransition(int i, int i2, Class cls) {
        return this.f2006c.nextSpanTransition(i, i2, cls);
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.f2006c.length();
    }

    @Override // java.lang.CharSequence
    public char charAt(int i) {
        return this.f2006c.charAt(i);
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i, int i2) {
        return this.f2006c.subSequence(i, i2);
    }

    @Override // java.lang.CharSequence
    public String toString() {
        return this.f2006c.toString();
    }
}

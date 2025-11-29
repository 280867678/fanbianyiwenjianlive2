package a.h.h;

import a.h.b.g;
import android.annotation.SuppressLint;
import android.os.Build;
import android.text.PrecomputedText;
import android.text.Spannable;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.MetricAffectingSpan;

/* loaded from: classes.dex */
public class b implements Spannable {

    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final TextPaint f874a;

        /* renamed from: b  reason: collision with root package name */
        public final TextDirectionHeuristic f875b;

        /* renamed from: c  reason: collision with root package name */
        public final int f876c;

        /* renamed from: d  reason: collision with root package name */
        public final int f877d;

        public a(PrecomputedText.Params params) {
            this.f874a = params.getTextPaint();
            this.f875b = params.getTextDirection();
            this.f876c = params.getBreakStrategy();
            this.f877d = params.getHyphenationFrequency();
            int i = Build.VERSION.SDK_INT;
        }

        @SuppressLint({"NewApi"})
        public a(TextPaint textPaint, TextDirectionHeuristic textDirectionHeuristic, int i, int i2) {
            if (Build.VERSION.SDK_INT >= 29) {
                new PrecomputedText.Params.Builder(textPaint).setBreakStrategy(i).setHyphenationFrequency(i2).setTextDirection(textDirectionHeuristic).build();
            }
            this.f874a = textPaint;
            this.f875b = textDirectionHeuristic;
            this.f876c = i;
            this.f877d = i2;
        }

        public boolean a(a aVar) {
            int i = Build.VERSION.SDK_INT;
            if ((i >= 23 && (this.f876c != aVar.f876c || this.f877d != aVar.f877d)) || this.f874a.getTextSize() != aVar.f874a.getTextSize() || this.f874a.getTextScaleX() != aVar.f874a.getTextScaleX() || this.f874a.getTextSkewX() != aVar.f874a.getTextSkewX()) {
                return false;
            }
            if ((i >= 21 && (this.f874a.getLetterSpacing() != aVar.f874a.getLetterSpacing() || !TextUtils.equals(this.f874a.getFontFeatureSettings(), aVar.f874a.getFontFeatureSettings()))) || this.f874a.getFlags() != aVar.f874a.getFlags()) {
                return false;
            }
            if (i >= 24) {
                if (!this.f874a.getTextLocales().equals(aVar.f874a.getTextLocales())) {
                    return false;
                }
            } else if (!this.f874a.getTextLocale().equals(aVar.f874a.getTextLocale())) {
                return false;
            }
            return this.f874a.getTypeface() == null ? aVar.f874a.getTypeface() == null : this.f874a.getTypeface().equals(aVar.f874a.getTypeface());
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (!a(aVar)) {
                return false;
            }
            return Build.VERSION.SDK_INT < 18 || this.f875b == aVar.f875b;
        }

        public int hashCode() {
            int i = Build.VERSION.SDK_INT;
            return i >= 24 ? g.C(Float.valueOf(this.f874a.getTextSize()), Float.valueOf(this.f874a.getTextScaleX()), Float.valueOf(this.f874a.getTextSkewX()), Float.valueOf(this.f874a.getLetterSpacing()), Integer.valueOf(this.f874a.getFlags()), this.f874a.getTextLocales(), this.f874a.getTypeface(), Boolean.valueOf(this.f874a.isElegantTextHeight()), this.f875b, Integer.valueOf(this.f876c), Integer.valueOf(this.f877d)) : i >= 21 ? g.C(Float.valueOf(this.f874a.getTextSize()), Float.valueOf(this.f874a.getTextScaleX()), Float.valueOf(this.f874a.getTextSkewX()), Float.valueOf(this.f874a.getLetterSpacing()), Integer.valueOf(this.f874a.getFlags()), this.f874a.getTextLocale(), this.f874a.getTypeface(), Boolean.valueOf(this.f874a.isElegantTextHeight()), this.f875b, Integer.valueOf(this.f876c), Integer.valueOf(this.f877d)) : i >= 18 ? g.C(Float.valueOf(this.f874a.getTextSize()), Float.valueOf(this.f874a.getTextScaleX()), Float.valueOf(this.f874a.getTextSkewX()), Integer.valueOf(this.f874a.getFlags()), this.f874a.getTextLocale(), this.f874a.getTypeface(), this.f875b, Integer.valueOf(this.f876c), Integer.valueOf(this.f877d)) : g.C(Float.valueOf(this.f874a.getTextSize()), Float.valueOf(this.f874a.getTextScaleX()), Float.valueOf(this.f874a.getTextSkewX()), Integer.valueOf(this.f874a.getFlags()), this.f874a.getTextLocale(), this.f874a.getTypeface(), this.f875b, Integer.valueOf(this.f876c), Integer.valueOf(this.f877d));
        }

        public String toString() {
            Object obj;
            StringBuilder sb;
            StringBuilder sb2 = new StringBuilder("{");
            StringBuilder i = b.a.a.a.a.i("textSize=");
            i.append(this.f874a.getTextSize());
            sb2.append(i.toString());
            sb2.append(", textScaleX=" + this.f874a.getTextScaleX());
            sb2.append(", textSkewX=" + this.f874a.getTextSkewX());
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 21) {
                StringBuilder i3 = b.a.a.a.a.i(", letterSpacing=");
                i3.append(this.f874a.getLetterSpacing());
                sb2.append(i3.toString());
                sb2.append(", elegantTextHeight=" + this.f874a.isElegantTextHeight());
            }
            if (i2 >= 24) {
                sb = b.a.a.a.a.i(", textLocale=");
                obj = this.f874a.getTextLocales();
            } else {
                sb = b.a.a.a.a.i(", textLocale=");
                obj = this.f874a.getTextLocale();
            }
            sb.append(obj);
            sb2.append(sb.toString());
            StringBuilder i4 = b.a.a.a.a.i(", typeface=");
            i4.append(this.f874a.getTypeface());
            sb2.append(i4.toString());
            if (i2 >= 26) {
                StringBuilder i5 = b.a.a.a.a.i(", variationSettings=");
                i5.append(this.f874a.getFontVariationSettings());
                sb2.append(i5.toString());
            }
            StringBuilder i6 = b.a.a.a.a.i(", textDir=");
            i6.append(this.f875b);
            sb2.append(i6.toString());
            sb2.append(", breakStrategy=" + this.f876c);
            sb2.append(", hyphenationFrequency=" + this.f877d);
            sb2.append("}");
            return sb2.toString();
        }
    }

    @Override // java.lang.CharSequence
    public char charAt(int i) {
        throw null;
    }

    @Override // android.text.Spanned
    public int getSpanEnd(Object obj) {
        throw null;
    }

    @Override // android.text.Spanned
    public int getSpanFlags(Object obj) {
        throw null;
    }

    @Override // android.text.Spanned
    public int getSpanStart(Object obj) {
        throw null;
    }

    @Override // android.text.Spanned
    @SuppressLint({"NewApi"})
    public <T> T[] getSpans(int i, int i2, Class<T> cls) {
        int i3 = Build.VERSION.SDK_INT;
        throw null;
    }

    @Override // java.lang.CharSequence
    public int length() {
        throw null;
    }

    @Override // android.text.Spanned
    public int nextSpanTransition(int i, int i2, Class cls) {
        throw null;
    }

    @Override // android.text.Spannable
    @SuppressLint({"NewApi"})
    public void removeSpan(Object obj) {
        if (!(obj instanceof MetricAffectingSpan)) {
            int i = Build.VERSION.SDK_INT;
            throw null;
        }
        throw new IllegalArgumentException("MetricAffectingSpan can not be removed from PrecomputedText.");
    }

    @Override // android.text.Spannable
    @SuppressLint({"NewApi"})
    public void setSpan(Object obj, int i, int i2, int i3) {
        if (!(obj instanceof MetricAffectingSpan)) {
            int i4 = Build.VERSION.SDK_INT;
            throw null;
        }
        throw new IllegalArgumentException("MetricAffectingSpan can not be set to PrecomputedText.");
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i, int i2) {
        throw null;
    }

    @Override // java.lang.CharSequence
    public String toString() {
        throw null;
    }
}

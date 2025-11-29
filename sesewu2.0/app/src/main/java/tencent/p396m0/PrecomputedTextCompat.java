package tencent.p396m0;

import android.annotation.SuppressLint;
import android.os.Build;
import android.text.PrecomputedText;
import android.text.Spannable;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.MetricAffectingSpan;
import java.util.Objects;
import tencent.p583s1.outline;

/* renamed from: tencent.m0.b */
/* loaded from: classes.dex */
public class PrecomputedTextCompat implements Spannable {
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
        if (Build.VERSION.SDK_INT >= 29) {
            throw null;
        }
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
        if (obj instanceof MetricAffectingSpan) {
            throw new IllegalArgumentException("MetricAffectingSpan can not be removed from PrecomputedText.");
        } else if (Build.VERSION.SDK_INT >= 29) {
            throw null;
        } else {
            throw null;
        }
    }

    @Override // android.text.Spannable
    @SuppressLint({"NewApi"})
    public void setSpan(Object obj, int i, int i2, int i3) {
        if (obj instanceof MetricAffectingSpan) {
            throw new IllegalArgumentException("MetricAffectingSpan can not be set to PrecomputedText.");
        } else if (Build.VERSION.SDK_INT >= 29) {
            throw null;
        } else {
            throw null;
        }
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i, int i2) {
        throw null;
    }

    @Override // java.lang.CharSequence
    public String toString() {
        throw null;
    }

    /* compiled from: PrecomputedTextCompat.java */
    /* renamed from: tencent.m0.b$a */
    /* loaded from: classes.dex */
    public static final class C3207a {

        /* renamed from: a */
        public final TextPaint f13622a;

        /* renamed from: b */
        public final TextDirectionHeuristic f13623b;

        /* renamed from: c */
        public final int f13624c;

        /* renamed from: d */
        public final int f13625d;

        @SuppressLint({"NewApi"})
        public C3207a(TextPaint textPaint, TextDirectionHeuristic textDirectionHeuristic, int i, int i2) {
            if (Build.VERSION.SDK_INT >= 29) {
                new PrecomputedText.Params.Builder(textPaint).setBreakStrategy(i).setHyphenationFrequency(i2).setTextDirection(textDirectionHeuristic).build();
            }
            this.f13622a = textPaint;
            this.f13623b = textDirectionHeuristic;
            this.f13624c = i;
            this.f13625d = i2;
        }

        /* renamed from: a */
        public boolean m7081a(C3207a aVar) {
            if (this.f13624c == aVar.f13624c && this.f13625d == aVar.f13625d && this.f13622a.getTextSize() == aVar.f13622a.getTextSize() && this.f13622a.getTextScaleX() == aVar.f13622a.getTextScaleX() && this.f13622a.getTextSkewX() == aVar.f13622a.getTextSkewX() && this.f13622a.getLetterSpacing() == aVar.f13622a.getLetterSpacing() && TextUtils.equals(this.f13622a.getFontFeatureSettings(), aVar.f13622a.getFontFeatureSettings()) && this.f13622a.getFlags() == aVar.f13622a.getFlags() && this.f13622a.getTextLocales().equals(aVar.f13622a.getTextLocales())) {
                return this.f13622a.getTypeface() == null ? aVar.f13622a.getTypeface() == null : this.f13622a.getTypeface().equals(aVar.f13622a.getTypeface());
            }
            return false;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof C3207a)) {
                return false;
            }
            C3207a aVar = (C3207a) obj;
            return m7081a(aVar) && this.f13623b == aVar.f13623b;
        }

        public int hashCode() {
            return Objects.hash(Float.valueOf(this.f13622a.getTextSize()), Float.valueOf(this.f13622a.getTextScaleX()), Float.valueOf(this.f13622a.getTextSkewX()), Float.valueOf(this.f13622a.getLetterSpacing()), Integer.valueOf(this.f13622a.getFlags()), this.f13622a.getTextLocales(), this.f13622a.getTypeface(), Boolean.valueOf(this.f13622a.isElegantTextHeight()), this.f13623b, Integer.valueOf(this.f13624c), Integer.valueOf(this.f13625d));
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("{");
            StringBuilder T = outline.m3646T("textSize=");
            T.append(this.f13622a.getTextSize());
            sb.append(T.toString());
            sb.append(", textScaleX=" + this.f13622a.getTextScaleX());
            sb.append(", textSkewX=" + this.f13622a.getTextSkewX());
            sb.append(", letterSpacing=" + this.f13622a.getLetterSpacing());
            sb.append(", elegantTextHeight=" + this.f13622a.isElegantTextHeight());
            sb.append(", textLocale=" + this.f13622a.getTextLocales());
            sb.append(", typeface=" + this.f13622a.getTypeface());
            sb.append(", variationSettings=" + this.f13622a.getFontVariationSettings());
            sb.append(", textDir=" + this.f13623b);
            sb.append(", breakStrategy=" + this.f13624c);
            sb.append(", hyphenationFrequency=" + this.f13625d);
            sb.append("}");
            return sb.toString();
        }

        public C3207a(PrecomputedText.Params params) {
            this.f13622a = params.getTextPaint();
            this.f13623b = params.getTextDirection();
            this.f13624c = params.getBreakStrategy();
            this.f13625d = params.getHyphenationFrequency();
            int i = Build.VERSION.SDK_INT;
        }
    }
}

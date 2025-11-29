package androidx.core.text;

import android.annotation.SuppressLint;
import android.os.Build;
import android.text.Layout;
import android.text.PrecomputedText;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.MetricAffectingSpan;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.p007os.TraceCompat;
import androidx.core.util.ObjectsCompat;
import androidx.core.util.Preconditions;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;

/* loaded from: classes.dex */
public class PrecomputedTextCompat implements Spannable {

    /* renamed from: a */
    public static final Object f3469a = new Object();
    @NonNull

    /* renamed from: b */
    public static Executor f3470b = null;
    @NonNull

    /* renamed from: c */
    public final Spannable f3471c;
    @NonNull

    /* renamed from: d */
    public final Params f3472d;
    @NonNull

    /* renamed from: e */
    public final int[] f3473e;
    @Nullable

    /* renamed from: f */
    public final PrecomputedText f3474f;

    /* loaded from: classes.dex */
    public static final class Params {
        @NonNull

        /* renamed from: a */
        public final TextPaint f3475a;
        @Nullable

        /* renamed from: b */
        public final TextDirectionHeuristic f3476b;

        /* renamed from: c */
        public final int f3477c;

        /* renamed from: d */
        public final int f3478d;

        /* renamed from: e */
        public final PrecomputedText.Params f3479e;

        /* loaded from: classes.dex */
        public static class Builder {
            @NonNull

            /* renamed from: a */
            public final TextPaint f3480a;

            /* renamed from: b */
            public TextDirectionHeuristic f3481b;

            /* renamed from: c */
            public int f3482c;

            /* renamed from: d */
            public int f3483d;

            public Builder(@NonNull TextPaint textPaint) {
                this.f3480a = textPaint;
                if (Build.VERSION.SDK_INT >= 23) {
                    this.f3482c = 1;
                    this.f3483d = 1;
                } else {
                    this.f3483d = 0;
                    this.f3482c = 0;
                }
                if (Build.VERSION.SDK_INT >= 18) {
                    this.f3481b = TextDirectionHeuristics.FIRSTSTRONG_LTR;
                } else {
                    this.f3481b = null;
                }
            }

            /* renamed from: a */
            public Builder m39805a(int i) {
                this.f3482c = i;
                return this;
            }

            /* renamed from: b */
            public Builder m39803b(int i) {
                this.f3483d = i;
                return this;
            }

            /* renamed from: a */
            public Builder m39804a(@NonNull TextDirectionHeuristic textDirectionHeuristic) {
                this.f3481b = textDirectionHeuristic;
                return this;
            }

            @NonNull
            /* renamed from: a */
            public Params m39806a() {
                return new Params(this.f3480a, this.f3481b, this.f3482c, this.f3483d);
            }
        }

        @SuppressLint({"NewApi"})
        public Params(@NonNull TextPaint textPaint, @NonNull TextDirectionHeuristic textDirectionHeuristic, int i, int i2) {
            if (Build.VERSION.SDK_INT >= 29) {
                this.f3479e = new PrecomputedText.Params.Builder(textPaint).setBreakStrategy(i).setHyphenationFrequency(i2).setTextDirection(textDirectionHeuristic).build();
            } else {
                this.f3479e = null;
            }
            this.f3475a = textPaint;
            this.f3476b = textDirectionHeuristic;
            this.f3477c = i;
            this.f3478d = i2;
        }

        /* renamed from: a */
        public int m39811a() {
            return this.f3477c;
        }

        /* renamed from: b */
        public int m39809b() {
            return this.f3478d;
        }

        @Nullable
        /* renamed from: c */
        public TextDirectionHeuristic m39808c() {
            return this.f3476b;
        }

        @NonNull
        /* renamed from: d */
        public TextPaint m39807d() {
            return this.f3475a;
        }

        public boolean equals(@Nullable Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Params)) {
                return false;
            }
            Params params = (Params) obj;
            if (!m39810a(params)) {
                return false;
            }
            return Build.VERSION.SDK_INT < 18 || this.f3476b == params.m39808c();
        }

        public int hashCode() {
            int i = Build.VERSION.SDK_INT;
            if (i >= 24) {
                return ObjectsCompat.m39790a(Float.valueOf(this.f3475a.getTextSize()), Float.valueOf(this.f3475a.getTextScaleX()), Float.valueOf(this.f3475a.getTextSkewX()), Float.valueOf(this.f3475a.getLetterSpacing()), Integer.valueOf(this.f3475a.getFlags()), this.f3475a.getTextLocales(), this.f3475a.getTypeface(), Boolean.valueOf(this.f3475a.isElegantTextHeight()), this.f3476b, Integer.valueOf(this.f3477c), Integer.valueOf(this.f3478d));
            }
            if (i >= 21) {
                return ObjectsCompat.m39790a(Float.valueOf(this.f3475a.getTextSize()), Float.valueOf(this.f3475a.getTextScaleX()), Float.valueOf(this.f3475a.getTextSkewX()), Float.valueOf(this.f3475a.getLetterSpacing()), Integer.valueOf(this.f3475a.getFlags()), this.f3475a.getTextLocale(), this.f3475a.getTypeface(), Boolean.valueOf(this.f3475a.isElegantTextHeight()), this.f3476b, Integer.valueOf(this.f3477c), Integer.valueOf(this.f3478d));
            }
            if (i >= 18) {
                return ObjectsCompat.m39790a(Float.valueOf(this.f3475a.getTextSize()), Float.valueOf(this.f3475a.getTextScaleX()), Float.valueOf(this.f3475a.getTextSkewX()), Integer.valueOf(this.f3475a.getFlags()), this.f3475a.getTextLocale(), this.f3475a.getTypeface(), this.f3476b, Integer.valueOf(this.f3477c), Integer.valueOf(this.f3478d));
            }
            if (i >= 17) {
                return ObjectsCompat.m39790a(Float.valueOf(this.f3475a.getTextSize()), Float.valueOf(this.f3475a.getTextScaleX()), Float.valueOf(this.f3475a.getTextSkewX()), Integer.valueOf(this.f3475a.getFlags()), this.f3475a.getTextLocale(), this.f3475a.getTypeface(), this.f3476b, Integer.valueOf(this.f3477c), Integer.valueOf(this.f3478d));
            }
            return ObjectsCompat.m39790a(Float.valueOf(this.f3475a.getTextSize()), Float.valueOf(this.f3475a.getTextScaleX()), Float.valueOf(this.f3475a.getTextSkewX()), Integer.valueOf(this.f3475a.getFlags()), this.f3475a.getTypeface(), this.f3476b, Integer.valueOf(this.f3477c), Integer.valueOf(this.f3478d));
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("{");
            sb.append("textSize=" + this.f3475a.getTextSize());
            sb.append(", textScaleX=" + this.f3475a.getTextScaleX());
            sb.append(", textSkewX=" + this.f3475a.getTextSkewX());
            if (Build.VERSION.SDK_INT >= 21) {
                sb.append(", letterSpacing=" + this.f3475a.getLetterSpacing());
                sb.append(", elegantTextHeight=" + this.f3475a.isElegantTextHeight());
            }
            int i = Build.VERSION.SDK_INT;
            if (i >= 24) {
                sb.append(", textLocale=" + this.f3475a.getTextLocales());
            } else if (i >= 17) {
                sb.append(", textLocale=" + this.f3475a.getTextLocale());
            }
            sb.append(", typeface=" + this.f3475a.getTypeface());
            if (Build.VERSION.SDK_INT >= 26) {
                sb.append(", variationSettings=" + this.f3475a.getFontVariationSettings());
            }
            sb.append(", textDir=" + this.f3476b);
            sb.append(", breakStrategy=" + this.f3477c);
            sb.append(", hyphenationFrequency=" + this.f3478d);
            sb.append("}");
            return sb.toString();
        }

        /* renamed from: a */
        public boolean m39810a(@NonNull Params params) {
            if ((Build.VERSION.SDK_INT >= 23 && (this.f3477c != params.m39811a() || this.f3478d != params.m39809b())) || this.f3475a.getTextSize() != params.m39807d().getTextSize() || this.f3475a.getTextScaleX() != params.m39807d().getTextScaleX() || this.f3475a.getTextSkewX() != params.m39807d().getTextSkewX()) {
                return false;
            }
            if ((Build.VERSION.SDK_INT >= 21 && (this.f3475a.getLetterSpacing() != params.m39807d().getLetterSpacing() || !TextUtils.equals(this.f3475a.getFontFeatureSettings(), params.m39807d().getFontFeatureSettings()))) || this.f3475a.getFlags() != params.m39807d().getFlags()) {
                return false;
            }
            int i = Build.VERSION.SDK_INT;
            if (i >= 24) {
                if (!this.f3475a.getTextLocales().equals(params.m39807d().getTextLocales())) {
                    return false;
                }
            } else if (i >= 17 && !this.f3475a.getTextLocale().equals(params.m39807d().getTextLocale())) {
                return false;
            }
            return this.f3475a.getTypeface() == null ? params.m39807d().getTypeface() == null : this.f3475a.getTypeface().equals(params.m39807d().getTypeface());
        }

        public Params(@NonNull PrecomputedText.Params params) {
            this.f3475a = params.getTextPaint();
            this.f3476b = params.getTextDirection();
            this.f3477c = params.getBreakStrategy();
            this.f3478d = params.getHyphenationFrequency();
            this.f3479e = Build.VERSION.SDK_INT < 29 ? null : params;
        }
    }

    /* loaded from: classes.dex */
    private static class PrecomputedTextFutureTask extends FutureTask<PrecomputedTextCompat> {

        /* loaded from: classes.dex */
        private static class PrecomputedTextCallback implements Callable<PrecomputedTextCompat> {

            /* renamed from: a */
            public Params f3484a;

            /* renamed from: b */
            public CharSequence f3485b;

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public PrecomputedTextCompat call() throws Exception {
                return PrecomputedTextCompat.m39813a(this.f3485b, this.f3484a);
            }
        }
    }

    public PrecomputedTextCompat(@NonNull CharSequence charSequence, @NonNull Params params, @NonNull int[] iArr) {
        this.f3471c = new SpannableString(charSequence);
        this.f3472d = params;
        this.f3473e = iArr;
        this.f3474f = null;
    }

    @SuppressLint({"NewApi"})
    /* renamed from: a */
    public static PrecomputedTextCompat m39813a(@NonNull CharSequence charSequence, @NonNull Params params) {
        Preconditions.m39784a(charSequence);
        Preconditions.m39784a(params);
        try {
            TraceCompat.m39886a("PrecomputedText");
            if (Build.VERSION.SDK_INT >= 29 && params.f3479e != null) {
                return new PrecomputedTextCompat(PrecomputedText.create(charSequence, params.f3479e), params);
            }
            ArrayList arrayList = new ArrayList();
            int length = charSequence.length();
            int i = 0;
            while (i < length) {
                int indexOf = TextUtils.indexOf(charSequence, '\n', i, length);
                i = indexOf < 0 ? length : indexOf + 1;
                arrayList.add(Integer.valueOf(i));
            }
            int[] iArr = new int[arrayList.size()];
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                iArr[i2] = ((Integer) arrayList.get(i2)).intValue();
            }
            if (Build.VERSION.SDK_INT >= 23) {
                StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), params.m39807d(), Integer.MAX_VALUE).setBreakStrategy(params.m39811a()).setHyphenationFrequency(params.m39809b()).setTextDirection(params.m39808c()).build();
            } else if (Build.VERSION.SDK_INT >= 21) {
                new StaticLayout(charSequence, params.m39807d(), Integer.MAX_VALUE, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            }
            return new PrecomputedTextCompat(charSequence, params, iArr);
        } finally {
            TraceCompat.m39887a();
        }
    }

    @Nullable
    /* renamed from: b */
    public PrecomputedText m39812b() {
        Spannable spannable = this.f3471c;
        if (spannable instanceof PrecomputedText) {
            return (PrecomputedText) spannable;
        }
        return null;
    }

    @Override // java.lang.CharSequence
    public char charAt(int i) {
        return this.f3471c.charAt(i);
    }

    @Override // android.text.Spanned
    public int getSpanEnd(Object obj) {
        return this.f3471c.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public int getSpanFlags(Object obj) {
        return this.f3471c.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public int getSpanStart(Object obj) {
        return this.f3471c.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    @SuppressLint({"NewApi"})
    public <T> T[] getSpans(int i, int i2, Class<T> cls) {
        if (Build.VERSION.SDK_INT >= 29) {
            return (T[]) this.f3474f.getSpans(i, i2, cls);
        }
        return (T[]) this.f3471c.getSpans(i, i2, cls);
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.f3471c.length();
    }

    @Override // android.text.Spanned
    public int nextSpanTransition(int i, int i2, Class cls) {
        return this.f3471c.nextSpanTransition(i, i2, cls);
    }

    @Override // android.text.Spannable
    @SuppressLint({"NewApi"})
    public void removeSpan(Object obj) {
        if (obj instanceof MetricAffectingSpan) {
            throw new IllegalArgumentException("MetricAffectingSpan can not be removed from PrecomputedText.");
        } else if (Build.VERSION.SDK_INT >= 29) {
            this.f3474f.removeSpan(obj);
        } else {
            this.f3471c.removeSpan(obj);
        }
    }

    @Override // android.text.Spannable
    @SuppressLint({"NewApi"})
    public void setSpan(Object obj, int i, int i2, int i3) {
        if (obj instanceof MetricAffectingSpan) {
            throw new IllegalArgumentException("MetricAffectingSpan can not be set to PrecomputedText.");
        } else if (Build.VERSION.SDK_INT >= 29) {
            this.f3474f.setSpan(obj, i, i2, i3);
        } else {
            this.f3471c.setSpan(obj, i, i2, i3);
        }
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i, int i2) {
        return this.f3471c.subSequence(i, i2);
    }

    @Override // java.lang.CharSequence
    @NonNull
    public String toString() {
        return this.f3471c.toString();
    }

    public PrecomputedTextCompat(@NonNull PrecomputedText precomputedText, @NonNull Params params) {
        this.f3471c = precomputedText;
        this.f3472d = params;
        this.f3473e = null;
        this.f3474f = Build.VERSION.SDK_INT < 29 ? null : precomputedText;
    }

    @NonNull
    /* renamed from: a */
    public Params m39814a() {
        return this.f3472d;
    }
}

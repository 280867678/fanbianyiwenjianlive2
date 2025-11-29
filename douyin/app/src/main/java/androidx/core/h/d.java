package androidx.core.h;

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
import androidx.annotation.GuardedBy;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.UiThread;
import androidx.core.i.e;
import androidx.core.i.i;
import androidx.core.os.n;
import com.alipay.sdk.util.g;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;

/* compiled from: PrecomputedTextCompat.java */
/* loaded from: classes.dex */
public class d implements Spannable {
    private static final char s0 = '\n';
    private static final Object t0 = new Object();
    @NonNull
    @GuardedBy("sLock")
    private static Executor u0;
    @NonNull
    private final Spannable o0;
    @NonNull
    private final a p0;
    @NonNull
    private final int[] q0;
    @Nullable
    private final PrecomputedText r0;

    /* compiled from: PrecomputedTextCompat.java */
    /* loaded from: classes.dex */
    public static final class a {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        private final TextPaint f947a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        private final TextDirectionHeuristic f948b;

        /* renamed from: c  reason: collision with root package name */
        private final int f949c;

        /* renamed from: d  reason: collision with root package name */
        private final int f950d;
        final PrecomputedText.Params e;

        /* compiled from: PrecomputedTextCompat.java */
        /* renamed from: androidx.core.h.d$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static class C0023a {
            @NonNull

            /* renamed from: a  reason: collision with root package name */
            private final TextPaint f951a;

            /* renamed from: b  reason: collision with root package name */
            private TextDirectionHeuristic f952b;

            /* renamed from: c  reason: collision with root package name */
            private int f953c;

            /* renamed from: d  reason: collision with root package name */
            private int f954d;

            public C0023a(@NonNull TextPaint textPaint) {
                this.f951a = textPaint;
                if (Build.VERSION.SDK_INT >= 23) {
                    this.f953c = 1;
                    this.f954d = 1;
                } else {
                    this.f954d = 0;
                    this.f953c = 0;
                }
                if (Build.VERSION.SDK_INT >= 18) {
                    this.f952b = TextDirectionHeuristics.FIRSTSTRONG_LTR;
                } else {
                    this.f952b = null;
                }
            }

            @RequiresApi(23)
            public C0023a a(int i) {
                this.f953c = i;
                return this;
            }

            @RequiresApi(23)
            public C0023a b(int i) {
                this.f954d = i;
                return this;
            }

            @RequiresApi(18)
            public C0023a a(@NonNull TextDirectionHeuristic textDirectionHeuristic) {
                this.f952b = textDirectionHeuristic;
                return this;
            }

            @NonNull
            public a a() {
                return new a(this.f951a, this.f952b, this.f953c, this.f954d);
            }
        }

        @SuppressLint({"NewApi"})
        a(@NonNull TextPaint textPaint, @NonNull TextDirectionHeuristic textDirectionHeuristic, int i, int i2) {
            if (Build.VERSION.SDK_INT >= 29) {
                this.e = new PrecomputedText.Params.Builder(textPaint).setBreakStrategy(i).setHyphenationFrequency(i2).setTextDirection(textDirectionHeuristic).build();
            } else {
                this.e = null;
            }
            this.f947a = textPaint;
            this.f948b = textDirectionHeuristic;
            this.f949c = i;
            this.f950d = i2;
        }

        @RequiresApi(23)
        public int a() {
            return this.f949c;
        }

        @RequiresApi(23)
        public int b() {
            return this.f950d;
        }

        @Nullable
        @RequiresApi(18)
        public TextDirectionHeuristic c() {
            return this.f948b;
        }

        @NonNull
        public TextPaint d() {
            return this.f947a;
        }

        public boolean equals(@Nullable Object obj) {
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
            return Build.VERSION.SDK_INT < 18 || this.f948b == aVar.c();
        }

        public int hashCode() {
            int i = Build.VERSION.SDK_INT;
            if (i >= 24) {
                return e.a(Float.valueOf(this.f947a.getTextSize()), Float.valueOf(this.f947a.getTextScaleX()), Float.valueOf(this.f947a.getTextSkewX()), Float.valueOf(this.f947a.getLetterSpacing()), Integer.valueOf(this.f947a.getFlags()), this.f947a.getTextLocales(), this.f947a.getTypeface(), Boolean.valueOf(this.f947a.isElegantTextHeight()), this.f948b, Integer.valueOf(this.f949c), Integer.valueOf(this.f950d));
            }
            if (i >= 21) {
                return e.a(Float.valueOf(this.f947a.getTextSize()), Float.valueOf(this.f947a.getTextScaleX()), Float.valueOf(this.f947a.getTextSkewX()), Float.valueOf(this.f947a.getLetterSpacing()), Integer.valueOf(this.f947a.getFlags()), this.f947a.getTextLocale(), this.f947a.getTypeface(), Boolean.valueOf(this.f947a.isElegantTextHeight()), this.f948b, Integer.valueOf(this.f949c), Integer.valueOf(this.f950d));
            }
            if (i >= 18) {
                return e.a(Float.valueOf(this.f947a.getTextSize()), Float.valueOf(this.f947a.getTextScaleX()), Float.valueOf(this.f947a.getTextSkewX()), Integer.valueOf(this.f947a.getFlags()), this.f947a.getTextLocale(), this.f947a.getTypeface(), this.f948b, Integer.valueOf(this.f949c), Integer.valueOf(this.f950d));
            }
            if (i >= 17) {
                return e.a(Float.valueOf(this.f947a.getTextSize()), Float.valueOf(this.f947a.getTextScaleX()), Float.valueOf(this.f947a.getTextSkewX()), Integer.valueOf(this.f947a.getFlags()), this.f947a.getTextLocale(), this.f947a.getTypeface(), this.f948b, Integer.valueOf(this.f949c), Integer.valueOf(this.f950d));
            }
            return e.a(Float.valueOf(this.f947a.getTextSize()), Float.valueOf(this.f947a.getTextScaleX()), Float.valueOf(this.f947a.getTextSkewX()), Integer.valueOf(this.f947a.getFlags()), this.f947a.getTypeface(), this.f948b, Integer.valueOf(this.f949c), Integer.valueOf(this.f950d));
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("{");
            sb.append("textSize=" + this.f947a.getTextSize());
            sb.append(", textScaleX=" + this.f947a.getTextScaleX());
            sb.append(", textSkewX=" + this.f947a.getTextSkewX());
            if (Build.VERSION.SDK_INT >= 21) {
                sb.append(", letterSpacing=" + this.f947a.getLetterSpacing());
                sb.append(", elegantTextHeight=" + this.f947a.isElegantTextHeight());
            }
            int i = Build.VERSION.SDK_INT;
            if (i >= 24) {
                sb.append(", textLocale=" + this.f947a.getTextLocales());
            } else if (i >= 17) {
                sb.append(", textLocale=" + this.f947a.getTextLocale());
            }
            sb.append(", typeface=" + this.f947a.getTypeface());
            if (Build.VERSION.SDK_INT >= 26) {
                sb.append(", variationSettings=" + this.f947a.getFontVariationSettings());
            }
            sb.append(", textDir=" + this.f948b);
            sb.append(", breakStrategy=" + this.f949c);
            sb.append(", hyphenationFrequency=" + this.f950d);
            sb.append(g.f3195d);
            return sb.toString();
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public boolean a(@NonNull a aVar) {
            if ((Build.VERSION.SDK_INT >= 23 && (this.f949c != aVar.a() || this.f950d != aVar.b())) || this.f947a.getTextSize() != aVar.d().getTextSize() || this.f947a.getTextScaleX() != aVar.d().getTextScaleX() || this.f947a.getTextSkewX() != aVar.d().getTextSkewX()) {
                return false;
            }
            if ((Build.VERSION.SDK_INT >= 21 && (this.f947a.getLetterSpacing() != aVar.d().getLetterSpacing() || !TextUtils.equals(this.f947a.getFontFeatureSettings(), aVar.d().getFontFeatureSettings()))) || this.f947a.getFlags() != aVar.d().getFlags()) {
                return false;
            }
            int i = Build.VERSION.SDK_INT;
            if (i >= 24) {
                if (!this.f947a.getTextLocales().equals(aVar.d().getTextLocales())) {
                    return false;
                }
            } else if (i >= 17 && !this.f947a.getTextLocale().equals(aVar.d().getTextLocale())) {
                return false;
            }
            return this.f947a.getTypeface() == null ? aVar.d().getTypeface() == null : this.f947a.getTypeface().equals(aVar.d().getTypeface());
        }

        @RequiresApi(28)
        public a(@NonNull PrecomputedText.Params params) {
            this.f947a = params.getTextPaint();
            this.f948b = params.getTextDirection();
            this.f949c = params.getBreakStrategy();
            this.f950d = params.getHyphenationFrequency();
            this.e = Build.VERSION.SDK_INT < 29 ? null : params;
        }
    }

    /* compiled from: PrecomputedTextCompat.java */
    /* loaded from: classes.dex */
    private static class b extends FutureTask<d> {

        /* compiled from: PrecomputedTextCompat.java */
        /* loaded from: classes.dex */
        private static class a implements Callable<d> {

            /* renamed from: a  reason: collision with root package name */
            private a f955a;

            /* renamed from: b  reason: collision with root package name */
            private CharSequence f956b;

            a(@NonNull a aVar, @NonNull CharSequence charSequence) {
                this.f955a = aVar;
                this.f956b = charSequence;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public d call() throws Exception {
                return d.a(this.f956b, this.f955a);
            }
        }

        b(@NonNull a aVar, @NonNull CharSequence charSequence) {
            super(new a(aVar, charSequence));
        }
    }

    private d(@NonNull CharSequence charSequence, @NonNull a aVar, @NonNull int[] iArr) {
        this.o0 = new SpannableString(charSequence);
        this.p0 = aVar;
        this.q0 = iArr;
        this.r0 = null;
    }

    @SuppressLint({"NewApi"})
    public static d a(@NonNull CharSequence charSequence, @NonNull a aVar) {
        i.a(charSequence);
        i.a(aVar);
        try {
            n.a("PrecomputedText");
            if (Build.VERSION.SDK_INT >= 29 && aVar.e != null) {
                return new d(PrecomputedText.create(charSequence, aVar.e), aVar);
            }
            ArrayList arrayList = new ArrayList();
            int length = charSequence.length();
            int i = 0;
            while (i < length) {
                int indexOf = TextUtils.indexOf(charSequence, (char) s0, i, length);
                i = indexOf < 0 ? length : indexOf + 1;
                arrayList.add(Integer.valueOf(i));
            }
            int[] iArr = new int[arrayList.size()];
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                iArr[i2] = ((Integer) arrayList.get(i2)).intValue();
            }
            if (Build.VERSION.SDK_INT >= 23) {
                StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), aVar.d(), Integer.MAX_VALUE).setBreakStrategy(aVar.a()).setHyphenationFrequency(aVar.b()).setTextDirection(aVar.c()).build();
            } else if (Build.VERSION.SDK_INT >= 21) {
                new StaticLayout(charSequence, aVar.d(), Integer.MAX_VALUE, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            }
            return new d(charSequence, aVar, iArr);
        } finally {
            n.a();
        }
    }

    @NonNull
    public a b() {
        return this.p0;
    }

    @Nullable
    @RequiresApi(28)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public PrecomputedText c() {
        Spannable spannable = this.o0;
        if (spannable instanceof PrecomputedText) {
            return (PrecomputedText) spannable;
        }
        return null;
    }

    @Override // java.lang.CharSequence
    public char charAt(int i) {
        return this.o0.charAt(i);
    }

    @Override // android.text.Spanned
    public int getSpanEnd(Object obj) {
        return this.o0.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public int getSpanFlags(Object obj) {
        return this.o0.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public int getSpanStart(Object obj) {
        return this.o0.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    @SuppressLint({"NewApi"})
    public <T> T[] getSpans(int i, int i2, Class<T> cls) {
        if (Build.VERSION.SDK_INT >= 29) {
            return (T[]) this.r0.getSpans(i, i2, cls);
        }
        return (T[]) this.o0.getSpans(i, i2, cls);
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.o0.length();
    }

    @Override // android.text.Spanned
    public int nextSpanTransition(int i, int i2, Class cls) {
        return this.o0.nextSpanTransition(i, i2, cls);
    }

    @Override // android.text.Spannable
    @SuppressLint({"NewApi"})
    public void removeSpan(Object obj) {
        if (obj instanceof MetricAffectingSpan) {
            throw new IllegalArgumentException("MetricAffectingSpan can not be removed from PrecomputedText.");
        } else if (Build.VERSION.SDK_INT >= 29) {
            this.r0.removeSpan(obj);
        } else {
            this.o0.removeSpan(obj);
        }
    }

    @Override // android.text.Spannable
    @SuppressLint({"NewApi"})
    public void setSpan(Object obj, int i, int i2, int i3) {
        if (obj instanceof MetricAffectingSpan) {
            throw new IllegalArgumentException("MetricAffectingSpan can not be set to PrecomputedText.");
        } else if (Build.VERSION.SDK_INT >= 29) {
            this.r0.setSpan(obj, i, i2, i3);
        } else {
            this.o0.setSpan(obj, i, i2, i3);
        }
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i, int i2) {
        return this.o0.subSequence(i, i2);
    }

    @Override // java.lang.CharSequence
    @NonNull
    public String toString() {
        return this.o0.toString();
    }

    @IntRange(from = 0)
    @SuppressLint({"NewApi"})
    public int b(@IntRange(from = 0) int i) {
        i.a(i, 0, a(), "paraIndex");
        if (Build.VERSION.SDK_INT >= 29) {
            return this.r0.getParagraphStart(i);
        }
        if (i == 0) {
            return 0;
        }
        return this.q0[i - 1];
    }

    @RequiresApi(28)
    private d(@NonNull PrecomputedText precomputedText, @NonNull a aVar) {
        this.o0 = precomputedText;
        this.p0 = aVar;
        this.q0 = null;
        this.r0 = Build.VERSION.SDK_INT < 29 ? null : precomputedText;
    }

    @IntRange(from = 0)
    @SuppressLint({"NewApi"})
    public int a() {
        if (Build.VERSION.SDK_INT >= 29) {
            return this.r0.getParagraphCount();
        }
        return this.q0.length;
    }

    @IntRange(from = 0)
    @SuppressLint({"NewApi"})
    public int a(@IntRange(from = 0) int i) {
        i.a(i, 0, a(), "paraIndex");
        if (Build.VERSION.SDK_INT >= 29) {
            return this.r0.getParagraphEnd(i);
        }
        return this.q0[i];
    }

    @UiThread
    public static Future<d> a(@NonNull CharSequence charSequence, @NonNull a aVar, @Nullable Executor executor) {
        b bVar = new b(aVar, charSequence);
        if (executor == null) {
            synchronized (t0) {
                if (u0 == null) {
                    u0 = Executors.newFixedThreadPool(1);
                }
                executor = u0;
            }
        }
        executor.execute(bVar);
        return bVar;
    }
}

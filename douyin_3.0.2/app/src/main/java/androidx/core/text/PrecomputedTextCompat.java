package androidx.core.text;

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
import androidx.core.p029h.ObjectsCompat;
import androidx.core.p029h.Preconditions;
import androidx.core.p030os.TraceCompat;
import com.alipay.sdk.util.C1493g;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;

/* renamed from: androidx.core.text.d */
/* loaded from: classes.dex */
public class PrecomputedTextCompat implements Spannable {

    /* renamed from: a */
    private static final char f3691a = '\n';

    /* renamed from: b */
    private static final Object f3692b = new Object();
    @NonNull
    @GuardedBy("sLock")

    /* renamed from: c */
    private static Executor f3693c = null;
    @NonNull

    /* renamed from: d */
    private final Spannable f3694d;
    @NonNull

    /* renamed from: e */
    private final C0446a f3695e;
    @NonNull

    /* renamed from: f */
    private final int[] f3696f;
    @Nullable

    /* renamed from: g */
    private final PrecomputedText f3697g;

    /* compiled from: PrecomputedTextCompat.java */
    /* renamed from: androidx.core.text.d$a */
    /* loaded from: classes.dex */
    public static final class C0446a {

        /* renamed from: a */
        final PrecomputedText.Params f3698a = null;
        @NonNull

        /* renamed from: b */
        private final TextPaint f3699b;
        @Nullable

        /* renamed from: c */
        private final TextDirectionHeuristic f3700c;

        /* renamed from: d */
        private final int f3701d;

        /* renamed from: e */
        private final int f3702e;

        /* compiled from: PrecomputedTextCompat.java */
        /* renamed from: androidx.core.text.d$a$a */
        /* loaded from: classes.dex */
        public static class C0447a {
            @NonNull

            /* renamed from: a */
            private final TextPaint f3703a;

            /* renamed from: b */
            private TextDirectionHeuristic f3704b;

            /* renamed from: c */
            private int f3705c;

            /* renamed from: d */
            private int f3706d;

            public C0447a(@NonNull TextPaint textPaint) {
                this.f3703a = textPaint;
                if (Build.VERSION.SDK_INT >= 23) {
                    this.f3705c = 1;
                    this.f3706d = 1;
                } else {
                    this.f3706d = 0;
                    this.f3705c = 0;
                }
                if (Build.VERSION.SDK_INT >= 18) {
                    this.f3704b = TextDirectionHeuristics.FIRSTSTRONG_LTR;
                } else {
                    this.f3704b = null;
                }
            }

            @RequiresApi(23)
            /* renamed from: a */
            public C0447a m35390a(int i) {
                this.f3705c = i;
                return this;
            }

            @RequiresApi(23)
            /* renamed from: b */
            public C0447a m35388b(int i) {
                this.f3706d = i;
                return this;
            }

            @RequiresApi(18)
            /* renamed from: a */
            public C0447a m35389a(@NonNull TextDirectionHeuristic textDirectionHeuristic) {
                this.f3704b = textDirectionHeuristic;
                return this;
            }

            @NonNull
            /* renamed from: a */
            public C0446a m35391a() {
                return new C0446a(this.f3703a, this.f3704b, this.f3705c, this.f3706d);
            }
        }

        C0446a(@NonNull TextPaint textPaint, @NonNull TextDirectionHeuristic textDirectionHeuristic, int i, int i2) {
            this.f3699b = textPaint;
            this.f3700c = textDirectionHeuristic;
            this.f3701d = i;
            this.f3702e = i2;
        }

        @RequiresApi(28)
        public C0446a(@NonNull PrecomputedText.Params params) {
            this.f3699b = params.getTextPaint();
            this.f3700c = params.getTextDirection();
            this.f3701d = params.getBreakStrategy();
            this.f3702e = params.getHyphenationFrequency();
        }

        @NonNull
        /* renamed from: a */
        public TextPaint m35396a() {
            return this.f3699b;
        }

        @Nullable
        @RequiresApi(18)
        /* renamed from: b */
        public TextDirectionHeuristic m35394b() {
            return this.f3700c;
        }

        @RequiresApi(23)
        /* renamed from: c */
        public int m35393c() {
            return this.f3701d;
        }

        @RequiresApi(23)
        /* renamed from: d */
        public int m35392d() {
            return this.f3702e;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        /* renamed from: a */
        public boolean m35395a(@NonNull C0446a aVar) {
            PrecomputedText.Params params = this.f3698a;
            if (params != null) {
                return params.equals(aVar.f3698a);
            }
            if ((Build.VERSION.SDK_INT >= 23 && (this.f3701d != aVar.m35393c() || this.f3702e != aVar.m35392d())) || this.f3699b.getTextSize() != aVar.m35396a().getTextSize() || this.f3699b.getTextScaleX() != aVar.m35396a().getTextScaleX() || this.f3699b.getTextSkewX() != aVar.m35396a().getTextSkewX()) {
                return false;
            }
            if ((Build.VERSION.SDK_INT >= 21 && (this.f3699b.getLetterSpacing() != aVar.m35396a().getLetterSpacing() || !TextUtils.equals(this.f3699b.getFontFeatureSettings(), aVar.m35396a().getFontFeatureSettings()))) || this.f3699b.getFlags() != aVar.m35396a().getFlags()) {
                return false;
            }
            if (Build.VERSION.SDK_INT >= 24) {
                if (!this.f3699b.getTextLocales().equals(aVar.m35396a().getTextLocales())) {
                    return false;
                }
            } else if (Build.VERSION.SDK_INT >= 17 && !this.f3699b.getTextLocale().equals(aVar.m35396a().getTextLocale())) {
                return false;
            }
            return this.f3699b.getTypeface() == null ? aVar.m35396a().getTypeface() == null : this.f3699b.getTypeface().equals(aVar.m35396a().getTypeface());
        }

        public boolean equals(@Nullable Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof C0446a)) {
                return false;
            }
            C0446a aVar = (C0446a) obj;
            if (!m35395a(aVar)) {
                return false;
            }
            return Build.VERSION.SDK_INT < 18 || this.f3700c == aVar.m35394b();
        }

        public int hashCode() {
            if (Build.VERSION.SDK_INT >= 24) {
                return ObjectsCompat.m35570a(Float.valueOf(this.f3699b.getTextSize()), Float.valueOf(this.f3699b.getTextScaleX()), Float.valueOf(this.f3699b.getTextSkewX()), Float.valueOf(this.f3699b.getLetterSpacing()), Integer.valueOf(this.f3699b.getFlags()), this.f3699b.getTextLocales(), this.f3699b.getTypeface(), Boolean.valueOf(this.f3699b.isElegantTextHeight()), this.f3700c, Integer.valueOf(this.f3701d), Integer.valueOf(this.f3702e));
            }
            if (Build.VERSION.SDK_INT >= 21) {
                return ObjectsCompat.m35570a(Float.valueOf(this.f3699b.getTextSize()), Float.valueOf(this.f3699b.getTextScaleX()), Float.valueOf(this.f3699b.getTextSkewX()), Float.valueOf(this.f3699b.getLetterSpacing()), Integer.valueOf(this.f3699b.getFlags()), this.f3699b.getTextLocale(), this.f3699b.getTypeface(), Boolean.valueOf(this.f3699b.isElegantTextHeight()), this.f3700c, Integer.valueOf(this.f3701d), Integer.valueOf(this.f3702e));
            }
            if (Build.VERSION.SDK_INT >= 18) {
                return ObjectsCompat.m35570a(Float.valueOf(this.f3699b.getTextSize()), Float.valueOf(this.f3699b.getTextScaleX()), Float.valueOf(this.f3699b.getTextSkewX()), Integer.valueOf(this.f3699b.getFlags()), this.f3699b.getTextLocale(), this.f3699b.getTypeface(), this.f3700c, Integer.valueOf(this.f3701d), Integer.valueOf(this.f3702e));
            }
            if (Build.VERSION.SDK_INT >= 17) {
                return ObjectsCompat.m35570a(Float.valueOf(this.f3699b.getTextSize()), Float.valueOf(this.f3699b.getTextScaleX()), Float.valueOf(this.f3699b.getTextSkewX()), Integer.valueOf(this.f3699b.getFlags()), this.f3699b.getTextLocale(), this.f3699b.getTypeface(), this.f3700c, Integer.valueOf(this.f3701d), Integer.valueOf(this.f3702e));
            }
            return ObjectsCompat.m35570a(Float.valueOf(this.f3699b.getTextSize()), Float.valueOf(this.f3699b.getTextScaleX()), Float.valueOf(this.f3699b.getTextSkewX()), Integer.valueOf(this.f3699b.getFlags()), this.f3699b.getTypeface(), this.f3700c, Integer.valueOf(this.f3701d), Integer.valueOf(this.f3702e));
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("{");
            sb.append("textSize=" + this.f3699b.getTextSize());
            sb.append(", textScaleX=" + this.f3699b.getTextScaleX());
            sb.append(", textSkewX=" + this.f3699b.getTextSkewX());
            if (Build.VERSION.SDK_INT >= 21) {
                sb.append(", letterSpacing=" + this.f3699b.getLetterSpacing());
                sb.append(", elegantTextHeight=" + this.f3699b.isElegantTextHeight());
            }
            if (Build.VERSION.SDK_INT >= 24) {
                sb.append(", textLocale=" + this.f3699b.getTextLocales());
            } else if (Build.VERSION.SDK_INT >= 17) {
                sb.append(", textLocale=" + this.f3699b.getTextLocale());
            }
            sb.append(", typeface=" + this.f3699b.getTypeface());
            if (Build.VERSION.SDK_INT >= 26) {
                sb.append(", variationSettings=" + this.f3699b.getFontVariationSettings());
            }
            sb.append(", textDir=" + this.f3700c);
            sb.append(", breakStrategy=" + this.f3701d);
            sb.append(", hyphenationFrequency=" + this.f3702e);
            sb.append(C1493g.f10008d);
            return sb.toString();
        }
    }

    /* renamed from: a */
    public static PrecomputedTextCompat m35401a(@NonNull CharSequence charSequence, @NonNull C0446a aVar) {
        Preconditions.m35564a(charSequence);
        Preconditions.m35564a(aVar);
        try {
            TraceCompat.m35485a("PrecomputedText");
            ArrayList arrayList = new ArrayList();
            int length = charSequence.length();
            int i = 0;
            while (i < length) {
                int indexOf = TextUtils.indexOf(charSequence, (char) f3691a, i, length);
                i = indexOf < 0 ? length : indexOf + 1;
                arrayList.add(Integer.valueOf(i));
            }
            int[] iArr = new int[arrayList.size()];
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                iArr[i2] = ((Integer) arrayList.get(i2)).intValue();
            }
            if (Build.VERSION.SDK_INT >= 23) {
                StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), aVar.m35396a(), Integer.MAX_VALUE).setBreakStrategy(aVar.m35393c()).setHyphenationFrequency(aVar.m35392d()).setTextDirection(aVar.m35394b()).build();
            } else if (Build.VERSION.SDK_INT >= 21) {
                new StaticLayout(charSequence, aVar.m35396a(), Integer.MAX_VALUE, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            }
            return new PrecomputedTextCompat(charSequence, aVar, iArr);
        } finally {
            TraceCompat.m35486a();
        }
    }

    private PrecomputedTextCompat(@NonNull CharSequence charSequence, @NonNull C0446a aVar, @NonNull int[] iArr) {
        this.f3694d = new SpannableString(charSequence);
        this.f3695e = aVar;
        this.f3696f = iArr;
        this.f3697g = null;
    }

    @RequiresApi(28)
    private PrecomputedTextCompat(@NonNull PrecomputedText precomputedText, @NonNull C0446a aVar) {
        this.f3694d = precomputedText;
        this.f3695e = aVar;
        this.f3696f = null;
        this.f3697g = null;
    }

    @Nullable
    @RequiresApi(28)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: a */
    public PrecomputedText m35403a() {
        Spannable spannable = this.f3694d;
        if (spannable instanceof PrecomputedText) {
            return (PrecomputedText) spannable;
        }
        return null;
    }

    @NonNull
    /* renamed from: b */
    public C0446a m35399b() {
        return this.f3695e;
    }

    @IntRange(from = 0)
    /* renamed from: c */
    public int m35397c() {
        return this.f3696f.length;
    }

    @IntRange(from = 0)
    /* renamed from: a */
    public int m35402a(@IntRange(from = 0) int i) {
        Preconditions.m35566a(i, 0, m35397c(), "paraIndex");
        if (i == 0) {
            return 0;
        }
        return this.f3696f[i - 1];
    }

    @IntRange(from = 0)
    /* renamed from: b */
    public int m35398b(@IntRange(from = 0) int i) {
        Preconditions.m35566a(i, 0, m35397c(), "paraIndex");
        return this.f3696f[i];
    }

    /* compiled from: PrecomputedTextCompat.java */
    /* renamed from: androidx.core.text.d$b */
    /* loaded from: classes.dex */
    private static class C0448b extends FutureTask<PrecomputedTextCompat> {

        /* compiled from: PrecomputedTextCompat.java */
        /* renamed from: androidx.core.text.d$b$a */
        /* loaded from: classes.dex */
        private static class CallableC0449a implements Callable<PrecomputedTextCompat> {

            /* renamed from: a */
            private C0446a f3707a;

            /* renamed from: b */
            private CharSequence f3708b;

            CallableC0449a(@NonNull C0446a aVar, @NonNull CharSequence charSequence) {
                this.f3707a = aVar;
                this.f3708b = charSequence;
            }

            /* renamed from: a */
            public PrecomputedTextCompat call() throws Exception {
                return PrecomputedTextCompat.m35401a(this.f3708b, this.f3707a);
            }
        }

        C0448b(@NonNull C0446a aVar, @NonNull CharSequence charSequence) {
            super(new CallableC0449a(aVar, charSequence));
        }
    }

    @UiThread
    /* renamed from: a */
    public static Future<PrecomputedTextCompat> m35400a(@NonNull CharSequence charSequence, @NonNull C0446a aVar, @Nullable Executor executor) {
        C0448b bVar = new C0448b(aVar, charSequence);
        if (executor == null) {
            synchronized (f3692b) {
                if (f3693c == null) {
                    f3693c = Executors.newFixedThreadPool(1);
                }
                executor = f3693c;
            }
        }
        executor.execute(bVar);
        return bVar;
    }

    @Override // android.text.Spannable
    public void setSpan(Object obj, int i, int i2, int i3) {
        if (!(obj instanceof MetricAffectingSpan)) {
            this.f3694d.setSpan(obj, i, i2, i3);
            return;
        }
        throw new IllegalArgumentException("MetricAffectingSpan can not be set to PrecomputedText.");
    }

    @Override // android.text.Spannable
    public void removeSpan(Object obj) {
        if (!(obj instanceof MetricAffectingSpan)) {
            this.f3694d.removeSpan(obj);
            return;
        }
        throw new IllegalArgumentException("MetricAffectingSpan can not be removed from PrecomputedText.");
    }

    @Override // android.text.Spanned
    public <T> T[] getSpans(int i, int i2, Class<T> cls) {
        return (T[]) this.f3694d.getSpans(i, i2, cls);
    }

    @Override // android.text.Spanned
    public int getSpanStart(Object obj) {
        return this.f3694d.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public int getSpanEnd(Object obj) {
        return this.f3694d.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public int getSpanFlags(Object obj) {
        return this.f3694d.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public int nextSpanTransition(int i, int i2, Class cls) {
        return this.f3694d.nextSpanTransition(i, i2, cls);
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.f3694d.length();
    }

    @Override // java.lang.CharSequence
    public char charAt(int i) {
        return this.f3694d.charAt(i);
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i, int i2) {
        return this.f3694d.subSequence(i, i2);
    }

    @Override // java.lang.CharSequence
    public String toString() {
        return this.f3694d.toString();
    }
}

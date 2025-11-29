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
import androidx.annotation.GuardedBy;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.UiThread;
import androidx.core.p032h.ObjectsCompat;
import androidx.core.p032h.Preconditions;
import androidx.core.p033os.TraceCompat;
import com.alipay.sdk.util.C1705g;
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
    private static final char f5071a = '\n';

    /* renamed from: b */
    private static final Object f5072b = new Object();
    @NonNull
    @GuardedBy("sLock")

    /* renamed from: c */
    private static Executor f5073c = null;
    @NonNull

    /* renamed from: d */
    private final Spannable f5074d;
    @NonNull

    /* renamed from: e */
    private final C0566a f5075e;
    @NonNull

    /* renamed from: f */
    private final int[] f5076f;
    @Nullable

    /* renamed from: g */
    private final PrecomputedText f5077g;

    /* compiled from: PrecomputedTextCompat.java */
    /* renamed from: androidx.core.text.d$a */
    /* loaded from: classes.dex */
    public static final class C0566a {

        /* renamed from: a */
        final PrecomputedText.Params f5078a;
        @NonNull

        /* renamed from: b */
        private final TextPaint f5079b;
        @Nullable

        /* renamed from: c */
        private final TextDirectionHeuristic f5080c;

        /* renamed from: d */
        private final int f5081d;

        /* renamed from: e */
        private final int f5082e;

        /* compiled from: PrecomputedTextCompat.java */
        /* renamed from: androidx.core.text.d$a$a */
        /* loaded from: classes.dex */
        public static class C0567a {
            @NonNull

            /* renamed from: a */
            private final TextPaint f5083a;

            /* renamed from: b */
            private TextDirectionHeuristic f5084b;

            /* renamed from: c */
            private int f5085c;

            /* renamed from: d */
            private int f5086d;

            public C0567a(@NonNull TextPaint textPaint) {
                this.f5083a = textPaint;
                if (Build.VERSION.SDK_INT >= 23) {
                    this.f5085c = 1;
                    this.f5086d = 1;
                } else {
                    this.f5086d = 0;
                    this.f5085c = 0;
                }
                if (Build.VERSION.SDK_INT >= 18) {
                    this.f5084b = TextDirectionHeuristics.FIRSTSTRONG_LTR;
                } else {
                    this.f5084b = null;
                }
            }

            @RequiresApi(23)
            /* renamed from: a */
            public C0567a m39158a(int i) {
                this.f5085c = i;
                return this;
            }

            @RequiresApi(23)
            /* renamed from: b */
            public C0567a m39156b(int i) {
                this.f5086d = i;
                return this;
            }

            @RequiresApi(18)
            /* renamed from: a */
            public C0567a m39157a(@NonNull TextDirectionHeuristic textDirectionHeuristic) {
                this.f5084b = textDirectionHeuristic;
                return this;
            }

            @NonNull
            /* renamed from: a */
            public C0566a m39159a() {
                return new C0566a(this.f5083a, this.f5084b, this.f5085c, this.f5086d);
            }
        }

        @SuppressLint({"NewApi"})
        C0566a(@NonNull TextPaint textPaint, @NonNull TextDirectionHeuristic textDirectionHeuristic, int i, int i2) {
            if (Build.VERSION.SDK_INT >= 29) {
                this.f5078a = new PrecomputedText.Params.Builder(textPaint).setBreakStrategy(i).setHyphenationFrequency(i2).setTextDirection(textDirectionHeuristic).build();
            } else {
                this.f5078a = null;
            }
            this.f5079b = textPaint;
            this.f5080c = textDirectionHeuristic;
            this.f5081d = i;
            this.f5082e = i2;
        }

        @RequiresApi(28)
        public C0566a(@NonNull PrecomputedText.Params params) {
            this.f5079b = params.getTextPaint();
            this.f5080c = params.getTextDirection();
            this.f5081d = params.getBreakStrategy();
            this.f5082e = params.getHyphenationFrequency();
            this.f5078a = Build.VERSION.SDK_INT < 29 ? null : params;
        }

        @NonNull
        /* renamed from: a */
        public TextPaint m39164a() {
            return this.f5079b;
        }

        @Nullable
        @RequiresApi(18)
        /* renamed from: b */
        public TextDirectionHeuristic m39162b() {
            return this.f5080c;
        }

        @RequiresApi(23)
        /* renamed from: c */
        public int m39161c() {
            return this.f5081d;
        }

        @RequiresApi(23)
        /* renamed from: d */
        public int m39160d() {
            return this.f5082e;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        /* renamed from: a */
        public boolean m39163a(@NonNull C0566a aVar) {
            if ((Build.VERSION.SDK_INT >= 23 && (this.f5081d != aVar.m39161c() || this.f5082e != aVar.m39160d())) || this.f5079b.getTextSize() != aVar.m39164a().getTextSize() || this.f5079b.getTextScaleX() != aVar.m39164a().getTextScaleX() || this.f5079b.getTextSkewX() != aVar.m39164a().getTextSkewX()) {
                return false;
            }
            if ((Build.VERSION.SDK_INT >= 21 && (this.f5079b.getLetterSpacing() != aVar.m39164a().getLetterSpacing() || !TextUtils.equals(this.f5079b.getFontFeatureSettings(), aVar.m39164a().getFontFeatureSettings()))) || this.f5079b.getFlags() != aVar.m39164a().getFlags()) {
                return false;
            }
            if (Build.VERSION.SDK_INT >= 24) {
                if (!this.f5079b.getTextLocales().equals(aVar.m39164a().getTextLocales())) {
                    return false;
                }
            } else if (Build.VERSION.SDK_INT >= 17 && !this.f5079b.getTextLocale().equals(aVar.m39164a().getTextLocale())) {
                return false;
            }
            return this.f5079b.getTypeface() == null ? aVar.m39164a().getTypeface() == null : this.f5079b.getTypeface().equals(aVar.m39164a().getTypeface());
        }

        public boolean equals(@Nullable Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof C0566a)) {
                return false;
            }
            C0566a aVar = (C0566a) obj;
            if (!m39163a(aVar)) {
                return false;
            }
            return Build.VERSION.SDK_INT < 18 || this.f5080c == aVar.m39162b();
        }

        public int hashCode() {
            if (Build.VERSION.SDK_INT >= 24) {
                return ObjectsCompat.m39345a(Float.valueOf(this.f5079b.getTextSize()), Float.valueOf(this.f5079b.getTextScaleX()), Float.valueOf(this.f5079b.getTextSkewX()), Float.valueOf(this.f5079b.getLetterSpacing()), Integer.valueOf(this.f5079b.getFlags()), this.f5079b.getTextLocales(), this.f5079b.getTypeface(), Boolean.valueOf(this.f5079b.isElegantTextHeight()), this.f5080c, Integer.valueOf(this.f5081d), Integer.valueOf(this.f5082e));
            }
            if (Build.VERSION.SDK_INT >= 21) {
                return ObjectsCompat.m39345a(Float.valueOf(this.f5079b.getTextSize()), Float.valueOf(this.f5079b.getTextScaleX()), Float.valueOf(this.f5079b.getTextSkewX()), Float.valueOf(this.f5079b.getLetterSpacing()), Integer.valueOf(this.f5079b.getFlags()), this.f5079b.getTextLocale(), this.f5079b.getTypeface(), Boolean.valueOf(this.f5079b.isElegantTextHeight()), this.f5080c, Integer.valueOf(this.f5081d), Integer.valueOf(this.f5082e));
            }
            if (Build.VERSION.SDK_INT >= 18) {
                return ObjectsCompat.m39345a(Float.valueOf(this.f5079b.getTextSize()), Float.valueOf(this.f5079b.getTextScaleX()), Float.valueOf(this.f5079b.getTextSkewX()), Integer.valueOf(this.f5079b.getFlags()), this.f5079b.getTextLocale(), this.f5079b.getTypeface(), this.f5080c, Integer.valueOf(this.f5081d), Integer.valueOf(this.f5082e));
            }
            if (Build.VERSION.SDK_INT >= 17) {
                return ObjectsCompat.m39345a(Float.valueOf(this.f5079b.getTextSize()), Float.valueOf(this.f5079b.getTextScaleX()), Float.valueOf(this.f5079b.getTextSkewX()), Integer.valueOf(this.f5079b.getFlags()), this.f5079b.getTextLocale(), this.f5079b.getTypeface(), this.f5080c, Integer.valueOf(this.f5081d), Integer.valueOf(this.f5082e));
            }
            return ObjectsCompat.m39345a(Float.valueOf(this.f5079b.getTextSize()), Float.valueOf(this.f5079b.getTextScaleX()), Float.valueOf(this.f5079b.getTextSkewX()), Integer.valueOf(this.f5079b.getFlags()), this.f5079b.getTypeface(), this.f5080c, Integer.valueOf(this.f5081d), Integer.valueOf(this.f5082e));
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("{");
            sb.append("textSize=" + this.f5079b.getTextSize());
            sb.append(", textScaleX=" + this.f5079b.getTextScaleX());
            sb.append(", textSkewX=" + this.f5079b.getTextSkewX());
            if (Build.VERSION.SDK_INT >= 21) {
                sb.append(", letterSpacing=" + this.f5079b.getLetterSpacing());
                sb.append(", elegantTextHeight=" + this.f5079b.isElegantTextHeight());
            }
            if (Build.VERSION.SDK_INT >= 24) {
                sb.append(", textLocale=" + this.f5079b.getTextLocales());
            } else if (Build.VERSION.SDK_INT >= 17) {
                sb.append(", textLocale=" + this.f5079b.getTextLocale());
            }
            sb.append(", typeface=" + this.f5079b.getTypeface());
            if (Build.VERSION.SDK_INT >= 26) {
                sb.append(", variationSettings=" + this.f5079b.getFontVariationSettings());
            }
            sb.append(", textDir=" + this.f5080c);
            sb.append(", breakStrategy=" + this.f5081d);
            sb.append(", hyphenationFrequency=" + this.f5082e);
            sb.append(C1705g.f11538d);
            return sb.toString();
        }
    }

    @SuppressLint({"NewApi"})
    /* renamed from: a */
    public static PrecomputedTextCompat m39169a(@NonNull CharSequence charSequence, @NonNull C0566a aVar) {
        Preconditions.m39339a(charSequence);
        Preconditions.m39339a(aVar);
        try {
            TraceCompat.m39257a("PrecomputedText");
            if (Build.VERSION.SDK_INT >= 29 && aVar.f5078a != null) {
                return new PrecomputedTextCompat(PrecomputedText.create(charSequence, aVar.f5078a), aVar);
            }
            ArrayList arrayList = new ArrayList();
            int length = charSequence.length();
            int i = 0;
            while (i < length) {
                int indexOf = TextUtils.indexOf(charSequence, (char) f5071a, i, length);
                i = indexOf < 0 ? length : indexOf + 1;
                arrayList.add(Integer.valueOf(i));
            }
            int[] iArr = new int[arrayList.size()];
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                iArr[i2] = ((Integer) arrayList.get(i2)).intValue();
            }
            if (Build.VERSION.SDK_INT >= 23) {
                StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), aVar.m39164a(), Integer.MAX_VALUE).setBreakStrategy(aVar.m39161c()).setHyphenationFrequency(aVar.m39160d()).setTextDirection(aVar.m39162b()).build();
            } else if (Build.VERSION.SDK_INT >= 21) {
                new StaticLayout(charSequence, aVar.m39164a(), Integer.MAX_VALUE, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            }
            return new PrecomputedTextCompat(charSequence, aVar, iArr);
        } finally {
            TraceCompat.m39255b();
        }
    }

    private PrecomputedTextCompat(@NonNull CharSequence charSequence, @NonNull C0566a aVar, @NonNull int[] iArr) {
        this.f5074d = new SpannableString(charSequence);
        this.f5075e = aVar;
        this.f5076f = iArr;
        this.f5077g = null;
    }

    @RequiresApi(28)
    private PrecomputedTextCompat(@NonNull PrecomputedText precomputedText, @NonNull C0566a aVar) {
        this.f5074d = precomputedText;
        this.f5075e = aVar;
        this.f5076f = null;
        this.f5077g = Build.VERSION.SDK_INT < 29 ? null : precomputedText;
    }

    @Nullable
    @RequiresApi(28)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: a */
    public PrecomputedText m39171a() {
        Spannable spannable = this.f5074d;
        if (spannable instanceof PrecomputedText) {
            return (PrecomputedText) spannable;
        }
        return null;
    }

    @NonNull
    /* renamed from: b */
    public C0566a m39167b() {
        return this.f5075e;
    }

    @IntRange(from = 0)
    @SuppressLint({"NewApi"})
    /* renamed from: c */
    public int m39165c() {
        if (Build.VERSION.SDK_INT >= 29) {
            return this.f5077g.getParagraphCount();
        }
        return this.f5076f.length;
    }

    @IntRange(from = 0)
    @SuppressLint({"NewApi"})
    /* renamed from: a */
    public int m39170a(@IntRange(from = 0) int i) {
        Preconditions.m39341a(i, 0, m39165c(), "paraIndex");
        if (Build.VERSION.SDK_INT >= 29) {
            return this.f5077g.getParagraphStart(i);
        }
        if (i == 0) {
            return 0;
        }
        return this.f5076f[i - 1];
    }

    @IntRange(from = 0)
    @SuppressLint({"NewApi"})
    /* renamed from: b */
    public int m39166b(@IntRange(from = 0) int i) {
        Preconditions.m39341a(i, 0, m39165c(), "paraIndex");
        if (Build.VERSION.SDK_INT >= 29) {
            return this.f5077g.getParagraphEnd(i);
        }
        return this.f5076f[i];
    }

    /* compiled from: PrecomputedTextCompat.java */
    /* renamed from: androidx.core.text.d$b */
    /* loaded from: classes.dex */
    private static class C0568b extends FutureTask<PrecomputedTextCompat> {

        /* compiled from: PrecomputedTextCompat.java */
        /* renamed from: androidx.core.text.d$b$a */
        /* loaded from: classes.dex */
        private static class CallableC0569a implements Callable<PrecomputedTextCompat> {

            /* renamed from: a */
            private C0566a f5087a;

            /* renamed from: b */
            private CharSequence f5088b;

            CallableC0569a(@NonNull C0566a aVar, @NonNull CharSequence charSequence) {
                this.f5087a = aVar;
                this.f5088b = charSequence;
            }

            /* renamed from: a */
            public PrecomputedTextCompat call() throws Exception {
                return PrecomputedTextCompat.m39169a(this.f5088b, this.f5087a);
            }
        }

        C0568b(@NonNull C0566a aVar, @NonNull CharSequence charSequence) {
            super(new CallableC0569a(aVar, charSequence));
        }
    }

    @UiThread
    /* renamed from: a */
    public static Future<PrecomputedTextCompat> m39168a(@NonNull CharSequence charSequence, @NonNull C0566a aVar, @Nullable Executor executor) {
        C0568b bVar = new C0568b(aVar, charSequence);
        if (executor == null) {
            synchronized (f5072b) {
                if (f5073c == null) {
                    f5073c = Executors.newFixedThreadPool(1);
                }
                executor = f5073c;
            }
        }
        executor.execute(bVar);
        return bVar;
    }

    @Override // android.text.Spannable
    @SuppressLint({"NewApi"})
    public void setSpan(Object obj, int i, int i2, int i3) {
        if (obj instanceof MetricAffectingSpan) {
            throw new IllegalArgumentException("MetricAffectingSpan can not be set to PrecomputedText.");
        } else if (Build.VERSION.SDK_INT >= 29) {
            this.f5077g.setSpan(obj, i, i2, i3);
        } else {
            this.f5074d.setSpan(obj, i, i2, i3);
        }
    }

    @Override // android.text.Spannable
    @SuppressLint({"NewApi"})
    public void removeSpan(Object obj) {
        if (obj instanceof MetricAffectingSpan) {
            throw new IllegalArgumentException("MetricAffectingSpan can not be removed from PrecomputedText.");
        } else if (Build.VERSION.SDK_INT >= 29) {
            this.f5077g.removeSpan(obj);
        } else {
            this.f5074d.removeSpan(obj);
        }
    }

    @Override // android.text.Spanned
    @SuppressLint({"NewApi"})
    public <T> T[] getSpans(int i, int i2, Class<T> cls) {
        if (Build.VERSION.SDK_INT >= 29) {
            return (T[]) this.f5077g.getSpans(i, i2, cls);
        }
        return (T[]) this.f5074d.getSpans(i, i2, cls);
    }

    @Override // android.text.Spanned
    public int getSpanStart(Object obj) {
        return this.f5074d.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public int getSpanEnd(Object obj) {
        return this.f5074d.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public int getSpanFlags(Object obj) {
        return this.f5074d.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public int nextSpanTransition(int i, int i2, Class cls) {
        return this.f5074d.nextSpanTransition(i, i2, cls);
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.f5074d.length();
    }

    @Override // java.lang.CharSequence
    public char charAt(int i) {
        return this.f5074d.charAt(i);
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i, int i2) {
        return this.f5074d.subSequence(i, i2);
    }

    @Override // java.lang.CharSequence
    @NonNull
    public String toString() {
        return this.f5074d.toString();
    }
}

package a.b.v.k;

import a.b.a.g0;
import a.b.a.h0;
import a.b.a.l0;
import a.b.a.o0;
import a.b.a.t;
import a.b.a.v0;
import a.b.a.x;
import a.b.v.l.m;
import a.b.v.l.q;
import android.os.Build;
import android.support.v4.os.o;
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
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;

/* compiled from: PrecomputedTextCompat.java */
/* loaded from: classes.dex */
public class d implements Spannable {

    /* renamed from: e  reason: collision with root package name */
    private static final char f526e = '\n';

    /* renamed from: f  reason: collision with root package name */
    private static final Object f527f = new Object();
    @t("sLock")
    @g0

    /* renamed from: g  reason: collision with root package name */
    private static Executor f528g;
    @g0

    /* renamed from: a  reason: collision with root package name */
    private final Spannable f529a;
    @g0

    /* renamed from: b  reason: collision with root package name */
    private final a f530b;
    @g0

    /* renamed from: c  reason: collision with root package name */
    private final int[] f531c;
    @h0

    /* renamed from: d  reason: collision with root package name */
    private final PrecomputedText f532d;

    /* compiled from: PrecomputedTextCompat.java */
    /* loaded from: classes.dex */
    private static class b extends FutureTask<d> {

        /* compiled from: PrecomputedTextCompat.java */
        /* loaded from: classes.dex */
        private static class a implements Callable<d> {

            /* renamed from: a  reason: collision with root package name */
            private a f542a;

            /* renamed from: b  reason: collision with root package name */
            private CharSequence f543b;

            a(@g0 a aVar, @g0 CharSequence charSequence) {
                this.f542a = aVar;
                this.f543b = charSequence;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public d call() throws Exception {
                return d.a(this.f543b, this.f542a);
            }
        }

        b(@g0 a aVar, @g0 CharSequence charSequence) {
            super(new a(aVar, charSequence));
        }
    }

    private d(@g0 CharSequence charSequence, @g0 a aVar, @g0 int[] iArr) {
        this.f529a = new SpannableString(charSequence);
        this.f530b = aVar;
        this.f531c = iArr;
        this.f532d = null;
    }

    public static d a(@g0 CharSequence charSequence, @g0 a aVar) {
        q.a(charSequence);
        q.a(aVar);
        try {
            o.a("PrecomputedText");
            if (Build.VERSION.SDK_INT >= 28 && aVar.f537e != null) {
                return new d(PrecomputedText.create(charSequence, aVar.f537e), aVar);
            }
            ArrayList arrayList = new ArrayList();
            int length = charSequence.length();
            int i2 = 0;
            while (i2 < length) {
                int indexOf = TextUtils.indexOf(charSequence, (char) f526e, i2, length);
                i2 = indexOf < 0 ? length : indexOf + 1;
                arrayList.add(Integer.valueOf(i2));
            }
            int[] iArr = new int[arrayList.size()];
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                iArr[i3] = ((Integer) arrayList.get(i3)).intValue();
            }
            if (Build.VERSION.SDK_INT >= 23) {
                StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), aVar.d(), Integer.MAX_VALUE).setBreakStrategy(aVar.a()).setHyphenationFrequency(aVar.b()).setTextDirection(aVar.c()).build();
            } else if (Build.VERSION.SDK_INT >= 21) {
                new StaticLayout(charSequence, aVar.d(), Integer.MAX_VALUE, Layout.Alignment.ALIGN_NORMAL, 1.0f, CropImageView.DEFAULT_ASPECT_RATIO, false);
            }
            return new d(charSequence, aVar, iArr);
        } finally {
            o.a();
        }
    }

    @g0
    public a b() {
        return this.f530b;
    }

    @h0
    @l0(28)
    @o0({o0.a.LIBRARY_GROUP})
    public PrecomputedText c() {
        Spannable spannable = this.f529a;
        if (spannable instanceof PrecomputedText) {
            return (PrecomputedText) spannable;
        }
        return null;
    }

    @Override // java.lang.CharSequence
    public char charAt(int i2) {
        return this.f529a.charAt(i2);
    }

    @Override // android.text.Spanned
    public int getSpanEnd(Object obj) {
        return this.f529a.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public int getSpanFlags(Object obj) {
        return this.f529a.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public int getSpanStart(Object obj) {
        return this.f529a.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public <T> T[] getSpans(int i2, int i3, Class<T> cls) {
        if (Build.VERSION.SDK_INT >= 28) {
            return (T[]) this.f532d.getSpans(i2, i3, cls);
        }
        return (T[]) this.f529a.getSpans(i2, i3, cls);
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.f529a.length();
    }

    @Override // android.text.Spanned
    public int nextSpanTransition(int i2, int i3, Class cls) {
        return this.f529a.nextSpanTransition(i2, i3, cls);
    }

    @Override // android.text.Spannable
    public void removeSpan(Object obj) {
        if (obj instanceof MetricAffectingSpan) {
            throw new IllegalArgumentException("MetricAffectingSpan can not be removed from PrecomputedText.");
        } else if (Build.VERSION.SDK_INT >= 28) {
            this.f532d.removeSpan(obj);
        } else {
            this.f529a.removeSpan(obj);
        }
    }

    @Override // android.text.Spannable
    public void setSpan(Object obj, int i2, int i3, int i4) {
        if (obj instanceof MetricAffectingSpan) {
            throw new IllegalArgumentException("MetricAffectingSpan can not be set to PrecomputedText.");
        } else if (Build.VERSION.SDK_INT >= 28) {
            this.f532d.setSpan(obj, i2, i3, i4);
        } else {
            this.f529a.setSpan(obj, i2, i3, i4);
        }
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i2, int i3) {
        return this.f529a.subSequence(i2, i3);
    }

    @Override // java.lang.CharSequence
    public String toString() {
        return this.f529a.toString();
    }

    @x(from = 0)
    public int b(@x(from = 0) int i2) {
        q.a(i2, 0, a(), "paraIndex");
        if (Build.VERSION.SDK_INT >= 28) {
            return this.f532d.getParagraphStart(i2);
        }
        if (i2 == 0) {
            return 0;
        }
        return this.f531c[i2 - 1];
    }

    private int c(@x(from = 0) int i2) {
        int i3 = 0;
        while (true) {
            int[] iArr = this.f531c;
            if (i3 >= iArr.length) {
                StringBuilder sb = new StringBuilder();
                sb.append("pos must be less than ");
                int[] iArr2 = this.f531c;
                sb.append(iArr2[iArr2.length - 1]);
                sb.append(", gave ");
                sb.append(i2);
                throw new IndexOutOfBoundsException(sb.toString());
            } else if (i2 < iArr[i3]) {
                return i3;
            } else {
                i3++;
            }
        }
    }

    @l0(28)
    private d(@g0 PrecomputedText precomputedText, @g0 a aVar) {
        this.f529a = precomputedText;
        this.f530b = aVar;
        this.f531c = null;
        this.f532d = precomputedText;
    }

    /* compiled from: PrecomputedTextCompat.java */
    /* loaded from: classes.dex */
    public static final class a {
        @g0

        /* renamed from: a  reason: collision with root package name */
        private final TextPaint f533a;
        @h0

        /* renamed from: b  reason: collision with root package name */
        private final TextDirectionHeuristic f534b;

        /* renamed from: c  reason: collision with root package name */
        private final int f535c;

        /* renamed from: d  reason: collision with root package name */
        private final int f536d;

        /* renamed from: e  reason: collision with root package name */
        final PrecomputedText.Params f537e;

        /* compiled from: PrecomputedTextCompat.java */
        /* renamed from: a.b.v.k.d$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static class C0030a {
            @g0

            /* renamed from: a  reason: collision with root package name */
            private final TextPaint f538a;

            /* renamed from: b  reason: collision with root package name */
            private TextDirectionHeuristic f539b;

            /* renamed from: c  reason: collision with root package name */
            private int f540c;

            /* renamed from: d  reason: collision with root package name */
            private int f541d;

            public C0030a(@g0 TextPaint textPaint) {
                this.f538a = textPaint;
                if (Build.VERSION.SDK_INT >= 23) {
                    this.f540c = 1;
                    this.f541d = 1;
                } else {
                    this.f541d = 0;
                    this.f540c = 0;
                }
                if (Build.VERSION.SDK_INT >= 18) {
                    this.f539b = TextDirectionHeuristics.FIRSTSTRONG_LTR;
                } else {
                    this.f539b = null;
                }
            }

            @l0(23)
            public C0030a a(int i2) {
                this.f540c = i2;
                return this;
            }

            @l0(23)
            public C0030a b(int i2) {
                this.f541d = i2;
                return this;
            }

            @l0(18)
            public C0030a a(@g0 TextDirectionHeuristic textDirectionHeuristic) {
                this.f539b = textDirectionHeuristic;
                return this;
            }

            @g0
            public a a() {
                return new a(this.f538a, this.f539b, this.f540c, this.f541d);
            }
        }

        a(@g0 TextPaint textPaint, @g0 TextDirectionHeuristic textDirectionHeuristic, int i2, int i3) {
            if (Build.VERSION.SDK_INT >= 28) {
                this.f537e = new PrecomputedText.Params.Builder(textPaint).setBreakStrategy(i2).setHyphenationFrequency(i3).setTextDirection(textDirectionHeuristic).build();
            } else {
                this.f537e = null;
            }
            this.f533a = textPaint;
            this.f534b = textDirectionHeuristic;
            this.f535c = i2;
            this.f536d = i3;
        }

        @l0(23)
        public int a() {
            return this.f535c;
        }

        @l0(23)
        public int b() {
            return this.f536d;
        }

        @h0
        @l0(18)
        public TextDirectionHeuristic c() {
            return this.f534b;
        }

        @g0
        public TextPaint d() {
            return this.f533a;
        }

        public boolean equals(@h0 Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj == null || !(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            PrecomputedText.Params params = this.f537e;
            if (params != null) {
                return params.equals(aVar.f537e);
            }
            if (Build.VERSION.SDK_INT >= 23 && (this.f535c != aVar.a() || this.f536d != aVar.b())) {
                return false;
            }
            if ((Build.VERSION.SDK_INT >= 18 && this.f534b != aVar.c()) || this.f533a.getTextSize() != aVar.d().getTextSize() || this.f533a.getTextScaleX() != aVar.d().getTextScaleX() || this.f533a.getTextSkewX() != aVar.d().getTextSkewX()) {
                return false;
            }
            if ((Build.VERSION.SDK_INT >= 21 && (this.f533a.getLetterSpacing() != aVar.d().getLetterSpacing() || !TextUtils.equals(this.f533a.getFontFeatureSettings(), aVar.d().getFontFeatureSettings()))) || this.f533a.getFlags() != aVar.d().getFlags()) {
                return false;
            }
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 24) {
                if (!this.f533a.getTextLocales().equals(aVar.d().getTextLocales())) {
                    return false;
                }
            } else if (i2 >= 17 && !this.f533a.getTextLocale().equals(aVar.d().getTextLocale())) {
                return false;
            }
            if (this.f533a.getTypeface() == null) {
                if (aVar.d().getTypeface() != null) {
                    return false;
                }
            } else if (!this.f533a.getTypeface().equals(aVar.d().getTypeface())) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 24) {
                return m.a(Float.valueOf(this.f533a.getTextSize()), Float.valueOf(this.f533a.getTextScaleX()), Float.valueOf(this.f533a.getTextSkewX()), Float.valueOf(this.f533a.getLetterSpacing()), Integer.valueOf(this.f533a.getFlags()), this.f533a.getTextLocales(), this.f533a.getTypeface(), Boolean.valueOf(this.f533a.isElegantTextHeight()), this.f534b, Integer.valueOf(this.f535c), Integer.valueOf(this.f536d));
            }
            if (i2 >= 21) {
                return m.a(Float.valueOf(this.f533a.getTextSize()), Float.valueOf(this.f533a.getTextScaleX()), Float.valueOf(this.f533a.getTextSkewX()), Float.valueOf(this.f533a.getLetterSpacing()), Integer.valueOf(this.f533a.getFlags()), this.f533a.getTextLocale(), this.f533a.getTypeface(), Boolean.valueOf(this.f533a.isElegantTextHeight()), this.f534b, Integer.valueOf(this.f535c), Integer.valueOf(this.f536d));
            }
            if (i2 >= 18) {
                return m.a(Float.valueOf(this.f533a.getTextSize()), Float.valueOf(this.f533a.getTextScaleX()), Float.valueOf(this.f533a.getTextSkewX()), Integer.valueOf(this.f533a.getFlags()), this.f533a.getTextLocale(), this.f533a.getTypeface(), this.f534b, Integer.valueOf(this.f535c), Integer.valueOf(this.f536d));
            }
            if (i2 >= 17) {
                return m.a(Float.valueOf(this.f533a.getTextSize()), Float.valueOf(this.f533a.getTextScaleX()), Float.valueOf(this.f533a.getTextSkewX()), Integer.valueOf(this.f533a.getFlags()), this.f533a.getTextLocale(), this.f533a.getTypeface(), this.f534b, Integer.valueOf(this.f535c), Integer.valueOf(this.f536d));
            }
            return m.a(Float.valueOf(this.f533a.getTextSize()), Float.valueOf(this.f533a.getTextScaleX()), Float.valueOf(this.f533a.getTextSkewX()), Integer.valueOf(this.f533a.getFlags()), this.f533a.getTypeface(), this.f534b, Integer.valueOf(this.f535c), Integer.valueOf(this.f536d));
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("{");
            sb.append("textSize=" + this.f533a.getTextSize());
            sb.append(", textScaleX=" + this.f533a.getTextScaleX());
            sb.append(", textSkewX=" + this.f533a.getTextSkewX());
            if (Build.VERSION.SDK_INT >= 21) {
                sb.append(", letterSpacing=" + this.f533a.getLetterSpacing());
                sb.append(", elegantTextHeight=" + this.f533a.isElegantTextHeight());
            }
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 24) {
                sb.append(", textLocale=" + this.f533a.getTextLocales());
            } else if (i2 >= 17) {
                sb.append(", textLocale=" + this.f533a.getTextLocale());
            }
            sb.append(", typeface=" + this.f533a.getTypeface());
            if (Build.VERSION.SDK_INT >= 26) {
                sb.append(", variationSettings=" + this.f533a.getFontVariationSettings());
            }
            sb.append(", textDir=" + this.f534b);
            sb.append(", breakStrategy=" + this.f535c);
            sb.append(", hyphenationFrequency=" + this.f536d);
            sb.append("}");
            return sb.toString();
        }

        @l0(28)
        public a(@g0 PrecomputedText.Params params) {
            this.f533a = params.getTextPaint();
            this.f534b = params.getTextDirection();
            this.f535c = params.getBreakStrategy();
            this.f536d = params.getHyphenationFrequency();
            this.f537e = params;
        }
    }

    @x(from = 0)
    public int a() {
        if (Build.VERSION.SDK_INT >= 28) {
            return this.f532d.getParagraphCount();
        }
        return this.f531c.length;
    }

    @x(from = 0)
    public int a(@x(from = 0) int i2) {
        q.a(i2, 0, a(), "paraIndex");
        if (Build.VERSION.SDK_INT >= 28) {
            return this.f532d.getParagraphEnd(i2);
        }
        return this.f531c[i2];
    }

    @v0
    public static Future<d> a(@g0 CharSequence charSequence, @g0 a aVar, @h0 Executor executor) {
        b bVar = new b(aVar, charSequence);
        if (executor == null) {
            synchronized (f527f) {
                if (f528g == null) {
                    f528g = Executors.newFixedThreadPool(1);
                }
                executor = f528g;
            }
        }
        executor.execute(bVar);
        return bVar;
    }
}

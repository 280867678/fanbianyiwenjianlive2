package com.google.android.material.internal;

import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.Preconditions;
import java.lang.reflect.Constructor;

/* loaded from: classes.dex */
public final class StaticLayoutBuilderCompat {

    /* renamed from: a */
    public static final int f23078a;

    /* renamed from: b */
    public static boolean f23079b;
    @Nullable

    /* renamed from: c */
    public static Constructor<StaticLayout> f23080c;
    @Nullable

    /* renamed from: d */
    public static Object f23081d;

    /* renamed from: e */
    public CharSequence f23082e;

    /* renamed from: f */
    public final TextPaint f23083f;

    /* renamed from: g */
    public final int f23084g;

    /* renamed from: i */
    public int f23086i;

    /* renamed from: p */
    public boolean f23093p;

    /* renamed from: h */
    public int f23085h = 0;

    /* renamed from: j */
    public Layout.Alignment f23087j = Layout.Alignment.ALIGN_NORMAL;

    /* renamed from: k */
    public int f23088k = Integer.MAX_VALUE;

    /* renamed from: l */
    public float f23089l = 0.0f;

    /* renamed from: m */
    public float f23090m = 1.0f;

    /* renamed from: n */
    public int f23091n = f23078a;

    /* renamed from: o */
    public boolean f23092o = true;
    @Nullable

    /* renamed from: q */
    public TextUtils.TruncateAt f23094q = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class StaticLayoutBuilderCompatException extends Exception {
        public StaticLayoutBuilderCompatException(Throwable th) {
            super("Error thrown initializing StaticLayout " + th.getMessage(), th);
        }
    }

    static {
        f23078a = Build.VERSION.SDK_INT >= 23 ? 1 : 0;
    }

    public StaticLayoutBuilderCompat(CharSequence charSequence, TextPaint textPaint, int i) {
        this.f23082e = charSequence;
        this.f23083f = textPaint;
        this.f23084g = i;
        this.f23086i = charSequence.length();
    }

    @NonNull
    /* renamed from: a */
    public static StaticLayoutBuilderCompat m20520a(@NonNull CharSequence charSequence, @NonNull TextPaint textPaint, @IntRange(from = 0) int i) {
        return new StaticLayoutBuilderCompat(charSequence, textPaint, i);
    }

    @NonNull
    /* renamed from: b */
    public StaticLayoutBuilderCompat m20517b(@IntRange(from = 0) int i) {
        this.f23088k = i;
        return this;
    }

    @NonNull
    /* renamed from: a */
    public StaticLayoutBuilderCompat m20522a(@NonNull Layout.Alignment alignment) {
        this.f23087j = alignment;
        return this;
    }

    /* renamed from: b */
    public final void m20518b() throws StaticLayoutBuilderCompatException {
        Class<?> cls;
        if (!f23079b) {
            try {
                boolean z = this.f23093p && Build.VERSION.SDK_INT >= 23;
                if (Build.VERSION.SDK_INT >= 18) {
                    cls = TextDirectionHeuristic.class;
                    f23081d = z ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR;
                } else {
                    ClassLoader classLoader = StaticLayoutBuilderCompat.class.getClassLoader();
                    String str = this.f23093p ? "RTL" : "LTR";
                    Class<?> loadClass = classLoader.loadClass("android.text.TextDirectionHeuristic");
                    Class<?> loadClass2 = classLoader.loadClass("android.text.TextDirectionHeuristics");
                    f23081d = loadClass2.getField(str).get(loadClass2);
                    cls = loadClass;
                }
                f23080c = StaticLayout.class.getDeclaredConstructor(CharSequence.class, Integer.TYPE, Integer.TYPE, TextPaint.class, Integer.TYPE, Layout.Alignment.class, cls, Float.TYPE, Float.TYPE, Boolean.TYPE, TextUtils.TruncateAt.class, Integer.TYPE, Integer.TYPE);
                f23080c.setAccessible(true);
                f23079b = true;
            } catch (Exception e) {
                throw new StaticLayoutBuilderCompatException(e);
            }
        }
    }

    @NonNull
    /* renamed from: a */
    public StaticLayoutBuilderCompat m20519a(boolean z) {
        this.f23092o = z;
        return this;
    }

    @NonNull
    /* renamed from: a */
    public StaticLayoutBuilderCompat m20524a(float f, float f2) {
        this.f23089l = f;
        this.f23090m = f2;
        return this;
    }

    @NonNull
    /* renamed from: a */
    public StaticLayoutBuilderCompat m20523a(int i) {
        this.f23091n = i;
        return this;
    }

    @NonNull
    /* renamed from: a */
    public StaticLayoutBuilderCompat m20521a(@Nullable TextUtils.TruncateAt truncateAt) {
        this.f23094q = truncateAt;
        return this;
    }

    /* renamed from: a */
    public StaticLayout m20525a() throws StaticLayoutBuilderCompatException {
        if (this.f23082e == null) {
            this.f23082e = "";
        }
        int max = Math.max(0, this.f23084g);
        CharSequence charSequence = this.f23082e;
        if (this.f23088k == 1) {
            charSequence = TextUtils.ellipsize(charSequence, this.f23083f, max, this.f23094q);
        }
        this.f23086i = Math.min(charSequence.length(), this.f23086i);
        if (Build.VERSION.SDK_INT >= 23) {
            if (this.f23093p && this.f23088k == 1) {
                this.f23087j = Layout.Alignment.ALIGN_OPPOSITE;
            }
            StaticLayout.Builder obtain = StaticLayout.Builder.obtain(charSequence, this.f23085h, this.f23086i, this.f23083f, max);
            obtain.setAlignment(this.f23087j);
            obtain.setIncludePad(this.f23092o);
            obtain.setTextDirection(this.f23093p ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR);
            TextUtils.TruncateAt truncateAt = this.f23094q;
            if (truncateAt != null) {
                obtain.setEllipsize(truncateAt);
            }
            obtain.setMaxLines(this.f23088k);
            if (!(this.f23089l == 0.0f && this.f23090m == 1.0f)) {
                obtain.setLineSpacing(this.f23089l, this.f23090m);
            }
            if (this.f23088k > 1) {
                obtain.setHyphenationFrequency(this.f23091n);
            }
            return obtain.build();
        }
        m20518b();
        try {
            Constructor<StaticLayout> constructor = f23080c;
            Preconditions.m39784a(constructor);
            Object obj = f23081d;
            Preconditions.m39784a(obj);
            return constructor.newInstance(charSequence, Integer.valueOf(this.f23085h), Integer.valueOf(this.f23086i), this.f23083f, Integer.valueOf(max), this.f23087j, obj, Float.valueOf(1.0f), Float.valueOf(0.0f), Boolean.valueOf(this.f23092o), null, Integer.valueOf(max), Integer.valueOf(this.f23088k));
        } catch (Exception e) {
            throw new StaticLayoutBuilderCompatException(e);
        }
    }

    /* renamed from: b */
    public StaticLayoutBuilderCompat m20516b(boolean z) {
        this.f23093p = z;
        return this;
    }
}

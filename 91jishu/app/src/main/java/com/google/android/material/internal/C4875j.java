package com.google.android.material.internal;

import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import java.lang.reflect.Constructor;
import p006b.p028g.p037k.C1081h;

/* renamed from: com.google.android.material.internal.j */
/* loaded from: classes.dex */
final class C4875j {

    /* renamed from: a */
    private static boolean f18917a;

    /* renamed from: b */
    private static Constructor<StaticLayout> f18918b;

    /* renamed from: c */
    private static Object f18919c;

    /* renamed from: d */
    private CharSequence f18920d;

    /* renamed from: e */
    private final TextPaint f18921e;

    /* renamed from: f */
    private final int f18922f;

    /* renamed from: h */
    private int f18924h;

    /* renamed from: l */
    private boolean f18928l;

    /* renamed from: g */
    private int f18923g = 0;

    /* renamed from: i */
    private Layout.Alignment f18925i = Layout.Alignment.ALIGN_NORMAL;

    /* renamed from: j */
    private int f18926j = SubsamplingScaleImageView.TILE_SIZE_AUTO;

    /* renamed from: k */
    private boolean f18927k = true;

    /* renamed from: m */
    private TextUtils.TruncateAt f18929m = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.internal.j$a */
    /* loaded from: classes.dex */
    public static class C4876a extends Exception {
        C4876a(Throwable th) {
            super("Error thrown initializing StaticLayout " + th.getMessage(), th);
        }
    }

    private C4875j(CharSequence charSequence, TextPaint textPaint, int i) {
        this.f18920d = charSequence;
        this.f18921e = textPaint;
        this.f18922f = i;
        this.f18924h = charSequence.length();
    }

    /* renamed from: b */
    private void m9335b() {
        Class<?> cls;
        if (f18917a) {
            return;
        }
        try {
            boolean z = this.f18928l && Build.VERSION.SDK_INT >= 23;
            if (Build.VERSION.SDK_INT >= 18) {
                cls = TextDirectionHeuristic.class;
                f18919c = z ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR;
            } else {
                ClassLoader classLoader = C4875j.class.getClassLoader();
                String str = this.f18928l ? "RTL" : "LTR";
                Class<?> loadClass = classLoader.loadClass("android.text.TextDirectionHeuristic");
                Class<?> loadClass2 = classLoader.loadClass("android.text.TextDirectionHeuristics");
                f18919c = loadClass2.getField(str).get(loadClass2);
                cls = loadClass;
            }
            Class cls2 = Integer.TYPE;
            Class cls3 = Float.TYPE;
            Constructor<StaticLayout> declaredConstructor = StaticLayout.class.getDeclaredConstructor(CharSequence.class, cls2, cls2, TextPaint.class, cls2, Layout.Alignment.class, cls, cls3, cls3, Boolean.TYPE, TextUtils.TruncateAt.class, cls2, cls2);
            f18918b = declaredConstructor;
            declaredConstructor.setAccessible(true);
            f18917a = true;
        } catch (Exception e) {
            throw new C4876a(e);
        }
    }

    /* renamed from: c */
    public static C4875j m9334c(CharSequence charSequence, TextPaint textPaint, int i) {
        return new C4875j(charSequence, textPaint, i);
    }

    /* renamed from: a */
    public StaticLayout m9336a() {
        if (this.f18920d == null) {
            this.f18920d = "";
        }
        int max = Math.max(0, this.f18922f);
        CharSequence charSequence = this.f18920d;
        if (this.f18926j == 1) {
            charSequence = TextUtils.ellipsize(charSequence, this.f18921e, max, this.f18929m);
        }
        int min = Math.min(charSequence.length(), this.f18924h);
        this.f18924h = min;
        if (Build.VERSION.SDK_INT < 23) {
            m9335b();
            try {
                return (StaticLayout) ((Constructor) C1081h.m21851c(f18918b)).newInstance(charSequence, Integer.valueOf(this.f18923g), Integer.valueOf(this.f18924h), this.f18921e, Integer.valueOf(max), this.f18925i, C1081h.m21851c(f18919c), Float.valueOf(1.0f), Float.valueOf(0.0f), Boolean.valueOf(this.f18927k), null, Integer.valueOf(max), Integer.valueOf(this.f18926j));
            } catch (Exception e) {
                throw new C4876a(e);
            }
        }
        if (this.f18928l) {
            this.f18925i = Layout.Alignment.ALIGN_OPPOSITE;
        }
        StaticLayout.Builder obtain = StaticLayout.Builder.obtain(charSequence, this.f18923g, min, this.f18921e, max);
        obtain.setAlignment(this.f18925i);
        obtain.setIncludePad(this.f18927k);
        obtain.setTextDirection(this.f18928l ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR);
        TextUtils.TruncateAt truncateAt = this.f18929m;
        if (truncateAt != null) {
            obtain.setEllipsize(truncateAt);
        }
        obtain.setMaxLines(this.f18926j);
        return obtain.build();
    }

    /* renamed from: d */
    public C4875j m9333d(Layout.Alignment alignment) {
        this.f18925i = alignment;
        return this;
    }

    /* renamed from: e */
    public C4875j m9332e(TextUtils.TruncateAt truncateAt) {
        this.f18929m = truncateAt;
        return this;
    }

    /* renamed from: f */
    public C4875j m9331f(boolean z) {
        this.f18927k = z;
        return this;
    }

    /* renamed from: g */
    public C4875j m9330g(boolean z) {
        this.f18928l = z;
        return this;
    }

    /* renamed from: h */
    public C4875j m9329h(int i) {
        this.f18926j = i;
        return this;
    }
}

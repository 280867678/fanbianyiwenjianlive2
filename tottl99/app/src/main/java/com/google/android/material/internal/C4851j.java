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
import p006b.p028g.p037k.C1063h;

/* renamed from: com.google.android.material.internal.j */
/* loaded from: classes.dex */
final class C4851j {

    /* renamed from: a */
    private static boolean f18904a;

    /* renamed from: b */
    private static Constructor<StaticLayout> f18905b;

    /* renamed from: c */
    private static Object f18906c;

    /* renamed from: d */
    private CharSequence f18907d;

    /* renamed from: e */
    private final TextPaint f18908e;

    /* renamed from: f */
    private final int f18909f;

    /* renamed from: h */
    private int f18911h;

    /* renamed from: l */
    private boolean f18915l;

    /* renamed from: g */
    private int f18910g = 0;

    /* renamed from: i */
    private Layout.Alignment f18912i = Layout.Alignment.ALIGN_NORMAL;

    /* renamed from: j */
    private int f18913j = SubsamplingScaleImageView.TILE_SIZE_AUTO;

    /* renamed from: k */
    private boolean f18914k = true;

    /* renamed from: m */
    private TextUtils.TruncateAt f18916m = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.internal.j$a */
    /* loaded from: classes.dex */
    public static class C4852a extends Exception {
        C4852a(Throwable th) {
            super("Error thrown initializing StaticLayout " + th.getMessage(), th);
        }
    }

    private C4851j(CharSequence charSequence, TextPaint textPaint, int i) {
        this.f18907d = charSequence;
        this.f18908e = textPaint;
        this.f18909f = i;
        this.f18911h = charSequence.length();
    }

    /* renamed from: b */
    private void m21685b() {
        Class<?> cls;
        if (f18904a) {
            return;
        }
        try {
            boolean z = this.f18915l && Build.VERSION.SDK_INT >= 23;
            if (Build.VERSION.SDK_INT >= 18) {
                cls = TextDirectionHeuristic.class;
                f18906c = z ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR;
            } else {
                ClassLoader classLoader = C4851j.class.getClassLoader();
                String str = this.f18915l ? "RTL" : "LTR";
                Class<?> loadClass = classLoader.loadClass("android.text.TextDirectionHeuristic");
                Class<?> loadClass2 = classLoader.loadClass("android.text.TextDirectionHeuristics");
                f18906c = loadClass2.getField(str).get(loadClass2);
                cls = loadClass;
            }
            Class cls2 = Integer.TYPE;
            Class cls3 = Float.TYPE;
            Constructor<StaticLayout> declaredConstructor = StaticLayout.class.getDeclaredConstructor(CharSequence.class, cls2, cls2, TextPaint.class, cls2, Layout.Alignment.class, cls, cls3, cls3, Boolean.TYPE, TextUtils.TruncateAt.class, cls2, cls2);
            f18905b = declaredConstructor;
            declaredConstructor.setAccessible(true);
            f18904a = true;
        } catch (Exception e) {
            throw new C4852a(e);
        }
    }

    /* renamed from: c */
    public static C4851j m21686c(CharSequence charSequence, TextPaint textPaint, int i) {
        return new C4851j(charSequence, textPaint, i);
    }

    /* renamed from: a */
    public StaticLayout mo17564a() {
        if (this.f18907d == null) {
            this.f18907d = "";
        }
        int max = Math.max(0, this.f18909f);
        CharSequence charSequence = this.f18907d;
        if (this.f18913j == 1) {
            charSequence = TextUtils.ellipsize(charSequence, this.f18908e, max, this.f18916m);
        }
        int min = Math.min(charSequence.length(), this.f18911h);
        this.f18911h = min;
        if (Build.VERSION.SDK_INT < 23) {
            m21685b();
            try {
                return (StaticLayout) ((Constructor) C1063h.m5965c(f18905b)).newInstance(charSequence, Integer.valueOf(this.f18910g), Integer.valueOf(this.f18911h), this.f18908e, Integer.valueOf(max), this.f18912i, C1063h.m5965c(f18906c), Float.valueOf(1.0f), Float.valueOf(0.0f), Boolean.valueOf(this.f18914k), null, Integer.valueOf(max), Integer.valueOf(this.f18913j));
            } catch (Exception e) {
                throw new C4852a(e);
            }
        }
        if (this.f18915l) {
            this.f18912i = Layout.Alignment.ALIGN_OPPOSITE;
        }
        StaticLayout.Builder obtain = StaticLayout.Builder.obtain(charSequence, this.f18910g, min, this.f18908e, max);
        obtain.setAlignment(this.f18912i);
        obtain.setIncludePad(this.f18914k);
        obtain.setTextDirection(this.f18915l ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR);
        TextUtils.TruncateAt truncateAt = this.f18916m;
        if (truncateAt != null) {
            obtain.setEllipsize(truncateAt);
        }
        obtain.setMaxLines(this.f18913j);
        return obtain.build();
    }

    /* renamed from: d */
    public C4851j mo17565d(Layout.Alignment alignment) {
        this.f18912i = alignment;
        return this;
    }

    /* renamed from: e */
    public C4851j mo17566e(TextUtils.TruncateAt truncateAt) {
        this.f18916m = truncateAt;
        return this;
    }

    /* renamed from: f */
    public C4851j mo17567f(boolean z) {
        this.f18914k = z;
        return this;
    }

    /* renamed from: g */
    public C4851j mo17568g(boolean z) {
        this.f18915l = z;
        return this;
    }

    /* renamed from: h */
    public C4851j mo17569h(int i) {
        this.f18913j = i;
        return this;
    }
}

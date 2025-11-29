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
import p006b.p028g.p037k.C1089h;

/* renamed from: com.google.android.material.internal.j */
/* loaded from: classes.dex */
final class C4948j {

    /* renamed from: a */
    private static boolean f19090a;

    /* renamed from: b */
    private static Constructor<StaticLayout> f19091b;

    /* renamed from: c */
    private static Object f19092c;

    /* renamed from: d */
    private CharSequence f19093d;

    /* renamed from: e */
    private final TextPaint f19094e;

    /* renamed from: f */
    private final int f19095f;

    /* renamed from: h */
    private int f19097h;

    /* renamed from: l */
    private boolean f19101l;

    /* renamed from: g */
    private int f19096g = 0;

    /* renamed from: i */
    private Layout.Alignment f19098i = Layout.Alignment.ALIGN_NORMAL;

    /* renamed from: j */
    private int f19099j = SubsamplingScaleImageView.TILE_SIZE_AUTO;

    /* renamed from: k */
    private boolean f19100k = true;

    /* renamed from: m */
    private TextUtils.TruncateAt f19102m = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.internal.j$a */
    /* loaded from: classes.dex */
    public static class C4949a extends Exception {
        C4949a(Throwable th) {
            super("Error thrown initializing StaticLayout " + th.getMessage(), th);
        }
    }

    private C4948j(CharSequence charSequence, TextPaint textPaint, int i) {
        this.f19093d = charSequence;
        this.f19094e = textPaint;
        this.f19095f = i;
        this.f19097h = charSequence.length();
    }

    /* renamed from: b */
    private void m10245b() {
        Class<?> cls;
        if (f19090a) {
            return;
        }
        try {
            boolean z = this.f19101l && Build.VERSION.SDK_INT >= 23;
            if (Build.VERSION.SDK_INT >= 18) {
                cls = TextDirectionHeuristic.class;
                f19092c = z ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR;
            } else {
                ClassLoader classLoader = C4948j.class.getClassLoader();
                String str = this.f19101l ? "RTL" : "LTR";
                Class<?> loadClass = classLoader.loadClass("android.text.TextDirectionHeuristic");
                Class<?> loadClass2 = classLoader.loadClass("android.text.TextDirectionHeuristics");
                f19092c = loadClass2.getField(str).get(loadClass2);
                cls = loadClass;
            }
            Class cls2 = Integer.TYPE;
            Class cls3 = Float.TYPE;
            Constructor<StaticLayout> declaredConstructor = StaticLayout.class.getDeclaredConstructor(CharSequence.class, cls2, cls2, TextPaint.class, cls2, Layout.Alignment.class, cls, cls3, cls3, Boolean.TYPE, TextUtils.TruncateAt.class, cls2, cls2);
            f19091b = declaredConstructor;
            declaredConstructor.setAccessible(true);
            f19090a = true;
        } catch (Exception e) {
            throw new C4949a(e);
        }
    }

    /* renamed from: c */
    public static C4948j m10244c(CharSequence charSequence, TextPaint textPaint, int i) {
        return new C4948j(charSequence, textPaint, i);
    }

    /* renamed from: a */
    public StaticLayout m10246a() {
        if (this.f19093d == null) {
            this.f19093d = "";
        }
        int max = Math.max(0, this.f19095f);
        CharSequence charSequence = this.f19093d;
        if (this.f19099j == 1) {
            charSequence = TextUtils.ellipsize(charSequence, this.f19094e, max, this.f19102m);
        }
        int min = Math.min(charSequence.length(), this.f19097h);
        this.f19097h = min;
        if (Build.VERSION.SDK_INT < 23) {
            m10245b();
            try {
                return (StaticLayout) ((Constructor) C1089h.m22896c(f19091b)).newInstance(charSequence, Integer.valueOf(this.f19096g), Integer.valueOf(this.f19097h), this.f19094e, Integer.valueOf(max), this.f19098i, C1089h.m22896c(f19092c), Float.valueOf(1.0f), Float.valueOf(0.0f), Boolean.valueOf(this.f19100k), null, Integer.valueOf(max), Integer.valueOf(this.f19099j));
            } catch (Exception e) {
                throw new C4949a(e);
            }
        }
        if (this.f19101l) {
            this.f19098i = Layout.Alignment.ALIGN_OPPOSITE;
        }
        StaticLayout.Builder obtain = StaticLayout.Builder.obtain(charSequence, this.f19096g, min, this.f19094e, max);
        obtain.setAlignment(this.f19098i);
        obtain.setIncludePad(this.f19100k);
        obtain.setTextDirection(this.f19101l ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR);
        TextUtils.TruncateAt truncateAt = this.f19102m;
        if (truncateAt != null) {
            obtain.setEllipsize(truncateAt);
        }
        obtain.setMaxLines(this.f19099j);
        return obtain.build();
    }

    /* renamed from: d */
    public C4948j m10243d(Layout.Alignment alignment) {
        this.f19098i = alignment;
        return this;
    }

    /* renamed from: e */
    public C4948j m10242e(TextUtils.TruncateAt truncateAt) {
        this.f19102m = truncateAt;
        return this;
    }

    /* renamed from: f */
    public C4948j m10241f(boolean z) {
        this.f19100k = z;
        return this;
    }

    /* renamed from: g */
    public C4948j m10240g(boolean z) {
        this.f19101l = z;
        return this;
    }

    /* renamed from: h */
    public C4948j m10239h(int i) {
        this.f19099j = i;
        return this;
    }
}

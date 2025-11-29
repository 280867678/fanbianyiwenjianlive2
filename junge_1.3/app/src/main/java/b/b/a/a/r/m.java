package b.b.a.a.r;

import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import java.lang.reflect.Constructor;

/* loaded from: classes.dex */
public final class m {
    public static boolean j;
    public static Constructor<StaticLayout> k;
    public static Object l;

    /* renamed from: a  reason: collision with root package name */
    public CharSequence f2279a;

    /* renamed from: b  reason: collision with root package name */
    public final TextPaint f2280b;

    /* renamed from: c  reason: collision with root package name */
    public final int f2281c;

    /* renamed from: d  reason: collision with root package name */
    public int f2282d;
    public boolean h;

    /* renamed from: e  reason: collision with root package name */
    public Layout.Alignment f2283e = Layout.Alignment.ALIGN_NORMAL;

    /* renamed from: f  reason: collision with root package name */
    public int f2284f = Integer.MAX_VALUE;

    /* renamed from: g  reason: collision with root package name */
    public boolean f2285g = true;
    public TextUtils.TruncateAt i = null;

    /* loaded from: classes.dex */
    public static class a extends Exception {
        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public a(java.lang.Throwable r3) {
            /*
                r2 = this;
                java.lang.String r0 = "Error thrown initializing StaticLayout "
                java.lang.StringBuilder r0 = b.a.a.a.a.i(r0)
                java.lang.String r1 = r3.getMessage()
                r0.append(r1)
                java.lang.String r0 = r0.toString()
                r2.<init>(r0, r3)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: b.b.a.a.r.m.a.<init>(java.lang.Throwable):void");
        }
    }

    public m(CharSequence charSequence, TextPaint textPaint, int i) {
        this.f2279a = charSequence;
        this.f2280b = textPaint;
        this.f2281c = i;
        this.f2282d = charSequence.length();
    }

    public StaticLayout a() {
        Class<?> cls;
        if (this.f2279a == null) {
            this.f2279a = "";
        }
        int max = Math.max(0, this.f2281c);
        CharSequence charSequence = this.f2279a;
        if (this.f2284f == 1) {
            charSequence = TextUtils.ellipsize(charSequence, this.f2280b, max, this.i);
        }
        int min = Math.min(charSequence.length(), this.f2282d);
        this.f2282d = min;
        int i = Build.VERSION.SDK_INT;
        if (i >= 23) {
            if (this.h) {
                this.f2283e = Layout.Alignment.ALIGN_OPPOSITE;
            }
            StaticLayout.Builder obtain = StaticLayout.Builder.obtain(charSequence, 0, min, this.f2280b, max);
            obtain.setAlignment(this.f2283e);
            obtain.setIncludePad(this.f2285g);
            obtain.setTextDirection(this.h ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR);
            TextUtils.TruncateAt truncateAt = this.i;
            if (truncateAt != null) {
                obtain.setEllipsize(truncateAt);
            }
            obtain.setMaxLines(this.f2284f);
            return obtain.build();
        }
        if (!j) {
            try {
                boolean z = this.h && i >= 23;
                if (i >= 18) {
                    cls = TextDirectionHeuristic.class;
                    l = z ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR;
                } else {
                    ClassLoader classLoader = m.class.getClassLoader();
                    String str = this.h ? "RTL" : "LTR";
                    cls = classLoader.loadClass("android.text.TextDirectionHeuristic");
                    Class<?> loadClass = classLoader.loadClass("android.text.TextDirectionHeuristics");
                    l = loadClass.getField(str).get(loadClass);
                }
                Class cls2 = Integer.TYPE;
                Class cls3 = Float.TYPE;
                Constructor<StaticLayout> declaredConstructor = StaticLayout.class.getDeclaredConstructor(CharSequence.class, cls2, cls2, TextPaint.class, cls2, Layout.Alignment.class, cls, cls3, cls3, Boolean.TYPE, TextUtils.TruncateAt.class, cls2, cls2);
                k = declaredConstructor;
                declaredConstructor.setAccessible(true);
                j = true;
            } catch (Exception e2) {
                throw new a(e2);
            }
        }
        try {
            Constructor<StaticLayout> constructor = k;
            constructor.getClass();
            Object obj = l;
            obj.getClass();
            return constructor.newInstance(charSequence, 0, Integer.valueOf(this.f2282d), this.f2280b, Integer.valueOf(max), this.f2283e, obj, Float.valueOf(1.0f), Float.valueOf(0.0f), Boolean.valueOf(this.f2285g), null, Integer.valueOf(max), Integer.valueOf(this.f2284f));
        } catch (Exception e3) {
            throw new a(e3);
        }
    }
}

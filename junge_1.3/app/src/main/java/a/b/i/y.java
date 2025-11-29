package a.b.i;

import a.b.b;
import a.h.c.b.g;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.Arrays;

/* loaded from: classes.dex */
public class y {

    /* renamed from: a  reason: collision with root package name */
    public final TextView f492a;

    /* renamed from: b  reason: collision with root package name */
    public v0 f493b;

    /* renamed from: c  reason: collision with root package name */
    public v0 f494c;

    /* renamed from: d  reason: collision with root package name */
    public v0 f495d;

    /* renamed from: e  reason: collision with root package name */
    public v0 f496e;

    /* renamed from: f  reason: collision with root package name */
    public v0 f497f;

    /* renamed from: g  reason: collision with root package name */
    public v0 f498g;
    public v0 h;
    public final a0 i;
    public int j = 0;
    public int k = -1;
    public Typeface l;
    public boolean m;

    /* loaded from: classes.dex */
    public static class a extends g.a {

        /* renamed from: a  reason: collision with root package name */
        public final WeakReference<y> f499a;

        /* renamed from: b  reason: collision with root package name */
        public final int f500b;

        /* renamed from: c  reason: collision with root package name */
        public final int f501c;

        /* renamed from: a.b.i.y$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public class RunnableC0009a implements Runnable {

            /* renamed from: b  reason: collision with root package name */
            public final WeakReference<y> f502b;

            /* renamed from: c  reason: collision with root package name */
            public final Typeface f503c;

            public RunnableC0009a(a aVar, WeakReference<y> weakReference, Typeface typeface) {
                this.f502b = weakReference;
                this.f503c = typeface;
            }

            @Override // java.lang.Runnable
            public void run() {
                y yVar = this.f502b.get();
                if (yVar != null) {
                    Typeface typeface = this.f503c;
                    if (yVar.m) {
                        yVar.f492a.setTypeface(typeface);
                        yVar.l = typeface;
                    }
                }
            }
        }

        public a(y yVar, int i, int i2) {
            this.f499a = new WeakReference<>(yVar);
            this.f500b = i;
            this.f501c = i2;
        }

        @Override // a.h.c.b.g.a
        public void c(int i) {
        }

        @Override // a.h.c.b.g.a
        public void d(Typeface typeface) {
            int i;
            y yVar = this.f499a.get();
            if (yVar != null) {
                if (Build.VERSION.SDK_INT >= 28 && (i = this.f500b) != -1) {
                    typeface = Typeface.create(typeface, i, (this.f501c & 2) != 0);
                }
                yVar.f492a.post(new RunnableC0009a(this, this.f499a, typeface));
            }
        }
    }

    public y(TextView textView) {
        this.f492a = textView;
        this.i = new a0(textView);
    }

    public static v0 c(Context context, j jVar, int i) {
        ColorStateList d2 = jVar.d(context, i);
        if (d2 == null) {
            return null;
        }
        v0 v0Var = new v0();
        v0Var.f467d = true;
        v0Var.f464a = d2;
        return v0Var;
    }

    public final void a(Drawable drawable, v0 v0Var) {
        if (drawable != null && v0Var != null) {
            j.f(drawable, v0Var, this.f492a.getDrawableState());
        }
    }

    public void b() {
        if (!(this.f493b == null && this.f494c == null && this.f495d == null && this.f496e == null)) {
            Drawable[] compoundDrawables = this.f492a.getCompoundDrawables();
            a(compoundDrawables[0], this.f493b);
            a(compoundDrawables[1], this.f494c);
            a(compoundDrawables[2], this.f495d);
            a(compoundDrawables[3], this.f496e);
        }
        if (this.f497f != null || this.f498g != null) {
            Drawable[] compoundDrawablesRelative = this.f492a.getCompoundDrawablesRelative();
            a(compoundDrawablesRelative[0], this.f497f);
            a(compoundDrawablesRelative[2], this.f498g);
        }
    }

    public boolean d() {
        a0 a0Var = this.i;
        return a0Var.i() && a0Var.f298a != 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00fb  */
    @android.annotation.SuppressLint({"NewApi"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void e(android.util.AttributeSet r29, int r30) {
        /*
            Method dump skipped, instructions count: 1124
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: a.b.i.y.e(android.util.AttributeSet, int):void");
    }

    public void f(Context context, int i) {
        String m;
        ColorStateList c2;
        x0 x0Var = new x0(context, context.obtainStyledAttributes(i, b.y));
        if (x0Var.o(14)) {
            this.f492a.setAllCaps(x0Var.a(14, false));
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 23 && x0Var.o(3) && (c2 = x0Var.c(3)) != null) {
            this.f492a.setTextColor(c2);
        }
        if (x0Var.o(0) && x0Var.f(0, -1) == 0) {
            this.f492a.setTextSize(0, 0.0f);
        }
        j(context, x0Var);
        if (i2 >= 26 && x0Var.o(13) && (m = x0Var.m(13)) != null) {
            this.f492a.setFontVariationSettings(m);
        }
        x0Var.f490b.recycle();
        Typeface typeface = this.l;
        if (typeface != null) {
            this.f492a.setTypeface(typeface, this.j);
        }
    }

    public void g(int i, int i2, int i3, int i4) {
        a0 a0Var = this.i;
        if (a0Var.i()) {
            DisplayMetrics displayMetrics = a0Var.j.getResources().getDisplayMetrics();
            a0Var.j(TypedValue.applyDimension(i4, i, displayMetrics), TypedValue.applyDimension(i4, i2, displayMetrics), TypedValue.applyDimension(i4, i3, displayMetrics));
            if (a0Var.g()) {
                a0Var.a();
            }
        }
    }

    public void h(int[] iArr, int i) {
        a0 a0Var = this.i;
        if (a0Var.i()) {
            int length = iArr.length;
            if (length > 0) {
                int[] iArr2 = new int[length];
                if (i == 0) {
                    iArr2 = Arrays.copyOf(iArr, length);
                } else {
                    DisplayMetrics displayMetrics = a0Var.j.getResources().getDisplayMetrics();
                    for (int i2 = 0; i2 < length; i2++) {
                        iArr2[i2] = Math.round(TypedValue.applyDimension(i, iArr[i2], displayMetrics));
                    }
                }
                a0Var.f303f = a0Var.b(iArr2);
                if (!a0Var.h()) {
                    StringBuilder i3 = b.a.a.a.a.i("None of the preset sizes is valid: ");
                    i3.append(Arrays.toString(iArr));
                    throw new IllegalArgumentException(i3.toString());
                }
            } else {
                a0Var.f304g = false;
            }
            if (a0Var.g()) {
                a0Var.a();
            }
        }
    }

    public void i(int i) {
        a0 a0Var = this.i;
        if (!a0Var.i()) {
            return;
        }
        if (i == 0) {
            a0Var.f298a = 0;
            a0Var.f301d = -1.0f;
            a0Var.f302e = -1.0f;
            a0Var.f300c = -1.0f;
            a0Var.f303f = new int[0];
            a0Var.f299b = false;
        } else if (i == 1) {
            DisplayMetrics displayMetrics = a0Var.j.getResources().getDisplayMetrics();
            a0Var.j(TypedValue.applyDimension(2, 12.0f, displayMetrics), TypedValue.applyDimension(2, 112.0f, displayMetrics), 1.0f);
            if (a0Var.g()) {
                a0Var.a();
            }
        } else {
            throw new IllegalArgumentException(b.a.a.a.a.b("Unknown auto-size text type: ", i));
        }
    }

    public final void j(Context context, x0 x0Var) {
        String m;
        Typeface typeface;
        Typeface typeface2;
        int i = Build.VERSION.SDK_INT;
        this.j = x0Var.j(2, this.j);
        boolean z = false;
        if (i >= 28) {
            int j = x0Var.j(11, -1);
            this.k = j;
            if (j != -1) {
                this.j = (this.j & 2) | 0;
            }
        }
        int i2 = 10;
        if (x0Var.o(10) || x0Var.o(12)) {
            this.l = null;
            if (x0Var.o(12)) {
                i2 = 12;
            }
            int i3 = this.k;
            int i4 = this.j;
            if (!context.isRestricted()) {
                try {
                    Typeface i5 = x0Var.i(i2, this.j, new a(this, i3, i4));
                    if (i5 != null) {
                        if (i >= 28 && this.k != -1) {
                            i5 = Typeface.create(Typeface.create(i5, 0), this.k, (this.j & 2) != 0);
                        }
                        this.l = i5;
                    }
                    this.m = this.l == null;
                } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
                }
            }
            if (this.l == null && (m = x0Var.m(i2)) != null) {
                if (i < 28 || this.k == -1) {
                    typeface = Typeface.create(m, this.j);
                } else {
                    Typeface create = Typeface.create(m, 0);
                    int i6 = this.k;
                    if ((this.j & 2) != 0) {
                        z = true;
                    }
                    typeface = Typeface.create(create, i6, z);
                }
                this.l = typeface;
            }
        } else if (x0Var.o(1)) {
            this.m = false;
            int j2 = x0Var.j(1, 1);
            if (j2 == 1) {
                typeface2 = Typeface.SANS_SERIF;
            } else if (j2 == 2) {
                typeface2 = Typeface.SERIF;
            } else if (j2 == 3) {
                typeface2 = Typeface.MONOSPACE;
            } else {
                return;
            }
            this.l = typeface2;
        }
    }
}

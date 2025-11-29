package a.b.i;

import a.h.j.l;
import a.h.j.m;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;

/* loaded from: classes.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    public final View f333a;

    /* renamed from: d  reason: collision with root package name */
    public v0 f336d;

    /* renamed from: e  reason: collision with root package name */
    public v0 f337e;

    /* renamed from: f  reason: collision with root package name */
    public v0 f338f;

    /* renamed from: c  reason: collision with root package name */
    public int f335c = -1;

    /* renamed from: b  reason: collision with root package name */
    public final j f334b = j.a();

    public e(View view) {
        this.f333a = view;
    }

    public void a() {
        Drawable background = this.f333a.getBackground();
        if (background != null) {
            int i = Build.VERSION.SDK_INT;
            boolean z = true;
            if (i <= 21 ? i == 21 : this.f336d != null) {
                if (this.f338f == null) {
                    this.f338f = new v0();
                }
                v0 v0Var = this.f338f;
                PorterDuff.Mode mode = null;
                v0Var.f464a = null;
                v0Var.f467d = false;
                v0Var.f465b = null;
                v0Var.f466c = false;
                ColorStateList h = m.h(this.f333a);
                if (h != null) {
                    v0Var.f467d = true;
                    v0Var.f464a = h;
                }
                View view = this.f333a;
                if (i >= 21) {
                    mode = view.getBackgroundTintMode();
                } else if (view instanceof l) {
                    mode = ((l) view).getSupportBackgroundTintMode();
                }
                if (mode != null) {
                    v0Var.f466c = true;
                    v0Var.f465b = mode;
                }
                if (v0Var.f467d || v0Var.f466c) {
                    j.f(background, v0Var, this.f333a.getDrawableState());
                } else {
                    z = false;
                }
                if (z) {
                    return;
                }
            }
            v0 v0Var2 = this.f337e;
            if (v0Var2 != null) {
                j.f(background, v0Var2, this.f333a.getDrawableState());
                return;
            }
            v0 v0Var3 = this.f336d;
            if (v0Var3 != null) {
                j.f(background, v0Var3, this.f333a.getDrawableState());
            }
        }
    }

    public ColorStateList b() {
        v0 v0Var = this.f337e;
        if (v0Var != null) {
            return v0Var.f464a;
        }
        return null;
    }

    public PorterDuff.Mode c() {
        v0 v0Var = this.f337e;
        if (v0Var != null) {
            return v0Var.f465b;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0065 A[Catch: all -> 0x006d, TryCatch #0 {all -> 0x006d, blocks: (B:3:0x000f, B:5:0x0016, B:7:0x002c, B:8:0x002f, B:10:0x0038, B:12:0x0042, B:14:0x0047, B:16:0x0051, B:23:0x005f, B:25:0x0065, B:28:0x006f, B:29:0x0073, B:31:0x0077, B:32:0x007c, B:34:0x0083, B:36:0x0092, B:38:0x0097, B:40:0x00a1, B:45:0x00ac, B:47:0x00b2, B:48:0x00b9, B:49:0x00bd, B:51:0x00c1), top: B:56:0x000f }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void d(android.util.AttributeSet r8, int r9) {
        /*
            r7 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            android.view.View r1 = r7.f333a
            android.content.Context r1 = r1.getContext()
            int[] r2 = a.b.b.B
            r3 = 0
            a.b.i.x0 r8 = a.b.i.x0.q(r1, r8, r2, r9, r3)
            boolean r9 = r8.o(r3)     // Catch: all -> 0x006d
            r1 = -1
            if (r9 == 0) goto L_0x002f
            int r9 = r8.l(r3, r1)     // Catch: all -> 0x006d
            r7.f335c = r9     // Catch: all -> 0x006d
            a.b.i.j r9 = r7.f334b     // Catch: all -> 0x006d
            android.view.View r2 = r7.f333a     // Catch: all -> 0x006d
            android.content.Context r2 = r2.getContext()     // Catch: all -> 0x006d
            int r4 = r7.f335c     // Catch: all -> 0x006d
            android.content.res.ColorStateList r9 = r9.d(r2, r4)     // Catch: all -> 0x006d
            if (r9 == 0) goto L_0x002f
            r7.g(r9)     // Catch: all -> 0x006d
        L_0x002f:
            r9 = 1
            boolean r2 = r8.o(r9)     // Catch: all -> 0x006d
            r4 = 21
            if (r2 == 0) goto L_0x007c
            android.view.View r2 = r7.f333a     // Catch: all -> 0x006d
            android.content.res.ColorStateList r5 = r8.c(r9)     // Catch: all -> 0x006d
            java.util.WeakHashMap<android.view.View, java.lang.String> r6 = a.h.j.m.f910a     // Catch: all -> 0x006d
            if (r0 < r4) goto L_0x0073
            r2.setBackgroundTintList(r5)     // Catch: all -> 0x006d
            if (r0 != r4) goto L_0x007c
            android.graphics.drawable.Drawable r5 = r2.getBackground()     // Catch: all -> 0x006d
            android.content.res.ColorStateList r6 = r2.getBackgroundTintList()     // Catch: all -> 0x006d
            if (r6 != 0) goto L_0x005a
            android.graphics.PorterDuff$Mode r6 = r2.getBackgroundTintMode()     // Catch: all -> 0x006d
            if (r6 == 0) goto L_0x0058
            goto L_0x005a
        L_0x0058:
            r6 = 0
            goto L_0x005b
        L_0x005a:
            r6 = 1
        L_0x005b:
            if (r5 == 0) goto L_0x007c
            if (r6 == 0) goto L_0x007c
            boolean r6 = r5.isStateful()     // Catch: all -> 0x006d
            if (r6 == 0) goto L_0x006f
            int[] r6 = r2.getDrawableState()     // Catch: all -> 0x006d
            r5.setState(r6)     // Catch: all -> 0x006d
            goto L_0x006f
        L_0x006d:
            r9 = move-exception
            goto L_0x00cc
        L_0x006f:
            r2.setBackground(r5)     // Catch: all -> 0x006d
            goto L_0x007c
        L_0x0073:
            boolean r6 = r2 instanceof a.h.j.l     // Catch: all -> 0x006d
            if (r6 == 0) goto L_0x007c
            a.h.j.l r2 = (a.h.j.l) r2     // Catch: all -> 0x006d
            r2.setSupportBackgroundTintList(r5)     // Catch: all -> 0x006d
        L_0x007c:
            r2 = 2
            boolean r5 = r8.o(r2)     // Catch: all -> 0x006d
            if (r5 == 0) goto L_0x00c6
            android.view.View r5 = r7.f333a     // Catch: all -> 0x006d
            int r1 = r8.j(r2, r1)     // Catch: all -> 0x006d
            r2 = 0
            android.graphics.PorterDuff$Mode r1 = a.b.i.e0.d(r1, r2)     // Catch: all -> 0x006d
            java.util.WeakHashMap<android.view.View, java.lang.String> r2 = a.h.j.m.f910a     // Catch: all -> 0x006d
            if (r0 < r4) goto L_0x00bd
            r5.setBackgroundTintMode(r1)     // Catch: all -> 0x006d
            if (r0 != r4) goto L_0x00c6
            android.graphics.drawable.Drawable r0 = r5.getBackground()     // Catch: all -> 0x006d
            android.content.res.ColorStateList r1 = r5.getBackgroundTintList()     // Catch: all -> 0x006d
            if (r1 != 0) goto L_0x00a7
            android.graphics.PorterDuff$Mode r1 = r5.getBackgroundTintMode()     // Catch: all -> 0x006d
            if (r1 == 0) goto L_0x00a8
        L_0x00a7:
            r3 = 1
        L_0x00a8:
            if (r0 == 0) goto L_0x00c6
            if (r3 == 0) goto L_0x00c6
            boolean r9 = r0.isStateful()     // Catch: all -> 0x006d
            if (r9 == 0) goto L_0x00b9
            int[] r9 = r5.getDrawableState()     // Catch: all -> 0x006d
            r0.setState(r9)     // Catch: all -> 0x006d
        L_0x00b9:
            r5.setBackground(r0)     // Catch: all -> 0x006d
            goto L_0x00c6
        L_0x00bd:
            boolean r9 = r5 instanceof a.h.j.l     // Catch: all -> 0x006d
            if (r9 == 0) goto L_0x00c6
            a.h.j.l r5 = (a.h.j.l) r5     // Catch: all -> 0x006d
            r5.setSupportBackgroundTintMode(r1)     // Catch: all -> 0x006d
        L_0x00c6:
            android.content.res.TypedArray r8 = r8.f490b
            r8.recycle()
            return
        L_0x00cc:
            android.content.res.TypedArray r8 = r8.f490b
            r8.recycle()
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: a.b.i.e.d(android.util.AttributeSet, int):void");
    }

    public void e() {
        this.f335c = -1;
        g(null);
        a();
    }

    public void f(int i) {
        this.f335c = i;
        j jVar = this.f334b;
        g(jVar != null ? jVar.d(this.f333a.getContext(), i) : null);
        a();
    }

    public void g(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.f336d == null) {
                this.f336d = new v0();
            }
            v0 v0Var = this.f336d;
            v0Var.f464a = colorStateList;
            v0Var.f467d = true;
        } else {
            this.f336d = null;
        }
        a();
    }

    public void h(ColorStateList colorStateList) {
        if (this.f337e == null) {
            this.f337e = new v0();
        }
        v0 v0Var = this.f337e;
        v0Var.f464a = colorStateList;
        v0Var.f467d = true;
        a();
    }

    public void i(PorterDuff.Mode mode) {
        if (this.f337e == null) {
            this.f337e = new v0();
        }
        v0 v0Var = this.f337e;
        v0Var.f465b = mode;
        v0Var.f466c = true;
        a();
    }
}

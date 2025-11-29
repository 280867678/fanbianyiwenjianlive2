package a.b.w.d.a;

import a.b.a.g0;
import a.b.a.h0;
import a.b.a.l0;
import a.b.a.o0;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.SparseArray;
import com.pgl.sys.ces.out.ISdkLite;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: DrawableContainer.java */
@o0({o0.a.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class b extends Drawable implements Drawable.Callback {
    private static final boolean n = false;
    private static final String o = "DrawableContainer";
    private static final boolean p = true;

    /* renamed from: a  reason: collision with root package name */
    private c f684a;

    /* renamed from: b  reason: collision with root package name */
    private Rect f685b;

    /* renamed from: c  reason: collision with root package name */
    private Drawable f686c;

    /* renamed from: d  reason: collision with root package name */
    private Drawable f687d;

    /* renamed from: f  reason: collision with root package name */
    private boolean f689f;

    /* renamed from: i  reason: collision with root package name */
    private boolean f692i;

    /* renamed from: j  reason: collision with root package name */
    private Runnable f693j;

    /* renamed from: k  reason: collision with root package name */
    private long f694k;
    private long l;
    private C0039b m;

    /* renamed from: e  reason: collision with root package name */
    private int f688e = ISdkLite.REGION_UNSET;

    /* renamed from: g  reason: collision with root package name */
    private int f690g = -1;

    /* renamed from: h  reason: collision with root package name */
    private int f691h = -1;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DrawableContainer.java */
    /* loaded from: classes.dex */
    public class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.a(true);
            b.this.invalidateSelf();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DrawableContainer.java */
    /* renamed from: a.b.w.d.a.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0039b implements Drawable.Callback {

        /* renamed from: a  reason: collision with root package name */
        private Drawable.Callback f696a;

        C0039b() {
        }

        public C0039b a(Drawable.Callback callback) {
            this.f696a = callback;
            return this;
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(@g0 Drawable drawable) {
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void scheduleDrawable(@g0 Drawable drawable, @g0 Runnable runnable, long j2) {
            Drawable.Callback callback = this.f696a;
            if (callback != null) {
                callback.scheduleDrawable(drawable, runnable, j2);
            }
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void unscheduleDrawable(@g0 Drawable drawable, @g0 Runnable runnable) {
            Drawable.Callback callback = this.f696a;
            if (callback != null) {
                callback.unscheduleDrawable(drawable, runnable);
            }
        }

        public Drawable.Callback a() {
            Drawable.Callback callback = this.f696a;
            this.f696a = null;
            return callback;
        }
    }

    @SuppressLint({"WrongConstant"})
    @TargetApi(23)
    private boolean d() {
        return isAutoMirrored() && getLayoutDirection() == 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean a(int r9) {
        /*
            r8 = this;
            int r0 = r8.f690g
            r1 = 0
            if (r9 != r0) goto L_0x0006
            return r1
        L_0x0006:
            long r2 = android.os.SystemClock.uptimeMillis()
            a.b.w.d.a.b$c r0 = r8.f684a
            int r0 = r0.B
            r4 = -1
            r5 = 0
            r6 = 0
            if (r0 <= 0) goto L_0x0035
            android.graphics.drawable.Drawable r0 = r8.f687d
            if (r0 == 0) goto L_0x001b
            r0.setVisible(r1, r1)
        L_0x001b:
            android.graphics.drawable.Drawable r0 = r8.f686c
            if (r0 == 0) goto L_0x002e
            r8.f687d = r0
            int r0 = r8.f690g
            r8.f691h = r0
            a.b.w.d.a.b$c r0 = r8.f684a
            int r0 = r0.B
            long r0 = (long) r0
            long r0 = r0 + r2
            r8.l = r0
            goto L_0x003c
        L_0x002e:
            r8.f687d = r5
            r8.f691h = r4
            r8.l = r6
            goto L_0x003c
        L_0x0035:
            android.graphics.drawable.Drawable r0 = r8.f686c
            if (r0 == 0) goto L_0x003c
            r0.setVisible(r1, r1)
        L_0x003c:
            if (r9 < 0) goto L_0x005c
            a.b.w.d.a.b$c r0 = r8.f684a
            int r1 = r0.f704h
            if (r9 >= r1) goto L_0x005c
            android.graphics.drawable.Drawable r0 = r0.a(r9)
            r8.f686c = r0
            r8.f690g = r9
            if (r0 == 0) goto L_0x0060
            a.b.w.d.a.b$c r9 = r8.f684a
            int r9 = r9.A
            if (r9 <= 0) goto L_0x0058
            long r4 = (long) r9
            long r2 = r2 + r4
            r8.f694k = r2
        L_0x0058:
            r8.a(r0)
            goto L_0x0060
        L_0x005c:
            r8.f686c = r5
            r8.f690g = r4
        L_0x0060:
            long r0 = r8.f694k
            r9 = 1
            int r2 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r2 != 0) goto L_0x006d
            long r0 = r8.l
            int r2 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r2 == 0) goto L_0x007f
        L_0x006d:
            java.lang.Runnable r0 = r8.f693j
            if (r0 != 0) goto L_0x0079
            a.b.w.d.a.b$a r0 = new a.b.w.d.a.b$a
            r0.<init>()
            r8.f693j = r0
            goto L_0x007c
        L_0x0079:
            r8.unscheduleSelf(r0)
        L_0x007c:
            r8.a(r9)
        L_0x007f:
            r8.invalidateSelf()
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: a.b.w.d.a.b.a(int):boolean");
    }

    @Override // android.graphics.drawable.Drawable
    @l0(21)
    public void applyTheme(@g0 Resources.Theme theme) {
        this.f684a.a(theme);
    }

    void b(int i2) {
        a(i2);
    }

    public void c(int i2) {
        this.f684a.A = i2;
    }

    @Override // android.graphics.drawable.Drawable
    @l0(21)
    public boolean canApplyTheme() {
        return this.f684a.canApplyTheme();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@g0 Canvas canvas) {
        Drawable drawable = this.f686c;
        if (drawable != null) {
            drawable.draw(canvas);
        }
        Drawable drawable2 = this.f687d;
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f688e;
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        return super.getChangingConfigurations() | this.f684a.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (!this.f684a.a()) {
            return null;
        }
        this.f684a.f700d = getChangingConfigurations();
        return this.f684a;
    }

    @Override // android.graphics.drawable.Drawable
    @g0
    public Drawable getCurrent() {
        return this.f686c;
    }

    @Override // android.graphics.drawable.Drawable
    public void getHotspotBounds(@g0 Rect rect) {
        Rect rect2 = this.f685b;
        if (rect2 != null) {
            rect.set(rect2);
        } else {
            super.getHotspotBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        if (this.f684a.o()) {
            return this.f684a.f();
        }
        Drawable drawable = this.f686c;
        if (drawable != null) {
            return drawable.getIntrinsicHeight();
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        if (this.f684a.o()) {
            return this.f684a.j();
        }
        Drawable drawable = this.f686c;
        if (drawable != null) {
            return drawable.getIntrinsicWidth();
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        if (this.f684a.o()) {
            return this.f684a.g();
        }
        Drawable drawable = this.f686c;
        if (drawable != null) {
            return drawable.getMinimumHeight();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        if (this.f684a.o()) {
            return this.f684a.h();
        }
        Drawable drawable = this.f686c;
        if (drawable != null) {
            return drawable.getMinimumWidth();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f686c;
        if (drawable == null || !drawable.isVisible()) {
            return -2;
        }
        return this.f684a.m();
    }

    @Override // android.graphics.drawable.Drawable
    @l0(21)
    public void getOutline(@g0 Outline outline) {
        Drawable drawable = this.f686c;
        if (drawable != null) {
            drawable.getOutline(outline);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(@g0 Rect rect) {
        boolean z;
        Rect i2 = this.f684a.i();
        if (i2 != null) {
            rect.set(i2);
            z = (i2.right | ((i2.left | i2.top) | i2.bottom)) != 0;
        } else {
            Drawable drawable = this.f686c;
            if (drawable != null) {
                z = drawable.getPadding(rect);
            } else {
                z = super.getPadding(rect);
            }
        }
        if (d()) {
            int i3 = rect.left;
            rect.left = rect.right;
            rect.right = i3;
        }
        return z;
    }

    public void invalidateDrawable(@g0 Drawable drawable) {
        c cVar = this.f684a;
        if (cVar != null) {
            cVar.n();
        }
        if (drawable == this.f686c && getCallback() != null) {
            getCallback().invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        return this.f684a.C;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return this.f684a.p();
    }

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        boolean z;
        Drawable drawable = this.f687d;
        if (drawable != null) {
            drawable.jumpToCurrentState();
            this.f687d = null;
            this.f691h = -1;
            z = true;
        } else {
            z = false;
        }
        Drawable drawable2 = this.f686c;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
            if (this.f689f) {
                this.f686c.setAlpha(this.f688e);
            }
        }
        if (this.l != 0) {
            this.l = 0L;
            z = true;
        }
        if (this.f694k != 0) {
            this.f694k = 0L;
            z = true;
        }
        if (z) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    @g0
    public Drawable mutate() {
        if (!this.f692i && super.mutate() == this) {
            c b2 = b();
            b2.q();
            a(b2);
            this.f692i = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        Drawable drawable = this.f687d;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
        Drawable drawable2 = this.f686c;
        if (drawable2 != null) {
            drawable2.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i2) {
        return this.f684a.b(i2, c());
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i2) {
        Drawable drawable = this.f687d;
        if (drawable != null) {
            return drawable.setLevel(i2);
        }
        Drawable drawable2 = this.f686c;
        if (drawable2 != null) {
            return drawable2.setLevel(i2);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        Drawable drawable = this.f687d;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        Drawable drawable2 = this.f686c;
        if (drawable2 != null) {
            return drawable2.setState(iArr);
        }
        return false;
    }

    public void scheduleDrawable(@g0 Drawable drawable, @g0 Runnable runnable, long j2) {
        if (drawable == this.f686c && getCallback() != null) {
            getCallback().scheduleDrawable(this, runnable, j2);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i2) {
        if (!this.f689f || this.f688e != i2) {
            this.f689f = true;
            this.f688e = i2;
            Drawable drawable = this.f686c;
            if (drawable == null) {
                return;
            }
            if (this.f694k == 0) {
                drawable.setAlpha(i2);
            } else {
                a(false);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z) {
        c cVar = this.f684a;
        if (cVar.C != z) {
            cVar.C = z;
            Drawable drawable = this.f686c;
            if (drawable != null) {
                android.support.v4.graphics.drawable.a.a(drawable, cVar.C);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        c cVar = this.f684a;
        cVar.E = true;
        if (cVar.D != colorFilter) {
            cVar.D = colorFilter;
            Drawable drawable = this.f686c;
            if (drawable != null) {
                drawable.setColorFilter(colorFilter);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z) {
        c cVar = this.f684a;
        if (cVar.x != z) {
            cVar.x = z;
            Drawable drawable = this.f686c;
            if (drawable != null) {
                drawable.setDither(cVar.x);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspot(float f2, float f3) {
        Drawable drawable = this.f686c;
        if (drawable != null) {
            android.support.v4.graphics.drawable.a.a(drawable, f2, f3);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspotBounds(int i2, int i3, int i4, int i5) {
        Rect rect = this.f685b;
        if (rect == null) {
            this.f685b = new Rect(i2, i3, i4, i5);
        } else {
            rect.set(i2, i3, i4, i5);
        }
        Drawable drawable = this.f686c;
        if (drawable != null) {
            android.support.v4.graphics.drawable.a.a(drawable, i2, i3, i4, i5);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        c cVar = this.f684a;
        cVar.H = true;
        if (cVar.F != colorStateList) {
            cVar.F = colorStateList;
            android.support.v4.graphics.drawable.a.a(this.f686c, colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(@g0 PorterDuff.Mode mode) {
        c cVar = this.f684a;
        cVar.I = true;
        if (cVar.G != mode) {
            cVar.G = mode;
            android.support.v4.graphics.drawable.a.a(this.f686c, mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        Drawable drawable = this.f687d;
        if (drawable != null) {
            drawable.setVisible(z, z2);
        }
        Drawable drawable2 = this.f686c;
        if (drawable2 != null) {
            drawable2.setVisible(z, z2);
        }
        return visible;
    }

    public void unscheduleDrawable(@g0 Drawable drawable, @g0 Runnable runnable) {
        if (drawable == this.f686c && getCallback() != null) {
            getCallback().unscheduleDrawable(this, runnable);
        }
    }

    c b() {
        return this.f684a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int c() {
        return this.f690g;
    }

    public void d(int i2) {
        this.f684a.B = i2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DrawableContainer.java */
    /* loaded from: classes.dex */
    public static abstract class c extends Drawable.ConstantState {
        int A;
        int B;
        boolean C;
        ColorFilter D;
        boolean E;
        ColorStateList F;
        PorterDuff.Mode G;
        boolean H;
        boolean I;

        /* renamed from: a  reason: collision with root package name */
        final b f697a;

        /* renamed from: b  reason: collision with root package name */
        Resources f698b;

        /* renamed from: c  reason: collision with root package name */
        int f699c;

        /* renamed from: d  reason: collision with root package name */
        int f700d;

        /* renamed from: e  reason: collision with root package name */
        int f701e;

        /* renamed from: f  reason: collision with root package name */
        SparseArray<Drawable.ConstantState> f702f;

        /* renamed from: g  reason: collision with root package name */
        Drawable[] f703g;

        /* renamed from: h  reason: collision with root package name */
        int f704h;

        /* renamed from: i  reason: collision with root package name */
        boolean f705i;

        /* renamed from: j  reason: collision with root package name */
        boolean f706j;

        /* renamed from: k  reason: collision with root package name */
        Rect f707k;
        boolean l;
        boolean m;
        int n;
        int o;
        int p;
        int q;
        boolean r;
        int s;
        boolean t;
        boolean u;
        boolean v;
        boolean w;
        boolean x;
        boolean y;
        int z;

        /* JADX INFO: Access modifiers changed from: package-private */
        public c(c cVar, b bVar, Resources resources) {
            Resources resources2;
            this.f699c = 160;
            this.f705i = false;
            this.l = false;
            this.x = true;
            this.A = 0;
            this.B = 0;
            this.f697a = bVar;
            if (resources != null) {
                resources2 = resources;
            } else {
                resources2 = cVar != null ? cVar.f698b : null;
            }
            this.f698b = resources2;
            this.f699c = b.a(resources, cVar != null ? cVar.f699c : 0);
            if (cVar != null) {
                this.f700d = cVar.f700d;
                this.f701e = cVar.f701e;
                this.v = true;
                this.w = true;
                this.f705i = cVar.f705i;
                this.l = cVar.l;
                this.x = cVar.x;
                this.y = cVar.y;
                this.z = cVar.z;
                this.A = cVar.A;
                this.B = cVar.B;
                this.C = cVar.C;
                this.D = cVar.D;
                this.E = cVar.E;
                this.F = cVar.F;
                this.G = cVar.G;
                this.H = cVar.H;
                this.I = cVar.I;
                if (cVar.f699c == this.f699c) {
                    if (cVar.f706j) {
                        this.f707k = new Rect(cVar.f707k);
                        this.f706j = true;
                    }
                    if (cVar.m) {
                        this.n = cVar.n;
                        this.o = cVar.o;
                        this.p = cVar.p;
                        this.q = cVar.q;
                        this.m = true;
                    }
                }
                if (cVar.r) {
                    this.s = cVar.s;
                    this.r = true;
                }
                if (cVar.t) {
                    this.u = cVar.u;
                    this.t = true;
                }
                Drawable[] drawableArr = cVar.f703g;
                this.f703g = new Drawable[drawableArr.length];
                this.f704h = cVar.f704h;
                SparseArray<Drawable.ConstantState> sparseArray = cVar.f702f;
                if (sparseArray != null) {
                    this.f702f = sparseArray.clone();
                } else {
                    this.f702f = new SparseArray<>(this.f704h);
                }
                int i2 = this.f704h;
                for (int i3 = 0; i3 < i2; i3++) {
                    if (drawableArr[i3] != null) {
                        Drawable.ConstantState constantState = drawableArr[i3].getConstantState();
                        if (constantState != null) {
                            this.f702f.put(i3, constantState);
                        } else {
                            this.f703g[i3] = drawableArr[i3];
                        }
                    }
                }
                return;
            }
            this.f703g = new Drawable[10];
            this.f704h = 0;
        }

        private Drawable b(Drawable drawable) {
            if (Build.VERSION.SDK_INT >= 23) {
                drawable.setLayoutDirection(this.z);
            }
            Drawable mutate = drawable.mutate();
            mutate.setCallback(this.f697a);
            return mutate;
        }

        private void r() {
            SparseArray<Drawable.ConstantState> sparseArray = this.f702f;
            if (sparseArray != null) {
                int size = sparseArray.size();
                for (int i2 = 0; i2 < size; i2++) {
                    this.f703g[this.f702f.keyAt(i2)] = b(this.f702f.valueAt(i2).newDrawable(this.f698b));
                }
                this.f702f = null;
            }
        }

        public final int a(Drawable drawable) {
            int i2 = this.f704h;
            if (i2 >= this.f703g.length) {
                a(i2, i2 + 10);
            }
            drawable.mutate();
            drawable.setVisible(false, true);
            drawable.setCallback(this.f697a);
            this.f703g[i2] = drawable;
            this.f704h++;
            this.f701e = drawable.getChangingConfigurations() | this.f701e;
            n();
            this.f707k = null;
            this.f706j = false;
            this.m = false;
            this.v = false;
            return i2;
        }

        protected void c() {
            this.m = true;
            r();
            int i2 = this.f704h;
            Drawable[] drawableArr = this.f703g;
            this.o = -1;
            this.n = -1;
            this.q = 0;
            this.p = 0;
            for (int i3 = 0; i3 < i2; i3++) {
                Drawable drawable = drawableArr[i3];
                int intrinsicWidth = drawable.getIntrinsicWidth();
                if (intrinsicWidth > this.n) {
                    this.n = intrinsicWidth;
                }
                int intrinsicHeight = drawable.getIntrinsicHeight();
                if (intrinsicHeight > this.o) {
                    this.o = intrinsicHeight;
                }
                int minimumWidth = drawable.getMinimumWidth();
                if (minimumWidth > this.p) {
                    this.p = minimumWidth;
                }
                int minimumHeight = drawable.getMinimumHeight();
                if (minimumHeight > this.q) {
                    this.q = minimumHeight;
                }
            }
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @l0(21)
        public boolean canApplyTheme() {
            int i2 = this.f704h;
            Drawable[] drawableArr = this.f703g;
            for (int i3 = 0; i3 < i2; i3++) {
                Drawable drawable = drawableArr[i3];
                if (drawable == null) {
                    Drawable.ConstantState constantState = this.f702f.get(i3);
                    if (constantState != null && constantState.canApplyTheme()) {
                        return true;
                    }
                } else if (drawable.canApplyTheme()) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final int d() {
            return this.f703g.length;
        }

        public final int e() {
            return this.f704h;
        }

        public final int f() {
            if (!this.m) {
                c();
            }
            return this.o;
        }

        public final int g() {
            if (!this.m) {
                c();
            }
            return this.q;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f700d | this.f701e;
        }

        public final int h() {
            if (!this.m) {
                c();
            }
            return this.p;
        }

        public final Rect i() {
            if (this.f705i) {
                return null;
            }
            if (this.f707k != null || this.f706j) {
                return this.f707k;
            }
            r();
            Rect rect = new Rect();
            int i2 = this.f704h;
            Drawable[] drawableArr = this.f703g;
            Rect rect2 = null;
            for (int i3 = 0; i3 < i2; i3++) {
                if (drawableArr[i3].getPadding(rect)) {
                    if (rect2 == null) {
                        rect2 = new Rect(0, 0, 0, 0);
                    }
                    int i4 = rect.left;
                    if (i4 > rect2.left) {
                        rect2.left = i4;
                    }
                    int i5 = rect.top;
                    if (i5 > rect2.top) {
                        rect2.top = i5;
                    }
                    int i6 = rect.right;
                    if (i6 > rect2.right) {
                        rect2.right = i6;
                    }
                    int i7 = rect.bottom;
                    if (i7 > rect2.bottom) {
                        rect2.bottom = i7;
                    }
                }
            }
            this.f706j = true;
            this.f707k = rect2;
            return rect2;
        }

        public final int j() {
            if (!this.m) {
                c();
            }
            return this.n;
        }

        public final int k() {
            return this.A;
        }

        public final int l() {
            return this.B;
        }

        public final int m() {
            if (this.r) {
                return this.s;
            }
            r();
            int i2 = this.f704h;
            Drawable[] drawableArr = this.f703g;
            int opacity = i2 > 0 ? drawableArr[0].getOpacity() : -2;
            for (int i3 = 1; i3 < i2; i3++) {
                opacity = Drawable.resolveOpacity(opacity, drawableArr[i3].getOpacity());
            }
            this.s = opacity;
            this.r = true;
            return opacity;
        }

        void n() {
            this.r = false;
            this.t = false;
        }

        public final boolean o() {
            return this.l;
        }

        public final boolean p() {
            if (this.t) {
                return this.u;
            }
            r();
            int i2 = this.f704h;
            Drawable[] drawableArr = this.f703g;
            boolean z = false;
            int i3 = 0;
            while (true) {
                if (i3 >= i2) {
                    break;
                } else if (drawableArr[i3].isStateful()) {
                    z = true;
                    break;
                } else {
                    i3++;
                }
            }
            this.u = z;
            this.t = true;
            return z;
        }

        void q() {
            int i2 = this.f704h;
            Drawable[] drawableArr = this.f703g;
            for (int i3 = 0; i3 < i2; i3++) {
                if (drawableArr[i3] != null) {
                    drawableArr[i3].mutate();
                }
            }
            this.y = true;
        }

        final boolean b(int i2, int i3) {
            int i4 = this.f704h;
            Drawable[] drawableArr = this.f703g;
            boolean z = false;
            for (int i5 = 0; i5 < i4; i5++) {
                if (drawableArr[i5] != null) {
                    z = Build.VERSION.SDK_INT >= 23 ? drawableArr[i5].setLayoutDirection(i2) : false;
                    if (i5 == i3) {
                    }
                }
            }
            this.z = i2;
            return z;
        }

        final void b() {
            this.y = false;
        }

        public final void b(boolean z) {
            this.f705i = z;
        }

        public final void b(int i2) {
            this.A = i2;
        }

        public final Drawable a(int i2) {
            int indexOfKey;
            Drawable drawable = this.f703g[i2];
            if (drawable != null) {
                return drawable;
            }
            SparseArray<Drawable.ConstantState> sparseArray = this.f702f;
            if (sparseArray == null || (indexOfKey = sparseArray.indexOfKey(i2)) < 0) {
                return null;
            }
            Drawable b2 = b(this.f702f.valueAt(indexOfKey).newDrawable(this.f698b));
            this.f703g[i2] = b2;
            this.f702f.removeAt(indexOfKey);
            if (this.f702f.size() == 0) {
                this.f702f = null;
            }
            return b2;
        }

        public final void c(int i2) {
            this.B = i2;
        }

        final void a(Resources resources) {
            if (resources != null) {
                this.f698b = resources;
                int a2 = b.a(resources, this.f699c);
                int i2 = this.f699c;
                this.f699c = a2;
                if (i2 != a2) {
                    this.m = false;
                    this.f706j = false;
                }
            }
        }

        @l0(21)
        final void a(Resources.Theme theme) {
            if (theme != null) {
                r();
                int i2 = this.f704h;
                Drawable[] drawableArr = this.f703g;
                for (int i3 = 0; i3 < i2; i3++) {
                    if (drawableArr[i3] != null && drawableArr[i3].canApplyTheme()) {
                        drawableArr[i3].applyTheme(theme);
                        this.f701e |= drawableArr[i3].getChangingConfigurations();
                    }
                }
                a(theme.getResources());
            }
        }

        public final void a(boolean z) {
            this.l = z;
        }

        public void a(int i2, int i3) {
            Drawable[] drawableArr = new Drawable[i3];
            System.arraycopy(this.f703g, 0, drawableArr, 0, i2);
            this.f703g = drawableArr;
        }

        public synchronized boolean a() {
            if (this.v) {
                return this.w;
            }
            r();
            this.v = true;
            int i2 = this.f704h;
            Drawable[] drawableArr = this.f703g;
            for (int i3 = 0; i3 < i2; i3++) {
                if (drawableArr[i3].getConstantState() == null) {
                    this.w = false;
                    return false;
                }
            }
            this.w = true;
            return true;
        }
    }

    private void a(Drawable drawable) {
        if (this.m == null) {
            this.m = new C0039b();
        }
        drawable.setCallback(this.m.a(drawable.getCallback()));
        try {
            if (this.f684a.A <= 0 && this.f689f) {
                drawable.setAlpha(this.f688e);
            }
            if (this.f684a.E) {
                drawable.setColorFilter(this.f684a.D);
            } else {
                if (this.f684a.H) {
                    android.support.v4.graphics.drawable.a.a(drawable, this.f684a.F);
                }
                if (this.f684a.I) {
                    android.support.v4.graphics.drawable.a.a(drawable, this.f684a.G);
                }
            }
            drawable.setVisible(isVisible(), true);
            drawable.setDither(this.f684a.x);
            drawable.setState(getState());
            drawable.setLevel(getLevel());
            drawable.setBounds(getBounds());
            if (Build.VERSION.SDK_INT >= 23) {
                drawable.setLayoutDirection(getLayoutDirection());
            }
            if (Build.VERSION.SDK_INT >= 19) {
                drawable.setAutoMirrored(this.f684a.C);
            }
            Rect rect = this.f685b;
            if (Build.VERSION.SDK_INT >= 21 && rect != null) {
                drawable.setHotspotBounds(rect.left, rect.top, rect.right, rect.bottom);
            }
        } finally {
            drawable.setCallback(this.m.a());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void a(boolean r14) {
        /*
            r13 = this;
            r0 = 1
            r13.f689f = r0
            long r1 = android.os.SystemClock.uptimeMillis()
            android.graphics.drawable.Drawable r3 = r13.f686c
            r4 = 255(0xff, double:1.26E-321)
            r6 = 0
            r7 = 0
            if (r3 == 0) goto L_0x0038
            long r9 = r13.f694k
            int r11 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r11 == 0) goto L_0x003a
            int r11 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            if (r11 > 0) goto L_0x0022
            int r9 = r13.f688e
            r3.setAlpha(r9)
            r13.f694k = r7
            goto L_0x003a
        L_0x0022:
            long r9 = r9 - r1
            long r9 = r9 * r4
            int r10 = (int) r9
            a.b.w.d.a.b$c r9 = r13.f684a
            int r9 = r9.A
            int r10 = r10 / r9
            int r9 = 255 - r10
            int r10 = r13.f688e
            int r9 = r9 * r10
            int r9 = r9 / 255
            r3.setAlpha(r9)
            r3 = 1
            goto L_0x003b
        L_0x0038:
            r13.f694k = r7
        L_0x003a:
            r3 = 0
        L_0x003b:
            android.graphics.drawable.Drawable r9 = r13.f687d
            if (r9 == 0) goto L_0x0068
            long r10 = r13.l
            int r12 = (r10 > r7 ? 1 : (r10 == r7 ? 0 : -1))
            if (r12 == 0) goto L_0x006a
            int r12 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r12 > 0) goto L_0x0055
            r9.setVisible(r6, r6)
            r0 = 0
            r13.f687d = r0
            r0 = -1
            r13.f691h = r0
            r13.l = r7
            goto L_0x006a
        L_0x0055:
            long r10 = r10 - r1
            long r10 = r10 * r4
            int r3 = (int) r10
            a.b.w.d.a.b$c r4 = r13.f684a
            int r4 = r4.B
            int r3 = r3 / r4
            int r4 = r13.f688e
            int r3 = r3 * r4
            int r3 = r3 / 255
            r9.setAlpha(r3)
            goto L_0x006b
        L_0x0068:
            r13.l = r7
        L_0x006a:
            r0 = r3
        L_0x006b:
            if (r14 == 0) goto L_0x0077
            if (r0 == 0) goto L_0x0077
            java.lang.Runnable r14 = r13.f693j
            r3 = 16
            long r1 = r1 + r3
            r13.scheduleSelf(r14, r1)
        L_0x0077:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: a.b.w.d.a.b.a(boolean):void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a(Resources resources) {
        this.f684a.a(resources);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a() {
        this.f684a.b();
        this.f692i = false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(c cVar) {
        this.f684a = cVar;
        int i2 = this.f690g;
        if (i2 >= 0) {
            this.f686c = cVar.a(i2);
            Drawable drawable = this.f686c;
            if (drawable != null) {
                a(drawable);
            }
        }
        this.f691h = -1;
        this.f687d = null;
    }

    static int a(@h0 Resources resources, int i2) {
        if (resources != null) {
            i2 = resources.getDisplayMetrics().densityDpi;
        }
        if (i2 == 0) {
            return 160;
        }
        return i2;
    }
}

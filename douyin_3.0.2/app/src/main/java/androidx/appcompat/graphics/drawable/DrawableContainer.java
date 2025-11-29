package androidx.appcompat.graphics.drawable;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.SystemClock;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.graphics.drawable.DrawableCompat;

/* JADX INFO: Access modifiers changed from: package-private */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* renamed from: androidx.appcompat.graphics.drawable.b */
/* loaded from: classes.dex */
public class DrawableContainer extends Drawable implements Drawable.Callback {

    /* renamed from: a */
    private static final boolean f494a = false;

    /* renamed from: b */
    private static final String f495b = "DrawableContainer";

    /* renamed from: c */
    private static final boolean f496c = true;

    /* renamed from: d */
    private AbstractC0131b f497d;

    /* renamed from: e */
    private Rect f498e;

    /* renamed from: f */
    private Drawable f499f;

    /* renamed from: g */
    private Drawable f500g;

    /* renamed from: i */
    private boolean f502i;

    /* renamed from: l */
    private boolean f505l;

    /* renamed from: m */
    private Runnable f506m;

    /* renamed from: n */
    private long f507n;

    /* renamed from: o */
    private long f508o;

    /* renamed from: p */
    private C0130a f509p;

    /* renamed from: h */
    private int f501h = 255;

    /* renamed from: j */
    private int f503j = -1;

    /* renamed from: k */
    private int f504k = -1;

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        Drawable drawable = this.f499f;
        if (drawable != null) {
            drawable.draw(canvas);
        }
        Drawable drawable2 = this.f500g;
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        return super.getChangingConfigurations() | this.f497d.getChangingConfigurations();
    }

    /* renamed from: a */
    private boolean m38476a() {
        return isAutoMirrored() && DrawableCompat.m35675i(this) == 1;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(@NonNull Rect rect) {
        boolean z;
        Rect f = this.f497d.m38450f();
        if (f != null) {
            rect.set(f);
            z = (f.right | ((f.left | f.top) | f.bottom)) != 0;
        } else {
            Drawable drawable = this.f499f;
            if (drawable != null) {
                z = drawable.getPadding(rect);
            } else {
                z = super.getPadding(rect);
            }
        }
        if (m38476a()) {
            int i = rect.left;
            rect.left = rect.right;
            rect.right = i;
        }
        return z;
    }

    @Override // android.graphics.drawable.Drawable
    @RequiresApi(21)
    public void getOutline(@NonNull Outline outline) {
        Drawable drawable = this.f499f;
        if (drawable != null) {
            drawable.getOutline(outline);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (!this.f502i || this.f501h != i) {
            this.f502i = true;
            this.f501h = i;
            Drawable drawable = this.f499f;
            if (drawable == null) {
                return;
            }
            if (this.f507n == 0) {
                drawable.setAlpha(i);
            } else {
                m38471a(false);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f501h;
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z) {
        if (this.f497d.f546z != z) {
            AbstractC0131b bVar = this.f497d;
            bVar.f546z = z;
            Drawable drawable = this.f499f;
            if (drawable != null) {
                drawable.setDither(bVar.f546z);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        AbstractC0131b bVar = this.f497d;
        bVar.f518G = true;
        if (bVar.f517F != colorFilter) {
            this.f497d.f517F = colorFilter;
            Drawable drawable = this.f499f;
            if (drawable != null) {
                drawable.setColorFilter(colorFilter);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public void setTintList(ColorStateList colorStateList) {
        AbstractC0131b bVar = this.f497d;
        bVar.f521J = true;
        if (bVar.f519H != colorStateList) {
            this.f497d.f519H = colorStateList;
            DrawableCompat.m35688a(this.f499f, colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public void setTintMode(@NonNull PorterDuff.Mode mode) {
        AbstractC0131b bVar = this.f497d;
        bVar.f522K = true;
        if (bVar.f520I != mode) {
            this.f497d.f520I = mode;
            DrawableCompat.m35685a(this.f499f, mode);
        }
    }

    /* renamed from: b */
    public void mo38470b(int i) {
        this.f497d.f514C = i;
    }

    /* renamed from: a */
    public void mo38475a(int i) {
        this.f497d.f515D = i;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        Drawable drawable = this.f500g;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
        Drawable drawable2 = this.f499f;
        if (drawable2 != null) {
            drawable2.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return this.f497d.m38440p();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z) {
        if (this.f497d.f516E != z) {
            AbstractC0131b bVar = this.f497d;
            bVar.f516E = z;
            Drawable drawable = this.f499f;
            if (drawable != null) {
                DrawableCompat.m35684a(drawable, bVar.f516E);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        return this.f497d.f516E;
    }

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        boolean z;
        Drawable drawable = this.f500g;
        if (drawable != null) {
            drawable.jumpToCurrentState();
            this.f500g = null;
            this.f504k = -1;
            z = true;
        } else {
            z = false;
        }
        Drawable drawable2 = this.f499f;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
            if (this.f502i) {
                this.f499f.setAlpha(this.f501h);
            }
        }
        if (this.f508o != 0) {
            this.f508o = 0L;
            z = true;
        }
        if (this.f507n != 0) {
            this.f507n = 0L;
            z = true;
        }
        if (z) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspot(float f, float f2) {
        Drawable drawable = this.f499f;
        if (drawable != null) {
            DrawableCompat.m35691a(drawable, f, f2);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspotBounds(int i, int i2, int i3, int i4) {
        Rect rect = this.f498e;
        if (rect == null) {
            this.f498e = new Rect(i, i2, i3, i4);
        } else {
            rect.set(i, i2, i3, i4);
        }
        Drawable drawable = this.f499f;
        if (drawable != null) {
            DrawableCompat.m35689a(drawable, i, i2, i3, i4);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void getHotspotBounds(@NonNull Rect rect) {
        Rect rect2 = this.f498e;
        if (rect2 != null) {
            rect.set(rect2);
        } else {
            super.getHotspotBounds(rect);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        Drawable drawable = this.f500g;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        Drawable drawable2 = this.f499f;
        if (drawable2 != null) {
            return drawable2.setState(iArr);
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i) {
        Drawable drawable = this.f500g;
        if (drawable != null) {
            return drawable.setLevel(i);
        }
        Drawable drawable2 = this.f499f;
        if (drawable2 != null) {
            return drawable2.setLevel(i);
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i) {
        return this.f497d.m38452d(i, m38467e());
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        if (this.f497d.m38449g()) {
            return this.f497d.m38448h();
        }
        Drawable drawable = this.f499f;
        if (drawable != null) {
            return drawable.getIntrinsicWidth();
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        if (this.f497d.m38449g()) {
            return this.f497d.m38447i();
        }
        Drawable drawable = this.f499f;
        if (drawable != null) {
            return drawable.getIntrinsicHeight();
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        if (this.f497d.m38449g()) {
            return this.f497d.m38446j();
        }
        Drawable drawable = this.f499f;
        if (drawable != null) {
            return drawable.getMinimumWidth();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        if (this.f497d.m38449g()) {
            return this.f497d.m38445k();
        }
        Drawable drawable = this.f499f;
        if (drawable != null) {
            return drawable.getMinimumHeight();
        }
        return 0;
    }

    public void invalidateDrawable(@NonNull Drawable drawable) {
        AbstractC0131b bVar = this.f497d;
        if (bVar != null) {
            bVar.m38460b();
        }
        if (drawable == this.f499f && getCallback() != null) {
            getCallback().invalidateDrawable(this);
        }
    }

    public void scheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable, long j) {
        if (drawable == this.f499f && getCallback() != null) {
            getCallback().scheduleDrawable(this, runnable, j);
        }
    }

    public void unscheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable) {
        if (drawable == this.f499f && getCallback() != null) {
            getCallback().unscheduleDrawable(this, runnable);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        Drawable drawable = this.f500g;
        if (drawable != null) {
            drawable.setVisible(z, z2);
        }
        Drawable drawable2 = this.f499f;
        if (drawable2 != null) {
            drawable2.setVisible(z, z2);
        }
        return visible;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f499f;
        if (drawable == null || !drawable.isVisible()) {
            return -2;
        }
        return this.f497d.m38441o();
    }

    /* renamed from: c */
    void m38469c(int i) {
        m38468d(i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public int m38467e() {
        return this.f503j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public boolean m38468d(int i) {
        if (i == this.f503j) {
            return false;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        if (this.f497d.f515D > 0) {
            Drawable drawable = this.f500g;
            if (drawable != null) {
                drawable.setVisible(false, false);
            }
            Drawable drawable2 = this.f499f;
            if (drawable2 != null) {
                this.f500g = drawable2;
                this.f504k = this.f503j;
                this.f508o = this.f497d.f515D + uptimeMillis;
            } else {
                this.f500g = null;
                this.f504k = -1;
                this.f508o = 0L;
            }
        } else {
            Drawable drawable3 = this.f499f;
            if (drawable3 != null) {
                drawable3.setVisible(false, false);
            }
        }
        if (i < 0 || i >= this.f497d.f530j) {
            this.f499f = null;
            this.f503j = -1;
        } else {
            Drawable b = this.f497d.m38459b(i);
            this.f499f = b;
            this.f503j = i;
            if (b != null) {
                if (this.f497d.f514C > 0) {
                    this.f507n = uptimeMillis + this.f497d.f514C;
                }
                m38472a(b);
            }
        }
        if (!(this.f507n == 0 && this.f508o == 0)) {
            Runnable runnable = this.f506m;
            if (runnable == null) {
                this.f506m = new Runnable() { // from class: androidx.appcompat.graphics.drawable.b.1
                    @Override // java.lang.Runnable
                    public void run() {
                        DrawableContainer.this.m38471a(true);
                        DrawableContainer.this.invalidateSelf();
                    }
                };
            } else {
                unscheduleSelf(runnable);
            }
            m38471a(true);
        }
        invalidateSelf();
        return true;
    }

    /* renamed from: a */
    private void m38472a(Drawable drawable) {
        if (this.f509p == null) {
            this.f509p = new C0130a();
        }
        drawable.setCallback(this.f509p.m38465a(drawable.getCallback()));
        try {
            if (this.f497d.f514C <= 0 && this.f502i) {
                drawable.setAlpha(this.f501h);
            }
            if (this.f497d.f518G) {
                drawable.setColorFilter(this.f497d.f517F);
            } else {
                if (this.f497d.f521J) {
                    DrawableCompat.m35688a(drawable, this.f497d.f519H);
                }
                if (this.f497d.f522K) {
                    DrawableCompat.m35685a(drawable, this.f497d.f520I);
                }
            }
            drawable.setVisible(isVisible(), true);
            drawable.setDither(this.f497d.f546z);
            drawable.setState(getState());
            drawable.setLevel(getLevel());
            drawable.setBounds(getBounds());
            if (Build.VERSION.SDK_INT >= 23) {
                drawable.setLayoutDirection(getLayoutDirection());
            }
            if (Build.VERSION.SDK_INT >= 19) {
                drawable.setAutoMirrored(this.f497d.f516E);
            }
            Rect rect = this.f498e;
            if (Build.VERSION.SDK_INT >= 21 && rect != null) {
                drawable.setHotspotBounds(rect.left, rect.top, rect.right, rect.bottom);
            }
        } finally {
            drawable.setCallback(this.f509p.m38466a());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0071 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void m38471a(boolean r14) {
        /*
            r13 = this;
            r0 = 1
            r13.f502i = r0
            long r1 = android.os.SystemClock.uptimeMillis()
            android.graphics.drawable.Drawable r3 = r13.f499f
            r4 = 255(0xff, double:1.26E-321)
            r6 = 0
            r7 = 0
            if (r3 == 0) goto L_0x003a
            long r9 = r13.f507n
            int r11 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r11 == 0) goto L_0x003c
            int r11 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            if (r11 > 0) goto L_0x0022
            int r9 = r13.f501h
            r3.setAlpha(r9)
            r13.f507n = r7
            goto L_0x003c
        L_0x0022:
            long r9 = r9 - r1
            long r9 = r9 * r4
            int r3 = (int) r9
            androidx.appcompat.graphics.drawable.b$b r9 = r13.f497d
            int r9 = r9.f514C
            int r3 = r3 / r9
            android.graphics.drawable.Drawable r9 = r13.f499f
            int r3 = 255 - r3
            int r10 = r13.f501h
            int r3 = r3 * r10
            int r3 = r3 / 255
            r9.setAlpha(r3)
            r3 = 1
            goto L_0x003d
        L_0x003a:
            r13.f507n = r7
        L_0x003c:
            r3 = 0
        L_0x003d:
            android.graphics.drawable.Drawable r9 = r13.f500g
            if (r9 == 0) goto L_0x006c
            long r10 = r13.f508o
            int r12 = (r10 > r7 ? 1 : (r10 == r7 ? 0 : -1))
            if (r12 == 0) goto L_0x006e
            int r12 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r12 > 0) goto L_0x0057
            r9.setVisible(r6, r6)
            r0 = 0
            r13.f500g = r0
            r0 = -1
            r13.f504k = r0
            r13.f508o = r7
            goto L_0x006e
        L_0x0057:
            long r10 = r10 - r1
            long r10 = r10 * r4
            int r3 = (int) r10
            androidx.appcompat.graphics.drawable.b$b r4 = r13.f497d
            int r4 = r4.f515D
            int r3 = r3 / r4
            android.graphics.drawable.Drawable r4 = r13.f500g
            int r5 = r13.f501h
            int r3 = r3 * r5
            int r3 = r3 / 255
            r4.setAlpha(r3)
            goto L_0x006f
        L_0x006c:
            r13.f508o = r7
        L_0x006e:
            r0 = r3
        L_0x006f:
            if (r14 == 0) goto L_0x007b
            if (r0 == 0) goto L_0x007b
            java.lang.Runnable r14 = r13.f506m
            r3 = 16
            long r1 = r1 + r3
            r13.scheduleSelf(r14, r1)
        L_0x007b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.graphics.drawable.DrawableContainer.m38471a(boolean):void");
    }

    @Override // android.graphics.drawable.Drawable
    @NonNull
    public Drawable getCurrent() {
        return this.f499f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m38474a(Resources resources) {
        this.f497d.m38463a(resources);
    }

    @Override // android.graphics.drawable.Drawable
    @RequiresApi(21)
    public void applyTheme(@NonNull Resources.Theme theme) {
        this.f497d.m38464a(theme);
    }

    @Override // android.graphics.drawable.Drawable
    @RequiresApi(21)
    public boolean canApplyTheme() {
        return this.f497d.canApplyTheme();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (!this.f497d.m38439q()) {
            return null;
        }
        this.f497d.f526f = getChangingConfigurations();
        return this.f497d;
    }

    @Override // android.graphics.drawable.Drawable
    @NonNull
    public Drawable mutate() {
        if (!this.f505l && super.mutate() == this) {
            AbstractC0131b d = mo38426d();
            d.mo38421a();
            mo38432a(d);
            this.f505l = true;
        }
        return this;
    }

    /* renamed from: d */
    AbstractC0131b mo38426d() {
        return this.f497d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void mo38429b() {
        this.f497d.m38451e();
        this.f505l = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DrawableContainer.java */
    /* renamed from: androidx.appcompat.graphics.drawable.b$b */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0131b extends Drawable.ConstantState {

        /* renamed from: A */
        boolean f512A;

        /* renamed from: B */
        int f513B;

        /* renamed from: C */
        int f514C;

        /* renamed from: D */
        int f515D;

        /* renamed from: E */
        boolean f516E;

        /* renamed from: F */
        ColorFilter f517F;

        /* renamed from: G */
        boolean f518G;

        /* renamed from: H */
        ColorStateList f519H;

        /* renamed from: I */
        PorterDuff.Mode f520I;

        /* renamed from: J */
        boolean f521J;

        /* renamed from: K */
        boolean f522K;

        /* renamed from: c */
        final DrawableContainer f523c;

        /* renamed from: d */
        Resources f524d;

        /* renamed from: e */
        int f525e;

        /* renamed from: f */
        int f526f;

        /* renamed from: g */
        int f527g;

        /* renamed from: h */
        SparseArray<Drawable.ConstantState> f528h;

        /* renamed from: i */
        Drawable[] f529i;

        /* renamed from: j */
        int f530j;

        /* renamed from: k */
        boolean f531k;

        /* renamed from: l */
        boolean f532l;

        /* renamed from: m */
        Rect f533m;

        /* renamed from: n */
        boolean f534n;

        /* renamed from: o */
        boolean f535o;

        /* renamed from: p */
        int f536p;

        /* renamed from: q */
        int f537q;

        /* renamed from: r */
        int f538r;

        /* renamed from: s */
        int f539s;

        /* renamed from: t */
        boolean f540t;

        /* renamed from: u */
        int f541u;

        /* renamed from: v */
        boolean f542v;

        /* renamed from: w */
        boolean f543w;

        /* renamed from: x */
        boolean f544x;

        /* renamed from: y */
        boolean f545y;

        /* renamed from: z */
        boolean f546z;

        /* JADX INFO: Access modifiers changed from: package-private */
        public AbstractC0131b(AbstractC0131b bVar, DrawableContainer bVar2, Resources resources) {
            Resources resources2;
            this.f525e = 160;
            this.f531k = false;
            this.f534n = false;
            this.f546z = true;
            this.f514C = 0;
            this.f515D = 0;
            this.f523c = bVar2;
            if (resources != null) {
                resources2 = resources;
            } else {
                resources2 = bVar != null ? bVar.f524d : null;
            }
            this.f524d = resources2;
            this.f525e = DrawableContainer.m38473a(resources, bVar != null ? bVar.f525e : 0);
            if (bVar != null) {
                this.f526f = bVar.f526f;
                this.f527g = bVar.f527g;
                this.f544x = true;
                this.f545y = true;
                this.f531k = bVar.f531k;
                this.f534n = bVar.f534n;
                this.f546z = bVar.f546z;
                this.f512A = bVar.f512A;
                this.f513B = bVar.f513B;
                this.f514C = bVar.f514C;
                this.f515D = bVar.f515D;
                this.f516E = bVar.f516E;
                this.f517F = bVar.f517F;
                this.f518G = bVar.f518G;
                this.f519H = bVar.f519H;
                this.f520I = bVar.f520I;
                this.f521J = bVar.f521J;
                this.f522K = bVar.f522K;
                if (bVar.f525e == this.f525e) {
                    if (bVar.f532l) {
                        this.f533m = new Rect(bVar.f533m);
                        this.f532l = true;
                    }
                    if (bVar.f535o) {
                        this.f536p = bVar.f536p;
                        this.f537q = bVar.f537q;
                        this.f538r = bVar.f538r;
                        this.f539s = bVar.f539s;
                        this.f535o = true;
                    }
                }
                if (bVar.f540t) {
                    this.f541u = bVar.f541u;
                    this.f540t = true;
                }
                if (bVar.f542v) {
                    this.f543w = bVar.f543w;
                    this.f542v = true;
                }
                Drawable[] drawableArr = bVar.f529i;
                this.f529i = new Drawable[drawableArr.length];
                this.f530j = bVar.f530j;
                SparseArray<Drawable.ConstantState> sparseArray = bVar.f528h;
                if (sparseArray != null) {
                    this.f528h = sparseArray.clone();
                } else {
                    this.f528h = new SparseArray<>(this.f530j);
                }
                int i = this.f530j;
                for (int i2 = 0; i2 < i; i2++) {
                    if (drawableArr[i2] != null) {
                        Drawable.ConstantState constantState = drawableArr[i2].getConstantState();
                        if (constantState != null) {
                            this.f528h.put(i2, constantState);
                        } else {
                            this.f529i[i2] = drawableArr[i2];
                        }
                    }
                }
                return;
            }
            this.f529i = new Drawable[10];
            this.f530j = 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f526f | this.f527g;
        }

        /* renamed from: a */
        public final int m38462a(Drawable drawable) {
            int i = this.f530j;
            if (i >= this.f529i.length) {
                mo38418e(i, i + 10);
            }
            drawable.mutate();
            drawable.setVisible(false, true);
            drawable.setCallback(this.f523c);
            this.f529i[i] = drawable;
            this.f530j++;
            this.f527g = drawable.getChangingConfigurations() | this.f527g;
            m38460b();
            this.f533m = null;
            this.f532l = false;
            this.f535o = false;
            this.f544x = false;
            return i;
        }

        /* renamed from: b */
        void m38460b() {
            this.f540t = false;
            this.f542v = false;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: c */
        public final int m38456c() {
            return this.f529i.length;
        }

        /* renamed from: r */
        private void m38438r() {
            SparseArray<Drawable.ConstantState> sparseArray = this.f528h;
            if (sparseArray != null) {
                int size = sparseArray.size();
                for (int i = 0; i < size; i++) {
                    this.f529i[this.f528h.keyAt(i)] = m38458b(this.f528h.valueAt(i).newDrawable(this.f524d));
                }
                this.f528h = null;
            }
        }

        /* renamed from: b */
        private Drawable m38458b(Drawable drawable) {
            if (Build.VERSION.SDK_INT >= 23) {
                drawable.setLayoutDirection(this.f513B);
            }
            Drawable mutate = drawable.mutate();
            mutate.setCallback(this.f523c);
            return mutate;
        }

        /* renamed from: d */
        public final int m38454d() {
            return this.f530j;
        }

        /* renamed from: b */
        public final Drawable m38459b(int i) {
            int indexOfKey;
            Drawable drawable = this.f529i[i];
            if (drawable != null) {
                return drawable;
            }
            SparseArray<Drawable.ConstantState> sparseArray = this.f528h;
            if (sparseArray == null || (indexOfKey = sparseArray.indexOfKey(i)) < 0) {
                return null;
            }
            Drawable b = m38458b(this.f528h.valueAt(indexOfKey).newDrawable(this.f524d));
            this.f529i[i] = b;
            this.f528h.removeAt(indexOfKey);
            if (this.f528h.size() == 0) {
                this.f528h = null;
            }
            return b;
        }

        /* renamed from: d */
        final boolean m38452d(int i, int i2) {
            int i3 = this.f530j;
            Drawable[] drawableArr = this.f529i;
            boolean z = false;
            for (int i4 = 0; i4 < i3; i4++) {
                if (drawableArr[i4] != null) {
                    z = Build.VERSION.SDK_INT >= 23 ? drawableArr[i4].setLayoutDirection(i) : false;
                    if (i4 == i2) {
                    }
                }
            }
            this.f513B = i;
            return z;
        }

        /* renamed from: a */
        final void m38463a(Resources resources) {
            if (resources != null) {
                this.f524d = resources;
                int a = DrawableContainer.m38473a(resources, this.f525e);
                int i = this.f525e;
                this.f525e = a;
                if (i != a) {
                    this.f535o = false;
                    this.f532l = false;
                }
            }
        }

        @RequiresApi(21)
        /* renamed from: a */
        final void m38464a(Resources.Theme theme) {
            if (theme != null) {
                m38438r();
                int i = this.f530j;
                Drawable[] drawableArr = this.f529i;
                for (int i2 = 0; i2 < i; i2++) {
                    if (drawableArr[i2] != null && drawableArr[i2].canApplyTheme()) {
                        drawableArr[i2].applyTheme(theme);
                        this.f527g |= drawableArr[i2].getChangingConfigurations();
                    }
                }
                m38463a(theme.getResources());
            }
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @RequiresApi(21)
        public boolean canApplyTheme() {
            int i = this.f530j;
            Drawable[] drawableArr = this.f529i;
            for (int i2 = 0; i2 < i; i2++) {
                Drawable drawable = drawableArr[i2];
                if (drawable == null) {
                    Drawable.ConstantState constantState = this.f528h.get(i2);
                    if (constantState != null && constantState.canApplyTheme()) {
                        return true;
                    }
                } else if (drawable.canApplyTheme()) {
                    return true;
                }
            }
            return false;
        }

        /* renamed from: a */
        void mo38421a() {
            int i = this.f530j;
            Drawable[] drawableArr = this.f529i;
            for (int i2 = 0; i2 < i; i2++) {
                if (drawableArr[i2] != null) {
                    drawableArr[i2].mutate();
                }
            }
            this.f512A = true;
        }

        /* renamed from: e */
        final void m38451e() {
            this.f512A = false;
        }

        /* renamed from: a */
        public final void m38461a(boolean z) {
            this.f531k = z;
        }

        /* renamed from: f */
        public final Rect m38450f() {
            if (this.f531k) {
                return null;
            }
            if (this.f533m != null || this.f532l) {
                return this.f533m;
            }
            m38438r();
            Rect rect = new Rect();
            int i = this.f530j;
            Drawable[] drawableArr = this.f529i;
            Rect rect2 = null;
            for (int i2 = 0; i2 < i; i2++) {
                if (drawableArr[i2].getPadding(rect)) {
                    if (rect2 == null) {
                        rect2 = new Rect(0, 0, 0, 0);
                    }
                    if (rect.left > rect2.left) {
                        rect2.left = rect.left;
                    }
                    if (rect.top > rect2.top) {
                        rect2.top = rect.top;
                    }
                    if (rect.right > rect2.right) {
                        rect2.right = rect.right;
                    }
                    if (rect.bottom > rect2.bottom) {
                        rect2.bottom = rect.bottom;
                    }
                }
            }
            this.f532l = true;
            this.f533m = rect2;
            return rect2;
        }

        /* renamed from: b */
        public final void m38457b(boolean z) {
            this.f534n = z;
        }

        /* renamed from: g */
        public final boolean m38449g() {
            return this.f534n;
        }

        /* renamed from: h */
        public final int m38448h() {
            if (!this.f535o) {
                m38444l();
            }
            return this.f536p;
        }

        /* renamed from: i */
        public final int m38447i() {
            if (!this.f535o) {
                m38444l();
            }
            return this.f537q;
        }

        /* renamed from: j */
        public final int m38446j() {
            if (!this.f535o) {
                m38444l();
            }
            return this.f538r;
        }

        /* renamed from: k */
        public final int m38445k() {
            if (!this.f535o) {
                m38444l();
            }
            return this.f539s;
        }

        /* renamed from: l */
        protected void m38444l() {
            this.f535o = true;
            m38438r();
            int i = this.f530j;
            Drawable[] drawableArr = this.f529i;
            this.f537q = -1;
            this.f536p = -1;
            this.f539s = 0;
            this.f538r = 0;
            for (int i2 = 0; i2 < i; i2++) {
                Drawable drawable = drawableArr[i2];
                int intrinsicWidth = drawable.getIntrinsicWidth();
                if (intrinsicWidth > this.f536p) {
                    this.f536p = intrinsicWidth;
                }
                int intrinsicHeight = drawable.getIntrinsicHeight();
                if (intrinsicHeight > this.f537q) {
                    this.f537q = intrinsicHeight;
                }
                int minimumWidth = drawable.getMinimumWidth();
                if (minimumWidth > this.f538r) {
                    this.f538r = minimumWidth;
                }
                int minimumHeight = drawable.getMinimumHeight();
                if (minimumHeight > this.f539s) {
                    this.f539s = minimumHeight;
                }
            }
        }

        /* renamed from: c */
        public final void m38455c(int i) {
            this.f514C = i;
        }

        /* renamed from: m */
        public final int m38443m() {
            return this.f514C;
        }

        /* renamed from: d */
        public final void m38453d(int i) {
            this.f515D = i;
        }

        /* renamed from: n */
        public final int m38442n() {
            return this.f515D;
        }

        /* renamed from: o */
        public final int m38441o() {
            if (this.f540t) {
                return this.f541u;
            }
            m38438r();
            int i = this.f530j;
            Drawable[] drawableArr = this.f529i;
            int opacity = i > 0 ? drawableArr[0].getOpacity() : -2;
            for (int i2 = 1; i2 < i; i2++) {
                opacity = Drawable.resolveOpacity(opacity, drawableArr[i2].getOpacity());
            }
            this.f541u = opacity;
            this.f540t = true;
            return opacity;
        }

        /* renamed from: p */
        public final boolean m38440p() {
            if (this.f542v) {
                return this.f543w;
            }
            m38438r();
            int i = this.f530j;
            Drawable[] drawableArr = this.f529i;
            boolean z = false;
            int i2 = 0;
            while (true) {
                if (i2 >= i) {
                    break;
                } else if (drawableArr[i2].isStateful()) {
                    z = true;
                    break;
                } else {
                    i2++;
                }
            }
            this.f543w = z;
            this.f542v = true;
            return z;
        }

        /* renamed from: e */
        public void mo38418e(int i, int i2) {
            Drawable[] drawableArr = new Drawable[i2];
            System.arraycopy(this.f529i, 0, drawableArr, 0, i);
            this.f529i = drawableArr;
        }

        /* renamed from: q */
        public synchronized boolean m38439q() {
            if (this.f544x) {
                return this.f545y;
            }
            m38438r();
            this.f544x = true;
            int i = this.f530j;
            Drawable[] drawableArr = this.f529i;
            for (int i2 = 0; i2 < i; i2++) {
                if (drawableArr[i2].getConstantState() == null) {
                    this.f545y = false;
                    return false;
                }
            }
            this.f545y = true;
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void mo38432a(AbstractC0131b bVar) {
        this.f497d = bVar;
        int i = this.f503j;
        if (i >= 0) {
            this.f499f = bVar.m38459b(i);
            Drawable drawable = this.f499f;
            if (drawable != null) {
                m38472a(drawable);
            }
        }
        this.f504k = -1;
        this.f500g = null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DrawableContainer.java */
    /* renamed from: androidx.appcompat.graphics.drawable.b$a */
    /* loaded from: classes.dex */
    public static class C0130a implements Drawable.Callback {

        /* renamed from: a */
        private Drawable.Callback f511a;

        @Override // android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(@NonNull Drawable drawable) {
        }

        C0130a() {
        }

        /* renamed from: a */
        public C0130a m38465a(Drawable.Callback callback) {
            this.f511a = callback;
            return this;
        }

        /* renamed from: a */
        public Drawable.Callback m38466a() {
            Drawable.Callback callback = this.f511a;
            this.f511a = null;
            return callback;
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void scheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable, long j) {
            Drawable.Callback callback = this.f511a;
            if (callback != null) {
                callback.scheduleDrawable(drawable, runnable, j);
            }
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void unscheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable) {
            Drawable.Callback callback = this.f511a;
            if (callback != null) {
                callback.unscheduleDrawable(drawable, runnable);
            }
        }
    }

    /* renamed from: a */
    static int m38473a(@Nullable Resources resources, int i) {
        if (resources != null) {
            i = resources.getDisplayMetrics().densityDpi;
        }
        if (i == 0) {
            return 160;
        }
        return i;
    }
}

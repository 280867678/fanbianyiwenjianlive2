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
    private static final boolean f493a = false;

    /* renamed from: b */
    private static final String f494b = "DrawableContainer";

    /* renamed from: c */
    private static final boolean f495c = true;

    /* renamed from: d */
    private AbstractC0135b f496d;

    /* renamed from: e */
    private Rect f497e;

    /* renamed from: f */
    private Drawable f498f;

    /* renamed from: g */
    private Drawable f499g;

    /* renamed from: i */
    private boolean f501i;

    /* renamed from: k */
    private boolean f503k;

    /* renamed from: l */
    private Runnable f504l;

    /* renamed from: m */
    private long f505m;

    /* renamed from: n */
    private long f506n;

    /* renamed from: o */
    private C0134a f507o;

    /* renamed from: h */
    private int f500h = 255;

    /* renamed from: j */
    private int f502j = -1;

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        Drawable drawable = this.f498f;
        if (drawable != null) {
            drawable.draw(canvas);
        }
        Drawable drawable2 = this.f499g;
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        return super.getChangingConfigurations() | this.f496d.getChangingConfigurations();
    }

    /* renamed from: a */
    private boolean m43400a() {
        return isAutoMirrored() && DrawableCompat.m39474i(this) == 1;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(@NonNull Rect rect) {
        boolean z;
        Rect f = this.f496d.m43374f();
        if (f != null) {
            rect.set(f);
            z = (f.right | ((f.left | f.top) | f.bottom)) != 0;
        } else {
            Drawable drawable = this.f498f;
            if (drawable != null) {
                z = drawable.getPadding(rect);
            } else {
                z = super.getPadding(rect);
            }
        }
        if (m43400a()) {
            int i = rect.left;
            rect.left = rect.right;
            rect.right = i;
        }
        return z;
    }

    @Override // android.graphics.drawable.Drawable
    @RequiresApi(21)
    public void getOutline(@NonNull Outline outline) {
        Drawable drawable = this.f498f;
        if (drawable != null) {
            drawable.getOutline(outline);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (!this.f501i || this.f500h != i) {
            this.f501i = true;
            this.f500h = i;
            Drawable drawable = this.f498f;
            if (drawable == null) {
                return;
            }
            if (this.f505m == 0) {
                drawable.setAlpha(i);
            } else {
                m43395a(false);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f500h;
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z) {
        if (this.f496d.f544z != z) {
            AbstractC0135b bVar = this.f496d;
            bVar.f544z = z;
            Drawable drawable = this.f498f;
            if (drawable != null) {
                drawable.setDither(bVar.f544z);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        AbstractC0135b bVar = this.f496d;
        bVar.f516G = true;
        if (bVar.f515F != colorFilter) {
            this.f496d.f515F = colorFilter;
            Drawable drawable = this.f498f;
            if (drawable != null) {
                drawable.setColorFilter(colorFilter);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public void setTintList(ColorStateList colorStateList) {
        AbstractC0135b bVar = this.f496d;
        bVar.f519J = true;
        if (bVar.f517H != colorStateList) {
            this.f496d.f517H = colorStateList;
            DrawableCompat.m39487a(this.f498f, colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public void setTintMode(@NonNull PorterDuff.Mode mode) {
        AbstractC0135b bVar = this.f496d;
        bVar.f520K = true;
        if (bVar.f518I != mode) {
            this.f496d.f518I = mode;
            DrawableCompat.m39484a(this.f498f, mode);
        }
    }

    /* renamed from: b */
    public void mo43394b(int i) {
        this.f496d.f512C = i;
    }

    /* renamed from: a */
    public void mo43399a(int i) {
        this.f496d.f513D = i;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        Drawable drawable = this.f499g;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
        Drawable drawable2 = this.f498f;
        if (drawable2 != null) {
            drawable2.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return this.f496d.m43364p();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z) {
        if (this.f496d.f514E != z) {
            AbstractC0135b bVar = this.f496d;
            bVar.f514E = z;
            Drawable drawable = this.f498f;
            if (drawable != null) {
                DrawableCompat.m39483a(drawable, bVar.f514E);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        return this.f496d.f514E;
    }

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        boolean z;
        Drawable drawable = this.f499g;
        if (drawable != null) {
            drawable.jumpToCurrentState();
            this.f499g = null;
            z = true;
        } else {
            z = false;
        }
        Drawable drawable2 = this.f498f;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
            if (this.f501i) {
                this.f498f.setAlpha(this.f500h);
            }
        }
        if (this.f506n != 0) {
            this.f506n = 0L;
            z = true;
        }
        if (this.f505m != 0) {
            this.f505m = 0L;
            z = true;
        }
        if (z) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspot(float f, float f2) {
        Drawable drawable = this.f498f;
        if (drawable != null) {
            DrawableCompat.m39490a(drawable, f, f2);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspotBounds(int i, int i2, int i3, int i4) {
        Rect rect = this.f497e;
        if (rect == null) {
            this.f497e = new Rect(i, i2, i3, i4);
        } else {
            rect.set(i, i2, i3, i4);
        }
        Drawable drawable = this.f498f;
        if (drawable != null) {
            DrawableCompat.m39488a(drawable, i, i2, i3, i4);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void getHotspotBounds(@NonNull Rect rect) {
        Rect rect2 = this.f497e;
        if (rect2 != null) {
            rect.set(rect2);
        } else {
            super.getHotspotBounds(rect);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        Drawable drawable = this.f499g;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        Drawable drawable2 = this.f498f;
        if (drawable2 != null) {
            return drawable2.setState(iArr);
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i) {
        Drawable drawable = this.f499g;
        if (drawable != null) {
            return drawable.setLevel(i);
        }
        Drawable drawable2 = this.f498f;
        if (drawable2 != null) {
            return drawable2.setLevel(i);
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i) {
        return this.f496d.m43376d(i, m43391e());
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        if (this.f496d.m43373g()) {
            return this.f496d.m43372h();
        }
        Drawable drawable = this.f498f;
        if (drawable != null) {
            return drawable.getIntrinsicWidth();
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        if (this.f496d.m43373g()) {
            return this.f496d.m43371i();
        }
        Drawable drawable = this.f498f;
        if (drawable != null) {
            return drawable.getIntrinsicHeight();
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        if (this.f496d.m43373g()) {
            return this.f496d.m43370j();
        }
        Drawable drawable = this.f498f;
        if (drawable != null) {
            return drawable.getMinimumWidth();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        if (this.f496d.m43373g()) {
            return this.f496d.m43369k();
        }
        Drawable drawable = this.f498f;
        if (drawable != null) {
            return drawable.getMinimumHeight();
        }
        return 0;
    }

    public void invalidateDrawable(@NonNull Drawable drawable) {
        AbstractC0135b bVar = this.f496d;
        if (bVar != null) {
            bVar.m43384b();
        }
        if (drawable == this.f498f && getCallback() != null) {
            getCallback().invalidateDrawable(this);
        }
    }

    public void scheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable, long j) {
        if (drawable == this.f498f && getCallback() != null) {
            getCallback().scheduleDrawable(this, runnable, j);
        }
    }

    public void unscheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable) {
        if (drawable == this.f498f && getCallback() != null) {
            getCallback().unscheduleDrawable(this, runnable);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        Drawable drawable = this.f499g;
        if (drawable != null) {
            drawable.setVisible(z, z2);
        }
        Drawable drawable2 = this.f498f;
        if (drawable2 != null) {
            drawable2.setVisible(z, z2);
        }
        return visible;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f498f;
        if (drawable == null || !drawable.isVisible()) {
            return -2;
        }
        return this.f496d.m43365o();
    }

    /* renamed from: c */
    void m43393c(int i) {
        m43392d(i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public int m43391e() {
        return this.f502j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public boolean m43392d(int i) {
        if (i == this.f502j) {
            return false;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        if (this.f496d.f513D > 0) {
            Drawable drawable = this.f499g;
            if (drawable != null) {
                drawable.setVisible(false, false);
            }
            Drawable drawable2 = this.f498f;
            if (drawable2 != null) {
                this.f499g = drawable2;
                this.f506n = this.f496d.f513D + uptimeMillis;
            } else {
                this.f499g = null;
                this.f506n = 0L;
            }
        } else {
            Drawable drawable3 = this.f498f;
            if (drawable3 != null) {
                drawable3.setVisible(false, false);
            }
        }
        if (i < 0 || i >= this.f496d.f528j) {
            this.f498f = null;
            this.f502j = -1;
        } else {
            Drawable b = this.f496d.m43383b(i);
            this.f498f = b;
            this.f502j = i;
            if (b != null) {
                if (this.f496d.f512C > 0) {
                    this.f505m = uptimeMillis + this.f496d.f512C;
                }
                m43396a(b);
            }
        }
        if (!(this.f505m == 0 && this.f506n == 0)) {
            Runnable runnable = this.f504l;
            if (runnable == null) {
                this.f504l = new Runnable() { // from class: androidx.appcompat.graphics.drawable.b.1
                    @Override // java.lang.Runnable
                    public void run() {
                        DrawableContainer.this.m43395a(true);
                        DrawableContainer.this.invalidateSelf();
                    }
                };
            } else {
                unscheduleSelf(runnable);
            }
            m43395a(true);
        }
        invalidateSelf();
        return true;
    }

    /* renamed from: a */
    private void m43396a(Drawable drawable) {
        if (this.f507o == null) {
            this.f507o = new C0134a();
        }
        drawable.setCallback(this.f507o.m43389a(drawable.getCallback()));
        try {
            if (this.f496d.f512C <= 0 && this.f501i) {
                drawable.setAlpha(this.f500h);
            }
            if (this.f496d.f516G) {
                drawable.setColorFilter(this.f496d.f515F);
            } else {
                if (this.f496d.f519J) {
                    DrawableCompat.m39487a(drawable, this.f496d.f517H);
                }
                if (this.f496d.f520K) {
                    DrawableCompat.m39484a(drawable, this.f496d.f518I);
                }
            }
            drawable.setVisible(isVisible(), true);
            drawable.setDither(this.f496d.f544z);
            drawable.setState(getState());
            drawable.setLevel(getLevel());
            drawable.setBounds(getBounds());
            if (Build.VERSION.SDK_INT >= 23) {
                drawable.setLayoutDirection(getLayoutDirection());
            }
            if (Build.VERSION.SDK_INT >= 19) {
                drawable.setAutoMirrored(this.f496d.f514E);
            }
            Rect rect = this.f497e;
            if (Build.VERSION.SDK_INT >= 21 && rect != null) {
                drawable.setHotspotBounds(rect.left, rect.top, rect.right, rect.bottom);
            }
        } finally {
            drawable.setCallback(this.f507o.m43390a());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void m43395a(boolean r14) {
        /*
            r13 = this;
            r0 = 1
            r13.f501i = r0
            long r1 = android.os.SystemClock.uptimeMillis()
            android.graphics.drawable.Drawable r3 = r13.f498f
            r4 = 255(0xff, double:1.26E-321)
            r6 = 0
            r7 = 0
            if (r3 == 0) goto L_0x003a
            long r9 = r13.f505m
            int r11 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r11 == 0) goto L_0x003c
            int r11 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            if (r11 > 0) goto L_0x0022
            int r9 = r13.f500h
            r3.setAlpha(r9)
            r13.f505m = r7
            goto L_0x003c
        L_0x0022:
            long r9 = r9 - r1
            long r9 = r9 * r4
            int r3 = (int) r9
            androidx.appcompat.graphics.drawable.b$b r9 = r13.f496d
            int r9 = r9.f512C
            int r3 = r3 / r9
            android.graphics.drawable.Drawable r9 = r13.f498f
            int r3 = 255 - r3
            int r10 = r13.f500h
            int r3 = r3 * r10
            int r3 = r3 / 255
            r9.setAlpha(r3)
            r3 = 1
            goto L_0x003d
        L_0x003a:
            r13.f505m = r7
        L_0x003c:
            r3 = 0
        L_0x003d:
            android.graphics.drawable.Drawable r9 = r13.f499g
            if (r9 == 0) goto L_0x0069
            long r10 = r13.f506n
            int r12 = (r10 > r7 ? 1 : (r10 == r7 ? 0 : -1))
            if (r12 == 0) goto L_0x006b
            int r12 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r12 > 0) goto L_0x0054
            r9.setVisible(r6, r6)
            r0 = 0
            r13.f499g = r0
            r13.f506n = r7
            goto L_0x006b
        L_0x0054:
            long r10 = r10 - r1
            long r10 = r10 * r4
            int r3 = (int) r10
            androidx.appcompat.graphics.drawable.b$b r4 = r13.f496d
            int r4 = r4.f513D
            int r3 = r3 / r4
            android.graphics.drawable.Drawable r4 = r13.f499g
            int r5 = r13.f500h
            int r3 = r3 * r5
            int r3 = r3 / 255
            r4.setAlpha(r3)
            goto L_0x006c
        L_0x0069:
            r13.f506n = r7
        L_0x006b:
            r0 = r3
        L_0x006c:
            if (r14 == 0) goto L_0x0078
            if (r0 == 0) goto L_0x0078
            java.lang.Runnable r14 = r13.f504l
            r3 = 16
            long r1 = r1 + r3
            r13.scheduleSelf(r14, r1)
        L_0x0078:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.graphics.drawable.DrawableContainer.m43395a(boolean):void");
    }

    @Override // android.graphics.drawable.Drawable
    @NonNull
    public Drawable getCurrent() {
        return this.f498f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m43398a(Resources resources) {
        this.f496d.m43387a(resources);
    }

    @Override // android.graphics.drawable.Drawable
    @RequiresApi(21)
    public void applyTheme(@NonNull Resources.Theme theme) {
        this.f496d.m43388a(theme);
    }

    @Override // android.graphics.drawable.Drawable
    @RequiresApi(21)
    public boolean canApplyTheme() {
        return this.f496d.canApplyTheme();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (!this.f496d.m43363q()) {
            return null;
        }
        this.f496d.f524f = getChangingConfigurations();
        return this.f496d;
    }

    @Override // android.graphics.drawable.Drawable
    @NonNull
    public Drawable mutate() {
        if (!this.f503k && super.mutate() == this) {
            AbstractC0135b d = mo43350d();
            d.mo43345a();
            mo43356a(d);
            this.f503k = true;
        }
        return this;
    }

    /* renamed from: d */
    AbstractC0135b mo43350d() {
        return this.f496d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void mo43353b() {
        this.f496d.m43375e();
        this.f503k = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DrawableContainer.java */
    /* renamed from: androidx.appcompat.graphics.drawable.b$b */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0135b extends Drawable.ConstantState {

        /* renamed from: A */
        boolean f510A;

        /* renamed from: B */
        int f511B;

        /* renamed from: C */
        int f512C;

        /* renamed from: D */
        int f513D;

        /* renamed from: E */
        boolean f514E;

        /* renamed from: F */
        ColorFilter f515F;

        /* renamed from: G */
        boolean f516G;

        /* renamed from: H */
        ColorStateList f517H;

        /* renamed from: I */
        PorterDuff.Mode f518I;

        /* renamed from: J */
        boolean f519J;

        /* renamed from: K */
        boolean f520K;

        /* renamed from: c */
        final DrawableContainer f521c;

        /* renamed from: d */
        Resources f522d;

        /* renamed from: e */
        int f523e;

        /* renamed from: f */
        int f524f;

        /* renamed from: g */
        int f525g;

        /* renamed from: h */
        SparseArray<Drawable.ConstantState> f526h;

        /* renamed from: i */
        Drawable[] f527i;

        /* renamed from: j */
        int f528j;

        /* renamed from: k */
        boolean f529k;

        /* renamed from: l */
        boolean f530l;

        /* renamed from: m */
        Rect f531m;

        /* renamed from: n */
        boolean f532n;

        /* renamed from: o */
        boolean f533o;

        /* renamed from: p */
        int f534p;

        /* renamed from: q */
        int f535q;

        /* renamed from: r */
        int f536r;

        /* renamed from: s */
        int f537s;

        /* renamed from: t */
        boolean f538t;

        /* renamed from: u */
        int f539u;

        /* renamed from: v */
        boolean f540v;

        /* renamed from: w */
        boolean f541w;

        /* renamed from: x */
        boolean f542x;

        /* renamed from: y */
        boolean f543y;

        /* renamed from: z */
        boolean f544z;

        /* JADX INFO: Access modifiers changed from: package-private */
        public AbstractC0135b(AbstractC0135b bVar, DrawableContainer bVar2, Resources resources) {
            Resources resources2;
            this.f523e = 160;
            this.f529k = false;
            this.f532n = false;
            this.f544z = true;
            this.f512C = 0;
            this.f513D = 0;
            this.f521c = bVar2;
            if (resources != null) {
                resources2 = resources;
            } else {
                resources2 = bVar != null ? bVar.f522d : null;
            }
            this.f522d = resources2;
            this.f523e = DrawableContainer.m43397a(resources, bVar != null ? bVar.f523e : 0);
            if (bVar != null) {
                this.f524f = bVar.f524f;
                this.f525g = bVar.f525g;
                this.f542x = true;
                this.f543y = true;
                this.f529k = bVar.f529k;
                this.f532n = bVar.f532n;
                this.f544z = bVar.f544z;
                this.f510A = bVar.f510A;
                this.f511B = bVar.f511B;
                this.f512C = bVar.f512C;
                this.f513D = bVar.f513D;
                this.f514E = bVar.f514E;
                this.f515F = bVar.f515F;
                this.f516G = bVar.f516G;
                this.f517H = bVar.f517H;
                this.f518I = bVar.f518I;
                this.f519J = bVar.f519J;
                this.f520K = bVar.f520K;
                if (bVar.f523e == this.f523e) {
                    if (bVar.f530l) {
                        this.f531m = new Rect(bVar.f531m);
                        this.f530l = true;
                    }
                    if (bVar.f533o) {
                        this.f534p = bVar.f534p;
                        this.f535q = bVar.f535q;
                        this.f536r = bVar.f536r;
                        this.f537s = bVar.f537s;
                        this.f533o = true;
                    }
                }
                if (bVar.f538t) {
                    this.f539u = bVar.f539u;
                    this.f538t = true;
                }
                if (bVar.f540v) {
                    this.f541w = bVar.f541w;
                    this.f540v = true;
                }
                Drawable[] drawableArr = bVar.f527i;
                this.f527i = new Drawable[drawableArr.length];
                this.f528j = bVar.f528j;
                SparseArray<Drawable.ConstantState> sparseArray = bVar.f526h;
                if (sparseArray != null) {
                    this.f526h = sparseArray.clone();
                } else {
                    this.f526h = new SparseArray<>(this.f528j);
                }
                int i = this.f528j;
                for (int i2 = 0; i2 < i; i2++) {
                    if (drawableArr[i2] != null) {
                        Drawable.ConstantState constantState = drawableArr[i2].getConstantState();
                        if (constantState != null) {
                            this.f526h.put(i2, constantState);
                        } else {
                            this.f527i[i2] = drawableArr[i2];
                        }
                    }
                }
                return;
            }
            this.f527i = new Drawable[10];
            this.f528j = 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f524f | this.f525g;
        }

        /* renamed from: a */
        public final int m43386a(Drawable drawable) {
            int i = this.f528j;
            if (i >= this.f527i.length) {
                mo43342e(i, i + 10);
            }
            drawable.mutate();
            drawable.setVisible(false, true);
            drawable.setCallback(this.f521c);
            this.f527i[i] = drawable;
            this.f528j++;
            this.f525g = drawable.getChangingConfigurations() | this.f525g;
            m43384b();
            this.f531m = null;
            this.f530l = false;
            this.f533o = false;
            this.f542x = false;
            return i;
        }

        /* renamed from: b */
        void m43384b() {
            this.f538t = false;
            this.f540v = false;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: c */
        public final int m43380c() {
            return this.f527i.length;
        }

        /* renamed from: r */
        private void m43362r() {
            SparseArray<Drawable.ConstantState> sparseArray = this.f526h;
            if (sparseArray != null) {
                int size = sparseArray.size();
                for (int i = 0; i < size; i++) {
                    this.f527i[this.f526h.keyAt(i)] = m43382b(this.f526h.valueAt(i).newDrawable(this.f522d));
                }
                this.f526h = null;
            }
        }

        /* renamed from: b */
        private Drawable m43382b(Drawable drawable) {
            if (Build.VERSION.SDK_INT >= 23) {
                drawable.setLayoutDirection(this.f511B);
            }
            Drawable mutate = drawable.mutate();
            mutate.setCallback(this.f521c);
            return mutate;
        }

        /* renamed from: d */
        public final int m43378d() {
            return this.f528j;
        }

        /* renamed from: b */
        public final Drawable m43383b(int i) {
            int indexOfKey;
            Drawable drawable = this.f527i[i];
            if (drawable != null) {
                return drawable;
            }
            SparseArray<Drawable.ConstantState> sparseArray = this.f526h;
            if (sparseArray == null || (indexOfKey = sparseArray.indexOfKey(i)) < 0) {
                return null;
            }
            Drawable b = m43382b(this.f526h.valueAt(indexOfKey).newDrawable(this.f522d));
            this.f527i[i] = b;
            this.f526h.removeAt(indexOfKey);
            if (this.f526h.size() == 0) {
                this.f526h = null;
            }
            return b;
        }

        /* renamed from: d */
        final boolean m43376d(int i, int i2) {
            int i3 = this.f528j;
            Drawable[] drawableArr = this.f527i;
            boolean z = false;
            for (int i4 = 0; i4 < i3; i4++) {
                if (drawableArr[i4] != null) {
                    z = Build.VERSION.SDK_INT >= 23 ? drawableArr[i4].setLayoutDirection(i) : false;
                    if (i4 == i2) {
                    }
                }
            }
            this.f511B = i;
            return z;
        }

        /* renamed from: a */
        final void m43387a(Resources resources) {
            if (resources != null) {
                this.f522d = resources;
                int a = DrawableContainer.m43397a(resources, this.f523e);
                int i = this.f523e;
                this.f523e = a;
                if (i != a) {
                    this.f533o = false;
                    this.f530l = false;
                }
            }
        }

        @RequiresApi(21)
        /* renamed from: a */
        final void m43388a(Resources.Theme theme) {
            if (theme != null) {
                m43362r();
                int i = this.f528j;
                Drawable[] drawableArr = this.f527i;
                for (int i2 = 0; i2 < i; i2++) {
                    if (drawableArr[i2] != null && drawableArr[i2].canApplyTheme()) {
                        drawableArr[i2].applyTheme(theme);
                        this.f525g |= drawableArr[i2].getChangingConfigurations();
                    }
                }
                m43387a(theme.getResources());
            }
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @RequiresApi(21)
        public boolean canApplyTheme() {
            int i = this.f528j;
            Drawable[] drawableArr = this.f527i;
            for (int i2 = 0; i2 < i; i2++) {
                Drawable drawable = drawableArr[i2];
                if (drawable == null) {
                    Drawable.ConstantState constantState = this.f526h.get(i2);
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
        void mo43345a() {
            int i = this.f528j;
            Drawable[] drawableArr = this.f527i;
            for (int i2 = 0; i2 < i; i2++) {
                if (drawableArr[i2] != null) {
                    drawableArr[i2].mutate();
                }
            }
            this.f510A = true;
        }

        /* renamed from: e */
        final void m43375e() {
            this.f510A = false;
        }

        /* renamed from: a */
        public final void m43385a(boolean z) {
            this.f529k = z;
        }

        /* renamed from: f */
        public final Rect m43374f() {
            if (this.f529k) {
                return null;
            }
            if (this.f531m != null || this.f530l) {
                return this.f531m;
            }
            m43362r();
            Rect rect = new Rect();
            int i = this.f528j;
            Drawable[] drawableArr = this.f527i;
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
            this.f530l = true;
            this.f531m = rect2;
            return rect2;
        }

        /* renamed from: b */
        public final void m43381b(boolean z) {
            this.f532n = z;
        }

        /* renamed from: g */
        public final boolean m43373g() {
            return this.f532n;
        }

        /* renamed from: h */
        public final int m43372h() {
            if (!this.f533o) {
                m43368l();
            }
            return this.f534p;
        }

        /* renamed from: i */
        public final int m43371i() {
            if (!this.f533o) {
                m43368l();
            }
            return this.f535q;
        }

        /* renamed from: j */
        public final int m43370j() {
            if (!this.f533o) {
                m43368l();
            }
            return this.f536r;
        }

        /* renamed from: k */
        public final int m43369k() {
            if (!this.f533o) {
                m43368l();
            }
            return this.f537s;
        }

        /* renamed from: l */
        protected void m43368l() {
            this.f533o = true;
            m43362r();
            int i = this.f528j;
            Drawable[] drawableArr = this.f527i;
            this.f535q = -1;
            this.f534p = -1;
            this.f537s = 0;
            this.f536r = 0;
            for (int i2 = 0; i2 < i; i2++) {
                Drawable drawable = drawableArr[i2];
                int intrinsicWidth = drawable.getIntrinsicWidth();
                if (intrinsicWidth > this.f534p) {
                    this.f534p = intrinsicWidth;
                }
                int intrinsicHeight = drawable.getIntrinsicHeight();
                if (intrinsicHeight > this.f535q) {
                    this.f535q = intrinsicHeight;
                }
                int minimumWidth = drawable.getMinimumWidth();
                if (minimumWidth > this.f536r) {
                    this.f536r = minimumWidth;
                }
                int minimumHeight = drawable.getMinimumHeight();
                if (minimumHeight > this.f537s) {
                    this.f537s = minimumHeight;
                }
            }
        }

        /* renamed from: c */
        public final void m43379c(int i) {
            this.f512C = i;
        }

        /* renamed from: m */
        public final int m43367m() {
            return this.f512C;
        }

        /* renamed from: d */
        public final void m43377d(int i) {
            this.f513D = i;
        }

        /* renamed from: n */
        public final int m43366n() {
            return this.f513D;
        }

        /* renamed from: o */
        public final int m43365o() {
            if (this.f538t) {
                return this.f539u;
            }
            m43362r();
            int i = this.f528j;
            Drawable[] drawableArr = this.f527i;
            int opacity = i > 0 ? drawableArr[0].getOpacity() : -2;
            for (int i2 = 1; i2 < i; i2++) {
                opacity = Drawable.resolveOpacity(opacity, drawableArr[i2].getOpacity());
            }
            this.f539u = opacity;
            this.f538t = true;
            return opacity;
        }

        /* renamed from: p */
        public final boolean m43364p() {
            if (this.f540v) {
                return this.f541w;
            }
            m43362r();
            int i = this.f528j;
            Drawable[] drawableArr = this.f527i;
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
            this.f541w = z;
            this.f540v = true;
            return z;
        }

        /* renamed from: e */
        public void mo43342e(int i, int i2) {
            Drawable[] drawableArr = new Drawable[i2];
            System.arraycopy(this.f527i, 0, drawableArr, 0, i);
            this.f527i = drawableArr;
        }

        /* renamed from: q */
        public synchronized boolean m43363q() {
            if (this.f542x) {
                return this.f543y;
            }
            m43362r();
            this.f542x = true;
            int i = this.f528j;
            Drawable[] drawableArr = this.f527i;
            for (int i2 = 0; i2 < i; i2++) {
                if (drawableArr[i2].getConstantState() == null) {
                    this.f543y = false;
                    return false;
                }
            }
            this.f543y = true;
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void mo43356a(AbstractC0135b bVar) {
        this.f496d = bVar;
        int i = this.f502j;
        if (i >= 0) {
            this.f498f = bVar.m43383b(i);
            Drawable drawable = this.f498f;
            if (drawable != null) {
                m43396a(drawable);
            }
        }
        this.f499g = null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DrawableContainer.java */
    /* renamed from: androidx.appcompat.graphics.drawable.b$a */
    /* loaded from: classes.dex */
    public static class C0134a implements Drawable.Callback {

        /* renamed from: a */
        private Drawable.Callback f509a;

        @Override // android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(@NonNull Drawable drawable) {
        }

        C0134a() {
        }

        /* renamed from: a */
        public C0134a m43389a(Drawable.Callback callback) {
            this.f509a = callback;
            return this;
        }

        /* renamed from: a */
        public Drawable.Callback m43390a() {
            Drawable.Callback callback = this.f509a;
            this.f509a = null;
            return callback;
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void scheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable, long j) {
            Drawable.Callback callback = this.f509a;
            if (callback != null) {
                callback.scheduleDrawable(drawable, runnable, j);
            }
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void unscheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable) {
            Drawable.Callback callback = this.f509a;
            if (callback != null) {
                callback.unscheduleDrawable(drawable, runnable);
            }
        }
    }

    /* renamed from: a */
    static int m43397a(@Nullable Resources resources, int i) {
        if (resources != null) {
            i = resources.getDisplayMetrics().densityDpi;
        }
        if (i == 0) {
            return 160;
        }
        return i;
    }
}

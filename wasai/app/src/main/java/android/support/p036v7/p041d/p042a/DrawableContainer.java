package android.support.p036v7.p041d.p042a;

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
import android.os.SystemClock;
import android.support.p025v4.graphics.drawable.DrawableCompat;
import android.util.SparseArray;
import com.tencent.imsdk.TIMImageElem;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: android.support.v7.d.a.b */
/* loaded from: classes.dex */
public class DrawableContainer extends Drawable implements Drawable.Callback {

    /* renamed from: a */
    private AbstractC0587b f2968a;

    /* renamed from: b */
    private Rect f2969b;

    /* renamed from: c */
    private Drawable f2970c;

    /* renamed from: d */
    private Drawable f2971d;

    /* renamed from: f */
    private boolean f2973f;

    /* renamed from: i */
    private boolean f2976i;

    /* renamed from: j */
    private Runnable f2977j;

    /* renamed from: k */
    private long f2978k;

    /* renamed from: l */
    private long f2979l;

    /* renamed from: m */
    private C0586a f2980m;

    /* renamed from: e */
    private int f2972e = TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN;

    /* renamed from: g */
    private int f2974g = -1;

    /* renamed from: h */
    private int f2975h = -1;

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.f2970c;
        if (drawable != null) {
            drawable.draw(canvas);
        }
        Drawable drawable2 = this.f2971d;
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        return super.getChangingConfigurations() | this.f2968a.getChangingConfigurations();
    }

    @SuppressLint({"WrongConstant"})
    @TargetApi(23)
    /* renamed from: a */
    private boolean m23161a() {
        return isAutoMirrored() && getLayoutDirection() == 1;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        boolean z;
        Rect e = this.f2968a.m23139e();
        if (e != null) {
            rect.set(e);
            z = (e.right | ((e.left | e.top) | e.bottom)) != 0;
        } else {
            Drawable drawable = this.f2970c;
            if (drawable != null) {
                z = drawable.getPadding(rect);
            } else {
                z = super.getPadding(rect);
            }
        }
        if (m23161a()) {
            int i = rect.left;
            rect.left = rect.right;
            rect.right = i;
        }
        return z;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        Drawable drawable = this.f2970c;
        if (drawable != null) {
            drawable.getOutline(outline);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (!this.f2973f || this.f2972e != i) {
            this.f2973f = true;
            this.f2972e = i;
            Drawable drawable = this.f2970c;
            if (drawable == null) {
                return;
            }
            if (this.f2978k == 0) {
                drawable.setAlpha(i);
            } else {
                m23156a(false);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f2972e;
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z) {
        if (this.f2968a.f3017z != z) {
            AbstractC0587b bVar = this.f2968a;
            bVar.f3017z = z;
            Drawable drawable = this.f2970c;
            if (drawable != null) {
                drawable.setDither(bVar.f3017z);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        AbstractC0587b bVar = this.f2968a;
        bVar.f2989G = true;
        if (bVar.f2988F != colorFilter) {
            this.f2968a.f2988F = colorFilter;
            Drawable drawable = this.f2970c;
            if (drawable != null) {
                drawable.setColorFilter(colorFilter);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        AbstractC0587b bVar = this.f2968a;
        bVar.f2992J = true;
        if (bVar.f2990H != colorStateList) {
            this.f2968a.f2990H = colorStateList;
            DrawableCompat.m24199a(this.f2970c, colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        AbstractC0587b bVar = this.f2968a;
        bVar.f2993K = true;
        if (bVar.f2991I != mode) {
            this.f2968a.f2991I = mode;
            DrawableCompat.m24196a(this.f2970c, mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        Drawable drawable = this.f2971d;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
        Drawable drawable2 = this.f2970c;
        if (drawable2 != null) {
            drawable2.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return this.f2968a.m23131m();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z) {
        if (this.f2968a.f2987E != z) {
            AbstractC0587b bVar = this.f2968a;
            bVar.f2987E = z;
            Drawable drawable = this.f2970c;
            if (drawable != null) {
                DrawableCompat.m24195a(drawable, bVar.f2987E);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        return this.f2968a.f2987E;
    }

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        boolean z;
        Drawable drawable = this.f2971d;
        if (drawable != null) {
            drawable.jumpToCurrentState();
            this.f2971d = null;
            this.f2975h = -1;
            z = true;
        } else {
            z = false;
        }
        Drawable drawable2 = this.f2970c;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
            if (this.f2973f) {
                this.f2970c.setAlpha(this.f2972e);
            }
        }
        if (this.f2979l != 0) {
            this.f2979l = 0L;
            z = true;
        }
        if (this.f2978k != 0) {
            this.f2978k = 0L;
            z = true;
        }
        if (z) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspot(float f, float f2) {
        Drawable drawable = this.f2970c;
        if (drawable != null) {
            DrawableCompat.m24202a(drawable, f, f2);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspotBounds(int i, int i2, int i3, int i4) {
        Rect rect = this.f2969b;
        if (rect == null) {
            this.f2969b = new Rect(i, i2, i3, i4);
        } else {
            rect.set(i, i2, i3, i4);
        }
        Drawable drawable = this.f2970c;
        if (drawable != null) {
            DrawableCompat.m24200a(drawable, i, i2, i3, i4);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void getHotspotBounds(Rect rect) {
        Rect rect2 = this.f2969b;
        if (rect2 != null) {
            rect.set(rect2);
        } else {
            super.getHotspotBounds(rect);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        Drawable drawable = this.f2971d;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        Drawable drawable2 = this.f2970c;
        if (drawable2 != null) {
            return drawable2.setState(iArr);
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i) {
        Drawable drawable = this.f2971d;
        if (drawable != null) {
            return drawable.setLevel(i);
        }
        Drawable drawable2 = this.f2970c;
        if (drawable2 != null) {
            return drawable2.setLevel(i);
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i) {
        return this.f2968a.m23140d(i, m23155d());
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        if (this.f2968a.m23138f()) {
            return this.f2968a.m23137g();
        }
        Drawable drawable = this.f2970c;
        if (drawable != null) {
            return drawable.getIntrinsicWidth();
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        if (this.f2968a.m23138f()) {
            return this.f2968a.m23136h();
        }
        Drawable drawable = this.f2970c;
        if (drawable != null) {
            return drawable.getIntrinsicHeight();
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        if (this.f2968a.m23138f()) {
            return this.f2968a.m23135i();
        }
        Drawable drawable = this.f2970c;
        if (drawable != null) {
            return drawable.getMinimumWidth();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        if (this.f2968a.m23138f()) {
            return this.f2968a.m23134j();
        }
        Drawable drawable = this.f2970c;
        if (drawable != null) {
            return drawable.getMinimumHeight();
        }
        return 0;
    }

    public void invalidateDrawable(Drawable drawable) {
        AbstractC0587b bVar = this.f2968a;
        if (bVar != null) {
            bVar.m23148b();
        }
        if (drawable == this.f2970c && getCallback() != null) {
            getCallback().invalidateDrawable(this);
        }
    }

    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        if (drawable == this.f2970c && getCallback() != null) {
            getCallback().scheduleDrawable(this, runnable, j);
        }
    }

    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        if (drawable == this.f2970c && getCallback() != null) {
            getCallback().unscheduleDrawable(this, runnable);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        Drawable drawable = this.f2971d;
        if (drawable != null) {
            drawable.setVisible(z, z2);
        }
        Drawable drawable2 = this.f2970c;
        if (drawable2 != null) {
            drawable2.setVisible(z, z2);
        }
        return visible;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f2970c;
        if (drawable == null || !drawable.isVisible()) {
            return -2;
        }
        return this.f2968a.m23132l();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public int m23155d() {
        return this.f2974g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m23160a(int i) {
        if (i == this.f2974g) {
            return false;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        if (this.f2968a.f2986D > 0) {
            Drawable drawable = this.f2971d;
            if (drawable != null) {
                drawable.setVisible(false, false);
            }
            Drawable drawable2 = this.f2970c;
            if (drawable2 != null) {
                this.f2971d = drawable2;
                this.f2975h = this.f2974g;
                this.f2979l = this.f2968a.f2986D + uptimeMillis;
            } else {
                this.f2971d = null;
                this.f2975h = -1;
                this.f2979l = 0L;
            }
        } else {
            Drawable drawable3 = this.f2970c;
            if (drawable3 != null) {
                drawable3.setVisible(false, false);
            }
        }
        if (i < 0 || i >= this.f2968a.f3001j) {
            this.f2970c = null;
            this.f2974g = -1;
        } else {
            Drawable b = this.f2968a.m23147b(i);
            this.f2970c = b;
            this.f2974g = i;
            if (b != null) {
                if (this.f2968a.f2985C > 0) {
                    this.f2978k = uptimeMillis + this.f2968a.f2985C;
                }
                m23157a(b);
            }
        }
        if (!(this.f2978k == 0 && this.f2979l == 0)) {
            Runnable runnable = this.f2977j;
            if (runnable == null) {
                this.f2977j = new Runnable() { // from class: android.support.v7.d.a.b.1
                    @Override // java.lang.Runnable
                    public void run() {
                        DrawableContainer.this.m23156a(true);
                        DrawableContainer.this.invalidateSelf();
                    }
                };
            } else {
                unscheduleSelf(runnable);
            }
            m23156a(true);
        }
        invalidateSelf();
        return true;
    }

    /* renamed from: a */
    private void m23157a(Drawable drawable) {
        if (this.f2980m == null) {
            this.f2980m = new C0586a();
        }
        drawable.setCallback(this.f2980m.m23153a(drawable.getCallback()));
        try {
            if (this.f2968a.f2985C <= 0 && this.f2973f) {
                drawable.setAlpha(this.f2972e);
            }
            if (this.f2968a.f2989G) {
                drawable.setColorFilter(this.f2968a.f2988F);
            } else {
                if (this.f2968a.f2992J) {
                    DrawableCompat.m24199a(drawable, this.f2968a.f2990H);
                }
                if (this.f2968a.f2993K) {
                    DrawableCompat.m24196a(drawable, this.f2968a.f2991I);
                }
            }
            drawable.setVisible(isVisible(), true);
            drawable.setDither(this.f2968a.f3017z);
            drawable.setState(getState());
            drawable.setLevel(getLevel());
            drawable.setBounds(getBounds());
            if (Build.VERSION.SDK_INT >= 23) {
                drawable.setLayoutDirection(getLayoutDirection());
            }
            if (Build.VERSION.SDK_INT >= 19) {
                drawable.setAutoMirrored(this.f2968a.f2987E);
            }
            Rect rect = this.f2969b;
            if (Build.VERSION.SDK_INT >= 21 && rect != null) {
                drawable.setHotspotBounds(rect.left, rect.top, rect.right, rect.bottom);
            }
        } finally {
            drawable.setCallback(this.f2980m.m23154a());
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
    void m23156a(boolean r14) {
        /*
            r13 = this;
            r0 = 1
            r13.f2973f = r0
            long r1 = android.os.SystemClock.uptimeMillis()
            android.graphics.drawable.Drawable r3 = r13.f2970c
            r4 = 255(0xff, double:1.26E-321)
            r6 = 0
            r7 = 0
            if (r3 == 0) goto L_0x003a
            long r9 = r13.f2978k
            int r11 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r11 == 0) goto L_0x003c
            int r11 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            if (r11 > 0) goto L_0x0022
            int r9 = r13.f2972e
            r3.setAlpha(r9)
            r13.f2978k = r7
            goto L_0x003c
        L_0x0022:
            long r9 = r9 - r1
            long r9 = r9 * r4
            int r3 = (int) r9
            android.support.v7.d.a.b$b r9 = r13.f2968a
            int r9 = r9.f2985C
            int r3 = r3 / r9
            android.graphics.drawable.Drawable r9 = r13.f2970c
            int r3 = 255 - r3
            int r10 = r13.f2972e
            int r3 = r3 * r10
            int r3 = r3 / 255
            r9.setAlpha(r3)
            r3 = 1
            goto L_0x003d
        L_0x003a:
            r13.f2978k = r7
        L_0x003c:
            r3 = 0
        L_0x003d:
            android.graphics.drawable.Drawable r9 = r13.f2971d
            if (r9 == 0) goto L_0x006c
            long r10 = r13.f2979l
            int r12 = (r10 > r7 ? 1 : (r10 == r7 ? 0 : -1))
            if (r12 == 0) goto L_0x006e
            int r12 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r12 > 0) goto L_0x0057
            r9.setVisible(r6, r6)
            r0 = 0
            r13.f2971d = r0
            r0 = -1
            r13.f2975h = r0
            r13.f2979l = r7
            goto L_0x006e
        L_0x0057:
            long r10 = r10 - r1
            long r10 = r10 * r4
            int r3 = (int) r10
            android.support.v7.d.a.b$b r4 = r13.f2968a
            int r4 = r4.f2986D
            int r3 = r3 / r4
            android.graphics.drawable.Drawable r4 = r13.f2971d
            int r5 = r13.f2972e
            int r3 = r3 * r5
            int r3 = r3 / 255
            r4.setAlpha(r3)
            goto L_0x006f
        L_0x006c:
            r13.f2979l = r7
        L_0x006e:
            r0 = r3
        L_0x006f:
            if (r14 == 0) goto L_0x007b
            if (r0 == 0) goto L_0x007b
            java.lang.Runnable r14 = r13.f2977j
            r3 = 16
            long r1 = r1 + r3
            r13.scheduleSelf(r14, r1)
        L_0x007b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.p036v7.p041d.p042a.DrawableContainer.m23156a(boolean):void");
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable getCurrent() {
        return this.f2970c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m23159a(Resources resources) {
        this.f2968a.m23151a(resources);
    }

    @Override // android.graphics.drawable.Drawable
    public void applyTheme(Resources.Theme theme) {
        this.f2968a.m23152a(theme);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        return this.f2968a.canApplyTheme();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (!this.f2968a.m23130n()) {
            return null;
        }
        this.f2968a.f2997f = getChangingConfigurations();
        return this.f2968a;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.f2976i && super.mutate() == this) {
            AbstractC0587b c = mo23117c();
            c.mo23116a();
            mo23121a(c);
            this.f2976i = true;
        }
        return this;
    }

    /* renamed from: c */
    AbstractC0587b mo23117c() {
        return this.f2968a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DrawableContainer.java */
    /* renamed from: android.support.v7.d.a.b$b */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0587b extends Drawable.ConstantState {

        /* renamed from: A */
        boolean f2983A;

        /* renamed from: B */
        int f2984B;

        /* renamed from: C */
        int f2985C;

        /* renamed from: D */
        int f2986D;

        /* renamed from: E */
        boolean f2987E;

        /* renamed from: F */
        ColorFilter f2988F;

        /* renamed from: G */
        boolean f2989G;

        /* renamed from: H */
        ColorStateList f2990H;

        /* renamed from: I */
        PorterDuff.Mode f2991I;

        /* renamed from: J */
        boolean f2992J;

        /* renamed from: K */
        boolean f2993K;

        /* renamed from: c */
        final DrawableContainer f2994c;

        /* renamed from: d */
        Resources f2995d;

        /* renamed from: e */
        int f2996e;

        /* renamed from: f */
        int f2997f;

        /* renamed from: g */
        int f2998g;

        /* renamed from: h */
        SparseArray<Drawable.ConstantState> f2999h;

        /* renamed from: i */
        Drawable[] f3000i;

        /* renamed from: j */
        int f3001j;

        /* renamed from: k */
        boolean f3002k;

        /* renamed from: l */
        boolean f3003l;

        /* renamed from: m */
        Rect f3004m;

        /* renamed from: n */
        boolean f3005n;

        /* renamed from: o */
        boolean f3006o;

        /* renamed from: p */
        int f3007p;

        /* renamed from: q */
        int f3008q;

        /* renamed from: r */
        int f3009r;

        /* renamed from: s */
        int f3010s;

        /* renamed from: t */
        boolean f3011t;

        /* renamed from: u */
        int f3012u;

        /* renamed from: v */
        boolean f3013v;

        /* renamed from: w */
        boolean f3014w;

        /* renamed from: x */
        boolean f3015x;

        /* renamed from: y */
        boolean f3016y;

        /* renamed from: z */
        boolean f3017z;

        /* JADX INFO: Access modifiers changed from: package-private */
        public AbstractC0587b(AbstractC0587b bVar, DrawableContainer bVar2, Resources resources) {
            Resources resources2;
            this.f2996e = 160;
            this.f3002k = false;
            this.f3005n = false;
            this.f3017z = true;
            this.f2985C = 0;
            this.f2986D = 0;
            this.f2994c = bVar2;
            if (resources != null) {
                resources2 = resources;
            } else {
                resources2 = bVar != null ? bVar.f2995d : null;
            }
            this.f2995d = resources2;
            this.f2996e = DrawableContainer.m23158a(resources, bVar != null ? bVar.f2996e : 0);
            if (bVar != null) {
                this.f2997f = bVar.f2997f;
                this.f2998g = bVar.f2998g;
                this.f3015x = true;
                this.f3016y = true;
                this.f3002k = bVar.f3002k;
                this.f3005n = bVar.f3005n;
                this.f3017z = bVar.f3017z;
                this.f2983A = bVar.f2983A;
                this.f2984B = bVar.f2984B;
                this.f2985C = bVar.f2985C;
                this.f2986D = bVar.f2986D;
                this.f2987E = bVar.f2987E;
                this.f2988F = bVar.f2988F;
                this.f2989G = bVar.f2989G;
                this.f2990H = bVar.f2990H;
                this.f2991I = bVar.f2991I;
                this.f2992J = bVar.f2992J;
                this.f2993K = bVar.f2993K;
                if (bVar.f2996e == this.f2996e) {
                    if (bVar.f3003l) {
                        this.f3004m = new Rect(bVar.f3004m);
                        this.f3003l = true;
                    }
                    if (bVar.f3006o) {
                        this.f3007p = bVar.f3007p;
                        this.f3008q = bVar.f3008q;
                        this.f3009r = bVar.f3009r;
                        this.f3010s = bVar.f3010s;
                        this.f3006o = true;
                    }
                }
                if (bVar.f3011t) {
                    this.f3012u = bVar.f3012u;
                    this.f3011t = true;
                }
                if (bVar.f3013v) {
                    this.f3014w = bVar.f3014w;
                    this.f3013v = true;
                }
                Drawable[] drawableArr = bVar.f3000i;
                this.f3000i = new Drawable[drawableArr.length];
                this.f3001j = bVar.f3001j;
                SparseArray<Drawable.ConstantState> sparseArray = bVar.f2999h;
                if (sparseArray != null) {
                    this.f2999h = sparseArray.clone();
                } else {
                    this.f2999h = new SparseArray<>(this.f3001j);
                }
                int i = this.f3001j;
                for (int i2 = 0; i2 < i; i2++) {
                    if (drawableArr[i2] != null) {
                        Drawable.ConstantState constantState = drawableArr[i2].getConstantState();
                        if (constantState != null) {
                            this.f2999h.put(i2, constantState);
                        } else {
                            this.f3000i[i2] = drawableArr[i2];
                        }
                    }
                }
                return;
            }
            this.f3000i = new Drawable[10];
            this.f3001j = 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f2997f | this.f2998g;
        }

        /* renamed from: a */
        public final int m23150a(Drawable drawable) {
            int i = this.f3001j;
            if (i >= this.f3000i.length) {
                mo23113e(i, i + 10);
            }
            drawable.mutate();
            drawable.setVisible(false, true);
            drawable.setCallback(this.f2994c);
            this.f3000i[i] = drawable;
            this.f3001j++;
            this.f2998g = drawable.getChangingConfigurations() | this.f2998g;
            m23148b();
            this.f3004m = null;
            this.f3003l = false;
            this.f3006o = false;
            this.f3015x = false;
            return i;
        }

        /* renamed from: b */
        void m23148b() {
            this.f3011t = false;
            this.f3013v = false;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: c */
        public final int m23144c() {
            return this.f3000i.length;
        }

        /* renamed from: o */
        private void m23129o() {
            SparseArray<Drawable.ConstantState> sparseArray = this.f2999h;
            if (sparseArray != null) {
                int size = sparseArray.size();
                for (int i = 0; i < size; i++) {
                    this.f3000i[this.f2999h.keyAt(i)] = m23146b(this.f2999h.valueAt(i).newDrawable(this.f2995d));
                }
                this.f2999h = null;
            }
        }

        /* renamed from: b */
        private Drawable m23146b(Drawable drawable) {
            if (Build.VERSION.SDK_INT >= 23) {
                drawable.setLayoutDirection(this.f2984B);
            }
            Drawable mutate = drawable.mutate();
            mutate.setCallback(this.f2994c);
            return mutate;
        }

        /* renamed from: d */
        public final int m23142d() {
            return this.f3001j;
        }

        /* renamed from: b */
        public final Drawable m23147b(int i) {
            int indexOfKey;
            Drawable drawable = this.f3000i[i];
            if (drawable != null) {
                return drawable;
            }
            SparseArray<Drawable.ConstantState> sparseArray = this.f2999h;
            if (sparseArray == null || (indexOfKey = sparseArray.indexOfKey(i)) < 0) {
                return null;
            }
            Drawable b = m23146b(this.f2999h.valueAt(indexOfKey).newDrawable(this.f2995d));
            this.f3000i[i] = b;
            this.f2999h.removeAt(indexOfKey);
            if (this.f2999h.size() == 0) {
                this.f2999h = null;
            }
            return b;
        }

        /* renamed from: d */
        final boolean m23140d(int i, int i2) {
            int i3 = this.f3001j;
            Drawable[] drawableArr = this.f3000i;
            boolean z = false;
            for (int i4 = 0; i4 < i3; i4++) {
                if (drawableArr[i4] != null) {
                    z = Build.VERSION.SDK_INT >= 23 ? drawableArr[i4].setLayoutDirection(i) : false;
                    if (i4 == i2) {
                    }
                }
            }
            this.f2984B = i;
            return z;
        }

        /* renamed from: a */
        final void m23151a(Resources resources) {
            if (resources != null) {
                this.f2995d = resources;
                int a = DrawableContainer.m23158a(resources, this.f2996e);
                int i = this.f2996e;
                this.f2996e = a;
                if (i != a) {
                    this.f3006o = false;
                    this.f3003l = false;
                }
            }
        }

        /* renamed from: a */
        final void m23152a(Resources.Theme theme) {
            if (theme != null) {
                m23129o();
                int i = this.f3001j;
                Drawable[] drawableArr = this.f3000i;
                for (int i2 = 0; i2 < i; i2++) {
                    if (drawableArr[i2] != null && drawableArr[i2].canApplyTheme()) {
                        drawableArr[i2].applyTheme(theme);
                        this.f2998g |= drawableArr[i2].getChangingConfigurations();
                    }
                }
                m23151a(theme.getResources());
            }
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            int i = this.f3001j;
            Drawable[] drawableArr = this.f3000i;
            for (int i2 = 0; i2 < i; i2++) {
                Drawable drawable = drawableArr[i2];
                if (drawable == null) {
                    Drawable.ConstantState constantState = this.f2999h.get(i2);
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
        void mo23116a() {
            int i = this.f3001j;
            Drawable[] drawableArr = this.f3000i;
            for (int i2 = 0; i2 < i; i2++) {
                if (drawableArr[i2] != null) {
                    drawableArr[i2].mutate();
                }
            }
            this.f2983A = true;
        }

        /* renamed from: a */
        public final void m23149a(boolean z) {
            this.f3002k = z;
        }

        /* renamed from: e */
        public final Rect m23139e() {
            if (this.f3002k) {
                return null;
            }
            if (this.f3004m != null || this.f3003l) {
                return this.f3004m;
            }
            m23129o();
            Rect rect = new Rect();
            int i = this.f3001j;
            Drawable[] drawableArr = this.f3000i;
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
            this.f3003l = true;
            this.f3004m = rect2;
            return rect2;
        }

        /* renamed from: b */
        public final void m23145b(boolean z) {
            this.f3005n = z;
        }

        /* renamed from: f */
        public final boolean m23138f() {
            return this.f3005n;
        }

        /* renamed from: g */
        public final int m23137g() {
            if (!this.f3006o) {
                m23133k();
            }
            return this.f3007p;
        }

        /* renamed from: h */
        public final int m23136h() {
            if (!this.f3006o) {
                m23133k();
            }
            return this.f3008q;
        }

        /* renamed from: i */
        public final int m23135i() {
            if (!this.f3006o) {
                m23133k();
            }
            return this.f3009r;
        }

        /* renamed from: j */
        public final int m23134j() {
            if (!this.f3006o) {
                m23133k();
            }
            return this.f3010s;
        }

        /* renamed from: k */
        protected void m23133k() {
            this.f3006o = true;
            m23129o();
            int i = this.f3001j;
            Drawable[] drawableArr = this.f3000i;
            this.f3008q = -1;
            this.f3007p = -1;
            this.f3010s = 0;
            this.f3009r = 0;
            for (int i2 = 0; i2 < i; i2++) {
                Drawable drawable = drawableArr[i2];
                int intrinsicWidth = drawable.getIntrinsicWidth();
                if (intrinsicWidth > this.f3007p) {
                    this.f3007p = intrinsicWidth;
                }
                int intrinsicHeight = drawable.getIntrinsicHeight();
                if (intrinsicHeight > this.f3008q) {
                    this.f3008q = intrinsicHeight;
                }
                int minimumWidth = drawable.getMinimumWidth();
                if (minimumWidth > this.f3009r) {
                    this.f3009r = minimumWidth;
                }
                int minimumHeight = drawable.getMinimumHeight();
                if (minimumHeight > this.f3010s) {
                    this.f3010s = minimumHeight;
                }
            }
        }

        /* renamed from: c */
        public final void m23143c(int i) {
            this.f2985C = i;
        }

        /* renamed from: d */
        public final void m23141d(int i) {
            this.f2986D = i;
        }

        /* renamed from: l */
        public final int m23132l() {
            if (this.f3011t) {
                return this.f3012u;
            }
            m23129o();
            int i = this.f3001j;
            Drawable[] drawableArr = this.f3000i;
            int opacity = i > 0 ? drawableArr[0].getOpacity() : -2;
            for (int i2 = 1; i2 < i; i2++) {
                opacity = Drawable.resolveOpacity(opacity, drawableArr[i2].getOpacity());
            }
            this.f3012u = opacity;
            this.f3011t = true;
            return opacity;
        }

        /* renamed from: m */
        public final boolean m23131m() {
            if (this.f3013v) {
                return this.f3014w;
            }
            m23129o();
            int i = this.f3001j;
            Drawable[] drawableArr = this.f3000i;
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
            this.f3014w = z;
            this.f3013v = true;
            return z;
        }

        /* renamed from: e */
        public void mo23113e(int i, int i2) {
            Drawable[] drawableArr = new Drawable[i2];
            System.arraycopy(this.f3000i, 0, drawableArr, 0, i);
            this.f3000i = drawableArr;
        }

        /* renamed from: n */
        public synchronized boolean m23130n() {
            if (this.f3015x) {
                return this.f3016y;
            }
            m23129o();
            this.f3015x = true;
            int i = this.f3001j;
            Drawable[] drawableArr = this.f3000i;
            for (int i2 = 0; i2 < i; i2++) {
                if (drawableArr[i2].getConstantState() == null) {
                    this.f3016y = false;
                    return false;
                }
            }
            this.f3016y = true;
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo23121a(AbstractC0587b bVar) {
        this.f2968a = bVar;
        int i = this.f2974g;
        if (i >= 0) {
            this.f2970c = bVar.m23147b(i);
            Drawable drawable = this.f2970c;
            if (drawable != null) {
                m23157a(drawable);
            }
        }
        this.f2975h = -1;
        this.f2971d = null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DrawableContainer.java */
    /* renamed from: android.support.v7.d.a.b$a */
    /* loaded from: classes.dex */
    public static class C0586a implements Drawable.Callback {

        /* renamed from: a */
        private Drawable.Callback f2982a;

        @Override // android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(Drawable drawable) {
        }

        C0586a() {
        }

        /* renamed from: a */
        public C0586a m23153a(Drawable.Callback callback) {
            this.f2982a = callback;
            return this;
        }

        /* renamed from: a */
        public Drawable.Callback m23154a() {
            Drawable.Callback callback = this.f2982a;
            this.f2982a = null;
            return callback;
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
            Drawable.Callback callback = this.f2982a;
            if (callback != null) {
                callback.scheduleDrawable(drawable, runnable, j);
            }
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
            Drawable.Callback callback = this.f2982a;
            if (callback != null) {
                callback.unscheduleDrawable(drawable, runnable);
            }
        }
    }

    /* renamed from: a */
    static int m23158a(Resources resources, int i) {
        if (resources != null) {
            i = resources.getDisplayMetrics().densityDpi;
        }
        if (i == 0) {
            return 160;
        }
        return i;
    }
}

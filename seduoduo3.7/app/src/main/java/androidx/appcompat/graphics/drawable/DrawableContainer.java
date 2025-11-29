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
import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.graphics.drawable.DrawableCompat;
import com.tencent.smtt.sdk.TbsListener;

/* loaded from: classes.dex */
public class DrawableContainer extends Drawable implements Drawable.Callback {

    /* renamed from: a */
    public DrawableContainerState f430a;

    /* renamed from: b */
    public Rect f431b;

    /* renamed from: c */
    public Drawable f432c;

    /* renamed from: d */
    public Drawable f433d;

    /* renamed from: f */
    public boolean f435f;

    /* renamed from: h */
    public boolean f437h;

    /* renamed from: i */
    public Runnable f438i;

    /* renamed from: j */
    public long f439j;

    /* renamed from: k */
    public long f440k;

    /* renamed from: l */
    public BlockInvalidateCallback f441l;

    /* renamed from: e */
    public int f434e = 255;

    /* renamed from: g */
    public int f436g = -1;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class Api21Impl {
        /* renamed from: a */
        public static boolean m42442a(Drawable.ConstantState constantState) {
            return constantState.canApplyTheme();
        }

        /* renamed from: a */
        public static Resources m42443a(Resources.Theme theme) {
            return theme.getResources();
        }

        /* renamed from: a */
        public static void m42441a(Drawable drawable, Outline outline) {
            drawable.getOutline(outline);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class BlockInvalidateCallback implements Drawable.Callback {

        /* renamed from: a */
        public Drawable.Callback f442a;

        /* renamed from: a */
        public BlockInvalidateCallback m42439a(Drawable.Callback callback) {
            this.f442a = callback;
            return this;
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(@NonNull Drawable drawable) {
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void scheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable, long j) {
            Drawable.Callback callback = this.f442a;
            if (callback != null) {
                callback.scheduleDrawable(drawable, runnable, j);
            }
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void unscheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable) {
            Drawable.Callback callback = this.f442a;
            if (callback != null) {
                callback.unscheduleDrawable(drawable, runnable);
            }
        }

        /* renamed from: a */
        public Drawable.Callback m42440a() {
            Drawable.Callback callback = this.f442a;
            this.f442a = null;
            return callback;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0073  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m42450a(int r10) {
        /*
            r9 = this;
            int r0 = r9.f436g
            r1 = 0
            if (r10 != r0) goto L6
            return r1
        L6:
            long r2 = android.os.SystemClock.uptimeMillis()
            androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState r0 = r9.f430a
            int r0 = r0.f444B
            r4 = 0
            r5 = 0
            if (r0 <= 0) goto L2e
            android.graphics.drawable.Drawable r0 = r9.f433d
            if (r0 == 0) goto L1a
            r0.setVisible(r1, r1)
        L1a:
            android.graphics.drawable.Drawable r0 = r9.f432c
            if (r0 == 0) goto L29
            r9.f433d = r0
            androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState r0 = r9.f430a
            int r0 = r0.f444B
            long r0 = (long) r0
            long r0 = r0 + r2
            r9.f440k = r0
            goto L35
        L29:
            r9.f433d = r4
            r9.f440k = r5
            goto L35
        L2e:
            android.graphics.drawable.Drawable r0 = r9.f432c
            if (r0 == 0) goto L35
            r0.setVisible(r1, r1)
        L35:
            if (r10 < 0) goto L55
            androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState r0 = r9.f430a
            int r1 = r0.f459h
            if (r10 >= r1) goto L55
            android.graphics.drawable.Drawable r0 = r0.m42437a(r10)
            r9.f432c = r0
            r9.f436g = r10
            if (r0 == 0) goto L5a
            androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState r10 = r9.f430a
            int r10 = r10.f443A
            if (r10 <= 0) goto L51
            long r7 = (long) r10
            long r2 = r2 + r7
            r9.f439j = r2
        L51:
            r9.m42447a(r0)
            goto L5a
        L55:
            r9.f432c = r4
            r10 = -1
            r9.f436g = r10
        L5a:
            long r0 = r9.f439j
            r10 = 1
            int r2 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r2 != 0) goto L67
            long r0 = r9.f440k
            int r2 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r2 == 0) goto L79
        L67:
            java.lang.Runnable r0 = r9.f438i
            if (r0 != 0) goto L73
            androidx.appcompat.graphics.drawable.DrawableContainer$1 r0 = new androidx.appcompat.graphics.drawable.DrawableContainer$1
            r0.<init>()
            r9.f438i = r0
            goto L76
        L73:
            r9.unscheduleSelf(r0)
        L76:
            r9.m42446a(r10)
        L79:
            r9.invalidateSelf()
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.graphics.drawable.DrawableContainer.m42450a(int):boolean");
    }

    @Override // android.graphics.drawable.Drawable
    public void applyTheme(@NonNull Resources.Theme theme) {
        this.f430a.m42436a(theme);
    }

    /* renamed from: b */
    public int m42445b() {
        return this.f436g;
    }

    /* renamed from: c */
    public final boolean m42444c() {
        return isAutoMirrored() && DrawableCompat.m39957e(this) == 1;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        return this.f430a.canApplyTheme();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        Drawable drawable = this.f432c;
        if (drawable != null) {
            drawable.draw(canvas);
        }
        Drawable drawable2 = this.f433d;
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f434e;
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        return super.getChangingConfigurations() | this.f430a.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (!this.f430a.m42438a()) {
            return null;
        }
        this.f430a.f455d = getChangingConfigurations();
        return this.f430a;
    }

    @Override // android.graphics.drawable.Drawable
    @NonNull
    public Drawable getCurrent() {
        return this.f432c;
    }

    @Override // android.graphics.drawable.Drawable
    public void getHotspotBounds(@NonNull Rect rect) {
        Rect rect2 = this.f431b;
        if (rect2 != null) {
            rect.set(rect2);
        } else {
            super.getHotspotBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        if (this.f430a.m42416m()) {
            return this.f430a.m42423f();
        }
        Drawable drawable = this.f432c;
        if (drawable != null) {
            return drawable.getIntrinsicHeight();
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        if (this.f430a.m42416m()) {
            return this.f430a.m42419j();
        }
        Drawable drawable = this.f432c;
        if (drawable != null) {
            return drawable.getIntrinsicWidth();
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        if (this.f430a.m42416m()) {
            return this.f430a.m42422g();
        }
        Drawable drawable = this.f432c;
        if (drawable != null) {
            return drawable.getMinimumHeight();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        if (this.f430a.m42416m()) {
            return this.f430a.m42421h();
        }
        Drawable drawable = this.f432c;
        if (drawable != null) {
            return drawable.getMinimumWidth();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f432c;
        if (drawable == null || !drawable.isVisible()) {
            return -2;
        }
        return this.f430a.m42418k();
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(@NonNull Outline outline) {
        Drawable drawable = this.f432c;
        if (drawable != null) {
            Api21Impl.m42441a(drawable, outline);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(@NonNull Rect rect) {
        boolean z;
        Rect i = this.f430a.m42420i();
        if (i != null) {
            rect.set(i);
            z = (i.right | ((i.left | i.top) | i.bottom)) != 0;
        } else {
            Drawable drawable = this.f432c;
            if (drawable != null) {
                z = drawable.getPadding(rect);
            } else {
                z = super.getPadding(rect);
            }
        }
        if (m42444c()) {
            int i2 = rect.left;
            rect.left = rect.right;
            rect.right = i2;
        }
        return z;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(@NonNull Drawable drawable) {
        DrawableContainerState drawableContainerState = this.f430a;
        if (drawableContainerState != null) {
            drawableContainerState.m42417l();
        }
        if (drawable == this.f432c && getCallback() != null) {
            getCallback().invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        return this.f430a.f445C;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return this.f430a.m42415n();
    }

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        boolean z;
        Drawable drawable = this.f433d;
        if (drawable != null) {
            drawable.jumpToCurrentState();
            this.f433d = null;
            z = true;
        } else {
            z = false;
        }
        Drawable drawable2 = this.f432c;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
            if (this.f435f) {
                this.f432c.setAlpha(this.f434e);
            }
        }
        if (this.f440k != 0) {
            this.f440k = 0L;
            z = true;
        }
        if (this.f439j != 0) {
            this.f439j = 0L;
            z = true;
        }
        if (z) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.f437h && super.mutate() == this) {
            DrawableContainerState a = mo42409a();
            a.mo42403o();
            mo42407a(a);
            this.f437h = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        Drawable drawable = this.f433d;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
        Drawable drawable2 = this.f432c;
        if (drawable2 != null) {
            drawable2.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i) {
        return this.f430a.m42430b(i, m42445b());
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLevelChange(int i) {
        Drawable drawable = this.f433d;
        if (drawable != null) {
            return drawable.setLevel(i);
        }
        Drawable drawable2 = this.f432c;
        if (drawable2 != null) {
            return drawable2.setLevel(i);
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        Drawable drawable = this.f433d;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        Drawable drawable2 = this.f432c;
        if (drawable2 != null) {
            return drawable2.setState(iArr);
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable, long j) {
        if (drawable == this.f432c && getCallback() != null) {
            getCallback().scheduleDrawable(this, runnable, j);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (!this.f435f || this.f434e != i) {
            this.f435f = true;
            this.f434e = i;
            Drawable drawable = this.f432c;
            if (drawable == null) {
                return;
            }
            if (this.f439j == 0) {
                drawable.setAlpha(i);
            } else {
                m42446a(false);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z) {
        DrawableContainerState drawableContainerState = this.f430a;
        if (drawableContainerState.f445C != z) {
            drawableContainerState.f445C = z;
            Drawable drawable = this.f432c;
            if (drawable != null) {
                DrawableCompat.m39962a(drawable, drawableContainerState.f445C);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        DrawableContainerState drawableContainerState = this.f430a;
        drawableContainerState.f447E = true;
        if (drawableContainerState.f446D != colorFilter) {
            drawableContainerState.f446D = colorFilter;
            Drawable drawable = this.f432c;
            if (drawable != null) {
                drawable.setColorFilter(colorFilter);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z) {
        DrawableContainerState drawableContainerState = this.f430a;
        if (drawableContainerState.f475x != z) {
            drawableContainerState.f475x = z;
            Drawable drawable = this.f432c;
            if (drawable != null) {
                drawable.setDither(drawableContainerState.f475x);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspot(float f, float f2) {
        Drawable drawable = this.f432c;
        if (drawable != null) {
            DrawableCompat.m39969a(drawable, f, f2);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspotBounds(int i, int i2, int i3, int i4) {
        Rect rect = this.f431b;
        if (rect == null) {
            this.f431b = new Rect(i, i2, i3, i4);
        } else {
            rect.set(i, i2, i3, i4);
        }
        Drawable drawable = this.f432c;
        if (drawable != null) {
            DrawableCompat.m39967a(drawable, i, i2, i3, i4);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        DrawableContainerState drawableContainerState = this.f430a;
        drawableContainerState.f450H = true;
        if (drawableContainerState.f448F != colorStateList) {
            drawableContainerState.f448F = colorStateList;
            DrawableCompat.m39966a(this.f432c, colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(@NonNull PorterDuff.Mode mode) {
        DrawableContainerState drawableContainerState = this.f430a;
        drawableContainerState.f451I = true;
        if (drawableContainerState.f449G != mode) {
            drawableContainerState.f449G = mode;
            DrawableCompat.m39963a(this.f432c, mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        Drawable drawable = this.f433d;
        if (drawable != null) {
            drawable.setVisible(z, z2);
        }
        Drawable drawable2 = this.f432c;
        if (drawable2 != null) {
            drawable2.setVisible(z, z2);
        }
        return visible;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable) {
        if (drawable == this.f432c && getCallback() != null) {
            getCallback().unscheduleDrawable(this, runnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static abstract class DrawableContainerState extends Drawable.ConstantState {

        /* renamed from: A */
        public int f443A;

        /* renamed from: B */
        public int f444B;

        /* renamed from: C */
        public boolean f445C;

        /* renamed from: D */
        public ColorFilter f446D;

        /* renamed from: E */
        public boolean f447E;

        /* renamed from: F */
        public ColorStateList f448F;

        /* renamed from: G */
        public PorterDuff.Mode f449G;

        /* renamed from: H */
        public boolean f450H;

        /* renamed from: I */
        public boolean f451I;

        /* renamed from: a */
        public final DrawableContainer f452a;

        /* renamed from: b */
        public Resources f453b;

        /* renamed from: c */
        public int f454c;

        /* renamed from: d */
        public int f455d;

        /* renamed from: e */
        public int f456e;

        /* renamed from: f */
        public SparseArray<Drawable.ConstantState> f457f;

        /* renamed from: g */
        public Drawable[] f458g;

        /* renamed from: h */
        public int f459h;

        /* renamed from: i */
        public boolean f460i;

        /* renamed from: j */
        public boolean f461j;

        /* renamed from: k */
        public Rect f462k;

        /* renamed from: l */
        public boolean f463l;

        /* renamed from: m */
        public boolean f464m;

        /* renamed from: n */
        public int f465n;

        /* renamed from: o */
        public int f466o;

        /* renamed from: p */
        public int f467p;

        /* renamed from: q */
        public int f468q;

        /* renamed from: r */
        public boolean f469r;

        /* renamed from: s */
        public int f470s;

        /* renamed from: t */
        public boolean f471t;

        /* renamed from: u */
        public boolean f472u;

        /* renamed from: v */
        public boolean f473v;

        /* renamed from: w */
        public boolean f474w;

        /* renamed from: x */
        public boolean f475x;

        /* renamed from: y */
        public boolean f476y;

        /* renamed from: z */
        public int f477z;

        public DrawableContainerState(DrawableContainerState drawableContainerState, DrawableContainer drawableContainer, Resources resources) {
            Resources resources2;
            this.f460i = false;
            this.f463l = false;
            this.f475x = true;
            this.f443A = 0;
            this.f444B = 0;
            this.f452a = drawableContainer;
            Rect rect = null;
            if (resources != null) {
                resources2 = resources;
            } else {
                resources2 = drawableContainerState != null ? drawableContainerState.f453b : null;
            }
            this.f453b = resources2;
            this.f454c = DrawableContainer.m42448a(resources, drawableContainerState != null ? drawableContainerState.f454c : 0);
            if (drawableContainerState != null) {
                this.f455d = drawableContainerState.f455d;
                this.f456e = drawableContainerState.f456e;
                this.f473v = true;
                this.f474w = true;
                this.f460i = drawableContainerState.f460i;
                this.f463l = drawableContainerState.f463l;
                this.f475x = drawableContainerState.f475x;
                this.f476y = drawableContainerState.f476y;
                this.f477z = drawableContainerState.f477z;
                this.f443A = drawableContainerState.f443A;
                this.f444B = drawableContainerState.f444B;
                this.f445C = drawableContainerState.f445C;
                this.f446D = drawableContainerState.f446D;
                this.f447E = drawableContainerState.f447E;
                this.f448F = drawableContainerState.f448F;
                this.f449G = drawableContainerState.f449G;
                this.f450H = drawableContainerState.f450H;
                this.f451I = drawableContainerState.f451I;
                if (drawableContainerState.f454c == this.f454c) {
                    if (drawableContainerState.f461j) {
                        Rect rect2 = drawableContainerState.f462k;
                        this.f462k = rect2 != null ? new Rect(rect2) : rect;
                        this.f461j = true;
                    }
                    if (drawableContainerState.f464m) {
                        this.f465n = drawableContainerState.f465n;
                        this.f466o = drawableContainerState.f466o;
                        this.f467p = drawableContainerState.f467p;
                        this.f468q = drawableContainerState.f468q;
                        this.f464m = true;
                    }
                }
                if (drawableContainerState.f469r) {
                    this.f470s = drawableContainerState.f470s;
                    this.f469r = true;
                }
                if (drawableContainerState.f471t) {
                    this.f472u = drawableContainerState.f472u;
                    this.f471t = true;
                }
                Drawable[] drawableArr = drawableContainerState.f458g;
                this.f458g = new Drawable[drawableArr.length];
                this.f459h = drawableContainerState.f459h;
                SparseArray<Drawable.ConstantState> sparseArray = drawableContainerState.f457f;
                if (sparseArray != null) {
                    this.f457f = sparseArray.clone();
                } else {
                    this.f457f = new SparseArray<>(this.f459h);
                }
                int i = this.f459h;
                for (int i2 = 0; i2 < i; i2++) {
                    if (drawableArr[i2] != null) {
                        Drawable.ConstantState constantState = drawableArr[i2].getConstantState();
                        if (constantState != null) {
                            this.f457f.put(i2, constantState);
                        } else {
                            this.f458g[i2] = drawableArr[i2];
                        }
                    }
                }
                return;
            }
            this.f458g = new Drawable[10];
            this.f459h = 0;
        }

        /* renamed from: a */
        public final int m42434a(Drawable drawable) {
            int i = this.f459h;
            if (i >= this.f458g.length) {
                mo42406a(i, i + 10);
            }
            drawable.mutate();
            drawable.setVisible(false, true);
            drawable.setCallback(this.f452a);
            this.f458g[i] = drawable;
            this.f459h++;
            this.f456e = drawable.getChangingConfigurations() | this.f456e;
            m42417l();
            this.f462k = null;
            this.f461j = false;
            this.f464m = false;
            this.f473v = false;
            return i;
        }

        /* renamed from: b */
        public final Drawable m42429b(Drawable drawable) {
            if (Build.VERSION.SDK_INT >= 23) {
                DrawableCompat.m39968a(drawable, this.f477z);
            }
            Drawable mutate = drawable.mutate();
            mutate.setCallback(this.f452a);
            return mutate;
        }

        /* renamed from: c */
        public final void m42427c() {
            SparseArray<Drawable.ConstantState> sparseArray = this.f457f;
            if (sparseArray != null) {
                int size = sparseArray.size();
                for (int i = 0; i < size; i++) {
                    this.f458g[this.f457f.keyAt(i)] = m42429b(this.f457f.valueAt(i).newDrawable(this.f453b));
                }
                this.f457f = null;
            }
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            int i = this.f459h;
            Drawable[] drawableArr = this.f458g;
            for (int i2 = 0; i2 < i; i2++) {
                Drawable drawable = drawableArr[i2];
                if (drawable == null) {
                    Drawable.ConstantState constantState = this.f457f.get(i2);
                    if (constantState != null && Api21Impl.m42442a(constantState)) {
                        return true;
                    }
                } else if (DrawableCompat.m39970a(drawable)) {
                    return true;
                }
            }
            return false;
        }

        /* renamed from: d */
        public final int m42425d() {
            return this.f458g.length;
        }

        /* renamed from: e */
        public final int m42424e() {
            return this.f459h;
        }

        /* renamed from: f */
        public final int m42423f() {
            if (!this.f464m) {
                m42432b();
            }
            return this.f466o;
        }

        /* renamed from: g */
        public final int m42422g() {
            if (!this.f464m) {
                m42432b();
            }
            return this.f468q;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f455d | this.f456e;
        }

        /* renamed from: h */
        public final int m42421h() {
            if (!this.f464m) {
                m42432b();
            }
            return this.f467p;
        }

        /* renamed from: i */
        public final Rect m42420i() {
            if (this.f460i) {
                return null;
            }
            if (this.f462k != null || this.f461j) {
                return this.f462k;
            }
            m42427c();
            Rect rect = new Rect();
            int i = this.f459h;
            Drawable[] drawableArr = this.f458g;
            Rect rect2 = null;
            for (int i2 = 0; i2 < i; i2++) {
                if (drawableArr[i2].getPadding(rect)) {
                    if (rect2 == null) {
                        rect2 = new Rect(0, 0, 0, 0);
                    }
                    int i3 = rect.left;
                    if (i3 > rect2.left) {
                        rect2.left = i3;
                    }
                    int i4 = rect.top;
                    if (i4 > rect2.top) {
                        rect2.top = i4;
                    }
                    int i5 = rect.right;
                    if (i5 > rect2.right) {
                        rect2.right = i5;
                    }
                    int i6 = rect.bottom;
                    if (i6 > rect2.bottom) {
                        rect2.bottom = i6;
                    }
                }
            }
            this.f461j = true;
            this.f462k = rect2;
            return rect2;
        }

        /* renamed from: j */
        public final int m42419j() {
            if (!this.f464m) {
                m42432b();
            }
            return this.f465n;
        }

        /* renamed from: k */
        public final int m42418k() {
            if (this.f469r) {
                return this.f470s;
            }
            m42427c();
            int i = this.f459h;
            Drawable[] drawableArr = this.f458g;
            int opacity = i > 0 ? drawableArr[0].getOpacity() : -2;
            for (int i2 = 1; i2 < i; i2++) {
                opacity = Drawable.resolveOpacity(opacity, drawableArr[i2].getOpacity());
            }
            this.f470s = opacity;
            this.f469r = true;
            return opacity;
        }

        /* renamed from: l */
        public void m42417l() {
            this.f469r = false;
            this.f471t = false;
        }

        /* renamed from: m */
        public final boolean m42416m() {
            return this.f463l;
        }

        /* renamed from: n */
        public final boolean m42415n() {
            if (this.f471t) {
                return this.f472u;
            }
            m42427c();
            int i = this.f459h;
            Drawable[] drawableArr = this.f458g;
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
            this.f472u = z;
            this.f471t = true;
            return z;
        }

        /* renamed from: o */
        public void mo42403o() {
            int i = this.f459h;
            Drawable[] drawableArr = this.f458g;
            for (int i2 = 0; i2 < i; i2++) {
                if (drawableArr[i2] != null) {
                    drawableArr[i2].mutate();
                }
            }
            this.f476y = true;
        }

        /* renamed from: b */
        public final boolean m42430b(int i, int i2) {
            int i3 = this.f459h;
            Drawable[] drawableArr = this.f458g;
            boolean z = false;
            for (int i4 = 0; i4 < i3; i4++) {
                if (drawableArr[i4] != null) {
                    boolean a = Build.VERSION.SDK_INT >= 23 ? DrawableCompat.m39968a(drawableArr[i4], i) : false;
                    if (i4 == i2) {
                        z = a;
                    }
                }
            }
            this.f477z = i;
            return z;
        }

        /* renamed from: c */
        public final void m42426c(int i) {
            this.f444B = i;
        }

        /* renamed from: b */
        public final void m42428b(boolean z) {
            this.f460i = z;
        }

        /* renamed from: b */
        public void m42432b() {
            this.f464m = true;
            m42427c();
            int i = this.f459h;
            Drawable[] drawableArr = this.f458g;
            this.f466o = -1;
            this.f465n = -1;
            this.f468q = 0;
            this.f467p = 0;
            for (int i2 = 0; i2 < i; i2++) {
                Drawable drawable = drawableArr[i2];
                int intrinsicWidth = drawable.getIntrinsicWidth();
                if (intrinsicWidth > this.f465n) {
                    this.f465n = intrinsicWidth;
                }
                int intrinsicHeight = drawable.getIntrinsicHeight();
                if (intrinsicHeight > this.f466o) {
                    this.f466o = intrinsicHeight;
                }
                int minimumWidth = drawable.getMinimumWidth();
                if (minimumWidth > this.f467p) {
                    this.f467p = minimumWidth;
                }
                int minimumHeight = drawable.getMinimumHeight();
                if (minimumHeight > this.f468q) {
                    this.f468q = minimumHeight;
                }
            }
        }

        /* renamed from: a */
        public final Drawable m42437a(int i) {
            int indexOfKey;
            Drawable drawable = this.f458g[i];
            if (drawable != null) {
                return drawable;
            }
            SparseArray<Drawable.ConstantState> sparseArray = this.f457f;
            if (sparseArray == null || (indexOfKey = sparseArray.indexOfKey(i)) < 0) {
                return null;
            }
            Drawable b = m42429b(this.f457f.valueAt(indexOfKey).newDrawable(this.f453b));
            this.f458g[i] = b;
            this.f457f.removeAt(indexOfKey);
            if (this.f457f.size() == 0) {
                this.f457f = null;
            }
            return b;
        }

        /* renamed from: a */
        public final void m42435a(Resources resources) {
            if (resources != null) {
                this.f453b = resources;
                int a = DrawableContainer.m42448a(resources, this.f454c);
                int i = this.f454c;
                this.f454c = a;
                if (i != a) {
                    this.f464m = false;
                    this.f461j = false;
                }
            }
        }

        /* renamed from: b */
        public final void m42431b(int i) {
            this.f443A = i;
        }

        /* renamed from: a */
        public final void m42436a(Resources.Theme theme) {
            if (theme != null) {
                m42427c();
                int i = this.f459h;
                Drawable[] drawableArr = this.f458g;
                for (int i2 = 0; i2 < i; i2++) {
                    if (drawableArr[i2] != null && DrawableCompat.m39970a(drawableArr[i2])) {
                        DrawableCompat.m39965a(drawableArr[i2], theme);
                        this.f456e |= drawableArr[i2].getChangingConfigurations();
                    }
                }
                m42435a(Api21Impl.m42443a(theme));
            }
        }

        /* renamed from: a */
        public final void m42433a(boolean z) {
            this.f463l = z;
        }

        /* renamed from: a */
        public void mo42406a(int i, int i2) {
            Drawable[] drawableArr = new Drawable[i2];
            Drawable[] drawableArr2 = this.f458g;
            if (drawableArr2 != null) {
                System.arraycopy(drawableArr2, 0, drawableArr, 0, i);
            }
            this.f458g = drawableArr;
        }

        /* renamed from: a */
        public boolean m42438a() {
            if (this.f473v) {
                return this.f474w;
            }
            m42427c();
            this.f473v = true;
            int i = this.f459h;
            Drawable[] drawableArr = this.f458g;
            for (int i2 = 0; i2 < i; i2++) {
                if (drawableArr[i2].getConstantState() == null) {
                    this.f474w = false;
                    return false;
                }
            }
            this.f474w = true;
            return true;
        }
    }

    /* renamed from: a */
    public final void m42447a(Drawable drawable) {
        if (this.f441l == null) {
            this.f441l = new BlockInvalidateCallback();
        }
        drawable.setCallback(this.f441l.m42439a(drawable.getCallback()));
        try {
            if (this.f430a.f443A <= 0 && this.f435f) {
                drawable.setAlpha(this.f434e);
            }
            if (this.f430a.f447E) {
                drawable.setColorFilter(this.f430a.f446D);
            } else {
                if (this.f430a.f450H) {
                    DrawableCompat.m39966a(drawable, this.f430a.f448F);
                }
                if (this.f430a.f451I) {
                    DrawableCompat.m39963a(drawable, this.f430a.f449G);
                }
            }
            drawable.setVisible(isVisible(), true);
            drawable.setDither(this.f430a.f475x);
            drawable.setState(getState());
            drawable.setLevel(getLevel());
            drawable.setBounds(getBounds());
            if (Build.VERSION.SDK_INT >= 23) {
                DrawableCompat.m39968a(drawable, DrawableCompat.m39957e(this));
            }
            if (Build.VERSION.SDK_INT >= 19) {
                DrawableCompat.m39962a(drawable, this.f430a.f445C);
            }
            Rect rect = this.f431b;
            if (Build.VERSION.SDK_INT >= 21 && rect != null) {
                DrawableCompat.m39967a(drawable, rect.left, rect.top, rect.right, rect.bottom);
            }
        } finally {
            drawable.setCallback(this.f441l.m42440a());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m42446a(boolean r14) {
        /*
            r13 = this;
            r0 = 1
            r13.f435f = r0
            long r1 = android.os.SystemClock.uptimeMillis()
            android.graphics.drawable.Drawable r3 = r13.f432c
            r4 = 255(0xff, double:1.26E-321)
            r6 = 0
            r7 = 0
            if (r3 == 0) goto L38
            long r9 = r13.f439j
            int r11 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r11 == 0) goto L3a
            int r11 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            if (r11 > 0) goto L22
            int r9 = r13.f434e
            r3.setAlpha(r9)
            r13.f439j = r7
            goto L3a
        L22:
            long r9 = r9 - r1
            long r9 = r9 * r4
            int r10 = (int) r9
            androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState r9 = r13.f430a
            int r9 = r9.f443A
            int r10 = r10 / r9
            int r9 = 255 - r10
            int r10 = r13.f434e
            int r9 = r9 * r10
            int r9 = r9 / 255
            r3.setAlpha(r9)
            r3 = 1
            goto L3b
        L38:
            r13.f439j = r7
        L3a:
            r3 = 0
        L3b:
            android.graphics.drawable.Drawable r9 = r13.f433d
            if (r9 == 0) goto L65
            long r10 = r13.f440k
            int r12 = (r10 > r7 ? 1 : (r10 == r7 ? 0 : -1))
            if (r12 == 0) goto L67
            int r12 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r12 > 0) goto L52
            r9.setVisible(r6, r6)
            r0 = 0
            r13.f433d = r0
            r13.f440k = r7
            goto L67
        L52:
            long r10 = r10 - r1
            long r10 = r10 * r4
            int r3 = (int) r10
            androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState r4 = r13.f430a
            int r4 = r4.f444B
            int r3 = r3 / r4
            int r4 = r13.f434e
            int r3 = r3 * r4
            int r3 = r3 / 255
            r9.setAlpha(r3)
            goto L68
        L65:
            r13.f440k = r7
        L67:
            r0 = r3
        L68:
            if (r14 == 0) goto L74
            if (r0 == 0) goto L74
            java.lang.Runnable r14 = r13.f438i
            r3 = 16
            long r1 = r1 + r3
            r13.scheduleSelf(r14, r1)
        L74:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.graphics.drawable.DrawableContainer.m42446a(boolean):void");
    }

    /* renamed from: a */
    public final void m42449a(Resources resources) {
        this.f430a.m42435a(resources);
    }

    /* renamed from: a */
    public DrawableContainerState mo42409a() {
        return this.f430a;
    }

    /* renamed from: a */
    public void mo42407a(DrawableContainerState drawableContainerState) {
        this.f430a = drawableContainerState;
        int i = this.f436g;
        if (i >= 0) {
            this.f432c = drawableContainerState.m42437a(i);
            Drawable drawable = this.f432c;
            if (drawable != null) {
                m42447a(drawable);
            }
        }
        this.f433d = null;
    }

    /* renamed from: a */
    public static int m42448a(@Nullable Resources resources, int i) {
        if (resources != null) {
            i = resources.getDisplayMetrics().densityDpi;
        }
        return i == 0 ? TbsListener.ErrorCode.STARTDOWNLOAD_1 : i;
    }
}

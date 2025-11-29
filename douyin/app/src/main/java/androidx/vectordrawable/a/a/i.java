package androidx.vectordrawable.a.a;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.graphics.g;
import androidx.core.view.ViewCompat;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: VectorDrawableCompat.java */
/* loaded from: classes.dex */
public class i extends androidx.vectordrawable.a.a.h {
    private static final String A0 = "clip-path";
    private static final String B0 = "group";
    private static final String C0 = "path";
    private static final String D0 = "vector";
    private static final int E0 = 0;
    private static final int F0 = 1;
    private static final int G0 = 2;
    private static final int H0 = 0;
    private static final int I0 = 1;
    private static final int J0 = 2;
    private static final int K0 = 2048;
    private static final boolean L0 = false;
    static final String y0 = "VectorDrawableCompat";
    static final PorterDuff.Mode z0 = PorterDuff.Mode.SRC_IN;
    private h p0;
    private PorterDuffColorFilter q0;
    private ColorFilter r0;
    private boolean s0;
    private boolean t0;
    private Drawable.ConstantState u0;
    private final float[] v0;
    private final Matrix w0;
    private final Rect x0;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: VectorDrawableCompat.java */
    /* loaded from: classes.dex */
    public static class b extends f {
        b() {
        }

        public void a(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            if (androidx.core.content.res.g.a(xmlPullParser, "pathData")) {
                TypedArray a2 = androidx.core.content.res.g.a(resources, theme, attributeSet, androidx.vectordrawable.a.a.a.I);
                a(a2, xmlPullParser);
                a2.recycle();
            }
        }

        @Override // androidx.vectordrawable.a.a.i.f
        public boolean c() {
            return true;
        }

        b(b bVar) {
            super(bVar);
        }

        private void a(TypedArray typedArray, XmlPullParser xmlPullParser) {
            String string = typedArray.getString(0);
            if (string != null) {
                this.f2102b = string;
            }
            String string2 = typedArray.getString(1);
            if (string2 != null) {
                this.f2101a = androidx.core.graphics.g.a(string2);
            }
            this.f2103c = androidx.core.content.res.g.b(typedArray, xmlPullParser, "fillType", 2, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: VectorDrawableCompat.java */
    /* loaded from: classes.dex */
    public static abstract class e {
        private e() {
        }

        public boolean a() {
            return false;
        }

        public boolean a(int[] iArr) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: VectorDrawableCompat.java */
    /* loaded from: classes.dex */
    public static class h extends Drawable.ConstantState {

        /* renamed from: a  reason: collision with root package name */
        int f2109a;

        /* renamed from: b  reason: collision with root package name */
        g f2110b;

        /* renamed from: c  reason: collision with root package name */
        ColorStateList f2111c;

        /* renamed from: d  reason: collision with root package name */
        PorterDuff.Mode f2112d;
        boolean e;
        Bitmap f;
        int[] g;
        ColorStateList h;
        PorterDuff.Mode i;
        int j;
        boolean k;
        boolean l;
        Paint m;

        public h(h hVar) {
            this.f2111c = null;
            this.f2112d = i.z0;
            if (hVar != null) {
                this.f2109a = hVar.f2109a;
                this.f2110b = new g(hVar.f2110b);
                Paint paint = hVar.f2110b.e;
                if (paint != null) {
                    this.f2110b.e = new Paint(paint);
                }
                Paint paint2 = hVar.f2110b.f2108d;
                if (paint2 != null) {
                    this.f2110b.f2108d = new Paint(paint2);
                }
                this.f2111c = hVar.f2111c;
                this.f2112d = hVar.f2112d;
                this.e = hVar.e;
            }
        }

        public void a(Canvas canvas, ColorFilter colorFilter, Rect rect) {
            canvas.drawBitmap(this.f, (Rect) null, rect, a(colorFilter));
        }

        public boolean b() {
            return this.f2110b.getRootAlpha() < 255;
        }

        public void c(int i, int i2) {
            this.f.eraseColor(0);
            this.f2110b.a(new Canvas(this.f), i, i2, (ColorFilter) null);
        }

        public void d() {
            this.h = this.f2111c;
            this.i = this.f2112d;
            this.j = this.f2110b.getRootAlpha();
            this.k = this.e;
            this.l = false;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f2109a;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public Drawable newDrawable() {
            return new i(this);
        }

        public void b(int i, int i2) {
            if (this.f == null || !a(i, i2)) {
                this.f = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                this.l = true;
            }
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public Drawable newDrawable(Resources resources) {
            return new i(this);
        }

        public Paint a(ColorFilter colorFilter) {
            if (!b() && colorFilter == null) {
                return null;
            }
            if (this.m == null) {
                this.m = new Paint();
                this.m.setFilterBitmap(true);
            }
            this.m.setAlpha(this.f2110b.getRootAlpha());
            this.m.setColorFilter(colorFilter);
            return this.m;
        }

        public boolean c() {
            return this.f2110b.a();
        }

        public boolean a(int i, int i2) {
            return i == this.f.getWidth() && i2 == this.f.getHeight();
        }

        public boolean a() {
            return !this.l && this.h == this.f2111c && this.i == this.f2112d && this.k == this.e && this.j == this.f2110b.getRootAlpha();
        }

        public h() {
            this.f2111c = null;
            this.f2112d = i.z0;
            this.f2110b = new g();
        }

        public boolean a(int[] iArr) {
            boolean a2 = this.f2110b.a(iArr);
            this.l |= a2;
            return a2;
        }
    }

    i() {
        this.t0 = true;
        this.v0 = new float[9];
        this.w0 = new Matrix();
        this.x0 = new Rect();
        this.p0 = new h();
    }

    private boolean c() {
        return Build.VERSION.SDK_INT >= 17 && isAutoMirrored() && androidx.core.graphics.drawable.a.e(this) == 1;
    }

    public static i createFromXmlInner(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        i iVar = new i();
        iVar.inflate(resources, xmlPullParser, attributeSet, theme);
        return iVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Object a(String str) {
        return this.p0.f2110b.p.get(str);
    }

    @Override // androidx.vectordrawable.a.a.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void applyTheme(Resources.Theme theme) {
        super.applyTheme(theme);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public float b() {
        g gVar;
        h hVar = this.p0;
        if (hVar == null || (gVar = hVar.f2110b) == null) {
            return 1.0f;
        }
        float f2 = gVar.i;
        if (f2 == 0.0f) {
            return 1.0f;
        }
        float f3 = gVar.j;
        if (f3 == 0.0f) {
            return 1.0f;
        }
        float f4 = gVar.l;
        if (f4 == 0.0f) {
            return 1.0f;
        }
        float f5 = gVar.k;
        if (f5 == 0.0f) {
            return 1.0f;
        }
        return Math.min(f5 / f2, f4 / f3);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        Drawable drawable = this.o0;
        if (drawable == null) {
            return false;
        }
        androidx.core.graphics.drawable.a.a(drawable);
        return false;
    }

    @Override // androidx.vectordrawable.a.a.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void clearColorFilter() {
        super.clearColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.o0;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        copyBounds(this.x0);
        if (this.x0.width() > 0 && this.x0.height() > 0) {
            ColorFilter colorFilter = this.r0;
            if (colorFilter == null) {
                colorFilter = this.q0;
            }
            canvas.getMatrix(this.w0);
            this.w0.getValues(this.v0);
            float abs = Math.abs(this.v0[0]);
            float abs2 = Math.abs(this.v0[4]);
            float abs3 = Math.abs(this.v0[1]);
            float abs4 = Math.abs(this.v0[3]);
            if (!(abs3 == 0.0f && abs4 == 0.0f)) {
                abs = 1.0f;
                abs2 = 1.0f;
            }
            int min = Math.min(2048, (int) (this.x0.width() * abs));
            int min2 = Math.min(2048, (int) (this.x0.height() * abs2));
            if (min > 0 && min2 > 0) {
                int save = canvas.save();
                Rect rect = this.x0;
                canvas.translate(rect.left, rect.top);
                if (c()) {
                    canvas.translate(this.x0.width(), 0.0f);
                    canvas.scale(-1.0f, 1.0f);
                }
                this.x0.offsetTo(0, 0);
                this.p0.b(min, min2);
                if (!this.t0) {
                    this.p0.c(min, min2);
                } else if (!this.p0.a()) {
                    this.p0.c(min, min2);
                    this.p0.d();
                }
                this.p0.a(canvas, colorFilter, this.x0);
                canvas.restoreToCount(save);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        Drawable drawable = this.o0;
        if (drawable != null) {
            return androidx.core.graphics.drawable.a.c(drawable);
        }
        return this.p0.f2110b.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        Drawable drawable = this.o0;
        if (drawable != null) {
            return drawable.getChangingConfigurations();
        }
        return super.getChangingConfigurations() | this.p0.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        Drawable drawable = this.o0;
        if (drawable != null) {
            return androidx.core.graphics.drawable.a.d(drawable);
        }
        return this.r0;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        Drawable drawable = this.o0;
        if (drawable != null && Build.VERSION.SDK_INT >= 24) {
            return new C0064i(drawable.getConstantState());
        }
        this.p0.f2109a = getChangingConfigurations();
        return this.p0;
    }

    @Override // androidx.vectordrawable.a.a.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        Drawable drawable = this.o0;
        if (drawable != null) {
            return drawable.getIntrinsicHeight();
        }
        return (int) this.p0.f2110b.j;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Drawable drawable = this.o0;
        if (drawable != null) {
            return drawable.getIntrinsicWidth();
        }
        return (int) this.p0.f2110b.i;
    }

    @Override // androidx.vectordrawable.a.a.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    @Override // androidx.vectordrawable.a.a.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumWidth() {
        return super.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.o0;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override // androidx.vectordrawable.a.a.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean getPadding(Rect rect) {
        return super.getPadding(rect);
    }

    @Override // androidx.vectordrawable.a.a.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int[] getState() {
        return super.getState();
    }

    @Override // androidx.vectordrawable.a.a.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Region getTransparentRegion() {
        return super.getTransparentRegion();
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        Drawable drawable = this.o0;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        Drawable drawable = this.o0;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        Drawable drawable = this.o0;
        if (drawable != null) {
            return androidx.core.graphics.drawable.a.f(drawable);
        }
        return this.p0.e;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        h hVar;
        ColorStateList colorStateList;
        Drawable drawable = this.o0;
        if (drawable != null) {
            return drawable.isStateful();
        }
        return super.isStateful() || ((hVar = this.p0) != null && (hVar.c() || ((colorStateList = this.p0.f2111c) != null && colorStateList.isStateful())));
    }

    @Override // androidx.vectordrawable.a.a.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void jumpToCurrentState() {
        super.jumpToCurrentState();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        Drawable drawable = this.o0;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.s0 && super.mutate() == this) {
            this.p0 = new h(this.p0);
            this.s0 = true;
        }
        return this;
    }

    @Override // androidx.vectordrawable.a.a.h, android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        Drawable drawable = this.o0;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        PorterDuff.Mode mode;
        Drawable drawable = this.o0;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        boolean z = false;
        h hVar = this.p0;
        ColorStateList colorStateList = hVar.f2111c;
        if (!(colorStateList == null || (mode = hVar.f2112d) == null)) {
            this.q0 = a(this.q0, colorStateList, mode);
            invalidateSelf();
            z = true;
        }
        if (!hVar.c() || !hVar.a(iArr)) {
            return z;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void scheduleSelf(Runnable runnable, long j) {
        Drawable drawable = this.o0;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j);
        } else {
            super.scheduleSelf(runnable, j);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        Drawable drawable = this.o0;
        if (drawable != null) {
            drawable.setAlpha(i);
        } else if (this.p0.f2110b.getRootAlpha() != i) {
            this.p0.f2110b.setRootAlpha(i);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z) {
        Drawable drawable = this.o0;
        if (drawable != null) {
            androidx.core.graphics.drawable.a.a(drawable, z);
        } else {
            this.p0.e = z;
        }
    }

    @Override // androidx.vectordrawable.a.a.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setChangingConfigurations(int i) {
        super.setChangingConfigurations(i);
    }

    @Override // androidx.vectordrawable.a.a.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(int i, PorterDuff.Mode mode) {
        super.setColorFilter(i, mode);
    }

    @Override // androidx.vectordrawable.a.a.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setFilterBitmap(boolean z) {
        super.setFilterBitmap(z);
    }

    @Override // androidx.vectordrawable.a.a.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspot(float f2, float f3) {
        super.setHotspot(f2, f3);
    }

    @Override // androidx.vectordrawable.a.a.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspotBounds(int i, int i2, int i3, int i4) {
        super.setHotspotBounds(i, i2, i3, i4);
    }

    @Override // androidx.vectordrawable.a.a.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setState(int[] iArr) {
        return super.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.e
    public void setTint(int i) {
        Drawable drawable = this.o0;
        if (drawable != null) {
            androidx.core.graphics.drawable.a.b(drawable, i);
        } else {
            setTintList(ColorStateList.valueOf(i));
        }
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.e
    public void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.o0;
        if (drawable != null) {
            androidx.core.graphics.drawable.a.a(drawable, colorStateList);
            return;
        }
        h hVar = this.p0;
        if (hVar.f2111c != colorStateList) {
            hVar.f2111c = colorStateList;
            this.q0 = a(this.q0, colorStateList, hVar.f2112d);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.e
    public void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.o0;
        if (drawable != null) {
            androidx.core.graphics.drawable.a.a(drawable, mode);
            return;
        }
        h hVar = this.p0;
        if (hVar.f2112d != mode) {
            hVar.f2112d = mode;
            this.q0 = a(this.q0, hVar.f2111c, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        Drawable drawable = this.o0;
        if (drawable != null) {
            return drawable.setVisible(z, z2);
        }
        return super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Drawable
    public void unscheduleSelf(Runnable runnable) {
        Drawable drawable = this.o0;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }

    /* compiled from: VectorDrawableCompat.java */
    @RequiresApi(24)
    /* renamed from: androidx.vectordrawable.a.a.i$i  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    private static class C0064i extends Drawable.ConstantState {

        /* renamed from: a  reason: collision with root package name */
        private final Drawable.ConstantState f2113a;

        public C0064i(Drawable.ConstantState constantState) {
            this.f2113a = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            return this.f2113a.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f2113a.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            i iVar = new i();
            iVar.o0 = (VectorDrawable) this.f2113a.newDrawable();
            return iVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            i iVar = new i();
            iVar.o0 = (VectorDrawable) this.f2113a.newDrawable(resources);
            return iVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources, Resources.Theme theme) {
            i iVar = new i();
            iVar.o0 = (VectorDrawable) this.f2113a.newDrawable(resources, theme);
            return iVar;
        }
    }

    PorterDuffColorFilter a(PorterDuffColorFilter porterDuffColorFilter, ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.o0;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
            return;
        }
        this.r0 = colorFilter;
        invalidateSelf();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: VectorDrawableCompat.java */
    /* loaded from: classes.dex */
    public static class c extends f {
        private int[] f;
        androidx.core.content.res.b g;
        float h;
        androidx.core.content.res.b i;
        float j;
        float k;
        float l;
        float m;
        float n;
        Paint.Cap o;
        Paint.Join p;
        float q;

        c() {
            this.h = 0.0f;
            this.j = 1.0f;
            this.k = 1.0f;
            this.l = 0.0f;
            this.m = 1.0f;
            this.n = 0.0f;
            this.o = Paint.Cap.BUTT;
            this.p = Paint.Join.MITER;
            this.q = 4.0f;
        }

        private Paint.Cap a(int i, Paint.Cap cap) {
            if (i == 0) {
                return Paint.Cap.BUTT;
            }
            if (i != 1) {
                return i != 2 ? cap : Paint.Cap.SQUARE;
            }
            return Paint.Cap.ROUND;
        }

        @Override // androidx.vectordrawable.a.a.i.f
        public boolean b() {
            return this.f != null;
        }

        float getFillAlpha() {
            return this.k;
        }

        @ColorInt
        int getFillColor() {
            return this.i.a();
        }

        float getStrokeAlpha() {
            return this.j;
        }

        @ColorInt
        int getStrokeColor() {
            return this.g.a();
        }

        float getStrokeWidth() {
            return this.h;
        }

        float getTrimPathEnd() {
            return this.m;
        }

        float getTrimPathOffset() {
            return this.n;
        }

        float getTrimPathStart() {
            return this.l;
        }

        void setFillAlpha(float f) {
            this.k = f;
        }

        void setFillColor(int i) {
            this.i.a(i);
        }

        void setStrokeAlpha(float f) {
            this.j = f;
        }

        void setStrokeColor(int i) {
            this.g.a(i);
        }

        void setStrokeWidth(float f) {
            this.h = f;
        }

        void setTrimPathEnd(float f) {
            this.m = f;
        }

        void setTrimPathOffset(float f) {
            this.n = f;
        }

        void setTrimPathStart(float f) {
            this.l = f;
        }

        private Paint.Join a(int i, Paint.Join join) {
            if (i == 0) {
                return Paint.Join.MITER;
            }
            if (i != 1) {
                return i != 2 ? join : Paint.Join.BEVEL;
            }
            return Paint.Join.ROUND;
        }

        public void a(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            TypedArray a2 = androidx.core.content.res.g.a(resources, theme, attributeSet, androidx.vectordrawable.a.a.a.t);
            a(a2, xmlPullParser, theme);
            a2.recycle();
        }

        private void a(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme) {
            this.f = null;
            if (androidx.core.content.res.g.a(xmlPullParser, "pathData")) {
                String string = typedArray.getString(0);
                if (string != null) {
                    this.f2102b = string;
                }
                String string2 = typedArray.getString(2);
                if (string2 != null) {
                    this.f2101a = androidx.core.graphics.g.a(string2);
                }
                this.i = androidx.core.content.res.g.a(typedArray, xmlPullParser, theme, "fillColor", 1, 0);
                this.k = androidx.core.content.res.g.a(typedArray, xmlPullParser, "fillAlpha", 12, this.k);
                this.o = a(androidx.core.content.res.g.b(typedArray, xmlPullParser, "strokeLineCap", 8, -1), this.o);
                this.p = a(androidx.core.content.res.g.b(typedArray, xmlPullParser, "strokeLineJoin", 9, -1), this.p);
                this.q = androidx.core.content.res.g.a(typedArray, xmlPullParser, "strokeMiterLimit", 10, this.q);
                this.g = androidx.core.content.res.g.a(typedArray, xmlPullParser, theme, "strokeColor", 3, 0);
                this.j = androidx.core.content.res.g.a(typedArray, xmlPullParser, "strokeAlpha", 11, this.j);
                this.h = androidx.core.content.res.g.a(typedArray, xmlPullParser, "strokeWidth", 4, this.h);
                this.m = androidx.core.content.res.g.a(typedArray, xmlPullParser, "trimPathEnd", 6, this.m);
                this.n = androidx.core.content.res.g.a(typedArray, xmlPullParser, "trimPathOffset", 7, this.n);
                this.l = androidx.core.content.res.g.a(typedArray, xmlPullParser, "trimPathStart", 5, this.l);
                this.f2103c = androidx.core.content.res.g.b(typedArray, xmlPullParser, "fillType", 13, this.f2103c);
            }
        }

        c(c cVar) {
            super(cVar);
            this.h = 0.0f;
            this.j = 1.0f;
            this.k = 1.0f;
            this.l = 0.0f;
            this.m = 1.0f;
            this.n = 0.0f;
            this.o = Paint.Cap.BUTT;
            this.p = Paint.Join.MITER;
            this.q = 4.0f;
            this.f = cVar.f;
            this.g = cVar.g;
            this.h = cVar.h;
            this.j = cVar.j;
            this.i = cVar.i;
            this.f2103c = cVar.f2103c;
            this.k = cVar.k;
            this.l = cVar.l;
            this.m = cVar.m;
            this.n = cVar.n;
            this.o = cVar.o;
            this.p = cVar.p;
            this.q = cVar.q;
        }

        @Override // androidx.vectordrawable.a.a.i.e
        public boolean a() {
            return this.i.d() || this.g.d();
        }

        @Override // androidx.vectordrawable.a.a.i.e
        public boolean a(int[] iArr) {
            return this.g.a(iArr) | this.i.a(iArr);
        }

        @Override // androidx.vectordrawable.a.a.i.f
        public void a(Resources.Theme theme) {
            if (this.f == null) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: VectorDrawableCompat.java */
    /* loaded from: classes.dex */
    public static class d extends e {

        /* renamed from: a  reason: collision with root package name */
        final Matrix f2097a;

        /* renamed from: b  reason: collision with root package name */
        final ArrayList<e> f2098b;

        /* renamed from: c  reason: collision with root package name */
        float f2099c;

        /* renamed from: d  reason: collision with root package name */
        private float f2100d;
        private float e;
        private float f;
        private float g;
        private float h;
        private float i;
        final Matrix j;
        int k;
        private int[] l;
        private String m;

        public d(d dVar, b.b.a<String, Object> aVar) {
            super();
            f fVar;
            this.f2097a = new Matrix();
            this.f2098b = new ArrayList<>();
            this.f2099c = 0.0f;
            this.f2100d = 0.0f;
            this.e = 0.0f;
            this.f = 1.0f;
            this.g = 1.0f;
            this.h = 0.0f;
            this.i = 0.0f;
            this.j = new Matrix();
            this.m = null;
            this.f2099c = dVar.f2099c;
            this.f2100d = dVar.f2100d;
            this.e = dVar.e;
            this.f = dVar.f;
            this.g = dVar.g;
            this.h = dVar.h;
            this.i = dVar.i;
            this.l = dVar.l;
            this.m = dVar.m;
            this.k = dVar.k;
            String str = this.m;
            if (str != null) {
                aVar.put(str, this);
            }
            this.j.set(dVar.j);
            ArrayList<e> arrayList = dVar.f2098b;
            for (int i = 0; i < arrayList.size(); i++) {
                e eVar = arrayList.get(i);
                if (eVar instanceof d) {
                    this.f2098b.add(new d((d) eVar, aVar));
                } else {
                    if (eVar instanceof c) {
                        fVar = new c((c) eVar);
                    } else if (eVar instanceof b) {
                        fVar = new b((b) eVar);
                    } else {
                        throw new IllegalStateException("Unknown object in the tree!");
                    }
                    this.f2098b.add(fVar);
                    String str2 = fVar.f2102b;
                    if (str2 != null) {
                        aVar.put(str2, fVar);
                    }
                }
            }
        }

        private void b() {
            this.j.reset();
            this.j.postTranslate(-this.f2100d, -this.e);
            this.j.postScale(this.f, this.g);
            this.j.postRotate(this.f2099c, 0.0f, 0.0f);
            this.j.postTranslate(this.h + this.f2100d, this.i + this.e);
        }

        public void a(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            TypedArray a2 = androidx.core.content.res.g.a(resources, theme, attributeSet, androidx.vectordrawable.a.a.a.k);
            a(a2, xmlPullParser);
            a2.recycle();
        }

        public String getGroupName() {
            return this.m;
        }

        public Matrix getLocalMatrix() {
            return this.j;
        }

        public float getPivotX() {
            return this.f2100d;
        }

        public float getPivotY() {
            return this.e;
        }

        public float getRotation() {
            return this.f2099c;
        }

        public float getScaleX() {
            return this.f;
        }

        public float getScaleY() {
            return this.g;
        }

        public float getTranslateX() {
            return this.h;
        }

        public float getTranslateY() {
            return this.i;
        }

        public void setPivotX(float f) {
            if (f != this.f2100d) {
                this.f2100d = f;
                b();
            }
        }

        public void setPivotY(float f) {
            if (f != this.e) {
                this.e = f;
                b();
            }
        }

        public void setRotation(float f) {
            if (f != this.f2099c) {
                this.f2099c = f;
                b();
            }
        }

        public void setScaleX(float f) {
            if (f != this.f) {
                this.f = f;
                b();
            }
        }

        public void setScaleY(float f) {
            if (f != this.g) {
                this.g = f;
                b();
            }
        }

        public void setTranslateX(float f) {
            if (f != this.h) {
                this.h = f;
                b();
            }
        }

        public void setTranslateY(float f) {
            if (f != this.i) {
                this.i = f;
                b();
            }
        }

        private void a(TypedArray typedArray, XmlPullParser xmlPullParser) {
            this.l = null;
            this.f2099c = androidx.core.content.res.g.a(typedArray, xmlPullParser, "rotation", 5, this.f2099c);
            this.f2100d = typedArray.getFloat(1, this.f2100d);
            this.e = typedArray.getFloat(2, this.e);
            this.f = androidx.core.content.res.g.a(typedArray, xmlPullParser, "scaleX", 3, this.f);
            this.g = androidx.core.content.res.g.a(typedArray, xmlPullParser, "scaleY", 4, this.g);
            this.h = androidx.core.content.res.g.a(typedArray, xmlPullParser, "translateX", 6, this.h);
            this.i = androidx.core.content.res.g.a(typedArray, xmlPullParser, "translateY", 7, this.i);
            String string = typedArray.getString(0);
            if (string != null) {
                this.m = string;
            }
            b();
        }

        @Override // androidx.vectordrawable.a.a.i.e
        public boolean a() {
            for (int i = 0; i < this.f2098b.size(); i++) {
                if (this.f2098b.get(i).a()) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.vectordrawable.a.a.i.e
        public boolean a(int[] iArr) {
            boolean z = false;
            for (int i = 0; i < this.f2098b.size(); i++) {
                z |= this.f2098b.get(i).a(iArr);
            }
            return z;
        }

        public d() {
            super();
            this.f2097a = new Matrix();
            this.f2098b = new ArrayList<>();
            this.f2099c = 0.0f;
            this.f2100d = 0.0f;
            this.e = 0.0f;
            this.f = 1.0f;
            this.g = 1.0f;
            this.h = 0.0f;
            this.i = 0.0f;
            this.j = new Matrix();
            this.m = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: VectorDrawableCompat.java */
    /* loaded from: classes.dex */
    public static abstract class f extends e {
        protected static final int e = 0;

        /* renamed from: a  reason: collision with root package name */
        protected g.b[] f2101a;

        /* renamed from: b  reason: collision with root package name */
        String f2102b;

        /* renamed from: c  reason: collision with root package name */
        int f2103c;

        /* renamed from: d  reason: collision with root package name */
        int f2104d;

        public f() {
            super();
            this.f2101a = null;
            this.f2103c = 0;
        }

        public void a(int i) {
            String str = "";
            for (int i2 = 0; i2 < i; i2++) {
                str = str + "    ";
            }
            Log.v(i.y0, str + "current path is :" + this.f2102b + " pathData is " + a(this.f2101a));
        }

        public void a(Resources.Theme theme) {
        }

        public boolean b() {
            return false;
        }

        public boolean c() {
            return false;
        }

        public g.b[] getPathData() {
            return this.f2101a;
        }

        public String getPathName() {
            return this.f2102b;
        }

        public void setPathData(g.b[] bVarArr) {
            if (!androidx.core.graphics.g.a(this.f2101a, bVarArr)) {
                this.f2101a = androidx.core.graphics.g.a(bVarArr);
            } else {
                androidx.core.graphics.g.b(this.f2101a, bVarArr);
            }
        }

        public f(f fVar) {
            super();
            this.f2101a = null;
            this.f2103c = 0;
            this.f2102b = fVar.f2102b;
            this.f2104d = fVar.f2104d;
            this.f2101a = androidx.core.graphics.g.a(fVar.f2101a);
        }

        public String a(g.b[] bVarArr) {
            float[] fArr;
            String str = " ";
            int i = 0;
            while (i < bVarArr.length) {
                String str2 = str + bVarArr[i].f912a + ":";
                for (int i2 = 0; i2 < bVarArr[i].f913b.length; i2++) {
                    str2 = str2 + fArr[i2] + ",";
                }
                i++;
                str = str2;
            }
            return str;
        }

        public void a(Path path) {
            path.reset();
            g.b[] bVarArr = this.f2101a;
            if (bVarArr != null) {
                g.b.a(bVarArr, path);
            }
        }
    }

    @Nullable
    public static i a(@NonNull Resources resources, @DrawableRes int i, @Nullable Resources.Theme theme) {
        int next;
        if (Build.VERSION.SDK_INT >= 24) {
            i iVar = new i();
            iVar.o0 = androidx.core.content.res.f.c(resources, i, theme);
            iVar.u0 = new C0064i(iVar.o0.getConstantState());
            return iVar;
        }
        try {
            XmlResourceParser xml = resources.getXml(i);
            AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
            while (true) {
                next = xml.next();
                if (next == 2 || next == 1) {
                    break;
                }
            }
            if (next == 2) {
                return createFromXmlInner(resources, (XmlPullParser) xml, asAttributeSet, theme);
            }
            throw new XmlPullParserException("No start tag found");
        } catch (IOException e2) {
            Log.e(y0, "parser error", e2);
            return null;
        } catch (XmlPullParserException e3) {
            Log.e(y0, "parser error", e3);
            return null;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        Drawable drawable = this.o0;
        if (drawable != null) {
            androidx.core.graphics.drawable.a.a(drawable, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        h hVar = this.p0;
        hVar.f2110b = new g();
        TypedArray a2 = androidx.core.content.res.g.a(resources, theme, attributeSet, androidx.vectordrawable.a.a.a.f2076a);
        a(a2, xmlPullParser, theme);
        a2.recycle();
        hVar.f2109a = getChangingConfigurations();
        hVar.l = true;
        a(resources, xmlPullParser, attributeSet, theme);
        this.q0 = a(this.q0, hVar.f2111c, hVar.f2112d);
    }

    i(@NonNull h hVar) {
        this.t0 = true;
        this.v0 = new float[9];
        this.w0 = new Matrix();
        this.x0 = new Rect();
        this.p0 = hVar;
        this.q0 = a(this.q0, hVar.f2111c, hVar.f2112d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: VectorDrawableCompat.java */
    /* loaded from: classes.dex */
    public static class g {
        private static final Matrix q = new Matrix();

        /* renamed from: a  reason: collision with root package name */
        private final Path f2105a;

        /* renamed from: b  reason: collision with root package name */
        private final Path f2106b;

        /* renamed from: c  reason: collision with root package name */
        private final Matrix f2107c;

        /* renamed from: d  reason: collision with root package name */
        Paint f2108d;
        Paint e;
        private PathMeasure f;
        private int g;
        final d h;
        float i;
        float j;
        float k;
        float l;
        int m;
        String n;
        Boolean o;
        final b.b.a<String, Object> p;

        public g() {
            this.f2107c = new Matrix();
            this.i = 0.0f;
            this.j = 0.0f;
            this.k = 0.0f;
            this.l = 0.0f;
            this.m = 255;
            this.n = null;
            this.o = null;
            this.p = new b.b.a<>();
            this.h = new d();
            this.f2105a = new Path();
            this.f2106b = new Path();
        }

        private static float a(float f, float f2, float f3, float f4) {
            return (f * f4) - (f2 * f3);
        }

        private void a(d dVar, Matrix matrix, Canvas canvas, int i, int i2, ColorFilter colorFilter) {
            dVar.f2097a.set(matrix);
            dVar.f2097a.preConcat(dVar.j);
            canvas.save();
            for (int i3 = 0; i3 < dVar.f2098b.size(); i3++) {
                e eVar = dVar.f2098b.get(i3);
                if (eVar instanceof d) {
                    a((d) eVar, dVar.f2097a, canvas, i, i2, colorFilter);
                } else if (eVar instanceof f) {
                    a(dVar, (f) eVar, canvas, i, i2, colorFilter);
                }
            }
            canvas.restore();
        }

        public float getAlpha() {
            return getRootAlpha() / 255.0f;
        }

        public int getRootAlpha() {
            return this.m;
        }

        public void setAlpha(float f) {
            setRootAlpha((int) (f * 255.0f));
        }

        public void setRootAlpha(int i) {
            this.m = i;
        }

        public void a(Canvas canvas, int i, int i2, ColorFilter colorFilter) {
            a(this.h, q, canvas, i, i2, colorFilter);
        }

        public g(g gVar) {
            this.f2107c = new Matrix();
            this.i = 0.0f;
            this.j = 0.0f;
            this.k = 0.0f;
            this.l = 0.0f;
            this.m = 255;
            this.n = null;
            this.o = null;
            this.p = new b.b.a<>();
            this.h = new d(gVar.h, this.p);
            this.f2105a = new Path(gVar.f2105a);
            this.f2106b = new Path(gVar.f2106b);
            this.i = gVar.i;
            this.j = gVar.j;
            this.k = gVar.k;
            this.l = gVar.l;
            this.g = gVar.g;
            this.m = gVar.m;
            this.n = gVar.n;
            String str = gVar.n;
            if (str != null) {
                this.p.put(str, this);
            }
            this.o = gVar.o;
        }

        private void a(d dVar, f fVar, Canvas canvas, int i, int i2, ColorFilter colorFilter) {
            float f = i / this.k;
            float f2 = i2 / this.l;
            float min = Math.min(f, f2);
            Matrix matrix = dVar.f2097a;
            this.f2107c.set(matrix);
            this.f2107c.postScale(f, f2);
            float a2 = a(matrix);
            if (a2 != 0.0f) {
                fVar.a(this.f2105a);
                Path path = this.f2105a;
                this.f2106b.reset();
                if (fVar.c()) {
                    this.f2106b.setFillType(fVar.f2103c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                    this.f2106b.addPath(path, this.f2107c);
                    canvas.clipPath(this.f2106b);
                    return;
                }
                c cVar = (c) fVar;
                if (!(cVar.l == 0.0f && cVar.m == 1.0f)) {
                    float f3 = cVar.l;
                    float f4 = cVar.n;
                    float f5 = (f3 + f4) % 1.0f;
                    float f6 = (cVar.m + f4) % 1.0f;
                    if (this.f == null) {
                        this.f = new PathMeasure();
                    }
                    this.f.setPath(this.f2105a, false);
                    float length = this.f.getLength();
                    float f7 = f5 * length;
                    float f8 = f6 * length;
                    path.reset();
                    if (f7 > f8) {
                        this.f.getSegment(f7, length, path, true);
                        this.f.getSegment(0.0f, f8, path, true);
                    } else {
                        this.f.getSegment(f7, f8, path, true);
                    }
                    path.rLineTo(0.0f, 0.0f);
                }
                this.f2106b.addPath(path, this.f2107c);
                if (cVar.i.e()) {
                    androidx.core.content.res.b bVar = cVar.i;
                    if (this.e == null) {
                        this.e = new Paint(1);
                        this.e.setStyle(Paint.Style.FILL);
                    }
                    Paint paint = this.e;
                    if (bVar.c()) {
                        Shader b2 = bVar.b();
                        b2.setLocalMatrix(this.f2107c);
                        paint.setShader(b2);
                        paint.setAlpha(Math.round(cVar.k * 255.0f));
                    } else {
                        paint.setShader(null);
                        paint.setAlpha(255);
                        paint.setColor(i.a(bVar.a(), cVar.k));
                    }
                    paint.setColorFilter(colorFilter);
                    this.f2106b.setFillType(cVar.f2103c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                    canvas.drawPath(this.f2106b, paint);
                }
                if (cVar.g.e()) {
                    androidx.core.content.res.b bVar2 = cVar.g;
                    if (this.f2108d == null) {
                        this.f2108d = new Paint(1);
                        this.f2108d.setStyle(Paint.Style.STROKE);
                    }
                    Paint paint2 = this.f2108d;
                    Paint.Join join = cVar.p;
                    if (join != null) {
                        paint2.setStrokeJoin(join);
                    }
                    Paint.Cap cap = cVar.o;
                    if (cap != null) {
                        paint2.setStrokeCap(cap);
                    }
                    paint2.setStrokeMiter(cVar.q);
                    if (bVar2.c()) {
                        Shader b3 = bVar2.b();
                        b3.setLocalMatrix(this.f2107c);
                        paint2.setShader(b3);
                        paint2.setAlpha(Math.round(cVar.j * 255.0f));
                    } else {
                        paint2.setShader(null);
                        paint2.setAlpha(255);
                        paint2.setColor(i.a(bVar2.a(), cVar.j));
                    }
                    paint2.setColorFilter(colorFilter);
                    paint2.setStrokeWidth(cVar.h * min * a2);
                    canvas.drawPath(this.f2106b, paint2);
                }
            }
        }

        private float a(Matrix matrix) {
            float[] fArr = {0.0f, 1.0f, 1.0f, 0.0f};
            matrix.mapVectors(fArr);
            float a2 = a(fArr[0], fArr[1], fArr[2], fArr[3]);
            float max = Math.max((float) Math.hypot(fArr[0], fArr[1]), (float) Math.hypot(fArr[2], fArr[3]));
            if (max > 0.0f) {
                return Math.abs(a2) / max;
            }
            return 0.0f;
        }

        public boolean a() {
            if (this.o == null) {
                this.o = Boolean.valueOf(this.h.a());
            }
            return this.o.booleanValue();
        }

        public boolean a(int[] iArr) {
            return this.h.a(iArr);
        }
    }

    static int a(int i, float f2) {
        return (i & ViewCompat.s) | (((int) (Color.alpha(i) * f2)) << 24);
    }

    private static PorterDuff.Mode a(int i, PorterDuff.Mode mode) {
        if (i == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }

    private void a(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme) throws XmlPullParserException {
        h hVar = this.p0;
        g gVar = hVar.f2110b;
        hVar.f2112d = a(androidx.core.content.res.g.b(typedArray, xmlPullParser, "tintMode", 6, -1), PorterDuff.Mode.SRC_IN);
        ColorStateList a2 = androidx.core.content.res.g.a(typedArray, xmlPullParser, theme, "tint", 1);
        if (a2 != null) {
            hVar.f2111c = a2;
        }
        hVar.e = androidx.core.content.res.g.a(typedArray, xmlPullParser, "autoMirrored", 5, hVar.e);
        gVar.k = androidx.core.content.res.g.a(typedArray, xmlPullParser, "viewportWidth", 7, gVar.k);
        gVar.l = androidx.core.content.res.g.a(typedArray, xmlPullParser, "viewportHeight", 8, gVar.l);
        if (gVar.k <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        } else if (gVar.l > 0.0f) {
            gVar.i = typedArray.getDimension(3, gVar.i);
            gVar.j = typedArray.getDimension(2, gVar.j);
            if (gVar.i <= 0.0f) {
                throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires width > 0");
            } else if (gVar.j > 0.0f) {
                gVar.setAlpha(androidx.core.content.res.g.a(typedArray, xmlPullParser, "alpha", 4, gVar.getAlpha()));
                String string = typedArray.getString(0);
                if (string != null) {
                    gVar.n = string;
                    gVar.p.put(string, gVar);
                }
            } else {
                throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires height > 0");
            }
        } else {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        }
    }

    private void a(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        h hVar = this.p0;
        g gVar = hVar.f2110b;
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(gVar.h);
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        boolean z = true;
        while (eventType != 1 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                d dVar = (d) arrayDeque.peek();
                if ("path".equals(name)) {
                    c cVar = new c();
                    cVar.a(resources, attributeSet, theme, xmlPullParser);
                    dVar.f2098b.add(cVar);
                    if (cVar.getPathName() != null) {
                        gVar.p.put(cVar.getPathName(), cVar);
                    }
                    z = false;
                    hVar.f2109a = cVar.f2104d | hVar.f2109a;
                } else if (A0.equals(name)) {
                    b bVar = new b();
                    bVar.a(resources, attributeSet, theme, xmlPullParser);
                    dVar.f2098b.add(bVar);
                    if (bVar.getPathName() != null) {
                        gVar.p.put(bVar.getPathName(), bVar);
                    }
                    hVar.f2109a = bVar.f2104d | hVar.f2109a;
                } else if (B0.equals(name)) {
                    d dVar2 = new d();
                    dVar2.a(resources, attributeSet, theme, xmlPullParser);
                    dVar.f2098b.add(dVar2);
                    arrayDeque.push(dVar2);
                    if (dVar2.getGroupName() != null) {
                        gVar.p.put(dVar2.getGroupName(), dVar2);
                    }
                    hVar.f2109a = dVar2.k | hVar.f2109a;
                }
            } else if (eventType == 3 && B0.equals(xmlPullParser.getName())) {
                arrayDeque.pop();
            }
            eventType = xmlPullParser.next();
        }
        if (z) {
            throw new XmlPullParserException("no path defined");
        }
    }

    private void a(d dVar, int i) {
        String str = "";
        for (int i2 = 0; i2 < i; i2++) {
            str = str + "    ";
        }
        Log.v(y0, str + "current group is :" + dVar.getGroupName() + " rotation is " + dVar.f2099c);
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("matrix is :");
        sb.append(dVar.getLocalMatrix().toString());
        Log.v(y0, sb.toString());
        for (int i3 = 0; i3 < dVar.f2098b.size(); i3++) {
            e eVar = dVar.f2098b.get(i3);
            if (eVar instanceof d) {
                a((d) eVar, i + 1);
            } else {
                ((f) eVar).a(i + 1);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(boolean z) {
        this.t0 = z;
    }
}

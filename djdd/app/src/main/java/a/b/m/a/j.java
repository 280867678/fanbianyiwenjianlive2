package a.b.m.a;

import a.b.a.g0;
import a.b.a.h0;
import a.b.a.k;
import a.b.a.l0;
import a.b.a.o0;
import a.b.a.p;
import a.b.v.d.d;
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
import com.pgl.sys.ces.out.ISdkLite;
import com.yalantis.ucrop.view.CropImageView;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: VectorDrawableCompat.java */
/* loaded from: classes.dex */
public class j extends a.b.m.a.i {

    /* renamed from: k  reason: collision with root package name */
    static final String f251k = "VectorDrawableCompat";
    static final PorterDuff.Mode l = PorterDuff.Mode.SRC_IN;
    private static final String m = "clip-path";
    private static final String n = "group";
    private static final String o = "path";
    private static final String p = "vector";
    private static final int q = 0;
    private static final int r = 1;
    private static final int s = 2;
    private static final int t = 0;
    private static final int u = 1;
    private static final int v = 2;
    private static final int w = 2048;
    private static final boolean x = false;

    /* renamed from: b  reason: collision with root package name */
    private h f252b;

    /* renamed from: c  reason: collision with root package name */
    private PorterDuffColorFilter f253c;

    /* renamed from: d  reason: collision with root package name */
    private ColorFilter f254d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f255e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f256f;

    /* renamed from: g  reason: collision with root package name */
    private Drawable.ConstantState f257g;

    /* renamed from: h  reason: collision with root package name */
    private final float[] f258h;

    /* renamed from: i  reason: collision with root package name */
    private final Matrix f259i;

    /* renamed from: j  reason: collision with root package name */
    private final Rect f260j;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: VectorDrawableCompat.java */
    /* loaded from: classes.dex */
    public static class b extends f {
        public b() {
        }

        public void a(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            if (android.support.v4.content.m.h.a(xmlPullParser, "pathData")) {
                TypedArray a2 = android.support.v4.content.m.h.a(resources, theme, attributeSet, a.b.m.a.a.I);
                a(a2);
                a2.recycle();
            }
        }

        @Override // a.b.m.a.j.f
        public boolean c() {
            return true;
        }

        public b(b bVar) {
            super(bVar);
        }

        private void a(TypedArray typedArray) {
            String string = typedArray.getString(0);
            if (string != null) {
                this.f281b = string;
            }
            String string2 = typedArray.getString(1);
            if (string2 != null) {
                this.f280a = a.b.v.d.d.a(string2);
            }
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
        int f294a;

        /* renamed from: b  reason: collision with root package name */
        g f295b;

        /* renamed from: c  reason: collision with root package name */
        ColorStateList f296c;

        /* renamed from: d  reason: collision with root package name */
        PorterDuff.Mode f297d;

        /* renamed from: e  reason: collision with root package name */
        boolean f298e;

        /* renamed from: f  reason: collision with root package name */
        Bitmap f299f;

        /* renamed from: g  reason: collision with root package name */
        int[] f300g;

        /* renamed from: h  reason: collision with root package name */
        ColorStateList f301h;

        /* renamed from: i  reason: collision with root package name */
        PorterDuff.Mode f302i;

        /* renamed from: j  reason: collision with root package name */
        int f303j;

        /* renamed from: k  reason: collision with root package name */
        boolean f304k;
        boolean l;
        Paint m;

        public h(h hVar) {
            this.f296c = null;
            this.f297d = j.l;
            if (hVar != null) {
                this.f294a = hVar.f294a;
                this.f295b = new g(hVar.f295b);
                Paint paint = hVar.f295b.f287e;
                if (paint != null) {
                    this.f295b.f287e = new Paint(paint);
                }
                Paint paint2 = hVar.f295b.f286d;
                if (paint2 != null) {
                    this.f295b.f286d = new Paint(paint2);
                }
                this.f296c = hVar.f296c;
                this.f297d = hVar.f297d;
                this.f298e = hVar.f298e;
            }
        }

        public void a(Canvas canvas, ColorFilter colorFilter, Rect rect) {
            canvas.drawBitmap(this.f299f, (Rect) null, rect, a(colorFilter));
        }

        public boolean b() {
            return this.f295b.getRootAlpha() < 255;
        }

        public void c(int i2, int i3) {
            this.f299f.eraseColor(0);
            this.f295b.a(new Canvas(this.f299f), i2, i3, (ColorFilter) null);
        }

        public void d() {
            this.f301h = this.f296c;
            this.f302i = this.f297d;
            this.f303j = this.f295b.getRootAlpha();
            this.f304k = this.f298e;
            this.l = false;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f294a;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @g0
        public Drawable newDrawable() {
            return new j(this);
        }

        public void b(int i2, int i3) {
            if (this.f299f == null || !a(i2, i3)) {
                this.f299f = Bitmap.createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
                this.l = true;
            }
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @g0
        public Drawable newDrawable(Resources resources) {
            return new j(this);
        }

        public Paint a(ColorFilter colorFilter) {
            if (!b() && colorFilter == null) {
                return null;
            }
            if (this.m == null) {
                this.m = new Paint();
                this.m.setFilterBitmap(true);
            }
            this.m.setAlpha(this.f295b.getRootAlpha());
            this.m.setColorFilter(colorFilter);
            return this.m;
        }

        public boolean c() {
            return this.f295b.a();
        }

        public boolean a(int i2, int i3) {
            return i2 == this.f299f.getWidth() && i3 == this.f299f.getHeight();
        }

        public boolean a() {
            return !this.l && this.f301h == this.f296c && this.f302i == this.f297d && this.f304k == this.f298e && this.f303j == this.f295b.getRootAlpha();
        }

        public h() {
            this.f296c = null;
            this.f297d = j.l;
            this.f295b = new g();
        }

        public boolean a(int[] iArr) {
            boolean a2 = this.f295b.a(iArr);
            this.l |= a2;
            return a2;
        }
    }

    j() {
        this.f256f = true;
        this.f258h = new float[9];
        this.f259i = new Matrix();
        this.f260j = new Rect();
        this.f252b = new h();
    }

    private boolean c() {
        return Build.VERSION.SDK_INT >= 17 && isAutoMirrored() && android.support.v4.graphics.drawable.a.e(this) == 1;
    }

    public static j createFromXmlInner(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        j jVar = new j();
        jVar.inflate(resources, xmlPullParser, attributeSet, theme);
        return jVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Object a(String str) {
        return this.f252b.f295b.p.get(str);
    }

    @Override // a.b.m.a.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void applyTheme(Resources.Theme theme) {
        super.applyTheme(theme);
    }

    @o0({o0.a.LIBRARY_GROUP})
    public float b() {
        g gVar;
        h hVar = this.f252b;
        if (hVar == null || (gVar = hVar.f295b) == null) {
            return 1.0f;
        }
        float f2 = gVar.f291i;
        if (f2 == CropImageView.DEFAULT_ASPECT_RATIO) {
            return 1.0f;
        }
        float f3 = gVar.f292j;
        if (f3 == CropImageView.DEFAULT_ASPECT_RATIO) {
            return 1.0f;
        }
        float f4 = gVar.l;
        if (f4 == CropImageView.DEFAULT_ASPECT_RATIO) {
            return 1.0f;
        }
        float f5 = gVar.f293k;
        if (f5 == CropImageView.DEFAULT_ASPECT_RATIO) {
            return 1.0f;
        }
        return Math.min(f5 / f2, f4 / f3);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        Drawable drawable = this.f250a;
        if (drawable == null) {
            return false;
        }
        android.support.v4.graphics.drawable.a.a(drawable);
        return false;
    }

    @Override // a.b.m.a.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void clearColorFilter() {
        super.clearColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.f250a;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        copyBounds(this.f260j);
        if (this.f260j.width() > 0 && this.f260j.height() > 0) {
            ColorFilter colorFilter = this.f254d;
            if (colorFilter == null) {
                colorFilter = this.f253c;
            }
            canvas.getMatrix(this.f259i);
            this.f259i.getValues(this.f258h);
            float abs = Math.abs(this.f258h[0]);
            float abs2 = Math.abs(this.f258h[4]);
            float abs3 = Math.abs(this.f258h[1]);
            float abs4 = Math.abs(this.f258h[3]);
            if (!(abs3 == CropImageView.DEFAULT_ASPECT_RATIO && abs4 == CropImageView.DEFAULT_ASPECT_RATIO)) {
                abs = 1.0f;
                abs2 = 1.0f;
            }
            int min = Math.min(2048, (int) (this.f260j.width() * abs));
            int min2 = Math.min(2048, (int) (this.f260j.height() * abs2));
            if (min > 0 && min2 > 0) {
                int save = canvas.save();
                Rect rect = this.f260j;
                canvas.translate(rect.left, rect.top);
                if (c()) {
                    canvas.translate(this.f260j.width(), CropImageView.DEFAULT_ASPECT_RATIO);
                    canvas.scale(-1.0f, 1.0f);
                }
                this.f260j.offsetTo(0, 0);
                this.f252b.b(min, min2);
                if (!this.f256f) {
                    this.f252b.c(min, min2);
                } else if (!this.f252b.a()) {
                    this.f252b.c(min, min2);
                    this.f252b.d();
                }
                this.f252b.a(canvas, colorFilter, this.f260j);
                canvas.restoreToCount(save);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        Drawable drawable = this.f250a;
        if (drawable != null) {
            return android.support.v4.graphics.drawable.a.c(drawable);
        }
        return this.f252b.f295b.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        Drawable drawable = this.f250a;
        if (drawable != null) {
            return drawable.getChangingConfigurations();
        }
        return super.getChangingConfigurations() | this.f252b.getChangingConfigurations();
    }

    @Override // a.b.m.a.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ ColorFilter getColorFilter() {
        return super.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        Drawable drawable = this.f250a;
        if (drawable != null && Build.VERSION.SDK_INT >= 24) {
            return new i(drawable.getConstantState());
        }
        this.f252b.f294a = getChangingConfigurations();
        return this.f252b;
    }

    @Override // a.b.m.a.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        Drawable drawable = this.f250a;
        if (drawable != null) {
            return drawable.getIntrinsicHeight();
        }
        return (int) this.f252b.f295b.f292j;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Drawable drawable = this.f250a;
        if (drawable != null) {
            return drawable.getIntrinsicWidth();
        }
        return (int) this.f252b.f295b.f291i;
    }

    @Override // a.b.m.a.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    @Override // a.b.m.a.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumWidth() {
        return super.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f250a;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override // a.b.m.a.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean getPadding(Rect rect) {
        return super.getPadding(rect);
    }

    @Override // a.b.m.a.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int[] getState() {
        return super.getState();
    }

    @Override // a.b.m.a.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Region getTransparentRegion() {
        return super.getTransparentRegion();
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        Drawable drawable = this.f250a;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        Drawable drawable = this.f250a;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        Drawable drawable = this.f250a;
        if (drawable != null) {
            return android.support.v4.graphics.drawable.a.f(drawable);
        }
        return this.f252b.f298e;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        h hVar;
        ColorStateList colorStateList;
        Drawable drawable = this.f250a;
        if (drawable != null) {
            return drawable.isStateful();
        }
        return super.isStateful() || ((hVar = this.f252b) != null && (hVar.c() || ((colorStateList = this.f252b.f296c) != null && colorStateList.isStateful())));
    }

    @Override // a.b.m.a.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void jumpToCurrentState() {
        super.jumpToCurrentState();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        Drawable drawable = this.f250a;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.f255e && super.mutate() == this) {
            this.f252b = new h(this.f252b);
            this.f255e = true;
        }
        return this;
    }

    @Override // a.b.m.a.i, android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        Drawable drawable = this.f250a;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        PorterDuff.Mode mode;
        Drawable drawable = this.f250a;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        boolean z = false;
        h hVar = this.f252b;
        ColorStateList colorStateList = hVar.f296c;
        if (!(colorStateList == null || (mode = hVar.f297d) == null)) {
            this.f253c = a(this.f253c, colorStateList, mode);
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
    public void scheduleSelf(Runnable runnable, long j2) {
        Drawable drawable = this.f250a;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j2);
        } else {
            super.scheduleSelf(runnable, j2);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i2) {
        Drawable drawable = this.f250a;
        if (drawable != null) {
            drawable.setAlpha(i2);
        } else if (this.f252b.f295b.getRootAlpha() != i2) {
            this.f252b.f295b.setRootAlpha(i2);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z) {
        Drawable drawable = this.f250a;
        if (drawable != null) {
            android.support.v4.graphics.drawable.a.a(drawable, z);
        } else {
            this.f252b.f298e = z;
        }
    }

    @Override // a.b.m.a.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setChangingConfigurations(int i2) {
        super.setChangingConfigurations(i2);
    }

    @Override // a.b.m.a.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(int i2, PorterDuff.Mode mode) {
        super.setColorFilter(i2, mode);
    }

    @Override // a.b.m.a.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setFilterBitmap(boolean z) {
        super.setFilterBitmap(z);
    }

    @Override // a.b.m.a.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspot(float f2, float f3) {
        super.setHotspot(f2, f3);
    }

    @Override // a.b.m.a.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspotBounds(int i2, int i3, int i4, int i5) {
        super.setHotspotBounds(i2, i3, i4, i5);
    }

    @Override // a.b.m.a.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setState(int[] iArr) {
        return super.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i2) {
        Drawable drawable = this.f250a;
        if (drawable != null) {
            android.support.v4.graphics.drawable.a.b(drawable, i2);
        } else {
            setTintList(ColorStateList.valueOf(i2));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f250a;
        if (drawable != null) {
            android.support.v4.graphics.drawable.a.a(drawable, colorStateList);
            return;
        }
        h hVar = this.f252b;
        if (hVar.f296c != colorStateList) {
            hVar.f296c = colorStateList;
            this.f253c = a(this.f253c, colorStateList, hVar.f297d);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f250a;
        if (drawable != null) {
            android.support.v4.graphics.drawable.a.a(drawable, mode);
            return;
        }
        h hVar = this.f252b;
        if (hVar.f297d != mode) {
            hVar.f297d = mode;
            this.f253c = a(this.f253c, hVar.f296c, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        Drawable drawable = this.f250a;
        if (drawable != null) {
            return drawable.setVisible(z, z2);
        }
        return super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Drawable
    public void unscheduleSelf(Runnable runnable) {
        Drawable drawable = this.f250a;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: VectorDrawableCompat.java */
    /* loaded from: classes.dex */
    public static abstract class f extends e {

        /* renamed from: a  reason: collision with root package name */
        protected d.b[] f280a;

        /* renamed from: b  reason: collision with root package name */
        String f281b;

        /* renamed from: c  reason: collision with root package name */
        int f282c;

        public f() {
            super();
            this.f280a = null;
        }

        public void a(int i2) {
            String str = "";
            for (int i3 = 0; i3 < i2; i3++) {
                str = str + "    ";
            }
            Log.v(j.f251k, str + "current path is :" + this.f281b + " pathData is " + a(this.f280a));
        }

        public void a(Resources.Theme theme) {
        }

        public boolean b() {
            return false;
        }

        public boolean c() {
            return false;
        }

        public d.b[] getPathData() {
            return this.f280a;
        }

        public String getPathName() {
            return this.f281b;
        }

        public void setPathData(d.b[] bVarArr) {
            if (!a.b.v.d.d.a(this.f280a, bVarArr)) {
                this.f280a = a.b.v.d.d.a(bVarArr);
            } else {
                a.b.v.d.d.b(this.f280a, bVarArr);
            }
        }

        public f(f fVar) {
            super();
            this.f280a = null;
            this.f281b = fVar.f281b;
            this.f282c = fVar.f282c;
            this.f280a = a.b.v.d.d.a(fVar.f280a);
        }

        public String a(d.b[] bVarArr) {
            float[] fArr;
            String str = " ";
            int i2 = 0;
            while (i2 < bVarArr.length) {
                String str2 = str + bVarArr[i2].f346a + ":";
                for (int i3 = 0; i3 < bVarArr[i2].f347b.length; i3++) {
                    str2 = str2 + fArr[i3] + ",";
                }
                i2++;
                str = str2;
            }
            return str;
        }

        public void a(Path path) {
            path.reset();
            d.b[] bVarArr = this.f280a;
            if (bVarArr != null) {
                d.b.a(bVarArr, path);
            }
        }
    }

    /* compiled from: VectorDrawableCompat.java */
    @l0(24)
    /* loaded from: classes.dex */
    private static class i extends Drawable.ConstantState {

        /* renamed from: a  reason: collision with root package name */
        private final Drawable.ConstantState f305a;

        public i(Drawable.ConstantState constantState) {
            this.f305a = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            return this.f305a.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f305a.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            j jVar = new j();
            jVar.f250a = (VectorDrawable) this.f305a.newDrawable();
            return jVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            j jVar = new j();
            jVar.f250a = (VectorDrawable) this.f305a.newDrawable(resources);
            return jVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources, Resources.Theme theme) {
            j jVar = new j();
            jVar.f250a = (VectorDrawable) this.f305a.newDrawable(resources, theme);
            return jVar;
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
        Drawable drawable = this.f250a;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
            return;
        }
        this.f254d = colorFilter;
        invalidateSelf();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: VectorDrawableCompat.java */
    /* loaded from: classes.dex */
    public static class c extends f {
        private static final int q = 0;

        /* renamed from: d  reason: collision with root package name */
        private int[] f261d;

        /* renamed from: e  reason: collision with root package name */
        android.support.v4.content.m.b f262e;

        /* renamed from: f  reason: collision with root package name */
        float f263f;

        /* renamed from: g  reason: collision with root package name */
        android.support.v4.content.m.b f264g;

        /* renamed from: h  reason: collision with root package name */
        float f265h;

        /* renamed from: i  reason: collision with root package name */
        int f266i;

        /* renamed from: j  reason: collision with root package name */
        float f267j;

        /* renamed from: k  reason: collision with root package name */
        float f268k;
        float l;
        float m;
        Paint.Cap n;
        Paint.Join o;
        float p;

        public c() {
            this.f263f = CropImageView.DEFAULT_ASPECT_RATIO;
            this.f265h = 1.0f;
            this.f266i = 0;
            this.f267j = 1.0f;
            this.f268k = CropImageView.DEFAULT_ASPECT_RATIO;
            this.l = 1.0f;
            this.m = CropImageView.DEFAULT_ASPECT_RATIO;
            this.n = Paint.Cap.BUTT;
            this.o = Paint.Join.MITER;
            this.p = 4.0f;
        }

        private Paint.Cap a(int i2, Paint.Cap cap) {
            if (i2 == 0) {
                return Paint.Cap.BUTT;
            }
            if (i2 != 1) {
                return i2 != 2 ? cap : Paint.Cap.SQUARE;
            }
            return Paint.Cap.ROUND;
        }

        @Override // a.b.m.a.j.f
        public boolean b() {
            return this.f261d != null;
        }

        float getFillAlpha() {
            return this.f267j;
        }

        @k
        int getFillColor() {
            return this.f264g.a();
        }

        float getStrokeAlpha() {
            return this.f265h;
        }

        @k
        int getStrokeColor() {
            return this.f262e.a();
        }

        float getStrokeWidth() {
            return this.f263f;
        }

        float getTrimPathEnd() {
            return this.l;
        }

        float getTrimPathOffset() {
            return this.m;
        }

        float getTrimPathStart() {
            return this.f268k;
        }

        void setFillAlpha(float f2) {
            this.f267j = f2;
        }

        void setFillColor(int i2) {
            this.f264g.a(i2);
        }

        void setStrokeAlpha(float f2) {
            this.f265h = f2;
        }

        void setStrokeColor(int i2) {
            this.f262e.a(i2);
        }

        void setStrokeWidth(float f2) {
            this.f263f = f2;
        }

        void setTrimPathEnd(float f2) {
            this.l = f2;
        }

        void setTrimPathOffset(float f2) {
            this.m = f2;
        }

        void setTrimPathStart(float f2) {
            this.f268k = f2;
        }

        private Paint.Join a(int i2, Paint.Join join) {
            if (i2 == 0) {
                return Paint.Join.MITER;
            }
            if (i2 != 1) {
                return i2 != 2 ? join : Paint.Join.BEVEL;
            }
            return Paint.Join.ROUND;
        }

        public void a(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            TypedArray a2 = android.support.v4.content.m.h.a(resources, theme, attributeSet, a.b.m.a.a.t);
            a(a2, xmlPullParser, theme);
            a2.recycle();
        }

        private void a(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme) {
            this.f261d = null;
            if (android.support.v4.content.m.h.a(xmlPullParser, "pathData")) {
                String string = typedArray.getString(0);
                if (string != null) {
                    this.f281b = string;
                }
                String string2 = typedArray.getString(2);
                if (string2 != null) {
                    this.f280a = a.b.v.d.d.a(string2);
                }
                this.f264g = android.support.v4.content.m.h.a(typedArray, xmlPullParser, theme, "fillColor", 1, 0);
                this.f267j = android.support.v4.content.m.h.a(typedArray, xmlPullParser, "fillAlpha", 12, this.f267j);
                this.n = a(android.support.v4.content.m.h.b(typedArray, xmlPullParser, "strokeLineCap", 8, -1), this.n);
                this.o = a(android.support.v4.content.m.h.b(typedArray, xmlPullParser, "strokeLineJoin", 9, -1), this.o);
                this.p = android.support.v4.content.m.h.a(typedArray, xmlPullParser, "strokeMiterLimit", 10, this.p);
                this.f262e = android.support.v4.content.m.h.a(typedArray, xmlPullParser, theme, "strokeColor", 3, 0);
                this.f265h = android.support.v4.content.m.h.a(typedArray, xmlPullParser, "strokeAlpha", 11, this.f265h);
                this.f263f = android.support.v4.content.m.h.a(typedArray, xmlPullParser, "strokeWidth", 4, this.f263f);
                this.l = android.support.v4.content.m.h.a(typedArray, xmlPullParser, "trimPathEnd", 6, this.l);
                this.m = android.support.v4.content.m.h.a(typedArray, xmlPullParser, "trimPathOffset", 7, this.m);
                this.f268k = android.support.v4.content.m.h.a(typedArray, xmlPullParser, "trimPathStart", 5, this.f268k);
                this.f266i = android.support.v4.content.m.h.b(typedArray, xmlPullParser, "fillType", 13, this.f266i);
            }
        }

        public c(c cVar) {
            super(cVar);
            this.f263f = CropImageView.DEFAULT_ASPECT_RATIO;
            this.f265h = 1.0f;
            this.f266i = 0;
            this.f267j = 1.0f;
            this.f268k = CropImageView.DEFAULT_ASPECT_RATIO;
            this.l = 1.0f;
            this.m = CropImageView.DEFAULT_ASPECT_RATIO;
            this.n = Paint.Cap.BUTT;
            this.o = Paint.Join.MITER;
            this.p = 4.0f;
            this.f261d = cVar.f261d;
            this.f262e = cVar.f262e;
            this.f263f = cVar.f263f;
            this.f265h = cVar.f265h;
            this.f264g = cVar.f264g;
            this.f266i = cVar.f266i;
            this.f267j = cVar.f267j;
            this.f268k = cVar.f268k;
            this.l = cVar.l;
            this.m = cVar.m;
            this.n = cVar.n;
            this.o = cVar.o;
            this.p = cVar.p;
        }

        @Override // a.b.m.a.j.e
        public boolean a() {
            return this.f264g.d() || this.f262e.d();
        }

        @Override // a.b.m.a.j.e
        public boolean a(int[] iArr) {
            return this.f262e.a(iArr) | this.f264g.a(iArr);
        }

        @Override // a.b.m.a.j.f
        public void a(Resources.Theme theme) {
            if (this.f261d == null) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: VectorDrawableCompat.java */
    /* loaded from: classes.dex */
    public static class d extends e {

        /* renamed from: a  reason: collision with root package name */
        final Matrix f269a;

        /* renamed from: b  reason: collision with root package name */
        final ArrayList<e> f270b;

        /* renamed from: c  reason: collision with root package name */
        float f271c;

        /* renamed from: d  reason: collision with root package name */
        private float f272d;

        /* renamed from: e  reason: collision with root package name */
        private float f273e;

        /* renamed from: f  reason: collision with root package name */
        private float f274f;

        /* renamed from: g  reason: collision with root package name */
        private float f275g;

        /* renamed from: h  reason: collision with root package name */
        private float f276h;

        /* renamed from: i  reason: collision with root package name */
        private float f277i;

        /* renamed from: j  reason: collision with root package name */
        final Matrix f278j;

        /* renamed from: k  reason: collision with root package name */
        int f279k;
        private int[] l;
        private String m;

        public d(d dVar, a.b.v.l.a<String, Object> aVar) {
            super();
            f fVar;
            this.f269a = new Matrix();
            this.f270b = new ArrayList<>();
            this.f271c = CropImageView.DEFAULT_ASPECT_RATIO;
            this.f272d = CropImageView.DEFAULT_ASPECT_RATIO;
            this.f273e = CropImageView.DEFAULT_ASPECT_RATIO;
            this.f274f = 1.0f;
            this.f275g = 1.0f;
            this.f276h = CropImageView.DEFAULT_ASPECT_RATIO;
            this.f277i = CropImageView.DEFAULT_ASPECT_RATIO;
            this.f278j = new Matrix();
            this.m = null;
            this.f271c = dVar.f271c;
            this.f272d = dVar.f272d;
            this.f273e = dVar.f273e;
            this.f274f = dVar.f274f;
            this.f275g = dVar.f275g;
            this.f276h = dVar.f276h;
            this.f277i = dVar.f277i;
            this.l = dVar.l;
            this.m = dVar.m;
            this.f279k = dVar.f279k;
            String str = this.m;
            if (str != null) {
                aVar.put(str, this);
            }
            this.f278j.set(dVar.f278j);
            ArrayList<e> arrayList = dVar.f270b;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                e eVar = arrayList.get(i2);
                if (eVar instanceof d) {
                    this.f270b.add(new d((d) eVar, aVar));
                } else {
                    if (eVar instanceof c) {
                        fVar = new c((c) eVar);
                    } else if (eVar instanceof b) {
                        fVar = new b((b) eVar);
                    } else {
                        throw new IllegalStateException("Unknown object in the tree!");
                    }
                    this.f270b.add(fVar);
                    String str2 = fVar.f281b;
                    if (str2 != null) {
                        aVar.put(str2, fVar);
                    }
                }
            }
        }

        private void b() {
            this.f278j.reset();
            this.f278j.postTranslate(-this.f272d, -this.f273e);
            this.f278j.postScale(this.f274f, this.f275g);
            this.f278j.postRotate(this.f271c, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO);
            this.f278j.postTranslate(this.f276h + this.f272d, this.f277i + this.f273e);
        }

        public void a(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            TypedArray a2 = android.support.v4.content.m.h.a(resources, theme, attributeSet, a.b.m.a.a.f215k);
            a(a2, xmlPullParser);
            a2.recycle();
        }

        public String getGroupName() {
            return this.m;
        }

        public Matrix getLocalMatrix() {
            return this.f278j;
        }

        public float getPivotX() {
            return this.f272d;
        }

        public float getPivotY() {
            return this.f273e;
        }

        public float getRotation() {
            return this.f271c;
        }

        public float getScaleX() {
            return this.f274f;
        }

        public float getScaleY() {
            return this.f275g;
        }

        public float getTranslateX() {
            return this.f276h;
        }

        public float getTranslateY() {
            return this.f277i;
        }

        public void setPivotX(float f2) {
            if (f2 != this.f272d) {
                this.f272d = f2;
                b();
            }
        }

        public void setPivotY(float f2) {
            if (f2 != this.f273e) {
                this.f273e = f2;
                b();
            }
        }

        public void setRotation(float f2) {
            if (f2 != this.f271c) {
                this.f271c = f2;
                b();
            }
        }

        public void setScaleX(float f2) {
            if (f2 != this.f274f) {
                this.f274f = f2;
                b();
            }
        }

        public void setScaleY(float f2) {
            if (f2 != this.f275g) {
                this.f275g = f2;
                b();
            }
        }

        public void setTranslateX(float f2) {
            if (f2 != this.f276h) {
                this.f276h = f2;
                b();
            }
        }

        public void setTranslateY(float f2) {
            if (f2 != this.f277i) {
                this.f277i = f2;
                b();
            }
        }

        private void a(TypedArray typedArray, XmlPullParser xmlPullParser) {
            this.l = null;
            this.f271c = android.support.v4.content.m.h.a(typedArray, xmlPullParser, "rotation", 5, this.f271c);
            this.f272d = typedArray.getFloat(1, this.f272d);
            this.f273e = typedArray.getFloat(2, this.f273e);
            this.f274f = android.support.v4.content.m.h.a(typedArray, xmlPullParser, "scaleX", 3, this.f274f);
            this.f275g = android.support.v4.content.m.h.a(typedArray, xmlPullParser, "scaleY", 4, this.f275g);
            this.f276h = android.support.v4.content.m.h.a(typedArray, xmlPullParser, "translateX", 6, this.f276h);
            this.f277i = android.support.v4.content.m.h.a(typedArray, xmlPullParser, "translateY", 7, this.f277i);
            String string = typedArray.getString(0);
            if (string != null) {
                this.m = string;
            }
            b();
        }

        @Override // a.b.m.a.j.e
        public boolean a() {
            for (int i2 = 0; i2 < this.f270b.size(); i2++) {
                if (this.f270b.get(i2).a()) {
                    return true;
                }
            }
            return false;
        }

        @Override // a.b.m.a.j.e
        public boolean a(int[] iArr) {
            boolean z = false;
            for (int i2 = 0; i2 < this.f270b.size(); i2++) {
                z |= this.f270b.get(i2).a(iArr);
            }
            return z;
        }

        public d() {
            super();
            this.f269a = new Matrix();
            this.f270b = new ArrayList<>();
            this.f271c = CropImageView.DEFAULT_ASPECT_RATIO;
            this.f272d = CropImageView.DEFAULT_ASPECT_RATIO;
            this.f273e = CropImageView.DEFAULT_ASPECT_RATIO;
            this.f274f = 1.0f;
            this.f275g = 1.0f;
            this.f276h = CropImageView.DEFAULT_ASPECT_RATIO;
            this.f277i = CropImageView.DEFAULT_ASPECT_RATIO;
            this.f278j = new Matrix();
            this.m = null;
        }
    }

    @h0
    public static j a(@g0 Resources resources, @p int i2, @h0 Resources.Theme theme) {
        int next;
        if (Build.VERSION.SDK_INT >= 24) {
            j jVar = new j();
            jVar.f250a = android.support.v4.content.m.g.c(resources, i2, theme);
            jVar.f257g = new i(jVar.f250a.getConstantState());
            return jVar;
        }
        try {
            XmlResourceParser xml = resources.getXml(i2);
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
            Log.e(f251k, "parser error", e2);
            return null;
        } catch (XmlPullParserException e3) {
            Log.e(f251k, "parser error", e3);
            return null;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        Drawable drawable = this.f250a;
        if (drawable != null) {
            android.support.v4.graphics.drawable.a.a(drawable, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        h hVar = this.f252b;
        hVar.f295b = new g();
        TypedArray a2 = android.support.v4.content.m.h.a(resources, theme, attributeSet, a.b.m.a.a.f205a);
        a(a2, xmlPullParser);
        a2.recycle();
        hVar.f294a = getChangingConfigurations();
        hVar.l = true;
        a(resources, xmlPullParser, attributeSet, theme);
        this.f253c = a(this.f253c, hVar.f296c, hVar.f297d);
    }

    j(@g0 h hVar) {
        this.f256f = true;
        this.f258h = new float[9];
        this.f259i = new Matrix();
        this.f260j = new Rect();
        this.f252b = hVar;
        this.f253c = a(this.f253c, hVar.f296c, hVar.f297d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: VectorDrawableCompat.java */
    /* loaded from: classes.dex */
    public static class g {
        private static final Matrix q = new Matrix();

        /* renamed from: a  reason: collision with root package name */
        private final Path f283a;

        /* renamed from: b  reason: collision with root package name */
        private final Path f284b;

        /* renamed from: c  reason: collision with root package name */
        private final Matrix f285c;

        /* renamed from: d  reason: collision with root package name */
        Paint f286d;

        /* renamed from: e  reason: collision with root package name */
        Paint f287e;

        /* renamed from: f  reason: collision with root package name */
        private PathMeasure f288f;

        /* renamed from: g  reason: collision with root package name */
        private int f289g;

        /* renamed from: h  reason: collision with root package name */
        final d f290h;

        /* renamed from: i  reason: collision with root package name */
        float f291i;

        /* renamed from: j  reason: collision with root package name */
        float f292j;

        /* renamed from: k  reason: collision with root package name */
        float f293k;
        float l;
        int m;
        String n;
        Boolean o;
        final a.b.v.l.a<String, Object> p;

        public g() {
            this.f285c = new Matrix();
            this.f291i = CropImageView.DEFAULT_ASPECT_RATIO;
            this.f292j = CropImageView.DEFAULT_ASPECT_RATIO;
            this.f293k = CropImageView.DEFAULT_ASPECT_RATIO;
            this.l = CropImageView.DEFAULT_ASPECT_RATIO;
            this.m = ISdkLite.REGION_UNSET;
            this.n = null;
            this.o = null;
            this.p = new a.b.v.l.a<>();
            this.f290h = new d();
            this.f283a = new Path();
            this.f284b = new Path();
        }

        private static float a(float f2, float f3, float f4, float f5) {
            return (f2 * f5) - (f3 * f4);
        }

        private void a(d dVar, Matrix matrix, Canvas canvas, int i2, int i3, ColorFilter colorFilter) {
            dVar.f269a.set(matrix);
            dVar.f269a.preConcat(dVar.f278j);
            canvas.save();
            for (int i4 = 0; i4 < dVar.f270b.size(); i4++) {
                e eVar = dVar.f270b.get(i4);
                if (eVar instanceof d) {
                    a((d) eVar, dVar.f269a, canvas, i2, i3, colorFilter);
                } else if (eVar instanceof f) {
                    a(dVar, (f) eVar, canvas, i2, i3, colorFilter);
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

        public void setAlpha(float f2) {
            setRootAlpha((int) (f2 * 255.0f));
        }

        public void setRootAlpha(int i2) {
            this.m = i2;
        }

        public void a(Canvas canvas, int i2, int i3, ColorFilter colorFilter) {
            a(this.f290h, q, canvas, i2, i3, colorFilter);
        }

        public g(g gVar) {
            this.f285c = new Matrix();
            this.f291i = CropImageView.DEFAULT_ASPECT_RATIO;
            this.f292j = CropImageView.DEFAULT_ASPECT_RATIO;
            this.f293k = CropImageView.DEFAULT_ASPECT_RATIO;
            this.l = CropImageView.DEFAULT_ASPECT_RATIO;
            this.m = ISdkLite.REGION_UNSET;
            this.n = null;
            this.o = null;
            this.p = new a.b.v.l.a<>();
            this.f290h = new d(gVar.f290h, this.p);
            this.f283a = new Path(gVar.f283a);
            this.f284b = new Path(gVar.f284b);
            this.f291i = gVar.f291i;
            this.f292j = gVar.f292j;
            this.f293k = gVar.f293k;
            this.l = gVar.l;
            this.f289g = gVar.f289g;
            this.m = gVar.m;
            this.n = gVar.n;
            String str = gVar.n;
            if (str != null) {
                this.p.put(str, this);
            }
            this.o = gVar.o;
        }

        private void a(d dVar, f fVar, Canvas canvas, int i2, int i3, ColorFilter colorFilter) {
            float f2 = i2 / this.f293k;
            float f3 = i3 / this.l;
            float min = Math.min(f2, f3);
            Matrix matrix = dVar.f269a;
            this.f285c.set(matrix);
            this.f285c.postScale(f2, f3);
            float a2 = a(matrix);
            if (a2 != CropImageView.DEFAULT_ASPECT_RATIO) {
                fVar.a(this.f283a);
                Path path = this.f283a;
                this.f284b.reset();
                if (fVar.c()) {
                    this.f284b.addPath(path, this.f285c);
                    canvas.clipPath(this.f284b);
                    return;
                }
                c cVar = (c) fVar;
                if (!(cVar.f268k == CropImageView.DEFAULT_ASPECT_RATIO && cVar.l == 1.0f)) {
                    float f4 = cVar.f268k;
                    float f5 = cVar.m;
                    float f6 = (f4 + f5) % 1.0f;
                    float f7 = (cVar.l + f5) % 1.0f;
                    if (this.f288f == null) {
                        this.f288f = new PathMeasure();
                    }
                    this.f288f.setPath(this.f283a, false);
                    float length = this.f288f.getLength();
                    float f8 = f6 * length;
                    float f9 = f7 * length;
                    path.reset();
                    if (f8 > f9) {
                        this.f288f.getSegment(f8, length, path, true);
                        this.f288f.getSegment(CropImageView.DEFAULT_ASPECT_RATIO, f9, path, true);
                    } else {
                        this.f288f.getSegment(f8, f9, path, true);
                    }
                    path.rLineTo(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO);
                }
                this.f284b.addPath(path, this.f285c);
                if (cVar.f264g.e()) {
                    android.support.v4.content.m.b bVar = cVar.f264g;
                    if (this.f287e == null) {
                        this.f287e = new Paint(1);
                        this.f287e.setStyle(Paint.Style.FILL);
                    }
                    Paint paint = this.f287e;
                    if (bVar.c()) {
                        Shader b2 = bVar.b();
                        b2.setLocalMatrix(this.f285c);
                        paint.setShader(b2);
                        paint.setAlpha(Math.round(cVar.f267j * 255.0f));
                    } else {
                        paint.setColor(j.a(bVar.a(), cVar.f267j));
                    }
                    paint.setColorFilter(colorFilter);
                    this.f284b.setFillType(cVar.f266i == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                    canvas.drawPath(this.f284b, paint);
                }
                if (cVar.f262e.e()) {
                    android.support.v4.content.m.b bVar2 = cVar.f262e;
                    if (this.f286d == null) {
                        this.f286d = new Paint(1);
                        this.f286d.setStyle(Paint.Style.STROKE);
                    }
                    Paint paint2 = this.f286d;
                    Paint.Join join = cVar.o;
                    if (join != null) {
                        paint2.setStrokeJoin(join);
                    }
                    Paint.Cap cap = cVar.n;
                    if (cap != null) {
                        paint2.setStrokeCap(cap);
                    }
                    paint2.setStrokeMiter(cVar.p);
                    if (bVar2.c()) {
                        Shader b3 = bVar2.b();
                        b3.setLocalMatrix(this.f285c);
                        paint2.setShader(b3);
                        paint2.setAlpha(Math.round(cVar.f265h * 255.0f));
                    } else {
                        paint2.setColor(j.a(bVar2.a(), cVar.f265h));
                    }
                    paint2.setColorFilter(colorFilter);
                    paint2.setStrokeWidth(cVar.f263f * min * a2);
                    canvas.drawPath(this.f284b, paint2);
                }
            }
        }

        private float a(Matrix matrix) {
            float[] fArr = {CropImageView.DEFAULT_ASPECT_RATIO, 1.0f, 1.0f, CropImageView.DEFAULT_ASPECT_RATIO};
            matrix.mapVectors(fArr);
            float a2 = a(fArr[0], fArr[1], fArr[2], fArr[3]);
            float max = Math.max((float) Math.hypot(fArr[0], fArr[1]), (float) Math.hypot(fArr[2], fArr[3]));
            return max > CropImageView.DEFAULT_ASPECT_RATIO ? Math.abs(a2) / max : CropImageView.DEFAULT_ASPECT_RATIO;
        }

        public boolean a() {
            if (this.o == null) {
                this.o = Boolean.valueOf(this.f290h.a());
            }
            return this.o.booleanValue();
        }

        public boolean a(int[] iArr) {
            return this.f290h.a(iArr);
        }
    }

    static int a(int i2, float f2) {
        return (i2 & 16777215) | (((int) (Color.alpha(i2) * f2)) << 24);
    }

    private static PorterDuff.Mode a(int i2, PorterDuff.Mode mode) {
        if (i2 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i2 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i2 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i2) {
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

    private void a(TypedArray typedArray, XmlPullParser xmlPullParser) throws XmlPullParserException {
        h hVar = this.f252b;
        g gVar = hVar.f295b;
        hVar.f297d = a(android.support.v4.content.m.h.b(typedArray, xmlPullParser, "tintMode", 6, -1), PorterDuff.Mode.SRC_IN);
        ColorStateList colorStateList = typedArray.getColorStateList(1);
        if (colorStateList != null) {
            hVar.f296c = colorStateList;
        }
        hVar.f298e = android.support.v4.content.m.h.a(typedArray, xmlPullParser, "autoMirrored", 5, hVar.f298e);
        gVar.f293k = android.support.v4.content.m.h.a(typedArray, xmlPullParser, "viewportWidth", 7, gVar.f293k);
        gVar.l = android.support.v4.content.m.h.a(typedArray, xmlPullParser, "viewportHeight", 8, gVar.l);
        if (gVar.f293k <= CropImageView.DEFAULT_ASPECT_RATIO) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        } else if (gVar.l > CropImageView.DEFAULT_ASPECT_RATIO) {
            gVar.f291i = typedArray.getDimension(3, gVar.f291i);
            gVar.f292j = typedArray.getDimension(2, gVar.f292j);
            if (gVar.f291i <= CropImageView.DEFAULT_ASPECT_RATIO) {
                throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires width > 0");
            } else if (gVar.f292j > CropImageView.DEFAULT_ASPECT_RATIO) {
                gVar.setAlpha(android.support.v4.content.m.h.a(typedArray, xmlPullParser, "alpha", 4, gVar.getAlpha()));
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
        h hVar = this.f252b;
        g gVar = hVar.f295b;
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(gVar.f290h);
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        boolean z = true;
        while (eventType != 1 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                d dVar = (d) arrayDeque.peek();
                if (o.equals(name)) {
                    c cVar = new c();
                    cVar.a(resources, attributeSet, theme, xmlPullParser);
                    dVar.f270b.add(cVar);
                    if (cVar.getPathName() != null) {
                        gVar.p.put(cVar.getPathName(), cVar);
                    }
                    z = false;
                    hVar.f294a = cVar.f282c | hVar.f294a;
                } else if (m.equals(name)) {
                    b bVar = new b();
                    bVar.a(resources, attributeSet, theme, xmlPullParser);
                    dVar.f270b.add(bVar);
                    if (bVar.getPathName() != null) {
                        gVar.p.put(bVar.getPathName(), bVar);
                    }
                    hVar.f294a = bVar.f282c | hVar.f294a;
                } else if (n.equals(name)) {
                    d dVar2 = new d();
                    dVar2.a(resources, attributeSet, theme, xmlPullParser);
                    dVar.f270b.add(dVar2);
                    arrayDeque.push(dVar2);
                    if (dVar2.getGroupName() != null) {
                        gVar.p.put(dVar2.getGroupName(), dVar2);
                    }
                    hVar.f294a = dVar2.f279k | hVar.f294a;
                }
            } else if (eventType == 3 && n.equals(xmlPullParser.getName())) {
                arrayDeque.pop();
            }
            eventType = xmlPullParser.next();
        }
        if (z) {
            throw new XmlPullParserException("no path defined");
        }
    }

    private void a(d dVar, int i2) {
        String str = "";
        for (int i3 = 0; i3 < i2; i3++) {
            str = str + "    ";
        }
        Log.v(f251k, str + "current group is :" + dVar.getGroupName() + " rotation is " + dVar.f271c);
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("matrix is :");
        sb.append(dVar.getLocalMatrix().toString());
        Log.v(f251k, sb.toString());
        for (int i4 = 0; i4 < dVar.f270b.size(); i4++) {
            e eVar = dVar.f270b.get(i4);
            if (eVar instanceof d) {
                a((d) eVar, i2 + 1);
            } else {
                ((f) eVar).a(i2 + 1);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(boolean z) {
        this.f256f = z;
    }
}

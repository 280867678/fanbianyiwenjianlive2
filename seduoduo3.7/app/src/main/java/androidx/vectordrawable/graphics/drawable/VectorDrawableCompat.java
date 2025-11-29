package androidx.vectordrawable.graphics.drawable;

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
import androidx.collection.ArrayMap;
import androidx.core.content.res.ComplexColorCompat;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.content.res.TypedArrayUtils;
import androidx.core.graphics.PathParser;
import androidx.core.graphics.drawable.DrawableCompat;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes.dex */
public class VectorDrawableCompat extends VectorDrawableCommon {

    /* renamed from: b */
    public static final PorterDuff.Mode f6231b = PorterDuff.Mode.SRC_IN;

    /* renamed from: c */
    public VectorDrawableCompatState f6232c;

    /* renamed from: d */
    public PorterDuffColorFilter f6233d;

    /* renamed from: e */
    public ColorFilter f6234e;

    /* renamed from: f */
    public boolean f6235f;

    /* renamed from: g */
    public boolean f6236g;

    /* renamed from: h */
    public Drawable.ConstantState f6237h;

    /* renamed from: i */
    public final float[] f6238i;

    /* renamed from: j */
    public final Matrix f6239j;

    /* renamed from: k */
    public final Rect f6240k;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class VClipPath extends VPath {
        public VClipPath() {
        }

        /* renamed from: a */
        public void m36359a(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            if (TypedArrayUtils.m40060a(xmlPullParser, "pathData")) {
                TypedArray a = TypedArrayUtils.m40068a(resources, theme, attributeSet, AndroidResources.f6205d);
                m36358a(a, xmlPullParser);
                a.recycle();
            }
        }

        @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.VPath
        /* renamed from: b */
        public boolean mo36347b() {
            return true;
        }

        public VClipPath(VClipPath vClipPath) {
            super(vClipPath);
        }

        /* renamed from: a */
        public final void m36358a(TypedArray typedArray, XmlPullParser xmlPullParser) {
            String string = typedArray.getString(0);
            if (string != null) {
                this.f6267b = string;
            }
            String string2 = typedArray.getString(1);
            if (string2 != null) {
                this.f6266a = PathParser.m40040a(string2);
            }
            this.f6268c = TypedArrayUtils.m40058b(typedArray, xmlPullParser, "fillType", 2, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static abstract class VObject {
        public VObject() {
        }

        /* renamed from: a */
        public boolean mo36350a() {
            return false;
        }

        /* renamed from: a */
        public boolean mo36349a(int[] iArr) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class VectorDrawableCompatState extends Drawable.ConstantState {

        /* renamed from: a */
        public int f6287a;

        /* renamed from: b */
        public VPathRenderer f6288b;

        /* renamed from: c */
        public ColorStateList f6289c;

        /* renamed from: d */
        public PorterDuff.Mode f6290d;

        /* renamed from: e */
        public boolean f6291e;

        /* renamed from: f */
        public Bitmap f6292f;

        /* renamed from: g */
        public ColorStateList f6293g;

        /* renamed from: h */
        public PorterDuff.Mode f6294h;

        /* renamed from: i */
        public int f6295i;

        /* renamed from: j */
        public boolean f6296j;

        /* renamed from: k */
        public boolean f6297k;

        /* renamed from: l */
        public Paint f6298l;

        public VectorDrawableCompatState(VectorDrawableCompatState vectorDrawableCompatState) {
            this.f6289c = null;
            this.f6290d = VectorDrawableCompat.f6231b;
            if (vectorDrawableCompatState != null) {
                this.f6287a = vectorDrawableCompatState.f6287a;
                this.f6288b = new VPathRenderer(vectorDrawableCompatState.f6288b);
                Paint paint = vectorDrawableCompatState.f6288b.f6275f;
                if (paint != null) {
                    this.f6288b.f6275f = new Paint(paint);
                }
                Paint paint2 = vectorDrawableCompatState.f6288b.f6274e;
                if (paint2 != null) {
                    this.f6288b.f6274e = new Paint(paint2);
                }
                this.f6289c = vectorDrawableCompatState.f6289c;
                this.f6290d = vectorDrawableCompatState.f6290d;
                this.f6291e = vectorDrawableCompatState.f6291e;
            }
        }

        /* renamed from: a */
        public void m36337a(Canvas canvas, ColorFilter colorFilter, Rect rect) {
            canvas.drawBitmap(this.f6292f, (Rect) null, rect, m36336a(colorFilter));
        }

        /* renamed from: b */
        public boolean m36334b() {
            return this.f6288b.getRootAlpha() < 255;
        }

        /* renamed from: c */
        public void m36331c(int i, int i2) {
            this.f6292f.eraseColor(0);
            this.f6288b.m36344a(new Canvas(this.f6292f), i, i2, (ColorFilter) null);
        }

        /* renamed from: d */
        public void m36330d() {
            this.f6293g = this.f6289c;
            this.f6294h = this.f6290d;
            this.f6295i = this.f6288b.getRootAlpha();
            this.f6296j = this.f6291e;
            this.f6297k = false;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f6287a;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public Drawable newDrawable() {
            return new VectorDrawableCompat(this);
        }

        /* renamed from: b */
        public void m36333b(int i, int i2) {
            if (this.f6292f == null || !m36338a(i, i2)) {
                this.f6292f = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                this.f6297k = true;
            }
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public Drawable newDrawable(Resources resources) {
            return new VectorDrawableCompat(this);
        }

        /* renamed from: a */
        public Paint m36336a(ColorFilter colorFilter) {
            if (!m36334b() && colorFilter == null) {
                return null;
            }
            if (this.f6298l == null) {
                this.f6298l = new Paint();
                this.f6298l.setFilterBitmap(true);
            }
            this.f6298l.setAlpha(this.f6288b.getRootAlpha());
            this.f6298l.setColorFilter(colorFilter);
            return this.f6298l;
        }

        /* renamed from: c */
        public boolean m36332c() {
            return this.f6288b.m36346a();
        }

        /* renamed from: a */
        public boolean m36338a(int i, int i2) {
            return i == this.f6292f.getWidth() && i2 == this.f6292f.getHeight();
        }

        /* renamed from: a */
        public boolean m36339a() {
            return !this.f6297k && this.f6293g == this.f6289c && this.f6294h == this.f6290d && this.f6296j == this.f6291e && this.f6295i == this.f6288b.getRootAlpha();
        }

        public VectorDrawableCompatState() {
            this.f6289c = null;
            this.f6290d = VectorDrawableCompat.f6231b;
            this.f6288b = new VPathRenderer();
        }

        /* renamed from: a */
        public boolean m36335a(int[] iArr) {
            boolean a = this.f6288b.m36340a(iArr);
            this.f6297k |= a;
            return a;
        }
    }

    public VectorDrawableCompat() {
        this.f6236g = true;
        this.f6238i = new float[9];
        this.f6239j = new Matrix();
        this.f6240k = new Rect();
        this.f6232c = new VectorDrawableCompatState();
    }

    public static VectorDrawableCompat createFromXmlInner(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        VectorDrawableCompat vectorDrawableCompat = new VectorDrawableCompat();
        vectorDrawableCompat.inflate(resources, xmlPullParser, attributeSet, theme);
        return vectorDrawableCompat;
    }

    /* renamed from: a */
    public Object m36361a(String str) {
        return this.f6232c.f6288b.f6286q.get(str);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        Drawable drawable = this.f6230a;
        if (drawable == null) {
            return false;
        }
        DrawableCompat.m39970a(drawable);
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.f6230a;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        copyBounds(this.f6240k);
        if (this.f6240k.width() > 0 && this.f6240k.height() > 0) {
            ColorFilter colorFilter = this.f6234e;
            if (colorFilter == null) {
                colorFilter = this.f6233d;
            }
            canvas.getMatrix(this.f6239j);
            this.f6239j.getValues(this.f6238i);
            float abs = Math.abs(this.f6238i[0]);
            float abs2 = Math.abs(this.f6238i[4]);
            float abs3 = Math.abs(this.f6238i[1]);
            float abs4 = Math.abs(this.f6238i[3]);
            if (!(abs3 == 0.0f && abs4 == 0.0f)) {
                abs = 1.0f;
                abs2 = 1.0f;
            }
            int min = Math.min(2048, (int) (this.f6240k.width() * abs));
            int min2 = Math.min(2048, (int) (this.f6240k.height() * abs2));
            if (min > 0 && min2 > 0) {
                int save = canvas.save();
                Rect rect = this.f6240k;
                canvas.translate(rect.left, rect.top);
                if (m36368a()) {
                    canvas.translate(this.f6240k.width(), 0.0f);
                    canvas.scale(-1.0f, 1.0f);
                }
                this.f6240k.offsetTo(0, 0);
                this.f6232c.m36333b(min, min2);
                if (!this.f6236g) {
                    this.f6232c.m36331c(min, min2);
                } else if (!this.f6232c.m36339a()) {
                    this.f6232c.m36331c(min, min2);
                    this.f6232c.m36330d();
                }
                this.f6232c.m36337a(canvas, colorFilter, this.f6240k);
                canvas.restoreToCount(save);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        Drawable drawable = this.f6230a;
        if (drawable != null) {
            return DrawableCompat.m39959c(drawable);
        }
        return this.f6232c.f6288b.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        Drawable drawable = this.f6230a;
        if (drawable != null) {
            return drawable.getChangingConfigurations();
        }
        return super.getChangingConfigurations() | this.f6232c.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        Drawable drawable = this.f6230a;
        if (drawable != null) {
            return DrawableCompat.m39958d(drawable);
        }
        return this.f6234e;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        Drawable drawable = this.f6230a;
        if (drawable != null && Build.VERSION.SDK_INT >= 24) {
            return new VectorDrawableDelegateState(drawable.getConstantState());
        }
        this.f6232c.f6287a = getChangingConfigurations();
        return this.f6232c;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        Drawable drawable = this.f6230a;
        if (drawable != null) {
            return drawable.getIntrinsicHeight();
        }
        return (int) this.f6232c.f6288b.f6280k;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Drawable drawable = this.f6230a;
        if (drawable != null) {
            return drawable.getIntrinsicWidth();
        }
        return (int) this.f6232c.f6288b.f6279j;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f6230a;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        Drawable drawable = this.f6230a;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        Drawable drawable = this.f6230a;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        Drawable drawable = this.f6230a;
        if (drawable != null) {
            return DrawableCompat.m39956f(drawable);
        }
        return this.f6232c.f6291e;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        VectorDrawableCompatState vectorDrawableCompatState;
        ColorStateList colorStateList;
        Drawable drawable = this.f6230a;
        if (drawable != null) {
            return drawable.isStateful();
        }
        return super.isStateful() || ((vectorDrawableCompatState = this.f6232c) != null && (vectorDrawableCompatState.m36332c() || ((colorStateList = this.f6232c.f6289c) != null && colorStateList.isStateful())));
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        Drawable drawable = this.f6230a;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.f6235f && super.mutate() == this) {
            this.f6232c = new VectorDrawableCompatState(this.f6232c);
            this.f6235f = true;
        }
        return this;
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        Drawable drawable = this.f6230a;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        PorterDuff.Mode mode;
        Drawable drawable = this.f6230a;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        boolean z = false;
        VectorDrawableCompatState vectorDrawableCompatState = this.f6232c;
        ColorStateList colorStateList = vectorDrawableCompatState.f6289c;
        if (!(colorStateList == null || (mode = vectorDrawableCompatState.f6290d) == null)) {
            this.f6233d = m36362a(this.f6233d, colorStateList, mode);
            invalidateSelf();
            z = true;
        }
        if (!vectorDrawableCompatState.m36332c() || !vectorDrawableCompatState.m36335a(iArr)) {
            return z;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void scheduleSelf(Runnable runnable, long j) {
        Drawable drawable = this.f6230a;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j);
        } else {
            super.scheduleSelf(runnable, j);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        Drawable drawable = this.f6230a;
        if (drawable != null) {
            drawable.setAlpha(i);
        } else if (this.f6232c.f6288b.getRootAlpha() != i) {
            this.f6232c.f6288b.setRootAlpha(i);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z) {
        Drawable drawable = this.f6230a;
        if (drawable != null) {
            DrawableCompat.m39962a(drawable, z);
        } else {
            this.f6232c.f6291e = z;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f6230a;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
            return;
        }
        this.f6234e = colorFilter;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public void setTint(int i) {
        Drawable drawable = this.f6230a;
        if (drawable != null) {
            DrawableCompat.m39960b(drawable, i);
        } else {
            setTintList(ColorStateList.valueOf(i));
        }
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f6230a;
        if (drawable != null) {
            DrawableCompat.m39966a(drawable, colorStateList);
            return;
        }
        VectorDrawableCompatState vectorDrawableCompatState = this.f6232c;
        if (vectorDrawableCompatState.f6289c != colorStateList) {
            vectorDrawableCompatState.f6289c = colorStateList;
            this.f6233d = m36362a(this.f6233d, colorStateList, vectorDrawableCompatState.f6290d);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f6230a;
        if (drawable != null) {
            DrawableCompat.m39963a(drawable, mode);
            return;
        }
        VectorDrawableCompatState vectorDrawableCompatState = this.f6232c;
        if (vectorDrawableCompatState.f6290d != mode) {
            vectorDrawableCompatState.f6290d = mode;
            this.f6233d = m36362a(this.f6233d, vectorDrawableCompatState.f6289c, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        Drawable drawable = this.f6230a;
        if (drawable != null) {
            return drawable.setVisible(z, z2);
        }
        return super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Drawable
    public void unscheduleSelf(Runnable runnable) {
        Drawable drawable = this.f6230a;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }

    /* loaded from: classes.dex */
    private static class VectorDrawableDelegateState extends Drawable.ConstantState {

        /* renamed from: a */
        public final Drawable.ConstantState f6299a;

        public VectorDrawableDelegateState(Drawable.ConstantState constantState) {
            this.f6299a = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            return this.f6299a.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f6299a.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            VectorDrawableCompat vectorDrawableCompat = new VectorDrawableCompat();
            vectorDrawableCompat.f6230a = (VectorDrawable) this.f6299a.newDrawable();
            return vectorDrawableCompat;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            VectorDrawableCompat vectorDrawableCompat = new VectorDrawableCompat();
            vectorDrawableCompat.f6230a = (VectorDrawable) this.f6299a.newDrawable(resources);
            return vectorDrawableCompat;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources, Resources.Theme theme) {
            VectorDrawableCompat vectorDrawableCompat = new VectorDrawableCompat();
            vectorDrawableCompat.f6230a = (VectorDrawable) this.f6299a.newDrawable(resources, theme);
            return vectorDrawableCompat;
        }
    }

    /* renamed from: a */
    public PorterDuffColorFilter m36362a(PorterDuffColorFilter porterDuffColorFilter, ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class VFullPath extends VPath {

        /* renamed from: e */
        public int[] f6241e;

        /* renamed from: f */
        public ComplexColorCompat f6242f;

        /* renamed from: g */
        public float f6243g;

        /* renamed from: h */
        public ComplexColorCompat f6244h;

        /* renamed from: i */
        public float f6245i;

        /* renamed from: j */
        public float f6246j;

        /* renamed from: k */
        public float f6247k;

        /* renamed from: l */
        public float f6248l;

        /* renamed from: m */
        public float f6249m;

        /* renamed from: n */
        public Paint.Cap f6250n;

        /* renamed from: o */
        public Paint.Join f6251o;

        /* renamed from: p */
        public float f6252p;

        public VFullPath() {
            this.f6243g = 0.0f;
            this.f6245i = 1.0f;
            this.f6246j = 1.0f;
            this.f6247k = 0.0f;
            this.f6248l = 1.0f;
            this.f6249m = 0.0f;
            this.f6250n = Paint.Cap.BUTT;
            this.f6251o = Paint.Join.MITER;
            this.f6252p = 4.0f;
        }

        /* renamed from: a */
        public final Paint.Cap m36357a(int i, Paint.Cap cap) {
            if (i == 0) {
                return Paint.Cap.BUTT;
            }
            if (i != 1) {
                return i != 2 ? cap : Paint.Cap.SQUARE;
            }
            return Paint.Cap.ROUND;
        }

        public float getFillAlpha() {
            return this.f6246j;
        }

        @ColorInt
        public int getFillColor() {
            return this.f6244h.m40119a();
        }

        public float getStrokeAlpha() {
            return this.f6245i;
        }

        @ColorInt
        public int getStrokeColor() {
            return this.f6242f.m40119a();
        }

        public float getStrokeWidth() {
            return this.f6243g;
        }

        public float getTrimPathEnd() {
            return this.f6248l;
        }

        public float getTrimPathOffset() {
            return this.f6249m;
        }

        public float getTrimPathStart() {
            return this.f6247k;
        }

        public void setFillAlpha(float f) {
            this.f6246j = f;
        }

        public void setFillColor(int i) {
            this.f6244h.m40112b(i);
        }

        public void setStrokeAlpha(float f) {
            this.f6245i = f;
        }

        public void setStrokeColor(int i) {
            this.f6242f.m40112b(i);
        }

        public void setStrokeWidth(float f) {
            this.f6243g = f;
        }

        public void setTrimPathEnd(float f) {
            this.f6248l = f;
        }

        public void setTrimPathOffset(float f) {
            this.f6249m = f;
        }

        public void setTrimPathStart(float f) {
            this.f6247k = f;
        }

        /* renamed from: a */
        public final Paint.Join m36356a(int i, Paint.Join join) {
            if (i == 0) {
                return Paint.Join.MITER;
            }
            if (i != 1) {
                return i != 2 ? join : Paint.Join.BEVEL;
            }
            return Paint.Join.ROUND;
        }

        /* renamed from: a */
        public void m36355a(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            TypedArray a = TypedArrayUtils.m40068a(resources, theme, attributeSet, AndroidResources.f6204c);
            m36354a(a, xmlPullParser, theme);
            a.recycle();
        }

        /* renamed from: a */
        public final void m36354a(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme) {
            this.f6241e = null;
            if (TypedArrayUtils.m40060a(xmlPullParser, "pathData")) {
                String string = typedArray.getString(0);
                if (string != null) {
                    this.f6267b = string;
                }
                String string2 = typedArray.getString(2);
                if (string2 != null) {
                    this.f6266a = PathParser.m40040a(string2);
                }
                this.f6244h = TypedArrayUtils.m40066a(typedArray, xmlPullParser, theme, "fillColor", 1, 0);
                this.f6246j = TypedArrayUtils.m40064a(typedArray, xmlPullParser, "fillAlpha", 12, this.f6246j);
                this.f6250n = m36357a(TypedArrayUtils.m40058b(typedArray, xmlPullParser, "strokeLineCap", 8, -1), this.f6250n);
                this.f6251o = m36356a(TypedArrayUtils.m40058b(typedArray, xmlPullParser, "strokeLineJoin", 9, -1), this.f6251o);
                this.f6252p = TypedArrayUtils.m40064a(typedArray, xmlPullParser, "strokeMiterLimit", 10, this.f6252p);
                this.f6242f = TypedArrayUtils.m40066a(typedArray, xmlPullParser, theme, "strokeColor", 3, 0);
                this.f6245i = TypedArrayUtils.m40064a(typedArray, xmlPullParser, "strokeAlpha", 11, this.f6245i);
                this.f6243g = TypedArrayUtils.m40064a(typedArray, xmlPullParser, "strokeWidth", 4, this.f6243g);
                this.f6248l = TypedArrayUtils.m40064a(typedArray, xmlPullParser, "trimPathEnd", 6, this.f6248l);
                this.f6249m = TypedArrayUtils.m40064a(typedArray, xmlPullParser, "trimPathOffset", 7, this.f6249m);
                this.f6247k = TypedArrayUtils.m40064a(typedArray, xmlPullParser, "trimPathStart", 5, this.f6247k);
                this.f6268c = TypedArrayUtils.m40058b(typedArray, xmlPullParser, "fillType", 13, this.f6268c);
            }
        }

        public VFullPath(VFullPath vFullPath) {
            super(vFullPath);
            this.f6243g = 0.0f;
            this.f6245i = 1.0f;
            this.f6246j = 1.0f;
            this.f6247k = 0.0f;
            this.f6248l = 1.0f;
            this.f6249m = 0.0f;
            this.f6250n = Paint.Cap.BUTT;
            this.f6251o = Paint.Join.MITER;
            this.f6252p = 4.0f;
            this.f6241e = vFullPath.f6241e;
            this.f6242f = vFullPath.f6242f;
            this.f6243g = vFullPath.f6243g;
            this.f6245i = vFullPath.f6245i;
            this.f6244h = vFullPath.f6244h;
            this.f6268c = vFullPath.f6268c;
            this.f6246j = vFullPath.f6246j;
            this.f6247k = vFullPath.f6247k;
            this.f6248l = vFullPath.f6248l;
            this.f6249m = vFullPath.f6249m;
            this.f6250n = vFullPath.f6250n;
            this.f6251o = vFullPath.f6251o;
            this.f6252p = vFullPath.f6252p;
        }

        @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.VObject
        /* renamed from: a */
        public boolean mo36350a() {
            return this.f6244h.m40109d() || this.f6242f.m40109d();
        }

        @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.VObject
        /* renamed from: a */
        public boolean mo36349a(int[] iArr) {
            return this.f6242f.m40114a(iArr) | this.f6244h.m40114a(iArr);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class VGroup extends VObject {

        /* renamed from: a */
        public final Matrix f6253a;

        /* renamed from: b */
        public final ArrayList<VObject> f6254b;

        /* renamed from: c */
        public float f6255c;

        /* renamed from: d */
        public float f6256d;

        /* renamed from: e */
        public float f6257e;

        /* renamed from: f */
        public float f6258f;

        /* renamed from: g */
        public float f6259g;

        /* renamed from: h */
        public float f6260h;

        /* renamed from: i */
        public float f6261i;

        /* renamed from: j */
        public final Matrix f6262j;

        /* renamed from: k */
        public int f6263k;

        /* renamed from: l */
        public int[] f6264l;

        /* renamed from: m */
        public String f6265m;

        public VGroup(VGroup vGroup, ArrayMap<String, Object> arrayMap) {
            super();
            VPath vPath;
            this.f6253a = new Matrix();
            this.f6254b = new ArrayList<>();
            this.f6255c = 0.0f;
            this.f6256d = 0.0f;
            this.f6257e = 0.0f;
            this.f6258f = 1.0f;
            this.f6259g = 1.0f;
            this.f6260h = 0.0f;
            this.f6261i = 0.0f;
            this.f6262j = new Matrix();
            this.f6265m = null;
            this.f6255c = vGroup.f6255c;
            this.f6256d = vGroup.f6256d;
            this.f6257e = vGroup.f6257e;
            this.f6258f = vGroup.f6258f;
            this.f6259g = vGroup.f6259g;
            this.f6260h = vGroup.f6260h;
            this.f6261i = vGroup.f6261i;
            this.f6264l = vGroup.f6264l;
            this.f6265m = vGroup.f6265m;
            this.f6263k = vGroup.f6263k;
            String str = this.f6265m;
            if (str != null) {
                arrayMap.put(str, this);
            }
            this.f6262j.set(vGroup.f6262j);
            ArrayList<VObject> arrayList = vGroup.f6254b;
            for (int i = 0; i < arrayList.size(); i++) {
                VObject vObject = arrayList.get(i);
                if (vObject instanceof VGroup) {
                    this.f6254b.add(new VGroup((VGroup) vObject, arrayMap));
                } else {
                    if (vObject instanceof VFullPath) {
                        vPath = new VFullPath((VFullPath) vObject);
                    } else if (vObject instanceof VClipPath) {
                        vPath = new VClipPath((VClipPath) vObject);
                    } else {
                        throw new IllegalStateException("Unknown object in the tree!");
                    }
                    this.f6254b.add(vPath);
                    String str2 = vPath.f6267b;
                    if (str2 != null) {
                        arrayMap.put(str2, vPath);
                    }
                }
            }
        }

        /* renamed from: a */
        public void m36353a(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            TypedArray a = TypedArrayUtils.m40068a(resources, theme, attributeSet, AndroidResources.f6203b);
            m36352a(a, xmlPullParser);
            a.recycle();
        }

        /* renamed from: b */
        public final void m36351b() {
            this.f6262j.reset();
            this.f6262j.postTranslate(-this.f6256d, -this.f6257e);
            this.f6262j.postScale(this.f6258f, this.f6259g);
            this.f6262j.postRotate(this.f6255c, 0.0f, 0.0f);
            this.f6262j.postTranslate(this.f6260h + this.f6256d, this.f6261i + this.f6257e);
        }

        public String getGroupName() {
            return this.f6265m;
        }

        public Matrix getLocalMatrix() {
            return this.f6262j;
        }

        public float getPivotX() {
            return this.f6256d;
        }

        public float getPivotY() {
            return this.f6257e;
        }

        public float getRotation() {
            return this.f6255c;
        }

        public float getScaleX() {
            return this.f6258f;
        }

        public float getScaleY() {
            return this.f6259g;
        }

        public float getTranslateX() {
            return this.f6260h;
        }

        public float getTranslateY() {
            return this.f6261i;
        }

        public void setPivotX(float f) {
            if (f != this.f6256d) {
                this.f6256d = f;
                m36351b();
            }
        }

        public void setPivotY(float f) {
            if (f != this.f6257e) {
                this.f6257e = f;
                m36351b();
            }
        }

        public void setRotation(float f) {
            if (f != this.f6255c) {
                this.f6255c = f;
                m36351b();
            }
        }

        public void setScaleX(float f) {
            if (f != this.f6258f) {
                this.f6258f = f;
                m36351b();
            }
        }

        public void setScaleY(float f) {
            if (f != this.f6259g) {
                this.f6259g = f;
                m36351b();
            }
        }

        public void setTranslateX(float f) {
            if (f != this.f6260h) {
                this.f6260h = f;
                m36351b();
            }
        }

        public void setTranslateY(float f) {
            if (f != this.f6261i) {
                this.f6261i = f;
                m36351b();
            }
        }

        /* renamed from: a */
        public final void m36352a(TypedArray typedArray, XmlPullParser xmlPullParser) {
            this.f6264l = null;
            this.f6255c = TypedArrayUtils.m40064a(typedArray, xmlPullParser, "rotation", 5, this.f6255c);
            this.f6256d = typedArray.getFloat(1, this.f6256d);
            this.f6257e = typedArray.getFloat(2, this.f6257e);
            this.f6258f = TypedArrayUtils.m40064a(typedArray, xmlPullParser, "scaleX", 3, this.f6258f);
            this.f6259g = TypedArrayUtils.m40064a(typedArray, xmlPullParser, "scaleY", 4, this.f6259g);
            this.f6260h = TypedArrayUtils.m40064a(typedArray, xmlPullParser, "translateX", 6, this.f6260h);
            this.f6261i = TypedArrayUtils.m40064a(typedArray, xmlPullParser, "translateY", 7, this.f6261i);
            String string = typedArray.getString(0);
            if (string != null) {
                this.f6265m = string;
            }
            m36351b();
        }

        @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.VObject
        /* renamed from: a */
        public boolean mo36350a() {
            for (int i = 0; i < this.f6254b.size(); i++) {
                if (this.f6254b.get(i).mo36350a()) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.VObject
        /* renamed from: a */
        public boolean mo36349a(int[] iArr) {
            boolean z = false;
            for (int i = 0; i < this.f6254b.size(); i++) {
                z |= this.f6254b.get(i).mo36349a(iArr);
            }
            return z;
        }

        public VGroup() {
            super();
            this.f6253a = new Matrix();
            this.f6254b = new ArrayList<>();
            this.f6255c = 0.0f;
            this.f6256d = 0.0f;
            this.f6257e = 0.0f;
            this.f6258f = 1.0f;
            this.f6259g = 1.0f;
            this.f6260h = 0.0f;
            this.f6261i = 0.0f;
            this.f6262j = new Matrix();
            this.f6265m = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static abstract class VPath extends VObject {

        /* renamed from: a */
        public PathParser.PathDataNode[] f6266a;

        /* renamed from: b */
        public String f6267b;

        /* renamed from: c */
        public int f6268c;

        /* renamed from: d */
        public int f6269d;

        public VPath() {
            super();
            this.f6266a = null;
            this.f6268c = 0;
        }

        /* renamed from: a */
        public void m36348a(Path path) {
            path.reset();
            PathParser.PathDataNode[] pathDataNodeArr = this.f6266a;
            if (pathDataNodeArr != null) {
                PathParser.PathDataNode.m40026a(pathDataNodeArr, path);
            }
        }

        /* renamed from: b */
        public boolean mo36347b() {
            return false;
        }

        public PathParser.PathDataNode[] getPathData() {
            return this.f6266a;
        }

        public String getPathName() {
            return this.f6267b;
        }

        public void setPathData(PathParser.PathDataNode[] pathDataNodeArr) {
            if (!PathParser.m40034a(this.f6266a, pathDataNodeArr)) {
                this.f6266a = PathParser.m40035a(pathDataNodeArr);
            } else {
                PathParser.m40032b(this.f6266a, pathDataNodeArr);
            }
        }

        public VPath(VPath vPath) {
            super();
            this.f6266a = null;
            this.f6268c = 0;
            this.f6267b = vPath.f6267b;
            this.f6269d = vPath.f6269d;
            this.f6266a = PathParser.m40035a(vPath.f6266a);
        }
    }

    @Nullable
    /* renamed from: a */
    public static VectorDrawableCompat m36365a(@NonNull Resources resources, @DrawableRes int i, @Nullable Resources.Theme theme) {
        int next;
        if (Build.VERSION.SDK_INT >= 24) {
            VectorDrawableCompat vectorDrawableCompat = new VectorDrawableCompat();
            vectorDrawableCompat.f6230a = ResourcesCompat.m40076a(resources, i, theme);
            vectorDrawableCompat.f6237h = new VectorDrawableDelegateState(vectorDrawableCompat.f6230a.getConstantState());
            return vectorDrawableCompat;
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
        } catch (IOException e) {
            Log.e("VectorDrawableCompat", "parser error", e);
            return null;
        } catch (XmlPullParserException e2) {
            Log.e("VectorDrawableCompat", "parser error", e2);
            return null;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        Drawable drawable = this.f6230a;
        if (drawable != null) {
            DrawableCompat.m39964a(drawable, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        VectorDrawableCompatState vectorDrawableCompatState = this.f6232c;
        vectorDrawableCompatState.f6288b = new VPathRenderer();
        TypedArray a = TypedArrayUtils.m40068a(resources, theme, attributeSet, AndroidResources.f6202a);
        m36363a(a, xmlPullParser, theme);
        a.recycle();
        vectorDrawableCompatState.f6287a = getChangingConfigurations();
        vectorDrawableCompatState.f6297k = true;
        m36364a(resources, xmlPullParser, attributeSet, theme);
        this.f6233d = m36362a(this.f6233d, vectorDrawableCompatState.f6289c, vectorDrawableCompatState.f6290d);
    }

    public VectorDrawableCompat(@NonNull VectorDrawableCompatState vectorDrawableCompatState) {
        this.f6236g = true;
        this.f6238i = new float[9];
        this.f6239j = new Matrix();
        this.f6240k = new Rect();
        this.f6232c = vectorDrawableCompatState;
        this.f6233d = m36362a(this.f6233d, vectorDrawableCompatState.f6289c, vectorDrawableCompatState.f6290d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class VPathRenderer {

        /* renamed from: a */
        public static final Matrix f6270a = new Matrix();

        /* renamed from: b */
        public final Path f6271b;

        /* renamed from: c */
        public final Path f6272c;

        /* renamed from: d */
        public final Matrix f6273d;

        /* renamed from: e */
        public Paint f6274e;

        /* renamed from: f */
        public Paint f6275f;

        /* renamed from: g */
        public PathMeasure f6276g;

        /* renamed from: h */
        public int f6277h;

        /* renamed from: i */
        public final VGroup f6278i;

        /* renamed from: j */
        public float f6279j;

        /* renamed from: k */
        public float f6280k;

        /* renamed from: l */
        public float f6281l;

        /* renamed from: m */
        public float f6282m;

        /* renamed from: n */
        public int f6283n;

        /* renamed from: o */
        public String f6284o;

        /* renamed from: p */
        public Boolean f6285p;

        /* renamed from: q */
        public final ArrayMap<String, Object> f6286q;

        public VPathRenderer() {
            this.f6273d = new Matrix();
            this.f6279j = 0.0f;
            this.f6280k = 0.0f;
            this.f6281l = 0.0f;
            this.f6282m = 0.0f;
            this.f6283n = 255;
            this.f6284o = null;
            this.f6285p = null;
            this.f6286q = new ArrayMap<>();
            this.f6278i = new VGroup();
            this.f6271b = new Path();
            this.f6272c = new Path();
        }

        /* renamed from: a */
        public static float m36345a(float f, float f2, float f3, float f4) {
            return (f * f4) - (f2 * f3);
        }

        /* renamed from: a */
        public final void m36342a(VGroup vGroup, Matrix matrix, Canvas canvas, int i, int i2, ColorFilter colorFilter) {
            vGroup.f6253a.set(matrix);
            vGroup.f6253a.preConcat(vGroup.f6262j);
            canvas.save();
            for (int i3 = 0; i3 < vGroup.f6254b.size(); i3++) {
                VObject vObject = vGroup.f6254b.get(i3);
                if (vObject instanceof VGroup) {
                    m36342a((VGroup) vObject, vGroup.f6253a, canvas, i, i2, colorFilter);
                } else if (vObject instanceof VPath) {
                    m36341a(vGroup, (VPath) vObject, canvas, i, i2, colorFilter);
                }
            }
            canvas.restore();
        }

        public float getAlpha() {
            return getRootAlpha() / 255.0f;
        }

        public int getRootAlpha() {
            return this.f6283n;
        }

        public void setAlpha(float f) {
            setRootAlpha((int) (f * 255.0f));
        }

        public void setRootAlpha(int i) {
            this.f6283n = i;
        }

        /* renamed from: a */
        public void m36344a(Canvas canvas, int i, int i2, ColorFilter colorFilter) {
            m36342a(this.f6278i, f6270a, canvas, i, i2, colorFilter);
        }

        public VPathRenderer(VPathRenderer vPathRenderer) {
            this.f6273d = new Matrix();
            this.f6279j = 0.0f;
            this.f6280k = 0.0f;
            this.f6281l = 0.0f;
            this.f6282m = 0.0f;
            this.f6283n = 255;
            this.f6284o = null;
            this.f6285p = null;
            this.f6286q = new ArrayMap<>();
            this.f6278i = new VGroup(vPathRenderer.f6278i, this.f6286q);
            this.f6271b = new Path(vPathRenderer.f6271b);
            this.f6272c = new Path(vPathRenderer.f6272c);
            this.f6279j = vPathRenderer.f6279j;
            this.f6280k = vPathRenderer.f6280k;
            this.f6281l = vPathRenderer.f6281l;
            this.f6282m = vPathRenderer.f6282m;
            this.f6277h = vPathRenderer.f6277h;
            this.f6283n = vPathRenderer.f6283n;
            this.f6284o = vPathRenderer.f6284o;
            String str = vPathRenderer.f6284o;
            if (str != null) {
                this.f6286q.put(str, this);
            }
            this.f6285p = vPathRenderer.f6285p;
        }

        /* renamed from: a */
        public final void m36341a(VGroup vGroup, VPath vPath, Canvas canvas, int i, int i2, ColorFilter colorFilter) {
            float f = i / this.f6281l;
            float f2 = i2 / this.f6282m;
            float min = Math.min(f, f2);
            Matrix matrix = vGroup.f6253a;
            this.f6273d.set(matrix);
            this.f6273d.postScale(f, f2);
            float a = m36343a(matrix);
            if (a != 0.0f) {
                vPath.m36348a(this.f6271b);
                Path path = this.f6271b;
                this.f6272c.reset();
                if (vPath.mo36347b()) {
                    this.f6272c.setFillType(vPath.f6268c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                    this.f6272c.addPath(path, this.f6273d);
                    canvas.clipPath(this.f6272c);
                    return;
                }
                VFullPath vFullPath = (VFullPath) vPath;
                if (!(vFullPath.f6247k == 0.0f && vFullPath.f6248l == 1.0f)) {
                    float f3 = vFullPath.f6247k;
                    float f4 = vFullPath.f6249m;
                    float f5 = (f3 + f4) % 1.0f;
                    float f6 = (vFullPath.f6248l + f4) % 1.0f;
                    if (this.f6276g == null) {
                        this.f6276g = new PathMeasure();
                    }
                    this.f6276g.setPath(this.f6271b, false);
                    float length = this.f6276g.getLength();
                    float f7 = f5 * length;
                    float f8 = f6 * length;
                    path.reset();
                    if (f7 > f8) {
                        this.f6276g.getSegment(f7, length, path, true);
                        this.f6276g.getSegment(0.0f, f8, path, true);
                    } else {
                        this.f6276g.getSegment(f7, f8, path, true);
                    }
                    path.rLineTo(0.0f, 0.0f);
                }
                this.f6272c.addPath(path, this.f6273d);
                if (vFullPath.f6244h.m40108e()) {
                    ComplexColorCompat complexColorCompat = vFullPath.f6244h;
                    if (this.f6275f == null) {
                        this.f6275f = new Paint(1);
                        this.f6275f.setStyle(Paint.Style.FILL);
                    }
                    Paint paint = this.f6275f;
                    if (complexColorCompat.m40110c()) {
                        Shader b = complexColorCompat.m40113b();
                        b.setLocalMatrix(this.f6273d);
                        paint.setShader(b);
                        paint.setAlpha(Math.round(vFullPath.f6246j * 255.0f));
                    } else {
                        paint.setShader(null);
                        paint.setAlpha(255);
                        paint.setColor(VectorDrawableCompat.m36367a(complexColorCompat.m40119a(), vFullPath.f6246j));
                    }
                    paint.setColorFilter(colorFilter);
                    this.f6272c.setFillType(vFullPath.f6268c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                    canvas.drawPath(this.f6272c, paint);
                }
                if (vFullPath.f6242f.m40108e()) {
                    ComplexColorCompat complexColorCompat2 = vFullPath.f6242f;
                    if (this.f6274e == null) {
                        this.f6274e = new Paint(1);
                        this.f6274e.setStyle(Paint.Style.STROKE);
                    }
                    Paint paint2 = this.f6274e;
                    Paint.Join join = vFullPath.f6251o;
                    if (join != null) {
                        paint2.setStrokeJoin(join);
                    }
                    Paint.Cap cap = vFullPath.f6250n;
                    if (cap != null) {
                        paint2.setStrokeCap(cap);
                    }
                    paint2.setStrokeMiter(vFullPath.f6252p);
                    if (complexColorCompat2.m40110c()) {
                        Shader b2 = complexColorCompat2.m40113b();
                        b2.setLocalMatrix(this.f6273d);
                        paint2.setShader(b2);
                        paint2.setAlpha(Math.round(vFullPath.f6245i * 255.0f));
                    } else {
                        paint2.setShader(null);
                        paint2.setAlpha(255);
                        paint2.setColor(VectorDrawableCompat.m36367a(complexColorCompat2.m40119a(), vFullPath.f6245i));
                    }
                    paint2.setColorFilter(colorFilter);
                    paint2.setStrokeWidth(vFullPath.f6243g * min * a);
                    canvas.drawPath(this.f6272c, paint2);
                }
            }
        }

        /* renamed from: a */
        public final float m36343a(Matrix matrix) {
            float[] fArr = {0.0f, 1.0f, 1.0f, 0.0f};
            matrix.mapVectors(fArr);
            float a = m36345a(fArr[0], fArr[1], fArr[2], fArr[3]);
            float max = Math.max((float) Math.hypot(fArr[0], fArr[1]), (float) Math.hypot(fArr[2], fArr[3]));
            if (max > 0.0f) {
                return Math.abs(a) / max;
            }
            return 0.0f;
        }

        /* renamed from: a */
        public boolean m36346a() {
            if (this.f6285p == null) {
                this.f6285p = Boolean.valueOf(this.f6278i.mo36350a());
            }
            return this.f6285p.booleanValue();
        }

        /* renamed from: a */
        public boolean m36340a(int[] iArr) {
            return this.f6278i.mo36349a(iArr);
        }
    }

    /* renamed from: a */
    public static int m36367a(int i, float f) {
        return (i & 16777215) | (((int) (Color.alpha(i) * f)) << 24);
    }

    /* renamed from: a */
    public static PorterDuff.Mode m36366a(int i, PorterDuff.Mode mode) {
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

    /* renamed from: a */
    public final void m36363a(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme) throws XmlPullParserException {
        VectorDrawableCompatState vectorDrawableCompatState = this.f6232c;
        VPathRenderer vPathRenderer = vectorDrawableCompatState.f6288b;
        vectorDrawableCompatState.f6290d = m36366a(TypedArrayUtils.m40058b(typedArray, xmlPullParser, "tintMode", 6, -1), PorterDuff.Mode.SRC_IN);
        ColorStateList a = TypedArrayUtils.m40067a(typedArray, xmlPullParser, theme, "tint", 1);
        if (a != null) {
            vectorDrawableCompatState.f6289c = a;
        }
        vectorDrawableCompatState.f6291e = TypedArrayUtils.m40062a(typedArray, xmlPullParser, "autoMirrored", 5, vectorDrawableCompatState.f6291e);
        vPathRenderer.f6281l = TypedArrayUtils.m40064a(typedArray, xmlPullParser, "viewportWidth", 7, vPathRenderer.f6281l);
        vPathRenderer.f6282m = TypedArrayUtils.m40064a(typedArray, xmlPullParser, "viewportHeight", 8, vPathRenderer.f6282m);
        if (vPathRenderer.f6281l <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        } else if (vPathRenderer.f6282m > 0.0f) {
            vPathRenderer.f6279j = typedArray.getDimension(3, vPathRenderer.f6279j);
            vPathRenderer.f6280k = typedArray.getDimension(2, vPathRenderer.f6280k);
            if (vPathRenderer.f6279j <= 0.0f) {
                throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires width > 0");
            } else if (vPathRenderer.f6280k > 0.0f) {
                vPathRenderer.setAlpha(TypedArrayUtils.m40064a(typedArray, xmlPullParser, "alpha", 4, vPathRenderer.getAlpha()));
                String string = typedArray.getString(0);
                if (string != null) {
                    vPathRenderer.f6284o = string;
                    vPathRenderer.f6286q.put(string, vPathRenderer);
                }
            } else {
                throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires height > 0");
            }
        } else {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        }
    }

    /* renamed from: a */
    public final void m36364a(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        VectorDrawableCompatState vectorDrawableCompatState = this.f6232c;
        VPathRenderer vPathRenderer = vectorDrawableCompatState.f6288b;
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(vPathRenderer.f6278i);
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        boolean z = true;
        while (eventType != 1 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                VGroup vGroup = (VGroup) arrayDeque.peek();
                if ("path".equals(name)) {
                    VFullPath vFullPath = new VFullPath();
                    vFullPath.m36355a(resources, attributeSet, theme, xmlPullParser);
                    vGroup.f6254b.add(vFullPath);
                    if (vFullPath.getPathName() != null) {
                        vPathRenderer.f6286q.put(vFullPath.getPathName(), vFullPath);
                    }
                    z = false;
                    vectorDrawableCompatState.f6287a = vFullPath.f6269d | vectorDrawableCompatState.f6287a;
                } else if ("clip-path".equals(name)) {
                    VClipPath vClipPath = new VClipPath();
                    vClipPath.m36359a(resources, attributeSet, theme, xmlPullParser);
                    vGroup.f6254b.add(vClipPath);
                    if (vClipPath.getPathName() != null) {
                        vPathRenderer.f6286q.put(vClipPath.getPathName(), vClipPath);
                    }
                    vectorDrawableCompatState.f6287a = vClipPath.f6269d | vectorDrawableCompatState.f6287a;
                } else if ("group".equals(name)) {
                    VGroup vGroup2 = new VGroup();
                    vGroup2.m36353a(resources, attributeSet, theme, xmlPullParser);
                    vGroup.f6254b.add(vGroup2);
                    arrayDeque.push(vGroup2);
                    if (vGroup2.getGroupName() != null) {
                        vPathRenderer.f6286q.put(vGroup2.getGroupName(), vGroup2);
                    }
                    vectorDrawableCompatState.f6287a = vGroup2.f6263k | vectorDrawableCompatState.f6287a;
                }
            } else if (eventType == 3 && "group".equals(xmlPullParser.getName())) {
                arrayDeque.pop();
            }
            eventType = xmlPullParser.next();
        }
        if (z) {
            throw new XmlPullParserException("no path defined");
        }
    }

    /* renamed from: a */
    public void m36360a(boolean z) {
        this.f6236g = z;
    }

    /* renamed from: a */
    public final boolean m36368a() {
        return Build.VERSION.SDK_INT >= 17 && isAutoMirrored() && DrawableCompat.m39957e(this) == 1;
    }
}

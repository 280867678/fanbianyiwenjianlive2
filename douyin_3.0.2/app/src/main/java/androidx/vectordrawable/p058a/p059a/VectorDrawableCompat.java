package androidx.vectordrawable.p058a.p059a;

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
import androidx.core.content.res.ComplexColorCompat;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.content.res.TypedArrayUtils;
import androidx.core.graphics.PathParser;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewCompat;
import androidx.p013b.ArrayMap;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* renamed from: androidx.vectordrawable.a.a.i */
/* loaded from: classes.dex */
public class VectorDrawableCompat extends VectorDrawableCommon {

    /* renamed from: a */
    static final String f7631a = "VectorDrawableCompat";

    /* renamed from: b */
    static final PorterDuff.Mode f7632b = PorterDuff.Mode.SRC_IN;

    /* renamed from: c */
    private static final String f7633c = "clip-path";

    /* renamed from: e */
    private static final String f7634e = "group";

    /* renamed from: f */
    private static final String f7635f = "path";

    /* renamed from: g */
    private static final String f7636g = "vector";

    /* renamed from: h */
    private static final int f7637h = 0;

    /* renamed from: i */
    private static final int f7638i = 1;

    /* renamed from: j */
    private static final int f7639j = 2;

    /* renamed from: k */
    private static final int f7640k = 0;

    /* renamed from: l */
    private static final int f7641l = 1;

    /* renamed from: m */
    private static final int f7642m = 2;

    /* renamed from: n */
    private static final int f7643n = 2048;

    /* renamed from: o */
    private static final boolean f7644o = false;

    /* renamed from: p */
    private C1058g f7645p;

    /* renamed from: q */
    private PorterDuffColorFilter f7646q;

    /* renamed from: r */
    private ColorFilter f7647r;

    /* renamed from: s */
    private boolean f7648s;

    /* renamed from: t */
    private boolean f7649t;

    /* renamed from: u */
    private Drawable.ConstantState f7650u;

    /* renamed from: v */
    private final float[] f7651v;

    /* renamed from: w */
    private final Matrix f7652w;

    /* renamed from: x */
    private final Rect f7653x;

    @Override // androidx.vectordrawable.p058a.p059a.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void applyTheme(Resources.Theme theme) {
        super.applyTheme(theme);
    }

    @Override // androidx.vectordrawable.p058a.p059a.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void clearColorFilter() {
        super.clearColorFilter();
    }

    @Override // androidx.vectordrawable.p058a.p059a.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override // androidx.vectordrawable.p058a.p059a.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    @Override // androidx.vectordrawable.p058a.p059a.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumWidth() {
        return super.getMinimumWidth();
    }

    @Override // androidx.vectordrawable.p058a.p059a.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean getPadding(Rect rect) {
        return super.getPadding(rect);
    }

    @Override // androidx.vectordrawable.p058a.p059a.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int[] getState() {
        return super.getState();
    }

    @Override // androidx.vectordrawable.p058a.p059a.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Region getTransparentRegion() {
        return super.getTransparentRegion();
    }

    @Override // androidx.vectordrawable.p058a.p059a.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void jumpToCurrentState() {
        super.jumpToCurrentState();
    }

    @Override // androidx.vectordrawable.p058a.p059a.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setChangingConfigurations(int i) {
        super.setChangingConfigurations(i);
    }

    @Override // androidx.vectordrawable.p058a.p059a.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(int i, PorterDuff.Mode mode) {
        super.setColorFilter(i, mode);
    }

    @Override // androidx.vectordrawable.p058a.p059a.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setFilterBitmap(boolean z) {
        super.setFilterBitmap(z);
    }

    @Override // androidx.vectordrawable.p058a.p059a.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspot(float f, float f2) {
        super.setHotspot(f, f2);
    }

    @Override // androidx.vectordrawable.p058a.p059a.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspotBounds(int i, int i2, int i3, int i4) {
        super.setHotspotBounds(i, i2, i3, i4);
    }

    @Override // androidx.vectordrawable.p058a.p059a.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setState(int[] iArr) {
        return super.setState(iArr);
    }

    VectorDrawableCompat() {
        this.f7649t = true;
        this.f7651v = new float[9];
        this.f7652w = new Matrix();
        this.f7653x = new Rect();
        this.f7645p = new C1058g();
    }

    VectorDrawableCompat(@NonNull C1058g gVar) {
        this.f7649t = true;
        this.f7651v = new float[9];
        this.f7652w = new Matrix();
        this.f7653x = new Rect();
        this.f7645p = gVar;
        this.f7646q = m31340a(this.f7646q, gVar.f7703c, gVar.f7704d);
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (this.f7630d != null) {
            this.f7630d.mutate();
            return this;
        }
        if (!this.f7648s && super.mutate() == this) {
            this.f7645p = new C1058g(this.f7645p);
            this.f7648s = true;
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public Object m31338a(String str) {
        return this.f7645p.f7702b.f7695k.get(str);
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        if (this.f7630d != null && Build.VERSION.SDK_INT >= 24) {
            return new C1059h(this.f7630d.getConstantState());
        }
        this.f7645p.f7701a = getChangingConfigurations();
        return this.f7645p;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.f7630d != null) {
            this.f7630d.draw(canvas);
            return;
        }
        copyBounds(this.f7653x);
        if (this.f7653x.width() > 0 && this.f7653x.height() > 0) {
            ColorFilter colorFilter = this.f7647r;
            if (colorFilter == null) {
                colorFilter = this.f7646q;
            }
            canvas.getMatrix(this.f7652w);
            this.f7652w.getValues(this.f7651v);
            float abs = Math.abs(this.f7651v[0]);
            float abs2 = Math.abs(this.f7651v[4]);
            float abs3 = Math.abs(this.f7651v[1]);
            float abs4 = Math.abs(this.f7651v[3]);
            if (!(abs3 == 0.0f && abs4 == 0.0f)) {
                abs = 1.0f;
                abs2 = 1.0f;
            }
            int min = Math.min(2048, (int) (this.f7653x.width() * abs));
            int min2 = Math.min(2048, (int) (this.f7653x.height() * abs2));
            if (min > 0 && min2 > 0) {
                int save = canvas.save();
                canvas.translate(this.f7653x.left, this.f7653x.top);
                if (m31336b()) {
                    canvas.translate(this.f7653x.width(), 0.0f);
                    canvas.scale(-1.0f, 1.0f);
                }
                this.f7653x.offsetTo(0, 0);
                this.f7645p.m31304b(min, min2);
                if (!this.f7649t) {
                    this.f7645p.m31309a(min, min2);
                } else if (!this.f7645p.m31305b()) {
                    this.f7645p.m31309a(min, min2);
                    this.f7645p.m31303c();
                }
                this.f7645p.m31308a(canvas, colorFilter, this.f7653x);
                canvas.restoreToCount(save);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        if (this.f7630d != null) {
            return DrawableCompat.m35681c(this.f7630d);
        }
        return this.f7645p.f7702b.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (this.f7630d != null) {
            this.f7630d.setAlpha(i);
        } else if (this.f7645p.f7702b.getRootAlpha() != i) {
            this.f7645p.f7702b.setRootAlpha(i);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        if (this.f7630d != null) {
            this.f7630d.setColorFilter(colorFilter);
            return;
        }
        this.f7647r = colorFilter;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        if (this.f7630d != null) {
            return DrawableCompat.m35679e(this.f7630d);
        }
        return this.f7647r;
    }

    /* renamed from: a */
    PorterDuffColorFilter m31340a(PorterDuffColorFilter porterDuffColorFilter, ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public void setTint(int i) {
        if (this.f7630d != null) {
            DrawableCompat.m35690a(this.f7630d, i);
        } else {
            setTintList(ColorStateList.valueOf(i));
        }
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public void setTintList(ColorStateList colorStateList) {
        if (this.f7630d != null) {
            DrawableCompat.m35688a(this.f7630d, colorStateList);
            return;
        }
        C1058g gVar = this.f7645p;
        if (gVar.f7703c != colorStateList) {
            gVar.f7703c = colorStateList;
            this.f7646q = m31340a(this.f7646q, colorStateList, gVar.f7704d);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public void setTintMode(PorterDuff.Mode mode) {
        if (this.f7630d != null) {
            DrawableCompat.m35685a(this.f7630d, mode);
            return;
        }
        C1058g gVar = this.f7645p;
        if (gVar.f7704d != mode) {
            gVar.f7704d = mode;
            this.f7646q = m31340a(this.f7646q, gVar.f7703c, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        C1058g gVar;
        if (this.f7630d != null) {
            return this.f7630d.isStateful();
        }
        return super.isStateful() || ((gVar = this.f7645p) != null && (gVar.m31301d() || (this.f7645p.f7703c != null && this.f7645p.f7703c.isStateful())));
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        if (this.f7630d != null) {
            return this.f7630d.setState(iArr);
        }
        boolean z = false;
        C1058g gVar = this.f7645p;
        if (!(gVar.f7703c == null || gVar.f7704d == null)) {
            this.f7646q = m31340a(this.f7646q, gVar.f7703c, gVar.f7704d);
            invalidateSelf();
            z = true;
        }
        if (!gVar.m31301d() || !gVar.m31306a(iArr)) {
            return z;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        if (this.f7630d != null) {
            return this.f7630d.getOpacity();
        }
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        if (this.f7630d != null) {
            return this.f7630d.getIntrinsicWidth();
        }
        return (int) this.f7645p.f7702b.f7688d;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        if (this.f7630d != null) {
            return this.f7630d.getIntrinsicHeight();
        }
        return (int) this.f7645p.f7702b.f7689e;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        if (this.f7630d == null) {
            return false;
        }
        DrawableCompat.m35680d(this.f7630d);
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        if (this.f7630d != null) {
            return DrawableCompat.m35683b(this.f7630d);
        }
        return this.f7645p.f7705e;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z) {
        if (this.f7630d != null) {
            DrawableCompat.m35684a(this.f7630d, z);
        } else {
            this.f7645p.f7705e = z;
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: a */
    public float m31346a() {
        C1058g gVar = this.f7645p;
        if (gVar == null || gVar.f7702b == null || this.f7645p.f7702b.f7688d == 0.0f || this.f7645p.f7702b.f7689e == 0.0f || this.f7645p.f7702b.f7691g == 0.0f || this.f7645p.f7702b.f7690f == 0.0f) {
            return 1.0f;
        }
        float f = this.f7645p.f7702b.f7688d;
        float f2 = this.f7645p.f7702b.f7689e;
        return Math.min(this.f7645p.f7702b.f7690f / f, this.f7645p.f7702b.f7691g / f2);
    }

    @Nullable
    /* renamed from: a */
    public static VectorDrawableCompat m31343a(@NonNull Resources resources, @DrawableRes int i, @Nullable Resources.Theme theme) {
        int next;
        if (Build.VERSION.SDK_INT >= 24) {
            VectorDrawableCompat iVar = new VectorDrawableCompat();
            iVar.f7630d = ResourcesCompat.m35808a(resources, i, theme);
            iVar.f7650u = new C1059h(iVar.f7630d.getConstantState());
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
                return m31342a(resources, xml, asAttributeSet, theme);
            }
            throw new XmlPullParserException("No start tag found");
        } catch (IOException e) {
            Log.e(f7631a, "parser error", e);
            return null;
        } catch (XmlPullParserException e2) {
            Log.e(f7631a, "parser error", e2);
            return null;
        }
    }

    /* renamed from: a */
    public static VectorDrawableCompat m31342a(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        VectorDrawableCompat iVar = new VectorDrawableCompat();
        iVar.inflate(resources, xmlPullParser, attributeSet, theme);
        return iVar;
    }

    /* renamed from: a */
    static int m31345a(int i, float f) {
        return (i & ViewCompat.f3798r) | (((int) (Color.alpha(i) * f)) << 24);
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        if (this.f7630d != null) {
            this.f7630d.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        if (this.f7630d != null) {
            DrawableCompat.m35686a(this.f7630d, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        C1058g gVar = this.f7645p;
        gVar.f7702b = new C1057f();
        TypedArray a = TypedArrayUtils.m35802a(resources, theme, attributeSet, AndroidResources.f7541a);
        m31341a(a, xmlPullParser, theme);
        a.recycle();
        gVar.f7701a = getChangingConfigurations();
        gVar.f7712l = true;
        m31335b(resources, xmlPullParser, attributeSet, theme);
        this.f7646q = m31340a(this.f7646q, gVar.f7703c, gVar.f7704d);
    }

    /* renamed from: a */
    private static PorterDuff.Mode m31344a(int i, PorterDuff.Mode mode) {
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
    private void m31341a(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme) throws XmlPullParserException {
        C1058g gVar = this.f7645p;
        C1057f fVar = gVar.f7702b;
        gVar.f7704d = m31344a(TypedArrayUtils.m35794a(typedArray, xmlPullParser, "tintMode", 6, -1), PorterDuff.Mode.SRC_IN);
        ColorStateList a = TypedArrayUtils.m35798a(typedArray, xmlPullParser, theme, "tint", 1);
        if (a != null) {
            gVar.f7703c = a;
        }
        gVar.f7705e = TypedArrayUtils.m35793a(typedArray, xmlPullParser, "autoMirrored", 5, gVar.f7705e);
        fVar.f7690f = TypedArrayUtils.m35795a(typedArray, xmlPullParser, "viewportWidth", 7, fVar.f7690f);
        fVar.f7691g = TypedArrayUtils.m35795a(typedArray, xmlPullParser, "viewportHeight", 8, fVar.f7691g);
        if (fVar.f7690f <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        } else if (fVar.f7691g > 0.0f) {
            fVar.f7688d = typedArray.getDimension(3, fVar.f7688d);
            fVar.f7689e = typedArray.getDimension(2, fVar.f7689e);
            if (fVar.f7688d <= 0.0f) {
                throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires width > 0");
            } else if (fVar.f7689e > 0.0f) {
                fVar.setAlpha(TypedArrayUtils.m35795a(typedArray, xmlPullParser, "alpha", 4, fVar.getAlpha()));
                String string = typedArray.getString(0);
                if (string != null) {
                    fVar.f7693i = string;
                    fVar.f7695k.put(string, fVar);
                }
            } else {
                throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires height > 0");
            }
        } else {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        }
    }

    /* renamed from: b */
    private void m31335b(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        C1058g gVar = this.f7645p;
        C1057f fVar = gVar.f7702b;
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(fVar.f7687c);
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        boolean z = true;
        while (eventType != 1 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                C1054c cVar = (C1054c) arrayDeque.peek();
                if ("path".equals(name)) {
                    C1053b bVar = new C1053b();
                    bVar.m31330a(resources, attributeSet, theme, xmlPullParser);
                    cVar.f7667b.add(bVar);
                    if (bVar.getPathName() != null) {
                        fVar.f7695k.put(bVar.getPathName(), bVar);
                    }
                    z = false;
                    gVar.f7701a = bVar.f7683p | gVar.f7701a;
                } else if (f7633c.equals(name)) {
                    C1052a aVar = new C1052a();
                    aVar.m31334a(resources, attributeSet, theme, xmlPullParser);
                    cVar.f7667b.add(aVar);
                    if (aVar.getPathName() != null) {
                        fVar.f7695k.put(aVar.getPathName(), aVar);
                    }
                    gVar.f7701a = aVar.f7683p | gVar.f7701a;
                } else if (f7634e.equals(name)) {
                    C1054c cVar2 = new C1054c();
                    cVar2.m31327a(resources, attributeSet, theme, xmlPullParser);
                    cVar.f7667b.add(cVar2);
                    arrayDeque.push(cVar2);
                    if (cVar2.getGroupName() != null) {
                        fVar.f7695k.put(cVar2.getGroupName(), cVar2);
                    }
                    gVar.f7701a = cVar2.f7670e | gVar.f7701a;
                }
            } else if (eventType == 3 && f7634e.equals(xmlPullParser.getName())) {
                arrayDeque.pop();
            }
            eventType = xmlPullParser.next();
        }
        if (z) {
            throw new XmlPullParserException("no path defined");
        }
    }

    /* renamed from: a */
    private void m31339a(C1054c cVar, int i) {
        String str = "";
        for (int i2 = 0; i2 < i; i2++) {
            str = str + "    ";
        }
        Log.v(f7631a, str + "current group is :" + cVar.getGroupName() + " rotation is " + cVar.f7668c);
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("matrix is :");
        sb.append(cVar.getLocalMatrix().toString());
        Log.v(f7631a, sb.toString());
        for (int i3 = 0; i3 < cVar.f7667b.size(); i3++) {
            AbstractC1055d dVar = cVar.f7667b.get(i3);
            if (dVar instanceof C1054c) {
                m31339a((C1054c) dVar, i + 1);
            } else {
                ((AbstractC1056e) dVar).m31322a(i + 1);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m31337a(boolean z) {
        this.f7649t = z;
    }

    /* renamed from: b */
    private boolean m31336b() {
        return Build.VERSION.SDK_INT >= 17 && isAutoMirrored() && DrawableCompat.m35675i(this) == 1;
    }

    @Override // androidx.vectordrawable.p058a.p059a.VectorDrawableCommon, android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        if (this.f7630d != null) {
            this.f7630d.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        if (this.f7630d != null) {
            return this.f7630d.getChangingConfigurations();
        }
        return super.getChangingConfigurations() | this.f7645p.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        if (this.f7630d != null) {
            this.f7630d.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void scheduleSelf(Runnable runnable, long j) {
        if (this.f7630d != null) {
            this.f7630d.scheduleSelf(runnable, j);
        } else {
            super.scheduleSelf(runnable, j);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        if (this.f7630d != null) {
            return this.f7630d.setVisible(z, z2);
        }
        return super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Drawable
    public void unscheduleSelf(Runnable runnable) {
        if (this.f7630d != null) {
            this.f7630d.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }

    /* compiled from: VectorDrawableCompat.java */
    @RequiresApi(24)
    /* renamed from: androidx.vectordrawable.a.a.i$h */
    /* loaded from: classes.dex */
    private static class C1059h extends Drawable.ConstantState {

        /* renamed from: a */
        private final Drawable.ConstantState f7714a;

        public C1059h(Drawable.ConstantState constantState) {
            this.f7714a = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            VectorDrawableCompat iVar = new VectorDrawableCompat();
            iVar.f7630d = (VectorDrawable) this.f7714a.newDrawable();
            return iVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            VectorDrawableCompat iVar = new VectorDrawableCompat();
            iVar.f7630d = (VectorDrawable) this.f7714a.newDrawable(resources);
            return iVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources, Resources.Theme theme) {
            VectorDrawableCompat iVar = new VectorDrawableCompat();
            iVar.f7630d = (VectorDrawable) this.f7714a.newDrawable(resources, theme);
            return iVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            return this.f7714a.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f7714a.getChangingConfigurations();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: VectorDrawableCompat.java */
    /* renamed from: androidx.vectordrawable.a.a.i$g */
    /* loaded from: classes.dex */
    public static class C1058g extends Drawable.ConstantState {

        /* renamed from: a */
        int f7701a;

        /* renamed from: b */
        C1057f f7702b;

        /* renamed from: c */
        ColorStateList f7703c;

        /* renamed from: d */
        PorterDuff.Mode f7704d;

        /* renamed from: e */
        boolean f7705e;

        /* renamed from: f */
        Bitmap f7706f;

        /* renamed from: g */
        int[] f7707g;

        /* renamed from: h */
        ColorStateList f7708h;

        /* renamed from: i */
        PorterDuff.Mode f7709i;

        /* renamed from: j */
        int f7710j;

        /* renamed from: k */
        boolean f7711k;

        /* renamed from: l */
        boolean f7712l;

        /* renamed from: m */
        Paint f7713m;

        public C1058g(C1058g gVar) {
            this.f7703c = null;
            this.f7704d = VectorDrawableCompat.f7632b;
            if (gVar != null) {
                this.f7701a = gVar.f7701a;
                this.f7702b = new C1057f(gVar.f7702b);
                if (gVar.f7702b.f7686b != null) {
                    this.f7702b.f7686b = new Paint(gVar.f7702b.f7686b);
                }
                if (gVar.f7702b.f7685a != null) {
                    this.f7702b.f7685a = new Paint(gVar.f7702b.f7685a);
                }
                this.f7703c = gVar.f7703c;
                this.f7704d = gVar.f7704d;
                this.f7705e = gVar.f7705e;
            }
        }

        /* renamed from: a */
        public void m31308a(Canvas canvas, ColorFilter colorFilter, Rect rect) {
            canvas.drawBitmap(this.f7706f, (Rect) null, rect, m31307a(colorFilter));
        }

        /* renamed from: a */
        public boolean m31310a() {
            return this.f7702b.getRootAlpha() < 255;
        }

        /* renamed from: a */
        public Paint m31307a(ColorFilter colorFilter) {
            if (!m31310a() && colorFilter == null) {
                return null;
            }
            if (this.f7713m == null) {
                this.f7713m = new Paint();
                this.f7713m.setFilterBitmap(true);
            }
            this.f7713m.setAlpha(this.f7702b.getRootAlpha());
            this.f7713m.setColorFilter(colorFilter);
            return this.f7713m;
        }

        /* renamed from: a */
        public void m31309a(int i, int i2) {
            this.f7706f.eraseColor(0);
            this.f7702b.m31315a(new Canvas(this.f7706f), i, i2, (ColorFilter) null);
        }

        /* renamed from: b */
        public void m31304b(int i, int i2) {
            if (this.f7706f == null || !m31302c(i, i2)) {
                this.f7706f = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                this.f7712l = true;
            }
        }

        /* renamed from: c */
        public boolean m31302c(int i, int i2) {
            return i == this.f7706f.getWidth() && i2 == this.f7706f.getHeight();
        }

        /* renamed from: b */
        public boolean m31305b() {
            return !this.f7712l && this.f7708h == this.f7703c && this.f7709i == this.f7704d && this.f7711k == this.f7705e && this.f7710j == this.f7702b.getRootAlpha();
        }

        /* renamed from: c */
        public void m31303c() {
            this.f7708h = this.f7703c;
            this.f7709i = this.f7704d;
            this.f7710j = this.f7702b.getRootAlpha();
            this.f7711k = this.f7705e;
            this.f7712l = false;
        }

        public C1058g() {
            this.f7703c = null;
            this.f7704d = VectorDrawableCompat.f7632b;
            this.f7702b = new C1057f();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public Drawable newDrawable() {
            return new VectorDrawableCompat(this);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public Drawable newDrawable(Resources resources) {
            return new VectorDrawableCompat(this);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f7701a;
        }

        /* renamed from: d */
        public boolean m31301d() {
            return this.f7702b.m31317a();
        }

        /* renamed from: a */
        public boolean m31306a(int[] iArr) {
            boolean a = this.f7702b.m31311a(iArr);
            this.f7712l |= a;
            return a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: VectorDrawableCompat.java */
    /* renamed from: androidx.vectordrawable.a.a.i$f */
    /* loaded from: classes.dex */
    public static class C1057f {

        /* renamed from: n */
        private static final Matrix f7684n = new Matrix();

        /* renamed from: a */
        Paint f7685a;

        /* renamed from: b */
        Paint f7686b;

        /* renamed from: c */
        final C1054c f7687c;

        /* renamed from: d */
        float f7688d;

        /* renamed from: e */
        float f7689e;

        /* renamed from: f */
        float f7690f;

        /* renamed from: g */
        float f7691g;

        /* renamed from: h */
        int f7692h;

        /* renamed from: i */
        String f7693i;

        /* renamed from: j */
        Boolean f7694j;

        /* renamed from: k */
        final ArrayMap<String, Object> f7695k;

        /* renamed from: l */
        private final Path f7696l;

        /* renamed from: m */
        private final Path f7697m;

        /* renamed from: o */
        private final Matrix f7698o;

        /* renamed from: p */
        private PathMeasure f7699p;

        /* renamed from: q */
        private int f7700q;

        /* renamed from: a */
        private static float m31316a(float f, float f2, float f3, float f4) {
            return (f * f4) - (f2 * f3);
        }

        public C1057f() {
            this.f7698o = new Matrix();
            this.f7688d = 0.0f;
            this.f7689e = 0.0f;
            this.f7690f = 0.0f;
            this.f7691g = 0.0f;
            this.f7692h = 255;
            this.f7693i = null;
            this.f7694j = null;
            this.f7695k = new ArrayMap<>();
            this.f7687c = new C1054c();
            this.f7696l = new Path();
            this.f7697m = new Path();
        }

        public void setRootAlpha(int i) {
            this.f7692h = i;
        }

        public int getRootAlpha() {
            return this.f7692h;
        }

        public void setAlpha(float f) {
            setRootAlpha((int) (f * 255.0f));
        }

        public float getAlpha() {
            return getRootAlpha() / 255.0f;
        }

        public C1057f(C1057f fVar) {
            this.f7698o = new Matrix();
            this.f7688d = 0.0f;
            this.f7689e = 0.0f;
            this.f7690f = 0.0f;
            this.f7691g = 0.0f;
            this.f7692h = 255;
            this.f7693i = null;
            this.f7694j = null;
            this.f7695k = new ArrayMap<>();
            this.f7687c = new C1054c(fVar.f7687c, this.f7695k);
            this.f7696l = new Path(fVar.f7696l);
            this.f7697m = new Path(fVar.f7697m);
            this.f7688d = fVar.f7688d;
            this.f7689e = fVar.f7689e;
            this.f7690f = fVar.f7690f;
            this.f7691g = fVar.f7691g;
            this.f7700q = fVar.f7700q;
            this.f7692h = fVar.f7692h;
            this.f7693i = fVar.f7693i;
            String str = fVar.f7693i;
            if (str != null) {
                this.f7695k.put(str, this);
            }
            this.f7694j = fVar.f7694j;
        }

        /* renamed from: a */
        private void m31313a(C1054c cVar, Matrix matrix, Canvas canvas, int i, int i2, ColorFilter colorFilter) {
            cVar.f7666a.set(matrix);
            cVar.f7666a.preConcat(cVar.f7669d);
            canvas.save();
            for (int i3 = 0; i3 < cVar.f7667b.size(); i3++) {
                AbstractC1055d dVar = cVar.f7667b.get(i3);
                if (dVar instanceof C1054c) {
                    m31313a((C1054c) dVar, cVar.f7666a, canvas, i, i2, colorFilter);
                } else if (dVar instanceof AbstractC1056e) {
                    m31312a(cVar, (AbstractC1056e) dVar, canvas, i, i2, colorFilter);
                }
            }
            canvas.restore();
        }

        /* renamed from: a */
        public void m31315a(Canvas canvas, int i, int i2, ColorFilter colorFilter) {
            m31313a(this.f7687c, f7684n, canvas, i, i2, colorFilter);
        }

        /* renamed from: a */
        private void m31312a(C1054c cVar, AbstractC1056e eVar, Canvas canvas, int i, int i2, ColorFilter colorFilter) {
            float f = i / this.f7690f;
            float f2 = i2 / this.f7691g;
            float min = Math.min(f, f2);
            Matrix matrix = cVar.f7666a;
            this.f7698o.set(matrix);
            this.f7698o.postScale(f, f2);
            float a = m31314a(matrix);
            if (a != 0.0f) {
                eVar.m31320a(this.f7696l);
                Path path = this.f7696l;
                this.f7697m.reset();
                if (eVar.mo31323a()) {
                    this.f7697m.setFillType(eVar.f7682o == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                    this.f7697m.addPath(path, this.f7698o);
                    canvas.clipPath(this.f7697m);
                    return;
                }
                C1053b bVar = (C1053b) eVar;
                if (!(bVar.f7659f == 0.0f && bVar.f7660g == 1.0f)) {
                    float f3 = (bVar.f7659f + bVar.f7661h) % 1.0f;
                    float f4 = (bVar.f7660g + bVar.f7661h) % 1.0f;
                    if (this.f7699p == null) {
                        this.f7699p = new PathMeasure();
                    }
                    this.f7699p.setPath(this.f7696l, false);
                    float length = this.f7699p.getLength();
                    float f5 = f3 * length;
                    float f6 = f4 * length;
                    path.reset();
                    if (f5 > f6) {
                        this.f7699p.getSegment(f5, length, path, true);
                        this.f7699p.getSegment(0.0f, f6, path, true);
                    } else {
                        this.f7699p.getSegment(f5, f6, path, true);
                    }
                    path.rLineTo(0.0f, 0.0f);
                }
                this.f7697m.addPath(path, this.f7698o);
                if (bVar.f7656c.m35831e()) {
                    ComplexColorCompat bVar2 = bVar.f7656c;
                    if (this.f7686b == null) {
                        this.f7686b = new Paint(1);
                        this.f7686b.setStyle(Paint.Style.FILL);
                    }
                    Paint paint = this.f7686b;
                    if (bVar2.m35833c()) {
                        Shader a2 = bVar2.m35842a();
                        a2.setLocalMatrix(this.f7698o);
                        paint.setShader(a2);
                        paint.setAlpha(Math.round(bVar.f7658e * 255.0f));
                    } else {
                        paint.setShader(null);
                        paint.setAlpha(255);
                        paint.setColor(VectorDrawableCompat.m31345a(bVar2.m35836b(), bVar.f7658e));
                    }
                    paint.setColorFilter(colorFilter);
                    this.f7697m.setFillType(bVar.f7682o == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                    canvas.drawPath(this.f7697m, paint);
                }
                if (bVar.f7654a.m35831e()) {
                    ComplexColorCompat bVar3 = bVar.f7654a;
                    if (this.f7685a == null) {
                        this.f7685a = new Paint(1);
                        this.f7685a.setStyle(Paint.Style.STROKE);
                    }
                    Paint paint2 = this.f7685a;
                    if (bVar.f7663j != null) {
                        paint2.setStrokeJoin(bVar.f7663j);
                    }
                    if (bVar.f7662i != null) {
                        paint2.setStrokeCap(bVar.f7662i);
                    }
                    paint2.setStrokeMiter(bVar.f7664k);
                    if (bVar3.m35833c()) {
                        Shader a3 = bVar3.m35842a();
                        a3.setLocalMatrix(this.f7698o);
                        paint2.setShader(a3);
                        paint2.setAlpha(Math.round(bVar.f7657d * 255.0f));
                    } else {
                        paint2.setShader(null);
                        paint2.setAlpha(255);
                        paint2.setColor(VectorDrawableCompat.m31345a(bVar3.m35836b(), bVar.f7657d));
                    }
                    paint2.setColorFilter(colorFilter);
                    paint2.setStrokeWidth(bVar.f7655b * min * a);
                    canvas.drawPath(this.f7697m, paint2);
                }
            }
        }

        /* renamed from: a */
        private float m31314a(Matrix matrix) {
            float[] fArr = {0.0f, 1.0f, 1.0f, 0.0f};
            matrix.mapVectors(fArr);
            float a = m31316a(fArr[0], fArr[1], fArr[2], fArr[3]);
            float max = Math.max((float) Math.hypot(fArr[0], fArr[1]), (float) Math.hypot(fArr[2], fArr[3]));
            if (max > 0.0f) {
                return Math.abs(a) / max;
            }
            return 0.0f;
        }

        /* renamed from: a */
        public boolean m31317a() {
            if (this.f7694j == null) {
                this.f7694j = Boolean.valueOf(this.f7687c.mo31324c());
            }
            return this.f7694j.booleanValue();
        }

        /* renamed from: a */
        public boolean m31311a(int[] iArr) {
            return this.f7687c.mo31325a(iArr);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: VectorDrawableCompat.java */
    /* renamed from: androidx.vectordrawable.a.a.i$d */
    /* loaded from: classes.dex */
    public static abstract class AbstractC1055d {
        /* renamed from: a */
        public boolean mo31325a(int[] iArr) {
            return false;
        }

        /* renamed from: c */
        public boolean mo31324c() {
            return false;
        }

        private AbstractC1055d() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: VectorDrawableCompat.java */
    /* renamed from: androidx.vectordrawable.a.a.i$c */
    /* loaded from: classes.dex */
    public static class C1054c extends AbstractC1055d {

        /* renamed from: a */
        final Matrix f7666a;

        /* renamed from: b */
        final ArrayList<AbstractC1055d> f7667b;

        /* renamed from: c */
        float f7668c;

        /* renamed from: d */
        final Matrix f7669d;

        /* renamed from: e */
        int f7670e;

        /* renamed from: f */
        private float f7671f;

        /* renamed from: g */
        private float f7672g;

        /* renamed from: h */
        private float f7673h;

        /* renamed from: i */
        private float f7674i;

        /* renamed from: j */
        private float f7675j;

        /* renamed from: k */
        private float f7676k;

        /* renamed from: l */
        private int[] f7677l;

        /* renamed from: m */
        private String f7678m;

        public C1054c(C1054c cVar, ArrayMap<String, Object> aVar) {
            super();
            AbstractC1056e eVar;
            this.f7666a = new Matrix();
            this.f7667b = new ArrayList<>();
            this.f7668c = 0.0f;
            this.f7671f = 0.0f;
            this.f7672g = 0.0f;
            this.f7673h = 1.0f;
            this.f7674i = 1.0f;
            this.f7675j = 0.0f;
            this.f7676k = 0.0f;
            this.f7669d = new Matrix();
            this.f7678m = null;
            this.f7668c = cVar.f7668c;
            this.f7671f = cVar.f7671f;
            this.f7672g = cVar.f7672g;
            this.f7673h = cVar.f7673h;
            this.f7674i = cVar.f7674i;
            this.f7675j = cVar.f7675j;
            this.f7676k = cVar.f7676k;
            this.f7677l = cVar.f7677l;
            this.f7678m = cVar.f7678m;
            this.f7670e = cVar.f7670e;
            String str = this.f7678m;
            if (str != null) {
                aVar.put(str, this);
            }
            this.f7669d.set(cVar.f7669d);
            ArrayList<AbstractC1055d> arrayList = cVar.f7667b;
            for (int i = 0; i < arrayList.size(); i++) {
                AbstractC1055d dVar = arrayList.get(i);
                if (dVar instanceof C1054c) {
                    this.f7667b.add(new C1054c((C1054c) dVar, aVar));
                } else {
                    if (dVar instanceof C1053b) {
                        eVar = new C1053b((C1053b) dVar);
                    } else if (dVar instanceof C1052a) {
                        eVar = new C1052a((C1052a) dVar);
                    } else {
                        throw new IllegalStateException("Unknown object in the tree!");
                    }
                    this.f7667b.add(eVar);
                    if (eVar.f7681n != null) {
                        aVar.put(eVar.f7681n, eVar);
                    }
                }
            }
        }

        public C1054c() {
            super();
            this.f7666a = new Matrix();
            this.f7667b = new ArrayList<>();
            this.f7668c = 0.0f;
            this.f7671f = 0.0f;
            this.f7672g = 0.0f;
            this.f7673h = 1.0f;
            this.f7674i = 1.0f;
            this.f7675j = 0.0f;
            this.f7676k = 0.0f;
            this.f7669d = new Matrix();
            this.f7678m = null;
        }

        public String getGroupName() {
            return this.f7678m;
        }

        public Matrix getLocalMatrix() {
            return this.f7669d;
        }

        /* renamed from: a */
        public void m31327a(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            TypedArray a = TypedArrayUtils.m35802a(resources, theme, attributeSet, AndroidResources.f7577k);
            m31326a(a, xmlPullParser);
            a.recycle();
        }

        /* renamed from: a */
        private void m31326a(TypedArray typedArray, XmlPullParser xmlPullParser) {
            this.f7677l = null;
            this.f7668c = TypedArrayUtils.m35795a(typedArray, xmlPullParser, "rotation", 5, this.f7668c);
            this.f7671f = typedArray.getFloat(1, this.f7671f);
            this.f7672g = typedArray.getFloat(2, this.f7672g);
            this.f7673h = TypedArrayUtils.m35795a(typedArray, xmlPullParser, "scaleX", 3, this.f7673h);
            this.f7674i = TypedArrayUtils.m35795a(typedArray, xmlPullParser, "scaleY", 4, this.f7674i);
            this.f7675j = TypedArrayUtils.m35795a(typedArray, xmlPullParser, "translateX", 6, this.f7675j);
            this.f7676k = TypedArrayUtils.m35795a(typedArray, xmlPullParser, "translateY", 7, this.f7676k);
            String string = typedArray.getString(0);
            if (string != null) {
                this.f7678m = string;
            }
            m31328a();
        }

        /* renamed from: a */
        private void m31328a() {
            this.f7669d.reset();
            this.f7669d.postTranslate(-this.f7671f, -this.f7672g);
            this.f7669d.postScale(this.f7673h, this.f7674i);
            this.f7669d.postRotate(this.f7668c, 0.0f, 0.0f);
            this.f7669d.postTranslate(this.f7675j + this.f7671f, this.f7676k + this.f7672g);
        }

        public float getRotation() {
            return this.f7668c;
        }

        public void setRotation(float f) {
            if (f != this.f7668c) {
                this.f7668c = f;
                m31328a();
            }
        }

        public float getPivotX() {
            return this.f7671f;
        }

        public void setPivotX(float f) {
            if (f != this.f7671f) {
                this.f7671f = f;
                m31328a();
            }
        }

        public float getPivotY() {
            return this.f7672g;
        }

        public void setPivotY(float f) {
            if (f != this.f7672g) {
                this.f7672g = f;
                m31328a();
            }
        }

        public float getScaleX() {
            return this.f7673h;
        }

        public void setScaleX(float f) {
            if (f != this.f7673h) {
                this.f7673h = f;
                m31328a();
            }
        }

        public float getScaleY() {
            return this.f7674i;
        }

        public void setScaleY(float f) {
            if (f != this.f7674i) {
                this.f7674i = f;
                m31328a();
            }
        }

        public float getTranslateX() {
            return this.f7675j;
        }

        public void setTranslateX(float f) {
            if (f != this.f7675j) {
                this.f7675j = f;
                m31328a();
            }
        }

        public float getTranslateY() {
            return this.f7676k;
        }

        public void setTranslateY(float f) {
            if (f != this.f7676k) {
                this.f7676k = f;
                m31328a();
            }
        }

        @Override // androidx.vectordrawable.p058a.p059a.VectorDrawableCompat.AbstractC1055d
        /* renamed from: c */
        public boolean mo31324c() {
            for (int i = 0; i < this.f7667b.size(); i++) {
                if (this.f7667b.get(i).mo31324c()) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.vectordrawable.p058a.p059a.VectorDrawableCompat.AbstractC1055d
        /* renamed from: a */
        public boolean mo31325a(int[] iArr) {
            boolean z = false;
            for (int i = 0; i < this.f7667b.size(); i++) {
                z |= this.f7667b.get(i).mo31325a(iArr);
            }
            return z;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: VectorDrawableCompat.java */
    /* renamed from: androidx.vectordrawable.a.a.i$e */
    /* loaded from: classes.dex */
    public static abstract class AbstractC1056e extends AbstractC1055d {

        /* renamed from: l */
        protected static final int f7679l = 0;

        /* renamed from: m */
        protected PathParser.C0409b[] f7680m;

        /* renamed from: n */
        String f7681n;

        /* renamed from: o */
        int f7682o;

        /* renamed from: p */
        int f7683p;

        /* renamed from: a */
        public void mo31321a(Resources.Theme theme) {
        }

        /* renamed from: a */
        public boolean mo31323a() {
            return false;
        }

        /* renamed from: b */
        public boolean mo31318b() {
            return false;
        }

        public AbstractC1056e() {
            super();
            this.f7680m = null;
            this.f7682o = 0;
        }

        /* renamed from: a */
        public void m31322a(int i) {
            String str = "";
            for (int i2 = 0; i2 < i; i2++) {
                str = str + "    ";
            }
            Log.v(VectorDrawableCompat.f7631a, str + "current path is :" + this.f7681n + " pathData is " + m31319a(this.f7680m));
        }

        /* renamed from: a */
        public String m31319a(PathParser.C0409b[] bVarArr) {
            float[] fArr;
            String str = " ";
            int i = 0;
            while (i < bVarArr.length) {
                String str2 = str + bVarArr[i].f3385a + ":";
                for (int i2 = 0; i2 < bVarArr[i].f3386b.length; i2++) {
                    str2 = str2 + fArr[i2] + ",";
                }
                i++;
                str = str2;
            }
            return str;
        }

        public AbstractC1056e(AbstractC1056e eVar) {
            super();
            this.f7680m = null;
            this.f7682o = 0;
            this.f7681n = eVar.f7681n;
            this.f7683p = eVar.f7683p;
            this.f7680m = PathParser.m35734a(eVar.f7680m);
        }

        /* renamed from: a */
        public void m31320a(Path path) {
            path.reset();
            PathParser.C0409b[] bVarArr = this.f7680m;
            if (bVarArr != null) {
                PathParser.C0409b.m35724a(bVarArr, path);
            }
        }

        public String getPathName() {
            return this.f7681n;
        }

        public PathParser.C0409b[] getPathData() {
            return this.f7680m;
        }

        public void setPathData(PathParser.C0409b[] bVarArr) {
            if (!PathParser.m35733a(this.f7680m, bVarArr)) {
                this.f7680m = PathParser.m35734a(bVarArr);
            } else {
                PathParser.m35730b(this.f7680m, bVarArr);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: VectorDrawableCompat.java */
    /* renamed from: androidx.vectordrawable.a.a.i$a */
    /* loaded from: classes.dex */
    public static class C1052a extends AbstractC1056e {
        @Override // androidx.vectordrawable.p058a.p059a.VectorDrawableCompat.AbstractC1056e
        /* renamed from: a */
        public boolean mo31323a() {
            return true;
        }

        C1052a() {
        }

        C1052a(C1052a aVar) {
            super(aVar);
        }

        /* renamed from: a */
        public void m31334a(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            if (TypedArrayUtils.m35791a(xmlPullParser, "pathData")) {
                TypedArray a = TypedArrayUtils.m35802a(resources, theme, attributeSet, AndroidResources.f7523I);
                m31333a(a, xmlPullParser);
                a.recycle();
            }
        }

        /* renamed from: a */
        private void m31333a(TypedArray typedArray, XmlPullParser xmlPullParser) {
            String string = typedArray.getString(0);
            if (string != null) {
                this.f7681n = string;
            }
            String string2 = typedArray.getString(1);
            if (string2 != null) {
                this.f7680m = PathParser.m35731b(string2);
            }
            this.f7682o = TypedArrayUtils.m35794a(typedArray, xmlPullParser, "fillType", 2, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: VectorDrawableCompat.java */
    /* renamed from: androidx.vectordrawable.a.a.i$b */
    /* loaded from: classes.dex */
    public static class C1053b extends AbstractC1056e {

        /* renamed from: a */
        ComplexColorCompat f7654a;

        /* renamed from: b */
        float f7655b;

        /* renamed from: c */
        ComplexColorCompat f7656c;

        /* renamed from: d */
        float f7657d;

        /* renamed from: e */
        float f7658e;

        /* renamed from: f */
        float f7659f;

        /* renamed from: g */
        float f7660g;

        /* renamed from: h */
        float f7661h;

        /* renamed from: i */
        Paint.Cap f7662i;

        /* renamed from: j */
        Paint.Join f7663j;

        /* renamed from: k */
        float f7664k;

        /* renamed from: q */
        private int[] f7665q;

        C1053b() {
            this.f7655b = 0.0f;
            this.f7657d = 1.0f;
            this.f7658e = 1.0f;
            this.f7659f = 0.0f;
            this.f7660g = 1.0f;
            this.f7661h = 0.0f;
            this.f7662i = Paint.Cap.BUTT;
            this.f7663j = Paint.Join.MITER;
            this.f7664k = 4.0f;
        }

        C1053b(C1053b bVar) {
            super(bVar);
            this.f7655b = 0.0f;
            this.f7657d = 1.0f;
            this.f7658e = 1.0f;
            this.f7659f = 0.0f;
            this.f7660g = 1.0f;
            this.f7661h = 0.0f;
            this.f7662i = Paint.Cap.BUTT;
            this.f7663j = Paint.Join.MITER;
            this.f7664k = 4.0f;
            this.f7665q = bVar.f7665q;
            this.f7654a = bVar.f7654a;
            this.f7655b = bVar.f7655b;
            this.f7657d = bVar.f7657d;
            this.f7656c = bVar.f7656c;
            this.f7682o = bVar.f7682o;
            this.f7658e = bVar.f7658e;
            this.f7659f = bVar.f7659f;
            this.f7660g = bVar.f7660g;
            this.f7661h = bVar.f7661h;
            this.f7662i = bVar.f7662i;
            this.f7663j = bVar.f7663j;
            this.f7664k = bVar.f7664k;
        }

        /* renamed from: a */
        private Paint.Cap m31332a(int i, Paint.Cap cap) {
            switch (i) {
                case 0:
                    return Paint.Cap.BUTT;
                case 1:
                    return Paint.Cap.ROUND;
                case 2:
                    return Paint.Cap.SQUARE;
                default:
                    return cap;
            }
        }

        /* renamed from: a */
        private Paint.Join m31331a(int i, Paint.Join join) {
            switch (i) {
                case 0:
                    return Paint.Join.MITER;
                case 1:
                    return Paint.Join.ROUND;
                case 2:
                    return Paint.Join.BEVEL;
                default:
                    return join;
            }
        }

        @Override // androidx.vectordrawable.p058a.p059a.VectorDrawableCompat.AbstractC1056e
        /* renamed from: b */
        public boolean mo31318b() {
            return this.f7665q != null;
        }

        /* renamed from: a */
        public void m31330a(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            TypedArray a = TypedArrayUtils.m35802a(resources, theme, attributeSet, AndroidResources.f7586t);
            m31329a(a, xmlPullParser, theme);
            a.recycle();
        }

        /* renamed from: a */
        private void m31329a(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme) {
            this.f7665q = null;
            if (TypedArrayUtils.m35791a(xmlPullParser, "pathData")) {
                String string = typedArray.getString(0);
                if (string != null) {
                    this.f7681n = string;
                }
                String string2 = typedArray.getString(2);
                if (string2 != null) {
                    this.f7680m = PathParser.m35731b(string2);
                }
                this.f7656c = TypedArrayUtils.m35797a(typedArray, xmlPullParser, theme, "fillColor", 1, 0);
                this.f7658e = TypedArrayUtils.m35795a(typedArray, xmlPullParser, "fillAlpha", 12, this.f7658e);
                this.f7662i = m31332a(TypedArrayUtils.m35794a(typedArray, xmlPullParser, "strokeLineCap", 8, -1), this.f7662i);
                this.f7663j = m31331a(TypedArrayUtils.m35794a(typedArray, xmlPullParser, "strokeLineJoin", 9, -1), this.f7663j);
                this.f7664k = TypedArrayUtils.m35795a(typedArray, xmlPullParser, "strokeMiterLimit", 10, this.f7664k);
                this.f7654a = TypedArrayUtils.m35797a(typedArray, xmlPullParser, theme, "strokeColor", 3, 0);
                this.f7657d = TypedArrayUtils.m35795a(typedArray, xmlPullParser, "strokeAlpha", 11, this.f7657d);
                this.f7655b = TypedArrayUtils.m35795a(typedArray, xmlPullParser, "strokeWidth", 4, this.f7655b);
                this.f7660g = TypedArrayUtils.m35795a(typedArray, xmlPullParser, "trimPathEnd", 6, this.f7660g);
                this.f7661h = TypedArrayUtils.m35795a(typedArray, xmlPullParser, "trimPathOffset", 7, this.f7661h);
                this.f7659f = TypedArrayUtils.m35795a(typedArray, xmlPullParser, "trimPathStart", 5, this.f7659f);
                this.f7682o = TypedArrayUtils.m35794a(typedArray, xmlPullParser, "fillType", 13, this.f7682o);
            }
        }

        @Override // androidx.vectordrawable.p058a.p059a.VectorDrawableCompat.AbstractC1055d
        /* renamed from: c */
        public boolean mo31324c() {
            return this.f7656c.m35832d() || this.f7654a.m35832d();
        }

        @Override // androidx.vectordrawable.p058a.p059a.VectorDrawableCompat.AbstractC1055d
        /* renamed from: a */
        public boolean mo31325a(int[] iArr) {
            return this.f7654a.m35837a(iArr) | this.f7656c.m35837a(iArr);
        }

        @Override // androidx.vectordrawable.p058a.p059a.VectorDrawableCompat.AbstractC1056e
        /* renamed from: a */
        public void mo31321a(Resources.Theme theme) {
            if (this.f7665q != null) {
            }
        }

        @ColorInt
        int getStrokeColor() {
            return this.f7654a.m35836b();
        }

        void setStrokeColor(int i) {
            this.f7654a.m35835b(i);
        }

        float getStrokeWidth() {
            return this.f7655b;
        }

        void setStrokeWidth(float f) {
            this.f7655b = f;
        }

        float getStrokeAlpha() {
            return this.f7657d;
        }

        void setStrokeAlpha(float f) {
            this.f7657d = f;
        }

        @ColorInt
        int getFillColor() {
            return this.f7656c.m35836b();
        }

        void setFillColor(int i) {
            this.f7656c.m35835b(i);
        }

        float getFillAlpha() {
            return this.f7658e;
        }

        void setFillAlpha(float f) {
            this.f7658e = f;
        }

        float getTrimPathStart() {
            return this.f7659f;
        }

        void setTrimPathStart(float f) {
            this.f7659f = f;
        }

        float getTrimPathEnd() {
            return this.f7660g;
        }

        void setTrimPathEnd(float f) {
            this.f7660g = f;
        }

        float getTrimPathOffset() {
            return this.f7661h;
        }

        void setTrimPathOffset(float f) {
            this.f7661h = f;
        }
    }
}

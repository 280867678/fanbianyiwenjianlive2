package android.support.graphics.drawable;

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
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0213ak;
import android.support.annotation.AbstractC0237k;
import android.support.annotation.AbstractC0242p;
import android.support.annotation.RestrictTo;
import android.support.p019v4.content.res.ComplexColorCompat;
import android.support.p019v4.content.res.ResourcesCompat;
import android.support.p019v4.content.res.TypedArrayUtils;
import android.support.p019v4.graphics.PathParser;
import android.support.p019v4.graphics.drawable.DrawableCompat;
import android.support.p019v4.util.ArrayMap;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import com.tomatolive.library.utils.ConstantUtils;
import com.xiaomi.mipush.sdk.C16737c;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes3.dex */
public class VectorDrawableCompat extends AbstractC0499g {

    /* renamed from: a */
    static final String f2096a = "VectorDrawableCompat";

    /* renamed from: b */
    static final PorterDuff.Mode f2097b = PorterDuff.Mode.SRC_IN;

    /* renamed from: c */
    private static final String f2098c = "clip-path";

    /* renamed from: e */
    private static final String f2099e = "group";

    /* renamed from: f */
    private static final String f2100f = "path";

    /* renamed from: g */
    private static final String f2101g = "vector";

    /* renamed from: h */
    private static final int f2102h = 0;

    /* renamed from: i */
    private static final int f2103i = 1;

    /* renamed from: j */
    private static final int f2104j = 2;

    /* renamed from: k */
    private static final int f2105k = 0;

    /* renamed from: l */
    private static final int f2106l = 1;

    /* renamed from: m */
    private static final int f2107m = 2;

    /* renamed from: n */
    private static final int f2108n = 2048;

    /* renamed from: o */
    private static final boolean f2109o = false;

    /* renamed from: p */
    private C0488g f2110p;

    /* renamed from: q */
    private PorterDuffColorFilter f2111q;

    /* renamed from: r */
    private ColorFilter f2112r;

    /* renamed from: s */
    private boolean f2113s;

    /* renamed from: t */
    private boolean f2114t;

    /* renamed from: u */
    private Drawable.ConstantState f2115u;

    /* renamed from: v */
    private final float[] f2116v;

    /* renamed from: w */
    private final Matrix f2117w;

    /* renamed from: x */
    private final Rect f2118x;

    @Override // android.support.graphics.drawable.AbstractC0499g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void applyTheme(Resources.Theme theme) {
        super.applyTheme(theme);
    }

    @Override // android.support.graphics.drawable.AbstractC0499g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void clearColorFilter() {
        super.clearColorFilter();
    }

    @Override // android.support.graphics.drawable.AbstractC0499g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ ColorFilter getColorFilter() {
        return super.getColorFilter();
    }

    @Override // android.support.graphics.drawable.AbstractC0499g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override // android.support.graphics.drawable.AbstractC0499g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    @Override // android.support.graphics.drawable.AbstractC0499g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumWidth() {
        return super.getMinimumWidth();
    }

    @Override // android.support.graphics.drawable.AbstractC0499g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean getPadding(Rect rect) {
        return super.getPadding(rect);
    }

    @Override // android.support.graphics.drawable.AbstractC0499g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int[] getState() {
        return super.getState();
    }

    @Override // android.support.graphics.drawable.AbstractC0499g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Region getTransparentRegion() {
        return super.getTransparentRegion();
    }

    @Override // android.support.graphics.drawable.AbstractC0499g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void jumpToCurrentState() {
        super.jumpToCurrentState();
    }

    @Override // android.support.graphics.drawable.AbstractC0499g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setChangingConfigurations(int i) {
        super.setChangingConfigurations(i);
    }

    @Override // android.support.graphics.drawable.AbstractC0499g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(int i, PorterDuff.Mode mode) {
        super.setColorFilter(i, mode);
    }

    @Override // android.support.graphics.drawable.AbstractC0499g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setFilterBitmap(boolean z) {
        super.setFilterBitmap(z);
    }

    @Override // android.support.graphics.drawable.AbstractC0499g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspot(float f, float f2) {
        super.setHotspot(f, f2);
    }

    @Override // android.support.graphics.drawable.AbstractC0499g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspotBounds(int i, int i2, int i3, int i4) {
        super.setHotspotBounds(i, i2, i3, i4);
    }

    @Override // android.support.graphics.drawable.AbstractC0499g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setState(int[] iArr) {
        return super.setState(iArr);
    }

    VectorDrawableCompat() {
        this.f2114t = true;
        this.f2116v = new float[9];
        this.f2117w = new Matrix();
        this.f2118x = new Rect();
        this.f2110p = new C0488g();
    }

    VectorDrawableCompat(@AbstractC0208af C0488g gVar) {
        this.f2114t = true;
        this.f2116v = new float[9];
        this.f2117w = new Matrix();
        this.f2118x = new Rect();
        this.f2110p = gVar;
        this.f2111q = m71012a(this.f2111q, gVar.f2168c, gVar.f2169d);
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (this.f2275d != null) {
            this.f2275d.mutate();
            return this;
        }
        if (!this.f2113s && super.mutate() == this) {
            this.f2110p = new C0488g(this.f2110p);
            this.f2113s = true;
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public Object m71010a(String str) {
        return this.f2110p.f2167b.f2160k.get(str);
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        if (this.f2275d != null && Build.VERSION.SDK_INT >= 24) {
            return new C0489h(this.f2275d.getConstantState());
        }
        this.f2110p.f2166a = getChangingConfigurations();
        return this.f2110p;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.f2275d != null) {
            this.f2275d.draw(canvas);
            return;
        }
        copyBounds(this.f2118x);
        if (this.f2118x.width() > 0 && this.f2118x.height() > 0) {
            ColorFilter colorFilter = this.f2112r;
            if (colorFilter == null) {
                colorFilter = this.f2111q;
            }
            canvas.getMatrix(this.f2117w);
            this.f2117w.getValues(this.f2116v);
            float abs = Math.abs(this.f2116v[0]);
            float abs2 = Math.abs(this.f2116v[4]);
            float abs3 = Math.abs(this.f2116v[1]);
            float abs4 = Math.abs(this.f2116v[3]);
            if (!(abs3 == 0.0f && abs4 == 0.0f)) {
                abs = 1.0f;
                abs2 = 1.0f;
            }
            int min = Math.min(2048, (int) (this.f2118x.width() * abs));
            int min2 = Math.min(2048, (int) (this.f2118x.height() * abs2));
            if (min > 0 && min2 > 0) {
                int save = canvas.save();
                canvas.translate(this.f2118x.left, this.f2118x.top);
                if (m71008b()) {
                    canvas.translate(this.f2118x.width(), 0.0f);
                    canvas.scale(-1.0f, 1.0f);
                }
                this.f2118x.offsetTo(0, 0);
                this.f2110p.m70976b(min, min2);
                if (!this.f2114t) {
                    this.f2110p.m70981a(min, min2);
                } else if (!this.f2110p.m70977b()) {
                    this.f2110p.m70981a(min, min2);
                    this.f2110p.m70975c();
                }
                this.f2110p.m70980a(canvas, colorFilter, this.f2118x);
                canvas.restoreToCount(save);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        if (this.f2275d != null) {
            return DrawableCompat.getAlpha(this.f2275d);
        }
        return this.f2110p.f2167b.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (this.f2275d != null) {
            this.f2275d.setAlpha(i);
        } else if (this.f2110p.f2167b.getRootAlpha() != i) {
            this.f2110p.f2167b.setRootAlpha(i);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        if (this.f2275d != null) {
            this.f2275d.setColorFilter(colorFilter);
            return;
        }
        this.f2112r = colorFilter;
        invalidateSelf();
    }

    /* renamed from: a */
    PorterDuffColorFilter m71012a(PorterDuffColorFilter porterDuffColorFilter, ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    @Override // android.graphics.drawable.Drawable, android.support.p019v4.graphics.drawable.TintAwareDrawable
    public void setTint(int i) {
        if (this.f2275d != null) {
            DrawableCompat.setTint(this.f2275d, i);
        } else {
            setTintList(ColorStateList.valueOf(i));
        }
    }

    @Override // android.graphics.drawable.Drawable, android.support.p019v4.graphics.drawable.TintAwareDrawable
    public void setTintList(ColorStateList colorStateList) {
        if (this.f2275d != null) {
            DrawableCompat.setTintList(this.f2275d, colorStateList);
            return;
        }
        C0488g gVar = this.f2110p;
        if (gVar.f2168c != colorStateList) {
            gVar.f2168c = colorStateList;
            this.f2111q = m71012a(this.f2111q, colorStateList, gVar.f2169d);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable, android.support.p019v4.graphics.drawable.TintAwareDrawable
    public void setTintMode(PorterDuff.Mode mode) {
        if (this.f2275d != null) {
            DrawableCompat.setTintMode(this.f2275d, mode);
            return;
        }
        C0488g gVar = this.f2110p;
        if (gVar.f2169d != mode) {
            gVar.f2169d = mode;
            this.f2111q = m71012a(this.f2111q, gVar.f2168c, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        C0488g gVar;
        if (this.f2275d != null) {
            return this.f2275d.isStateful();
        }
        return super.isStateful() || ((gVar = this.f2110p) != null && (gVar.m70973d() || (this.f2110p.f2168c != null && this.f2110p.f2168c.isStateful())));
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        if (this.f2275d != null) {
            return this.f2275d.setState(iArr);
        }
        boolean z = false;
        C0488g gVar = this.f2110p;
        if (!(gVar.f2168c == null || gVar.f2169d == null)) {
            this.f2111q = m71012a(this.f2111q, gVar.f2168c, gVar.f2169d);
            invalidateSelf();
            z = true;
        }
        if (!gVar.m70973d() || !gVar.m70978a(iArr)) {
            return z;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        if (this.f2275d != null) {
            return this.f2275d.getOpacity();
        }
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        if (this.f2275d != null) {
            return this.f2275d.getIntrinsicWidth();
        }
        return (int) this.f2110p.f2167b.f2153d;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        if (this.f2275d != null) {
            return this.f2275d.getIntrinsicHeight();
        }
        return (int) this.f2110p.f2167b.f2154e;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        if (this.f2275d == null) {
            return false;
        }
        DrawableCompat.canApplyTheme(this.f2275d);
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        if (this.f2275d != null) {
            return DrawableCompat.isAutoMirrored(this.f2275d);
        }
        return this.f2110p.f2170e;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z) {
        if (this.f2275d != null) {
            DrawableCompat.setAutoMirrored(this.f2275d, z);
        } else {
            this.f2110p.f2170e = z;
        }
    }

    @RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: a */
    public float m71018a() {
        C0488g gVar = this.f2110p;
        if (gVar == null || gVar.f2167b == null || this.f2110p.f2167b.f2153d == 0.0f || this.f2110p.f2167b.f2154e == 0.0f || this.f2110p.f2167b.f2156g == 0.0f || this.f2110p.f2167b.f2155f == 0.0f) {
            return 1.0f;
        }
        float f = this.f2110p.f2167b.f2153d;
        float f2 = this.f2110p.f2167b.f2154e;
        return Math.min(this.f2110p.f2167b.f2155f / f, this.f2110p.f2167b.f2156g / f2);
    }

    @AbstractC0209ag
    /* renamed from: a */
    public static VectorDrawableCompat m71015a(@AbstractC0208af Resources resources, @AbstractC0242p int i, @AbstractC0209ag Resources.Theme theme) {
        int next;
        if (Build.VERSION.SDK_INT >= 24) {
            VectorDrawableCompat vectorDrawableCompat = new VectorDrawableCompat();
            vectorDrawableCompat.f2275d = ResourcesCompat.getDrawable(resources, i, theme);
            vectorDrawableCompat.f2115u = new C0489h(vectorDrawableCompat.f2275d.getConstantState());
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
                return m71014a(resources, xml, asAttributeSet, theme);
            }
            throw new XmlPullParserException("No start tag found");
        } catch (IOException e) {
            Log.e(f2096a, "parser error", e);
            return null;
        } catch (XmlPullParserException e2) {
            Log.e(f2096a, "parser error", e2);
            return null;
        }
    }

    /* renamed from: a */
    public static VectorDrawableCompat m71014a(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        VectorDrawableCompat vectorDrawableCompat = new VectorDrawableCompat();
        vectorDrawableCompat.inflate(resources, xmlPullParser, attributeSet, theme);
        return vectorDrawableCompat;
    }

    /* renamed from: a */
    static int m71017a(int i, float f) {
        return (i & 16777215) | (((int) (Color.alpha(i) * f)) << 24);
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        if (this.f2275d != null) {
            this.f2275d.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        if (this.f2275d != null) {
            DrawableCompat.inflate(this.f2275d, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        C0488g gVar = this.f2110p;
        gVar.f2167b = new C0487f();
        TypedArray obtainAttributes = TypedArrayUtils.obtainAttributes(resources, theme, attributeSet, C0490a.f2206a);
        m71013a(obtainAttributes, xmlPullParser);
        obtainAttributes.recycle();
        gVar.f2166a = getChangingConfigurations();
        gVar.f2177l = true;
        m71007b(resources, xmlPullParser, attributeSet, theme);
        this.f2111q = m71012a(this.f2111q, gVar.f2168c, gVar.f2169d);
    }

    /* renamed from: a */
    private static PorterDuff.Mode m71016a(int i, PorterDuff.Mode mode) {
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
    private void m71013a(TypedArray typedArray, XmlPullParser xmlPullParser) throws XmlPullParserException {
        C0488g gVar = this.f2110p;
        C0487f fVar = gVar.f2167b;
        gVar.f2169d = m71016a(TypedArrayUtils.getNamedInt(typedArray, xmlPullParser, "tintMode", 6, -1), PorterDuff.Mode.SRC_IN);
        ColorStateList colorStateList = typedArray.getColorStateList(1);
        if (colorStateList != null) {
            gVar.f2168c = colorStateList;
        }
        gVar.f2170e = TypedArrayUtils.getNamedBoolean(typedArray, xmlPullParser, "autoMirrored", 5, gVar.f2170e);
        fVar.f2155f = TypedArrayUtils.getNamedFloat(typedArray, xmlPullParser, "viewportWidth", 7, fVar.f2155f);
        fVar.f2156g = TypedArrayUtils.getNamedFloat(typedArray, xmlPullParser, "viewportHeight", 8, fVar.f2156g);
        if (fVar.f2155f <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        } else if (fVar.f2156g > 0.0f) {
            fVar.f2153d = typedArray.getDimension(3, fVar.f2153d);
            fVar.f2154e = typedArray.getDimension(2, fVar.f2154e);
            if (fVar.f2153d <= 0.0f) {
                throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires width > 0");
            } else if (fVar.f2154e > 0.0f) {
                fVar.setAlpha(TypedArrayUtils.getNamedFloat(typedArray, xmlPullParser, "alpha", 4, fVar.getAlpha()));
                String string = typedArray.getString(0);
                if (string != null) {
                    fVar.f2158i = string;
                    fVar.f2160k.put(string, fVar);
                }
            } else {
                throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires height > 0");
            }
        } else {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        }
    }

    /* renamed from: b */
    private void m71007b(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        C0488g gVar = this.f2110p;
        C0487f fVar = gVar.f2167b;
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(fVar.f2152c);
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        boolean z = true;
        while (eventType != 1 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                C0484c cVar = (C0484c) arrayDeque.peek();
                if (f2100f.equals(name)) {
                    C0483b bVar = new C0483b();
                    bVar.m71002a(resources, attributeSet, theme, xmlPullParser);
                    cVar.f2134b.add(bVar);
                    if (bVar.getPathName() != null) {
                        fVar.f2160k.put(bVar.getPathName(), bVar);
                    }
                    z = false;
                    gVar.f2166a = bVar.f2148o | gVar.f2166a;
                } else if (f2098c.equals(name)) {
                    C0482a aVar = new C0482a();
                    aVar.m71006a(resources, attributeSet, theme, xmlPullParser);
                    cVar.f2134b.add(aVar);
                    if (aVar.getPathName() != null) {
                        fVar.f2160k.put(aVar.getPathName(), aVar);
                    }
                    gVar.f2166a = aVar.f2148o | gVar.f2166a;
                } else if (f2099e.equals(name)) {
                    C0484c cVar2 = new C0484c();
                    cVar2.m70999a(resources, attributeSet, theme, xmlPullParser);
                    cVar.f2134b.add(cVar2);
                    arrayDeque.push(cVar2);
                    if (cVar2.getGroupName() != null) {
                        fVar.f2160k.put(cVar2.getGroupName(), cVar2);
                    }
                    gVar.f2166a = cVar2.f2137e | gVar.f2166a;
                }
            } else if (eventType == 3 && f2099e.equals(xmlPullParser.getName())) {
                arrayDeque.pop();
            }
            eventType = xmlPullParser.next();
        }
        if (z) {
            throw new XmlPullParserException("no path defined");
        }
    }

    /* renamed from: a */
    private void m71011a(C0484c cVar, int i) {
        String str = "";
        for (int i2 = 0; i2 < i; i2++) {
            str = str + "    ";
        }
        Log.v(f2096a, str + "current group is :" + cVar.getGroupName() + " rotation is " + cVar.f2135c);
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("matrix is :");
        sb.append(cVar.getLocalMatrix().toString());
        Log.v(f2096a, sb.toString());
        for (int i3 = 0; i3 < cVar.f2134b.size(); i3++) {
            AbstractC0485d dVar = cVar.f2134b.get(i3);
            if (dVar instanceof C0484c) {
                m71011a((C0484c) dVar, i + 1);
            } else {
                ((AbstractC0486e) dVar).m70994a(i + 1);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m71009a(boolean z) {
        this.f2114t = z;
    }

    /* renamed from: b */
    private boolean m71008b() {
        return Build.VERSION.SDK_INT >= 17 && isAutoMirrored() && DrawableCompat.getLayoutDirection(this) == 1;
    }

    @Override // android.support.graphics.drawable.AbstractC0499g, android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        if (this.f2275d != null) {
            this.f2275d.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        if (this.f2275d != null) {
            return this.f2275d.getChangingConfigurations();
        }
        return super.getChangingConfigurations() | this.f2110p.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        if (this.f2275d != null) {
            this.f2275d.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void scheduleSelf(Runnable runnable, long j) {
        if (this.f2275d != null) {
            this.f2275d.scheduleSelf(runnable, j);
        } else {
            super.scheduleSelf(runnable, j);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        if (this.f2275d != null) {
            return this.f2275d.setVisible(z, z2);
        }
        return super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Drawable
    public void unscheduleSelf(Runnable runnable) {
        if (this.f2275d != null) {
            this.f2275d.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }

    @AbstractC0213ak(m72229a = 24)
    /* renamed from: android.support.graphics.drawable.VectorDrawableCompat$h */
    /* loaded from: classes3.dex */
    private static class C0489h extends Drawable.ConstantState {

        /* renamed from: a */
        private final Drawable.ConstantState f2179a;

        public C0489h(Drawable.ConstantState constantState) {
            this.f2179a = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            VectorDrawableCompat vectorDrawableCompat = new VectorDrawableCompat();
            vectorDrawableCompat.f2275d = (VectorDrawable) this.f2179a.newDrawable();
            return vectorDrawableCompat;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            VectorDrawableCompat vectorDrawableCompat = new VectorDrawableCompat();
            vectorDrawableCompat.f2275d = (VectorDrawable) this.f2179a.newDrawable(resources);
            return vectorDrawableCompat;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources, Resources.Theme theme) {
            VectorDrawableCompat vectorDrawableCompat = new VectorDrawableCompat();
            vectorDrawableCompat.f2275d = (VectorDrawable) this.f2179a.newDrawable(resources, theme);
            return vectorDrawableCompat;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            return this.f2179a.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f2179a.getChangingConfigurations();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: android.support.graphics.drawable.VectorDrawableCompat$g */
    /* loaded from: classes3.dex */
    public static class C0488g extends Drawable.ConstantState {

        /* renamed from: a */
        int f2166a;

        /* renamed from: b */
        C0487f f2167b;

        /* renamed from: c */
        ColorStateList f2168c;

        /* renamed from: d */
        PorterDuff.Mode f2169d;

        /* renamed from: e */
        boolean f2170e;

        /* renamed from: f */
        Bitmap f2171f;

        /* renamed from: g */
        int[] f2172g;

        /* renamed from: h */
        ColorStateList f2173h;

        /* renamed from: i */
        PorterDuff.Mode f2174i;

        /* renamed from: j */
        int f2175j;

        /* renamed from: k */
        boolean f2176k;

        /* renamed from: l */
        boolean f2177l;

        /* renamed from: m */
        Paint f2178m;

        public C0488g(C0488g gVar) {
            this.f2168c = null;
            this.f2169d = VectorDrawableCompat.f2097b;
            if (gVar != null) {
                this.f2166a = gVar.f2166a;
                this.f2167b = new C0487f(gVar.f2167b);
                if (gVar.f2167b.f2151b != null) {
                    this.f2167b.f2151b = new Paint(gVar.f2167b.f2151b);
                }
                if (gVar.f2167b.f2150a != null) {
                    this.f2167b.f2150a = new Paint(gVar.f2167b.f2150a);
                }
                this.f2168c = gVar.f2168c;
                this.f2169d = gVar.f2169d;
                this.f2170e = gVar.f2170e;
            }
        }

        /* renamed from: a */
        public void m70980a(Canvas canvas, ColorFilter colorFilter, Rect rect) {
            canvas.drawBitmap(this.f2171f, (Rect) null, rect, m70979a(colorFilter));
        }

        /* renamed from: a */
        public boolean m70982a() {
            return this.f2167b.getRootAlpha() < 255;
        }

        /* renamed from: a */
        public Paint m70979a(ColorFilter colorFilter) {
            if (!m70982a() && colorFilter == null) {
                return null;
            }
            if (this.f2178m == null) {
                this.f2178m = new Paint();
                this.f2178m.setFilterBitmap(true);
            }
            this.f2178m.setAlpha(this.f2167b.getRootAlpha());
            this.f2178m.setColorFilter(colorFilter);
            return this.f2178m;
        }

        /* renamed from: a */
        public void m70981a(int i, int i2) {
            this.f2171f.eraseColor(0);
            this.f2167b.m70987a(new Canvas(this.f2171f), i, i2, (ColorFilter) null);
        }

        /* renamed from: b */
        public void m70976b(int i, int i2) {
            if (this.f2171f == null || !m70974c(i, i2)) {
                this.f2171f = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                this.f2177l = true;
            }
        }

        /* renamed from: c */
        public boolean m70974c(int i, int i2) {
            return i == this.f2171f.getWidth() && i2 == this.f2171f.getHeight();
        }

        /* renamed from: b */
        public boolean m70977b() {
            return !this.f2177l && this.f2173h == this.f2168c && this.f2174i == this.f2169d && this.f2176k == this.f2170e && this.f2175j == this.f2167b.getRootAlpha();
        }

        /* renamed from: c */
        public void m70975c() {
            this.f2173h = this.f2168c;
            this.f2174i = this.f2169d;
            this.f2175j = this.f2167b.getRootAlpha();
            this.f2176k = this.f2170e;
            this.f2177l = false;
        }

        public C0488g() {
            this.f2168c = null;
            this.f2169d = VectorDrawableCompat.f2097b;
            this.f2167b = new C0487f();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @AbstractC0208af
        public Drawable newDrawable() {
            return new VectorDrawableCompat(this);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @AbstractC0208af
        public Drawable newDrawable(Resources resources) {
            return new VectorDrawableCompat(this);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f2166a;
        }

        /* renamed from: d */
        public boolean m70973d() {
            return this.f2167b.m70989a();
        }

        /* renamed from: a */
        public boolean m70978a(int[] iArr) {
            boolean a = this.f2167b.m70983a(iArr);
            this.f2177l |= a;
            return a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: android.support.graphics.drawable.VectorDrawableCompat$f */
    /* loaded from: classes3.dex */
    public static class C0487f {

        /* renamed from: n */
        private static final Matrix f2149n = new Matrix();

        /* renamed from: a */
        Paint f2150a;

        /* renamed from: b */
        Paint f2151b;

        /* renamed from: c */
        final C0484c f2152c;

        /* renamed from: d */
        float f2153d;

        /* renamed from: e */
        float f2154e;

        /* renamed from: f */
        float f2155f;

        /* renamed from: g */
        float f2156g;

        /* renamed from: h */
        int f2157h;

        /* renamed from: i */
        String f2158i;

        /* renamed from: j */
        Boolean f2159j;

        /* renamed from: k */
        final ArrayMap<String, Object> f2160k;

        /* renamed from: l */
        private final Path f2161l;

        /* renamed from: m */
        private final Path f2162m;

        /* renamed from: o */
        private final Matrix f2163o;

        /* renamed from: p */
        private PathMeasure f2164p;

        /* renamed from: q */
        private int f2165q;

        /* renamed from: a */
        private static float m70988a(float f, float f2, float f3, float f4) {
            return (f * f4) - (f2 * f3);
        }

        public C0487f() {
            this.f2163o = new Matrix();
            this.f2153d = 0.0f;
            this.f2154e = 0.0f;
            this.f2155f = 0.0f;
            this.f2156g = 0.0f;
            this.f2157h = 255;
            this.f2158i = null;
            this.f2159j = null;
            this.f2160k = new ArrayMap<>();
            this.f2152c = new C0484c();
            this.f2161l = new Path();
            this.f2162m = new Path();
        }

        public void setRootAlpha(int i) {
            this.f2157h = i;
        }

        public int getRootAlpha() {
            return this.f2157h;
        }

        public void setAlpha(float f) {
            setRootAlpha((int) (f * 255.0f));
        }

        public float getAlpha() {
            return getRootAlpha() / 255.0f;
        }

        public C0487f(C0487f fVar) {
            this.f2163o = new Matrix();
            this.f2153d = 0.0f;
            this.f2154e = 0.0f;
            this.f2155f = 0.0f;
            this.f2156g = 0.0f;
            this.f2157h = 255;
            this.f2158i = null;
            this.f2159j = null;
            this.f2160k = new ArrayMap<>();
            this.f2152c = new C0484c(fVar.f2152c, this.f2160k);
            this.f2161l = new Path(fVar.f2161l);
            this.f2162m = new Path(fVar.f2162m);
            this.f2153d = fVar.f2153d;
            this.f2154e = fVar.f2154e;
            this.f2155f = fVar.f2155f;
            this.f2156g = fVar.f2156g;
            this.f2165q = fVar.f2165q;
            this.f2157h = fVar.f2157h;
            this.f2158i = fVar.f2158i;
            String str = fVar.f2158i;
            if (str != null) {
                this.f2160k.put(str, this);
            }
            this.f2159j = fVar.f2159j;
        }

        /* renamed from: a */
        private void m70985a(C0484c cVar, Matrix matrix, Canvas canvas, int i, int i2, ColorFilter colorFilter) {
            cVar.f2133a.set(matrix);
            cVar.f2133a.preConcat(cVar.f2136d);
            canvas.save();
            for (int i3 = 0; i3 < cVar.f2134b.size(); i3++) {
                AbstractC0485d dVar = cVar.f2134b.get(i3);
                if (dVar instanceof C0484c) {
                    m70985a((C0484c) dVar, cVar.f2133a, canvas, i, i2, colorFilter);
                } else if (dVar instanceof AbstractC0486e) {
                    m70984a(cVar, (AbstractC0486e) dVar, canvas, i, i2, colorFilter);
                }
            }
            canvas.restore();
        }

        /* renamed from: a */
        public void m70987a(Canvas canvas, int i, int i2, ColorFilter colorFilter) {
            m70985a(this.f2152c, f2149n, canvas, i, i2, colorFilter);
        }

        /* renamed from: a */
        private void m70984a(C0484c cVar, AbstractC0486e eVar, Canvas canvas, int i, int i2, ColorFilter colorFilter) {
            float f = i / this.f2155f;
            float f2 = i2 / this.f2156g;
            float min = Math.min(f, f2);
            Matrix matrix = cVar.f2133a;
            this.f2163o.set(matrix);
            this.f2163o.postScale(f, f2);
            float a = m70986a(matrix);
            if (a != 0.0f) {
                eVar.m70992a(this.f2161l);
                Path path = this.f2161l;
                this.f2162m.reset();
                if (eVar.mo70995a()) {
                    this.f2162m.addPath(path, this.f2163o);
                    canvas.clipPath(this.f2162m);
                    return;
                }
                C0483b bVar = (C0483b) eVar;
                if (!(bVar.f2126g == 0.0f && bVar.f2127h == 1.0f)) {
                    float f3 = (bVar.f2126g + bVar.f2128i) % 1.0f;
                    float f4 = (bVar.f2127h + bVar.f2128i) % 1.0f;
                    if (this.f2164p == null) {
                        this.f2164p = new PathMeasure();
                    }
                    this.f2164p.setPath(this.f2161l, false);
                    float length = this.f2164p.getLength();
                    float f5 = f3 * length;
                    float f6 = f4 * length;
                    path.reset();
                    if (f5 > f6) {
                        this.f2164p.getSegment(f5, length, path, true);
                        this.f2164p.getSegment(0.0f, f6, path, true);
                    } else {
                        this.f2164p.getSegment(f5, f6, path, true);
                    }
                    path.rLineTo(0.0f, 0.0f);
                }
                this.f2162m.addPath(path, this.f2163o);
                if (bVar.f2122c.willDraw()) {
                    ComplexColorCompat complexColorCompat = bVar.f2122c;
                    if (this.f2151b == null) {
                        this.f2151b = new Paint(1);
                        this.f2151b.setStyle(Paint.Style.FILL);
                    }
                    Paint paint = this.f2151b;
                    if (complexColorCompat.isGradient()) {
                        Shader shader = complexColorCompat.getShader();
                        shader.setLocalMatrix(this.f2163o);
                        paint.setShader(shader);
                        paint.setAlpha(Math.round(bVar.f2125f * 255.0f));
                    } else {
                        paint.setColor(VectorDrawableCompat.m71017a(complexColorCompat.getColor(), bVar.f2125f));
                    }
                    paint.setColorFilter(colorFilter);
                    this.f2162m.setFillType(bVar.f2124e == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                    canvas.drawPath(this.f2162m, paint);
                }
                if (bVar.f2120a.willDraw()) {
                    ComplexColorCompat complexColorCompat2 = bVar.f2120a;
                    if (this.f2150a == null) {
                        this.f2150a = new Paint(1);
                        this.f2150a.setStyle(Paint.Style.STROKE);
                    }
                    Paint paint2 = this.f2150a;
                    if (bVar.f2130k != null) {
                        paint2.setStrokeJoin(bVar.f2130k);
                    }
                    if (bVar.f2129j != null) {
                        paint2.setStrokeCap(bVar.f2129j);
                    }
                    paint2.setStrokeMiter(bVar.f2131l);
                    if (complexColorCompat2.isGradient()) {
                        Shader shader2 = complexColorCompat2.getShader();
                        shader2.setLocalMatrix(this.f2163o);
                        paint2.setShader(shader2);
                        paint2.setAlpha(Math.round(bVar.f2123d * 255.0f));
                    } else {
                        paint2.setColor(VectorDrawableCompat.m71017a(complexColorCompat2.getColor(), bVar.f2123d));
                    }
                    paint2.setColorFilter(colorFilter);
                    paint2.setStrokeWidth(bVar.f2121b * min * a);
                    canvas.drawPath(this.f2162m, paint2);
                }
            }
        }

        /* renamed from: a */
        private float m70986a(Matrix matrix) {
            float[] fArr = {0.0f, 1.0f, 1.0f, 0.0f};
            matrix.mapVectors(fArr);
            float a = m70988a(fArr[0], fArr[1], fArr[2], fArr[3]);
            float max = Math.max((float) Math.hypot(fArr[0], fArr[1]), (float) Math.hypot(fArr[2], fArr[3]));
            if (max > 0.0f) {
                return Math.abs(a) / max;
            }
            return 0.0f;
        }

        /* renamed from: a */
        public boolean m70989a() {
            if (this.f2159j == null) {
                this.f2159j = Boolean.valueOf(this.f2152c.mo70996c());
            }
            return this.f2159j.booleanValue();
        }

        /* renamed from: a */
        public boolean m70983a(int[] iArr) {
            return this.f2152c.mo70997a(iArr);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: android.support.graphics.drawable.VectorDrawableCompat$d */
    /* loaded from: classes3.dex */
    public static abstract class AbstractC0485d {
        /* renamed from: a */
        public boolean mo70997a(int[] iArr) {
            return false;
        }

        /* renamed from: c */
        public boolean mo70996c() {
            return false;
        }

        private AbstractC0485d() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: android.support.graphics.drawable.VectorDrawableCompat$c */
    /* loaded from: classes3.dex */
    public static class C0484c extends AbstractC0485d {

        /* renamed from: a */
        final Matrix f2133a;

        /* renamed from: b */
        final ArrayList<AbstractC0485d> f2134b;

        /* renamed from: c */
        float f2135c;

        /* renamed from: d */
        final Matrix f2136d;

        /* renamed from: e */
        int f2137e;

        /* renamed from: f */
        private float f2138f;

        /* renamed from: g */
        private float f2139g;

        /* renamed from: h */
        private float f2140h;

        /* renamed from: i */
        private float f2141i;

        /* renamed from: j */
        private float f2142j;

        /* renamed from: k */
        private float f2143k;

        /* renamed from: l */
        private int[] f2144l;

        /* renamed from: m */
        private String f2145m;

        public C0484c(C0484c cVar, ArrayMap<String, Object> arrayMap) {
            super();
            AbstractC0486e eVar;
            this.f2133a = new Matrix();
            this.f2134b = new ArrayList<>();
            this.f2135c = 0.0f;
            this.f2138f = 0.0f;
            this.f2139g = 0.0f;
            this.f2140h = 1.0f;
            this.f2141i = 1.0f;
            this.f2142j = 0.0f;
            this.f2143k = 0.0f;
            this.f2136d = new Matrix();
            this.f2145m = null;
            this.f2135c = cVar.f2135c;
            this.f2138f = cVar.f2138f;
            this.f2139g = cVar.f2139g;
            this.f2140h = cVar.f2140h;
            this.f2141i = cVar.f2141i;
            this.f2142j = cVar.f2142j;
            this.f2143k = cVar.f2143k;
            this.f2144l = cVar.f2144l;
            this.f2145m = cVar.f2145m;
            this.f2137e = cVar.f2137e;
            String str = this.f2145m;
            if (str != null) {
                arrayMap.put(str, this);
            }
            this.f2136d.set(cVar.f2136d);
            ArrayList<AbstractC0485d> arrayList = cVar.f2134b;
            for (int i = 0; i < arrayList.size(); i++) {
                AbstractC0485d dVar = arrayList.get(i);
                if (dVar instanceof C0484c) {
                    this.f2134b.add(new C0484c((C0484c) dVar, arrayMap));
                } else {
                    if (dVar instanceof C0483b) {
                        eVar = new C0483b((C0483b) dVar);
                    } else if (dVar instanceof C0482a) {
                        eVar = new C0482a((C0482a) dVar);
                    } else {
                        throw new IllegalStateException("Unknown object in the tree!");
                    }
                    this.f2134b.add(eVar);
                    if (eVar.f2147n != null) {
                        arrayMap.put(eVar.f2147n, eVar);
                    }
                }
            }
        }

        public C0484c() {
            super();
            this.f2133a = new Matrix();
            this.f2134b = new ArrayList<>();
            this.f2135c = 0.0f;
            this.f2138f = 0.0f;
            this.f2139g = 0.0f;
            this.f2140h = 1.0f;
            this.f2141i = 1.0f;
            this.f2142j = 0.0f;
            this.f2143k = 0.0f;
            this.f2136d = new Matrix();
            this.f2145m = null;
        }

        public String getGroupName() {
            return this.f2145m;
        }

        public Matrix getLocalMatrix() {
            return this.f2136d;
        }

        /* renamed from: a */
        public void m70999a(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            TypedArray obtainAttributes = TypedArrayUtils.obtainAttributes(resources, theme, attributeSet, C0490a.f2241k);
            m70998a(obtainAttributes, xmlPullParser);
            obtainAttributes.recycle();
        }

        /* renamed from: a */
        private void m70998a(TypedArray typedArray, XmlPullParser xmlPullParser) {
            this.f2144l = null;
            this.f2135c = TypedArrayUtils.getNamedFloat(typedArray, xmlPullParser, "rotation", 5, this.f2135c);
            this.f2138f = typedArray.getFloat(1, this.f2138f);
            this.f2139g = typedArray.getFloat(2, this.f2139g);
            this.f2140h = TypedArrayUtils.getNamedFloat(typedArray, xmlPullParser, "scaleX", 3, this.f2140h);
            this.f2141i = TypedArrayUtils.getNamedFloat(typedArray, xmlPullParser, "scaleY", 4, this.f2141i);
            this.f2142j = TypedArrayUtils.getNamedFloat(typedArray, xmlPullParser, "translateX", 6, this.f2142j);
            this.f2143k = TypedArrayUtils.getNamedFloat(typedArray, xmlPullParser, "translateY", 7, this.f2143k);
            String string = typedArray.getString(0);
            if (string != null) {
                this.f2145m = string;
            }
            m71000a();
        }

        /* renamed from: a */
        private void m71000a() {
            this.f2136d.reset();
            this.f2136d.postTranslate(-this.f2138f, -this.f2139g);
            this.f2136d.postScale(this.f2140h, this.f2141i);
            this.f2136d.postRotate(this.f2135c, 0.0f, 0.0f);
            this.f2136d.postTranslate(this.f2142j + this.f2138f, this.f2143k + this.f2139g);
        }

        public float getRotation() {
            return this.f2135c;
        }

        public void setRotation(float f) {
            if (f != this.f2135c) {
                this.f2135c = f;
                m71000a();
            }
        }

        public float getPivotX() {
            return this.f2138f;
        }

        public void setPivotX(float f) {
            if (f != this.f2138f) {
                this.f2138f = f;
                m71000a();
            }
        }

        public float getPivotY() {
            return this.f2139g;
        }

        public void setPivotY(float f) {
            if (f != this.f2139g) {
                this.f2139g = f;
                m71000a();
            }
        }

        public float getScaleX() {
            return this.f2140h;
        }

        public void setScaleX(float f) {
            if (f != this.f2140h) {
                this.f2140h = f;
                m71000a();
            }
        }

        public float getScaleY() {
            return this.f2141i;
        }

        public void setScaleY(float f) {
            if (f != this.f2141i) {
                this.f2141i = f;
                m71000a();
            }
        }

        public float getTranslateX() {
            return this.f2142j;
        }

        public void setTranslateX(float f) {
            if (f != this.f2142j) {
                this.f2142j = f;
                m71000a();
            }
        }

        public float getTranslateY() {
            return this.f2143k;
        }

        public void setTranslateY(float f) {
            if (f != this.f2143k) {
                this.f2143k = f;
                m71000a();
            }
        }

        @Override // android.support.graphics.drawable.VectorDrawableCompat.AbstractC0485d
        /* renamed from: c */
        public boolean mo70996c() {
            for (int i = 0; i < this.f2134b.size(); i++) {
                if (this.f2134b.get(i).mo70996c()) {
                    return true;
                }
            }
            return false;
        }

        @Override // android.support.graphics.drawable.VectorDrawableCompat.AbstractC0485d
        /* renamed from: a */
        public boolean mo70997a(int[] iArr) {
            boolean z = false;
            for (int i = 0; i < this.f2134b.size(); i++) {
                z |= this.f2134b.get(i).mo70997a(iArr);
            }
            return z;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: android.support.graphics.drawable.VectorDrawableCompat$e */
    /* loaded from: classes3.dex */
    public static abstract class AbstractC0486e extends AbstractC0485d {

        /* renamed from: m */
        protected PathParser.PathDataNode[] f2146m;

        /* renamed from: n */
        String f2147n;

        /* renamed from: o */
        int f2148o;

        /* renamed from: a */
        public void mo70993a(Resources.Theme theme) {
        }

        /* renamed from: a */
        public boolean mo70995a() {
            return false;
        }

        /* renamed from: b */
        public boolean mo70990b() {
            return false;
        }

        public AbstractC0486e() {
            super();
            this.f2146m = null;
        }

        /* renamed from: a */
        public void m70994a(int i) {
            String str = "";
            for (int i2 = 0; i2 < i; i2++) {
                str = str + "    ";
            }
            Log.v(VectorDrawableCompat.f2096a, str + "current path is :" + this.f2147n + " pathData is " + m70991a(this.f2146m));
        }

        /* renamed from: a */
        public String m70991a(PathParser.PathDataNode[] pathDataNodeArr) {
            float[] fArr;
            String str = ConstantUtils.PLACEHOLDER_STR_ONE;
            int i = 0;
            while (i < pathDataNodeArr.length) {
                String str2 = str + pathDataNodeArr[i].mType + C16737c.f52579I;
                for (int i2 = 0; i2 < pathDataNodeArr[i].mParams.length; i2++) {
                    str2 = str2 + fArr[i2] + C16737c.f52602r;
                }
                i++;
                str = str2;
            }
            return str;
        }

        public AbstractC0486e(AbstractC0486e eVar) {
            super();
            this.f2146m = null;
            this.f2147n = eVar.f2147n;
            this.f2148o = eVar.f2148o;
            this.f2146m = PathParser.deepCopyNodes(eVar.f2146m);
        }

        /* renamed from: a */
        public void m70992a(Path path) {
            path.reset();
            PathParser.PathDataNode[] pathDataNodeArr = this.f2146m;
            if (pathDataNodeArr != null) {
                PathParser.PathDataNode.nodesToPath(pathDataNodeArr, path);
            }
        }

        public String getPathName() {
            return this.f2147n;
        }

        public PathParser.PathDataNode[] getPathData() {
            return this.f2146m;
        }

        public void setPathData(PathParser.PathDataNode[] pathDataNodeArr) {
            if (!PathParser.canMorph(this.f2146m, pathDataNodeArr)) {
                this.f2146m = PathParser.deepCopyNodes(pathDataNodeArr);
            } else {
                PathParser.updateNodes(this.f2146m, pathDataNodeArr);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: android.support.graphics.drawable.VectorDrawableCompat$a */
    /* loaded from: classes3.dex */
    public static class C0482a extends AbstractC0486e {
        @Override // android.support.graphics.drawable.VectorDrawableCompat.AbstractC0486e
        /* renamed from: a */
        public boolean mo70995a() {
            return true;
        }

        public C0482a() {
        }

        public C0482a(C0482a aVar) {
            super(aVar);
        }

        /* renamed from: a */
        public void m71006a(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            if (TypedArrayUtils.hasAttribute(xmlPullParser, "pathData")) {
                TypedArray obtainAttributes = TypedArrayUtils.obtainAttributes(resources, theme, attributeSet, C0490a.f2188I);
                m71005a(obtainAttributes);
                obtainAttributes.recycle();
            }
        }

        /* renamed from: a */
        private void m71005a(TypedArray typedArray) {
            String string = typedArray.getString(0);
            if (string != null) {
                this.f2147n = string;
            }
            String string2 = typedArray.getString(1);
            if (string2 != null) {
                this.f2146m = PathParser.createNodesFromPathData(string2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: android.support.graphics.drawable.VectorDrawableCompat$b */
    /* loaded from: classes3.dex */
    public static class C0483b extends AbstractC0486e {

        /* renamed from: q */
        private static final int f2119q = 0;

        /* renamed from: a */
        ComplexColorCompat f2120a;

        /* renamed from: b */
        float f2121b;

        /* renamed from: c */
        ComplexColorCompat f2122c;

        /* renamed from: d */
        float f2123d;

        /* renamed from: e */
        int f2124e;

        /* renamed from: f */
        float f2125f;

        /* renamed from: g */
        float f2126g;

        /* renamed from: h */
        float f2127h;

        /* renamed from: i */
        float f2128i;

        /* renamed from: j */
        Paint.Cap f2129j;

        /* renamed from: k */
        Paint.Join f2130k;

        /* renamed from: l */
        float f2131l;

        /* renamed from: p */
        private int[] f2132p;

        public C0483b() {
            this.f2121b = 0.0f;
            this.f2123d = 1.0f;
            this.f2124e = 0;
            this.f2125f = 1.0f;
            this.f2126g = 0.0f;
            this.f2127h = 1.0f;
            this.f2128i = 0.0f;
            this.f2129j = Paint.Cap.BUTT;
            this.f2130k = Paint.Join.MITER;
            this.f2131l = 4.0f;
        }

        public C0483b(C0483b bVar) {
            super(bVar);
            this.f2121b = 0.0f;
            this.f2123d = 1.0f;
            this.f2124e = 0;
            this.f2125f = 1.0f;
            this.f2126g = 0.0f;
            this.f2127h = 1.0f;
            this.f2128i = 0.0f;
            this.f2129j = Paint.Cap.BUTT;
            this.f2130k = Paint.Join.MITER;
            this.f2131l = 4.0f;
            this.f2132p = bVar.f2132p;
            this.f2120a = bVar.f2120a;
            this.f2121b = bVar.f2121b;
            this.f2123d = bVar.f2123d;
            this.f2122c = bVar.f2122c;
            this.f2124e = bVar.f2124e;
            this.f2125f = bVar.f2125f;
            this.f2126g = bVar.f2126g;
            this.f2127h = bVar.f2127h;
            this.f2128i = bVar.f2128i;
            this.f2129j = bVar.f2129j;
            this.f2130k = bVar.f2130k;
            this.f2131l = bVar.f2131l;
        }

        /* renamed from: a */
        private Paint.Cap m71004a(int i, Paint.Cap cap) {
            if (i == 0) {
                return Paint.Cap.BUTT;
            }
            if (i != 1) {
                return i != 2 ? cap : Paint.Cap.SQUARE;
            }
            return Paint.Cap.ROUND;
        }

        /* renamed from: a */
        private Paint.Join m71003a(int i, Paint.Join join) {
            if (i == 0) {
                return Paint.Join.MITER;
            }
            if (i != 1) {
                return i != 2 ? join : Paint.Join.BEVEL;
            }
            return Paint.Join.ROUND;
        }

        @Override // android.support.graphics.drawable.VectorDrawableCompat.AbstractC0486e
        /* renamed from: b */
        public boolean mo70990b() {
            return this.f2132p != null;
        }

        /* renamed from: a */
        public void m71002a(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            TypedArray obtainAttributes = TypedArrayUtils.obtainAttributes(resources, theme, attributeSet, C0490a.f2250t);
            m71001a(obtainAttributes, xmlPullParser, theme);
            obtainAttributes.recycle();
        }

        /* renamed from: a */
        private void m71001a(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme) {
            this.f2132p = null;
            if (TypedArrayUtils.hasAttribute(xmlPullParser, "pathData")) {
                String string = typedArray.getString(0);
                if (string != null) {
                    this.f2147n = string;
                }
                String string2 = typedArray.getString(2);
                if (string2 != null) {
                    this.f2146m = PathParser.createNodesFromPathData(string2);
                }
                this.f2122c = TypedArrayUtils.getNamedComplexColor(typedArray, xmlPullParser, theme, "fillColor", 1, 0);
                this.f2125f = TypedArrayUtils.getNamedFloat(typedArray, xmlPullParser, "fillAlpha", 12, this.f2125f);
                this.f2129j = m71004a(TypedArrayUtils.getNamedInt(typedArray, xmlPullParser, "strokeLineCap", 8, -1), this.f2129j);
                this.f2130k = m71003a(TypedArrayUtils.getNamedInt(typedArray, xmlPullParser, "strokeLineJoin", 9, -1), this.f2130k);
                this.f2131l = TypedArrayUtils.getNamedFloat(typedArray, xmlPullParser, "strokeMiterLimit", 10, this.f2131l);
                this.f2120a = TypedArrayUtils.getNamedComplexColor(typedArray, xmlPullParser, theme, "strokeColor", 3, 0);
                this.f2123d = TypedArrayUtils.getNamedFloat(typedArray, xmlPullParser, "strokeAlpha", 11, this.f2123d);
                this.f2121b = TypedArrayUtils.getNamedFloat(typedArray, xmlPullParser, "strokeWidth", 4, this.f2121b);
                this.f2127h = TypedArrayUtils.getNamedFloat(typedArray, xmlPullParser, "trimPathEnd", 6, this.f2127h);
                this.f2128i = TypedArrayUtils.getNamedFloat(typedArray, xmlPullParser, "trimPathOffset", 7, this.f2128i);
                this.f2126g = TypedArrayUtils.getNamedFloat(typedArray, xmlPullParser, "trimPathStart", 5, this.f2126g);
                this.f2124e = TypedArrayUtils.getNamedInt(typedArray, xmlPullParser, "fillType", 13, this.f2124e);
            }
        }

        @Override // android.support.graphics.drawable.VectorDrawableCompat.AbstractC0485d
        /* renamed from: c */
        public boolean mo70996c() {
            return this.f2122c.isStateful() || this.f2120a.isStateful();
        }

        @Override // android.support.graphics.drawable.VectorDrawableCompat.AbstractC0485d
        /* renamed from: a */
        public boolean mo70997a(int[] iArr) {
            return this.f2120a.onStateChanged(iArr) | this.f2122c.onStateChanged(iArr);
        }

        @Override // android.support.graphics.drawable.VectorDrawableCompat.AbstractC0486e
        /* renamed from: a */
        public void mo70993a(Resources.Theme theme) {
            if (this.f2132p == null) {
            }
        }

        @AbstractC0237k
        int getStrokeColor() {
            return this.f2120a.getColor();
        }

        void setStrokeColor(int i) {
            this.f2120a.setColor(i);
        }

        float getStrokeWidth() {
            return this.f2121b;
        }

        void setStrokeWidth(float f) {
            this.f2121b = f;
        }

        float getStrokeAlpha() {
            return this.f2123d;
        }

        void setStrokeAlpha(float f) {
            this.f2123d = f;
        }

        @AbstractC0237k
        int getFillColor() {
            return this.f2122c.getColor();
        }

        void setFillColor(int i) {
            this.f2122c.setColor(i);
        }

        float getFillAlpha() {
            return this.f2125f;
        }

        void setFillAlpha(float f) {
            this.f2125f = f;
        }

        float getTrimPathStart() {
            return this.f2126g;
        }

        void setTrimPathStart(float f) {
            this.f2126g = f;
        }

        float getTrimPathEnd() {
            return this.f2127h;
        }

        void setTrimPathEnd(float f) {
            this.f2127h = f;
        }

        float getTrimPathOffset() {
            return this.f2128i;
        }

        void setTrimPathOffset(float f) {
            this.f2128i = f;
        }
    }
}

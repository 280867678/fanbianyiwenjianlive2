package androidx.vectordrawable.p060a.p061a;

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
    static final String f9017a = "VectorDrawableCompat";

    /* renamed from: b */
    static final PorterDuff.Mode f9018b = PorterDuff.Mode.SRC_IN;

    /* renamed from: c */
    private static final String f9019c = "clip-path";

    /* renamed from: e */
    private static final String f9020e = "group";

    /* renamed from: f */
    private static final String f9021f = "path";

    /* renamed from: g */
    private static final String f9022g = "vector";

    /* renamed from: h */
    private static final int f9023h = 0;

    /* renamed from: i */
    private static final int f9024i = 1;

    /* renamed from: j */
    private static final int f9025j = 2;

    /* renamed from: k */
    private static final int f9026k = 0;

    /* renamed from: l */
    private static final int f9027l = 1;

    /* renamed from: m */
    private static final int f9028m = 2;

    /* renamed from: n */
    private static final int f9029n = 2048;

    /* renamed from: o */
    private static final boolean f9030o = false;

    /* renamed from: p */
    private C1219g f9031p;

    /* renamed from: q */
    private PorterDuffColorFilter f9032q;

    /* renamed from: r */
    private ColorFilter f9033r;

    /* renamed from: s */
    private boolean f9034s;

    /* renamed from: t */
    private boolean f9035t;

    /* renamed from: u */
    private Drawable.ConstantState f9036u;

    /* renamed from: v */
    private final float[] f9037v;

    /* renamed from: w */
    private final Matrix f9038w;

    /* renamed from: x */
    private final Rect f9039x;

    @Override // androidx.vectordrawable.p060a.p061a.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void applyTheme(Resources.Theme theme) {
        super.applyTheme(theme);
    }

    @Override // androidx.vectordrawable.p060a.p061a.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void clearColorFilter() {
        super.clearColorFilter();
    }

    @Override // androidx.vectordrawable.p060a.p061a.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override // androidx.vectordrawable.p060a.p061a.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    @Override // androidx.vectordrawable.p060a.p061a.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumWidth() {
        return super.getMinimumWidth();
    }

    @Override // androidx.vectordrawable.p060a.p061a.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean getPadding(Rect rect) {
        return super.getPadding(rect);
    }

    @Override // androidx.vectordrawable.p060a.p061a.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int[] getState() {
        return super.getState();
    }

    @Override // androidx.vectordrawable.p060a.p061a.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Region getTransparentRegion() {
        return super.getTransparentRegion();
    }

    @Override // androidx.vectordrawable.p060a.p061a.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void jumpToCurrentState() {
        super.jumpToCurrentState();
    }

    @Override // androidx.vectordrawable.p060a.p061a.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setChangingConfigurations(int i) {
        super.setChangingConfigurations(i);
    }

    @Override // androidx.vectordrawable.p060a.p061a.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(int i, PorterDuff.Mode mode) {
        super.setColorFilter(i, mode);
    }

    @Override // androidx.vectordrawable.p060a.p061a.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setFilterBitmap(boolean z) {
        super.setFilterBitmap(z);
    }

    @Override // androidx.vectordrawable.p060a.p061a.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspot(float f, float f2) {
        super.setHotspot(f, f2);
    }

    @Override // androidx.vectordrawable.p060a.p061a.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspotBounds(int i, int i2, int i3, int i4) {
        super.setHotspotBounds(i, i2, i3, i4);
    }

    @Override // androidx.vectordrawable.p060a.p061a.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setState(int[] iArr) {
        return super.setState(iArr);
    }

    VectorDrawableCompat() {
        this.f9035t = true;
        this.f9037v = new float[9];
        this.f9038w = new Matrix();
        this.f9039x = new Rect();
        this.f9031p = new C1219g();
    }

    VectorDrawableCompat(@NonNull C1219g gVar) {
        this.f9035t = true;
        this.f9037v = new float[9];
        this.f9038w = new Matrix();
        this.f9039x = new Rect();
        this.f9031p = gVar;
        this.f9032q = m35326a(this.f9032q, gVar.f9089c, gVar.f9090d);
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (this.f9016d != null) {
            this.f9016d.mutate();
            return this;
        }
        if (!this.f9034s && super.mutate() == this) {
            this.f9031p = new C1219g(this.f9031p);
            this.f9034s = true;
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public Object m35324a(String str) {
        return this.f9031p.f9088b.f9081k.get(str);
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        if (this.f9016d != null && Build.VERSION.SDK_INT >= 24) {
            return new C1220h(this.f9016d.getConstantState());
        }
        this.f9031p.f9087a = getChangingConfigurations();
        return this.f9031p;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.f9016d != null) {
            this.f9016d.draw(canvas);
            return;
        }
        copyBounds(this.f9039x);
        if (this.f9039x.width() > 0 && this.f9039x.height() > 0) {
            ColorFilter colorFilter = this.f9033r;
            if (colorFilter == null) {
                colorFilter = this.f9032q;
            }
            canvas.getMatrix(this.f9038w);
            this.f9038w.getValues(this.f9037v);
            float abs = Math.abs(this.f9037v[0]);
            float abs2 = Math.abs(this.f9037v[4]);
            float abs3 = Math.abs(this.f9037v[1]);
            float abs4 = Math.abs(this.f9037v[3]);
            if (!(abs3 == 0.0f && abs4 == 0.0f)) {
                abs = 1.0f;
                abs2 = 1.0f;
            }
            int min = Math.min(2048, (int) (this.f9039x.width() * abs));
            int min2 = Math.min(2048, (int) (this.f9039x.height() * abs2));
            if (min > 0 && min2 > 0) {
                int save = canvas.save();
                canvas.translate(this.f9039x.left, this.f9039x.top);
                if (m35322b()) {
                    canvas.translate(this.f9039x.width(), 0.0f);
                    canvas.scale(-1.0f, 1.0f);
                }
                this.f9039x.offsetTo(0, 0);
                this.f9031p.m35290b(min, min2);
                if (!this.f9035t) {
                    this.f9031p.m35295a(min, min2);
                } else if (!this.f9031p.m35291b()) {
                    this.f9031p.m35295a(min, min2);
                    this.f9031p.m35289c();
                }
                this.f9031p.m35294a(canvas, colorFilter, this.f9039x);
                canvas.restoreToCount(save);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        if (this.f9016d != null) {
            return DrawableCompat.m39480c(this.f9016d);
        }
        return this.f9031p.f9088b.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (this.f9016d != null) {
            this.f9016d.setAlpha(i);
        } else if (this.f9031p.f9088b.getRootAlpha() != i) {
            this.f9031p.f9088b.setRootAlpha(i);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        if (this.f9016d != null) {
            this.f9016d.setColorFilter(colorFilter);
            return;
        }
        this.f9033r = colorFilter;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        if (this.f9016d != null) {
            return DrawableCompat.m39478e(this.f9016d);
        }
        return this.f9033r;
    }

    /* renamed from: a */
    PorterDuffColorFilter m35326a(PorterDuffColorFilter porterDuffColorFilter, ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public void setTint(int i) {
        if (this.f9016d != null) {
            DrawableCompat.m39489a(this.f9016d, i);
        } else {
            setTintList(ColorStateList.valueOf(i));
        }
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public void setTintList(ColorStateList colorStateList) {
        if (this.f9016d != null) {
            DrawableCompat.m39487a(this.f9016d, colorStateList);
            return;
        }
        C1219g gVar = this.f9031p;
        if (gVar.f9089c != colorStateList) {
            gVar.f9089c = colorStateList;
            this.f9032q = m35326a(this.f9032q, colorStateList, gVar.f9090d);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public void setTintMode(PorterDuff.Mode mode) {
        if (this.f9016d != null) {
            DrawableCompat.m39484a(this.f9016d, mode);
            return;
        }
        C1219g gVar = this.f9031p;
        if (gVar.f9090d != mode) {
            gVar.f9090d = mode;
            this.f9032q = m35326a(this.f9032q, gVar.f9089c, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        C1219g gVar;
        if (this.f9016d != null) {
            return this.f9016d.isStateful();
        }
        return super.isStateful() || ((gVar = this.f9031p) != null && (gVar.m35287d() || (this.f9031p.f9089c != null && this.f9031p.f9089c.isStateful())));
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        if (this.f9016d != null) {
            return this.f9016d.setState(iArr);
        }
        boolean z = false;
        C1219g gVar = this.f9031p;
        if (!(gVar.f9089c == null || gVar.f9090d == null)) {
            this.f9032q = m35326a(this.f9032q, gVar.f9089c, gVar.f9090d);
            invalidateSelf();
            z = true;
        }
        if (!gVar.m35287d() || !gVar.m35292a(iArr)) {
            return z;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        if (this.f9016d != null) {
            return this.f9016d.getOpacity();
        }
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        if (this.f9016d != null) {
            return this.f9016d.getIntrinsicWidth();
        }
        return (int) this.f9031p.f9088b.f9074d;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        if (this.f9016d != null) {
            return this.f9016d.getIntrinsicHeight();
        }
        return (int) this.f9031p.f9088b.f9075e;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        if (this.f9016d == null) {
            return false;
        }
        DrawableCompat.m39479d(this.f9016d);
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        if (this.f9016d != null) {
            return DrawableCompat.m39482b(this.f9016d);
        }
        return this.f9031p.f9091e;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z) {
        if (this.f9016d != null) {
            DrawableCompat.m39483a(this.f9016d, z);
        } else {
            this.f9031p.f9091e = z;
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: a */
    public float m35332a() {
        C1219g gVar = this.f9031p;
        if (gVar == null || gVar.f9088b == null || this.f9031p.f9088b.f9074d == 0.0f || this.f9031p.f9088b.f9075e == 0.0f || this.f9031p.f9088b.f9077g == 0.0f || this.f9031p.f9088b.f9076f == 0.0f) {
            return 1.0f;
        }
        float f = this.f9031p.f9088b.f9074d;
        float f2 = this.f9031p.f9088b.f9075e;
        return Math.min(this.f9031p.f9088b.f9076f / f, this.f9031p.f9088b.f9077g / f2);
    }

    @Nullable
    /* renamed from: a */
    public static VectorDrawableCompat m35329a(@NonNull Resources resources, @DrawableRes int i, @Nullable Resources.Theme theme) {
        int next;
        if (Build.VERSION.SDK_INT >= 24) {
            VectorDrawableCompat iVar = new VectorDrawableCompat();
            iVar.f9016d = ResourcesCompat.m39601a(resources, i, theme);
            iVar.f9036u = new C1220h(iVar.f9016d.getConstantState());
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
                return m35328a(resources, xml, asAttributeSet, theme);
            }
            throw new XmlPullParserException("No start tag found");
        } catch (IOException e) {
            Log.e(f9017a, "parser error", e);
            return null;
        } catch (XmlPullParserException e2) {
            Log.e(f9017a, "parser error", e2);
            return null;
        }
    }

    /* renamed from: a */
    public static VectorDrawableCompat m35328a(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        VectorDrawableCompat iVar = new VectorDrawableCompat();
        iVar.inflate(resources, xmlPullParser, attributeSet, theme);
        return iVar;
    }

    /* renamed from: a */
    static int m35331a(int i, float f) {
        return (i & ViewCompat.f5178r) | (((int) (Color.alpha(i) * f)) << 24);
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        if (this.f9016d != null) {
            this.f9016d.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        if (this.f9016d != null) {
            DrawableCompat.m39485a(this.f9016d, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        C1219g gVar = this.f9031p;
        gVar.f9088b = new C1218f();
        TypedArray a = TypedArrayUtils.m39592a(resources, theme, attributeSet, AndroidResources.f8927a);
        m35327a(a, xmlPullParser, theme);
        a.recycle();
        gVar.f9087a = getChangingConfigurations();
        gVar.f9098l = true;
        m35321b(resources, xmlPullParser, attributeSet, theme);
        this.f9032q = m35326a(this.f9032q, gVar.f9089c, gVar.f9090d);
    }

    /* renamed from: a */
    private static PorterDuff.Mode m35330a(int i, PorterDuff.Mode mode) {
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
    private void m35327a(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme) throws XmlPullParserException {
        C1219g gVar = this.f9031p;
        C1218f fVar = gVar.f9088b;
        gVar.f9090d = m35330a(TypedArrayUtils.m39584a(typedArray, xmlPullParser, "tintMode", 6, -1), PorterDuff.Mode.SRC_IN);
        ColorStateList a = TypedArrayUtils.m39588a(typedArray, xmlPullParser, theme, "tint", 1);
        if (a != null) {
            gVar.f9089c = a;
        }
        gVar.f9091e = TypedArrayUtils.m39583a(typedArray, xmlPullParser, "autoMirrored", 5, gVar.f9091e);
        fVar.f9076f = TypedArrayUtils.m39585a(typedArray, xmlPullParser, "viewportWidth", 7, fVar.f9076f);
        fVar.f9077g = TypedArrayUtils.m39585a(typedArray, xmlPullParser, "viewportHeight", 8, fVar.f9077g);
        if (fVar.f9076f <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        } else if (fVar.f9077g > 0.0f) {
            fVar.f9074d = typedArray.getDimension(3, fVar.f9074d);
            fVar.f9075e = typedArray.getDimension(2, fVar.f9075e);
            if (fVar.f9074d <= 0.0f) {
                throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires width > 0");
            } else if (fVar.f9075e > 0.0f) {
                fVar.setAlpha(TypedArrayUtils.m39585a(typedArray, xmlPullParser, "alpha", 4, fVar.getAlpha()));
                String string = typedArray.getString(0);
                if (string != null) {
                    fVar.f9079i = string;
                    fVar.f9081k.put(string, fVar);
                }
            } else {
                throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires height > 0");
            }
        } else {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        }
    }

    /* renamed from: b */
    private void m35321b(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        C1219g gVar = this.f9031p;
        C1218f fVar = gVar.f9088b;
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(fVar.f9073c);
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        boolean z = true;
        while (eventType != 1 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                C1215c cVar = (C1215c) arrayDeque.peek();
                if ("path".equals(name)) {
                    C1214b bVar = new C1214b();
                    bVar.m35316a(resources, attributeSet, theme, xmlPullParser);
                    cVar.f9053b.add(bVar);
                    if (bVar.getPathName() != null) {
                        fVar.f9081k.put(bVar.getPathName(), bVar);
                    }
                    z = false;
                    gVar.f9087a = bVar.f9069p | gVar.f9087a;
                } else if (f9019c.equals(name)) {
                    C1213a aVar = new C1213a();
                    aVar.m35320a(resources, attributeSet, theme, xmlPullParser);
                    cVar.f9053b.add(aVar);
                    if (aVar.getPathName() != null) {
                        fVar.f9081k.put(aVar.getPathName(), aVar);
                    }
                    gVar.f9087a = aVar.f9069p | gVar.f9087a;
                } else if (f9020e.equals(name)) {
                    C1215c cVar2 = new C1215c();
                    cVar2.m35313a(resources, attributeSet, theme, xmlPullParser);
                    cVar.f9053b.add(cVar2);
                    arrayDeque.push(cVar2);
                    if (cVar2.getGroupName() != null) {
                        fVar.f9081k.put(cVar2.getGroupName(), cVar2);
                    }
                    gVar.f9087a = cVar2.f9056e | gVar.f9087a;
                }
            } else if (eventType == 3 && f9020e.equals(xmlPullParser.getName())) {
                arrayDeque.pop();
            }
            eventType = xmlPullParser.next();
        }
        if (z) {
            throw new XmlPullParserException("no path defined");
        }
    }

    /* renamed from: a */
    private void m35325a(C1215c cVar, int i) {
        String str = "";
        for (int i2 = 0; i2 < i; i2++) {
            str = str + "    ";
        }
        Log.v(f9017a, str + "current group is :" + cVar.getGroupName() + " rotation is " + cVar.f9054c);
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("matrix is :");
        sb.append(cVar.getLocalMatrix().toString());
        Log.v(f9017a, sb.toString());
        for (int i3 = 0; i3 < cVar.f9053b.size(); i3++) {
            AbstractC1216d dVar = cVar.f9053b.get(i3);
            if (dVar instanceof C1215c) {
                m35325a((C1215c) dVar, i + 1);
            } else {
                ((AbstractC1217e) dVar).m35308a(i + 1);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m35323a(boolean z) {
        this.f9035t = z;
    }

    /* renamed from: b */
    private boolean m35322b() {
        return Build.VERSION.SDK_INT >= 17 && isAutoMirrored() && DrawableCompat.m39474i(this) == 1;
    }

    @Override // androidx.vectordrawable.p060a.p061a.VectorDrawableCommon, android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        if (this.f9016d != null) {
            this.f9016d.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        if (this.f9016d != null) {
            return this.f9016d.getChangingConfigurations();
        }
        return super.getChangingConfigurations() | this.f9031p.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        if (this.f9016d != null) {
            this.f9016d.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void scheduleSelf(Runnable runnable, long j) {
        if (this.f9016d != null) {
            this.f9016d.scheduleSelf(runnable, j);
        } else {
            super.scheduleSelf(runnable, j);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        if (this.f9016d != null) {
            return this.f9016d.setVisible(z, z2);
        }
        return super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Drawable
    public void unscheduleSelf(Runnable runnable) {
        if (this.f9016d != null) {
            this.f9016d.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }

    /* compiled from: VectorDrawableCompat.java */
    @RequiresApi(24)
    /* renamed from: androidx.vectordrawable.a.a.i$h */
    /* loaded from: classes.dex */
    private static class C1220h extends Drawable.ConstantState {

        /* renamed from: a */
        private final Drawable.ConstantState f9100a;

        public C1220h(Drawable.ConstantState constantState) {
            this.f9100a = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            VectorDrawableCompat iVar = new VectorDrawableCompat();
            iVar.f9016d = (VectorDrawable) this.f9100a.newDrawable();
            return iVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            VectorDrawableCompat iVar = new VectorDrawableCompat();
            iVar.f9016d = (VectorDrawable) this.f9100a.newDrawable(resources);
            return iVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources, Resources.Theme theme) {
            VectorDrawableCompat iVar = new VectorDrawableCompat();
            iVar.f9016d = (VectorDrawable) this.f9100a.newDrawable(resources, theme);
            return iVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            return this.f9100a.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f9100a.getChangingConfigurations();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: VectorDrawableCompat.java */
    /* renamed from: androidx.vectordrawable.a.a.i$g */
    /* loaded from: classes.dex */
    public static class C1219g extends Drawable.ConstantState {

        /* renamed from: a */
        int f9087a;

        /* renamed from: b */
        C1218f f9088b;

        /* renamed from: c */
        ColorStateList f9089c;

        /* renamed from: d */
        PorterDuff.Mode f9090d;

        /* renamed from: e */
        boolean f9091e;

        /* renamed from: f */
        Bitmap f9092f;

        /* renamed from: g */
        int[] f9093g;

        /* renamed from: h */
        ColorStateList f9094h;

        /* renamed from: i */
        PorterDuff.Mode f9095i;

        /* renamed from: j */
        int f9096j;

        /* renamed from: k */
        boolean f9097k;

        /* renamed from: l */
        boolean f9098l;

        /* renamed from: m */
        Paint f9099m;

        public C1219g(C1219g gVar) {
            this.f9089c = null;
            this.f9090d = VectorDrawableCompat.f9018b;
            if (gVar != null) {
                this.f9087a = gVar.f9087a;
                this.f9088b = new C1218f(gVar.f9088b);
                if (gVar.f9088b.f9072b != null) {
                    this.f9088b.f9072b = new Paint(gVar.f9088b.f9072b);
                }
                if (gVar.f9088b.f9071a != null) {
                    this.f9088b.f9071a = new Paint(gVar.f9088b.f9071a);
                }
                this.f9089c = gVar.f9089c;
                this.f9090d = gVar.f9090d;
                this.f9091e = gVar.f9091e;
            }
        }

        /* renamed from: a */
        public void m35294a(Canvas canvas, ColorFilter colorFilter, Rect rect) {
            canvas.drawBitmap(this.f9092f, (Rect) null, rect, m35293a(colorFilter));
        }

        /* renamed from: a */
        public boolean m35296a() {
            return this.f9088b.getRootAlpha() < 255;
        }

        /* renamed from: a */
        public Paint m35293a(ColorFilter colorFilter) {
            if (!m35296a() && colorFilter == null) {
                return null;
            }
            if (this.f9099m == null) {
                this.f9099m = new Paint();
                this.f9099m.setFilterBitmap(true);
            }
            this.f9099m.setAlpha(this.f9088b.getRootAlpha());
            this.f9099m.setColorFilter(colorFilter);
            return this.f9099m;
        }

        /* renamed from: a */
        public void m35295a(int i, int i2) {
            this.f9092f.eraseColor(0);
            this.f9088b.m35301a(new Canvas(this.f9092f), i, i2, (ColorFilter) null);
        }

        /* renamed from: b */
        public void m35290b(int i, int i2) {
            if (this.f9092f == null || !m35288c(i, i2)) {
                this.f9092f = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                this.f9098l = true;
            }
        }

        /* renamed from: c */
        public boolean m35288c(int i, int i2) {
            return i == this.f9092f.getWidth() && i2 == this.f9092f.getHeight();
        }

        /* renamed from: b */
        public boolean m35291b() {
            return !this.f9098l && this.f9094h == this.f9089c && this.f9095i == this.f9090d && this.f9097k == this.f9091e && this.f9096j == this.f9088b.getRootAlpha();
        }

        /* renamed from: c */
        public void m35289c() {
            this.f9094h = this.f9089c;
            this.f9095i = this.f9090d;
            this.f9096j = this.f9088b.getRootAlpha();
            this.f9097k = this.f9091e;
            this.f9098l = false;
        }

        public C1219g() {
            this.f9089c = null;
            this.f9090d = VectorDrawableCompat.f9018b;
            this.f9088b = new C1218f();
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
            return this.f9087a;
        }

        /* renamed from: d */
        public boolean m35287d() {
            return this.f9088b.m35303a();
        }

        /* renamed from: a */
        public boolean m35292a(int[] iArr) {
            boolean a = this.f9088b.m35297a(iArr);
            this.f9098l |= a;
            return a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: VectorDrawableCompat.java */
    /* renamed from: androidx.vectordrawable.a.a.i$f */
    /* loaded from: classes.dex */
    public static class C1218f {

        /* renamed from: n */
        private static final Matrix f9070n = new Matrix();

        /* renamed from: a */
        Paint f9071a;

        /* renamed from: b */
        Paint f9072b;

        /* renamed from: c */
        final C1215c f9073c;

        /* renamed from: d */
        float f9074d;

        /* renamed from: e */
        float f9075e;

        /* renamed from: f */
        float f9076f;

        /* renamed from: g */
        float f9077g;

        /* renamed from: h */
        int f9078h;

        /* renamed from: i */
        String f9079i;

        /* renamed from: j */
        Boolean f9080j;

        /* renamed from: k */
        final ArrayMap<String, Object> f9081k;

        /* renamed from: l */
        private final Path f9082l;

        /* renamed from: m */
        private final Path f9083m;

        /* renamed from: o */
        private final Matrix f9084o;

        /* renamed from: p */
        private PathMeasure f9085p;

        /* renamed from: q */
        private int f9086q;

        /* renamed from: a */
        private static float m35302a(float f, float f2, float f3, float f4) {
            return (f * f4) - (f2 * f3);
        }

        public C1218f() {
            this.f9084o = new Matrix();
            this.f9074d = 0.0f;
            this.f9075e = 0.0f;
            this.f9076f = 0.0f;
            this.f9077g = 0.0f;
            this.f9078h = 255;
            this.f9079i = null;
            this.f9080j = null;
            this.f9081k = new ArrayMap<>();
            this.f9073c = new C1215c();
            this.f9082l = new Path();
            this.f9083m = new Path();
        }

        public void setRootAlpha(int i) {
            this.f9078h = i;
        }

        public int getRootAlpha() {
            return this.f9078h;
        }

        public void setAlpha(float f) {
            setRootAlpha((int) (f * 255.0f));
        }

        public float getAlpha() {
            return getRootAlpha() / 255.0f;
        }

        public C1218f(C1218f fVar) {
            this.f9084o = new Matrix();
            this.f9074d = 0.0f;
            this.f9075e = 0.0f;
            this.f9076f = 0.0f;
            this.f9077g = 0.0f;
            this.f9078h = 255;
            this.f9079i = null;
            this.f9080j = null;
            this.f9081k = new ArrayMap<>();
            this.f9073c = new C1215c(fVar.f9073c, this.f9081k);
            this.f9082l = new Path(fVar.f9082l);
            this.f9083m = new Path(fVar.f9083m);
            this.f9074d = fVar.f9074d;
            this.f9075e = fVar.f9075e;
            this.f9076f = fVar.f9076f;
            this.f9077g = fVar.f9077g;
            this.f9086q = fVar.f9086q;
            this.f9078h = fVar.f9078h;
            this.f9079i = fVar.f9079i;
            String str = fVar.f9079i;
            if (str != null) {
                this.f9081k.put(str, this);
            }
            this.f9080j = fVar.f9080j;
        }

        /* renamed from: a */
        private void m35299a(C1215c cVar, Matrix matrix, Canvas canvas, int i, int i2, ColorFilter colorFilter) {
            cVar.f9052a.set(matrix);
            cVar.f9052a.preConcat(cVar.f9055d);
            canvas.save();
            for (int i3 = 0; i3 < cVar.f9053b.size(); i3++) {
                AbstractC1216d dVar = cVar.f9053b.get(i3);
                if (dVar instanceof C1215c) {
                    m35299a((C1215c) dVar, cVar.f9052a, canvas, i, i2, colorFilter);
                } else if (dVar instanceof AbstractC1217e) {
                    m35298a(cVar, (AbstractC1217e) dVar, canvas, i, i2, colorFilter);
                }
            }
            canvas.restore();
        }

        /* renamed from: a */
        public void m35301a(Canvas canvas, int i, int i2, ColorFilter colorFilter) {
            m35299a(this.f9073c, f9070n, canvas, i, i2, colorFilter);
        }

        /* renamed from: a */
        private void m35298a(C1215c cVar, AbstractC1217e eVar, Canvas canvas, int i, int i2, ColorFilter colorFilter) {
            float f = i / this.f9076f;
            float f2 = i2 / this.f9077g;
            float min = Math.min(f, f2);
            Matrix matrix = cVar.f9052a;
            this.f9084o.set(matrix);
            this.f9084o.postScale(f, f2);
            float a = m35300a(matrix);
            if (a != 0.0f) {
                eVar.m35306a(this.f9082l);
                Path path = this.f9082l;
                this.f9083m.reset();
                if (eVar.mo35309a()) {
                    this.f9083m.setFillType(eVar.f9068o == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                    this.f9083m.addPath(path, this.f9084o);
                    canvas.clipPath(this.f9083m);
                    return;
                }
                C1214b bVar = (C1214b) eVar;
                if (!(bVar.f9045f == 0.0f && bVar.f9046g == 1.0f)) {
                    float f3 = (bVar.f9045f + bVar.f9047h) % 1.0f;
                    float f4 = (bVar.f9046g + bVar.f9047h) % 1.0f;
                    if (this.f9085p == null) {
                        this.f9085p = new PathMeasure();
                    }
                    this.f9085p.setPath(this.f9082l, false);
                    float length = this.f9085p.getLength();
                    float f5 = f3 * length;
                    float f6 = f4 * length;
                    path.reset();
                    if (f5 > f6) {
                        this.f9085p.getSegment(f5, length, path, true);
                        this.f9085p.getSegment(0.0f, f6, path, true);
                    } else {
                        this.f9085p.getSegment(f5, f6, path, true);
                    }
                    path.rLineTo(0.0f, 0.0f);
                }
                this.f9083m.addPath(path, this.f9084o);
                if (bVar.f9042c.m39624e()) {
                    ComplexColorCompat bVar2 = bVar.f9042c;
                    if (this.f9072b == null) {
                        this.f9072b = new Paint(1);
                        this.f9072b.setStyle(Paint.Style.FILL);
                    }
                    Paint paint = this.f9072b;
                    if (bVar2.m39626c()) {
                        Shader a2 = bVar2.m39635a();
                        a2.setLocalMatrix(this.f9084o);
                        paint.setShader(a2);
                        paint.setAlpha(Math.round(bVar.f9044e * 255.0f));
                    } else {
                        paint.setShader(null);
                        paint.setAlpha(255);
                        paint.setColor(VectorDrawableCompat.m35331a(bVar2.m39629b(), bVar.f9044e));
                    }
                    paint.setColorFilter(colorFilter);
                    this.f9083m.setFillType(bVar.f9068o == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                    canvas.drawPath(this.f9083m, paint);
                }
                if (bVar.f9040a.m39624e()) {
                    ComplexColorCompat bVar3 = bVar.f9040a;
                    if (this.f9071a == null) {
                        this.f9071a = new Paint(1);
                        this.f9071a.setStyle(Paint.Style.STROKE);
                    }
                    Paint paint2 = this.f9071a;
                    if (bVar.f9049j != null) {
                        paint2.setStrokeJoin(bVar.f9049j);
                    }
                    if (bVar.f9048i != null) {
                        paint2.setStrokeCap(bVar.f9048i);
                    }
                    paint2.setStrokeMiter(bVar.f9050k);
                    if (bVar3.m39626c()) {
                        Shader a3 = bVar3.m39635a();
                        a3.setLocalMatrix(this.f9084o);
                        paint2.setShader(a3);
                        paint2.setAlpha(Math.round(bVar.f9043d * 255.0f));
                    } else {
                        paint2.setShader(null);
                        paint2.setAlpha(255);
                        paint2.setColor(VectorDrawableCompat.m35331a(bVar3.m39629b(), bVar.f9043d));
                    }
                    paint2.setColorFilter(colorFilter);
                    paint2.setStrokeWidth(bVar.f9041b * min * a);
                    canvas.drawPath(this.f9083m, paint2);
                }
            }
        }

        /* renamed from: a */
        private float m35300a(Matrix matrix) {
            float[] fArr = {0.0f, 1.0f, 1.0f, 0.0f};
            matrix.mapVectors(fArr);
            float a = m35302a(fArr[0], fArr[1], fArr[2], fArr[3]);
            float max = Math.max((float) Math.hypot(fArr[0], fArr[1]), (float) Math.hypot(fArr[2], fArr[3]));
            if (max > 0.0f) {
                return Math.abs(a) / max;
            }
            return 0.0f;
        }

        /* renamed from: a */
        public boolean m35303a() {
            if (this.f9080j == null) {
                this.f9080j = Boolean.valueOf(this.f9073c.mo35310c());
            }
            return this.f9080j.booleanValue();
        }

        /* renamed from: a */
        public boolean m35297a(int[] iArr) {
            return this.f9073c.mo35311a(iArr);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: VectorDrawableCompat.java */
    /* renamed from: androidx.vectordrawable.a.a.i$d */
    /* loaded from: classes.dex */
    public static abstract class AbstractC1216d {
        /* renamed from: a */
        public boolean mo35311a(int[] iArr) {
            return false;
        }

        /* renamed from: c */
        public boolean mo35310c() {
            return false;
        }

        private AbstractC1216d() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: VectorDrawableCompat.java */
    /* renamed from: androidx.vectordrawable.a.a.i$c */
    /* loaded from: classes.dex */
    public static class C1215c extends AbstractC1216d {

        /* renamed from: a */
        final Matrix f9052a;

        /* renamed from: b */
        final ArrayList<AbstractC1216d> f9053b;

        /* renamed from: c */
        float f9054c;

        /* renamed from: d */
        final Matrix f9055d;

        /* renamed from: e */
        int f9056e;

        /* renamed from: f */
        private float f9057f;

        /* renamed from: g */
        private float f9058g;

        /* renamed from: h */
        private float f9059h;

        /* renamed from: i */
        private float f9060i;

        /* renamed from: j */
        private float f9061j;

        /* renamed from: k */
        private float f9062k;

        /* renamed from: l */
        private int[] f9063l;

        /* renamed from: m */
        private String f9064m;

        public C1215c(C1215c cVar, ArrayMap<String, Object> aVar) {
            super();
            AbstractC1217e eVar;
            this.f9052a = new Matrix();
            this.f9053b = new ArrayList<>();
            this.f9054c = 0.0f;
            this.f9057f = 0.0f;
            this.f9058g = 0.0f;
            this.f9059h = 1.0f;
            this.f9060i = 1.0f;
            this.f9061j = 0.0f;
            this.f9062k = 0.0f;
            this.f9055d = new Matrix();
            this.f9064m = null;
            this.f9054c = cVar.f9054c;
            this.f9057f = cVar.f9057f;
            this.f9058g = cVar.f9058g;
            this.f9059h = cVar.f9059h;
            this.f9060i = cVar.f9060i;
            this.f9061j = cVar.f9061j;
            this.f9062k = cVar.f9062k;
            this.f9063l = cVar.f9063l;
            this.f9064m = cVar.f9064m;
            this.f9056e = cVar.f9056e;
            String str = this.f9064m;
            if (str != null) {
                aVar.put(str, this);
            }
            this.f9055d.set(cVar.f9055d);
            ArrayList<AbstractC1216d> arrayList = cVar.f9053b;
            for (int i = 0; i < arrayList.size(); i++) {
                AbstractC1216d dVar = arrayList.get(i);
                if (dVar instanceof C1215c) {
                    this.f9053b.add(new C1215c((C1215c) dVar, aVar));
                } else {
                    if (dVar instanceof C1214b) {
                        eVar = new C1214b((C1214b) dVar);
                    } else if (dVar instanceof C1213a) {
                        eVar = new C1213a((C1213a) dVar);
                    } else {
                        throw new IllegalStateException("Unknown object in the tree!");
                    }
                    this.f9053b.add(eVar);
                    if (eVar.f9067n != null) {
                        aVar.put(eVar.f9067n, eVar);
                    }
                }
            }
        }

        public C1215c() {
            super();
            this.f9052a = new Matrix();
            this.f9053b = new ArrayList<>();
            this.f9054c = 0.0f;
            this.f9057f = 0.0f;
            this.f9058g = 0.0f;
            this.f9059h = 1.0f;
            this.f9060i = 1.0f;
            this.f9061j = 0.0f;
            this.f9062k = 0.0f;
            this.f9055d = new Matrix();
            this.f9064m = null;
        }

        public String getGroupName() {
            return this.f9064m;
        }

        public Matrix getLocalMatrix() {
            return this.f9055d;
        }

        /* renamed from: a */
        public void m35313a(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            TypedArray a = TypedArrayUtils.m39592a(resources, theme, attributeSet, AndroidResources.f8963k);
            m35312a(a, xmlPullParser);
            a.recycle();
        }

        /* renamed from: a */
        private void m35312a(TypedArray typedArray, XmlPullParser xmlPullParser) {
            this.f9063l = null;
            this.f9054c = TypedArrayUtils.m39585a(typedArray, xmlPullParser, "rotation", 5, this.f9054c);
            this.f9057f = typedArray.getFloat(1, this.f9057f);
            this.f9058g = typedArray.getFloat(2, this.f9058g);
            this.f9059h = TypedArrayUtils.m39585a(typedArray, xmlPullParser, "scaleX", 3, this.f9059h);
            this.f9060i = TypedArrayUtils.m39585a(typedArray, xmlPullParser, "scaleY", 4, this.f9060i);
            this.f9061j = TypedArrayUtils.m39585a(typedArray, xmlPullParser, "translateX", 6, this.f9061j);
            this.f9062k = TypedArrayUtils.m39585a(typedArray, xmlPullParser, "translateY", 7, this.f9062k);
            String string = typedArray.getString(0);
            if (string != null) {
                this.f9064m = string;
            }
            m35314a();
        }

        /* renamed from: a */
        private void m35314a() {
            this.f9055d.reset();
            this.f9055d.postTranslate(-this.f9057f, -this.f9058g);
            this.f9055d.postScale(this.f9059h, this.f9060i);
            this.f9055d.postRotate(this.f9054c, 0.0f, 0.0f);
            this.f9055d.postTranslate(this.f9061j + this.f9057f, this.f9062k + this.f9058g);
        }

        public float getRotation() {
            return this.f9054c;
        }

        public void setRotation(float f) {
            if (f != this.f9054c) {
                this.f9054c = f;
                m35314a();
            }
        }

        public float getPivotX() {
            return this.f9057f;
        }

        public void setPivotX(float f) {
            if (f != this.f9057f) {
                this.f9057f = f;
                m35314a();
            }
        }

        public float getPivotY() {
            return this.f9058g;
        }

        public void setPivotY(float f) {
            if (f != this.f9058g) {
                this.f9058g = f;
                m35314a();
            }
        }

        public float getScaleX() {
            return this.f9059h;
        }

        public void setScaleX(float f) {
            if (f != this.f9059h) {
                this.f9059h = f;
                m35314a();
            }
        }

        public float getScaleY() {
            return this.f9060i;
        }

        public void setScaleY(float f) {
            if (f != this.f9060i) {
                this.f9060i = f;
                m35314a();
            }
        }

        public float getTranslateX() {
            return this.f9061j;
        }

        public void setTranslateX(float f) {
            if (f != this.f9061j) {
                this.f9061j = f;
                m35314a();
            }
        }

        public float getTranslateY() {
            return this.f9062k;
        }

        public void setTranslateY(float f) {
            if (f != this.f9062k) {
                this.f9062k = f;
                m35314a();
            }
        }

        @Override // androidx.vectordrawable.p060a.p061a.VectorDrawableCompat.AbstractC1216d
        /* renamed from: c */
        public boolean mo35310c() {
            for (int i = 0; i < this.f9053b.size(); i++) {
                if (this.f9053b.get(i).mo35310c()) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.vectordrawable.p060a.p061a.VectorDrawableCompat.AbstractC1216d
        /* renamed from: a */
        public boolean mo35311a(int[] iArr) {
            boolean z = false;
            for (int i = 0; i < this.f9053b.size(); i++) {
                z |= this.f9053b.get(i).mo35311a(iArr);
            }
            return z;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: VectorDrawableCompat.java */
    /* renamed from: androidx.vectordrawable.a.a.i$e */
    /* loaded from: classes.dex */
    public static abstract class AbstractC1217e extends AbstractC1216d {

        /* renamed from: l */
        protected static final int f9065l = 0;

        /* renamed from: m */
        protected PathParser.C0530b[] f9066m;

        /* renamed from: n */
        String f9067n;

        /* renamed from: o */
        int f9068o;

        /* renamed from: p */
        int f9069p;

        /* renamed from: a */
        public void mo35307a(Resources.Theme theme) {
        }

        /* renamed from: a */
        public boolean mo35309a() {
            return false;
        }

        /* renamed from: b */
        public boolean mo35304b() {
            return false;
        }

        public AbstractC1217e() {
            super();
            this.f9066m = null;
            this.f9068o = 0;
        }

        /* renamed from: a */
        public void m35308a(int i) {
            String str = "";
            for (int i2 = 0; i2 < i; i2++) {
                str = str + "    ";
            }
            Log.v(VectorDrawableCompat.f9017a, str + "current path is :" + this.f9067n + " pathData is " + m35305a(this.f9066m));
        }

        /* renamed from: a */
        public String m35305a(PathParser.C0530b[] bVarArr) {
            float[] fArr;
            String str = " ";
            int i = 0;
            while (i < bVarArr.length) {
                String str2 = str + bVarArr[i].f4817a + ":";
                for (int i2 = 0; i2 < bVarArr[i].f4818b.length; i2++) {
                    str2 = str2 + fArr[i2] + ",";
                }
                i++;
                str = str2;
            }
            return str;
        }

        public AbstractC1217e(AbstractC1217e eVar) {
            super();
            this.f9066m = null;
            this.f9068o = 0;
            this.f9067n = eVar.f9067n;
            this.f9069p = eVar.f9069p;
            this.f9066m = PathParser.m39428a(eVar.f9066m);
        }

        /* renamed from: a */
        public void m35306a(Path path) {
            path.reset();
            PathParser.C0530b[] bVarArr = this.f9066m;
            if (bVarArr != null) {
                PathParser.C0530b.m39418a(bVarArr, path);
            }
        }

        public String getPathName() {
            return this.f9067n;
        }

        public PathParser.C0530b[] getPathData() {
            return this.f9066m;
        }

        public void setPathData(PathParser.C0530b[] bVarArr) {
            if (!PathParser.m39427a(this.f9066m, bVarArr)) {
                this.f9066m = PathParser.m39428a(bVarArr);
            } else {
                PathParser.m39424b(this.f9066m, bVarArr);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: VectorDrawableCompat.java */
    /* renamed from: androidx.vectordrawable.a.a.i$a */
    /* loaded from: classes.dex */
    public static class C1213a extends AbstractC1217e {
        @Override // androidx.vectordrawable.p060a.p061a.VectorDrawableCompat.AbstractC1217e
        /* renamed from: a */
        public boolean mo35309a() {
            return true;
        }

        C1213a() {
        }

        C1213a(C1213a aVar) {
            super(aVar);
        }

        /* renamed from: a */
        public void m35320a(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            if (TypedArrayUtils.m39581a(xmlPullParser, "pathData")) {
                TypedArray a = TypedArrayUtils.m39592a(resources, theme, attributeSet, AndroidResources.f8909I);
                m35319a(a, xmlPullParser);
                a.recycle();
            }
        }

        /* renamed from: a */
        private void m35319a(TypedArray typedArray, XmlPullParser xmlPullParser) {
            String string = typedArray.getString(0);
            if (string != null) {
                this.f9067n = string;
            }
            String string2 = typedArray.getString(1);
            if (string2 != null) {
                this.f9066m = PathParser.m39425b(string2);
            }
            this.f9068o = TypedArrayUtils.m39584a(typedArray, xmlPullParser, "fillType", 2, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: VectorDrawableCompat.java */
    /* renamed from: androidx.vectordrawable.a.a.i$b */
    /* loaded from: classes.dex */
    public static class C1214b extends AbstractC1217e {

        /* renamed from: a */
        ComplexColorCompat f9040a;

        /* renamed from: b */
        float f9041b;

        /* renamed from: c */
        ComplexColorCompat f9042c;

        /* renamed from: d */
        float f9043d;

        /* renamed from: e */
        float f9044e;

        /* renamed from: f */
        float f9045f;

        /* renamed from: g */
        float f9046g;

        /* renamed from: h */
        float f9047h;

        /* renamed from: i */
        Paint.Cap f9048i;

        /* renamed from: j */
        Paint.Join f9049j;

        /* renamed from: k */
        float f9050k;

        /* renamed from: q */
        private int[] f9051q;

        C1214b() {
            this.f9041b = 0.0f;
            this.f9043d = 1.0f;
            this.f9044e = 1.0f;
            this.f9045f = 0.0f;
            this.f9046g = 1.0f;
            this.f9047h = 0.0f;
            this.f9048i = Paint.Cap.BUTT;
            this.f9049j = Paint.Join.MITER;
            this.f9050k = 4.0f;
        }

        C1214b(C1214b bVar) {
            super(bVar);
            this.f9041b = 0.0f;
            this.f9043d = 1.0f;
            this.f9044e = 1.0f;
            this.f9045f = 0.0f;
            this.f9046g = 1.0f;
            this.f9047h = 0.0f;
            this.f9048i = Paint.Cap.BUTT;
            this.f9049j = Paint.Join.MITER;
            this.f9050k = 4.0f;
            this.f9051q = bVar.f9051q;
            this.f9040a = bVar.f9040a;
            this.f9041b = bVar.f9041b;
            this.f9043d = bVar.f9043d;
            this.f9042c = bVar.f9042c;
            this.f9068o = bVar.f9068o;
            this.f9044e = bVar.f9044e;
            this.f9045f = bVar.f9045f;
            this.f9046g = bVar.f9046g;
            this.f9047h = bVar.f9047h;
            this.f9048i = bVar.f9048i;
            this.f9049j = bVar.f9049j;
            this.f9050k = bVar.f9050k;
        }

        /* renamed from: a */
        private Paint.Cap m35318a(int i, Paint.Cap cap) {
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
        private Paint.Join m35317a(int i, Paint.Join join) {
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

        @Override // androidx.vectordrawable.p060a.p061a.VectorDrawableCompat.AbstractC1217e
        /* renamed from: b */
        public boolean mo35304b() {
            return this.f9051q != null;
        }

        /* renamed from: a */
        public void m35316a(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            TypedArray a = TypedArrayUtils.m39592a(resources, theme, attributeSet, AndroidResources.f8972t);
            m35315a(a, xmlPullParser, theme);
            a.recycle();
        }

        /* renamed from: a */
        private void m35315a(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme) {
            this.f9051q = null;
            if (TypedArrayUtils.m39581a(xmlPullParser, "pathData")) {
                String string = typedArray.getString(0);
                if (string != null) {
                    this.f9067n = string;
                }
                String string2 = typedArray.getString(2);
                if (string2 != null) {
                    this.f9066m = PathParser.m39425b(string2);
                }
                this.f9042c = TypedArrayUtils.m39587a(typedArray, xmlPullParser, theme, "fillColor", 1, 0);
                this.f9044e = TypedArrayUtils.m39585a(typedArray, xmlPullParser, "fillAlpha", 12, this.f9044e);
                this.f9048i = m35318a(TypedArrayUtils.m39584a(typedArray, xmlPullParser, "strokeLineCap", 8, -1), this.f9048i);
                this.f9049j = m35317a(TypedArrayUtils.m39584a(typedArray, xmlPullParser, "strokeLineJoin", 9, -1), this.f9049j);
                this.f9050k = TypedArrayUtils.m39585a(typedArray, xmlPullParser, "strokeMiterLimit", 10, this.f9050k);
                this.f9040a = TypedArrayUtils.m39587a(typedArray, xmlPullParser, theme, "strokeColor", 3, 0);
                this.f9043d = TypedArrayUtils.m39585a(typedArray, xmlPullParser, "strokeAlpha", 11, this.f9043d);
                this.f9041b = TypedArrayUtils.m39585a(typedArray, xmlPullParser, "strokeWidth", 4, this.f9041b);
                this.f9046g = TypedArrayUtils.m39585a(typedArray, xmlPullParser, "trimPathEnd", 6, this.f9046g);
                this.f9047h = TypedArrayUtils.m39585a(typedArray, xmlPullParser, "trimPathOffset", 7, this.f9047h);
                this.f9045f = TypedArrayUtils.m39585a(typedArray, xmlPullParser, "trimPathStart", 5, this.f9045f);
                this.f9068o = TypedArrayUtils.m39584a(typedArray, xmlPullParser, "fillType", 13, this.f9068o);
            }
        }

        @Override // androidx.vectordrawable.p060a.p061a.VectorDrawableCompat.AbstractC1216d
        /* renamed from: c */
        public boolean mo35310c() {
            return this.f9042c.m39625d() || this.f9040a.m39625d();
        }

        @Override // androidx.vectordrawable.p060a.p061a.VectorDrawableCompat.AbstractC1216d
        /* renamed from: a */
        public boolean mo35311a(int[] iArr) {
            return this.f9040a.m39630a(iArr) | this.f9042c.m39630a(iArr);
        }

        @Override // androidx.vectordrawable.p060a.p061a.VectorDrawableCompat.AbstractC1217e
        /* renamed from: a */
        public void mo35307a(Resources.Theme theme) {
            if (this.f9051q != null) {
            }
        }

        @ColorInt
        int getStrokeColor() {
            return this.f9040a.m39629b();
        }

        void setStrokeColor(int i) {
            this.f9040a.m39628b(i);
        }

        float getStrokeWidth() {
            return this.f9041b;
        }

        void setStrokeWidth(float f) {
            this.f9041b = f;
        }

        float getStrokeAlpha() {
            return this.f9043d;
        }

        void setStrokeAlpha(float f) {
            this.f9043d = f;
        }

        @ColorInt
        int getFillColor() {
            return this.f9042c.m39629b();
        }

        void setFillColor(int i) {
            this.f9042c.m39628b(i);
        }

        float getFillAlpha() {
            return this.f9044e;
        }

        void setFillAlpha(float f) {
            this.f9044e = f;
        }

        float getTrimPathStart() {
            return this.f9045f;
        }

        void setTrimPathStart(float f) {
            this.f9045f = f;
        }

        float getTrimPathEnd() {
            return this.f9046g;
        }

        void setTrimPathEnd(float f) {
            this.f9046g = f;
        }

        float getTrimPathOffset() {
            return this.f9047h;
        }

        void setTrimPathOffset(float f) {
            this.f9047h = f;
        }
    }
}

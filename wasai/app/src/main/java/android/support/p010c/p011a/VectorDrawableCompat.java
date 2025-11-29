package android.support.p010c.p011a;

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
import android.support.p025v4.content.p030a.ComplexColorCompat;
import android.support.p025v4.content.p030a.ResourcesCompat;
import android.support.p025v4.content.p030a.TypedArrayUtils;
import android.support.p025v4.graphics.PathParser;
import android.support.p025v4.graphics.drawable.DrawableCompat;
import android.support.p025v4.p033f.ArrayMap;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import com.tencent.imsdk.TIMImageElem;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* renamed from: android.support.c.a.i */
/* loaded from: classes.dex */
public class VectorDrawableCompat extends VectorDrawableCommon {

    /* renamed from: a */
    static final PorterDuff.Mode f110a = PorterDuff.Mode.SRC_IN;

    /* renamed from: b */
    private C0040g f111b;

    /* renamed from: d */
    private PorterDuffColorFilter f112d;

    /* renamed from: e */
    private ColorFilter f113e;

    /* renamed from: f */
    private boolean f114f;

    /* renamed from: g */
    private boolean f115g;

    /* renamed from: h */
    private Drawable.ConstantState f116h;

    /* renamed from: i */
    private final float[] f117i;

    /* renamed from: j */
    private final Matrix f118j;

    /* renamed from: k */
    private final Rect f119k;

    @Override // android.support.p010c.p011a.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void applyTheme(Resources.Theme theme) {
        super.applyTheme(theme);
    }

    @Override // android.support.p010c.p011a.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void clearColorFilter() {
        super.clearColorFilter();
    }

    @Override // android.support.p010c.p011a.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ ColorFilter getColorFilter() {
        return super.getColorFilter();
    }

    @Override // android.support.p010c.p011a.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override // android.support.p010c.p011a.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    @Override // android.support.p010c.p011a.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumWidth() {
        return super.getMinimumWidth();
    }

    @Override // android.support.p010c.p011a.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean getPadding(Rect rect) {
        return super.getPadding(rect);
    }

    @Override // android.support.p010c.p011a.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int[] getState() {
        return super.getState();
    }

    @Override // android.support.p010c.p011a.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Region getTransparentRegion() {
        return super.getTransparentRegion();
    }

    @Override // android.support.p010c.p011a.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void jumpToCurrentState() {
        super.jumpToCurrentState();
    }

    @Override // android.support.p010c.p011a.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setChangingConfigurations(int i) {
        super.setChangingConfigurations(i);
    }

    @Override // android.support.p010c.p011a.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(int i, PorterDuff.Mode mode) {
        super.setColorFilter(i, mode);
    }

    @Override // android.support.p010c.p011a.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setFilterBitmap(boolean z) {
        super.setFilterBitmap(z);
    }

    @Override // android.support.p010c.p011a.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspot(float f, float f2) {
        super.setHotspot(f, f2);
    }

    @Override // android.support.p010c.p011a.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspotBounds(int i, int i2, int i3, int i4) {
        super.setHotspotBounds(i, i2, i3, i4);
    }

    @Override // android.support.p010c.p011a.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setState(int[] iArr) {
        return super.setState(iArr);
    }

    VectorDrawableCompat() {
        this.f115g = true;
        this.f117i = new float[9];
        this.f118j = new Matrix();
        this.f119k = new Rect();
        this.f111b = new C0040g();
    }

    VectorDrawableCompat(C0040g gVar) {
        this.f115g = true;
        this.f117i = new float[9];
        this.f118j = new Matrix();
        this.f119k = new Rect();
        this.f111b = gVar;
        this.f112d = m26148a(this.f112d, gVar.f168c, gVar.f169d);
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (this.f109c != null) {
            this.f109c.mutate();
            return this;
        }
        if (!this.f114f && super.mutate() == this) {
            this.f111b = new C0040g(this.f111b);
            this.f114f = true;
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public Object m26147a(String str) {
        return this.f111b.f167b.f160k.get(str);
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        if (this.f109c != null && Build.VERSION.SDK_INT >= 24) {
            return new C0041h(this.f109c.getConstantState());
        }
        this.f111b.f166a = getChangingConfigurations();
        return this.f111b;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.f109c != null) {
            this.f109c.draw(canvas);
            return;
        }
        copyBounds(this.f119k);
        if (this.f119k.width() > 0 && this.f119k.height() > 0) {
            ColorFilter colorFilter = this.f113e;
            if (colorFilter == null) {
                colorFilter = this.f112d;
            }
            canvas.getMatrix(this.f118j);
            this.f118j.getValues(this.f117i);
            float abs = Math.abs(this.f117i[0]);
            float abs2 = Math.abs(this.f117i[4]);
            float abs3 = Math.abs(this.f117i[1]);
            float abs4 = Math.abs(this.f117i[3]);
            if (!(abs3 == 0.0f && abs4 == 0.0f)) {
                abs = 1.0f;
                abs2 = 1.0f;
            }
            int min = Math.min(2048, (int) (this.f119k.width() * abs));
            int min2 = Math.min(2048, (int) (this.f119k.height() * abs2));
            if (min > 0 && min2 > 0) {
                int save = canvas.save();
                canvas.translate(this.f119k.left, this.f119k.top);
                if (m26154a()) {
                    canvas.translate(this.f119k.width(), 0.0f);
                    canvas.scale(-1.0f, 1.0f);
                }
                this.f119k.offsetTo(0, 0);
                this.f111b.m26118b(min, min2);
                if (!this.f115g) {
                    this.f111b.m26123a(min, min2);
                } else if (!this.f111b.m26119b()) {
                    this.f111b.m26123a(min, min2);
                    this.f111b.m26117c();
                }
                this.f111b.m26122a(canvas, colorFilter, this.f119k);
                canvas.restoreToCount(save);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        if (this.f109c != null) {
            return DrawableCompat.m24192c(this.f109c);
        }
        return this.f111b.f167b.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (this.f109c != null) {
            this.f109c.setAlpha(i);
        } else if (this.f111b.f167b.getRootAlpha() != i) {
            this.f111b.f167b.setRootAlpha(i);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        if (this.f109c != null) {
            this.f109c.setColorFilter(colorFilter);
            return;
        }
        this.f113e = colorFilter;
        invalidateSelf();
    }

    /* renamed from: a */
    PorterDuffColorFilter m26148a(PorterDuffColorFilter porterDuffColorFilter, ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    @Override // android.graphics.drawable.Drawable, android.support.p025v4.graphics.drawable.TintAwareDrawable
    public void setTint(int i) {
        if (this.f109c != null) {
            DrawableCompat.m24201a(this.f109c, i);
        } else {
            setTintList(ColorStateList.valueOf(i));
        }
    }

    @Override // android.graphics.drawable.Drawable, android.support.p025v4.graphics.drawable.TintAwareDrawable
    public void setTintList(ColorStateList colorStateList) {
        if (this.f109c != null) {
            DrawableCompat.m24199a(this.f109c, colorStateList);
            return;
        }
        C0040g gVar = this.f111b;
        if (gVar.f168c != colorStateList) {
            gVar.f168c = colorStateList;
            this.f112d = m26148a(this.f112d, colorStateList, gVar.f169d);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable, android.support.p025v4.graphics.drawable.TintAwareDrawable
    public void setTintMode(PorterDuff.Mode mode) {
        if (this.f109c != null) {
            DrawableCompat.m24196a(this.f109c, mode);
            return;
        }
        C0040g gVar = this.f111b;
        if (gVar.f169d != mode) {
            gVar.f169d = mode;
            this.f112d = m26148a(this.f112d, gVar.f168c, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        C0040g gVar;
        if (this.f109c != null) {
            return this.f109c.isStateful();
        }
        return super.isStateful() || ((gVar = this.f111b) != null && (gVar.m26115d() || (this.f111b.f168c != null && this.f111b.f168c.isStateful())));
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        if (this.f109c != null) {
            return this.f109c.setState(iArr);
        }
        boolean z = false;
        C0040g gVar = this.f111b;
        if (!(gVar.f168c == null || gVar.f169d == null)) {
            this.f112d = m26148a(this.f112d, gVar.f168c, gVar.f169d);
            invalidateSelf();
            z = true;
        }
        if (!gVar.m26115d() || !gVar.m26120a(iArr)) {
            return z;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        if (this.f109c != null) {
            return this.f109c.getOpacity();
        }
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        if (this.f109c != null) {
            return this.f109c.getIntrinsicWidth();
        }
        return (int) this.f111b.f167b.f153d;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        if (this.f109c != null) {
            return this.f109c.getIntrinsicHeight();
        }
        return (int) this.f111b.f167b.f154e;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        if (this.f109c == null) {
            return false;
        }
        DrawableCompat.m24191d(this.f109c);
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        if (this.f109c != null) {
            return DrawableCompat.m24194b(this.f109c);
        }
        return this.f111b.f170e;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z) {
        if (this.f109c != null) {
            DrawableCompat.m24195a(this.f109c, z);
        } else {
            this.f111b.f170e = z;
        }
    }

    /* renamed from: a */
    public static VectorDrawableCompat m26151a(Resources resources, int i, Resources.Theme theme) {
        int next;
        if (Build.VERSION.SDK_INT >= 24) {
            VectorDrawableCompat iVar = new VectorDrawableCompat();
            iVar.f109c = ResourcesCompat.m24420a(resources, i, theme);
            iVar.f116h = new C0041h(iVar.f109c.getConstantState());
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
                return m26150a(resources, xml, asAttributeSet, theme);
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

    /* renamed from: a */
    public static VectorDrawableCompat m26150a(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        VectorDrawableCompat iVar = new VectorDrawableCompat();
        iVar.inflate(resources, xmlPullParser, attributeSet, theme);
        return iVar;
    }

    /* renamed from: a */
    static int m26153a(int i, float f) {
        return (i & 16777215) | (((int) (Color.alpha(i) * f)) << 24);
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        if (this.f109c != null) {
            this.f109c.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        if (this.f109c != null) {
            DrawableCompat.m24197a(this.f109c, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        C0040g gVar = this.f111b;
        gVar.f167b = new C0039f();
        TypedArray a = TypedArrayUtils.m24416a(resources, theme, attributeSet, AndroidResources.f80a);
        m26149a(a, xmlPullParser);
        a.recycle();
        gVar.f166a = getChangingConfigurations();
        gVar.f176k = true;
        m26145b(resources, xmlPullParser, attributeSet, theme);
        this.f112d = m26148a(this.f112d, gVar.f168c, gVar.f169d);
    }

    /* renamed from: a */
    private static PorterDuff.Mode m26152a(int i, PorterDuff.Mode mode) {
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
    private void m26149a(TypedArray typedArray, XmlPullParser xmlPullParser) throws XmlPullParserException {
        C0040g gVar = this.f111b;
        C0039f fVar = gVar.f167b;
        gVar.f169d = m26152a(TypedArrayUtils.m24412a(typedArray, xmlPullParser, "tintMode", 6, -1), PorterDuff.Mode.SRC_IN);
        ColorStateList colorStateList = typedArray.getColorStateList(1);
        if (colorStateList != null) {
            gVar.f168c = colorStateList;
        }
        gVar.f170e = TypedArrayUtils.m24411a(typedArray, xmlPullParser, "autoMirrored", 5, gVar.f170e);
        fVar.f155f = TypedArrayUtils.m24413a(typedArray, xmlPullParser, "viewportWidth", 7, fVar.f155f);
        fVar.f156g = TypedArrayUtils.m24413a(typedArray, xmlPullParser, "viewportHeight", 8, fVar.f156g);
        if (fVar.f155f <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        } else if (fVar.f156g > 0.0f) {
            fVar.f153d = typedArray.getDimension(3, fVar.f153d);
            fVar.f154e = typedArray.getDimension(2, fVar.f154e);
            if (fVar.f153d <= 0.0f) {
                throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires width > 0");
            } else if (fVar.f154e > 0.0f) {
                fVar.setAlpha(TypedArrayUtils.m24413a(typedArray, xmlPullParser, "alpha", 4, fVar.getAlpha()));
                String string = typedArray.getString(0);
                if (string != null) {
                    fVar.f158i = string;
                    fVar.f160k.put(string, fVar);
                }
            } else {
                throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires height > 0");
            }
        } else {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        }
    }

    /* renamed from: b */
    private void m26145b(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        C0040g gVar = this.f111b;
        C0039f fVar = gVar.f167b;
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(fVar.f152c);
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        boolean z = true;
        while (eventType != 1 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                C0036c cVar = (C0036c) arrayDeque.peek();
                if ("path".equals(name)) {
                    C0035b bVar = new C0035b();
                    bVar.m26140a(resources, attributeSet, theme, xmlPullParser);
                    cVar.f134b.add(bVar);
                    if (bVar.getPathName() != null) {
                        fVar.f160k.put(bVar.getPathName(), bVar);
                    }
                    z = false;
                    gVar.f166a = bVar.f148o | gVar.f166a;
                } else if ("clip-path".equals(name)) {
                    C0034a aVar = new C0034a();
                    aVar.m26144a(resources, attributeSet, theme, xmlPullParser);
                    cVar.f134b.add(aVar);
                    if (aVar.getPathName() != null) {
                        fVar.f160k.put(aVar.getPathName(), aVar);
                    }
                    gVar.f166a = aVar.f148o | gVar.f166a;
                } else if ("group".equals(name)) {
                    C0036c cVar2 = new C0036c();
                    cVar2.m26137a(resources, attributeSet, theme, xmlPullParser);
                    cVar.f134b.add(cVar2);
                    arrayDeque.push(cVar2);
                    if (cVar2.getGroupName() != null) {
                        fVar.f160k.put(cVar2.getGroupName(), cVar2);
                    }
                    gVar.f166a = cVar2.f137e | gVar.f166a;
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

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m26146a(boolean z) {
        this.f115g = z;
    }

    /* renamed from: a */
    private boolean m26154a() {
        return Build.VERSION.SDK_INT >= 17 && isAutoMirrored() && DrawableCompat.m24187h(this) == 1;
    }

    @Override // android.support.p010c.p011a.VectorDrawableCommon, android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        if (this.f109c != null) {
            this.f109c.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        if (this.f109c != null) {
            return this.f109c.getChangingConfigurations();
        }
        return super.getChangingConfigurations() | this.f111b.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        if (this.f109c != null) {
            this.f109c.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void scheduleSelf(Runnable runnable, long j) {
        if (this.f109c != null) {
            this.f109c.scheduleSelf(runnable, j);
        } else {
            super.scheduleSelf(runnable, j);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        if (this.f109c != null) {
            return this.f109c.setVisible(z, z2);
        }
        return super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Drawable
    public void unscheduleSelf(Runnable runnable) {
        if (this.f109c != null) {
            this.f109c.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }

    /* compiled from: VectorDrawableCompat.java */
    /* renamed from: android.support.c.a.i$h */
    /* loaded from: classes.dex */
    private static class C0041h extends Drawable.ConstantState {

        /* renamed from: a */
        private final Drawable.ConstantState f178a;

        public C0041h(Drawable.ConstantState constantState) {
            this.f178a = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            VectorDrawableCompat iVar = new VectorDrawableCompat();
            iVar.f109c = (VectorDrawable) this.f178a.newDrawable();
            return iVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            VectorDrawableCompat iVar = new VectorDrawableCompat();
            iVar.f109c = (VectorDrawable) this.f178a.newDrawable(resources);
            return iVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources, Resources.Theme theme) {
            VectorDrawableCompat iVar = new VectorDrawableCompat();
            iVar.f109c = (VectorDrawable) this.f178a.newDrawable(resources, theme);
            return iVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            return this.f178a.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f178a.getChangingConfigurations();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: VectorDrawableCompat.java */
    /* renamed from: android.support.c.a.i$g */
    /* loaded from: classes.dex */
    public static class C0040g extends Drawable.ConstantState {

        /* renamed from: a */
        int f166a;

        /* renamed from: b */
        C0039f f167b;

        /* renamed from: c */
        ColorStateList f168c;

        /* renamed from: d */
        PorterDuff.Mode f169d;

        /* renamed from: e */
        boolean f170e;

        /* renamed from: f */
        Bitmap f171f;

        /* renamed from: g */
        ColorStateList f172g;

        /* renamed from: h */
        PorterDuff.Mode f173h;

        /* renamed from: i */
        int f174i;

        /* renamed from: j */
        boolean f175j;

        /* renamed from: k */
        boolean f176k;

        /* renamed from: l */
        Paint f177l;

        public C0040g(C0040g gVar) {
            this.f168c = null;
            this.f169d = VectorDrawableCompat.f110a;
            if (gVar != null) {
                this.f166a = gVar.f166a;
                this.f167b = new C0039f(gVar.f167b);
                if (gVar.f167b.f151b != null) {
                    this.f167b.f151b = new Paint(gVar.f167b.f151b);
                }
                if (gVar.f167b.f150a != null) {
                    this.f167b.f150a = new Paint(gVar.f167b.f150a);
                }
                this.f168c = gVar.f168c;
                this.f169d = gVar.f169d;
                this.f170e = gVar.f170e;
            }
        }

        /* renamed from: a */
        public void m26122a(Canvas canvas, ColorFilter colorFilter, Rect rect) {
            canvas.drawBitmap(this.f171f, (Rect) null, rect, m26121a(colorFilter));
        }

        /* renamed from: a */
        public boolean m26124a() {
            return this.f167b.getRootAlpha() < 255;
        }

        /* renamed from: a */
        public Paint m26121a(ColorFilter colorFilter) {
            if (!m26124a() && colorFilter == null) {
                return null;
            }
            if (this.f177l == null) {
                this.f177l = new Paint();
                this.f177l.setFilterBitmap(true);
            }
            this.f177l.setAlpha(this.f167b.getRootAlpha());
            this.f177l.setColorFilter(colorFilter);
            return this.f177l;
        }

        /* renamed from: a */
        public void m26123a(int i, int i2) {
            this.f171f.eraseColor(0);
            this.f167b.m26129a(new Canvas(this.f171f), i, i2, (ColorFilter) null);
        }

        /* renamed from: b */
        public void m26118b(int i, int i2) {
            if (this.f171f == null || !m26116c(i, i2)) {
                this.f171f = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                this.f176k = true;
            }
        }

        /* renamed from: c */
        public boolean m26116c(int i, int i2) {
            return i == this.f171f.getWidth() && i2 == this.f171f.getHeight();
        }

        /* renamed from: b */
        public boolean m26119b() {
            return !this.f176k && this.f172g == this.f168c && this.f173h == this.f169d && this.f175j == this.f170e && this.f174i == this.f167b.getRootAlpha();
        }

        /* renamed from: c */
        public void m26117c() {
            this.f172g = this.f168c;
            this.f173h = this.f169d;
            this.f174i = this.f167b.getRootAlpha();
            this.f175j = this.f170e;
            this.f176k = false;
        }

        public C0040g() {
            this.f168c = null;
            this.f169d = VectorDrawableCompat.f110a;
            this.f167b = new C0039f();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new VectorDrawableCompat(this);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return new VectorDrawableCompat(this);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f166a;
        }

        /* renamed from: d */
        public boolean m26115d() {
            return this.f167b.m26131a();
        }

        /* renamed from: a */
        public boolean m26120a(int[] iArr) {
            boolean a = this.f167b.m26125a(iArr);
            this.f176k |= a;
            return a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: VectorDrawableCompat.java */
    /* renamed from: android.support.c.a.i$f */
    /* loaded from: classes.dex */
    public static class C0039f {

        /* renamed from: n */
        private static final Matrix f149n = new Matrix();

        /* renamed from: a */
        Paint f150a;

        /* renamed from: b */
        Paint f151b;

        /* renamed from: c */
        final C0036c f152c;

        /* renamed from: d */
        float f153d;

        /* renamed from: e */
        float f154e;

        /* renamed from: f */
        float f155f;

        /* renamed from: g */
        float f156g;

        /* renamed from: h */
        int f157h;

        /* renamed from: i */
        String f158i;

        /* renamed from: j */
        Boolean f159j;

        /* renamed from: k */
        final ArrayMap<String, Object> f160k;

        /* renamed from: l */
        private final Path f161l;

        /* renamed from: m */
        private final Path f162m;

        /* renamed from: o */
        private final Matrix f163o;

        /* renamed from: p */
        private PathMeasure f164p;

        /* renamed from: q */
        private int f165q;

        /* renamed from: a */
        private static float m26130a(float f, float f2, float f3, float f4) {
            return (f * f4) - (f2 * f3);
        }

        public C0039f() {
            this.f163o = new Matrix();
            this.f153d = 0.0f;
            this.f154e = 0.0f;
            this.f155f = 0.0f;
            this.f156g = 0.0f;
            this.f157h = TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN;
            this.f158i = null;
            this.f159j = null;
            this.f160k = new ArrayMap<>();
            this.f152c = new C0036c();
            this.f161l = new Path();
            this.f162m = new Path();
        }

        public void setRootAlpha(int i) {
            this.f157h = i;
        }

        public int getRootAlpha() {
            return this.f157h;
        }

        public void setAlpha(float f) {
            setRootAlpha((int) (f * 255.0f));
        }

        public float getAlpha() {
            return getRootAlpha() / 255.0f;
        }

        public C0039f(C0039f fVar) {
            this.f163o = new Matrix();
            this.f153d = 0.0f;
            this.f154e = 0.0f;
            this.f155f = 0.0f;
            this.f156g = 0.0f;
            this.f157h = TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN;
            this.f158i = null;
            this.f159j = null;
            this.f160k = new ArrayMap<>();
            this.f152c = new C0036c(fVar.f152c, this.f160k);
            this.f161l = new Path(fVar.f161l);
            this.f162m = new Path(fVar.f162m);
            this.f153d = fVar.f153d;
            this.f154e = fVar.f154e;
            this.f155f = fVar.f155f;
            this.f156g = fVar.f156g;
            this.f165q = fVar.f165q;
            this.f157h = fVar.f157h;
            this.f158i = fVar.f158i;
            String str = fVar.f158i;
            if (str != null) {
                this.f160k.put(str, this);
            }
            this.f159j = fVar.f159j;
        }

        /* renamed from: a */
        private void m26127a(C0036c cVar, Matrix matrix, Canvas canvas, int i, int i2, ColorFilter colorFilter) {
            cVar.f133a.set(matrix);
            cVar.f133a.preConcat(cVar.f136d);
            canvas.save();
            for (int i3 = 0; i3 < cVar.f134b.size(); i3++) {
                AbstractC0037d dVar = cVar.f134b.get(i3);
                if (dVar instanceof C0036c) {
                    m26127a((C0036c) dVar, cVar.f133a, canvas, i, i2, colorFilter);
                } else if (dVar instanceof AbstractC0038e) {
                    m26126a(cVar, (AbstractC0038e) dVar, canvas, i, i2, colorFilter);
                }
            }
            canvas.restore();
        }

        /* renamed from: a */
        public void m26129a(Canvas canvas, int i, int i2, ColorFilter colorFilter) {
            m26127a(this.f152c, f149n, canvas, i, i2, colorFilter);
        }

        /* renamed from: a */
        private void m26126a(C0036c cVar, AbstractC0038e eVar, Canvas canvas, int i, int i2, ColorFilter colorFilter) {
            float f = i / this.f155f;
            float f2 = i2 / this.f156g;
            float min = Math.min(f, f2);
            Matrix matrix = cVar.f133a;
            this.f163o.set(matrix);
            this.f163o.postScale(f, f2);
            float a = m26128a(matrix);
            if (a != 0.0f) {
                eVar.m26132a(this.f161l);
                Path path = this.f161l;
                this.f162m.reset();
                if (eVar.mo26133a()) {
                    this.f162m.addPath(path, this.f163o);
                    canvas.clipPath(this.f162m);
                    return;
                }
                C0035b bVar = (C0035b) eVar;
                if (!(bVar.f126g == 0.0f && bVar.f127h == 1.0f)) {
                    float f3 = (bVar.f126g + bVar.f128i) % 1.0f;
                    float f4 = (bVar.f127h + bVar.f128i) % 1.0f;
                    if (this.f164p == null) {
                        this.f164p = new PathMeasure();
                    }
                    this.f164p.setPath(this.f161l, false);
                    float length = this.f164p.getLength();
                    float f5 = f3 * length;
                    float f6 = f4 * length;
                    path.reset();
                    if (f5 > f6) {
                        this.f164p.getSegment(f5, length, path, true);
                        this.f164p.getSegment(0.0f, f6, path, true);
                    } else {
                        this.f164p.getSegment(f5, f6, path, true);
                    }
                    path.rLineTo(0.0f, 0.0f);
                }
                this.f162m.addPath(path, this.f163o);
                if (bVar.f122c.m24449e()) {
                    ComplexColorCompat bVar2 = bVar.f122c;
                    if (this.f151b == null) {
                        this.f151b = new Paint(1);
                        this.f151b.setStyle(Paint.Style.FILL);
                    }
                    Paint paint = this.f151b;
                    if (bVar2.m24451c()) {
                        Shader a2 = bVar2.m24460a();
                        a2.setLocalMatrix(this.f163o);
                        paint.setShader(a2);
                        paint.setAlpha(Math.round(bVar.f125f * 255.0f));
                    } else {
                        paint.setColor(VectorDrawableCompat.m26153a(bVar2.m24454b(), bVar.f125f));
                    }
                    paint.setColorFilter(colorFilter);
                    this.f162m.setFillType(bVar.f124e == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                    canvas.drawPath(this.f162m, paint);
                }
                if (bVar.f120a.m24449e()) {
                    ComplexColorCompat bVar3 = bVar.f120a;
                    if (this.f150a == null) {
                        this.f150a = new Paint(1);
                        this.f150a.setStyle(Paint.Style.STROKE);
                    }
                    Paint paint2 = this.f150a;
                    if (bVar.f130k != null) {
                        paint2.setStrokeJoin(bVar.f130k);
                    }
                    if (bVar.f129j != null) {
                        paint2.setStrokeCap(bVar.f129j);
                    }
                    paint2.setStrokeMiter(bVar.f131l);
                    if (bVar3.m24451c()) {
                        Shader a3 = bVar3.m24460a();
                        a3.setLocalMatrix(this.f163o);
                        paint2.setShader(a3);
                        paint2.setAlpha(Math.round(bVar.f123d * 255.0f));
                    } else {
                        paint2.setColor(VectorDrawableCompat.m26153a(bVar3.m24454b(), bVar.f123d));
                    }
                    paint2.setColorFilter(colorFilter);
                    paint2.setStrokeWidth(bVar.f121b * min * a);
                    canvas.drawPath(this.f162m, paint2);
                }
            }
        }

        /* renamed from: a */
        private float m26128a(Matrix matrix) {
            float[] fArr = {0.0f, 1.0f, 1.0f, 0.0f};
            matrix.mapVectors(fArr);
            float a = m26130a(fArr[0], fArr[1], fArr[2], fArr[3]);
            float max = Math.max((float) Math.hypot(fArr[0], fArr[1]), (float) Math.hypot(fArr[2], fArr[3]));
            if (max > 0.0f) {
                return Math.abs(a) / max;
            }
            return 0.0f;
        }

        /* renamed from: a */
        public boolean m26131a() {
            if (this.f159j == null) {
                this.f159j = Boolean.valueOf(this.f152c.mo26134b());
            }
            return this.f159j.booleanValue();
        }

        /* renamed from: a */
        public boolean m26125a(int[] iArr) {
            return this.f152c.mo26135a(iArr);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: VectorDrawableCompat.java */
    /* renamed from: android.support.c.a.i$d */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0037d {
        /* renamed from: a */
        public boolean mo26135a(int[] iArr) {
            return false;
        }

        /* renamed from: b */
        public boolean mo26134b() {
            return false;
        }

        private AbstractC0037d() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: VectorDrawableCompat.java */
    /* renamed from: android.support.c.a.i$c */
    /* loaded from: classes.dex */
    public static class C0036c extends AbstractC0037d {

        /* renamed from: a */
        final Matrix f133a;

        /* renamed from: b */
        final ArrayList<AbstractC0037d> f134b;

        /* renamed from: c */
        float f135c;

        /* renamed from: d */
        final Matrix f136d;

        /* renamed from: e */
        int f137e;

        /* renamed from: f */
        private float f138f;

        /* renamed from: g */
        private float f139g;

        /* renamed from: h */
        private float f140h;

        /* renamed from: i */
        private float f141i;

        /* renamed from: j */
        private float f142j;

        /* renamed from: k */
        private float f143k;

        /* renamed from: l */
        private int[] f144l;

        /* renamed from: m */
        private String f145m;

        public C0036c(C0036c cVar, ArrayMap<String, Object> aVar) {
            super();
            AbstractC0038e eVar;
            this.f133a = new Matrix();
            this.f134b = new ArrayList<>();
            this.f135c = 0.0f;
            this.f138f = 0.0f;
            this.f139g = 0.0f;
            this.f140h = 1.0f;
            this.f141i = 1.0f;
            this.f142j = 0.0f;
            this.f143k = 0.0f;
            this.f136d = new Matrix();
            this.f145m = null;
            this.f135c = cVar.f135c;
            this.f138f = cVar.f138f;
            this.f139g = cVar.f139g;
            this.f140h = cVar.f140h;
            this.f141i = cVar.f141i;
            this.f142j = cVar.f142j;
            this.f143k = cVar.f143k;
            this.f144l = cVar.f144l;
            this.f145m = cVar.f145m;
            this.f137e = cVar.f137e;
            String str = this.f145m;
            if (str != null) {
                aVar.put(str, this);
            }
            this.f136d.set(cVar.f136d);
            ArrayList<AbstractC0037d> arrayList = cVar.f134b;
            for (int i = 0; i < arrayList.size(); i++) {
                AbstractC0037d dVar = arrayList.get(i);
                if (dVar instanceof C0036c) {
                    this.f134b.add(new C0036c((C0036c) dVar, aVar));
                } else {
                    if (dVar instanceof C0035b) {
                        eVar = new C0035b((C0035b) dVar);
                    } else if (dVar instanceof C0034a) {
                        eVar = new C0034a((C0034a) dVar);
                    } else {
                        throw new IllegalStateException("Unknown object in the tree!");
                    }
                    this.f134b.add(eVar);
                    if (eVar.f147n != null) {
                        aVar.put(eVar.f147n, eVar);
                    }
                }
            }
        }

        public C0036c() {
            super();
            this.f133a = new Matrix();
            this.f134b = new ArrayList<>();
            this.f135c = 0.0f;
            this.f138f = 0.0f;
            this.f139g = 0.0f;
            this.f140h = 1.0f;
            this.f141i = 1.0f;
            this.f142j = 0.0f;
            this.f143k = 0.0f;
            this.f136d = new Matrix();
            this.f145m = null;
        }

        public String getGroupName() {
            return this.f145m;
        }

        public Matrix getLocalMatrix() {
            return this.f136d;
        }

        /* renamed from: a */
        public void m26137a(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            TypedArray a = TypedArrayUtils.m24416a(resources, theme, attributeSet, AndroidResources.f81b);
            m26136a(a, xmlPullParser);
            a.recycle();
        }

        /* renamed from: a */
        private void m26136a(TypedArray typedArray, XmlPullParser xmlPullParser) {
            this.f144l = null;
            this.f135c = TypedArrayUtils.m24413a(typedArray, xmlPullParser, "rotation", 5, this.f135c);
            this.f138f = typedArray.getFloat(1, this.f138f);
            this.f139g = typedArray.getFloat(2, this.f139g);
            this.f140h = TypedArrayUtils.m24413a(typedArray, xmlPullParser, "scaleX", 3, this.f140h);
            this.f141i = TypedArrayUtils.m24413a(typedArray, xmlPullParser, "scaleY", 4, this.f141i);
            this.f142j = TypedArrayUtils.m24413a(typedArray, xmlPullParser, "translateX", 6, this.f142j);
            this.f143k = TypedArrayUtils.m24413a(typedArray, xmlPullParser, "translateY", 7, this.f143k);
            String string = typedArray.getString(0);
            if (string != null) {
                this.f145m = string;
            }
            m26138a();
        }

        /* renamed from: a */
        private void m26138a() {
            this.f136d.reset();
            this.f136d.postTranslate(-this.f138f, -this.f139g);
            this.f136d.postScale(this.f140h, this.f141i);
            this.f136d.postRotate(this.f135c, 0.0f, 0.0f);
            this.f136d.postTranslate(this.f142j + this.f138f, this.f143k + this.f139g);
        }

        public float getRotation() {
            return this.f135c;
        }

        public void setRotation(float f) {
            if (f != this.f135c) {
                this.f135c = f;
                m26138a();
            }
        }

        public float getPivotX() {
            return this.f138f;
        }

        public void setPivotX(float f) {
            if (f != this.f138f) {
                this.f138f = f;
                m26138a();
            }
        }

        public float getPivotY() {
            return this.f139g;
        }

        public void setPivotY(float f) {
            if (f != this.f139g) {
                this.f139g = f;
                m26138a();
            }
        }

        public float getScaleX() {
            return this.f140h;
        }

        public void setScaleX(float f) {
            if (f != this.f140h) {
                this.f140h = f;
                m26138a();
            }
        }

        public float getScaleY() {
            return this.f141i;
        }

        public void setScaleY(float f) {
            if (f != this.f141i) {
                this.f141i = f;
                m26138a();
            }
        }

        public float getTranslateX() {
            return this.f142j;
        }

        public void setTranslateX(float f) {
            if (f != this.f142j) {
                this.f142j = f;
                m26138a();
            }
        }

        public float getTranslateY() {
            return this.f143k;
        }

        public void setTranslateY(float f) {
            if (f != this.f143k) {
                this.f143k = f;
                m26138a();
            }
        }

        @Override // android.support.p010c.p011a.VectorDrawableCompat.AbstractC0037d
        /* renamed from: b */
        public boolean mo26134b() {
            for (int i = 0; i < this.f134b.size(); i++) {
                if (this.f134b.get(i).mo26134b()) {
                    return true;
                }
            }
            return false;
        }

        @Override // android.support.p010c.p011a.VectorDrawableCompat.AbstractC0037d
        /* renamed from: a */
        public boolean mo26135a(int[] iArr) {
            boolean z = false;
            for (int i = 0; i < this.f134b.size(); i++) {
                z |= this.f134b.get(i).mo26135a(iArr);
            }
            return z;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: VectorDrawableCompat.java */
    /* renamed from: android.support.c.a.i$e */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0038e extends AbstractC0037d {

        /* renamed from: m */
        protected PathParser.C0362b[] f146m;

        /* renamed from: n */
        String f147n;

        /* renamed from: o */
        int f148o;

        /* renamed from: a */
        public boolean mo26133a() {
            return false;
        }

        public AbstractC0038e() {
            super();
            this.f146m = null;
        }

        public AbstractC0038e(AbstractC0038e eVar) {
            super();
            this.f146m = null;
            this.f147n = eVar.f147n;
            this.f148o = eVar.f148o;
            this.f146m = PathParser.m24224a(eVar.f146m);
        }

        /* renamed from: a */
        public void m26132a(Path path) {
            path.reset();
            PathParser.C0362b[] bVarArr = this.f146m;
            if (bVarArr != null) {
                PathParser.C0362b.m24215a(bVarArr, path);
            }
        }

        public String getPathName() {
            return this.f147n;
        }

        public PathParser.C0362b[] getPathData() {
            return this.f146m;
        }

        public void setPathData(PathParser.C0362b[] bVarArr) {
            if (!PathParser.m24223a(this.f146m, bVarArr)) {
                this.f146m = PathParser.m24224a(bVarArr);
            } else {
                PathParser.m24221b(this.f146m, bVarArr);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: VectorDrawableCompat.java */
    /* renamed from: android.support.c.a.i$a */
    /* loaded from: classes.dex */
    public static class C0034a extends AbstractC0038e {
        @Override // android.support.p010c.p011a.VectorDrawableCompat.AbstractC0038e
        /* renamed from: a */
        public boolean mo26133a() {
            return true;
        }

        public C0034a() {
        }

        public C0034a(C0034a aVar) {
            super(aVar);
        }

        /* renamed from: a */
        public void m26144a(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            if (TypedArrayUtils.m24410a(xmlPullParser, "pathData")) {
                TypedArray a = TypedArrayUtils.m24416a(resources, theme, attributeSet, AndroidResources.f83d);
                m26143a(a);
                a.recycle();
            }
        }

        /* renamed from: a */
        private void m26143a(TypedArray typedArray) {
            String string = typedArray.getString(0);
            if (string != null) {
                this.f147n = string;
            }
            String string2 = typedArray.getString(1);
            if (string2 != null) {
                this.f146m = PathParser.m24222b(string2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: VectorDrawableCompat.java */
    /* renamed from: android.support.c.a.i$b */
    /* loaded from: classes.dex */
    public static class C0035b extends AbstractC0038e {

        /* renamed from: a */
        ComplexColorCompat f120a;

        /* renamed from: b */
        float f121b;

        /* renamed from: c */
        ComplexColorCompat f122c;

        /* renamed from: d */
        float f123d;

        /* renamed from: e */
        int f124e;

        /* renamed from: f */
        float f125f;

        /* renamed from: g */
        float f126g;

        /* renamed from: h */
        float f127h;

        /* renamed from: i */
        float f128i;

        /* renamed from: j */
        Paint.Cap f129j;

        /* renamed from: k */
        Paint.Join f130k;

        /* renamed from: l */
        float f131l;

        /* renamed from: p */
        private int[] f132p;

        public C0035b() {
            this.f121b = 0.0f;
            this.f123d = 1.0f;
            this.f124e = 0;
            this.f125f = 1.0f;
            this.f126g = 0.0f;
            this.f127h = 1.0f;
            this.f128i = 0.0f;
            this.f129j = Paint.Cap.BUTT;
            this.f130k = Paint.Join.MITER;
            this.f131l = 4.0f;
        }

        public C0035b(C0035b bVar) {
            super(bVar);
            this.f121b = 0.0f;
            this.f123d = 1.0f;
            this.f124e = 0;
            this.f125f = 1.0f;
            this.f126g = 0.0f;
            this.f127h = 1.0f;
            this.f128i = 0.0f;
            this.f129j = Paint.Cap.BUTT;
            this.f130k = Paint.Join.MITER;
            this.f131l = 4.0f;
            this.f132p = bVar.f132p;
            this.f120a = bVar.f120a;
            this.f121b = bVar.f121b;
            this.f123d = bVar.f123d;
            this.f122c = bVar.f122c;
            this.f124e = bVar.f124e;
            this.f125f = bVar.f125f;
            this.f126g = bVar.f126g;
            this.f127h = bVar.f127h;
            this.f128i = bVar.f128i;
            this.f129j = bVar.f129j;
            this.f130k = bVar.f130k;
            this.f131l = bVar.f131l;
        }

        /* renamed from: a */
        private Paint.Cap m26142a(int i, Paint.Cap cap) {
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
        private Paint.Join m26141a(int i, Paint.Join join) {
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

        /* renamed from: a */
        public void m26140a(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            TypedArray a = TypedArrayUtils.m24416a(resources, theme, attributeSet, AndroidResources.f82c);
            m26139a(a, xmlPullParser, theme);
            a.recycle();
        }

        /* renamed from: a */
        private void m26139a(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme) {
            this.f132p = null;
            if (TypedArrayUtils.m24410a(xmlPullParser, "pathData")) {
                String string = typedArray.getString(0);
                if (string != null) {
                    this.f147n = string;
                }
                String string2 = typedArray.getString(2);
                if (string2 != null) {
                    this.f146m = PathParser.m24222b(string2);
                }
                this.f122c = TypedArrayUtils.m24415a(typedArray, xmlPullParser, theme, "fillColor", 1, 0);
                this.f125f = TypedArrayUtils.m24413a(typedArray, xmlPullParser, "fillAlpha", 12, this.f125f);
                this.f129j = m26142a(TypedArrayUtils.m24412a(typedArray, xmlPullParser, "strokeLineCap", 8, -1), this.f129j);
                this.f130k = m26141a(TypedArrayUtils.m24412a(typedArray, xmlPullParser, "strokeLineJoin", 9, -1), this.f130k);
                this.f131l = TypedArrayUtils.m24413a(typedArray, xmlPullParser, "strokeMiterLimit", 10, this.f131l);
                this.f120a = TypedArrayUtils.m24415a(typedArray, xmlPullParser, theme, "strokeColor", 3, 0);
                this.f123d = TypedArrayUtils.m24413a(typedArray, xmlPullParser, "strokeAlpha", 11, this.f123d);
                this.f121b = TypedArrayUtils.m24413a(typedArray, xmlPullParser, "strokeWidth", 4, this.f121b);
                this.f127h = TypedArrayUtils.m24413a(typedArray, xmlPullParser, "trimPathEnd", 6, this.f127h);
                this.f128i = TypedArrayUtils.m24413a(typedArray, xmlPullParser, "trimPathOffset", 7, this.f128i);
                this.f126g = TypedArrayUtils.m24413a(typedArray, xmlPullParser, "trimPathStart", 5, this.f126g);
                this.f124e = TypedArrayUtils.m24412a(typedArray, xmlPullParser, "fillType", 13, this.f124e);
            }
        }

        @Override // android.support.p010c.p011a.VectorDrawableCompat.AbstractC0037d
        /* renamed from: b */
        public boolean mo26134b() {
            return this.f122c.m24450d() || this.f120a.m24450d();
        }

        @Override // android.support.p010c.p011a.VectorDrawableCompat.AbstractC0037d
        /* renamed from: a */
        public boolean mo26135a(int[] iArr) {
            return this.f120a.m24455a(iArr) | this.f122c.m24455a(iArr);
        }

        int getStrokeColor() {
            return this.f120a.m24454b();
        }

        void setStrokeColor(int i) {
            this.f120a.m24453b(i);
        }

        float getStrokeWidth() {
            return this.f121b;
        }

        void setStrokeWidth(float f) {
            this.f121b = f;
        }

        float getStrokeAlpha() {
            return this.f123d;
        }

        void setStrokeAlpha(float f) {
            this.f123d = f;
        }

        int getFillColor() {
            return this.f122c.m24454b();
        }

        void setFillColor(int i) {
            this.f122c.m24453b(i);
        }

        float getFillAlpha() {
            return this.f125f;
        }

        void setFillAlpha(float f) {
            this.f125f = f;
        }

        float getTrimPathStart() {
            return this.f126g;
        }

        void setTrimPathStart(float f) {
            this.f126g = f;
        }

        float getTrimPathEnd() {
            return this.f127h;
        }

        void setTrimPathEnd(float f) {
            this.f127h = f;
        }

        float getTrimPathOffset() {
            return this.f128i;
        }

        void setTrimPathOffset(float f) {
            this.f128i = f;
        }
    }
}

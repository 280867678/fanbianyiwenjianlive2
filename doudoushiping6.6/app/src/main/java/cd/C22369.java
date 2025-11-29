package cd;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.support.annotation.RestrictTo;
import android.support.p019v4.content.res.ResourcesCompat;
import android.support.p019v4.content.res.TypedArrayUtils;
import android.support.p019v4.graphics.drawable.DrawableCompat;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayDeque;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import rxc.internal.operators.CryptoBox;

/* renamed from: cd.̖̖̗̗̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22369 extends AbstractC22373 {
    static final PorterDuff.Mode DEFAULT_TINT_MODE = PorterDuff.Mode.SRC_IN;
    static final String LOGTAG = "VectorDrawableCompat";

    /* renamed from: ̖̖̗̖̖̗  reason: not valid java name and contains not printable characters */
    private static final int f67928 = 2048;

    /* renamed from: ̖̖̗̙̙̗  reason: not valid java name and contains not printable characters */
    private static final int f67929 = 1;

    /* renamed from: ̖̖̙̗̗̖  reason: not valid java name and contains not printable characters */
    private static final int f67930 = 0;

    /* renamed from: ̖̖̙̗̗̗  reason: not valid java name and contains not printable characters */
    private static final String f67931 = "clip-path";

    /* renamed from: ̖̙̖̗̙̖  reason: not valid java name and contains not printable characters */
    private static final int f67932 = 1;

    /* renamed from: ̖̙̙̗̖̙  reason: not valid java name and contains not printable characters */
    private static final String f67933 = "vector";

    /* renamed from: ̙̖̖̗̗̗  reason: not valid java name and contains not printable characters */
    private static final String f67934 = "group";

    /* renamed from: ̙̖̙̗̗̗  reason: not valid java name and contains not printable characters */
    private static final int f67935 = 2;

    /* renamed from: ̙̖̙̗̙̗  reason: not valid java name and contains not printable characters */
    private static final String f67936 = "path";

    /* renamed from: ̙̙̖̗̗̖  reason: not valid java name and contains not printable characters */
    private static final int f67937 = 0;

    /* renamed from: ̙̙̖̗̗̗  reason: not valid java name and contains not printable characters */
    private static final int f67938 = 2;

    /* renamed from: ̙̙̙̗̙̖  reason: not valid java name and contains not printable characters */
    private static final boolean f67939 = false;
    private boolean mMutated;

    /* renamed from: ̖̖̗̖̖̖  reason: not valid java name and contains not printable characters */
    private boolean f67940;

    /* renamed from: ̖̙̙̗̗̙  reason: not valid java name and contains not printable characters */
    private final Matrix f67941;

    /* renamed from: ̙̖̖̗̗̖  reason: not valid java name and contains not printable characters */
    private ColorFilter f67942;

    /* renamed from: ̙̖̗̙̖̙  reason: not valid java name and contains not printable characters */
    private final Rect f67943;

    /* renamed from: ̙̖̙̗̗̖  reason: not valid java name and contains not printable characters */
    private C22395 f67944;

    /* renamed from: ̙̖̙̗̙̖  reason: not valid java name and contains not printable characters */
    private final float[] f67945;

    /* renamed from: ̙̙̗̙̙̙  reason: not valid java name and contains not printable characters */
    private PorterDuffColorFilter f67946;

    /* renamed from: ̙̙̙̖̗̖  reason: not valid java name and contains not printable characters */
    private Drawable.ConstantState f67947;

    @Override // cd.AbstractC22373, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void applyTheme(Resources.Theme theme) {
        super.applyTheme(theme);
    }

    @Override // cd.AbstractC22373, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void clearColorFilter() {
        super.clearColorFilter();
    }

    @Override // cd.AbstractC22373, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ ColorFilter getColorFilter() {
        return super.getColorFilter();
    }

    @Override // cd.AbstractC22373, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override // cd.AbstractC22373, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    @Override // cd.AbstractC22373, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumWidth() {
        return super.getMinimumWidth();
    }

    @Override // cd.AbstractC22373, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean getPadding(Rect rect) {
        return super.getPadding(rect);
    }

    @Override // cd.AbstractC22373, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int[] getState() {
        return super.getState();
    }

    @Override // cd.AbstractC22373, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Region getTransparentRegion() {
        return super.getTransparentRegion();
    }

    @Override // cd.AbstractC22373, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void jumpToCurrentState() {
        super.jumpToCurrentState();
    }

    @Override // cd.AbstractC22373, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setChangingConfigurations(int i) {
        super.setChangingConfigurations(i);
    }

    @Override // cd.AbstractC22373, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(int i, PorterDuff.Mode mode) {
        super.setColorFilter(i, mode);
    }

    @Override // cd.AbstractC22373, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setFilterBitmap(boolean z) {
        super.setFilterBitmap(z);
    }

    @Override // cd.AbstractC22373, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspot(float f, float f2) {
        super.setHotspot(f, f2);
    }

    @Override // cd.AbstractC22373, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspotBounds(int i, int i2, int i3, int i4) {
        super.setHotspotBounds(i, i2, i3, i4);
    }

    @Override // cd.AbstractC22373, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setState(int[] iArr) {
        return super.setState(iArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C22369() {
        this.f67940 = true;
        this.f67945 = new float[9];
        this.f67941 = new Matrix();
        this.f67943 = new Rect();
        this.f67944 = new C22395();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C22369(@AbstractC22905 C22395 r3) {
        this.f67940 = true;
        this.f67945 = new float[9];
        this.f67941 = new Matrix();
        this.f67943 = new Rect();
        this.f67944 = r3;
        this.f67946 = m69607(this.f67946, r3.mTint, r3.mTintMode);
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (this.f67949 != null) {
            this.f67949.mutate();
            return this;
        }
        if (!this.mMutated && super.mutate() == this) {
            this.f67944 = new C22395(this.f67944);
            this.mMutated = true;
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: ̗̖̗  reason: not valid java name and contains not printable characters */
    public Object m72672(String str) {
        return this.f67944.f68030.f68050.get(str);
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        if (this.f67949 != null && Build.VERSION.SDK_INT >= 24) {
            return new C22391(this.f67949.getConstantState());
        }
        this.f67944.mChangingConfigurations = getChangingConfigurations();
        return this.f67944;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.f67949 != null) {
            this.f67949.draw(canvas);
            return;
        }
        copyBounds(this.f67943);
        if (this.f67943.width() > 0 && this.f67943.height() > 0) {
            ColorFilter colorFilter = this.f67942;
            if (colorFilter == null) {
                colorFilter = this.f67946;
            }
            canvas.getMatrix(this.f67941);
            this.f67941.getValues(this.f67945);
            float abs = Math.abs(this.f67945[0]);
            float abs2 = Math.abs(this.f67945[4]);
            float abs3 = Math.abs(this.f67945[1]);
            float abs4 = Math.abs(this.f67945[3]);
            if (!(abs3 == 0.0f && abs4 == 0.0f)) {
                abs = 1.0f;
                abs2 = 1.0f;
            }
            int min = Math.min(2048, (int) (this.f67943.width() * abs));
            int min2 = Math.min(2048, (int) (this.f67943.height() * abs2));
            if (min > 0 && min2 > 0) {
                int save = canvas.save();
                canvas.translate(this.f67943.left, this.f67943.top);
                if (m72671()) {
                    canvas.translate(this.f67943.width(), 0.0f);
                    canvas.scale(-1.0f, 1.0f);
                }
                this.f67943.offsetTo(0, 0);
                this.f67944.m72716(min, min2);
                if (!this.f67940) {
                    this.f67944.m72714(min, min2);
                } else if (!this.f67944.m72715()) {
                    this.f67944.m72714(min, min2);
                    this.f67944.m72713();
                }
                this.f67944.m69573(canvas, colorFilter, this.f67943);
                canvas.restoreToCount(save);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        if (this.f67949 != null) {
            return DrawableCompat.getAlpha(this.f67949);
        }
        return this.f67944.f68030.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (this.f67949 != null) {
            this.f67949.setAlpha(i);
        } else if (this.f67944.f68030.getRootAlpha() != i) {
            this.f67944.f68030.setRootAlpha(i);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        if (this.f67949 != null) {
            this.f67949.setColorFilter(colorFilter);
            return;
        }
        this.f67942 = colorFilter;
        invalidateSelf();
    }

    /* renamed from: ̗ */
    PorterDuffColorFilter m69607(PorterDuffColorFilter porterDuffColorFilter, ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    @Override // android.graphics.drawable.Drawable, android.support.p019v4.graphics.drawable.TintAwareDrawable
    public void setTint(int i) {
        if (this.f67949 != null) {
            DrawableCompat.setTint(this.f67949, i);
        } else {
            setTintList(ColorStateList.valueOf(i));
        }
    }

    @Override // android.graphics.drawable.Drawable, android.support.p019v4.graphics.drawable.TintAwareDrawable
    public void setTintList(ColorStateList colorStateList) {
        if (this.f67949 != null) {
            DrawableCompat.setTintList(this.f67949, colorStateList);
            return;
        }
        C22395 r0 = this.f67944;
        if (r0.mTint != colorStateList) {
            r0.mTint = colorStateList;
            this.f67946 = m69607(this.f67946, colorStateList, r0.mTintMode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable, android.support.p019v4.graphics.drawable.TintAwareDrawable
    public void setTintMode(PorterDuff.Mode mode) {
        if (this.f67949 != null) {
            DrawableCompat.setTintMode(this.f67949, mode);
            return;
        }
        C22395 r0 = this.f67944;
        if (r0.mTintMode != mode) {
            r0.mTintMode = mode;
            this.f67946 = m69607(this.f67946, r0.mTint, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        C22395 r0;
        if (this.f67949 != null) {
            return this.f67949.isStateful();
        }
        return super.isStateful() || !((r0 = this.f67944) == null || r0.mTint == null || !this.f67944.mTint.isStateful());
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        if (this.f67949 != null) {
            return this.f67949.setState(iArr);
        }
        C22395 r3 = this.f67944;
        if (r3.mTint == null || r3.mTintMode == null) {
            return false;
        }
        this.f67946 = m69607(this.f67946, r3.mTint, r3.mTintMode);
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        if (this.f67949 != null) {
            return this.f67949.getOpacity();
        }
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        if (this.f67949 != null) {
            return this.f67949.getIntrinsicWidth();
        }
        return (int) this.f67944.f68030.f68049;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        if (this.f67949 != null) {
            return this.f67949.getIntrinsicHeight();
        }
        return (int) this.f67944.f68030.f68042;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        if (this.f67949 == null) {
            return false;
        }
        DrawableCompat.canApplyTheme(this.f67949);
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        if (this.f67949 != null) {
            return DrawableCompat.isAutoMirrored(this.f67949);
        }
        return this.f67944.f68026;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z) {
        if (this.f67949 != null) {
            DrawableCompat.setAutoMirrored(this.f67949, z);
        } else {
            this.f67944.f68026 = z;
        }
    }

    @RestrictTo(̙̗̖ = {RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: ̙̙̙̙̖  reason: not valid java name and contains not printable characters */
    public float m72673() {
        C22395 r0 = this.f67944;
        if (r0 == null || r0.f68030 == null || this.f67944.f68030.f68049 == 0.0f || this.f67944.f68030.f68042 == 0.0f || this.f67944.f68030.f68037 == 0.0f || this.f67944.f68030.f68046 == 0.0f) {
            return 1.0f;
        }
        float f = this.f67944.f68030.f68049;
        float f2 = this.f67944.f68030.f68042;
        return Math.min(this.f67944.f68030.f68046 / f, this.f67944.f68030.f68037 / f2);
    }

    @AbstractC22926
    /* renamed from: ̗ */
    public static C22369 m69609(@AbstractC22905 Resources resources, @AbstractC22481 int i, @AbstractC22926 Resources.Theme theme) {
        int next;
        if (Build.VERSION.SDK_INT >= 24) {
            C22369 r0 = new C22369();
            r0.f67949 = ResourcesCompat.getDrawable(resources, i, theme);
            r0.f67947 = new C22391(r0.f67949.getConstantState());
            return r0;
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
                return m69608(resources, xml, asAttributeSet, theme);
            }
            throw new XmlPullParserException(CryptoBox.decrypt("A3A47BA375F60D4B271B98BD4812F1686BB4F48219A19A86"));
        } catch (IOException e) {
            Log.e(CryptoBox.decrypt("464C8FF393496E9CD0E64AAF535110950D4A41EDEBF14627"), CryptoBox.decrypt("E015949C4BC22D57C2BA2421BB0134EF"), e);
            return null;
        } catch (XmlPullParserException e2) {
            Log.e(CryptoBox.decrypt("464C8FF393496E9CD0E64AAF535110950D4A41EDEBF14627"), CryptoBox.decrypt("E015949C4BC22D57C2BA2421BB0134EF"), e2);
            return null;
        }
    }

    /* renamed from: ̗ */
    public static C22369 m69608(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        C22369 r0 = new C22369();
        r0.inflate(resources, xmlPullParser, attributeSet, theme);
        return r0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: ̗̖̖  reason: not valid java name and contains not printable characters */
    public static int m72670(int i, float f) {
        return (i & 16777215) | (((int) (Color.alpha(i) * f)) << 24);
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        if (this.f67949 != null) {
            this.f67949.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        if (this.f67949 != null) {
            DrawableCompat.inflate(this.f67949, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        C22395 r0 = this.f67944;
        r0.f68030 = new C22399();
        TypedArray obtainAttributes = TypedArrayUtils.obtainAttributes(resources, theme, attributeSet, C22490.f68222);
        m69611(obtainAttributes, xmlPullParser);
        obtainAttributes.recycle();
        r0.mChangingConfigurations = getChangingConfigurations();
        r0.f68024 = true;
        m69612(resources, xmlPullParser, attributeSet, theme);
        this.f67946 = m69607(this.f67946, r0.mTint, r0.mTintMode);
    }

    /* renamed from: ̗ */
    private static PorterDuff.Mode m69610(int i, PorterDuff.Mode mode) {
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

    /* renamed from: ̖ */
    private void m69611(TypedArray typedArray, XmlPullParser xmlPullParser) throws XmlPullParserException {
        C22395 r0 = this.f67944;
        C22399 r1 = r0.f68030;
        r0.mTintMode = m69610(TypedArrayUtils.getNamedInt(typedArray, xmlPullParser, CryptoBox.decrypt("801E865A1F801BE0802829F19C8B8B25"), 6, -1), PorterDuff.Mode.SRC_IN);
        ColorStateList colorStateList = typedArray.getColorStateList(1);
        if (colorStateList != null) {
            r0.mTint = colorStateList;
        }
        r0.f68026 = TypedArrayUtils.getNamedBoolean(typedArray, xmlPullParser, CryptoBox.decrypt("5A35532CE416C36956F83C0621D276C2"), 5, r0.f68026);
        r1.f68046 = TypedArrayUtils.getNamedFloat(typedArray, xmlPullParser, CryptoBox.decrypt("C6A830CD798933EA6FC598C2A6BF14A7"), 7, r1.f68046);
        r1.f68037 = TypedArrayUtils.getNamedFloat(typedArray, xmlPullParser, CryptoBox.decrypt("C6A830CD798933EA811DB6165185C343"), 8, r1.f68037);
        if (r1.f68046 <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + CryptoBox.decrypt("99B5424E36A84337CD2C27C5613A28508CD1A338E63EADF59BA38FA89A44C3B3EA5998B84FC5F911"));
        } else if (r1.f68037 > 0.0f) {
            r1.f68049 = typedArray.getDimension(3, r1.f68049);
            r1.f68042 = typedArray.getDimension(2, r1.f68042);
            if (r1.f68049 <= 0.0f) {
                throw new XmlPullParserException(typedArray.getPositionDescription() + CryptoBox.decrypt("99B5424E36A84337CD2C27C5613A285052311C59D228766D8A54CBECCBAE2972"));
            } else if (r1.f68042 > 0.0f) {
                r1.setAlpha(TypedArrayUtils.getNamedFloat(typedArray, xmlPullParser, CryptoBox.decrypt("AEFE2CFCFCAE26AF"), 4, r1.getAlpha()));
                String string = typedArray.getString(0);
                if (string != null) {
                    r1.f68039 = string;
                    r1.f68050.put(string, r1);
                }
            } else {
                throw new XmlPullParserException(typedArray.getPositionDescription() + CryptoBox.decrypt("99B5424E36A84337CD2C27C5613A2850D4C2B32BF945D54FD8A1BE647ECBDC911E4AA65E6B80FF9C"));
            }
        } else {
            throw new XmlPullParserException(typedArray.getPositionDescription() + CryptoBox.decrypt("99B5424E36A84337CD2C27C5613A28508CD1A338E63EADF54CBD6C0565CEEC5ABCDB43A4FDE51808CA2B09B2093D5843"));
        }
    }

    /* renamed from: ̖ */
    private void m69612(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        C22395 r0 = this.f67944;
        C22399 r1 = r0.f68030;
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(r1.f68043);
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        boolean z = true;
        while (eventType != 1 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                C22382 r7 = (C22382) arrayDeque.peek();
                if (CryptoBox.decrypt("3501F6A5EBAAABDE").equals(name)) {
                    C22386 r3 = new C22386();
                    r3.m69577(resources, attributeSet, theme, xmlPullParser);
                    r7.f67970.add(r3);
                    if (r3.getPathName() != null) {
                        r1.f68050.put(r3.getPathName(), r3);
                    }
                    z = false;
                    r0.mChangingConfigurations = r3.mChangingConfigurations | r0.mChangingConfigurations;
                } else if (CryptoBox.decrypt("8091F25EBC0B2C59583AB80A72D5E30A").equals(name)) {
                    C22365 r32 = new C22365();
                    r32.m69621(resources, attributeSet, theme, xmlPullParser);
                    r7.f67970.add(r32);
                    if (r32.getPathName() != null) {
                        r1.f68050.put(r32.getPathName(), r32);
                    }
                    r0.mChangingConfigurations = r32.mChangingConfigurations | r0.mChangingConfigurations;
                } else if (CryptoBox.decrypt("B74157F5CFBD9491").equals(name)) {
                    C22382 r33 = new C22382();
                    r33.m69588(resources, attributeSet, theme, xmlPullParser);
                    r7.f67970.add(r33);
                    arrayDeque.push(r33);
                    if (r33.getGroupName() != null) {
                        r1.f68050.put(r33.getGroupName(), r33);
                    }
                    r0.mChangingConfigurations = r33.mChangingConfigurations | r0.mChangingConfigurations;
                }
            } else if (eventType == 3) {
                if (CryptoBox.decrypt("B74157F5CFBD9491").equals(xmlPullParser.getName())) {
                    arrayDeque.pop();
                }
            }
            eventType = xmlPullParser.next();
        }
        if (z) {
            throw new XmlPullParserException(CryptoBox.decrypt("4F9603B2962CD223C88D2B88B7FEB3C7"));
        }
    }

    /* renamed from: ̗ */
    private void m69606(C22382 r6, int i) {
        String str = "";
        for (int i2 = 0; i2 < i; i2++) {
            str = str + CryptoBox.decrypt("FCD68662871A2DBB");
        }
        Log.v(CryptoBox.decrypt("464C8FF393496E9CD0E64AAF535110950D4A41EDEBF14627"), str + CryptoBox.decrypt("7AF96E26B55A5B54805D14B37C526EA2AE2C05DDE4FF341C") + r6.getGroupName() + CryptoBox.decrypt("A41E5E034EB3A87D665CBF806F7F33B4") + r6.f67968);
        String decrypt = CryptoBox.decrypt("464C8FF393496E9CD0E64AAF535110950D4A41EDEBF14627");
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(CryptoBox.decrypt("3E577DB3F56FE8CECD18C479105C100D"));
        sb.append(r6.getLocalMatrix().toString());
        Log.v(decrypt, sb.toString());
        for (int i3 = 0; i3 < r6.f67970.size(); i3++) {
            Object obj = r6.f67970.get(i3);
            if (obj instanceof C22382) {
                m69606((C22382) obj, i + 1);
            } else {
                ((C22378) obj).m72685(i + 1);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: ̙̖ */
    public void m69605(boolean z) {
        this.f67940 = z;
    }

    /* renamed from: ̙̖̙̙̗  reason: not valid java name and contains not printable characters */
    private boolean m72671() {
        return Build.VERSION.SDK_INT >= 17 && isAutoMirrored() && DrawableCompat.getLayoutDirection(this) == 1;
    }

    @Override // cd.AbstractC22373, android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        if (this.f67949 != null) {
            this.f67949.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        if (this.f67949 != null) {
            return this.f67949.getChangingConfigurations();
        }
        return super.getChangingConfigurations() | this.f67944.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        if (this.f67949 != null) {
            this.f67949.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void scheduleSelf(Runnable runnable, long j) {
        if (this.f67949 != null) {
            this.f67949.scheduleSelf(runnable, j);
        } else {
            super.scheduleSelf(runnable, j);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        if (this.f67949 != null) {
            return this.f67949.setVisible(z, z2);
        }
        return super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Drawable
    public void unscheduleSelf(Runnable runnable) {
        if (this.f67949 != null) {
            this.f67949.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }
}

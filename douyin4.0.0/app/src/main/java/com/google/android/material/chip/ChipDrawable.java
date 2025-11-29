package com.google.android.material.chip;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Xml;
import androidx.annotation.AbstractC0059Px;
import androidx.annotation.AnimatorRes;
import androidx.annotation.AttrRes;
import androidx.annotation.BoolRes;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DimenRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.annotation.StyleRes;
import androidx.annotation.XmlRes;
import androidx.appcompat.p009a.p010a.AppCompatResources;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.graphics.ColorUtils;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.graphics.drawable.TintAwareDrawable;
import androidx.core.p026d.p027a.SupportMenu;
import androidx.core.text.BidiFormatter;
import androidx.core.view.ViewCompat;
import com.google.android.material.C4209R;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.p222a.MotionSpec;
import com.google.android.material.p223b.CanvasCompat;
import com.google.android.material.p224c.C4252a;
import com.google.android.material.p227f.MaterialResources;
import com.google.android.material.p227f.TextAppearance;
import com.google.android.material.p228g.RippleUtils;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import kotlinx.coroutines.scheduling.C7427n;
import org.xmlpull.v1.XmlPullParserException;

/* renamed from: com.google.android.material.chip.a */
/* loaded from: classes.dex */
public class ChipDrawable extends Drawable implements Drawable.Callback, TintAwareDrawable {

    /* renamed from: a */
    private static final boolean f24081a = false;

    /* renamed from: b */
    private static final int[] f24082b = {16842910};

    /* renamed from: c */
    private static final String f24083c = "http://schemas.android.com/apk/res-auto";
    @Nullable

    /* renamed from: A */
    private MotionSpec f24084A;

    /* renamed from: B */
    private float f24085B;

    /* renamed from: C */
    private float f24086C;

    /* renamed from: D */
    private float f24087D;

    /* renamed from: E */
    private float f24088E;

    /* renamed from: F */
    private float f24089F;

    /* renamed from: G */
    private float f24090G;

    /* renamed from: H */
    private float f24091H;

    /* renamed from: I */
    private float f24092I;

    /* renamed from: J */
    private final Context f24093J;
    @ColorInt

    /* renamed from: Q */
    private int f24100Q;
    @ColorInt

    /* renamed from: R */
    private int f24101R;
    @ColorInt

    /* renamed from: S */
    private int f24102S;
    @ColorInt

    /* renamed from: T */
    private int f24103T;

    /* renamed from: U */
    private boolean f24104U;
    @ColorInt

    /* renamed from: V */
    private int f24105V;
    @Nullable

    /* renamed from: X */
    private ColorFilter f24107X;
    @Nullable

    /* renamed from: Y */
    private PorterDuffColorFilter f24108Y;
    @Nullable

    /* renamed from: Z */
    private ColorStateList f24109Z;

    /* renamed from: ab */
    private int[] f24111ab;

    /* renamed from: ac */
    private boolean f24112ac;
    @Nullable

    /* renamed from: ad */
    private ColorStateList f24113ad;

    /* renamed from: ag */
    private float f24116ag;

    /* renamed from: ah */
    private TextUtils.TruncateAt f24117ah;

    /* renamed from: ai */
    private boolean f24118ai;

    /* renamed from: aj */
    private int f24119aj;
    @Nullable

    /* renamed from: d */
    private ColorStateList f24120d;

    /* renamed from: e */
    private float f24121e;

    /* renamed from: f */
    private float f24122f;
    @Nullable

    /* renamed from: g */
    private ColorStateList f24123g;

    /* renamed from: h */
    private float f24124h;
    @Nullable

    /* renamed from: i */
    private ColorStateList f24125i;
    @Nullable

    /* renamed from: k */
    private CharSequence f24127k;
    @Nullable

    /* renamed from: l */
    private TextAppearance f24128l;

    /* renamed from: n */
    private boolean f24130n;
    @Nullable

    /* renamed from: o */
    private Drawable f24131o;
    @Nullable

    /* renamed from: p */
    private ColorStateList f24132p;

    /* renamed from: q */
    private float f24133q;

    /* renamed from: r */
    private boolean f24134r;
    @Nullable

    /* renamed from: s */
    private Drawable f24135s;
    @Nullable

    /* renamed from: t */
    private ColorStateList f24136t;

    /* renamed from: u */
    private float f24137u;
    @Nullable

    /* renamed from: v */
    private CharSequence f24138v;

    /* renamed from: w */
    private boolean f24139w;

    /* renamed from: x */
    private boolean f24140x;
    @Nullable

    /* renamed from: y */
    private Drawable f24141y;
    @Nullable

    /* renamed from: z */
    private MotionSpec f24142z;

    /* renamed from: m */
    private final ResourcesCompat.AbstractC0520a f24129m = new ResourcesCompat.AbstractC0520a() { // from class: com.google.android.material.chip.a.1
        @Override // androidx.core.content.res.ResourcesCompat.AbstractC0520a
        /* renamed from: a */
        public void mo17545a(int i) {
        }

        @Override // androidx.core.content.res.ResourcesCompat.AbstractC0520a
        /* renamed from: a */
        public void mo17544a(@NonNull Typeface typeface) {
            ChipDrawable.this.f24115af = true;
            ChipDrawable.this.m17700b();
            ChipDrawable.this.invalidateSelf();
        }
    };

    /* renamed from: K */
    private final TextPaint f24094K = new TextPaint(1);

    /* renamed from: L */
    private final Paint f24095L = new Paint(1);

    /* renamed from: N */
    private final Paint.FontMetrics f24097N = new Paint.FontMetrics();

    /* renamed from: O */
    private final RectF f24098O = new RectF();

    /* renamed from: P */
    private final PointF f24099P = new PointF();

    /* renamed from: W */
    private int f24106W = 255;
    @Nullable

    /* renamed from: aa */
    private PorterDuff.Mode f24110aa = PorterDuff.Mode.SRC_IN;

    /* renamed from: ae */
    private WeakReference<AbstractC4261a> f24114ae = new WeakReference<>(null);

    /* renamed from: af */
    private boolean f24115af = true;
    @Nullable

    /* renamed from: j */
    private CharSequence f24126j = "";
    @Nullable

    /* renamed from: M */
    private final Paint f24096M = null;

    /* compiled from: ChipDrawable.java */
    /* renamed from: com.google.android.material.chip.a$a */
    /* loaded from: classes.dex */
    public interface AbstractC4261a {
        /* renamed from: a */
        void mo17604a();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    /* renamed from: a */
    public static ChipDrawable m17718a(Context context, AttributeSet attributeSet, @AttrRes int i, @StyleRes int i2) {
        ChipDrawable aVar = new ChipDrawable(context);
        aVar.m17710a(attributeSet, i, i2);
        return aVar;
    }

    /* renamed from: a */
    public static ChipDrawable m17719a(Context context, @XmlRes int i) {
        int next;
        try {
            XmlResourceParser xml = context.getResources().getXml(i);
            do {
                next = xml.next();
                if (next == 2) {
                    break;
                }
            } while (next != 1);
            if (next != 2) {
                throw new XmlPullParserException("No start tag found");
            } else if (TextUtils.equals(xml.getName(), "chip")) {
                AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
                int styleAttribute = asAttributeSet.getStyleAttribute();
                if (styleAttribute == 0) {
                    styleAttribute = C4209R.style.Widget_MaterialComponents_Chip_Entry;
                }
                return m17718a(context, asAttributeSet, C4209R.attr.chipStandaloneStyle, styleAttribute);
            } else {
                throw new XmlPullParserException("Must have a <chip> start tag");
            }
        } catch (IOException | XmlPullParserException e) {
            Resources.NotFoundException notFoundException = new Resources.NotFoundException("Can't load chip resource ID #0x" + Integer.toHexString(i));
            notFoundException.initCause(e);
            throw notFoundException;
        }
    }

    private ChipDrawable(Context context) {
        this.f24093J = context;
        this.f24094K.density = context.getResources().getDisplayMetrics().density;
        Paint paint = this.f24096M;
        if (paint != null) {
            paint.setStyle(Paint.Style.STROKE);
        }
        setState(f24082b);
        m17703a(f24082b);
        this.f24118ai = true;
    }

    /* renamed from: a */
    private void m17710a(AttributeSet attributeSet, @AttrRes int i, @StyleRes int i2) {
        TypedArray a = ThemeEnforcement.m17220a(this.f24093J, attributeSet, C4209R.styleable.Chip, i, i2, new int[0]);
        m17717a(MaterialResources.m17558a(this.f24093J, a, C4209R.styleable.Chip_chipBackgroundColor));
        m17721a(a.getDimension(C4209R.styleable.Chip_chipMinHeight, 0.0f));
        m17699b(a.getDimension(C4209R.styleable.Chip_chipCornerRadius, 0.0f));
        m17697b(MaterialResources.m17558a(this.f24093J, a, C4209R.styleable.Chip_chipStrokeColor));
        m17687c(a.getDimension(C4209R.styleable.Chip_chipStrokeWidth, 0.0f));
        m17685c(MaterialResources.m17558a(this.f24093J, a, C4209R.styleable.Chip_rippleColor));
        m17705a(a.getText(C4209R.styleable.Chip_android_text));
        m17706a(MaterialResources.m17555c(this.f24093J, a, C4209R.styleable.Chip_android_textAppearance));
        switch (a.getInt(C4209R.styleable.Chip_android_ellipsize, 0)) {
            case 1:
                m17711a(TextUtils.TruncateAt.START);
                break;
            case 2:
                m17711a(TextUtils.TruncateAt.MIDDLE);
                break;
            case 3:
                m17711a(TextUtils.TruncateAt.END);
                break;
        }
        m17689b(a.getBoolean(C4209R.styleable.Chip_chipIconVisible, false));
        if (!(attributeSet == null || attributeSet.getAttributeValue(f24083c, "chipIconEnabled") == null || attributeSet.getAttributeValue(f24083c, "chipIconVisible") != null)) {
            m17689b(a.getBoolean(C4209R.styleable.Chip_chipIconEnabled, false));
        }
        m17712a(MaterialResources.m17556b(this.f24093J, a, C4209R.styleable.Chip_chipIcon));
        m17676d(MaterialResources.m17558a(this.f24093J, a, C4209R.styleable.Chip_chipIconTint));
        m17678d(a.getDimension(C4209R.styleable.Chip_chipIconSize, 0.0f));
        m17672d(a.getBoolean(C4209R.styleable.Chip_closeIconVisible, false));
        if (!(attributeSet == null || attributeSet.getAttributeValue(f24083c, "closeIconEnabled") == null || attributeSet.getAttributeValue(f24083c, "closeIconVisible") != null)) {
            m17672d(a.getBoolean(C4209R.styleable.Chip_closeIconEnabled, false));
        }
        m17693b(MaterialResources.m17556b(this.f24093J, a, C4209R.styleable.Chip_closeIcon));
        m17668e(MaterialResources.m17558a(this.f24093J, a, C4209R.styleable.Chip_closeIconTint));
        m17670e(a.getDimension(C4209R.styleable.Chip_closeIconSize, 0.0f));
        m17657f(a.getBoolean(C4209R.styleable.Chip_android_checkable, false));
        m17652g(a.getBoolean(C4209R.styleable.Chip_checkedIconVisible, false));
        if (!(attributeSet == null || attributeSet.getAttributeValue(f24083c, "checkedIconEnabled") == null || attributeSet.getAttributeValue(f24083c, "checkedIconVisible") != null)) {
            m17652g(a.getBoolean(C4209R.styleable.Chip_checkedIconEnabled, false));
        }
        m17682c(MaterialResources.m17556b(this.f24093J, a, C4209R.styleable.Chip_checkedIcon));
        m17709a(MotionSpec.m18096a(this.f24093J, a, C4209R.styleable.Chip_showMotionSpec));
        m17692b(MotionSpec.m18096a(this.f24093J, a, C4209R.styleable.Chip_hideMotionSpec));
        m17662f(a.getDimension(C4209R.styleable.Chip_chipStartPadding, 0.0f));
        m17655g(a.getDimension(C4209R.styleable.Chip_iconStartPadding, 0.0f));
        m17650h(a.getDimension(C4209R.styleable.Chip_iconEndPadding, 0.0f));
        m17645i(a.getDimension(C4209R.styleable.Chip_textStartPadding, 0.0f));
        m17641j(a.getDimension(C4209R.styleable.Chip_textEndPadding, 0.0f));
        m17638k(a.getDimension(C4209R.styleable.Chip_closeIconStartPadding, 0.0f));
        m17635l(a.getDimension(C4209R.styleable.Chip_closeIconEndPadding, 0.0f));
        m17632m(a.getDimension(C4209R.styleable.Chip_chipEndPadding, 0.0f));
        m17740G(a.getDimensionPixelSize(C4209R.styleable.Chip_android_maxWidth, Integer.MAX_VALUE));
        a.recycle();
    }

    /* renamed from: a */
    public void m17704a(boolean z) {
        if (this.f24112ac != z) {
            this.f24112ac = z;
            m17723X();
            onStateChange(getState());
        }
    }

    /* renamed from: a */
    public boolean m17722a() {
        return this.f24112ac;
    }

    /* renamed from: a */
    public void m17708a(@Nullable AbstractC4261a aVar) {
        this.f24114ae = new WeakReference<>(aVar);
    }

    /* renamed from: b */
    protected void m17700b() {
        AbstractC4261a aVar = this.f24114ae.get();
        if (aVar != null) {
            aVar.mo17604a();
        }
    }

    /* renamed from: a */
    public void m17713a(RectF rectF) {
        m17674d(getBounds(), rectF);
    }

    /* renamed from: b */
    public void m17694b(RectF rectF) {
        m17666e(getBounds(), rectF);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return Math.min(Math.round(this.f24085B + m17688c() + this.f24088E + m17727T() + this.f24089F + m17726U() + this.f24092I), this.f24119aj);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) this.f24121e;
    }

    /* renamed from: P */
    private boolean m17731P() {
        return this.f24130n && this.f24131o != null;
    }

    /* renamed from: Q */
    private boolean m17730Q() {
        return this.f24140x && this.f24141y != null && this.f24104U;
    }

    /* renamed from: R */
    private boolean m17729R() {
        return this.f24134r && this.f24135s != null;
    }

    /* renamed from: S */
    private boolean m17728S() {
        return this.f24140x && this.f24141y != null && this.f24139w;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public float m17688c() {
        if (m17731P() || m17730Q()) {
            return this.f24086C + this.f24133q + this.f24087D;
        }
        return 0.0f;
    }

    /* renamed from: T */
    private float m17727T() {
        if (!this.f24115af) {
            return this.f24116ag;
        }
        this.f24116ag = m17681c(this.f24127k);
        this.f24115af = false;
        return this.f24116ag;
    }

    /* renamed from: c */
    private float m17681c(@Nullable CharSequence charSequence) {
        if (charSequence == null) {
            return 0.0f;
        }
        return this.f24094K.measureText(charSequence, 0, charSequence.length());
    }

    /* renamed from: U */
    private float m17726U() {
        if (m17729R()) {
            return this.f24090G + this.f24137u + this.f24091H;
        }
        return 0.0f;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        Rect bounds = getBounds();
        if (!bounds.isEmpty() && getAlpha() != 0) {
            int i = 0;
            if (this.f24106W < 255) {
                i = CanvasCompat.m17967a(canvas, bounds.left, bounds.top, bounds.right, bounds.bottom, this.f24106W);
            }
            m17716a(canvas, bounds);
            m17696b(canvas, bounds);
            m17684c(canvas, bounds);
            m17675d(canvas, bounds);
            m17667e(canvas, bounds);
            if (this.f24118ai) {
                m17659f(canvas, bounds);
            }
            m17653g(canvas, bounds);
            m17648h(canvas, bounds);
            if (this.f24106W < 255) {
                canvas.restoreToCount(i);
            }
        }
    }

    /* renamed from: a */
    private void m17716a(@NonNull Canvas canvas, Rect rect) {
        this.f24095L.setColor(this.f24100Q);
        this.f24095L.setStyle(Paint.Style.FILL);
        this.f24095L.setColorFilter(m17724W());
        this.f24098O.set(rect);
        RectF rectF = this.f24098O;
        float f = this.f24122f;
        canvas.drawRoundRect(rectF, f, f, this.f24095L);
    }

    /* renamed from: b */
    private void m17696b(@NonNull Canvas canvas, Rect rect) {
        if (this.f24124h > 0.0f) {
            this.f24095L.setColor(this.f24101R);
            this.f24095L.setStyle(Paint.Style.STROKE);
            this.f24095L.setColorFilter(m17724W());
            this.f24098O.set(rect.left + (this.f24124h / 2.0f), rect.top + (this.f24124h / 2.0f), rect.right - (this.f24124h / 2.0f), rect.bottom - (this.f24124h / 2.0f));
            float f = this.f24122f - (this.f24124h / 2.0f);
            canvas.drawRoundRect(this.f24098O, f, f, this.f24095L);
        }
    }

    /* renamed from: c */
    private void m17684c(@NonNull Canvas canvas, Rect rect) {
        this.f24095L.setColor(this.f24102S);
        this.f24095L.setStyle(Paint.Style.FILL);
        this.f24098O.set(rect);
        RectF rectF = this.f24098O;
        float f = this.f24122f;
        canvas.drawRoundRect(rectF, f, f, this.f24095L);
    }

    /* renamed from: d */
    private void m17675d(@NonNull Canvas canvas, Rect rect) {
        if (m17731P()) {
            m17714a(rect, this.f24098O);
            float f = this.f24098O.left;
            float f2 = this.f24098O.top;
            canvas.translate(f, f2);
            this.f24131o.setBounds(0, 0, (int) this.f24098O.width(), (int) this.f24098O.height());
            this.f24131o.draw(canvas);
            canvas.translate(-f, -f2);
        }
    }

    /* renamed from: e */
    private void m17667e(@NonNull Canvas canvas, Rect rect) {
        if (m17730Q()) {
            m17714a(rect, this.f24098O);
            float f = this.f24098O.left;
            float f2 = this.f24098O.top;
            canvas.translate(f, f2);
            this.f24141y.setBounds(0, 0, (int) this.f24098O.width(), (int) this.f24098O.height());
            this.f24141y.draw(canvas);
            canvas.translate(-f, -f2);
        }
    }

    /* renamed from: f */
    private void m17659f(@NonNull Canvas canvas, Rect rect) {
        if (this.f24127k != null) {
            Paint.Align a = m17715a(rect, this.f24099P);
            m17695b(rect, this.f24098O);
            if (this.f24128l != null) {
                this.f24094K.drawableState = getState();
                this.f24128l.m17547b(this.f24093J, this.f24094K, this.f24129m);
            }
            this.f24094K.setTextAlign(a);
            int i = 0;
            boolean z = Math.round(m17727T()) > Math.round(this.f24098O.width());
            if (z) {
                i = canvas.save();
                canvas.clipRect(this.f24098O);
            }
            CharSequence charSequence = this.f24127k;
            CharSequence ellipsize = (!z || this.f24117ah == null) ? charSequence : TextUtils.ellipsize(charSequence, this.f24094K, this.f24098O.width(), this.f24117ah);
            canvas.drawText(ellipsize, 0, ellipsize.length(), this.f24099P.x, this.f24099P.y, this.f24094K);
            if (z) {
                canvas.restoreToCount(i);
            }
        }
    }

    /* renamed from: g */
    private void m17653g(@NonNull Canvas canvas, Rect rect) {
        if (m17729R()) {
            m17683c(rect, this.f24098O);
            float f = this.f24098O.left;
            float f2 = this.f24098O.top;
            canvas.translate(f, f2);
            this.f24135s.setBounds(0, 0, (int) this.f24098O.width(), (int) this.f24098O.height());
            this.f24135s.draw(canvas);
            canvas.translate(-f, -f2);
        }
    }

    /* renamed from: h */
    private void m17648h(@NonNull Canvas canvas, Rect rect) {
        Paint paint = this.f24096M;
        if (paint != null) {
            paint.setColor(ColorUtils.m39529c(ViewCompat.f5179s, C7427n.f36217c));
            canvas.drawRect(rect, this.f24096M);
            if (m17731P() || m17730Q()) {
                m17714a(rect, this.f24098O);
                canvas.drawRect(this.f24098O, this.f24096M);
            }
            if (this.f24127k != null) {
                canvas.drawLine(rect.left, rect.exactCenterY(), rect.right, rect.exactCenterY(), this.f24096M);
            }
            if (m17729R()) {
                m17683c(rect, this.f24098O);
                canvas.drawRect(this.f24098O, this.f24096M);
            }
            this.f24096M.setColor(ColorUtils.m39529c(SupportMenu.f4723f, C7427n.f36217c));
            m17674d(rect, this.f24098O);
            canvas.drawRect(this.f24098O, this.f24096M);
            this.f24096M.setColor(ColorUtils.m39529c(-16711936, C7427n.f36217c));
            m17666e(rect, this.f24098O);
            canvas.drawRect(this.f24098O, this.f24096M);
        }
    }

    /* renamed from: a */
    private void m17714a(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (m17731P() || m17730Q()) {
            float f = this.f24085B + this.f24086C;
            if (DrawableCompat.m39474i(this) == 0) {
                rectF.left = rect.left + f;
                rectF.right = rectF.left + this.f24133q;
            } else {
                rectF.right = rect.right - f;
                rectF.left = rectF.right - this.f24133q;
            }
            rectF.top = rect.exactCenterY() - (this.f24133q / 2.0f);
            rectF.bottom = rectF.top + this.f24133q;
        }
    }

    /* renamed from: a */
    Paint.Align m17715a(Rect rect, PointF pointF) {
        pointF.set(0.0f, 0.0f);
        Paint.Align align = Paint.Align.LEFT;
        if (this.f24127k != null) {
            float c = this.f24085B + m17688c() + this.f24088E;
            if (DrawableCompat.m39474i(this) == 0) {
                pointF.x = rect.left + c;
                align = Paint.Align.LEFT;
            } else {
                pointF.x = rect.right - c;
                align = Paint.Align.RIGHT;
            }
            pointF.y = rect.centerY() - m17725V();
        }
        return align;
    }

    /* renamed from: V */
    private float m17725V() {
        this.f24094K.getFontMetrics(this.f24097N);
        return (this.f24097N.descent + this.f24097N.ascent) / 2.0f;
    }

    /* renamed from: b */
    private void m17695b(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (this.f24127k != null) {
            float c = this.f24085B + m17688c() + this.f24088E;
            float U = this.f24092I + m17726U() + this.f24089F;
            if (DrawableCompat.m39474i(this) == 0) {
                rectF.left = rect.left + c;
                rectF.right = rect.right - U;
            } else {
                rectF.left = rect.left + U;
                rectF.right = rect.right - c;
            }
            rectF.top = rect.top;
            rectF.bottom = rect.bottom;
        }
    }

    /* renamed from: c */
    private void m17683c(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (m17729R()) {
            float f = this.f24092I + this.f24091H;
            if (DrawableCompat.m39474i(this) == 0) {
                rectF.right = rect.right - f;
                rectF.left = rectF.right - this.f24137u;
            } else {
                rectF.left = rect.left + f;
                rectF.right = rectF.left + this.f24137u;
            }
            rectF.top = rect.exactCenterY() - (this.f24137u / 2.0f);
            rectF.bottom = rectF.top + this.f24137u;
        }
    }

    /* renamed from: d */
    private void m17674d(Rect rect, RectF rectF) {
        rectF.set(rect);
        if (m17729R()) {
            float f = this.f24092I + this.f24091H + this.f24137u + this.f24090G + this.f24089F;
            if (DrawableCompat.m39474i(this) == 0) {
                rectF.right = rect.right - f;
            } else {
                rectF.left = rect.left + f;
            }
        }
    }

    /* renamed from: e */
    private void m17666e(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (m17729R()) {
            float f = this.f24092I + this.f24091H + this.f24137u + this.f24090G + this.f24089F;
            if (DrawableCompat.m39474i(this) == 0) {
                rectF.right = rect.right;
                rectF.left = rectF.right - f;
            } else {
                rectF.left = rect.left;
                rectF.right = rect.left + f;
            }
            rectF.top = rect.top;
            rectF.bottom = rect.bottom;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return m17660f(this.f24120d) || m17660f(this.f24123g) || (this.f24112ac && m17660f(this.f24113ad)) || m17691b(this.f24128l) || m17728S() || m17673d(this.f24131o) || m17673d(this.f24141y) || m17660f(this.f24109Z);
    }

    /* renamed from: d */
    public boolean m17679d() {
        return m17673d(this.f24135s);
    }

    /* renamed from: a */
    public boolean m17703a(@NonNull int[] iArr) {
        if (Arrays.equals(this.f24111ab, iArr)) {
            return false;
        }
        this.f24111ab = iArr;
        if (m17729R()) {
            return m17701a(getState(), iArr);
        }
        return false;
    }

    @NonNull
    /* renamed from: e */
    public int[] m17671e() {
        return this.f24111ab;
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        return m17701a(iArr, m17671e());
    }

    /* renamed from: a */
    private boolean m17701a(int[] iArr, int[] iArr2) {
        boolean z;
        boolean onStateChange = super.onStateChange(iArr);
        ColorStateList colorStateList = this.f24120d;
        int i = 0;
        int colorForState = colorStateList != null ? colorStateList.getColorForState(iArr, this.f24100Q) : 0;
        if (this.f24100Q != colorForState) {
            this.f24100Q = colorForState;
            onStateChange = true;
        }
        ColorStateList colorStateList2 = this.f24123g;
        int colorForState2 = colorStateList2 != null ? colorStateList2.getColorForState(iArr, this.f24101R) : 0;
        if (this.f24101R != colorForState2) {
            this.f24101R = colorForState2;
            onStateChange = true;
        }
        ColorStateList colorStateList3 = this.f24113ad;
        int colorForState3 = colorStateList3 != null ? colorStateList3.getColorForState(iArr, this.f24102S) : 0;
        if (this.f24102S != colorForState3) {
            this.f24102S = colorForState3;
            if (this.f24112ac) {
                onStateChange = true;
            }
        }
        TextAppearance bVar = this.f24128l;
        int colorForState4 = (bVar == null || bVar.f24183b == null) ? 0 : this.f24128l.f24183b.getColorForState(iArr, this.f24103T);
        if (this.f24103T != colorForState4) {
            this.f24103T = colorForState4;
            onStateChange = true;
        }
        boolean z2 = m17702a(getState(), 16842912) && this.f24139w;
        if (this.f24104U == z2 || this.f24141y == null) {
            z = false;
        } else {
            float c = m17688c();
            this.f24104U = z2;
            if (c != m17688c()) {
                onStateChange = true;
                z = true;
            } else {
                onStateChange = true;
                z = false;
            }
        }
        ColorStateList colorStateList4 = this.f24109Z;
        if (colorStateList4 != null) {
            i = colorStateList4.getColorForState(iArr, this.f24105V);
        }
        if (this.f24105V != i) {
            this.f24105V = i;
            this.f24108Y = C4252a.m17804a(this, this.f24109Z, this.f24110aa);
            onStateChange = true;
        }
        if (m17673d(this.f24131o)) {
            onStateChange |= this.f24131o.setState(iArr);
        }
        if (m17673d(this.f24141y)) {
            onStateChange |= this.f24141y.setState(iArr);
        }
        if (m17673d(this.f24135s)) {
            onStateChange |= this.f24135s.setState(iArr2);
        }
        if (onStateChange) {
            invalidateSelf();
        }
        if (z) {
            m17700b();
        }
        return onStateChange;
    }

    /* renamed from: f */
    private static boolean m17660f(@Nullable ColorStateList colorStateList) {
        return colorStateList != null && colorStateList.isStateful();
    }

    /* renamed from: d */
    private static boolean m17673d(@Nullable Drawable drawable) {
        return drawable != null && drawable.isStateful();
    }

    /* renamed from: b */
    private static boolean m17691b(@Nullable TextAppearance bVar) {
        return (bVar == null || bVar.f24183b == null || !bVar.f24183b.isStateful()) ? false : true;
    }

    @Override // android.graphics.drawable.Drawable
    @TargetApi(23)
    public boolean onLayoutDirectionChanged(int i) {
        boolean onLayoutDirectionChanged = super.onLayoutDirectionChanged(i);
        if (m17731P()) {
            onLayoutDirectionChanged |= this.f24131o.setLayoutDirection(i);
        }
        if (m17730Q()) {
            onLayoutDirectionChanged |= this.f24141y.setLayoutDirection(i);
        }
        if (m17729R()) {
            onLayoutDirectionChanged |= this.f24135s.setLayoutDirection(i);
        }
        if (!onLayoutDirectionChanged) {
            return true;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i) {
        boolean onLevelChange = super.onLevelChange(i);
        if (m17731P()) {
            onLevelChange |= this.f24131o.setLevel(i);
        }
        if (m17730Q()) {
            onLevelChange |= this.f24141y.setLevel(i);
        }
        if (m17729R()) {
            onLevelChange |= this.f24135s.setLevel(i);
        }
        if (onLevelChange) {
            invalidateSelf();
        }
        return onLevelChange;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        if (m17731P()) {
            visible |= this.f24131o.setVisible(z, z2);
        }
        if (m17730Q()) {
            visible |= this.f24141y.setVisible(z, z2);
        }
        if (m17729R()) {
            visible |= this.f24135s.setVisible(z, z2);
        }
        if (visible) {
            invalidateSelf();
        }
        return visible;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (this.f24106W != i) {
            this.f24106W = i;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f24106W;
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@Nullable ColorFilter colorFilter) {
        if (this.f24107X != colorFilter) {
            this.f24107X = colorFilter;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    @Nullable
    public ColorFilter getColorFilter() {
        return this.f24107X;
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public void setTintList(@Nullable ColorStateList colorStateList) {
        if (this.f24109Z != colorStateList) {
            this.f24109Z = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public void setTintMode(@NonNull PorterDuff.Mode mode) {
        if (this.f24110aa != mode) {
            this.f24110aa = mode;
            this.f24108Y = C4252a.m17804a(this, this.f24109Z, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    @TargetApi(21)
    public void getOutline(@NonNull Outline outline) {
        Rect bounds = getBounds();
        if (!bounds.isEmpty()) {
            outline.setRoundRect(bounds, this.f24122f);
        } else {
            outline.setRoundRect(0, 0, getIntrinsicWidth(), getIntrinsicHeight(), this.f24122f);
        }
        outline.setAlpha(getAlpha() / 255.0f);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(@NonNull Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable, long j) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j);
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }

    /* renamed from: e */
    private void m17665e(@Nullable Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    /* renamed from: f */
    private void m17658f(@Nullable Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(this);
            DrawableCompat.m39481b(drawable, DrawableCompat.m39474i(this));
            drawable.setLevel(getLevel());
            drawable.setVisible(isVisible(), false);
            if (drawable == this.f24135s) {
                if (drawable.isStateful()) {
                    drawable.setState(m17671e());
                }
                DrawableCompat.m39487a(drawable, this.f24136t);
            } else if (drawable.isStateful()) {
                drawable.setState(getState());
            }
        }
    }

    @Nullable
    /* renamed from: W */
    private ColorFilter m17724W() {
        ColorFilter colorFilter = this.f24107X;
        return colorFilter != null ? colorFilter : this.f24108Y;
    }

    /* renamed from: X */
    private void m17723X() {
        this.f24113ad = this.f24112ac ? RippleUtils.m17448a(this.f24125i) : null;
    }

    /* renamed from: a */
    private static boolean m17702a(@Nullable int[] iArr, @AttrRes int i) {
        if (iArr == null) {
            return false;
        }
        for (int i2 : iArr) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    @Nullable
    /* renamed from: f */
    public ColorStateList m17663f() {
        return this.f24120d;
    }

    /* renamed from: a */
    public void m17720a(@ColorRes int i) {
        m17717a(AppCompatResources.m43836a(this.f24093J, i));
    }

    /* renamed from: a */
    public void m17717a(@Nullable ColorStateList colorStateList) {
        if (this.f24120d != colorStateList) {
            this.f24120d = colorStateList;
            onStateChange(getState());
        }
    }

    /* renamed from: g */
    public float m17656g() {
        return this.f24121e;
    }

    /* renamed from: b */
    public void m17698b(@DimenRes int i) {
        m17721a(this.f24093J.getResources().getDimension(i));
    }

    /* renamed from: a */
    public void m17721a(float f) {
        if (this.f24121e != f) {
            this.f24121e = f;
            invalidateSelf();
            m17700b();
        }
    }

    /* renamed from: h */
    public float m17651h() {
        return this.f24122f;
    }

    /* renamed from: c */
    public void m17686c(@DimenRes int i) {
        m17699b(this.f24093J.getResources().getDimension(i));
    }

    /* renamed from: b */
    public void m17699b(float f) {
        if (this.f24122f != f) {
            this.f24122f = f;
            invalidateSelf();
        }
    }

    @Nullable
    /* renamed from: i */
    public ColorStateList m17646i() {
        return this.f24123g;
    }

    /* renamed from: d */
    public void m17677d(@ColorRes int i) {
        m17697b(AppCompatResources.m43836a(this.f24093J, i));
    }

    /* renamed from: b */
    public void m17697b(@Nullable ColorStateList colorStateList) {
        if (this.f24123g != colorStateList) {
            this.f24123g = colorStateList;
            onStateChange(getState());
        }
    }

    /* renamed from: j */
    public float m17642j() {
        return this.f24124h;
    }

    /* renamed from: e */
    public void m17669e(@DimenRes int i) {
        m17687c(this.f24093J.getResources().getDimension(i));
    }

    /* renamed from: c */
    public void m17687c(float f) {
        if (this.f24124h != f) {
            this.f24124h = f;
            this.f24095L.setStrokeWidth(f);
            invalidateSelf();
        }
    }

    @Nullable
    /* renamed from: k */
    public ColorStateList m17639k() {
        return this.f24125i;
    }

    /* renamed from: f */
    public void m17661f(@ColorRes int i) {
        m17685c(AppCompatResources.m43836a(this.f24093J, i));
    }

    /* renamed from: c */
    public void m17685c(@Nullable ColorStateList colorStateList) {
        if (this.f24125i != colorStateList) {
            this.f24125i = colorStateList;
            m17723X();
            onStateChange(getState());
        }
    }

    @NonNull
    /* renamed from: l */
    public CharSequence m17636l() {
        return this.f24126j;
    }

    /* renamed from: g */
    public void m17654g(@StringRes int i) {
        m17705a(this.f24093J.getResources().getString(i));
    }

    /* renamed from: a */
    public void m17705a(@Nullable CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = "";
        }
        if (this.f24126j != charSequence) {
            this.f24126j = charSequence;
            this.f24127k = BidiFormatter.m39211a().m39199b(charSequence);
            this.f24115af = true;
            invalidateSelf();
            m17700b();
        }
    }

    @Nullable
    /* renamed from: m */
    public TextAppearance m17633m() {
        return this.f24128l;
    }

    /* renamed from: h */
    public void m17649h(@StyleRes int i) {
        m17706a(new TextAppearance(this.f24093J, i));
    }

    /* renamed from: a */
    public void m17706a(@Nullable TextAppearance bVar) {
        if (this.f24128l != bVar) {
            this.f24128l = bVar;
            if (bVar != null) {
                bVar.m17546c(this.f24093J, this.f24094K, this.f24129m);
                this.f24115af = true;
            }
            onStateChange(getState());
            m17700b();
        }
    }

    /* renamed from: n */
    public TextUtils.TruncateAt m17630n() {
        return this.f24117ah;
    }

    /* renamed from: a */
    public void m17711a(@Nullable TextUtils.TruncateAt truncateAt) {
        this.f24117ah = truncateAt;
    }

    /* renamed from: o */
    public boolean m17628o() {
        return this.f24130n;
    }

    @Deprecated
    /* renamed from: p */
    public boolean m17626p() {
        return m17628o();
    }

    /* renamed from: i */
    public void m17644i(@BoolRes int i) {
        m17689b(this.f24093J.getResources().getBoolean(i));
    }

    /* renamed from: b */
    public void m17689b(boolean z) {
        if (this.f24130n != z) {
            boolean P = m17731P();
            this.f24130n = z;
            boolean P2 = m17731P();
            if (P != P2) {
                if (P2) {
                    m17658f(this.f24131o);
                } else {
                    m17665e(this.f24131o);
                }
                invalidateSelf();
                m17700b();
            }
        }
    }

    @Deprecated
    /* renamed from: j */
    public void m17640j(@BoolRes int i) {
        m17644i(i);
    }

    @Deprecated
    /* renamed from: c */
    public void m17680c(boolean z) {
        m17689b(z);
    }

    @Nullable
    /* renamed from: q */
    public Drawable m17624q() {
        Drawable drawable = this.f24131o;
        if (drawable != null) {
            return DrawableCompat.m39475h(drawable);
        }
        return null;
    }

    /* renamed from: k */
    public void m17637k(@DrawableRes int i) {
        m17712a(AppCompatResources.m43834b(this.f24093J, i));
    }

    /* renamed from: a */
    public void m17712a(@Nullable Drawable drawable) {
        Drawable q = m17624q();
        if (q != drawable) {
            float c = m17688c();
            this.f24131o = drawable != null ? DrawableCompat.m39476g(drawable).mutate() : null;
            float c2 = m17688c();
            m17665e(q);
            if (m17731P()) {
                m17658f(this.f24131o);
            }
            invalidateSelf();
            if (c != c2) {
                m17700b();
            }
        }
    }

    @Nullable
    /* renamed from: r */
    public ColorStateList m17622r() {
        return this.f24132p;
    }

    /* renamed from: l */
    public void m17634l(@ColorRes int i) {
        m17676d(AppCompatResources.m43836a(this.f24093J, i));
    }

    /* renamed from: d */
    public void m17676d(@Nullable ColorStateList colorStateList) {
        if (this.f24132p != colorStateList) {
            this.f24132p = colorStateList;
            if (m17731P()) {
                DrawableCompat.m39487a(this.f24131o, colorStateList);
            }
            onStateChange(getState());
        }
    }

    /* renamed from: s */
    public float m17620s() {
        return this.f24133q;
    }

    /* renamed from: m */
    public void m17631m(@DimenRes int i) {
        m17678d(this.f24093J.getResources().getDimension(i));
    }

    /* renamed from: d */
    public void m17678d(float f) {
        if (this.f24133q != f) {
            float c = m17688c();
            this.f24133q = f;
            float c2 = m17688c();
            invalidateSelf();
            if (c != c2) {
                m17700b();
            }
        }
    }

    /* renamed from: t */
    public boolean m17618t() {
        return this.f24134r;
    }

    @Deprecated
    /* renamed from: u */
    public boolean m17616u() {
        return m17618t();
    }

    /* renamed from: n */
    public void m17629n(@BoolRes int i) {
        m17672d(this.f24093J.getResources().getBoolean(i));
    }

    /* renamed from: d */
    public void m17672d(boolean z) {
        if (this.f24134r != z) {
            boolean R = m17729R();
            this.f24134r = z;
            boolean R2 = m17729R();
            if (R != R2) {
                if (R2) {
                    m17658f(this.f24135s);
                } else {
                    m17665e(this.f24135s);
                }
                invalidateSelf();
                m17700b();
            }
        }
    }

    @Deprecated
    /* renamed from: o */
    public void m17627o(@BoolRes int i) {
        m17629n(i);
    }

    @Deprecated
    /* renamed from: e */
    public void m17664e(boolean z) {
        m17672d(z);
    }

    @Nullable
    /* renamed from: v */
    public Drawable m17614v() {
        Drawable drawable = this.f24135s;
        if (drawable != null) {
            return DrawableCompat.m39475h(drawable);
        }
        return null;
    }

    /* renamed from: p */
    public void m17625p(@DrawableRes int i) {
        m17693b(AppCompatResources.m43834b(this.f24093J, i));
    }

    /* renamed from: b */
    public void m17693b(@Nullable Drawable drawable) {
        Drawable v = m17614v();
        if (v != drawable) {
            float U = m17726U();
            this.f24135s = drawable != null ? DrawableCompat.m39476g(drawable).mutate() : null;
            float U2 = m17726U();
            m17665e(v);
            if (m17729R()) {
                m17658f(this.f24135s);
            }
            invalidateSelf();
            if (U != U2) {
                m17700b();
            }
        }
    }

    @Nullable
    /* renamed from: w */
    public ColorStateList m17612w() {
        return this.f24136t;
    }

    /* renamed from: q */
    public void m17623q(@ColorRes int i) {
        m17668e(AppCompatResources.m43836a(this.f24093J, i));
    }

    /* renamed from: e */
    public void m17668e(@Nullable ColorStateList colorStateList) {
        if (this.f24136t != colorStateList) {
            this.f24136t = colorStateList;
            if (m17729R()) {
                DrawableCompat.m39487a(this.f24135s, colorStateList);
            }
            onStateChange(getState());
        }
    }

    /* renamed from: x */
    public float m17610x() {
        return this.f24137u;
    }

    /* renamed from: r */
    public void m17621r(@DimenRes int i) {
        m17670e(this.f24093J.getResources().getDimension(i));
    }

    /* renamed from: e */
    public void m17670e(float f) {
        if (this.f24137u != f) {
            this.f24137u = f;
            invalidateSelf();
            if (m17729R()) {
                m17700b();
            }
        }
    }

    /* renamed from: b */
    public void m17690b(@Nullable CharSequence charSequence) {
        if (this.f24138v != charSequence) {
            this.f24138v = BidiFormatter.m39211a().m39199b(charSequence);
            invalidateSelf();
        }
    }

    @Nullable
    /* renamed from: y */
    public CharSequence m17608y() {
        return this.f24138v;
    }

    /* renamed from: z */
    public boolean m17606z() {
        return this.f24139w;
    }

    /* renamed from: s */
    public void m17619s(@BoolRes int i) {
        m17657f(this.f24093J.getResources().getBoolean(i));
    }

    /* renamed from: f */
    public void m17657f(boolean z) {
        if (this.f24139w != z) {
            this.f24139w = z;
            float c = m17688c();
            if (!z && this.f24104U) {
                this.f24104U = false;
            }
            float c2 = m17688c();
            invalidateSelf();
            if (c != c2) {
                m17700b();
            }
        }
    }

    /* renamed from: A */
    public boolean m17753A() {
        return this.f24140x;
    }

    @Deprecated
    /* renamed from: B */
    public boolean m17751B() {
        return m17753A();
    }

    /* renamed from: t */
    public void m17617t(@BoolRes int i) {
        m17652g(this.f24093J.getResources().getBoolean(i));
    }

    /* renamed from: g */
    public void m17652g(boolean z) {
        if (this.f24140x != z) {
            boolean Q = m17730Q();
            this.f24140x = z;
            boolean Q2 = m17730Q();
            if (Q != Q2) {
                if (Q2) {
                    m17658f(this.f24141y);
                } else {
                    m17665e(this.f24141y);
                }
                invalidateSelf();
                m17700b();
            }
        }
    }

    @Deprecated
    /* renamed from: u */
    public void m17615u(@BoolRes int i) {
        m17652g(this.f24093J.getResources().getBoolean(i));
    }

    @Deprecated
    /* renamed from: h */
    public void m17647h(boolean z) {
        m17652g(z);
    }

    @Nullable
    /* renamed from: C */
    public Drawable m17749C() {
        return this.f24141y;
    }

    /* renamed from: v */
    public void m17613v(@DrawableRes int i) {
        m17682c(AppCompatResources.m43834b(this.f24093J, i));
    }

    /* renamed from: c */
    public void m17682c(@Nullable Drawable drawable) {
        if (this.f24141y != drawable) {
            float c = m17688c();
            this.f24141y = drawable;
            float c2 = m17688c();
            m17665e(this.f24141y);
            m17658f(this.f24141y);
            invalidateSelf();
            if (c != c2) {
                m17700b();
            }
        }
    }

    @Nullable
    /* renamed from: D */
    public MotionSpec m17747D() {
        return this.f24142z;
    }

    /* renamed from: w */
    public void m17611w(@AnimatorRes int i) {
        m17709a(MotionSpec.m18097a(this.f24093J, i));
    }

    /* renamed from: a */
    public void m17709a(@Nullable MotionSpec hVar) {
        this.f24142z = hVar;
    }

    @Nullable
    /* renamed from: E */
    public MotionSpec m17745E() {
        return this.f24084A;
    }

    /* renamed from: x */
    public void m17609x(@AnimatorRes int i) {
        m17692b(MotionSpec.m18097a(this.f24093J, i));
    }

    /* renamed from: b */
    public void m17692b(@Nullable MotionSpec hVar) {
        this.f24084A = hVar;
    }

    /* renamed from: F */
    public float m17743F() {
        return this.f24085B;
    }

    /* renamed from: y */
    public void m17607y(@DimenRes int i) {
        m17662f(this.f24093J.getResources().getDimension(i));
    }

    /* renamed from: f */
    public void m17662f(float f) {
        if (this.f24085B != f) {
            this.f24085B = f;
            invalidateSelf();
            m17700b();
        }
    }

    /* renamed from: G */
    public float m17741G() {
        return this.f24086C;
    }

    /* renamed from: z */
    public void m17605z(@DimenRes int i) {
        m17655g(this.f24093J.getResources().getDimension(i));
    }

    /* renamed from: g */
    public void m17655g(float f) {
        if (this.f24086C != f) {
            float c = m17688c();
            this.f24086C = f;
            float c2 = m17688c();
            invalidateSelf();
            if (c != c2) {
                m17700b();
            }
        }
    }

    /* renamed from: H */
    public float m17739H() {
        return this.f24087D;
    }

    /* renamed from: A */
    public void m17752A(@DimenRes int i) {
        m17650h(this.f24093J.getResources().getDimension(i));
    }

    /* renamed from: h */
    public void m17650h(float f) {
        if (this.f24087D != f) {
            float c = m17688c();
            this.f24087D = f;
            float c2 = m17688c();
            invalidateSelf();
            if (c != c2) {
                m17700b();
            }
        }
    }

    /* renamed from: I */
    public float m17738I() {
        return this.f24088E;
    }

    /* renamed from: B */
    public void m17750B(@DimenRes int i) {
        m17645i(this.f24093J.getResources().getDimension(i));
    }

    /* renamed from: i */
    public void m17645i(float f) {
        if (this.f24088E != f) {
            this.f24088E = f;
            invalidateSelf();
            m17700b();
        }
    }

    /* renamed from: J */
    public float m17737J() {
        return this.f24089F;
    }

    /* renamed from: C */
    public void m17748C(@DimenRes int i) {
        m17641j(this.f24093J.getResources().getDimension(i));
    }

    /* renamed from: j */
    public void m17641j(float f) {
        if (this.f24089F != f) {
            this.f24089F = f;
            invalidateSelf();
            m17700b();
        }
    }

    /* renamed from: K */
    public float m17736K() {
        return this.f24090G;
    }

    /* renamed from: D */
    public void m17746D(@DimenRes int i) {
        m17638k(this.f24093J.getResources().getDimension(i));
    }

    /* renamed from: k */
    public void m17638k(float f) {
        if (this.f24090G != f) {
            this.f24090G = f;
            invalidateSelf();
            if (m17729R()) {
                m17700b();
            }
        }
    }

    /* renamed from: L */
    public float m17735L() {
        return this.f24091H;
    }

    /* renamed from: E */
    public void m17744E(@DimenRes int i) {
        m17635l(this.f24093J.getResources().getDimension(i));
    }

    /* renamed from: l */
    public void m17635l(float f) {
        if (this.f24091H != f) {
            this.f24091H = f;
            invalidateSelf();
            if (m17729R()) {
                m17700b();
            }
        }
    }

    /* renamed from: M */
    public float m17734M() {
        return this.f24092I;
    }

    /* renamed from: F */
    public void m17742F(@DimenRes int i) {
        m17632m(this.f24093J.getResources().getDimension(i));
    }

    /* renamed from: m */
    public void m17632m(float f) {
        if (this.f24092I != f) {
            this.f24092I = f;
            invalidateSelf();
            m17700b();
        }
    }

    @AbstractC0059Px
    /* renamed from: N */
    public int m17733N() {
        return this.f24119aj;
    }

    /* renamed from: G */
    public void m17740G(@AbstractC0059Px int i) {
        this.f24119aj = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: O */
    public boolean m17732O() {
        return this.f24118ai;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public void m17643i(boolean z) {
        this.f24118ai = z;
    }
}

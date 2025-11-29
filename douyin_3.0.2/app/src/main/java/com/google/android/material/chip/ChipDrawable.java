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
import androidx.core.p023d.p024a.SupportMenu;
import androidx.core.text.BidiFormatter;
import androidx.core.view.ViewCompat;
import com.google.android.material.C3846R;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.p202a.MotionSpec;
import com.google.android.material.p203b.CanvasCompat;
import com.google.android.material.p204c.C3889a;
import com.google.android.material.p207f.MaterialResources;
import com.google.android.material.p207f.TextAppearance;
import com.google.android.material.p208g.RippleUtils;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import kotlinx.coroutines.scheduling.C6359n;
import org.xmlpull.v1.XmlPullParserException;

/* renamed from: com.google.android.material.chip.a */
/* loaded from: classes.dex */
public class ChipDrawable extends Drawable implements Drawable.Callback, TintAwareDrawable {

    /* renamed from: a */
    private static final boolean f22055a = false;

    /* renamed from: b */
    private static final int[] f22056b = {16842910};

    /* renamed from: c */
    private static final String f22057c = "http://schemas.android.com/apk/res-auto";
    @Nullable

    /* renamed from: A */
    private MotionSpec f22058A;

    /* renamed from: B */
    private float f22059B;

    /* renamed from: C */
    private float f22060C;

    /* renamed from: D */
    private float f22061D;

    /* renamed from: E */
    private float f22062E;

    /* renamed from: F */
    private float f22063F;

    /* renamed from: G */
    private float f22064G;

    /* renamed from: H */
    private float f22065H;

    /* renamed from: I */
    private float f22066I;

    /* renamed from: J */
    private final Context f22067J;
    @ColorInt

    /* renamed from: Q */
    private int f22074Q;
    @ColorInt

    /* renamed from: R */
    private int f22075R;
    @ColorInt

    /* renamed from: S */
    private int f22076S;
    @ColorInt

    /* renamed from: T */
    private int f22077T;

    /* renamed from: U */
    private boolean f22078U;
    @ColorInt

    /* renamed from: V */
    private int f22079V;
    @Nullable

    /* renamed from: X */
    private ColorFilter f22081X;
    @Nullable

    /* renamed from: Y */
    private PorterDuffColorFilter f22082Y;
    @Nullable

    /* renamed from: Z */
    private ColorStateList f22083Z;

    /* renamed from: ab */
    private int[] f22085ab;

    /* renamed from: ac */
    private boolean f22086ac;
    @Nullable

    /* renamed from: ad */
    private ColorStateList f22087ad;

    /* renamed from: ag */
    private float f22090ag;

    /* renamed from: ah */
    private TextUtils.TruncateAt f22091ah;

    /* renamed from: ai */
    private boolean f22092ai;

    /* renamed from: aj */
    private int f22093aj;
    @Nullable

    /* renamed from: d */
    private ColorStateList f22094d;

    /* renamed from: e */
    private float f22095e;

    /* renamed from: f */
    private float f22096f;
    @Nullable

    /* renamed from: g */
    private ColorStateList f22097g;

    /* renamed from: h */
    private float f22098h;
    @Nullable

    /* renamed from: i */
    private ColorStateList f22099i;
    @Nullable

    /* renamed from: k */
    private CharSequence f22101k;
    @Nullable

    /* renamed from: l */
    private TextAppearance f22102l;

    /* renamed from: n */
    private boolean f22104n;
    @Nullable

    /* renamed from: o */
    private Drawable f22105o;
    @Nullable

    /* renamed from: p */
    private ColorStateList f22106p;

    /* renamed from: q */
    private float f22107q;

    /* renamed from: r */
    private boolean f22108r;
    @Nullable

    /* renamed from: s */
    private Drawable f22109s;
    @Nullable

    /* renamed from: t */
    private ColorStateList f22110t;

    /* renamed from: u */
    private float f22111u;
    @Nullable

    /* renamed from: v */
    private CharSequence f22112v;

    /* renamed from: w */
    private boolean f22113w;

    /* renamed from: x */
    private boolean f22114x;
    @Nullable

    /* renamed from: y */
    private Drawable f22115y;
    @Nullable

    /* renamed from: z */
    private MotionSpec f22116z;

    /* renamed from: m */
    private final ResourcesCompat.AbstractC0404a f22103m = new ResourcesCompat.AbstractC0404a() { // from class: com.google.android.material.chip.a.1
        @Override // androidx.core.content.res.ResourcesCompat.AbstractC0404a
        /* renamed from: a */
        public void mo14960a(int i) {
        }

        @Override // androidx.core.content.res.ResourcesCompat.AbstractC0404a
        /* renamed from: a */
        public void mo14959a(@NonNull Typeface typeface) {
            ChipDrawable.this.f22089af = true;
            ChipDrawable.this.m15115b();
            ChipDrawable.this.invalidateSelf();
        }
    };

    /* renamed from: K */
    private final TextPaint f22068K = new TextPaint(1);

    /* renamed from: L */
    private final Paint f22069L = new Paint(1);

    /* renamed from: N */
    private final Paint.FontMetrics f22071N = new Paint.FontMetrics();

    /* renamed from: O */
    private final RectF f22072O = new RectF();

    /* renamed from: P */
    private final PointF f22073P = new PointF();

    /* renamed from: W */
    private int f22080W = 255;
    @Nullable

    /* renamed from: aa */
    private PorterDuff.Mode f22084aa = PorterDuff.Mode.SRC_IN;

    /* renamed from: ae */
    private WeakReference<AbstractC3898a> f22088ae = new WeakReference<>(null);

    /* renamed from: af */
    private boolean f22089af = true;
    @Nullable

    /* renamed from: j */
    private CharSequence f22100j = "";
    @Nullable

    /* renamed from: M */
    private final Paint f22070M = null;

    /* compiled from: ChipDrawable.java */
    /* renamed from: com.google.android.material.chip.a$a */
    /* loaded from: classes.dex */
    public interface AbstractC3898a {
        /* renamed from: a */
        void mo15019a();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    /* renamed from: a */
    public static ChipDrawable m15133a(Context context, AttributeSet attributeSet, @AttrRes int i, @StyleRes int i2) {
        ChipDrawable aVar = new ChipDrawable(context);
        aVar.m15125a(attributeSet, i, i2);
        return aVar;
    }

    /* renamed from: a */
    public static ChipDrawable m15134a(Context context, @XmlRes int i) {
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
                    styleAttribute = C3846R.style.Widget_MaterialComponents_Chip_Entry;
                }
                return m15133a(context, asAttributeSet, C3846R.attr.chipStandaloneStyle, styleAttribute);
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
        this.f22067J = context;
        this.f22068K.density = context.getResources().getDisplayMetrics().density;
        Paint paint = this.f22070M;
        if (paint != null) {
            paint.setStyle(Paint.Style.STROKE);
        }
        setState(f22056b);
        m15118a(f22056b);
        this.f22092ai = true;
    }

    /* renamed from: a */
    private void m15125a(AttributeSet attributeSet, @AttrRes int i, @StyleRes int i2) {
        TypedArray a = ThemeEnforcement.m14635a(this.f22067J, attributeSet, C3846R.styleable.Chip, i, i2, new int[0]);
        m15132a(MaterialResources.m14973a(this.f22067J, a, C3846R.styleable.Chip_chipBackgroundColor));
        m15136a(a.getDimension(C3846R.styleable.Chip_chipMinHeight, 0.0f));
        m15114b(a.getDimension(C3846R.styleable.Chip_chipCornerRadius, 0.0f));
        m15112b(MaterialResources.m14973a(this.f22067J, a, C3846R.styleable.Chip_chipStrokeColor));
        m15102c(a.getDimension(C3846R.styleable.Chip_chipStrokeWidth, 0.0f));
        m15100c(MaterialResources.m14973a(this.f22067J, a, C3846R.styleable.Chip_rippleColor));
        m15120a(a.getText(C3846R.styleable.Chip_android_text));
        m15121a(MaterialResources.m14970c(this.f22067J, a, C3846R.styleable.Chip_android_textAppearance));
        switch (a.getInt(C3846R.styleable.Chip_android_ellipsize, 0)) {
            case 1:
                m15126a(TextUtils.TruncateAt.START);
                break;
            case 2:
                m15126a(TextUtils.TruncateAt.MIDDLE);
                break;
            case 3:
                m15126a(TextUtils.TruncateAt.END);
                break;
        }
        m15104b(a.getBoolean(C3846R.styleable.Chip_chipIconVisible, false));
        if (!(attributeSet == null || attributeSet.getAttributeValue(f22057c, "chipIconEnabled") == null || attributeSet.getAttributeValue(f22057c, "chipIconVisible") != null)) {
            m15104b(a.getBoolean(C3846R.styleable.Chip_chipIconEnabled, false));
        }
        m15127a(MaterialResources.m14971b(this.f22067J, a, C3846R.styleable.Chip_chipIcon));
        m15091d(MaterialResources.m14973a(this.f22067J, a, C3846R.styleable.Chip_chipIconTint));
        m15093d(a.getDimension(C3846R.styleable.Chip_chipIconSize, 0.0f));
        m15087d(a.getBoolean(C3846R.styleable.Chip_closeIconVisible, false));
        if (!(attributeSet == null || attributeSet.getAttributeValue(f22057c, "closeIconEnabled") == null || attributeSet.getAttributeValue(f22057c, "closeIconVisible") != null)) {
            m15087d(a.getBoolean(C3846R.styleable.Chip_closeIconEnabled, false));
        }
        m15108b(MaterialResources.m14971b(this.f22067J, a, C3846R.styleable.Chip_closeIcon));
        m15083e(MaterialResources.m14973a(this.f22067J, a, C3846R.styleable.Chip_closeIconTint));
        m15085e(a.getDimension(C3846R.styleable.Chip_closeIconSize, 0.0f));
        m15072f(a.getBoolean(C3846R.styleable.Chip_android_checkable, false));
        m15067g(a.getBoolean(C3846R.styleable.Chip_checkedIconVisible, false));
        if (!(attributeSet == null || attributeSet.getAttributeValue(f22057c, "checkedIconEnabled") == null || attributeSet.getAttributeValue(f22057c, "checkedIconVisible") != null)) {
            m15067g(a.getBoolean(C3846R.styleable.Chip_checkedIconEnabled, false));
        }
        m15097c(MaterialResources.m14971b(this.f22067J, a, C3846R.styleable.Chip_checkedIcon));
        m15124a(MotionSpec.m15511a(this.f22067J, a, C3846R.styleable.Chip_showMotionSpec));
        m15107b(MotionSpec.m15511a(this.f22067J, a, C3846R.styleable.Chip_hideMotionSpec));
        m15077f(a.getDimension(C3846R.styleable.Chip_chipStartPadding, 0.0f));
        m15070g(a.getDimension(C3846R.styleable.Chip_iconStartPadding, 0.0f));
        m15065h(a.getDimension(C3846R.styleable.Chip_iconEndPadding, 0.0f));
        m15060i(a.getDimension(C3846R.styleable.Chip_textStartPadding, 0.0f));
        m15056j(a.getDimension(C3846R.styleable.Chip_textEndPadding, 0.0f));
        m15053k(a.getDimension(C3846R.styleable.Chip_closeIconStartPadding, 0.0f));
        m15050l(a.getDimension(C3846R.styleable.Chip_closeIconEndPadding, 0.0f));
        m15047m(a.getDimension(C3846R.styleable.Chip_chipEndPadding, 0.0f));
        m15155G(a.getDimensionPixelSize(C3846R.styleable.Chip_android_maxWidth, Integer.MAX_VALUE));
        a.recycle();
    }

    /* renamed from: a */
    public void m15119a(boolean z) {
        if (this.f22086ac != z) {
            this.f22086ac = z;
            m15138X();
            onStateChange(getState());
        }
    }

    /* renamed from: a */
    public boolean m15137a() {
        return this.f22086ac;
    }

    /* renamed from: a */
    public void m15123a(@Nullable AbstractC3898a aVar) {
        this.f22088ae = new WeakReference<>(aVar);
    }

    /* renamed from: b */
    protected void m15115b() {
        AbstractC3898a aVar = this.f22088ae.get();
        if (aVar != null) {
            aVar.mo15019a();
        }
    }

    /* renamed from: a */
    public void m15128a(RectF rectF) {
        m15089d(getBounds(), rectF);
    }

    /* renamed from: b */
    public void m15109b(RectF rectF) {
        m15081e(getBounds(), rectF);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return Math.min(Math.round(this.f22059B + m15103c() + this.f22062E + m15142T() + this.f22063F + m15141U() + this.f22066I), this.f22093aj);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) this.f22095e;
    }

    /* renamed from: P */
    private boolean m15146P() {
        return this.f22104n && this.f22105o != null;
    }

    /* renamed from: Q */
    private boolean m15145Q() {
        return this.f22114x && this.f22115y != null && this.f22078U;
    }

    /* renamed from: R */
    private boolean m15144R() {
        return this.f22108r && this.f22109s != null;
    }

    /* renamed from: S */
    private boolean m15143S() {
        return this.f22114x && this.f22115y != null && this.f22113w;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public float m15103c() {
        if (m15146P() || m15145Q()) {
            return this.f22060C + this.f22107q + this.f22061D;
        }
        return 0.0f;
    }

    /* renamed from: T */
    private float m15142T() {
        if (!this.f22089af) {
            return this.f22090ag;
        }
        this.f22090ag = m15096c(this.f22101k);
        this.f22089af = false;
        return this.f22090ag;
    }

    /* renamed from: c */
    private float m15096c(@Nullable CharSequence charSequence) {
        if (charSequence == null) {
            return 0.0f;
        }
        return this.f22068K.measureText(charSequence, 0, charSequence.length());
    }

    /* renamed from: U */
    private float m15141U() {
        if (m15144R()) {
            return this.f22064G + this.f22111u + this.f22065H;
        }
        return 0.0f;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        Rect bounds = getBounds();
        if (!bounds.isEmpty() && getAlpha() != 0) {
            int i = 0;
            if (this.f22080W < 255) {
                i = CanvasCompat.m15382a(canvas, bounds.left, bounds.top, bounds.right, bounds.bottom, this.f22080W);
            }
            m15131a(canvas, bounds);
            m15111b(canvas, bounds);
            m15099c(canvas, bounds);
            m15090d(canvas, bounds);
            m15082e(canvas, bounds);
            if (this.f22092ai) {
                m15074f(canvas, bounds);
            }
            m15068g(canvas, bounds);
            m15063h(canvas, bounds);
            if (this.f22080W < 255) {
                canvas.restoreToCount(i);
            }
        }
    }

    /* renamed from: a */
    private void m15131a(@NonNull Canvas canvas, Rect rect) {
        this.f22069L.setColor(this.f22074Q);
        this.f22069L.setStyle(Paint.Style.FILL);
        this.f22069L.setColorFilter(m15139W());
        this.f22072O.set(rect);
        RectF rectF = this.f22072O;
        float f = this.f22096f;
        canvas.drawRoundRect(rectF, f, f, this.f22069L);
    }

    /* renamed from: b */
    private void m15111b(@NonNull Canvas canvas, Rect rect) {
        if (this.f22098h > 0.0f) {
            this.f22069L.setColor(this.f22075R);
            this.f22069L.setStyle(Paint.Style.STROKE);
            this.f22069L.setColorFilter(m15139W());
            this.f22072O.set(rect.left + (this.f22098h / 2.0f), rect.top + (this.f22098h / 2.0f), rect.right - (this.f22098h / 2.0f), rect.bottom - (this.f22098h / 2.0f));
            float f = this.f22096f - (this.f22098h / 2.0f);
            canvas.drawRoundRect(this.f22072O, f, f, this.f22069L);
        }
    }

    /* renamed from: c */
    private void m15099c(@NonNull Canvas canvas, Rect rect) {
        this.f22069L.setColor(this.f22076S);
        this.f22069L.setStyle(Paint.Style.FILL);
        this.f22072O.set(rect);
        RectF rectF = this.f22072O;
        float f = this.f22096f;
        canvas.drawRoundRect(rectF, f, f, this.f22069L);
    }

    /* renamed from: d */
    private void m15090d(@NonNull Canvas canvas, Rect rect) {
        if (m15146P()) {
            m15129a(rect, this.f22072O);
            float f = this.f22072O.left;
            float f2 = this.f22072O.top;
            canvas.translate(f, f2);
            this.f22105o.setBounds(0, 0, (int) this.f22072O.width(), (int) this.f22072O.height());
            this.f22105o.draw(canvas);
            canvas.translate(-f, -f2);
        }
    }

    /* renamed from: e */
    private void m15082e(@NonNull Canvas canvas, Rect rect) {
        if (m15145Q()) {
            m15129a(rect, this.f22072O);
            float f = this.f22072O.left;
            float f2 = this.f22072O.top;
            canvas.translate(f, f2);
            this.f22115y.setBounds(0, 0, (int) this.f22072O.width(), (int) this.f22072O.height());
            this.f22115y.draw(canvas);
            canvas.translate(-f, -f2);
        }
    }

    /* renamed from: f */
    private void m15074f(@NonNull Canvas canvas, Rect rect) {
        if (this.f22101k != null) {
            Paint.Align a = m15130a(rect, this.f22073P);
            m15110b(rect, this.f22072O);
            if (this.f22102l != null) {
                this.f22068K.drawableState = getState();
                this.f22102l.m14962b(this.f22067J, this.f22068K, this.f22103m);
            }
            this.f22068K.setTextAlign(a);
            int i = 0;
            boolean z = Math.round(m15142T()) > Math.round(this.f22072O.width());
            if (z) {
                i = canvas.save();
                canvas.clipRect(this.f22072O);
            }
            CharSequence charSequence = this.f22101k;
            CharSequence ellipsize = (!z || this.f22091ah == null) ? charSequence : TextUtils.ellipsize(charSequence, this.f22068K, this.f22072O.width(), this.f22091ah);
            canvas.drawText(ellipsize, 0, ellipsize.length(), this.f22073P.x, this.f22073P.y, this.f22068K);
            if (z) {
                canvas.restoreToCount(i);
            }
        }
    }

    /* renamed from: g */
    private void m15068g(@NonNull Canvas canvas, Rect rect) {
        if (m15144R()) {
            m15098c(rect, this.f22072O);
            float f = this.f22072O.left;
            float f2 = this.f22072O.top;
            canvas.translate(f, f2);
            this.f22109s.setBounds(0, 0, (int) this.f22072O.width(), (int) this.f22072O.height());
            this.f22109s.draw(canvas);
            canvas.translate(-f, -f2);
        }
    }

    /* renamed from: h */
    private void m15063h(@NonNull Canvas canvas, Rect rect) {
        Paint paint = this.f22070M;
        if (paint != null) {
            paint.setColor(ColorUtils.m35743c(ViewCompat.f3799s, C6359n.f32699c));
            canvas.drawRect(rect, this.f22070M);
            if (m15146P() || m15145Q()) {
                m15129a(rect, this.f22072O);
                canvas.drawRect(this.f22072O, this.f22070M);
            }
            if (this.f22101k != null) {
                canvas.drawLine(rect.left, rect.exactCenterY(), rect.right, rect.exactCenterY(), this.f22070M);
            }
            if (m15144R()) {
                m15098c(rect, this.f22072O);
                canvas.drawRect(this.f22072O, this.f22070M);
            }
            this.f22070M.setColor(ColorUtils.m35743c(SupportMenu.f3362f, C6359n.f32699c));
            m15089d(rect, this.f22072O);
            canvas.drawRect(this.f22072O, this.f22070M);
            this.f22070M.setColor(ColorUtils.m35743c(-16711936, C6359n.f32699c));
            m15081e(rect, this.f22072O);
            canvas.drawRect(this.f22072O, this.f22070M);
        }
    }

    /* renamed from: a */
    private void m15129a(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (m15146P() || m15145Q()) {
            float f = this.f22059B + this.f22060C;
            if (DrawableCompat.m35675i(this) == 0) {
                rectF.left = rect.left + f;
                rectF.right = rectF.left + this.f22107q;
            } else {
                rectF.right = rect.right - f;
                rectF.left = rectF.right - this.f22107q;
            }
            rectF.top = rect.exactCenterY() - (this.f22107q / 2.0f);
            rectF.bottom = rectF.top + this.f22107q;
        }
    }

    /* renamed from: a */
    Paint.Align m15130a(Rect rect, PointF pointF) {
        pointF.set(0.0f, 0.0f);
        Paint.Align align = Paint.Align.LEFT;
        if (this.f22101k != null) {
            float c = this.f22059B + m15103c() + this.f22062E;
            if (DrawableCompat.m35675i(this) == 0) {
                pointF.x = rect.left + c;
                align = Paint.Align.LEFT;
            } else {
                pointF.x = rect.right - c;
                align = Paint.Align.RIGHT;
            }
            pointF.y = rect.centerY() - m15140V();
        }
        return align;
    }

    /* renamed from: V */
    private float m15140V() {
        this.f22068K.getFontMetrics(this.f22071N);
        return (this.f22071N.descent + this.f22071N.ascent) / 2.0f;
    }

    /* renamed from: b */
    private void m15110b(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (this.f22101k != null) {
            float c = this.f22059B + m15103c() + this.f22062E;
            float U = this.f22066I + m15141U() + this.f22063F;
            if (DrawableCompat.m35675i(this) == 0) {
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
    private void m15098c(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (m15144R()) {
            float f = this.f22066I + this.f22065H;
            if (DrawableCompat.m35675i(this) == 0) {
                rectF.right = rect.right - f;
                rectF.left = rectF.right - this.f22111u;
            } else {
                rectF.left = rect.left + f;
                rectF.right = rectF.left + this.f22111u;
            }
            rectF.top = rect.exactCenterY() - (this.f22111u / 2.0f);
            rectF.bottom = rectF.top + this.f22111u;
        }
    }

    /* renamed from: d */
    private void m15089d(Rect rect, RectF rectF) {
        rectF.set(rect);
        if (m15144R()) {
            float f = this.f22066I + this.f22065H + this.f22111u + this.f22064G + this.f22063F;
            if (DrawableCompat.m35675i(this) == 0) {
                rectF.right = rect.right - f;
            } else {
                rectF.left = rect.left + f;
            }
        }
    }

    /* renamed from: e */
    private void m15081e(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (m15144R()) {
            float f = this.f22066I + this.f22065H + this.f22111u + this.f22064G + this.f22063F;
            if (DrawableCompat.m35675i(this) == 0) {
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
        return m15075f(this.f22094d) || m15075f(this.f22097g) || (this.f22086ac && m15075f(this.f22087ad)) || m15106b(this.f22102l) || m15143S() || m15088d(this.f22105o) || m15088d(this.f22115y) || m15075f(this.f22083Z);
    }

    /* renamed from: d */
    public boolean m15094d() {
        return m15088d(this.f22109s);
    }

    /* renamed from: a */
    public boolean m15118a(@NonNull int[] iArr) {
        if (Arrays.equals(this.f22085ab, iArr)) {
            return false;
        }
        this.f22085ab = iArr;
        if (m15144R()) {
            return m15116a(getState(), iArr);
        }
        return false;
    }

    @NonNull
    /* renamed from: e */
    public int[] m15086e() {
        return this.f22085ab;
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        return m15116a(iArr, m15086e());
    }

    /* renamed from: a */
    private boolean m15116a(int[] iArr, int[] iArr2) {
        boolean z;
        boolean onStateChange = super.onStateChange(iArr);
        ColorStateList colorStateList = this.f22094d;
        int i = 0;
        int colorForState = colorStateList != null ? colorStateList.getColorForState(iArr, this.f22074Q) : 0;
        if (this.f22074Q != colorForState) {
            this.f22074Q = colorForState;
            onStateChange = true;
        }
        ColorStateList colorStateList2 = this.f22097g;
        int colorForState2 = colorStateList2 != null ? colorStateList2.getColorForState(iArr, this.f22075R) : 0;
        if (this.f22075R != colorForState2) {
            this.f22075R = colorForState2;
            onStateChange = true;
        }
        ColorStateList colorStateList3 = this.f22087ad;
        int colorForState3 = colorStateList3 != null ? colorStateList3.getColorForState(iArr, this.f22076S) : 0;
        if (this.f22076S != colorForState3) {
            this.f22076S = colorForState3;
            if (this.f22086ac) {
                onStateChange = true;
            }
        }
        TextAppearance bVar = this.f22102l;
        int colorForState4 = (bVar == null || bVar.f22157b == null) ? 0 : this.f22102l.f22157b.getColorForState(iArr, this.f22077T);
        if (this.f22077T != colorForState4) {
            this.f22077T = colorForState4;
            onStateChange = true;
        }
        boolean z2 = m15117a(getState(), 16842912) && this.f22113w;
        if (this.f22078U == z2 || this.f22115y == null) {
            z = false;
        } else {
            float c = m15103c();
            this.f22078U = z2;
            if (c != m15103c()) {
                onStateChange = true;
                z = true;
            } else {
                onStateChange = true;
                z = false;
            }
        }
        ColorStateList colorStateList4 = this.f22083Z;
        if (colorStateList4 != null) {
            i = colorStateList4.getColorForState(iArr, this.f22079V);
        }
        if (this.f22079V != i) {
            this.f22079V = i;
            this.f22082Y = C3889a.m15219a(this, this.f22083Z, this.f22084aa);
            onStateChange = true;
        }
        if (m15088d(this.f22105o)) {
            onStateChange |= this.f22105o.setState(iArr);
        }
        if (m15088d(this.f22115y)) {
            onStateChange |= this.f22115y.setState(iArr);
        }
        if (m15088d(this.f22109s)) {
            onStateChange |= this.f22109s.setState(iArr2);
        }
        if (onStateChange) {
            invalidateSelf();
        }
        if (z) {
            m15115b();
        }
        return onStateChange;
    }

    /* renamed from: f */
    private static boolean m15075f(@Nullable ColorStateList colorStateList) {
        return colorStateList != null && colorStateList.isStateful();
    }

    /* renamed from: d */
    private static boolean m15088d(@Nullable Drawable drawable) {
        return drawable != null && drawable.isStateful();
    }

    /* renamed from: b */
    private static boolean m15106b(@Nullable TextAppearance bVar) {
        return (bVar == null || bVar.f22157b == null || !bVar.f22157b.isStateful()) ? false : true;
    }

    @Override // android.graphics.drawable.Drawable
    @TargetApi(23)
    public boolean onLayoutDirectionChanged(int i) {
        boolean onLayoutDirectionChanged = super.onLayoutDirectionChanged(i);
        if (m15146P()) {
            onLayoutDirectionChanged |= this.f22105o.setLayoutDirection(i);
        }
        if (m15145Q()) {
            onLayoutDirectionChanged |= this.f22115y.setLayoutDirection(i);
        }
        if (m15144R()) {
            onLayoutDirectionChanged |= this.f22109s.setLayoutDirection(i);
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
        if (m15146P()) {
            onLevelChange |= this.f22105o.setLevel(i);
        }
        if (m15145Q()) {
            onLevelChange |= this.f22115y.setLevel(i);
        }
        if (m15144R()) {
            onLevelChange |= this.f22109s.setLevel(i);
        }
        if (onLevelChange) {
            invalidateSelf();
        }
        return onLevelChange;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        if (m15146P()) {
            visible |= this.f22105o.setVisible(z, z2);
        }
        if (m15145Q()) {
            visible |= this.f22115y.setVisible(z, z2);
        }
        if (m15144R()) {
            visible |= this.f22109s.setVisible(z, z2);
        }
        if (visible) {
            invalidateSelf();
        }
        return visible;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (this.f22080W != i) {
            this.f22080W = i;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f22080W;
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@Nullable ColorFilter colorFilter) {
        if (this.f22081X != colorFilter) {
            this.f22081X = colorFilter;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    @Nullable
    public ColorFilter getColorFilter() {
        return this.f22081X;
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public void setTintList(@Nullable ColorStateList colorStateList) {
        if (this.f22083Z != colorStateList) {
            this.f22083Z = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public void setTintMode(@NonNull PorterDuff.Mode mode) {
        if (this.f22084aa != mode) {
            this.f22084aa = mode;
            this.f22082Y = C3889a.m15219a(this, this.f22083Z, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    @TargetApi(21)
    public void getOutline(@NonNull Outline outline) {
        Rect bounds = getBounds();
        if (!bounds.isEmpty()) {
            outline.setRoundRect(bounds, this.f22096f);
        } else {
            outline.setRoundRect(0, 0, getIntrinsicWidth(), getIntrinsicHeight(), this.f22096f);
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
    private void m15080e(@Nullable Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    /* renamed from: f */
    private void m15073f(@Nullable Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(this);
            DrawableCompat.m35682b(drawable, DrawableCompat.m35675i(this));
            drawable.setLevel(getLevel());
            drawable.setVisible(isVisible(), false);
            if (drawable == this.f22109s) {
                if (drawable.isStateful()) {
                    drawable.setState(m15086e());
                }
                DrawableCompat.m35688a(drawable, this.f22110t);
            } else if (drawable.isStateful()) {
                drawable.setState(getState());
            }
        }
    }

    @Nullable
    /* renamed from: W */
    private ColorFilter m15139W() {
        ColorFilter colorFilter = this.f22081X;
        return colorFilter != null ? colorFilter : this.f22082Y;
    }

    /* renamed from: X */
    private void m15138X() {
        this.f22087ad = this.f22086ac ? RippleUtils.m14863a(this.f22099i) : null;
    }

    /* renamed from: a */
    private static boolean m15117a(@Nullable int[] iArr, @AttrRes int i) {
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
    public ColorStateList m15078f() {
        return this.f22094d;
    }

    /* renamed from: a */
    public void m15135a(@ColorRes int i) {
        m15132a(AppCompatResources.m38903a(this.f22067J, i));
    }

    /* renamed from: a */
    public void m15132a(@Nullable ColorStateList colorStateList) {
        if (this.f22094d != colorStateList) {
            this.f22094d = colorStateList;
            onStateChange(getState());
        }
    }

    /* renamed from: g */
    public float m15071g() {
        return this.f22095e;
    }

    /* renamed from: b */
    public void m15113b(@DimenRes int i) {
        m15136a(this.f22067J.getResources().getDimension(i));
    }

    /* renamed from: a */
    public void m15136a(float f) {
        if (this.f22095e != f) {
            this.f22095e = f;
            invalidateSelf();
            m15115b();
        }
    }

    /* renamed from: h */
    public float m15066h() {
        return this.f22096f;
    }

    /* renamed from: c */
    public void m15101c(@DimenRes int i) {
        m15114b(this.f22067J.getResources().getDimension(i));
    }

    /* renamed from: b */
    public void m15114b(float f) {
        if (this.f22096f != f) {
            this.f22096f = f;
            invalidateSelf();
        }
    }

    @Nullable
    /* renamed from: i */
    public ColorStateList m15061i() {
        return this.f22097g;
    }

    /* renamed from: d */
    public void m15092d(@ColorRes int i) {
        m15112b(AppCompatResources.m38903a(this.f22067J, i));
    }

    /* renamed from: b */
    public void m15112b(@Nullable ColorStateList colorStateList) {
        if (this.f22097g != colorStateList) {
            this.f22097g = colorStateList;
            onStateChange(getState());
        }
    }

    /* renamed from: j */
    public float m15057j() {
        return this.f22098h;
    }

    /* renamed from: e */
    public void m15084e(@DimenRes int i) {
        m15102c(this.f22067J.getResources().getDimension(i));
    }

    /* renamed from: c */
    public void m15102c(float f) {
        if (this.f22098h != f) {
            this.f22098h = f;
            this.f22069L.setStrokeWidth(f);
            invalidateSelf();
        }
    }

    @Nullable
    /* renamed from: k */
    public ColorStateList m15054k() {
        return this.f22099i;
    }

    /* renamed from: f */
    public void m15076f(@ColorRes int i) {
        m15100c(AppCompatResources.m38903a(this.f22067J, i));
    }

    /* renamed from: c */
    public void m15100c(@Nullable ColorStateList colorStateList) {
        if (this.f22099i != colorStateList) {
            this.f22099i = colorStateList;
            m15138X();
            onStateChange(getState());
        }
    }

    @NonNull
    /* renamed from: l */
    public CharSequence m15051l() {
        return this.f22100j;
    }

    /* renamed from: g */
    public void m15069g(@StringRes int i) {
        m15120a(this.f22067J.getResources().getString(i));
    }

    /* renamed from: a */
    public void m15120a(@Nullable CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = "";
        }
        if (this.f22100j != charSequence) {
            this.f22100j = charSequence;
            this.f22101k = BidiFormatter.m35443a().m35431b(charSequence);
            this.f22089af = true;
            invalidateSelf();
            m15115b();
        }
    }

    @Nullable
    /* renamed from: m */
    public TextAppearance m15048m() {
        return this.f22102l;
    }

    /* renamed from: h */
    public void m15064h(@StyleRes int i) {
        m15121a(new TextAppearance(this.f22067J, i));
    }

    /* renamed from: a */
    public void m15121a(@Nullable TextAppearance bVar) {
        if (this.f22102l != bVar) {
            this.f22102l = bVar;
            if (bVar != null) {
                bVar.m14961c(this.f22067J, this.f22068K, this.f22103m);
                this.f22089af = true;
            }
            onStateChange(getState());
            m15115b();
        }
    }

    /* renamed from: n */
    public TextUtils.TruncateAt m15045n() {
        return this.f22091ah;
    }

    /* renamed from: a */
    public void m15126a(@Nullable TextUtils.TruncateAt truncateAt) {
        this.f22091ah = truncateAt;
    }

    /* renamed from: o */
    public boolean m15043o() {
        return this.f22104n;
    }

    @Deprecated
    /* renamed from: p */
    public boolean m15041p() {
        return m15043o();
    }

    /* renamed from: i */
    public void m15059i(@BoolRes int i) {
        m15104b(this.f22067J.getResources().getBoolean(i));
    }

    /* renamed from: b */
    public void m15104b(boolean z) {
        if (this.f22104n != z) {
            boolean P = m15146P();
            this.f22104n = z;
            boolean P2 = m15146P();
            if (P != P2) {
                if (P2) {
                    m15073f(this.f22105o);
                } else {
                    m15080e(this.f22105o);
                }
                invalidateSelf();
                m15115b();
            }
        }
    }

    @Deprecated
    /* renamed from: j */
    public void m15055j(@BoolRes int i) {
        m15059i(i);
    }

    @Deprecated
    /* renamed from: c */
    public void m15095c(boolean z) {
        m15104b(z);
    }

    @Nullable
    /* renamed from: q */
    public Drawable m15039q() {
        Drawable drawable = this.f22105o;
        if (drawable != null) {
            return DrawableCompat.m35676h(drawable);
        }
        return null;
    }

    /* renamed from: k */
    public void m15052k(@DrawableRes int i) {
        m15127a(AppCompatResources.m38901b(this.f22067J, i));
    }

    /* renamed from: a */
    public void m15127a(@Nullable Drawable drawable) {
        Drawable q = m15039q();
        if (q != drawable) {
            float c = m15103c();
            this.f22105o = drawable != null ? DrawableCompat.m35677g(drawable).mutate() : null;
            float c2 = m15103c();
            m15080e(q);
            if (m15146P()) {
                m15073f(this.f22105o);
            }
            invalidateSelf();
            if (c != c2) {
                m15115b();
            }
        }
    }

    @Nullable
    /* renamed from: r */
    public ColorStateList m15037r() {
        return this.f22106p;
    }

    /* renamed from: l */
    public void m15049l(@ColorRes int i) {
        m15091d(AppCompatResources.m38903a(this.f22067J, i));
    }

    /* renamed from: d */
    public void m15091d(@Nullable ColorStateList colorStateList) {
        if (this.f22106p != colorStateList) {
            this.f22106p = colorStateList;
            if (m15146P()) {
                DrawableCompat.m35688a(this.f22105o, colorStateList);
            }
            onStateChange(getState());
        }
    }

    /* renamed from: s */
    public float m15035s() {
        return this.f22107q;
    }

    /* renamed from: m */
    public void m15046m(@DimenRes int i) {
        m15093d(this.f22067J.getResources().getDimension(i));
    }

    /* renamed from: d */
    public void m15093d(float f) {
        if (this.f22107q != f) {
            float c = m15103c();
            this.f22107q = f;
            float c2 = m15103c();
            invalidateSelf();
            if (c != c2) {
                m15115b();
            }
        }
    }

    /* renamed from: t */
    public boolean m15033t() {
        return this.f22108r;
    }

    @Deprecated
    /* renamed from: u */
    public boolean m15031u() {
        return m15033t();
    }

    /* renamed from: n */
    public void m15044n(@BoolRes int i) {
        m15087d(this.f22067J.getResources().getBoolean(i));
    }

    /* renamed from: d */
    public void m15087d(boolean z) {
        if (this.f22108r != z) {
            boolean R = m15144R();
            this.f22108r = z;
            boolean R2 = m15144R();
            if (R != R2) {
                if (R2) {
                    m15073f(this.f22109s);
                } else {
                    m15080e(this.f22109s);
                }
                invalidateSelf();
                m15115b();
            }
        }
    }

    @Deprecated
    /* renamed from: o */
    public void m15042o(@BoolRes int i) {
        m15044n(i);
    }

    @Deprecated
    /* renamed from: e */
    public void m15079e(boolean z) {
        m15087d(z);
    }

    @Nullable
    /* renamed from: v */
    public Drawable m15029v() {
        Drawable drawable = this.f22109s;
        if (drawable != null) {
            return DrawableCompat.m35676h(drawable);
        }
        return null;
    }

    /* renamed from: p */
    public void m15040p(@DrawableRes int i) {
        m15108b(AppCompatResources.m38901b(this.f22067J, i));
    }

    /* renamed from: b */
    public void m15108b(@Nullable Drawable drawable) {
        Drawable v = m15029v();
        if (v != drawable) {
            float U = m15141U();
            this.f22109s = drawable != null ? DrawableCompat.m35677g(drawable).mutate() : null;
            float U2 = m15141U();
            m15080e(v);
            if (m15144R()) {
                m15073f(this.f22109s);
            }
            invalidateSelf();
            if (U != U2) {
                m15115b();
            }
        }
    }

    @Nullable
    /* renamed from: w */
    public ColorStateList m15027w() {
        return this.f22110t;
    }

    /* renamed from: q */
    public void m15038q(@ColorRes int i) {
        m15083e(AppCompatResources.m38903a(this.f22067J, i));
    }

    /* renamed from: e */
    public void m15083e(@Nullable ColorStateList colorStateList) {
        if (this.f22110t != colorStateList) {
            this.f22110t = colorStateList;
            if (m15144R()) {
                DrawableCompat.m35688a(this.f22109s, colorStateList);
            }
            onStateChange(getState());
        }
    }

    /* renamed from: x */
    public float m15025x() {
        return this.f22111u;
    }

    /* renamed from: r */
    public void m15036r(@DimenRes int i) {
        m15085e(this.f22067J.getResources().getDimension(i));
    }

    /* renamed from: e */
    public void m15085e(float f) {
        if (this.f22111u != f) {
            this.f22111u = f;
            invalidateSelf();
            if (m15144R()) {
                m15115b();
            }
        }
    }

    /* renamed from: b */
    public void m15105b(@Nullable CharSequence charSequence) {
        if (this.f22112v != charSequence) {
            this.f22112v = BidiFormatter.m35443a().m35431b(charSequence);
            invalidateSelf();
        }
    }

    @Nullable
    /* renamed from: y */
    public CharSequence m15023y() {
        return this.f22112v;
    }

    /* renamed from: z */
    public boolean m15021z() {
        return this.f22113w;
    }

    /* renamed from: s */
    public void m15034s(@BoolRes int i) {
        m15072f(this.f22067J.getResources().getBoolean(i));
    }

    /* renamed from: f */
    public void m15072f(boolean z) {
        if (this.f22113w != z) {
            this.f22113w = z;
            float c = m15103c();
            if (!z && this.f22078U) {
                this.f22078U = false;
            }
            float c2 = m15103c();
            invalidateSelf();
            if (c != c2) {
                m15115b();
            }
        }
    }

    /* renamed from: A */
    public boolean m15168A() {
        return this.f22114x;
    }

    @Deprecated
    /* renamed from: B */
    public boolean m15166B() {
        return m15168A();
    }

    /* renamed from: t */
    public void m15032t(@BoolRes int i) {
        m15067g(this.f22067J.getResources().getBoolean(i));
    }

    /* renamed from: g */
    public void m15067g(boolean z) {
        if (this.f22114x != z) {
            boolean Q = m15145Q();
            this.f22114x = z;
            boolean Q2 = m15145Q();
            if (Q != Q2) {
                if (Q2) {
                    m15073f(this.f22115y);
                } else {
                    m15080e(this.f22115y);
                }
                invalidateSelf();
                m15115b();
            }
        }
    }

    @Deprecated
    /* renamed from: u */
    public void m15030u(@BoolRes int i) {
        m15067g(this.f22067J.getResources().getBoolean(i));
    }

    @Deprecated
    /* renamed from: h */
    public void m15062h(boolean z) {
        m15067g(z);
    }

    @Nullable
    /* renamed from: C */
    public Drawable m15164C() {
        return this.f22115y;
    }

    /* renamed from: v */
    public void m15028v(@DrawableRes int i) {
        m15097c(AppCompatResources.m38901b(this.f22067J, i));
    }

    /* renamed from: c */
    public void m15097c(@Nullable Drawable drawable) {
        if (this.f22115y != drawable) {
            float c = m15103c();
            this.f22115y = drawable;
            float c2 = m15103c();
            m15080e(this.f22115y);
            m15073f(this.f22115y);
            invalidateSelf();
            if (c != c2) {
                m15115b();
            }
        }
    }

    @Nullable
    /* renamed from: D */
    public MotionSpec m15162D() {
        return this.f22116z;
    }

    /* renamed from: w */
    public void m15026w(@AnimatorRes int i) {
        m15124a(MotionSpec.m15512a(this.f22067J, i));
    }

    /* renamed from: a */
    public void m15124a(@Nullable MotionSpec hVar) {
        this.f22116z = hVar;
    }

    @Nullable
    /* renamed from: E */
    public MotionSpec m15160E() {
        return this.f22058A;
    }

    /* renamed from: x */
    public void m15024x(@AnimatorRes int i) {
        m15107b(MotionSpec.m15512a(this.f22067J, i));
    }

    /* renamed from: b */
    public void m15107b(@Nullable MotionSpec hVar) {
        this.f22058A = hVar;
    }

    /* renamed from: F */
    public float m15158F() {
        return this.f22059B;
    }

    /* renamed from: y */
    public void m15022y(@DimenRes int i) {
        m15077f(this.f22067J.getResources().getDimension(i));
    }

    /* renamed from: f */
    public void m15077f(float f) {
        if (this.f22059B != f) {
            this.f22059B = f;
            invalidateSelf();
            m15115b();
        }
    }

    /* renamed from: G */
    public float m15156G() {
        return this.f22060C;
    }

    /* renamed from: z */
    public void m15020z(@DimenRes int i) {
        m15070g(this.f22067J.getResources().getDimension(i));
    }

    /* renamed from: g */
    public void m15070g(float f) {
        if (this.f22060C != f) {
            float c = m15103c();
            this.f22060C = f;
            float c2 = m15103c();
            invalidateSelf();
            if (c != c2) {
                m15115b();
            }
        }
    }

    /* renamed from: H */
    public float m15154H() {
        return this.f22061D;
    }

    /* renamed from: A */
    public void m15167A(@DimenRes int i) {
        m15065h(this.f22067J.getResources().getDimension(i));
    }

    /* renamed from: h */
    public void m15065h(float f) {
        if (this.f22061D != f) {
            float c = m15103c();
            this.f22061D = f;
            float c2 = m15103c();
            invalidateSelf();
            if (c != c2) {
                m15115b();
            }
        }
    }

    /* renamed from: I */
    public float m15153I() {
        return this.f22062E;
    }

    /* renamed from: B */
    public void m15165B(@DimenRes int i) {
        m15060i(this.f22067J.getResources().getDimension(i));
    }

    /* renamed from: i */
    public void m15060i(float f) {
        if (this.f22062E != f) {
            this.f22062E = f;
            invalidateSelf();
            m15115b();
        }
    }

    /* renamed from: J */
    public float m15152J() {
        return this.f22063F;
    }

    /* renamed from: C */
    public void m15163C(@DimenRes int i) {
        m15056j(this.f22067J.getResources().getDimension(i));
    }

    /* renamed from: j */
    public void m15056j(float f) {
        if (this.f22063F != f) {
            this.f22063F = f;
            invalidateSelf();
            m15115b();
        }
    }

    /* renamed from: K */
    public float m15151K() {
        return this.f22064G;
    }

    /* renamed from: D */
    public void m15161D(@DimenRes int i) {
        m15053k(this.f22067J.getResources().getDimension(i));
    }

    /* renamed from: k */
    public void m15053k(float f) {
        if (this.f22064G != f) {
            this.f22064G = f;
            invalidateSelf();
            if (m15144R()) {
                m15115b();
            }
        }
    }

    /* renamed from: L */
    public float m15150L() {
        return this.f22065H;
    }

    /* renamed from: E */
    public void m15159E(@DimenRes int i) {
        m15050l(this.f22067J.getResources().getDimension(i));
    }

    /* renamed from: l */
    public void m15050l(float f) {
        if (this.f22065H != f) {
            this.f22065H = f;
            invalidateSelf();
            if (m15144R()) {
                m15115b();
            }
        }
    }

    /* renamed from: M */
    public float m15149M() {
        return this.f22066I;
    }

    /* renamed from: F */
    public void m15157F(@DimenRes int i) {
        m15047m(this.f22067J.getResources().getDimension(i));
    }

    /* renamed from: m */
    public void m15047m(float f) {
        if (this.f22066I != f) {
            this.f22066I = f;
            invalidateSelf();
            m15115b();
        }
    }

    @AbstractC0059Px
    /* renamed from: N */
    public int m15148N() {
        return this.f22093aj;
    }

    /* renamed from: G */
    public void m15155G(@AbstractC0059Px int i) {
        this.f22093aj = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: O */
    public boolean m15147O() {
        return this.f22092ai;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public void m15058i(boolean z) {
        this.f22092ai = z;
    }
}

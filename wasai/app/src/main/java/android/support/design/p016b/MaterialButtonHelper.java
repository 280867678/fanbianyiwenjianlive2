package android.support.design.p016b;

import android.annotation.TargetApi;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.support.design.C0101a;
import android.support.design.internal.C0131c;
import android.support.design.p020e.MaterialResources;
import android.support.design.p021f.RippleUtils;
import android.support.p025v4.graphics.drawable.DrawableCompat;
import android.support.p025v4.view.ViewCompat;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: android.support.design.b.c */
/* loaded from: classes.dex */
public class MaterialButtonHelper {

    /* renamed from: a */
    private static final boolean f852a;

    /* renamed from: b */
    private final MaterialButton f853b;

    /* renamed from: c */
    private int f854c;

    /* renamed from: d */
    private int f855d;

    /* renamed from: e */
    private int f856e;

    /* renamed from: f */
    private int f857f;

    /* renamed from: g */
    private int f858g;

    /* renamed from: h */
    private int f859h;

    /* renamed from: i */
    private PorterDuff.Mode f860i;

    /* renamed from: j */
    private ColorStateList f861j;

    /* renamed from: k */
    private ColorStateList f862k;

    /* renamed from: l */
    private ColorStateList f863l;

    /* renamed from: p */
    private GradientDrawable f867p;

    /* renamed from: q */
    private Drawable f868q;

    /* renamed from: r */
    private GradientDrawable f869r;

    /* renamed from: s */
    private Drawable f870s;

    /* renamed from: t */
    private GradientDrawable f871t;

    /* renamed from: u */
    private GradientDrawable f872u;

    /* renamed from: v */
    private GradientDrawable f873v;

    /* renamed from: m */
    private final Paint f864m = new Paint(1);

    /* renamed from: n */
    private final Rect f865n = new Rect();

    /* renamed from: o */
    private final RectF f866o = new RectF();

    /* renamed from: w */
    private boolean f874w = false;

    static {
        f852a = Build.VERSION.SDK_INT >= 21;
    }

    public MaterialButtonHelper(MaterialButton aVar) {
        this.f853b = aVar;
    }

    /* renamed from: a */
    public void m25618a(TypedArray typedArray) {
        int i = 0;
        this.f854c = typedArray.getDimensionPixelOffset(C0101a.C0110i.MaterialButton_android_insetLeft, 0);
        this.f855d = typedArray.getDimensionPixelOffset(C0101a.C0110i.MaterialButton_android_insetRight, 0);
        this.f856e = typedArray.getDimensionPixelOffset(C0101a.C0110i.MaterialButton_android_insetTop, 0);
        this.f857f = typedArray.getDimensionPixelOffset(C0101a.C0110i.MaterialButton_android_insetBottom, 0);
        this.f858g = typedArray.getDimensionPixelSize(C0101a.C0110i.MaterialButton_cornerRadius, 0);
        this.f859h = typedArray.getDimensionPixelSize(C0101a.C0110i.MaterialButton_strokeWidth, 0);
        this.f860i = C0131c.m25463a(typedArray.getInt(C0101a.C0110i.MaterialButton_backgroundTintMode, -1), PorterDuff.Mode.SRC_IN);
        this.f861j = MaterialResources.m25514a(this.f853b.getContext(), typedArray, C0101a.C0110i.MaterialButton_backgroundTint);
        this.f862k = MaterialResources.m25514a(this.f853b.getContext(), typedArray, C0101a.C0110i.MaterialButton_strokeColor);
        this.f863l = MaterialResources.m25514a(this.f853b.getContext(), typedArray, C0101a.C0110i.MaterialButton_rippleColor);
        this.f864m.setStyle(Paint.Style.STROKE);
        this.f864m.setStrokeWidth(this.f859h);
        Paint paint = this.f864m;
        ColorStateList colorStateList = this.f862k;
        if (colorStateList != null) {
            i = colorStateList.getColorForState(this.f853b.getDrawableState(), 0);
        }
        paint.setColor(i);
        int g = ViewCompat.m23669g(this.f853b);
        int paddingTop = this.f853b.getPaddingTop();
        int h = ViewCompat.m23667h(this.f853b);
        int paddingBottom = this.f853b.getPaddingBottom();
        this.f853b.setInternalBackground(f852a ? m25601k() : m25603i());
        ViewCompat.m23697a(this.f853b, g + this.f854c, paddingTop + this.f856e, h + this.f855d, paddingBottom + this.f857f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m25622a() {
        this.f874w = true;
        this.f853b.setSupportBackgroundTintList(this.f861j);
        this.f853b.setSupportBackgroundTintMode(this.f860i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public boolean m25614b() {
        return this.f874w;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m25617a(Canvas canvas) {
        if (canvas != null && this.f862k != null && this.f859h > 0) {
            this.f865n.set(this.f853b.getBackground().getBounds());
            this.f866o.set(this.f865n.left + (this.f859h / 2.0f) + this.f854c, this.f865n.top + (this.f859h / 2.0f) + this.f856e, (this.f865n.right - (this.f859h / 2.0f)) - this.f855d, (this.f865n.bottom - (this.f859h / 2.0f)) - this.f857f);
            float f = this.f858g - (this.f859h / 2.0f);
            canvas.drawRoundRect(this.f866o, f, f, this.f864m);
        }
    }

    /* renamed from: i */
    private Drawable m25603i() {
        this.f867p = new GradientDrawable();
        this.f867p.setCornerRadius(this.f858g + 1.0E-5f);
        this.f867p.setColor(-1);
        this.f868q = DrawableCompat.m24188g(this.f867p);
        DrawableCompat.m24199a(this.f868q, this.f861j);
        PorterDuff.Mode mode = this.f860i;
        if (mode != null) {
            DrawableCompat.m24196a(this.f868q, mode);
        }
        this.f869r = new GradientDrawable();
        this.f869r.setCornerRadius(this.f858g + 1.0E-5f);
        this.f869r.setColor(-1);
        this.f870s = DrawableCompat.m24188g(this.f869r);
        DrawableCompat.m24199a(this.f870s, this.f863l);
        return m25615a(new LayerDrawable(new Drawable[]{this.f868q, this.f870s}));
    }

    /* renamed from: a */
    private InsetDrawable m25615a(Drawable drawable) {
        return new InsetDrawable(drawable, this.f854c, this.f856e, this.f855d, this.f857f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m25619a(ColorStateList colorStateList) {
        if (this.f861j != colorStateList) {
            this.f861j = colorStateList;
            if (f852a) {
                m25602j();
                return;
            }
            Drawable drawable = this.f868q;
            if (drawable != null) {
                DrawableCompat.m24199a(drawable, this.f861j);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public ColorStateList m25611c() {
        return this.f861j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m25616a(PorterDuff.Mode mode) {
        PorterDuff.Mode mode2;
        if (this.f860i != mode) {
            this.f860i = mode;
            if (f852a) {
                m25602j();
                return;
            }
            Drawable drawable = this.f868q;
            if (drawable != null && (mode2 = this.f860i) != null) {
                DrawableCompat.m24196a(drawable, mode2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public PorterDuff.Mode m25608d() {
        return this.f860i;
    }

    /* renamed from: j */
    private void m25602j() {
        GradientDrawable gradientDrawable = this.f871t;
        if (gradientDrawable != null) {
            DrawableCompat.m24199a(gradientDrawable, this.f861j);
            PorterDuff.Mode mode = this.f860i;
            if (mode != null) {
                DrawableCompat.m24196a(this.f871t, mode);
            }
        }
    }

    @TargetApi(21)
    /* renamed from: k */
    private Drawable m25601k() {
        this.f871t = new GradientDrawable();
        this.f871t.setCornerRadius(this.f858g + 1.0E-5f);
        this.f871t.setColor(-1);
        m25602j();
        this.f872u = new GradientDrawable();
        this.f872u.setCornerRadius(this.f858g + 1.0E-5f);
        this.f872u.setColor(0);
        this.f872u.setStroke(this.f859h, this.f862k);
        InsetDrawable a = m25615a(new LayerDrawable(new Drawable[]{this.f871t, this.f872u}));
        this.f873v = new GradientDrawable();
        this.f873v.setCornerRadius(this.f858g + 1.0E-5f);
        this.f873v.setColor(-1);
        return new MaterialButtonBackgroundDrawable(RippleUtils.m25511a(this.f863l), a, this.f873v);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m25620a(int i, int i2) {
        GradientDrawable gradientDrawable = this.f873v;
        if (gradientDrawable != null) {
            gradientDrawable.setBounds(this.f854c, this.f856e, i2 - this.f855d, i - this.f857f);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m25621a(int i) {
        GradientDrawable gradientDrawable;
        GradientDrawable gradientDrawable2;
        if (f852a && (gradientDrawable2 = this.f871t) != null) {
            gradientDrawable2.setColor(i);
        } else if (!f852a && (gradientDrawable = this.f867p) != null) {
            gradientDrawable.setColor(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m25612b(ColorStateList colorStateList) {
        Drawable drawable;
        if (this.f863l != colorStateList) {
            this.f863l = colorStateList;
            if (f852a && (this.f853b.getBackground() instanceof RippleDrawable)) {
                ((RippleDrawable) this.f853b.getBackground()).setColor(colorStateList);
            } else if (!f852a && (drawable = this.f870s) != null) {
                DrawableCompat.m24199a(drawable, colorStateList);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public ColorStateList m25607e() {
        return this.f863l;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m25609c(ColorStateList colorStateList) {
        if (this.f862k != colorStateList) {
            this.f862k = colorStateList;
            Paint paint = this.f864m;
            int i = 0;
            if (colorStateList != null) {
                i = colorStateList.getColorForState(this.f853b.getDrawableState(), 0);
            }
            paint.setColor(i);
            m25600l();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public ColorStateList m25606f() {
        return this.f862k;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m25613b(int i) {
        if (this.f859h != i) {
            this.f859h = i;
            this.f864m.setStrokeWidth(i);
            m25600l();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public int m25605g() {
        return this.f859h;
    }

    /* renamed from: l */
    private void m25600l() {
        if (f852a && this.f872u != null) {
            this.f853b.setInternalBackground(m25601k());
        } else if (!f852a) {
            this.f853b.invalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m25610c(int i) {
        GradientDrawable gradientDrawable;
        if (this.f858g != i) {
            this.f858g = i;
            if (f852a && this.f871t != null && this.f872u != null && this.f873v != null) {
                if (Build.VERSION.SDK_INT == 21) {
                    float f = i + 1.0E-5f;
                    m25598n().setCornerRadius(f);
                    m25599m().setCornerRadius(f);
                }
                float f2 = i + 1.0E-5f;
                this.f871t.setCornerRadius(f2);
                this.f872u.setCornerRadius(f2);
                this.f873v.setCornerRadius(f2);
            } else if (!f852a && (gradientDrawable = this.f867p) != null && this.f869r != null) {
                float f3 = i + 1.0E-5f;
                gradientDrawable.setCornerRadius(f3);
                this.f869r.setCornerRadius(f3);
                this.f853b.invalidate();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public int m25604h() {
        return this.f858g;
    }

    /* renamed from: m */
    private GradientDrawable m25599m() {
        if (!f852a || this.f853b.getBackground() == null) {
            return null;
        }
        return (GradientDrawable) ((LayerDrawable) ((InsetDrawable) ((RippleDrawable) this.f853b.getBackground()).getDrawable(0)).getDrawable()).getDrawable(1);
    }

    /* renamed from: n */
    private GradientDrawable m25598n() {
        if (!f852a || this.f853b.getBackground() == null) {
            return null;
        }
        return (GradientDrawable) ((LayerDrawable) ((InsetDrawable) ((RippleDrawable) this.f853b.getBackground()).getDrawable(0)).getDrawable()).getDrawable(0);
    }
}

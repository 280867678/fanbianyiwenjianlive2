package android.support.design.p016b;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.support.design.C0101a;
import android.support.design.internal.C0131c;
import android.support.design.internal.ThemeEnforcement;
import android.support.design.p020e.MaterialResources;
import android.support.p025v4.graphics.drawable.DrawableCompat;
import android.support.p025v4.view.ViewCompat;
import android.support.p025v4.widget.TextViewCompat;
import android.support.p036v7.p039c.p040a.AppCompatResources;
import android.support.p036v7.widget.AppCompatButton;
import android.util.AttributeSet;
import android.util.Log;

/* renamed from: android.support.design.b.a */
/* loaded from: classes.dex */
public class MaterialButton extends AppCompatButton {

    /* renamed from: b */
    private final MaterialButtonHelper f844b;

    /* renamed from: c */
    private int f845c;

    /* renamed from: d */
    private PorterDuff.Mode f846d;

    /* renamed from: e */
    private ColorStateList f847e;

    /* renamed from: f */
    private Drawable f848f;

    /* renamed from: g */
    private int f849g;

    /* renamed from: h */
    private int f850h;

    /* renamed from: i */
    private int f851i;

    public MaterialButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C0101a.C0103b.materialButtonStyle);
    }

    public MaterialButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        TypedArray a = ThemeEnforcement.m25469a(context, attributeSet, C0101a.C0110i.MaterialButton, i, C0101a.C0109h.Widget_MaterialComponents_Button, new int[0]);
        this.f845c = a.getDimensionPixelSize(C0101a.C0110i.MaterialButton_iconPadding, 0);
        this.f846d = C0131c.m25463a(a.getInt(C0101a.C0110i.MaterialButton_iconTintMode, -1), PorterDuff.Mode.SRC_IN);
        this.f847e = MaterialResources.m25514a(getContext(), a, C0101a.C0110i.MaterialButton_iconTint);
        this.f848f = MaterialResources.m25513b(getContext(), a, C0101a.C0110i.MaterialButton_icon);
        this.f851i = a.getInteger(C0101a.C0110i.MaterialButton_iconGravity, 1);
        this.f849g = a.getDimensionPixelSize(C0101a.C0110i.MaterialButton_iconSize, 0);
        this.f844b = new MaterialButtonHelper(this);
        this.f844b.m25618a(a);
        a.recycle();
        setCompoundDrawablePadding(this.f845c);
        m25624b();
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (Build.VERSION.SDK_INT < 21 && m25623c()) {
            this.f844b.m25617a(canvas);
        }
    }

    @Override // android.support.p036v7.widget.AppCompatButton, android.support.p025v4.view.TintableBackgroundView
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        if (m25623c()) {
            this.f844b.m25619a(colorStateList);
        } else if (this.f844b != null) {
            super.setSupportBackgroundTintList(colorStateList);
        }
    }

    @Override // android.support.p036v7.widget.AppCompatButton, android.support.p025v4.view.TintableBackgroundView
    public ColorStateList getSupportBackgroundTintList() {
        if (m25623c()) {
            return this.f844b.m25611c();
        }
        return super.getSupportBackgroundTintList();
    }

    @Override // android.support.p036v7.widget.AppCompatButton, android.support.p025v4.view.TintableBackgroundView
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        if (m25623c()) {
            this.f844b.m25616a(mode);
        } else if (this.f844b != null) {
            super.setSupportBackgroundTintMode(mode);
        }
    }

    @Override // android.support.p036v7.widget.AppCompatButton, android.support.p025v4.view.TintableBackgroundView
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        if (m25623c()) {
            return this.f844b.m25608d();
        }
        return super.getSupportBackgroundTintMode();
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        setSupportBackgroundTintList(colorStateList);
    }

    @Override // android.view.View
    public ColorStateList getBackgroundTintList() {
        return getSupportBackgroundTintList();
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        setSupportBackgroundTintMode(mode);
    }

    @Override // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return getSupportBackgroundTintMode();
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        if (m25623c()) {
            this.f844b.m25621a(i);
        } else {
            super.setBackgroundColor(i);
        }
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.support.p036v7.widget.AppCompatButton, android.view.View
    public void setBackgroundResource(int i) {
        setBackgroundDrawable(i != 0 ? AppCompatResources.m23187b(getContext(), i) : null);
    }

    @Override // android.support.p036v7.widget.AppCompatButton, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (!m25623c()) {
            super.setBackgroundDrawable(drawable);
        } else if (drawable != getBackground()) {
            Log.i("MaterialButton", "Setting a custom background is not supported.");
            this.f844b.m25622a();
            super.setBackgroundDrawable(drawable);
        } else {
            getBackground().setState(drawable.getState());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p036v7.widget.AppCompatButton, android.widget.TextView, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        MaterialButtonHelper cVar;
        super.onLayout(z, i, i2, i3, i4);
        if (Build.VERSION.SDK_INT == 21 && (cVar = this.f844b) != null) {
            cVar.m25620a(i4 - i2, i3 - i);
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.f848f != null && this.f851i == 2) {
            int measureText = (int) getPaint().measureText(getText().toString());
            int i3 = this.f849g;
            if (i3 == 0) {
                i3 = this.f848f.getIntrinsicWidth();
            }
            int measuredWidth = (((((getMeasuredWidth() - measureText) - ViewCompat.m23667h(this)) - i3) - this.f845c) - ViewCompat.m23669g(this)) / 2;
            if (m25625a()) {
                measuredWidth = -measuredWidth;
            }
            if (this.f850h != measuredWidth) {
                this.f850h = measuredWidth;
                m25624b();
            }
        }
    }

    /* renamed from: a */
    private boolean m25625a() {
        return ViewCompat.m23671f(this) == 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setInternalBackground(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    public void setIconPadding(int i) {
        if (this.f845c != i) {
            this.f845c = i;
            setCompoundDrawablePadding(i);
        }
    }

    public int getIconPadding() {
        return this.f845c;
    }

    public void setIconSize(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("iconSize cannot be less than 0");
        } else if (this.f849g != i) {
            this.f849g = i;
            m25624b();
        }
    }

    public int getIconSize() {
        return this.f849g;
    }

    public void setIcon(Drawable drawable) {
        if (this.f848f != drawable) {
            this.f848f = drawable;
            m25624b();
        }
    }

    public void setIconResource(int i) {
        setIcon(i != 0 ? AppCompatResources.m23187b(getContext(), i) : null);
    }

    public Drawable getIcon() {
        return this.f848f;
    }

    public void setIconTint(ColorStateList colorStateList) {
        if (this.f847e != colorStateList) {
            this.f847e = colorStateList;
            m25624b();
        }
    }

    public void setIconTintResource(int i) {
        setIconTint(AppCompatResources.m23189a(getContext(), i));
    }

    public ColorStateList getIconTint() {
        return this.f847e;
    }

    public void setIconTintMode(PorterDuff.Mode mode) {
        if (this.f846d != mode) {
            this.f846d = mode;
            m25624b();
        }
    }

    public PorterDuff.Mode getIconTintMode() {
        return this.f846d;
    }

    /* renamed from: b */
    private void m25624b() {
        Drawable drawable = this.f848f;
        if (drawable != null) {
            this.f848f = drawable.mutate();
            DrawableCompat.m24199a(this.f848f, this.f847e);
            PorterDuff.Mode mode = this.f846d;
            if (mode != null) {
                DrawableCompat.m24196a(this.f848f, mode);
            }
            int i = this.f849g;
            if (i == 0) {
                i = this.f848f.getIntrinsicWidth();
            }
            int i2 = this.f849g;
            if (i2 == 0) {
                i2 = this.f848f.getIntrinsicHeight();
            }
            Drawable drawable2 = this.f848f;
            int i3 = this.f850h;
            drawable2.setBounds(i3, 0, i + i3, i2);
        }
        TextViewCompat.m23464a(this, this.f848f, null, null, null);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (m25623c()) {
            this.f844b.m25612b(colorStateList);
        }
    }

    public void setRippleColorResource(int i) {
        if (m25623c()) {
            setRippleColor(AppCompatResources.m23189a(getContext(), i));
        }
    }

    public ColorStateList getRippleColor() {
        if (m25623c()) {
            return this.f844b.m25607e();
        }
        return null;
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        if (m25623c()) {
            this.f844b.m25609c(colorStateList);
        }
    }

    public void setStrokeColorResource(int i) {
        if (m25623c()) {
            setStrokeColor(AppCompatResources.m23189a(getContext(), i));
        }
    }

    public ColorStateList getStrokeColor() {
        if (m25623c()) {
            return this.f844b.m25606f();
        }
        return null;
    }

    public void setStrokeWidth(int i) {
        if (m25623c()) {
            this.f844b.m25613b(i);
        }
    }

    public void setStrokeWidthResource(int i) {
        if (m25623c()) {
            setStrokeWidth(getResources().getDimensionPixelSize(i));
        }
    }

    public int getStrokeWidth() {
        if (m25623c()) {
            return this.f844b.m25605g();
        }
        return 0;
    }

    public void setCornerRadius(int i) {
        if (m25623c()) {
            this.f844b.m25610c(i);
        }
    }

    public void setCornerRadiusResource(int i) {
        if (m25623c()) {
            setCornerRadius(getResources().getDimensionPixelSize(i));
        }
    }

    public int getCornerRadius() {
        if (m25623c()) {
            return this.f844b.m25604h();
        }
        return 0;
    }

    public int getIconGravity() {
        return this.f851i;
    }

    public void setIconGravity(int i) {
        this.f851i = i;
    }

    /* renamed from: c */
    private boolean m25623c() {
        MaterialButtonHelper cVar = this.f844b;
        return cVar != null && !cVar.m25614b();
    }
}

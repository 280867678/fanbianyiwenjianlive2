package skin.support.widget;

import a.b.a.l0;
import a.b.a.p;
import android.annotation.TargetApi;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.TextView;
import j.a.b;
import j.a.e.a.d;

/* compiled from: SkinCompatTextHelperV17.java */
@l0(17)
@TargetApi(17)
/* loaded from: classes.dex */
public class i extends h {

    /* renamed from: j  reason: collision with root package name */
    private int f13317j = 0;

    /* renamed from: k  reason: collision with root package name */
    private int f13318k = 0;

    public i(TextView textView) {
        super(textView);
    }

    @Override // skin.support.widget.h
    public void a(AttributeSet attributeSet, int i2) {
        TypedArray obtainStyledAttributes = this.f13310b.getContext().obtainStyledAttributes(attributeSet, b.l.SkinCompatTextHelper, i2, 0);
        if (obtainStyledAttributes.hasValue(b.l.SkinCompatTextHelper_android_drawableStart)) {
            this.f13317j = obtainStyledAttributes.getResourceId(b.l.SkinCompatTextHelper_android_drawableStart, 0);
            this.f13317j = c.a(this.f13317j);
        }
        if (obtainStyledAttributes.hasValue(b.l.SkinCompatTextHelper_android_drawableEnd)) {
            this.f13318k = obtainStyledAttributes.getResourceId(b.l.SkinCompatTextHelper_android_drawableEnd, 0);
            this.f13318k = c.a(this.f13318k);
        }
        obtainStyledAttributes.recycle();
        super.a(attributeSet, i2);
    }

    @Override // skin.support.widget.h
    protected void b() {
        this.f13314f = c.a(this.f13314f);
        Drawable drawable = null;
        Drawable d2 = this.f13314f != 0 ? d.d(this.f13310b.getContext(), this.f13314f) : null;
        this.f13316h = c.a(this.f13316h);
        Drawable d3 = this.f13316h != 0 ? d.d(this.f13310b.getContext(), this.f13316h) : null;
        this.f13315g = c.a(this.f13315g);
        drawable = this.f13315g != 0 ? d.d(this.f13310b.getContext(), this.f13315g) : null;
        this.f13313e = c.a(this.f13313e);
        Drawable d4 = this.f13313e != 0 ? d.d(this.f13310b.getContext(), this.f13313e) : null;
        Drawable d5 = this.f13317j != 0 ? d.d(this.f13310b.getContext(), this.f13317j) : null;
        if (d5 != null) {
            d2 = d5;
        }
        if (this.f13318k != 0) {
            drawable = d.d(this.f13310b.getContext(), this.f13318k);
        }
        if (drawable == null) {
        }
        if (this.f13314f != 0 || this.f13316h != 0 || this.f13315g != 0 || this.f13313e != 0 || this.f13317j != 0 || this.f13318k != 0) {
            this.f13310b.setCompoundDrawablesWithIntrinsicBounds(d2, d3, drawable, d4);
        }
    }

    @Override // skin.support.widget.h
    public void a(@p int i2, @p int i3, @p int i4, @p int i5) {
        this.f13317j = i2;
        this.f13316h = i3;
        this.f13318k = i4;
        this.f13313e = i5;
        b();
    }
}

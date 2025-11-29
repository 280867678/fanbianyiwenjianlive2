package skin.support.widget;

import a.b.a.p;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.TextView;
import j.a.b;
import j.a.e.a.d;

/* compiled from: SkinCompatTextHelper.java */
/* loaded from: classes.dex */
public class h extends c {

    /* renamed from: i  reason: collision with root package name */
    private static final String f13309i = "h";

    /* renamed from: b  reason: collision with root package name */
    final TextView f13310b;

    /* renamed from: c  reason: collision with root package name */
    private int f13311c = 0;

    /* renamed from: d  reason: collision with root package name */
    private int f13312d = 0;

    /* renamed from: e  reason: collision with root package name */
    protected int f13313e = 0;

    /* renamed from: f  reason: collision with root package name */
    protected int f13314f = 0;

    /* renamed from: g  reason: collision with root package name */
    protected int f13315g = 0;

    /* renamed from: h  reason: collision with root package name */
    protected int f13316h = 0;

    public h(TextView textView) {
        this.f13310b = textView;
    }

    public static h a(TextView textView) {
        if (Build.VERSION.SDK_INT >= 17) {
            return new i(textView);
        }
        return new h(textView);
    }

    private void e() {
        this.f13312d = c.a(this.f13312d);
        int i2 = this.f13312d;
        if (i2 != b.d.abc_hint_foreground_material_light && i2 != 0) {
            try {
                this.f13310b.setHintTextColor(d.b(this.f13310b.getContext(), this.f13312d));
            } catch (Exception unused) {
            }
        }
    }

    private void f() {
        this.f13311c = c.a(this.f13311c);
        int i2 = this.f13311c;
        if (i2 != b.d.abc_primary_text_disable_only_material_light && i2 != b.d.abc_secondary_text_material_light && i2 != 0) {
            try {
                this.f13310b.setTextColor(d.b(this.f13310b.getContext(), this.f13311c));
            } catch (Exception unused) {
            }
        }
    }

    public void b(@p int i2, @p int i3, @p int i4, @p int i5) {
        this.f13314f = i2;
        this.f13316h = i3;
        this.f13315g = i4;
        this.f13313e = i5;
        c();
    }

    protected void c() {
        this.f13314f = c.a(this.f13314f);
        Drawable drawable = null;
        Drawable d2 = this.f13314f != 0 ? d.d(this.f13310b.getContext(), this.f13314f) : null;
        this.f13316h = c.a(this.f13316h);
        Drawable d3 = this.f13316h != 0 ? d.d(this.f13310b.getContext(), this.f13316h) : null;
        this.f13315g = c.a(this.f13315g);
        Drawable d4 = this.f13315g != 0 ? d.d(this.f13310b.getContext(), this.f13315g) : null;
        this.f13313e = c.a(this.f13313e);
        if (this.f13313e != 0) {
            drawable = d.d(this.f13310b.getContext(), this.f13313e);
        }
        if (this.f13314f != 0 || this.f13316h != 0 || this.f13315g != 0 || this.f13313e != 0) {
            this.f13310b.setCompoundDrawablesWithIntrinsicBounds(d2, d3, d4, drawable);
        }
    }

    public int d() {
        return this.f13311c;
    }

    public void a(AttributeSet attributeSet, int i2) {
        Context context = this.f13310b.getContext();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, b.l.SkinCompatTextHelper, i2, 0);
        int resourceId = obtainStyledAttributes.getResourceId(b.l.SkinCompatTextHelper_android_textAppearance, 0);
        if (obtainStyledAttributes.hasValue(b.l.SkinCompatTextHelper_android_drawableLeft)) {
            this.f13314f = obtainStyledAttributes.getResourceId(b.l.SkinCompatTextHelper_android_drawableLeft, 0);
        }
        if (obtainStyledAttributes.hasValue(b.l.SkinCompatTextHelper_android_drawableTop)) {
            this.f13316h = obtainStyledAttributes.getResourceId(b.l.SkinCompatTextHelper_android_drawableTop, 0);
        }
        if (obtainStyledAttributes.hasValue(b.l.SkinCompatTextHelper_android_drawableRight)) {
            this.f13315g = obtainStyledAttributes.getResourceId(b.l.SkinCompatTextHelper_android_drawableRight, 0);
        }
        if (obtainStyledAttributes.hasValue(b.l.SkinCompatTextHelper_android_drawableBottom)) {
            this.f13313e = obtainStyledAttributes.getResourceId(b.l.SkinCompatTextHelper_android_drawableBottom, 0);
        }
        obtainStyledAttributes.recycle();
        if (resourceId != 0) {
            TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(resourceId, b.l.SkinTextAppearance);
            if (obtainStyledAttributes2.hasValue(b.l.SkinTextAppearance_android_textColor)) {
                this.f13311c = obtainStyledAttributes2.getResourceId(b.l.SkinTextAppearance_android_textColor, 0);
            }
            if (obtainStyledAttributes2.hasValue(b.l.SkinTextAppearance_android_textColorHint)) {
                this.f13312d = obtainStyledAttributes2.getResourceId(b.l.SkinTextAppearance_android_textColorHint, 0);
            }
            obtainStyledAttributes2.recycle();
        }
        TypedArray obtainStyledAttributes3 = context.obtainStyledAttributes(attributeSet, b.l.SkinTextAppearance, i2, 0);
        if (obtainStyledAttributes3.hasValue(b.l.SkinTextAppearance_android_textColor)) {
            this.f13311c = obtainStyledAttributes3.getResourceId(b.l.SkinTextAppearance_android_textColor, 0);
        }
        if (obtainStyledAttributes3.hasValue(b.l.SkinTextAppearance_android_textColorHint)) {
            this.f13312d = obtainStyledAttributes3.getResourceId(b.l.SkinTextAppearance_android_textColorHint, 0);
        }
        obtainStyledAttributes3.recycle();
        a();
    }

    protected void b() {
        c();
    }

    public void a(Context context, int i2) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i2, b.l.SkinTextAppearance);
        if (obtainStyledAttributes.hasValue(b.l.SkinTextAppearance_android_textColor)) {
            this.f13311c = obtainStyledAttributes.getResourceId(b.l.SkinTextAppearance_android_textColor, 0);
        }
        if (obtainStyledAttributes.hasValue(b.l.SkinTextAppearance_android_textColorHint)) {
            this.f13312d = obtainStyledAttributes.getResourceId(b.l.SkinTextAppearance_android_textColorHint, 0);
        }
        obtainStyledAttributes.recycle();
        f();
        e();
    }

    public void a(@p int i2, @p int i3, @p int i4, @p int i5) {
        this.f13314f = i2;
        this.f13316h = i3;
        this.f13315g = i4;
        this.f13313e = i5;
        b();
    }

    @Override // skin.support.widget.c
    public void a() {
        b();
        f();
        e();
    }
}

package skin.support.widget;

import a.b.a.p;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.support.v7.widget.AppCompatMultiAutoCompleteTextView;
import android.util.AttributeSet;
import android.widget.TextView;
import j.a.b;
import j.a.e.a.d;

/* loaded from: classes.dex */
public class SkinCompatMultiAutoCompleteTextView extends AppCompatMultiAutoCompleteTextView implements g {

    /* renamed from: g  reason: collision with root package name */
    private static final int[] f13275g = {16843126};

    /* renamed from: d  reason: collision with root package name */
    private int f13276d;

    /* renamed from: e  reason: collision with root package name */
    private h f13277e;

    /* renamed from: f  reason: collision with root package name */
    private a f13278f;

    public SkinCompatMultiAutoCompleteTextView(Context context) {
        this(context, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void b() {
        Drawable d2;
        this.f13276d = c.a(this.f13276d);
        if (this.f13276d != 0 && (d2 = d.d(getContext(), this.f13276d)) != null) {
            setDropDownBackgroundDrawable(d2);
        }
    }

    @Override // skin.support.widget.g
    public void a() {
        a aVar = this.f13278f;
        if (aVar != null) {
            aVar.a();
        }
        h hVar = this.f13277e;
        if (hVar != null) {
            hVar.a();
        }
        b();
    }

    public void setBackgroundResource(@p int i2) {
        SkinCompatMultiAutoCompleteTextView.super.setBackgroundResource(i2);
        a aVar = this.f13278f;
        if (aVar != null) {
            aVar.b(i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(@p int i2, @p int i3, @p int i4, @p int i5) {
        SkinCompatMultiAutoCompleteTextView.super.setCompoundDrawablesRelativeWithIntrinsicBounds(i2, i3, i4, i5);
        h hVar = this.f13277e;
        if (hVar != null) {
            hVar.a(i2, i3, i4, i5);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setCompoundDrawablesWithIntrinsicBounds(@p int i2, @p int i3, @p int i4, @p int i5) {
        SkinCompatMultiAutoCompleteTextView.super.setCompoundDrawablesWithIntrinsicBounds(i2, i3, i4, i5);
        h hVar = this.f13277e;
        if (hVar != null) {
            hVar.b(i2, i3, i4, i5);
        }
    }

    public void setDropDownBackgroundResource(@p int i2) {
        SkinCompatMultiAutoCompleteTextView.super.setDropDownBackgroundResource(i2);
        this.f13276d = i2;
        b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setTextAppearance(int i2) {
        setTextAppearance(getContext(), i2);
    }

    public SkinCompatMultiAutoCompleteTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, b.C0344b.editTextStyle);
    }

    public void setTextAppearance(Context context, int i2) {
        SkinCompatMultiAutoCompleteTextView.super.setTextAppearance(context, i2);
        h hVar = this.f13277e;
        if (hVar != null) {
            hVar.a(context, i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SkinCompatMultiAutoCompleteTextView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f13276d = 0;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f13275g, i2, 0);
        if (obtainStyledAttributes.hasValue(0)) {
            this.f13276d = obtainStyledAttributes.getResourceId(0, 0);
        }
        obtainStyledAttributes.recycle();
        b();
        this.f13278f = new a(this);
        this.f13278f.a(attributeSet, i2);
        this.f13277e = h.a((TextView) this);
        this.f13277e.a(attributeSet, i2);
    }
}

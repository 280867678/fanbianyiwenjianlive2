package skin.support.widget;

import a.b.a.p;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.support.v7.widget.AppCompatAutoCompleteTextView;
import android.util.AttributeSet;
import android.widget.TextView;
import j.a.b;
import j.a.e.a.d;

/* loaded from: classes.dex */
public class SkinCompatAutoCompleteTextView extends AppCompatAutoCompleteTextView implements g {

    /* renamed from: g  reason: collision with root package name */
    private static final int[] f13254g = {16843126};

    /* renamed from: d  reason: collision with root package name */
    private int f13255d;

    /* renamed from: e  reason: collision with root package name */
    private h f13256e;

    /* renamed from: f  reason: collision with root package name */
    private a f13257f;

    public SkinCompatAutoCompleteTextView(Context context) {
        this(context, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void b() {
        Drawable d2;
        this.f13255d = c.a(this.f13255d);
        if (this.f13255d != 0 && (d2 = d.d(getContext(), this.f13255d)) != null) {
            setDropDownBackgroundDrawable(d2);
        }
    }

    @Override // skin.support.widget.g
    public void a() {
        a aVar = this.f13257f;
        if (aVar != null) {
            aVar.a();
        }
        h hVar = this.f13256e;
        if (hVar != null) {
            hVar.a();
        }
        b();
    }

    public void setBackgroundResource(@p int i2) {
        SkinCompatAutoCompleteTextView.super.setBackgroundResource(i2);
        a aVar = this.f13257f;
        if (aVar != null) {
            aVar.b(i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(@p int i2, @p int i3, @p int i4, @p int i5) {
        SkinCompatAutoCompleteTextView.super.setCompoundDrawablesRelativeWithIntrinsicBounds(i2, i3, i4, i5);
        h hVar = this.f13256e;
        if (hVar != null) {
            hVar.a(i2, i3, i4, i5);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setCompoundDrawablesWithIntrinsicBounds(@p int i2, @p int i3, @p int i4, @p int i5) {
        SkinCompatAutoCompleteTextView.super.setCompoundDrawablesWithIntrinsicBounds(i2, i3, i4, i5);
        h hVar = this.f13256e;
        if (hVar != null) {
            hVar.b(i2, i3, i4, i5);
        }
    }

    public void setDropDownBackgroundResource(@p int i2) {
        SkinCompatAutoCompleteTextView.super.setDropDownBackgroundResource(i2);
        this.f13255d = i2;
        b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setTextAppearance(int i2) {
        setTextAppearance(getContext(), i2);
    }

    public SkinCompatAutoCompleteTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, b.C0344b.autoCompleteTextViewStyle);
    }

    public void setTextAppearance(Context context, int i2) {
        SkinCompatAutoCompleteTextView.super.setTextAppearance(context, i2);
        h hVar = this.f13256e;
        if (hVar != null) {
            hVar.a(context, i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SkinCompatAutoCompleteTextView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f13255d = 0;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f13254g, i2, 0);
        if (obtainStyledAttributes.hasValue(0)) {
            this.f13255d = obtainStyledAttributes.getResourceId(0, 0);
        }
        obtainStyledAttributes.recycle();
        b();
        this.f13257f = new a(this);
        this.f13257f.a(attributeSet, i2);
        this.f13256e = h.a((TextView) this);
        this.f13256e.a(attributeSet, i2);
    }
}

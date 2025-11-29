package skin.support.widget;

import a.b.a.p;
import a.b.w.a.a;
import android.content.Context;
import android.support.v7.widget.AppCompatButton;
import android.util.AttributeSet;
import android.widget.TextView;

/* loaded from: classes.dex */
public class SkinCompatButton extends AppCompatButton implements g {

    /* renamed from: c  reason: collision with root package name */
    private h f13258c;

    /* renamed from: d  reason: collision with root package name */
    private a f13259d;

    public SkinCompatButton(Context context) {
        this(context, null);
    }

    @Override // skin.support.widget.g
    public void a() {
        a aVar = this.f13259d;
        if (aVar != null) {
            aVar.a();
        }
        h hVar = this.f13258c;
        if (hVar != null) {
            hVar.a();
        }
    }

    public void setBackgroundResource(@p int i2) {
        SkinCompatButton.super.setBackgroundResource(i2);
        a aVar = this.f13259d;
        if (aVar != null) {
            aVar.b(i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(@p int i2, @p int i3, @p int i4, @p int i5) {
        SkinCompatButton.super.setCompoundDrawablesRelativeWithIntrinsicBounds(i2, i3, i4, i5);
        h hVar = this.f13258c;
        if (hVar != null) {
            hVar.a(i2, i3, i4, i5);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setCompoundDrawablesWithIntrinsicBounds(@p int i2, @p int i3, @p int i4, @p int i5) {
        SkinCompatButton.super.setCompoundDrawablesWithIntrinsicBounds(i2, i3, i4, i5);
        h hVar = this.f13258c;
        if (hVar != null) {
            hVar.b(i2, i3, i4, i5);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setTextAppearance(int i2) {
        setTextAppearance(getContext(), i2);
    }

    public SkinCompatButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, a.b.buttonStyle);
    }

    public void setTextAppearance(Context context, int i2) {
        SkinCompatButton.super.setTextAppearance(context, i2);
        h hVar = this.f13258c;
        if (hVar != null) {
            hVar.a(context, i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SkinCompatButton(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f13259d = new a(this);
        this.f13259d.a(attributeSet, i2);
        this.f13258c = h.a((TextView) this);
        this.f13258c.a(attributeSet, i2);
    }
}

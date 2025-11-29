package skin.support.widget;

import a.b.a.p;
import android.content.Context;
import android.support.v7.widget.AppCompatRadioButton;
import android.util.AttributeSet;
import android.widget.TextView;
import j.a.b;

/* loaded from: classes.dex */
public class SkinCompatRadioButton extends AppCompatRadioButton implements g {

    /* renamed from: c  reason: collision with root package name */
    private h f13280c;

    /* renamed from: d  reason: collision with root package name */
    private b f13281d;

    /* renamed from: e  reason: collision with root package name */
    private a f13282e;

    public SkinCompatRadioButton(Context context) {
        this(context, null);
    }

    @Override // skin.support.widget.g
    public void a() {
        a aVar = this.f13282e;
        if (aVar != null) {
            aVar.a();
        }
        b bVar = this.f13281d;
        if (bVar != null) {
            bVar.a();
        }
        h hVar = this.f13280c;
        if (hVar != null) {
            hVar.a();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setBackgroundResource(int i2) {
        SkinCompatRadioButton.super.setBackgroundResource(i2);
        a aVar = this.f13282e;
        if (aVar != null) {
            aVar.b(i2);
        }
    }

    public void setButtonDrawable(@p int i2) {
        SkinCompatRadioButton.super.setButtonDrawable(i2);
        b bVar = this.f13281d;
        if (bVar != null) {
            bVar.b(i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(@p int i2, @p int i3, @p int i4, @p int i5) {
        SkinCompatRadioButton.super.setCompoundDrawablesRelativeWithIntrinsicBounds(i2, i3, i4, i5);
        h hVar = this.f13280c;
        if (hVar != null) {
            hVar.a(i2, i3, i4, i5);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setCompoundDrawablesWithIntrinsicBounds(@p int i2, @p int i3, @p int i4, @p int i5) {
        SkinCompatRadioButton.super.setCompoundDrawablesWithIntrinsicBounds(i2, i3, i4, i5);
        h hVar = this.f13280c;
        if (hVar != null) {
            hVar.b(i2, i3, i4, i5);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setTextAppearance(int i2) {
        setTextAppearance(getContext(), i2);
    }

    public SkinCompatRadioButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, b.C0344b.radioButtonStyle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setTextAppearance(Context context, int i2) {
        SkinCompatRadioButton.super.setTextAppearance(context, i2);
        h hVar = this.f13280c;
        if (hVar != null) {
            hVar.a(context, i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SkinCompatRadioButton(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f13281d = new b(this);
        this.f13281d.a(attributeSet, i2);
        this.f13280c = h.a((TextView) this);
        this.f13280c.a(attributeSet, i2);
        this.f13282e = new a(this);
        this.f13282e.a(attributeSet, i2);
    }
}

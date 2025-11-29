package skin.support.widget;

import a.b.a.p;
import android.content.Context;
import android.support.v7.widget.AppCompatCheckBox;
import android.util.AttributeSet;
import android.widget.TextView;
import j.a.b;

/* loaded from: classes.dex */
public class SkinCompatCheckBox extends AppCompatCheckBox implements g {

    /* renamed from: b  reason: collision with root package name */
    private b f13260b;

    /* renamed from: c  reason: collision with root package name */
    private h f13261c;

    /* renamed from: d  reason: collision with root package name */
    private a f13262d;

    public SkinCompatCheckBox(Context context) {
        this(context, null);
    }

    @Override // skin.support.widget.g
    public void a() {
        b bVar = this.f13260b;
        if (bVar != null) {
            bVar.a();
        }
        a aVar = this.f13262d;
        if (aVar != null) {
            aVar.a();
        }
        h hVar = this.f13261c;
        if (hVar != null) {
            hVar.a();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setBackgroundResource(@p int i2) {
        SkinCompatCheckBox.super.setBackgroundResource(i2);
        a aVar = this.f13262d;
        if (aVar != null) {
            aVar.b(i2);
        }
    }

    public void setButtonDrawable(@p int i2) {
        SkinCompatCheckBox.super.setButtonDrawable(i2);
        b bVar = this.f13260b;
        if (bVar != null) {
            bVar.b(i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(@p int i2, @p int i3, @p int i4, @p int i5) {
        SkinCompatCheckBox.super.setCompoundDrawablesRelativeWithIntrinsicBounds(i2, i3, i4, i5);
        h hVar = this.f13261c;
        if (hVar != null) {
            hVar.a(i2, i3, i4, i5);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setCompoundDrawablesWithIntrinsicBounds(@p int i2, @p int i3, @p int i4, @p int i5) {
        SkinCompatCheckBox.super.setCompoundDrawablesWithIntrinsicBounds(i2, i3, i4, i5);
        h hVar = this.f13261c;
        if (hVar != null) {
            hVar.b(i2, i3, i4, i5);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setTextAppearance(int i2) {
        setTextAppearance(getContext(), i2);
    }

    public SkinCompatCheckBox(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, b.C0344b.checkboxStyle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setTextAppearance(Context context, int i2) {
        SkinCompatCheckBox.super.setTextAppearance(context, i2);
        h hVar = this.f13261c;
        if (hVar != null) {
            hVar.a(context, i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SkinCompatCheckBox(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f13260b = new b(this);
        this.f13260b.a(attributeSet, i2);
        this.f13262d = new a(this);
        this.f13262d.a(attributeSet, i2);
        this.f13261c = h.a((TextView) this);
        this.f13261c.a(attributeSet, i2);
    }
}

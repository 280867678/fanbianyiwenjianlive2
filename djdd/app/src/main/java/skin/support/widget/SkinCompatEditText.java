package skin.support.widget;

import a.b.a.p;
import a.b.w.a.a;
import android.content.Context;
import android.support.v7.widget.AppCompatEditText;
import android.util.AttributeSet;
import android.widget.TextView;

/* loaded from: classes.dex */
public class SkinCompatEditText extends AppCompatEditText implements g {

    /* renamed from: c  reason: collision with root package name */
    private h f13267c;

    /* renamed from: d  reason: collision with root package name */
    private a f13268d;

    public SkinCompatEditText(Context context) {
        this(context, null);
    }

    @Override // skin.support.widget.g
    public void a() {
        a aVar = this.f13268d;
        if (aVar != null) {
            aVar.a();
        }
        h hVar = this.f13267c;
        if (hVar != null) {
            hVar.a();
        }
    }

    public int getTextColorResId() {
        h hVar = this.f13267c;
        if (hVar != null) {
            return hVar.d();
        }
        return 0;
    }

    public void setBackgroundResource(@p int i2) {
        SkinCompatEditText.super.setBackgroundResource(i2);
        a aVar = this.f13268d;
        if (aVar != null) {
            aVar.b(i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(@p int i2, @p int i3, @p int i4, @p int i5) {
        SkinCompatEditText.super.setCompoundDrawablesRelativeWithIntrinsicBounds(i2, i3, i4, i5);
        h hVar = this.f13267c;
        if (hVar != null) {
            hVar.a(i2, i3, i4, i5);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setCompoundDrawablesWithIntrinsicBounds(@p int i2, @p int i3, @p int i4, @p int i5) {
        SkinCompatEditText.super.setCompoundDrawablesWithIntrinsicBounds(i2, i3, i4, i5);
        h hVar = this.f13267c;
        if (hVar != null) {
            hVar.b(i2, i3, i4, i5);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setTextAppearance(int i2) {
        setTextAppearance(getContext(), i2);
    }

    public SkinCompatEditText(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, a.b.editTextStyle);
    }

    public void setTextAppearance(Context context, int i2) {
        SkinCompatEditText.super.setTextAppearance(context, i2);
        h hVar = this.f13267c;
        if (hVar != null) {
            hVar.a(context, i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SkinCompatEditText(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f13268d = new a(this);
        this.f13268d.a(attributeSet, i2);
        this.f13267c = h.a((TextView) this);
        this.f13267c.a(attributeSet, i2);
    }
}

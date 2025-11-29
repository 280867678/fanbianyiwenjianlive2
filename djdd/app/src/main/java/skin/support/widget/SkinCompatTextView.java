package skin.support.widget;

import a.b.a.p;
import android.content.Context;
import android.support.v7.widget.AppCompatTextView;
import android.util.AttributeSet;
import android.widget.TextView;

/* loaded from: classes.dex */
public class SkinCompatTextView extends AppCompatTextView implements g {

    /* renamed from: d  reason: collision with root package name */
    private h f13288d;

    /* renamed from: e  reason: collision with root package name */
    private a f13289e;

    public SkinCompatTextView(Context context) {
        this(context, null);
    }

    @Override // skin.support.widget.g
    public void a() {
        a aVar = this.f13289e;
        if (aVar != null) {
            aVar.a();
        }
        h hVar = this.f13288d;
        if (hVar != null) {
            hVar.a();
        }
    }

    public void setBackgroundResource(@p int i2) {
        SkinCompatTextView.super.setBackgroundResource(i2);
        a aVar = this.f13289e;
        if (aVar != null) {
            aVar.b(i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(@p int i2, @p int i3, @p int i4, @p int i5) {
        SkinCompatTextView.super.setCompoundDrawablesRelativeWithIntrinsicBounds(i2, i3, i4, i5);
        h hVar = this.f13288d;
        if (hVar != null) {
            hVar.a(i2, i3, i4, i5);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setCompoundDrawablesWithIntrinsicBounds(@p int i2, @p int i3, @p int i4, @p int i5) {
        SkinCompatTextView.super.setCompoundDrawablesWithIntrinsicBounds(i2, i3, i4, i5);
        h hVar = this.f13288d;
        if (hVar != null) {
            hVar.b(i2, i3, i4, i5);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setTextAppearance(int i2) {
        setTextAppearance(getContext(), i2);
    }

    public SkinCompatTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 16842884);
    }

    public void setTextAppearance(Context context, int i2) {
        SkinCompatTextView.super.setTextAppearance(context, i2);
        h hVar = this.f13288d;
        if (hVar != null) {
            hVar.a(context, i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SkinCompatTextView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f13289e = new a(this);
        this.f13289e.a(attributeSet, i2);
        this.f13288d = h.a((TextView) this);
        this.f13288d.a(attributeSet, i2);
    }
}

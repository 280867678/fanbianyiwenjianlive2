package skin.support.widget;

import a.b.a.p;
import android.content.Context;
import android.content.res.TypedArray;
import android.support.v7.widget.AppCompatCheckedTextView;
import android.util.AttributeSet;
import android.widget.TextView;
import j.a.b;
import j.a.e.a.d;

/* loaded from: classes.dex */
public class SkinCompatCheckedTextView extends AppCompatCheckedTextView implements g {

    /* renamed from: f  reason: collision with root package name */
    private static final int[] f13263f = {16843016};

    /* renamed from: c  reason: collision with root package name */
    private int f13264c;

    /* renamed from: d  reason: collision with root package name */
    private h f13265d;

    /* renamed from: e  reason: collision with root package name */
    private a f13266e;

    public SkinCompatCheckedTextView(Context context) {
        this(context, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void b() {
        this.f13264c = c.a(this.f13264c);
        if (this.f13264c != 0) {
            setCheckMarkDrawable(d.d(getContext(), this.f13264c));
        }
    }

    @Override // skin.support.widget.g
    public void a() {
        a aVar = this.f13266e;
        if (aVar != null) {
            aVar.a();
        }
        h hVar = this.f13265d;
        if (hVar != null) {
            hVar.a();
        }
        b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setBackgroundResource(@p int i2) {
        SkinCompatCheckedTextView.super.setBackgroundResource(i2);
        a aVar = this.f13266e;
        if (aVar != null) {
            aVar.b(i2);
        }
    }

    public void setCheckMarkDrawable(@p int i2) {
        this.f13264c = i2;
        b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(@p int i2, @p int i3, @p int i4, @p int i5) {
        SkinCompatCheckedTextView.super.setCompoundDrawablesRelativeWithIntrinsicBounds(i2, i3, i4, i5);
        h hVar = this.f13265d;
        if (hVar != null) {
            hVar.a(i2, i3, i4, i5);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setCompoundDrawablesWithIntrinsicBounds(@p int i2, @p int i3, @p int i4, @p int i5) {
        SkinCompatCheckedTextView.super.setCompoundDrawablesWithIntrinsicBounds(i2, i3, i4, i5);
        h hVar = this.f13265d;
        if (hVar != null) {
            hVar.b(i2, i3, i4, i5);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setTextAppearance(int i2) {
        setTextAppearance(getContext(), i2);
    }

    public SkinCompatCheckedTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, b.C0344b.checkedTextViewStyle);
    }

    public void setTextAppearance(Context context, int i2) {
        SkinCompatCheckedTextView.super.setTextAppearance(context, i2);
        h hVar = this.f13265d;
        if (hVar != null) {
            hVar.a(context, i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SkinCompatCheckedTextView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f13264c = 0;
        this.f13266e = new a(this);
        this.f13266e.a(attributeSet, i2);
        this.f13265d = h.a((TextView) this);
        this.f13265d.a(attributeSet, i2);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f13263f, i2, 0);
        this.f13264c = obtainStyledAttributes.getResourceId(0, 0);
        obtainStyledAttributes.recycle();
        b();
    }
}

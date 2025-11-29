package skin.support.widget;

import a.b.a.p;
import a.b.w.a.a;
import android.content.Context;
import android.support.v7.widget.AppCompatImageButton;
import android.util.AttributeSet;

/* loaded from: classes.dex */
public class SkinCompatImageButton extends AppCompatImageButton implements g {

    /* renamed from: c  reason: collision with root package name */
    private a f13270c;

    /* renamed from: d  reason: collision with root package name */
    private d f13271d;

    public SkinCompatImageButton(Context context) {
        this(context, null);
    }

    @Override // skin.support.widget.g
    public void a() {
        a aVar = this.f13270c;
        if (aVar != null) {
            aVar.a();
        }
        d dVar = this.f13271d;
        if (dVar != null) {
            dVar.a();
        }
    }

    public void setBackgroundResource(@p int i2) {
        SkinCompatImageButton.super.setBackgroundResource(i2);
        a aVar = this.f13270c;
        if (aVar != null) {
            aVar.b(i2);
        }
    }

    public void setImageResource(@p int i2) {
        d dVar = this.f13271d;
        if (dVar != null) {
            dVar.b(i2);
        }
    }

    public SkinCompatImageButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, a.b.imageButtonStyle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SkinCompatImageButton(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f13270c = new a(this);
        this.f13270c.a(attributeSet, i2);
        this.f13271d = new d(this);
        this.f13271d.a(attributeSet, i2);
    }
}

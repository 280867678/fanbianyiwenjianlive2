package skin.support.widget;

import a.b.a.p;
import android.content.Context;
import android.support.v7.widget.AppCompatImageView;
import android.util.AttributeSet;

/* loaded from: classes.dex */
public class SkinCompatImageView extends AppCompatImageView implements g {

    /* renamed from: c  reason: collision with root package name */
    private a f13272c;

    /* renamed from: d  reason: collision with root package name */
    private d f13273d;

    public SkinCompatImageView(Context context) {
        this(context, null);
    }

    @Override // skin.support.widget.g
    public void a() {
        a aVar = this.f13272c;
        if (aVar != null) {
            aVar.a();
        }
        d dVar = this.f13273d;
        if (dVar != null) {
            dVar.a();
        }
    }

    public void setBackgroundResource(@p int i2) {
        SkinCompatImageView.super.setBackgroundResource(i2);
        a aVar = this.f13272c;
        if (aVar != null) {
            aVar.b(i2);
        }
    }

    public void setImageResource(@p int i2) {
        d dVar = this.f13273d;
        if (dVar != null) {
            dVar.b(i2);
        }
    }

    public SkinCompatImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SkinCompatImageView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f13272c = new a(this);
        this.f13272c.a(attributeSet, i2);
        this.f13273d = new d(this);
        this.f13273d.a(attributeSet, i2);
    }
}

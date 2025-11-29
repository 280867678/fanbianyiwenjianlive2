package skin.support.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;

/* loaded from: classes.dex */
public abstract class SkinCompatViewGroup extends ViewGroup implements g {

    /* renamed from: a  reason: collision with root package name */
    private a f13291a;

    public SkinCompatViewGroup(Context context) {
        this(context, null);
    }

    @Override // skin.support.widget.g
    public void a() {
        a aVar = this.f13291a;
        if (aVar != null) {
            aVar.a();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i2) {
        super.setBackgroundResource(i2);
        a aVar = this.f13291a;
        if (aVar != null) {
            aVar.b(i2);
        }
    }

    public SkinCompatViewGroup(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SkinCompatViewGroup(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f13291a = new a(this);
        this.f13291a.a(attributeSet, i2);
    }
}

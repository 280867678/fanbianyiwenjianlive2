package skin.support.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.RelativeLayout;

/* loaded from: classes.dex */
public class SkinCompatRelativeLayout extends RelativeLayout implements g {

    /* renamed from: a  reason: collision with root package name */
    private a f13285a;

    public SkinCompatRelativeLayout(Context context) {
        this(context, null);
    }

    @Override // skin.support.widget.g
    public void a() {
        a aVar = this.f13285a;
        if (aVar != null) {
            aVar.a();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i2) {
        super.setBackgroundResource(i2);
        a aVar = this.f13285a;
        if (aVar != null) {
            aVar.b(i2);
        }
    }

    public SkinCompatRelativeLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SkinCompatRelativeLayout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f13285a = new a(this);
        this.f13285a.a(attributeSet, i2);
    }
}

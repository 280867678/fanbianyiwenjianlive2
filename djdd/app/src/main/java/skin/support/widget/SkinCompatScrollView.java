package skin.support.widget;

import a.b.a.p;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.ScrollView;

/* loaded from: classes.dex */
public class SkinCompatScrollView extends ScrollView implements g {

    /* renamed from: a  reason: collision with root package name */
    private a f13286a;

    public SkinCompatScrollView(Context context) {
        this(context, null);
    }

    @Override // skin.support.widget.g
    public void a() {
        a aVar = this.f13286a;
        if (aVar != null) {
            aVar.a();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(@p int i2) {
        super.setBackgroundResource(i2);
        a aVar = this.f13286a;
        if (aVar != null) {
            aVar.b(i2);
        }
    }

    public SkinCompatScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SkinCompatScrollView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f13286a = new a(this);
        this.f13286a.a(attributeSet, i2);
    }
}

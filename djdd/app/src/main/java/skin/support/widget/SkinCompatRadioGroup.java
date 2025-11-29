package skin.support.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.RadioGroup;

/* loaded from: classes.dex */
public class SkinCompatRadioGroup extends RadioGroup implements g {

    /* renamed from: a  reason: collision with root package name */
    private a f13283a;

    public SkinCompatRadioGroup(Context context) {
        this(context, null);
    }

    @Override // skin.support.widget.g
    public void a() {
        a aVar = this.f13283a;
        if (aVar != null) {
            aVar.a();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i2) {
        super.setBackgroundResource(i2);
        a aVar = this.f13283a;
        if (aVar != null) {
            aVar.b(i2);
        }
    }

    public SkinCompatRadioGroup(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f13283a = new a(this);
        this.f13283a.a(attributeSet, 0);
    }
}

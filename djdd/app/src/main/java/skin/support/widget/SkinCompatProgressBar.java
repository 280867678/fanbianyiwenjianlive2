package skin.support.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ProgressBar;

/* loaded from: classes.dex */
public class SkinCompatProgressBar extends ProgressBar implements g {

    /* renamed from: a  reason: collision with root package name */
    private e f13279a;

    public SkinCompatProgressBar(Context context) {
        this(context, null);
    }

    @Override // skin.support.widget.g
    public void a() {
        e eVar = this.f13279a;
        if (eVar != null) {
            eVar.a();
        }
    }

    public SkinCompatProgressBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 16842871);
    }

    public SkinCompatProgressBar(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f13279a = new e(this);
        this.f13279a.a(attributeSet, i2);
    }
}

package skin.support.widget;

import android.content.Context;
import android.support.v7.widget.AppCompatRatingBar;
import android.util.AttributeSet;
import j.a.b;

/* loaded from: classes.dex */
public class SkinCompatRatingBar extends AppCompatRatingBar implements g {

    /* renamed from: b  reason: collision with root package name */
    private e f13284b;

    public SkinCompatRatingBar(Context context) {
        this(context, null);
    }

    @Override // skin.support.widget.g
    public void a() {
        e eVar = this.f13284b;
        if (eVar != null) {
            eVar.a();
        }
    }

    public SkinCompatRatingBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, b.C0344b.ratingBarStyle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SkinCompatRatingBar(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f13284b = new e(this);
        this.f13284b.a(attributeSet, i2);
    }
}

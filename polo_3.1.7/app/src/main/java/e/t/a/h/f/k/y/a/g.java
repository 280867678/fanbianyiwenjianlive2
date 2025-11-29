package e.t.a.h.f.k.y.a;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupHelper;
import e.t.a.h.f.k.y.c.b;
import e.t.a.h.f.k.y.c.c;

/* compiled from: PopupBackgroundView.java */
/* loaded from: classes2.dex */
public class g extends View {

    /* renamed from: b  reason: collision with root package name */
    public BasePopupHelper f13750b;

    public g(Context context) {
        this(context, null);
    }

    public static g b(Context context, BasePopupHelper basePopupHelper) {
        g gVar = new g(context);
        gVar.a(context, basePopupHelper);
        return gVar;
    }

    public final void a(Context context, BasePopupHelper basePopupHelper) {
        if (c.a(basePopupHelper.q())) {
            setVisibility(8);
            return;
        }
        this.f13750b = basePopupHelper;
        setVisibility(0);
        b.a(this, basePopupHelper.q());
    }

    public g(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public g(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
    }

    public void b() {
        BasePopupHelper basePopupHelper = this.f13750b;
        if (basePopupHelper == null) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 16) {
            setBackground(basePopupHelper.q());
        } else {
            setBackgroundDrawable(basePopupHelper.q());
        }
    }

    public void a() {
        this.f13750b = null;
    }
}

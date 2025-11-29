package p067e.p304t.p305a.p316h.p328f.p352k.p423y.p424a;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import com.slzhibo.library.p018ui.view.widget.pop.basepopup.BasePopupHelper;
import p067e.p304t.p305a.p316h.p328f.p352k.p423y.p427c.PopupUiUtils;
import p067e.p304t.p305a.p316h.p328f.p352k.p423y.p427c.PopupUtils;

/* renamed from: e.t.a.h.f.k.y.a.g */
/* loaded from: classes2.dex */
public class PopupBackgroundView extends View {

    /* renamed from: b */
    public BasePopupHelper f19911b;

    public PopupBackgroundView(Context context) {
        this(context, null);
    }

    /* renamed from: b */
    public static PopupBackgroundView m1808b(Context context, BasePopupHelper basePopupHelper) {
        PopupBackgroundView gVar = new PopupBackgroundView(context);
        gVar.m1810a(context, basePopupHelper);
        return gVar;
    }

    /* renamed from: a */
    public final void m1810a(Context context, BasePopupHelper basePopupHelper) {
        if (PopupUtils.m1673a(basePopupHelper.m13611q())) {
            setVisibility(8);
            return;
        }
        this.f19911b = basePopupHelper;
        setVisibility(0);
        PopupUiUtils.m1685a(this, basePopupHelper.m13611q());
    }

    public PopupBackgroundView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PopupBackgroundView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    /* renamed from: b */
    public void m1809b() {
        BasePopupHelper basePopupHelper = this.f19911b;
        if (basePopupHelper == null) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 16) {
            setBackground(basePopupHelper.m13611q());
        } else {
            setBackgroundDrawable(basePopupHelper.m13611q());
        }
    }

    /* renamed from: a */
    public void m1811a() {
        this.f19911b = null;
    }
}

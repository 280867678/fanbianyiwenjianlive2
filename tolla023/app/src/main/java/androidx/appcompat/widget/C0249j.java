package androidx.appcompat.widget;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.widget.PopupWindow;
import androidx.core.widget.C0506h;
import p006b.p007a.C0880j;

/* renamed from: androidx.appcompat.widget.j */
/* loaded from: classes.dex */
class C0249j extends PopupWindow {

    /* renamed from: a */
    private static final boolean f1182a;

    /* renamed from: b */
    private boolean f1183b;

    static {
        f1182a = Build.VERSION.SDK_INT < 21;
    }

    public C0249j(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        m26708a(context, attributeSet, i, i2);
    }

    /* renamed from: a */
    private void m26708a(Context context, AttributeSet attributeSet, int i, int i2) {
        C0242g0 m26735v = C0242g0.m26735v(context, attributeSet, C0880j.f4547d2, i, i2);
        int i3 = C0880j.f4557f2;
        if (m26735v.m26738s(i3)) {
            m26707b(m26735v.m26756a(i3, false));
        }
        setBackgroundDrawable(m26735v.m26750g(C0880j.f4552e2));
        m26735v.m26734w();
    }

    /* renamed from: b */
    private void m26707b(boolean z) {
        if (f1182a) {
            this.f1183b = z;
        } else {
            C0506h.m25476a(this, z);
        }
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view, int i, int i2) {
        if (f1182a && this.f1183b) {
            i2 -= view.getHeight();
        }
        super.showAsDropDown(view, i, i2);
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view, int i, int i2, int i3) {
        if (f1182a && this.f1183b) {
            i2 -= view.getHeight();
        }
        super.showAsDropDown(view, i, i2, i3);
    }

    @Override // android.widget.PopupWindow
    public void update(View view, int i, int i2, int i3, int i4) {
        if (f1182a && this.f1183b) {
            i2 -= view.getHeight();
        }
        super.update(view, i, i2, i3, i4);
    }
}

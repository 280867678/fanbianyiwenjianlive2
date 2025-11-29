package androidx.appcompat.widget;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.widget.PopupWindow;
import androidx.core.widget.C0495h;
import p006b.p007a.C0854j;

/* renamed from: androidx.appcompat.widget.j */
/* loaded from: classes.dex */
class C0238j extends PopupWindow {

    /* renamed from: a */
    private static final boolean f1182a;

    /* renamed from: b */
    private boolean f1183b;

    static {
        f1182a = Build.VERSION.SDK_INT < 21;
    }

    public C0238j(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        m1266a(context, attributeSet, i, i2);
    }

    /* renamed from: a */
    private void m1266a(Context context, AttributeSet attributeSet, int i, int i2) {
        C0231g0 m1193v = C0231g0.m1193v(context, attributeSet, C0854j.f4556d2, i, i2);
        int i3 = C0854j.f4566f2;
        if (m1193v.mo1718s(i3)) {
            m1267b(m1193v.mo1700a(i3, false));
        }
        setBackgroundDrawable(m1193v.mo1706g(C0854j.f4561e2));
        m1193v.mo1719w();
    }

    /* renamed from: b */
    private void m1267b(boolean z) {
        if (f1182a) {
            this.f1183b = z;
        } else {
            C0495h.m2689a(this, z);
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

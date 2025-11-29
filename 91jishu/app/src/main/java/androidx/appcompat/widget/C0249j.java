package androidx.appcompat.widget;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.widget.PopupWindow;
import androidx.core.widget.C0506h;
import p006b.p007a.C0872j;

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
        m25673a(context, attributeSet, i, i2);
    }

    /* renamed from: a */
    private void m25673a(Context context, AttributeSet attributeSet, int i, int i2) {
        C0242g0 m25700v = C0242g0.m25700v(context, attributeSet, C0872j.f4562d2, i, i2);
        int i3 = C0872j.f4572f2;
        if (m25700v.m25703s(i3)) {
            m25672b(m25700v.m25721a(i3, false));
        }
        setBackgroundDrawable(m25700v.m25715g(C0872j.f4567e2));
        m25700v.m25699w();
    }

    /* renamed from: b */
    private void m25672b(boolean z) {
        if (f1182a) {
            this.f1183b = z;
        } else {
            C0506h.m24441a(this, z);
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

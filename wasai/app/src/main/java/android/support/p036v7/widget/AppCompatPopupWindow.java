package android.support.p036v7.widget;

import android.content.Context;
import android.os.Build;
import android.support.p025v4.widget.PopupWindowCompat;
import android.support.p036v7.p037a.C0512a;
import android.util.AttributeSet;
import android.view.View;
import android.widget.PopupWindow;

/* renamed from: android.support.v7.widget.s */
/* loaded from: classes.dex */
class AppCompatPopupWindow extends PopupWindow {

    /* renamed from: a */
    private static final boolean f4303a;

    /* renamed from: b */
    private boolean f4304b;

    static {
        f4303a = Build.VERSION.SDK_INT < 21;
    }

    public AppCompatPopupWindow(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        m21735a(context, attributeSet, i, i2);
    }

    /* renamed from: a */
    private void m21735a(Context context, AttributeSet attributeSet, int i, int i2) {
        TintTypedArray a = TintTypedArray.m22005a(context, attributeSet, C0512a.C0522j.PopupWindow, i, i2);
        if (a.m21994g(C0512a.C0522j.PopupWindow_overlapAnchor)) {
            m21734a(a.m22008a(C0512a.C0522j.PopupWindow_overlapAnchor, false));
        }
        setBackgroundDrawable(a.m22012a(C0512a.C0522j.PopupWindow_android_popupBackground));
        a.m22013a();
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view, int i, int i2) {
        if (f4303a && this.f4304b) {
            i2 -= view.getHeight();
        }
        super.showAsDropDown(view, i, i2);
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view, int i, int i2, int i3) {
        if (f4303a && this.f4304b) {
            i2 -= view.getHeight();
        }
        super.showAsDropDown(view, i, i2, i3);
    }

    @Override // android.widget.PopupWindow
    public void update(View view, int i, int i2, int i3, int i4) {
        super.update(view, i, (!f4303a || !this.f4304b) ? i2 : i2 - view.getHeight(), i3, i4);
    }

    /* renamed from: a */
    private void m21734a(boolean z) {
        if (f4303a) {
            this.f4304b = z;
        } else {
            PopupWindowCompat.m23470a(this, z);
        }
    }
}

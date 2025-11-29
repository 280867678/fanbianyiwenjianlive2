package androidx.appcompat.widget;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.widget.PopupWindow;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StyleRes;
import androidx.appcompat.C0060R;
import androidx.core.widget.PopupWindowCompat;

/* loaded from: classes.dex */
class AppCompatPopupWindow extends PopupWindow {

    /* renamed from: a */
    private static final boolean f1068a;

    /* renamed from: b */
    private boolean f1069b;

    static {
        f1068a = Build.VERSION.SDK_INT < 21;
    }

    public AppCompatPopupWindow(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i) {
        super(context, attributeSet, i);
        m43010a(context, attributeSet, i, 0);
    }

    public AppCompatPopupWindow(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i, @StyleRes int i2) {
        super(context, attributeSet, i, i2);
        m43010a(context, attributeSet, i, i2);
    }

    /* renamed from: a */
    private void m43010a(Context context, AttributeSet attributeSet, int i, int i2) {
        TintTypedArray a = TintTypedArray.m42708a(context, attributeSet, C0060R.styleable.PopupWindow, i, i2);
        if (a.m42686j(C0060R.styleable.PopupWindow_overlapAnchor)) {
            m43009a(a.m42711a(C0060R.styleable.PopupWindow_overlapAnchor, false));
        }
        setBackgroundDrawable(a.m42718a(C0060R.styleable.PopupWindow_android_popupBackground));
        a.m42694f();
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view, int i, int i2) {
        if (f1068a && this.f1069b) {
            i2 -= view.getHeight();
        }
        super.showAsDropDown(view, i, i2);
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view, int i, int i2, int i3) {
        if (f1068a && this.f1069b) {
            i2 -= view.getHeight();
        }
        super.showAsDropDown(view, i, i2, i3);
    }

    @Override // android.widget.PopupWindow
    public void update(View view, int i, int i2, int i3, int i4) {
        super.update(view, i, (!f1068a || !this.f1069b) ? i2 : i2 - view.getHeight(), i3, i4);
    }

    /* renamed from: a */
    private void m43009a(boolean z) {
        if (f1068a) {
            this.f1069b = z;
        } else {
            PopupWindowCompat.m38164a(this, z);
        }
    }
}

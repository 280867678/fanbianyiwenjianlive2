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
import androidx.appcompat.C0072R;
import androidx.core.widget.PopupWindowCompat;

/* loaded from: classes.dex */
public class AppCompatPopupWindow extends PopupWindow {

    /* renamed from: a */
    public static final boolean f985a;

    /* renamed from: b */
    public boolean f986b;

    static {
        f985a = Build.VERSION.SDK_INT < 21;
    }

    public AppCompatPopupWindow(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i) {
        super(context, attributeSet, i);
        m42033a(context, attributeSet, i, 0);
    }

    /* renamed from: a */
    public final void m42033a(Context context, AttributeSet attributeSet, int i, int i2) {
        TintTypedArray a = TintTypedArray.m41679a(context, attributeSet, C0072R.styleable.PopupWindow, i, i2);
        if (a.m41666g(C0072R.styleable.PopupWindow_overlapAnchor)) {
            m42032a(a.m41682a(C0072R.styleable.PopupWindow_overlapAnchor, false));
        }
        setBackgroundDrawable(a.m41677b(C0072R.styleable.PopupWindow_android_popupBackground));
        a.m41678b();
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view, int i, int i2) {
        if (f985a && this.f986b) {
            i2 -= view.getHeight();
        }
        super.showAsDropDown(view, i, i2);
    }

    @Override // android.widget.PopupWindow
    public void update(View view, int i, int i2, int i3, int i4) {
        if (f985a && this.f986b) {
            i2 -= view.getHeight();
        }
        super.update(view, i, i2, i3, i4);
    }

    public AppCompatPopupWindow(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i, @StyleRes int i2) {
        super(context, attributeSet, i, i2);
        m42033a(context, attributeSet, i, i2);
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view, int i, int i2, int i3) {
        if (f985a && this.f986b) {
            i2 -= view.getHeight();
        }
        super.showAsDropDown(view, i, i2, i3);
    }

    /* renamed from: a */
    public final void m42032a(boolean z) {
        if (f985a) {
            this.f986b = z;
        } else {
            PopupWindowCompat.m39204a(this, z);
        }
    }
}

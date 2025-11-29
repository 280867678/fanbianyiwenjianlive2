package cd;

import android.support.p019v4.view.OnApplyWindowInsetsListener;
import android.support.p019v4.view.ViewCompat;
import android.support.p019v4.view.WindowInsetsCompat;
import android.support.v7.app.AppCompatDelegateImplV9;
import android.view.View;

/* renamed from: cd.̗̙̖̗̗̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22923 implements OnApplyWindowInsetsListener {

    /* renamed from: ̖̗̗̙̗̗  reason: not valid java name and contains not printable characters */
    final /* synthetic */ AppCompatDelegateImplV9 f69593;

    public C22923(AppCompatDelegateImplV9 appCompatDelegateImplV9) {
        this.f69593 = appCompatDelegateImplV9;
    }

    @Override // android.support.p019v4.view.OnApplyWindowInsetsListener
    public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        int systemWindowInsetTop = windowInsetsCompat.getSystemWindowInsetTop();
        int i = this.f69593.̙̙̙̗(systemWindowInsetTop);
        if (systemWindowInsetTop != i) {
            windowInsetsCompat = windowInsetsCompat.replaceSystemWindowInsets(windowInsetsCompat.getSystemWindowInsetLeft(), i, windowInsetsCompat.getSystemWindowInsetRight(), windowInsetsCompat.getSystemWindowInsetBottom());
        }
        return ViewCompat.onApplyWindowInsets(view, windowInsetsCompat);
    }
}

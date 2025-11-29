package cd;

import android.support.p022v7.widget.ListPopupWindow;
import android.widget.AbsListView;

/* renamed from: cd.̖̙̙̗̗̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22644 implements AbsListView.OnScrollListener {

    /* renamed from: ̗̗̗̙̙̗̙  reason: not valid java name and contains not printable characters */
    final /* synthetic */ ListPopupWindow f68551;

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }

    public C22644(ListPopupWindow listPopupWindow) {
        this.f68551 = listPopupWindow;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i) {
        if (i == 1 && !this.f68551.isInputMethodNotNeeded() && this.f68551.̗̗̗̖̙̖̗.getContentView() != null) {
            this.f68551.mHandler.removeCallbacks(this.f68551.̗̗̗̙̖̙̙);
            this.f68551.̗̗̗̙̖̙̙.run();
        }
    }
}

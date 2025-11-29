package cd;

import android.database.DataSetObserver;
import android.support.p022v7.widget.ListPopupWindow;

/* renamed from: cd.̖̙̙̗̗̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22645 extends DataSetObserver {

    /* renamed from: ̗̗̗̙̙̗̙  reason: not valid java name and contains not printable characters */
    final /* synthetic */ ListPopupWindow f68552;

    public C22645(ListPopupWindow listPopupWindow) {
        this.f68552 = listPopupWindow;
    }

    @Override // android.database.DataSetObserver
    public void onChanged() {
        if (this.f68552.isShowing()) {
            this.f68552.show();
        }
    }

    @Override // android.database.DataSetObserver
    public void onInvalidated() {
        this.f68552.dismiss();
    }
}

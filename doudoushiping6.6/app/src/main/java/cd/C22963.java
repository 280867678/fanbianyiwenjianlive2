package cd;

import android.content.Context;
import android.support.p022v7.app.AlertController;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;

/* renamed from: cd.̗̙̗̗̗̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
class C22963 extends ArrayAdapter<CharSequence> {

    /* renamed from: ̙̗̖̙̙̗  reason: not valid java name and contains not printable characters */
    final /* synthetic */ AlertController.RecycleListView f69641;

    /* renamed from: ̙̗̙̖̙̖  reason: not valid java name and contains not printable characters */
    final /* synthetic */ C22964 f69642;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22963(C22964 r1, Context context, int i, int i2, CharSequence[] charSequenceArr, AlertController.RecycleListView recycleListView) {
        super(context, i, i2, charSequenceArr);
        this.f69642 = r1;
        this.f69641 = recycleListView;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        View view2 = super.getView(i, view, viewGroup);
        if (this.f69642.f69660 != null && this.f69642.f69660[i]) {
            this.f69641.setItemChecked(i, true);
        }
        return view2;
    }
}

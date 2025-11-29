package cd;

import android.support.p022v7.app.AlertController;
import android.view.View;
import android.widget.AdapterView;

/* renamed from: cd.̗̙̗̗̙̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
class C22967 implements AdapterView.OnItemClickListener {

    /* renamed from: ̙̗̖̙̙̗  reason: not valid java name and contains not printable characters */
    final /* synthetic */ AlertController.RecycleListView f69682;

    /* renamed from: ̙̗̙̖̙̖  reason: not valid java name and contains not printable characters */
    final /* synthetic */ C22964 f69683;

    /* renamed from: ̙̗̙̙̖̙  reason: not valid java name and contains not printable characters */
    final /* synthetic */ AlertController f69684;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C22967(C22964 r1, AlertController.RecycleListView recycleListView, AlertController alertController) {
        this.f69683 = r1;
        this.f69682 = recycleListView;
        this.f69684 = alertController;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        if (this.f69683.f69660 != null) {
            this.f69683.f69660[i] = this.f69682.isItemChecked(i);
        }
        this.f69683.f69666.onClick(this.f69684.̖̙̗̖̖̖, i, this.f69682.isItemChecked(i));
    }
}

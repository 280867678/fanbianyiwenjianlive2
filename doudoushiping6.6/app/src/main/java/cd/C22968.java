package cd;

import android.support.p022v7.app.AlertController;
import android.view.View;
import android.widget.AdapterView;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: cd.̗̙̗̗̙̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22968 implements AdapterView.OnItemClickListener {

    /* renamed from: ̙̗̙̖̙̖  reason: not valid java name and contains not printable characters */
    final /* synthetic */ C22964 f69685;

    /* renamed from: ̙̗̙̙̖̙  reason: not valid java name and contains not printable characters */
    final /* synthetic */ AlertController f69686;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C22968(C22964 r1, AlertController alertController) {
        this.f69685 = r1;
        this.f69686 = alertController;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        this.f69685.f69652.onClick(this.f69686.̖̙̗̖̖̖, i);
        if (!this.f69685.f69667) {
            this.f69686.̖̙̗̖̖̖.dismiss();
        }
    }
}

package cd;

import android.support.p022v7.widget.AppCompatSpinner;
import android.view.View;
import android.widget.AdapterView;

/* renamed from: cd.̗̖̖̗̗̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
class C22683 implements AdapterView.OnItemClickListener {

    /* renamed from: ̗̗̖̙̖̗̙  reason: not valid java name and contains not printable characters */
    final /* synthetic */ AppCompatSpinner f68640;

    /* renamed from: ̗̗̙̖̙̗̙  reason: not valid java name and contains not printable characters */
    final /* synthetic */ C22684 f68641;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C22683(C22684 r1, AppCompatSpinner appCompatSpinner) {
        this.f68641 = r1;
        this.f68640 = appCompatSpinner;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        this.f68641.f68643.setSelection(i);
        if (this.f68641.f68643.getOnItemClickListener() != null) {
            this.f68641.f68643.performItemClick(view, i, this.f68641.mAdapter.getItemId(i));
        }
        this.f68641.dismiss();
    }
}

package cd;

import android.support.p022v7.widget.SearchView;
import android.view.View;
import android.widget.AdapterView;

/* renamed from: cd.̖̙̗̗̖̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22600 implements AdapterView.OnItemSelectedListener {

    /* renamed from: ̖̖̙̖̙̙̙  reason: not valid java name and contains not printable characters */
    final /* synthetic */ SearchView f68469;

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onNothingSelected(AdapterView<?> adapterView) {
    }

    public C22600(SearchView searchView) {
        this.f68469 = searchView;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
        this.f68469.̗̖̙̖̙(i);
    }
}

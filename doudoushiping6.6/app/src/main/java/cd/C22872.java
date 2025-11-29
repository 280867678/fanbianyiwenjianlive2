package cd;

import android.view.View;
import android.widget.AdapterView;

/* renamed from: cd.̗̗̙̖̗̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
class C22872 implements AdapterView.OnItemSelectedListener {

    /* renamed from: ̙̗̗̙̗̙  reason: not valid java name and contains not printable characters */
    private final AbstractC23025 f69451;

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onNothingSelected(AdapterView<?> adapterView) {
    }

    public C22872(AbstractC23025 r1) {
        this.f69451 = r1;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
        AbstractC23025 r1 = this.f69451;
        if (r1 != null) {
            r1.onNavigationItemSelected(i, j);
        }
    }
}

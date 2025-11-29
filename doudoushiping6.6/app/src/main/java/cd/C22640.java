package cd;

import android.support.p022v7.widget.DropDownListView;
import android.support.p022v7.widget.ListPopupWindow;
import android.view.View;
import android.widget.AdapterView;

/* renamed from: cd.̖̙̙̗̖̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22640 implements AdapterView.OnItemSelectedListener {

    /* renamed from: ̗̗̗̙̙̗̙  reason: not valid java name and contains not printable characters */
    final /* synthetic */ ListPopupWindow f68531;

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onNothingSelected(AdapterView<?> adapterView) {
    }

    public C22640(ListPopupWindow listPopupWindow) {
        this.f68531 = listPopupWindow;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
        DropDownListView dropDownListView;
        if (i != -1 && (dropDownListView = this.f68531.̗̗̙̙̗̗̗) != null) {
            dropDownListView.setListSelectionHidden(false);
        }
    }
}

package tencent.p488p;

import android.view.View;
import android.widget.AdapterView;

/* renamed from: tencent.p.x */
/* loaded from: classes.dex */
public class ListPopupWindow implements AdapterView.OnItemSelectedListener {
    public final /* synthetic */ C4251y this$0;

    public ListPopupWindow(C4251y yVar) {
        this.this$0 = yVar;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
        DropDownListView uVar;
        if (i != -1 && (uVar = this.this$0.f16827c) != null) {
            uVar.setListSelectionHidden(false);
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onNothingSelected(AdapterView<?> adapterView) {
    }
}

package b.b.a.a.b0;

import a.b.i.k0;
import android.view.View;
import android.widget.AdapterView;

/* loaded from: classes.dex */
public class o implements AdapterView.OnItemClickListener {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ p f2018b;

    public o(p pVar) {
        this.f2018b = pVar;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        Object obj;
        p pVar = this.f2018b;
        if (i < 0) {
            k0 k0Var = pVar.f2019e;
            obj = !k0Var.b() ? null : k0Var.f395d.getSelectedItem();
        } else {
            obj = pVar.getAdapter().getItem(i);
        }
        p.a(this.f2018b, obj);
        AdapterView.OnItemClickListener onItemClickListener = this.f2018b.getOnItemClickListener();
        if (onItemClickListener != null) {
            if (view == null || i < 0) {
                k0 k0Var2 = this.f2018b.f2019e;
                view = !k0Var2.b() ? null : k0Var2.f395d.getSelectedView();
                k0 k0Var3 = this.f2018b.f2019e;
                i = !k0Var3.b() ? -1 : k0Var3.f395d.getSelectedItemPosition();
                k0 k0Var4 = this.f2018b.f2019e;
                j = !k0Var4.b() ? Long.MIN_VALUE : k0Var4.f395d.getSelectedItemId();
            }
            onItemClickListener.onItemClick(this.f2018b.f2019e.f395d, view, i, j);
        }
        this.f2018b.f2019e.dismiss();
    }
}

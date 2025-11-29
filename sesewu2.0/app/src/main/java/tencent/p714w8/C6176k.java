package tencent.p714w8;

import android.widget.AutoCompleteTextView;

/* compiled from: DropdownMenuEndIconDelegate.java */
/* renamed from: tencent.w8.k */
/* loaded from: classes.dex */
public class C6176k implements AutoCompleteTextView.OnDismissListener {
    public final /* synthetic */ DropdownMenuEndIconDelegate this$0;

    public C6176k(DropdownMenuEndIconDelegate hVar) {
        this.this$0 = hVar;
    }

    @Override // android.widget.AutoCompleteTextView.OnDismissListener
    public void onDismiss() {
        DropdownMenuEndIconDelegate hVar = this.this$0;
        hVar.f23620i = true;
        hVar.f23622k = System.currentTimeMillis();
        DropdownMenuEndIconDelegate.m1824g(this.this$0, false);
    }
}

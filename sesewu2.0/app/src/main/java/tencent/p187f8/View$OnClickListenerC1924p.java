package tencent.p187f8;

import android.view.View;

/* compiled from: MaterialDatePicker.java */
/* renamed from: tencent.f8.p */
/* loaded from: classes.dex */
public class View$OnClickListenerC1924p implements View.OnClickListener {
    public final /* synthetic */ MaterialDatePicker this$0;

    public View$OnClickListenerC1924p(MaterialDatePicker oVar) {
        this.this$0 = oVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        MaterialDatePicker oVar = this.this$0;
        oVar.f9106K0.setEnabled(oVar.f9112z0.m8642l());
        this.this$0.f9104I0.toggle();
        MaterialDatePicker oVar2 = this.this$0;
        oVar2.m8627j1(oVar2.f9104I0);
        this.this$0.m8629h1();
    }
}

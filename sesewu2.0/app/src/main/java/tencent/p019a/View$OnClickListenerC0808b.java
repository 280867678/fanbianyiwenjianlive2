package tencent.p019a;

import android.view.View;
import java.util.Objects;
import tencent.p275i3.EnumC2355b;

/* compiled from: LoadMoreModule.kt */
/* renamed from: tencent.a.b */
/* loaded from: classes.dex */
public final class View$OnClickListenerC0808b implements View.OnClickListener {
    public final /* synthetic */ LoadMoreModule this$0;

    public View$OnClickListenerC0808b(LoadMoreModule aVar) {
        this.this$0 = aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        LoadMoreModule aVar = this.this$0;
        EnumC2355b bVar = aVar.f5112c;
        if (bVar == EnumC2355b.Fail) {
            aVar.m9961h();
        } else if (bVar == EnumC2355b.Complete) {
            aVar.m9961h();
        } else {
            Objects.requireNonNull(aVar);
        }
    }
}

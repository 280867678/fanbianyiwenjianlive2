package tencent;

import android.view.View;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import java.util.Objects;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnItemChildClickListener;
import tencent.p703vs.C5964j;

/* compiled from: java-style lambda group */
/* renamed from: tencent.b */
/* loaded from: classes.dex */
public final class View$OnClickListenerC0979b implements View.OnClickListener {

    /* renamed from: a */
    public final /* synthetic */ int f5684a;

    /* renamed from: b */
    public final /* synthetic */ Object f5685b;

    /* renamed from: c */
    public final /* synthetic */ Object f5686c;

    public View$OnClickListenerC0979b(int i, Object obj, Object obj2) {
        this.f5684a = i;
        this.f5685b = obj;
        this.f5686c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.f5684a;
        if (i == 0) {
            int adapterPosition = ((BaseViewHolder) this.f5686c).getAdapterPosition();
            if (adapterPosition != -1) {
                int i2 = adapterPosition - (((BaseQuickAdapter) this.f5685b).m8739k() ? 1 : 0);
                BaseQuickAdapter<?, ?> bVar = (BaseQuickAdapter) this.f5685b;
                C5964j.m2156b(view, "v");
                Objects.requireNonNull(bVar);
                C5964j.m2152f(view, "v");
                AbstractC2229c cVar = bVar.f8760i;
                if (cVar != null) {
                    cVar.mo60a(bVar, view, i2);
                }
            }
        } else if (i == 1) {
            int adapterPosition2 = ((BaseViewHolder) this.f5686c).getAdapterPosition();
            if (adapterPosition2 != -1) {
                int i3 = adapterPosition2 - (((BaseQuickAdapter) this.f5685b).m8739k() ? 1 : 0);
                BaseQuickAdapter bVar2 = (BaseQuickAdapter) this.f5685b;
                C5964j.m2156b(view, "v");
                Objects.requireNonNull(bVar2);
                C5964j.m2152f(view, "v");
                OnItemChildClickListener bVar3 = bVar2.f8761j;
                if (bVar3 != null) {
                    bVar3.mo89a(bVar2, view, i3);
                }
            }
        } else {
            throw null;
        }
    }
}

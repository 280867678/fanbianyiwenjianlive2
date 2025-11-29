package tencent.p512pn;

import android.view.View;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p229gj.CommonIndexSectionModel;
import tencent.p244h3.OnItemChildClickListener;
import tencent.p543qn.XJChangeToCategoryEvent;
import tencent.p703vs.C5964j;
import tencent.p735wt.C6308c;

/* compiled from: lambda */
/* renamed from: tencent.pn.d */
/* loaded from: classes.dex */
public final /* synthetic */ class C4370d implements OnItemChildClickListener {

    /* renamed from: a */
    public static final /* synthetic */ C4370d f17295a = new C4370d();

    @Override // tencent.p244h3.OnItemChildClickListener
    /* renamed from: a */
    public final void mo89a(BaseQuickAdapter bVar, View view, int i) {
        int i2 = XJIndexFragment.f17298l0;
        C5964j.m2153e(bVar, "adapter");
        C5964j.m2153e(view, "view");
        Object obj = bVar.f8752a.get(i);
        CommonIndexSectionModel aVar = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
        if (aVar != null && aVar.f9905a) {
            C6308c.m1725b().m1721f(new XJChangeToCategoryEvent());
        }
    }
}

package tencent.p728wm;

import android.view.View;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p229gj.CommonIndexSectionModel;
import tencent.p244h3.OnItemChildClickListener;
import tencent.p703vs.C5964j;
import tencent.p735wt.C6308c;
import tencent.p759xm.WoWoChangeToCategoryEvent;

/* compiled from: lambda */
/* renamed from: tencent.wm.a */
/* loaded from: classes.dex */
public final /* synthetic */ class C6245a implements OnItemChildClickListener {

    /* renamed from: a */
    public static final /* synthetic */ C6245a f23820a = new C6245a();

    @Override // tencent.p244h3.OnItemChildClickListener
    /* renamed from: a */
    public final void mo89a(BaseQuickAdapter bVar, View view, int i) {
        int i2 = WoWoIndexFragment.f23828l0;
        C5964j.m2153e(bVar, "adapter");
        C5964j.m2153e(view, "view");
        Object obj = bVar.f8752a.get(i);
        CommonIndexSectionModel aVar = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
        if (aVar != null && aVar.f9905a) {
            C6308c.m1725b().m1721f(new WoWoChangeToCategoryEvent());
        }
    }
}

package tencent.p065be;

import android.view.View;
import com.qq.ssw.v2.nidongde.xiangjiao.model.XJVideoModel;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p229gj.CommonIndexSectionModel;
import tencent.p244h3.AbstractC2229c;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.be.c */
/* loaded from: classes.dex */
public final /* synthetic */ class C1059c implements AbstractC2229c {

    /* renamed from: a */
    public static final /* synthetic */ C1059c f6017a = new C1059c();

    @Override // tencent.p244h3.AbstractC2229c
    /* renamed from: a */
    public final void mo60a(BaseQuickAdapter bVar, View view, int i) {
        int i2 = C1069n.f6027n0;
        C5964j.m2153e(bVar, "adapter");
        C5964j.m2153e(view, "view");
        Object obj = bVar.f8752a.get(i);
        CommonIndexSectionModel aVar = null;
        if (obj instanceof CommonIndexSectionModel) {
            aVar = (CommonIndexSectionModel) obj;
        }
        if (aVar != null && !aVar.f9905a) {
            Object obj2 = aVar.f9906b;
            if (obj2 instanceof XJVideoModel) {
                XJVideoModel xJVideoModel = (XJVideoModel) obj2;
            }
        }
    }
}

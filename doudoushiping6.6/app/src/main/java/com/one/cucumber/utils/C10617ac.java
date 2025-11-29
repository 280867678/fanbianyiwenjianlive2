package com.one.cucumber.utils;

import android.support.p019v4.app.Fragment;
import android.view.View;
import com.app.hubert.guide.C3200a;
import com.app.hubert.guide.core.C3215b;
import com.app.hubert.guide.model.C3223a;
import com.app.hubert.guide.model.C3224b;
import com.app.hubert.guide.model.C3228e;
import com.app.hubert.guide.model.HighLight;
import com.app.hubert.guide.p093a.AbstractC3204d;
import com.one.cucumber.utils.C10617ac;

/* renamed from: com.one.cucumber.utils.ac */
/* loaded from: classes4.dex */
public class C10617ac {

    /* renamed from: a */
    private static C3215b f36094a;

    /* renamed from: com.one.cucumber.utils.ac$a */
    /* loaded from: classes4.dex */
    public interface AbstractC10619a {
        void onInflated(View view, C3215b bVar);
    }

    /* renamed from: a */
    public static void m36690a(Fragment fragment, View view, int i, HighLight.Shape shape, AbstractC10619a aVar) {
        m36691a(fragment, view, i, shape, 0, aVar);
    }

    /* renamed from: a */
    public static void m36689a(View view) {
        if (view != null && view.getVisibility() == 0) {
            view.setVisibility(8);
            f36094a.m61365d();
            C10633an.m36595a().m36580a(view.getId() + "", true);
        }
    }

    /* renamed from: a */
    public static void m36691a(Fragment fragment, final View view, int i, HighLight.Shape shape, int i2, final AbstractC10619a aVar) {
        final String str = view.getId() + "";
        f36094a = C3200a.m61417a(fragment).m61380a(str).m61379a(true).m61381a(C3223a.m61348a().m61333a(view, shape, i2, 0, new C3224b.C3225a().m61311a(new View.OnClickListener() { // from class: com.one.cucumber.utils.-$$Lambda$ac$05opzbSvqwuQmWuksWPReJqmHoM
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                C10617ac.m36688a(view, str, view2);
            }
        }).m61308a(true).m61312a()).m61324a(false).m61346a(i, new int[0]).m61325a(new AbstractC3204d() { // from class: com.one.cucumber.utils.-$$Lambda$ac$6U6z_vMqSV8Ihnjq9azL9Fvsn3w
            @Override // com.app.hubert.guide.p093a.AbstractC3204d
            public final void onLayoutInflated(View view2, C3215b bVar) {
                C10617ac.m36687a(C10617ac.AbstractC10619a.this, view2, bVar);
            }
        })).m61378b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m36688a(View view, String str, View view2) {
        if (view != null) {
            view.setVisibility(8);
        }
        f36094a.m61365d();
        C10633an.m36595a().m36580a(str, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m36687a(AbstractC10619a aVar, View view, C3215b bVar) {
        if (aVar != null) {
            aVar.onInflated(view, bVar);
        }
    }

    /* renamed from: a */
    public static void m36692a(Fragment fragment, View view, int i, int i2, HighLight.Shape shape, int i3, final AbstractC10619a aVar) {
        final String str = view.getId() + "";
        if (!C10633an.m36595a().m36568e(str)) {
            f36094a = C3200a.m61417a(fragment).m61380a(str).m61377b(true).m61379a(true).m61381a(C3223a.m61348a().m61333a(view, shape, i3, 0, new C3224b.C3225a().m61311a(new View.OnClickListener() { // from class: com.one.cucumber.utils.-$$Lambda$ac$o6ODyPXYplVgHAp_k9pRGP75oOg
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    C10617ac.m36686a(str, view2);
                }
            }).m61308a(true).m61309a(new C3228e(i, i2) { // from class: com.one.cucumber.utils.ac.1
                @Override // com.app.hubert.guide.model.C3228e
                /* renamed from: a */
                protected void mo36685a(View view2, C3215b bVar) {
                    AbstractC10619a aVar2 = aVar;
                    if (aVar2 != null) {
                        aVar2.onInflated(view2, bVar);
                    }
                }
            }).m61312a()).m61324a(false)).m61378b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m36686a(String str, View view) {
        f36094a.m61365d();
        C10633an.m36595a().m36580a(str, true);
    }
}

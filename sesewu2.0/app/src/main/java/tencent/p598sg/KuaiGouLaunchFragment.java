package tencent.p598sg;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.qq.ssw.v2.nidongde.kuai_gou.api.model.response.KuaiGouConfig;
import com.qq.ssw.v2.nidongde.kuai_gou.api.model.response.KuaiGouStyle;
import com.qq.ssw.v2.nidongde.kuai_gou.dsp.KuaiGouDSPActivity;
import com.qq.ssw.v2.nidongde.kuai_gou.style.KuaiGouStyleListActivity;
import com.qq.ssw.v2.nidongde.kuai_gou.zhibo.platform.KuaiGouZBPlatformActivity;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p049at.C0969e;
import tencent.p063bc.AppApiService;
import tencent.p127dc.C1545o;
import tencent.p191fc.BaseFragment;
import tencent.p536qg.KuaiGouApi;
import tencent.p542qm.EnumC4689a;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p768y0.ActivityC6903p;

/* renamed from: tencent.sg.d */
/* loaded from: classes.dex */
public final class KuaiGouLaunchFragment extends BaseFragment {

    /* renamed from: h0 */
    public static final /* synthetic */ int f20272h0 = 0;

    /* renamed from: f0 */
    public Map<Integer, View> f20273f0 = new LinkedHashMap();

    /* renamed from: g0 */
    public int f20274g0 = EnumC4689a.ReGouDSP.type;

    @Override // tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: D0 */
    public void mo95D0(View view, Bundle bundle) {
        C5964j.m2153e(view, "view");
        mo47a1();
        Map<Integer, View> map = this.f20273f0;
        View view2 = map.get(Integer.valueOf((int) R.id.root));
        view2 = null;
        if (view2 == null) {
            View view3 = this.f25994P;
            if (view3 != null && (view2 = view3.findViewById(R.id.root)) != null) {
                map.put(Integer.valueOf((int) R.id.root), view2);
            }
        }
        ((ConstraintLayout) view2).setBackgroundResource(R.drawable.jj_launch);
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_lt_launch;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        CompositeDisposable aVar = this.f9200e0;
        AppApiService.C1054a aVar2 = AppApiService.f6004a;
        Objects.requireNonNull(KuaiGouApi.f18161a);
        KuaiGouApi dVar = KuaiGouApi.C4622a.f18163b;
        C5964j.m2155c(dVar);
        String str = C1545o.f7667f;
        C5964j.m2154d(str, "LieBiaoAPI");
        aVar.mo1729c(aVar2.m9673a(dVar.m4535d(str)).m3709f(new AbstractC5960c() { // from class: tencent.sg.a
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                Intent intent;
                KuaiGouLaunchFragment dVar2 = KuaiGouLaunchFragment.this;
                KuaiGouConfig kuaiGouConfig = (KuaiGouConfig) obj;
                int i = KuaiGouLaunchFragment.f20272h0;
                C5964j.m2153e(dVar2, "this$0");
                C5964j.m2154d(kuaiGouConfig, "it");
                C1545o.f7668g = kuaiGouConfig.getDouyin();
                C1545o.f7669h = kuaiGouConfig.getZhibo();
                C1545o.f7670i = C0969e.m9832t(kuaiGouConfig.getZhibo(), "/", null, 2);
                int i2 = dVar2.f20274g0;
                EnumC4689a aVar3 = EnumC4689a.KuaiGOu_DSP91;
                if (i2 == aVar3.type) {
                    KuaiGouDSPActivity.C0493a aVar4 = KuaiGouDSPActivity.f2804s;
                    ActivityC6903p K0 = dVar2.m950K0();
                    C5964j.m2154d(K0, "requireActivity()");
                    int i3 = aVar3.type;
                    C5964j.m2153e(K0, "activity");
                    C5964j.m2153e("", "requestParams");
                    intent = new Intent(K0, KuaiGouDSPActivity.class);
                    intent.putExtra("key_activity_param_1", i3);
                    intent.putExtra("key_activity_param_2", -1);
                    intent.putExtra("key_activity_param_3", "");
                    intent.putExtra("key_activity_param_4", -1);
                    intent.putExtra("key_activity_param_5", -1);
                } else if (i2 == EnumC4689a.KuaiGou_ZhiBo.type) {
                    ActivityC6903p K02 = dVar2.m950K0();
                    C5964j.m2154d(K02, "requireActivity()");
                    C5964j.m2153e(K02, "activity");
                    intent = new Intent(K02, KuaiGouZBPlatformActivity.class);
                } else {
                    ArrayList arrayList = new ArrayList();
                    List<KuaiGouStyle> video1 = kuaiGouConfig.getVideo1();
                    if (video1 != null) {
                        arrayList.addAll(video1);
                    }
                    List<KuaiGouStyle> video2 = kuaiGouConfig.getVideo2();
                    if (video2 != null) {
                        arrayList.addAll(video2);
                    }
                    List<KuaiGouStyle> video3 = kuaiGouConfig.getVideo3();
                    if (video3 != null) {
                        arrayList.addAll(video3);
                    }
                    List<KuaiGouStyle> video4 = kuaiGouConfig.getVideo4();
                    if (video4 != null) {
                        arrayList.addAll(video4);
                    }
                    ActivityC6903p K03 = dVar2.m950K0();
                    C5964j.m2154d(K03, "requireActivity()");
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        Object next = it.next();
                        if (!C0969e.m9850b(((KuaiGouStyle) next).getName(), "正规电", false, 2)) {
                            arrayList2.add(next);
                        }
                    }
                    C5964j.m2153e(K03, "activity");
                    C5964j.m2153e(arrayList2, "param");
                    intent = new Intent(K03, KuaiGouStyleListActivity.class);
                    intent.putParcelableArrayListExtra("key_activity_param_1", new ArrayList<>(arrayList2));
                }
                dVar2.m926W0(intent);
                dVar2.m950K0().finish();
            }
        }, new AbstractC5960c() { // from class: tencent.sg.b
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                KuaiGouLaunchFragment dVar2 = KuaiGouLaunchFragment.this;
                Throwable th = (Throwable) obj;
                int i = KuaiGouLaunchFragment.f20272h0;
                C5964j.m2153e(dVar2, "this$0");
                AnimatorSetCompat.m2317s0("获取配置失败,请稍后重试");
                dVar2.m950K0().finish();
            }
        }));
    }

    @Override // tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: f0 */
    public void mo491f0(Bundle bundle) {
        super.mo491f0(bundle);
        this.f20274g0 = m948L0().getInt("key_activity_param_platform");
    }

    @Override // tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f20273f0.clear();
    }
}

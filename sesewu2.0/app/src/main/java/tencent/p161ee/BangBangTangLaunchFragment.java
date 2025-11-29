package tencent.p161ee;

import android.content.Intent;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.qq.ssw.v2.nidongde.bangbangtang.api.model.response.BangBangTangCategory;
import com.qq.ssw.v2.nidongde.bangbangtang.api.model.response.BangBangTangTabConfig;
import com.qq.ssw.v2.nidongde.bangbangtang.api.model.response.BangBangTangVideoConfigResponse;
import com.qq.ssw.v2.nidongde.bangbangtang.main.BangBangTangMainActivity;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import tencent.p081bu.Retrofit;
import tencent.p127dc.C1522d;
import tencent.p129de.BangBangTangApi;
import tencent.p191fc.BaseFragment;
import tencent.p362ks.Schedulers;
import tencent.p609sr.AndroidSchedulers;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p768y0.ActivityC6903p;

/* renamed from: tencent.ee.c */
/* loaded from: classes.dex */
public final class BangBangTangLaunchFragment extends BaseFragment {

    /* renamed from: g0 */
    public static final /* synthetic */ int f8468g0 = 0;

    /* renamed from: f0 */
    public Map<Integer, View> f8469f0 = new LinkedHashMap();

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_common_launch;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        Map<Integer, View> map = this.f8469f0;
        View view = map.get(Integer.valueOf((int) R.id.root));
        view = null;
        if (view == null) {
            View view2 = this.f25994P;
            if (view2 != null && (view = view2.findViewById(R.id.root)) != null) {
                map.put(Integer.valueOf((int) R.id.root), view);
            }
        }
        ((ConstraintLayout) view).setBackgroundResource(R.drawable.bangbangtang_launch);
        BangBangTangApi.C1572a aVar = BangBangTangApi.f7807a;
        String str = C1522d.f7552d;
        C5964j.m2154d(str, "API_URL");
        Objects.requireNonNull(aVar);
        C5964j.m2153e(str, "baseUrl");
        Retrofit.C1167b value = BangBangTangApi.C1572a.f7810c.getValue();
        C5964j.m2154d(value, "<get-retrofitBuilder>(...)");
        Retrofit.C1167b bVar = value;
        bVar.m9605a(str);
        BangBangTangApi.C1572a.f7809b = (BangBangTangApi) bVar.m9604b().m9610b(BangBangTangApi.class);
        Objects.requireNonNull(aVar);
        BangBangTangApi dVar = BangBangTangApi.C1572a.f7809b;
        if (dVar != null) {
            this.f9200e0.mo1729c(dVar.m9080b(1, 0, "", 0, 0, 1).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.ee.b
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    BangBangTangLaunchFragment cVar = BangBangTangLaunchFragment.this;
                    BangBangTangVideoConfigResponse bangBangTangVideoConfigResponse = (BangBangTangVideoConfigResponse) obj;
                    int i = BangBangTangLaunchFragment.f8468g0;
                    C5964j.m2153e(cVar, "this$0");
                    ArrayList arrayList = new ArrayList();
                    for (BangBangTangCategory bangBangTangCategory : bangBangTangVideoConfigResponse.getCategories()) {
                        arrayList.add(new BangBangTangTabConfig(2, bangBangTangCategory.getId(), bangBangTangCategory.getName()));
                    }
                    for (BangBangTangCategory bangBangTangCategory2 : bangBangTangVideoConfigResponse.getTags()) {
                        arrayList.add(new BangBangTangTabConfig(3, bangBangTangCategory2.getId(), bangBangTangCategory2.getName()));
                    }
                    ActivityC6903p K0 = cVar.m950K0();
                    C5964j.m2154d(K0, "requireActivity()");
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        Object next = it.next();
                        if (!C5964j.m2157a(((BangBangTangTabConfig) next).getName(), "推荐")) {
                            arrayList2.add(next);
                        }
                    }
                    C5964j.m2153e(K0, "activity");
                    C5964j.m2153e(arrayList2, "navInfoData");
                    Intent intent = new Intent(K0, BangBangTangMainActivity.class);
                    intent.putParcelableArrayListExtra("key_activity_param_1", new ArrayList<>(arrayList2));
                    cVar.m926W0(intent);
                    cVar.m950K0().finish();
                }
            }, new AbstractC5960c() { // from class: tencent.ee.a
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    BangBangTangLaunchFragment cVar = BangBangTangLaunchFragment.this;
                    int i = BangBangTangLaunchFragment.f8468g0;
                    C5964j.m2153e(cVar, "this$0");
                    ((Throwable) obj).printStackTrace();
                    AnimatorSetCompat.m2317s0("获取配置失败,请稍后重试");
                    cVar.m950K0().finish();
                }
            }));
        }
    }

    @Override // tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f8469f0.clear();
    }
}

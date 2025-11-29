package tencent.p815zg;

import android.content.Intent;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.nidongde.kuai_gou.api.model.response.KuaiGouZhiBoPlatform;
import com.qq.ssw.v2.nidongde.kuai_gou.zhibo.actor.KuaiGouZhiBoActorActivity;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p019a.LoadMoreModule;
import tencent.p127dc.C1545o;
import tencent.p141dq.GridSpacingItemDecoration;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.AbsNiDongDeSingleListFragment;
import tencent.p244h3.AbstractC2229c;
import tencent.p362ks.Schedulers;
import tencent.p536qg.KuaiGouApi;
import tencent.p562rb.OkHttpUtils;
import tencent.p605sn.XJUtil;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p768y0.ActivityC6903p;

/* renamed from: tencent.zg.g */
/* loaded from: classes.dex */
public final class KuaiGouZhiBoPlatformFragment extends AbsNiDongDeSingleListFragment {

    /* renamed from: m0 */
    public static final /* synthetic */ int f27487m0 = 0;

    /* renamed from: k0 */
    public Map<Integer, View> f27488k0 = new LinkedHashMap();

    /* renamed from: l0 */
    public KuaiGouZhiBoPlatformAdapter f27489l0;

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f27488k0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: e1 */
    public View mo59e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f27488k0;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = this.f25994P;
        if (view2 == null || (findViewById = view2.findViewById(i)) == null) {
            return null;
        }
        map.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: f1 */
    public void mo58f1(RecyclerView recyclerView) {
        C5964j.m2153e(recyclerView, "recyclerView");
        recyclerView.setBackgroundColor(m939Q().getColor(R.color.bl_bg));
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: g1 */
    public void mo57g1(SmartRefreshLayout smartRefreshLayout) {
        C5964j.m2153e(smartRefreshLayout, "refreshLayout");
        smartRefreshLayout.m11341A(new ClassicsHeader(m946M0()));
        smartRefreshLayout.setBackgroundColor(m939Q().getColor(R.color.bl_bg));
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: h1 */
    public RecyclerView.AbstractC0169o mo56h1() {
        return new GridLayoutManager(m946M0(), XJUtil.m3482D(m946M0()) ? 5 : 3);
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: i1 */
    public void mo55i1(boolean z) {
        if (z) {
            ((SmartRefreshLayout) mo59e1(R.id.refreshLayout)).m11331l();
        }
        Objects.requireNonNull(KuaiGouApi.f18161a);
        KuaiGouApi dVar = KuaiGouApi.C4622a.f18163b;
        if (dVar != null) {
            CompositeDisposable aVar = this.f9200e0;
            C5964j.m2155c(dVar);
            String str = C1545o.f7669h;
            C5964j.m2154d(str, "ZHIBO_API");
            aVar.mo1729c(dVar.m4537b(str).m3712c(C7223a.f27481a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.zg.b
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    KuaiGouZhiBoPlatformFragment gVar = KuaiGouZhiBoPlatformFragment.this;
                    List list = (List) obj;
                    int i = KuaiGouZhiBoPlatformFragment.f27487m0;
                    C5964j.m2153e(gVar, "this$0");
                    ((SmartRefreshLayout) gVar.mo59e1(R.id.refreshLayout)).m11329q();
                    KuaiGouZhiBoPlatformAdapter fVar = gVar.f27489l0;
                    if (fVar != null) {
                        fVar.m8741i().m9963f();
                        KuaiGouZhiBoPlatformAdapter fVar2 = gVar.f27489l0;
                        if (fVar2 != null) {
                            LoadMoreModule.m9962g(fVar2.m8741i(), false, 1, null);
                            C5964j.m2154d(list, "it");
                            if (list.isEmpty()) {
                                KuaiGouZhiBoPlatformAdapter fVar3 = gVar.f27489l0;
                                if (fVar3 != null) {
                                    LoadMoreModule.m9962g(fVar3.m8741i(), false, 1, null);
                                } else {
                                    C5964j.m2147k("adapter");
                                    throw null;
                                }
                            } else {
                                KuaiGouZhiBoPlatformAdapter fVar4 = gVar.f27489l0;
                                if (fVar4 != null) {
                                    fVar4.m8735r(list);
                                } else {
                                    C5964j.m2147k("adapter");
                                    throw null;
                                }
                            }
                        } else {
                            C5964j.m2147k("adapter");
                            throw null;
                        }
                    } else {
                        C5964j.m2147k("adapter");
                        throw null;
                    }
                }
            }, new AbstractC5960c() { // from class: tencent.zg.d
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    KuaiGouZhiBoPlatformFragment gVar = KuaiGouZhiBoPlatformFragment.this;
                    Throwable th = (Throwable) obj;
                    int i = KuaiGouZhiBoPlatformFragment.f27487m0;
                    C5964j.m2153e(gVar, "this$0");
                    ((SmartRefreshLayout) gVar.mo59e1(R.id.refreshLayout)).m11329q();
                    KuaiGouZhiBoPlatformAdapter fVar = gVar.f27489l0;
                    if (fVar != null) {
                        fVar.m8741i().m9963f();
                        KuaiGouZhiBoPlatformAdapter fVar2 = gVar.f27489l0;
                        if (fVar2 != null) {
                            LoadMoreModule.m9962g(fVar2.m8741i(), false, 1, null);
                            AnimatorSetCompat.m2317s0("无更多更数据");
                            return;
                        }
                        C5964j.m2147k("adapter");
                        throw null;
                    }
                    C5964j.m2147k("adapter");
                    throw null;
                }
            }));
        }
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: j1 */
    public Object mo54j1() {
        KuaiGouZhiBoPlatformAdapter fVar = this.f27489l0;
        if (fVar != null) {
            return fVar;
        }
        C5964j.m2147k("adapter");
        throw null;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: k1 */
    public RecyclerView.AbstractC0168n mo53k1() {
        return new GridSpacingItemDecoration((int) OkHttpUtils.m3769z(24), false, 0, 0, 14);
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f27488k0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: l1 */
    public void mo52l1() {
        KuaiGouZhiBoPlatformAdapter fVar = new KuaiGouZhiBoPlatformAdapter(this, R.layout.zb_ju_he_category_item);
        this.f27489l0 = fVar;
        if (fVar != null) {
            fVar.m8741i().m9960i(false);
            KuaiGouZhiBoPlatformAdapter fVar2 = this.f27489l0;
            if (fVar2 != null) {
                fVar2.f8760i = new AbstractC2229c() { // from class: tencent.zg.c
                    @Override // tencent.p244h3.AbstractC2229c
                    /* renamed from: a */
                    public final void mo60a(BaseQuickAdapter bVar, View view, int i) {
                        KuaiGouZhiBoPlatformFragment gVar = KuaiGouZhiBoPlatformFragment.this;
                        int i2 = KuaiGouZhiBoPlatformFragment.f27487m0;
                        C5964j.m2153e(gVar, "this$0");
                        C5964j.m2153e(bVar, "adapter");
                        C5964j.m2153e(view, "view");
                        Object obj = bVar.f8752a.get(i);
                        KuaiGouZhiBoPlatform kuaiGouZhiBoPlatform = obj instanceof KuaiGouZhiBoPlatform ? (KuaiGouZhiBoPlatform) obj : null;
                        if (kuaiGouZhiBoPlatform != null) {
                            ActivityC6903p K0 = gVar.m950K0();
                            C5964j.m2154d(K0, "requireActivity()");
                            String name = kuaiGouZhiBoPlatform.getName();
                            String platform = kuaiGouZhiBoPlatform.getPlatform();
                            C5964j.m2153e(K0, "activity");
                            C5964j.m2153e(name, "param");
                            C5964j.m2153e(platform, "navTitle");
                            Intent intent = new Intent(K0, KuaiGouZhiBoActorActivity.class);
                            intent.putExtra("key_activity_param_1", name);
                            intent.putExtra("key_activity_param_2", platform);
                            gVar.m926W0(intent);
                        }
                    }
                };
            } else {
                C5964j.m2147k("adapter");
                throw null;
            }
        } else {
            C5964j.m2147k("adapter");
            throw null;
        }
    }
}

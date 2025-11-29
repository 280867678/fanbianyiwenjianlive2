package tencent.p513po;

import android.content.Intent;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.nidongde.xiongmao.api.model.response.XiongMaoVideoClassify;
import com.qq.ssw.v2.nidongde.xiongmao.p018av.zhuanti.XiongMaoAVZhuanTiDetailActivity;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p019a.LoadMoreModule;
import tencent.p141dq.VerticalLinearLayoutSpaceItemDecoration;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.AbsNiDongDeSingleListFragment;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p358ko.XiongMaoApi;
import tencent.p362ks.Schedulers;
import tencent.p562rb.OkHttpUtils;
import tencent.p578rr.Single;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p768y0.ActivityC6903p;

/* renamed from: tencent.po.f */
/* loaded from: classes.dex */
public final class XiongMaoAVZhuanTiFragment extends AbsNiDongDeSingleListFragment {

    /* renamed from: n0 */
    public static final /* synthetic */ int f17309n0 = 0;

    /* renamed from: k0 */
    public Map<Integer, View> f17310k0 = new LinkedHashMap();

    /* renamed from: l0 */
    public int f17311l0;

    /* renamed from: m0 */
    public XiongMaoZhuanTiAdapter f17312m0;

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_lt_videos_list;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f17310k0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: e1 */
    public View mo59e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f17310k0;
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
        recyclerView.setBackgroundColor(m939Q().getColor(R.color.hg_bg));
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: g1 */
    public void mo57g1(SmartRefreshLayout smartRefreshLayout) {
        C5964j.m2153e(smartRefreshLayout, "refreshLayout");
        ClassicsHeader classicsHeader = new ClassicsHeader(m946M0());
        classicsHeader.m11345m(R.color.hg_bg);
        smartRefreshLayout.m11341A(classicsHeader);
        smartRefreshLayout.setBackgroundColor(m939Q().getColor(R.color.hg_bg));
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: h1 */
    public RecyclerView.AbstractC0169o mo56h1() {
        return new LinearLayoutManager(m946M0());
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: i1 */
    public void mo55i1(boolean z) {
        if (z) {
            ((SmartRefreshLayout) mo59e1(R.id.refreshLayout)).m11331l();
        }
        this.f17311l0 = 0;
        m4896o1();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: j1 */
    public Object mo54j1() {
        XiongMaoZhuanTiAdapter gVar = this.f17312m0;
        if (gVar != null) {
            return gVar;
        }
        C5964j.m2147k("adapter");
        throw null;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: k1 */
    public RecyclerView.AbstractC0168n mo53k1() {
        return new VerticalLinearLayoutSpaceItemDecoration((int) OkHttpUtils.m3769z(8), (int) OkHttpUtils.m3769z(4), 0, 4);
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f17310k0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: l1 */
    public void mo52l1() {
        XiongMaoZhuanTiAdapter gVar = new XiongMaoZhuanTiAdapter(this, R.layout.zyd_category_item);
        this.f17312m0 = gVar;
        if (gVar != null) {
            LoadMoreModule i = gVar.m8741i();
            i.f5110a = new OnLoadMoreListener() { // from class: tencent.po.c
                @Override // tencent.p244h3.OnLoadMoreListener
                /* renamed from: a */
                public final void mo82a() {
                    XiongMaoAVZhuanTiFragment fVar = XiongMaoAVZhuanTiFragment.this;
                    int i2 = XiongMaoAVZhuanTiFragment.f17309n0;
                    C5964j.m2153e(fVar, "this$0");
                    fVar.m4896o1();
                }
            };
            i.m9960i(true);
            XiongMaoZhuanTiAdapter gVar2 = this.f17312m0;
            if (gVar2 != null) {
                gVar2.f8760i = new AbstractC2229c() { // from class: tencent.po.a
                    @Override // tencent.p244h3.AbstractC2229c
                    /* renamed from: a */
                    public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                        XiongMaoAVZhuanTiFragment fVar = XiongMaoAVZhuanTiFragment.this;
                        int i3 = XiongMaoAVZhuanTiFragment.f17309n0;
                        C5964j.m2153e(fVar, "this$0");
                        C5964j.m2153e(bVar, "adapter");
                        C5964j.m2153e(view, "view");
                        Object obj = bVar.f8752a.get(i2);
                        XiongMaoVideoClassify xiongMaoVideoClassify = obj instanceof XiongMaoVideoClassify ? (XiongMaoVideoClassify) obj : null;
                        if (xiongMaoVideoClassify != null) {
                            ActivityC6903p K0 = fVar.m950K0();
                            C5964j.m2154d(K0, "requireActivity()");
                            String valueOf = String.valueOf(xiongMaoVideoClassify.getId());
                            C5964j.m2153e(K0, "activity");
                            C5964j.m2153e(valueOf, "param");
                            Intent intent = new Intent(K0, XiongMaoAVZhuanTiDetailActivity.class);
                            intent.putExtra("key_activity_param_2", valueOf);
                            fVar.m926W0(intent);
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

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: n1 */
    public boolean mo81n1() {
        return true;
    }

    /* renamed from: o1 */
    public final void m4896o1() {
        XiongMaoApi.C2979a aVar = XiongMaoApi.f12943a;
        Objects.requireNonNull(aVar);
        if (XiongMaoApi.C2979a.f12945b != null) {
            final int i = this.f17311l0 + 1;
            CompositeDisposable aVar2 = this.f9200e0;
            Objects.requireNonNull(aVar);
            XiongMaoApi aVar3 = XiongMaoApi.C2979a.f12945b;
            C5964j.m2155c(aVar3);
            Single<R> c = aVar3.m7326k(3, 0, i).m3712c(C4375d.f17307a);
            C5964j.m2154d(c, "XiongMaoApi.api!!.fetchV…   it.data.list\n        }");
            aVar2.mo1729c(c.m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.po.b
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    XiongMaoAVZhuanTiFragment fVar = XiongMaoAVZhuanTiFragment.this;
                    int i2 = i;
                    List list = (List) obj;
                    int i3 = XiongMaoAVZhuanTiFragment.f17309n0;
                    C5964j.m2153e(fVar, "this$0");
                    ((SmartRefreshLayout) fVar.mo59e1(R.id.refreshLayout)).m11329q();
                    XiongMaoZhuanTiAdapter gVar = fVar.f17312m0;
                    if (gVar != null) {
                        gVar.m8741i().m9963f();
                        C5964j.m2154d(list, "it");
                        if (list.isEmpty()) {
                            XiongMaoZhuanTiAdapter gVar2 = fVar.f17312m0;
                            if (gVar2 != null) {
                                LoadMoreModule.m9962g(gVar2.m8741i(), false, 1, null);
                            } else {
                                C5964j.m2147k("adapter");
                                throw null;
                            }
                        }
                        if (i2 == 1) {
                            XiongMaoZhuanTiAdapter gVar3 = fVar.f17312m0;
                            if (gVar3 != null) {
                                gVar3.m8735r(list);
                            } else {
                                C5964j.m2147k("adapter");
                                throw null;
                            }
                        } else {
                            XiongMaoZhuanTiAdapter gVar4 = fVar.f17312m0;
                            if (gVar4 != null) {
                                gVar4.m8747b(list);
                            } else {
                                C5964j.m2147k("adapter");
                                throw null;
                            }
                        }
                        fVar.f17311l0 = i2;
                        return;
                    }
                    C5964j.m2147k("adapter");
                    throw null;
                }
            }, new AbstractC5960c() { // from class: tencent.po.e
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    XiongMaoAVZhuanTiFragment fVar = XiongMaoAVZhuanTiFragment.this;
                    Throwable th = (Throwable) obj;
                    int i2 = XiongMaoAVZhuanTiFragment.f17309n0;
                    C5964j.m2153e(fVar, "this$0");
                    ((SmartRefreshLayout) fVar.mo59e1(R.id.refreshLayout)).m11329q();
                    XiongMaoZhuanTiAdapter gVar = fVar.f17312m0;
                    if (gVar != null) {
                        gVar.m8741i().m9963f();
                        XiongMaoZhuanTiAdapter gVar2 = fVar.f17312m0;
                        if (gVar2 != null) {
                            LoadMoreModule.m9962g(gVar2.m8741i(), false, 1, null);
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
}

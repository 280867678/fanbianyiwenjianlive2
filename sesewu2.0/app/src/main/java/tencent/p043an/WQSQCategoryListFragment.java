package tencent.p043an;

import android.content.Context;
import android.os.Parcelable;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.nidongde.wqsq.api.model.response.WQSQCategory;
import com.qq.ssw.v2.nidongde.wqsq.api.model.response.WQSQNavInfo;
import com.qq.ssw.v2.nidongde.wqsq.video.WQSQVideoActivity;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.header.MaterialHeader;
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
import tencent.p362ks.Schedulers;
import tencent.p562rb.OkHttpUtils;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p821zm.WQSQApi;

/* renamed from: tencent.an.f */
/* loaded from: classes.dex */
public final class WQSQCategoryListFragment extends AbsNiDongDeSingleListFragment {

    /* renamed from: m0 */
    public static final /* synthetic */ int f5597m0 = 0;

    /* renamed from: k0 */
    public Map<Integer, View> f5598k0 = new LinkedHashMap();

    /* renamed from: l0 */
    public WQSQCategoriesAdapter f5599l0;

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_lt_videos_list;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f5598k0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        Parcelable parcelable = m948L0().getParcelable("LT_VIDEOS_PATH_KEY");
        C5964j.m2155c(parcelable);
        C5964j.m2154d(parcelable, "requireArguments().getPa…ble(LT_VIDEOS_PATH_KEY)!!");
        WQSQNavInfo wQSQNavInfo = (WQSQNavInfo) parcelable;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: e1 */
    public View mo59e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f5598k0;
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
    /* renamed from: g1 */
    public void mo57g1(SmartRefreshLayout smartRefreshLayout) {
        C5964j.m2153e(smartRefreshLayout, "refreshLayout");
        MaterialHeader materialHeader = new MaterialHeader(m946M0());
        materialHeader.m11342j(R.color.zyd_text_selected_color);
        smartRefreshLayout.m11341A(materialHeader);
        smartRefreshLayout.setBackgroundColor(m939Q().getColor(R.color.zyd_text_selected_color));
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
        Objects.requireNonNull(WQSQApi.f27567a);
        WQSQApi eVar = WQSQApi.C7269a.f27569b;
        if (eVar != null) {
            CompositeDisposable aVar = this.f9200e0;
            C5964j.m2155c(eVar);
            aVar.mo1729c(eVar.m67b("uWt7uBRjEvLCqELKv9TAVExnrTJMGWhsI7MnMVTT4oUFscob0nJ+YGKR6IdkLP8YxVIeWfPqD2M=").m3712c(C0938a.f5592a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.an.c
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    WQSQCategoryListFragment fVar = WQSQCategoryListFragment.this;
                    List list = (List) obj;
                    int i = WQSQCategoryListFragment.f5597m0;
                    C5964j.m2153e(fVar, "this$0");
                    ((SmartRefreshLayout) fVar.mo59e1(R.id.refreshLayout)).m11329q();
                    WQSQCategoriesAdapter eVar2 = fVar.f5599l0;
                    if (eVar2 != null) {
                        eVar2.m8741i().m9963f();
                        C5964j.m2154d(list, "it");
                        WQSQCategoriesAdapter eVar3 = fVar.f5599l0;
                        if (eVar3 != null) {
                            eVar3.m8735r(list);
                        } else {
                            C5964j.m2147k("adapter");
                            throw null;
                        }
                    } else {
                        C5964j.m2147k("adapter");
                        throw null;
                    }
                }
            }, new AbstractC5960c() { // from class: tencent.an.d
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    WQSQCategoryListFragment fVar = WQSQCategoryListFragment.this;
                    Throwable th = (Throwable) obj;
                    int i = WQSQCategoryListFragment.f5597m0;
                    C5964j.m2153e(fVar, "this$0");
                    ((SmartRefreshLayout) fVar.mo59e1(R.id.refreshLayout)).m11329q();
                    WQSQCategoriesAdapter eVar2 = fVar.f5599l0;
                    if (eVar2 != null) {
                        eVar2.m8741i().m9963f();
                        WQSQCategoriesAdapter eVar3 = fVar.f5599l0;
                        if (eVar3 != null) {
                            LoadMoreModule.m9962g(eVar3.m8741i(), false, 1, null);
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
        WQSQCategoriesAdapter eVar = this.f5599l0;
        if (eVar != null) {
            return eVar;
        }
        C5964j.m2147k("adapter");
        throw null;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: k1 */
    public RecyclerView.AbstractC0168n mo53k1() {
        return new VerticalLinearLayoutSpaceItemDecoration((int) OkHttpUtils.m3769z(8), (int) OkHttpUtils.m3769z(8), 0, 4);
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f5598k0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: l1 */
    public void mo52l1() {
        WQSQCategoriesAdapter eVar = new WQSQCategoriesAdapter(this, R.layout.zyd_category_item);
        this.f5599l0 = eVar;
        if (eVar != null) {
            eVar.f8760i = new AbstractC2229c() { // from class: tencent.an.b
                @Override // tencent.p244h3.AbstractC2229c
                /* renamed from: a */
                public final void mo60a(BaseQuickAdapter bVar, View view, int i) {
                    WQSQCategoryListFragment fVar = WQSQCategoryListFragment.this;
                    int i2 = WQSQCategoryListFragment.f5597m0;
                    C5964j.m2153e(fVar, "this$0");
                    C5964j.m2153e(bVar, "adapter");
                    C5964j.m2153e(view, "view");
                    Object obj = bVar.f8752a.get(i);
                    WQSQCategory wQSQCategory = obj instanceof WQSQCategory ? (WQSQCategory) obj : null;
                    if (wQSQCategory != null) {
                        Context M0 = fVar.m946M0();
                        C5964j.m2154d(M0, "requireContext()");
                        fVar.m926W0(WQSQVideoActivity.m11418C(M0, "DATA_FROM_ZHUAN_TI", wQSQCategory.getId()));
                    }
                }
            };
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
}

package tencent.p599sh;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.qq.ssw.v2.nidongde.lutube.api.model.LTCategoryModel;
import com.qq.ssw.v2.nidongde.lutube.category.LTCategoryDetailMainActivity;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.header.MaterialHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.umeng.analytics.pro.UContent;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p141dq.GridSpacingItemDecoration;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.AbsNiDongDeSingleListFragment;
import tencent.p244h3.AbstractC2229c;
import tencent.p362ks.Schedulers;
import tencent.p444nh.LSJUtil;
import tencent.p537qh.LTApi;
import tencent.p562rb.OkHttpUtils;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p723wh.LutubeHandler;
import tencent.p764xr.C6840a;

/* renamed from: tencent.sh.b0 */
/* loaded from: classes.dex */
public final class LTCategoryListFragment extends AbsNiDongDeSingleListFragment {

    /* renamed from: o0 */
    public static final /* synthetic */ int f20279o0 = 0;

    /* renamed from: l0 */
    public int f20281l0;

    /* renamed from: n0 */
    public LTCategoryListAdapter f20283n0;

    /* renamed from: k0 */
    public Map<Integer, View> f20280k0 = new LinkedHashMap();

    /* renamed from: m0 */
    public boolean f20282m0 = true;

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f20280k0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        Bundle bundle = this.f26013f;
        if (bundle != null) {
            int i = bundle.getInt("key_activity_param_platform");
            this.f20281l0 = i;
            this.f20282m0 = LSJUtil.m6734z(i);
        }
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: e1 */
    public View mo59e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f20280k0;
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
        recyclerView.setBackgroundColor(m939Q().getColor(!this.f20282m0 ? R.color.nana_common_bg : R.color.white));
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: g1 */
    public void mo57g1(SmartRefreshLayout smartRefreshLayout) {
        C5964j.m2153e(smartRefreshLayout, "refreshLayout");
        MaterialHeader materialHeader = new MaterialHeader(m946M0());
        materialHeader.m11342j(R.color.mm_primary_color);
        smartRefreshLayout.m11341A(materialHeader);
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: h1 */
    public RecyclerView.AbstractC0169o mo56h1() {
        return new StaggeredGridLayoutManager(3, 1);
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: i1 */
    public void mo55i1(boolean z) {
        if (z) {
            ((SmartRefreshLayout) mo59e1(R.id.refreshLayout)).m11331l();
        }
        Objects.requireNonNull(LTApi.f18183a);
        if (LTApi.C4641a.f18185b != null) {
            LutubeHandler bVar = LutubeHandler.f23749a;
            Map<String, String> i = LutubeHandler.m1777i(bVar, C5964j.m2149i("v1/category/", bVar.m1775k() ? "long" : "short"), "views", null, null, 12);
            i.remove("page");
            i.remove("order");
            i.remove("video_type");
            String j = bVar.m1776j(i);
            CompositeDisposable aVar = this.f9200e0;
            LTApi rVar = LTApi.C4641a.f18185b;
            C5964j.m2155c(rVar);
            aVar.mo1729c(rVar.m4526h(bVar.m1779g(), j).m3723h(C5324o.f20300a).m3719l(Schedulers.f12965b).m3722i(AndroidSchedulers.m3436a()).m3721j(new AbstractC5960c() { // from class: tencent.sh.q
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    LTCategoryListFragment b0Var = LTCategoryListFragment.this;
                    List list = (List) obj;
                    int i2 = LTCategoryListFragment.f20279o0;
                    C5964j.m2153e(b0Var, "this$0");
                    C5964j.m2154d(list, "it");
                    ((SmartRefreshLayout) b0Var.mo59e1(R.id.refreshLayout)).m11329q();
                    LTCategoryListAdapter a0Var = b0Var.f20283n0;
                    if (a0Var != null) {
                        a0Var.m8735r(list);
                    } else {
                        C5964j.m2147k("adapter");
                        throw null;
                    }
                }
            }, C6840a.f25597d, C6840a.f25595b, C6840a.f25596c));
        }
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: j1 */
    public Object mo54j1() {
        LTCategoryListAdapter a0Var = this.f20283n0;
        if (a0Var != null) {
            return a0Var;
        }
        C5964j.m2147k("adapter");
        throw null;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: k1 */
    public RecyclerView.AbstractC0168n mo53k1() {
        return new GridSpacingItemDecoration((int) OkHttpUtils.m3777r(15.0f), true, 0, 0, 12);
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f20280k0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: l1 */
    public void mo52l1() {
        LTCategoryListAdapter a0Var = new LTCategoryListAdapter(this, this.f20282m0, R.layout.lt_category_item);
        this.f20283n0 = a0Var;
        if (a0Var != null) {
            a0Var.f8760i = new AbstractC2229c() { // from class: tencent.sh.p
                @Override // tencent.p244h3.AbstractC2229c
                /* renamed from: a */
                public final void mo60a(BaseQuickAdapter bVar, View view, int i) {
                    LTCategoryListFragment b0Var = LTCategoryListFragment.this;
                    int i2 = LTCategoryListFragment.f20279o0;
                    C5964j.m2153e(b0Var, "this$0");
                    C5964j.m2153e(bVar, "adapter");
                    C5964j.m2153e(view, "view");
                    Object obj = bVar.f8752a.get(i);
                    LTCategoryModel lTCategoryModel = obj instanceof LTCategoryModel ? (LTCategoryModel) obj : null;
                    if (lTCategoryModel != null) {
                        Context M0 = b0Var.m946M0();
                        Context M02 = b0Var.m946M0();
                        C5964j.m2154d(M02, "requireContext()");
                        String category_name = lTCategoryModel.getCategory_name();
                        String valueOf = String.valueOf(lTCategoryModel.getCategory_id());
                        int i3 = b0Var.f20281l0;
                        C5964j.m2153e(M02, UContent.f3484Q);
                        C5964j.m2153e(category_name, "title");
                        C5964j.m2153e(valueOf, "id");
                        Intent intent = new Intent(M02, LTCategoryDetailMainActivity.class);
                        intent.putExtra("key_activity_param_1", valueOf);
                        intent.putExtra("key_activity_param_title", category_name);
                        intent.putExtra("key_activity_param_platform", i3);
                        M0.startActivity(intent);
                    }
                }
            };
        } else {
            C5964j.m2147k("adapter");
            throw null;
        }
    }
}

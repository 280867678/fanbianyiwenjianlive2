package tencent.p289ih;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.nidongde.lsj.api.model.response.LSJCategory;
import com.qq.ssw.v2.nidongde.lsj.video.LSJVideoMainTabActivity;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.umeng.analytics.pro.UContent;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p019a.LoadMoreModule;
import tencent.p141dq.GridSpacingItemDecoration;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.AbsNiDongDeSingleListFragment;
import tencent.p244h3.AbstractC2229c;
import tencent.p258hh.LSJApi;
import tencent.p362ks.Schedulers;
import tencent.p453nq.RefreshLayout;
import tencent.p546qq.OnRefreshListener;
import tencent.p562rb.OkHttpUtils;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;

/* renamed from: tencent.ih.g */
/* loaded from: classes.dex */
public final class LSJCategoriesFragment extends AbsNiDongDeSingleListFragment {

    /* renamed from: m0 */
    public static final /* synthetic */ int f10887m0 = 0;

    /* renamed from: k0 */
    public Map<Integer, View> f10888k0 = new LinkedHashMap();

    /* renamed from: l0 */
    public LSJCategoriesAdapter f10889l0;

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.common_fragment_video_list;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f10888k0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: e1 */
    public View mo59e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f10888k0;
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
        C5964j.m2153e(recyclerView, "recyclerView");
        recyclerView.setBackgroundResource(R.color.lsg_bg);
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: g1 */
    public void mo57g1(SmartRefreshLayout smartRefreshLayout) {
        C5964j.m2153e(smartRefreshLayout, "refreshLayout");
        ClassicsHeader classicsHeader = new ClassicsHeader(m946M0());
        classicsHeader.m11345m(R.color.lsg_bg);
        smartRefreshLayout.m11341A(classicsHeader);
        smartRefreshLayout.f3321l0 = new OnRefreshListener() { // from class: tencent.ih.e
            @Override // tencent.p546qq.OnRefreshListener
            /* renamed from: a */
            public final void mo50a(RefreshLayout fVar) {
                LSJCategoriesFragment gVar = LSJCategoriesFragment.this;
                int i = LSJCategoriesFragment.f10887m0;
                C5964j.m2153e(gVar, "this$0");
                C5964j.m2153e(fVar, "it");
                gVar.mo55i1(false);
            }
        };
        smartRefreshLayout.setBackgroundColor(m939Q().getColor(R.color.lsg_bg));
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: h1 */
    public RecyclerView.AbstractC0169o mo56h1() {
        return new GridLayoutManager(m946M0(), 2);
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: i1 */
    public void mo55i1(boolean z) {
        if (z) {
            ((SmartRefreshLayout) mo59e1(R.id.refreshLayout)).m11331l();
        }
        Objects.requireNonNull(LSJApi.f10317a);
        LSJApi eVar = LSJApi.C2298a.f10319b;
        if (eVar != null) {
            CompositeDisposable aVar = this.f9200e0;
            C5964j.m2155c(eVar);
            aVar.mo1729c(eVar.m8262b(0).m3712c(C2437b.f10882a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.ih.c
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    LSJCategoriesFragment gVar = LSJCategoriesFragment.this;
                    List list = (List) obj;
                    int i = LSJCategoriesFragment.f10887m0;
                    C5964j.m2153e(gVar, "this$0");
                    ((SmartRefreshLayout) gVar.mo59e1(R.id.refreshLayout)).m11329q();
                    LSJCategoriesAdapter fVar = gVar.f10889l0;
                    if (fVar != null) {
                        fVar.m8741i().m9963f();
                        C5964j.m2154d(list, "it");
                        LSJCategoriesAdapter fVar2 = gVar.f10889l0;
                        if (fVar2 != null) {
                            fVar2.m8735r(list);
                        } else {
                            C5964j.m2147k("adapter");
                            throw null;
                        }
                    } else {
                        C5964j.m2147k("adapter");
                        throw null;
                    }
                }
            }, new AbstractC5960c() { // from class: tencent.ih.a
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    LSJCategoriesFragment gVar = LSJCategoriesFragment.this;
                    Throwable th = (Throwable) obj;
                    int i = LSJCategoriesFragment.f10887m0;
                    C5964j.m2153e(gVar, "this$0");
                    ((SmartRefreshLayout) gVar.mo59e1(R.id.refreshLayout)).m11329q();
                    LSJCategoriesAdapter fVar = gVar.f10889l0;
                    if (fVar != null) {
                        fVar.m8741i().m9963f();
                        LSJCategoriesAdapter fVar2 = gVar.f10889l0;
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
        LSJCategoriesAdapter fVar = this.f10889l0;
        if (fVar != null) {
            return fVar;
        }
        C5964j.m2147k("adapter");
        throw null;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: k1 */
    public RecyclerView.AbstractC0168n mo53k1() {
        return new GridSpacingItemDecoration((int) OkHttpUtils.m3777r(8.0f), false, 0, 0, 14);
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f10888k0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: l1 */
    public void mo52l1() {
        LSJCategoriesAdapter fVar = new LSJCategoriesAdapter(this, R.layout.lsj_category_item);
        this.f10889l0 = fVar;
        if (fVar != null) {
            fVar.f8760i = new AbstractC2229c() { // from class: tencent.ih.d
                @Override // tencent.p244h3.AbstractC2229c
                /* renamed from: a */
                public final void mo60a(BaseQuickAdapter bVar, View view, int i) {
                    LSJCategoriesFragment gVar = LSJCategoriesFragment.this;
                    int i2 = LSJCategoriesFragment.f10887m0;
                    C5964j.m2153e(gVar, "this$0");
                    C5964j.m2153e(bVar, "adapter");
                    C5964j.m2153e(view, "view");
                    Object obj = bVar.f8752a.get(i);
                    LSJCategory lSJCategory = obj instanceof LSJCategory ? (LSJCategory) obj : null;
                    if (lSJCategory != null) {
                        Context M0 = gVar.m946M0();
                        C5964j.m2154d(M0, "requireContext()");
                        int choiceId = lSJCategory.getChoiceId();
                        String choiceTitle = lSJCategory.getChoiceTitle();
                        C5964j.m2153e(M0, UContent.f3484Q);
                        C5964j.m2153e(choiceTitle, "title");
                        Intent intent = new Intent(M0, LSJVideoMainTabActivity.class);
                        intent.putExtra("key_activity_param_1", choiceId);
                        intent.putExtra("key_activity_param_3", choiceTitle);
                        gVar.m926W0(intent);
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

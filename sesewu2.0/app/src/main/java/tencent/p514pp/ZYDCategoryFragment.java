package tencent.p514pp;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.nidongde.zyd.api.model.request.ZYDCategoryRequest;
import com.qq.ssw.v2.nidongde.zyd.api.model.response.ZYDCategory;
import com.qq.ssw.v2.nidongde.zyd.category.ZYDCategoryDetailActivity;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.header.MaterialHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.umeng.analytics.pro.UContent;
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
import tencent.p483op.ZYDApi;
import tencent.p562rb.OkHttpUtils;
import tencent.p578rr.Single;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;

/* renamed from: tencent.pp.f */
/* loaded from: classes.dex */
public final class ZYDCategoryFragment extends AbsNiDongDeSingleListFragment {

    /* renamed from: n0 */
    public static final /* synthetic */ int f17319n0 = 0;

    /* renamed from: k0 */
    public Map<Integer, View> f17320k0 = new LinkedHashMap();

    /* renamed from: l0 */
    public String f17321l0 = "";

    /* renamed from: m0 */
    public ZYDCategoriesAdapter f17322m0;

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_lt_videos_list;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f17320k0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        String string = m948L0().getString("LT_VIDEOS_PATH_KEY");
        C5964j.m2155c(string);
        C5964j.m2154d(string, "requireArguments().getString(LT_VIDEOS_PATH_KEY)!!");
        this.f17321l0 = string;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: e1 */
    public View mo59e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f17320k0;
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
        int i;
        if (z) {
            ((SmartRefreshLayout) mo59e1(R.id.refreshLayout)).m11331l();
        }
        Objects.requireNonNull(ZYDApi.f16538a);
        if (ZYDApi.C4205a.f16540b != null) {
            CompositeDisposable aVar = this.f9200e0;
            String str = this.f17321l0;
            int hashCode = str.hashCode();
            if (hashCode == -227846729) {
                if (str.equals("%E6%AC%A7%E7%BE%8E")) {
                    i = 3;
                    ZYDApi aVar2 = ZYDApi.C4205a.f16540b;
                    C5964j.m2155c(aVar2);
                    Single<R> c = aVar2.m5293f(new ZYDCategoryRequest(String.valueOf(i))).m3712c(C4380d.f17317a);
                    C5964j.m2154d(c, "ZYDApi.api!!.fetchCatego…t.data.cateList\n        }");
                    aVar.mo1729c(c.m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.pp.b
                        @Override // tencent.p702vr.AbstractC5960c
                        public final void accept(Object obj) {
                            ZYDCategoryFragment fVar = ZYDCategoryFragment.this;
                            List list = (List) obj;
                            int i2 = ZYDCategoryFragment.f17319n0;
                            C5964j.m2153e(fVar, "this$0");
                            ((SmartRefreshLayout) fVar.mo59e1(R.id.refreshLayout)).m11329q();
                            ZYDCategoriesAdapter eVar = fVar.f17322m0;
                            if (eVar != null) {
                                eVar.m8741i().m9963f();
                                C5964j.m2154d(list, "it");
                                ZYDCategoriesAdapter eVar2 = fVar.f17322m0;
                                if (eVar2 != null) {
                                    eVar2.m8735r(list);
                                } else {
                                    C5964j.m2147k("adapter");
                                    throw null;
                                }
                            } else {
                                C5964j.m2147k("adapter");
                                throw null;
                            }
                        }
                    }, new AbstractC5960c() { // from class: tencent.pp.a
                        @Override // tencent.p702vr.AbstractC5960c
                        public final void accept(Object obj) {
                            ZYDCategoryFragment fVar = ZYDCategoryFragment.this;
                            Throwable th = (Throwable) obj;
                            int i2 = ZYDCategoryFragment.f17319n0;
                            C5964j.m2153e(fVar, "this$0");
                            ((SmartRefreshLayout) fVar.mo59e1(R.id.refreshLayout)).m11329q();
                            ZYDCategoriesAdapter eVar = fVar.f17322m0;
                            if (eVar != null) {
                                eVar.m8741i().m9963f();
                                ZYDCategoriesAdapter eVar2 = fVar.f17322m0;
                                if (eVar2 != null) {
                                    LoadMoreModule.m9962g(eVar2.m8741i(), false, 1, null);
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
                i = 13;
                ZYDApi aVar22 = ZYDApi.C4205a.f16540b;
                C5964j.m2155c(aVar22);
                Single<R> c2 = aVar22.m5293f(new ZYDCategoryRequest(String.valueOf(i))).m3712c(C4380d.f17317a);
                C5964j.m2154d(c2, "ZYDApi.api!!.fetchCatego…t.data.cateList\n        }");
                aVar.mo1729c(c2.m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.pp.b
                    @Override // tencent.p702vr.AbstractC5960c
                    public final void accept(Object obj) {
                        ZYDCategoryFragment fVar = ZYDCategoryFragment.this;
                        List list = (List) obj;
                        int i2 = ZYDCategoryFragment.f17319n0;
                        C5964j.m2153e(fVar, "this$0");
                        ((SmartRefreshLayout) fVar.mo59e1(R.id.refreshLayout)).m11329q();
                        ZYDCategoriesAdapter eVar = fVar.f17322m0;
                        if (eVar != null) {
                            eVar.m8741i().m9963f();
                            C5964j.m2154d(list, "it");
                            ZYDCategoriesAdapter eVar2 = fVar.f17322m0;
                            if (eVar2 != null) {
                                eVar2.m8735r(list);
                            } else {
                                C5964j.m2147k("adapter");
                                throw null;
                            }
                        } else {
                            C5964j.m2147k("adapter");
                            throw null;
                        }
                    }
                }, new AbstractC5960c() { // from class: tencent.pp.a
                    @Override // tencent.p702vr.AbstractC5960c
                    public final void accept(Object obj) {
                        ZYDCategoryFragment fVar = ZYDCategoryFragment.this;
                        Throwable th = (Throwable) obj;
                        int i2 = ZYDCategoryFragment.f17319n0;
                        C5964j.m2153e(fVar, "this$0");
                        ((SmartRefreshLayout) fVar.mo59e1(R.id.refreshLayout)).m11329q();
                        ZYDCategoriesAdapter eVar = fVar.f17322m0;
                        if (eVar != null) {
                            eVar.m8741i().m9963f();
                            ZYDCategoriesAdapter eVar2 = fVar.f17322m0;
                            if (eVar2 != null) {
                                LoadMoreModule.m9962g(eVar2.m8741i(), false, 1, null);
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
            } else if (hashCode != 907276504) {
                if (hashCode == 1901269885 && str.equals("%E5%9B%BD%E4%BA%A7")) {
                    i = 1;
                    ZYDApi aVar222 = ZYDApi.C4205a.f16540b;
                    C5964j.m2155c(aVar222);
                    Single<R> c22 = aVar222.m5293f(new ZYDCategoryRequest(String.valueOf(i))).m3712c(C4380d.f17317a);
                    C5964j.m2154d(c22, "ZYDApi.api!!.fetchCatego…t.data.cateList\n        }");
                    aVar.mo1729c(c22.m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.pp.b
                        @Override // tencent.p702vr.AbstractC5960c
                        public final void accept(Object obj) {
                            ZYDCategoryFragment fVar = ZYDCategoryFragment.this;
                            List list = (List) obj;
                            int i2 = ZYDCategoryFragment.f17319n0;
                            C5964j.m2153e(fVar, "this$0");
                            ((SmartRefreshLayout) fVar.mo59e1(R.id.refreshLayout)).m11329q();
                            ZYDCategoriesAdapter eVar = fVar.f17322m0;
                            if (eVar != null) {
                                eVar.m8741i().m9963f();
                                C5964j.m2154d(list, "it");
                                ZYDCategoriesAdapter eVar2 = fVar.f17322m0;
                                if (eVar2 != null) {
                                    eVar2.m8735r(list);
                                } else {
                                    C5964j.m2147k("adapter");
                                    throw null;
                                }
                            } else {
                                C5964j.m2147k("adapter");
                                throw null;
                            }
                        }
                    }, new AbstractC5960c() { // from class: tencent.pp.a
                        @Override // tencent.p702vr.AbstractC5960c
                        public final void accept(Object obj) {
                            ZYDCategoryFragment fVar = ZYDCategoryFragment.this;
                            Throwable th = (Throwable) obj;
                            int i2 = ZYDCategoryFragment.f17319n0;
                            C5964j.m2153e(fVar, "this$0");
                            ((SmartRefreshLayout) fVar.mo59e1(R.id.refreshLayout)).m11329q();
                            ZYDCategoriesAdapter eVar = fVar.f17322m0;
                            if (eVar != null) {
                                eVar.m8741i().m9963f();
                                ZYDCategoriesAdapter eVar2 = fVar.f17322m0;
                                if (eVar2 != null) {
                                    LoadMoreModule.m9962g(eVar2.m8741i(), false, 1, null);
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
                i = 13;
                ZYDApi aVar2222 = ZYDApi.C4205a.f16540b;
                C5964j.m2155c(aVar2222);
                Single<R> c222 = aVar2222.m5293f(new ZYDCategoryRequest(String.valueOf(i))).m3712c(C4380d.f17317a);
                C5964j.m2154d(c222, "ZYDApi.api!!.fetchCatego…t.data.cateList\n        }");
                aVar.mo1729c(c222.m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.pp.b
                    @Override // tencent.p702vr.AbstractC5960c
                    public final void accept(Object obj) {
                        ZYDCategoryFragment fVar = ZYDCategoryFragment.this;
                        List list = (List) obj;
                        int i2 = ZYDCategoryFragment.f17319n0;
                        C5964j.m2153e(fVar, "this$0");
                        ((SmartRefreshLayout) fVar.mo59e1(R.id.refreshLayout)).m11329q();
                        ZYDCategoriesAdapter eVar = fVar.f17322m0;
                        if (eVar != null) {
                            eVar.m8741i().m9963f();
                            C5964j.m2154d(list, "it");
                            ZYDCategoriesAdapter eVar2 = fVar.f17322m0;
                            if (eVar2 != null) {
                                eVar2.m8735r(list);
                            } else {
                                C5964j.m2147k("adapter");
                                throw null;
                            }
                        } else {
                            C5964j.m2147k("adapter");
                            throw null;
                        }
                    }
                }, new AbstractC5960c() { // from class: tencent.pp.a
                    @Override // tencent.p702vr.AbstractC5960c
                    public final void accept(Object obj) {
                        ZYDCategoryFragment fVar = ZYDCategoryFragment.this;
                        Throwable th = (Throwable) obj;
                        int i2 = ZYDCategoryFragment.f17319n0;
                        C5964j.m2153e(fVar, "this$0");
                        ((SmartRefreshLayout) fVar.mo59e1(R.id.refreshLayout)).m11329q();
                        ZYDCategoriesAdapter eVar = fVar.f17322m0;
                        if (eVar != null) {
                            eVar.m8741i().m9963f();
                            ZYDCategoriesAdapter eVar2 = fVar.f17322m0;
                            if (eVar2 != null) {
                                LoadMoreModule.m9962g(eVar2.m8741i(), false, 1, null);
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
            } else {
                if (str.equals("%E6%97%A5%E9%9F%A9")) {
                    i = 2;
                    ZYDApi aVar22222 = ZYDApi.C4205a.f16540b;
                    C5964j.m2155c(aVar22222);
                    Single<R> c2222 = aVar22222.m5293f(new ZYDCategoryRequest(String.valueOf(i))).m3712c(C4380d.f17317a);
                    C5964j.m2154d(c2222, "ZYDApi.api!!.fetchCatego…t.data.cateList\n        }");
                    aVar.mo1729c(c2222.m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.pp.b
                        @Override // tencent.p702vr.AbstractC5960c
                        public final void accept(Object obj) {
                            ZYDCategoryFragment fVar = ZYDCategoryFragment.this;
                            List list = (List) obj;
                            int i2 = ZYDCategoryFragment.f17319n0;
                            C5964j.m2153e(fVar, "this$0");
                            ((SmartRefreshLayout) fVar.mo59e1(R.id.refreshLayout)).m11329q();
                            ZYDCategoriesAdapter eVar = fVar.f17322m0;
                            if (eVar != null) {
                                eVar.m8741i().m9963f();
                                C5964j.m2154d(list, "it");
                                ZYDCategoriesAdapter eVar2 = fVar.f17322m0;
                                if (eVar2 != null) {
                                    eVar2.m8735r(list);
                                } else {
                                    C5964j.m2147k("adapter");
                                    throw null;
                                }
                            } else {
                                C5964j.m2147k("adapter");
                                throw null;
                            }
                        }
                    }, new AbstractC5960c() { // from class: tencent.pp.a
                        @Override // tencent.p702vr.AbstractC5960c
                        public final void accept(Object obj) {
                            ZYDCategoryFragment fVar = ZYDCategoryFragment.this;
                            Throwable th = (Throwable) obj;
                            int i2 = ZYDCategoryFragment.f17319n0;
                            C5964j.m2153e(fVar, "this$0");
                            ((SmartRefreshLayout) fVar.mo59e1(R.id.refreshLayout)).m11329q();
                            ZYDCategoriesAdapter eVar = fVar.f17322m0;
                            if (eVar != null) {
                                eVar.m8741i().m9963f();
                                ZYDCategoriesAdapter eVar2 = fVar.f17322m0;
                                if (eVar2 != null) {
                                    LoadMoreModule.m9962g(eVar2.m8741i(), false, 1, null);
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
                i = 13;
                ZYDApi aVar222222 = ZYDApi.C4205a.f16540b;
                C5964j.m2155c(aVar222222);
                Single<R> c22222 = aVar222222.m5293f(new ZYDCategoryRequest(String.valueOf(i))).m3712c(C4380d.f17317a);
                C5964j.m2154d(c22222, "ZYDApi.api!!.fetchCatego…t.data.cateList\n        }");
                aVar.mo1729c(c22222.m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.pp.b
                    @Override // tencent.p702vr.AbstractC5960c
                    public final void accept(Object obj) {
                        ZYDCategoryFragment fVar = ZYDCategoryFragment.this;
                        List list = (List) obj;
                        int i2 = ZYDCategoryFragment.f17319n0;
                        C5964j.m2153e(fVar, "this$0");
                        ((SmartRefreshLayout) fVar.mo59e1(R.id.refreshLayout)).m11329q();
                        ZYDCategoriesAdapter eVar = fVar.f17322m0;
                        if (eVar != null) {
                            eVar.m8741i().m9963f();
                            C5964j.m2154d(list, "it");
                            ZYDCategoriesAdapter eVar2 = fVar.f17322m0;
                            if (eVar2 != null) {
                                eVar2.m8735r(list);
                            } else {
                                C5964j.m2147k("adapter");
                                throw null;
                            }
                        } else {
                            C5964j.m2147k("adapter");
                            throw null;
                        }
                    }
                }, new AbstractC5960c() { // from class: tencent.pp.a
                    @Override // tencent.p702vr.AbstractC5960c
                    public final void accept(Object obj) {
                        ZYDCategoryFragment fVar = ZYDCategoryFragment.this;
                        Throwable th = (Throwable) obj;
                        int i2 = ZYDCategoryFragment.f17319n0;
                        C5964j.m2153e(fVar, "this$0");
                        ((SmartRefreshLayout) fVar.mo59e1(R.id.refreshLayout)).m11329q();
                        ZYDCategoriesAdapter eVar = fVar.f17322m0;
                        if (eVar != null) {
                            eVar.m8741i().m9963f();
                            ZYDCategoriesAdapter eVar2 = fVar.f17322m0;
                            if (eVar2 != null) {
                                LoadMoreModule.m9962g(eVar2.m8741i(), false, 1, null);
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

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: j1 */
    public Object mo54j1() {
        ZYDCategoriesAdapter eVar = this.f17322m0;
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
        this.f17320k0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: l1 */
    public void mo52l1() {
        ZYDCategoriesAdapter eVar = new ZYDCategoriesAdapter(this, R.layout.zyd_category_item);
        this.f17322m0 = eVar;
        if (eVar != null) {
            eVar.f8760i = new AbstractC2229c() { // from class: tencent.pp.c
                @Override // tencent.p244h3.AbstractC2229c
                /* renamed from: a */
                public final void mo60a(BaseQuickAdapter bVar, View view, int i) {
                    ZYDCategoryFragment fVar = ZYDCategoryFragment.this;
                    int i2 = ZYDCategoryFragment.f17319n0;
                    C5964j.m2153e(fVar, "this$0");
                    C5964j.m2153e(bVar, "adapter");
                    C5964j.m2153e(view, "view");
                    Object obj = bVar.f8752a.get(i);
                    ZYDCategory zYDCategory = obj instanceof ZYDCategory ? (ZYDCategory) obj : null;
                    if (zYDCategory != null) {
                        Context M0 = fVar.m946M0();
                        C5964j.m2154d(M0, "requireContext()");
                        String title = zYDCategory.getTitle();
                        String valueOf = String.valueOf(zYDCategory.getId());
                        C5964j.m2153e(M0, UContent.f3484Q);
                        C5964j.m2153e(title, "title");
                        C5964j.m2153e(valueOf, "id");
                        Intent intent = new Intent(M0, ZYDCategoryDetailActivity.class);
                        intent.putExtra("key_activity_param_1", valueOf);
                        intent.putExtra("key_activity_param_title", title);
                        fVar.m926W0(intent);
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

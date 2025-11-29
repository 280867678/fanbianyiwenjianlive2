package tencent.p599sh;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.qq.ssw.v2.nidongde.lutube.api.model.LTAvActorModel;
import com.qq.ssw.v2.nidongde.lutube.p013av.LTAVActorVideosActivity;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.header.MaterialHeader;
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
import tencent.p244h3.OnLoadMoreListener;
import tencent.p362ks.Schedulers;
import tencent.p444nh.LSJUtil;
import tencent.p537qh.LTApi;
import tencent.p562rb.OkHttpUtils;
import tencent.p578rr.Observable;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p723wh.LutubeHandler;
import tencent.p764xr.C6840a;

/* renamed from: tencent.sh.s */
/* loaded from: classes.dex */
public final class LTAVActorListFragment extends AbsNiDongDeSingleListFragment {

    /* renamed from: p0 */
    public static final /* synthetic */ int f20305p0 = 0;

    /* renamed from: l0 */
    public LTAVActorListAdapter f20307l0;

    /* renamed from: m0 */
    public int f20308m0;

    /* renamed from: n0 */
    public int f20309n0;

    /* renamed from: k0 */
    public Map<Integer, View> f20306k0 = new LinkedHashMap();

    /* renamed from: o0 */
    public int f20310o0 = -1;

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f20306k0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        Bundle bundle = this.f26013f;
        if (bundle != null) {
            this.f20309n0 = bundle.getInt("key_activity_param_platform");
            this.f20310o0 = bundle.getInt("key_activity_param_1");
        }
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: e1 */
    public View mo59e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f20306k0;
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
        recyclerView.setBackgroundColor(m939Q().getColor(LSJUtil.m6763C() ? R.color.nana_common_bg : R.color.white));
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
        return new StaggeredGridLayoutManager(4, 1);
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: i1 */
    public void mo55i1(boolean z) {
        if (z) {
            ((SmartRefreshLayout) mo59e1(R.id.refreshLayout)).m11331l();
        }
        this.f20308m0 = 0;
        m3509o1();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: j1 */
    public Object mo54j1() {
        LTAVActorListAdapter rVar = this.f20307l0;
        if (rVar != null) {
            return rVar;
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
        this.f20306k0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: l1 */
    public void mo52l1() {
        LTAVActorListAdapter rVar = new LTAVActorListAdapter(this, LSJUtil.m6737w() || LSJUtil.m6735y(), R.layout.lt_av_avator_item);
        this.f20307l0 = rVar;
        if (rVar != null) {
            rVar.m8741i().m9960i(true);
            LTAVActorListAdapter rVar2 = this.f20307l0;
            if (rVar2 != null) {
                LoadMoreModule i = rVar2.m8741i();
                i.f5110a = new OnLoadMoreListener() { // from class: tencent.sh.d
                    @Override // tencent.p244h3.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo82a() {
                        LTAVActorListFragment sVar = LTAVActorListFragment.this;
                        int i2 = LTAVActorListFragment.f20305p0;
                        C5964j.m2153e(sVar, "this$0");
                        sVar.m3509o1();
                    }
                };
                i.m9960i(true);
                LTAVActorListAdapter rVar3 = this.f20307l0;
                if (rVar3 != null) {
                    rVar3.f8760i = new AbstractC2229c() { // from class: tencent.sh.f
                        @Override // tencent.p244h3.AbstractC2229c
                        /* renamed from: a */
                        public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                            LTAVActorListFragment sVar = LTAVActorListFragment.this;
                            int i3 = LTAVActorListFragment.f20305p0;
                            C5964j.m2153e(sVar, "this$0");
                            C5964j.m2153e(bVar, "adapter");
                            C5964j.m2153e(view, "view");
                            Object obj = bVar.f8752a.get(i2);
                            LTAvActorModel lTAvActorModel = obj instanceof LTAvActorModel ? (LTAvActorModel) obj : null;
                            if (lTAvActorModel != null) {
                                Context M0 = sVar.m946M0();
                                Context M02 = sVar.m946M0();
                                C5964j.m2154d(M02, "requireContext()");
                                String actor_name = lTAvActorModel.getActor_name();
                                String valueOf = String.valueOf(lTAvActorModel.getActor_id());
                                int i4 = sVar.f20309n0;
                                C5964j.m2153e(M02, UContent.f3484Q);
                                C5964j.m2153e(actor_name, "title");
                                C5964j.m2153e(valueOf, "id");
                                Intent intent = new Intent(M02, LTAVActorVideosActivity.class);
                                intent.putExtra("key_activity_param_1", valueOf);
                                intent.putExtra("key_activity_param_title", actor_name);
                                intent.putExtra("key_activity_param_platform", i4);
                                M0.startActivity(intent);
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
        } else {
            C5964j.m2147k("adapter");
            throw null;
        }
    }

    /* renamed from: o1 */
    public final void m3509o1() {
        Observable gVar;
        LTApi.C4641a aVar = LTApi.f18183a;
        Objects.requireNonNull(aVar);
        if (LTApi.C4641a.f18185b != null) {
            final int i = this.f20308m0 + 1;
            CompositeDisposable aVar2 = this.f9200e0;
            LutubeHandler bVar = LutubeHandler.f23749a;
            int i2 = this.f20310o0;
            Map<String, String> i3 = LutubeHandler.m1777i(bVar, "v1/actors", String.valueOf(i), "views", null, 8);
            i3.remove("video_type");
            if (LSJUtil.m6737w()) {
                i3.remove("method");
                i3.put("type", String.valueOf(i2));
            }
            String j = bVar.m1776j(i3);
            if (LSJUtil.m6737w()) {
                Objects.requireNonNull(aVar);
                LTApi rVar = LTApi.C4641a.f18185b;
                C5964j.m2155c(rVar);
                gVar = rVar.m4514t(j).m3723h(C5310a.f20275a);
                C5964j.m2154d(gVar, "{\n            LTApi.api!…              }\n        }");
            } else {
                Objects.requireNonNull(aVar);
                LTApi rVar2 = LTApi.C4641a.f18185b;
                C5964j.m2155c(rVar2);
                gVar = rVar2.m4527g(bVar.m1779g(), j).m3723h(C5312c.f20284a);
                C5964j.m2154d(gVar, "{\n            LTApi.api!…              }\n        }");
            }
            aVar2.mo1729c(gVar.m3719l(Schedulers.f12965b).m3722i(AndroidSchedulers.m3436a()).m3721j(new AbstractC5960c() { // from class: tencent.sh.e
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    LTAVActorListFragment sVar = LTAVActorListFragment.this;
                    int i4 = i;
                    List list = (List) obj;
                    int i5 = LTAVActorListFragment.f20305p0;
                    C5964j.m2153e(sVar, "this$0");
                    ((SmartRefreshLayout) sVar.mo59e1(R.id.refreshLayout)).m11329q();
                    LTAVActorListAdapter rVar3 = sVar.f20307l0;
                    if (rVar3 != null) {
                        rVar3.m8741i().m9963f();
                        C5964j.m2154d(list, "it");
                        ((SmartRefreshLayout) sVar.mo59e1(R.id.refreshLayout)).m11329q();
                        if (list.isEmpty()) {
                            LTAVActorListAdapter rVar4 = sVar.f20307l0;
                            if (rVar4 != null) {
                                LoadMoreModule.m9962g(rVar4.m8741i(), false, 1, null);
                            } else {
                                C5964j.m2147k("adapter");
                                throw null;
                            }
                        } else {
                            if (i4 == 1) {
                                LTAVActorListAdapter rVar5 = sVar.f20307l0;
                                if (rVar5 != null) {
                                    rVar5.m8735r(list);
                                } else {
                                    C5964j.m2147k("adapter");
                                    throw null;
                                }
                            } else {
                                LTAVActorListAdapter rVar6 = sVar.f20307l0;
                                if (rVar6 != null) {
                                    rVar6.m8747b(list);
                                } else {
                                    C5964j.m2147k("adapter");
                                    throw null;
                                }
                            }
                            sVar.f20308m0 = i4;
                        }
                    } else {
                        C5964j.m2147k("adapter");
                        throw null;
                    }
                }
            }, new AbstractC5960c() { // from class: tencent.sh.b
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    LTAVActorListFragment sVar = LTAVActorListFragment.this;
                    Throwable th = (Throwable) obj;
                    int i4 = LTAVActorListFragment.f20305p0;
                    C5964j.m2153e(sVar, "this$0");
                    ((SmartRefreshLayout) sVar.mo59e1(R.id.refreshLayout)).m11329q();
                    LTAVActorListAdapter rVar3 = sVar.f20307l0;
                    if (rVar3 != null) {
                        rVar3.m8741i().m9963f();
                        LTAVActorListAdapter rVar4 = sVar.f20307l0;
                        if (rVar4 != null) {
                            LoadMoreModule.m9962g(rVar4.m8741i(), false, 1, null);
                            AnimatorSetCompat.m2317s0("无更多更数据");
                            return;
                        }
                        C5964j.m2147k("adapter");
                        throw null;
                    }
                    C5964j.m2147k("adapter");
                    throw null;
                }
            }, C6840a.f25595b, C6840a.f25596c));
        }
    }
}

package tencent.p446nj;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.analytics.Report;
import com.qq.ssw.v2.nidongde.ningmeng.api.model.request.NMCommonRequestPageModel;
import com.qq.ssw.v2.nidongde.ningmeng.api.model.request.NMRequestChannelVideosModel;
import com.qq.ssw.v2.nidongde.ningmeng.api.model.request.NMRequestVideoByLabel;
import com.qq.ssw.v2.nidongde.ningmeng.api.model.response.NingMengVideo;
import com.qq.ssw.v2.nidongde.ningmeng.search.NingMengSearchActivity;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p019a.LoadMoreModule;
import tencent.p127dc.C1567z;
import tencent.p141dq.VerticalLinearLayoutSpaceItemDecoration;
import tencent.p179f0.ContextCompat;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.AbsNiDongDeSingleListFragment;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p331js.RxJavaPlugins;
import tencent.p362ks.Schedulers;
import tencent.p415mj.NingMengApi;
import tencent.p453nq.RefreshLayout;
import tencent.p523q3.Video;
import tencent.p542qm.EnumC4689a;
import tencent.p546qq.OnRefreshListener;
import tencent.p562rb.OkHttpUtils;
import tencent.p578rr.Single;
import tencent.p605sn.XJUtil;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p768y0.ActivityC6903p;

/* renamed from: tencent.nj.s */
/* loaded from: classes.dex */
public final class NingMengVideosListFragment extends AbsNiDongDeSingleListFragment {

    /* renamed from: p0 */
    public static final /* synthetic */ int f14908p0 = 0;

    /* renamed from: l0 */
    public int f14910l0;

    /* renamed from: o0 */
    public NingMengHomeVideosAdapter f14913o0;

    /* renamed from: k0 */
    public Map<Integer, View> f14909k0 = new LinkedHashMap();

    /* renamed from: m0 */
    public int f14911m0 = -1;

    /* renamed from: n0 */
    public String f14912n0 = "";

    /* renamed from: p1 */
    public static final NingMengVideosListFragment m6724p1(int i, String str) {
        C5964j.m2153e(str, "category");
        NingMengVideosListFragment sVar = new NingMengVideosListFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("NM_VIDEOS_PATH_KEY", i);
        bundle.putString("NM_VIDEOS_CATEGORY_TITLE_KEY", str);
        sVar.m936R0(bundle);
        return sVar;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_fg_videos_list;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f14909k0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        this.f14911m0 = m948L0().getInt("NM_VIDEOS_PATH_KEY", -1);
        String string = m948L0().getString("NM_VIDEOS_CATEGORY_TITLE_KEY");
        C5964j.m2155c(string);
        C5964j.m2154d(string, "requireArguments().getSt…EOS_CATEGORY_TITLE_KEY)!!");
        this.f14912n0 = string;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: e1 */
    public View mo59e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f14909k0;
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
        recyclerView.setBackgroundResource(R.color.fg_action_bar_bg);
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: g1 */
    public void mo57g1(SmartRefreshLayout smartRefreshLayout) {
        C5964j.m2153e(smartRefreshLayout, "refreshLayout");
        ClassicsHeader classicsHeader = new ClassicsHeader(m946M0());
        classicsHeader.m11345m(R.color.fg_action_bar_bg);
        smartRefreshLayout.m11341A(classicsHeader);
        smartRefreshLayout.f3321l0 = new OnRefreshListener() { // from class: tencent.nj.g
            @Override // tencent.p546qq.OnRefreshListener
            /* renamed from: a */
            public final void mo50a(RefreshLayout fVar) {
                NingMengVideosListFragment sVar = NingMengVideosListFragment.this;
                int i = NingMengVideosListFragment.f14908p0;
                C5964j.m2153e(sVar, "this$0");
                C5964j.m2153e(fVar, "it");
                sVar.mo55i1(false);
            }
        };
        smartRefreshLayout.setBackgroundColor(m939Q().getColor(R.color.fg_action_bar_bg));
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
        this.f14910l0 = 0;
        m6725o1();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: j1 */
    public Object mo54j1() {
        NingMengHomeVideosAdapter rVar = this.f14913o0;
        if (rVar != null) {
            return rVar;
        }
        C5964j.m2147k("adapter");
        throw null;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: k1 */
    public RecyclerView.AbstractC0168n mo53k1() {
        return new VerticalLinearLayoutSpaceItemDecoration((int) OkHttpUtils.m3769z(8), (int) OkHttpUtils.m3769z(8), (int) OkHttpUtils.m3769z(8));
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f14909k0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: l1 */
    public void mo52l1() {
        NingMengHomeVideosAdapter rVar = new NingMengHomeVideosAdapter(this, R.layout.fg_home_video_item);
        this.f14913o0 = rVar;
        rVar.m8741i().m9960i(true);
        NingMengHomeVideosAdapter rVar2 = this.f14913o0;
        if (rVar2 != null) {
            LoadMoreModule i = rVar2.m8741i();
            i.f5110a = new OnLoadMoreListener() { // from class: tencent.nj.i
                @Override // tencent.p244h3.OnLoadMoreListener
                /* renamed from: a */
                public final void mo82a() {
                    NingMengVideosListFragment sVar = NingMengVideosListFragment.this;
                    int i2 = NingMengVideosListFragment.f14908p0;
                    C5964j.m2153e(sVar, "this$0");
                    sVar.m6725o1();
                }
            };
            i.m9960i(true);
            NingMengHomeVideosAdapter rVar3 = this.f14913o0;
            if (rVar3 != null) {
                rVar3.f8760i = new AbstractC2229c() { // from class: tencent.nj.n
                    @Override // tencent.p244h3.AbstractC2229c
                    /* renamed from: a */
                    public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                        NingMengVideosListFragment sVar = NingMengVideosListFragment.this;
                        int i3 = NingMengVideosListFragment.f14908p0;
                        C5964j.m2153e(sVar, "this$0");
                        C5964j.m2153e(bVar, "adapter");
                        C5964j.m2153e(view, "view");
                        Object obj = bVar.f8752a.get(i2);
                        NingMengVideo ningMengVideo = obj instanceof NingMengVideo ? (NingMengVideo) obj : null;
                        if (ningMengVideo != null) {
                            EnumC4689a aVar = EnumC4689a.NingMeng;
                            VideoDetailsActivityV2.m11432D(sVar.m946M0(), new Video(ningMengVideo.getId(), ningMengVideo.getTitle(), ningMengVideo.getCover(), "", aVar.serviceName, ningMengVideo.getId()), Boolean.FALSE, new Report.VideoTrackingModel(aVar.type, ningMengVideo.getTitle(), ningMengVideo.getCover(), ningMengVideo.getId(), "", sVar.f14912n0));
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
    /* renamed from: m1 */
    public void mo1237m1() {
        NingMengHomeVideosAdapter rVar = this.f14913o0;
        if (rVar != null) {
            View inflate = m955I().inflate(R.layout.lt_search_input_layout, (ViewGroup) ((RecyclerView) mo59e1(R.id.rv_content)), false);
            EditText editText = (EditText) inflate.findViewById(R.id.search_input);
            Context context = editText.getContext();
            Object obj = ContextCompat.f8603a;
            editText.setBackground(context.getDrawable(R.drawable.nana_shape_search_video));
            editText.setHintTextColor(XJUtil.m3453y(R.color.nana_normal_text_color));
            ImageView imageView = (ImageView) inflate.findViewById(R.id.search_left_icon);
            imageView.setImageTintList(ColorStateList.valueOf(imageView.getResources().getColor(R.color.nana_normal_text_color)));
            View findViewById = inflate.findViewById(R.id.lt_search_cover_view);
            findViewById.setVisibility(0);
            findViewById.setOnClickListener(new View.OnClickListener() { // from class: tencent.nj.j
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    NingMengVideosListFragment sVar = NingMengVideosListFragment.this;
                    int i = NingMengVideosListFragment.f14908p0;
                    C5964j.m2153e(sVar, "this$0");
                    ActivityC6903p K0 = sVar.m950K0();
                    C5964j.m2154d(K0, "requireActivity()");
                    C5964j.m2153e(K0, "activity");
                    sVar.m926W0(new Intent(K0, NingMengSearchActivity.class));
                }
            });
            C5964j.m2154d(inflate, "searchView");
            BaseQuickAdapter.m8736q(rVar, inflate, 0, 0, 6, null);
            return;
        }
        C5964j.m2147k("adapter");
        throw null;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: n1 */
    public boolean mo81n1() {
        return true;
    }

    /* renamed from: o1 */
    public final void m6725o1() {
        Single kVar;
        String str;
        NingMengApi.C3268a aVar = NingMengApi.f13895a;
        Objects.requireNonNull(aVar);
        if (NingMengApi.C3268a.f13897b != null) {
            boolean z = true;
            final int i = this.f14910l0 + 1;
            CompositeDisposable aVar2 = this.f9200e0;
            int i2 = this.f14911m0;
            if (i2 <= 9999) {
                z = false;
            }
            if (z) {
                Objects.requireNonNull(aVar);
                NingMengApi iVar = NingMengApi.C3268a.f13897b;
                C5964j.m2155c(iVar);
                kVar = iVar.m7014e(new NMRequestVideoByLabel(false, i, 0, null, RxJavaPlugins.m7681j(Integer.valueOf(this.f14911m0 - 9999)), 13, null)).m3712c(C3491f.f14893a);
                C5964j.m2154d(kVar, "NingMengApi.api!!\n      …it.data\n                }");
            } else if (i2 < 0) {
                String str2 = this.f14912n0;
                if (C5964j.m2157a(str2, "首页")) {
                    str = "/videosite/video/get/u-likes";
                } else {
                    str = C5964j.m2157a(str2, "最新") ? "/videosite/video/get/latest" : "/videosite/video/get/hottest";
                }
                Objects.requireNonNull(aVar);
                NingMengApi iVar2 = NingMengApi.C3268a.f13897b;
                C5964j.m2155c(iVar2);
                kVar = iVar2.m7011h(C5964j.m2149i(C1567z.f7798b, str), new NMCommonRequestPageModel(i, 10)).m3712c(C3493h.f14895a);
                C5964j.m2154d(kVar, "NingMengApi.api!!.fetchC…    it.data\n            }");
            } else {
                Objects.requireNonNull(aVar);
                NingMengApi iVar3 = NingMengApi.C3268a.f13897b;
                C5964j.m2155c(iVar3);
                kVar = iVar3.m7010i(new NMRequestChannelVideosModel(this.f14911m0, false, i, null, 0, 26, null)).m3712c(C3498m.f14901a);
                C5964j.m2154d(kVar, "NingMengApi.api!!.fetchC…    it.data\n            }");
            }
            aVar2.mo1729c(kVar.m3712c(C3497l.f14900a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.nj.k
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    NingMengVideosListFragment sVar = NingMengVideosListFragment.this;
                    int i3 = i;
                    List list = (List) obj;
                    int i4 = NingMengVideosListFragment.f14908p0;
                    C5964j.m2153e(sVar, "this$0");
                    ((SmartRefreshLayout) sVar.mo59e1(R.id.refreshLayout)).m11329q();
                    NingMengHomeVideosAdapter rVar = sVar.f14913o0;
                    if (rVar != null) {
                        rVar.m8741i().m9963f();
                        C5964j.m2154d(list, "it");
                        if (list.isEmpty()) {
                            NingMengHomeVideosAdapter rVar2 = sVar.f14913o0;
                            if (rVar2 != null) {
                                LoadMoreModule.m9962g(rVar2.m8741i(), false, 1, null);
                            } else {
                                C5964j.m2147k("adapter");
                                throw null;
                            }
                        } else {
                            if (i3 == 1) {
                                NingMengHomeVideosAdapter rVar3 = sVar.f14913o0;
                                if (rVar3 != null) {
                                    rVar3.m8735r(list);
                                } else {
                                    C5964j.m2147k("adapter");
                                    throw null;
                                }
                            } else {
                                NingMengHomeVideosAdapter rVar4 = sVar.f14913o0;
                                if (rVar4 != null) {
                                    rVar4.m8747b(list);
                                } else {
                                    C5964j.m2147k("adapter");
                                    throw null;
                                }
                            }
                            sVar.f14910l0 = i3;
                        }
                    } else {
                        C5964j.m2147k("adapter");
                        throw null;
                    }
                }
            }, new AbstractC5960c() { // from class: tencent.nj.e
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    NingMengVideosListFragment sVar = NingMengVideosListFragment.this;
                    Throwable th = (Throwable) obj;
                    int i3 = NingMengVideosListFragment.f14908p0;
                    C5964j.m2153e(sVar, "this$0");
                    ((SmartRefreshLayout) sVar.mo59e1(R.id.refreshLayout)).m11329q();
                    NingMengHomeVideosAdapter rVar = sVar.f14913o0;
                    if (rVar != null) {
                        rVar.m8741i().m9963f();
                        NingMengHomeVideosAdapter rVar2 = sVar.f14913o0;
                        if (rVar2 != null) {
                            LoadMoreModule.m9962g(rVar2.m8741i(), false, 1, null);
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

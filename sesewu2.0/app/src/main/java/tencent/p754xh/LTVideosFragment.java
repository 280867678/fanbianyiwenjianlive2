package tencent.p754xh;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.analytics.Report;
import com.qq.ssw.v2.nidongde.lutube.api.model.LTResponse;
import com.qq.ssw.v2.nidongde.lutube.api.model.LTVideoListModel;
import com.qq.ssw.v2.nidongde.lutube.api.model.LTVideoModel;
import com.qq.ssw.v2.nidongde.lutube.search.LTSearchActivity;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.header.MaterialHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p019a.LoadMoreModule;
import tencent.p095cc.CommonVideoGridSpacingItemDecoration;
import tencent.p127dc.C1551r;
import tencent.p179f0.ContextCompat;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.AbsNiDongDeSingleListFragment;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p362ks.Schedulers;
import tencent.p444nh.LSJUtil;
import tencent.p523q3.Video;
import tencent.p537qh.LTApi;
import tencent.p542qm.EnumC4689a;
import tencent.p562rb.OkHttpUtils;
import tencent.p578rr.Observable;
import tencent.p605sn.XJUtil;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p723wh.LutubeHandler;
import tencent.p764xr.C6840a;
import tencent.p768y0.ActivityC6903p;

/* renamed from: tencent.xh.i */
/* loaded from: classes.dex */
public final class LTVideosFragment extends AbsNiDongDeSingleListFragment {

    /* renamed from: q0 */
    public static final /* synthetic */ int f25450q0 = 0;

    /* renamed from: l0 */
    public int f25452l0;

    /* renamed from: o0 */
    public LTVideosAdapter f25455o0;

    /* renamed from: p0 */
    public int f25456p0;

    /* renamed from: k0 */
    public Map<Integer, View> f25451k0 = new LinkedHashMap();

    /* renamed from: m0 */
    public String f25453m0 = "";

    /* renamed from: n0 */
    public String f25454n0 = "";

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_lt_videos_list;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f25451k0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        String string = m948L0().getString("LT_VIDEOS_PATH_KEY");
        C5964j.m2155c(string);
        C5964j.m2154d(string, "requireArguments().getString(LT_VIDEOS_PATH_KEY)!!");
        this.f25453m0 = string;
        String string2 = m948L0().getString("LT_VIDEOS_CATEGORY_TITLE_KEY");
        C5964j.m2155c(string2);
        C5964j.m2154d(string2, "requireArguments().getSt…EOS_CATEGORY_TITLE_KEY)!!");
        this.f25454n0 = string2;
        this.f25456p0 = m948L0().getInt("key_activity_param_platform");
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: e1 */
    public View mo59e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f25451k0;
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
        if (LSJUtil.m6763C()) {
            recyclerView.setBackgroundResource(R.color.nana_common_bg);
        }
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: g1 */
    public void mo57g1(SmartRefreshLayout smartRefreshLayout) {
        C5964j.m2153e(smartRefreshLayout, "refreshLayout");
        MaterialHeader materialHeader = new MaterialHeader(m946M0());
        materialHeader.m11342j(R.color.mm_primary_color);
        smartRefreshLayout.m11341A(materialHeader);
        smartRefreshLayout.setBackgroundColor(m939Q().getColor(R.color.mm_default_bg_color));
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: h1 */
    public RecyclerView.AbstractC0169o mo56h1() {
        return new GridLayoutManager(m946M0(), XJUtil.m3482D(m946M0()) ? 3 : 2);
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: i1 */
    public void mo55i1(boolean z) {
        if (z) {
            ((SmartRefreshLayout) mo59e1(R.id.refreshLayout)).m11331l();
        }
        this.f25452l0 = 0;
        m1236o1();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: j1 */
    public Object mo54j1() {
        LTVideosAdapter hVar = this.f25455o0;
        if (hVar != null) {
            return hVar;
        }
        C5964j.m2147k("adapter");
        throw null;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: k1 */
    public RecyclerView.AbstractC0168n mo53k1() {
        int z = (int) OkHttpUtils.m3769z(4);
        return new CommonVideoGridSpacingItemDecoration(z, true, z, z);
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f25451k0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: l1 */
    public void mo52l1() {
        LTVideosAdapter hVar = new LTVideosAdapter(this, LSJUtil.m6737w() || LSJUtil.m6735y(), R.layout.lt_gc_video_item);
        this.f25455o0 = hVar;
        hVar.m8741i().m9960i(true);
        LTVideosAdapter hVar2 = this.f25455o0;
        if (hVar2 != null) {
            LoadMoreModule i = hVar2.m8741i();
            i.f5110a = new OnLoadMoreListener() { // from class: tencent.xh.d
                @Override // tencent.p244h3.OnLoadMoreListener
                /* renamed from: a */
                public final void mo82a() {
                    LTVideosFragment iVar = LTVideosFragment.this;
                    int i2 = LTVideosFragment.f25450q0;
                    C5964j.m2153e(iVar, "this$0");
                    iVar.m1236o1();
                }
            };
            i.m9960i(true);
            LTVideosAdapter hVar3 = this.f25455o0;
            if (hVar3 != null) {
                hVar3.f8760i = new AbstractC2229c() { // from class: tencent.xh.c
                    @Override // tencent.p244h3.AbstractC2229c
                    /* renamed from: a */
                    public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                        LTVideosFragment iVar = LTVideosFragment.this;
                        int i3 = LTVideosFragment.f25450q0;
                        C5964j.m2153e(iVar, "this$0");
                        C5964j.m2153e(bVar, "adapter");
                        C5964j.m2153e(view, "view");
                        Object obj = bVar.f8752a.get(i2);
                        Report.VideoTrackingModel videoTrackingModel = null;
                        LTVideoModel lTVideoModel = obj instanceof LTVideoModel ? (LTVideoModel) obj : null;
                        if (lTVideoModel != null) {
                            LSJUtil.m6763C();
                            LutubeHandler bVar2 = LutubeHandler.f23749a;
                            Report.VideoTrackingModel videoTrackingModel2 = new Report.VideoTrackingModel(LutubeHandler.f23750b.type, lTVideoModel.getVideo_title(), lTVideoModel.getCover(), lTVideoModel.getVideo_id(), "", iVar.f25454n0);
                            if (LSJUtil.m6763C()) {
                                videoTrackingModel = videoTrackingModel2;
                            }
                            VideoDetailsActivityV2.m11432D(iVar.m946M0(), new Video(lTVideoModel.getVideo_id(), lTVideoModel.getVideo_title(), lTVideoModel.getCover(), "", EnumC4689a.LuTubeAv.serviceName, ""), Boolean.FALSE, videoTrackingModel);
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
        LTVideosAdapter hVar = this.f25455o0;
        if (hVar != null) {
            View inflate = m955I().inflate(R.layout.lt_search_input_layout, (ViewGroup) ((RecyclerView) mo59e1(R.id.rv_content)), false);
            if (LSJUtil.m6763C()) {
                EditText editText = (EditText) inflate.findViewById(R.id.search_input);
                Context context = editText.getContext();
                Object obj = ContextCompat.f8603a;
                editText.setBackground(context.getDrawable(R.drawable.nana_shape_search_video));
                editText.setHintTextColor(XJUtil.m3453y(R.color.nana_normal_text_color));
                ImageView imageView = (ImageView) inflate.findViewById(R.id.search_left_icon);
                imageView.setImageTintList(ColorStateList.valueOf(imageView.getResources().getColor(R.color.nana_normal_text_color)));
            }
            View findViewById = inflate.findViewById(R.id.lt_search_cover_view);
            findViewById.setVisibility(0);
            findViewById.setOnClickListener(new View.OnClickListener() { // from class: tencent.xh.f
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    LTVideosFragment iVar = LTVideosFragment.this;
                    int i = LTVideosFragment.f25450q0;
                    C5964j.m2153e(iVar, "this$0");
                    ActivityC6903p K0 = iVar.m950K0();
                    C5964j.m2154d(K0, "requireActivity()");
                    int i2 = iVar.f25456p0;
                    C5964j.m2153e(K0, "activity");
                    Intent intent = new Intent(K0, LTSearchActivity.class);
                    intent.putExtra("key_activity_param_platform", i2);
                    iVar.m926W0(intent);
                }
            });
            C5964j.m2154d(inflate, "searchView");
            BaseQuickAdapter.m8736q(hVar, inflate, 0, 0, 6, null);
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
    public final void m1236o1() {
        Observable<LTResponse<LTVideoListModel>> gVar;
        Map<String, String> map;
        Map<String, String> map2;
        LTApi.C4641a aVar = LTApi.f18183a;
        Objects.requireNonNull(aVar);
        if (LTApi.C4641a.f18185b != null) {
            final int i = this.f25452l0 + 1;
            CompositeDisposable aVar2 = this.f9200e0;
            if (LSJUtil.m6737w()) {
                LutubeHandler bVar = LutubeHandler.f23749a;
                String str = this.f25453m0;
                C5964j.m2153e(str, "path");
                if (C5964j.m2157a(str, C1551r.f7700i)) {
                    map2 = LutubeHandler.m1777i(bVar, "v1/videos/menu/0", String.valueOf(i), "views", null, 8);
                    map2.put("top", "day");
                } else {
                    map2 = LutubeHandler.m1777i(bVar, C5964j.m2149i("v1/videos/menu/", str), String.valueOf(i), null, null, 12);
                }
                map2.remove("method");
                map2.put("type", LutubeHandler.f23750b.type == EnumC4689a.FuLaoWuMa_GuoNei.type ? "uncover" : "cover");
                String j = bVar.m1776j(map2);
                Objects.requireNonNull(aVar);
                LTApi rVar = LTApi.C4641a.f18185b;
                C5964j.m2155c(rVar);
                gVar = rVar.m4516r(C5964j.m2157a(this.f25453m0, C1551r.f7700i) ? "0" : this.f25453m0, j);
            } else {
                LutubeHandler bVar2 = LutubeHandler.f23749a;
                String str2 = this.f25453m0;
                C5964j.m2153e(str2, "path");
                if (C5964j.m2157a(str2, C1551r.f7700i)) {
                    map = LutubeHandler.m1777i(bVar2, bVar2.m1784b(str2), String.valueOf(i), "views", null, 8);
                    map.put("top", "day");
                } else {
                    map = LutubeHandler.m1777i(bVar2, bVar2.m1784b(str2), String.valueOf(i), null, null, 12);
                }
                String j2 = bVar2.m1776j(map);
                Objects.requireNonNull(aVar);
                LTApi rVar2 = LTApi.C4641a.f18185b;
                C5964j.m2155c(rVar2);
                gVar = rVar2.m4524j(bVar2.m1779g(), j2);
            }
            aVar2.mo1729c(gVar.m3723h(C6776a.f25439a).m3719l(Schedulers.f12965b).m3722i(AndroidSchedulers.m3436a()).m3721j(new AbstractC5960c() { // from class: tencent.xh.e
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    LTVideosFragment iVar = LTVideosFragment.this;
                    int i2 = i;
                    List list = (List) obj;
                    int i3 = LTVideosFragment.f25450q0;
                    C5964j.m2153e(iVar, "this$0");
                    ((SmartRefreshLayout) iVar.mo59e1(R.id.refreshLayout)).m11329q();
                    LTVideosAdapter hVar = iVar.f25455o0;
                    if (hVar != null) {
                        hVar.m8741i().m9963f();
                        C5964j.m2154d(list, "it");
                        if (i2 == 1) {
                            LTVideosAdapter hVar2 = iVar.f25455o0;
                            if (hVar2 != null) {
                                hVar2.m8735r(list);
                            } else {
                                C5964j.m2147k("adapter");
                                throw null;
                            }
                        } else {
                            LTVideosAdapter hVar3 = iVar.f25455o0;
                            if (hVar3 != null) {
                                hVar3.m8747b(list);
                            } else {
                                C5964j.m2147k("adapter");
                                throw null;
                            }
                        }
                        iVar.f25452l0 = i2;
                        return;
                    }
                    C5964j.m2147k("adapter");
                    throw null;
                }
            }, new AbstractC5960c() { // from class: tencent.xh.b
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    LTVideosFragment iVar = LTVideosFragment.this;
                    Throwable th = (Throwable) obj;
                    int i2 = LTVideosFragment.f25450q0;
                    C5964j.m2153e(iVar, "this$0");
                    ((SmartRefreshLayout) iVar.mo59e1(R.id.refreshLayout)).m11329q();
                    LTVideosAdapter hVar = iVar.f25455o0;
                    if (hVar != null) {
                        hVar.m8741i().m9963f();
                        LTVideosAdapter hVar2 = iVar.f25455o0;
                        if (hVar2 != null) {
                            LoadMoreModule.m9962g(hVar2.m8741i(), false, 1, null);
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

package tencent.p066bf;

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
import com.qq.ssw.v2.nidongde.fiftygrey.api.model.FGVideo;
import com.qq.ssw.v2.nidongde.fiftygrey.search.FGSearchActivity;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.json.JSONObject;
import tencent.p019a.LoadMoreModule;
import tencent.p035af.FGApi;
import tencent.p049at.C0969e;
import tencent.p127dc.C1533i;
import tencent.p141dq.VerticalLinearLayoutSpaceItemDecoration;
import tencent.p179f0.ContextCompat;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.AbsNiDongDeSingleListFragment;
import tencent.p225gf.FGRequestBuilder;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p362ks.Schedulers;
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

/* renamed from: tencent.bf.q */
/* loaded from: classes.dex */
public final class FGVideosListFragment extends AbsNiDongDeSingleListFragment {

    /* renamed from: p0 */
    public static final /* synthetic */ int f6053p0 = 0;

    /* renamed from: l0 */
    public int f6055l0;

    /* renamed from: o0 */
    public FGHomeVideosAdapter f6058o0;

    /* renamed from: k0 */
    public Map<Integer, View> f6054k0 = new LinkedHashMap();

    /* renamed from: m0 */
    public String f6056m0 = "";

    /* renamed from: n0 */
    public String f6057n0 = "";

    /* renamed from: p1 */
    public static final FGVideosListFragment m9666p1(String str, String str2) {
        C5964j.m2153e(str, "path");
        C5964j.m2153e(str2, "category");
        FGVideosListFragment qVar = new FGVideosListFragment();
        Bundle bundle = new Bundle();
        bundle.putString("FG_VIDEOS_PATH_KEY", str);
        bundle.putString("FG_VIDEOS_CATEGORY_TITLE_KEY", str2);
        qVar.m936R0(bundle);
        return qVar;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_fg_videos_list;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f6054k0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        String string = m948L0().getString("FG_VIDEOS_PATH_KEY");
        C5964j.m2155c(string);
        C5964j.m2154d(string, "requireArguments().getString(FG_VIDEOS_PATH_KEY)!!");
        this.f6056m0 = string;
        String string2 = m948L0().getString("FG_VIDEOS_CATEGORY_TITLE_KEY");
        C5964j.m2155c(string2);
        C5964j.m2154d(string2, "requireArguments().getSt…EOS_CATEGORY_TITLE_KEY)!!");
        this.f6057n0 = string2;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: e1 */
    public View mo59e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f6054k0;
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
        smartRefreshLayout.f3321l0 = new OnRefreshListener() { // from class: tencent.bf.j
            @Override // tencent.p546qq.OnRefreshListener
            /* renamed from: a */
            public final void mo50a(RefreshLayout fVar) {
                FGVideosListFragment qVar = FGVideosListFragment.this;
                int i = FGVideosListFragment.f6053p0;
                C5964j.m2153e(qVar, "this$0");
                C5964j.m2153e(fVar, "it");
                qVar.mo55i1(false);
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
        this.f6055l0 = 0;
        m9667o1();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: j1 */
    public Object mo54j1() {
        FGHomeVideosAdapter pVar = this.f6058o0;
        if (pVar != null) {
            return pVar;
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
        this.f6054k0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: l1 */
    public void mo52l1() {
        FGHomeVideosAdapter pVar = new FGHomeVideosAdapter(this, R.layout.fg_home_video_item);
        this.f6058o0 = pVar;
        pVar.m8741i().m9960i(true);
        FGHomeVideosAdapter pVar2 = this.f6058o0;
        if (pVar2 != null) {
            LoadMoreModule i = pVar2.m8741i();
            i.f5110a = new OnLoadMoreListener() { // from class: tencent.bf.l
                @Override // tencent.p244h3.OnLoadMoreListener
                /* renamed from: a */
                public final void mo82a() {
                    FGVideosListFragment qVar = FGVideosListFragment.this;
                    int i2 = FGVideosListFragment.f6053p0;
                    C5964j.m2153e(qVar, "this$0");
                    qVar.m9667o1();
                }
            };
            i.m9960i(true);
            FGHomeVideosAdapter pVar3 = this.f6058o0;
            if (pVar3 != null) {
                pVar3.f8760i = new AbstractC2229c() { // from class: tencent.bf.f
                    @Override // tencent.p244h3.AbstractC2229c
                    /* renamed from: a */
                    public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                        FGVideosListFragment qVar = FGVideosListFragment.this;
                        int i3 = FGVideosListFragment.f6053p0;
                        C5964j.m2153e(qVar, "this$0");
                        C5964j.m2153e(bVar, "adapter");
                        C5964j.m2153e(view, "view");
                        Object obj = bVar.f8752a.get(i2);
                        FGVideo fGVideo = obj instanceof FGVideo ? (FGVideo) obj : null;
                        if (fGVideo != null) {
                            EnumC4689a aVar = EnumC4689a.FiftyGrey;
                            VideoDetailsActivityV2.m11432D(qVar.m946M0(), new Video(String.valueOf(fGVideo.getId()), fGVideo.getTitle(), fGVideo.getThumb_cover(), fGVideo.getSource_240(), aVar.serviceName, fGVideo.fetchKw()), Boolean.FALSE, new Report.VideoTrackingModel(aVar.type, fGVideo.getTitle(), fGVideo.getThumb_cover(), String.valueOf(fGVideo.getId()), fGVideo.getSource_240(), qVar.f6057n0));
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
        FGHomeVideosAdapter pVar = this.f6058o0;
        if (pVar != null) {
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
            findViewById.setOnClickListener(new View.OnClickListener() { // from class: tencent.bf.k
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    FGVideosListFragment qVar = FGVideosListFragment.this;
                    int i = FGVideosListFragment.f6053p0;
                    C5964j.m2153e(qVar, "this$0");
                    ActivityC6903p K0 = qVar.m950K0();
                    C5964j.m2154d(K0, "requireActivity()");
                    C5964j.m2153e(K0, "activity");
                    qVar.m926W0(new Intent(K0, FGSearchActivity.class));
                }
            });
            C5964j.m2154d(inflate, "searchView");
            BaseQuickAdapter.m8736q(pVar, inflate, 0, 0, 6, null);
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

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: o1 */
    public final void m9667o1() {
        Single kVar;
        String str;
        FGApi.C0889a aVar = FGApi.f5497a;
        Objects.requireNonNull(aVar);
        if (FGApi.C0889a.f5499b != null) {
            final int i = this.f6055l0 + 1;
            CompositeDisposable aVar2 = this.f9200e0;
            String str2 = this.f6056m0;
            C5964j.m2153e(str2, "path");
            if (C0969e.m9850b(str2, "FGStyle716", false, 2)) {
                Objects.requireNonNull(aVar);
                FGApi eVar = FGApi.C0889a.f5499b;
                C5964j.m2155c(eVar);
                String i2 = C5964j.m2149i(C1533i.f7607p, "/api.php/api/MvList/style");
                String str3 = this.f6056m0;
                C5964j.m2153e(str3, "path");
                String substring = str3.substring(10);
                C5964j.m2154d(substring, "this as java.lang.String).substring(startIndex)");
                C5964j.m2153e(substring, "id");
                JSONObject c = FGRequestBuilder.m8430c();
                c.put("size", "50");
                c.put("orderBy", "id");
                c.put("id", substring);
                c.put("page", String.valueOf(i));
                kVar = eVar.m9883b(i2, FGRequestBuilder.m8429d(c)).m3712c(C1077h.f6043a);
                C5964j.m2154d(kVar, "FGApi.api!!\n            …ta.list\n                }");
            } else {
                String str4 = this.f6056m0;
                if (C5964j.m2157a(str4, "%E6%8B%BC%E5%A4%9A%E5%A4%9A")) {
                    Objects.requireNonNull(aVar);
                    FGApi eVar2 = FGApi.C0889a.f5499b;
                    C5964j.m2155c(eVar2);
                    String i3 = C5964j.m2149i(C1533i.f7607p, "/api.php/api/MvList/featuredAv");
                    JSONObject c2 = FGRequestBuilder.m8430c();
                    c2.put("limit", "20");
                    c2.put("lastId", "0");
                    c2.put("page", String.valueOf(i));
                    kVar = eVar2.m9883b(i3, FGRequestBuilder.m8429d(c2)).m3712c(C1072c.f6038a);
                    C5964j.m2154d(kVar, "{\n                FGApi.…          }\n            }");
                } else {
                    String str5 = "false";
                    if (C5964j.m2157a(str4, "%E6%8E%A8%E8%8D%90")) {
                        Objects.requireNonNull(aVar);
                        FGApi eVar3 = FGApi.C0889a.f5499b;
                        C5964j.m2155c(eVar3);
                        String i4 = C5964j.m2149i(C1533i.f7607p, "/api.php/api/MvList/recommend");
                        JSONObject c3 = FGRequestBuilder.m8430c();
                        if (i == 1) {
                            str5 = "true";
                        }
                        c3.put("banner", str5);
                        c3.put("page", String.valueOf(i));
                        kVar = eVar3.m9883b(i4, FGRequestBuilder.m8429d(c3)).m3712c(C1076g.f6042a);
                        C5964j.m2154d(kVar, "{\n                FGApi.…          }\n            }");
                    } else {
                        Objects.requireNonNull(aVar);
                        FGApi eVar4 = FGApi.C0889a.f5499b;
                        C5964j.m2155c(eVar4);
                        String i5 = C5964j.m2149i(C1533i.f7607p, "/api.php/api/MvList/featured");
                        String str6 = this.f6056m0;
                        C5964j.m2153e(str6, "path");
                        JSONObject c4 = FGRequestBuilder.m8430c();
                        switch (str6.hashCode()) {
                            case -1006319389:
                                if (str6.equals("%E6%9C%80%E6%96%B0")) {
                                    str = "16";
                                    break;
                                }
                                str = "19";
                                break;
                            case -377369018:
                                if (str6.equals("%E4%BA%BA%E5%85%BD")) {
                                    str = "13";
                                    break;
                                }
                                str = "19";
                                break;
                            case -369027831:
                                if (str6.equals("%E4%BA%BA%E5%A6%96")) {
                                    str = "18";
                                    break;
                                }
                                str = "19";
                                break;
                            case -273959174:
                                if (str6.equals("%E5%81%B7%E7%AA%A5")) {
                                    str = "17";
                                    break;
                                }
                                str = "19";
                                break;
                            case 2650:
                                if (str6.equals("SM")) {
                                    str = "12";
                                    break;
                                }
                                str = "19";
                                break;
                            case 1950201427:
                                if (str6.equals("%E5%B0%91%E5%A5%B3")) {
                                    str = "14";
                                    break;
                                }
                                str = "19";
                                break;
                            case 2129919783:
                                if (str6.equals("%E6%81%8B%E7%89%A9")) {
                                    str = "15";
                                    break;
                                }
                                str = "19";
                                break;
                            default:
                                str = "19";
                                break;
                        }
                        c4.put("tabId", str);
                        c4.put("banner", str5);
                        c4.put("page", String.valueOf(i));
                        kVar = eVar4.m9883b(i5, FGRequestBuilder.m8429d(c4)).m3712c(C1073d.f6039a);
                        C5964j.m2154d(kVar, "{\n                FGApi.…          }\n            }");
                    }
                }
            }
            aVar2.mo1729c(kVar.m3712c(C1071b.f6037a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.bf.i
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    FGVideosListFragment qVar = FGVideosListFragment.this;
                    int i6 = i;
                    List list = (List) obj;
                    int i7 = FGVideosListFragment.f6053p0;
                    C5964j.m2153e(qVar, "this$0");
                    ((SmartRefreshLayout) qVar.mo59e1(R.id.refreshLayout)).m11329q();
                    FGHomeVideosAdapter pVar = qVar.f6058o0;
                    if (pVar != null) {
                        pVar.m8741i().m9963f();
                        C5964j.m2154d(list, "it");
                        if (i6 == 1) {
                            FGHomeVideosAdapter pVar2 = qVar.f6058o0;
                            if (pVar2 != null) {
                                pVar2.m8735r(list);
                            } else {
                                C5964j.m2147k("adapter");
                                throw null;
                            }
                        } else {
                            FGHomeVideosAdapter pVar3 = qVar.f6058o0;
                            if (pVar3 != null) {
                                pVar3.m8747b(list);
                            } else {
                                C5964j.m2147k("adapter");
                                throw null;
                            }
                        }
                        qVar.f6055l0 = i6;
                        return;
                    }
                    C5964j.m2147k("adapter");
                    throw null;
                }
            }, new AbstractC5960c() { // from class: tencent.bf.e
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    FGVideosListFragment qVar = FGVideosListFragment.this;
                    Throwable th = (Throwable) obj;
                    int i6 = FGVideosListFragment.f6053p0;
                    C5964j.m2153e(qVar, "this$0");
                    ((SmartRefreshLayout) qVar.mo59e1(R.id.refreshLayout)).m11329q();
                    FGHomeVideosAdapter pVar = qVar.f6058o0;
                    if (pVar != null) {
                        pVar.m8741i().m9963f();
                        FGHomeVideosAdapter pVar2 = qVar.f6058o0;
                        if (pVar2 != null) {
                            LoadMoreModule.m9962g(pVar2.m8741i(), false, 1, null);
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

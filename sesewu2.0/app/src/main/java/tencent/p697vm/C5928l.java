package tencent.p697vm;

import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.View;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.AppBarLayout;
import com.qq.ssw.v2.analytics.Report;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw.v2.nidongde.wowo.api.model.WoWoCategory;
import com.qq.ssw.v2.nidongde.wowo.api.model.WoWoCategoryListResponse;
import com.qq.ssw.v2.nidongde.wowo.api.model.WoWoVideo;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p019a.LoadMoreModule;
import tencent.p127dc.C1546o0;
import tencent.p127dc.RandomKeywords;
import tencent.p141dq.GridSpacingItemDecoration;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.BaseNiDongDeFragment;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p362ks.Schedulers;
import tencent.p453nq.RefreshLayout;
import tencent.p455ns.Unit;
import tencent.p468oa.JsonObject;
import tencent.p523q3.Video;
import tencent.p542qm.EnumC4689a;
import tencent.p546qq.OnRefreshListener;
import tencent.p562rb.OkHttpUtils;
import tencent.p583s1.outline;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p666um.WoWoApi;
import tencent.p672us.AbstractC5675l;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p764xr.C6840a;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* compiled from: WoWoCategoryListFragment.kt */
/* renamed from: tencent.vm.l */
/* loaded from: classes.dex */
public final class C5928l extends BaseNiDongDeFragment {

    /* renamed from: q0 */
    public static final /* synthetic */ int f22693q0 = 0;

    /* renamed from: i0 */
    public WoWoVideoAdapter f22695i0;

    /* renamed from: j0 */
    public int f22696j0;

    /* renamed from: k0 */
    public boolean f22697k0;

    /* renamed from: h0 */
    public Map<Integer, View> f22694h0 = new LinkedHashMap();

    /* renamed from: l0 */
    public final int f22698l0 = (int) OkHttpUtils.m3769z(16);

    /* renamed from: m0 */
    public final int f22699m0 = (int) OkHttpUtils.m3769z(4);

    /* renamed from: n0 */
    public String f22700n0 = "mostPlay";

    /* renamed from: o0 */
    public String f22701o0 = "-1";

    /* renamed from: p0 */
    public final Map<String, String> f22702p0 = new LinkedHashMap();

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_ai_qu_category_list;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        ((CoordinatorLayout) m2183e1(R.id.root_container)).setBackgroundResource(R.color.comm_background_color);
        ((AppBarLayout) m2183e1(R.id.app_bar)).setBackgroundResource(R.color.comm_background_color);
        WoWoVideoAdapter nVar = new WoWoVideoAdapter(this, R.layout.wowo_video_item);
        this.f22695i0 = nVar;
        nVar.m8741i().m9960i(true);
        WoWoVideoAdapter nVar2 = this.f22695i0;
        if (nVar2 != null) {
            LoadMoreModule i = nVar2.m8741i();
            i.f5110a = new OnLoadMoreListener() { // from class: tencent.vm.d
                @Override // tencent.p244h3.OnLoadMoreListener
                /* renamed from: a */
                public final void mo82a() {
                    C5928l lVar = C5928l.this;
                    int i2 = C5928l.f22693q0;
                    C5964j.m2153e(lVar, "this$0");
                    lVar.m2181g1();
                }
            };
            i.m9960i(true);
            WoWoVideoAdapter nVar3 = this.f22695i0;
            if (nVar3 != null) {
                nVar3.f8760i = new AbstractC2229c() { // from class: tencent.vm.e
                    @Override // tencent.p244h3.AbstractC2229c
                    /* renamed from: a */
                    public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                        C5928l lVar = C5928l.this;
                        int i3 = C5928l.f22693q0;
                        C5964j.m2153e(lVar, "this$0");
                        C5964j.m2153e(bVar, "adapter");
                        C5964j.m2153e(view, "view");
                        Object obj = bVar.f8752a.get(i2);
                        WoWoVideo woWoVideo = obj instanceof WoWoVideo ? (WoWoVideo) obj : null;
                        if (woWoVideo != null) {
                            EnumC4689a aVar = EnumC4689a.WO_WO_SHE_QU;
                            VideoDetailsActivityV2.m11432D(lVar.m946M0(), new Video(String.valueOf(woWoVideo.getId()), woWoVideo.getVideoName(), woWoVideo.getVideoCover(), "", aVar.serviceName, RandomKeywords.m9085b()), Boolean.FALSE, new Report.VideoTrackingModel(aVar.type, woWoVideo.getVideoName(), woWoVideo.getVideoCover(), String.valueOf(woWoVideo.getId()), "", lVar.f22702p0.get(lVar.f22701o0)));
                        }
                    }
                };
                ((RecyclerView) m2183e1(R.id.rv_content)).setBackgroundResource(R.color.comm_background_color);
                ((RecyclerView) m2183e1(R.id.rv_content)).setLayoutManager(new GridLayoutManager(m946M0(), 2));
                ((RecyclerView) m2183e1(R.id.rv_content)).addItemDecoration(new GridSpacingItemDecoration((int) OkHttpUtils.m3777r(10.0f), false, 0, 0, 8));
                RecyclerView recyclerView = (RecyclerView) m2183e1(R.id.rv_content);
                WoWoVideoAdapter nVar4 = this.f22695i0;
                if (nVar4 != null) {
                    recyclerView.setAdapter(nVar4);
                    ((ClassicsHeader) m2183e1(R.id.refreshHeader)).m11345m(R.color.white);
                    ((ClassicsHeader) m2183e1(R.id.refreshHeader)).m11347k(R.color.black);
                    ((SmartRefreshLayout) m2183e1(R.id.swipe_refresh_layout)).setBackgroundResource(R.color.comm_background_color);
                    ((SmartRefreshLayout) m2183e1(R.id.swipe_refresh_layout)).f3321l0 = new OnRefreshListener() { // from class: tencent.vm.a
                        @Override // tencent.p546qq.OnRefreshListener
                        /* renamed from: a */
                        public final void mo50a(RefreshLayout fVar) {
                            C5928l lVar = C5928l.this;
                            int i2 = C5928l.f22693q0;
                            C5964j.m2153e(lVar, "this$0");
                            C5964j.m2153e(fVar, "it");
                            lVar.m2180h1();
                        }
                    };
                    ((SmartRefreshLayout) m2183e1(R.id.swipe_refresh_layout)).m11332k(1500, IjkMediaCodecInfo.RANK_SECURE, 1.0f, true);
                    m2180h1();
                    return;
                }
                C5964j.m2147k("categoryAdapter");
                throw null;
            }
            C5964j.m2147k("categoryAdapter");
            throw null;
        }
        C5964j.m2147k("categoryAdapter");
        throw null;
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f22694h0.clear();
    }

    /* renamed from: e1 */
    public View m2183e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f22694h0;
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

    /* renamed from: f1 */
    public final int m2182f1(RadioGroup radioGroup, String str, final String str2, final AbstractC5675l<? super String, Unit> lVar) {
        RadioButton radioButton = new RadioButton(m946M0());
        radioButton.setBackgroundResource(R.drawable.wowo_category_selector);
        radioButton.setButtonDrawable((Drawable) null);
        radioButton.setId(View.generateViewId());
        radioButton.setText(str);
        radioButton.setTextSize(14.0f);
        radioButton.setTextColor(m939Q().getColor(R.color.wowo_category_text_color));
        radioButton.setLayoutParams(new RadioGroup.LayoutParams(-2, -2));
        int i = this.f22698l0;
        int i2 = this.f22699m0;
        radioButton.setPadding(i, i2, i, i2);
        radioButton.setOnClickListener(new View.OnClickListener() { // from class: tencent.vm.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AbstractC5675l lVar2 = AbstractC5675l.this;
                String str3 = str2;
                int i3 = C5928l.f22693q0;
                outline.m3598u0(lVar2, "$onRBClick", str3, "$actionId", str3);
            }
        });
        radioGroup.addView(radioButton);
        return radioButton.getId();
    }

    /* renamed from: g1 */
    public final void m2181g1() {
        Objects.requireNonNull(WoWoApi.f21528a);
        WoWoApi iVar = WoWoApi.C5640a.f21530b;
        if (iVar != null) {
            final int i = this.f22696j0 + 1;
            String valueOf = String.valueOf(i);
            JsonObject rVar = new JsonObject();
            rVar.m5357g("pageNum", valueOf);
            rVar.m5357g("classifyId", this.f22701o0);
            rVar.m5357g(this.f22700n0, "1");
            CompositeDisposable aVar = this.f9200e0;
            String str = C1546o0.f7673c;
            C5964j.m2154d(str, "TOKEN");
            aVar.mo1729c(iVar.m3012a(str, rVar).m3719l(Schedulers.f12965b).m3722i(AndroidSchedulers.m3436a()).m3721j(new AbstractC5960c() { // from class: tencent.vm.f
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C5928l lVar = C5928l.this;
                    int i2 = i;
                    WoWoCategoryListResponse woWoCategoryListResponse = (WoWoCategoryListResponse) obj;
                    int i3 = C5928l.f22693q0;
                    C5964j.m2153e(lVar, "this$0");
                    ((SmartRefreshLayout) lVar.m2183e1(R.id.swipe_refresh_layout)).m11329q();
                    WoWoVideoAdapter nVar = lVar.f22695i0;
                    if (nVar != null) {
                        nVar.m8741i().m9963f();
                        C5964j.m2154d(woWoCategoryListResponse, "it");
                        List<WoWoCategory> classifyList = woWoCategoryListResponse.getClassifyList();
                        if (!lVar.f22697k0) {
                            lVar.f22702p0.clear();
                            lVar.f22702p0.put(String.valueOf(classifyList.get(0).getId()), classifyList.get(0).getName());
                            RadioGroup radioGroup = (RadioGroup) lVar.m2183e1(R.id.first_categories);
                            C5964j.m2154d(radioGroup, "first_categories");
                            Iterator a0 = outline.m3638a0((RadioGroup) lVar.m2183e1(R.id.first_categories), lVar.m2182f1(radioGroup, classifyList.get(0).getName(), String.valueOf(classifyList.get(0).getId()), new WoWoCategoryListFragment(lVar)), classifyList, 1);
                            while (a0.hasNext()) {
                                WoWoCategory woWoCategory = (WoWoCategory) a0.next();
                                RadioGroup radioGroup2 = (RadioGroup) lVar.m2183e1(R.id.first_categories);
                                C5964j.m2154d(radioGroup2, "first_categories");
                                lVar.m2182f1(radioGroup2, woWoCategory.getName(), String.valueOf(woWoCategory.getId()), new C5924h(lVar));
                                lVar.f22702p0.put(String.valueOf(woWoCategory.getId()), woWoCategory.getName());
                            }
                            RadioGroup radioGroup3 = (RadioGroup) lVar.m2183e1(R.id.second_categories);
                            C5964j.m2154d(radioGroup3, "second_categories");
                            ((RadioGroup) lVar.m2183e1(R.id.second_categories)).check(lVar.m2182f1(radioGroup3, "最多播放", "mostPlay", new C5925i(lVar)));
                            RadioGroup radioGroup4 = (RadioGroup) lVar.m2183e1(R.id.second_categories);
                            C5964j.m2154d(radioGroup4, "second_categories");
                            lVar.m2182f1(radioGroup4, "最近更新", "newVideo", new C5926j(lVar));
                            RadioGroup radioGroup5 = (RadioGroup) lVar.m2183e1(R.id.second_categories);
                            C5964j.m2154d(radioGroup5, "second_categories");
                            lVar.m2182f1(radioGroup5, "最多喜欢", "mostCare", new C5927k(lVar));
                            lVar.f22697k0 = true;
                        }
                        if (woWoCategoryListResponse.getData().isEmpty()) {
                            WoWoVideoAdapter nVar2 = lVar.f22695i0;
                            if (nVar2 != null) {
                                LoadMoreModule.m9962g(nVar2.m8741i(), false, 1, null);
                            } else {
                                C5964j.m2147k("categoryAdapter");
                                throw null;
                            }
                        } else {
                            String str2 = C5929m.f22703a;
                            StringBuilder U = outline.m3645U("page ", i2, " firstData ");
                            U.append(woWoCategoryListResponse.getData().get(0));
                            Log.d(str2, U.toString());
                            if (i2 == 1) {
                                WoWoVideoAdapter nVar3 = lVar.f22695i0;
                                if (nVar3 != null) {
                                    nVar3.m8735r(woWoCategoryListResponse.getData());
                                } else {
                                    C5964j.m2147k("categoryAdapter");
                                    throw null;
                                }
                            } else {
                                WoWoVideoAdapter nVar4 = lVar.f22695i0;
                                if (nVar4 != null) {
                                    nVar4.m8747b(woWoCategoryListResponse.getData());
                                } else {
                                    C5964j.m2147k("categoryAdapter");
                                    throw null;
                                }
                            }
                            lVar.f22696j0 = i2;
                        }
                    } else {
                        C5964j.m2147k("categoryAdapter");
                        throw null;
                    }
                }
            }, new AbstractC5960c() { // from class: tencent.vm.c
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C5928l lVar = C5928l.this;
                    Throwable th = (Throwable) obj;
                    int i2 = C5928l.f22693q0;
                    C5964j.m2153e(lVar, "this$0");
                    ((SmartRefreshLayout) lVar.m2183e1(R.id.swipe_refresh_layout)).m11329q();
                    WoWoVideoAdapter nVar = lVar.f22695i0;
                    if (nVar != null) {
                        nVar.m8741i().m9963f();
                        WoWoVideoAdapter nVar2 = lVar.f22695i0;
                        if (nVar2 != null) {
                            LoadMoreModule.m9962g(nVar2.m8741i(), false, 1, null);
                            AnimatorSetCompat.m2317s0("无更多更数据");
                            return;
                        }
                        C5964j.m2147k("categoryAdapter");
                        throw null;
                    }
                    C5964j.m2147k("categoryAdapter");
                    throw null;
                }
            }, C6840a.f25595b, C6840a.f25596c));
        }
    }

    /* renamed from: h1 */
    public final void m2180h1() {
        this.f22696j0 = 0;
        m2181g1();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f22694h0.clear();
    }
}

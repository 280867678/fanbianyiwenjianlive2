package tencent.p699vo;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.qq.ssw.v2.analytics.Report;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw.v2.nidongde.yabo.api.model.YaBoCategory;
import com.qq.ssw.v2.nidongde.yabo.api.model.YaBoResponse;
import com.qq.ssw.v2.nidongde.yabo.api.model.YaBoTag;
import com.qq.ssw.v2.nidongde.yabo.api.model.YaBoVideo;
import com.qq.ssw.v2.nidongde.yabo.search.YaBoSearchActivity;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;
import tencent.p019a.LoadMoreModule;
import tencent.p049at.C0969e;
import tencent.p063bc.AppApiRequestBuilder;
import tencent.p063bc.AppApiService;
import tencent.p063bc.AppApiUtil;
import tencent.p063bc.C1056f;
import tencent.p127dc.C1566y0;
import tencent.p141dq.GridSpacingItemDecoration;
import tencent.p159ec.InMemoryRepo;
import tencent.p179f0.ContextCompat;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.BaseNiDongDeFragment;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p362ks.Schedulers;
import tencent.p453nq.RefreshLayout;
import tencent.p455ns.Tuples;
import tencent.p455ns.Unit;
import tencent.p523q3.Video;
import tencent.p542qm.EnumC4689a;
import tencent.p546qq.OnRefreshListener;
import tencent.p562rb.OkHttpUtils;
import tencent.p578rr.Single;
import tencent.p583s1.outline;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p672us.AbstractC5675l;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p730wo.YaBoApi;
import tencent.p730wo.YaBoYuLeConfig;
import tencent.p762xp.SPRepo;
import tencent.p768y0.ActivityC6903p;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: tencent.vo.m */
/* loaded from: classes.dex */
public final class YaBoVideosFragment extends BaseNiDongDeFragment {

    /* renamed from: s0 */
    public static final /* synthetic */ int f22735s0 = 0;

    /* renamed from: i0 */
    public YaBoVideosAdapter f22737i0;

    /* renamed from: j0 */
    public int f22738j0;

    /* renamed from: p0 */
    public boolean f22744p0;

    /* renamed from: h0 */
    public Map<Integer, View> f22736h0 = new LinkedHashMap();

    /* renamed from: k0 */
    public final int f22739k0 = (int) OkHttpUtils.m3769z(16);

    /* renamed from: l0 */
    public final int f22740l0 = (int) OkHttpUtils.m3769z(4);

    /* renamed from: m0 */
    public String f22741m0 = "0";

    /* renamed from: n0 */
    public String f22742n0 = "0";

    /* renamed from: o0 */
    public final Map<String, String> f22743o0 = new LinkedHashMap();

    /* renamed from: q0 */
    public String f22745q0 = "1";

    /* renamed from: r0 */
    public EnumC4689a f22746r0 = EnumC4689a.Huang_Gua_Shi_Pin;

    /* compiled from: YaBoVideosFragment.kt */
    /* renamed from: tencent.vo.m$a */
    /* loaded from: classes.dex */
    public /* synthetic */ class C5951a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f22747a;

        static {
            EnumC4689a.values();
            int[] iArr = new int[79];
            EnumC4689a aVar = EnumC4689a.Huang_Gua_Shi_Pin;
            iArr[13] = 1;
            f22747a = iArr;
        }
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_yabo_category_list;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        m2175e1(R.id.toolBarContainer).setBackgroundColor(m939Q().getColor(R.color.white));
        ((TextView) m2175e1(R.id.nav_title)).setTextColor(m939Q().getColor(R.color.black));
        ((TextView) m2175e1(R.id.nav_title)).setText(this.f22746r0 == EnumC4689a.Huang_Gua_Shi_Pin ? "黄瓜视频" : "女女视频");
        ((ImageView) m2175e1(R.id.nav_back)).setImageTintList(ColorStateList.valueOf(m939Q().getColor(R.color.black)));
        ((ImageView) m2175e1(R.id.nav_back)).setOnClickListener(new View.OnClickListener() { // from class: tencent.vo.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                YaBoVideosFragment mVar = YaBoVideosFragment.this;
                int i = YaBoVideosFragment.f22735s0;
                C5964j.m2153e(mVar, "this$0");
                mVar.m950K0().finish();
            }
        });
        ImageView imageView = (ImageView) m2175e1(R.id.toolBarContainer).findViewById(R.id.nav_search);
        imageView.setImageTintList(ColorStateList.valueOf(m939Q().getColor(R.color.black)));
        imageView.setVisibility(0);
        imageView.setOnClickListener(new View.OnClickListener() { // from class: tencent.vo.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                YaBoVideosFragment mVar = YaBoVideosFragment.this;
                int i = YaBoVideosFragment.f22735s0;
                C5964j.m2153e(mVar, "this$0");
                ActivityC6903p K0 = mVar.m950K0();
                C5964j.m2154d(K0, "requireActivity()");
                int i2 = mVar.f22746r0.type;
                C5964j.m2153e(K0, "activity");
                Intent intent = new Intent(K0, YaBoSearchActivity.class);
                intent.putExtra("key_activity_param_platform", i2);
                mVar.m926W0(intent);
            }
        });
        YaBoVideosAdapter lVar = new YaBoVideosAdapter(this, R.layout.yabo_video_item);
        this.f22737i0 = lVar;
        lVar.m8741i().m9960i(true);
        YaBoVideosAdapter lVar2 = this.f22737i0;
        if (lVar2 != null) {
            LoadMoreModule i = lVar2.m8741i();
            i.f5110a = new OnLoadMoreListener() { // from class: tencent.vo.b
                @Override // tencent.p244h3.OnLoadMoreListener
                /* renamed from: a */
                public final void mo82a() {
                    YaBoVideosFragment mVar = YaBoVideosFragment.this;
                    int i2 = YaBoVideosFragment.f22735s0;
                    C5964j.m2153e(mVar, "this$0");
                    mVar.m2171i1();
                }
            };
            i.m9960i(true);
            YaBoVideosAdapter lVar3 = this.f22737i0;
            if (lVar3 != null) {
                lVar3.f8760i = new AbstractC2229c() { // from class: tencent.vo.f
                    @Override // tencent.p244h3.AbstractC2229c
                    /* renamed from: a */
                    public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                        String str;
                        YaBoVideosFragment mVar = YaBoVideosFragment.this;
                        int i3 = YaBoVideosFragment.f22735s0;
                        C5964j.m2153e(mVar, "this$0");
                        C5964j.m2153e(bVar, "adapter");
                        C5964j.m2153e(view, "view");
                        Object obj = bVar.f8752a.get(i2);
                        YaBoVideo yaBoVideo = obj instanceof YaBoVideo ? (YaBoVideo) obj : null;
                        if (yaBoVideo != null) {
                            Report.VideoTrackingModel videoTrackingModel = new Report.VideoTrackingModel(mVar.f22746r0.type, yaBoVideo.getTitle(), yaBoVideo.fetchYaBoImg(), String.valueOf(yaBoVideo.getId()), "", mVar.f22743o0.get(mVar.f22741m0));
                            if (yaBoVideo.getTag().length() > 0) {
                                Object[] array = C0969e.m9836p(yaBoVideo.getTag(), new String[]{","}, false, 0, 6).toArray(new String[0]);
                                Objects.requireNonNull(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                                String[] strArr = (String[]) array;
                                if (true ^ (strArr.length == 0)) {
                                    str = strArr[0];
                                    VideoDetailsActivityV2.m11432D(mVar.m946M0(), new Video(String.valueOf(yaBoVideo.getId()), yaBoVideo.getTitle(), yaBoVideo.fetchYaBoImg(), "", mVar.f22746r0.serviceName, str), Boolean.FALSE, videoTrackingModel);
                                }
                            }
                            str = "";
                            VideoDetailsActivityV2.m11432D(mVar.m946M0(), new Video(String.valueOf(yaBoVideo.getId()), yaBoVideo.getTitle(), yaBoVideo.fetchYaBoImg(), "", mVar.f22746r0.serviceName, str), Boolean.FALSE, videoTrackingModel);
                        }
                    }
                };
                ((RecyclerView) m2175e1(R.id.rv_content)).setLayoutManager(new StaggeredGridLayoutManager(2, 1));
                ((RecyclerView) m2175e1(R.id.rv_content)).addItemDecoration(new GridSpacingItemDecoration((int) OkHttpUtils.m3777r(12.0f), true, (int) OkHttpUtils.m3777r(8.0f), 0, 8));
                RecyclerView recyclerView = (RecyclerView) m2175e1(R.id.rv_content);
                YaBoVideosAdapter lVar4 = this.f22737i0;
                if (lVar4 != null) {
                    recyclerView.setAdapter(lVar4);
                    ((SmartRefreshLayout) m2175e1(R.id.swipe_refresh_layout)).f3321l0 = new OnRefreshListener() { // from class: tencent.vo.e
                        @Override // tencent.p546qq.OnRefreshListener
                        /* renamed from: a */
                        public final void mo50a(RefreshLayout fVar) {
                            YaBoVideosFragment mVar = YaBoVideosFragment.this;
                            int i2 = YaBoVideosFragment.f22735s0;
                            C5964j.m2153e(mVar, "this$0");
                            C5964j.m2153e(fVar, "it");
                            mVar.m2172h1();
                        }
                    };
                    m2172h1();
                    return;
                }
                C5964j.m2147k("adapter");
                throw null;
            }
            C5964j.m2147k("adapter");
            throw null;
        }
        C5964j.m2147k("adapter");
        throw null;
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f22736h0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        String str;
        Bundle bundle = this.f26013f;
        if (bundle != null) {
            EnumC4689a b = EnumC4689a.m4489b(bundle.getInt("key_activity_param_platform"));
            C5964j.m2154d(b, "of(platformId)");
            this.f22746r0 = b;
        }
        if (C5951a.f22747a[this.f22746r0.ordinal()] == 1) {
            str = "9";
            YaBoYuLeConfig.f23887a = str;
            C5964j.m2154d(str, "{\n                YaBoYu…nfig.siteID\n            }");
        } else {
            str = "8";
            YaBoYuLeConfig.f23887a = str;
            C5964j.m2154d(str, "{\n                YaBoYu…nfig.siteID\n            }");
        }
        this.f22745q0 = str;
    }

    /* renamed from: e1 */
    public View m2175e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f22736h0;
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

    @Override // tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: f0 */
    public void mo491f0(Bundle bundle) {
        super.mo491f0(bundle);
        CompositeDisposable aVar = this.f9200e0;
        C5964j.m2154d(aVar, "disposables");
        if (!SPRepo.m1193e().m1192f()) {
            Objects.requireNonNull(AppApiService.f6004a);
            AppApiService dVar = AppApiService.C1054a.f6006b;
            if (dVar != null) {
                AppApiRequestBuilder cVar = AppApiRequestBuilder.f6002a;
                byte[] bArr = InMemoryRepo.m8890a().f8455g;
                C5964j.m2154d(bArr, "getInstance().videos");
                aVar.mo1729c(dVar.m9691e(cVar.m9696f(bArr)).m3707h(Schedulers.f12965b).m3709f(AppApiUtil.f6009a, C1056f.f6010a));
            }
        }
    }

    /* renamed from: f1 */
    public final int m2174f1(RadioGroup radioGroup, String str, final String str2, final AbstractC5675l<? super String, Unit> lVar) {
        RadioButton radioButton = new RadioButton(m946M0());
        radioButton.setBackgroundResource(R.drawable.yabo_category_selector);
        radioButton.setButtonDrawable((Drawable) null);
        radioButton.setId(View.generateViewId());
        radioButton.setText(str);
        radioButton.setTextSize(14.0f);
        Context M0 = m946M0();
        Object obj = ContextCompat.f8603a;
        radioButton.setTextColor(M0.getColorStateList(R.color.ya_bo_tool_bar_text_color));
        radioButton.setLayoutParams(new RadioGroup.LayoutParams(-2, -2));
        int i = this.f22739k0;
        int i2 = this.f22740l0;
        radioButton.setPadding(i, i2, i, i2);
        radioButton.setOnClickListener(new View.OnClickListener() { // from class: tencent.vo.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AbstractC5675l lVar2 = AbstractC5675l.this;
                String str3 = str2;
                int i3 = YaBoVideosFragment.f22735s0;
                outline.m3598u0(lVar2, "$onRBClick", str3, "$actionId", str3);
            }
        });
        radioGroup.addView(radioButton);
        return radioButton.getId();
    }

    /* renamed from: g1 */
    public final void m2173g1() {
        ((SmartRefreshLayout) m2175e1(R.id.swipe_refresh_layout)).m11329q();
    }

    /* renamed from: h1 */
    public final void m2172h1() {
        if (this.f22744p0) {
            m2170j1();
            return;
        }
        ((SmartRefreshLayout) m2175e1(R.id.swipe_refresh_layout)).m11332k(0, IjkMediaCodecInfo.RANK_SECURE, 1.0f, true);
        Objects.requireNonNull(YaBoApi.f23882a);
        YaBoApi iVar = YaBoApi.C6277a.f23884b;
        if (iVar != null) {
            CompositeDisposable aVar = this.f9200e0;
            C5964j.m2155c(iVar);
            TreeMap<String, String> treeMap = YaBoYuLeConfig.f23888b;
            C5964j.m2154d(treeMap, "commonHeaders");
            String str = C1566y0.f7796g;
            C5964j.m2154d(str, "JWT_TOKEN");
            Single<YaBoResponse<List<YaBoTag>>> e = iVar.m1752e(treeMap, str, this.f22745q0);
            YaBoApi iVar2 = YaBoApi.C6277a.f23884b;
            C5964j.m2155c(iVar2);
            TreeMap<String, String> treeMap2 = YaBoYuLeConfig.f23888b;
            C5964j.m2154d(treeMap2, "commonHeaders");
            String str2 = C1566y0.f7796g;
            C5964j.m2154d(str2, "JWT_TOKEN");
            aVar.mo1729c(Single.m3706i(e, iVar2.m1756a(treeMap2, "", str2, this.f22745q0), new C5952n()).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.vo.d
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    YaBoVideosFragment mVar = YaBoVideosFragment.this;
                    Tuples fVar = (Tuples) obj;
                    int i = YaBoVideosFragment.f22735s0;
                    C5964j.m2153e(mVar, "this$0");
                    C5964j.m2154d(fVar, "it");
                    mVar.f22743o0.clear();
                    mVar.f22743o0.put("0", "全部分类");
                    mVar.f22741m0 = "0";
                    RadioGroup radioGroup = (RadioGroup) mVar.m2175e1(R.id.first_categories);
                    C5964j.m2154d(radioGroup, "first_categories");
                    ((RadioGroup) mVar.m2175e1(R.id.first_categories)).check(mVar.m2174f1(radioGroup, "全部分类", "0", new C5953o(mVar)));
                    for (YaBoCategory yaBoCategory : (Iterable) fVar.m6700c()) {
                        RadioGroup radioGroup2 = (RadioGroup) mVar.m2175e1(R.id.first_categories);
                        C5964j.m2154d(radioGroup2, "first_categories");
                        mVar.m2174f1(radioGroup2, yaBoCategory.getName(), yaBoCategory.getId(), new C5954p(mVar));
                        mVar.f22743o0.put(yaBoCategory.getId(), yaBoCategory.getName());
                    }
                    mVar.f22742n0 = "0";
                    RadioGroup radioGroup3 = (RadioGroup) mVar.m2175e1(R.id.second_categories);
                    C5964j.m2154d(radioGroup3, "second_categories");
                    ((RadioGroup) mVar.m2175e1(R.id.second_categories)).check(mVar.m2174f1(radioGroup3, "全部特色分类", "0", new C5955q(mVar)));
                    for (YaBoCategory yaBoCategory2 : (Iterable) fVar.m6699d()) {
                        RadioGroup radioGroup4 = (RadioGroup) mVar.m2175e1(R.id.second_categories);
                        C5964j.m2154d(radioGroup4, "second_categories");
                        mVar.m2174f1(radioGroup4, yaBoCategory2.getName(), yaBoCategory2.getId(), new C5956r(mVar));
                    }
                    mVar.f22744p0 = true;
                    mVar.m2170j1();
                }
            }, new AbstractC5960c() { // from class: tencent.vo.c
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    YaBoVideosFragment mVar = YaBoVideosFragment.this;
                    Throwable th = (Throwable) obj;
                    int i = YaBoVideosFragment.f22735s0;
                    C5964j.m2153e(mVar, "this$0");
                    mVar.m2173g1();
                    AnimatorSetCompat.m2317s0("服务器异常请重试");
                }
            }));
        }
    }

    /* renamed from: i1 */
    public final void m2171i1() {
        Objects.requireNonNull(YaBoApi.f23882a);
        YaBoApi iVar = YaBoApi.C6277a.f23884b;
        if (iVar != null) {
            final int i = this.f22738j0 + 1;
            CompositeDisposable aVar = this.f9200e0;
            TreeMap<String, String> treeMap = YaBoYuLeConfig.f23888b;
            C5964j.m2154d(treeMap, "commonHeaders");
            String str = this.f22742n0;
            String str2 = this.f22741m0;
            String valueOf = String.valueOf(i);
            String str3 = C1566y0.f7796g;
            C5964j.m2154d(str3, "JWT_TOKEN");
            aVar.mo1729c(iVar.m1754c(treeMap, str, str2, valueOf, str3, this.f22745q0).m3712c(C5950k.f22733a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.vo.h
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    YaBoVideosFragment mVar = YaBoVideosFragment.this;
                    int i2 = i;
                    List list = (List) obj;
                    int i3 = YaBoVideosFragment.f22735s0;
                    C5964j.m2153e(mVar, "this$0");
                    mVar.m2173g1();
                    YaBoVideosAdapter lVar = mVar.f22737i0;
                    if (lVar != null) {
                        lVar.m8741i().m9963f();
                        C5964j.m2154d(list, "it");
                        if (i2 == 1) {
                            YaBoVideosAdapter lVar2 = mVar.f22737i0;
                            if (lVar2 != null) {
                                lVar2.m8735r(list);
                            } else {
                                C5964j.m2147k("adapter");
                                throw null;
                            }
                        } else {
                            YaBoVideosAdapter lVar3 = mVar.f22737i0;
                            if (lVar3 != null) {
                                lVar3.m8747b(list);
                            } else {
                                C5964j.m2147k("adapter");
                                throw null;
                            }
                        }
                        mVar.f22738j0 = i2;
                        return;
                    }
                    C5964j.m2147k("adapter");
                    throw null;
                }
            }, new AbstractC5960c() { // from class: tencent.vo.a
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    YaBoVideosFragment mVar = YaBoVideosFragment.this;
                    Throwable th = (Throwable) obj;
                    int i2 = YaBoVideosFragment.f22735s0;
                    C5964j.m2153e(mVar, "this$0");
                    mVar.m2173g1();
                    YaBoVideosAdapter lVar = mVar.f22737i0;
                    if (lVar != null) {
                        lVar.m8741i().m9963f();
                        YaBoVideosAdapter lVar2 = mVar.f22737i0;
                        if (lVar2 != null) {
                            LoadMoreModule.m9962g(lVar2.m8741i(), false, 1, null);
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

    /* renamed from: j1 */
    public final void m2170j1() {
        this.f22738j0 = 0;
        m2171i1();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f22736h0.clear();
    }
}

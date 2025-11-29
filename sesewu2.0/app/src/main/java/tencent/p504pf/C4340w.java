package tencent.p504pf;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.analytics.Report;
import com.qq.ssw.v2.nidongde.hongxing.api.model.HXCategory;
import com.qq.ssw.v2.nidongde.hongxing.api.model.HXCategoryListRequest;
import com.qq.ssw.v2.nidongde.hongxing.api.model.HXCategoryResponse;
import com.qq.ssw.v2.nidongde.hongxing.api.model.HXResponse;
import com.qq.ssw.v2.nidongde.hongxing.api.model.HXVideo;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p019a.LoadMoreModule;
import tencent.p127dc.RandomKeywords;
import tencent.p141dq.GridSpacingItemDecoration;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.BaseNiDongDeFragment;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p362ks.Schedulers;
import tencent.p453nq.RefreshLayout;
import tencent.p455ns.Unit;
import tencent.p473of.HXApi;
import tencent.p486os.C4211b;
import tencent.p523q3.Video;
import tencent.p542qm.EnumC4689a;
import tencent.p546qq.OnRefreshListener;
import tencent.p562rb.OkHttpUtils;
import tencent.p583s1.outline;
import tencent.p605sn.XJUtil;
import tencent.p609sr.AndroidSchedulers;
import tencent.p672us.AbstractC5675l;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p764xr.C6840a;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* compiled from: HXCategoryListFragment.kt */
/* renamed from: tencent.pf.w */
/* loaded from: classes.dex */
public final class C4340w extends BaseNiDongDeFragment {

    /* renamed from: A0 */
    public static final /* synthetic */ int f17220A0 = 0;

    /* renamed from: i0 */
    public HXCategoryListAdapter f17222i0;

    /* renamed from: j0 */
    public int f17223j0;

    /* renamed from: k0 */
    public boolean f17224k0;

    /* renamed from: h0 */
    public Map<Integer, View> f17221h0 = new LinkedHashMap();

    /* renamed from: l0 */
    public final int f17225l0 = (int) OkHttpUtils.m3769z(16);

    /* renamed from: m0 */
    public final int f17226m0 = (int) OkHttpUtils.m3769z(4);

    /* renamed from: n0 */
    public String f17227n0 = "0";

    /* renamed from: o0 */
    public String f17228o0 = "0";

    /* renamed from: p0 */
    public String f17229p0 = "0";

    /* renamed from: q0 */
    public String f17230q0 = "0";

    /* renamed from: r0 */
    public String f17231r0 = "0";

    /* renamed from: s0 */
    public String f17232s0 = "0";

    /* renamed from: t0 */
    public String f17233t0 = "1";

    /* renamed from: u0 */
    public String f17234u0 = "2";

    /* renamed from: v0 */
    public String f17235v0 = "3";

    /* renamed from: w0 */
    public String f17236w0 = "4";

    /* renamed from: x0 */
    public String f17237x0 = "5";

    /* renamed from: y0 */
    public String f17238y0 = "2000";

    /* renamed from: z0 */
    public Map<Integer, String> f17239z0 = new LinkedHashMap();

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_hx_category_list;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        HXCategoryListAdapter jVar = new HXCategoryListAdapter(this, R.layout.xj_video_item);
        this.f17222i0 = jVar;
        jVar.m8741i().m9960i(true);
        HXCategoryListAdapter jVar2 = this.f17222i0;
        if (jVar2 != null) {
            LoadMoreModule i = jVar2.m8741i();
            i.f5110a = new OnLoadMoreListener() { // from class: tencent.pf.e
                @Override // tencent.p244h3.OnLoadMoreListener
                /* renamed from: a */
                public final void mo82a() {
                    C4340w wVar = C4340w.this;
                    int i2 = C4340w.f17220A0;
                    C5964j.m2153e(wVar, "this$0");
                    wVar.m4907g1();
                }
            };
            i.m9960i(true);
            HXCategoryListAdapter jVar3 = this.f17222i0;
            if (jVar3 != null) {
                jVar3.f8760i = new AbstractC2229c() { // from class: tencent.pf.a
                    @Override // tencent.p244h3.AbstractC2229c
                    /* renamed from: a */
                    public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                        String str;
                        C4340w wVar = C4340w.this;
                        int i3 = C4340w.f17220A0;
                        C5964j.m2153e(wVar, "this$0");
                        C5964j.m2153e(bVar, "adapter");
                        C5964j.m2153e(view, "view");
                        Object obj = bVar.f8752a.get(i2);
                        HXVideo hXVideo = obj instanceof HXVideo ? (HXVideo) obj : null;
                        if (hXVideo != null) {
                            EnumC4689a aVar = EnumC4689a.Hong_Xing_Shi_Pin;
                            Report.VideoTrackingModel videoTrackingModel = new Report.VideoTrackingModel(aVar.type, hXVideo.getTitle(), hXVideo.getThumb(), String.valueOf(hXVideo.getId()), "", wVar.f17239z0.get(Integer.valueOf(Integer.parseInt(wVar.f17227n0))));
                            String b = RandomKeywords.m9085b();
                            List<String> video_tag = hXVideo.getVideo_tag();
                            VideoDetailsActivityV2.m11432D(wVar.m946M0(), new Video(String.valueOf(hXVideo.getId()), hXVideo.getTitle(), hXVideo.getThumb(), "", aVar.serviceName, (video_tag == null || (str = (String) C4211b.m5269b(video_tag)) == null) ? b : str), Boolean.FALSE, videoTrackingModel);
                        }
                    }
                };
                ((RecyclerView) m4909e1(R.id.rv_content)).setLayoutManager(new GridLayoutManager(m946M0(), XJUtil.m3482D(m946M0()) ? 3 : 2));
                ((RecyclerView) m4909e1(R.id.rv_content)).addItemDecoration(new GridSpacingItemDecoration((int) OkHttpUtils.m3777r(10.0f), false, 0, 0, 8));
                RecyclerView recyclerView = (RecyclerView) m4909e1(R.id.rv_content);
                HXCategoryListAdapter jVar4 = this.f17222i0;
                if (jVar4 != null) {
                    recyclerView.setAdapter(jVar4);
                    ((SmartRefreshLayout) m4909e1(R.id.swipe_refresh_layout)).f3321l0 = new OnRefreshListener() { // from class: tencent.pf.h
                        @Override // tencent.p546qq.OnRefreshListener
                        /* renamed from: a */
                        public final void mo50a(RefreshLayout fVar) {
                            C4340w wVar = C4340w.this;
                            int i2 = C4340w.f17220A0;
                            C5964j.m2153e(wVar, "this$0");
                            C5964j.m2153e(fVar, "it");
                            wVar.m4906h1();
                        }
                    };
                    ((SmartRefreshLayout) m4909e1(R.id.swipe_refresh_layout)).m11332k(1500, IjkMediaCodecInfo.RANK_SECURE, 1.0f, true);
                    Objects.requireNonNull(HXApi.f16417a);
                    HXApi mVar = HXApi.C4133a.f16419b;
                    if (mVar != null) {
                        this.f9200e0.mo1729c(mVar.m5338d().m3719l(Schedulers.f12965b).m3722i(AndroidSchedulers.m3436a()).m3721j(new AbstractC5960c() { // from class: tencent.pf.d
                            @Override // tencent.p702vr.AbstractC5960c
                            public final void accept(Object obj) {
                                C4340w wVar = C4340w.this;
                                int i2 = C4340w.f17220A0;
                                C5964j.m2153e(wVar, "this$0");
                                List list = (List) ((HXResponse) obj).getData();
                                if (!wVar.f17224k0) {
                                    wVar.f17239z0.clear();
                                    wVar.f17239z0.put(Integer.valueOf(((HXCategoryResponse) list.get(0)).getId()), ((HXCategoryResponse) list.get(0)).getTitle());
                                    RadioGroup radioGroup = (RadioGroup) wVar.m4909e1(R.id.first_categoty);
                                    C5964j.m2154d(radioGroup, "first_categoty");
                                    ((RadioGroup) wVar.m4909e1(R.id.first_categoty)).check(wVar.m4908f1(radioGroup, ((HXCategoryResponse) list.get(0)).getTitle(), String.valueOf(((HXCategoryResponse) list.get(0)).getId()), new C4334q(wVar)));
                                    wVar.f17227n0 = String.valueOf(((HXCategoryResponse) list.get(0)).getId());
                                    wVar.f17233t0 = String.valueOf(((HXCategoryResponse) list.get(0)).getId());
                                    for (HXCategory hXCategory : ((HXCategoryResponse) list.get(0)).getChildren()) {
                                        RadioGroup radioGroup2 = (RadioGroup) wVar.m4909e1(R.id.first_categoty);
                                        C5964j.m2154d(radioGroup2, "first_categoty");
                                        wVar.m4908f1(radioGroup2, hXCategory.getTitle(), String.valueOf(hXCategory.getId()), new C4335r(wVar));
                                        wVar.f17239z0.put(Integer.valueOf(hXCategory.getId()), hXCategory.getTitle());
                                    }
                                    RadioGroup radioGroup3 = (RadioGroup) wVar.m4909e1(R.id.second_categoty);
                                    C5964j.m2154d(radioGroup3, "second_categoty");
                                    ((RadioGroup) wVar.m4909e1(R.id.second_categoty)).check(wVar.m4908f1(radioGroup3, ((HXCategoryResponse) list.get(1)).getTitle(), String.valueOf(((HXCategoryResponse) list.get(1)).getId()), new C4336s(wVar)));
                                    wVar.f17228o0 = String.valueOf(((HXCategoryResponse) list.get(1)).getId());
                                    wVar.f17234u0 = String.valueOf(((HXCategoryResponse) list.get(1)).getId());
                                    for (HXCategory hXCategory2 : ((HXCategoryResponse) list.get(1)).getChildren()) {
                                        RadioGroup radioGroup4 = (RadioGroup) wVar.m4909e1(R.id.second_categoty);
                                        C5964j.m2154d(radioGroup4, "second_categoty");
                                        wVar.m4908f1(radioGroup4, hXCategory2.getTitle(), String.valueOf(hXCategory2.getId()), new C4337t(wVar));
                                    }
                                    RadioGroup radioGroup5 = (RadioGroup) wVar.m4909e1(R.id.third_categoty);
                                    C5964j.m2154d(radioGroup5, "third_categoty");
                                    ((RadioGroup) wVar.m4909e1(R.id.third_categoty)).check(wVar.m4908f1(radioGroup5, ((HXCategoryResponse) list.get(2)).getTitle(), String.valueOf(((HXCategoryResponse) list.get(2)).getId()), new C4338u(wVar)));
                                    wVar.f17229p0 = String.valueOf(((HXCategoryResponse) list.get(2)).getId());
                                    wVar.f17235v0 = String.valueOf(((HXCategoryResponse) list.get(2)).getId());
                                    for (HXCategory hXCategory3 : ((HXCategoryResponse) list.get(2)).getChildren()) {
                                        RadioGroup radioGroup6 = (RadioGroup) wVar.m4909e1(R.id.third_categoty);
                                        C5964j.m2154d(radioGroup6, "third_categoty");
                                        wVar.m4908f1(radioGroup6, hXCategory3.getTitle(), String.valueOf(hXCategory3.getId()), new C4339v(wVar));
                                    }
                                    RadioGroup radioGroup7 = (RadioGroup) wVar.m4909e1(R.id.fourth_categoty);
                                    C5964j.m2154d(radioGroup7, "fourth_categoty");
                                    ((RadioGroup) wVar.m4909e1(R.id.fourth_categoty)).check(wVar.m4908f1(radioGroup7, ((HXCategoryResponse) list.get(3)).getTitle(), String.valueOf(((HXCategoryResponse) list.get(3)).getId()), new HXCategoryListFragment(wVar)));
                                    wVar.f17230q0 = String.valueOf(((HXCategoryResponse) list.get(3)).getId());
                                    wVar.f17236w0 = String.valueOf(((HXCategoryResponse) list.get(3)).getId());
                                    for (HXCategory hXCategory4 : ((HXCategoryResponse) list.get(3)).getChildren()) {
                                        RadioGroup radioGroup8 = (RadioGroup) wVar.m4909e1(R.id.fourth_categoty);
                                        C5964j.m2154d(radioGroup8, "fourth_categoty");
                                        wVar.m4908f1(radioGroup8, hXCategory4.getTitle(), String.valueOf(hXCategory4.getId()), new C4329l(wVar));
                                    }
                                    RadioGroup radioGroup9 = (RadioGroup) wVar.m4909e1(R.id.fifth_categoty);
                                    C5964j.m2154d(radioGroup9, "fifth_categoty");
                                    ((RadioGroup) wVar.m4909e1(R.id.fifth_categoty)).check(wVar.m4908f1(radioGroup9, ((HXCategoryResponse) list.get(4)).getTitle(), String.valueOf(((HXCategoryResponse) list.get(4)).getId()), new C4330m(wVar)));
                                    wVar.f17231r0 = String.valueOf(((HXCategoryResponse) list.get(4)).getId());
                                    wVar.f17237x0 = String.valueOf(((HXCategoryResponse) list.get(4)).getId());
                                    for (HXCategory hXCategory5 : ((HXCategoryResponse) list.get(4)).getChildren()) {
                                        RadioGroup radioGroup10 = (RadioGroup) wVar.m4909e1(R.id.fifth_categoty);
                                        C5964j.m2154d(radioGroup10, "fifth_categoty");
                                        wVar.m4908f1(radioGroup10, hXCategory5.getTitle(), String.valueOf(hXCategory5.getId()), new C4331n(wVar));
                                    }
                                    RadioGroup radioGroup11 = (RadioGroup) wVar.m4909e1(R.id.sixth_categoty);
                                    C5964j.m2154d(radioGroup11, "sixth_categoty");
                                    ((RadioGroup) wVar.m4909e1(R.id.sixth_categoty)).check(wVar.m4908f1(radioGroup11, ((HXCategoryResponse) list.get(5)).getTitle(), String.valueOf(((HXCategoryResponse) list.get(5)).getId()), new C4332o(wVar)));
                                    wVar.f17232s0 = String.valueOf(((HXCategoryResponse) list.get(5)).getId());
                                    wVar.f17238y0 = String.valueOf(((HXCategoryResponse) list.get(5)).getId());
                                    for (HXCategory hXCategory6 : ((HXCategoryResponse) list.get(5)).getChildren()) {
                                        RadioGroup radioGroup12 = (RadioGroup) wVar.m4909e1(R.id.sixth_categoty);
                                        C5964j.m2154d(radioGroup12, "sixth_categoty");
                                        wVar.m4908f1(radioGroup12, hXCategory6.getTitle(), String.valueOf(hXCategory6.getId()), new C4333p(wVar));
                                    }
                                    wVar.m4906h1();
                                    wVar.f17224k0 = true;
                                }
                            }
                        }, C4322c.f17211a, C6840a.f25595b, C6840a.f25596c));
                        return;
                    }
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
        this.f17221h0.clear();
    }

    /* renamed from: e1 */
    public View m4909e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f17221h0;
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
    public final int m4908f1(RadioGroup radioGroup, String str, final String str2, final AbstractC5675l<? super String, Unit> lVar) {
        RadioButton radioButton = new RadioButton(m946M0());
        radioButton.setBackgroundResource(R.drawable.xj_category_selector);
        radioButton.setButtonDrawable((Drawable) null);
        radioButton.setId(View.generateViewId());
        radioButton.setText(str);
        radioButton.setTextSize(14.0f);
        radioButton.setTextColor(m939Q().getColor(R.color.white));
        radioButton.setLayoutParams(new RadioGroup.LayoutParams(-2, -2));
        int i = this.f17225l0;
        int i2 = this.f17226m0;
        radioButton.setPadding(i, i2, i, i2);
        radioButton.setOnClickListener(new View.OnClickListener() { // from class: tencent.pf.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AbstractC5675l lVar2 = AbstractC5675l.this;
                String str3 = str2;
                int i3 = C4340w.f17220A0;
                outline.m3598u0(lVar2, "$onRBClick", str3, "$actionId", str3);
            }
        });
        radioGroup.addView(radioButton);
        return radioButton.getId();
    }

    /* renamed from: g1 */
    public final void m4907g1() {
        String str;
        Objects.requireNonNull(HXApi.f16417a);
        HXApi mVar = HXApi.C4133a.f16419b;
        if (mVar != null) {
            final int i = this.f17223j0 + 1;
            if (!C5964j.m2157a(this.f17227n0, this.f17233t0) || !C5964j.m2157a(this.f17228o0, this.f17234u0) || !C5964j.m2157a(this.f17229p0, this.f17235v0) || !C5964j.m2157a(this.f17230q0, this.f17236w0) || !C5964j.m2157a(this.f17231r0, this.f17237x0) || !C5964j.m2157a(this.f17232s0, this.f17238y0)) {
                str = this.f17227n0 + '-' + this.f17228o0 + '-' + this.f17229p0 + '-' + this.f17230q0 + '-' + this.f17231r0 + '-' + this.f17232s0;
            } else {
                str = "";
            }
            this.f9200e0.mo1729c(mVar.m5340b(new HXCategoryListRequest(str, String.valueOf(i), null, 4, null)).m3723h(C4326g.f17216a).m3719l(Schedulers.f12965b).m3722i(AndroidSchedulers.m3436a()).m3721j(new AbstractC5960c() { // from class: tencent.pf.b
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C4340w wVar = C4340w.this;
                    int i2 = i;
                    List list = (List) obj;
                    int i3 = C4340w.f17220A0;
                    C5964j.m2153e(wVar, "this$0");
                    ((SmartRefreshLayout) wVar.m4909e1(R.id.swipe_refresh_layout)).m11329q();
                    HXCategoryListAdapter jVar = wVar.f17222i0;
                    if (jVar != null) {
                        jVar.m8741i().m9963f();
                        C5964j.m2154d(list, "it");
                        if (i2 == 1) {
                            HXCategoryListAdapter jVar2 = wVar.f17222i0;
                            if (jVar2 != null) {
                                jVar2.m8735r(list);
                            } else {
                                C5964j.m2147k("categoryAdapter");
                                throw null;
                            }
                        } else {
                            HXCategoryListAdapter jVar3 = wVar.f17222i0;
                            if (jVar3 != null) {
                                jVar3.m8747b(list);
                            } else {
                                C5964j.m2147k("categoryAdapter");
                                throw null;
                            }
                        }
                        wVar.f17223j0 = i2;
                        return;
                    }
                    C5964j.m2147k("categoryAdapter");
                    throw null;
                }
            }, new AbstractC5960c() { // from class: tencent.pf.i
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C4340w wVar = C4340w.this;
                    Throwable th = (Throwable) obj;
                    int i2 = C4340w.f17220A0;
                    C5964j.m2153e(wVar, "this$0");
                    ((SmartRefreshLayout) wVar.m4909e1(R.id.swipe_refresh_layout)).m11329q();
                    HXCategoryListAdapter jVar = wVar.f17222i0;
                    if (jVar != null) {
                        jVar.m8741i().m9963f();
                        HXCategoryListAdapter jVar2 = wVar.f17222i0;
                        if (jVar2 != null) {
                            LoadMoreModule.m9962g(jVar2.m8741i(), false, 1, null);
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
    public final void m4906h1() {
        this.f17223j0 = 0;
        m4907g1();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f17221h0.clear();
    }
}

package tencent.p234go;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.analytics.Report;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw.v2.nidongde.xiaozhu.api.model.XiaoZhuGroup;
import com.qq.ssw.v2.nidongde.xiaozhu.api.model.XiaoZhuGroupContentResponse;
import com.qq.ssw.v2.nidongde.xiaozhu.api.model.XiaoZhuGroupsResponse;
import com.qq.ssw.v2.nidongde.xiaozhu.api.model.XiaoZhuVideo;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p019a.LoadMoreModule;
import tencent.p127dc.C1558u0;
import tencent.p127dc.RandomKeywords;
import tencent.p141dq.GridSpacingItemDecoration;
import tencent.p179f0.ContextCompat;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.BaseNiDongDeFragment;
import tencent.p203fo.XiaoZhuApi;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p362ks.Schedulers;
import tencent.p453nq.RefreshLayout;
import tencent.p455ns.Unit;
import tencent.p523q3.Video;
import tencent.p542qm.EnumC4689a;
import tencent.p546qq.OnRefreshListener;
import tencent.p562rb.OkHttpUtils;
import tencent.p578rr.Observable;
import tencent.p583s1.outline;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p672us.AbstractC5675l;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p764xr.C6840a;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* compiled from: XiaoZhuGroupListFragment.kt */
/* renamed from: tencent.go.q */
/* loaded from: classes.dex */
public final class C2207q extends BaseNiDongDeFragment {

    /* renamed from: x0 */
    public static final /* synthetic */ int f9968x0 = 0;

    /* renamed from: p0 */
    public XiaoZhuGroupListAdapter f9977p0;

    /* renamed from: q0 */
    public int f9978q0;

    /* renamed from: r0 */
    public boolean f9979r0;

    /* renamed from: h0 */
    public Map<Integer, View> f9969h0 = new LinkedHashMap();

    /* renamed from: i0 */
    public final int f9970i0 = -1;

    /* renamed from: j0 */
    public final String f9971j0 = "comprehensive";

    /* renamed from: k0 */
    public final String f9972k0 = "views";

    /* renamed from: l0 */
    public final String f9973l0 = "latest";

    /* renamed from: m0 */
    public final String f9974m0 = "likes";

    /* renamed from: n0 */
    public final String f9975n0 = "valid";

    /* renamed from: o0 */
    public final String f9976o0 = "dsc";

    /* renamed from: s0 */
    public final int f9980s0 = (int) OkHttpUtils.m3769z(16);

    /* renamed from: t0 */
    public final int f9981t0 = (int) OkHttpUtils.m3769z(4);

    /* renamed from: u0 */
    public String f9982u0 = "comprehensive";

    /* renamed from: v0 */
    public int f9983v0 = -1;

    /* renamed from: w0 */
    public final Map<Integer, String> f9984w0 = new LinkedHashMap();

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_xz_category_list;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        XiaoZhuGroupListAdapter jVar = new XiaoZhuGroupListAdapter(this, R.layout.xz_video_item);
        this.f9977p0 = jVar;
        jVar.m8741i().m9960i(true);
        XiaoZhuGroupListAdapter jVar2 = this.f9977p0;
        if (jVar2 != null) {
            LoadMoreModule i = jVar2.m8741i();
            i.f5110a = new OnLoadMoreListener() { // from class: tencent.go.b
                @Override // tencent.p244h3.OnLoadMoreListener
                /* renamed from: a */
                public final void mo82a() {
                    C2207q qVar = C2207q.this;
                    int i2 = C2207q.f9968x0;
                    C5964j.m2153e(qVar, "this$0");
                    qVar.m8395g1();
                }
            };
            i.m9960i(true);
            XiaoZhuGroupListAdapter jVar3 = this.f9977p0;
            if (jVar3 != null) {
                jVar3.f8760i = new AbstractC2229c() { // from class: tencent.go.e
                    @Override // tencent.p244h3.AbstractC2229c
                    /* renamed from: a */
                    public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                        C2207q qVar = C2207q.this;
                        int i3 = C2207q.f9968x0;
                        C5964j.m2153e(qVar, "this$0");
                        C5964j.m2153e(bVar, "adapter");
                        C5964j.m2153e(view, "view");
                        Object obj = bVar.f8752a.get(i2);
                        XiaoZhuVideo xiaoZhuVideo = obj instanceof XiaoZhuVideo ? (XiaoZhuVideo) obj : null;
                        if (xiaoZhuVideo != null) {
                            EnumC4689a aVar = EnumC4689a.XIAO_ZHU_SHI_PIN;
                            VideoDetailsActivityV2.m11432D(qVar.m946M0(), new Video(String.valueOf(xiaoZhuVideo.getId()), xiaoZhuVideo.getTitle(), xiaoZhuVideo.getImgUrl_4_3(), C5964j.m2149i(C1558u0.f7741c, xiaoZhuVideo.getUploadedPath()), aVar.serviceName, RandomKeywords.m9085b()), Boolean.FALSE, new Report.VideoTrackingModel(aVar.type, xiaoZhuVideo.getTitle(), xiaoZhuVideo.getImgUrl_4_3(), String.valueOf(xiaoZhuVideo.getId()), C5964j.m2149i(C1558u0.f7741c, xiaoZhuVideo.getUploadedPath()), qVar.f9984w0.get(Integer.valueOf(qVar.f9983v0))));
                        }
                    }
                };
                ((RecyclerView) m8397e1(R.id.rv_content)).setLayoutManager(new GridLayoutManager(m946M0(), 2));
                ((RecyclerView) m8397e1(R.id.rv_content)).addItemDecoration(new GridSpacingItemDecoration((int) OkHttpUtils.m3777r(10.0f), false, 0, 0, 8));
                RecyclerView recyclerView = (RecyclerView) m8397e1(R.id.rv_content);
                XiaoZhuGroupListAdapter jVar4 = this.f9977p0;
                if (jVar4 != null) {
                    recyclerView.setAdapter(jVar4);
                    ((SmartRefreshLayout) m8397e1(R.id.swipe_refresh_layout)).f3321l0 = new OnRefreshListener() { // from class: tencent.go.h
                        @Override // tencent.p546qq.OnRefreshListener
                        /* renamed from: a */
                        public final void mo50a(RefreshLayout fVar) {
                            C2207q qVar = C2207q.this;
                            int i2 = C2207q.f9968x0;
                            C5964j.m2153e(qVar, "this$0");
                            C5964j.m2153e(fVar, "it");
                            qVar.m8394h1();
                        }
                    };
                    ((SmartRefreshLayout) m8397e1(R.id.swipe_refresh_layout)).m11332k(1500, IjkMediaCodecInfo.RANK_SECURE, 1.0f, true);
                    Objects.requireNonNull(XiaoZhuApi.f9366a);
                    XiaoZhuApi eVar = XiaoZhuApi.C2034a.f9368b;
                    if (eVar != null) {
                        this.f9200e0.mo1729c(eVar.m8545b(0, IjkMediaCodecInfo.RANK_MAX).m3719l(Schedulers.f12965b).m3722i(AndroidSchedulers.m3436a()).m3721j(new AbstractC5960c() { // from class: tencent.go.c
                            @Override // tencent.p702vr.AbstractC5960c
                            public final void accept(Object obj) {
                                C2207q qVar = C2207q.this;
                                int i2 = C2207q.f9968x0;
                                C5964j.m2153e(qVar, "this$0");
                                List<XiaoZhuGroup> groups = ((XiaoZhuGroupsResponse) obj).getGroups();
                                if (!qVar.f9979r0) {
                                    qVar.f9984w0.clear();
                                    RadioGroup radioGroup = (RadioGroup) qVar.m8397e1(R.id.first_categories);
                                    C5964j.m2154d(radioGroup, "first_categories");
                                    ((RadioGroup) qVar.m8397e1(R.id.first_categories)).check(qVar.m8396f1(radioGroup, "综合", qVar.f9971j0, new XiaoZhuGroupListFragment(qVar)));
                                    RadioGroup radioGroup2 = (RadioGroup) qVar.m8397e1(R.id.first_categories);
                                    C5964j.m2154d(radioGroup2, "first_categories");
                                    qVar.m8396f1(radioGroup2, "最多播放", qVar.f9972k0, new C2202l(qVar));
                                    RadioGroup radioGroup3 = (RadioGroup) qVar.m8397e1(R.id.first_categories);
                                    C5964j.m2154d(radioGroup3, "first_categories");
                                    qVar.m8396f1(radioGroup3, "最近更新", qVar.f9973l0, new C2203m(qVar));
                                    RadioGroup radioGroup4 = (RadioGroup) qVar.m8397e1(R.id.first_categories);
                                    C5964j.m2154d(radioGroup4, "first_categories");
                                    qVar.m8396f1(radioGroup4, "最多喜欢", qVar.f9974m0, new C2204n(qVar));
                                    qVar.f9984w0.put(Integer.valueOf(qVar.f9970i0), "全部");
                                    RadioGroup radioGroup5 = (RadioGroup) qVar.m8397e1(R.id.second_categories);
                                    C5964j.m2154d(radioGroup5, "second_categories");
                                    ((RadioGroup) qVar.m8397e1(R.id.second_categories)).check(qVar.m8396f1(radioGroup5, "全部", String.valueOf(qVar.f9970i0), new C2205o(qVar)));
                                    for (XiaoZhuGroup xiaoZhuGroup : groups) {
                                        RadioGroup radioGroup6 = (RadioGroup) qVar.m8397e1(R.id.second_categories);
                                        C5964j.m2154d(radioGroup6, "second_categories");
                                        qVar.m8396f1(radioGroup6, xiaoZhuGroup.getName(), String.valueOf(xiaoZhuGroup.getId()), new C2206p(qVar));
                                        qVar.f9984w0.put(Integer.valueOf(xiaoZhuGroup.getId()), xiaoZhuGroup.getName());
                                    }
                                    qVar.f9979r0 = true;
                                }
                            }
                        }, C2201i.f9966a, C6840a.f25595b, C6840a.f25596c));
                    }
                    m8394h1();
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
        this.f9969h0.clear();
    }

    /* renamed from: e1 */
    public View m8397e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f9969h0;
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
    public final int m8396f1(RadioGroup radioGroup, String str, final String str2, final AbstractC5675l<? super String, Unit> lVar) {
        RadioButton radioButton = new RadioButton(m946M0());
        radioButton.setBackgroundResource(R.drawable.xz_category_selector);
        radioButton.setButtonDrawable((Drawable) null);
        radioButton.setId(View.generateViewId());
        radioButton.setText(str);
        radioButton.setTextSize(14.0f);
        Context M0 = m946M0();
        Object obj = ContextCompat.f8603a;
        radioButton.setTextColor(M0.getColorStateList(R.color.xz_bottom_tab_text_color_selector));
        radioButton.setLayoutParams(new RadioGroup.LayoutParams(-2, -2));
        int i = this.f9980s0;
        int i2 = this.f9981t0;
        radioButton.setPadding(i, i2, i, i2);
        radioButton.setOnClickListener(new View.OnClickListener() { // from class: tencent.go.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AbstractC5675l lVar2 = AbstractC5675l.this;
                String str3 = str2;
                int i3 = C2207q.f9968x0;
                outline.m3598u0(lVar2, "$onRBClick", str3, "$actionId", str3);
            }
        });
        radioGroup.addView(radioButton);
        return radioButton.getId();
    }

    /* renamed from: g1 */
    public final void m8395g1() {
        Observable<XiaoZhuGroupContentResponse> gVar;
        XiaoZhuApi.C2034a aVar = XiaoZhuApi.f9366a;
        Objects.requireNonNull(aVar);
        if (XiaoZhuApi.C2034a.f9368b != null) {
            final int i = this.f9978q0 + 1;
            CompositeDisposable aVar2 = this.f9200e0;
            int i2 = (i - 1) * 10;
            int i3 = (i * 10) - 1;
            String str = C5964j.m2157a(this.f9982u0, this.f9972k0) ? this.f9976o0 : null;
            String str2 = C5964j.m2157a(this.f9982u0, this.f9973l0) ? this.f9976o0 : null;
            if (this.f9983v0 == this.f9970i0) {
                Objects.requireNonNull(aVar);
                XiaoZhuApi eVar = XiaoZhuApi.C2034a.f9368b;
                C5964j.m2155c(eVar);
                gVar = eVar.m8546a(i2, i3, this.f9975n0, this.f9982u0, str, str2);
            } else {
                Objects.requireNonNull(aVar);
                XiaoZhuApi eVar2 = XiaoZhuApi.C2034a.f9368b;
                C5964j.m2155c(eVar2);
                gVar = eVar2.m8543d(this.f9983v0, i2, i3, this.f9975n0, this.f9982u0, str, str2);
            }
            aVar2.mo1729c(gVar.m3723h(C2193a.f9956a).m3719l(Schedulers.f12965b).m3722i(AndroidSchedulers.m3436a()).m3721j(new AbstractC5960c() { // from class: tencent.go.d
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C2207q qVar = C2207q.this;
                    int i4 = i;
                    List list = (List) obj;
                    int i5 = C2207q.f9968x0;
                    C5964j.m2153e(qVar, "this$0");
                    ((SmartRefreshLayout) qVar.m8397e1(R.id.swipe_refresh_layout)).m11329q();
                    XiaoZhuGroupListAdapter jVar = qVar.f9977p0;
                    if (jVar != null) {
                        jVar.m8741i().m9963f();
                        C5964j.m2154d(list, "it");
                        if (list.isEmpty()) {
                            XiaoZhuGroupListAdapter jVar2 = qVar.f9977p0;
                            if (jVar2 != null) {
                                LoadMoreModule.m9962g(jVar2.m8741i(), false, 1, null);
                            } else {
                                C5964j.m2147k("categoryAdapter");
                                throw null;
                            }
                        } else {
                            if (i4 == 1) {
                                XiaoZhuGroupListAdapter jVar3 = qVar.f9977p0;
                                if (jVar3 != null) {
                                    jVar3.m8735r(list);
                                } else {
                                    C5964j.m2147k("categoryAdapter");
                                    throw null;
                                }
                            } else {
                                XiaoZhuGroupListAdapter jVar4 = qVar.f9977p0;
                                if (jVar4 != null) {
                                    jVar4.m8747b(list);
                                } else {
                                    C5964j.m2147k("categoryAdapter");
                                    throw null;
                                }
                            }
                            qVar.f9978q0 = i4;
                        }
                    } else {
                        C5964j.m2147k("categoryAdapter");
                        throw null;
                    }
                }
            }, new AbstractC5960c() { // from class: tencent.go.f
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C2207q qVar = C2207q.this;
                    Throwable th = (Throwable) obj;
                    int i4 = C2207q.f9968x0;
                    C5964j.m2153e(qVar, "this$0");
                    ((SmartRefreshLayout) qVar.m8397e1(R.id.swipe_refresh_layout)).m11329q();
                    XiaoZhuGroupListAdapter jVar = qVar.f9977p0;
                    if (jVar != null) {
                        jVar.m8741i().m9963f();
                        XiaoZhuGroupListAdapter jVar2 = qVar.f9977p0;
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
    public final void m8394h1() {
        this.f9978q0 = 0;
        m8395g1();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f9969h0.clear();
    }
}

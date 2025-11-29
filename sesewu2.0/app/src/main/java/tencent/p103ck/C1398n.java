package tencent.p103ck;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.AppBarLayout;
import com.qq.ssw.v2.analytics.Report;
import com.qq.ssw.v2.nidongde.qiukui.api.model.QiuKuiCategory;
import com.qq.ssw.v2.nidongde.qiukui.api.model.QiuKuiResponse;
import com.qq.ssw.v2.nidongde.qiukui.api.model.QiuKuiTuiJianResponse;
import com.qq.ssw.v2.nidongde.qiukui.api.model.QiuKuiVideo;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p019a.LoadMoreModule;
import tencent.p071bk.QiuKuiApi;
import tencent.p127dc.RandomKeywords;
import tencent.p135dk.QiuKuiVideoAdapter;
import tencent.p141dq.GridSpacingItemDecoration;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.BaseNiDongDeFragment;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p362ks.Schedulers;
import tencent.p453nq.RefreshLayout;
import tencent.p455ns.Unit;
import tencent.p523q3.Video;
import tencent.p542qm.EnumC4689a;
import tencent.p546qq.OnRefreshListener;
import tencent.p562rb.OkHttpUtils;
import tencent.p583s1.outline;
import tencent.p609sr.AndroidSchedulers;
import tencent.p672us.AbstractC5675l;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p764xr.C6840a;

/* compiled from: QiuKuiCategoryListFragment.kt */
/* renamed from: tencent.ck.n */
/* loaded from: classes.dex */
public final class C1398n extends BaseNiDongDeFragment {

    /* renamed from: r0 */
    public static final /* synthetic */ int f6966r0 = 0;

    /* renamed from: i0 */
    public QiuKuiVideoAdapter f6968i0;

    /* renamed from: j0 */
    public int f6969j0;

    /* renamed from: k0 */
    public boolean f6970k0;

    /* renamed from: q0 */
    public EnumC4689a f6976q0;

    /* renamed from: h0 */
    public Map<Integer, View> f6967h0 = new LinkedHashMap();

    /* renamed from: l0 */
    public final int f6971l0 = (int) OkHttpUtils.m3769z(16);

    /* renamed from: m0 */
    public final int f6972m0 = (int) OkHttpUtils.m3769z(4);

    /* renamed from: n0 */
    public String f6973n0 = "hot";

    /* renamed from: o0 */
    public String f6974o0 = "0";

    /* renamed from: p0 */
    public final Map<String, String> f6975p0 = new LinkedHashMap();

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_ai_qu_category_list;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        ((CoordinatorLayout) m9347e1(R.id.root_container)).setBackgroundResource(R.color.qk_bg);
        ((AppBarLayout) m9347e1(R.id.app_bar)).setBackgroundResource(R.color.qk_bg);
        QiuKuiVideoAdapter hVar = new QiuKuiVideoAdapter(this, R.layout.qk_video_item);
        this.f6968i0 = hVar;
        hVar.m8741i().m9960i(true);
        QiuKuiVideoAdapter hVar2 = this.f6968i0;
        if (hVar2 != null) {
            LoadMoreModule i = hVar2.m8741i();
            i.f5110a = new OnLoadMoreListener() { // from class: tencent.ck.i
                @Override // tencent.p244h3.OnLoadMoreListener
                /* renamed from: a */
                public final void mo82a() {
                    C1398n nVar = C1398n.this;
                    int i2 = C1398n.f6966r0;
                    C5964j.m2153e(nVar, "this$0");
                    nVar.m9345g1();
                }
            };
            i.m9960i(true);
            QiuKuiVideoAdapter hVar3 = this.f6968i0;
            if (hVar3 != null) {
                hVar3.f8760i = new AbstractC2229c() { // from class: tencent.ck.b
                    @Override // tencent.p244h3.AbstractC2229c
                    /* renamed from: a */
                    public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                        C1398n nVar = C1398n.this;
                        int i3 = C1398n.f6966r0;
                        C5964j.m2153e(nVar, "this$0");
                        C5964j.m2153e(bVar, "adapter");
                        C5964j.m2153e(view, "view");
                        Object obj = bVar.f8752a.get(i2);
                        QiuKuiVideo qiuKuiVideo = obj instanceof QiuKuiVideo ? (QiuKuiVideo) obj : null;
                        if (qiuKuiVideo != null) {
                            EnumC4689a aVar = nVar.f6976q0;
                            if (aVar != null) {
                                Report.VideoTrackingModel videoTrackingModel = new Report.VideoTrackingModel(aVar.type, qiuKuiVideo.getTitle(), qiuKuiVideo.getImg(), String.valueOf(qiuKuiVideo.getId()), "", nVar.f6975p0.get(nVar.f6973n0));
                                String b = RandomKeywords.m9085b();
                                String valueOf = String.valueOf(qiuKuiVideo.getId());
                                String title = qiuKuiVideo.getTitle();
                                String img = qiuKuiVideo.getImg();
                                EnumC4689a aVar2 = nVar.f6976q0;
                                if (aVar2 != null) {
                                    VideoDetailsActivityV2.m11432D(nVar.m946M0(), new Video(valueOf, title, img, "", aVar2.serviceName, b), Boolean.FALSE, videoTrackingModel);
                                } else {
                                    C5964j.m2147k("currentPlatform");
                                    throw null;
                                }
                            } else {
                                C5964j.m2147k("currentPlatform");
                                throw null;
                            }
                        }
                    }
                };
                ((RecyclerView) m9347e1(R.id.rv_content)).setBackgroundResource(R.color.qk_bg);
                ((RecyclerView) m9347e1(R.id.rv_content)).setLayoutManager(new GridLayoutManager(m946M0(), 2));
                ((RecyclerView) m9347e1(R.id.rv_content)).addItemDecoration(new GridSpacingItemDecoration((int) OkHttpUtils.m3777r(10.0f), false, 0, 0, 8));
                RecyclerView recyclerView = (RecyclerView) m9347e1(R.id.rv_content);
                QiuKuiVideoAdapter hVar4 = this.f6968i0;
                if (hVar4 != null) {
                    recyclerView.setAdapter(hVar4);
                    ((SmartRefreshLayout) m9347e1(R.id.swipe_refresh_layout)).f3321l0 = new OnRefreshListener() { // from class: tencent.ck.f
                        @Override // tencent.p546qq.OnRefreshListener
                        /* renamed from: a */
                        public final void mo50a(RefreshLayout fVar) {
                            C1398n nVar = C1398n.this;
                            int i2 = C1398n.f6966r0;
                            C5964j.m2153e(nVar, "this$0");
                            C5964j.m2153e(fVar, "it");
                            nVar.m9344h1();
                        }
                    };
                    ((SmartRefreshLayout) m9347e1(R.id.swipe_refresh_layout)).m11331l();
                    Objects.requireNonNull(QiuKuiApi.f6088a);
                    QiuKuiApi iVar = QiuKuiApi.C1104a.f6090b;
                    if (iVar != null) {
                        this.f9200e0.mo1729c(iVar.m9661d().m3719l(Schedulers.f12965b).m3722i(AndroidSchedulers.m3436a()).m3721j(new AbstractC5960c() { // from class: tencent.ck.c
                            @Override // tencent.p702vr.AbstractC5960c
                            public final void accept(Object obj) {
                                C1398n nVar = C1398n.this;
                                int i2 = C1398n.f6966r0;
                                C5964j.m2153e(nVar, "this$0");
                                List<QiuKuiCategory> list = (List) ((QiuKuiResponse) obj).getRescont();
                                if (!nVar.f6970k0) {
                                    nVar.f6975p0.clear();
                                    nVar.f6975p0.put("0", "全部");
                                    RadioGroup radioGroup = (RadioGroup) nVar.m9347e1(R.id.first_categories);
                                    C5964j.m2154d(radioGroup, "first_categories");
                                    ((RadioGroup) nVar.m9347e1(R.id.first_categories)).check(nVar.m9346f1(radioGroup, "全部", "0", new QiuKuiCategoryListFragment(nVar)));
                                    nVar.f6974o0 = "0";
                                    for (QiuKuiCategory qiuKuiCategory : list) {
                                        RadioGroup radioGroup2 = (RadioGroup) nVar.m9347e1(R.id.first_categories);
                                        C5964j.m2154d(radioGroup2, "first_categories");
                                        nVar.m9346f1(radioGroup2, qiuKuiCategory.getName(), String.valueOf(qiuKuiCategory.getId()), new C1395k(nVar));
                                        nVar.f6975p0.put(String.valueOf(qiuKuiCategory.getId()), qiuKuiCategory.getName());
                                    }
                                    RadioGroup radioGroup3 = (RadioGroup) nVar.m9347e1(R.id.second_categories);
                                    C5964j.m2154d(radioGroup3, "second_categories");
                                    ((RadioGroup) nVar.m9347e1(R.id.second_categories)).check(nVar.m9346f1(radioGroup3, "最热", "hot", new C1396l(nVar)));
                                    nVar.f6973n0 = "hot";
                                    RadioGroup radioGroup4 = (RadioGroup) nVar.m9347e1(R.id.second_categories);
                                    C5964j.m2154d(radioGroup4, "second_categories");
                                    nVar.m9346f1(radioGroup4, "最新", "new", new C1397m(nVar));
                                    nVar.f6970k0 = true;
                                }
                            }
                        }, C1390e.f6960a, C6840a.f25595b, C6840a.f25596c));
                    }
                    m9344h1();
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
        this.f6967h0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        Bundle bundle = this.f26013f;
        if (bundle != null) {
            EnumC4689a b = EnumC4689a.m4489b(bundle.getInt("key_activity_param_platform", EnumC4689a.CM.type));
            C5964j.m2154d(b, "of(getInt(AppConst.KEY_A…TFORM, Platform.CM.type))");
            this.f6976q0 = b;
        }
    }

    /* renamed from: e1 */
    public View m9347e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f6967h0;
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
    public final int m9346f1(RadioGroup radioGroup, String str, final String str2, final AbstractC5675l<? super String, Unit> lVar) {
        RadioButton radioButton = new RadioButton(m946M0());
        radioButton.setBackgroundResource(R.drawable.ai_qu_category_selector);
        radioButton.setButtonDrawable((Drawable) null);
        radioButton.setId(View.generateViewId());
        radioButton.setText(str);
        radioButton.setTextSize(14.0f);
        radioButton.setTextColor(m939Q().getColor(R.color.white));
        radioButton.setLayoutParams(new RadioGroup.LayoutParams(-2, -2));
        int i = this.f6971l0;
        int i2 = this.f6972m0;
        radioButton.setPadding(i, i2, i, i2);
        radioButton.setOnClickListener(new View.OnClickListener() { // from class: tencent.ck.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AbstractC5675l lVar2 = AbstractC5675l.this;
                String str3 = str2;
                int i3 = C1398n.f6966r0;
                outline.m3598u0(lVar2, "$onRBClick", str3, "$actionId", str3);
            }
        });
        radioGroup.addView(radioButton);
        return radioButton.getId();
    }

    /* renamed from: g1 */
    public final void m9345g1() {
        Objects.requireNonNull(QiuKuiApi.f6088a);
        QiuKuiApi iVar = QiuKuiApi.C1104a.f6090b;
        if (iVar != null) {
            final int i = this.f6969j0 + 1;
            this.f9200e0.mo1729c(iVar.m9658g(this.f6974o0, this.f6973n0, i).m3723h(C1386a.f6955a).m3719l(Schedulers.f12965b).m3722i(AndroidSchedulers.m3436a()).m3721j(new AbstractC5960c() { // from class: tencent.ck.g
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C1398n nVar = C1398n.this;
                    int i2 = i;
                    QiuKuiTuiJianResponse qiuKuiTuiJianResponse = (QiuKuiTuiJianResponse) obj;
                    int i3 = C1398n.f6966r0;
                    C5964j.m2153e(nVar, "this$0");
                    ((SmartRefreshLayout) nVar.m9347e1(R.id.swipe_refresh_layout)).m11329q();
                    QiuKuiVideoAdapter hVar = nVar.f6968i0;
                    if (hVar != null) {
                        hVar.m8741i().m9963f();
                        List<QiuKuiVideo> data = qiuKuiTuiJianResponse.getData();
                        if (i2 == 1) {
                            QiuKuiVideoAdapter hVar2 = nVar.f6968i0;
                            if (hVar2 != null) {
                                hVar2.m8735r(data);
                            } else {
                                C5964j.m2147k("categoryAdapter");
                                throw null;
                            }
                        } else {
                            QiuKuiVideoAdapter hVar3 = nVar.f6968i0;
                            if (hVar3 != null) {
                                hVar3.m8747b(data);
                            } else {
                                C5964j.m2147k("categoryAdapter");
                                throw null;
                            }
                        }
                        nVar.f6969j0 = i2;
                        return;
                    }
                    C5964j.m2147k("categoryAdapter");
                    throw null;
                }
            }, new AbstractC5960c() { // from class: tencent.ck.h
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C1398n nVar = C1398n.this;
                    Throwable th = (Throwable) obj;
                    int i2 = C1398n.f6966r0;
                    C5964j.m2153e(nVar, "this$0");
                    ((SmartRefreshLayout) nVar.m9347e1(R.id.swipe_refresh_layout)).m11329q();
                    QiuKuiVideoAdapter hVar = nVar.f6968i0;
                    if (hVar != null) {
                        hVar.m8741i().m9963f();
                        QiuKuiVideoAdapter hVar2 = nVar.f6968i0;
                        if (hVar2 != null) {
                            LoadMoreModule.m9962g(hVar2.m8741i(), false, 1, null);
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
    public final void m9344h1() {
        this.f6969j0 = 0;
        m9345g1();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f6967h0.clear();
    }
}

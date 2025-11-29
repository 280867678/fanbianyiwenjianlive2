package tencent.p419mn;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.analytics.Report;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw.v2.nidongde.xiangjiao.model.XJAreaModel;
import com.qq.ssw.v2.nidongde.xiangjiao.model.XJCategoryDefinitionModel;
import com.qq.ssw.v2.nidongde.xiangjiao.model.XJCategoryItemModel;
import com.qq.ssw.v2.nidongde.xiangjiao.model.XJCategoryModel;
import com.qq.ssw.v2.nidongde.xiangjiao.model.XJCategoryMosaicsModel;
import com.qq.ssw.v2.nidongde.xiangjiao.model.XJCategoryOrderModel;
import com.qq.ssw.v2.nidongde.xiangjiao.model.XJDurationModel;
import com.qq.ssw.v2.nidongde.xiangjiao.model.XJLangVoiceModel;
import com.qq.ssw.v2.nidongde.xiangjiao.model.XJVideoModel;
import com.qq.ssw.v2.nidongde.xiangjiao.model.XJYearModel;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p019a.LoadMoreModule;
import tencent.p127dc.C1552r0;
import tencent.p127dc.RandomKeywords;
import tencent.p141dq.GridSpacingItemDecoration;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.BaseNiDongDeFragment;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p362ks.Schedulers;
import tencent.p388ln.XJApi;
import tencent.p453nq.RefreshLayout;
import tencent.p455ns.Unit;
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

/* compiled from: XJCategoryListFragment.kt */
/* renamed from: tencent.mn.y */
/* loaded from: classes.dex */
public final class C3302y extends BaseNiDongDeFragment {

    /* renamed from: w0 */
    public static final /* synthetic */ int f13925w0 = 0;

    /* renamed from: i0 */
    public XJCategoryListAdapter f13927i0;

    /* renamed from: j0 */
    public int f13928j0;

    /* renamed from: k0 */
    public boolean f13929k0;

    /* renamed from: h0 */
    public Map<Integer, View> f13926h0 = new LinkedHashMap();

    /* renamed from: l0 */
    public final int f13930l0 = (int) OkHttpUtils.m3769z(16);

    /* renamed from: m0 */
    public final int f13931m0 = (int) OkHttpUtils.m3769z(4);

    /* renamed from: n0 */
    public String f13932n0 = "0";

    /* renamed from: o0 */
    public String f13933o0 = "0";

    /* renamed from: p0 */
    public String f13934p0 = "0";

    /* renamed from: q0 */
    public String f13935q0 = "0";

    /* renamed from: r0 */
    public String f13936r0 = "0";

    /* renamed from: s0 */
    public String f13937s0 = "0";

    /* renamed from: t0 */
    public String f13938t0 = "0";

    /* renamed from: u0 */
    public String f13939u0 = "0";

    /* renamed from: v0 */
    public final Map<String, String> f13940v0 = new LinkedHashMap();

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_xj_category_list;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        XJCategoryListAdapter hVar = new XJCategoryListAdapter(this, R.layout.xj_video_item);
        this.f13927i0 = hVar;
        hVar.m8741i().m9960i(true);
        XJCategoryListAdapter hVar2 = this.f13927i0;
        if (hVar2 != null) {
            LoadMoreModule i = hVar2.m8741i();
            i.f5110a = new OnLoadMoreListener() { // from class: tencent.mn.f
                @Override // tencent.p244h3.OnLoadMoreListener
                /* renamed from: a */
                public final void mo82a() {
                    C3302y yVar = C3302y.this;
                    int i2 = C3302y.f13925w0;
                    C5964j.m2153e(yVar, "this$0");
                    yVar.m7000g1();
                }
            };
            i.m9960i(true);
            XJCategoryListAdapter hVar3 = this.f13927i0;
            if (hVar3 != null) {
                hVar3.f8760i = new AbstractC2229c() { // from class: tencent.mn.d
                    @Override // tencent.p244h3.AbstractC2229c
                    /* renamed from: a */
                    public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                        C3302y yVar = C3302y.this;
                        int i3 = C3302y.f13925w0;
                        C5964j.m2153e(yVar, "this$0");
                        C5964j.m2153e(bVar, "adapter");
                        C5964j.m2153e(view, "view");
                        Object obj = bVar.f8752a.get(i2);
                        XJVideoModel xJVideoModel = obj instanceof XJVideoModel ? (XJVideoModel) obj : null;
                        if (xJVideoModel != null) {
                            EnumC4689a aVar = EnumC4689a.XiangJiaoV2;
                            VideoDetailsActivityV2.m11432D(yVar.m946M0(), new Video(XJUtil.m3475c(xJVideoModel), xJVideoModel.getTitle(), xJVideoModel.getCoverpic(), "", aVar.serviceName, xJVideoModel.getTags().isEmpty() ^ true ? xJVideoModel.getTags().get(0).getTagname() : RandomKeywords.m9085b()), Boolean.FALSE, new Report.VideoTrackingModel(aVar.type, xJVideoModel.getTitle(), xJVideoModel.getCoverpic(), XJUtil.m3475c(xJVideoModel), "", yVar.f13940v0.get(yVar.f13932n0)));
                        }
                    }
                };
                ((RecyclerView) m7002e1(R.id.rv_content)).setLayoutManager(new GridLayoutManager(m946M0(), XJUtil.m3482D(m946M0()) ? 3 : 2));
                ((RecyclerView) m7002e1(R.id.rv_content)).addItemDecoration(new GridSpacingItemDecoration((int) OkHttpUtils.m3777r(10.0f), false, 0, 0, 8));
                RecyclerView recyclerView = (RecyclerView) m7002e1(R.id.rv_content);
                XJCategoryListAdapter hVar4 = this.f13927i0;
                if (hVar4 != null) {
                    recyclerView.setAdapter(hVar4);
                    ((SmartRefreshLayout) m7002e1(R.id.swipe_refresh_layout)).f3321l0 = new OnRefreshListener() { // from class: tencent.mn.b
                        @Override // tencent.p546qq.OnRefreshListener
                        /* renamed from: a */
                        public final void mo50a(RefreshLayout fVar) {
                            C3302y yVar = C3302y.this;
                            int i2 = C3302y.f13925w0;
                            C5964j.m2153e(yVar, "this$0");
                            C5964j.m2153e(fVar, "it");
                            yVar.m6999h1();
                        }
                    };
                    ((SmartRefreshLayout) m7002e1(R.id.swipe_refresh_layout)).m11332k(1500, IjkMediaCodecInfo.RANK_SECURE, 1.0f, true);
                    m6999h1();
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
        this.f13926h0.clear();
    }

    /* renamed from: e1 */
    public View m7002e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f13926h0;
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
    public final int m7001f1(RadioGroup radioGroup, String str, final String str2, final AbstractC5675l<? super String, Unit> lVar) {
        RadioButton radioButton = new RadioButton(m946M0());
        radioButton.setBackgroundResource(R.drawable.xj_category_selector);
        radioButton.setButtonDrawable((Drawable) null);
        radioButton.setId(View.generateViewId());
        radioButton.setText(str);
        radioButton.setTextSize(14.0f);
        radioButton.setTextColor(m939Q().getColor(R.color.white));
        radioButton.setLayoutParams(new RadioGroup.LayoutParams(-2, -2));
        int i = this.f13930l0;
        int i2 = this.f13931m0;
        radioButton.setPadding(i, i2, i, i2);
        radioButton.setOnClickListener(new View.OnClickListener() { // from class: tencent.mn.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AbstractC5675l lVar2 = AbstractC5675l.this;
                String str3 = str2;
                int i3 = C3302y.f13925w0;
                outline.m3598u0(lVar2, "$onRBClick", str3, "$actionId", str3);
            }
        });
        radioGroup.addView(radioButton);
        return radioButton.getId();
    }

    /* renamed from: g1 */
    public final void m7000g1() {
        Objects.requireNonNull(XJApi.f13512a);
        XJApi iVar = XJApi.C3171a.f13514b;
        if (iVar != null) {
            final int i = this.f13928j0 + 1;
            this.f9200e0.mo1729c(iVar.m7126g(((Object) C1552r0.f7703b) + "/vod/listing-" + this.f13932n0 + '-' + this.f13933o0 + '-' + this.f13934p0 + '-' + this.f13935q0 + '-' + this.f13936r0 + "-0-" + this.f13937s0 + '-' + this.f13938t0 + '-' + this.f13939u0 + '-' + i).m3723h(C3282c.f13918a).m3719l(Schedulers.f12965b).m3722i(AndroidSchedulers.m3436a()).m3721j(new AbstractC5960c() { // from class: tencent.mn.a
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C3302y yVar = C3302y.this;
                    int i2 = i;
                    XJCategoryModel xJCategoryModel = (XJCategoryModel) obj;
                    int i3 = C3302y.f13925w0;
                    C5964j.m2153e(yVar, "this$0");
                    ((SmartRefreshLayout) yVar.m7002e1(R.id.swipe_refresh_layout)).m11329q();
                    XJCategoryListAdapter hVar = yVar.f13927i0;
                    if (hVar != null) {
                        hVar.m8741i().m9963f();
                        C5964j.m2154d(xJCategoryModel, "it");
                        if (!yVar.f13929k0) {
                            yVar.f13940v0.clear();
                            yVar.f13940v0.put("0", "全部分类");
                            RadioGroup radioGroup = (RadioGroup) yVar.m7002e1(R.id.rg_leixing);
                            C5964j.m2154d(radioGroup, "rg_leixing");
                            ((RadioGroup) yVar.m7002e1(R.id.rg_leixing)).check(yVar.m7001f1(radioGroup, "全部分类", "0", new C3293p(yVar)));
                            for (XJCategoryItemModel xJCategoryItemModel : xJCategoryModel.getCategories()) {
                                RadioGroup radioGroup2 = (RadioGroup) yVar.m7002e1(R.id.rg_leixing);
                                C5964j.m2154d(radioGroup2, "rg_leixing");
                                yVar.m7001f1(radioGroup2, xJCategoryItemModel.getCatename(), xJCategoryItemModel.getCateid(), new C3297t(yVar));
                                yVar.f13940v0.put(xJCategoryItemModel.getCateid(), xJCategoryItemModel.getCatename());
                            }
                            RadioGroup radioGroup3 = (RadioGroup) yVar.m7002e1(R.id.rg_diqu);
                            C5964j.m2154d(radioGroup3, "rg_diqu");
                            ((RadioGroup) yVar.m7002e1(R.id.rg_diqu)).check(yVar.m7001f1(radioGroup3, "全部地区", "0", new C3298u(yVar)));
                            for (XJAreaModel xJAreaModel : xJCategoryModel.getAreas()) {
                                RadioGroup radioGroup4 = (RadioGroup) yVar.m7002e1(R.id.rg_diqu);
                                C5964j.m2154d(radioGroup4, "rg_diqu");
                                yVar.m7001f1(radioGroup4, xJAreaModel.getAreaname(), xJAreaModel.getAreaid(), new C3299v(yVar));
                            }
                            RadioGroup radioGroup5 = (RadioGroup) yVar.m7002e1(R.id.rg_nianfen);
                            C5964j.m2154d(radioGroup5, "rg_nianfen");
                            ((RadioGroup) yVar.m7002e1(R.id.rg_nianfen)).check(yVar.m7001f1(radioGroup5, "全部年份", "0", new C3300w(yVar)));
                            for (XJYearModel xJYearModel : xJCategoryModel.getYears()) {
                                RadioGroup radioGroup6 = (RadioGroup) yVar.m7002e1(R.id.rg_nianfen);
                                C5964j.m2154d(radioGroup6, "rg_nianfen");
                                yVar.m7001f1(radioGroup6, xJYearModel.getYearname(), xJYearModel.getYearid(), new C3301x(yVar));
                            }
                            RadioGroup radioGroup7 = (RadioGroup) yVar.m7002e1(R.id.rg_qingxidu);
                            C5964j.m2154d(radioGroup7, "rg_qingxidu");
                            ((RadioGroup) yVar.m7002e1(R.id.rg_qingxidu)).check(yVar.m7001f1(radioGroup7, "全部清晰度", "0", new XJCategoryListFragment(yVar)));
                            for (XJCategoryDefinitionModel xJCategoryDefinitionModel : xJCategoryModel.getDefinitions()) {
                                RadioGroup radioGroup8 = (RadioGroup) yVar.m7002e1(R.id.rg_qingxidu);
                                C5964j.m2154d(radioGroup8, "rg_qingxidu");
                                yVar.m7001f1(radioGroup8, xJCategoryDefinitionModel.getValue(), String.valueOf(xJCategoryDefinitionModel.getKeyid()), new C3287j(yVar));
                            }
                            RadioGroup radioGroup9 = (RadioGroup) yVar.m7002e1(R.id.rg_guige);
                            C5964j.m2154d(radioGroup9, "rg_guige");
                            ((RadioGroup) yVar.m7002e1(R.id.rg_guige)).check(yVar.m7001f1(radioGroup9, "全部规格", "0", new C3288k(yVar)));
                            for (XJDurationModel xJDurationModel : xJCategoryModel.getDurations()) {
                                RadioGroup radioGroup10 = (RadioGroup) yVar.m7002e1(R.id.rg_guige);
                                C5964j.m2154d(radioGroup10, "rg_guige");
                                yVar.m7001f1(radioGroup10, xJDurationModel.getValue(), xJDurationModel.getKeyid(), new C3289l(yVar));
                            }
                            RadioGroup radioGroup11 = (RadioGroup) yVar.m7002e1(R.id.rg_shifouyouma);
                            C5964j.m2154d(radioGroup11, "rg_shifouyouma");
                            ((RadioGroup) yVar.m7002e1(R.id.rg_shifouyouma)).check(yVar.m7001f1(radioGroup11, "全部", "0", new C3290m(yVar)));
                            for (XJCategoryMosaicsModel xJCategoryMosaicsModel : xJCategoryModel.getMosaics()) {
                                RadioGroup radioGroup12 = (RadioGroup) yVar.m7002e1(R.id.rg_shifouyouma);
                                C5964j.m2154d(radioGroup12, "rg_shifouyouma");
                                yVar.m7001f1(radioGroup12, xJCategoryMosaicsModel.getValue(), String.valueOf(xJCategoryMosaicsModel.getKeyid()), new C3291n(yVar));
                            }
                            RadioGroup radioGroup13 = (RadioGroup) yVar.m7002e1(R.id.rg_yuyan);
                            C5964j.m2154d(radioGroup13, "rg_yuyan");
                            ((RadioGroup) yVar.m7002e1(R.id.rg_yuyan)).check(yVar.m7001f1(radioGroup13, "全部语言", "0", new C3292o(yVar)));
                            for (XJLangVoiceModel xJLangVoiceModel : xJCategoryModel.getLangvoices()) {
                                RadioGroup radioGroup14 = (RadioGroup) yVar.m7002e1(R.id.rg_yuyan);
                                C5964j.m2154d(radioGroup14, "rg_yuyan");
                                yVar.m7001f1(radioGroup14, xJLangVoiceModel.getValue(), String.valueOf(xJLangVoiceModel.getKeyid()), new C3294q(yVar));
                            }
                            RadioGroup radioGroup15 = (RadioGroup) yVar.m7002e1(R.id.rg_paixu);
                            C5964j.m2154d(radioGroup15, "rg_paixu");
                            ((RadioGroup) yVar.m7002e1(R.id.rg_paixu)).check(yVar.m7001f1(radioGroup15, "综合排序", "0", new C3295r(yVar)));
                            for (XJCategoryOrderModel xJCategoryOrderModel : xJCategoryModel.getOrders()) {
                                RadioGroup radioGroup16 = (RadioGroup) yVar.m7002e1(R.id.rg_paixu);
                                C5964j.m2154d(radioGroup16, "rg_paixu");
                                yVar.m7001f1(radioGroup16, xJCategoryOrderModel.getValue(), String.valueOf(xJCategoryOrderModel.getKeyid()), new C3296s(yVar));
                            }
                            yVar.f13929k0 = true;
                        }
                        List<XJVideoModel> vodrows = xJCategoryModel.getVodrows();
                        ArrayList arrayList = new ArrayList();
                        for (Object obj2 : vodrows) {
                            if (!XJUtil.m3483C((XJVideoModel) obj2)) {
                                arrayList.add(obj2);
                            }
                        }
                        if (i2 == 1) {
                            XJCategoryListAdapter hVar2 = yVar.f13927i0;
                            if (hVar2 != null) {
                                hVar2.m8735r(arrayList);
                            } else {
                                C5964j.m2147k("categoryAdapter");
                                throw null;
                            }
                        } else {
                            XJCategoryListAdapter hVar3 = yVar.f13927i0;
                            if (hVar3 != null) {
                                hVar3.m8747b(arrayList);
                            } else {
                                C5964j.m2147k("categoryAdapter");
                                throw null;
                            }
                        }
                        yVar.f13928j0 = i2;
                        return;
                    }
                    C5964j.m2147k("categoryAdapter");
                    throw null;
                }
            }, new AbstractC5960c() { // from class: tencent.mn.e
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C3302y yVar = C3302y.this;
                    Throwable th = (Throwable) obj;
                    int i2 = C3302y.f13925w0;
                    C5964j.m2153e(yVar, "this$0");
                    ((SmartRefreshLayout) yVar.m7002e1(R.id.swipe_refresh_layout)).m11329q();
                    XJCategoryListAdapter hVar = yVar.f13927i0;
                    if (hVar != null) {
                        hVar.m8741i().m9963f();
                        XJCategoryListAdapter hVar2 = yVar.f13927i0;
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
    public final void m6999h1() {
        this.f13928j0 = 0;
        m7000g1();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f13926h0.clear();
    }
}

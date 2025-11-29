package com.hex.wanshiwu.v2.nidongde.xiangjiao.category;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.chad.library.adapter.base.listener.OnLoadMoreListener;
import com.chad.library.adapter.base.module.BaseLoadMoreModule;
import com.fanchen.imovie.entity.Video;
import com.hex.wanshiwu.v2.analytics.Report;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.config.RandomKeywords;
import com.hex.wanshiwu.v2.core.component.BaseNiDongDeFragment;
import com.hex.wanshiwu.v2.core.utils.SizeUtil;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.hex.wanshiwu.v2.nidongde.xiangjiao.api.XJApi;
import com.hex.wanshiwu.v2.nidongde.xiangjiao.api.XJResponse;
import com.hex.wanshiwu.v2.nidongde.xiangjiao.model.XJAreaModel;
import com.hex.wanshiwu.v2.nidongde.xiangjiao.model.XJCategoryDefinitionModel;
import com.hex.wanshiwu.v2.nidongde.xiangjiao.model.XJCategoryItemModel;
import com.hex.wanshiwu.v2.nidongde.xiangjiao.model.XJCategoryModel;
import com.hex.wanshiwu.v2.nidongde.xiangjiao.model.XJCategoryMosaicsModel;
import com.hex.wanshiwu.v2.nidongde.xiangjiao.model.XJCategoryOrderModel;
import com.hex.wanshiwu.v2.nidongde.xiangjiao.model.XJDurationModel;
import com.hex.wanshiwu.v2.nidongde.xiangjiao.model.XJLangVoiceModel;
import com.hex.wanshiwu.v2.nidongde.xiangjiao.model.XJVideoModel;
import com.hex.wanshiwu.v2.nidongde.xiangjiao.model.XJYearModel;
import com.hex.wanshiwu.v2.nidongde.xiangjiao.util.XJUtil;
import com.hex.wanshiwu.v2.util.PadUtil;
import com.hex.wanshiwu.v2.widget.GridSpacingItemDecoration;
import com.hjq.toast.ToastUtils;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnRefreshListener;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p013c.p059c.p060a.p072g.p077c.p125K.p126a.C1303b;
import us.ljj.vip01.C5413R;

/* compiled from: XJCategoryListFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiangjiao.category.XJCategoryListFragment */
/* loaded from: classes2.dex */
public final class XJCategoryListFragment extends BaseNiDongDeFragment {
    @NotNull

    /* renamed from: ea */
    public static final Companion f31725ea = new Companion(null);

    /* renamed from: fa */
    public XJCategoryListAdapter f31726fa;

    /* renamed from: ga */
    public int f31727ga;

    /* renamed from: ha */
    public boolean f31728ha;

    /* renamed from: ia */
    public final int f31729ia = (int) SizeUtil.m14510a(16);

    /* renamed from: ja */
    public final int f31730ja = (int) SizeUtil.m14510a(4);
    @NotNull

    /* renamed from: ka */
    public String f31731ka = "0";
    @NotNull

    /* renamed from: la */
    public String f31732la = "0";
    @NotNull

    /* renamed from: ma */
    public String f31733ma = "0";
    @NotNull

    /* renamed from: na */
    public String f31734na = "0";
    @NotNull

    /* renamed from: oa */
    public String f31735oa = "0";
    @NotNull

    /* renamed from: pa */
    public String f31736pa = "0";
    @NotNull

    /* renamed from: qa */
    public String f31737qa = "0";
    @NotNull

    /* renamed from: ra */
    public String f31738ra = "0";
    @NotNull

    /* renamed from: sa */
    public final Map<String, String> f31739sa = new LinkedHashMap();

    /* compiled from: XJCategoryListFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.xiangjiao.category.XJCategoryListFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final XJCategoryListFragment m10318a() {
            return new XJCategoryListFragment();
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.fragment_xj_category_list;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ka */
    public void mo8967Ka() {
        m10369Pa();
        m10368Qa();
        m10367Ra();
        m10335n(true);
    }

    /* renamed from: Na */
    public final String m10371Na() {
        return this.f31739sa.get(this.f31731ka);
    }

    /* renamed from: Oa */
    public final void m10370Oa() {
        View R = m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.swipe_refresh_layout))).m8531c();
    }

    /* renamed from: Pa */
    public final void m10369Pa() {
        this.f31726fa = new XJCategoryListAdapter(this, R.layout.xj_video_item);
        XJCategoryListAdapter xJCategoryListAdapter = this.f31726fa;
        if (xJCategoryListAdapter != null) {
            xJCategoryListAdapter.m31943r().m31815c(true);
            XJCategoryListAdapter xJCategoryListAdapter2 = this.f31726fa;
            if (xJCategoryListAdapter2 != null) {
                xJCategoryListAdapter2.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.K.a.g
                    @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo10726a() {
                        XJCategoryListFragment.m10360a(XJCategoryListFragment.this);
                    }
                });
                XJCategoryListAdapter xJCategoryListAdapter3 = this.f31726fa;
                if (xJCategoryListAdapter3 != null) {
                    xJCategoryListAdapter3.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.K.a.f
                        @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                        /* renamed from: a */
                        public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                            XJCategoryListFragment.m10358a(XJCategoryListFragment.this, baseQuickAdapter, view, i);
                        }
                    });
                } else {
                    Intrinsics.m3918f("categoryAdapter");
                    throw null;
                }
            } else {
                Intrinsics.m3918f("categoryAdapter");
                throw null;
            }
        } else {
            Intrinsics.m3918f("categoryAdapter");
            throw null;
        }
    }

    /* renamed from: Qa */
    public final void m10368Qa() {
        int i = PadUtil.m8918a(m38810Ea()) ? 3 : 2;
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.rv_content))).setLayoutManager(new GridLayoutManager(m38810Ea(), i));
        View R2 = m38794R();
        ((RecyclerView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.rv_content))).m37547a(new GridSpacingItemDecoration((int) SizeUtil.m14511a(10.0f), false, 0, 0, 8, null));
        View R3 = m38794R();
        RecyclerView recyclerView = (RecyclerView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.rv_content));
        XJCategoryListAdapter xJCategoryListAdapter = this.f31726fa;
        if (xJCategoryListAdapter != null) {
            recyclerView.setAdapter(xJCategoryListAdapter);
        } else {
            Intrinsics.m3918f("categoryAdapter");
            throw null;
        }
    }

    /* renamed from: Ra */
    public final void m10367Ra() {
        View R = m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.swipe_refresh_layout))).m8538a(new OnRefreshListener() { // from class: c.c.a.g.c.K.a.c
            @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
            /* renamed from: a */
            public final void mo8487a(RefreshLayout refreshLayout) {
                XJCategoryListFragment.m10357a(XJCategoryListFragment.this, refreshLayout);
            }
        });
    }

    /* renamed from: Sa */
    public final void m10366Sa() {
        XJApi a = XJApi.f31718a.m10375a();
        if (a != null) {
            final int i = this.f31727ga + 1;
            this.f29027ca.mo5602b(a.m10381a(m10348d(i)).m5687b(C1303b.f7300a).m5688b(Schedulers.m4529b()).m5703a(AndroidSchedulers.m5648a()).m5700a(new Consumer() { // from class: c.c.a.g.c.K.a.d
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    XJCategoryListFragment.m10359a(XJCategoryListFragment.this, i, (XJCategoryModel) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.K.a.a
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    XJCategoryListFragment.m10355a(XJCategoryListFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    /* renamed from: Ta */
    public final void m10365Ta() {
        this.f31727ga = 0;
        m10366Sa();
    }

    /* renamed from: i */
    public final void m10337i(String str) {
        this.f31734na = str;
        m10365Ta();
    }

    /* renamed from: j */
    public final void m10336j(String str) {
        this.f31737qa = str;
        m10365Ta();
    }

    /* renamed from: n */
    public final void m10335n(boolean z) {
        if (z) {
            View R = m38794R();
            ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.swipe_refresh_layout))).m8548a(1500, 300, 1.0f, true);
        }
        m10365Ta();
    }

    /* renamed from: a */
    public static final void m10360a(XJCategoryListFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m10366Sa();
    }

    /* renamed from: b */
    public final void m10351b(XJCategoryModel xJCategoryModel) {
        if (!this.f31728ha) {
            m10354a(xJCategoryModel);
            this.f31728ha = true;
        }
    }

    /* renamed from: c */
    public final void m10349c(String str) {
        this.f31731ka = str;
        m10365Ta();
    }

    /* renamed from: d */
    public final void m10346d(String str) {
        this.f31736pa = str;
        m10365Ta();
    }

    /* renamed from: e */
    public final void m10344e(String str) {
        this.f31732la = str;
        m10365Ta();
    }

    /* renamed from: f */
    public final void m10342f(String str) {
        this.f31735oa = str;
        m10365Ta();
    }

    /* renamed from: g */
    public final void m10340g(String str) {
        this.f31733ma = str;
        m10365Ta();
    }

    /* renamed from: h */
    public final void m10338h(String str) {
        this.f31738ra = str;
        m10365Ta();
    }

    /* renamed from: a */
    public static final void m10358a(XJCategoryListFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        XJVideoModel xJVideoModel = obj instanceof XJVideoModel ? (XJVideoModel) obj : null;
        if (xJVideoModel != null) {
            VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(XJUtil.m10223a(xJVideoModel), xJVideoModel.getTitle(), xJVideoModel.getCoverpic(), "", Platform.XiangJiaoV2.f31562va, xJVideoModel.getTags().isEmpty() ^ true ? xJVideoModel.getTags().get(0).getTagname() : RandomKeywords.m14654b()), false, new Report.VideoTrackingModel(Platform.XiangJiaoV2.f31561ua, xJVideoModel.getTitle(), xJVideoModel.getCoverpic(), XJUtil.m10223a(xJVideoModel), "", this$0.m10371Na()));
        }
    }

    /* renamed from: d */
    public final String m10348d(int i) {
        return ((Object) AppConst.XiangJiaoConfig.f28940a) + "/vod/listing-" + this.f31731ka + '-' + this.f31732la + '-' + this.f31733ma + '-' + this.f31734na + '-' + this.f31735oa + "-0-" + this.f31736pa + '-' + this.f31737qa + '-' + this.f31738ra + '-' + i;
    }

    /* renamed from: a */
    public static final void m10357a(XJCategoryListFragment this$0, RefreshLayout it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(it, "it");
        this$0.m10365Ta();
    }

    /* renamed from: a */
    public static final XJCategoryModel m10361a(XJResponse it) {
        Intrinsics.m3923c(it, "it");
        return (XJCategoryModel) it.getData();
    }

    /* renamed from: a */
    public static final void m10359a(XJCategoryListFragment this$0, int i, XJCategoryModel it) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m10370Oa();
        XJCategoryListAdapter xJCategoryListAdapter = this$0.f31726fa;
        if (xJCategoryListAdapter != null) {
            xJCategoryListAdapter.m31943r().m31810h();
            Intrinsics.m3926b(it, "it");
            this$0.m10364a(i, it);
            return;
        }
        Intrinsics.m3918f("categoryAdapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m10355a(XJCategoryListFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m10370Oa();
        XJCategoryListAdapter xJCategoryListAdapter = this$0.f31726fa;
        if (xJCategoryListAdapter != null) {
            xJCategoryListAdapter.m31943r().m31810h();
            XJCategoryListAdapter xJCategoryListAdapter2 = this$0.f31726fa;
            if (xJCategoryListAdapter2 != null) {
                BaseLoadMoreModule.m31824a(xJCategoryListAdapter2.m31943r(), false, 1, null);
                ToastUtils.m8718a((CharSequence) "无更多更数据");
                return;
            }
            Intrinsics.m3918f("categoryAdapter");
            throw null;
        }
        Intrinsics.m3918f("categoryAdapter");
        throw null;
    }

    /* renamed from: a */
    public final void m10364a(int i, XJCategoryModel xJCategoryModel) {
        m10351b(xJCategoryModel);
        m10363a(i, xJCategoryModel.getVodrows());
    }

    /* renamed from: a */
    public final void m10354a(XJCategoryModel xJCategoryModel) {
        this.f31739sa.clear();
        this.f31739sa.put("0", "全部分类");
        View R = m38794R();
        View rg_leixing = R == null ? null : R.findViewById(C5413R.C5417id.rg_leixing);
        Intrinsics.m3926b(rg_leixing, "rg_leixing");
        int a = m10362a((RadioGroup) rg_leixing, "全部分类", "0", new XJCategoryListFragment$initCategory$1(this));
        View R2 = m38794R();
        ((RadioGroup) (R2 == null ? null : R2.findViewById(C5413R.C5417id.rg_leixing))).check(a);
        for (XJCategoryItemModel xJCategoryItemModel : xJCategoryModel.getCategories()) {
            View R3 = m38794R();
            View rg_leixing2 = R3 == null ? null : R3.findViewById(C5413R.C5417id.rg_leixing);
            Intrinsics.m3926b(rg_leixing2, "rg_leixing");
            m10362a((RadioGroup) rg_leixing2, xJCategoryItemModel.getCatename(), xJCategoryItemModel.getCateid(), new XJCategoryListFragment$initCategory$3$1(this));
            this.f31739sa.put(xJCategoryItemModel.getCateid(), xJCategoryItemModel.getCatename());
        }
        View R4 = m38794R();
        View rg_diqu = R4 == null ? null : R4.findViewById(C5413R.C5417id.rg_diqu);
        Intrinsics.m3926b(rg_diqu, "rg_diqu");
        int a2 = m10362a((RadioGroup) rg_diqu, "全部地区", "0", new XJCategoryListFragment$initCategory$4(this));
        View R5 = m38794R();
        ((RadioGroup) (R5 == null ? null : R5.findViewById(C5413R.C5417id.rg_diqu))).check(a2);
        for (XJAreaModel xJAreaModel : xJCategoryModel.getAreas()) {
            View R6 = m38794R();
            View rg_diqu2 = R6 == null ? null : R6.findViewById(C5413R.C5417id.rg_diqu);
            Intrinsics.m3926b(rg_diqu2, "rg_diqu");
            m10362a((RadioGroup) rg_diqu2, xJAreaModel.getAreaname(), xJAreaModel.getAreaid(), new XJCategoryListFragment$initCategory$6$1(this));
        }
        View R7 = m38794R();
        View rg_nianfen = R7 == null ? null : R7.findViewById(C5413R.C5417id.rg_nianfen);
        Intrinsics.m3926b(rg_nianfen, "rg_nianfen");
        int a3 = m10362a((RadioGroup) rg_nianfen, "全部年份", "0", new XJCategoryListFragment$initCategory$7(this));
        View R8 = m38794R();
        ((RadioGroup) (R8 == null ? null : R8.findViewById(C5413R.C5417id.rg_nianfen))).check(a3);
        for (XJYearModel xJYearModel : xJCategoryModel.getYears()) {
            View R9 = m38794R();
            View rg_nianfen2 = R9 == null ? null : R9.findViewById(C5413R.C5417id.rg_nianfen);
            Intrinsics.m3926b(rg_nianfen2, "rg_nianfen");
            m10362a((RadioGroup) rg_nianfen2, xJYearModel.getYearname(), xJYearModel.getYearid(), new XJCategoryListFragment$initCategory$9$1(this));
        }
        View R10 = m38794R();
        View rg_qingxidu = R10 == null ? null : R10.findViewById(C5413R.C5417id.rg_qingxidu);
        Intrinsics.m3926b(rg_qingxidu, "rg_qingxidu");
        int a4 = m10362a((RadioGroup) rg_qingxidu, "全部清晰度", "0", new XJCategoryListFragment$initCategory$10(this));
        View R11 = m38794R();
        ((RadioGroup) (R11 == null ? null : R11.findViewById(C5413R.C5417id.rg_qingxidu))).check(a4);
        for (XJCategoryDefinitionModel xJCategoryDefinitionModel : xJCategoryModel.getDefinitions()) {
            View R12 = m38794R();
            View rg_qingxidu2 = R12 == null ? null : R12.findViewById(C5413R.C5417id.rg_qingxidu);
            Intrinsics.m3926b(rg_qingxidu2, "rg_qingxidu");
            m10362a((RadioGroup) rg_qingxidu2, xJCategoryDefinitionModel.getValue(), String.valueOf(xJCategoryDefinitionModel.getKeyid()), new XJCategoryListFragment$initCategory$12$1(this));
        }
        View R13 = m38794R();
        View rg_guige = R13 == null ? null : R13.findViewById(C5413R.C5417id.rg_guige);
        Intrinsics.m3926b(rg_guige, "rg_guige");
        int a5 = m10362a((RadioGroup) rg_guige, "全部规格", "0", new XJCategoryListFragment$initCategory$13(this));
        View R14 = m38794R();
        ((RadioGroup) (R14 == null ? null : R14.findViewById(C5413R.C5417id.rg_guige))).check(a5);
        for (XJDurationModel xJDurationModel : xJCategoryModel.getDurations()) {
            View R15 = m38794R();
            View rg_guige2 = R15 == null ? null : R15.findViewById(C5413R.C5417id.rg_guige);
            Intrinsics.m3926b(rg_guige2, "rg_guige");
            m10362a((RadioGroup) rg_guige2, xJDurationModel.getValue(), xJDurationModel.getKeyid(), new XJCategoryListFragment$initCategory$15$1(this));
        }
        View R16 = m38794R();
        View rg_shifouyouma = R16 == null ? null : R16.findViewById(C5413R.C5417id.rg_shifouyouma);
        Intrinsics.m3926b(rg_shifouyouma, "rg_shifouyouma");
        int a6 = m10362a((RadioGroup) rg_shifouyouma, "全部", "0", new XJCategoryListFragment$initCategory$16(this));
        View R17 = m38794R();
        ((RadioGroup) (R17 == null ? null : R17.findViewById(C5413R.C5417id.rg_shifouyouma))).check(a6);
        for (XJCategoryMosaicsModel xJCategoryMosaicsModel : xJCategoryModel.getMosaics()) {
            View R18 = m38794R();
            View rg_shifouyouma2 = R18 == null ? null : R18.findViewById(C5413R.C5417id.rg_shifouyouma);
            Intrinsics.m3926b(rg_shifouyouma2, "rg_shifouyouma");
            m10362a((RadioGroup) rg_shifouyouma2, xJCategoryMosaicsModel.getValue(), String.valueOf(xJCategoryMosaicsModel.getKeyid()), new XJCategoryListFragment$initCategory$18$1(this));
        }
        View R19 = m38794R();
        View rg_yuyan = R19 == null ? null : R19.findViewById(C5413R.C5417id.rg_yuyan);
        Intrinsics.m3926b(rg_yuyan, "rg_yuyan");
        int a7 = m10362a((RadioGroup) rg_yuyan, "全部语言", "0", new XJCategoryListFragment$initCategory$19(this));
        View R20 = m38794R();
        ((RadioGroup) (R20 == null ? null : R20.findViewById(C5413R.C5417id.rg_yuyan))).check(a7);
        for (XJLangVoiceModel xJLangVoiceModel : xJCategoryModel.getLangvoices()) {
            View R21 = m38794R();
            View rg_yuyan2 = R21 == null ? null : R21.findViewById(C5413R.C5417id.rg_yuyan);
            Intrinsics.m3926b(rg_yuyan2, "rg_yuyan");
            m10362a((RadioGroup) rg_yuyan2, xJLangVoiceModel.getValue(), String.valueOf(xJLangVoiceModel.getKeyid()), new XJCategoryListFragment$initCategory$21$1(this));
        }
        View R22 = m38794R();
        View rg_paixu = R22 == null ? null : R22.findViewById(C5413R.C5417id.rg_paixu);
        Intrinsics.m3926b(rg_paixu, "rg_paixu");
        int a8 = m10362a((RadioGroup) rg_paixu, "综合排序", "0", new XJCategoryListFragment$initCategory$22(this));
        View R23 = m38794R();
        ((RadioGroup) (R23 == null ? null : R23.findViewById(C5413R.C5417id.rg_paixu))).check(a8);
        for (XJCategoryOrderModel xJCategoryOrderModel : xJCategoryModel.getOrders()) {
            View R24 = m38794R();
            View rg_paixu2 = R24 == null ? null : R24.findViewById(C5413R.C5417id.rg_paixu);
            Intrinsics.m3926b(rg_paixu2, "rg_paixu");
            m10362a((RadioGroup) rg_paixu2, xJCategoryOrderModel.getValue(), String.valueOf(xJCategoryOrderModel.getKeyid()), new XJCategoryListFragment$initCategory$24$1(this));
        }
    }

    /* renamed from: a */
    public final int m10362a(RadioGroup radioGroup, String str, final String str2, final Function1<? super String, Unit> function1) {
        RadioButton radioButton = new RadioButton(m38810Ea());
        radioButton.setBackgroundResource(R.drawable.xj_category_selector);
        radioButton.setButtonDrawable((Drawable) null);
        radioButton.setId(View.generateViewId());
        radioButton.setText(str);
        radioButton.setTextSize(14.0f);
        radioButton.setTextColor(m38807G().getColor(R.color.white));
        radioButton.setLayoutParams(new RadioGroup.LayoutParams(-2, -2));
        int i = this.f31729ia;
        int i2 = this.f31730ja;
        radioButton.setPadding(i, i2, i, i2);
        radioButton.setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.K.a.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                XJCategoryListFragment.m10353a(Function1.this, str2, view);
            }
        });
        radioGroup.addView(radioButton);
        return radioButton.getId();
    }

    /* renamed from: a */
    public static final void m10353a(Function1 onRBClick, String actionId, View view) {
        Intrinsics.m3923c(onRBClick, "$onRBClick");
        Intrinsics.m3923c(actionId, "$actionId");
        onRBClick.mo238a(actionId);
    }

    /* renamed from: a */
    public final void m10363a(int i, List<XJVideoModel> list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (true ^ XJUtil.m10219c((XJVideoModel) obj)) {
                arrayList.add(obj);
            }
        }
        if (i == 1) {
            XJCategoryListAdapter xJCategoryListAdapter = this.f31726fa;
            if (xJCategoryListAdapter != null) {
                xJCategoryListAdapter.m31976b(arrayList);
            } else {
                Intrinsics.m3918f("categoryAdapter");
                throw null;
            }
        } else {
            XJCategoryListAdapter xJCategoryListAdapter2 = this.f31726fa;
            if (xJCategoryListAdapter2 != null) {
                xJCategoryListAdapter2.m31986a((Collection) arrayList);
            } else {
                Intrinsics.m3918f("categoryAdapter");
                throw null;
            }
        }
        this.f31727ga = i;
    }
}

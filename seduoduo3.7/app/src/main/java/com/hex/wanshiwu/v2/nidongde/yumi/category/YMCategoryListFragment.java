package com.hex.wanshiwu.v2.nidongde.yumi.category;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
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
import com.hex.wanshiwu.v2.nidongde.xiangjiao.api.XJResponse;
import com.hex.wanshiwu.v2.nidongde.xiangjiao.model.XJAreaModel;
import com.hex.wanshiwu.v2.nidongde.xiangjiao.model.XJCategoryItemModel;
import com.hex.wanshiwu.v2.nidongde.xiangjiao.model.XJCategoryModel;
import com.hex.wanshiwu.v2.nidongde.xiangjiao.model.XJCategoryMosaicsModel;
import com.hex.wanshiwu.v2.nidongde.xiangjiao.model.XJCategoryOrderModel;
import com.hex.wanshiwu.v2.nidongde.xiangjiao.model.XJDurationModel;
import com.hex.wanshiwu.v2.nidongde.xiangjiao.model.XJLangVoiceModel;
import com.hex.wanshiwu.v2.nidongde.xiangjiao.model.XJVideoModel;
import com.hex.wanshiwu.v2.nidongde.yumi.api.YuMiApi;
import com.hex.wanshiwu.v2.nidongde.yumi.search.YMSearchActivity;
import com.hex.wanshiwu.v2.nidongde.yumi.util.YuMiHandler;
import com.hex.wanshiwu.v2.widget.GridSpacingItemDecoration;
import com.hjq.toast.ToastUtils;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnRefreshListener;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p013c.p059c.p060a.p072g.p077c.p169S.p170a.C1586g;
import us.ljj.vip01.C5413R;

/* compiled from: YMCategoryListFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.yumi.category.YMCategoryListFragment */
/* loaded from: classes2.dex */
public final class YMCategoryListFragment extends BaseNiDongDeFragment {
    @NotNull

    /* renamed from: ea */
    public static final Companion f32119ea = new Companion(null);

    /* renamed from: fa */
    public YuMiCategoryVideosAdapter f32120fa;

    /* renamed from: ga */
    public int f32121ga;

    /* renamed from: ha */
    public boolean f32122ha;

    /* renamed from: ia */
    public final int f32123ia = (int) SizeUtil.m14510a(16);

    /* renamed from: ja */
    public final int f32124ja = (int) SizeUtil.m14510a(4);
    @NotNull

    /* renamed from: ka */
    public String f32125ka = "0";
    @NotNull

    /* renamed from: la */
    public String f32126la = "0";
    @NotNull

    /* renamed from: ma */
    public String f32127ma = "0";
    @NotNull

    /* renamed from: na */
    public String f32128na = "0";
    @NotNull

    /* renamed from: oa */
    public String f32129oa = "0";
    @NotNull

    /* renamed from: pa */
    public String f32130pa = "0";
    @NotNull

    /* renamed from: qa */
    public String f32131qa = "0";
    @NotNull

    /* renamed from: ra */
    public String f32132ra = "0";
    @NotNull

    /* renamed from: sa */
    public final Map<String, String> f32133sa = new LinkedHashMap();

    /* compiled from: YMCategoryListFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.yumi.category.YMCategoryListFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final YMCategoryListFragment m9367a() {
            return new YMCategoryListFragment();
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.fragment_ym_category_list;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ka */
    public void mo8967Ka() {
        m9410Sa();
        m9413Pa();
        m9412Qa();
        m9411Ra();
        m9380n(true);
    }

    /* renamed from: Na */
    public final String m9415Na() {
        return this.f32133sa.get(this.f32125ka);
    }

    /* renamed from: Oa */
    public final void m9414Oa() {
        View R = m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.swipe_refresh_layout))).m8531c();
    }

    /* renamed from: Pa */
    public final void m9413Pa() {
        this.f32120fa = new YuMiCategoryVideosAdapter(this, R.layout.ym_video_item);
        YuMiCategoryVideosAdapter yuMiCategoryVideosAdapter = this.f32120fa;
        if (yuMiCategoryVideosAdapter != null) {
            yuMiCategoryVideosAdapter.m31943r().m31815c(true);
            YuMiCategoryVideosAdapter yuMiCategoryVideosAdapter2 = this.f32120fa;
            if (yuMiCategoryVideosAdapter2 != null) {
                yuMiCategoryVideosAdapter2.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.S.a.f
                    @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo10726a() {
                        YMCategoryListFragment.m9402a(YMCategoryListFragment.this);
                    }
                });
                YuMiCategoryVideosAdapter yuMiCategoryVideosAdapter3 = this.f32120fa;
                if (yuMiCategoryVideosAdapter3 != null) {
                    yuMiCategoryVideosAdapter3.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.S.a.e
                        @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                        /* renamed from: a */
                        public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                            YMCategoryListFragment.m9399a(YMCategoryListFragment.this, baseQuickAdapter, view, i);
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
    public final void m9412Qa() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.rv_content))).setLayoutManager(new GridLayoutManager(m38810Ea(), 2));
        View R2 = m38794R();
        ((RecyclerView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.rv_content))).m37547a(new GridSpacingItemDecoration((int) SizeUtil.m14511a(10.0f), false, 0, 0, 8, null));
        View R3 = m38794R();
        RecyclerView recyclerView = (RecyclerView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.rv_content));
        YuMiCategoryVideosAdapter yuMiCategoryVideosAdapter = this.f32120fa;
        if (yuMiCategoryVideosAdapter != null) {
            recyclerView.setAdapter(yuMiCategoryVideosAdapter);
        } else {
            Intrinsics.m3918f("categoryAdapter");
            throw null;
        }
    }

    /* renamed from: Ra */
    public final void m9411Ra() {
        View R = m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.swipe_refresh_layout))).m8538a(new OnRefreshListener() { // from class: c.c.a.g.c.S.a.b
            @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
            /* renamed from: a */
            public final void mo8487a(RefreshLayout refreshLayout) {
                YMCategoryListFragment.m9398a(YMCategoryListFragment.this, refreshLayout);
            }
        });
    }

    /* renamed from: Sa */
    public final void m9410Sa() {
        View R = m38794R();
        View view = null;
        ((FrameLayout) (R == null ? null : R.findViewById(C5413R.C5417id.tool_bar_container))).setBackgroundColor(m38807G().getColor(R.color.xj_bg));
        View R2 = m38794R();
        ((TextView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.nav_title))).setText("影片分类");
        View R3 = m38794R();
        ((ImageView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.nav_back))).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.S.a.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                YMCategoryListFragment.m9400a(YMCategoryListFragment.this, view2);
            }
        });
        View R4 = m38794R();
        if (R4 != null) {
            view = R4.findViewById(C5413R.C5417id.nav_search);
        }
        ImageView imageView = (ImageView) view;
        imageView.setVisibility(0);
        imageView.setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.S.a.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                YMCategoryListFragment.m9393b(YMCategoryListFragment.this, view2);
            }
        });
    }

    /* renamed from: Ta */
    public final void m9409Ta() {
        YuMiApi a = YuMiApi.f32113a.m9418a();
        if (a != null) {
            final int i = this.f32121ga + 1;
            this.f29027ca.mo5602b(a.m9422a(m9389d(i)).m5687b(C1586g.f7613a).m5688b(Schedulers.m4529b()).m5703a(AndroidSchedulers.m5648a()).m5700a(new Consumer() { // from class: c.c.a.g.c.S.a.c
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    YMCategoryListFragment.m9401a(YMCategoryListFragment.this, i, (XJCategoryModel) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.S.a.d
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    YMCategoryListFragment.m9396a(YMCategoryListFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    /* renamed from: Ua */
    public final void m9408Ua() {
        this.f32121ga = 0;
        m9409Ta();
    }

    /* renamed from: g */
    public final void m9382g(String str) {
        this.f32132ra = str;
        m9408Ua();
    }

    /* renamed from: h */
    public final void m9381h(String str) {
        this.f32131qa = str;
        m9408Ua();
    }

    /* renamed from: n */
    public final void m9380n(boolean z) {
        if (z) {
            View R = m38794R();
            ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.swipe_refresh_layout))).m8548a(1500, 300, 1.0f, true);
        }
        m9408Ua();
    }

    /* renamed from: a */
    public static final void m9400a(YMCategoryListFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m38814Ca().finish();
    }

    /* renamed from: b */
    public static final void m9393b(YMCategoryListFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        YMSearchActivity.Companion companion = YMSearchActivity.Companion;
        FragmentActivity Ca = this$0.m38814Ca();
        Intrinsics.m3926b(Ca, "requireActivity()");
        this$0.m38757b(companion.m9365a(Ca));
    }

    /* renamed from: c */
    public final void m9390c(String str) {
        this.f32125ka = str;
        m9408Ua();
    }

    /* renamed from: d */
    public final void m9387d(String str) {
        this.f32130pa = str;
        m9408Ua();
    }

    /* renamed from: e */
    public final void m9385e(String str) {
        this.f32126la = str;
        m9408Ua();
    }

    /* renamed from: f */
    public final void m9383f(String str) {
        this.f32129oa = str;
        m9408Ua();
    }

    /* renamed from: a */
    public static final void m9402a(YMCategoryListFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m9409Ta();
    }

    /* renamed from: b */
    public final void m9394b(XJCategoryModel xJCategoryModel) {
        if (!this.f32122ha) {
            m9403a(xJCategoryModel);
            this.f32122ha = true;
        }
    }

    /* renamed from: a */
    public static final void m9399a(YMCategoryListFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        XJVideoModel xJVideoModel = obj instanceof XJVideoModel ? (XJVideoModel) obj : null;
        if (xJVideoModel != null) {
            VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(YuMiHandler.f32141a.m9331a(xJVideoModel), xJVideoModel.getTitle(), xJVideoModel.getCoverpic(), "", Platform.YU_MI_SHI_PIN.f31562va, xJVideoModel.getTags().isEmpty() ^ true ? xJVideoModel.getTags().get(0).getTagname() : RandomKeywords.m14654b()), false, new Report.VideoTrackingModel(Platform.YU_MI_SHI_PIN.f31561ua, xJVideoModel.getTitle(), xJVideoModel.getCoverpic(), YuMiHandler.f32141a.m9331a(xJVideoModel), "", this$0.m9415Na()));
        }
    }

    /* renamed from: d */
    public final String m9389d(int i) {
        return ((Object) AppConst.YuMiConfig.f28997a) + "/vod/listing-" + this.f32125ka + '-' + this.f32126la + '-' + this.f32127ma + '-' + this.f32128na + '-' + this.f32129oa + "-0-" + this.f32130pa + '-' + this.f32131qa + '-' + this.f32132ra + '-' + i + "?serial=40b90322&s_device_id=c9f7717eee8c7869";
    }

    /* renamed from: a */
    public static final void m9398a(YMCategoryListFragment this$0, RefreshLayout it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(it, "it");
        this$0.m9408Ua();
    }

    /* renamed from: a */
    public static final XJCategoryModel m9404a(XJResponse it) {
        Intrinsics.m3923c(it, "it");
        return (XJCategoryModel) it.getData();
    }

    /* renamed from: a */
    public static final void m9401a(YMCategoryListFragment this$0, int i, XJCategoryModel it) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m9414Oa();
        YuMiCategoryVideosAdapter yuMiCategoryVideosAdapter = this$0.f32120fa;
        if (yuMiCategoryVideosAdapter != null) {
            yuMiCategoryVideosAdapter.m31943r().m31810h();
            Intrinsics.m3926b(it, "it");
            this$0.m9407a(i, it);
            return;
        }
        Intrinsics.m3918f("categoryAdapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m9396a(YMCategoryListFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m9414Oa();
        YuMiCategoryVideosAdapter yuMiCategoryVideosAdapter = this$0.f32120fa;
        if (yuMiCategoryVideosAdapter != null) {
            yuMiCategoryVideosAdapter.m31943r().m31810h();
            YuMiCategoryVideosAdapter yuMiCategoryVideosAdapter2 = this$0.f32120fa;
            if (yuMiCategoryVideosAdapter2 != null) {
                BaseLoadMoreModule.m31824a(yuMiCategoryVideosAdapter2.m31943r(), false, 1, null);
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
    public final void m9407a(int i, XJCategoryModel xJCategoryModel) {
        m9394b(xJCategoryModel);
        m9406a(i, xJCategoryModel.getVodrows());
    }

    /* renamed from: a */
    public final void m9406a(int i, List<XJVideoModel> list) {
        if (i == 1) {
            YuMiCategoryVideosAdapter yuMiCategoryVideosAdapter = this.f32120fa;
            if (yuMiCategoryVideosAdapter != null) {
                yuMiCategoryVideosAdapter.m31976b(list);
            } else {
                Intrinsics.m3918f("categoryAdapter");
                throw null;
            }
        } else {
            YuMiCategoryVideosAdapter yuMiCategoryVideosAdapter2 = this.f32120fa;
            if (yuMiCategoryVideosAdapter2 != null) {
                yuMiCategoryVideosAdapter2.m31986a((Collection) list);
            } else {
                Intrinsics.m3918f("categoryAdapter");
                throw null;
            }
        }
        this.f32121ga = i;
    }

    /* renamed from: a */
    public final void m9403a(XJCategoryModel xJCategoryModel) {
        this.f32133sa.clear();
        this.f32133sa.put("0", "全部分类");
        View R = m38794R();
        View rg_leixing = R == null ? null : R.findViewById(C5413R.C5417id.rg_leixing);
        Intrinsics.m3926b(rg_leixing, "rg_leixing");
        int a = m9405a((RadioGroup) rg_leixing, "全部分类", "0", new YMCategoryListFragment$initCategory$1(this));
        View R2 = m38794R();
        ((RadioGroup) (R2 == null ? null : R2.findViewById(C5413R.C5417id.rg_leixing))).check(a);
        for (XJCategoryItemModel xJCategoryItemModel : xJCategoryModel.getCategories()) {
            View R3 = m38794R();
            View rg_leixing2 = R3 == null ? null : R3.findViewById(C5413R.C5417id.rg_leixing);
            Intrinsics.m3926b(rg_leixing2, "rg_leixing");
            m9405a((RadioGroup) rg_leixing2, xJCategoryItemModel.getCatename(), xJCategoryItemModel.getCateid(), new YMCategoryListFragment$initCategory$3$1(this));
            this.f32133sa.put(xJCategoryItemModel.getCateid(), xJCategoryItemModel.getCatename());
        }
        View R4 = m38794R();
        View rg_diqu = R4 == null ? null : R4.findViewById(C5413R.C5417id.rg_diqu);
        Intrinsics.m3926b(rg_diqu, "rg_diqu");
        int a2 = m9405a((RadioGroup) rg_diqu, "全部地区", "0", new YMCategoryListFragment$initCategory$4(this));
        View R5 = m38794R();
        ((RadioGroup) (R5 == null ? null : R5.findViewById(C5413R.C5417id.rg_diqu))).check(a2);
        for (XJAreaModel xJAreaModel : xJCategoryModel.getAreas()) {
            View R6 = m38794R();
            View rg_diqu2 = R6 == null ? null : R6.findViewById(C5413R.C5417id.rg_diqu);
            Intrinsics.m3926b(rg_diqu2, "rg_diqu");
            m9405a((RadioGroup) rg_diqu2, xJAreaModel.getAreaname(), xJAreaModel.getAreaid(), new YMCategoryListFragment$initCategory$6$1(this));
        }
        View R7 = m38794R();
        View rg_guige = R7 == null ? null : R7.findViewById(C5413R.C5417id.rg_guige);
        Intrinsics.m3926b(rg_guige, "rg_guige");
        int a3 = m9405a((RadioGroup) rg_guige, "全部规格", "0", new YMCategoryListFragment$initCategory$7(this));
        View R8 = m38794R();
        ((RadioGroup) (R8 == null ? null : R8.findViewById(C5413R.C5417id.rg_guige))).check(a3);
        for (XJDurationModel xJDurationModel : xJCategoryModel.getDurations()) {
            View R9 = m38794R();
            View rg_guige2 = R9 == null ? null : R9.findViewById(C5413R.C5417id.rg_guige);
            Intrinsics.m3926b(rg_guige2, "rg_guige");
            m9405a((RadioGroup) rg_guige2, xJDurationModel.getValue(), xJDurationModel.getKeyid(), new YMCategoryListFragment$initCategory$9$1(this));
        }
        View R10 = m38794R();
        View rg_shifouyouma = R10 == null ? null : R10.findViewById(C5413R.C5417id.rg_shifouyouma);
        Intrinsics.m3926b(rg_shifouyouma, "rg_shifouyouma");
        int a4 = m9405a((RadioGroup) rg_shifouyouma, "全部", "0", new YMCategoryListFragment$initCategory$10(this));
        View R11 = m38794R();
        ((RadioGroup) (R11 == null ? null : R11.findViewById(C5413R.C5417id.rg_shifouyouma))).check(a4);
        for (XJCategoryMosaicsModel xJCategoryMosaicsModel : xJCategoryModel.getMosaics()) {
            View R12 = m38794R();
            View rg_shifouyouma2 = R12 == null ? null : R12.findViewById(C5413R.C5417id.rg_shifouyouma);
            Intrinsics.m3926b(rg_shifouyouma2, "rg_shifouyouma");
            m9405a((RadioGroup) rg_shifouyouma2, xJCategoryMosaicsModel.getValue(), String.valueOf(xJCategoryMosaicsModel.getKeyid()), new YMCategoryListFragment$initCategory$12$1(this));
        }
        View R13 = m38794R();
        View rg_yuyan = R13 == null ? null : R13.findViewById(C5413R.C5417id.rg_yuyan);
        Intrinsics.m3926b(rg_yuyan, "rg_yuyan");
        int a5 = m9405a((RadioGroup) rg_yuyan, "全部语言", "0", new YMCategoryListFragment$initCategory$13(this));
        View R14 = m38794R();
        ((RadioGroup) (R14 == null ? null : R14.findViewById(C5413R.C5417id.rg_yuyan))).check(a5);
        for (XJLangVoiceModel xJLangVoiceModel : xJCategoryModel.getLangvoices()) {
            View R15 = m38794R();
            View rg_yuyan2 = R15 == null ? null : R15.findViewById(C5413R.C5417id.rg_yuyan);
            Intrinsics.m3926b(rg_yuyan2, "rg_yuyan");
            m9405a((RadioGroup) rg_yuyan2, xJLangVoiceModel.getValue(), String.valueOf(xJLangVoiceModel.getKeyid()), new YMCategoryListFragment$initCategory$15$1(this));
        }
        View R16 = m38794R();
        View rg_paixu = R16 == null ? null : R16.findViewById(C5413R.C5417id.rg_paixu);
        Intrinsics.m3926b(rg_paixu, "rg_paixu");
        int a6 = m9405a((RadioGroup) rg_paixu, "综合排序", "0", new YMCategoryListFragment$initCategory$16(this));
        View R17 = m38794R();
        ((RadioGroup) (R17 == null ? null : R17.findViewById(C5413R.C5417id.rg_paixu))).check(a6);
        for (XJCategoryOrderModel xJCategoryOrderModel : xJCategoryModel.getOrders()) {
            View R18 = m38794R();
            View rg_paixu2 = R18 == null ? null : R18.findViewById(C5413R.C5417id.rg_paixu);
            Intrinsics.m3926b(rg_paixu2, "rg_paixu");
            m9405a((RadioGroup) rg_paixu2, xJCategoryOrderModel.getValue(), String.valueOf(xJCategoryOrderModel.getKeyid()), new YMCategoryListFragment$initCategory$18$1(this));
        }
    }

    /* renamed from: a */
    public final int m9405a(RadioGroup radioGroup, String str, final String str2, final Function1<? super String, Unit> function1) {
        RadioButton radioButton = new RadioButton(m38810Ea());
        radioButton.setBackgroundResource(R.drawable.xj_category_selector);
        radioButton.setButtonDrawable((Drawable) null);
        radioButton.setId(View.generateViewId());
        radioButton.setText(str);
        radioButton.setTextSize(14.0f);
        radioButton.setTextColor(m38807G().getColor(R.color.white));
        radioButton.setLayoutParams(new RadioGroup.LayoutParams(-2, -2));
        int i = this.f32123ia;
        int i2 = this.f32124ja;
        radioButton.setPadding(i, i2, i, i2);
        radioButton.setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.S.a.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                YMCategoryListFragment.m9395a(Function1.this, str2, view);
            }
        });
        radioGroup.addView(radioButton);
        return radioButton.getId();
    }

    /* renamed from: a */
    public static final void m9395a(Function1 onRBClick, String actionId, View view) {
        Intrinsics.m3923c(onRBClick, "$onRBClick");
        Intrinsics.m3923c(actionId, "$actionId");
        onRBClick.mo238a(actionId);
    }
}

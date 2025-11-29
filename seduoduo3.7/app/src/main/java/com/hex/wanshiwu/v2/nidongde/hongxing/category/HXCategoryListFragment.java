package com.hex.wanshiwu.v2.nidongde.hongxing.category;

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
import com.hex.wanshiwu.v2.config.RandomKeywords;
import com.hex.wanshiwu.v2.core.component.BaseNiDongDeFragment;
import com.hex.wanshiwu.v2.core.utils.SizeUtil;
import com.hex.wanshiwu.v2.nidongde.hongxing.api.HXApi;
import com.hex.wanshiwu.v2.nidongde.hongxing.api.model.HXCategory;
import com.hex.wanshiwu.v2.nidongde.hongxing.api.model.HXCategoryListRequest;
import com.hex.wanshiwu.v2.nidongde.hongxing.api.model.HXCategoryResponse;
import com.hex.wanshiwu.v2.nidongde.hongxing.api.model.HXResponse;
import com.hex.wanshiwu.v2.nidongde.hongxing.api.model.HXVideo;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.hex.wanshiwu.v2.util.PadUtil;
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
import kotlin.collections._Collections;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p013c.p059c.p060a.p072g.p077c.p220j.p221a.C1889g;
import p013c.p059c.p060a.p072g.p077c.p220j.p221a.C1891i;
import us.ljj.vip01.C5413R;

/* compiled from: HXCategoryListFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.hongxing.category.HXCategoryListFragment */
/* loaded from: classes2.dex */
public final class HXCategoryListFragment extends BaseNiDongDeFragment {
    @NotNull

    /* renamed from: ea */
    public static final Companion f29924ea = new Companion(null);

    /* renamed from: fa */
    public HXCategoryListAdapter f29925fa;

    /* renamed from: ga */
    public int f29926ga;

    /* renamed from: ha */
    public boolean f29927ha;

    /* renamed from: ia */
    public final int f29928ia = (int) SizeUtil.m14510a(16);

    /* renamed from: ja */
    public final int f29929ja = (int) SizeUtil.m14510a(4);
    @NotNull

    /* renamed from: ka */
    public String f29930ka = "0";
    @NotNull

    /* renamed from: la */
    public String f29931la = "0";
    @NotNull

    /* renamed from: ma */
    public String f29932ma = "0";
    @NotNull

    /* renamed from: na */
    public String f29933na = "0";
    @NotNull

    /* renamed from: oa */
    public String f29934oa = "0";
    @NotNull

    /* renamed from: pa */
    public String f29935pa = "0";
    @NotNull

    /* renamed from: qa */
    public String f29936qa = "1";
    @NotNull

    /* renamed from: ra */
    public String f29937ra = "2";
    @NotNull

    /* renamed from: sa */
    public String f29938sa = "3";
    @NotNull

    /* renamed from: ta */
    public String f29939ta = "4";
    @NotNull

    /* renamed from: ua */
    public String f29940ua = "5";
    @NotNull

    /* renamed from: va */
    public String f29941va = "2000";
    @NotNull

    /* renamed from: wa */
    public Map<Integer, String> f29942wa = new LinkedHashMap();

    /* compiled from: HXCategoryListFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.hongxing.category.HXCategoryListFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final HXCategoryListFragment m13383a() {
            return new HXCategoryListFragment();
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.fragment_hx_category_list;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ka */
    public void mo8967Ka() {
        m13426Ra();
        m13425Sa();
        m13424Ta();
        m13396n(true);
    }

    /* renamed from: Na */
    public final String m13430Na() {
        if (Intrinsics.m3933a((Object) this.f29930ka, (Object) this.f29936qa) && Intrinsics.m3933a((Object) this.f29931la, (Object) this.f29937ra) && Intrinsics.m3933a((Object) this.f29932ma, (Object) this.f29938sa) && Intrinsics.m3933a((Object) this.f29933na, (Object) this.f29939ta) && Intrinsics.m3933a((Object) this.f29934oa, (Object) this.f29940ua) && Intrinsics.m3933a((Object) this.f29935pa, (Object) this.f29941va)) {
            return "";
        }
        return this.f29930ka + '-' + this.f29931la + '-' + this.f29932ma + '-' + this.f29933na + '-' + this.f29934oa + '-' + this.f29935pa;
    }

    /* renamed from: Oa */
    public final void m13429Oa() {
        HXApi a = HXApi.f29912a.m13434a();
        if (a != null) {
            this.f29027ca.mo5602b(a.m13435c().m5688b(Schedulers.m4529b()).m5703a(AndroidSchedulers.m5648a()).m5700a(new Consumer() { // from class: c.c.a.g.c.j.a.c
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    HXCategoryListFragment.m13415a(HXCategoryListFragment.this, (HXResponse) obj);
                }
            }, C1891i.f7952a));
        }
    }

    /* renamed from: Pa */
    public final String m13428Pa() {
        return this.f29942wa.get(Integer.valueOf(Integer.parseInt(this.f29930ka)));
    }

    /* renamed from: Qa */
    public final void m13427Qa() {
        View R = m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.swipe_refresh_layout))).m8531c();
    }

    /* renamed from: Ra */
    public final void m13426Ra() {
        this.f29925fa = new HXCategoryListAdapter(this, R.layout.xj_video_item);
        HXCategoryListAdapter hXCategoryListAdapter = this.f29925fa;
        if (hXCategoryListAdapter != null) {
            hXCategoryListAdapter.m31943r().m31815c(true);
            HXCategoryListAdapter hXCategoryListAdapter2 = this.f29925fa;
            if (hXCategoryListAdapter2 != null) {
                hXCategoryListAdapter2.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.j.a.a
                    @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo10726a() {
                        HXCategoryListFragment.m13418a(HXCategoryListFragment.this);
                    }
                });
                HXCategoryListAdapter hXCategoryListAdapter3 = this.f29925fa;
                if (hXCategoryListAdapter3 != null) {
                    hXCategoryListAdapter3.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.j.a.h
                        @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                        /* renamed from: a */
                        public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                            HXCategoryListFragment.m13416a(HXCategoryListFragment.this, baseQuickAdapter, view, i);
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

    /* renamed from: Sa */
    public final void m13425Sa() {
        int i = PadUtil.m8918a(m38810Ea()) ? 3 : 2;
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.rv_content))).setLayoutManager(new GridLayoutManager(m38810Ea(), i));
        View R2 = m38794R();
        ((RecyclerView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.rv_content))).m37547a(new GridSpacingItemDecoration((int) SizeUtil.m14511a(10.0f), false, 0, 0, 8, null));
        View R3 = m38794R();
        RecyclerView recyclerView = (RecyclerView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.rv_content));
        HXCategoryListAdapter hXCategoryListAdapter = this.f29925fa;
        if (hXCategoryListAdapter != null) {
            recyclerView.setAdapter(hXCategoryListAdapter);
        } else {
            Intrinsics.m3918f("categoryAdapter");
            throw null;
        }
    }

    /* renamed from: Ta */
    public final void m13424Ta() {
        View R = m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.swipe_refresh_layout))).m8538a(new OnRefreshListener() { // from class: c.c.a.g.c.j.a.b
            @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
            /* renamed from: a */
            public final void mo8487a(RefreshLayout refreshLayout) {
                HXCategoryListFragment.m13414a(HXCategoryListFragment.this, refreshLayout);
            }
        });
    }

    /* renamed from: Ua */
    public final void m13423Ua() {
        HXApi a = HXApi.f29912a.m13434a();
        if (a != null) {
            final int i = this.f29926ga + 1;
            this.f29027ca.mo5602b(a.m13440a(new HXCategoryListRequest(m13430Na(), String.valueOf(i), null, 4, null)).m5687b(C1889g.f7950a).m5688b(Schedulers.m4529b()).m5703a(AndroidSchedulers.m5648a()).m5700a(new Consumer() { // from class: c.c.a.g.c.j.a.f
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    HXCategoryListFragment.m13417a(HXCategoryListFragment.this, i, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.j.a.d
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    HXCategoryListFragment.m13412a(HXCategoryListFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    /* renamed from: Va */
    public final void m13422Va() {
        this.f29926ga = 0;
        m13423Ua();
    }

    /* renamed from: g */
    public final void m13398g(String str) {
        this.f29935pa = str;
        m13422Va();
    }

    /* renamed from: h */
    public final void m13397h(String str) {
        this.f29932ma = str;
        m13422Va();
    }

    /* renamed from: n */
    public final void m13396n(boolean z) {
        if (z) {
            View R = m38794R();
            ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.swipe_refresh_layout))).m8548a(1500, 300, 1.0f, true);
            m13429Oa();
        }
    }

    /* renamed from: a */
    public static final void m13415a(HXCategoryListFragment this$0, HXResponse hXResponse) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m13407b((List) hXResponse.getData());
    }

    /* renamed from: b */
    public final void m13407b(List<HXCategoryResponse> list) {
        if (!this.f29927ha) {
            m13410a(list);
            m13422Va();
            this.f29927ha = true;
        }
    }

    /* renamed from: c */
    public final void m13405c(String str) {
        this.f29934oa = str;
        m13422Va();
    }

    /* renamed from: d */
    public final void m13403d(String str) {
        this.f29930ka = str;
        m13422Va();
    }

    /* renamed from: e */
    public final void m13401e(String str) {
        this.f29933na = str;
        m13422Va();
    }

    /* renamed from: f */
    public final void m13399f(String str) {
        this.f29931la = str;
        m13422Va();
    }

    /* renamed from: a */
    public static final void m13411a(Throwable th) {
        ToastUtils.m8718a((CharSequence) "分类获取失败");
    }

    /* renamed from: a */
    public static final void m13418a(HXCategoryListFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m13423Ua();
    }

    /* renamed from: a */
    public static final void m13416a(HXCategoryListFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        String str;
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        HXVideo hXVideo = obj instanceof HXVideo ? (HXVideo) obj : null;
        if (hXVideo != null) {
            Report.VideoTrackingModel videoTrackingModel = new Report.VideoTrackingModel(Platform.Hong_Xing_Shi_Pin.f31561ua, hXVideo.getTitle(), hXVideo.getThumb(), String.valueOf(hXVideo.getId()), "", this$0.m13428Pa());
            String b = RandomKeywords.m14654b();
            List<String> video_tag = hXVideo.getVideo_tag();
            VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(String.valueOf(hXVideo.getId()), hXVideo.getTitle(), hXVideo.getThumb(), "", Platform.Hong_Xing_Shi_Pin.f31562va, (video_tag == null || (str = (String) _Collections.m4186e((List<? extends Object>) video_tag)) == null) ? b : str), false, videoTrackingModel);
        }
    }

    /* renamed from: a */
    public static final void m13414a(HXCategoryListFragment this$0, RefreshLayout it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(it, "it");
        this$0.m13422Va();
    }

    /* renamed from: a */
    public static final List m13419a(HXResponse it) {
        Intrinsics.m3923c(it, "it");
        return (List) it.getData();
    }

    /* renamed from: a */
    public static final void m13417a(HXCategoryListFragment this$0, int i, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m13427Qa();
        HXCategoryListAdapter hXCategoryListAdapter = this$0.f29925fa;
        if (hXCategoryListAdapter != null) {
            hXCategoryListAdapter.m31943r().m31810h();
            Intrinsics.m3926b(it, "it");
            this$0.m13421a(i, it);
            return;
        }
        Intrinsics.m3918f("categoryAdapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m13412a(HXCategoryListFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m13427Qa();
        HXCategoryListAdapter hXCategoryListAdapter = this$0.f29925fa;
        if (hXCategoryListAdapter != null) {
            hXCategoryListAdapter.m31943r().m31810h();
            HXCategoryListAdapter hXCategoryListAdapter2 = this$0.f29925fa;
            if (hXCategoryListAdapter2 != null) {
                BaseLoadMoreModule.m31824a(hXCategoryListAdapter2.m31943r(), false, 1, null);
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
    public final void m13421a(int i, List<HXVideo> list) {
        if (i == 1) {
            HXCategoryListAdapter hXCategoryListAdapter = this.f29925fa;
            if (hXCategoryListAdapter != null) {
                hXCategoryListAdapter.m31976b(list);
            } else {
                Intrinsics.m3918f("categoryAdapter");
                throw null;
            }
        } else {
            HXCategoryListAdapter hXCategoryListAdapter2 = this.f29925fa;
            if (hXCategoryListAdapter2 != null) {
                hXCategoryListAdapter2.m31986a((Collection) list);
            } else {
                Intrinsics.m3918f("categoryAdapter");
                throw null;
            }
        }
        this.f29926ga = i;
    }

    /* renamed from: a */
    public final void m13410a(List<HXCategoryResponse> list) {
        this.f29942wa.clear();
        this.f29942wa.put(Integer.valueOf(list.get(0).getId()), list.get(0).getTitle());
        View R = m38794R();
        View first_categoty = R == null ? null : R.findViewById(C5413R.C5417id.first_categoty);
        Intrinsics.m3926b(first_categoty, "first_categoty");
        int a = m13420a((RadioGroup) first_categoty, list.get(0).getTitle(), String.valueOf(list.get(0).getId()), new HXCategoryListFragment$initCategory$1(this));
        View R2 = m38794R();
        ((RadioGroup) (R2 == null ? null : R2.findViewById(C5413R.C5417id.first_categoty))).check(a);
        this.f29930ka = String.valueOf(list.get(0).getId());
        this.f29936qa = String.valueOf(list.get(0).getId());
        for (HXCategory hXCategory : list.get(0).getChildren()) {
            View R3 = m38794R();
            View first_categoty2 = R3 == null ? null : R3.findViewById(C5413R.C5417id.first_categoty);
            Intrinsics.m3926b(first_categoty2, "first_categoty");
            m13420a((RadioGroup) first_categoty2, hXCategory.getTitle(), String.valueOf(hXCategory.getId()), new HXCategoryListFragment$initCategory$3$1(this));
            this.f29942wa.put(Integer.valueOf(hXCategory.getId()), hXCategory.getTitle());
        }
        View R4 = m38794R();
        View second_categoty = R4 == null ? null : R4.findViewById(C5413R.C5417id.second_categoty);
        Intrinsics.m3926b(second_categoty, "second_categoty");
        int a2 = m13420a((RadioGroup) second_categoty, list.get(1).getTitle(), String.valueOf(list.get(1).getId()), new HXCategoryListFragment$initCategory$4(this));
        View R5 = m38794R();
        ((RadioGroup) (R5 == null ? null : R5.findViewById(C5413R.C5417id.second_categoty))).check(a2);
        this.f29931la = String.valueOf(list.get(1).getId());
        this.f29937ra = String.valueOf(list.get(1).getId());
        for (HXCategory hXCategory2 : list.get(1).getChildren()) {
            View R6 = m38794R();
            View second_categoty2 = R6 == null ? null : R6.findViewById(C5413R.C5417id.second_categoty);
            Intrinsics.m3926b(second_categoty2, "second_categoty");
            m13420a((RadioGroup) second_categoty2, hXCategory2.getTitle(), String.valueOf(hXCategory2.getId()), new HXCategoryListFragment$initCategory$6$1(this));
        }
        View R7 = m38794R();
        View third_categoty = R7 == null ? null : R7.findViewById(C5413R.C5417id.third_categoty);
        Intrinsics.m3926b(third_categoty, "third_categoty");
        int a3 = m13420a((RadioGroup) third_categoty, list.get(2).getTitle(), String.valueOf(list.get(2).getId()), new HXCategoryListFragment$initCategory$7(this));
        View R8 = m38794R();
        ((RadioGroup) (R8 == null ? null : R8.findViewById(C5413R.C5417id.third_categoty))).check(a3);
        this.f29932ma = String.valueOf(list.get(2).getId());
        this.f29938sa = String.valueOf(list.get(2).getId());
        for (HXCategory hXCategory3 : list.get(2).getChildren()) {
            View R9 = m38794R();
            View third_categoty2 = R9 == null ? null : R9.findViewById(C5413R.C5417id.third_categoty);
            Intrinsics.m3926b(third_categoty2, "third_categoty");
            m13420a((RadioGroup) third_categoty2, hXCategory3.getTitle(), String.valueOf(hXCategory3.getId()), new HXCategoryListFragment$initCategory$9$1(this));
        }
        View R10 = m38794R();
        View fourth_categoty = R10 == null ? null : R10.findViewById(C5413R.C5417id.fourth_categoty);
        Intrinsics.m3926b(fourth_categoty, "fourth_categoty");
        int a4 = m13420a((RadioGroup) fourth_categoty, list.get(3).getTitle(), String.valueOf(list.get(3).getId()), new HXCategoryListFragment$initCategory$10(this));
        View R11 = m38794R();
        ((RadioGroup) (R11 == null ? null : R11.findViewById(C5413R.C5417id.fourth_categoty))).check(a4);
        this.f29933na = String.valueOf(list.get(3).getId());
        this.f29939ta = String.valueOf(list.get(3).getId());
        for (HXCategory hXCategory4 : list.get(3).getChildren()) {
            View R12 = m38794R();
            View fourth_categoty2 = R12 == null ? null : R12.findViewById(C5413R.C5417id.fourth_categoty);
            Intrinsics.m3926b(fourth_categoty2, "fourth_categoty");
            m13420a((RadioGroup) fourth_categoty2, hXCategory4.getTitle(), String.valueOf(hXCategory4.getId()), new HXCategoryListFragment$initCategory$12$1(this));
        }
        View R13 = m38794R();
        View fifth_categoty = R13 == null ? null : R13.findViewById(C5413R.C5417id.fifth_categoty);
        Intrinsics.m3926b(fifth_categoty, "fifth_categoty");
        int a5 = m13420a((RadioGroup) fifth_categoty, list.get(4).getTitle(), String.valueOf(list.get(4).getId()), new HXCategoryListFragment$initCategory$13(this));
        View R14 = m38794R();
        ((RadioGroup) (R14 == null ? null : R14.findViewById(C5413R.C5417id.fifth_categoty))).check(a5);
        this.f29934oa = String.valueOf(list.get(4).getId());
        this.f29940ua = String.valueOf(list.get(4).getId());
        for (HXCategory hXCategory5 : list.get(4).getChildren()) {
            View R15 = m38794R();
            View fifth_categoty2 = R15 == null ? null : R15.findViewById(C5413R.C5417id.fifth_categoty);
            Intrinsics.m3926b(fifth_categoty2, "fifth_categoty");
            m13420a((RadioGroup) fifth_categoty2, hXCategory5.getTitle(), String.valueOf(hXCategory5.getId()), new HXCategoryListFragment$initCategory$15$1(this));
        }
        View R16 = m38794R();
        View sixth_categoty = R16 == null ? null : R16.findViewById(C5413R.C5417id.sixth_categoty);
        Intrinsics.m3926b(sixth_categoty, "sixth_categoty");
        int a6 = m13420a((RadioGroup) sixth_categoty, list.get(5).getTitle(), String.valueOf(list.get(5).getId()), new HXCategoryListFragment$initCategory$16(this));
        View R17 = m38794R();
        ((RadioGroup) (R17 == null ? null : R17.findViewById(C5413R.C5417id.sixth_categoty))).check(a6);
        this.f29935pa = String.valueOf(list.get(5).getId());
        this.f29941va = String.valueOf(list.get(5).getId());
        for (HXCategory hXCategory6 : list.get(5).getChildren()) {
            View R18 = m38794R();
            View sixth_categoty2 = R18 == null ? null : R18.findViewById(C5413R.C5417id.sixth_categoty);
            Intrinsics.m3926b(sixth_categoty2, "sixth_categoty");
            m13420a((RadioGroup) sixth_categoty2, hXCategory6.getTitle(), String.valueOf(hXCategory6.getId()), new HXCategoryListFragment$initCategory$18$1(this));
        }
    }

    /* renamed from: a */
    public final int m13420a(RadioGroup radioGroup, String str, final String str2, final Function1<? super String, Unit> function1) {
        RadioButton radioButton = new RadioButton(m38810Ea());
        radioButton.setBackgroundResource(R.drawable.xj_category_selector);
        radioButton.setButtonDrawable((Drawable) null);
        radioButton.setId(View.generateViewId());
        radioButton.setText(str);
        radioButton.setTextSize(14.0f);
        radioButton.setTextColor(m38807G().getColor(R.color.white));
        radioButton.setLayoutParams(new RadioGroup.LayoutParams(-2, -2));
        int i = this.f29928ia;
        int i2 = this.f29929ja;
        radioButton.setPadding(i, i2, i, i2);
        radioButton.setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.j.a.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HXCategoryListFragment.m13409a(Function1.this, str2, view);
            }
        });
        radioGroup.addView(radioButton);
        return radioButton.getId();
    }

    /* renamed from: a */
    public static final void m13409a(Function1 onRBClick, String actionId, View view) {
        Intrinsics.m3923c(onRBClick, "$onRBClick");
        Intrinsics.m3923c(actionId, "$actionId");
        onRBClick.mo238a(actionId);
    }
}

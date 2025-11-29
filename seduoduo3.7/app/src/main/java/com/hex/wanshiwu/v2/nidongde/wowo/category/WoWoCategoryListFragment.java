package com.hex.wanshiwu.v2.nidongde.wowo.category;

import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.View;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.chad.library.adapter.base.listener.OnLoadMoreListener;
import com.chad.library.adapter.base.module.BaseLoadMoreModule;
import com.fanchen.imovie.entity.Video;
import com.google.android.material.appbar.AppBarLayout;
import com.google.gson.JsonObject;
import com.hex.wanshiwu.v2.analytics.Report;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.config.RandomKeywords;
import com.hex.wanshiwu.v2.core.component.BaseNiDongDeFragment;
import com.hex.wanshiwu.v2.core.utils.SizeUtil;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.hex.wanshiwu.v2.nidongde.wowo.api.WoWoApi;
import com.hex.wanshiwu.v2.nidongde.wowo.api.model.WoWoCategory;
import com.hex.wanshiwu.v2.nidongde.wowo.api.model.WoWoCategoryListResponse;
import com.hex.wanshiwu.v2.nidongde.wowo.api.model.WoWoVideo;
import com.hex.wanshiwu.v2.widget.GridSpacingItemDecoration;
import com.hjq.toast.ToastUtils;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnRefreshListener;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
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
import us.ljj.vip01.C5413R;

/* compiled from: WoWoCategoryListFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.wowo.category.WoWoCategoryListFragment */
/* loaded from: classes2.dex */
public final class WoWoCategoryListFragment extends BaseNiDongDeFragment {
    @NotNull

    /* renamed from: ea */
    public static final Companion f31621ea = new Companion(null);

    /* renamed from: fa */
    public WoWoVideoAdapter f31622fa;

    /* renamed from: ga */
    public int f31623ga;

    /* renamed from: ha */
    public boolean f31624ha;

    /* renamed from: ia */
    public final int f31625ia = (int) SizeUtil.m14510a(16);

    /* renamed from: ja */
    public final int f31626ja = (int) SizeUtil.m14510a(4);
    @NotNull

    /* renamed from: ka */
    public String f31627ka = "mostPlay";
    @NotNull

    /* renamed from: la */
    public String f31628la = "-1";
    @NotNull

    /* renamed from: ma */
    public final Map<String, String> f31629ma = new LinkedHashMap();

    /* compiled from: WoWoCategoryListFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.wowo.category.WoWoCategoryListFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final WoWoCategoryListFragment m10599a() {
            return new WoWoCategoryListFragment();
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.fragment_ai_qu_category_list;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ka */
    public void mo8967Ka() {
        View R = m38794R();
        View view = null;
        ((CoordinatorLayout) (R == null ? null : R.findViewById(C5413R.C5417id.root_container))).setBackgroundResource(R.color.comm_background_color);
        View R2 = m38794R();
        if (R2 != null) {
            view = R2.findViewById(C5413R.C5417id.app_bar);
        }
        ((AppBarLayout) view).setBackgroundResource(R.color.comm_background_color);
        m10625Oa();
        m10624Pa();
        m10623Qa();
        m10605n(true);
    }

    /* renamed from: Na */
    public final void m10626Na() {
        View R = m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.swipe_refresh_layout))).m8531c();
    }

    /* renamed from: Oa */
    public final void m10625Oa() {
        this.f31622fa = new WoWoVideoAdapter(this, R.layout.wowo_video_item);
        WoWoVideoAdapter woWoVideoAdapter = this.f31622fa;
        if (woWoVideoAdapter != null) {
            woWoVideoAdapter.m31943r().m31815c(true);
            WoWoVideoAdapter woWoVideoAdapter2 = this.f31622fa;
            if (woWoVideoAdapter2 != null) {
                woWoVideoAdapter2.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.H.a.d
                    @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo10726a() {
                        WoWoCategoryListFragment.m10618a(WoWoCategoryListFragment.this);
                    }
                });
                WoWoVideoAdapter woWoVideoAdapter3 = this.f31622fa;
                if (woWoVideoAdapter3 != null) {
                    woWoVideoAdapter3.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.H.a.a
                        @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                        /* renamed from: a */
                        public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                            WoWoCategoryListFragment.m10616a(WoWoCategoryListFragment.this, baseQuickAdapter, view, i);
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

    /* renamed from: Pa */
    public final void m10624Pa() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.rv_content))).setBackgroundResource(R.color.comm_background_color);
        View R2 = m38794R();
        ((RecyclerView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.rv_content))).setLayoutManager(new GridLayoutManager(m38810Ea(), 2));
        View R3 = m38794R();
        ((RecyclerView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.rv_content))).m37547a(new GridSpacingItemDecoration((int) SizeUtil.m14511a(10.0f), false, 0, 0, 8, null));
        View R4 = m38794R();
        RecyclerView recyclerView = (RecyclerView) (R4 == null ? null : R4.findViewById(C5413R.C5417id.rv_content));
        WoWoVideoAdapter woWoVideoAdapter = this.f31622fa;
        if (woWoVideoAdapter != null) {
            recyclerView.setAdapter(woWoVideoAdapter);
        } else {
            Intrinsics.m3918f("categoryAdapter");
            throw null;
        }
    }

    /* renamed from: Qa */
    public final void m10623Qa() {
        View R = m38794R();
        View view = null;
        ((ClassicsHeader) (R == null ? null : R.findViewById(C5413R.C5417id.refreshHeader))).m8580d(R.color.white);
        View R2 = m38794R();
        ((ClassicsHeader) (R2 == null ? null : R2.findViewById(C5413R.C5417id.refreshHeader))).m8582b(R.color.black);
        View R3 = m38794R();
        ((SmartRefreshLayout) (R3 == null ? null : R3.findViewById(C5413R.C5417id.swipe_refresh_layout))).setBackgroundResource(R.color.comm_background_color);
        View R4 = m38794R();
        if (R4 != null) {
            view = R4.findViewById(C5413R.C5417id.swipe_refresh_layout);
        }
        ((SmartRefreshLayout) view).m8538a(new OnRefreshListener() { // from class: c.c.a.g.c.H.a.f
            @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
            /* renamed from: a */
            public final void mo8487a(RefreshLayout refreshLayout) {
                WoWoCategoryListFragment.m10615a(WoWoCategoryListFragment.this, refreshLayout);
            }
        });
    }

    /* renamed from: Ra */
    public final void m10622Ra() {
        WoWoApi a = WoWoApi.f31612a.m10629a();
        if (a != null) {
            final int i = this.f31623ga + 1;
            JsonObject c = m10608c(String.valueOf(i));
            CompositeDisposable compositeDisposable = this.f29027ca;
            String TOKEN = AppConst.WoWoConfig.f28935b;
            Intrinsics.m3926b(TOKEN, "TOKEN");
            compositeDisposable.mo5602b(a.m10630a(TOKEN, c).m5688b(Schedulers.m4529b()).m5703a(AndroidSchedulers.m5648a()).m5700a(new Consumer() { // from class: c.c.a.g.c.H.a.b
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    WoWoCategoryListFragment.m10617a(WoWoCategoryListFragment.this, i, (WoWoCategoryListResponse) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.H.a.e
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    WoWoCategoryListFragment.m10613a(WoWoCategoryListFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    /* renamed from: Sa */
    public final void m10621Sa() {
        this.f31623ga = 0;
        m10622Ra();
    }

    /* renamed from: c */
    public final JsonObject m10608c(String str) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.m15404a("pageNum", str);
        jsonObject.m15404a("classifyId", this.f31628la);
        jsonObject.m15404a(this.f31627ka, "1");
        return jsonObject;
    }

    /* renamed from: d */
    public final void m10607d(String str) {
        this.f31628la = str;
        m10621Sa();
    }

    /* renamed from: e */
    public final void m10606e(String str) {
        this.f31627ka = str;
        m10621Sa();
    }

    /* renamed from: n */
    public final void m10605n(boolean z) {
        if (z) {
            View R = m38794R();
            ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.swipe_refresh_layout))).m8548a(1500, 300, 1.0f, true);
        }
        m10621Sa();
    }

    /* renamed from: a */
    public static final void m10618a(WoWoCategoryListFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m10622Ra();
    }

    /* renamed from: b */
    public final void m10609b(List<WoWoCategory> list) {
        if (!this.f31624ha) {
            m10612a(list);
            this.f31624ha = true;
        }
    }

    /* renamed from: a */
    public static final void m10616a(WoWoCategoryListFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        WoWoVideo woWoVideo = obj instanceof WoWoVideo ? (WoWoVideo) obj : null;
        if (woWoVideo != null) {
            VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(String.valueOf(woWoVideo.getId()), woWoVideo.getVideoName(), woWoVideo.getVideoCover(), "", Platform.WO_WO_SHE_QU.f31562va, RandomKeywords.m14654b()), false, new Report.VideoTrackingModel(Platform.WO_WO_SHE_QU.f31561ua, woWoVideo.getVideoName(), woWoVideo.getVideoCover(), String.valueOf(woWoVideo.getId()), "", this$0.f31629ma.get(this$0.f31628la)));
        }
    }

    /* renamed from: a */
    public static final void m10615a(WoWoCategoryListFragment this$0, RefreshLayout it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(it, "it");
        this$0.m10621Sa();
    }

    /* renamed from: a */
    public static final void m10617a(WoWoCategoryListFragment this$0, int i, WoWoCategoryListResponse it) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m10626Na();
        WoWoVideoAdapter woWoVideoAdapter = this$0.f31622fa;
        if (woWoVideoAdapter != null) {
            woWoVideoAdapter.m31943r().m31810h();
            Intrinsics.m3926b(it, "it");
            this$0.m10620a(i, it);
            return;
        }
        Intrinsics.m3918f("categoryAdapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m10613a(WoWoCategoryListFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m10626Na();
        WoWoVideoAdapter woWoVideoAdapter = this$0.f31622fa;
        if (woWoVideoAdapter != null) {
            woWoVideoAdapter.m31943r().m31810h();
            WoWoVideoAdapter woWoVideoAdapter2 = this$0.f31622fa;
            if (woWoVideoAdapter2 != null) {
                BaseLoadMoreModule.m31824a(woWoVideoAdapter2.m31943r(), false, 1, null);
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
    public final void m10620a(int i, WoWoCategoryListResponse woWoCategoryListResponse) {
        m10609b(woWoCategoryListResponse.getClassifyList());
        if (woWoCategoryListResponse.getData().isEmpty()) {
            WoWoVideoAdapter woWoVideoAdapter = this.f31622fa;
            if (woWoVideoAdapter != null) {
                BaseLoadMoreModule.m31824a(woWoVideoAdapter.m31943r(), false, 1, null);
            } else {
                Intrinsics.m3918f("categoryAdapter");
                throw null;
            }
        } else {
            String a = WoWoCategoryListFragmentKt.m10598a();
            Log.d(a, "page " + i + " firstData " + woWoCategoryListResponse.getData().get(0));
            if (i == 1) {
                WoWoVideoAdapter woWoVideoAdapter2 = this.f31622fa;
                if (woWoVideoAdapter2 != null) {
                    woWoVideoAdapter2.m31976b(woWoCategoryListResponse.getData());
                } else {
                    Intrinsics.m3918f("categoryAdapter");
                    throw null;
                }
            } else {
                WoWoVideoAdapter woWoVideoAdapter3 = this.f31622fa;
                if (woWoVideoAdapter3 != null) {
                    woWoVideoAdapter3.m31986a((Collection) woWoCategoryListResponse.getData());
                } else {
                    Intrinsics.m3918f("categoryAdapter");
                    throw null;
                }
            }
            this.f31623ga = i;
        }
    }

    /* renamed from: a */
    public final void m10612a(List<WoWoCategory> list) {
        this.f31629ma.clear();
        this.f31629ma.put(String.valueOf(list.get(0).getId()), list.get(0).getName());
        View R = m38794R();
        View second_categories = null;
        View first_categories = R == null ? null : R.findViewById(C5413R.C5417id.first_categories);
        Intrinsics.m3926b(first_categories, "first_categories");
        int a = m10619a((RadioGroup) first_categories, list.get(0).getName(), String.valueOf(list.get(0).getId()), new WoWoCategoryListFragment$initCategory$1(this));
        View R2 = m38794R();
        ((RadioGroup) (R2 == null ? null : R2.findViewById(C5413R.C5417id.first_categories))).check(a);
        for (WoWoCategory woWoCategory : list.subList(1, list.size())) {
            View R3 = m38794R();
            View first_categories2 = R3 == null ? null : R3.findViewById(C5413R.C5417id.first_categories);
            Intrinsics.m3926b(first_categories2, "first_categories");
            m10619a((RadioGroup) first_categories2, woWoCategory.getName(), String.valueOf(woWoCategory.getId()), new WoWoCategoryListFragment$initCategory$3$1(this));
            this.f31629ma.put(String.valueOf(woWoCategory.getId()), woWoCategory.getName());
        }
        View R4 = m38794R();
        View second_categories2 = R4 == null ? null : R4.findViewById(C5413R.C5417id.second_categories);
        Intrinsics.m3926b(second_categories2, "second_categories");
        int a2 = m10619a((RadioGroup) second_categories2, "最多播放", "mostPlay", new WoWoCategoryListFragment$initCategory$4(this));
        View R5 = m38794R();
        ((RadioGroup) (R5 == null ? null : R5.findViewById(C5413R.C5417id.second_categories))).check(a2);
        View R6 = m38794R();
        View second_categories3 = R6 == null ? null : R6.findViewById(C5413R.C5417id.second_categories);
        Intrinsics.m3926b(second_categories3, "second_categories");
        m10619a((RadioGroup) second_categories3, "最近更新", "newVideo", new WoWoCategoryListFragment$initCategory$6(this));
        View R7 = m38794R();
        if (R7 != null) {
            second_categories = R7.findViewById(C5413R.C5417id.second_categories);
        }
        Intrinsics.m3926b(second_categories, "second_categories");
        m10619a((RadioGroup) second_categories, "最多喜欢", "mostCare", new WoWoCategoryListFragment$initCategory$7(this));
    }

    /* renamed from: a */
    public final int m10619a(RadioGroup radioGroup, String str, final String str2, final Function1<? super String, Unit> function1) {
        RadioButton radioButton = new RadioButton(m38810Ea());
        radioButton.setBackgroundResource(R.drawable.wowo_category_selector);
        radioButton.setButtonDrawable((Drawable) null);
        radioButton.setId(View.generateViewId());
        radioButton.setText(str);
        radioButton.setTextSize(14.0f);
        radioButton.setTextColor(m38807G().getColor(R.color.wowo_category_text_color));
        radioButton.setLayoutParams(new RadioGroup.LayoutParams(-2, -2));
        int i = this.f31625ia;
        int i2 = this.f31626ja;
        radioButton.setPadding(i, i2, i, i2);
        radioButton.setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.H.a.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WoWoCategoryListFragment.m10611a(Function1.this, str2, view);
            }
        });
        radioGroup.addView(radioButton);
        return radioButton.getId();
    }

    /* renamed from: a */
    public static final void m10611a(Function1 onRBClick, String actionId, View view) {
        Intrinsics.m3923c(onRBClick, "$onRBClick");
        Intrinsics.m3923c(actionId, "$actionId");
        onRBClick.mo238a(actionId);
    }
}

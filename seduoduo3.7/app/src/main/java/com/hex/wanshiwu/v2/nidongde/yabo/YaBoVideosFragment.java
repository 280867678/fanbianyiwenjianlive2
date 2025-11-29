package com.hex.wanshiwu.v2.nidongde.yabo;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.chad.library.adapter.base.listener.OnLoadMoreListener;
import com.chad.library.adapter.base.module.BaseLoadMoreModule;
import com.fanchen.imovie.entity.Video;
import com.hex.wanshiwu.v2.analytics.Report;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.core.component.BaseNiDongDeFragment;
import com.hex.wanshiwu.v2.core.utils.SizeUtil;
import com.hex.wanshiwu.v2.nidongde.engine.yaboyule.YaBoYuLeParser;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.hex.wanshiwu.v2.nidongde.yabo.api.YaBoApi;
import com.hex.wanshiwu.v2.nidongde.yabo.api.model.YaBoCategory;
import com.hex.wanshiwu.v2.nidongde.yabo.api.model.YaBoResponse;
import com.hex.wanshiwu.v2.nidongde.yabo.api.model.YaBoSecondCategoryAndVideos;
import com.hex.wanshiwu.v2.nidongde.yabo.api.model.YaBoTag;
import com.hex.wanshiwu.v2.nidongde.yabo.api.model.YaBoVideo;
import com.hex.wanshiwu.v2.nidongde.yabo.api.model.YaBoVideosResponse;
import com.hex.wanshiwu.v2.nidongde.yabo.search.YaBoSearchActivity;
import com.hex.wanshiwu.v2.widget.GridSpacingItemDecoration;
import com.hjq.toast.ToastUtils;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnRefreshListener;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import kotlin.Tuples;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import p013c.p059c.p060a.p072g.p077c.p154O.C1506e;
import us.ljj.vip01.C5413R;

/* compiled from: YaBoVideosFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.yabo.YaBoVideosFragment */
/* loaded from: classes2.dex */
public final class YaBoVideosFragment extends BaseNiDongDeFragment {
    @NotNull

    /* renamed from: ea */
    public static final Companion f31979ea = new Companion(null);

    /* renamed from: fa */
    public YaBoVideosAdapter f31980fa;

    /* renamed from: ga */
    public int f31981ga;

    /* renamed from: ma */
    public boolean f31987ma;

    /* renamed from: ha */
    public final int f31982ha = (int) SizeUtil.m14510a(16);

    /* renamed from: ia */
    public final int f31983ia = (int) SizeUtil.m14510a(4);
    @NotNull

    /* renamed from: ja */
    public String f31984ja = "0";
    @NotNull

    /* renamed from: ka */
    public String f31985ka = "0";
    @NotNull

    /* renamed from: la */
    public final Map<String, String> f31986la = new LinkedHashMap();
    @NotNull

    /* renamed from: na */
    public String f31988na = "1";
    @NotNull

    /* renamed from: oa */
    public Platform f31989oa = Platform.Huang_Gua_Shi_Pin;

    /* compiled from: YaBoVideosFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.yabo.YaBoVideosFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final YaBoVideosFragment m9708a(int i) {
            YaBoVideosFragment yaBoVideosFragment = new YaBoVideosFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("key_activity_param_platform", i);
            yaBoVideosFragment.m38703m(bundle);
            return yaBoVideosFragment;
        }
    }

    /* compiled from: YaBoVideosFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.yabo.YaBoVideosFragment$WhenMappings */
    /* loaded from: classes2.dex */
    public /* synthetic */ class WhenMappings {

        /* renamed from: a */
        public static final /* synthetic */ int[] f31990a;

        static {
            int[] iArr = new int[Platform.values().length];
            iArr[Platform.Huang_Gua_Shi_Pin.ordinal()] = 1;
            f31990a = iArr;
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.fragment_yabo_category_list;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ka */
    public void mo8967Ka() {
        m9734Ua();
        m9738Qa();
        m9736Sa();
        m9735Ta();
        m9737Ra();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseNiDongDeFragment
    /* renamed from: Ma */
    public void mo9177Ma() {
        String str;
        super.mo9177Ma();
        Bundle j = m38714j();
        if (j != null) {
            Platform a = Platform.m10779a(j.getInt("key_activity_param_platform"));
            Intrinsics.m3926b(a, "of(platformId)");
            this.f31989oa = a;
        }
        if (WhenMappings.f31990a[this.f31989oa.ordinal()] == 1) {
            YaBoYuLeParser.f29693a = "9";
            str = YaBoYuLeParser.f29693a;
            Intrinsics.m3926b(str, "{\n                YaBoYuLeParser.siteID = \"9\"\n                YaBoYuLeParser.siteID\n            }");
        } else {
            YaBoYuLeParser.f29693a = "8";
            str = YaBoYuLeParser.f29693a;
            Intrinsics.m3926b(str, "{\n                YaBoYuLeParser.siteID = \"8\"\n                YaBoYuLeParser.siteID\n            }");
        }
        this.f31988na = str;
    }

    /* renamed from: Na */
    public final void m9741Na() {
        if (YaBoApi.f31992a.m9702a() != null) {
            CompositeDisposable compositeDisposable = this.f29027ca;
            YaBoApi a = YaBoApi.f31992a.m9702a();
            Intrinsics.m3934a(a);
            TreeMap<String, String> commonHeaders = YaBoYuLeParser.f29694b;
            Intrinsics.m3926b(commonHeaders, "commonHeaders");
            String JWT_TOKEN = AppConst.YaBoYuLeConfig.f28987g;
            Intrinsics.m3926b(JWT_TOKEN, "JWT_TOKEN");
            Single<YaBoResponse<List<YaBoTag>>> a2 = a.m9706a(commonHeaders, JWT_TOKEN, this.f31988na);
            YaBoApi a3 = YaBoApi.f31992a.m9702a();
            Intrinsics.m3934a(a3);
            TreeMap<String, String> commonHeaders2 = YaBoYuLeParser.f29694b;
            Intrinsics.m3926b(commonHeaders2, "commonHeaders");
            String JWT_TOKEN2 = AppConst.YaBoYuLeConfig.f28987g;
            Intrinsics.m3926b(JWT_TOKEN2, "JWT_TOKEN");
            compositeDisposable.mo5602b(Single.m5668a(a2, a3.m9705a(commonHeaders2, "", JWT_TOKEN2, this.f31988na), new BiFunction<YaBoResponse<List<? extends YaBoTag>>, YaBoResponse<List<? extends YaBoSecondCategoryAndVideos>>, Tuples<? extends List<? extends YaBoCategory>, ? extends List<? extends YaBoCategory>>>() { // from class: com.hex.wanshiwu.v2.nidongde.yabo.YaBoVideosFragment$fetchCategoryAndVideo$1
                @NotNull
                /* renamed from: a */
                public Tuples<List<YaBoCategory>, List<YaBoCategory>> apply(@NotNull YaBoResponse<List<YaBoTag>> firstCategoryResponse, @NotNull YaBoResponse<List<YaBoSecondCategoryAndVideos>> secondCategoryResponse) {
                    Intrinsics.m3923c(firstCategoryResponse, "firstCategoryResponse");
                    Intrinsics.m3923c(secondCategoryResponse, "secondCategoryResponse");
                    List<YaBoTag> result = firstCategoryResponse.getResult();
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.m4204a(result, 10));
                    for (YaBoTag yaBoTag : result) {
                        arrayList.add(new YaBoCategory(yaBoTag.getTitle(), String.valueOf(yaBoTag.getId())));
                    }
                    List<YaBoSecondCategoryAndVideos> result2 = secondCategoryResponse.getResult();
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.m4204a(result2, 10));
                    for (YaBoSecondCategoryAndVideos yaBoSecondCategoryAndVideos : result2) {
                        arrayList2.add(new YaBoCategory(yaBoSecondCategoryAndVideos.getName(), String.valueOf(yaBoSecondCategoryAndVideos.getId())));
                    }
                    return new Tuples<>(arrayList, arrayList2);
                }
            }).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.O.b
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    YaBoVideosFragment.m9722a(YaBoVideosFragment.this, (Tuples) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.O.j
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    YaBoVideosFragment.m9723a(YaBoVideosFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    /* renamed from: Oa */
    public final String m9740Oa() {
        return this.f31986la.get(this.f31984ja);
    }

    /* renamed from: Pa */
    public final void m9739Pa() {
        View R = m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.swipe_refresh_layout))).m8531c();
    }

    /* renamed from: Qa */
    public final void m9738Qa() {
        this.f31980fa = new YaBoVideosAdapter(this, R.layout.yabo_video_item);
        YaBoVideosAdapter yaBoVideosAdapter = this.f31980fa;
        if (yaBoVideosAdapter != null) {
            yaBoVideosAdapter.m31943r().m31815c(true);
            YaBoVideosAdapter yaBoVideosAdapter2 = this.f31980fa;
            if (yaBoVideosAdapter2 != null) {
                yaBoVideosAdapter2.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.O.f
                    @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo10726a() {
                        YaBoVideosFragment.m9729a(YaBoVideosFragment.this);
                    }
                });
                YaBoVideosAdapter yaBoVideosAdapter3 = this.f31980fa;
                if (yaBoVideosAdapter3 != null) {
                    yaBoVideosAdapter3.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.O.d
                        @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                        /* renamed from: a */
                        public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                            YaBoVideosFragment.m9726a(YaBoVideosFragment.this, baseQuickAdapter, view, i);
                        }
                    });
                } else {
                    Intrinsics.m3918f("adapter");
                    throw null;
                }
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        } else {
            Intrinsics.m3918f("adapter");
            throw null;
        }
    }

    /* renamed from: Ra */
    public final void m9737Ra() {
        if (this.f31987ma) {
            m9732Wa();
            return;
        }
        View R = m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.swipe_refresh_layout))).m8548a(0, 300, 1.0f, true);
        m9741Na();
    }

    /* renamed from: Sa */
    public final void m9736Sa() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.rv_content))).setLayoutManager(new StaggeredGridLayoutManager(2, 1));
        View R2 = m38794R();
        ((RecyclerView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.rv_content))).m37547a(new GridSpacingItemDecoration((int) SizeUtil.m14511a(12.0f), true, (int) SizeUtil.m14511a(8.0f), 0, 8, null));
        View R3 = m38794R();
        RecyclerView recyclerView = (RecyclerView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.rv_content));
        YaBoVideosAdapter yaBoVideosAdapter = this.f31980fa;
        if (yaBoVideosAdapter != null) {
            recyclerView.setAdapter(yaBoVideosAdapter);
        } else {
            Intrinsics.m3918f("adapter");
            throw null;
        }
    }

    /* renamed from: Ta */
    public final void m9735Ta() {
        View R = m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.swipe_refresh_layout))).m8538a(new OnRefreshListener() { // from class: c.c.a.g.c.O.g
            @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
            /* renamed from: a */
            public final void mo8487a(RefreshLayout refreshLayout) {
                YaBoVideosFragment.m9725a(YaBoVideosFragment.this, refreshLayout);
            }
        });
    }

    /* renamed from: Ua */
    public final void m9734Ua() {
        View R = m38794R();
        View view = null;
        (R == null ? null : R.findViewById(C5413R.C5417id.toolBarContainer)).setBackgroundColor(m38807G().getColor(R.color.white));
        View R2 = m38794R();
        ((TextView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.nav_title))).setTextColor(m38807G().getColor(R.color.black));
        View R3 = m38794R();
        ((TextView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.nav_title))).setText(this.f31989oa == Platform.Huang_Gua_Shi_Pin ? "黄瓜视频" : "女女视频");
        View R4 = m38794R();
        ((ImageView) (R4 == null ? null : R4.findViewById(C5413R.C5417id.nav_back))).setImageTintList(ColorStateList.valueOf(m38807G().getColor(R.color.black)));
        View R5 = m38794R();
        ((ImageView) (R5 == null ? null : R5.findViewById(C5413R.C5417id.nav_back))).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.O.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                YaBoVideosFragment.m9727a(YaBoVideosFragment.this, view2);
            }
        });
        View R6 = m38794R();
        if (R6 != null) {
            view = R6.findViewById(C5413R.C5417id.toolBarContainer);
        }
        ImageView imageView = (ImageView) view.findViewById(R.id.nav_search);
        imageView.setImageTintList(ColorStateList.valueOf(m38807G().getColor(R.color.black)));
        imageView.setVisibility(0);
        imageView.setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.O.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                YaBoVideosFragment.m9718b(YaBoVideosFragment.this, view2);
            }
        });
    }

    /* renamed from: Va */
    public final void m9733Va() {
        YaBoApi a = YaBoApi.f31992a.m9702a();
        if (a != null) {
            final int i = this.f31981ga + 1;
            CompositeDisposable compositeDisposable = this.f29027ca;
            TreeMap<String, String> commonHeaders = YaBoYuLeParser.f29694b;
            Intrinsics.m3926b(commonHeaders, "commonHeaders");
            String str = this.f31985ka;
            String str2 = this.f31984ja;
            String valueOf = String.valueOf(i);
            String JWT_TOKEN = AppConst.YaBoYuLeConfig.f28987g;
            Intrinsics.m3926b(JWT_TOKEN, "JWT_TOKEN");
            compositeDisposable.mo5602b(a.m9703a(commonHeaders, str, str2, valueOf, JWT_TOKEN, this.f31988na).m5665a(C1506e.f7522a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.O.h
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    YaBoVideosFragment.m9728a(YaBoVideosFragment.this, i, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.O.a
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    YaBoVideosFragment.m9716b(YaBoVideosFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    /* renamed from: Wa */
    public final void m9732Wa() {
        this.f31981ga = 0;
        m9733Va();
    }

    /* renamed from: c */
    public final void m9715c(String str) {
        this.f31984ja = str;
        m9732Wa();
    }

    /* renamed from: d */
    public final void m9714d(String str) {
        this.f31985ka = str;
        m9732Wa();
    }

    /* renamed from: a */
    public static final void m9727a(YaBoVideosFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m38814Ca().finish();
    }

    /* renamed from: b */
    public static final void m9718b(YaBoVideosFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        YaBoSearchActivity.Companion companion = YaBoSearchActivity.Companion;
        FragmentActivity Ca = this$0.m38814Ca();
        Intrinsics.m3926b(Ca, "requireActivity()");
        this$0.m38757b(companion.m9699a(Ca, this$0.f31989oa.f31561ua));
    }

    /* renamed from: a */
    public static final void m9729a(YaBoVideosFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m9733Va();
    }

    /* renamed from: b */
    public static final void m9716b(YaBoVideosFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m9739Pa();
        YaBoVideosAdapter yaBoVideosAdapter = this$0.f31980fa;
        if (yaBoVideosAdapter != null) {
            yaBoVideosAdapter.m31943r().m31810h();
            YaBoVideosAdapter yaBoVideosAdapter2 = this$0.f31980fa;
            if (yaBoVideosAdapter2 != null) {
                BaseLoadMoreModule.m31824a(yaBoVideosAdapter2.m31943r(), false, 1, null);
                ToastUtils.m8718a((CharSequence) "无更多更数据");
                return;
            }
            Intrinsics.m3918f("adapter");
            throw null;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m9726a(YaBoVideosFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        String str;
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        YaBoVideo yaBoVideo = obj instanceof YaBoVideo ? (YaBoVideo) obj : null;
        if (yaBoVideo != null) {
            Report.VideoTrackingModel videoTrackingModel = new Report.VideoTrackingModel(this$0.f31989oa.f31561ua, yaBoVideo.getTitle(), yaBoVideo.fetchYaBoImg(), String.valueOf(yaBoVideo.getId()), "", this$0.m9740Oa());
            if (yaBoVideo.getTag().length() > 0) {
                Object[] array = StringsKt__StringsKt.m3686a((CharSequence) yaBoVideo.getTag(), new String[]{","}, false, 0, 6, (Object) null).toArray(new String[0]);
                if (array != null) {
                    String[] strArr = (String[]) array;
                    if (true ^ (strArr.length == 0)) {
                        str = strArr[0];
                        VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(String.valueOf(yaBoVideo.getId()), yaBoVideo.getTitle(), yaBoVideo.fetchYaBoImg(), "", this$0.f31989oa.f31562va, str), false, videoTrackingModel);
                    }
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                }
            }
            str = "";
            VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(String.valueOf(yaBoVideo.getId()), yaBoVideo.getTitle(), yaBoVideo.fetchYaBoImg(), "", this$0.f31989oa.f31562va, str), false, videoTrackingModel);
        }
    }

    /* renamed from: a */
    public static final void m9725a(YaBoVideosFragment this$0, RefreshLayout it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(it, "it");
        this$0.m9737Ra();
    }

    /* renamed from: a */
    public static final void m9722a(YaBoVideosFragment this$0, Tuples it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3926b(it, "it");
        this$0.m9720a(it);
    }

    /* renamed from: a */
    public static final void m9723a(YaBoVideosFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m9739Pa();
        ToastUtils.m8718a((CharSequence) "服务器异常请重试");
    }

    /* renamed from: a */
    public static final List m9721a(YaBoResponse it) {
        Intrinsics.m3923c(it, "it");
        return ((YaBoVideosResponse) it.getResult()).getData();
    }

    /* renamed from: a */
    public static final void m9728a(YaBoVideosFragment this$0, int i, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m9739Pa();
        YaBoVideosAdapter yaBoVideosAdapter = this$0.f31980fa;
        if (yaBoVideosAdapter != null) {
            yaBoVideosAdapter.m31943r().m31810h();
            Intrinsics.m3926b(it, "it");
            this$0.m9731a(i, it);
            return;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    /* renamed from: a */
    public final void m9731a(int i, List<YaBoVideo> list) {
        if (i == 1) {
            YaBoVideosAdapter yaBoVideosAdapter = this.f31980fa;
            if (yaBoVideosAdapter != null) {
                yaBoVideosAdapter.m31976b(list);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        } else {
            YaBoVideosAdapter yaBoVideosAdapter2 = this.f31980fa;
            if (yaBoVideosAdapter2 != null) {
                yaBoVideosAdapter2.m31986a((Collection) list);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        }
        this.f31981ga = i;
    }

    /* renamed from: a */
    public final void m9720a(Tuples<? extends List<YaBoCategory>, ? extends List<YaBoCategory>> pair) {
        this.f31986la.clear();
        this.f31986la.put("0", "全部分类");
        this.f31984ja = "0";
        View R = m38794R();
        View first_categories = R == null ? null : R.findViewById(C5413R.C5417id.first_categories);
        Intrinsics.m3926b(first_categories, "first_categories");
        int a = m9730a((RadioGroup) first_categories, "全部分类", "0", new YaBoVideosFragment$initCategory$1(this));
        View R2 = m38794R();
        ((RadioGroup) (R2 == null ? null : R2.findViewById(C5413R.C5417id.first_categories))).check(a);
        for (YaBoCategory yaBoCategory : pair.m4420d()) {
            View R3 = m38794R();
            View first_categories2 = R3 == null ? null : R3.findViewById(C5413R.C5417id.first_categories);
            Intrinsics.m3926b(first_categories2, "first_categories");
            m9730a((RadioGroup) first_categories2, yaBoCategory.getName(), yaBoCategory.getId(), new YaBoVideosFragment$initCategory$3$1(this));
            this.f31986la.put(yaBoCategory.getId(), yaBoCategory.getName());
        }
        this.f31985ka = "0";
        View R4 = m38794R();
        View second_categories = R4 == null ? null : R4.findViewById(C5413R.C5417id.second_categories);
        Intrinsics.m3926b(second_categories, "second_categories");
        int a2 = m9730a((RadioGroup) second_categories, "全部特色分类", "0", new YaBoVideosFragment$initCategory$4(this));
        View R5 = m38794R();
        ((RadioGroup) (R5 == null ? null : R5.findViewById(C5413R.C5417id.second_categories))).check(a2);
        for (YaBoCategory yaBoCategory2 : pair.m4419e()) {
            View R6 = m38794R();
            View second_categories2 = R6 == null ? null : R6.findViewById(C5413R.C5417id.second_categories);
            Intrinsics.m3926b(second_categories2, "second_categories");
            m9730a((RadioGroup) second_categories2, yaBoCategory2.getName(), yaBoCategory2.getId(), new YaBoVideosFragment$initCategory$6$1(this));
        }
        this.f31987ma = true;
        m9732Wa();
    }

    /* renamed from: a */
    public final int m9730a(RadioGroup radioGroup, String str, final String str2, final Function1<? super String, Unit> function1) {
        RadioButton radioButton = new RadioButton(m38810Ea());
        radioButton.setBackgroundResource(R.drawable.yabo_category_selector);
        radioButton.setButtonDrawable((Drawable) null);
        radioButton.setId(View.generateViewId());
        radioButton.setText(str);
        radioButton.setTextSize(14.0f);
        radioButton.setTextColor(ContextCompat.m40143b(m38810Ea(), (int) R.color.ya_bo_tool_bar_text_color));
        radioButton.setLayoutParams(new RadioGroup.LayoutParams(-2, -2));
        int i = this.f31982ha;
        int i2 = this.f31983ia;
        radioButton.setPadding(i, i2, i, i2);
        radioButton.setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.O.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                YaBoVideosFragment.m9719a(Function1.this, str2, view);
            }
        });
        radioGroup.addView(radioButton);
        return radioButton.getId();
    }

    /* renamed from: a */
    public static final void m9719a(Function1 onRBClick, String actionId, View view) {
        Intrinsics.m3923c(onRBClick, "$onRBClick");
        Intrinsics.m3923c(actionId, "$actionId");
        onRBClick.mo238a(actionId);
    }
}

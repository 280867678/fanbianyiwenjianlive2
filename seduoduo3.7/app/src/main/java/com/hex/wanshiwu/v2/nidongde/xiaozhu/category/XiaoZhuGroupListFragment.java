package com.hex.wanshiwu.v2.nidongde.xiaozhu.category;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.core.content.ContextCompat;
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
import com.hex.wanshiwu.v2.nidongde.xiaozhu.api.XiaoZhuApi;
import com.hex.wanshiwu.v2.nidongde.xiaozhu.api.model.XiaoZhuGroup;
import com.hex.wanshiwu.v2.nidongde.xiaozhu.api.model.XiaoZhuGroupContentResponse;
import com.hex.wanshiwu.v2.nidongde.xiaozhu.api.model.XiaoZhuGroupsResponse;
import com.hex.wanshiwu.v2.nidongde.xiaozhu.api.model.XiaoZhuVideo;
import com.hex.wanshiwu.v2.widget.GridSpacingItemDecoration;
import com.hjq.toast.ToastUtils;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnRefreshListener;
import io.reactivex.Observable;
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
import p013c.p059c.p060a.p072g.p077c.p137M.p138a.C1385c;
import p013c.p059c.p060a.p072g.p077c.p137M.p138a.C1386d;
import us.ljj.vip01.C5413R;

/* compiled from: XiaoZhuGroupListFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiaozhu.category.XiaoZhuGroupListFragment */
/* loaded from: classes2.dex */
public final class XiaoZhuGroupListFragment extends BaseNiDongDeFragment {
    @NotNull

    /* renamed from: ea */
    public static final Companion f31844ea = new Companion(null);

    /* renamed from: ma */
    public XiaoZhuGroupListAdapter f31852ma;

    /* renamed from: na */
    public int f31853na;

    /* renamed from: oa */
    public boolean f31854oa;

    /* renamed from: fa */
    public final int f31845fa = -1;
    @NotNull

    /* renamed from: ga */
    public final String f31846ga = "comprehensive";
    @NotNull

    /* renamed from: ha */
    public final String f31847ha = "views";
    @NotNull

    /* renamed from: ia */
    public final String f31848ia = "latest";
    @NotNull

    /* renamed from: ja */
    public final String f31849ja = "likes";
    @NotNull

    /* renamed from: ka */
    public final String f31850ka = "valid";
    @NotNull

    /* renamed from: la */
    public final String f31851la = "dsc";

    /* renamed from: pa */
    public final int f31855pa = (int) SizeUtil.m14510a(16);

    /* renamed from: qa */
    public final int f31856qa = (int) SizeUtil.m14510a(4);
    @NotNull

    /* renamed from: ra */
    public String f31857ra = this.f31846ga;

    /* renamed from: sa */
    public int f31858sa = this.f31845fa;
    @NotNull

    /* renamed from: ta */
    public final Map<Integer, String> f31859ta = new LinkedHashMap();

    /* compiled from: XiaoZhuGroupListFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.xiaozhu.category.XiaoZhuGroupListFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final XiaoZhuGroupListFragment m10041a() {
            return new XiaoZhuGroupListFragment();
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.fragment_xz_category_list;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ka */
    public void mo8967Ka() {
        m10071Qa();
        m10070Ra();
        m10069Sa();
        m10048n(true);
    }

    /* renamed from: Na */
    public final void m10074Na() {
        XiaoZhuApi a = XiaoZhuApi.f31834a.m10081a();
        if (a != null) {
            this.f29027ca.mo5602b(XiaoZhuApi.DefaultImpls.m10078a(a, 0, 0, 3, null).m5688b(Schedulers.m4529b()).m5703a(AndroidSchedulers.m5648a()).m5700a(new Consumer() { // from class: c.c.a.g.c.M.a.h
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    XiaoZhuGroupListFragment.m10060a(XiaoZhuGroupListFragment.this, (XiaoZhuGroupsResponse) obj);
                }
            }, C1385c.f7393a));
        }
    }

    /* renamed from: Oa */
    public final String m10073Oa() {
        return this.f31859ta.get(Integer.valueOf(this.f31858sa));
    }

    /* renamed from: Pa */
    public final void m10072Pa() {
        View R = m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.swipe_refresh_layout))).m8531c();
    }

    /* renamed from: Qa */
    public final void m10071Qa() {
        this.f31852ma = new XiaoZhuGroupListAdapter(this, R.layout.xz_video_item);
        XiaoZhuGroupListAdapter xiaoZhuGroupListAdapter = this.f31852ma;
        if (xiaoZhuGroupListAdapter != null) {
            xiaoZhuGroupListAdapter.m31943r().m31815c(true);
            XiaoZhuGroupListAdapter xiaoZhuGroupListAdapter2 = this.f31852ma;
            if (xiaoZhuGroupListAdapter2 != null) {
                xiaoZhuGroupListAdapter2.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.M.a.e
                    @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo10726a() {
                        XiaoZhuGroupListFragment.m10063a(XiaoZhuGroupListFragment.this);
                    }
                });
                XiaoZhuGroupListAdapter xiaoZhuGroupListAdapter3 = this.f31852ma;
                if (xiaoZhuGroupListAdapter3 != null) {
                    xiaoZhuGroupListAdapter3.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.M.a.f
                        @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                        /* renamed from: a */
                        public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                            XiaoZhuGroupListFragment.m10061a(XiaoZhuGroupListFragment.this, baseQuickAdapter, view, i);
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

    /* renamed from: Ra */
    public final void m10070Ra() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.rv_content))).setLayoutManager(new GridLayoutManager(m38810Ea(), 2));
        View R2 = m38794R();
        ((RecyclerView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.rv_content))).m37547a(new GridSpacingItemDecoration((int) SizeUtil.m14511a(10.0f), false, 0, 0, 8, null));
        View R3 = m38794R();
        RecyclerView recyclerView = (RecyclerView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.rv_content));
        XiaoZhuGroupListAdapter xiaoZhuGroupListAdapter = this.f31852ma;
        if (xiaoZhuGroupListAdapter != null) {
            recyclerView.setAdapter(xiaoZhuGroupListAdapter);
        } else {
            Intrinsics.m3918f("categoryAdapter");
            throw null;
        }
    }

    /* renamed from: Sa */
    public final void m10069Sa() {
        View R = m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.swipe_refresh_layout))).m8538a(new OnRefreshListener() { // from class: c.c.a.g.c.M.a.b
            @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
            /* renamed from: a */
            public final void mo8487a(RefreshLayout refreshLayout) {
                XiaoZhuGroupListFragment.m10059a(XiaoZhuGroupListFragment.this, refreshLayout);
            }
        });
    }

    /* renamed from: Ta */
    public final void m10068Ta() {
        if (XiaoZhuApi.f31834a.m10081a() != null) {
            final int i = this.f31853na + 1;
            this.f29027ca.mo5602b(m10050d(i).m5687b(C1386d.f7394a).m5688b(Schedulers.m4529b()).m5703a(AndroidSchedulers.m5648a()).m5700a(new Consumer() { // from class: c.c.a.g.c.M.a.a
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    XiaoZhuGroupListFragment.m10062a(XiaoZhuGroupListFragment.this, i, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.M.a.g
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    XiaoZhuGroupListFragment.m10057a(XiaoZhuGroupListFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    /* renamed from: Ua */
    public final void m10067Ua() {
        this.f31853na = 0;
        m10068Ta();
    }

    /* renamed from: c */
    public final void m10051c(String str) {
        this.f31857ra = str;
        m10067Ua();
    }

    /* renamed from: d */
    public final Observable<XiaoZhuGroupContentResponse> m10050d(int i) {
        int i2 = (i - 1) * 10;
        int i3 = (i * 10) - 1;
        String str = Intrinsics.m3933a((Object) this.f31857ra, (Object) this.f31847ha) ? this.f31851la : null;
        String str2 = Intrinsics.m3933a((Object) this.f31857ra, (Object) this.f31848ia) ? this.f31851la : null;
        if (this.f31858sa == this.f31845fa) {
            XiaoZhuApi a = XiaoZhuApi.f31834a.m10081a();
            Intrinsics.m3934a(a);
            return a.m10082a(i2, i3, this.f31850ka, this.f31857ra, str, str2);
        }
        XiaoZhuApi a2 = XiaoZhuApi.f31834a.m10081a();
        Intrinsics.m3934a(a2);
        return a2.m10085a(this.f31858sa, i2, i3, this.f31850ka, this.f31857ra, str, str2);
    }

    /* renamed from: n */
    public final void m10048n(boolean z) {
        if (z) {
            View R = m38794R();
            ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.swipe_refresh_layout))).m8548a(1500, 300, 1.0f, true);
            m10074Na();
        }
        m10067Ua();
    }

    /* renamed from: a */
    public static final void m10063a(XiaoZhuGroupListFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m10068Ta();
    }

    /* renamed from: b */
    public final void m10052b(List<XiaoZhuGroup> list) {
        if (!this.f31854oa) {
            m10055a(list);
            this.f31854oa = true;
        }
    }

    /* renamed from: a */
    public static final void m10061a(XiaoZhuGroupListFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        XiaoZhuVideo xiaoZhuVideo = obj instanceof XiaoZhuVideo ? (XiaoZhuVideo) obj : null;
        if (xiaoZhuVideo != null) {
            VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(String.valueOf(xiaoZhuVideo.getId()), xiaoZhuVideo.getTitle(), xiaoZhuVideo.getImgUrl_4_3(), Intrinsics.m3930a(AppConst.XiaoZhuConfig.f28948b, (Object) xiaoZhuVideo.getUploadedPath()), Platform.XIAO_ZHU_SHI_PIN.f31562va, RandomKeywords.m14654b()), false, new Report.VideoTrackingModel(Platform.XIAO_ZHU_SHI_PIN.f31561ua, xiaoZhuVideo.getTitle(), xiaoZhuVideo.getImgUrl_4_3(), String.valueOf(xiaoZhuVideo.getId()), Intrinsics.m3930a(AppConst.XiaoZhuConfig.f28948b, (Object) xiaoZhuVideo.getUploadedPath()), this$0.m10073Oa()));
        }
    }

    /* renamed from: d */
    public final void m10049d(String str) {
        this.f31858sa = Integer.parseInt(str);
        m10067Ua();
    }

    /* renamed from: a */
    public static final void m10059a(XiaoZhuGroupListFragment this$0, RefreshLayout it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(it, "it");
        this$0.m10067Ua();
    }

    /* renamed from: a */
    public static final void m10060a(XiaoZhuGroupListFragment this$0, XiaoZhuGroupsResponse xiaoZhuGroupsResponse) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m10052b(xiaoZhuGroupsResponse.getGroups());
    }

    /* renamed from: a */
    public static final void m10056a(Throwable th) {
        ToastUtils.m8718a((CharSequence) "分类获取失败");
    }

    /* renamed from: a */
    public static final List m10064a(XiaoZhuGroupContentResponse it) {
        Intrinsics.m3923c(it, "it");
        return it.getVideos();
    }

    /* renamed from: a */
    public static final void m10062a(XiaoZhuGroupListFragment this$0, int i, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m10072Pa();
        XiaoZhuGroupListAdapter xiaoZhuGroupListAdapter = this$0.f31852ma;
        if (xiaoZhuGroupListAdapter != null) {
            xiaoZhuGroupListAdapter.m31943r().m31810h();
            Intrinsics.m3926b(it, "it");
            this$0.m10066a(i, it);
            return;
        }
        Intrinsics.m3918f("categoryAdapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m10057a(XiaoZhuGroupListFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m10072Pa();
        XiaoZhuGroupListAdapter xiaoZhuGroupListAdapter = this$0.f31852ma;
        if (xiaoZhuGroupListAdapter != null) {
            xiaoZhuGroupListAdapter.m31943r().m31810h();
            XiaoZhuGroupListAdapter xiaoZhuGroupListAdapter2 = this$0.f31852ma;
            if (xiaoZhuGroupListAdapter2 != null) {
                BaseLoadMoreModule.m31824a(xiaoZhuGroupListAdapter2.m31943r(), false, 1, null);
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
    public final void m10066a(int i, List<XiaoZhuVideo> list) {
        if (list.isEmpty()) {
            XiaoZhuGroupListAdapter xiaoZhuGroupListAdapter = this.f31852ma;
            if (xiaoZhuGroupListAdapter != null) {
                BaseLoadMoreModule.m31824a(xiaoZhuGroupListAdapter.m31943r(), false, 1, null);
            } else {
                Intrinsics.m3918f("categoryAdapter");
                throw null;
            }
        } else {
            if (i == 1) {
                XiaoZhuGroupListAdapter xiaoZhuGroupListAdapter2 = this.f31852ma;
                if (xiaoZhuGroupListAdapter2 != null) {
                    xiaoZhuGroupListAdapter2.m31976b(list);
                } else {
                    Intrinsics.m3918f("categoryAdapter");
                    throw null;
                }
            } else {
                XiaoZhuGroupListAdapter xiaoZhuGroupListAdapter3 = this.f31852ma;
                if (xiaoZhuGroupListAdapter3 != null) {
                    xiaoZhuGroupListAdapter3.m31986a((Collection) list);
                } else {
                    Intrinsics.m3918f("categoryAdapter");
                    throw null;
                }
            }
            this.f31853na = i;
        }
    }

    /* renamed from: a */
    public final void m10055a(List<XiaoZhuGroup> list) {
        this.f31859ta.clear();
        View R = m38794R();
        View first_categories = R == null ? null : R.findViewById(C5413R.C5417id.first_categories);
        Intrinsics.m3926b(first_categories, "first_categories");
        int a = m10065a((RadioGroup) first_categories, "综合", this.f31846ga, new XiaoZhuGroupListFragment$initCategory$1(this));
        View R2 = m38794R();
        ((RadioGroup) (R2 == null ? null : R2.findViewById(C5413R.C5417id.first_categories))).check(a);
        View R3 = m38794R();
        View first_categories2 = R3 == null ? null : R3.findViewById(C5413R.C5417id.first_categories);
        Intrinsics.m3926b(first_categories2, "first_categories");
        m10065a((RadioGroup) first_categories2, "最多播放", this.f31847ha, new XiaoZhuGroupListFragment$initCategory$3(this));
        View R4 = m38794R();
        View first_categories3 = R4 == null ? null : R4.findViewById(C5413R.C5417id.first_categories);
        Intrinsics.m3926b(first_categories3, "first_categories");
        m10065a((RadioGroup) first_categories3, "最近更新", this.f31848ia, new XiaoZhuGroupListFragment$initCategory$4(this));
        View R5 = m38794R();
        View first_categories4 = R5 == null ? null : R5.findViewById(C5413R.C5417id.first_categories);
        Intrinsics.m3926b(first_categories4, "first_categories");
        m10065a((RadioGroup) first_categories4, "最多喜欢", this.f31849ja, new XiaoZhuGroupListFragment$initCategory$5(this));
        this.f31859ta.put(Integer.valueOf(this.f31845fa), "全部");
        View R6 = m38794R();
        View second_categories = R6 == null ? null : R6.findViewById(C5413R.C5417id.second_categories);
        Intrinsics.m3926b(second_categories, "second_categories");
        int a2 = m10065a((RadioGroup) second_categories, "全部", String.valueOf(this.f31845fa), new XiaoZhuGroupListFragment$initCategory$6(this));
        View R7 = m38794R();
        ((RadioGroup) (R7 == null ? null : R7.findViewById(C5413R.C5417id.second_categories))).check(a2);
        for (XiaoZhuGroup xiaoZhuGroup : list) {
            View R8 = m38794R();
            View second_categories2 = R8 == null ? null : R8.findViewById(C5413R.C5417id.second_categories);
            Intrinsics.m3926b(second_categories2, "second_categories");
            m10065a((RadioGroup) second_categories2, xiaoZhuGroup.getName(), String.valueOf(xiaoZhuGroup.getId()), new XiaoZhuGroupListFragment$initCategory$8$1(this));
            this.f31859ta.put(Integer.valueOf(xiaoZhuGroup.getId()), xiaoZhuGroup.getName());
        }
    }

    /* renamed from: a */
    public final int m10065a(RadioGroup radioGroup, String str, final String str2, final Function1<? super String, Unit> function1) {
        RadioButton radioButton = new RadioButton(m38810Ea());
        radioButton.setBackgroundResource(R.drawable.xz_category_selector);
        radioButton.setButtonDrawable((Drawable) null);
        radioButton.setId(View.generateViewId());
        radioButton.setText(str);
        radioButton.setTextSize(14.0f);
        radioButton.setTextColor(ContextCompat.m40143b(m38810Ea(), (int) R.color.xz_bottom_tab_text_color_selector));
        radioButton.setLayoutParams(new RadioGroup.LayoutParams(-2, -2));
        int i = this.f31855pa;
        int i2 = this.f31856qa;
        radioButton.setPadding(i, i2, i, i2);
        radioButton.setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.M.a.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                XiaoZhuGroupListFragment.m10054a(Function1.this, str2, view);
            }
        });
        radioGroup.addView(radioButton);
        return radioButton.getId();
    }

    /* renamed from: a */
    public static final void m10054a(Function1 onRBClick, String actionId, View view) {
        Intrinsics.m3923c(onRBClick, "$onRBClick");
        Intrinsics.m3923c(actionId, "$actionId");
        onRBClick.mo238a(actionId);
    }
}

package com.hex.wanshiwu.v2.nidongde.qiukui.category;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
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
import com.hex.wanshiwu.v2.analytics.Report;
import com.hex.wanshiwu.v2.config.RandomKeywords;
import com.hex.wanshiwu.v2.core.component.BaseNiDongDeFragment;
import com.hex.wanshiwu.v2.core.utils.SizeUtil;
import com.hex.wanshiwu.v2.nidongde.qiukui.api.QiuKuiApi;
import com.hex.wanshiwu.v2.nidongde.qiukui.api.model.QiuKuiCategory;
import com.hex.wanshiwu.v2.nidongde.qiukui.api.model.QiuKuiResponse;
import com.hex.wanshiwu.v2.nidongde.qiukui.api.model.QiuKuiTuiJianResponse;
import com.hex.wanshiwu.v2.nidongde.qiukui.api.model.QiuKuiVideo;
import com.hex.wanshiwu.v2.nidongde.qiukui.hot.QiuKuiVideoAdapter;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2;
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
import p013c.p059c.p060a.p072g.p077c.p289w.p290a.C2337b;
import p013c.p059c.p060a.p072g.p077c.p289w.p290a.C2338c;
import us.ljj.vip01.C5413R;

/* compiled from: QiuKuiCategoryListFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.qiukui.category.QiuKuiCategoryListFragment */
/* loaded from: classes2.dex */
public final class QiuKuiCategoryListFragment extends BaseNiDongDeFragment {
    @NotNull

    /* renamed from: ea */
    public static final Companion f31094ea = new Companion(null);

    /* renamed from: fa */
    public QiuKuiVideoAdapter f31095fa;

    /* renamed from: ga */
    public int f31096ga;

    /* renamed from: ha */
    public boolean f31097ha;

    /* renamed from: ia */
    public final int f31098ia = (int) SizeUtil.m14510a(16);

    /* renamed from: ja */
    public final int f31099ja = (int) SizeUtil.m14510a(4);
    @NotNull

    /* renamed from: ka */
    public String f31100ka = "hot";
    @NotNull

    /* renamed from: la */
    public String f31101la = "0";
    @NotNull

    /* renamed from: ma */
    public final Map<String, String> f31102ma = new LinkedHashMap();

    /* renamed from: na */
    public Platform f31103na;

    /* compiled from: QiuKuiCategoryListFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.qiukui.category.QiuKuiCategoryListFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final QiuKuiCategoryListFragment m11671a(@NotNull Platform currentPlatform) {
            Intrinsics.m3923c(currentPlatform, "currentPlatform");
            QiuKuiCategoryListFragment qiuKuiCategoryListFragment = new QiuKuiCategoryListFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("key_activity_param_platform", currentPlatform.f31561ua);
            qiuKuiCategoryListFragment.m38703m(bundle);
            return qiuKuiCategoryListFragment;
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
        ((CoordinatorLayout) (R == null ? null : R.findViewById(C5413R.C5417id.root_container))).setBackgroundResource(R.color.qk_bg);
        View R2 = m38794R();
        if (R2 != null) {
            view = R2.findViewById(C5413R.C5417id.app_bar);
        }
        ((AppBarLayout) view).setBackgroundResource(R.color.qk_bg);
        m11698Qa();
        m11697Ra();
        m11696Sa();
        m11676n(true);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseNiDongDeFragment
    /* renamed from: Ma */
    public void mo9177Ma() {
        super.mo9177Ma();
        Bundle j = m38714j();
        if (j != null) {
            Platform a = Platform.m10779a(j.getInt("key_activity_param_platform", Platform.CM.f31561ua));
            Intrinsics.m3926b(a, "of(getInt(AppConst.KEY_ACTIVITY_PARAM_PLATFORM, Platform.CM.type))");
            this.f31103na = a;
        }
    }

    /* renamed from: Na */
    public final void m11701Na() {
        QiuKuiApi a = QiuKuiApi.f31085a.m11704a();
        if (a != null) {
            this.f29027ca.mo5602b(a.m11705c().m5688b(Schedulers.m4529b()).m5703a(AndroidSchedulers.m5648a()).m5700a(new Consumer() { // from class: c.c.a.g.c.w.a.g
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    QiuKuiCategoryListFragment.m11687a(QiuKuiCategoryListFragment.this, (QiuKuiResponse) obj);
                }
            }, C2338c.f8447a));
        }
    }

    /* renamed from: Oa */
    public final String m11700Oa() {
        return this.f31102ma.get(this.f31100ka);
    }

    /* renamed from: Pa */
    public final void m11699Pa() {
        View R = m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.swipe_refresh_layout))).m8531c();
    }

    /* renamed from: Qa */
    public final void m11698Qa() {
        this.f31095fa = new QiuKuiVideoAdapter(this, R.layout.qk_video_item);
        QiuKuiVideoAdapter qiuKuiVideoAdapter = this.f31095fa;
        if (qiuKuiVideoAdapter != null) {
            qiuKuiVideoAdapter.m31943r().m31815c(true);
            QiuKuiVideoAdapter qiuKuiVideoAdapter2 = this.f31095fa;
            if (qiuKuiVideoAdapter2 != null) {
                qiuKuiVideoAdapter2.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.w.a.e
                    @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo10726a() {
                        QiuKuiCategoryListFragment.m11690a(QiuKuiCategoryListFragment.this);
                    }
                });
                QiuKuiVideoAdapter qiuKuiVideoAdapter3 = this.f31095fa;
                if (qiuKuiVideoAdapter3 != null) {
                    qiuKuiVideoAdapter3.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.w.a.i
                        @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                        /* renamed from: a */
                        public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                            QiuKuiCategoryListFragment.m11688a(QiuKuiCategoryListFragment.this, baseQuickAdapter, view, i);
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
    public final void m11697Ra() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.rv_content))).setBackgroundResource(R.color.qk_bg);
        View R2 = m38794R();
        ((RecyclerView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.rv_content))).setLayoutManager(new GridLayoutManager(m38810Ea(), 2));
        View R3 = m38794R();
        ((RecyclerView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.rv_content))).m37547a(new GridSpacingItemDecoration((int) SizeUtil.m14511a(10.0f), false, 0, 0, 8, null));
        View R4 = m38794R();
        RecyclerView recyclerView = (RecyclerView) (R4 == null ? null : R4.findViewById(C5413R.C5417id.rv_content));
        QiuKuiVideoAdapter qiuKuiVideoAdapter = this.f31095fa;
        if (qiuKuiVideoAdapter != null) {
            recyclerView.setAdapter(qiuKuiVideoAdapter);
        } else {
            Intrinsics.m3918f("categoryAdapter");
            throw null;
        }
    }

    /* renamed from: Sa */
    public final void m11696Sa() {
        View R = m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.swipe_refresh_layout))).m8538a(new OnRefreshListener() { // from class: c.c.a.g.c.w.a.f
            @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
            /* renamed from: a */
            public final void mo8487a(RefreshLayout refreshLayout) {
                QiuKuiCategoryListFragment.m11686a(QiuKuiCategoryListFragment.this, refreshLayout);
            }
        });
    }

    /* renamed from: Ta */
    public final void m11695Ta() {
        QiuKuiApi a = QiuKuiApi.f31085a.m11704a();
        if (a != null) {
            final int i = this.f31096ga + 1;
            this.f29027ca.mo5602b(a.m11707a(this.f31101la, this.f31100ka, i).m5687b(C2337b.f8446a).m5688b(Schedulers.m4529b()).m5703a(AndroidSchedulers.m5648a()).m5700a(new Consumer() { // from class: c.c.a.g.c.w.a.a
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    QiuKuiCategoryListFragment.m11689a(QiuKuiCategoryListFragment.this, i, (QiuKuiTuiJianResponse) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.w.a.d
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    QiuKuiCategoryListFragment.m11684a(QiuKuiCategoryListFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    /* renamed from: Ua */
    public final void m11694Ua() {
        this.f31096ga = 0;
        m11695Ta();
    }

    /* renamed from: c */
    public final void m11678c(String str) {
        this.f31101la = str;
        m11694Ua();
    }

    /* renamed from: d */
    public final void m11677d(String str) {
        this.f31100ka = str;
        m11694Ua();
    }

    /* renamed from: n */
    public final void m11676n(boolean z) {
        if (z) {
            View R = m38794R();
            ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.swipe_refresh_layout))).m8551a();
            m11701Na();
        }
        m11694Ua();
    }

    /* renamed from: a */
    public static final void m11690a(QiuKuiCategoryListFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m11695Ta();
    }

    /* renamed from: b */
    public final void m11679b(List<QiuKuiCategory> list) {
        if (!this.f31097ha) {
            m11682a(list);
            this.f31097ha = true;
        }
    }

    /* renamed from: a */
    public static final void m11688a(QiuKuiCategoryListFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        QiuKuiVideo qiuKuiVideo = obj instanceof QiuKuiVideo ? (QiuKuiVideo) obj : null;
        if (qiuKuiVideo != null) {
            Platform platform = this$0.f31103na;
            if (platform != null) {
                Report.VideoTrackingModel videoTrackingModel = new Report.VideoTrackingModel(platform.f31561ua, qiuKuiVideo.getTitle(), qiuKuiVideo.getImg(), String.valueOf(qiuKuiVideo.getId()), "", this$0.m11700Oa());
                String b = RandomKeywords.m14654b();
                String valueOf = String.valueOf(qiuKuiVideo.getId());
                String title = qiuKuiVideo.getTitle();
                String img = qiuKuiVideo.getImg();
                Platform platform2 = this$0.f31103na;
                if (platform2 != null) {
                    VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(valueOf, title, img, "", platform2.f31562va, b), false, videoTrackingModel);
                } else {
                    Intrinsics.m3918f("currentPlatform");
                    throw null;
                }
            } else {
                Intrinsics.m3918f("currentPlatform");
                throw null;
            }
        }
    }

    /* renamed from: a */
    public static final void m11686a(QiuKuiCategoryListFragment this$0, RefreshLayout it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(it, "it");
        this$0.m11694Ua();
    }

    /* renamed from: a */
    public static final void m11687a(QiuKuiCategoryListFragment this$0, QiuKuiResponse qiuKuiResponse) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m11679b((List) qiuKuiResponse.getRescont());
    }

    /* renamed from: a */
    public static final void m11683a(Throwable th) {
        ToastUtils.m8718a((CharSequence) "分类获取失败");
    }

    /* renamed from: a */
    public static final QiuKuiTuiJianResponse m11691a(QiuKuiResponse it) {
        Intrinsics.m3923c(it, "it");
        return (QiuKuiTuiJianResponse) it.getRescont();
    }

    /* renamed from: a */
    public static final void m11689a(QiuKuiCategoryListFragment this$0, int i, QiuKuiTuiJianResponse qiuKuiTuiJianResponse) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m11699Pa();
        QiuKuiVideoAdapter qiuKuiVideoAdapter = this$0.f31095fa;
        if (qiuKuiVideoAdapter != null) {
            qiuKuiVideoAdapter.m31943r().m31810h();
            this$0.m11693a(i, qiuKuiTuiJianResponse.getData());
            return;
        }
        Intrinsics.m3918f("categoryAdapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m11684a(QiuKuiCategoryListFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m11699Pa();
        QiuKuiVideoAdapter qiuKuiVideoAdapter = this$0.f31095fa;
        if (qiuKuiVideoAdapter != null) {
            qiuKuiVideoAdapter.m31943r().m31810h();
            QiuKuiVideoAdapter qiuKuiVideoAdapter2 = this$0.f31095fa;
            if (qiuKuiVideoAdapter2 != null) {
                BaseLoadMoreModule.m31824a(qiuKuiVideoAdapter2.m31943r(), false, 1, null);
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
    public final void m11693a(int i, List<QiuKuiVideo> list) {
        if (i == 1) {
            QiuKuiVideoAdapter qiuKuiVideoAdapter = this.f31095fa;
            if (qiuKuiVideoAdapter != null) {
                qiuKuiVideoAdapter.m31976b(list);
            } else {
                Intrinsics.m3918f("categoryAdapter");
                throw null;
            }
        } else {
            QiuKuiVideoAdapter qiuKuiVideoAdapter2 = this.f31095fa;
            if (qiuKuiVideoAdapter2 != null) {
                qiuKuiVideoAdapter2.m31986a((Collection) list);
            } else {
                Intrinsics.m3918f("categoryAdapter");
                throw null;
            }
        }
        this.f31096ga = i;
    }

    /* renamed from: a */
    public final void m11682a(List<QiuKuiCategory> list) {
        this.f31102ma.clear();
        this.f31102ma.put("0", "全部");
        View R = m38794R();
        View second_categories = null;
        View first_categories = R == null ? null : R.findViewById(C5413R.C5417id.first_categories);
        Intrinsics.m3926b(first_categories, "first_categories");
        int a = m11692a((RadioGroup) first_categories, "全部", "0", new QiuKuiCategoryListFragment$initCategory$1(this));
        View R2 = m38794R();
        ((RadioGroup) (R2 == null ? null : R2.findViewById(C5413R.C5417id.first_categories))).check(a);
        this.f31101la = "0";
        for (QiuKuiCategory qiuKuiCategory : list) {
            View R3 = m38794R();
            View first_categories2 = R3 == null ? null : R3.findViewById(C5413R.C5417id.first_categories);
            Intrinsics.m3926b(first_categories2, "first_categories");
            m11692a((RadioGroup) first_categories2, qiuKuiCategory.getName(), String.valueOf(qiuKuiCategory.getId()), new QiuKuiCategoryListFragment$initCategory$3$1(this));
            this.f31102ma.put(String.valueOf(qiuKuiCategory.getId()), qiuKuiCategory.getName());
        }
        View R4 = m38794R();
        View second_categories2 = R4 == null ? null : R4.findViewById(C5413R.C5417id.second_categories);
        Intrinsics.m3926b(second_categories2, "second_categories");
        int a2 = m11692a((RadioGroup) second_categories2, "最热", "hot", new QiuKuiCategoryListFragment$initCategory$4(this));
        View R5 = m38794R();
        ((RadioGroup) (R5 == null ? null : R5.findViewById(C5413R.C5417id.second_categories))).check(a2);
        this.f31100ka = "hot";
        View R6 = m38794R();
        if (R6 != null) {
            second_categories = R6.findViewById(C5413R.C5417id.second_categories);
        }
        Intrinsics.m3926b(second_categories, "second_categories");
        m11692a((RadioGroup) second_categories, "最新", "new", new QiuKuiCategoryListFragment$initCategory$6(this));
    }

    /* renamed from: a */
    public final int m11692a(RadioGroup radioGroup, String str, final String str2, final Function1<? super String, Unit> function1) {
        RadioButton radioButton = new RadioButton(m38810Ea());
        radioButton.setBackgroundResource(R.drawable.ai_qu_category_selector);
        radioButton.setButtonDrawable((Drawable) null);
        radioButton.setId(View.generateViewId());
        radioButton.setText(str);
        radioButton.setTextSize(14.0f);
        radioButton.setTextColor(m38807G().getColor(R.color.white));
        radioButton.setLayoutParams(new RadioGroup.LayoutParams(-2, -2));
        int i = this.f31098ia;
        int i2 = this.f31099ja;
        radioButton.setPadding(i, i2, i, i2);
        radioButton.setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.w.a.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                QiuKuiCategoryListFragment.m11681a(Function1.this, str2, view);
            }
        });
        radioGroup.addView(radioButton);
        return radioButton.getId();
    }

    /* renamed from: a */
    public static final void m11681a(Function1 onRBClick, String actionId, View view) {
        Intrinsics.m3923c(onRBClick, "$onRBClick");
        Intrinsics.m3923c(actionId, "$actionId");
        onRBClick.mo238a(actionId);
    }
}

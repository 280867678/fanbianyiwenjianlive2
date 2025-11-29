package com.hex.wanshiwu.v2.nidongde.aiqu.category;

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
import com.hex.wanshiwu.v2.nidongde.aiqu.api.AiQuApi;
import com.hex.wanshiwu.v2.nidongde.aiqu.api.model.AiQuCategoryDetailRequest;
import com.hex.wanshiwu.v2.nidongde.aiqu.api.model.AiQuCategoryModel;
import com.hex.wanshiwu.v2.nidongde.aiqu.api.model.AiQuResponse;
import com.hex.wanshiwu.v2.nidongde.aiqu.api.model.AiQuVideoModel;
import com.hex.wanshiwu.v2.nidongde.aiqu.collection.AiQuVideoAdapter;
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
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p013c.p059c.p060a.p072g.p077c.p182a.p183a.C1656d;
import p013c.p059c.p060a.p072g.p077c.p182a.p183a.C1659g;
import us.ljj.vip01.C5413R;

/* compiled from: AiQuCategoryListFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.aiqu.category.AiQuCategoryListFragment */
/* loaded from: classes2.dex */
public final class AiQuCategoryListFragment extends BaseNiDongDeFragment {
    @NotNull

    /* renamed from: ea */
    public static final Companion f29279ea = new Companion(null);

    /* renamed from: fa */
    public AiQuVideoAdapter f29280fa;

    /* renamed from: ga */
    public int f29281ga;

    /* renamed from: ha */
    public boolean f29282ha;

    /* renamed from: ia */
    public final int f29283ia = (int) SizeUtil.m14510a(16);

    /* renamed from: ja */
    public final int f29284ja = (int) SizeUtil.m14510a(4);
    @NotNull

    /* renamed from: ka */
    public String f29285ka = "";
    @NotNull

    /* renamed from: la */
    public String f29286la = "";
    @NotNull

    /* renamed from: ma */
    public final Map<String, String> f29287ma = new LinkedHashMap();

    /* compiled from: AiQuCategoryListFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.aiqu.category.AiQuCategoryListFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final AiQuCategoryListFragment m14333a() {
            return new AiQuCategoryListFragment();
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
        m14362Qa();
        m14361Ra();
        m14360Sa();
        m14340n(true);
    }

    /* renamed from: Na */
    public final void m14365Na() {
        AiQuApi a = AiQuApi.f29269a.m14368a();
        if (a != null) {
            this.f29027ca.mo5602b(a.m14369c().m5688b(Schedulers.m4529b()).m5703a(AndroidSchedulers.m5648a()).m5700a(new Consumer() { // from class: c.c.a.g.c.a.a.f
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    AiQuCategoryListFragment.m14351a(AiQuCategoryListFragment.this, (AiQuResponse) obj);
                }
            }, C1656d.f7689a));
        }
    }

    /* renamed from: Oa */
    public final String m14364Oa() {
        return this.f29287ma.get(this.f29285ka);
    }

    /* renamed from: Pa */
    public final void m14363Pa() {
        View R = m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.swipe_refresh_layout))).m8531c();
    }

    /* renamed from: Qa */
    public final void m14362Qa() {
        this.f29280fa = new AiQuVideoAdapter(this, R.layout.ai_qu_video_item);
        AiQuVideoAdapter aiQuVideoAdapter = this.f29280fa;
        if (aiQuVideoAdapter != null) {
            aiQuVideoAdapter.m31943r().m31815c(true);
            AiQuVideoAdapter aiQuVideoAdapter2 = this.f29280fa;
            if (aiQuVideoAdapter2 != null) {
                aiQuVideoAdapter2.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.a.a.a
                    @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo10726a() {
                        AiQuCategoryListFragment.m14354a(AiQuCategoryListFragment.this);
                    }
                });
                AiQuVideoAdapter aiQuVideoAdapter3 = this.f29280fa;
                if (aiQuVideoAdapter3 != null) {
                    aiQuVideoAdapter3.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.a.a.i
                        @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                        /* renamed from: a */
                        public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                            AiQuCategoryListFragment.m14352a(AiQuCategoryListFragment.this, baseQuickAdapter, view, i);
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
    public final void m14361Ra() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.rv_content))).setLayoutManager(new GridLayoutManager(m38810Ea(), 2));
        View R2 = m38794R();
        ((RecyclerView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.rv_content))).m37547a(new GridSpacingItemDecoration((int) SizeUtil.m14511a(10.0f), false, 0, 0, 8, null));
        View R3 = m38794R();
        RecyclerView recyclerView = (RecyclerView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.rv_content));
        AiQuVideoAdapter aiQuVideoAdapter = this.f29280fa;
        if (aiQuVideoAdapter != null) {
            recyclerView.setAdapter(aiQuVideoAdapter);
        } else {
            Intrinsics.m3918f("categoryAdapter");
            throw null;
        }
    }

    /* renamed from: Sa */
    public final void m14360Sa() {
        View R = m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.swipe_refresh_layout))).m8538a(new OnRefreshListener() { // from class: c.c.a.g.c.a.a.h
            @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
            /* renamed from: a */
            public final void mo8487a(RefreshLayout refreshLayout) {
                AiQuCategoryListFragment.m14350a(AiQuCategoryListFragment.this, refreshLayout);
            }
        });
    }

    /* renamed from: Ta */
    public final void m14359Ta() {
        AiQuApi a = AiQuApi.f29269a.m14368a();
        if (a != null) {
            final int i = this.f29281ga + 1;
            this.f29027ca.mo5602b(a.m14373a(new AiQuCategoryDetailRequest(this.f29286la, this.f29285ka, i, 0, 8, null)).m5687b(C1659g.f7693a).m5688b(Schedulers.m4529b()).m5703a(AndroidSchedulers.m5648a()).m5700a(new Consumer() { // from class: c.c.a.g.c.a.a.c
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    AiQuCategoryListFragment.m14353a(AiQuCategoryListFragment.this, i, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.a.a.b
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    AiQuCategoryListFragment.m14348a(AiQuCategoryListFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    /* renamed from: Ua */
    public final void m14358Ua() {
        this.f29281ga = 0;
        m14359Ta();
    }

    /* renamed from: c */
    public final void m14342c(String str) {
        this.f29285ka = str;
        m14358Ua();
    }

    /* renamed from: d */
    public final void m14341d(String str) {
        this.f29286la = str;
        m14358Ua();
    }

    /* renamed from: n */
    public final void m14340n(boolean z) {
        if (z) {
            View R = m38794R();
            ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.swipe_refresh_layout))).m8548a(1500, 300, 1.0f, true);
            m14365Na();
        }
        m14358Ua();
    }

    /* renamed from: a */
    public static final void m14354a(AiQuCategoryListFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m14359Ta();
    }

    /* renamed from: b */
    public final void m14343b(List<AiQuCategoryModel> list) {
        if (!this.f29282ha) {
            m14346a(list);
            this.f29282ha = true;
        }
    }

    /* renamed from: a */
    public static final void m14352a(AiQuCategoryListFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        AiQuVideoModel aiQuVideoModel = obj instanceof AiQuVideoModel ? (AiQuVideoModel) obj : null;
        if (aiQuVideoModel != null) {
            VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(String.valueOf(aiQuVideoModel.getId()), aiQuVideoModel.getName(), aiQuVideoModel.getCover(), aiQuVideoModel.getVideo_url(), Platform.AI_QU_SHI_PIN.f31562va, RandomKeywords.m14654b()), false, new Report.VideoTrackingModel(Platform.AI_QU_SHI_PIN.f31561ua, aiQuVideoModel.getName(), aiQuVideoModel.getCover(), String.valueOf(aiQuVideoModel.getId()), aiQuVideoModel.getVideo_url(), this$0.m14364Oa()));
        }
    }

    /* renamed from: a */
    public static final void m14350a(AiQuCategoryListFragment this$0, RefreshLayout it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(it, "it");
        this$0.m14358Ua();
    }

    /* renamed from: a */
    public static final void m14351a(AiQuCategoryListFragment this$0, AiQuResponse aiQuResponse) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m14343b((List) aiQuResponse.getData());
    }

    /* renamed from: a */
    public static final void m14347a(Throwable th) {
        ToastUtils.m8718a((CharSequence) "分类获取失败");
    }

    /* renamed from: a */
    public static final List m14355a(AiQuResponse it) {
        Intrinsics.m3923c(it, "it");
        return (List) it.getData();
    }

    /* renamed from: a */
    public static final void m14353a(AiQuCategoryListFragment this$0, int i, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m14363Pa();
        AiQuVideoAdapter aiQuVideoAdapter = this$0.f29280fa;
        if (aiQuVideoAdapter != null) {
            aiQuVideoAdapter.m31943r().m31810h();
            Intrinsics.m3926b(it, "it");
            this$0.m14357a(i, it);
            return;
        }
        Intrinsics.m3918f("categoryAdapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m14348a(AiQuCategoryListFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m14363Pa();
        AiQuVideoAdapter aiQuVideoAdapter = this$0.f29280fa;
        if (aiQuVideoAdapter != null) {
            aiQuVideoAdapter.m31943r().m31810h();
            AiQuVideoAdapter aiQuVideoAdapter2 = this$0.f29280fa;
            if (aiQuVideoAdapter2 != null) {
                BaseLoadMoreModule.m31824a(aiQuVideoAdapter2.m31943r(), false, 1, null);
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
    public final void m14346a(List<AiQuCategoryModel> list) {
        this.f29287ma.clear();
        View R = m38794R();
        View first_categories = R == null ? null : R.findViewById(C5413R.C5417id.first_categories);
        Intrinsics.m3926b(first_categories, "first_categories");
        int a = m14356a((RadioGroup) first_categories, "综合", "", new AiQuCategoryListFragment$initCategory$1(this));
        View R2 = m38794R();
        ((RadioGroup) (R2 == null ? null : R2.findViewById(C5413R.C5417id.first_categories))).check(a);
        View R3 = m38794R();
        View first_categories2 = R3 == null ? null : R3.findViewById(C5413R.C5417id.first_categories);
        Intrinsics.m3926b(first_categories2, "first_categories");
        m14356a((RadioGroup) first_categories2, "最多播放", "play", new AiQuCategoryListFragment$initCategory$3(this));
        View R4 = m38794R();
        View first_categories3 = R4 == null ? null : R4.findViewById(C5413R.C5417id.first_categories);
        Intrinsics.m3926b(first_categories3, "first_categories");
        m14356a((RadioGroup) first_categories3, "最近更新", "time", new AiQuCategoryListFragment$initCategory$4(this));
        View R5 = m38794R();
        View first_categories4 = R5 == null ? null : R5.findViewById(C5413R.C5417id.first_categories);
        Intrinsics.m3926b(first_categories4, "first_categories");
        m14356a((RadioGroup) first_categories4, "最多喜欢", "like", new AiQuCategoryListFragment$initCategory$5(this));
        this.f29287ma.put("0", "全部");
        View R6 = m38794R();
        View second_categories = R6 == null ? null : R6.findViewById(C5413R.C5417id.second_categories);
        Intrinsics.m3926b(second_categories, "second_categories");
        int a2 = m14356a((RadioGroup) second_categories, "全部", "", new AiQuCategoryListFragment$initCategory$6(this));
        View R7 = m38794R();
        ((RadioGroup) (R7 == null ? null : R7.findViewById(C5413R.C5417id.second_categories))).check(a2);
        ArrayList<AiQuCategoryModel> arrayList = new ArrayList();
        for (Object obj : list) {
            if (!Intrinsics.m3933a((Object) ((AiQuCategoryModel) obj).getName(), (Object) "全部")) {
                arrayList.add(obj);
            }
        }
        for (AiQuCategoryModel aiQuCategoryModel : arrayList) {
            View R8 = m38794R();
            View second_categories2 = R8 == null ? null : R8.findViewById(C5413R.C5417id.second_categories);
            Intrinsics.m3926b(second_categories2, "second_categories");
            m14356a((RadioGroup) second_categories2, aiQuCategoryModel.getName(), String.valueOf(aiQuCategoryModel.getId()), new AiQuCategoryListFragment$initCategory$9$1(this));
            this.f29287ma.put(String.valueOf(aiQuCategoryModel.getId()), aiQuCategoryModel.getName());
        }
    }

    /* renamed from: a */
    public final int m14356a(RadioGroup radioGroup, String str, final String str2, final Function1<? super String, Unit> function1) {
        RadioButton radioButton = new RadioButton(m38810Ea());
        radioButton.setBackgroundResource(R.drawable.ai_qu_category_selector);
        radioButton.setButtonDrawable((Drawable) null);
        radioButton.setId(View.generateViewId());
        radioButton.setText(str);
        radioButton.setTextSize(14.0f);
        radioButton.setTextColor(m38807G().getColor(R.color.white));
        radioButton.setLayoutParams(new RadioGroup.LayoutParams(-2, -2));
        int i = this.f29283ia;
        int i2 = this.f29284ja;
        radioButton.setPadding(i, i2, i, i2);
        radioButton.setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.a.a.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AiQuCategoryListFragment.m14345a(Function1.this, str2, view);
            }
        });
        radioGroup.addView(radioButton);
        return radioButton.getId();
    }

    /* renamed from: a */
    public static final void m14345a(Function1 onRBClick, String actionId, View view) {
        Intrinsics.m3923c(onRBClick, "$onRBClick");
        Intrinsics.m3923c(actionId, "$actionId");
        onRBClick.mo238a(actionId);
    }

    /* renamed from: a */
    public final void m14357a(int i, List<AiQuVideoModel> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (true) {
            boolean z = true;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((AiQuVideoModel) next).getVideo_url() == null) {
                z = false;
            }
            if (z) {
                arrayList.add(next);
            }
        }
        if (i == 1) {
            AiQuVideoAdapter aiQuVideoAdapter = this.f29280fa;
            if (aiQuVideoAdapter != null) {
                aiQuVideoAdapter.m31976b(arrayList);
            } else {
                Intrinsics.m3918f("categoryAdapter");
                throw null;
            }
        } else {
            AiQuVideoAdapter aiQuVideoAdapter2 = this.f29280fa;
            if (aiQuVideoAdapter2 != null) {
                aiQuVideoAdapter2.m31986a((Collection) arrayList);
            } else {
                Intrinsics.m3918f("categoryAdapter");
                throw null;
            }
        }
        this.f29281ga = i;
    }
}

package com.niming.weipa.p298ui.focus_on.widget;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.SizeUtils;
import com.chad.library.adapter.base.BaseBinderAdapter;
import com.lxj.xpopup.impl.PartShadowPopupView;
import com.niming.weipa.C5205R;
import com.niming.weipa.model.LabelModel;
import com.niming.weipa.p298ui.focus_on.AllCategoriesFragment;
import com.niming.weipa.utils.C6545i;
import com.wechat.gogogo_0423.R;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: CategoriesPopupView.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\"\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bj\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n`\u000b¢\u0006\u0002\u0010\fJ4\u00105\u001a\u00020\u00182\"\u00106\u001a\u001e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u001e0\bj\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u001e`\u000b2\u0006\u00107\u001a\u00020\u001eH\u0002J\b\u00108\u001a\u00020\tH\u0014J\u0010\u00109\u001a\u00020\u00182\u0006\u0010:\u001a\u00020;H\u0002J\b\u0010<\u001a\u00020\u0018H\u0002J\b\u0010=\u001a\u00020\u0018H\u0002J\b\u0010>\u001a\u00020\u0018H\u0014JZ\u0010?\u001a\u00020\u00182R\u0010\u0013\u001aN\u0012/\u0012-\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bj\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n`\u000b¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\u00180\u0014R\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012Rh\u0010\u0013\u001aP\u0012/\u0012-\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bj\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n`\u000b¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR6\u0010\u001d\u001a\u001e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u001e0\bj\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u001e`\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R6\u0010#\u001a\u001e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u001e0\bj\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u001e`\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010 \"\u0004\b%\u0010\"R6\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bj\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n`\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010 \"\u0004\b'\u0010\"R\u001a\u0010(\u001a\u00020)X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R6\u00102\u001a\u001e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u001e0\bj\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u001e`\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010 \"\u0004\b4\u0010\"¨\u0006@"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/widget/CategoriesPopupView;", "Lcom/lxj/xpopup/impl/PartShadowPopupView;", "context", "Landroid/content/Context;", "videoTypeList", "", "Lcom/niming/weipa/model/LabelModel;", "stateMap", "Ljava/util/HashMap;", "", "Lcom/niming/weipa/ui/focus_on/AllCategoriesFragment$Selected;", "Lkotlin/collections/HashMap;", "(Landroid/content/Context;Ljava/util/List;Ljava/util/HashMap;)V", "chooseVideoTitle", "", "getChooseVideoTitle", "()Ljava/lang/String;", "setChooseVideoTitle", "(Ljava/lang/String;)V", "methond", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "videoTitle", "", "getMethond", "()Lkotlin/jvm/functions/Function2;", "setMethond", "(Lkotlin/jvm/functions/Function2;)V", "payTypeMap", "Landroid/view/View;", "getPayTypeMap", "()Ljava/util/HashMap;", "setPayTypeMap", "(Ljava/util/HashMap;)V", "rankMap", "getRankMap", "setRankMap", "getStateMap", "setStateMap", "topHeaderAdapter", "Lcom/chad/library/adapter/base/BaseBinderAdapter;", "getTopHeaderAdapter", "()Lcom/chad/library/adapter/base/BaseBinderAdapter;", "setTopHeaderAdapter", "(Lcom/chad/library/adapter/base/BaseBinderAdapter;)V", "getVideoTypeList", "()Ljava/util/List;", "setVideoTypeList", "(Ljava/util/List;)V", "videoTypeMap", "getVideoTypeMap", "setVideoTypeMap", "chooseLabel", "map", "view", "getImplLayoutId", "initHeaderTab", "rvHeader", "Landroidx/recyclerview/widget/RecyclerView;", "initHotAndIsLong", "initMap", "onCreate", "setOnClickListener", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.widget.CategoriesPopupView */
/* loaded from: classes2.dex */
public final class CategoriesPopupView extends PartShadowPopupView {
    @Nullable

    /* renamed from: q */
    private Function2<? super HashMap<Integer, AllCategoriesFragment.C5462b>, ? super String, Unit> f30315q;
    @NotNull

    /* renamed from: v */
    private List<? extends LabelModel> f30320v;
    @NotNull

    /* renamed from: w */
    private HashMap<Integer, AllCategoriesFragment.C5462b> f30321w;

    /* renamed from: x */
    private HashMap f30322x;
    @NotNull

    /* renamed from: p */
    private BaseBinderAdapter f30314p = new BaseBinderAdapter(null, 1, null);
    @NotNull

    /* renamed from: r */
    private String f30316r = "";
    @NotNull

    /* renamed from: s */
    private HashMap<Integer, View> f30317s = new HashMap<>();
    @NotNull

    /* renamed from: t */
    private HashMap<Integer, View> f30318t = new HashMap<>();
    @NotNull

    /* renamed from: u */
    private HashMap<Integer, View> f30319u = new HashMap<>();

    /* renamed from: a */
    public View m9683a(int i) {
        if (this.f30322x == null) {
            this.f30322x = new HashMap();
        }
        View view = (View) this.f30322x.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f30322x.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R.layout.item_view_all_categories_header;
    }

    /* renamed from: v */
    public void m9679v() {
        HashMap hashMap = this.f30322x;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CategoriesPopupView.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.CategoriesPopupView$a */
    /* loaded from: classes2.dex */
    public static final class C5676a extends Lambda implements Function1<String, Unit> {
        C5676a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(String str) {
            m9676a(str);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m9676a(@NotNull String it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            CategoriesPopupView.this.setChooseVideoTitle(it);
            Function2<HashMap<Integer, AllCategoriesFragment.C5462b>, String, Unit> methond = CategoriesPopupView.this.getMethond();
            if (methond != null) {
                methond.invoke(CategoriesPopupView.this.getStateMap(), CategoriesPopupView.this.getChooseVideoTitle());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CategoriesPopupView.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.CategoriesPopupView$b */
    /* loaded from: classes2.dex */
    public static final class C5677b extends Lambda implements Function1<View, Unit> {
        C5677b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(View view) {
            m9675a(view);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m9675a(View it) {
            CategoriesPopupView categoriesPopupView = CategoriesPopupView.this;
            HashMap<Integer, View> rankMap = categoriesPopupView.getRankMap();
            Intrinsics.checkExpressionValueIsNotNull(it, "it");
            categoriesPopupView.m9680a(rankMap, it);
            Function2<HashMap<Integer, AllCategoriesFragment.C5462b>, String, Unit> methond = CategoriesPopupView.this.getMethond();
            if (methond != null) {
                methond.invoke(CategoriesPopupView.this.getStateMap(), CategoriesPopupView.this.getChooseVideoTitle());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CategoriesPopupView.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.CategoriesPopupView$c */
    /* loaded from: classes2.dex */
    public static final class C5678c extends Lambda implements Function1<View, Unit> {
        C5678c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(View view) {
            m9674a(view);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m9674a(View it) {
            CategoriesPopupView categoriesPopupView = CategoriesPopupView.this;
            HashMap<Integer, View> videoTypeMap = categoriesPopupView.getVideoTypeMap();
            Intrinsics.checkExpressionValueIsNotNull(it, "it");
            categoriesPopupView.m9680a(videoTypeMap, it);
            Function2<HashMap<Integer, AllCategoriesFragment.C5462b>, String, Unit> methond = CategoriesPopupView.this.getMethond();
            if (methond != null) {
                methond.invoke(CategoriesPopupView.this.getStateMap(), CategoriesPopupView.this.getChooseVideoTitle());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CategoriesPopupView.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.CategoriesPopupView$d */
    /* loaded from: classes2.dex */
    public static final class C5679d extends Lambda implements Function1<View, Unit> {
        C5679d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(View view) {
            m9673a(view);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m9673a(View it) {
            CategoriesPopupView categoriesPopupView = CategoriesPopupView.this;
            HashMap<Integer, View> payTypeMap = categoriesPopupView.getPayTypeMap();
            Intrinsics.checkExpressionValueIsNotNull(it, "it");
            categoriesPopupView.m9680a(payTypeMap, it);
            Function2<HashMap<Integer, AllCategoriesFragment.C5462b>, String, Unit> methond = CategoriesPopupView.this.getMethond();
            if (methond != null) {
                methond.invoke(CategoriesPopupView.this.getStateMap(), CategoriesPopupView.this.getChooseVideoTitle());
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CategoriesPopupView(@NotNull Context context, @NotNull List<? extends LabelModel> videoTypeList, @NotNull HashMap<Integer, AllCategoriesFragment.C5462b> stateMap) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(videoTypeList, "videoTypeList");
        Intrinsics.checkParameterIsNotNull(stateMap, "stateMap");
        this.f30320v = videoTypeList;
        this.f30321w = stateMap;
    }

    @NotNull
    public final HashMap<Integer, AllCategoriesFragment.C5462b> getStateMap() {
        return this.f30321w;
    }

    @NotNull
    public final List<LabelModel> getVideoTypeList() {
        return this.f30320v;
    }

    public final void setStateMap(@NotNull HashMap<Integer, AllCategoriesFragment.C5462b> hashMap) {
        Intrinsics.checkParameterIsNotNull(hashMap, "<set-?>");
        this.f30321w = hashMap;
    }

    public final void setVideoTypeList(@NotNull List<? extends LabelModel> list) {
        Intrinsics.checkParameterIsNotNull(list, "<set-?>");
        this.f30320v = list;
    }

    @NotNull
    public final BaseBinderAdapter getTopHeaderAdapter() {
        return this.f30314p;
    }

    public final void setTopHeaderAdapter(@NotNull BaseBinderAdapter aVar) {
        Intrinsics.checkParameterIsNotNull(aVar, "<set-?>");
        this.f30314p = aVar;
    }

    @Nullable
    public final Function2<HashMap<Integer, AllCategoriesFragment.C5462b>, String, Unit> getMethond() {
        return this.f30315q;
    }

    public final void setMethond(@Nullable Function2<? super HashMap<Integer, AllCategoriesFragment.C5462b>, ? super String, Unit> function2) {
        this.f30315q = function2;
    }

    @NotNull
    public final String getChooseVideoTitle() {
        return this.f30316r;
    }

    public final void setChooseVideoTitle(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.f30316r = str;
    }

    @NotNull
    public final HashMap<Integer, View> getRankMap() {
        return this.f30317s;
    }

    public final void setRankMap(@NotNull HashMap<Integer, View> hashMap) {
        Intrinsics.checkParameterIsNotNull(hashMap, "<set-?>");
        this.f30317s = hashMap;
    }

    @NotNull
    public final HashMap<Integer, View> getVideoTypeMap() {
        return this.f30318t;
    }

    public final void setVideoTypeMap(@NotNull HashMap<Integer, View> hashMap) {
        Intrinsics.checkParameterIsNotNull(hashMap, "<set-?>");
        this.f30318t = hashMap;
    }

    @NotNull
    public final HashMap<Integer, View> getPayTypeMap() {
        return this.f30319u;
    }

    public final void setPayTypeMap(@NotNull HashMap<Integer, View> hashMap) {
        Intrinsics.checkParameterIsNotNull(hashMap, "<set-?>");
        this.f30319u = hashMap;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: k */
    public void mo7160k() {
        super.mo7160k();
        m9678w();
        RecyclerView rvHeader = (RecyclerView) m9683a(C5205R.C5207id.rvHeader);
        Intrinsics.checkExpressionValueIsNotNull(rvHeader, "rvHeader");
        m9682a(rvHeader);
        m9677x();
        ((ConstraintLayout) m9683a(C5205R.C5207id.clRoot)).setPadding(SizeUtils.m30309a(17.0f), 0, SizeUtils.m30309a(17.0f), 0);
    }

    /* renamed from: w */
    private final void m9678w() {
        TextView tvComprehensiveRanking = (TextView) m9683a(C5205R.C5207id.tvComprehensiveRanking);
        Intrinsics.checkExpressionValueIsNotNull(tvComprehensiveRanking, "tvComprehensiveRanking");
        Integer valueOf = Integer.valueOf(tvComprehensiveRanking.getId());
        TextView tvComprehensiveRanking2 = (TextView) m9683a(C5205R.C5207id.tvComprehensiveRanking);
        Intrinsics.checkExpressionValueIsNotNull(tvComprehensiveRanking2, "tvComprehensiveRanking");
        this.f30317s.put(valueOf, tvComprehensiveRanking2);
        TextView tvPlayMost = (TextView) m9683a(C5205R.C5207id.tvPlayMost);
        Intrinsics.checkExpressionValueIsNotNull(tvPlayMost, "tvPlayMost");
        Integer valueOf2 = Integer.valueOf(tvPlayMost.getId());
        TextView tvPlayMost2 = (TextView) m9683a(C5205R.C5207id.tvPlayMost);
        Intrinsics.checkExpressionValueIsNotNull(tvPlayMost2, "tvPlayMost");
        this.f30317s.put(valueOf2, tvPlayMost2);
        TextView tvLikeMost = (TextView) m9683a(C5205R.C5207id.tvLikeMost);
        Intrinsics.checkExpressionValueIsNotNull(tvLikeMost, "tvLikeMost");
        Integer valueOf3 = Integer.valueOf(tvLikeMost.getId());
        TextView tvLikeMost2 = (TextView) m9683a(C5205R.C5207id.tvLikeMost);
        Intrinsics.checkExpressionValueIsNotNull(tvLikeMost2, "tvLikeMost");
        this.f30317s.put(valueOf3, tvLikeMost2);
        TextView tvLatest = (TextView) m9683a(C5205R.C5207id.tvLatest);
        Intrinsics.checkExpressionValueIsNotNull(tvLatest, "tvLatest");
        Integer valueOf4 = Integer.valueOf(tvLatest.getId());
        TextView tvLatest2 = (TextView) m9683a(C5205R.C5207id.tvLatest);
        Intrinsics.checkExpressionValueIsNotNull(tvLatest2, "tvLatest");
        this.f30317s.put(valueOf4, tvLatest2);
        TextView tvAllVideo = (TextView) m9683a(C5205R.C5207id.tvAllVideo);
        Intrinsics.checkExpressionValueIsNotNull(tvAllVideo, "tvAllVideo");
        Integer valueOf5 = Integer.valueOf(tvAllVideo.getId());
        TextView tvAllVideo2 = (TextView) m9683a(C5205R.C5207id.tvAllVideo);
        Intrinsics.checkExpressionValueIsNotNull(tvAllVideo2, "tvAllVideo");
        this.f30318t.put(valueOf5, tvAllVideo2);
        TextView tvLongVideo = (TextView) m9683a(C5205R.C5207id.tvLongVideo);
        Intrinsics.checkExpressionValueIsNotNull(tvLongVideo, "tvLongVideo");
        Integer valueOf6 = Integer.valueOf(tvLongVideo.getId());
        TextView tvLongVideo2 = (TextView) m9683a(C5205R.C5207id.tvLongVideo);
        Intrinsics.checkExpressionValueIsNotNull(tvLongVideo2, "tvLongVideo");
        this.f30318t.put(valueOf6, tvLongVideo2);
        TextView tvShortVideo = (TextView) m9683a(C5205R.C5207id.tvShortVideo);
        Intrinsics.checkExpressionValueIsNotNull(tvShortVideo, "tvShortVideo");
        Integer valueOf7 = Integer.valueOf(tvShortVideo.getId());
        TextView tvShortVideo2 = (TextView) m9683a(C5205R.C5207id.tvShortVideo);
        Intrinsics.checkExpressionValueIsNotNull(tvShortVideo2, "tvShortVideo");
        this.f30318t.put(valueOf7, tvShortVideo2);
        TextView tvPayType = (TextView) m9683a(C5205R.C5207id.tvPayType);
        Intrinsics.checkExpressionValueIsNotNull(tvPayType, "tvPayType");
        Integer valueOf8 = Integer.valueOf(tvPayType.getId());
        TextView tvPayType2 = (TextView) m9683a(C5205R.C5207id.tvPayType);
        Intrinsics.checkExpressionValueIsNotNull(tvPayType2, "tvPayType");
        this.f30319u.put(valueOf8, tvPayType2);
        TextView tvPayVip = (TextView) m9683a(C5205R.C5207id.tvPayVip);
        Intrinsics.checkExpressionValueIsNotNull(tvPayVip, "tvPayVip");
        Integer valueOf9 = Integer.valueOf(tvPayVip.getId());
        TextView tvPayVip2 = (TextView) m9683a(C5205R.C5207id.tvPayVip);
        Intrinsics.checkExpressionValueIsNotNull(tvPayVip2, "tvPayVip");
        this.f30319u.put(valueOf9, tvPayVip2);
        TextView tvPayDiamond = (TextView) m9683a(C5205R.C5207id.tvPayDiamond);
        Intrinsics.checkExpressionValueIsNotNull(tvPayDiamond, "tvPayDiamond");
        Integer valueOf10 = Integer.valueOf(tvPayDiamond.getId());
        TextView tvPayDiamond2 = (TextView) m9683a(C5205R.C5207id.tvPayDiamond);
        Intrinsics.checkExpressionValueIsNotNull(tvPayDiamond2, "tvPayDiamond");
        this.f30319u.put(valueOf10, tvPayDiamond2);
        TextView tvPayFree = (TextView) m9683a(C5205R.C5207id.tvPayFree);
        Intrinsics.checkExpressionValueIsNotNull(tvPayFree, "tvPayFree");
        Integer valueOf11 = Integer.valueOf(tvPayFree.getId());
        TextView tvPayFree2 = (TextView) m9683a(C5205R.C5207id.tvPayFree);
        Intrinsics.checkExpressionValueIsNotNull(tvPayFree2, "tvPayFree");
        this.f30319u.put(valueOf11, tvPayFree2);
        for (Map.Entry<Integer, AllCategoriesFragment.C5462b> entry : this.f30321w.entrySet()) {
            View view = this.f30317s.get(entry.getKey());
            if (view != null) {
                view.setSelected(entry.getValue().m10545a());
            }
            View view2 = this.f30317s.get(entry.getKey());
            if (view2 != null) {
                view2.setTag(entry.getValue().m10539b());
            }
            View view3 = this.f30318t.get(entry.getKey());
            if (view3 != null) {
                view3.setSelected(entry.getValue().m10545a());
            }
            View view4 = this.f30318t.get(entry.getKey());
            if (view4 != null) {
                view4.setTag(entry.getValue().m10539b());
            }
            View view5 = this.f30319u.get(entry.getKey());
            if (view5 != null) {
                view5.setSelected(entry.getValue().m10545a());
            }
            View view6 = this.f30319u.get(entry.getKey());
            if (view6 != null) {
                view6.setTag(entry.getValue().m10539b());
            }
        }
    }

    /* renamed from: x */
    private final void m9677x() {
        LinearLayout llRankType = (LinearLayout) m9683a(C5205R.C5207id.llRankType);
        Intrinsics.checkExpressionValueIsNotNull(llRankType, "llRankType");
        int childCount = llRankType.getChildCount();
        for (int i = 0; i < childCount; i++) {
            C6545i.m6557a(((LinearLayout) m9683a(C5205R.C5207id.llRankType)).getChildAt(i), 0L, new C5677b(), 1, null);
        }
        LinearLayout llVideoType = (LinearLayout) m9683a(C5205R.C5207id.llVideoType);
        Intrinsics.checkExpressionValueIsNotNull(llVideoType, "llVideoType");
        int childCount2 = llVideoType.getChildCount();
        for (int i2 = 0; i2 < childCount2; i2++) {
            C6545i.m6557a(((LinearLayout) m9683a(C5205R.C5207id.llVideoType)).getChildAt(i2), 0L, new C5678c(), 1, null);
        }
        LinearLayout llHotContainer = (LinearLayout) m9683a(C5205R.C5207id.llHotContainer);
        Intrinsics.checkExpressionValueIsNotNull(llHotContainer, "llHotContainer");
        int childCount3 = llHotContainer.getChildCount();
        for (int i3 = 0; i3 < childCount3; i3++) {
            C6545i.m6557a(((LinearLayout) m9683a(C5205R.C5207id.llHotContainer)).getChildAt(i3), 0L, new C5679d(), 1, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m9680a(HashMap<Integer, View> hashMap, View view) {
        for (Map.Entry<Integer, View> entry : hashMap.entrySet()) {
            boolean z = entry.getKey().intValue() == view.getId();
            entry.getValue().setSelected(z);
            AllCategoriesFragment.C5462b bVar = this.f30321w.get(entry.getKey());
            if (bVar != null) {
                bVar.m10541a(z);
            }
        }
    }

    /* renamed from: a */
    private final void m9682a(RecyclerView recyclerView) {
        recyclerView.setAdapter(this.f30314p);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        CategoriesLabelItem eVar = new CategoriesLabelItem();
        eVar.m9459b(new C5676a());
        this.f30314p.m27167a(LabelModel.class, eVar, (DiffUtil.AbstractC1018e) null);
        this.f30314p.mo27079b((Collection) this.f30320v);
        for (LabelModel labelModel : this.f30320v) {
            if (labelModel.isSelected()) {
                String title = labelModel.getTitle();
                Intrinsics.checkExpressionValueIsNotNull(title, "it.title");
                this.f30316r = title;
            }
        }
    }

    public final void setOnClickListener(@NotNull Function2<? super HashMap<Integer, AllCategoriesFragment.C5462b>, ? super String, Unit> methond) {
        Intrinsics.checkParameterIsNotNull(methond, "methond");
        this.f30315q = methond;
    }
}

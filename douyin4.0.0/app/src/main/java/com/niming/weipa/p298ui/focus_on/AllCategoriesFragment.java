package com.niming.weipa.p298ui.focus_on;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.alipay.sdk.util.C1708j;
import com.alipay.sdk.widget.C1721d;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.SizeUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.chad.library.adapter.base.BaseBinderAdapter;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.core.BasePopupView;
import com.lxj.xpopup.p276b.SimpleCallback;
import com.lzy.okgo.model.Progress;
import com.niming.baseadapter.BaseAdapter;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.C5132b;
import com.niming.framework.p291a.JSONUtil;
import com.niming.framework.widget.TitleView;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.C5205R;
import com.niming.weipa.base.AbstractC5212a;
import com.niming.weipa.model.Ad2;
import com.niming.weipa.model.LabelModel;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.focus_on.activity.VideoDetailActivity;
import com.niming.weipa.p298ui.focus_on.widget.CategoriesLabelItem;
import com.niming.weipa.p298ui.focus_on.widget.CategoriesPopupView;
import com.niming.weipa.p298ui.profile.adapter.ProfileLikeOrUnLockAdapter;
import com.niming.weipa.utils.ActivityJumpUtil;
import com.niming.weipa.utils.C6545i;
import com.niming.weipa.utils.CommonExt;
import com.niming.weipa.utils.MyAppUtil;
import com.niming.weipa.widget.SpaceViewItemLine;
import com.niming.weipa.widget.TipView;
import com.scwang.smartrefresh.layout.p317a.RefreshLayout;
import com.scwang.smartrefresh.layout.p318b.AbstractC6691b;
import com.scwang.smartrefresh.layout.p318b.OnRefreshListener;
import com.wechat.gogogo_0423.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: AllCategoriesFragment.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u0097\u00012\u00020\u0001:\u0004\u0097\u0001\u0098\u0001B\u0005¢\u0006\u0002\u0010\u0002J4\u0010v\u001a\u00020w2\"\u0010x\u001a\u001e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\n00j\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\n`12\u0006\u0010y\u001a\u00020\nH\u0002J\b\u0010z\u001a\u00020\u0010H\u0016J\u0010\u0010{\u001a\u00020w2\u0006\u0010<\u001a\u00020=H\u0002J\b\u0010|\u001a\u00020wH\u0002J\b\u0010}\u001a\u00020wH\u0002J\b\u0010~\u001a\u00020wH\u0002J\b\u0010\u007f\u001a\u00020wH\u0002J\t\u0010\u0080\u0001\u001a\u00020wH\u0002J\t\u0010\u0081\u0001\u001a\u00020wH\u0002J\t\u0010\u0082\u0001\u001a\u00020wH\u0002J-\u0010\u0083\u0001\u001a\u00020w2\"\u0010B\u001a\u001e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020C00j\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020C`1H\u0002J\u0013\u0010\u0084\u0001\u001a\u00020w2\b\u0010y\u001a\u0004\u0018\u00010\nH\u0016J\u0014\u0010\u0085\u0001\u001a\u00020w2\t\u0010\u0086\u0001\u001a\u0004\u0018\u00010\nH\u0016JT\u0010\u0087\u0001\u001a\u00020w2\u001b\u0010\u0088\u0001\u001a\u0016\u0012\u0005\u0012\u00030\u008a\u00010\u0089\u0001j\n\u0012\u0005\u0012\u00030\u008a\u0001`\u008b\u00012\u001b\u0010\u008c\u0001\u001a\u0016\u0012\u0005\u0012\u00030\u008a\u00010\u0089\u0001j\n\u0012\u0005\u0012\u00030\u008a\u0001`\u008b\u00012\u000f\u0010\u008d\u0001\u001a\n\u0012\u0005\u0012\u00030\u008f\u00010\u008e\u0001H\u0002J\t\u0010\u0090\u0001\u001a\u00020wH\u0002J\u0014\u0010\u0091\u0001\u001a\u00020w2\t\b\u0002\u0010\u0092\u0001\u001a\u00020\u0016H\u0002J)\u0010\u0093\u0001\u001a\u00020w2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010,\u001a\u00020\u001b2\u0006\u0010F\u001a\u00020\u00102\u0006\u00106\u001a\u00020\u001bH\u0002J/\u0010\u0094\u0001\u001a\u00020w2\u0007\u0010\u0086\u0001\u001a\u00020\n2\u001b\u0010\u0095\u0001\u001a\u0016\u0012\u0005\u0012\u00030\u0096\u00010\u0089\u0001j\n\u0012\u0005\u0012\u00030\u0096\u0001`\u008b\u0001H\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\u00020\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001a\u0010\u001f\u001a\u00020 X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001a\u0010%\u001a\u00020 X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\"\"\u0004\b'\u0010$R\u001a\u0010(\u001a\u00020 X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\"\"\u0004\b*\u0010$R\u000e\u0010+\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010,\u001a\u00020\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u001c\"\u0004\b.\u0010\u001eR6\u0010/\u001a\u001e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\n00j\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\n`1X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u001a\u00106\u001a\u00020\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010\u001c\"\u0004\b8\u0010\u001eR6\u00109\u001a\u001e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\n00j\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\n`1X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u00103\"\u0004\b;\u00105R\u001a\u0010<\u001a\u00020=X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR6\u0010B\u001a\u001e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020C00j\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020C`1X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u00103\"\u0004\bE\u00105R\u001a\u0010F\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010\u0012\"\u0004\bH\u0010\u0014R\u001a\u0010I\u001a\u00020JX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\u001a\u0010O\u001a\u00020PX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR\u001a\u0010U\u001a\u00020PX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\bV\u0010R\"\u0004\bW\u0010TR\u001a\u0010X\u001a\u00020PX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\bY\u0010R\"\u0004\bZ\u0010TR\u001a\u0010[\u001a\u00020PX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\\\u0010R\"\u0004\b]\u0010TR\u001a\u0010^\u001a\u00020PX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b_\u0010R\"\u0004\b`\u0010TR\u001a\u0010a\u001a\u00020PX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\bb\u0010R\"\u0004\bc\u0010TR\u001a\u0010d\u001a\u00020PX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\be\u0010R\"\u0004\bf\u0010TR\u001a\u0010g\u001a\u00020PX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\bh\u0010R\"\u0004\bi\u0010TR\u001a\u0010j\u001a\u00020PX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\bk\u0010R\"\u0004\bl\u0010TR\u001a\u0010m\u001a\u00020PX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\bn\u0010R\"\u0004\bo\u0010TR\u001a\u0010p\u001a\u00020PX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\bq\u0010R\"\u0004\br\u0010TR6\u0010s\u001a\u001e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\n00j\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\n`1X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bt\u00103\"\u0004\bu\u00105¨\u0006\u0099\u0001"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/AllCategoriesFragment;", "Lcom/niming/weipa/base/BaseFragment;", "()V", "adapter", "Lcom/niming/weipa/ui/profile/adapter/ProfileLikeOrUnLockAdapter;", "getAdapter", "()Lcom/niming/weipa/ui/profile/adapter/ProfileLikeOrUnLockAdapter;", "setAdapter", "(Lcom/niming/weipa/ui/profile/adapter/ProfileLikeOrUnLockAdapter;)V", "headerView", "Landroid/view/View;", "getHeaderView", "()Landroid/view/View;", "setHeaderView", "(Landroid/view/View;)V", "headerViewHeight", "", "getHeaderViewHeight", "()I", "setHeaderViewHeight", "(I)V", "isShowTitle", "", "()Z", "setShowTitle", "(Z)V", "is_long", "", "()Ljava/lang/String;", "set_long", "(Ljava/lang/String;)V", "llHotContainer", "Landroid/widget/LinearLayout;", "getLlHotContainer", "()Landroid/widget/LinearLayout;", "setLlHotContainer", "(Landroid/widget/LinearLayout;)V", "llRankType", "getLlRankType", "setLlRankType", "llVideoType", "getLlVideoType", "setLlVideoType", "num", "order_key", "getOrder_key", "setOrder_key", "payTypeMap", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "getPayTypeMap", "()Ljava/util/HashMap;", "setPayTypeMap", "(Ljava/util/HashMap;)V", "paytype", "getPaytype", "setPaytype", "rankMap", "getRankMap", "setRankMap", "rvHeader", "Landroidx/recyclerview/widget/RecyclerView;", "getRvHeader", "()Landroidx/recyclerview/widget/RecyclerView;", "setRvHeader", "(Landroidx/recyclerview/widget/RecyclerView;)V", "stateMap", "Lcom/niming/weipa/ui/focus_on/AllCategoriesFragment$Selected;", "getStateMap", "setStateMap", "tag_id", "getTag_id", "setTag_id", "topHeaderAdapter", "Lcom/chad/library/adapter/base/BaseBinderAdapter;", "getTopHeaderAdapter", "()Lcom/chad/library/adapter/base/BaseBinderAdapter;", "setTopHeaderAdapter", "(Lcom/chad/library/adapter/base/BaseBinderAdapter;)V", "tvAllVideo", "Landroid/widget/TextView;", "getTvAllVideo", "()Landroid/widget/TextView;", "setTvAllVideo", "(Landroid/widget/TextView;)V", "tvComprehensiveRanking", "getTvComprehensiveRanking", "setTvComprehensiveRanking", "tvLatest", "getTvLatest", "setTvLatest", "tvLikeMost", "getTvLikeMost", "setTvLikeMost", "tvLongVideo", "getTvLongVideo", "setTvLongVideo", "tvPayDiamond", "getTvPayDiamond", "setTvPayDiamond", "tvPayFree", "getTvPayFree", "setTvPayFree", "tvPayType", "getTvPayType", "setTvPayType", "tvPayVip", "getTvPayVip", "setTvPayVip", "tvPlayMost", "getTvPlayMost", "setTvPlayMost", "tvShortVideo", "getTvShortVideo", "setTvShortVideo", "videoTypeMap", "getVideoTypeMap", "setVideoTypeMap", "chooseLabel", "", "map", "view", "getViewRes", "initHeaderTab", "initLabel", "initMap", "initRecyclerView", "initRefreshLayout", "initRvHeaderView", "initTitle", "initUI", "initVideoTypeState", "initView", "onClick", "v", "optionData", "itemData", "Ljava/util/ArrayList;", "Lcom/niming/weipa/model/VideoInfo2;", "Lkotlin/collections/ArrayList;", "dataList", "ad2List", "", "Lcom/niming/weipa/model/Ad2;", "searchTagHot", "searchVideo", "showLoading", "searchVideoList", "showPartShadow", "videoTypeList", "Lcom/niming/weipa/model/LabelModel;", "Companion", "Selected", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.a  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class AllCategoriesFragment extends AbstractC5212a {

    /* renamed from: z */
    public static final C5461a f29830z = new C5461a(null);
    @Nullable

    /* renamed from: B */
    private ProfileLikeOrUnLockAdapter f29832B;

    /* renamed from: C */
    private int f29833C;

    /* renamed from: M */
    private int f29843M;

    /* renamed from: N */
    private HashMap f29844N;
    @NotNull

    /* renamed from: j */
    public View f29845j;
    @NotNull

    /* renamed from: k */
    public RecyclerView f29846k;
    @NotNull

    /* renamed from: l */
    public LinearLayout f29847l;
    @NotNull

    /* renamed from: m */
    public TextView f29848m;
    @NotNull

    /* renamed from: n */
    public TextView f29849n;
    @NotNull

    /* renamed from: o */
    public TextView f29850o;
    @NotNull

    /* renamed from: p */
    public TextView f29851p;
    @NotNull

    /* renamed from: q */
    public LinearLayout f29852q;
    @NotNull

    /* renamed from: r */
    public TextView f29853r;
    @NotNull

    /* renamed from: s */
    public TextView f29854s;
    @NotNull

    /* renamed from: t */
    public TextView f29855t;
    @NotNull

    /* renamed from: u */
    public LinearLayout f29856u;
    @NotNull

    /* renamed from: v */
    public TextView f29857v;
    @NotNull

    /* renamed from: w */
    public TextView f29858w;
    @NotNull

    /* renamed from: x */
    public TextView f29859x;
    @NotNull

    /* renamed from: y */
    public TextView f29860y;
    @NotNull

    /* renamed from: A */
    private BaseBinderAdapter f29831A = new BaseBinderAdapter(null, 1, null);
    @NotNull

    /* renamed from: D */
    private HashMap<Integer, View> f29834D = new HashMap<>();
    @NotNull

    /* renamed from: E */
    private HashMap<Integer, View> f29835E = new HashMap<>();
    @NotNull

    /* renamed from: F */
    private HashMap<Integer, View> f29836F = new HashMap<>();
    @NotNull

    /* renamed from: G */
    private HashMap<Integer, C5462b> f29837G = new HashMap<>();

    /* renamed from: H */
    private boolean f29838H = true;
    @NotNull

    /* renamed from: I */
    private String f29839I = "";
    @NotNull

    /* renamed from: J */
    private String f29840J = "";

    /* renamed from: K */
    private int f29841K = -1;
    @NotNull

    /* renamed from: L */
    private String f29842L = "";

    /* renamed from: T */
    public void m10612T() {
        HashMap hashMap = this.f29844N;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* renamed from: c */
    public View m10574c(int i) {
        if (this.f29844N == null) {
            this.f29844N = new HashMap();
        }
        View view = (View) this.f29844N.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f29844N.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.framework.base.IFragment
    /* renamed from: i */
    public int mo6927i() {
        return R.layout.fragment_all_categories;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View view) {
    }

    @Override // com.niming.weipa.base.AbstractC5212a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        m10612T();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AllCategoriesFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.a$c */
    /* loaded from: classes2.dex */
    public static final class C5463c extends Lambda implements Function1<String, Unit> {
        C5463c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(String str) {
            m10534a(str);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m10534a(@NotNull String it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            AllCategoriesFragment.this.f29122h = 1;
            AllCategoriesFragment.this.m10564d(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AllCategoriesFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.a$h */
    /* loaded from: classes2.dex */
    public static final class C5468h extends Lambda implements Function1<View, Unit> {
        C5468h() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(View view) {
            m10533a(view);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m10533a(View it) {
            AllCategoriesFragment aVar = AllCategoriesFragment.this;
            HashMap<Integer, View> v = aVar.m10551v();
            Intrinsics.checkExpressionValueIsNotNull(it, "it");
            aVar.m10586a(v, it);
            AllCategoriesFragment.this.f29122h = 1;
            AllCategoriesFragment.this.m10564d(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AllCategoriesFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.a$i */
    /* loaded from: classes2.dex */
    public static final class C5469i extends Lambda implements Function1<View, Unit> {
        C5469i() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(View view) {
            m10532a(view);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m10532a(View it) {
            AllCategoriesFragment aVar = AllCategoriesFragment.this;
            HashMap<Integer, View> w = aVar.m10550w();
            Intrinsics.checkExpressionValueIsNotNull(it, "it");
            aVar.m10586a(w, it);
            AllCategoriesFragment.this.f29122h = 1;
            AllCategoriesFragment.this.m10564d(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AllCategoriesFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.a$j */
    /* loaded from: classes2.dex */
    public static final class C5470j extends Lambda implements Function1<View, Unit> {
        C5470j() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(View view) {
            m10531a(view);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m10531a(View it) {
            AllCategoriesFragment aVar = AllCategoriesFragment.this;
            HashMap<Integer, View> x = aVar.m10549x();
            Intrinsics.checkExpressionValueIsNotNull(it, "it");
            aVar.m10586a(x, it);
            AllCategoriesFragment.this.f29122h = 1;
            AllCategoriesFragment.this.m10564d(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AllCategoriesFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\"\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u00062\u0006\u0010\u0007\u001a\u00020\bH\n¢\u0006\u0002\b\t"}, m3940d2 = {"<anonymous>", "", "stateMap", "Ljava/util/HashMap;", "", "Lcom/niming/weipa/ui/focus_on/AllCategoriesFragment$Selected;", "Lkotlin/collections/HashMap;", "videoTitle", "", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.a$n */
    /* loaded from: classes2.dex */
    public static final class C5474n extends Lambda implements Function2<HashMap<Integer, C5462b>, String, Unit> {
        final /* synthetic */ Ref.ObjectRef $popupView;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5474n(Ref.ObjectRef objectRef) {
            super(2);
            this.$popupView = objectRef;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* synthetic */ Unit invoke(HashMap<Integer, C5462b> hashMap, String str) {
            m10530a(hashMap, str);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m10530a(@NotNull HashMap<Integer, C5462b> stateMap, @NotNull String videoTitle) {
            Intrinsics.checkParameterIsNotNull(stateMap, "stateMap");
            Intrinsics.checkParameterIsNotNull(videoTitle, "videoTitle");
            AllCategoriesFragment.this.m10562e(stateMap);
            List<Object> b = AllCategoriesFragment.this.m10555r().m27247b();
            if (b != null) {
                for (LabelModel labelModel : (ArrayList) b) {
                    labelModel.setSelected(Intrinsics.areEqual(labelModel.getTitle(), videoTitle));
                }
                AllCategoriesFragment.this.m10555r().notifyDataSetChanged();
                AllCategoriesFragment.this.f29122h = 1;
                AllCategoriesFragment.this.m10564d(true);
                ((CategoriesPopupView) this.$popupView.element).mo6285n();
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.ArrayList<com.niming.weipa.model.LabelModel> /* = java.util.ArrayList<com.niming.weipa.model.LabelModel> */");
        }
    }

    /* renamed from: a */
    public final void m10600a(@NotNull BaseBinderAdapter aVar) {
        Intrinsics.checkParameterIsNotNull(aVar, "<set-?>");
        this.f29831A = aVar;
    }

    @NotNull
    /* renamed from: r */
    public final BaseBinderAdapter m10555r() {
        return this.f29831A;
    }

    /* renamed from: a */
    public final void m10590a(@Nullable ProfileLikeOrUnLockAdapter mVar) {
        this.f29832B = mVar;
    }

    @Nullable
    /* renamed from: s */
    public final ProfileLikeOrUnLockAdapter m10554s() {
        return this.f29832B;
    }

    /* renamed from: b */
    public final void m10582b(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "<set-?>");
        this.f29845j = view;
    }

    @NotNull
    /* renamed from: t */
    public final View m10553t() {
        View view = this.f29845j;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerView");
        }
        return view;
    }

    /* renamed from: a */
    public final void m10605a(int i) {
        this.f29833C = i;
    }

    /* renamed from: u */
    public final int m10552u() {
        return this.f29833C;
    }

    /* renamed from: a */
    public final void m10587a(@NotNull HashMap<Integer, View> hashMap) {
        Intrinsics.checkParameterIsNotNull(hashMap, "<set-?>");
        this.f29834D = hashMap;
    }

    @NotNull
    /* renamed from: v */
    public final HashMap<Integer, View> m10551v() {
        return this.f29834D;
    }

    /* renamed from: b */
    public final void m10575b(@NotNull HashMap<Integer, View> hashMap) {
        Intrinsics.checkParameterIsNotNull(hashMap, "<set-?>");
        this.f29835E = hashMap;
    }

    @NotNull
    /* renamed from: w */
    public final HashMap<Integer, View> m10550w() {
        return this.f29835E;
    }

    /* renamed from: c */
    public final void m10569c(@NotNull HashMap<Integer, View> hashMap) {
        Intrinsics.checkParameterIsNotNull(hashMap, "<set-?>");
        this.f29836F = hashMap;
    }

    @NotNull
    /* renamed from: x */
    public final HashMap<Integer, View> m10549x() {
        return this.f29836F;
    }

    /* renamed from: d */
    public final void m10565d(@NotNull HashMap<Integer, C5462b> hashMap) {
        Intrinsics.checkParameterIsNotNull(hashMap, "<set-?>");
        this.f29837G = hashMap;
    }

    @NotNull
    /* renamed from: y */
    public final HashMap<Integer, C5462b> m10548y() {
        return this.f29837G;
    }

    /* renamed from: c */
    public final void m10568c(boolean z) {
        this.f29838H = z;
    }

    /* renamed from: z */
    public final boolean m10547z() {
        return this.f29838H;
    }

    @NotNull
    /* renamed from: A */
    public final String m10631A() {
        return this.f29839I;
    }

    /* renamed from: b */
    public final void m10576b(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.f29839I = str;
    }

    @NotNull
    /* renamed from: B */
    public final String m10630B() {
        return this.f29840J;
    }

    /* renamed from: c */
    public final void m10570c(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.f29840J = str;
    }

    /* renamed from: C */
    public final int m10629C() {
        return this.f29841K;
    }

    /* renamed from: b */
    public final void m10583b(int i) {
        this.f29841K = i;
    }

    @NotNull
    /* renamed from: D */
    public final String m10628D() {
        return this.f29842L;
    }

    /* renamed from: d */
    public final void m10566d(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.f29842L = str;
    }

    /* compiled from: AllCategoriesFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0016\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J'\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u00032\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u001d"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/AllCategoriesFragment$Selected;", "", "selected", "", "value", "", "id", "", "(ZLjava/lang/String;I)V", "getId", "()I", "setId", "(I)V", "getSelected", "()Z", "setSelected", "(Z)V", "getValue", "()Ljava/lang/String;", "setValue", "(Ljava/lang/String;)V", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.a$b */
    /* loaded from: classes2.dex */
    public static final class C5462b {

        /* renamed from: a */
        private boolean f29861a;
        @NotNull

        /* renamed from: b */
        private String f29862b;

        /* renamed from: c */
        private int f29863c;

        @NotNull
        /* renamed from: a */
        public static /* synthetic */ C5462b m10543a(C5462b bVar, boolean z, String str, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z = bVar.f29861a;
            }
            if ((i2 & 2) != 0) {
                str = bVar.f29862b;
            }
            if ((i2 & 4) != 0) {
                i = bVar.f29863c;
            }
            return bVar.m10540a(z, str, i);
        }

        @NotNull
        /* renamed from: a */
        public final C5462b m10540a(boolean z, @NotNull String value, int i) {
            Intrinsics.checkParameterIsNotNull(value, "value");
            return new C5462b(z, value, i);
        }

        /* renamed from: d */
        public final boolean m10537d() {
            return this.f29861a;
        }

        @NotNull
        /* renamed from: e */
        public final String m10536e() {
            return this.f29862b;
        }

        public boolean equals(@Nullable Object obj) {
            if (this != obj) {
                if (obj instanceof C5462b) {
                    C5462b bVar = (C5462b) obj;
                    if ((this.f29861a == bVar.f29861a) && Intrinsics.areEqual(this.f29862b, bVar.f29862b)) {
                        if (this.f29863c == bVar.f29863c) {
                        }
                    }
                }
                return false;
            }
            return true;
        }

        /* renamed from: f */
        public final int m10535f() {
            return this.f29863c;
        }

        public int hashCode() {
            boolean z = this.f29861a;
            if (z) {
                z = true;
            }
            int i = z ? 1 : 0;
            int i2 = z ? 1 : 0;
            int i3 = i * 31;
            String str = this.f29862b;
            return ((i3 + (str != null ? str.hashCode() : 0)) * 31) + this.f29863c;
        }

        @NotNull
        public String toString() {
            return "Selected(selected=" + this.f29861a + ", value=" + this.f29862b + ", id=" + this.f29863c + ")";
        }

        public C5462b(boolean z, @NotNull String value, int i) {
            Intrinsics.checkParameterIsNotNull(value, "value");
            this.f29861a = z;
            this.f29862b = value;
            this.f29863c = i;
        }

        /* renamed from: a */
        public final void m10544a(int i) {
            this.f29863c = i;
        }

        /* renamed from: a */
        public final void m10542a(@NotNull String str) {
            Intrinsics.checkParameterIsNotNull(str, "<set-?>");
            this.f29862b = str;
        }

        /* renamed from: a */
        public final void m10541a(boolean z) {
            this.f29861a = z;
        }

        /* renamed from: a */
        public final boolean m10545a() {
            return this.f29861a;
        }

        @NotNull
        /* renamed from: b */
        public final String m10539b() {
            return this.f29862b;
        }

        /* renamed from: c */
        public final int m10538c() {
            return this.f29863c;
        }
    }

    /* compiled from: AllCategoriesFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/AllCategoriesFragment$Companion;", "", "()V", "newInstance", "Lcom/niming/weipa/ui/focus_on/AllCategoriesFragment;", "isShowTitle", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.a$a */
    /* loaded from: classes2.dex */
    public static final class C5461a {
        private C5461a() {
        }

        public /* synthetic */ C5461a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final AllCategoriesFragment m10546a(boolean z) {
            Bundle bundle = new Bundle();
            AllCategoriesFragment aVar = new AllCategoriesFragment();
            bundle.putBoolean("isShowTitle", z);
            aVar.setArguments(bundle);
            return aVar;
        }
    }

    @Override // com.niming.weipa.base.AbstractC5212a, com.niming.framework.base.IFragment
    /* renamed from: a */
    public void mo6934a(@Nullable View view) {
        super.mo6934a(view);
        Bundle arguments = getArguments();
        Boolean valueOf = arguments != null ? Boolean.valueOf(arguments.getBoolean("isShowTitle", true)) : null;
        if (valueOf == null) {
            Intrinsics.throwNpe();
        }
        this.f29838H = valueOf.booleanValue();
        setStatusLoading((XRefreshLayout) m10574c(C5205R.C5207id.refreshLayout));
        m10611U();
    }

    /* renamed from: U */
    private final void m10611U() {
        m10585aa();
        m10608X();
        ((TipView) m10574c(C5205R.C5207id.tvChoose)).setOnClickListener(new View$OnClickListenerC5471k());
        m10610V();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AllCategoriesFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.a$k */
    /* loaded from: classes2.dex */
    public static final class View$OnClickListenerC5471k implements View.OnClickListener {
        View$OnClickListenerC5471k() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            List<Object> b = AllCategoriesFragment.this.m10555r().m27247b();
            ArrayList a = CommonExt.m6539a(new LabelModel[0]);
            for (Object obj : b) {
                if (obj != null) {
                    a.add((LabelModel) obj);
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.model.LabelModel");
                }
            }
            AllCategoriesFragment aVar = AllCategoriesFragment.this;
            TitleView titleView = (TitleView) aVar.m10574c(C5205R.C5207id.titleView);
            Intrinsics.checkExpressionValueIsNotNull(titleView, "titleView");
            aVar.m10604a(titleView, a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AllCategoriesFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", C1721d.f11583g}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.a$f */
    /* loaded from: classes2.dex */
    public static final class C5466f implements OnRefreshListener {
        C5466f() {
        }

        @Override // com.scwang.smartrefresh.layout.p318b.OnRefreshListener
        /* renamed from: a_ */
        public final void mo5809a_(@NotNull RefreshLayout it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            AllCategoriesFragment.this.f29843M = 0;
            AllCategoriesFragment.this.f29122h = 1;
            AllCategoriesFragment.m10591a(AllCategoriesFragment.this, false, 1, (Object) null);
        }
    }

    /* renamed from: V */
    private final void m10610V() {
        ((XRefreshLayout) m10574c(C5205R.C5207id.refreshLayout)).mo5849b(new C5466f());
        ((XRefreshLayout) m10574c(C5205R.C5207id.refreshLayout)).mo5851b(new C5467g());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AllCategoriesFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", "onLoadMore"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.a$g */
    /* loaded from: classes2.dex */
    public static final class C5467g implements AbstractC6691b {
        C5467g() {
        }

        @Override // com.scwang.smartrefresh.layout.p318b.AbstractC6691b
        /* renamed from: a */
        public final void mo5810a(@NotNull RefreshLayout it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            AllCategoriesFragment.this.f29122h++;
            AllCategoriesFragment.m10591a(AllCategoriesFragment.this, false, 1, (Object) null);
        }
    }

    /* renamed from: W */
    private final void m10609W() {
        m10584ab();
    }

    /* renamed from: X */
    private final void m10608X() {
        Activity activity = this.f28719c;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        this.f29832B = new ProfileLikeOrUnLockAdapter(activity);
        RecyclerView recyclerView = (RecyclerView) m10574c(C5205R.C5207id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "recyclerView");
        recyclerView.setAdapter(this.f29832B);
        RecyclerView recyclerView2 = (RecyclerView) m10574c(C5205R.C5207id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView2, "recyclerView");
        recyclerView2.setLayoutManager(new StaggeredGridLayoutManager(2, 1));
        SpaceViewItemLine fVar = new SpaceViewItemLine(SizeUtils.m30309a(10.0f));
        fVar.m6065b(true);
        fVar.m6066a(false);
        ((RecyclerView) m10574c(C5205R.C5207id.recyclerView)).addItemDecoration(fVar);
        ProfileLikeOrUnLockAdapter mVar = this.f29832B;
        if (mVar != null) {
            mVar.setOnItemClickListener(new C5464d());
        }
        ((RecyclerView) m10574c(C5205R.C5207id.recyclerView)).addOnScrollListener(new C5465e());
        View inflate = getLayoutInflater().inflate(R.layout.item_view_all_categories_header, (ViewGroup) null, false);
        Intrinsics.checkExpressionValueIsNotNull(inflate, "layoutInflater.inflate(R…ries_header, null, false)");
        this.f29845j = inflate;
        ProfileLikeOrUnLockAdapter mVar2 = this.f29832B;
        if (mVar2 != null) {
            View view = this.f29845j;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("headerView");
            }
            mVar2.addHeaderView(view);
        }
        View view2 = this.f29845j;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerView");
        }
        View findViewById = view2.findViewById(R.id.rvHeader);
        Intrinsics.checkExpressionValueIsNotNull(findViewById, "headerView.findViewById(R.id.rvHeader)");
        this.f29846k = (RecyclerView) findViewById;
        View view3 = this.f29845j;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerView");
        }
        View findViewById2 = view3.findViewById(R.id.llRankType);
        Intrinsics.checkExpressionValueIsNotNull(findViewById2, "headerView.findViewById(R.id.llRankType)");
        this.f29847l = (LinearLayout) findViewById2;
        View view4 = this.f29845j;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerView");
        }
        View findViewById3 = view4.findViewById(R.id.tvComprehensiveRanking);
        Intrinsics.checkExpressionValueIsNotNull(findViewById3, "headerView.findViewById(…d.tvComprehensiveRanking)");
        this.f29848m = (TextView) findViewById3;
        View view5 = this.f29845j;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerView");
        }
        View findViewById4 = view5.findViewById(R.id.tvPlayMost);
        Intrinsics.checkExpressionValueIsNotNull(findViewById4, "headerView.findViewById(R.id.tvPlayMost)");
        this.f29849n = (TextView) findViewById4;
        View view6 = this.f29845j;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerView");
        }
        View findViewById5 = view6.findViewById(R.id.tvLikeMost);
        Intrinsics.checkExpressionValueIsNotNull(findViewById5, "headerView.findViewById(R.id.tvLikeMost)");
        this.f29850o = (TextView) findViewById5;
        View view7 = this.f29845j;
        if (view7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerView");
        }
        View findViewById6 = view7.findViewById(R.id.tvLatest);
        Intrinsics.checkExpressionValueIsNotNull(findViewById6, "headerView.findViewById(R.id.tvLatest)");
        this.f29851p = (TextView) findViewById6;
        View view8 = this.f29845j;
        if (view8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerView");
        }
        View findViewById7 = view8.findViewById(R.id.llVideoType);
        Intrinsics.checkExpressionValueIsNotNull(findViewById7, "headerView.findViewById(R.id.llVideoType)");
        this.f29852q = (LinearLayout) findViewById7;
        View view9 = this.f29845j;
        if (view9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerView");
        }
        View findViewById8 = view9.findViewById(R.id.tvAllVideo);
        Intrinsics.checkExpressionValueIsNotNull(findViewById8, "headerView.findViewById(R.id.tvAllVideo)");
        this.f29853r = (TextView) findViewById8;
        View view10 = this.f29845j;
        if (view10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerView");
        }
        View findViewById9 = view10.findViewById(R.id.tvLongVideo);
        Intrinsics.checkExpressionValueIsNotNull(findViewById9, "headerView.findViewById(R.id.tvLongVideo)");
        this.f29854s = (TextView) findViewById9;
        View view11 = this.f29845j;
        if (view11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerView");
        }
        View findViewById10 = view11.findViewById(R.id.tvShortVideo);
        Intrinsics.checkExpressionValueIsNotNull(findViewById10, "headerView.findViewById(R.id.tvShortVideo)");
        this.f29855t = (TextView) findViewById10;
        View view12 = this.f29845j;
        if (view12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerView");
        }
        View findViewById11 = view12.findViewById(R.id.llHotContainer);
        Intrinsics.checkExpressionValueIsNotNull(findViewById11, "headerView.findViewById(R.id.llHotContainer)");
        this.f29856u = (LinearLayout) findViewById11;
        View view13 = this.f29845j;
        if (view13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerView");
        }
        View findViewById12 = view13.findViewById(R.id.tvPayType);
        Intrinsics.checkExpressionValueIsNotNull(findViewById12, "headerView.findViewById(R.id.tvPayType)");
        this.f29857v = (TextView) findViewById12;
        View view14 = this.f29845j;
        if (view14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerView");
        }
        View findViewById13 = view14.findViewById(R.id.tvPayVip);
        Intrinsics.checkExpressionValueIsNotNull(findViewById13, "headerView.findViewById(R.id.tvPayVip)");
        this.f29858w = (TextView) findViewById13;
        View view15 = this.f29845j;
        if (view15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerView");
        }
        View findViewById14 = view15.findViewById(R.id.tvPayDiamond);
        Intrinsics.checkExpressionValueIsNotNull(findViewById14, "headerView.findViewById(R.id.tvPayDiamond)");
        this.f29859x = (TextView) findViewById14;
        View view16 = this.f29845j;
        if (view16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerView");
        }
        View findViewById15 = view16.findViewById(R.id.tvPayFree);
        Intrinsics.checkExpressionValueIsNotNull(findViewById15, "headerView.findViewById(R.id.tvPayFree)");
        this.f29860y = (TextView) findViewById15;
        m10607Y();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AllCategoriesFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0006"}, m3940d2 = {"<anonymous>", "", "position", "", Progress.TAG, "id", "onItemClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.a$d */
    /* loaded from: classes2.dex */
    public static final class C5464d implements BaseAdapter.AbstractC5107a {
        C5464d() {
        }

        @Override // com.niming.baseadapter.BaseAdapter.AbstractC5107a
        /* renamed from: a */
        public final void mo6818a(int i, int i2, int i3) {
            C5132b b = C5132b.m12191b();
            Intrinsics.checkExpressionValueIsNotNull(b, "ClickUtils.getInstance()");
            if (!b.m12190c() && AllCategoriesFragment.this.m10554s() != null) {
                ArrayList a = CommonExt.m6539a(new VideoInfo2[0]);
                ProfileLikeOrUnLockAdapter s = AllCategoriesFragment.this.m10554s();
                if (s == null) {
                    Intrinsics.throwNpe();
                }
                a.addAll(s.getData());
                String A = AllCategoriesFragment.this.m10631A();
                int hashCode = A.hashCode();
                if (hashCode != 0) {
                    switch (hashCode) {
                        case 48:
                            if (A.equals("0")) {
                                ActivityJumpUtil bVar = ActivityJumpUtil.f32629a;
                                Activity activity = AllCategoriesFragment.this.f28719c;
                                Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                                Activity activity2 = activity;
                                if (a != null) {
                                    ActivityJumpUtil.m6605a(bVar, activity2, a, i, false, 8, null);
                                    return;
                                }
                                throw new TypeCastException("null cannot be cast to non-null type java.util.ArrayList<com.niming.weipa.model.VideoInfo2>");
                            }
                            return;
                        case 49:
                            if (A.equals("1")) {
                                VideoDetailActivity.C5539a aVar = VideoDetailActivity.f29995c;
                                Activity activity3 = AllCategoriesFragment.this.f28719c;
                                Intrinsics.checkExpressionValueIsNotNull(activity3, "activity");
                                Object obj = a.get(i);
                                Intrinsics.checkExpressionValueIsNotNull(obj, "data[position]");
                                VideoDetailActivity.C5539a.m10228a(aVar, activity3, (VideoInfo2) obj, 0, 4, null);
                                return;
                            }
                            return;
                        default:
                            return;
                    }
                } else if (A.equals("")) {
                    Object obj2 = a.get(i);
                    Intrinsics.checkExpressionValueIsNotNull(obj2, "data[position]");
                    if (((VideoInfo2) obj2).getIs_long() == 1) {
                        VideoDetailActivity.C5539a aVar2 = VideoDetailActivity.f29995c;
                        Activity activity4 = AllCategoriesFragment.this.f28719c;
                        Intrinsics.checkExpressionValueIsNotNull(activity4, "activity");
                        Object obj3 = a.get(i);
                        Intrinsics.checkExpressionValueIsNotNull(obj3, "data[position]");
                        VideoDetailActivity.C5539a.m10228a(aVar2, activity4, (VideoInfo2) obj3, 0, 4, null);
                        return;
                    }
                    ActivityJumpUtil bVar2 = ActivityJumpUtil.f32629a;
                    Activity activity5 = AllCategoriesFragment.this.f28719c;
                    Intrinsics.checkExpressionValueIsNotNull(activity5, "activity");
                    Activity activity6 = activity5;
                    if (a != null) {
                        ActivityJumpUtil.m6605a(bVar2, activity6, a, i, false, 8, null);
                        return;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type java.util.ArrayList<com.niming.weipa.model.VideoInfo2>");
                }
            }
        }
    }

    /* compiled from: AllCategoriesFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016¨\u0006\t"}, m3940d2 = {"com/niming/weipa/ui/focus_on/AllCategoriesFragment$initRecyclerView$2", "Landroidx/recyclerview/widget/RecyclerView$OnScrollListener;", "onScrolled", "", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "dx", "", "dy", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.a$e */
    /* loaded from: classes2.dex */
    public static final class C5465e extends RecyclerView.AbstractC0946j {
        C5465e() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0946j
        public void onScrolled(@NotNull RecyclerView recyclerView, int i, int i2) {
            Integer num;
            Intrinsics.checkParameterIsNotNull(recyclerView, "recyclerView");
            super.onScrolled(recyclerView, i, i2);
            RecyclerView.AbstractC0938f layoutManager = recyclerView.getLayoutManager();
            if (layoutManager != null) {
                View childAt = layoutManager.getChildAt(0);
                if (childAt == null) {
                    Intrinsics.throwNpe();
                }
                num = Integer.valueOf(layoutManager.getPosition(childAt));
            } else {
                num = null;
            }
            LogUtils.m31413b("headerViewHeight = " + AllCategoriesFragment.this.m10552u() + "; dy = " + i2 + ";  currentposition = " + num);
            if (num == null) {
                Intrinsics.throwNpe();
            }
            if (num.intValue() >= 1) {
                TipView tvChoose = (TipView) AllCategoriesFragment.this.m10574c(C5205R.C5207id.tvChoose);
                Intrinsics.checkExpressionValueIsNotNull(tvChoose, "tvChoose");
                tvChoose.setVisibility(0);
                return;
            }
            TipView tvChoose2 = (TipView) AllCategoriesFragment.this.m10574c(C5205R.C5207id.tvChoose);
            Intrinsics.checkExpressionValueIsNotNull(tvChoose2, "tvChoose");
            tvChoose2.setVisibility(8);
            LogUtils.m31413b("currentposition 小于1");
        }
    }

    @NotNull
    /* renamed from: E */
    public final RecyclerView m10627E() {
        RecyclerView recyclerView = this.f29846k;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvHeader");
        }
        return recyclerView;
    }

    /* renamed from: a */
    public final void m10601a(@NotNull RecyclerView recyclerView) {
        Intrinsics.checkParameterIsNotNull(recyclerView, "<set-?>");
        this.f29846k = recyclerView;
    }

    @NotNull
    /* renamed from: F */
    public final LinearLayout m10626F() {
        LinearLayout linearLayout = this.f29847l;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llRankType");
        }
        return linearLayout;
    }

    /* renamed from: a */
    public final void m10603a(@NotNull LinearLayout linearLayout) {
        Intrinsics.checkParameterIsNotNull(linearLayout, "<set-?>");
        this.f29847l = linearLayout;
    }

    @NotNull
    /* renamed from: G */
    public final TextView m10625G() {
        TextView textView = this.f29848m;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvComprehensiveRanking");
        }
        return textView;
    }

    /* renamed from: a */
    public final void m10602a(@NotNull TextView textView) {
        Intrinsics.checkParameterIsNotNull(textView, "<set-?>");
        this.f29848m = textView;
    }

    @NotNull
    /* renamed from: H */
    public final TextView m10624H() {
        TextView textView = this.f29849n;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPlayMost");
        }
        return textView;
    }

    /* renamed from: b */
    public final void m10580b(@NotNull TextView textView) {
        Intrinsics.checkParameterIsNotNull(textView, "<set-?>");
        this.f29849n = textView;
    }

    @NotNull
    /* renamed from: I */
    public final TextView m10623I() {
        TextView textView = this.f29850o;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvLikeMost");
        }
        return textView;
    }

    /* renamed from: c */
    public final void m10572c(@NotNull TextView textView) {
        Intrinsics.checkParameterIsNotNull(textView, "<set-?>");
        this.f29850o = textView;
    }

    @NotNull
    /* renamed from: J */
    public final TextView m10622J() {
        TextView textView = this.f29851p;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvLatest");
        }
        return textView;
    }

    /* renamed from: d */
    public final void m10567d(@NotNull TextView textView) {
        Intrinsics.checkParameterIsNotNull(textView, "<set-?>");
        this.f29851p = textView;
    }

    @NotNull
    /* renamed from: K */
    public final LinearLayout m10621K() {
        LinearLayout linearLayout = this.f29852q;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llVideoType");
        }
        return linearLayout;
    }

    /* renamed from: b */
    public final void m10581b(@NotNull LinearLayout linearLayout) {
        Intrinsics.checkParameterIsNotNull(linearLayout, "<set-?>");
        this.f29852q = linearLayout;
    }

    @NotNull
    /* renamed from: L */
    public final TextView m10620L() {
        TextView textView = this.f29853r;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvAllVideo");
        }
        return textView;
    }

    /* renamed from: e */
    public final void m10563e(@NotNull TextView textView) {
        Intrinsics.checkParameterIsNotNull(textView, "<set-?>");
        this.f29853r = textView;
    }

    @NotNull
    /* renamed from: M */
    public final TextView m10619M() {
        TextView textView = this.f29854s;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvLongVideo");
        }
        return textView;
    }

    /* renamed from: f */
    public final void m10561f(@NotNull TextView textView) {
        Intrinsics.checkParameterIsNotNull(textView, "<set-?>");
        this.f29854s = textView;
    }

    @NotNull
    /* renamed from: N */
    public final TextView m10618N() {
        TextView textView = this.f29855t;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvShortVideo");
        }
        return textView;
    }

    /* renamed from: g */
    public final void m10560g(@NotNull TextView textView) {
        Intrinsics.checkParameterIsNotNull(textView, "<set-?>");
        this.f29855t = textView;
    }

    @NotNull
    /* renamed from: O */
    public final LinearLayout m10617O() {
        LinearLayout linearLayout = this.f29856u;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llHotContainer");
        }
        return linearLayout;
    }

    /* renamed from: c */
    public final void m10573c(@NotNull LinearLayout linearLayout) {
        Intrinsics.checkParameterIsNotNull(linearLayout, "<set-?>");
        this.f29856u = linearLayout;
    }

    @NotNull
    /* renamed from: P */
    public final TextView m10616P() {
        TextView textView = this.f29857v;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPayType");
        }
        return textView;
    }

    /* renamed from: h */
    public final void m10559h(@NotNull TextView textView) {
        Intrinsics.checkParameterIsNotNull(textView, "<set-?>");
        this.f29857v = textView;
    }

    @NotNull
    /* renamed from: Q */
    public final TextView m10615Q() {
        TextView textView = this.f29858w;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPayVip");
        }
        return textView;
    }

    /* renamed from: i */
    public final void m10558i(@NotNull TextView textView) {
        Intrinsics.checkParameterIsNotNull(textView, "<set-?>");
        this.f29858w = textView;
    }

    @NotNull
    /* renamed from: R */
    public final TextView m10614R() {
        TextView textView = this.f29859x;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPayDiamond");
        }
        return textView;
    }

    /* renamed from: j */
    public final void m10557j(@NotNull TextView textView) {
        Intrinsics.checkParameterIsNotNull(textView, "<set-?>");
        this.f29859x = textView;
    }

    @NotNull
    /* renamed from: S */
    public final TextView m10613S() {
        TextView textView = this.f29860y;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPayFree");
        }
        return textView;
    }

    /* renamed from: k */
    public final void m10556k(@NotNull TextView textView) {
        Intrinsics.checkParameterIsNotNull(textView, "<set-?>");
        this.f29860y = textView;
    }

    /* renamed from: Y */
    private final void m10607Y() {
        RecyclerView recyclerView = this.f29846k;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvHeader");
        }
        m10579b(recyclerView);
        m10606Z();
        LinearLayout linearLayout = this.f29847l;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llRankType");
        }
        int childCount = linearLayout.getChildCount();
        for (int i = 0; i < childCount; i++) {
            LinearLayout linearLayout2 = this.f29847l;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("llRankType");
            }
            C6545i.m6557a(linearLayout2.getChildAt(i), 0L, new C5468h(), 1, null);
        }
        LinearLayout linearLayout3 = this.f29852q;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llVideoType");
        }
        int childCount2 = linearLayout3.getChildCount();
        for (int i2 = 0; i2 < childCount2; i2++) {
            LinearLayout linearLayout4 = this.f29852q;
            if (linearLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("llVideoType");
            }
            C6545i.m6557a(linearLayout4.getChildAt(i2), 0L, new C5469i(), 1, null);
        }
        LinearLayout linearLayout5 = this.f29856u;
        if (linearLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llHotContainer");
        }
        int childCount3 = linearLayout5.getChildCount();
        for (int i3 = 0; i3 < childCount3; i3++) {
            LinearLayout linearLayout6 = this.f29856u;
            if (linearLayout6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("llHotContainer");
            }
            C6545i.m6557a(linearLayout6.getChildAt(i3), 0L, new C5470j(), 1, null);
        }
        m10609W();
    }

    /* renamed from: Z */
    private final void m10606Z() {
        HashMap<Integer, View> hashMap = this.f29834D;
        TextView textView = this.f29848m;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvComprehensiveRanking");
        }
        Integer valueOf = Integer.valueOf(textView.getId());
        TextView textView2 = this.f29848m;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvComprehensiveRanking");
        }
        hashMap.put(valueOf, textView2);
        HashMap<Integer, View> hashMap2 = this.f29834D;
        TextView textView3 = this.f29849n;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPlayMost");
        }
        Integer valueOf2 = Integer.valueOf(textView3.getId());
        TextView textView4 = this.f29849n;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPlayMost");
        }
        hashMap2.put(valueOf2, textView4);
        HashMap<Integer, View> hashMap3 = this.f29834D;
        TextView textView5 = this.f29850o;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvLikeMost");
        }
        Integer valueOf3 = Integer.valueOf(textView5.getId());
        TextView textView6 = this.f29850o;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvLikeMost");
        }
        hashMap3.put(valueOf3, textView6);
        HashMap<Integer, View> hashMap4 = this.f29834D;
        TextView textView7 = this.f29851p;
        if (textView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvLatest");
        }
        Integer valueOf4 = Integer.valueOf(textView7.getId());
        TextView textView8 = this.f29851p;
        if (textView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvLatest");
        }
        hashMap4.put(valueOf4, textView8);
        HashMap<Integer, View> hashMap5 = this.f29835E;
        TextView textView9 = this.f29853r;
        if (textView9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvAllVideo");
        }
        Integer valueOf5 = Integer.valueOf(textView9.getId());
        TextView textView10 = this.f29853r;
        if (textView10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvAllVideo");
        }
        hashMap5.put(valueOf5, textView10);
        HashMap<Integer, View> hashMap6 = this.f29835E;
        TextView textView11 = this.f29854s;
        if (textView11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvLongVideo");
        }
        Integer valueOf6 = Integer.valueOf(textView11.getId());
        TextView textView12 = this.f29854s;
        if (textView12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvLongVideo");
        }
        hashMap6.put(valueOf6, textView12);
        HashMap<Integer, View> hashMap7 = this.f29835E;
        TextView textView13 = this.f29855t;
        if (textView13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvShortVideo");
        }
        Integer valueOf7 = Integer.valueOf(textView13.getId());
        TextView textView14 = this.f29855t;
        if (textView14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvShortVideo");
        }
        hashMap7.put(valueOf7, textView14);
        HashMap<Integer, View> hashMap8 = this.f29836F;
        TextView textView15 = this.f29857v;
        if (textView15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPayType");
        }
        Integer valueOf8 = Integer.valueOf(textView15.getId());
        TextView textView16 = this.f29857v;
        if (textView16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPayType");
        }
        hashMap8.put(valueOf8, textView16);
        HashMap<Integer, View> hashMap9 = this.f29836F;
        TextView textView17 = this.f29858w;
        if (textView17 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPayVip");
        }
        Integer valueOf9 = Integer.valueOf(textView17.getId());
        TextView textView18 = this.f29858w;
        if (textView18 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPayVip");
        }
        hashMap9.put(valueOf9, textView18);
        HashMap<Integer, View> hashMap10 = this.f29836F;
        TextView textView19 = this.f29859x;
        if (textView19 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPayDiamond");
        }
        Integer valueOf10 = Integer.valueOf(textView19.getId());
        TextView textView20 = this.f29859x;
        if (textView20 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPayDiamond");
        }
        hashMap10.put(valueOf10, textView20);
        HashMap<Integer, View> hashMap11 = this.f29836F;
        TextView textView21 = this.f29860y;
        if (textView21 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPayFree");
        }
        Integer valueOf11 = Integer.valueOf(textView21.getId());
        TextView textView22 = this.f29860y;
        if (textView22 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPayFree");
        }
        hashMap11.put(valueOf11, textView22);
        TextView textView23 = this.f29848m;
        if (textView23 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvComprehensiveRanking");
        }
        C5462b bVar = new C5462b(true, "", textView23.getId());
        HashMap<Integer, C5462b> hashMap12 = this.f29837G;
        TextView textView24 = this.f29848m;
        if (textView24 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvComprehensiveRanking");
        }
        hashMap12.put(Integer.valueOf(textView24.getId()), bVar);
        TextView textView25 = this.f29849n;
        if (textView25 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPlayMost");
        }
        C5462b bVar2 = new C5462b(false, "play", textView25.getId());
        HashMap<Integer, C5462b> hashMap13 = this.f29837G;
        TextView textView26 = this.f29849n;
        if (textView26 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPlayMost");
        }
        hashMap13.put(Integer.valueOf(textView26.getId()), bVar2);
        TextView textView27 = this.f29850o;
        if (textView27 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvLikeMost");
        }
        C5462b bVar3 = new C5462b(false, "like", textView27.getId());
        HashMap<Integer, C5462b> hashMap14 = this.f29837G;
        TextView textView28 = this.f29850o;
        if (textView28 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvLikeMost");
        }
        hashMap14.put(Integer.valueOf(textView28.getId()), bVar3);
        TextView textView29 = this.f29851p;
        if (textView29 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvLatest");
        }
        C5462b bVar4 = new C5462b(false, "online_at", textView29.getId());
        HashMap<Integer, C5462b> hashMap15 = this.f29837G;
        TextView textView30 = this.f29851p;
        if (textView30 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvLatest");
        }
        hashMap15.put(Integer.valueOf(textView30.getId()), bVar4);
        TextView textView31 = this.f29853r;
        if (textView31 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvAllVideo");
        }
        C5462b bVar5 = new C5462b(true, "", textView31.getId());
        HashMap<Integer, C5462b> hashMap16 = this.f29837G;
        TextView textView32 = this.f29853r;
        if (textView32 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvAllVideo");
        }
        hashMap16.put(Integer.valueOf(textView32.getId()), bVar5);
        TextView textView33 = this.f29854s;
        if (textView33 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvLongVideo");
        }
        C5462b bVar6 = new C5462b(false, "1", textView33.getId());
        HashMap<Integer, C5462b> hashMap17 = this.f29837G;
        TextView textView34 = this.f29854s;
        if (textView34 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvLongVideo");
        }
        hashMap17.put(Integer.valueOf(textView34.getId()), bVar6);
        TextView textView35 = this.f29855t;
        if (textView35 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvShortVideo");
        }
        C5462b bVar7 = new C5462b(false, "0", textView35.getId());
        HashMap<Integer, C5462b> hashMap18 = this.f29837G;
        TextView textView36 = this.f29855t;
        if (textView36 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvShortVideo");
        }
        hashMap18.put(Integer.valueOf(textView36.getId()), bVar7);
        TextView textView37 = this.f29857v;
        if (textView37 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPayType");
        }
        C5462b bVar8 = new C5462b(true, "", textView37.getId());
        HashMap<Integer, C5462b> hashMap19 = this.f29837G;
        TextView textView38 = this.f29857v;
        if (textView38 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPayType");
        }
        hashMap19.put(Integer.valueOf(textView38.getId()), bVar8);
        TextView textView39 = this.f29858w;
        if (textView39 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPayVip");
        }
        C5462b bVar9 = new C5462b(false, "1", textView39.getId());
        HashMap<Integer, C5462b> hashMap20 = this.f29837G;
        TextView textView40 = this.f29858w;
        if (textView40 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPayVip");
        }
        hashMap20.put(Integer.valueOf(textView40.getId()), bVar9);
        TextView textView41 = this.f29859x;
        if (textView41 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPayDiamond");
        }
        C5462b bVar10 = new C5462b(false, "2", textView41.getId());
        HashMap<Integer, C5462b> hashMap21 = this.f29837G;
        TextView textView42 = this.f29859x;
        if (textView42 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPayDiamond");
        }
        hashMap21.put(Integer.valueOf(textView42.getId()), bVar10);
        TextView textView43 = this.f29860y;
        if (textView43 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPayFree");
        }
        C5462b bVar11 = new C5462b(false, "3", textView43.getId());
        HashMap<Integer, C5462b> hashMap22 = this.f29837G;
        TextView textView44 = this.f29860y;
        if (textView44 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPayFree");
        }
        hashMap22.put(Integer.valueOf(textView44.getId()), bVar11);
        m10562e(this.f29837G);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public final void m10562e(HashMap<Integer, C5462b> hashMap) {
        for (Map.Entry<Integer, C5462b> entry : hashMap.entrySet()) {
            View view = this.f29834D.get(entry.getKey());
            if (view != null) {
                view.setSelected(entry.getValue().m10545a());
            }
            View view2 = this.f29834D.get(entry.getKey());
            if (view2 != null) {
                view2.setTag(entry.getValue().m10539b());
            }
            View view3 = this.f29835E.get(entry.getKey());
            if (view3 != null) {
                view3.setSelected(entry.getValue().m10545a());
            }
            View view4 = this.f29835E.get(entry.getKey());
            if (view4 != null) {
                view4.setTag(entry.getValue().m10539b());
            }
            View view5 = this.f29836F.get(entry.getKey());
            if (view5 != null) {
                view5.setSelected(entry.getValue().m10545a());
            }
            View view6 = this.f29836F.get(entry.getKey());
            if (view6 != null) {
                view6.setTag(entry.getValue().m10539b());
            }
        }
    }

    /* renamed from: b */
    private final void m10579b(RecyclerView recyclerView) {
        recyclerView.setAdapter(this.f29831A);
        recyclerView.setLayoutManager(new LinearLayoutManager(this.f28719c, 0, false));
        CategoriesLabelItem eVar = new CategoriesLabelItem();
        eVar.m9459b(new C5463c());
        this.f29831A.m27167a(LabelModel.class, eVar, (DiffUtil.AbstractC1018e) null);
    }

    /* renamed from: aa */
    private final void m10585aa() {
        m11492a((TitleView) m10574c(C5205R.C5207id.titleView), "所有分类");
        TitleView titleView = (TitleView) m10574c(C5205R.C5207id.titleView);
        Intrinsics.checkExpressionValueIsNotNull(titleView, "titleView");
        View bottomLine = titleView.getBottomLine();
        Intrinsics.checkExpressionValueIsNotNull(bottomLine, "titleView.bottomLine");
        bottomLine.setVisibility(8);
        if (this.f29838H) {
            TitleView titleView2 = (TitleView) m10574c(C5205R.C5207id.titleView);
            Intrinsics.checkExpressionValueIsNotNull(titleView2, "titleView");
            titleView2.setVisibility(0);
            return;
        }
        TitleView titleView3 = (TitleView) m10574c(C5205R.C5207id.titleView);
        Intrinsics.checkExpressionValueIsNotNull(titleView3, "titleView");
        titleView3.setVisibility(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m10586a(HashMap<Integer, View> hashMap, View view) {
        for (Map.Entry<Integer, View> entry : hashMap.entrySet()) {
            boolean z = entry.getKey().intValue() == view.getId();
            entry.getValue().setSelected(z);
            C5462b bVar = this.f29837G.get(entry.getKey());
            if (bVar != null) {
                bVar.m10541a(z);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r5v6, types: [com.niming.weipa.ui.focus_on.widget.CategoriesPopupView, T] */
    /* renamed from: a */
    public final void m10604a(View view, ArrayList<LabelModel> arrayList) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        XPopup.C4900a a = new XPopup.C4900a(this.f28719c).m13179a(view).m13135e((Boolean) true).m13170a(new C5475o());
        Activity activity = this.f28719c;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        BasePopupView a2 = a.m13169a((BasePopupView) new CategoriesPopupView(activity, arrayList, this.f29837G));
        if (a2 != null) {
            objectRef.element = (CategoriesPopupView) a2;
            ((CategoriesPopupView) objectRef.element).setOnClickListener(new C5474n(objectRef));
            ((CategoriesPopupView) objectRef.element).m13063f();
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.focus_on.widget.CategoriesPopupView");
    }

    /* compiled from: AllCategoriesFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¨\u0006\u0007"}, m3940d2 = {"com/niming/weipa/ui/focus_on/AllCategoriesFragment$showPartShadow$popupView$1", "Lcom/lxj/xpopup/interfaces/SimpleCallback;", "onDismiss", "", "popupView", "Lcom/lxj/xpopup/core/BasePopupView;", "onShow", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.a$o */
    /* loaded from: classes2.dex */
    public static final class C5475o extends SimpleCallback {
        /* renamed from: a */
        public final void m10529a(@Nullable BasePopupView basePopupView) {
        }

        /* renamed from: b */
        public final void m10528b(@Nullable BasePopupView basePopupView) {
        }

        C5475o() {
        }
    }

    /* compiled from: AllCategoriesFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/focus_on/AllCategoriesFragment$searchTagHot$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.a$l */
    /* loaded from: classes2.dex */
    public static final class C5472l extends AbsHttpCallback {
        C5472l() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List data = JSONUtil.m12168b(result.getData(), LabelModel.class);
                AllCategoriesFragment.this.m10555r().m27247b().clear();
                LabelModel labelModel = new LabelModel();
                labelModel.setId(-1);
                labelModel.setTitle("全部标签");
                labelModel.setSelected(true);
                AllCategoriesFragment.this.m10555r().mo27095a((BaseBinderAdapter) labelModel);
                BaseBinderAdapter r = AllCategoriesFragment.this.m10555r();
                Intrinsics.checkExpressionValueIsNotNull(data, "data");
                r.mo27079b((Collection) data);
                AllCategoriesFragment.m10591a(AllCategoriesFragment.this, false, 1, (Object) null);
                return;
            }
            ToastUtils.m30052a(result.getMessage(), new Object[0]);
        }
    }

    /* renamed from: ab */
    private final void m10584ab() {
        HttpHelper2.m11293a().m11180m(new C5472l());
    }

    /* renamed from: a */
    static /* synthetic */ void m10591a(AllCategoriesFragment aVar, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        aVar.m10564d(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public final void m10564d(boolean z) {
        this.f29840J = "";
        this.f29839I = "";
        this.f29841K = -1;
        this.f29842L = "";
        String str = "";
        for (Map.Entry<Integer, View> entry : this.f29834D.entrySet()) {
            if (entry.getValue().isSelected()) {
                Object tag = entry.getValue().getTag();
                if (tag != null) {
                    this.f29840J = (String) tag;
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
                }
            }
        }
        for (Map.Entry<Integer, View> entry2 : this.f29835E.entrySet()) {
            if (entry2.getValue().isSelected()) {
                Object tag2 = entry2.getValue().getTag();
                if (tag2 != null) {
                    this.f29839I = (String) tag2;
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
                }
            }
        }
        for (Map.Entry<Integer, View> entry3 : this.f29836F.entrySet()) {
            if (entry3.getValue().isSelected()) {
                Object tag3 = entry3.getValue().getTag();
                if (tag3 != null) {
                    this.f29842L = (String) tag3;
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
                }
            }
        }
        for (Object obj : this.f29831A.m27247b()) {
            if (obj != null) {
                LabelModel labelModel = (LabelModel) obj;
                if (labelModel.isSelected()) {
                    if (Intrinsics.areEqual(labelModel.getTitle(), "全部标签")) {
                        this.f29841K = -1;
                    }
                    this.f29841K = labelModel.getId();
                    str = labelModel.getTitle();
                    Intrinsics.checkExpressionValueIsNotNull(str, "item.title");
                }
            } else {
                throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.model.LabelModel");
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        for (Map.Entry<Integer, C5462b> entry4 : this.f29837G.entrySet()) {
            if (entry4.getValue().m10545a()) {
                View view = this.f29834D.get(entry4.getKey());
                if (view != null) {
                    sb.append("·");
                    if (view != null) {
                        sb.append(((TextView) view).getText());
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type android.widget.TextView");
                    }
                }
                View view2 = this.f29835E.get(entry4.getKey());
                if (view2 != null) {
                    sb.append("·");
                    if (view2 != null) {
                        sb.append(((TextView) view2).getText());
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type android.widget.TextView");
                    }
                }
                View view3 = this.f29836F.get(entry4.getKey());
                if (view3 != null) {
                    sb.append("·");
                    if (view3 != null) {
                        sb.append(((TextView) view3).getText());
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type android.widget.TextView");
                    }
                } else {
                    continue;
                }
            }
        }
        TipView tipView = (TipView) m10574c(C5205R.C5207id.tvChoose);
        if (tipView != null) {
            String sb2 = sb.toString();
            Intrinsics.checkExpressionValueIsNotNull(sb2, "titleStrBuilder.toString()");
            tipView.setTip(sb2);
        }
        if (z) {
            m11484p();
        }
        m10589a(this.f29839I, this.f29840J, this.f29841K, this.f29842L);
    }

    /* compiled from: AllCategoriesFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0014¨\u0006\u0007"}, m3940d2 = {"com/niming/weipa/ui/focus_on/AllCategoriesFragment$searchVideoList$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onFinish", "", "onSuccess", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.a$m */
    /* loaded from: classes2.dex */
    public static final class C5473m extends AbsHttpCallback {

        /* renamed from: b */
        final /* synthetic */ String f29871b;

        C5473m(String str) {
            this.f29871b = str;
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            List<VideoInfo2> b = JSONUtil.m12168b(result.getData(), VideoInfo2.class);
            ArrayList a = CommonExt.m6539a(new VideoInfo2[0]);
            if (b != null && b.size() > 0) {
                for (VideoInfo2 it : b) {
                    if (!TextUtils.isEmpty(this.f29871b)) {
                        Intrinsics.checkExpressionValueIsNotNull(it, "it");
                        it.setIs_long(Integer.parseInt(this.f29871b));
                    }
                }
                List<Ad2> d = MyAppUtil.f32702a.m6429d();
                if (d != null) {
                    AllCategoriesFragment.this.m10588a(a, (ArrayList) b, d);
                }
            }
            if (AllCategoriesFragment.this.f29122h == 1) {
                if (a.size() == 0) {
                    ProfileLikeOrUnLockAdapter s = AllCategoriesFragment.this.m10554s();
                    if (s != null) {
                        s.clear();
                    }
                    TextView textView = (TextView) AllCategoriesFragment.this.m10574c(C5205R.C5207id.tvNull);
                    if (textView != null) {
                        textView.setVisibility(0);
                        return;
                    }
                    return;
                }
                TextView textView2 = (TextView) AllCategoriesFragment.this.m10574c(C5205R.C5207id.tvNull);
                if (textView2 != null) {
                    textView2.setVisibility(8);
                }
                ProfileLikeOrUnLockAdapter s2 = AllCategoriesFragment.this.m10554s();
                if (s2 != null) {
                    s2.replaceAll(a);
                }
            } else if (a.size() == 0) {
                AllCategoriesFragment aVar = AllCategoriesFragment.this;
                aVar.f29122h--;
            } else {
                ProfileLikeOrUnLockAdapter s3 = AllCategoriesFragment.this.m10554s();
                if (s3 != null) {
                    s3.addAll(a);
                }
            }
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback, com.lzy.okgo.p280b.AbsCallback, com.lzy.okgo.p280b.Callback
        public void onFinish() {
            super.onFinish();
            AllCategoriesFragment.this.m11483q();
            AllCategoriesFragment.this.setStatusComplete();
            XRefreshLayout xRefreshLayout = (XRefreshLayout) AllCategoriesFragment.this.m10574c(C5205R.C5207id.refreshLayout);
            if (xRefreshLayout != null) {
                xRefreshLayout.mo5828p();
            }
            XRefreshLayout xRefreshLayout2 = (XRefreshLayout) AllCategoriesFragment.this.m10574c(C5205R.C5207id.refreshLayout);
            if (xRefreshLayout2 != null) {
                xRefreshLayout2.mo5826q();
            }
        }
    }

    /* renamed from: a */
    private final void m10589a(String str, String str2, int i, String str3) {
        HttpHelper2.m11293a().m11286a(this.f29122h, str, i, str2, str3, new C5473m(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m10588a(ArrayList<VideoInfo2> arrayList, ArrayList<VideoInfo2> arrayList2, List<? extends Ad2> list) {
        if (!list.isEmpty()) {
            int size = arrayList2.size();
            for (int i = 0; i < size; i++) {
                this.f29843M++;
                if (i != 0 && this.f29843M % MyAppUtil.f32702a.m6433b() == 0) {
                    VideoInfo2 videoInfo2 = new VideoInfo2();
                    videoInfo2.setAd(true);
                    videoInfo2.setAd2((Ad2) list.get(this.f29843M % list.size()));
                    videoInfo2.setType(VideoInfo2.AD_MODEL);
                    arrayList.add(i, videoInfo2);
                }
                arrayList.add(arrayList2.get(i));
            }
        }
    }
}

package com.niming.weipa.p298ui.search.fragment;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.alipay.sdk.util.C1708j;
import com.alipay.sdk.widget.C1721d;
import com.blankj.utilcode.util.ToastUtils;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.core.BasePopupView;
import com.lzy.okgo.cache.CacheEntity;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.JSONUtil;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.C5205R;
import com.niming.weipa.model.TypePopupModel;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.focus_on.activity.VideoDetailActivity;
import com.niming.weipa.p298ui.profile.widget.CheckVideoTypeMenu;
import com.niming.weipa.p298ui.profile.widget.VideoRecyclerView;
import com.niming.weipa.p298ui.search.view.TypePopupView;
import com.niming.weipa.utils.ActivityJumpUtil;
import com.niming.weipa.utils.CommonExt;
import com.scwang.smartrefresh.layout.p317a.RefreshLayout;
import com.scwang.smartrefresh.layout.p318b.AbstractC6691b;
import com.scwang.smartrefresh.layout.p318b.OnRefreshListener;
import com.wechat.gogogo_0423.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: FindVideoResultFragment.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 32\u00020\u0001:\u00013B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\"\u001a\u00020#H\u0016J\b\u0010$\u001a\u00020%H\u0002J\b\u0010&\u001a\u00020%H\u0002J\b\u0010'\u001a\u00020%H\u0002J\u0012\u0010(\u001a\u00020%2\b\u0010)\u001a\u0004\u0018\u00010*H\u0016J\u0012\u0010+\u001a\u00020%2\b\u0010,\u001a\u0004\u0018\u00010*H\u0016J\u0010\u0010-\u001a\u00020%2\u0006\u0010.\u001a\u00020\u000fH\u0002J\u0018\u0010/\u001a\u00020%2\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u00100\u001a\u00020%2\u0006\u0010.\u001a\u00020\u000fH\u0002J\u0012\u00101\u001a\u00020%2\b\u0010)\u001a\u0004\u0018\u00010*H\u0002J\b\u00102\u001a\u00020%H\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0010\"\u0004\b\u0015\u0010\u0012R\u0016\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0019\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0010\"\u0004\b\u001b\u0010\u0012R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u00064"}, m3940d2 = {"Lcom/niming/weipa/ui/search/fragment/FindVideoResultFragment;", "Lcom/niming/weipa/ui/search/fragment/BaseSearchFragment;", "()V", "absHttpCallback", "Lcom/niming/weipa/net/AbsHttpCallback;", "getAbsHttpCallback", "()Lcom/niming/weipa/net/AbsHttpCallback;", "setAbsHttpCallback", "(Lcom/niming/weipa/net/AbsHttpCallback;)V", "isByInput", "", "()Z", "setByInput", "(Z)V", "is_long", "", "()Ljava/lang/String;", "set_long", "(Ljava/lang/String;)V", CacheEntity.KEY, "getKey", "setKey", "keywordList", "", "Lcom/niming/weipa/model/VideoInfo2$Keyword;", "order_key", "getOrder_key", "setOrder_key", "tvVideoType", "Landroid/widget/TextView;", "getTvVideoType", "()Landroid/widget/TextView;", "setTvVideoType", "(Landroid/widget/TextView;)V", "getViewRes", "", "initMean", "", "initRecyclerView", "initRefreshLayout", "initView", "view", "Landroid/view/View;", "onClick", "v", "searchList", "keyword", "searchTheKey", "searchUserList", "showPopWindow", "videoKeywordRandomList", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.search.fragment.f  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class FindVideoResultFragment extends BaseSearchFragment {

    /* renamed from: j */
    public static final C6317a f31982j = new C6317a(null);

    /* renamed from: l */
    private boolean f31984l;
    @Nullable

    /* renamed from: o */
    private TextView f31987o;

    /* renamed from: p */
    private List<? extends VideoInfo2.Keyword> f31988p;

    /* renamed from: r */
    private HashMap f31990r;
    @NotNull

    /* renamed from: k */
    private String f31983k = "";
    @NotNull

    /* renamed from: m */
    private String f31985m = "";
    @NotNull

    /* renamed from: n */
    private String f31986n = "";
    @NotNull

    /* renamed from: q */
    private AbsHttpCallback f31989q = new C6318b();

    @Override // com.niming.weipa.p298ui.search.fragment.BaseSearchFragment
    /* renamed from: a */
    public View mo7324a(int i) {
        if (this.f31990r == null) {
            this.f31990r = new HashMap();
        }
        View view = (View) this.f31990r.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f31990r.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.framework.base.IFragment
    /* renamed from: i */
    public int mo6927i() {
        return R.layout.fragment_find_video_result;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View view) {
    }

    @Override // com.niming.weipa.p298ui.search.fragment.BaseSearchFragment, com.niming.weipa.base.AbstractC5212a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        mo7306r();
    }

    @Override // com.niming.weipa.p298ui.search.fragment.BaseSearchFragment
    /* renamed from: r */
    public void mo7306r() {
        HashMap hashMap = this.f31990r;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FindVideoResultFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.search.fragment.f$c */
    /* loaded from: classes2.dex */
    public static final class C6319c extends Lambda implements Function1<String, Unit> {
        final /* synthetic */ Ref.ObjectRef $menuData;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6319c(Ref.ObjectRef objectRef) {
            super(1);
            this.$menuData = objectRef;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(String str) {
            m7296a(str);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m7296a(@NotNull String it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            FindVideoResultFragment.this.f29122h = 1;
            if (Intrinsics.areEqual(it, (String) ((ArrayList) this.$menuData.element).get(0))) {
                FindVideoResultFragment.this.m7311c("");
                FindVideoResultFragment fVar = FindVideoResultFragment.this;
                fVar.mo7316a(fVar.m7305s(), FindVideoResultFragment.this.m7304t());
            } else if (Intrinsics.areEqual(it, (String) ((ArrayList) this.$menuData.element).get(1))) {
                FindVideoResultFragment.this.m7311c("1");
                FindVideoResultFragment fVar2 = FindVideoResultFragment.this;
                fVar2.mo7316a(fVar2.m7305s(), FindVideoResultFragment.this.m7304t());
            } else if (Intrinsics.areEqual(it, (String) ((ArrayList) this.$menuData.element).get(2))) {
                FindVideoResultFragment.this.m7311c("0");
                FindVideoResultFragment fVar3 = FindVideoResultFragment.this;
                fVar3.mo7316a(fVar3.m7305s(), FindVideoResultFragment.this.m7304t());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FindVideoResultFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.search.fragment.f$d */
    /* loaded from: classes2.dex */
    public static final class C6320d extends Lambda implements Function1<View, Unit> {
        C6320d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(View view) {
            m7295a(view);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m7295a(@NotNull View it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            FindVideoResultFragment.this.m7315b(it);
        }
    }

    /* renamed from: b */
    public final void m7313b(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.f31983k = str;
    }

    @NotNull
    /* renamed from: s */
    public final String m7305s() {
        return this.f31983k;
    }

    /* renamed from: c */
    public final void m7310c(boolean z) {
        this.f31984l = z;
    }

    /* renamed from: t */
    public final boolean m7304t() {
        return this.f31984l;
    }

    /* renamed from: c */
    public final void m7311c(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.f31985m = str;
    }

    @NotNull
    /* renamed from: u */
    public final String m7303u() {
        return this.f31985m;
    }

    /* renamed from: d */
    public final void m7309d(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.f31986n = str;
    }

    @NotNull
    /* renamed from: v */
    public final String m7302v() {
        return this.f31986n;
    }

    /* renamed from: a */
    public final void m7323a(@Nullable TextView textView) {
        this.f31987o = textView;
    }

    @Nullable
    /* renamed from: w */
    public final TextView m7301w() {
        return this.f31987o;
    }

    /* compiled from: FindVideoResultFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, m3940d2 = {"Lcom/niming/weipa/ui/search/fragment/FindVideoResultFragment$Companion;", "", "()V", "newInstance", "Lcom/niming/weipa/ui/search/fragment/FindVideoResultFragment;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.search.fragment.f$a */
    /* loaded from: classes2.dex */
    public static final class C6317a {
        private C6317a() {
        }

        public /* synthetic */ C6317a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final FindVideoResultFragment m7297a() {
            Bundle bundle = new Bundle();
            FindVideoResultFragment fVar = new FindVideoResultFragment();
            fVar.setArguments(bundle);
            return fVar;
        }
    }

    @Override // com.niming.weipa.p298ui.search.fragment.BaseSearchFragment
    /* renamed from: a */
    public void mo7316a(@NotNull String key, boolean z) {
        Intrinsics.checkParameterIsNotNull(key, "key");
        this.f31983k = key;
        this.f31984l = z;
        if (z) {
            m7307f(key);
        } else {
            m7308e(key);
        }
    }

    @Override // com.niming.weipa.base.AbstractC5212a, com.niming.framework.base.IFragment
    /* renamed from: a */
    public void mo6934a(@Nullable View view) {
        super.mo6934a(view);
        m7299y();
        m7325B();
        m7326A();
        m7298z();
    }

    /* compiled from: FindVideoResultFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016¨\u0006\t"}, m3940d2 = {"com/niming/weipa/ui/search/fragment/FindVideoResultFragment$initRecyclerView$1", "Lcom/niming/weipa/ui/profile/widget/VideoRecyclerView$OnItemClickListener;", "onItemClickListener", "", "position", "", "datas", "", "Lcom/niming/weipa/model/VideoInfo2;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.search.fragment.f$e */
    /* loaded from: classes2.dex */
    public static final class C6321e implements VideoRecyclerView.AbstractC6149a {
        C6321e() {
        }

        @Override // com.niming.weipa.p298ui.profile.widget.VideoRecyclerView.AbstractC6149a
        /* renamed from: a */
        public void mo7294a(int i, @NotNull List<? extends VideoInfo2> datas) {
            Intrinsics.checkParameterIsNotNull(datas, "datas");
            VideoInfo2 videoInfo2 = (VideoInfo2) datas.get(i);
            if (videoInfo2.getIs_long() == 1) {
                VideoDetailActivity.C5539a aVar = VideoDetailActivity.f29995c;
                Activity activity = FindVideoResultFragment.this.f28719c;
                Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                VideoDetailActivity.C5539a.m10228a(aVar, activity, videoInfo2, 0, 4, null);
                return;
            }
            ActivityJumpUtil bVar = ActivityJumpUtil.f32629a;
            Activity activity2 = FindVideoResultFragment.this.f28719c;
            Intrinsics.checkExpressionValueIsNotNull(activity2, "activity");
            ActivityJumpUtil.m6605a(bVar, activity2, (ArrayList) datas, i, false, 8, null);
        }
    }

    /* renamed from: y */
    private final void m7299y() {
        ((VideoRecyclerView) mo7324a(C5205R.C5207id.videoRecyclerView)).setOnItemClickListener1(new C6321e());
    }

    /* compiled from: FindVideoResultFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/search/fragment/FindVideoResultFragment$videoKeywordRandomList$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.search.fragment.f$i */
    /* loaded from: classes2.dex */
    public static final class C6325i extends AbsHttpCallback {
        C6325i() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            FindVideoResultFragment.this.f31988p = JSONUtil.m12168b(result.getData(), VideoInfo2.Keyword.class);
        }
    }

    /* renamed from: z */
    private final void m7298z() {
        HttpHelper2.m11293a().m11309C(new C6325i());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FindVideoResultFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", C1721d.f11583g}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.search.fragment.f$f */
    /* loaded from: classes2.dex */
    public static final class C6322f implements OnRefreshListener {
        C6322f() {
        }

        @Override // com.scwang.smartrefresh.layout.p318b.OnRefreshListener
        /* renamed from: a_ */
        public final void mo5809a_(@NotNull RefreshLayout it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            FindVideoResultFragment.this.f29122h = 1;
            FindVideoResultFragment fVar = FindVideoResultFragment.this;
            fVar.mo7316a(fVar.m7305s(), FindVideoResultFragment.this.m7304t());
        }
    }

    /* renamed from: A */
    private final void m7326A() {
        ((XRefreshLayout) mo7324a(C5205R.C5207id.refreshLayout)).mo5849b(new C6322f());
        ((XRefreshLayout) mo7324a(C5205R.C5207id.refreshLayout)).mo5851b(new C6323g());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FindVideoResultFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", "onLoadMore"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.search.fragment.f$g */
    /* loaded from: classes2.dex */
    public static final class C6323g implements AbstractC6691b {
        C6323g() {
        }

        @Override // com.scwang.smartrefresh.layout.p318b.AbstractC6691b
        /* renamed from: a */
        public final void mo5810a(@NotNull RefreshLayout it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            FindVideoResultFragment.this.f29122h++;
            FindVideoResultFragment fVar = FindVideoResultFragment.this;
            fVar.mo7316a(fVar.m7305s(), FindVideoResultFragment.this.m7304t());
        }
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [T, java.util.ArrayList] */
    /* renamed from: B */
    private final void m7325B() {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = CommonExt.m6539a("全部", "只看长视频", "只看短视频");
        ((CheckVideoTypeMenu) mo7324a(C5205R.C5207id.checkVideoTypeMenu)).m8008a("综合", (ArrayList) objectRef.element, new C6319c(objectRef));
        View defaultView = ((CheckVideoTypeMenu) mo7324a(C5205R.C5207id.checkVideoTypeMenu)).getDefaultView();
        if (defaultView != null) {
            this.f31987o = (TextView) defaultView;
            ((CheckVideoTypeMenu) mo7324a(C5205R.C5207id.checkVideoTypeMenu)).setOnDefaultViewClick(new C6320d());
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type android.widget.TextView");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r1v2, types: [T, java.util.ArrayList] */
    /* renamed from: b */
    public final void m7315b(View view) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = CommonExt.m6539a(new TypePopupModel("综合", true, ""), new TypePopupModel("播放最多", "play"), new TypePopupModel("收藏最多", "like"), new TypePopupModel("最新视频", "online_at"));
        XPopup.C4900a d = new XPopup.C4900a(this.f28719c).m13179a(view).m13135e((Boolean) true).m13137d((Boolean) false);
        Activity activity = this.f28719c;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        BasePopupView a = d.m13169a((BasePopupView) new TypePopupView(activity, (ArrayList) objectRef.element));
        if (a != null) {
            TypePopupView typePopupView = (TypePopupView) a;
            typePopupView.setOnItemClickListener1(new C6324h(objectRef));
            typePopupView.m13063f();
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.search.view.TypePopupView");
    }

    /* compiled from: FindVideoResultFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/search/fragment/FindVideoResultFragment$showPopWindow$1", "Lcom/niming/weipa/ui/search/view/TypePopupView$OnItemClickListener;", "onClickListener", "", "position", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.search.fragment.f$h */
    /* loaded from: classes2.dex */
    public static final class C6324h implements TypePopupView.AbstractC6364a {

        /* renamed from: b */
        final /* synthetic */ Ref.ObjectRef f31996b;

        C6324h(Ref.ObjectRef objectRef) {
            this.f31996b = objectRef;
        }

        @Override // com.niming.weipa.p298ui.search.view.TypePopupView.AbstractC6364a
        /* renamed from: a */
        public void mo7157a(int i) {
            FindVideoResultFragment fVar = FindVideoResultFragment.this;
            Object obj = ((ArrayList) this.f31996b.element).get(i);
            Intrinsics.checkExpressionValueIsNotNull(obj, "menuDatas[position]");
            String order_key = ((TypePopupModel) obj).getOrder_key();
            Intrinsics.checkExpressionValueIsNotNull(order_key, "menuDatas[position].order_key");
            fVar.m7309d(order_key);
            FindVideoResultFragment.this.f29122h = 1;
            TextView w = FindVideoResultFragment.this.m7301w();
            if (w != null) {
                Object obj2 = ((ArrayList) this.f31996b.element).get(i);
                Intrinsics.checkExpressionValueIsNotNull(obj2, "menuDatas[position]");
                w.setText(((TypePopupModel) obj2).getContent());
            }
            FindVideoResultFragment fVar2 = FindVideoResultFragment.this;
            fVar2.mo7316a(fVar2.m7305s(), FindVideoResultFragment.this.m7304t());
        }
    }

    /* renamed from: e */
    private final void m7308e(String str) {
        m11484p();
        HttpHelper2.m11293a().m11245b(str, this.f31985m, this.f29122h, this.f31986n, this.f31989q);
    }

    /* renamed from: f */
    private final void m7307f(String str) {
        m11484p();
        HttpHelper2.m11293a().m11263a(str, this.f31985m, this.f29122h, this.f31986n, this.f31989q);
    }

    /* compiled from: FindVideoResultFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0014¨\u0006\u0007"}, m3940d2 = {"com/niming/weipa/ui/search/fragment/FindVideoResultFragment$absHttpCallback$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onFinish", "", "onSuccess", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.search.fragment.f$b */
    /* loaded from: classes2.dex */
    public static final class C6318b extends AbsHttpCallback {
        C6318b() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback, com.lzy.okgo.p280b.AbsCallback, com.lzy.okgo.p280b.Callback
        public void onFinish() {
            super.onFinish();
            FindVideoResultFragment.this.m11483q();
            XRefreshLayout xRefreshLayout = (XRefreshLayout) FindVideoResultFragment.this.mo7324a(C5205R.C5207id.refreshLayout);
            if (xRefreshLayout != null) {
                xRefreshLayout.mo5828p();
            }
            XRefreshLayout xRefreshLayout2 = (XRefreshLayout) FindVideoResultFragment.this.mo7324a(C5205R.C5207id.refreshLayout);
            if (xRefreshLayout2 != null) {
                xRefreshLayout2.mo5826q();
            }
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            List list;
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List<? extends VideoInfo2> parseArray = JSONUtil.m12168b(result.getData(), VideoInfo2.class);
                if (FindVideoResultFragment.this.f29122h == 1) {
                    if (parseArray.size() == 0) {
                        VideoRecyclerView videoRecyclerView = (VideoRecyclerView) FindVideoResultFragment.this.mo7324a(C5205R.C5207id.videoRecyclerView);
                        if (videoRecyclerView != null) {
                            videoRecyclerView.m7922a();
                            return;
                        }
                        return;
                    }
                    if (parseArray.size() > 3 && (list = FindVideoResultFragment.this.f31988p) != null && (!list.isEmpty())) {
                        VideoInfo2 videoInfo2 = new VideoInfo2();
                        videoInfo2.setKeywordList(FindVideoResultFragment.this.f31988p);
                        videoInfo2.setType(VideoInfo2.SEARCH_MODEL);
                        parseArray.add(2, videoInfo2);
                    }
                    VideoRecyclerView videoRecyclerView2 = (VideoRecyclerView) FindVideoResultFragment.this.mo7324a(C5205R.C5207id.videoRecyclerView);
                    if (videoRecyclerView2 != null) {
                        Intrinsics.checkExpressionValueIsNotNull(parseArray, "parseArray");
                        videoRecyclerView2.m7916b(parseArray);
                    }
                } else if (parseArray.size() == 0) {
                    FindVideoResultFragment fVar = FindVideoResultFragment.this;
                    fVar.f29122h--;
                } else {
                    VideoRecyclerView videoRecyclerView3 = (VideoRecyclerView) FindVideoResultFragment.this.mo7324a(C5205R.C5207id.videoRecyclerView);
                    if (videoRecyclerView3 != null) {
                        Intrinsics.checkExpressionValueIsNotNull(parseArray, "parseArray");
                        videoRecyclerView3.m7918a(parseArray);
                    }
                }
            } else {
                ToastUtils.m30052a(result.getMessage(), new Object[0]);
            }
        }
    }

    /* renamed from: a */
    public final void m7322a(@NotNull AbsHttpCallback aVar) {
        Intrinsics.checkParameterIsNotNull(aVar, "<set-?>");
        this.f31989q = aVar;
    }

    @NotNull
    /* renamed from: x */
    public final AbsHttpCallback m7300x() {
        return this.f31989q;
    }
}

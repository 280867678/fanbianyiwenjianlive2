package com.niming.weipa.p298ui.game;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alipay.sdk.util.C1708j;
import com.alipay.sdk.widget.C1721d;
import com.blankj.utilcode.util.DeviceUtils;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.SizeUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.lzy.okgo.OkGo;
import com.lzy.okgo.model.Progress;
import com.niming.baseadapter.BaseAdapter;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.C5132b;
import com.niming.framework.p291a.JSONUtil;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.C5205R;
import com.niming.weipa.base.AbstractC5212a;
import com.niming.weipa.browser.activity.AdWebGameActivity;
import com.niming.weipa.model.Ad2;
import com.niming.weipa.model.GameEnterModel;
import com.niming.weipa.model.GameModel;
import com.niming.weipa.model.RefreshEvent;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.focus_on.adapter.BannerImageAdapter;
import com.niming.weipa.p298ui.focus_on.adapter.GameAdapter;
import com.niming.weipa.p298ui.game.MyWalterActivity;
import com.niming.weipa.utils.ActivityJumpUtil;
import com.niming.weipa.utils.C6545i;
import com.niming.weipa.utils.CommonExt;
import com.niming.weipa.widget.SpaceViewItemLine;
import com.scwang.smartrefresh.layout.p317a.RefreshLayout;
import com.scwang.smartrefresh.layout.p318b.AbstractC6691b;
import com.scwang.smartrefresh.layout.p318b.OnRefreshListener;
import com.wechat.gogogo_0423.R;
import com.youth.banner.Banner;
import com.youth.banner.indicator.CircleIndicator;
import com.youth.banner.listener.OnBannerListener;
import com.youth.banner.listener.OnPageChangeListener;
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
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: GameFragment.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u0000 +2\u00020\u0001:\u0001+B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0002J\b\u0010\u0014\u001a\u00020\u0010H\u0002J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\u0016\u0010\u0017\u001a\u00020\u00102\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0002J\b\u0010\u001b\u001a\u00020\u0010H\u0002J\b\u0010\u001c\u001a\u00020\u0010H\u0002J\b\u0010\u001d\u001a\u00020\u0010H\u0002J\u0012\u0010\u001e\u001a\u00020\u00102\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016J\u0012\u0010!\u001a\u00020\u00102\b\u0010\"\u001a\u0004\u0018\u00010 H\u0016J\u0010\u0010#\u001a\u00020\u00102\u0006\u0010$\u001a\u00020%H\u0007J\u0018\u0010&\u001a\u00020\u00102\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020(H\u0016J\u0010\u0010*\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\nH\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006,"}, m3940d2 = {"Lcom/niming/weipa/ui/game/GameFragment;", "Lcom/niming/weipa/base/BaseFragment;", "()V", "adapter", "Lcom/niming/weipa/ui/focus_on/adapter/GameAdapter;", "getAdapter", "()Lcom/niming/weipa/ui/focus_on/adapter/GameAdapter;", "setAdapter", "(Lcom/niming/weipa/ui/focus_on/adapter/GameAdapter;)V", "gameModel", "Lcom/niming/weipa/model/GameModel;", "getGameModel", "()Lcom/niming/weipa/model/GameModel;", "setGameModel", "(Lcom/niming/weipa/model/GameModel;)V", "gameEnter", "", "code", "", "device_info", "gameModule", "getViewRes", "", "initBanner", "adList", "", "Lcom/niming/weipa/model/Ad2;", "initListener", "initRecyclerView", "initRefreshLayout", "initView", "view", "Landroid/view/View;", "onClick", "v", "onMessageEvent", NotificationCompat.f4165ai, "Lcom/niming/weipa/model/RefreshEvent;", "onVisibleToUserChanged", "isVisibleToUser", "", "invokeInResumeOrPause", "renderUI", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.game.a  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class GameFragment extends AbstractC5212a {

    /* renamed from: k */
    public static final C5804a f30579k = new C5804a(null);
    @NotNull

    /* renamed from: j */
    public GameAdapter f30580j;
    @Nullable

    /* renamed from: l */
    private GameModel f30581l;

    /* renamed from: m */
    private HashMap f30582m;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GameFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", "onLoadMore"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.game.a$k */
    /* loaded from: classes2.dex */
    public static final class C5814k implements AbstractC6691b {

        /* renamed from: a */
        public static final C5814k f30594a = new C5814k();

        C5814k() {
        }

        @Override // com.scwang.smartrefresh.layout.p318b.AbstractC6691b
        /* renamed from: a */
        public final void mo5810a(@NotNull RefreshLayout it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
        }
    }

    /* renamed from: a */
    public View m9219a(int i) {
        if (this.f30582m == null) {
            this.f30582m = new HashMap();
        }
        View view = (View) this.f30582m.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f30582m.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.framework.base.IFragment
    /* renamed from: i */
    public int mo6927i() {
        return R.layout.fragment_game;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View view) {
    }

    @Override // com.niming.weipa.base.AbstractC5212a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        m9205t();
    }

    /* renamed from: t */
    public void m9205t() {
        HashMap hashMap = this.f30582m;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GameFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.game.a$f */
    /* loaded from: classes2.dex */
    public static final class C5809f extends Lambda implements Function1<TextView, Unit> {
        C5809f() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(TextView textView) {
            m9198a(textView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m9198a(TextView textView) {
            String str;
            ActivityJumpUtil bVar = ActivityJumpUtil.f32629a;
            Activity activity = GameFragment.this.f28719c;
            GameModel s = GameFragment.this.m9206s();
            if (s == null || (str = s.getBalance()) == null) {
                str = "0";
            }
            bVar.m6608a((Context) activity, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GameFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.game.a$g */
    /* loaded from: classes2.dex */
    public static final class C5810g extends Lambda implements Function1<TextView, Unit> {
        C5810g() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(TextView textView) {
            m9197a(textView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m9197a(TextView textView) {
            String str;
            MyWalterActivity.C5794a aVar = MyWalterActivity.f30568b;
            Activity activity = GameFragment.this.f28719c;
            Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
            Activity activity2 = activity;
            GameModel s = GameFragment.this.m9206s();
            if (s == null || (str = s.getBalance()) == null) {
                str = "0";
            }
            aVar.m9223a(activity2, str);
        }
    }

    /* renamed from: a */
    public final void m9216a(@NotNull GameAdapter mVar) {
        Intrinsics.checkParameterIsNotNull(mVar, "<set-?>");
        this.f30580j = mVar;
    }

    @NotNull
    /* renamed from: r */
    public final GameAdapter m9207r() {
        GameAdapter mVar = this.f30580j;
        if (mVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        return mVar;
    }

    /* renamed from: a */
    public final void m9218a(@Nullable GameModel gameModel) {
        this.f30581l = gameModel;
    }

    @Nullable
    /* renamed from: s */
    public final GameModel m9206s() {
        return this.f30581l;
    }

    /* compiled from: GameFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, m3940d2 = {"Lcom/niming/weipa/ui/game/GameFragment$Companion;", "", "()V", "newInstance", "Lcom/niming/weipa/ui/game/GameFragment;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.game.a$a */
    /* loaded from: classes2.dex */
    public static final class C5804a {
        private C5804a() {
        }

        public /* synthetic */ C5804a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final GameFragment m9200a() {
            Bundle bundle = new Bundle();
            GameFragment aVar = new GameFragment();
            aVar.setArguments(bundle);
            return aVar;
        }
    }

    @Override // com.niming.weipa.base.AbstractC5212a, com.niming.framework.base.IFragment
    /* renamed from: a */
    public void mo6934a(@Nullable View view) {
        super.mo6934a(view);
        m9202w();
        m9203v();
        m9204u();
        setStatusLoading((XRefreshLayout) m9219a(C5205R.C5207id.refreshLayout));
        m9201x();
    }

    /* renamed from: u */
    private final void m9204u() {
        C6545i.m6557a((TextView) m9219a(C5205R.C5207id.tvWithdraw), 0L, new C5809f(), 1, null);
        C6545i.m6557a((TextView) m9219a(C5205R.C5207id.tvCharge), 0L, new C5810g(), 1, null);
    }

    /* renamed from: v */
    private final void m9203v() {
        Activity activity = this.f28719c;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        this.f30580j = new GameAdapter(activity);
        RecyclerView recyclerView = (RecyclerView) m9219a(C5205R.C5207id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "recyclerView");
        GameAdapter mVar = this.f30580j;
        if (mVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        recyclerView.setAdapter(mVar);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this.f28719c, 2);
        RecyclerView recyclerView2 = (RecyclerView) m9219a(C5205R.C5207id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView2, "recyclerView");
        recyclerView2.setLayoutManager(gridLayoutManager);
        gridLayoutManager.m36811a(new C5812i());
        SpaceViewItemLine fVar = new SpaceViewItemLine(SizeUtils.m30309a(9.0f));
        fVar.m6065b(false);
        fVar.m6066a(false);
        ((RecyclerView) m9219a(C5205R.C5207id.recyclerView)).addItemDecoration(fVar);
        GameAdapter mVar2 = this.f30580j;
        if (mVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        mVar2.setOnItemClickListener(new C5811h());
    }

    /* compiled from: GameFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¨\u0006\u0005"}, m3940d2 = {"com/niming/weipa/ui/game/GameFragment$initRecyclerView$onSpanSizeLookup$1", "Landroidx/recyclerview/widget/GridLayoutManager$SpanSizeLookup;", "getSpanSize", "", "position", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.game.a$i */
    /* loaded from: classes2.dex */
    public static final class C5812i extends GridLayoutManager.AbstractC0916b {
        C5812i() {
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.AbstractC0916b
        /* renamed from: a */
        public int mo7704a(int i) {
            return GameFragment.this.m9207r().getData().size() == 0 ? 2 : 1;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GameFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0006"}, m3940d2 = {"<anonymous>", "", "position", "", Progress.TAG, "id", "onItemClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.game.a$h */
    /* loaded from: classes2.dex */
    public static final class C5811h implements BaseAdapter.AbstractC5107a {
        C5811h() {
        }

        @Override // com.niming.baseadapter.BaseAdapter.AbstractC5107a
        /* renamed from: a */
        public final void mo6818a(int i, int i2, int i3) {
            C5132b b = C5132b.m12191b();
            Intrinsics.checkExpressionValueIsNotNull(b, "ClickUtils.getInstance()");
            if (!b.m12190c()) {
                GameModel.ListBean listBean = GameFragment.this.m9207r().getData().get(i);
                String model = DeviceUtils.m29011h();
                GameFragment aVar = GameFragment.this;
                Intrinsics.checkExpressionValueIsNotNull(listBean, "listBean");
                String code = listBean.getCode();
                Intrinsics.checkExpressionValueIsNotNull(code, "listBean.code");
                Intrinsics.checkExpressionValueIsNotNull(model, "model");
                aVar.m9211a(code, model);
            }
        }
    }

    /* renamed from: w */
    private final void m9202w() {
        ((XRefreshLayout) m9219a(C5205R.C5207id.refreshLayout)).mo5865N(false);
        ((XRefreshLayout) m9219a(C5205R.C5207id.refreshLayout)).mo5849b(new C5813j());
        ((XRefreshLayout) m9219a(C5205R.C5207id.refreshLayout)).mo5851b(C5814k.f30594a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GameFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", C1721d.f11583g}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.game.a$j */
    /* loaded from: classes2.dex */
    public static final class C5813j implements OnRefreshListener {
        C5813j() {
        }

        @Override // com.scwang.smartrefresh.layout.p318b.OnRefreshListener
        /* renamed from: a_ */
        public final void mo5809a_(@NotNull RefreshLayout it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            GameFragment.this.m9201x();
        }
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [T, com.niming.weipa.ui.focus_on.adapter.c] */
    /* renamed from: a */
    private final void m9210a(List<? extends Ad2> list) {
        ArrayList a = CommonExt.m6539a(new String[0]);
        for (Ad2 ad2 : list) {
            String cover = ad2.getCover();
            if (cover != null) {
                a.add(cover);
            }
        }
        if (a.size() == 0) {
            ConstraintLayout constraintLayout = (ConstraintLayout) m9219a(C5205R.C5207id.topContainer);
            if (constraintLayout != null) {
                constraintLayout.setVisibility(8);
                return;
            }
            return;
        }
        ConstraintLayout constraintLayout2 = (ConstraintLayout) m9219a(C5205R.C5207id.topContainer);
        if (constraintLayout2 != null) {
            constraintLayout2.setVisibility(0);
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new BannerImageAdapter(a, 0.0f, 2, null);
        Banner banner = (Banner) m9219a(C5205R.C5207id.banner);
        if (banner != null) {
            banner.addOnPageChangeListener(new C5807d(list, objectRef));
            Context context = getContext();
            if (context != null) {
                banner.addBannerLifecycleObserver((FragmentActivity) context);
                banner.setIndicator(new CircleIndicator(getContext()));
                banner.setAdapter((BannerImageAdapter) objectRef.element);
                TextView tvTitle = (TextView) m9219a(C5205R.C5207id.tvTitle);
                Intrinsics.checkExpressionValueIsNotNull(tvTitle, "tvTitle");
                tvTitle.setText(((Ad2) list.get(0)).getTitle());
                banner.setOnBannerListener(new C5808e(list, objectRef));
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        }
    }

    /* compiled from: GameFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J \u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005H\u0016J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0005H\u0016¨\u0006\f¸\u0006\u0000"}, m3940d2 = {"com/niming/weipa/ui/game/GameFragment$initBanner$2$1", "Lcom/youth/banner/listener/OnPageChangeListener;", "onPageScrollStateChanged", "", "state", "", "onPageScrolled", "position", "positionOffset", "", "positionOffsetPixels", "onPageSelected", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.game.a$d */
    /* loaded from: classes2.dex */
    public static final class C5807d implements OnPageChangeListener {

        /* renamed from: b */
        final /* synthetic */ List f30586b;

        /* renamed from: c */
        final /* synthetic */ Ref.ObjectRef f30587c;

        @Override // com.youth.banner.listener.OnPageChangeListener
        public void onPageScrollStateChanged(int i) {
        }

        @Override // com.youth.banner.listener.OnPageChangeListener
        public void onPageScrolled(int i, float f, int i2) {
        }

        C5807d(List list, Ref.ObjectRef objectRef) {
            this.f30586b = list;
            this.f30587c = objectRef;
        }

        @Override // com.youth.banner.listener.OnPageChangeListener
        public void onPageSelected(int i) {
            TextView tvTitle = (TextView) GameFragment.this.m9219a(C5205R.C5207id.tvTitle);
            Intrinsics.checkExpressionValueIsNotNull(tvTitle, "tvTitle");
            tvTitle.setText(((Ad2) this.f30586b.get(i)).getTitle());
        }
    }

    /* compiled from: GameFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001a\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b¸\u0006\u0000"}, m3940d2 = {"com/niming/weipa/ui/game/GameFragment$initBanner$2$2", "Lcom/youth/banner/listener/OnBannerListener;", "", "OnBannerClick", "", "str", "position", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.game.a$e */
    /* loaded from: classes2.dex */
    public static final class C5808e implements OnBannerListener<String> {

        /* renamed from: b */
        final /* synthetic */ List f30589b;

        /* renamed from: c */
        final /* synthetic */ Ref.ObjectRef f30590c;

        C5808e(List list, Ref.ObjectRef objectRef) {
            this.f30589b = list;
            this.f30590c = objectRef;
        }

        /* renamed from: a */
        public void OnBannerClick(@Nullable String str, int i) {
            String link = ((Ad2) this.f30589b.get(i)).getLink();
            if (link != null) {
                Context context = GameFragment.this.getContext();
                if (context != null) {
                    ActivityJumpUtil.m6610a((Activity) context, link, false, false, 8, null);
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type android.app.Activity");
            }
        }
    }

    /* compiled from: GameFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0014¨\u0006\u0007"}, m3940d2 = {"com/niming/weipa/ui/game/GameFragment$gameEnter$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onFinish", "", "onSuccess", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.game.a$b */
    /* loaded from: classes2.dex */
    public static final class C5805b extends AbsHttpCallback {
        C5805b() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback, com.lzy.okgo.p280b.AbsCallback, com.lzy.okgo.p280b.Callback
        public void onFinish() {
            super.onFinish();
            GameFragment.this.m12120c();
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            String str;
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                GameEnterModel parseObject = (GameEnterModel) JSONUtil.m12169a(result.getData(), GameEnterModel.class);
                Intrinsics.checkExpressionValueIsNotNull(parseObject, "parseObject");
                if (TextUtils.isEmpty(parseObject.getUrl())) {
                    ToastUtils.m30052a("稍后再试下", new Object[0]);
                    return;
                }
                AdWebGameActivity.C5218a aVar = AdWebGameActivity.f29139b;
                Activity activity = GameFragment.this.f28719c;
                Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                String url = parseObject.getUrl();
                GameModel s = GameFragment.this.m9206s();
                if (s == null || (str = s.getBalance()) == null) {
                    str = "0";
                }
                aVar.m11412a(activity, url, str);
                return;
            }
            ToastUtils.m30052a(result.getMessage(), new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m9211a(String str, String str2) {
        m12122a("加载中");
        HttpHelper2.m11293a().m11202g(str, str2, new C5805b());
    }

    @Override // com.niming.framework.base.BaseFragment, com.niming.framework.base.FragmentUserVisibleController.AbstractC5145b
    /* renamed from: a */
    public void mo8941a(boolean z, boolean z2) {
        super.mo8941a(z, z2);
        if (!z) {
            OkGo a = OkGo.m12789a();
            Intrinsics.checkExpressionValueIsNotNull(a, "OkGo.getInstance()");
            OkGo.m12779a(a.m12773d(), "gameModule");
            OkGo a2 = OkGo.m12789a();
            Intrinsics.checkExpressionValueIsNotNull(a2, "OkGo.getInstance()");
            OkGo.m12779a(a2.m12773d(), "gameEnter");
        }
    }

    /* compiled from: GameFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0014¨\u0006\u0007"}, m3940d2 = {"com/niming/weipa/ui/game/GameFragment$gameModule$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onFinish", "", "onSuccess", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.game.a$c */
    /* loaded from: classes2.dex */
    public static final class C5806c extends AbsHttpCallback {
        C5806c() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            GameModel gameModel = (GameModel) JSONUtil.m12169a(result.getData(), GameModel.class);
            if (gameModel != null) {
                GameFragment.this.m9218a(gameModel);
                GameFragment.this.m9209b(gameModel);
            }
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback, com.lzy.okgo.p280b.AbsCallback, com.lzy.okgo.p280b.Callback
        public void onFinish() {
            super.onFinish();
            GameFragment.this.setStatusComplete();
            XRefreshLayout xRefreshLayout = (XRefreshLayout) GameFragment.this.m9219a(C5205R.C5207id.refreshLayout);
            if (xRefreshLayout != null) {
                xRefreshLayout.mo5826q();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: x */
    public final void m9201x() {
        HttpHelper2.m11293a().m11307D(new C5806c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public final void m9209b(GameModel gameModel) {
        if (gameModel.getAd() != null) {
            List<Ad2> ad = gameModel.getAd();
            Intrinsics.checkExpressionValueIsNotNull(ad, "gameModel.ad");
            m9210a((List<? extends Ad2>) ad);
        }
        TextView textView = (TextView) m9219a(C5205R.C5207id.tvBalanceNum);
        if (textView != null) {
            textView.setText("¥ " + gameModel.getBalance());
        }
        GameAdapter mVar = this.f30580j;
        if (mVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        mVar.replaceAll(gameModel.getList());
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    /* renamed from: a */
    public final void m9217a(@NotNull RefreshEvent event) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        if (event.isCode(31)) {
            Object data = event.getData();
            if (data != null) {
                String str = (String) data;
                LogUtils.m31413b("onMessageEvent =  " + str);
                TextView textView = (TextView) m9219a(C5205R.C5207id.tvBalanceNum);
                if (textView != null) {
                    textView.setText("¥ " + str);
                    return;
                }
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
        }
    }
}

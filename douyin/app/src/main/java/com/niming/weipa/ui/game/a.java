package com.niming.weipa.ui.game;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.w;
import com.blankj.utilcode.util.z0;
import com.niming.baseadapter.a;
import com.niming.framework.net.Result;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.R;
import com.niming.weipa.browser.activity.AdWebGameActivity;
import com.niming.weipa.model.Ad2;
import com.niming.weipa.model.GameEnterModel;
import com.niming.weipa.model.GameModel;
import com.niming.weipa.model.RefreshEvent;
import com.niming.weipa.ui.feedback.FeedbackReplyActivity;
import com.niming.weipa.ui.game.MyWalterActivity;
import com.niming.weipa.ui.login.LoginActivity;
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
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 02\u00020\u0001:\u00010B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0017H\u0002J\b\u0010\u0019\u001a\u00020\u0015H\u0002J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\u0016\u0010\u001c\u001a\u00020\u00152\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0002J\b\u0010 \u001a\u00020\u0015H\u0002J\b\u0010!\u001a\u00020\u0015H\u0002J\b\u0010\"\u001a\u00020\u0015H\u0002J\u0012\u0010#\u001a\u00020\u00152\b\u0010$\u001a\u0004\u0018\u00010%H\u0016J\u0012\u0010&\u001a\u00020\u00152\b\u0010'\u001a\u0004\u0018\u00010%H\u0016J\u0010\u0010(\u001a\u00020\u00152\u0006\u0010)\u001a\u00020*H\u0007J\u0018\u0010+\u001a\u00020\u00152\u0006\u0010,\u001a\u00020\u00102\u0006\u0010-\u001a\u00020\u0010H\u0016J\u0010\u0010.\u001a\u00020\u00152\u0006\u0010\t\u001a\u00020\nH\u0002J\u0010\u0010/\u001a\u00020\u00152\u0006\u0010'\u001a\u00020%H\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u00061"}, d2 = {"Lcom/niming/weipa/ui/game/GameFragment;", "Lcom/niming/weipa/base/BaseFragment;", "()V", "adapter", "Lcom/niming/weipa/ui/focus_on/adapter/GameAdapter;", "getAdapter", "()Lcom/niming/weipa/ui/focus_on/adapter/GameAdapter;", "setAdapter", "(Lcom/niming/weipa/ui/focus_on/adapter/GameAdapter;)V", "gameModel", "Lcom/niming/weipa/model/GameModel;", "getGameModel", "()Lcom/niming/weipa/model/GameModel;", "setGameModel", "(Lcom/niming/weipa/model/GameModel;)V", "isShowTitle", "", "()Z", "setShowTitle", "(Z)V", "gameEnter", "", "code", "", "device_info", "gameModule", "getViewRes", "", "initBanner", "adList", "", "Lcom/niming/weipa/model/Ad2;", "initListener", "initRecyclerView", "initRefreshLayout", "initView", "view", "Landroid/view/View;", "onClick", "v", "onMessageEvent", NotificationCompat.i0, "Lcom/niming/weipa/model/RefreshEvent;", "onVisibleToUserChanged", "isVisibleToUser", "invokeInResumeOrPause", "renderUI", "viewListener", "Companion", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class a extends com.niming.weipa.base.a {
    public static final C0312a F0 = new C0312a(null);
    @NotNull
    public com.niming.weipa.ui.focus_on.adapter.m B0;
    @Nullable
    private GameModel C0;
    private boolean D0;
    private HashMap E0;

    /* compiled from: GameFragment.kt */
    /* renamed from: com.niming.weipa.ui.game.a$a */
    /* loaded from: classes2.dex */
    public static final class C0312a {
        private C0312a() {
        }

        public static /* synthetic */ a a(C0312a aVar, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = false;
            }
            return aVar.a(z);
        }

        public /* synthetic */ C0312a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final a a(boolean z) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("isShowTitle", z);
            a aVar = new a();
            aVar.setArguments(bundle);
            return aVar;
        }
    }

    /* compiled from: GameFragment.kt */
    /* loaded from: classes2.dex */
    public static final class b extends com.niming.weipa.e.a {
        b() {
            a.this = r1;
        }

        @Override // com.niming.weipa.e.a, c.f.a.e.a, c.f.a.e.c
        public void onFinish() {
            super.onFinish();
            a.this.h();
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            String str;
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                GameEnterModel parseObject = (GameEnterModel) com.niming.framework.b.g.b(result.getData(), GameEnterModel.class);
                Intrinsics.checkExpressionValueIsNotNull(parseObject, "parseObject");
                if (TextUtils.isEmpty(parseObject.getUrl())) {
                    ToastUtils.c("稍后再试下", new Object[0]);
                    return;
                }
                AdWebGameActivity.a aVar = AdWebGameActivity.B0;
                Activity activity = ((com.niming.framework.base.a) a.this).q0;
                Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                String url = parseObject.getUrl();
                GameModel v = a.this.v();
                if (v == null || (str = v.getBalance()) == null) {
                    str = "0";
                }
                aVar.a(activity, url, str);
                return;
            }
            ToastUtils.c(result.getMessage(), new Object[0]);
        }
    }

    /* compiled from: GameFragment.kt */
    /* loaded from: classes2.dex */
    public static final class c extends com.niming.weipa.e.a {
        c() {
            a.this = r1;
        }

        @Override // com.niming.weipa.e.a, c.f.a.e.a, c.f.a.e.c
        public void onFinish() {
            super.onFinish();
            a.this.setStatusComplete();
            XRefreshLayout xRefreshLayout = (XRefreshLayout) a.this.a(R.id.refreshLayout);
            if (xRefreshLayout != null) {
                xRefreshLayout.g();
            }
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            GameModel gameModel = (GameModel) com.niming.framework.b.g.b(result.getData(), GameModel.class);
            if (gameModel != null) {
                a.this.a(gameModel);
                a.this.b(gameModel);
            }
        }
    }

    /* compiled from: GameFragment.kt */
    /* loaded from: classes2.dex */
    public static final class d implements OnPageChangeListener {
        final /* synthetic */ List p0;
        final /* synthetic */ Ref.ObjectRef q0;

        d(List list, Ref.ObjectRef objectRef) {
            a.this = r1;
            this.p0 = list;
            this.q0 = objectRef;
        }

        @Override // com.youth.banner.listener.OnPageChangeListener
        public void onPageScrollStateChanged(int i) {
        }

        @Override // com.youth.banner.listener.OnPageChangeListener
        public void onPageScrolled(int i, float f, int i2) {
        }

        @Override // com.youth.banner.listener.OnPageChangeListener
        public void onPageSelected(int i) {
            TextView tvTitle = (TextView) a.this.a(R.id.tvTitle);
            Intrinsics.checkExpressionValueIsNotNull(tvTitle, "tvTitle");
            tvTitle.setText(((Ad2) this.p0.get(i)).getTitle());
        }
    }

    /* compiled from: GameFragment.kt */
    /* loaded from: classes2.dex */
    public static final class e implements OnBannerListener<String> {

        /* renamed from: b */
        final /* synthetic */ List f8781b;

        /* renamed from: c */
        final /* synthetic */ Ref.ObjectRef f8782c;

        e(List list, Ref.ObjectRef objectRef) {
            a.this = r1;
            this.f8781b = list;
            this.f8782c = objectRef;
        }

        /* renamed from: a */
        public void OnBannerClick(@Nullable String str, int i) {
            String link = ((Ad2) this.f8781b.get(i)).getLink();
            if (link != null) {
                Context context = a.this.getContext();
                if (context != null) {
                    Activity activity = (Activity) context;
                    String position = ((Ad2) this.f8781b.get(i)).getPosition();
                    if (position == null) {
                        position = "";
                    }
                    com.niming.weipa.utils.b.a(activity, link, false, false, position, 8, (Object) null);
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type android.app.Activity");
            }
        }
    }

    /* compiled from: GameFragment.kt */
    /* loaded from: classes2.dex */
    public static final class f extends Lambda implements Function1<TextView, Unit> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f() {
            super(1);
            a.this = r1;
        }

        public final void a(TextView textView) {
            String str;
            com.niming.weipa.utils.b bVar = com.niming.weipa.utils.b.f9284a;
            Activity activity = ((com.niming.framework.base.a) a.this).q0;
            GameModel v = a.this.v();
            if (v == null || (str = v.getBalance()) == null) {
                str = "0";
            }
            bVar.a((Context) activity, str);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TextView textView) {
            a(textView);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: GameFragment.kt */
    /* loaded from: classes2.dex */
    public static final class g extends Lambda implements Function1<TextView, Unit> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g() {
            super(1);
            a.this = r1;
        }

        public final void a(TextView textView) {
            String str;
            MyWalterActivity.a aVar = MyWalterActivity.s0;
            Activity activity = ((com.niming.framework.base.a) a.this).q0;
            Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
            GameModel v = a.this.v();
            if (v == null || (str = v.getBalance()) == null) {
                str = "0";
            }
            aVar.a(activity, str);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TextView textView) {
            a(textView);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: GameFragment.kt */
    /* loaded from: classes2.dex */
    public static final class h implements a.b {
        h() {
            a.this = r1;
        }

        @Override // com.niming.baseadapter.a.b
        public final void a(int i, int i2, int i3) {
            com.niming.framework.b.b b2 = com.niming.framework.b.b.b();
            Intrinsics.checkExpressionValueIsNotNull(b2, "ClickUtils.getInstance()");
            if (!b2.a()) {
                GameModel.ListBean listBean = a.this.u().getData().get(i);
                String model = w.j();
                a aVar = a.this;
                Intrinsics.checkExpressionValueIsNotNull(listBean, "listBean");
                String code = listBean.getCode();
                Intrinsics.checkExpressionValueIsNotNull(code, "listBean.code");
                Intrinsics.checkExpressionValueIsNotNull(model, "model");
                aVar.a(code, model);
            }
        }
    }

    /* compiled from: GameFragment.kt */
    /* loaded from: classes2.dex */
    public static final class i extends GridLayoutManager.b {
        i() {
            a.this = r1;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.b
        public int a(int i) {
            return a.this.u().getData().size() == 0 ? 2 : 1;
        }
    }

    /* compiled from: GameFragment.kt */
    /* loaded from: classes2.dex */
    public static final class j implements com.scwang.smartrefresh.layout.c.d {
        j() {
            a.this = r1;
        }

        @Override // com.scwang.smartrefresh.layout.c.d
        public final void a(@NotNull com.scwang.smartrefresh.layout.b.j it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            a.this.x();
        }
    }

    /* compiled from: GameFragment.kt */
    /* loaded from: classes2.dex */
    public static final class k implements com.scwang.smartrefresh.layout.c.b {
        public static final k o0 = new k();

        k() {
        }

        @Override // com.scwang.smartrefresh.layout.c.b
        public final void b(@NotNull com.scwang.smartrefresh.layout.b.j it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
        }
    }

    /* compiled from: GameFragment.kt */
    /* loaded from: classes2.dex */
    public static final class l extends Lambda implements Function1<TextView, Unit> {
        final /* synthetic */ GameModel $gameModel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(GameModel gameModel) {
            super(1);
            a.this = r1;
            this.$gameModel = gameModel;
        }

        public final void a(TextView textView) {
            if (this.$gameModel.getUser_is_bind_game() == 0) {
                LoginActivity.a aVar = LoginActivity.y0;
                Activity activity = ((com.niming.framework.base.a) a.this).q0;
                Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                aVar.a(activity, 4);
                return;
            }
            ToastUtils.c("已经注册过了呢", new Object[0]);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TextView textView) {
            a(textView);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: GameFragment.kt */
    /* loaded from: classes2.dex */
    public static final class m extends Lambda implements Function1<ImageView, Unit> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m() {
            super(1);
            a.this = r1;
        }

        public final void a(ImageView imageView) {
            FeedbackReplyActivity.a(((com.niming.framework.base.a) a.this).q0, FeedbackReplyActivity.w0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ImageView imageView) {
            a(imageView);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: GameFragment.kt */
    /* loaded from: classes2.dex */
    public static final class n implements ViewTreeObserver.OnGlobalLayoutListener {
        final /* synthetic */ View p0;

        n(View view) {
            a.this = r1;
            this.p0 = view;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (Build.VERSION.SDK_INT >= 16) {
                this.p0.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            } else {
                this.p0.getViewTreeObserver().removeGlobalOnLayoutListener(this);
            }
            int id = this.p0.getId();
            if (id != com.wechat.zeroone_twenty_five_0125.R.id.banner) {
                if (id == com.wechat.zeroone_twenty_five_0125.R.id.toolbar) {
                    if (a.this.w()) {
                        Toolbar toolbar = (Toolbar) a.this.a(R.id.toolbar);
                        Intrinsics.checkExpressionValueIsNotNull(toolbar, "toolbar");
                        ViewGroup.LayoutParams layoutParams = toolbar.getLayoutParams();
                        layoutParams.height = z0.a(75.0f);
                        Toolbar toolbar2 = (Toolbar) a.this.a(R.id.toolbar);
                        Intrinsics.checkExpressionValueIsNotNull(toolbar2, "toolbar");
                        toolbar2.setLayoutParams(layoutParams);
                        return;
                    }
                    Toolbar toolbar3 = (Toolbar) a.this.a(R.id.toolbar);
                    Intrinsics.checkExpressionValueIsNotNull(toolbar3, "toolbar");
                    ViewGroup.LayoutParams layoutParams2 = toolbar3.getLayoutParams();
                    layoutParams2.height = z0.a(0.0f);
                    Toolbar toolbar4 = (Toolbar) a.this.a(R.id.toolbar);
                    Intrinsics.checkExpressionValueIsNotNull(toolbar4, "toolbar");
                    toolbar4.setLayoutParams(layoutParams2);
                }
            } else if (a.this.w()) {
                Banner banner = (Banner) a.this.a(R.id.banner);
                Intrinsics.checkExpressionValueIsNotNull(banner, "banner");
                ViewGroup.LayoutParams layoutParams3 = banner.getLayoutParams();
                if (layoutParams3 != null) {
                    ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) layoutParams3)).topMargin = z0.a(83.0f);
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            } else {
                Banner banner2 = (Banner) a.this.a(R.id.banner);
                Intrinsics.checkExpressionValueIsNotNull(banner2, "banner");
                ViewGroup.LayoutParams layoutParams4 = banner2.getLayoutParams();
                if (layoutParams4 != null) {
                    ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) layoutParams4)).topMargin = z0.a(8.0f);
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            }
        }
    }

    private final void A() {
        ((XRefreshLayout) a(R.id.refreshLayout)).s(false);
        ((XRefreshLayout) a(R.id.refreshLayout)).a((com.scwang.smartrefresh.layout.c.d) new j());
        ((XRefreshLayout) a(R.id.refreshLayout)).a((com.scwang.smartrefresh.layout.c.b) k.o0);
    }

    public final void x() {
        com.niming.weipa.e.c.b().f(new c());
    }

    private final void y() {
        com.niming.weipa.utils.i.a((TextView) a(R.id.tvWithdraw), 0L, new f(), 1, null);
        com.niming.weipa.utils.i.a((TextView) a(R.id.tvCharge), 0L, new g(), 1, null);
    }

    private final void z() {
        Activity activity = this.q0;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        this.B0 = new com.niming.weipa.ui.focus_on.adapter.m(activity);
        RecyclerView recyclerView = (RecyclerView) a(R.id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "recyclerView");
        com.niming.weipa.ui.focus_on.adapter.m mVar = this.B0;
        if (mVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        recyclerView.setAdapter(mVar);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this.q0, 2);
        RecyclerView recyclerView2 = (RecyclerView) a(R.id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView2, "recyclerView");
        recyclerView2.setLayoutManager(gridLayoutManager);
        gridLayoutManager.a(new i());
        com.niming.weipa.widget.f fVar = new com.niming.weipa.widget.f(z0.a(9.0f));
        fVar.d(false);
        fVar.b(false);
        ((RecyclerView) a(R.id.recyclerView)).addItemDecoration(fVar);
        com.niming.weipa.ui.focus_on.adapter.m mVar2 = this.B0;
        if (mVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        mVar2.setOnItemClickListener(new h());
    }

    public View a(int i2) {
        if (this.E0 == null) {
            this.E0 = new HashMap();
        }
        View view = (View) this.E0.get(Integer.valueOf(i2));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i2);
        this.E0.put(Integer.valueOf(i2), findViewById);
        return findViewById;
    }

    public final void c(boolean z) {
        this.D0 = z;
    }

    @Override // com.niming.framework.base.f
    public int getViewRes() {
        return com.wechat.zeroone_twenty_five_0125.R.layout.fragment_game;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View view) {
    }

    @Override // com.niming.weipa.base.a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        t();
    }

    public void t() {
        HashMap hashMap = this.E0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @NotNull
    public final com.niming.weipa.ui.focus_on.adapter.m u() {
        com.niming.weipa.ui.focus_on.adapter.m mVar = this.B0;
        if (mVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        return mVar;
    }

    @Nullable
    public final GameModel v() {
        return this.C0;
    }

    public final boolean w() {
        return this.D0;
    }

    private final void b(View view) {
        view.getViewTreeObserver().addOnGlobalLayoutListener(new n(view));
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [T, com.niming.weipa.ui.focus_on.adapter.c] */
    private final void c(List<? extends Ad2> list) {
        ArrayList a2 = com.niming.weipa.utils.j.a(new String[0]);
        for (Ad2 ad2 : list) {
            String cover = ad2.getCover();
            if (cover != null) {
                a2.add(cover);
            }
        }
        if (a2.size() == 0) {
            ConstraintLayout constraintLayout = (ConstraintLayout) a(R.id.topContainer);
            if (constraintLayout != null) {
                constraintLayout.setVisibility(8);
                return;
            }
            return;
        }
        ConstraintLayout constraintLayout2 = (ConstraintLayout) a(R.id.topContainer);
        if (constraintLayout2 != null) {
            constraintLayout2.setVisibility(0);
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new com.niming.weipa.ui.focus_on.adapter.c(a2, 0.0f, 2, null);
        Banner banner = (Banner) a(R.id.banner);
        if (banner != null) {
            banner.addOnPageChangeListener(new d(list, objectRef));
            Context context = getContext();
            if (context != null) {
                banner.addBannerLifecycleObserver((FragmentActivity) context);
                banner.setIndicator(new CircleIndicator(getContext()));
                banner.setAdapter((com.niming.weipa.ui.focus_on.adapter.c) objectRef.element);
                TextView tvTitle = (TextView) a(R.id.tvTitle);
                Intrinsics.checkExpressionValueIsNotNull(tvTitle, "tvTitle");
                tvTitle.setText(((Ad2) list.get(0)).getTitle());
                banner.setOnBannerListener(new e(list, objectRef));
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        }
    }

    public final void b(GameModel gameModel) {
        if (gameModel.getAd() != null) {
            List<Ad2> ad = gameModel.getAd();
            Intrinsics.checkExpressionValueIsNotNull(ad, "gameModel.ad");
            c(ad);
        }
        TextView textView = (TextView) a(R.id.tvBalanceNum);
        if (textView != null) {
            textView.setText("¥ " + gameModel.getBalance());
        }
        com.niming.weipa.ui.focus_on.adapter.m mVar = this.B0;
        if (mVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        mVar.replaceAll(gameModel.getList());
        if (gameModel.getGame_is_open_bind() == 1) {
            TextView tvRegistered = (TextView) a(R.id.tvRegistered);
            Intrinsics.checkExpressionValueIsNotNull(tvRegistered, "tvRegistered");
            tvRegistered.setVisibility(0);
            if (gameModel.getGame_bind_money() > 0) {
                TextView tvRegisteredReward = (TextView) a(R.id.tvRegisteredReward);
                Intrinsics.checkExpressionValueIsNotNull(tvRegisteredReward, "tvRegisteredReward");
                tvRegisteredReward.setVisibility(0);
                TextView tvRegisteredReward2 = (TextView) a(R.id.tvRegisteredReward);
                Intrinsics.checkExpressionValueIsNotNull(tvRegisteredReward2, "tvRegisteredReward");
                StringBuilder sb = new StringBuilder();
                sb.append((char) 36865);
                sb.append(gameModel.getGame_bind_money());
                sb.append((char) 20803);
                tvRegisteredReward2.setText(sb.toString());
            }
            com.niming.weipa.utils.i.a((TextView) a(R.id.tvRegistered), 0L, new l(gameModel), 1, null);
        }
        if (gameModel.getGame_feedback_display() == 1) {
            ImageView ivFeedback = (ImageView) a(R.id.ivFeedback);
            Intrinsics.checkExpressionValueIsNotNull(ivFeedback, "ivFeedback");
            ivFeedback.setVisibility(0);
            com.niming.weipa.utils.i.a((ImageView) a(R.id.ivFeedback), 0L, new m(), 1, null);
            return;
        }
        ImageView ivFeedback2 = (ImageView) a(R.id.ivFeedback);
        Intrinsics.checkExpressionValueIsNotNull(ivFeedback2, "ivFeedback");
        ivFeedback2.setVisibility(8);
    }

    public final void a(@NotNull com.niming.weipa.ui.focus_on.adapter.m mVar) {
        Intrinsics.checkParameterIsNotNull(mVar, "<set-?>");
        this.B0 = mVar;
    }

    public final void a(@Nullable GameModel gameModel) {
        this.C0 = gameModel;
    }

    @Override // com.niming.weipa.base.a, com.niming.framework.base.f
    public void a(@Nullable View view) {
        super.a(view);
        Bundle arguments = getArguments();
        boolean z = false;
        if (arguments != null) {
            z = arguments.getBoolean("isShowTitle", false);
        }
        this.D0 = z;
        A();
        z();
        y();
        setStatusLoading((XRefreshLayout) a(R.id.refreshLayout));
        x();
        Banner banner = (Banner) a(R.id.banner);
        Intrinsics.checkExpressionValueIsNotNull(banner, "banner");
        b(banner);
        Toolbar toolbar = (Toolbar) a(R.id.toolbar);
        Intrinsics.checkExpressionValueIsNotNull(toolbar, "toolbar");
        b(toolbar);
    }

    public final void a(String str, String str2) {
        a("加载中");
        com.niming.weipa.e.c.b().d(str, str2, new b());
    }

    @Override // com.niming.framework.base.a, com.niming.framework.base.d.b
    public void a(boolean z, boolean z2) {
        super.a(z, z2);
        if (!z) {
            c.f.a.b k2 = c.f.a.b.k();
            Intrinsics.checkExpressionValueIsNotNull(k2, "OkGo.getInstance()");
            c.f.a.b.a(k2.i(), "gameModule");
            c.f.a.b k3 = c.f.a.b.k();
            Intrinsics.checkExpressionValueIsNotNull(k3, "OkGo.getInstance()");
            c.f.a.b.a(k3.i(), "gameEnter");
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void a(@NotNull RefreshEvent event) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        if (event.isCode(31)) {
            Object data = event.getData();
            if (data != null) {
                String str = (String) data;
                LogUtils.b("onMessageEvent =  " + str);
                TextView textView = (TextView) a(R.id.tvBalanceNum);
                if (textView != null) {
                    textView.setText("¥ " + str);
                    return;
                }
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
        } else if (event.isCode(32)) {
            x();
        }
    }
}

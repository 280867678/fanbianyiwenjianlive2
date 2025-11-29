package com.niming.weipa.p298ui.focus_on;

import android.app.Activity;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alipay.sdk.util.C1708j;
import com.alipay.sdk.widget.C1721d;
import com.blankj.utilcode.util.ConvertUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.lzy.okgo.model.Progress;
import com.niming.baseadapter.BaseAdapter;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.JSONUtil;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.C5205R;
import com.niming.weipa.base.AbstractC5212a;
import com.niming.weipa.model.RelationListBean;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.focus_on.widget.FocusOnHeaderView;
import com.niming.weipa.p298ui.hot_video.activity.VideoListActivity;
import com.niming.weipa.p298ui.profile.adapter.ShortVideoAdapter;
import com.niming.weipa.widget.SpaceViewItemLine;
import com.scwang.smartrefresh.layout.p317a.RefreshLayout;
import com.scwang.smartrefresh.layout.p318b.AbstractC6691b;
import com.scwang.smartrefresh.layout.p318b.OnRefreshListener;
import com.wechat.gogogo_0423.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: MyFocusOnShortFragment.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 $2\u00020\u0001:\u0001$B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0015\u001a\u00020\u0016H\u0002J\u0006\u0010\u0017\u001a\u00020\u0016J\b\u0010\u0018\u001a\u00020\u0019H\u0016J\b\u0010\u001a\u001a\u00020\u0016H\u0016J\b\u0010\u001b\u001a\u00020\u0016H\u0002J\b\u0010\u001c\u001a\u00020\u0016H\u0002J\u0012\u0010\u001d\u001a\u00020\u00162\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J\u0012\u0010 \u001a\u00020\u00162\b\u0010!\u001a\u0004\u0018\u00010\u001fH\u0016J\b\u0010\"\u001a\u00020\u0016H\u0002J\u0010\u0010#\u001a\u00020\u00162\u0006\u0010!\u001a\u00020\u001fH\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006%"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/MyFocusOnShortFragment;", "Lcom/niming/weipa/base/BaseFragment;", "()V", "adapterShort", "Lcom/niming/weipa/ui/profile/adapter/ShortVideoAdapter;", "getAdapterShort", "()Lcom/niming/weipa/ui/profile/adapter/ShortVideoAdapter;", "setAdapterShort", "(Lcom/niming/weipa/ui/profile/adapter/ShortVideoAdapter;)V", "focusOnHeaderView", "Lcom/niming/weipa/ui/focus_on/widget/FocusOnHeaderView;", "getFocusOnHeaderView", "()Lcom/niming/weipa/ui/focus_on/widget/FocusOnHeaderView;", "setFocusOnHeaderView", "(Lcom/niming/weipa/ui/focus_on/widget/FocusOnHeaderView;)V", "httpCallback", "Lcom/niming/weipa/net/AbsHttpCallback;", "getHttpCallback", "()Lcom/niming/weipa/net/AbsHttpCallback;", "setHttpCallback", "(Lcom/niming/weipa/net/AbsHttpCallback;)V", "addHeaderView", "", "getVideoInfo", "getViewRes", "", "init", "initRecyclerView", "initRefreshLayout", "initView", "view", "Landroid/view/View;", "onClick", "v", "relationAnchor", "viewListener", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.x  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class MyFocusOnShortFragment extends AbstractC5212a {

    /* renamed from: l */
    public static final C5775a f30537l = new C5775a(null);
    @NotNull

    /* renamed from: j */
    public ShortVideoAdapter f30538j;
    @NotNull

    /* renamed from: k */
    public FocusOnHeaderView f30539k;
    @NotNull

    /* renamed from: m */
    private AbsHttpCallback f30540m = new C5777c();

    /* renamed from: n */
    private HashMap f30541n;

    /* renamed from: a */
    public View m9297a(int i) {
        if (this.f30541n == null) {
            this.f30541n = new HashMap();
        }
        View view = (View) this.f30541n.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f30541n.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.framework.base.IFragment
    /* renamed from: i */
    public int mo6927i() {
        return R.layout.fragment_only_recycleview;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View view) {
    }

    @Override // com.niming.weipa.base.AbstractC5212a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        m9285v();
    }

    /* renamed from: v */
    public void m9285v() {
        HashMap hashMap = this.f30541n;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* compiled from: MyFocusOnShortFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/MyFocusOnShortFragment$Companion;", "", "()V", "newInstance", "Lcom/niming/weipa/ui/focus_on/MyFocusOnShortFragment;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.x$a */
    /* loaded from: classes2.dex */
    public static final class C5775a {
        private C5775a() {
        }

        public /* synthetic */ C5775a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final MyFocusOnShortFragment m9280a() {
            Bundle bundle = new Bundle();
            MyFocusOnShortFragment xVar = new MyFocusOnShortFragment();
            xVar.setArguments(bundle);
            return xVar;
        }
    }

    /* renamed from: a */
    public final void m9292a(@NotNull ShortVideoAdapter pVar) {
        Intrinsics.checkParameterIsNotNull(pVar, "<set-?>");
        this.f30538j = pVar;
    }

    @NotNull
    /* renamed from: r */
    public final ShortVideoAdapter m9289r() {
        ShortVideoAdapter pVar = this.f30538j;
        if (pVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapterShort");
        }
        return pVar;
    }

    /* renamed from: a */
    public final void m9295a(@NotNull FocusOnHeaderView focusOnHeaderView) {
        Intrinsics.checkParameterIsNotNull(focusOnHeaderView, "<set-?>");
        this.f30539k = focusOnHeaderView;
    }

    @NotNull
    /* renamed from: s */
    public final FocusOnHeaderView m9288s() {
        FocusOnHeaderView focusOnHeaderView = this.f30539k;
        if (focusOnHeaderView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("focusOnHeaderView");
        }
        return focusOnHeaderView;
    }

    @Override // com.niming.weipa.base.AbstractC5212a, com.niming.framework.base.IFragment
    /* renamed from: h */
    public void mo7810h() {
        super.mo7810h();
    }

    @Override // com.niming.weipa.base.AbstractC5212a, com.niming.framework.base.IFragment
    /* renamed from: a */
    public void mo6934a(@Nullable View view) {
        super.mo6934a(view);
        setStatusLoading((XRefreshLayout) m9297a(C5205R.C5207id.refresh_layout));
        m9282y();
        m9284w();
        m9287t();
    }

    /* renamed from: w */
    private final void m9284w() {
        this.f30538j = new ShortVideoAdapter(this.f28719c);
        RecyclerView recycler_view = (RecyclerView) m9297a(C5205R.C5207id.recycler_view);
        Intrinsics.checkExpressionValueIsNotNull(recycler_view, "recycler_view");
        ShortVideoAdapter pVar = this.f30538j;
        if (pVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapterShort");
        }
        recycler_view.setAdapter(pVar);
        SpaceViewItemLine fVar = new SpaceViewItemLine(ConvertUtils.m29091a(9.0f));
        fVar.m6066a(true);
        fVar.m6065b(true);
        ((RecyclerView) m9297a(C5205R.C5207id.recycler_view)).setBackgroundColor(getResources().getColor(R.color.main_color));
        ((RecyclerView) m9297a(C5205R.C5207id.recycler_view)).addItemDecoration(fVar);
        ((RecyclerView) m9297a(C5205R.C5207id.recycler_view)).setLayoutManager(new GridLayoutManager(this.f28719c, 2));
        RecyclerView recyclerView = (RecyclerView) m9297a(C5205R.C5207id.recycler_view);
        ShortVideoAdapter pVar2 = this.f30538j;
        if (pVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapterShort");
        }
        recyclerView.setAdapter(pVar2);
        ShortVideoAdapter pVar3 = this.f30538j;
        if (pVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapterShort");
        }
        pVar3.setOnItemClickListener(new C5778d());
        m9283x();
        FocusOnHeaderView focusOnHeaderView = this.f30539k;
        if (focusOnHeaderView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("focusOnHeaderView");
        }
        m9291b(focusOnHeaderView);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MyFocusOnShortFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0006"}, m3940d2 = {"<anonymous>", "", "position", "", Progress.TAG, "id", "onItemClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.x$d */
    /* loaded from: classes2.dex */
    public static final class C5778d implements BaseAdapter.AbstractC5107a {
        C5778d() {
        }

        @Override // com.niming.baseadapter.BaseAdapter.AbstractC5107a
        /* renamed from: a */
        public final void mo6818a(int i, int i2, int i3) {
            VideoListActivity.m9161a(MyFocusOnShortFragment.this.getContext(), (ArrayList) MyFocusOnShortFragment.this.m9289r().getData(), i, MyFocusOnShortFragment.this.f29122h + 1);
        }
    }

    /* compiled from: MyFocusOnShortFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, m3940d2 = {"com/niming/weipa/ui/focus_on/MyFocusOnShortFragment$viewListener$1", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "onGlobalLayout", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.x$h */
    /* loaded from: classes2.dex */
    public static final class ViewTreeObserver$OnGlobalLayoutListenerC5782h implements ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: b */
        final /* synthetic */ View f30549b;

        ViewTreeObserver$OnGlobalLayoutListenerC5782h(View view) {
            this.f30549b = view;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (Build.VERSION.SDK_INT >= 16) {
                this.f30549b.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            } else {
                this.f30549b.getViewTreeObserver().removeGlobalOnLayoutListener(this);
            }
            MyFocusOnShortFragment.this.m9281z();
        }
    }

    /* renamed from: b */
    private final void m9291b(View view) {
        view.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver$OnGlobalLayoutListenerC5782h(view));
    }

    /* compiled from: MyFocusOnShortFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, m3940d2 = {"com/niming/weipa/ui/focus_on/MyFocusOnShortFragment$addHeaderView$1", "Lcom/niming/weipa/ui/focus_on/widget/FocusOnHeaderView$OnClickItemListener;", "onClickItem", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.x$b */
    /* loaded from: classes2.dex */
    public static final class C5776b implements FocusOnHeaderView.AbstractC5680a {
        C5776b() {
        }

        @Override // com.niming.weipa.p298ui.focus_on.widget.FocusOnHeaderView.AbstractC5680a
        /* renamed from: a */
        public void mo9279a() {
            MyFocusOnShortFragment.this.f29122h = 1;
            MyFocusOnShortFragment.this.m9287t();
        }
    }

    /* renamed from: x */
    private final void m9283x() {
        Activity activity = this.f28719c;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        this.f30539k = new FocusOnHeaderView(activity);
        FocusOnHeaderView focusOnHeaderView = this.f30539k;
        if (focusOnHeaderView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("focusOnHeaderView");
        }
        focusOnHeaderView.setOnClickItemListener(new C5776b());
        ShortVideoAdapter pVar = this.f30538j;
        if (pVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapterShort");
        }
        FocusOnHeaderView focusOnHeaderView2 = this.f30539k;
        if (focusOnHeaderView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("focusOnHeaderView");
        }
        pVar.addHeaderView(focusOnHeaderView2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MyFocusOnShortFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", C1721d.f11583g}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.x$e */
    /* loaded from: classes2.dex */
    public static final class C5779e implements OnRefreshListener {
        C5779e() {
        }

        @Override // com.scwang.smartrefresh.layout.p318b.OnRefreshListener
        /* renamed from: a_ */
        public final void mo5809a_(@NotNull RefreshLayout it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            MyFocusOnShortFragment.this.f29122h = 1;
            MyFocusOnShortFragment.this.m9287t();
        }
    }

    /* renamed from: y */
    private final void m9282y() {
        ((XRefreshLayout) m9297a(C5205R.C5207id.refresh_layout)).mo5849b(new C5779e());
        ((XRefreshLayout) m9297a(C5205R.C5207id.refresh_layout)).mo5851b(new C5780f());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MyFocusOnShortFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", "onLoadMore"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.x$f */
    /* loaded from: classes2.dex */
    public static final class C5780f implements AbstractC6691b {
        C5780f() {
        }

        @Override // com.scwang.smartrefresh.layout.p318b.AbstractC6691b
        /* renamed from: a */
        public final void mo5810a(@NotNull RefreshLayout it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            MyFocusOnShortFragment.this.f29122h++;
            MyFocusOnShortFragment.this.m9287t();
        }
    }

    /* compiled from: MyFocusOnShortFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/focus_on/MyFocusOnShortFragment$relationAnchor$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.x$g */
    /* loaded from: classes2.dex */
    public static final class C5781g extends AbsHttpCallback {
        C5781g() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List b = JSONUtil.m12168b(result.getData(), RelationListBean.class);
                if (b == null) {
                    return;
                }
                if (b != null) {
                    MyFocusOnShortFragment.this.m9288s().setData((ArrayList) b);
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.ArrayList<com.niming.weipa.model.RelationListBean> /* = java.util.ArrayList<com.niming.weipa.model.RelationListBean> */");
            }
            ToastUtils.m30052a(result.getMessage(), new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: z */
    public final void m9281z() {
        HttpHelper2.m11293a().m11150w(new C5781g());
    }

    /* renamed from: t */
    public final void m9287t() {
        HttpHelper2.m11293a().m11169q(this.f29122h, this.f30540m);
    }

    /* compiled from: MyFocusOnShortFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0014¨\u0006\u0007"}, m3940d2 = {"com/niming/weipa/ui/focus_on/MyFocusOnShortFragment$httpCallback$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onFinish", "", "onSuccess", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.x$c */
    /* loaded from: classes2.dex */
    public static final class C5777c extends AbsHttpCallback {
        C5777c() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            List b;
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk() && (b = JSONUtil.m12168b(result.getData(), VideoInfo2.class)) != null) {
                if (MyFocusOnShortFragment.this.f29122h == 1) {
                    MyFocusOnShortFragment.this.m9289r().replaceAll(b);
                    return;
                }
                MyFocusOnShortFragment.this.m9289r().addAll(b);
                if (ObjectUtils.m30709a((Collection) b)) {
                    MyFocusOnShortFragment xVar = MyFocusOnShortFragment.this;
                    xVar.f29122h--;
                }
            }
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback, com.lzy.okgo.p280b.AbsCallback, com.lzy.okgo.p280b.Callback
        public void onFinish() {
            super.onFinish();
            MyFocusOnShortFragment.this.setStatusComplete();
            XRefreshLayout xRefreshLayout = (XRefreshLayout) MyFocusOnShortFragment.this.m9297a(C5205R.C5207id.refresh_layout);
            if (xRefreshLayout != null) {
                xRefreshLayout.mo5826q();
            }
            XRefreshLayout xRefreshLayout2 = (XRefreshLayout) MyFocusOnShortFragment.this.m9297a(C5205R.C5207id.refresh_layout);
            if (xRefreshLayout2 != null) {
                xRefreshLayout2.mo5828p();
            }
        }
    }

    /* renamed from: a */
    public final void m9296a(@NotNull AbsHttpCallback aVar) {
        Intrinsics.checkParameterIsNotNull(aVar, "<set-?>");
        this.f30540m = aVar;
    }

    @NotNull
    /* renamed from: u */
    public final AbsHttpCallback m9286u() {
        return this.f30540m;
    }
}

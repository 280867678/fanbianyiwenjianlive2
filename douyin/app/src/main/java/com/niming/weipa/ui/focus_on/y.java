package com.niming.weipa.ui.focus_on;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.t;
import com.niming.baseadapter.a;
import com.niming.framework.net.Result;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.R;
import com.niming.weipa.model.RelationListBean;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.ui.focus_on.activity.AnchorActivity;
import com.niming.weipa.ui.focus_on.activity.VideoDetailActivity;
import com.niming.weipa.ui.focus_on.adapter.l;
import com.niming.weipa.ui.profile.profile_home.PersonalHomePageActivity;
import com.niming.weipa.ui.profile.widget.CheckVideoTypeMenu;
import com.niming.weipa.ui.profile.widget.VideoRecyclerView;
import com.scwang.smartrefresh.layout.b.j;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: MyFocusOngFragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u0000 *2\u00020\u0001:\u0001*B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0002J\u0006\u0010\u0018\u001a\u00020\u0015J\b\u0010\u0019\u001a\u00020\u001aH\u0016J\b\u0010\u001b\u001a\u00020\u0015H\u0016J\b\u0010\u001c\u001a\u00020\u0015H\u0002J\b\u0010\u001d\u001a\u00020\u0015H\u0002J\b\u0010\u001e\u001a\u00020\u0015H\u0002J\b\u0010\u001f\u001a\u00020\u0015H\u0002J\u0012\u0010 \u001a\u00020\u00152\b\u0010!\u001a\u0004\u0018\u00010\"H\u0016J\u0012\u0010#\u001a\u00020\u00152\b\u0010$\u001a\u0004\u0018\u00010\"H\u0016J\u0018\u0010%\u001a\u00020\u00152\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020'H\u0016J\b\u0010)\u001a\u00020\u0015H\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006+"}, d2 = {"Lcom/niming/weipa/ui/focus_on/MyFocusOngFragment;", "Lcom/niming/weipa/base/BaseFragment;", "()V", "focusPlayerAdapter", "Lcom/niming/weipa/ui/focus_on/adapter/FocusPlayerAdapter;", "getFocusPlayerAdapter", "()Lcom/niming/weipa/ui/focus_on/adapter/FocusPlayerAdapter;", "setFocusPlayerAdapter", "(Lcom/niming/weipa/ui/focus_on/adapter/FocusPlayerAdapter;)V", "httpCallback", "Lcom/niming/weipa/net/AbsHttpCallback;", "getHttpCallback", "()Lcom/niming/weipa/net/AbsHttpCallback;", "setHttpCallback", "(Lcom/niming/weipa/net/AbsHttpCallback;)V", "is_long", "", "()Ljava/lang/String;", "set_long", "(Ljava/lang/String;)V", "getUserFollow", "", "relationListBean", "Lcom/niming/weipa/model/RelationListBean;", "getVideoInfo", "getViewRes", "", "init", "initMean", "initRecyclerView", "initRefreshLayout", "initTopAnchorRecyclerView", "initView", "view", "Landroid/view/View;", "onClick", "v", "onVisibleToUserChanged", "isVisibleToUser", "", "invokeInResumeOrPause", "relationAnchor", "Companion", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class y extends com.niming.weipa.base.a {
    public static final a F0 = new a(null);
    @Nullable
    private l B0;
    @NotNull
    private String C0 = "";
    @NotNull
    private com.niming.weipa.e.a D0 = new c();
    private HashMap E0;

    /* compiled from: MyFocusOngFragment.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private a() {
        }

        @NotNull
        public final y a() {
            Bundle bundle = new Bundle();
            y yVar = new y();
            yVar.setArguments(bundle);
            return yVar;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* compiled from: MyFocusOngFragment.kt */
    /* loaded from: classes2.dex */
    public static final class b extends com.niming.weipa.e.a {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ RelationListBean f8762b;

        b(RelationListBean relationListBean) {
            this.f8762b = relationListBean;
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            List<RelationListBean> data;
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                l u = y.this.u();
                if (!(u == null || (data = u.getData()) == null)) {
                    data.remove(this.f8762b);
                }
                l u2 = y.this.u();
                if (u2 != null) {
                    u2.notifyDataSetHasChanged();
                }
                ToastUtils.c("添加关注成功", new Object[0]);
                y.this.w();
            }
        }
    }

    /* compiled from: MyFocusOngFragment.kt */
    /* loaded from: classes2.dex */
    public static final class c extends com.niming.weipa.e.a {
        c() {
        }

        @Override // com.niming.weipa.e.a, c.f.a.e.a, c.f.a.e.c
        public void onFinish() {
            super.onFinish();
            y.this.setStatusComplete();
            XRefreshLayout xRefreshLayout = (XRefreshLayout) y.this.a(R.id.refreshLayout);
            if (xRefreshLayout != null) {
                xRefreshLayout.g();
            }
            XRefreshLayout xRefreshLayout2 = (XRefreshLayout) y.this.a(R.id.refreshLayout);
            if (xRefreshLayout2 != null) {
                xRefreshLayout2.b();
            }
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List videoInfos = com.niming.framework.b.g.a(result.getData(), VideoInfo2.class);
                if (((com.niming.weipa.base.a) y.this).w0 == 1) {
                    if (videoInfos.size() == 0) {
                        VideoRecyclerView videoRecyclerView = (VideoRecyclerView) y.this.a(R.id.videoRecyclerView);
                        if (videoRecyclerView != null) {
                            videoRecyclerView.b();
                            return;
                        }
                        return;
                    }
                    VideoRecyclerView videoRecyclerView2 = (VideoRecyclerView) y.this.a(R.id.videoRecyclerView);
                    if (videoRecyclerView2 != null) {
                        Intrinsics.checkExpressionValueIsNotNull(videoInfos, "videoInfos");
                        VideoRecyclerView.b(videoRecyclerView2, videoInfos, false, 2, null);
                    }
                } else if (videoInfos.size() == 0) {
                    y yVar = y.this;
                    ((com.niming.weipa.base.a) yVar).w0--;
                } else {
                    VideoRecyclerView videoRecyclerView3 = (VideoRecyclerView) y.this.a(R.id.videoRecyclerView);
                    if (videoRecyclerView3 != null) {
                        Intrinsics.checkExpressionValueIsNotNull(videoInfos, "videoInfos");
                        VideoRecyclerView.a(videoRecyclerView3, videoInfos, false, 2, null);
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MyFocusOngFragment.kt */
    /* loaded from: classes2.dex */
    public static final class d extends Lambda implements Function1<String, Unit> {
        final /* synthetic */ Ref.ObjectRef $menuData;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Ref.ObjectRef objectRef) {
            super(1);
            this.$menuData = objectRef;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            invoke2(str);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke  reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull String it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            ((com.niming.weipa.base.a) y.this).w0 = 1;
            if (Intrinsics.areEqual(it, (String) ((ArrayList) this.$menuData.element).get(0))) {
                y.this.b("");
                y.this.w();
            } else if (Intrinsics.areEqual(it, (String) ((ArrayList) this.$menuData.element).get(1))) {
                y.this.b("1");
                y.this.w();
            } else if (Intrinsics.areEqual(it, (String) ((ArrayList) this.$menuData.element).get(2))) {
                y.this.b("0");
                y.this.w();
            }
        }
    }

    /* compiled from: MyFocusOngFragment.kt */
    /* loaded from: classes2.dex */
    public static final class e implements VideoRecyclerView.a {
        e() {
        }

        @Override // com.niming.weipa.ui.profile.widget.VideoRecyclerView.a
        public void a(int i, @NotNull List<? extends VideoInfo2> datas) {
            Intrinsics.checkParameterIsNotNull(datas, "datas");
            VideoInfo2 videoInfo2 = (VideoInfo2) datas.get(i);
            if (videoInfo2.getIs_long() == 1) {
                VideoDetailActivity.a aVar = VideoDetailActivity.C0;
                Activity activity = ((com.niming.framework.base.a) y.this).q0;
                Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                VideoDetailActivity.a.a(aVar, activity, videoInfo2, 0, 4, null);
                return;
            }
            com.niming.weipa.utils.b bVar = com.niming.weipa.utils.b.f9284a;
            Activity activity2 = ((com.niming.framework.base.a) y.this).q0;
            Intrinsics.checkExpressionValueIsNotNull(activity2, "activity");
            com.niming.weipa.utils.b.a(bVar, (Context) activity2, (ArrayList) datas, i, false, 8, (Object) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MyFocusOngFragment.kt */
    /* loaded from: classes2.dex */
    public static final class f implements com.scwang.smartrefresh.layout.c.d {
        f() {
        }

        @Override // com.scwang.smartrefresh.layout.c.d
        public final void a(@NotNull j it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            ((com.niming.weipa.base.a) y.this).w0 = 1;
            y.this.w();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MyFocusOngFragment.kt */
    /* loaded from: classes2.dex */
    public static final class g implements com.scwang.smartrefresh.layout.c.b {
        g() {
        }

        @Override // com.scwang.smartrefresh.layout.c.b
        public final void b(@NotNull j it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            ((com.niming.weipa.base.a) y.this).w0++;
            y.this.w();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MyFocusOngFragment.kt */
    /* loaded from: classes2.dex */
    public static final class h implements a.b {
        h() {
        }

        @Override // com.niming.baseadapter.a.b
        public final void a(int i, int i2, int i3) {
            List<RelationListBean> data;
            RelationListBean relationListBean;
            List<RelationListBean> data2;
            RelationListBean relationListBean2;
            List<RelationListBean> data3;
            RelationListBean relationListBean3;
            List<RelationListBean> data4;
            List<RelationListBean> data5;
            RelationListBean relationListBean4;
            com.niming.framework.b.b b2 = com.niming.framework.b.b.b();
            Intrinsics.checkExpressionValueIsNotNull(b2, "ClickUtils.getInstance()");
            if (!b2.a()) {
                l u = y.this.u();
                String str = null;
                r0 = null;
                RelationListBean relationListBean5 = null;
                str = null;
                str = null;
                Boolean valueOf = (u == null || (data5 = u.getData()) == null || (relationListBean4 = data5.get(i)) == null) ? null : Boolean.valueOf(relationListBean4.isMore());
                if (valueOf == null) {
                    Intrinsics.throwNpe();
                }
                if (valueOf.booleanValue()) {
                    AnchorActivity.a aVar = AnchorActivity.p0;
                    Activity activity = ((com.niming.framework.base.a) y.this).q0;
                    Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                    aVar.a(activity);
                } else if (i3 == com.wechat.zeroone_twenty_five_0125.R.id.ivAvatar) {
                    VideoInfo2 videoInfo2 = new VideoInfo2();
                    VideoInfo2.UserBean userBean = new VideoInfo2.UserBean();
                    l u2 = y.this.u();
                    userBean.setAvatar((u2 == null || (data3 = u2.getData()) == null || (relationListBean3 = data3.get(i)) == null) ? null : relationListBean3.getAvatar());
                    l u3 = y.this.u();
                    userBean.setCode((u3 == null || (data2 = u3.getData()) == null || (relationListBean2 = data2.get(i)) == null) ? null : relationListBean2.getCode());
                    l u4 = y.this.u();
                    if (!(u4 == null || (data = u4.getData()) == null || (relationListBean = data.get(i)) == null)) {
                        str = relationListBean.getNick();
                    }
                    userBean.setNick(str);
                    videoInfo2.setUser(userBean);
                    PersonalHomePageActivity.a aVar2 = PersonalHomePageActivity.s0;
                    Activity activity2 = ((com.niming.framework.base.a) y.this).q0;
                    Intrinsics.checkExpressionValueIsNotNull(activity2, "activity");
                    aVar2.a(activity2, videoInfo2);
                } else if (i3 == com.wechat.zeroone_twenty_five_0125.R.id.ivBlueAdd) {
                    y yVar = y.this;
                    l u5 = yVar.u();
                    if (!(u5 == null || (data4 = u5.getData()) == null)) {
                        relationListBean5 = data4.get(i);
                    }
                    yVar.a(relationListBean5);
                }
            }
        }
    }

    /* compiled from: MyFocusOngFragment.kt */
    /* loaded from: classes2.dex */
    public static final class i extends com.niming.weipa.e.a {
        i() {
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List a2 = com.niming.framework.b.g.a(result.getData(), RelationListBean.class);
                if (a2 != null) {
                    RelationListBean relationListBean = new RelationListBean();
                    relationListBean.setMore(true);
                    relationListBean.setNick("更多");
                    a2.add(0, relationListBean);
                    l u = y.this.u();
                    if (u != null) {
                        u.replaceAll(a2);
                        return;
                    }
                    return;
                }
                return;
            }
            ToastUtils.c(result.getMessage(), new Object[0]);
        }
    }

    private final void A() {
        ((XRefreshLayout) a(R.id.refreshLayout)).a((com.scwang.smartrefresh.layout.c.d) new f());
        ((XRefreshLayout) a(R.id.refreshLayout)).a((com.scwang.smartrefresh.layout.c.b) new g());
    }

    private final void B() {
        com.niming.weipa.widget.f fVar = new com.niming.weipa.widget.f(t.a(17.0f));
        fVar.b(true);
        fVar.d(true);
        Activity activity = this.q0;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        this.B0 = new l(activity);
        RecyclerView rvFocusOn = (RecyclerView) a(R.id.rvFocusOn);
        Intrinsics.checkExpressionValueIsNotNull(rvFocusOn, "rvFocusOn");
        rvFocusOn.setAdapter(this.B0);
        RecyclerView rvFocusOn2 = (RecyclerView) a(R.id.rvFocusOn);
        Intrinsics.checkExpressionValueIsNotNull(rvFocusOn2, "rvFocusOn");
        rvFocusOn2.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        ((RecyclerView) a(R.id.rvFocusOn)).addItemDecoration(fVar);
        l lVar = this.B0;
        if (lVar != null) {
            lVar.setOnItemClickListener(new h());
        }
    }

    private final void C() {
        com.niming.weipa.e.c.b().l(new i());
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [T, java.util.ArrayList] */
    private final void y() {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = com.niming.weipa.utils.j.a("全部", "只看长视频", "只看短视频");
        ((CheckVideoTypeMenu) a(R.id.checkVideoTypeMenu)).a("", (ArrayList) objectRef.element, new d(objectRef));
    }

    private final void z() {
        ((VideoRecyclerView) a(R.id.videoRecyclerView)).setOnItemClickListener1(new e());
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

    @Override // com.niming.framework.base.f
    public int getViewRes() {
        return com.wechat.zeroone_twenty_five_0125.R.layout.fragment_my_focus;
    }

    @Override // com.niming.weipa.base.a, com.niming.framework.base.f
    public void init() {
        super.init();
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

    @Nullable
    public final l u() {
        return this.B0;
    }

    @NotNull
    public final com.niming.weipa.e.a v() {
        return this.D0;
    }

    public final void w() {
        com.niming.weipa.e.c.b().e(this.C0, this.w0, this.D0);
    }

    @NotNull
    public final String x() {
        return this.C0;
    }

    public final void b(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.C0 = str;
    }

    public final void a(@Nullable l lVar) {
        this.B0 = lVar;
    }

    @Override // com.niming.weipa.base.a, com.niming.framework.base.f
    public void a(@Nullable View view) {
        super.a(view);
        A();
        z();
        B();
        y();
        C();
        setStatusLoading((XRefreshLayout) a(R.id.refreshLayout));
        w();
    }

    @Override // com.niming.framework.base.a, com.niming.framework.base.d.b
    public void a(boolean z, boolean z2) {
        super.a(z, z2);
        if (!z) {
            c.f.a.b k = c.f.a.b.k();
            Intrinsics.checkExpressionValueIsNotNull(k, "OkGo.getInstance()");
            c.f.a.b.a(k.i(), "relationAnchor");
            c.f.a.b k2 = c.f.a.b.k();
            Intrinsics.checkExpressionValueIsNotNull(k2, "OkGo.getInstance()");
            c.f.a.b.a(k2.i(), "videoAttention");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(RelationListBean relationListBean) {
        com.niming.weipa.e.c.b().k(relationListBean != null ? relationListBean.getCode() : null, new b(relationListBean));
    }

    public final void a(@NotNull com.niming.weipa.e.a aVar) {
        Intrinsics.checkParameterIsNotNull(aVar, "<set-?>");
        this.D0 = aVar;
    }
}

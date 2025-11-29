package com.niming.weipa.ui.profile;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.k0;
import com.blankj.utilcode.util.t;
import com.niming.baseadapter.a;
import com.niming.framework.net.Result;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.R;
import com.niming.weipa.model.LabelTagInfoModel;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.ui.discovered.DiscoveredDetailActivity2;
import com.niming.weipa.ui.discovered.model.DiscoverRecommendModel;
import com.niming.weipa.ui.focus_on.activity.VideoDetailActivity;
import com.niming.weipa.ui.profile.ProfileLikeLabelMoreActivity;
import com.niming.weipa.ui.profile.adapter.l;
import com.niming.weipa.ui.profile.widget.CheckVideoTypeMenu;
import com.niming.weipa.ui.profile.widget.VideoRecyclerView;
import java.util.ArrayList;
import java.util.Collection;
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

/* compiled from: ProfileLikeOrUnLockFragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0010\u001a\u00020\u0011H\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0011H\u0002J\b\u0010\u0015\u001a\u00020\u0011H\u0002J\b\u0010\u0016\u001a\u00020\u0011H\u0002J\u0012\u0010\u0017\u001a\u00020\u00112\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\u0012\u0010\u001a\u001a\u00020\u00112\b\u0010\u001b\u001a\u0004\u0018\u00010\u0019H\u0016J\b\u0010\u001c\u001a\u00020\u0011H\u0002J\b\u0010\u001d\u001a\u00020\u0011H\u0002J\b\u0010\u001e\u001a\u00020\u0011H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006 "}, d2 = {"Lcom/niming/weipa/ui/profile/ProfileLikeOrUnLockFragment;", "Lcom/niming/weipa/base/BaseFragment;", "()V", "isLike", "", "is_long", "", "()Ljava/lang/String;", "set_long", "(Ljava/lang/String;)V", "labelAdapter", "Lcom/niming/weipa/ui/profile/adapter/ProfileLikeLabelAdapter;", "getLabelAdapter", "()Lcom/niming/weipa/ui/profile/adapter/ProfileLikeLabelAdapter;", "setLabelAdapter", "(Lcom/niming/weipa/ui/profile/adapter/ProfileLikeLabelAdapter;)V", "getVideoInfo", "", "getViewRes", "", "initLabelRecyclerView", "initMean", "initRefreshLayout", "initView", "view", "Landroid/view/View;", "onClick", "v", "videoBuyShortList", "videoLikeTypeList", "videoLikeVideoList", "Companion", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class j extends com.niming.weipa.base.a {
    public static final a F0 = new a(null);
    private boolean B0 = true;
    @NotNull
    private String C0 = "";
    @NotNull
    public l D0;
    private HashMap E0;

    /* compiled from: ProfileLikeOrUnLockFragment.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private a() {
        }

        @NotNull
        public final j a(boolean z) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("isLike", z);
            j jVar = new j();
            jVar.setArguments(bundle);
            return jVar;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ProfileLikeOrUnLockFragment.kt */
    /* loaded from: classes2.dex */
    public static final class b implements a.b {
        b() {
        }

        @Override // com.niming.baseadapter.a.b
        public final void a(int i, int i2, int i3) {
            com.niming.framework.b.b b2 = com.niming.framework.b.b.b();
            Intrinsics.checkExpressionValueIsNotNull(b2, "ClickUtils.getInstance()");
            if (!b2.a()) {
                DiscoverRecommendModel.DataBean dataBean = new DiscoverRecommendModel.DataBean();
                LabelTagInfoModel labelTagInfoModel = j.this.u().getData().get(i);
                Intrinsics.checkExpressionValueIsNotNull(labelTagInfoModel, "labelAdapter.data[position]");
                dataBean.setKeys_title(labelTagInfoModel.getTitle());
                LabelTagInfoModel labelTagInfoModel2 = j.this.u().getData().get(i);
                Intrinsics.checkExpressionValueIsNotNull(labelTagInfoModel2, "labelAdapter.data[position]");
                dataBean.setKey_id(labelTagInfoModel2.getId());
                DiscoveredDetailActivity2.a aVar = DiscoveredDetailActivity2.u0;
                Activity activity = ((com.niming.framework.base.a) j.this).q0;
                Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                aVar.a(activity, dataBean);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ProfileLikeOrUnLockFragment.kt */
    /* loaded from: classes2.dex */
    public static final class c extends Lambda implements Function1<String, Unit> {
        final /* synthetic */ Ref.ObjectRef $menuData;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Ref.ObjectRef objectRef) {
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
            ((com.niming.weipa.base.a) j.this).w0 = 1;
            if (Intrinsics.areEqual(it, (String) ((ArrayList) this.$menuData.element).get(0))) {
                j.this.b("");
                j.this.w();
            } else if (Intrinsics.areEqual(it, (String) ((ArrayList) this.$menuData.element).get(1))) {
                j.this.b("1");
                j.this.w();
            } else if (Intrinsics.areEqual(it, (String) ((ArrayList) this.$menuData.element).get(2))) {
                j.this.b("0");
                j.this.w();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ProfileLikeOrUnLockFragment.kt */
    /* loaded from: classes2.dex */
    public static final class d implements com.scwang.smartrefresh.layout.c.b {
        d() {
        }

        @Override // com.scwang.smartrefresh.layout.c.b
        public final void b(@NotNull com.scwang.smartrefresh.layout.b.j it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            ((com.niming.weipa.base.a) j.this).w0++;
            j.this.w();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ProfileLikeOrUnLockFragment.kt */
    /* loaded from: classes2.dex */
    public static final class e implements com.scwang.smartrefresh.layout.c.d {
        e() {
        }

        @Override // com.scwang.smartrefresh.layout.c.d
        public final void a(@NotNull com.scwang.smartrefresh.layout.b.j it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            ((com.niming.weipa.base.a) j.this).w0 = 1;
            j.this.w();
        }
    }

    /* compiled from: ProfileLikeOrUnLockFragment.kt */
    /* loaded from: classes2.dex */
    public static final class f implements VideoRecyclerView.a {
        f() {
        }

        @Override // com.niming.weipa.ui.profile.widget.VideoRecyclerView.a
        public void a(int i, @NotNull List<? extends VideoInfo2> datas) {
            Intrinsics.checkParameterIsNotNull(datas, "datas");
            VideoInfo2 videoInfo2 = (VideoInfo2) datas.get(i);
            if (videoInfo2.getIs_long() == 1) {
                VideoDetailActivity.a aVar = VideoDetailActivity.C0;
                Activity activity = ((com.niming.framework.base.a) j.this).q0;
                Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                VideoDetailActivity.a.a(aVar, activity, videoInfo2, 0, 4, null);
                return;
            }
            com.niming.weipa.utils.b bVar = com.niming.weipa.utils.b.f9284a;
            Activity activity2 = ((com.niming.framework.base.a) j.this).q0;
            Intrinsics.checkExpressionValueIsNotNull(activity2, "activity");
            com.niming.weipa.utils.b.a(bVar, (Context) activity2, (ArrayList) datas, i, false, 8, (Object) null);
        }
    }

    /* compiled from: ProfileLikeOrUnLockFragment.kt */
    /* loaded from: classes2.dex */
    public static final class g extends com.niming.weipa.e.a {
        g() {
        }

        @Override // com.niming.weipa.e.a, c.f.a.e.a, c.f.a.e.c
        public void onFinish() {
            super.onFinish();
            ((XRefreshLayout) j.this.a(R.id.refreshLayout)).g();
            ((XRefreshLayout) j.this.a(R.id.refreshLayout)).b();
            j.this.setStatusComplete();
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            List a2;
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk() && (a2 = com.niming.framework.b.g.a(result.getData(), VideoInfo2.class)) != null) {
                if (((com.niming.weipa.base.a) j.this).w0 != 1) {
                    VideoRecyclerView.a((VideoRecyclerView) j.this.a(R.id.videoRecyclerView), a2, false, 2, null);
                    if (k0.a((Collection) a2)) {
                        j jVar = j.this;
                        ((com.niming.weipa.base.a) jVar).w0--;
                    }
                } else if (a2.size() == 0) {
                    ((VideoRecyclerView) j.this.a(R.id.videoRecyclerView)).b();
                } else {
                    VideoRecyclerView.b((VideoRecyclerView) j.this.a(R.id.videoRecyclerView), a2, false, 2, null);
                }
            }
        }
    }

    /* compiled from: ProfileLikeOrUnLockFragment.kt */
    /* loaded from: classes2.dex */
    public static final class h extends com.niming.weipa.e.a {
        h() {
        }

        @Override // com.niming.weipa.e.a, c.f.a.e.a, c.f.a.e.c
        public void onFinish() {
            super.onFinish();
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List a2 = com.niming.framework.b.g.a(result.getDataStr("data"), LabelTagInfoModel.class);
                if (a2.size() == 0) {
                    ConstraintLayout clLabelContainer = (ConstraintLayout) j.this.a(R.id.clLabelContainer);
                    Intrinsics.checkExpressionValueIsNotNull(clLabelContainer, "clLabelContainer");
                    clLabelContainer.setVisibility(8);
                    return;
                }
                ConstraintLayout clLabelContainer2 = (ConstraintLayout) j.this.a(R.id.clLabelContainer);
                Intrinsics.checkExpressionValueIsNotNull(clLabelContainer2, "clLabelContainer");
                clLabelContainer2.setVisibility(0);
                j.this.u().replaceAll(a2);
                return;
            }
            ToastUtils.c(result.getMessage(), new Object[0]);
        }
    }

    /* compiled from: ProfileLikeOrUnLockFragment.kt */
    /* loaded from: classes2.dex */
    public static final class i extends com.niming.weipa.e.a {
        i() {
        }

        @Override // com.niming.weipa.e.a, c.f.a.e.a, c.f.a.e.c
        public void onFinish() {
            super.onFinish();
            j.this.setStatusComplete();
            ((XRefreshLayout) j.this.a(R.id.refreshLayout)).g();
            ((XRefreshLayout) j.this.a(R.id.refreshLayout)).b();
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List a2 = com.niming.framework.b.g.a(result.getData(), VideoInfo2.class);
                if (a2 == null) {
                    return;
                }
                if (((com.niming.weipa.base.a) j.this).w0 == 1) {
                    if (a2.size() == 0) {
                        ((VideoRecyclerView) j.this.a(R.id.videoRecyclerView)).b();
                    } else {
                        VideoRecyclerView.b((VideoRecyclerView) j.this.a(R.id.videoRecyclerView), a2, false, 2, null);
                    }
                } else if (k0.a((Collection) a2)) {
                    j jVar = j.this;
                    ((com.niming.weipa.base.a) jVar).w0--;
                } else {
                    VideoRecyclerView.a((VideoRecyclerView) j.this.a(R.id.videoRecyclerView), a2, false, 2, null);
                }
            } else {
                ToastUtils.c(result.getMessage(), new Object[0]);
            }
        }
    }

    private final void A() {
        com.niming.weipa.e.c.b().f(this.C0, this.w0, new g());
    }

    private final void B() {
        com.niming.weipa.e.c.b().K(1, new h());
    }

    private final void C() {
        com.niming.weipa.e.c.b().h(this.C0, this.w0, new i());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void w() {
        if (this.B0) {
            C();
        } else {
            A();
        }
    }

    private final void x() {
        Activity activity = this.q0;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        this.D0 = new l(activity);
        RecyclerView labelRecyclerView = (RecyclerView) a(R.id.labelRecyclerView);
        Intrinsics.checkExpressionValueIsNotNull(labelRecyclerView, "labelRecyclerView");
        l lVar = this.D0;
        if (lVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("labelAdapter");
        }
        labelRecyclerView.setAdapter(lVar);
        RecyclerView labelRecyclerView2 = (RecyclerView) a(R.id.labelRecyclerView);
        Intrinsics.checkExpressionValueIsNotNull(labelRecyclerView2, "labelRecyclerView");
        labelRecyclerView2.setLayoutManager(new LinearLayoutManager(this.q0, 0, false));
        com.niming.weipa.widget.f fVar = new com.niming.weipa.widget.f(t.a(10.0f));
        fVar.b(false);
        fVar.d(false);
        ((RecyclerView) a(R.id.labelRecyclerView)).addItemDecoration(fVar);
        l lVar2 = this.D0;
        if (lVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("labelAdapter");
        }
        lVar2.setOnItemClickListener(new b());
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [T, java.util.ArrayList] */
    private final void y() {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = com.niming.weipa.utils.j.a("全部", "只看长视频", "只看短视频");
        ((CheckVideoTypeMenu) a(R.id.checkVideoTypeMenu)).a("", (ArrayList) objectRef.element, new c(objectRef));
    }

    private final void z() {
        ((XRefreshLayout) a(R.id.refreshLayout)).a((com.scwang.smartrefresh.layout.c.b) new d());
        ((XRefreshLayout) a(R.id.refreshLayout)).a((com.scwang.smartrefresh.layout.c.d) new e());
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
        return com.wechat.zeroone_twenty_five_0125.R.layout.fragment_profile_like_or_unlock;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View view) {
        Integer valueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if ((valueOf != null && valueOf.intValue() == com.wechat.zeroone_twenty_five_0125.R.id.ivRightArrow) || (valueOf != null && valueOf.intValue() == com.wechat.zeroone_twenty_five_0125.R.id.tvMore)) {
            ProfileLikeLabelMoreActivity.a aVar = ProfileLikeLabelMoreActivity.q0;
            Activity activity = this.q0;
            Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
            aVar.a(activity);
        }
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
    public final l u() {
        l lVar = this.D0;
        if (lVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("labelAdapter");
        }
        return lVar;
    }

    @NotNull
    public final String v() {
        return this.C0;
    }

    public final void b(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.C0 = str;
    }

    public final void a(@NotNull l lVar) {
        Intrinsics.checkParameterIsNotNull(lVar, "<set-?>");
        this.D0 = lVar;
    }

    @Override // com.niming.weipa.base.a, com.niming.framework.base.f
    public void a(@Nullable View view) {
        super.a(view);
        Bundle arguments = getArguments();
        this.B0 = arguments != null ? arguments.getBoolean("isLike") : true;
        z();
        if (this.B0) {
            x();
            B();
            ConstraintLayout clLabelContainer = (ConstraintLayout) a(R.id.clLabelContainer);
            Intrinsics.checkExpressionValueIsNotNull(clLabelContainer, "clLabelContainer");
            clLabelContainer.setVisibility(0);
        } else {
            ConstraintLayout clLabelContainer2 = (ConstraintLayout) a(R.id.clLabelContainer);
            Intrinsics.checkExpressionValueIsNotNull(clLabelContainer2, "clLabelContainer");
            clLabelContainer2.setVisibility(8);
        }
        y();
        setStatusLoading((XRefreshLayout) a(R.id.refreshLayout));
        w();
        ((TextView) a(R.id.tvMore)).setOnClickListener(this);
        ((ImageView) a(R.id.ivRightArrow)).setOnClickListener(this);
        ((VideoRecyclerView) a(R.id.videoRecyclerView)).setOnItemClickListener1(new f());
    }
}

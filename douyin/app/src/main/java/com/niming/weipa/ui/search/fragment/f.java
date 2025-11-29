package com.niming.weipa.ui.search.fragment;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.blankj.utilcode.util.ToastUtils;
import com.lxj.xpopup.b;
import com.lxj.xpopup.core.BasePopupView;
import com.lzy.okgo.cache.CacheEntity;
import com.niming.framework.net.Result;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.R;
import com.niming.weipa.model.TypePopupModel;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.ui.focus_on.activity.VideoDetailActivity;
import com.niming.weipa.ui.profile.widget.CheckVideoTypeMenu;
import com.niming.weipa.ui.profile.widget.VideoRecyclerView;
import com.niming.weipa.ui.search.view.TypePopupView;
import com.scwang.smartrefresh.layout.b.j;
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
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 32\u00020\u0001:\u00013B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\"\u001a\u00020#H\u0016J\b\u0010$\u001a\u00020%H\u0002J\b\u0010&\u001a\u00020%H\u0002J\b\u0010'\u001a\u00020%H\u0002J\u0012\u0010(\u001a\u00020%2\b\u0010)\u001a\u0004\u0018\u00010*H\u0016J\u0012\u0010+\u001a\u00020%2\b\u0010,\u001a\u0004\u0018\u00010*H\u0016J\u0010\u0010-\u001a\u00020%2\u0006\u0010.\u001a\u00020\u000fH\u0002J\u0018\u0010/\u001a\u00020%2\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u00100\u001a\u00020%2\u0006\u0010.\u001a\u00020\u000fH\u0002J\u0012\u00101\u001a\u00020%2\b\u0010)\u001a\u0004\u0018\u00010*H\u0002J\b\u00102\u001a\u00020%H\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0010\"\u0004\b\u0015\u0010\u0012R\u0016\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0019\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0010\"\u0004\b\u001b\u0010\u0012R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u00064"}, d2 = {"Lcom/niming/weipa/ui/search/fragment/FindVideoResultFragment;", "Lcom/niming/weipa/ui/search/fragment/BaseSearchFragment;", "()V", "absHttpCallback", "Lcom/niming/weipa/net/AbsHttpCallback;", "getAbsHttpCallback", "()Lcom/niming/weipa/net/AbsHttpCallback;", "setAbsHttpCallback", "(Lcom/niming/weipa/net/AbsHttpCallback;)V", "isByInput", "", "()Z", "setByInput", "(Z)V", "is_long", "", "()Ljava/lang/String;", "set_long", "(Ljava/lang/String;)V", CacheEntity.KEY, "getKey", "setKey", "keywordList", "", "Lcom/niming/weipa/model/VideoInfo2$Keyword;", "order_key", "getOrder_key", "setOrder_key", "tvVideoType", "Landroid/widget/TextView;", "getTvVideoType", "()Landroid/widget/TextView;", "setTvVideoType", "(Landroid/widget/TextView;)V", "getViewRes", "", "initMean", "", "initRecyclerView", "initRefreshLayout", "initView", "view", "Landroid/view/View;", "onClick", "v", "searchList", "keyword", "searchTheKey", "searchUserList", "showPopWindow", "videoKeywordRandomList", "Companion", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class f extends com.niming.weipa.ui.search.fragment.a {
    public static final a K0 = new a(null);
    private boolean D0;
    @Nullable
    private TextView G0;
    private List<? extends VideoInfo2.Keyword> H0;
    private HashMap J0;
    @NotNull
    private String C0 = "";
    @NotNull
    private String E0 = "";
    @NotNull
    private String F0 = "";
    @NotNull
    private com.niming.weipa.e.a I0 = new b();

    /* compiled from: FindVideoResultFragment.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private a() {
        }

        @NotNull
        public final f a() {
            Bundle bundle = new Bundle();
            f fVar = new f();
            fVar.setArguments(bundle);
            return fVar;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* compiled from: FindVideoResultFragment.kt */
    /* loaded from: classes2.dex */
    public static final class b extends com.niming.weipa.e.a {
        b() {
        }

        @Override // com.niming.weipa.e.a, c.f.a.e.a, c.f.a.e.c
        public void onFinish() {
            super.onFinish();
            f.this.o();
            XRefreshLayout xRefreshLayout = (XRefreshLayout) f.this.a(R.id.refreshLayout);
            if (xRefreshLayout != null) {
                xRefreshLayout.b();
            }
            XRefreshLayout xRefreshLayout2 = (XRefreshLayout) f.this.a(R.id.refreshLayout);
            if (xRefreshLayout2 != null) {
                xRefreshLayout2.g();
            }
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            List list;
            List list2;
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List parseArray = com.niming.framework.b.g.a(result.getData(), VideoInfo2.class);
                if (((com.niming.weipa.base.a) f.this).w0 == 1) {
                    if (parseArray.size() == 0) {
                        VideoRecyclerView videoRecyclerView = (VideoRecyclerView) f.this.a(R.id.videoRecyclerView);
                        if (videoRecyclerView != null) {
                            videoRecyclerView.b();
                            return;
                        }
                        return;
                    }
                    if (parseArray.size() > 3 && (list2 = f.this.H0) != null && (!list2.isEmpty())) {
                        VideoInfo2 videoInfo2 = new VideoInfo2();
                        videoInfo2.setKeywordList(f.this.H0);
                        videoInfo2.setType(VideoInfo2.SEARCH_MODEL);
                        parseArray.add(2, videoInfo2);
                    }
                    VideoRecyclerView videoRecyclerView2 = (VideoRecyclerView) f.this.a(R.id.videoRecyclerView);
                    if (videoRecyclerView2 != null) {
                        Intrinsics.checkExpressionValueIsNotNull(parseArray, "parseArray");
                        VideoRecyclerView.b(videoRecyclerView2, parseArray, false, 2, null);
                    }
                } else if (parseArray.size() == 0) {
                    f fVar = f.this;
                    ((com.niming.weipa.base.a) fVar).w0--;
                } else {
                    if (f.this.H0 != null && (!list.isEmpty())) {
                        VideoInfo2 videoInfo22 = new VideoInfo2();
                        videoInfo22.setKeywordList(f.this.H0);
                        videoInfo22.setType(VideoInfo2.SEARCH_MODEL);
                        parseArray.add(0, videoInfo22);
                    }
                    VideoRecyclerView videoRecyclerView3 = (VideoRecyclerView) f.this.a(R.id.videoRecyclerView);
                    if (videoRecyclerView3 != null) {
                        Intrinsics.checkExpressionValueIsNotNull(parseArray, "parseArray");
                        VideoRecyclerView.a(videoRecyclerView3, parseArray, false, 2, null);
                    }
                }
            } else {
                ToastUtils.c(result.getMessage(), new Object[0]);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FindVideoResultFragment.kt */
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
            ((com.niming.weipa.base.a) f.this).w0 = 1;
            if (Intrinsics.areEqual(it, (String) ((ArrayList) this.$menuData.element).get(0))) {
                f.this.d("");
                f fVar = f.this;
                fVar.a(fVar.v(), f.this.y());
            } else if (Intrinsics.areEqual(it, (String) ((ArrayList) this.$menuData.element).get(1))) {
                f.this.d("1");
                f fVar2 = f.this;
                fVar2.a(fVar2.v(), f.this.y());
            } else if (Intrinsics.areEqual(it, (String) ((ArrayList) this.$menuData.element).get(2))) {
                f.this.d("0");
                f fVar3 = f.this;
                fVar3.a(fVar3.v(), f.this.y());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FindVideoResultFragment.kt */
    /* loaded from: classes2.dex */
    public static final class d extends Lambda implements Function1<View, Unit> {
        d() {
            super(1);
        }

        public final void a(@NotNull View it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            f.this.b(it);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            a(view);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: FindVideoResultFragment.kt */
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
                Activity activity = ((com.niming.framework.base.a) f.this).q0;
                Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                VideoDetailActivity.a.a(aVar, activity, videoInfo2, 0, 4, null);
                return;
            }
            com.niming.weipa.utils.b bVar = com.niming.weipa.utils.b.f9284a;
            Activity activity2 = ((com.niming.framework.base.a) f.this).q0;
            Intrinsics.checkExpressionValueIsNotNull(activity2, "activity");
            com.niming.weipa.utils.b.a(bVar, (Context) activity2, (ArrayList) datas, i, false, 8, (Object) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FindVideoResultFragment.kt */
    /* renamed from: com.niming.weipa.ui.search.fragment.f$f  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0339f implements com.scwang.smartrefresh.layout.c.d {
        C0339f() {
        }

        @Override // com.scwang.smartrefresh.layout.c.d
        public final void a(@NotNull j it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            ((com.niming.weipa.base.a) f.this).w0 = 1;
            f fVar = f.this;
            fVar.a(fVar.v(), f.this.y());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FindVideoResultFragment.kt */
    /* loaded from: classes2.dex */
    public static final class g implements com.scwang.smartrefresh.layout.c.b {
        g() {
        }

        @Override // com.scwang.smartrefresh.layout.c.b
        public final void b(@NotNull j it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            ((com.niming.weipa.base.a) f.this).w0++;
            f fVar = f.this;
            fVar.a(fVar.v(), f.this.y());
        }
    }

    /* compiled from: FindVideoResultFragment.kt */
    /* loaded from: classes2.dex */
    public static final class h implements TypePopupView.a {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef f9128b;

        h(Ref.ObjectRef objectRef) {
            this.f9128b = objectRef;
        }

        @Override // com.niming.weipa.ui.search.view.TypePopupView.a
        public void a(int i) {
            f fVar = f.this;
            Object obj = ((ArrayList) this.f9128b.element).get(i);
            Intrinsics.checkExpressionValueIsNotNull(obj, "menuDatas[position]");
            String order_key = ((TypePopupModel) obj).getOrder_key();
            Intrinsics.checkExpressionValueIsNotNull(order_key, "menuDatas[position].order_key");
            fVar.c(order_key);
            ((com.niming.weipa.base.a) f.this).w0 = 1;
            TextView x = f.this.x();
            if (x != null) {
                Object obj2 = ((ArrayList) this.f9128b.element).get(i);
                Intrinsics.checkExpressionValueIsNotNull(obj2, "menuDatas[position]");
                x.setText(((TypePopupModel) obj2).getContent());
            }
            f fVar2 = f.this;
            fVar2.a(fVar2.v(), f.this.y());
        }
    }

    /* compiled from: FindVideoResultFragment.kt */
    /* loaded from: classes2.dex */
    public static final class i extends com.niming.weipa.e.a {
        i() {
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            f.this.H0 = com.niming.framework.b.g.a(result.getData(), VideoInfo2.Keyword.class);
        }
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [T, java.util.ArrayList] */
    private final void A() {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = com.niming.weipa.utils.j.a("全部", "只看长视频", "只看短视频");
        ((CheckVideoTypeMenu) a(R.id.checkVideoTypeMenu)).a("综合", (ArrayList) objectRef.element, new c(objectRef));
        View defaultView = ((CheckVideoTypeMenu) a(R.id.checkVideoTypeMenu)).getDefaultView();
        if (defaultView != null) {
            this.G0 = (TextView) defaultView;
            ((CheckVideoTypeMenu) a(R.id.checkVideoTypeMenu)).setOnDefaultViewClick(new d());
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type android.widget.TextView");
    }

    private final void B() {
        ((VideoRecyclerView) a(R.id.videoRecyclerView)).setOnItemClickListener1(new e());
    }

    private final void C() {
        ((XRefreshLayout) a(R.id.refreshLayout)).a((com.scwang.smartrefresh.layout.c.d) new C0339f());
        ((XRefreshLayout) a(R.id.refreshLayout)).a((com.scwang.smartrefresh.layout.c.b) new g());
    }

    private final void D() {
        com.niming.weipa.e.c.b().B(new i());
    }

    private final void e(String str) {
        s();
        com.niming.weipa.e.c.b().a(str, this.E0, this.w0, this.F0, this.I0);
    }

    private final void f(String str) {
        s();
        com.niming.weipa.e.c.b().d(str, this.E0, this.w0, this.F0, this.I0);
    }

    @Override // com.niming.weipa.ui.search.fragment.a
    public View a(int i2) {
        if (this.J0 == null) {
            this.J0 = new HashMap();
        }
        View view = (View) this.J0.get(Integer.valueOf(i2));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i2);
        this.J0.put(Integer.valueOf(i2), findViewById);
        return findViewById;
    }

    public final void d(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.E0 = str;
    }

    @Override // com.niming.framework.base.f
    public int getViewRes() {
        return com.wechat.zeroone_twenty_five_0125.R.layout.fragment_find_video_result;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View view) {
    }

    @Override // com.niming.weipa.ui.search.fragment.a, com.niming.weipa.base.a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        t();
    }

    @Override // com.niming.weipa.ui.search.fragment.a
    public void t() {
        HashMap hashMap = this.J0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @NotNull
    public final com.niming.weipa.e.a u() {
        return this.I0;
    }

    @NotNull
    public final String v() {
        return this.C0;
    }

    @NotNull
    public final String w() {
        return this.F0;
    }

    @Nullable
    public final TextView x() {
        return this.G0;
    }

    public final boolean y() {
        return this.D0;
    }

    @NotNull
    public final String z() {
        return this.E0;
    }

    public final void b(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.C0 = str;
    }

    public final void c(boolean z) {
        this.D0 = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r1v2, types: [T, java.util.ArrayList] */
    public final void b(View view) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = com.niming.weipa.utils.j.a(new TypePopupModel("综合", true, ""), new TypePopupModel("播放最多", "play"), new TypePopupModel("收藏最多", "like"), new TypePopupModel("最新视频", "online_at"));
        b.a e2 = new b.a(this.q0).a(view).b((Boolean) true).e((Boolean) false);
        Activity activity = this.q0;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        BasePopupView a2 = e2.a((BasePopupView) new TypePopupView(activity, (ArrayList) objectRef.element));
        if (a2 != null) {
            TypePopupView typePopupView = (TypePopupView) a2;
            typePopupView.setOnItemClickListener1(new h(objectRef));
            typePopupView.r();
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.search.view.TypePopupView");
    }

    public final void c(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.F0 = str;
    }

    public final void a(@Nullable TextView textView) {
        this.G0 = textView;
    }

    @Override // com.niming.weipa.ui.search.fragment.a
    public void a(@NotNull String key, boolean z) {
        Intrinsics.checkParameterIsNotNull(key, "key");
        this.C0 = key;
        this.D0 = z;
        if (z) {
            f(key);
        } else {
            e(key);
        }
    }

    @Override // com.niming.weipa.base.a, com.niming.framework.base.f
    public void a(@Nullable View view) {
        super.a(view);
        B();
        A();
        C();
        D();
    }

    public final void a(@NotNull com.niming.weipa.e.a aVar) {
        Intrinsics.checkParameterIsNotNull(aVar, "<set-?>");
        this.I0 = aVar;
    }
}

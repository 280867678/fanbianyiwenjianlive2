package com.niming.weipa.ui.discovered.b;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.t;
import com.niming.baseadapter.a;
import com.niming.framework.b.g;
import com.niming.framework.net.Result;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.R;
import com.niming.weipa.model.Ad2;
import com.niming.weipa.model.HomeData2;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.ui.hot_video.activity.VideoListActivity;
import com.niming.weipa.utils.j;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: RecommendShortVideoFragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\t\u001a\u00020\nH\u0002J\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\nH\u0002J\b\u0010\u000e\u001a\u00020\nH\u0002J\u0012\u0010\u000f\u001a\u00020\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\u0012\u0010\u0012\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0011H\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/niming/weipa/ui/discovered/fragment/RecommendShortVideoFragment;", "Lcom/niming/weipa/base/BaseFragment;", "()V", "adapter", "Lcom/niming/weipa/ui/discovered/adapter/RecommendShortVideoAdapter;", "getAdapter", "()Lcom/niming/weipa/ui/discovered/adapter/RecommendShortVideoAdapter;", "setAdapter", "(Lcom/niming/weipa/ui/discovered/adapter/RecommendShortVideoAdapter;)V", "getVideoInfo", "", "getViewRes", "", "initRecyclerView", "initRefreshLayout", "initView", "view", "Landroid/view/View;", "onClick", "v", "Companion", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class f extends com.niming.weipa.base.a {
    public static final a D0 = new a(null);
    @NotNull
    public com.niming.weipa.ui.discovered.a.f B0;
    private HashMap C0;

    /* compiled from: RecommendShortVideoFragment.kt */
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

    /* compiled from: RecommendShortVideoFragment.kt */
    /* loaded from: classes2.dex */
    public static final class b extends com.niming.weipa.e.a {
        b() {
        }

        @Override // com.niming.weipa.e.a, c.f.a.e.a, c.f.a.e.c
        public void onFinish() {
            super.onFinish();
            XRefreshLayout xRefreshLayout = (XRefreshLayout) f.this.a(R.id.refresh_layout);
            if (xRefreshLayout != null) {
                xRefreshLayout.g();
            }
            XRefreshLayout xRefreshLayout2 = (XRefreshLayout) f.this.a(R.id.refresh_layout);
            if (xRefreshLayout2 != null) {
                xRefreshLayout2.b();
            }
            f.this.setStatusComplete();
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List a2 = g.a(result.getData(), HomeData2.class);
                if (((com.niming.weipa.base.a) f.this).w0 == 1) {
                    if (a2.size() > 0) {
                        f.this.u().replaceAll(a2);
                    } else {
                        f.this.setStatusEmpty();
                    }
                } else if (a2.size() > 0) {
                    f.this.u().addAll(a2);
                } else {
                    f fVar = f.this;
                    ((com.niming.weipa.base.a) fVar).w0--;
                }
            } else {
                ToastUtils.c(result.getMessage(), new Object[0]);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RecommendShortVideoFragment.kt */
    /* loaded from: classes2.dex */
    public static final class c implements a.b {
        c() {
        }

        @Override // com.niming.baseadapter.a.b
        public final void a(int i, int i2, int i3) {
            HomeData2 homeData2 = f.this.u().getData().get(i);
            Intrinsics.checkExpressionValueIsNotNull(homeData2, "adapter.data[position]");
            if (Intrinsics.areEqual(homeData2.getType(), "v")) {
                ArrayList a2 = j.a(new VideoInfo2[0]);
                for (HomeData2 item : f.this.u().getData()) {
                    Intrinsics.checkExpressionValueIsNotNull(item, "item");
                    if (item.getVideo() != null && Intrinsics.areEqual(item.getType(), "v")) {
                        a2.add(item.getVideo());
                    }
                }
                HomeData2 homeData22 = f.this.u().getData().get(i);
                Intrinsics.checkExpressionValueIsNotNull(homeData22, "homeData2");
                VideoListActivity.a(f.this.getContext(), a2, a2.indexOf(homeData22.getVideo()), ((com.niming.weipa.base.a) f.this).w0 + 1);
                return;
            }
            Activity activity = ((com.niming.framework.base.a) f.this).q0;
            Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
            HomeData2 homeData23 = f.this.u().getData().get(i);
            Intrinsics.checkExpressionValueIsNotNull(homeData23, "adapter.data[position]");
            Ad2 ad = homeData23.getAd();
            Intrinsics.checkExpressionValueIsNotNull(ad, "adapter.data[position].ad");
            String link = ad.getLink();
            Intrinsics.checkExpressionValueIsNotNull(link, "adapter.data[position].ad.link");
            HomeData2 homeData24 = f.this.u().getData().get(i);
            Intrinsics.checkExpressionValueIsNotNull(homeData24, "adapter.data[position]");
            Ad2 ad2 = homeData24.getAd();
            Intrinsics.checkExpressionValueIsNotNull(ad2, "adapter.data[position].ad");
            com.niming.weipa.utils.b.a(activity, link, false, false, ad2.getPosition(), 8, (Object) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RecommendShortVideoFragment.kt */
    /* loaded from: classes2.dex */
    public static final class d implements com.scwang.smartrefresh.layout.c.d {
        d() {
        }

        @Override // com.scwang.smartrefresh.layout.c.d
        public final void a(@NotNull com.scwang.smartrefresh.layout.b.j it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            ((com.niming.weipa.base.a) f.this).w0 = 1;
            f.this.v();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RecommendShortVideoFragment.kt */
    /* loaded from: classes2.dex */
    public static final class e implements com.scwang.smartrefresh.layout.c.b {
        e() {
        }

        @Override // com.scwang.smartrefresh.layout.c.b
        public final void b(@NotNull com.scwang.smartrefresh.layout.b.j it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            ((com.niming.weipa.base.a) f.this).w0++;
            f.this.v();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void v() {
        com.niming.weipa.e.c.b().B(this.w0, new b());
    }

    private final void w() {
        Activity activity = this.q0;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        this.B0 = new com.niming.weipa.ui.discovered.a.f(activity);
        RecyclerView recycler_view = (RecyclerView) a(R.id.recycler_view);
        Intrinsics.checkExpressionValueIsNotNull(recycler_view, "recycler_view");
        com.niming.weipa.ui.discovered.a.f fVar = this.B0;
        if (fVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        recycler_view.setAdapter(fVar);
        com.niming.weipa.widget.f fVar2 = new com.niming.weipa.widget.f(t.a(9.0f));
        fVar2.b(true);
        fVar2.d(true);
        ((RecyclerView) a(R.id.recycler_view)).setBackgroundColor(getResources().getColor(com.wechat.zeroone_twenty_five_0125.R.color.main_color));
        ((RecyclerView) a(R.id.recycler_view)).addItemDecoration(fVar2);
        ((RecyclerView) a(R.id.recycler_view)).setLayoutManager(new GridLayoutManager(this.q0, 2));
        RecyclerView recyclerView = (RecyclerView) a(R.id.recycler_view);
        com.niming.weipa.ui.discovered.a.f fVar3 = this.B0;
        if (fVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        recyclerView.setAdapter(fVar3);
        com.niming.weipa.ui.discovered.a.f fVar4 = this.B0;
        if (fVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        fVar4.setOnItemClickListener(new c());
    }

    private final void x() {
        ((XRefreshLayout) a(R.id.refresh_layout)).a((com.scwang.smartrefresh.layout.c.d) new d());
        ((XRefreshLayout) a(R.id.refresh_layout)).a((com.scwang.smartrefresh.layout.c.b) new e());
    }

    public View a(int i) {
        if (this.C0 == null) {
            this.C0 = new HashMap();
        }
        View view = (View) this.C0.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.C0.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.framework.base.f
    public int getViewRes() {
        return com.wechat.zeroone_twenty_five_0125.R.layout.fragment_only_recycleview;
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
        HashMap hashMap = this.C0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @NotNull
    public final com.niming.weipa.ui.discovered.a.f u() {
        com.niming.weipa.ui.discovered.a.f fVar = this.B0;
        if (fVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        return fVar;
    }

    public final void a(@NotNull com.niming.weipa.ui.discovered.a.f fVar) {
        Intrinsics.checkParameterIsNotNull(fVar, "<set-?>");
        this.B0 = fVar;
    }

    @Override // com.niming.weipa.base.a, com.niming.framework.base.f
    public void a(@Nullable View view) {
        super.a(view);
        setStatusLoading((XRefreshLayout) a(R.id.refresh_layout));
        x();
        w();
        v();
    }
}

package com.niming.weipa.ui.discovered.b;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.k0;
import com.blankj.utilcode.util.t;
import com.blankj.utilcode.util.z0;
import com.lzy.okgo.model.Progress;
import com.niming.baseadapter.a;
import com.niming.framework.b.g;
import com.niming.framework.net.Result;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.ui.focus_on.activity.VideoDetailActivity;
import com.niming.weipa.ui.profile.profile_home.BaseLongVideoFragment;
import com.niming.weipa.widget.f;
import com.wechat.zeroone_twenty_five_0125.R;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: DiscoveredDetailLongVideoFragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0014J\b\u0010\u0011\u001a\u00020\u0012H\u0014J\b\u0010\u0013\u001a\u00020\u0012H\u0016J\b\u0010\u0014\u001a\u00020\u0012H\u0014J \u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0017H\u0014R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/niming/weipa/ui/discovered/fragment/DiscoveredDetailLongVideoFragment;", "Lcom/niming/weipa/ui/profile/profile_home/BaseLongVideoFragment;", "()V", "absHttpCallback", "Lcom/niming/weipa/net/AbsHttpCallback;", "getAbsHttpCallback", "()Lcom/niming/weipa/net/AbsHttpCallback;", "setAbsHttpCallback", "(Lcom/niming/weipa/net/AbsHttpCallback;)V", "isHot", "", "()Z", "setHot", "(Z)V", "createAdapter", "Lcom/niming/baseadapter/BaseEmptyAdapter;", "Lcom/niming/weipa/model/VideoInfo2;", "getVideoInfo", "", "init", "initRecyclerView", "onVideoItemClick", "position", "", Progress.TAG, "id", "Companion", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class c extends BaseLongVideoFragment {
    public static final a G0 = new a(null);
    private boolean D0;
    @NotNull
    private com.niming.weipa.e.a E0 = new b();
    private HashMap F0;

    /* compiled from: DiscoveredDetailLongVideoFragment.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private a() {
        }

        @NotNull
        public final c a(@Nullable String str, boolean z) {
            Bundle bundle = new Bundle();
            c cVar = new c();
            bundle.putString("targetId", str);
            bundle.putBoolean("isHot", z);
            cVar.setArguments(bundle);
            return cVar;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* compiled from: DiscoveredDetailLongVideoFragment.kt */
    /* loaded from: classes2.dex */
    public static final class b extends com.niming.weipa.e.a {
        b() {
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List a2 = g.a(result.getData(), VideoInfo2.class);
                if (a2 == null) {
                    return;
                }
                if (((com.niming.weipa.base.a) c.this).w0 == 1) {
                    ((BaseLongVideoFragment) c.this).B0.replaceAll(a2);
                } else {
                    ((BaseLongVideoFragment) c.this).B0.addAll(a2);
                    if (k0.a((Collection) a2)) {
                        c cVar = c.this;
                        ((com.niming.weipa.base.a) cVar).w0--;
                    }
                }
            }
            c.this.setStatusComplete();
            XRefreshLayout xRefreshLayout = c.this.refreshLayout;
            if (xRefreshLayout != null) {
                xRefreshLayout.g();
                c.this.refreshLayout.b();
            }
        }
    }

    /* compiled from: DiscoveredDetailLongVideoFragment.kt */
    /* renamed from: com.niming.weipa.ui.discovered.b.c$c  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    static final class C0299c implements a.b {
        C0299c() {
        }

        @Override // com.niming.baseadapter.a.b
        public final void a(int i, int i2, int i3) {
            com.niming.framework.b.b b2 = com.niming.framework.b.b.b();
            Intrinsics.checkExpressionValueIsNotNull(b2, "ClickUtils.getInstance()");
            if (b2.a()) {
                c.this.a(i, i2, i3);
            }
        }
    }

    @NotNull
    public final com.niming.weipa.e.a A() {
        return this.E0;
    }

    public final boolean B() {
        return this.D0;
    }

    public View a(int i) {
        if (this.F0 == null) {
            this.F0 = new HashMap();
        }
        View view = (View) this.F0.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.F0.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public final void c(boolean z) {
        this.D0 = z;
    }

    @Override // com.niming.weipa.ui.profile.profile_home.BaseLongVideoFragment, com.niming.weipa.base.a, com.niming.framework.base.f
    public void init() {
        super.init();
        if (getArguments() != null) {
            Bundle arguments = getArguments();
            if (arguments == null) {
                Intrinsics.throwNpe();
            }
            this.D0 = arguments.getBoolean("isHot");
        }
    }

    @Override // com.niming.weipa.base.a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        z();
    }

    @Override // com.niming.weipa.ui.profile.profile_home.BaseLongVideoFragment
    @NotNull
    protected com.niming.baseadapter.b<VideoInfo2> t() {
        Activity activity = this.q0;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        return new com.niming.weipa.f.b.b.a(activity);
    }

    @Override // com.niming.weipa.ui.profile.profile_home.BaseLongVideoFragment
    protected void u() {
        if (this.D0) {
            com.niming.weipa.e.c b2 = com.niming.weipa.e.c.b();
            int i = this.w0;
            String targetId = this.C0;
            Intrinsics.checkExpressionValueIsNotNull(targetId, "targetId");
            b2.b(i, Integer.parseInt(targetId), this.E0);
            return;
        }
        com.niming.weipa.e.c b3 = com.niming.weipa.e.c.b();
        int i2 = this.w0;
        String targetId2 = this.C0;
        Intrinsics.checkExpressionValueIsNotNull(targetId2, "targetId");
        b3.c(i2, Integer.parseInt(targetId2), this.E0);
    }

    @Override // com.niming.weipa.ui.profile.profile_home.BaseLongVideoFragment
    protected void v() {
        this.B0 = t();
        this.B0.setOnItemClickListener(new C0299c());
        f fVar = new f(t.a(10.0f));
        fVar.b(false);
        fVar.d(false);
        this.recyclerView.setPadding(z0.a(10.0f), z0.a(0.0f), z0.a(10.0f), z0.a(10.0f));
        this.recyclerView.setBackgroundColor(getResources().getColor(R.color.color_18_19_37));
        this.recyclerView.addItemDecoration(fVar);
        RecyclerView recyclerView = this.recyclerView;
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "recyclerView");
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        RecyclerView recyclerView2 = this.recyclerView;
        Intrinsics.checkExpressionValueIsNotNull(recyclerView2, "recyclerView");
        recyclerView2.setAdapter(this.B0);
    }

    public void z() {
        HashMap hashMap = this.F0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.weipa.ui.profile.profile_home.BaseLongVideoFragment
    protected void a(int i, int i2, int i3) {
        VideoDetailActivity.a aVar = VideoDetailActivity.C0;
        Context context = getContext();
        if (context == null) {
            Intrinsics.throwNpe();
        }
        Intrinsics.checkExpressionValueIsNotNull(context, "context!!");
        com.niming.baseadapter.b adapter = this.B0;
        Intrinsics.checkExpressionValueIsNotNull(adapter, "adapter");
        Object obj = adapter.getData().get(i);
        if (obj != null) {
            VideoDetailActivity.a.a(aVar, context, (VideoInfo2) obj, 0, 4, null);
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.model.VideoInfo2");
    }

    public final void a(@NotNull com.niming.weipa.e.a aVar) {
        Intrinsics.checkParameterIsNotNull(aVar, "<set-?>");
        this.E0 = aVar;
    }
}

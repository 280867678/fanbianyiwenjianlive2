package com.niming.weipa.ui.search.fragment;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.t;
import com.blankj.utilcode.util.z0;
import com.lzy.okgo.model.Progress;
import com.niming.baseadapter.a;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.e.c;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.ui.focus_on.activity.VideoDetailActivity;
import com.niming.weipa.widget.f;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchLongVideoFragment2.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0014J\b\u0010\f\u001a\u00020\rH\u0014J \u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010H\u0014J\b\u0010\u0013\u001a\u00020\rH\u0016J\b\u0010\u0014\u001a\u00020\rH\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/niming/weipa/ui/search/fragment/SearchLongVideoFragment2;", "Lcom/niming/weipa/ui/search/fragment/BaseSearchVideoFragment;", "()V", "searchVideoRecommand", "", "getSearchVideoRecommand", "()Z", "setSearchVideoRecommand", "(Z)V", "createAdapter", "Lcom/niming/baseadapter/BaseEmptyAdapter;", "Lcom/niming/weipa/model/VideoInfo2;", "initRecyclerView", "", "onVideoItemClick", "position", "", Progress.TAG, "id", "searchBuyKey", "searchBuyRecommend", "Companion", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class i extends com.niming.weipa.ui.search.fragment.b {
    public static final a L0 = new a(null);
    private boolean J0;
    private HashMap K0;

    /* compiled from: SearchLongVideoFragment2.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private a() {
        }

        @NotNull
        public final i a() {
            Bundle bundle = new Bundle();
            i iVar = new i();
            iVar.setArguments(bundle);
            return iVar;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* compiled from: SearchLongVideoFragment2.kt */
    /* loaded from: classes2.dex */
    static final class b implements a.b {
        b() {
        }

        @Override // com.niming.baseadapter.a.b
        public final void a(int i, int i2, int i3) {
            com.niming.framework.b.b b2 = com.niming.framework.b.b.b();
            Intrinsics.checkExpressionValueIsNotNull(b2, "ClickUtils.getInstance()");
            if (b2.a()) {
                i.this.a(i, i2, i3);
            }
        }
    }

    @Override // com.niming.weipa.ui.search.fragment.b
    public void G() {
        this.J0 = false;
        XRefreshLayout xRefreshLayout = this.refreshLayout;
        if (xRefreshLayout != null) {
            xRefreshLayout.s(true);
        }
        c.b().f(this.w0, A(), C());
    }

    @Override // com.niming.weipa.ui.search.fragment.b
    public void H() {
        this.J0 = true;
        this.refreshLayout.s(false);
        c.b().p(D());
    }

    public final boolean I() {
        return this.J0;
    }

    @Override // com.niming.weipa.ui.search.fragment.b
    public View a(int i) {
        if (this.K0 == null) {
            this.K0 = new HashMap();
        }
        View view = (View) this.K0.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.K0.put(Integer.valueOf(i), findViewById);
        return findViewById;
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

    public final void d(boolean z) {
        this.J0 = z;
    }

    @Override // com.niming.weipa.ui.search.fragment.b, com.niming.weipa.base.a, androidx.fragment.app.Fragment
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
    protected void v() {
        this.B0 = t();
        this.B0.setOnItemClickListener(new b());
        f fVar = new f(t.a(10.0f));
        fVar.b(false);
        fVar.d(false);
        this.recyclerView.setPadding(z0.a(10.0f), z0.a(0.0f), z0.a(10.0f), z0.a(10.0f));
        this.recyclerView.addItemDecoration(fVar);
        RecyclerView recyclerView = this.recyclerView;
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "recyclerView");
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        RecyclerView recyclerView2 = this.recyclerView;
        Intrinsics.checkExpressionValueIsNotNull(recyclerView2, "recyclerView");
        recyclerView2.setAdapter(this.B0);
    }

    @Override // com.niming.weipa.ui.search.fragment.b
    public void z() {
        HashMap hashMap = this.K0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }
}

package com.niming.weipa.ui.discovered.b;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import com.blankj.utilcode.util.k0;
import com.lzy.okgo.model.Progress;
import com.niming.framework.b.g;
import com.niming.framework.net.Result;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.e.c;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.ui.hot_video.activity.VideoListActivity;
import com.niming.weipa.ui.profile.profile_home.BaseShortVideoFragment;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: DiscoveredDetailShortVideoFragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u000e\u001a\u00020\u000fH\u0014J\b\u0010\u0010\u001a\u00020\u000fH\u0016J \u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0013H\u0014R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/niming/weipa/ui/discovered/fragment/DiscoveredDetailShortVideoFragment;", "Lcom/niming/weipa/ui/profile/profile_home/BaseShortVideoFragment;", "()V", "absHttpCallback", "Lcom/niming/weipa/net/AbsHttpCallback;", "getAbsHttpCallback", "()Lcom/niming/weipa/net/AbsHttpCallback;", "setAbsHttpCallback", "(Lcom/niming/weipa/net/AbsHttpCallback;)V", "isHot", "", "()Ljava/lang/String;", "setHot", "(Ljava/lang/String;)V", "getVideoInfo", "", "init", "onVideoItemClick", "position", "", Progress.TAG, "id", "Companion", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class d extends BaseShortVideoFragment {
    public static final a G0 = new a(null);
    @NotNull
    private String D0 = "hot";
    @NotNull
    private com.niming.weipa.e.a E0 = new b();
    private HashMap F0;

    /* compiled from: DiscoveredDetailShortVideoFragment.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private a() {
        }

        @NotNull
        public final d a(@Nullable String str, @NotNull String isHot) {
            Intrinsics.checkParameterIsNotNull(isHot, "isHot");
            Bundle bundle = new Bundle();
            d dVar = new d();
            bundle.putString("targetId", str);
            bundle.putString("isHot", isHot);
            dVar.setArguments(bundle);
            return dVar;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* compiled from: DiscoveredDetailShortVideoFragment.kt */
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
                if (((com.niming.weipa.base.a) d.this).w0 == 1) {
                    ((BaseShortVideoFragment) d.this).B0.replaceAll(a2);
                } else {
                    ((BaseShortVideoFragment) d.this).B0.addAll(a2);
                    if (k0.a((Collection) a2)) {
                        d dVar = d.this;
                        ((com.niming.weipa.base.a) dVar).w0--;
                    }
                }
            }
            d.this.setStatusComplete();
            XRefreshLayout xRefreshLayout = d.this.refreshLayout;
            if (xRefreshLayout != null) {
                xRefreshLayout.g();
                d.this.refreshLayout.b();
            }
        }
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

    @Override // com.niming.weipa.ui.profile.profile_home.BaseShortVideoFragment, com.niming.weipa.base.a, com.niming.framework.base.f
    public void init() {
        super.init();
        if (getArguments() != null) {
            Bundle arguments = getArguments();
            if (arguments == null) {
                Intrinsics.throwNpe();
            }
            this.D0 = arguments.getString("isHot").toString();
        }
    }

    @Override // com.niming.weipa.base.a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        x();
    }

    @Override // com.niming.weipa.ui.profile.profile_home.BaseShortVideoFragment
    protected void u() {
        if (Intrinsics.areEqual(this.D0, "hot")) {
            c b2 = c.b();
            int i = this.w0;
            String targetId = this.C0;
            Intrinsics.checkExpressionValueIsNotNull(targetId, "targetId");
            b2.e(i, Integer.parseInt(targetId), this.E0);
        } else if (Intrinsics.areEqual(this.D0, "latest")) {
            c b3 = c.b();
            int i2 = this.w0;
            String targetId2 = this.C0;
            Intrinsics.checkExpressionValueIsNotNull(targetId2, "targetId");
            b3.f(i2, Integer.parseInt(targetId2), this.E0);
        } else {
            c b4 = c.b();
            int i3 = this.w0;
            String targetId3 = this.C0;
            Intrinsics.checkExpressionValueIsNotNull(targetId3, "targetId");
            b4.g(i3, Integer.parseInt(targetId3), this.E0);
        }
    }

    public void x() {
        HashMap hashMap = this.F0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @NotNull
    public final com.niming.weipa.e.a y() {
        return this.E0;
    }

    @NotNull
    public final String z() {
        return this.D0;
    }

    public final void b(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.D0 = str;
    }

    @Override // com.niming.weipa.ui.profile.profile_home.BaseShortVideoFragment
    protected void a(int i, int i2, int i3) {
        if (Intrinsics.areEqual(this.D0, "hot")) {
            Activity activity = this.q0;
            com.niming.baseadapter.b adapter = this.B0;
            Intrinsics.checkExpressionValueIsNotNull(adapter, "adapter");
            ArrayList arrayList = (ArrayList) adapter.getData();
            int i4 = this.w0 + 1;
            String targetId = this.C0;
            Intrinsics.checkExpressionValueIsNotNull(targetId, "targetId");
            VideoListActivity.a(activity, arrayList, i, i4, Integer.parseInt(targetId), 14);
        } else if (Intrinsics.areEqual(this.D0, "latest")) {
            Activity activity2 = this.q0;
            com.niming.baseadapter.b adapter2 = this.B0;
            Intrinsics.checkExpressionValueIsNotNull(adapter2, "adapter");
            ArrayList arrayList2 = (ArrayList) adapter2.getData();
            int i5 = this.w0 + 1;
            String targetId2 = this.C0;
            Intrinsics.checkExpressionValueIsNotNull(targetId2, "targetId");
            VideoListActivity.a(activity2, arrayList2, i, i5, Integer.parseInt(targetId2), 17);
        } else {
            Activity activity3 = this.q0;
            com.niming.baseadapter.b adapter3 = this.B0;
            Intrinsics.checkExpressionValueIsNotNull(adapter3, "adapter");
            ArrayList arrayList3 = (ArrayList) adapter3.getData();
            int i6 = this.w0 + 1;
            String targetId3 = this.C0;
            Intrinsics.checkExpressionValueIsNotNull(targetId3, "targetId");
            VideoListActivity.a(activity3, arrayList3, i, i6, Integer.parseInt(targetId3), 18);
        }
    }

    public final void a(@NotNull com.niming.weipa.e.a aVar) {
        Intrinsics.checkParameterIsNotNull(aVar, "<set-?>");
        this.E0 = aVar;
    }
}

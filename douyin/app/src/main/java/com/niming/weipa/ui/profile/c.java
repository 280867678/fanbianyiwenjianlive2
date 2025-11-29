package com.niming.weipa.ui.profile;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import androidx.core.app.NotificationCompat;
import com.blankj.utilcode.util.k0;
import com.lzy.okgo.model.Progress;
import com.niming.framework.b.g;
import com.niming.framework.net.Result;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.model.FloorListModel;
import com.niming.weipa.model.ProfileAdapterChangeEvent;
import com.niming.weipa.ui.focus_on.activity.LouFengDetailActivity;
import com.niming.weipa.ui.focus_on.adapter.i;
import com.niming.weipa.ui.profile.profile_home.BaseLouFengFragment;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProfileBuyLouFengFragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0014J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J \u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0014¨\u0006\u000e"}, d2 = {"Lcom/niming/weipa/ui/profile/ProfileBuyLouFengFragment;", "Lcom/niming/weipa/ui/profile/profile_home/BaseLouFengFragment;", "()V", "getVideoInfo", "", "onProfileAdapterChangeEvent", NotificationCompat.i0, "Lcom/niming/weipa/model/ProfileAdapterChangeEvent;", "onVideoItemClick", "position", "", Progress.TAG, "id", "Companion", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class c extends BaseLouFengFragment {
    public static final a E0 = new a(null);
    private HashMap D0;

    /* compiled from: ProfileBuyLouFengFragment.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private a() {
        }

        @NotNull
        public final c a() {
            Bundle bundle = new Bundle();
            c cVar = new c();
            cVar.setArguments(bundle);
            return cVar;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* compiled from: ProfileBuyLouFengFragment.kt */
    /* loaded from: classes2.dex */
    public static final class b extends com.niming.weipa.e.a {
        b() {
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List a2 = g.a(result.getDataStr("data"), FloorListModel.class);
                if (a2 != null && ((BaseLouFengFragment) c.this).B0 != null) {
                    if (((com.niming.weipa.base.a) c.this).w0 == 1) {
                        ((BaseLouFengFragment) c.this).B0.replaceAll(a2);
                    } else {
                        ((BaseLouFengFragment) c.this).B0.addAll(a2);
                        if (k0.a((Collection) a2)) {
                            c cVar = c.this;
                            ((com.niming.weipa.base.a) cVar).w0--;
                        }
                    }
                } else {
                    return;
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

    public View a(int i) {
        if (this.D0 == null) {
            this.D0 = new HashMap();
        }
        View view = (View) this.D0.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.D0.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.weipa.base.a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        v();
    }

    @Override // com.niming.weipa.ui.profile.profile_home.BaseLouFengFragment
    protected void t() {
        com.niming.weipa.e.c.b().f(this.w0, new b());
    }

    public void v() {
        HashMap hashMap = this.D0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.weipa.ui.profile.profile_home.BaseLouFengFragment
    protected void a(int i, int i2, int i3) {
        LouFengDetailActivity.a aVar = LouFengDetailActivity.s0;
        Activity activity = this.q0;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        i adapter = this.B0;
        Intrinsics.checkExpressionValueIsNotNull(adapter, "adapter");
        FloorListModel floorListModel = adapter.getData().get(i);
        Intrinsics.checkExpressionValueIsNotNull(floorListModel, "adapter.data[position]");
        aVar.a(activity, floorListModel.getId());
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void a(@NotNull ProfileAdapterChangeEvent event) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        if (event.getIndex() == 3 && !event.getLike().booleanValue()) {
            t();
        }
    }
}

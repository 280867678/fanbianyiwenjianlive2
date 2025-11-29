package com.niming.weipa.p274ui.profile;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import androidx.core.app.NotificationCompat;
import com.alipay.sdk.util.C1496j;
import com.blankj.utilcode.util.ObjectUtils;
import com.lzy.okgo.model.Progress;
import com.niming.framework.net.Result;
import com.niming.framework.p267a.JSONUtil;
import com.niming.weipa.model.FloorListModel;
import com.niming.weipa.model.ProfileAdapterChangeEvent;
import com.niming.weipa.p272d.AbsHttpCallback;
import com.niming.weipa.p272d.HttpHelper2;
import com.niming.weipa.p274ui.focus_on.activity.LouFengDetailActivity;
import com.niming.weipa.p274ui.focus_on.adapter.FloorListAdapter;
import com.niming.weipa.p274ui.profile.profile_home.BaseLouFengFragment;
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
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0014J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J \u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0014¨\u0006\u000e"}, m3936d2 = {"Lcom/niming/weipa/ui/profile/ProfileBuyLouFengFragment;", "Lcom/niming/weipa/ui/profile/profile_home/BaseLouFengFragment;", "()V", "getVideoInfo", "", "onProfileAdapterChangeEvent", NotificationCompat.f2834ag, "Lcom/niming/weipa/model/ProfileAdapterChangeEvent;", "onVideoItemClick", "position", "", Progress.TAG, "id", "Companion", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.profile.c  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class ProfileBuyLouFengFragment extends BaseLouFengFragment {

    /* renamed from: j */
    public static final C5223a f28262j = new C5223a(null);

    /* renamed from: m */
    private HashMap f28263m;

    /* renamed from: a */
    public View m7429a(int i) {
        if (this.f28263m == null) {
            this.f28263m = new HashMap();
        }
        View view = (View) this.f28263m.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f28263m.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.weipa.base.AbstractC4808a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        m7423t();
    }

    /* renamed from: t */
    public void m7423t() {
        HashMap hashMap = this.f28263m;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* compiled from: ProfileBuyLouFengFragment.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, m3936d2 = {"Lcom/niming/weipa/ui/profile/ProfileBuyLouFengFragment$Companion;", "", "()V", "newInstance", "Lcom/niming/weipa/ui/profile/ProfileBuyLouFengFragment;", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.c$a */
    /* loaded from: classes2.dex */
    public static final class C5223a {
        private C5223a() {
        }

        public /* synthetic */ C5223a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final ProfileBuyLouFengFragment m7422a() {
            Bundle bundle = new Bundle();
            ProfileBuyLouFengFragment cVar = new ProfileBuyLouFengFragment();
            cVar.setArguments(bundle);
            return cVar;
        }
    }

    /* compiled from: ProfileBuyLouFengFragment.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3936d2 = {"com/niming/weipa/ui/profile/ProfileBuyLouFengFragment$getVideoInfo$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1496j.f10018c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.c$b */
    /* loaded from: classes2.dex */
    public static final class C5224b extends AbsHttpCallback {
        C5224b() {
        }

        @Override // com.niming.weipa.p272d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List b = JSONUtil.m9778b(result.getDataStr("data"), FloorListModel.class);
                if (b != null && ProfileBuyLouFengFragment.this.f28304k != null) {
                    if (ProfileBuyLouFengFragment.this.f26886h == 1) {
                        ProfileBuyLouFengFragment.this.f28304k.replaceAll(b);
                    } else {
                        ProfileBuyLouFengFragment.this.f28304k.addAll(b);
                        if (ObjectUtils.m27083a((Collection) b)) {
                            ProfileBuyLouFengFragment cVar = ProfileBuyLouFengFragment.this;
                            cVar.f26886h--;
                        }
                    }
                } else {
                    return;
                }
            }
            ProfileBuyLouFengFragment.this.setStatusComplete();
            if (ProfileBuyLouFengFragment.this.refreshLayout != null) {
                ProfileBuyLouFengFragment.this.refreshLayout.mo5905q();
                ProfileBuyLouFengFragment.this.refreshLayout.mo5907p();
            }
        }
    }

    @Override // com.niming.weipa.p274ui.profile.profile_home.BaseLouFengFragment
    /* renamed from: s */
    protected void mo7336s() {
        HttpHelper2.m8877a().m8792v(this.f26886h, new C5224b());
    }

    @Override // com.niming.weipa.p274ui.profile.profile_home.BaseLouFengFragment
    /* renamed from: a */
    protected void mo7340a(int i, int i2, int i3) {
        LouFengDetailActivity.C4993a aVar = LouFengDetailActivity.f27489a;
        Activity activity = this.f26512c;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        FloorListAdapter adapter = this.f28304k;
        Intrinsics.checkExpressionValueIsNotNull(adapter, "adapter");
        FloorListModel floorListModel = adapter.getData().get(i);
        Intrinsics.checkExpressionValueIsNotNull(floorListModel, "adapter.data[position]");
        aVar.m8386a(activity, floorListModel.getId());
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    /* renamed from: a */
    public final void m7428a(@NotNull ProfileAdapterChangeEvent event) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        if (event.getIndex() == 3 && !event.getLike().booleanValue()) {
            mo7336s();
        }
    }
}

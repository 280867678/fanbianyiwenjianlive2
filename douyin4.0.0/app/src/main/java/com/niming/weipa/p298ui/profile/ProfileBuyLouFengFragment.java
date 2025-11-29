package com.niming.weipa.p298ui.profile;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import androidx.core.app.NotificationCompat;
import com.alipay.sdk.util.C1708j;
import com.blankj.utilcode.util.ObjectUtils;
import com.lzy.okgo.model.Progress;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.JSONUtil;
import com.niming.weipa.model.FloorListModel;
import com.niming.weipa.model.ProfileAdapterChangeEvent;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.focus_on.activity.LouFengDetailActivity;
import com.niming.weipa.p298ui.focus_on.adapter.FloorListAdapter;
import com.niming.weipa.p298ui.profile.profile_home.BaseLouFengFragment;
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
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0014J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J \u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0014¨\u0006\u000e"}, m3940d2 = {"Lcom/niming/weipa/ui/profile/ProfileBuyLouFengFragment;", "Lcom/niming/weipa/ui/profile/profile_home/BaseLouFengFragment;", "()V", "getVideoInfo", "", "onProfileAdapterChangeEvent", NotificationCompat.f4165ai, "Lcom/niming/weipa/model/ProfileAdapterChangeEvent;", "onVideoItemClick", "position", "", Progress.TAG, "id", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.profile.c  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class ProfileBuyLouFengFragment extends BaseLouFengFragment {

    /* renamed from: j */
    public static final C6056a f31353j = new C6056a(null);

    /* renamed from: m */
    private HashMap f31354m;

    /* renamed from: a */
    public View m8294a(int i) {
        if (this.f31354m == null) {
            this.f31354m = new HashMap();
        }
        View view = (View) this.f31354m.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f31354m.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.weipa.base.AbstractC5212a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        m8288s();
    }

    /* renamed from: s */
    public void m8288s() {
        HashMap hashMap = this.f31354m;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* compiled from: ProfileBuyLouFengFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, m3940d2 = {"Lcom/niming/weipa/ui/profile/ProfileBuyLouFengFragment$Companion;", "", "()V", "newInstance", "Lcom/niming/weipa/ui/profile/ProfileBuyLouFengFragment;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.c$a */
    /* loaded from: classes2.dex */
    public static final class C6056a {
        private C6056a() {
        }

        public /* synthetic */ C6056a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final ProfileBuyLouFengFragment m8287a() {
            Bundle bundle = new Bundle();
            ProfileBuyLouFengFragment cVar = new ProfileBuyLouFengFragment();
            cVar.setArguments(bundle);
            return cVar;
        }
    }

    /* compiled from: ProfileBuyLouFengFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/profile/ProfileBuyLouFengFragment$getVideoInfo$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.c$b */
    /* loaded from: classes2.dex */
    public static final class C6057b extends AbsHttpCallback {
        C6057b() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List b = JSONUtil.m12168b(result.getDataStr("data"), FloorListModel.class);
                if (b != null && ProfileBuyLouFengFragment.this.f31418k != null) {
                    if (ProfileBuyLouFengFragment.this.f29122h == 1) {
                        ProfileBuyLouFengFragment.this.f31418k.replaceAll(b);
                    } else {
                        ProfileBuyLouFengFragment.this.f31418k.addAll(b);
                        if (ObjectUtils.m30709a((Collection) b)) {
                            ProfileBuyLouFengFragment cVar = ProfileBuyLouFengFragment.this;
                            cVar.f29122h--;
                        }
                    }
                } else {
                    return;
                }
            }
            ProfileBuyLouFengFragment.this.setStatusComplete();
            if (ProfileBuyLouFengFragment.this.refreshLayout != null) {
                ProfileBuyLouFengFragment.this.refreshLayout.mo5826q();
                ProfileBuyLouFengFragment.this.refreshLayout.mo5828p();
            }
        }
    }

    @Override // com.niming.weipa.p298ui.profile.profile_home.BaseLouFengFragment
    /* renamed from: r */
    protected void mo8168r() {
        HttpHelper2.m11293a().m11303G(this.f29122h, new C6057b());
    }

    @Override // com.niming.weipa.p298ui.profile.profile_home.BaseLouFengFragment
    /* renamed from: a */
    protected void mo8172a(int i, int i2, int i3) {
        LouFengDetailActivity.C5519a aVar = LouFengDetailActivity.f29955a;
        Activity activity = this.f28719c;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        FloorListAdapter adapter = this.f31418k;
        Intrinsics.checkExpressionValueIsNotNull(adapter, "adapter");
        FloorListModel floorListModel = adapter.getData().get(i);
        Intrinsics.checkExpressionValueIsNotNull(floorListModel, "adapter.data[position]");
        aVar.m10334a(activity, floorListModel.getId());
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    /* renamed from: a */
    public final void m8293a(@NotNull ProfileAdapterChangeEvent event) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        if (event.getIndex() == 3 && !event.getLike().booleanValue()) {
            mo8168r();
        }
    }
}

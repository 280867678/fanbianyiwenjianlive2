package com.niming.weipa.p298ui.focus_on;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.alipay.sdk.util.C1708j;
import com.blankj.utilcode.util.ObjectUtils;
import com.lzy.okgo.model.Progress;
import com.niming.baseadapter.BaseEmptyAdapter;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.JSONUtil;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.hot_video.activity.VideoListActivity;
import com.niming.weipa.p298ui.profile.profile_home.BaseShortVideoFragment;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MoreShortVideoFragment.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0014J \u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0014¨\u0006\u000b"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/MoreShortVideoFragment;", "Lcom/niming/weipa/ui/profile/profile_home/BaseShortVideoFragment;", "()V", "getVideoInfo", "", "onVideoItemClick", "position", "", Progress.TAG, "id", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.v  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class MoreShortVideoFragment extends BaseShortVideoFragment {

    /* renamed from: j */
    public static final C5664a f30294j = new C5664a(null);

    /* renamed from: m */
    private HashMap f30295m;

    /* renamed from: a */
    public View m9729a(int i) {
        if (this.f30295m == null) {
            this.f30295m = new HashMap();
        }
        View view = (View) this.f30295m.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f30295m.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.weipa.base.AbstractC5212a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        m9724t();
    }

    /* renamed from: t */
    public void m9724t() {
        HashMap hashMap = this.f30295m;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* compiled from: MoreShortVideoFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/MoreShortVideoFragment$Companion;", "", "()V", "newInstance", "Lcom/niming/weipa/ui/focus_on/MoreShortVideoFragment;", "targetId", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.v$a */
    /* loaded from: classes2.dex */
    public static final class C5664a {
        private C5664a() {
        }

        public /* synthetic */ C5664a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final MoreShortVideoFragment m9723a(@NotNull String targetId) {
            Intrinsics.checkParameterIsNotNull(targetId, "targetId");
            Bundle bundle = new Bundle();
            bundle.putString("targetId", targetId);
            MoreShortVideoFragment vVar = new MoreShortVideoFragment();
            vVar.setArguments(bundle);
            return vVar;
        }
    }

    @Override // com.niming.weipa.p298ui.profile.profile_home.BaseShortVideoFragment
    /* renamed from: a */
    protected void mo8018a(int i, int i2, int i3) {
        Context context = getContext();
        BaseEmptyAdapter adapter = this.f31424k;
        Intrinsics.checkExpressionValueIsNotNull(adapter, "adapter");
        String targetId = this.f31425l;
        Intrinsics.checkExpressionValueIsNotNull(targetId, "targetId");
        VideoListActivity.m9160a(context, (ArrayList) adapter.getData(), Integer.parseInt(targetId), i, this.f29122h + 1);
    }

    /* compiled from: MoreShortVideoFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/focus_on/MoreShortVideoFragment$getVideoInfo$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.v$b */
    /* loaded from: classes2.dex */
    public static final class C5665b extends AbsHttpCallback {
        C5665b() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List b = JSONUtil.m12168b(result.getData(), VideoInfo2.class);
                if (b == null) {
                    return;
                }
                if (MoreShortVideoFragment.this.f29122h == 1) {
                    MoreShortVideoFragment.this.f31424k.replaceAll(b);
                } else {
                    MoreShortVideoFragment.this.f31424k.addAll(b);
                    if (ObjectUtils.m30709a((Collection) b)) {
                        MoreShortVideoFragment vVar = MoreShortVideoFragment.this;
                        vVar.f29122h--;
                    }
                }
            }
            MoreShortVideoFragment.this.setStatusComplete();
            if (MoreShortVideoFragment.this.refreshLayout != null) {
                MoreShortVideoFragment.this.refreshLayout.mo5826q();
                MoreShortVideoFragment.this.refreshLayout.mo5828p();
            }
        }
    }

    @Override // com.niming.weipa.p298ui.profile.profile_home.BaseShortVideoFragment
    /* renamed from: s */
    protected void mo8014s() {
        HttpHelper2 a = HttpHelper2.m11293a();
        int i = this.f29122h;
        String targetId = this.f31425l;
        Intrinsics.checkExpressionValueIsNotNull(targetId, "targetId");
        a.m11215f(i, Integer.parseInt(targetId), new C5665b());
    }
}

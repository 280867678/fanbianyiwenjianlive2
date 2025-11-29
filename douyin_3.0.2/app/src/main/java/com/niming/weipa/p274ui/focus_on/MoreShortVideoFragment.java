package com.niming.weipa.p274ui.focus_on;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.alipay.sdk.util.C1496j;
import com.blankj.utilcode.util.ObjectUtils;
import com.lzy.okgo.model.Progress;
import com.niming.baseadapter.BaseEmptyAdapter;
import com.niming.framework.net.Result;
import com.niming.framework.p267a.JSONUtil;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p272d.AbsHttpCallback;
import com.niming.weipa.p272d.HttpHelper2;
import com.niming.weipa.p274ui.hot_video.activity.VideoListActivity;
import com.niming.weipa.p274ui.profile.profile_home.BaseShortVideoFragment;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MoreShortVideoFragment.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0014J \u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0014¨\u0006\u000b"}, m3936d2 = {"Lcom/niming/weipa/ui/focus_on/MoreShortVideoFragment;", "Lcom/niming/weipa/ui/profile/profile_home/BaseShortVideoFragment;", "()V", "getVideoInfo", "", "onVideoItemClick", "position", "", Progress.TAG, "id", "Companion", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.j  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class MoreShortVideoFragment extends BaseShortVideoFragment {

    /* renamed from: j */
    public static final C5041a f27595j = new C5041a(null);

    /* renamed from: m */
    private HashMap f27596m;

    /* renamed from: a */
    public View m8200a(int i) {
        if (this.f27596m == null) {
            this.f27596m = new HashMap();
        }
        View view = (View) this.f27596m.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f27596m.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.weipa.base.AbstractC4808a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        m8195t();
    }

    /* renamed from: t */
    public void m8195t() {
        HashMap hashMap = this.f27596m;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* compiled from: MoreShortVideoFragment.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, m3936d2 = {"Lcom/niming/weipa/ui/focus_on/MoreShortVideoFragment$Companion;", "", "()V", "newInstance", "Lcom/niming/weipa/ui/focus_on/MoreShortVideoFragment;", "targetId", "", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.j$a */
    /* loaded from: classes2.dex */
    public static final class C5041a {
        private C5041a() {
        }

        public /* synthetic */ C5041a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final MoreShortVideoFragment m8194a(@NotNull String targetId) {
            Intrinsics.checkParameterIsNotNull(targetId, "targetId");
            Bundle bundle = new Bundle();
            bundle.putString("targetId", targetId);
            MoreShortVideoFragment jVar = new MoreShortVideoFragment();
            jVar.setArguments(bundle);
            return jVar;
        }
    }

    @Override // com.niming.weipa.p274ui.profile.profile_home.BaseShortVideoFragment
    /* renamed from: a */
    protected void mo7219a(int i, int i2, int i3) {
        Context context = getContext();
        BaseEmptyAdapter adapter = this.f28310k;
        Intrinsics.checkExpressionValueIsNotNull(adapter, "adapter");
        String targetId = this.f28311l;
        Intrinsics.checkExpressionValueIsNotNull(targetId, "targetId");
        VideoListActivity.m8045a(context, (ArrayList) adapter.getData(), Integer.parseInt(targetId), i, this.f26886h + 1);
    }

    /* compiled from: MoreShortVideoFragment.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3936d2 = {"com/niming/weipa/ui/focus_on/MoreShortVideoFragment$getVideoInfo$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1496j.f10018c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.j$b */
    /* loaded from: classes2.dex */
    public static final class C5042b extends AbsHttpCallback {
        C5042b() {
        }

        @Override // com.niming.weipa.p272d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List b = JSONUtil.m9778b(result.getData(), VideoInfo2.class);
                if (b == null) {
                    return;
                }
                if (MoreShortVideoFragment.this.f26886h == 1) {
                    MoreShortVideoFragment.this.f28310k.replaceAll(b);
                } else {
                    MoreShortVideoFragment.this.f28310k.addAll(b);
                    if (ObjectUtils.m27083a((Collection) b)) {
                        MoreShortVideoFragment jVar = MoreShortVideoFragment.this;
                        jVar.f26886h--;
                    }
                }
            }
            MoreShortVideoFragment.this.setStatusComplete();
            if (MoreShortVideoFragment.this.refreshLayout != null) {
                MoreShortVideoFragment.this.refreshLayout.mo5905q();
                MoreShortVideoFragment.this.refreshLayout.mo5907p();
            }
        }
    }

    @Override // com.niming.weipa.p274ui.profile.profile_home.BaseShortVideoFragment
    /* renamed from: s */
    protected void mo7215s() {
        HttpHelper2 a = HttpHelper2.m8877a();
        int i = this.f26886h;
        String targetId = this.f28311l;
        Intrinsics.checkExpressionValueIsNotNull(targetId, "targetId");
        a.m8851c(i, Integer.parseInt(targetId), new C5042b());
    }
}

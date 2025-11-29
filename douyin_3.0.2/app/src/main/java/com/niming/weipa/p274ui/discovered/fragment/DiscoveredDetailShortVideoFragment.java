package com.niming.weipa.p274ui.discovered.fragment;

import android.app.Activity;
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
import org.jetbrains.annotations.Nullable;

/* compiled from: DiscoveredDetailShortVideoFragment.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0014J \u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0014¨\u0006\u000b"}, m3936d2 = {"Lcom/niming/weipa/ui/discovered/fragment/DiscoveredDetailShortVideoFragment;", "Lcom/niming/weipa/ui/profile/profile_home/BaseShortVideoFragment;", "()V", "getVideoInfo", "", "onVideoItemClick", "position", "", Progress.TAG, "id", "Companion", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.discovered.b.b  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class DiscoveredDetailShortVideoFragment extends BaseShortVideoFragment {

    /* renamed from: j */
    public static final C4888a f27157j = new C4888a(null);

    /* renamed from: m */
    private HashMap f27158m;

    /* renamed from: a */
    public View m8689a(int i) {
        if (this.f27158m == null) {
            this.f27158m = new HashMap();
        }
        View view = (View) this.f27158m.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f27158m.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.weipa.base.AbstractC4808a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        m8684t();
    }

    /* renamed from: t */
    public void m8684t() {
        HashMap hashMap = this.f27158m;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* compiled from: DiscoveredDetailShortVideoFragment.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¨\u0006\u0007"}, m3936d2 = {"Lcom/niming/weipa/ui/discovered/fragment/DiscoveredDetailShortVideoFragment$Companion;", "", "()V", "newInstance", "Lcom/niming/weipa/ui/discovered/fragment/DiscoveredDetailShortVideoFragment;", "targetId", "", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.discovered.b.b$a */
    /* loaded from: classes2.dex */
    public static final class C4888a {
        private C4888a() {
        }

        public /* synthetic */ C4888a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final DiscoveredDetailShortVideoFragment m8683a(@Nullable String str) {
            Bundle bundle = new Bundle();
            DiscoveredDetailShortVideoFragment bVar = new DiscoveredDetailShortVideoFragment();
            bundle.putString("targetId", str);
            bVar.setArguments(bundle);
            return bVar;
        }
    }

    @Override // com.niming.weipa.p274ui.profile.profile_home.BaseShortVideoFragment
    /* renamed from: a */
    protected void mo7219a(int i, int i2, int i3) {
        Activity activity = this.f26512c;
        BaseEmptyAdapter adapter = this.f28310k;
        Intrinsics.checkExpressionValueIsNotNull(adapter, "adapter");
        ArrayList arrayList = (ArrayList) adapter.getData();
        int i4 = this.f26886h + 1;
        String targetId = this.f28311l;
        Intrinsics.checkExpressionValueIsNotNull(targetId, "targetId");
        VideoListActivity.m8037b(activity, arrayList, i, i4, Integer.parseInt(targetId), 14);
    }

    /* compiled from: DiscoveredDetailShortVideoFragment.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3936d2 = {"com/niming/weipa/ui/discovered/fragment/DiscoveredDetailShortVideoFragment$getVideoInfo$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1496j.f10018c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.discovered.b.b$b */
    /* loaded from: classes2.dex */
    public static final class C4889b extends AbsHttpCallback {
        C4889b() {
        }

        @Override // com.niming.weipa.p272d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List b = JSONUtil.m9778b(result.getData(), VideoInfo2.class);
                if (b == null) {
                    return;
                }
                if (DiscoveredDetailShortVideoFragment.this.f26886h == 1) {
                    DiscoveredDetailShortVideoFragment.this.f28310k.replaceAll(b);
                } else {
                    DiscoveredDetailShortVideoFragment.this.f28310k.addAll(b);
                    if (ObjectUtils.m27083a((Collection) b)) {
                        DiscoveredDetailShortVideoFragment bVar = DiscoveredDetailShortVideoFragment.this;
                        bVar.f26886h--;
                    }
                }
            }
            DiscoveredDetailShortVideoFragment.this.setStatusComplete();
            if (DiscoveredDetailShortVideoFragment.this.refreshLayout != null) {
                DiscoveredDetailShortVideoFragment.this.refreshLayout.mo5905q();
                DiscoveredDetailShortVideoFragment.this.refreshLayout.mo5907p();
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
        a.m8876a(i, Integer.parseInt(targetId), new C4889b());
    }
}

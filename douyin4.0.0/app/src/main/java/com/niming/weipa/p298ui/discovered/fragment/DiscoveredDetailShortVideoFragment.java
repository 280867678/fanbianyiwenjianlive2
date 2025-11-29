package com.niming.weipa.p298ui.discovered.fragment;

import android.app.Activity;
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
import org.jetbrains.annotations.Nullable;

/* compiled from: DiscoveredDetailShortVideoFragment.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u000e\u001a\u00020\u000fH\u0014J\b\u0010\u0010\u001a\u00020\u000fH\u0016J \u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0013H\u0014R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u0017"}, m3940d2 = {"Lcom/niming/weipa/ui/discovered/fragment/DiscoveredDetailShortVideoFragment;", "Lcom/niming/weipa/ui/profile/profile_home/BaseShortVideoFragment;", "()V", "absHttpCallback", "Lcom/niming/weipa/net/AbsHttpCallback;", "getAbsHttpCallback", "()Lcom/niming/weipa/net/AbsHttpCallback;", "setAbsHttpCallback", "(Lcom/niming/weipa/net/AbsHttpCallback;)V", "isHot", "", "()Ljava/lang/String;", "setHot", "(Ljava/lang/String;)V", "getVideoInfo", "", "init", "onVideoItemClick", "position", "", Progress.TAG, "id", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.discovered.b.d  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class DiscoveredDetailShortVideoFragment extends BaseShortVideoFragment {

    /* renamed from: j */
    public static final C5337a f29491j = new C5337a(null);
    @NotNull

    /* renamed from: m */
    private String f29492m = "hot";
    @NotNull

    /* renamed from: n */
    private AbsHttpCallback f29493n = new C5338b();

    /* renamed from: o */
    private HashMap f29494o;

    /* renamed from: a */
    public View m10916a(int i) {
        if (this.f29494o == null) {
            this.f29494o = new HashMap();
        }
        View view = (View) this.f29494o.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f29494o.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.weipa.base.AbstractC5212a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        m10908u();
    }

    /* renamed from: u */
    public void m10908u() {
        HashMap hashMap = this.f29494o;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @NotNull
    /* renamed from: Q_ */
    public final String m10917Q_() {
        return this.f29492m;
    }

    /* renamed from: b */
    public final void m10910b(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.f29492m = str;
    }

    /* compiled from: DiscoveredDetailShortVideoFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u0006¨\u0006\b"}, m3940d2 = {"Lcom/niming/weipa/ui/discovered/fragment/DiscoveredDetailShortVideoFragment$Companion;", "", "()V", "newInstance", "Lcom/niming/weipa/ui/discovered/fragment/DiscoveredDetailShortVideoFragment;", "targetId", "", "isHot", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.discovered.b.d$a */
    /* loaded from: classes2.dex */
    public static final class C5337a {
        private C5337a() {
        }

        public /* synthetic */ C5337a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final DiscoveredDetailShortVideoFragment m10907a(@Nullable String str, @NotNull String isHot) {
            Intrinsics.checkParameterIsNotNull(isHot, "isHot");
            Bundle bundle = new Bundle();
            DiscoveredDetailShortVideoFragment dVar = new DiscoveredDetailShortVideoFragment();
            bundle.putString("targetId", str);
            bundle.putString("isHot", isHot);
            dVar.setArguments(bundle);
            return dVar;
        }
    }

    @Override // com.niming.weipa.p298ui.profile.profile_home.BaseShortVideoFragment, com.niming.weipa.base.AbstractC5212a, com.niming.framework.base.IFragment
    /* renamed from: h */
    public void mo7810h() {
        super.mo7810h();
        if (getArguments() != null) {
            Bundle arguments = getArguments();
            if (arguments == null) {
                Intrinsics.throwNpe();
            }
            this.f29492m = arguments.getString("isHot").toString();
        }
    }

    @Override // com.niming.weipa.p298ui.profile.profile_home.BaseShortVideoFragment
    /* renamed from: a */
    protected void mo8018a(int i, int i2, int i3) {
        if (Intrinsics.areEqual(this.f29492m, "hot")) {
            Activity activity = this.f28719c;
            BaseEmptyAdapter adapter = this.f31424k;
            Intrinsics.checkExpressionValueIsNotNull(adapter, "adapter");
            ArrayList arrayList = (ArrayList) adapter.getData();
            int i4 = this.f29122h + 1;
            String targetId = this.f31425l;
            Intrinsics.checkExpressionValueIsNotNull(targetId, "targetId");
            VideoListActivity.m9152b(activity, arrayList, i, i4, Integer.parseInt(targetId), 14);
        } else if (Intrinsics.areEqual(this.f29492m, "latest")) {
            Activity activity2 = this.f28719c;
            BaseEmptyAdapter adapter2 = this.f31424k;
            Intrinsics.checkExpressionValueIsNotNull(adapter2, "adapter");
            ArrayList arrayList2 = (ArrayList) adapter2.getData();
            int i5 = this.f29122h + 1;
            String targetId2 = this.f31425l;
            Intrinsics.checkExpressionValueIsNotNull(targetId2, "targetId");
            VideoListActivity.m9152b(activity2, arrayList2, i, i5, Integer.parseInt(targetId2), 17);
        } else {
            Activity activity3 = this.f28719c;
            BaseEmptyAdapter adapter3 = this.f31424k;
            Intrinsics.checkExpressionValueIsNotNull(adapter3, "adapter");
            ArrayList arrayList3 = (ArrayList) adapter3.getData();
            int i6 = this.f29122h + 1;
            String targetId3 = this.f31425l;
            Intrinsics.checkExpressionValueIsNotNull(targetId3, "targetId");
            VideoListActivity.m9152b(activity3, arrayList3, i, i6, Integer.parseInt(targetId3), 18);
        }
    }

    @Override // com.niming.weipa.p298ui.profile.profile_home.BaseShortVideoFragment
    /* renamed from: s */
    protected void mo8014s() {
        if (Intrinsics.areEqual(this.f29492m, "hot")) {
            HttpHelper2 a = HttpHelper2.m11293a();
            int i = this.f29122h;
            String targetId = this.f31425l;
            Intrinsics.checkExpressionValueIsNotNull(targetId, "targetId");
            a.m11242c(i, Integer.parseInt(targetId), this.f29493n);
        } else if (Intrinsics.areEqual(this.f29492m, "latest")) {
            HttpHelper2 a2 = HttpHelper2.m11293a();
            int i2 = this.f29122h;
            String targetId2 = this.f31425l;
            Intrinsics.checkExpressionValueIsNotNull(targetId2, "targetId");
            a2.m11291a(i2, Integer.parseInt(targetId2), this.f29493n);
        } else {
            HttpHelper2 a3 = HttpHelper2.m11293a();
            int i3 = this.f29122h;
            String targetId3 = this.f31425l;
            Intrinsics.checkExpressionValueIsNotNull(targetId3, "targetId");
            a3.m11256b(i3, Integer.parseInt(targetId3), this.f29493n);
        }
    }

    /* compiled from: DiscoveredDetailShortVideoFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/discovered/fragment/DiscoveredDetailShortVideoFragment$absHttpCallback$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.discovered.b.d$b */
    /* loaded from: classes2.dex */
    public static final class C5338b extends AbsHttpCallback {
        C5338b() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List b = JSONUtil.m12168b(result.getData(), VideoInfo2.class);
                if (b == null) {
                    return;
                }
                if (DiscoveredDetailShortVideoFragment.this.f29122h == 1) {
                    DiscoveredDetailShortVideoFragment.this.f31424k.replaceAll(b);
                } else {
                    DiscoveredDetailShortVideoFragment.this.f31424k.addAll(b);
                    if (ObjectUtils.m30709a((Collection) b)) {
                        DiscoveredDetailShortVideoFragment dVar = DiscoveredDetailShortVideoFragment.this;
                        dVar.f29122h--;
                    }
                }
            }
            DiscoveredDetailShortVideoFragment.this.setStatusComplete();
            if (DiscoveredDetailShortVideoFragment.this.refreshLayout != null) {
                DiscoveredDetailShortVideoFragment.this.refreshLayout.mo5826q();
                DiscoveredDetailShortVideoFragment.this.refreshLayout.mo5828p();
            }
        }
    }

    /* renamed from: a */
    public final void m10915a(@NotNull AbsHttpCallback aVar) {
        Intrinsics.checkParameterIsNotNull(aVar, "<set-?>");
        this.f29493n = aVar;
    }

    @NotNull
    /* renamed from: t */
    public final AbsHttpCallback m10909t() {
        return this.f29493n;
    }
}

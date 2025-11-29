package com.niming.weipa.p274ui.focus_on;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.alipay.sdk.util.C1496j;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.lzy.okgo.model.Progress;
import com.niming.baseadapter.BaseEmptyAdapter;
import com.niming.framework.net.Result;
import com.niming.framework.p267a.JSONUtil;
import com.niming.weipa.model.NoticeEvent;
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
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;

/* compiled from: FocusOnChildShortVideoFragment.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0014J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J \u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0014J\u0006\u0010\r\u001a\u00020\u0004¨\u0006\u000f"}, m3936d2 = {"Lcom/niming/weipa/ui/focus_on/FocusOnChildShortVideoFragment;", "Lcom/niming/weipa/ui/profile/profile_home/BaseShortVideoFragment;", "()V", "getVideoInfo", "", "onNoticeEvent", "notice", "Lcom/niming/weipa/model/NoticeEvent;", "onVideoItemClick", "position", "", Progress.TAG, "id", "updateVideoInfo", "Companion", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.c  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class FocusOnChildShortVideoFragment extends BaseShortVideoFragment {

    /* renamed from: j */
    public static final C5016a f27531j = new C5016a(null);

    /* renamed from: m */
    private HashMap f27532m;

    /* renamed from: a */
    public View m8338a(int i) {
        if (this.f27532m == null) {
            this.f27532m = new HashMap();
        }
        View view = (View) this.f27532m.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f27532m.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.weipa.base.AbstractC4808a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        m8331u();
    }

    /* renamed from: u */
    public void m8331u() {
        HashMap hashMap = this.f27532m;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* compiled from: FocusOnChildShortVideoFragment.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, m3936d2 = {"Lcom/niming/weipa/ui/focus_on/FocusOnChildShortVideoFragment$Companion;", "", "()V", "newInstance", "Lcom/niming/weipa/ui/focus_on/FocusOnChildShortVideoFragment;", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.c$a */
    /* loaded from: classes2.dex */
    public static final class C5016a {
        private C5016a() {
        }

        public /* synthetic */ C5016a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final FocusOnChildShortVideoFragment m8330a() {
            Bundle bundle = new Bundle();
            FocusOnChildShortVideoFragment cVar = new FocusOnChildShortVideoFragment();
            cVar.setArguments(bundle);
            return cVar;
        }
    }

    @Override // com.niming.weipa.p274ui.profile.profile_home.BaseShortVideoFragment
    /* renamed from: a */
    protected void mo7219a(int i, int i2, int i3) {
        Context context = getContext();
        BaseEmptyAdapter adapter = this.f28310k;
        Intrinsics.checkExpressionValueIsNotNull(adapter, "adapter");
        VideoListActivity.m8046a(context, (ArrayList) adapter.getData(), i, this.f26886h + 1);
    }

    /* compiled from: FocusOnChildShortVideoFragment.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3936d2 = {"com/niming/weipa/ui/focus_on/FocusOnChildShortVideoFragment$getVideoInfo$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1496j.f10018c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.c$b */
    /* loaded from: classes2.dex */
    public static final class C5017b extends AbsHttpCallback {
        C5017b() {
        }

        @Override // com.niming.weipa.p272d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List b = JSONUtil.m9778b(result.getData(), VideoInfo2.class);
                if (b == null) {
                    return;
                }
                if (FocusOnChildShortVideoFragment.this.f26886h == 1) {
                    FocusOnChildShortVideoFragment.this.f28310k.replaceAll(b);
                } else {
                    FocusOnChildShortVideoFragment.this.f28310k.addAll(b);
                    if (ObjectUtils.m27083a((Collection) b)) {
                        FocusOnChildShortVideoFragment cVar = FocusOnChildShortVideoFragment.this;
                        cVar.f26886h--;
                    }
                }
            }
            FocusOnChildShortVideoFragment.this.setStatusComplete();
            if (FocusOnChildShortVideoFragment.this.refreshLayout != null) {
                FocusOnChildShortVideoFragment.this.refreshLayout.mo5905q();
                FocusOnChildShortVideoFragment.this.refreshLayout.mo5907p();
            }
        }
    }

    @Override // com.niming.weipa.p274ui.profile.profile_home.BaseShortVideoFragment
    /* renamed from: s */
    protected void mo7215s() {
        HttpHelper2.m8877a().m8817k(this.f26886h, new C5017b());
    }

    /* renamed from: t */
    public final void m8332t() {
        mo7215s();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    /* renamed from: a */
    public final void m8337a(@NotNull NoticeEvent notice) {
        Intrinsics.checkParameterIsNotNull(notice, "notice");
        if (notice.isCode(1)) {
            Object data = notice.getData();
            if (data == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
            } else if (((Integer) data).intValue() != 1 && this.recyclerView != null) {
                LogUtils.m27672b("BaseSearchVideoFragment", "FocusOnChildShortVideoFragment recycledViewPool.clear");
                RecyclerView recyclerView = this.recyclerView;
                Intrinsics.checkExpressionValueIsNotNull(recyclerView, "recyclerView");
                recyclerView.getRecycledViewPool().m32715a();
            }
        }
    }
}

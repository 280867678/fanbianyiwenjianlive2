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
import com.niming.weipa.p274ui.focus_on.activity.VideoDetailActivity;
import com.niming.weipa.p274ui.profile.profile_home.BaseLongVideoFragment;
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

/* compiled from: FocusOnChildLongVideoFragment.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0014J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J \u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0014J\u0006\u0010\r\u001a\u00020\u0004¨\u0006\u000f"}, m3936d2 = {"Lcom/niming/weipa/ui/focus_on/FocusOnChildLongVideoFragment;", "Lcom/niming/weipa/ui/profile/profile_home/BaseLongVideoFragment;", "()V", "getVideoInfo", "", "onNoticeEvent", "notice", "Lcom/niming/weipa/model/NoticeEvent;", "onVideoItemClick", "position", "", Progress.TAG, "id", "updateVideoInfo", "Companion", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.b  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class FocusOnChildLongVideoFragment extends BaseLongVideoFragment {

    /* renamed from: j */
    public static final C5014a f27528j = new C5014a(null);

    /* renamed from: m */
    private HashMap f27529m;

    /* renamed from: a */
    public View m8347a(int i) {
        if (this.f27529m == null) {
            this.f27529m = new HashMap();
        }
        View view = (View) this.f27529m.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f27529m.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.weipa.base.AbstractC4808a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        m8340w();
    }

    /* renamed from: w */
    public void m8340w() {
        HashMap hashMap = this.f27529m;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* compiled from: FocusOnChildLongVideoFragment.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, m3936d2 = {"Lcom/niming/weipa/ui/focus_on/FocusOnChildLongVideoFragment$Companion;", "", "()V", "newInstance", "Lcom/niming/weipa/ui/focus_on/FocusOnChildLongVideoFragment;", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.b$a */
    /* loaded from: classes2.dex */
    public static final class C5014a {
        private C5014a() {
        }

        public /* synthetic */ C5014a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final FocusOnChildLongVideoFragment m8339a() {
            Bundle bundle = new Bundle();
            FocusOnChildLongVideoFragment bVar = new FocusOnChildLongVideoFragment();
            bVar.setArguments(bundle);
            return bVar;
        }
    }

    @Override // com.niming.weipa.p274ui.profile.profile_home.BaseLongVideoFragment
    /* renamed from: a */
    protected void mo6939a(int i, int i2, int i3) {
        VideoDetailActivity.C5001a aVar = VideoDetailActivity.f27502c;
        Context context = getContext();
        if (context == null) {
            Intrinsics.throwNpe();
        }
        Intrinsics.checkExpressionValueIsNotNull(context, "context!!");
        BaseEmptyAdapter adapter = this.f28298k;
        Intrinsics.checkExpressionValueIsNotNull(adapter, "adapter");
        Object obj = adapter.getData().get(i);
        if (obj != null) {
            aVar.m8349a(context, (VideoInfo2) obj);
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.model.VideoInfo2");
    }

    /* compiled from: FocusOnChildLongVideoFragment.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3936d2 = {"com/niming/weipa/ui/focus_on/FocusOnChildLongVideoFragment$getVideoInfo$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1496j.f10018c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.b$b */
    /* loaded from: classes2.dex */
    public static final class C5015b extends AbsHttpCallback {
        C5015b() {
        }

        @Override // com.niming.weipa.p272d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List b = JSONUtil.m9778b(result.getData(), VideoInfo2.class);
                if (b == null) {
                    return;
                }
                if (FocusOnChildLongVideoFragment.this.f26886h == 1) {
                    FocusOnChildLongVideoFragment.this.f28298k.replaceAll(b);
                } else {
                    FocusOnChildLongVideoFragment.this.f28298k.addAll(b);
                    if (ObjectUtils.m27083a((Collection) b)) {
                        FocusOnChildLongVideoFragment bVar = FocusOnChildLongVideoFragment.this;
                        bVar.f26886h--;
                    }
                }
            }
            FocusOnChildLongVideoFragment.this.setStatusComplete();
            if (FocusOnChildLongVideoFragment.this.refreshLayout != null) {
                FocusOnChildLongVideoFragment.this.refreshLayout.mo5905q();
                FocusOnChildLongVideoFragment.this.refreshLayout.mo5907p();
            }
        }
    }

    @Override // com.niming.weipa.p274ui.profile.profile_home.BaseLongVideoFragment
    /* renamed from: s */
    protected void mo7047s() {
        HttpHelper2.m8877a().m8820j(this.f26886h, new C5015b());
    }

    /* renamed from: v */
    public final void m8341v() {
        mo7047s();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    /* renamed from: a */
    public final void m8346a(@NotNull NoticeEvent notice) {
        Intrinsics.checkParameterIsNotNull(notice, "notice");
        if (notice.isCode(1)) {
            Object data = notice.getData();
            if (data == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
            } else if (((Integer) data).intValue() != 1 && this.recyclerView != null) {
                LogUtils.m27672b("BaseSearchVideoFragment", "FocusOnChildLongVideoFragment recycledViewPool.clear");
                RecyclerView recyclerView = this.recyclerView;
                Intrinsics.checkExpressionValueIsNotNull(recyclerView, "recyclerView");
                recyclerView.getRecycledViewPool().m32715a();
            }
        }
    }
}

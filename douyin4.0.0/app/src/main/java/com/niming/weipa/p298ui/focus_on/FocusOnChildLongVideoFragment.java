package com.niming.weipa.p298ui.focus_on;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.alipay.sdk.util.C1708j;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.lzy.okgo.model.Progress;
import com.niming.baseadapter.BaseEmptyAdapter;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.JSONUtil;
import com.niming.weipa.model.NoticeEvent;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.focus_on.activity.VideoDetailActivity;
import com.niming.weipa.p298ui.profile.profile_home.BaseLongVideoFragment;
import com.niming.weipa.p298ui.search.adapter.CommonLongVideoAdapter;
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
import org.jetbrains.annotations.Nullable;

/* compiled from: FocusOnChildLongVideoFragment.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0014J\b\u0010\u0006\u001a\u00020\u0007H\u0014J\b\u0010\b\u001a\u00020\u0007H\u0014J\u0012\u0010\t\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\u0010\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000eH\u0007J \u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0014J\u0006\u0010\u0014\u001a\u00020\u0007¨\u0006\u0016"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/FocusOnChildLongVideoFragment;", "Lcom/niming/weipa/ui/profile/profile_home/BaseLongVideoFragment;", "()V", "createAdapter", "Lcom/niming/baseadapter/BaseEmptyAdapter;", "Lcom/niming/weipa/model/VideoInfo2;", "getVideoInfo", "", "initRefreshLayout", "initView", "view", "Landroid/view/View;", "onNoticeEvent", "notice", "Lcom/niming/weipa/model/NoticeEvent;", "onVideoItemClick", "position", "", Progress.TAG, "id", "updateVideoInfo", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.i  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class FocusOnChildLongVideoFragment extends BaseLongVideoFragment {

    /* renamed from: j */
    public static final C5623a f30214j = new C5623a(null);

    /* renamed from: m */
    private HashMap f30215m;

    /* renamed from: a */
    public View m9902a(int i) {
        if (this.f30215m == null) {
            this.f30215m = new HashMap();
        }
        View view = (View) this.f30215m.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f30215m.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.weipa.base.AbstractC5212a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        m9895w();
    }

    /* renamed from: w */
    public void m9895w() {
        HashMap hashMap = this.f30215m;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* compiled from: FocusOnChildLongVideoFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/FocusOnChildLongVideoFragment$Companion;", "", "()V", "newInstance", "Lcom/niming/weipa/ui/focus_on/FocusOnChildLongVideoFragment;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.i$a */
    /* loaded from: classes2.dex */
    public static final class C5623a {
        private C5623a() {
        }

        public /* synthetic */ C5623a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final FocusOnChildLongVideoFragment m9894a() {
            Bundle bundle = new Bundle();
            FocusOnChildLongVideoFragment iVar = new FocusOnChildLongVideoFragment();
            iVar.setArguments(bundle);
            return iVar;
        }
    }

    @Override // com.niming.weipa.p298ui.profile.profile_home.BaseLongVideoFragment, com.niming.weipa.base.AbstractC5212a, com.niming.framework.base.IFragment
    /* renamed from: a */
    public void mo6934a(@Nullable View view) {
        super.mo6934a(view);
    }

    @Override // com.niming.weipa.p298ui.profile.profile_home.BaseLongVideoFragment
    /* renamed from: a */
    protected void mo7227a(int i, int i2, int i3) {
        VideoDetailActivity.C5539a aVar = VideoDetailActivity.f29995c;
        Context context = getContext();
        if (context == null) {
            Intrinsics.throwNpe();
        }
        Intrinsics.checkExpressionValueIsNotNull(context, "context!!");
        BaseEmptyAdapter adapter = this.f31412k;
        Intrinsics.checkExpressionValueIsNotNull(adapter, "adapter");
        Object obj = adapter.getData().get(i);
        if (obj != null) {
            VideoDetailActivity.C5539a.m10228a(aVar, context, (VideoInfo2) obj, 0, 4, null);
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.model.VideoInfo2");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.weipa.p298ui.profile.profile_home.BaseLongVideoFragment
    /* renamed from: r */
    public void mo8174r() {
        super.mo8174r();
    }

    /* compiled from: FocusOnChildLongVideoFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0014¨\u0006\u0007"}, m3940d2 = {"com/niming/weipa/ui/focus_on/FocusOnChildLongVideoFragment$getVideoInfo$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onFinish", "", "onSuccess", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.i$b */
    /* loaded from: classes2.dex */
    public static final class C5624b extends AbsHttpCallback {
        C5624b() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            List b;
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk() && (b = JSONUtil.m12168b(result.getData(), VideoInfo2.class)) != null) {
                if (FocusOnChildLongVideoFragment.this.f29122h == 1) {
                    FocusOnChildLongVideoFragment.this.f31412k.replaceAll(b);
                    return;
                }
                FocusOnChildLongVideoFragment.this.f31412k.addAll(b);
                if (ObjectUtils.m30709a((Collection) b)) {
                    FocusOnChildLongVideoFragment iVar = FocusOnChildLongVideoFragment.this;
                    iVar.f29122h--;
                }
            }
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback, com.lzy.okgo.p280b.AbsCallback, com.lzy.okgo.p280b.Callback
        public void onFinish() {
            super.onFinish();
            FocusOnChildLongVideoFragment.this.setStatusComplete();
            if (FocusOnChildLongVideoFragment.this.refreshLayout != null) {
                FocusOnChildLongVideoFragment.this.refreshLayout.mo5826q();
                FocusOnChildLongVideoFragment.this.refreshLayout.mo5828p();
            }
        }
    }

    @Override // com.niming.weipa.p298ui.profile.profile_home.BaseLongVideoFragment
    /* renamed from: s */
    protected void mo7385s() {
        HttpHelper2.m11293a().m11211f("1", this.f29122h, new C5624b());
    }

    /* renamed from: t */
    public final void m9896t() {
        mo7385s();
    }

    @Override // com.niming.weipa.p298ui.profile.profile_home.BaseLongVideoFragment
    @NotNull
    /* renamed from: u */
    protected BaseEmptyAdapter<VideoInfo2> mo7226u() {
        Activity activity = this.f28719c;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        return new CommonLongVideoAdapter(activity);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    /* renamed from: a */
    public final void m9901a(@NotNull NoticeEvent notice) {
        Intrinsics.checkParameterIsNotNull(notice, "notice");
        if (notice.isCode(1)) {
            Object data = notice.getData();
            if (data == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
            } else if (((Integer) data).intValue() != 1 && this.recyclerView != null) {
                LogUtils.m31414b("BaseSearchVideoFragment", "FocusOnChildLongVideoFragment recycledViewPool.clear");
                RecyclerView recyclerView = this.recyclerView;
                Intrinsics.checkExpressionValueIsNotNull(recyclerView, "recyclerView");
                recyclerView.getRecycledViewPool().m36711a();
            }
        }
    }
}

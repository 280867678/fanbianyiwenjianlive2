package com.niming.weipa.p298ui.focus_on;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.alipay.sdk.util.C1708j;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.lzy.okgo.model.Progress;
import com.niming.baseadapter.BaseEmptyAdapter;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.JSONUtil;
import com.niming.weipa.model.NoticeEvent;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.hot_video.activity.VideoListActivity;
import com.niming.weipa.p298ui.profile.profile_home.BaseShortVideoFragment;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;

/* compiled from: HotVideoShortVideoFragment.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0014J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J \u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0014J\u0006\u0010\r\u001a\u00020\u0004¨\u0006\u000f"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/HotVideoShortVideoFragment;", "Lcom/niming/weipa/ui/profile/profile_home/BaseShortVideoFragment;", "()V", "getVideoInfo", "", "onNoticeEvent", "notice", "Lcom/niming/weipa/model/NoticeEvent;", "onVideoItemClick", "position", "", Progress.TAG, "id", "searchShortVideoListHot", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.m  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class HotVideoShortVideoFragment extends BaseShortVideoFragment {

    /* renamed from: j */
    public static final C5630a f30225j = new C5630a(null);

    /* renamed from: m */
    private HashMap f30226m;

    /* renamed from: a */
    public View m9873a(int i) {
        if (this.f30226m == null) {
            this.f30226m = new HashMap();
        }
        View view = (View) this.f30226m.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f30226m.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.weipa.base.AbstractC5212a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        m9866u();
    }

    /* renamed from: u */
    public void m9866u() {
        HashMap hashMap = this.f30226m;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* compiled from: HotVideoShortVideoFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/HotVideoShortVideoFragment$Companion;", "", "()V", "newInstance", "Lcom/niming/weipa/ui/focus_on/HotVideoShortVideoFragment;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.m$a */
    /* loaded from: classes2.dex */
    public static final class C5630a {
        private C5630a() {
        }

        public /* synthetic */ C5630a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final HotVideoShortVideoFragment m9865a() {
            Bundle bundle = new Bundle();
            HotVideoShortVideoFragment mVar = new HotVideoShortVideoFragment();
            mVar.setArguments(bundle);
            return mVar;
        }
    }

    @Override // com.niming.weipa.p298ui.profile.profile_home.BaseShortVideoFragment
    /* renamed from: a */
    protected void mo8018a(int i, int i2, int i3) {
        Context context = getContext();
        BaseEmptyAdapter adapter = this.f31424k;
        Intrinsics.checkExpressionValueIsNotNull(adapter, "adapter");
        VideoListActivity.m9161a(context, (ArrayList) adapter.getData(), i, this.f29122h + 1);
    }

    /* compiled from: HotVideoShortVideoFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0014¨\u0006\u0007"}, m3940d2 = {"com/niming/weipa/ui/focus_on/HotVideoShortVideoFragment$searchShortVideoListHot$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onFinish", "", "onSuccess", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.m$b */
    /* loaded from: classes2.dex */
    public static final class C5631b extends AbsHttpCallback {
        C5631b() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List b = JSONUtil.m12168b(result.getData(), VideoInfo2.class);
                if (b == null) {
                    return;
                }
                if (HotVideoShortVideoFragment.this.f29122h == 1) {
                    if (b.size() > 0) {
                        HotVideoShortVideoFragment.this.f31424k.replaceAll(b);
                    } else {
                        HotVideoShortVideoFragment.this.setStatusEmpty();
                    }
                } else if (b.size() > 0) {
                    HotVideoShortVideoFragment.this.f31424k.addAll(b);
                } else {
                    HotVideoShortVideoFragment mVar = HotVideoShortVideoFragment.this;
                    mVar.f29122h--;
                }
            } else {
                ToastUtils.m30052a(result.getMessage(), new Object[0]);
            }
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback, com.lzy.okgo.p280b.AbsCallback, com.lzy.okgo.p280b.Callback
        public void onFinish() {
            super.onFinish();
            HotVideoShortVideoFragment.this.setStatusComplete();
            if (HotVideoShortVideoFragment.this.refreshLayout != null) {
                HotVideoShortVideoFragment.this.refreshLayout.mo5826q();
                HotVideoShortVideoFragment.this.refreshLayout.mo5828p();
            }
        }
    }

    /* renamed from: t */
    public final void m9867t() {
        HttpHelper2.m11293a().m11289a(this.f29122h, 0, "", "like", new C5631b());
    }

    @Override // com.niming.weipa.p298ui.profile.profile_home.BaseShortVideoFragment
    /* renamed from: s */
    protected void mo8014s() {
        m9867t();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    /* renamed from: a */
    public final void m9872a(@NotNull NoticeEvent notice) {
        Intrinsics.checkParameterIsNotNull(notice, "notice");
        if (notice.isCode(1)) {
            Object data = notice.getData();
            if (data == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
            } else if (((Integer) data).intValue() != 1 && this.recyclerView != null) {
                LogUtils.m31414b("BaseSearchVideoFragment", "FocusOnChildShortVideoFragment recycledViewPool.clear");
                RecyclerView recyclerView = this.recyclerView;
                Intrinsics.checkExpressionValueIsNotNull(recyclerView, "recyclerView");
                recyclerView.getRecycledViewPool().m36711a();
            }
        }
    }
}

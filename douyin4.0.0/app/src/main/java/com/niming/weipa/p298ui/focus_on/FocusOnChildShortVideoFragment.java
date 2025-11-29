package com.niming.weipa.p298ui.focus_on;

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
import com.niming.weipa.p298ui.hot_video.activity.VideoListActivity;
import com.niming.weipa.p298ui.profile.profile_home.BaseShortVideoFragment;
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
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0014J\b\u0010\u0005\u001a\u00020\u0004H\u0014J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\bH\u0007J \u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0014J\u0006\u0010\u000e\u001a\u00020\u0004¨\u0006\u0010"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/FocusOnChildShortVideoFragment;", "Lcom/niming/weipa/ui/profile/profile_home/BaseShortVideoFragment;", "()V", "getVideoInfo", "", "initRefreshLayout", "onNoticeEvent", "notice", "Lcom/niming/weipa/model/NoticeEvent;", "onVideoItemClick", "position", "", Progress.TAG, "id", "updateVideoInfo", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.j  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class FocusOnChildShortVideoFragment extends BaseShortVideoFragment {

    /* renamed from: j */
    public static final C5625a f30217j = new C5625a(null);

    /* renamed from: m */
    private HashMap f30218m;

    /* renamed from: a */
    public View m9893a(int i) {
        if (this.f30218m == null) {
            this.f30218m = new HashMap();
        }
        View view = (View) this.f30218m.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f30218m.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.weipa.base.AbstractC5212a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        m9886u();
    }

    /* renamed from: u */
    public void m9886u() {
        HashMap hashMap = this.f30218m;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* compiled from: FocusOnChildShortVideoFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/FocusOnChildShortVideoFragment$Companion;", "", "()V", "newInstance", "Lcom/niming/weipa/ui/focus_on/FocusOnChildShortVideoFragment;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.j$a */
    /* loaded from: classes2.dex */
    public static final class C5625a {
        private C5625a() {
        }

        public /* synthetic */ C5625a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final FocusOnChildShortVideoFragment m9885a() {
            Bundle bundle = new Bundle();
            FocusOnChildShortVideoFragment jVar = new FocusOnChildShortVideoFragment();
            jVar.setArguments(bundle);
            return jVar;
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

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.weipa.p298ui.profile.profile_home.BaseShortVideoFragment
    /* renamed from: r */
    public void mo8161r() {
        super.mo8161r();
    }

    /* compiled from: FocusOnChildShortVideoFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0014¨\u0006\u0007"}, m3940d2 = {"com/niming/weipa/ui/focus_on/FocusOnChildShortVideoFragment$getVideoInfo$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onFinish", "", "onSuccess", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.j$b */
    /* loaded from: classes2.dex */
    public static final class C5626b extends AbsHttpCallback {
        C5626b() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            List b;
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk() && (b = JSONUtil.m12168b(result.getData(), VideoInfo2.class)) != null) {
                if (FocusOnChildShortVideoFragment.this.f29122h == 1) {
                    FocusOnChildShortVideoFragment.this.f31424k.replaceAll(b);
                    return;
                }
                FocusOnChildShortVideoFragment.this.f31424k.addAll(b);
                if (ObjectUtils.m30709a((Collection) b)) {
                    FocusOnChildShortVideoFragment jVar = FocusOnChildShortVideoFragment.this;
                    jVar.f29122h--;
                }
            }
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback, com.lzy.okgo.p280b.AbsCallback, com.lzy.okgo.p280b.Callback
        public void onFinish() {
            super.onFinish();
            FocusOnChildShortVideoFragment.this.setStatusComplete();
            if (FocusOnChildShortVideoFragment.this.refreshLayout != null) {
                FocusOnChildShortVideoFragment.this.refreshLayout.mo5826q();
                FocusOnChildShortVideoFragment.this.refreshLayout.mo5828p();
            }
        }
    }

    @Override // com.niming.weipa.p298ui.profile.profile_home.BaseShortVideoFragment
    /* renamed from: s */
    protected void mo8014s() {
        HttpHelper2.m11293a().m11169q(this.f29122h, new C5626b());
    }

    /* renamed from: t */
    public final void m9887t() {
        mo8014s();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    /* renamed from: a */
    public final void m9892a(@NotNull NoticeEvent notice) {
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

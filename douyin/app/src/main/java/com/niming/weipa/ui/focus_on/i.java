package com.niming.weipa.ui.focus_on;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.k0;
import com.lzy.okgo.model.Progress;
import com.niming.framework.b.g;
import com.niming.framework.net.Result;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.e.c;
import com.niming.weipa.model.NoticeEvent;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.ui.feedback.FeedbackReplyActivity;
import com.niming.weipa.ui.focus_on.activity.VideoDetailActivity;
import com.niming.weipa.ui.profile.profile_home.BaseLongVideoFragment;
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
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0014J\b\u0010\u0006\u001a\u00020\u0007H\u0014J\b\u0010\b\u001a\u00020\u0007H\u0014J\u0012\u0010\t\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\u0010\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000eH\u0007J \u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0014J\u0006\u0010\u0014\u001a\u00020\u0007¨\u0006\u0016"}, d2 = {"Lcom/niming/weipa/ui/focus_on/FocusOnChildLongVideoFragment;", "Lcom/niming/weipa/ui/profile/profile_home/BaseLongVideoFragment;", "()V", "createAdapter", "Lcom/niming/baseadapter/BaseEmptyAdapter;", "Lcom/niming/weipa/model/VideoInfo2;", "getVideoInfo", "", "initRefreshLayout", "initView", "view", "Landroid/view/View;", "onNoticeEvent", FeedbackReplyActivity.x0, "Lcom/niming/weipa/model/NoticeEvent;", "onVideoItemClick", "position", "", Progress.TAG, "id", "updateVideoInfo", "Companion", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class i extends BaseLongVideoFragment {
    public static final a E0 = new a(null);
    private HashMap D0;

    /* compiled from: FocusOnChildLongVideoFragment.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private a() {
        }

        @NotNull
        public final i a() {
            Bundle bundle = new Bundle();
            i iVar = new i();
            iVar.setArguments(bundle);
            return iVar;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* compiled from: FocusOnChildLongVideoFragment.kt */
    /* loaded from: classes2.dex */
    public static final class b extends com.niming.weipa.e.a {
        b() {
        }

        @Override // com.niming.weipa.e.a, c.f.a.e.a, c.f.a.e.c
        public void onFinish() {
            super.onFinish();
            i.this.setStatusComplete();
            XRefreshLayout xRefreshLayout = i.this.refreshLayout;
            if (xRefreshLayout != null) {
                xRefreshLayout.g();
                i.this.refreshLayout.b();
            }
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            List a2;
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk() && (a2 = g.a(result.getData(), VideoInfo2.class)) != null) {
                if (((com.niming.weipa.base.a) i.this).w0 == 1) {
                    ((BaseLongVideoFragment) i.this).B0.replaceAll(a2);
                    return;
                }
                ((BaseLongVideoFragment) i.this).B0.addAll(a2);
                if (k0.a((Collection) a2)) {
                    i iVar = i.this;
                    ((com.niming.weipa.base.a) iVar).w0--;
                }
            }
        }
    }

    public final void A() {
        u();
    }

    public View a(int i) {
        if (this.D0 == null) {
            this.D0 = new HashMap();
        }
        View view = (View) this.D0.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.D0.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.weipa.base.a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        z();
    }

    @Override // com.niming.weipa.ui.profile.profile_home.BaseLongVideoFragment
    @NotNull
    protected com.niming.baseadapter.b<VideoInfo2> t() {
        Activity activity = this.q0;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        return new com.niming.weipa.f.b.b.a(activity);
    }

    @Override // com.niming.weipa.ui.profile.profile_home.BaseLongVideoFragment
    protected void u() {
        c.b().e("1", this.w0, new b());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.weipa.ui.profile.profile_home.BaseLongVideoFragment
    public void w() {
        super.w();
    }

    public void z() {
        HashMap hashMap = this.D0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.weipa.ui.profile.profile_home.BaseLongVideoFragment, com.niming.weipa.base.a, com.niming.framework.base.f
    public void a(@Nullable View view) {
        super.a(view);
    }

    @Override // com.niming.weipa.ui.profile.profile_home.BaseLongVideoFragment
    protected void a(int i, int i2, int i3) {
        VideoDetailActivity.a aVar = VideoDetailActivity.C0;
        Context context = getContext();
        if (context == null) {
            Intrinsics.throwNpe();
        }
        Intrinsics.checkExpressionValueIsNotNull(context, "context!!");
        com.niming.baseadapter.b adapter = this.B0;
        Intrinsics.checkExpressionValueIsNotNull(adapter, "adapter");
        Object obj = adapter.getData().get(i);
        if (obj != null) {
            VideoDetailActivity.a.a(aVar, context, (VideoInfo2) obj, 0, 4, null);
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.model.VideoInfo2");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void a(@NotNull NoticeEvent notice) {
        Intrinsics.checkParameterIsNotNull(notice, "notice");
        if (notice.isCode(1)) {
            Object data = notice.getData();
            if (data == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
            } else if (((Integer) data).intValue() != 1 && this.recyclerView != null) {
                LogUtils.b("BaseSearchVideoFragment", "FocusOnChildLongVideoFragment recycledViewPool.clear");
                RecyclerView recyclerView = this.recyclerView;
                Intrinsics.checkExpressionValueIsNotNull(recyclerView, "recyclerView");
                recyclerView.getRecycledViewPool().b();
            }
        }
    }
}

package com.niming.weipa.p298ui.focus_on;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.alipay.sdk.util.C1708j;
import com.alipay.sdk.widget.C1721d;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.SizeUtils;
import com.lzy.okgo.model.Progress;
import com.niming.baseadapter.BaseAdapter;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.C5132b;
import com.niming.framework.p291a.JSONUtil;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.C5205R;
import com.niming.weipa.base.AbstractC5212a;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.focus_on.activity.VideoDetailActivity;
import com.niming.weipa.p298ui.profile.adapter.ProfileLikeOrUnLockAdapter;
import com.niming.weipa.widget.SpaceViewItemLine;
import com.scwang.smartrefresh.layout.p317a.RefreshLayout;
import com.scwang.smartrefresh.layout.p318b.AbstractC6691b;
import com.scwang.smartrefresh.layout.p318b.OnRefreshListener;
import com.wechat.gogogo_0423.R;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: MoreTAVideoFragment.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u000f\u001a\u00020\u0010J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\u0006\u0010\u0013\u001a\u00020\u0010J\b\u0010\u0014\u001a\u00020\u0010H\u0002J\u0012\u0010\u0015\u001a\u00020\u00102\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\u0012\u0010\u0018\u001a\u00020\u00102\b\u0010\u0019\u001a\u0004\u0018\u00010\u0017H\u0016R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u001b"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/MoreTAVideoFragment;", "Lcom/niming/weipa/base/BaseFragment;", "()V", "adapter", "Lcom/niming/weipa/ui/profile/adapter/ProfileLikeOrUnLockAdapter;", "getAdapter", "()Lcom/niming/weipa/ui/profile/adapter/ProfileLikeOrUnLockAdapter;", "setAdapter", "(Lcom/niming/weipa/ui/profile/adapter/ProfileLikeOrUnLockAdapter;)V", "targetId", "", "getTargetId", "()Ljava/lang/String;", "setTargetId", "(Ljava/lang/String;)V", "getVideoInfo", "", "getViewRes", "", "initRecyclerView", "initRefreshLayout", "initView", "view", "Landroid/view/View;", "onClick", "v", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.w  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class MoreTAVideoFragment extends AbstractC5212a {

    /* renamed from: j */
    public static final C5666a f30297j = new C5666a(null);
    @Nullable

    /* renamed from: k */
    private ProfileLikeOrUnLockAdapter f30298k;
    @NotNull

    /* renamed from: l */
    private String f30299l = "";

    /* renamed from: m */
    private HashMap f30300m;

    /* renamed from: a */
    public View m9722a(int i) {
        if (this.f30300m == null) {
            this.f30300m = new HashMap();
        }
        View view = (View) this.f30300m.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f30300m.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.framework.base.IFragment
    /* renamed from: i */
    public int mo6927i() {
        return R.layout.fragment_only_recycleview;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View view) {
    }

    @Override // com.niming.weipa.base.AbstractC5212a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        m9711v();
    }

    /* renamed from: v */
    public void m9711v() {
        HashMap hashMap = this.f30300m;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* renamed from: a */
    public final void m9718a(@Nullable ProfileLikeOrUnLockAdapter mVar) {
        this.f30298k = mVar;
    }

    @Nullable
    /* renamed from: r */
    public final ProfileLikeOrUnLockAdapter m9715r() {
        return this.f30298k;
    }

    /* renamed from: b */
    public final void m9716b(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.f30299l = str;
    }

    @NotNull
    /* renamed from: s */
    public final String m9714s() {
        return this.f30299l;
    }

    /* compiled from: MoreTAVideoFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/MoreTAVideoFragment$Companion;", "", "()V", "newInstance", "Lcom/niming/weipa/ui/focus_on/MoreTAVideoFragment;", "targetId", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.w$a */
    /* loaded from: classes2.dex */
    public static final class C5666a {
        private C5666a() {
        }

        public /* synthetic */ C5666a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final MoreTAVideoFragment m9709a(@NotNull String targetId) {
            Intrinsics.checkParameterIsNotNull(targetId, "targetId");
            Bundle bundle = new Bundle();
            bundle.putString("targetId", targetId);
            MoreTAVideoFragment wVar = new MoreTAVideoFragment();
            wVar.setArguments(bundle);
            return wVar;
        }
    }

    @Override // com.niming.weipa.base.AbstractC5212a, com.niming.framework.base.IFragment
    /* renamed from: a */
    public void mo6934a(@Nullable View view) {
        String str;
        super.mo6934a(view);
        Bundle arguments = getArguments();
        if (arguments == null || (str = arguments.getString("targetId")) == null) {
            str = "";
        }
        this.f30299l = str;
        m9712u();
        m9710w();
        m9713t();
    }

    /* renamed from: w */
    private final void m9710w() {
        ((XRefreshLayout) m9722a(C5205R.C5207id.refresh_layout)).mo5864O(false);
        ((XRefreshLayout) m9722a(C5205R.C5207id.refresh_layout)).mo5849b(new C5669d());
        ((XRefreshLayout) m9722a(C5205R.C5207id.refresh_layout)).mo5851b(new C5670e());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MoreTAVideoFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", C1721d.f11583g}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.w$d */
    /* loaded from: classes2.dex */
    public static final class C5669d implements OnRefreshListener {
        C5669d() {
        }

        @Override // com.scwang.smartrefresh.layout.p318b.OnRefreshListener
        /* renamed from: a_ */
        public final void mo5809a_(@NotNull RefreshLayout it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            MoreTAVideoFragment.this.f29122h = 1;
            MoreTAVideoFragment.this.m9713t();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MoreTAVideoFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", "onLoadMore"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.w$e */
    /* loaded from: classes2.dex */
    public static final class C5670e implements AbstractC6691b {
        C5670e() {
        }

        @Override // com.scwang.smartrefresh.layout.p318b.AbstractC6691b
        /* renamed from: a */
        public final void mo5810a(@NotNull RefreshLayout it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            MoreTAVideoFragment.this.f29122h++;
            MoreTAVideoFragment.this.m9713t();
        }
    }

    /* compiled from: MoreTAVideoFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/focus_on/MoreTAVideoFragment$getVideoInfo$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.w$b */
    /* loaded from: classes2.dex */
    public static final class C5667b extends AbsHttpCallback {
        C5667b() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List b = JSONUtil.m12168b(result.getData(), VideoInfo2.class);
                if (b == null) {
                    return;
                }
                if (MoreTAVideoFragment.this.f29122h == 1) {
                    ProfileLikeOrUnLockAdapter r = MoreTAVideoFragment.this.m9715r();
                    if (r != null) {
                        r.replaceAll(b);
                    }
                } else {
                    ProfileLikeOrUnLockAdapter r2 = MoreTAVideoFragment.this.m9715r();
                    if (r2 != null) {
                        r2.addAll(b);
                    }
                    if (ObjectUtils.m30709a((Collection) b)) {
                        MoreTAVideoFragment wVar = MoreTAVideoFragment.this;
                        wVar.f29122h--;
                    }
                }
            }
            MoreTAVideoFragment.this.setStatusComplete();
            if (((XRefreshLayout) MoreTAVideoFragment.this.m9722a(C5205R.C5207id.refresh_layout)) != null) {
                ((XRefreshLayout) MoreTAVideoFragment.this.m9722a(C5205R.C5207id.refresh_layout)).mo5826q();
                ((XRefreshLayout) MoreTAVideoFragment.this.m9722a(C5205R.C5207id.refresh_layout)).mo5828p();
            }
        }
    }

    /* renamed from: t */
    public final void m9713t() {
        HttpHelper2.m11293a().m11254b(this.f29122h, this.f30299l, new C5667b());
    }

    /* renamed from: u */
    public final void m9712u() {
        Activity activity = this.f28719c;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        this.f30298k = new ProfileLikeOrUnLockAdapter(activity);
        RecyclerView recycler_view = (RecyclerView) m9722a(C5205R.C5207id.recycler_view);
        Intrinsics.checkExpressionValueIsNotNull(recycler_view, "recycler_view");
        recycler_view.setAdapter(this.f30298k);
        RecyclerView recycler_view2 = (RecyclerView) m9722a(C5205R.C5207id.recycler_view);
        Intrinsics.checkExpressionValueIsNotNull(recycler_view2, "recycler_view");
        recycler_view2.setLayoutManager(new StaggeredGridLayoutManager(2, 1));
        SpaceViewItemLine fVar = new SpaceViewItemLine(SizeUtils.m30309a(10.0f));
        fVar.m6065b(false);
        fVar.m6066a(false);
        ((RecyclerView) m9722a(C5205R.C5207id.recycler_view)).addItemDecoration(fVar);
        ProfileLikeOrUnLockAdapter mVar = this.f30298k;
        if (mVar != null) {
            mVar.setOnItemClickListener(new C5668c());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MoreTAVideoFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0006"}, m3940d2 = {"<anonymous>", "", "position", "", Progress.TAG, "id", "onItemClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.w$c */
    /* loaded from: classes2.dex */
    public static final class C5668c implements BaseAdapter.AbstractC5107a {
        C5668c() {
        }

        @Override // com.niming.baseadapter.BaseAdapter.AbstractC5107a
        /* renamed from: a */
        public final void mo6818a(int i, int i2, int i3) {
            ProfileLikeOrUnLockAdapter r;
            List<VideoInfo2> data;
            VideoInfo2 videoInfo2;
            C5132b b = C5132b.m12191b();
            Intrinsics.checkExpressionValueIsNotNull(b, "ClickUtils.getInstance()");
            if (!b.m12190c() && (r = MoreTAVideoFragment.this.m9715r()) != null && (data = r.getData()) != null && (videoInfo2 = data.get(i)) != null) {
                VideoDetailActivity.C5539a aVar = VideoDetailActivity.f29995c;
                Activity activity = MoreTAVideoFragment.this.f28719c;
                Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                VideoDetailActivity.C5539a.m10228a(aVar, activity, videoInfo2, 0, 4, null);
            }
        }
    }
}

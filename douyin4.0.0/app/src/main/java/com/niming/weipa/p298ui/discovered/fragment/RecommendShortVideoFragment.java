package com.niming.weipa.p298ui.discovered.fragment;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alipay.sdk.util.C1708j;
import com.alipay.sdk.widget.C1721d;
import com.blankj.utilcode.util.ConvertUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.lzy.okgo.model.Progress;
import com.niming.baseadapter.BaseAdapter;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.JSONUtil;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.C5205R;
import com.niming.weipa.base.AbstractC5212a;
import com.niming.weipa.model.Ad2;
import com.niming.weipa.model.HomeData2;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.discovered.adapter.RecommendShortVideoAdapter;
import com.niming.weipa.p298ui.hot_video.activity.VideoListActivity;
import com.niming.weipa.utils.ActivityJumpUtil;
import com.niming.weipa.utils.CommonExt;
import com.niming.weipa.widget.SpaceViewItemLine;
import com.scwang.smartrefresh.layout.p317a.RefreshLayout;
import com.scwang.smartrefresh.layout.p318b.AbstractC6691b;
import com.scwang.smartrefresh.layout.p318b.OnRefreshListener;
import com.wechat.gogogo_0423.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: RecommendShortVideoFragment.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\t\u001a\u00020\nH\u0002J\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\nH\u0002J\b\u0010\u000e\u001a\u00020\nH\u0002J\u0012\u0010\u000f\u001a\u00020\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\u0012\u0010\u0012\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0011H\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u0015"}, m3940d2 = {"Lcom/niming/weipa/ui/discovered/fragment/RecommendShortVideoFragment;", "Lcom/niming/weipa/base/BaseFragment;", "()V", "adapter", "Lcom/niming/weipa/ui/discovered/adapter/RecommendShortVideoAdapter;", "getAdapter", "()Lcom/niming/weipa/ui/discovered/adapter/RecommendShortVideoAdapter;", "setAdapter", "(Lcom/niming/weipa/ui/discovered/adapter/RecommendShortVideoAdapter;)V", "getVideoInfo", "", "getViewRes", "", "initRecyclerView", "initRefreshLayout", "initView", "view", "Landroid/view/View;", "onClick", "v", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.discovered.b.f  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class RecommendShortVideoFragment extends AbstractC5212a {

    /* renamed from: k */
    public static final C5340a f29499k = new C5340a(null);
    @NotNull

    /* renamed from: j */
    public RecommendShortVideoAdapter f29500j;

    /* renamed from: l */
    private HashMap f29501l;

    /* renamed from: a */
    public View m10903a(int i) {
        if (this.f29501l == null) {
            this.f29501l = new HashMap();
        }
        View view = (View) this.f29501l.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f29501l.put(Integer.valueOf(i), findViewById);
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
        m10895s();
    }

    /* renamed from: s */
    public void m10895s() {
        HashMap hashMap = this.f29501l;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* compiled from: RecommendShortVideoFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, m3940d2 = {"Lcom/niming/weipa/ui/discovered/fragment/RecommendShortVideoFragment$Companion;", "", "()V", "newInstance", "Lcom/niming/weipa/ui/discovered/fragment/RecommendShortVideoFragment;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.discovered.b.f$a */
    /* loaded from: classes2.dex */
    public static final class C5340a {
        private C5340a() {
        }

        public /* synthetic */ C5340a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final RecommendShortVideoFragment m10891a() {
            Bundle bundle = new Bundle();
            RecommendShortVideoFragment fVar = new RecommendShortVideoFragment();
            fVar.setArguments(bundle);
            return fVar;
        }
    }

    /* renamed from: a */
    public final void m10902a(@NotNull RecommendShortVideoAdapter fVar) {
        Intrinsics.checkParameterIsNotNull(fVar, "<set-?>");
        this.f29500j = fVar;
    }

    @NotNull
    /* renamed from: r */
    public final RecommendShortVideoAdapter m10896r() {
        RecommendShortVideoAdapter fVar = this.f29500j;
        if (fVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        return fVar;
    }

    @Override // com.niming.weipa.base.AbstractC5212a, com.niming.framework.base.IFragment
    /* renamed from: a */
    public void mo6934a(@Nullable View view) {
        super.mo6934a(view);
        setStatusLoading((XRefreshLayout) m10903a(C5205R.C5207id.refresh_layout));
        m10893u();
        m10894t();
        m10892v();
    }

    /* renamed from: t */
    private final void m10894t() {
        Activity activity = this.f28719c;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        this.f29500j = new RecommendShortVideoAdapter(activity);
        RecyclerView recycler_view = (RecyclerView) m10903a(C5205R.C5207id.recycler_view);
        Intrinsics.checkExpressionValueIsNotNull(recycler_view, "recycler_view");
        RecommendShortVideoAdapter fVar = this.f29500j;
        if (fVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        recycler_view.setAdapter(fVar);
        SpaceViewItemLine fVar2 = new SpaceViewItemLine(ConvertUtils.m29091a(9.0f));
        fVar2.m6066a(true);
        fVar2.m6065b(true);
        ((RecyclerView) m10903a(C5205R.C5207id.recycler_view)).setBackgroundColor(getResources().getColor(R.color.main_color));
        ((RecyclerView) m10903a(C5205R.C5207id.recycler_view)).addItemDecoration(fVar2);
        ((RecyclerView) m10903a(C5205R.C5207id.recycler_view)).setLayoutManager(new GridLayoutManager(this.f28719c, 2));
        RecyclerView recyclerView = (RecyclerView) m10903a(C5205R.C5207id.recycler_view);
        RecommendShortVideoAdapter fVar3 = this.f29500j;
        if (fVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        recyclerView.setAdapter(fVar3);
        RecommendShortVideoAdapter fVar4 = this.f29500j;
        if (fVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        fVar4.setOnItemClickListener(new C5342c());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RecommendShortVideoFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0006"}, m3940d2 = {"<anonymous>", "", "position", "", Progress.TAG, "id", "onItemClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.discovered.b.f$c */
    /* loaded from: classes2.dex */
    public static final class C5342c implements BaseAdapter.AbstractC5107a {
        C5342c() {
        }

        @Override // com.niming.baseadapter.BaseAdapter.AbstractC5107a
        /* renamed from: a */
        public final void mo6818a(int i, int i2, int i3) {
            HomeData2 homeData2 = RecommendShortVideoFragment.this.m10896r().getData().get(i);
            Intrinsics.checkExpressionValueIsNotNull(homeData2, "adapter.data[position]");
            if (Intrinsics.areEqual(homeData2.getType(), "v")) {
                ArrayList a = CommonExt.m6539a(new VideoInfo2[0]);
                for (HomeData2 item : RecommendShortVideoFragment.this.m10896r().getData()) {
                    Intrinsics.checkExpressionValueIsNotNull(item, "item");
                    if (item.getVideo() != null && Intrinsics.areEqual(item.getType(), "v")) {
                        a.add(item.getVideo());
                    }
                }
                HomeData2 homeData22 = RecommendShortVideoFragment.this.m10896r().getData().get(i);
                Intrinsics.checkExpressionValueIsNotNull(homeData22, "homeData2");
                VideoListActivity.m9153b(RecommendShortVideoFragment.this.getContext(), a, a.indexOf(homeData22.getVideo()), RecommendShortVideoFragment.this.f29122h + 1);
                return;
            }
            Activity activity = RecommendShortVideoFragment.this.f28719c;
            Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
            HomeData2 homeData23 = RecommendShortVideoFragment.this.m10896r().getData().get(i);
            Intrinsics.checkExpressionValueIsNotNull(homeData23, "adapter.data[position]");
            Ad2 ad = homeData23.getAd();
            Intrinsics.checkExpressionValueIsNotNull(ad, "adapter.data[position].ad");
            String link = ad.getLink();
            Intrinsics.checkExpressionValueIsNotNull(link, "adapter.data[position].ad.link");
            ActivityJumpUtil.m6610a(activity, link, false, false, 8, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RecommendShortVideoFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", C1721d.f11583g}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.discovered.b.f$d */
    /* loaded from: classes2.dex */
    public static final class C5343d implements OnRefreshListener {
        C5343d() {
        }

        @Override // com.scwang.smartrefresh.layout.p318b.OnRefreshListener
        /* renamed from: a_ */
        public final void mo5809a_(@NotNull RefreshLayout it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            RecommendShortVideoFragment.this.f29122h = 1;
            RecommendShortVideoFragment.this.m10892v();
        }
    }

    /* renamed from: u */
    private final void m10893u() {
        ((XRefreshLayout) m10903a(C5205R.C5207id.refresh_layout)).mo5849b(new C5343d());
        ((XRefreshLayout) m10903a(C5205R.C5207id.refresh_layout)).mo5851b(new C5344e());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RecommendShortVideoFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", "onLoadMore"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.discovered.b.f$e */
    /* loaded from: classes2.dex */
    public static final class C5344e implements AbstractC6691b {
        C5344e() {
        }

        @Override // com.scwang.smartrefresh.layout.p318b.AbstractC6691b
        /* renamed from: a */
        public final void mo5810a(@NotNull RefreshLayout it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            RecommendShortVideoFragment.this.f29122h++;
            RecommendShortVideoFragment.this.m10892v();
        }
    }

    /* compiled from: RecommendShortVideoFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0014¨\u0006\u0007"}, m3940d2 = {"com/niming/weipa/ui/discovered/fragment/RecommendShortVideoFragment$getVideoInfo$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onFinish", "", "onSuccess", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.discovered.b.f$b */
    /* loaded from: classes2.dex */
    public static final class C5341b extends AbsHttpCallback {
        C5341b() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List b = JSONUtil.m12168b(result.getData(), HomeData2.class);
                if (RecommendShortVideoFragment.this.f29122h == 1) {
                    if (b.size() > 0) {
                        RecommendShortVideoFragment.this.m10896r().replaceAll(b);
                    } else {
                        RecommendShortVideoFragment.this.setStatusEmpty();
                    }
                } else if (b.size() > 0) {
                    RecommendShortVideoFragment.this.m10896r().addAll(b);
                } else {
                    RecommendShortVideoFragment fVar = RecommendShortVideoFragment.this;
                    fVar.f29122h--;
                }
            } else {
                ToastUtils.m30052a(result.getMessage(), new Object[0]);
            }
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback, com.lzy.okgo.p280b.AbsCallback, com.lzy.okgo.p280b.Callback
        public void onFinish() {
            super.onFinish();
            XRefreshLayout xRefreshLayout = (XRefreshLayout) RecommendShortVideoFragment.this.m10903a(C5205R.C5207id.refresh_layout);
            if (xRefreshLayout != null) {
                xRefreshLayout.mo5826q();
            }
            XRefreshLayout xRefreshLayout2 = (XRefreshLayout) RecommendShortVideoFragment.this.m10903a(C5205R.C5207id.refresh_layout);
            if (xRefreshLayout2 != null) {
                xRefreshLayout2.mo5828p();
            }
            RecommendShortVideoFragment.this.setStatusComplete();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: v */
    public final void m10892v() {
        HttpHelper2.m11293a().m11296N(this.f29122h, new C5341b());
    }
}

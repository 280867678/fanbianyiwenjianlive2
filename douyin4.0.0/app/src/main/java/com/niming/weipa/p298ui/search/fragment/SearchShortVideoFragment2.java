package com.niming.weipa.p298ui.search.fragment;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.ConvertUtils;
import com.lzy.okgo.model.Progress;
import com.niming.baseadapter.BaseAdapter;
import com.niming.baseadapter.BaseEmptyAdapter;
import com.niming.framework.p291a.C5132b;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.hot_video.activity.VideoListActivity;
import com.niming.weipa.p298ui.profile.adapter.ShortVideoAdapter;
import com.niming.weipa.widget.SpaceViewItemLine;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchShortVideoFragment2.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0014J\b\u0010\u0006\u001a\u00020\u0007H\u0014J \u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0014J\b\u0010\r\u001a\u00020\u0007H\u0016J\b\u0010\u000e\u001a\u00020\u0007H\u0016¨\u0006\u0010"}, m3940d2 = {"Lcom/niming/weipa/ui/search/fragment/SearchShortVideoFragment2;", "Lcom/niming/weipa/ui/search/fragment/BaseSearchVideoFragment;", "()V", "createAdapter", "Lcom/niming/baseadapter/BaseEmptyAdapter;", "Lcom/niming/weipa/model/VideoInfo2;", "initRecyclerView", "", "onVideoItemClick", "position", "", Progress.TAG, "id", "searchBuyKey", "searchBuyRecommend", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.search.fragment.j  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class SearchShortVideoFragment2 extends BaseSearchVideoFragment {

    /* renamed from: j */
    public static final C6342a f32028j = new C6342a(null);

    /* renamed from: m */
    private HashMap f32029m;

    @Override // com.niming.weipa.p298ui.search.fragment.BaseSearchVideoFragment
    /* renamed from: F */
    public void mo7229F() {
        HashMap hashMap = this.f32029m;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.weipa.p298ui.search.fragment.BaseSearchVideoFragment
    /* renamed from: a */
    public View mo7228a(int i) {
        if (this.f32029m == null) {
            this.f32029m = new HashMap();
        }
        View view = (View) this.f32029m.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f32029m.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.weipa.p298ui.search.fragment.BaseSearchVideoFragment, com.niming.weipa.base.AbstractC5212a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        mo7229F();
    }

    /* compiled from: SearchShortVideoFragment2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, m3940d2 = {"Lcom/niming/weipa/ui/search/fragment/SearchShortVideoFragment2$Companion;", "", "()V", "newInstance", "Lcom/niming/weipa/ui/search/fragment/SearchShortVideoFragment2;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.search.fragment.j$a */
    /* loaded from: classes2.dex */
    public static final class C6342a {
        private C6342a() {
        }

        public /* synthetic */ C6342a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final SearchShortVideoFragment2 m7224a() {
            Bundle bundle = new Bundle();
            SearchShortVideoFragment2 jVar = new SearchShortVideoFragment2();
            jVar.setArguments(bundle);
            return jVar;
        }
    }

    @Override // com.niming.weipa.p298ui.search.fragment.BaseSearchVideoFragment
    /* renamed from: B */
    public void mo7231B() {
        XRefreshLayout xRefreshLayout = this.refreshLayout;
        if (xRefreshLayout != null) {
            xRefreshLayout.mo5865N(true);
        }
        HttpHelper2.m11293a().m11206g(this.f29122h, m7384t(), m7399D());
    }

    @Override // com.niming.weipa.p298ui.search.fragment.BaseSearchVideoFragment
    /* renamed from: C */
    public void mo7230C() {
        this.refreshLayout.mo5865N(false);
        HttpHelper2.m11293a().m11183l(m7398E());
    }

    @Override // com.niming.weipa.p298ui.profile.profile_home.BaseLongVideoFragment
    /* renamed from: v */
    protected void mo7225v() {
        this.f31412k = mo7226u();
        this.f31412k.setOnItemClickListener(new C6343b());
        SpaceViewItemLine fVar = new SpaceViewItemLine(ConvertUtils.m29091a(9.0f));
        fVar.m6066a(true);
        fVar.m6065b(false);
        this.recyclerView.addItemDecoration(fVar);
        RecyclerView recyclerView = this.recyclerView;
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "recyclerView");
        recyclerView.setLayoutManager(new GridLayoutManager(this.f28719c, 2));
        RecyclerView recyclerView2 = this.recyclerView;
        Intrinsics.checkExpressionValueIsNotNull(recyclerView2, "recyclerView");
        recyclerView2.setAdapter(this.f31412k);
    }

    /* compiled from: SearchShortVideoFragment2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0006"}, m3940d2 = {"<anonymous>", "", "position", "", Progress.TAG, "id", "onItemClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.search.fragment.j$b */
    /* loaded from: classes2.dex */
    static final class C6343b implements BaseAdapter.AbstractC5107a {
        C6343b() {
        }

        @Override // com.niming.baseadapter.BaseAdapter.AbstractC5107a
        /* renamed from: a */
        public final void mo6818a(int i, int i2, int i3) {
            C5132b b = C5132b.m12191b();
            Intrinsics.checkExpressionValueIsNotNull(b, "ClickUtils.getInstance()");
            if (b.m12190c()) {
                SearchShortVideoFragment2.this.mo7227a(i, i2, i3);
            }
        }
    }

    @Override // com.niming.weipa.p298ui.profile.profile_home.BaseLongVideoFragment
    @NotNull
    /* renamed from: u */
    protected BaseEmptyAdapter<VideoInfo2> mo7226u() {
        return new ShortVideoAdapter(this.f28719c);
    }

    @Override // com.niming.weipa.p298ui.profile.profile_home.BaseLongVideoFragment
    /* renamed from: a */
    protected void mo7227a(int i, int i2, int i3) {
        if (m7384t().length() == 0) {
            BaseEmptyAdapter adapter = this.f31412k;
            Intrinsics.checkExpressionValueIsNotNull(adapter, "adapter");
            VideoListActivity.m9145h(this.f28719c, (ArrayList) adapter.getData(), i, 5);
            return;
        }
        Activity activity = this.f28719c;
        BaseEmptyAdapter adapter2 = this.f31412k;
        Intrinsics.checkExpressionValueIsNotNull(adapter2, "adapter");
        VideoListActivity.m9158a(activity, (ArrayList) adapter2.getData(), i, this.f29122h + 1, m7384t(), 15);
    }
}

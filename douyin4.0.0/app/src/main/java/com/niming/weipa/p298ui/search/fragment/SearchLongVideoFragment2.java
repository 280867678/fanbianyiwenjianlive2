package com.niming.weipa.p298ui.search.fragment;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.ConvertUtils;
import com.blankj.utilcode.util.SizeUtils;
import com.lzy.okgo.model.Progress;
import com.niming.baseadapter.BaseAdapter;
import com.niming.baseadapter.BaseEmptyAdapter;
import com.niming.framework.p291a.C5132b;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.focus_on.activity.VideoDetailActivity;
import com.niming.weipa.p298ui.search.adapter.CommonLongVideoAdapter;
import com.niming.weipa.widget.SpaceViewItemLine;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchLongVideoFragment2.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0014J\b\u0010\f\u001a\u00020\rH\u0014J \u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010H\u0014J\b\u0010\u0013\u001a\u00020\rH\u0016J\b\u0010\u0014\u001a\u00020\rH\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u0016"}, m3940d2 = {"Lcom/niming/weipa/ui/search/fragment/SearchLongVideoFragment2;", "Lcom/niming/weipa/ui/search/fragment/BaseSearchVideoFragment;", "()V", "searchVideoRecommand", "", "getSearchVideoRecommand", "()Z", "setSearchVideoRecommand", "(Z)V", "createAdapter", "Lcom/niming/baseadapter/BaseEmptyAdapter;", "Lcom/niming/weipa/model/VideoInfo2;", "initRecyclerView", "", "onVideoItemClick", "position", "", Progress.TAG, "id", "searchBuyKey", "searchBuyRecommend", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.search.fragment.i  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class SearchLongVideoFragment2 extends BaseSearchVideoFragment {

    /* renamed from: j */
    public static final C6340a f32024j = new C6340a(null);

    /* renamed from: m */
    private boolean f32025m;

    /* renamed from: n */
    private HashMap f32026n;

    @Override // com.niming.weipa.p298ui.search.fragment.BaseSearchVideoFragment
    /* renamed from: F */
    public void mo7229F() {
        HashMap hashMap = this.f32026n;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.weipa.p298ui.search.fragment.BaseSearchVideoFragment
    /* renamed from: a */
    public View mo7228a(int i) {
        if (this.f32026n == null) {
            this.f32026n = new HashMap();
        }
        View view = (View) this.f32026n.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f32026n.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.weipa.p298ui.search.fragment.BaseSearchVideoFragment, com.niming.weipa.base.AbstractC5212a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        mo7229F();
    }

    /* renamed from: G */
    public final boolean m7234G() {
        return this.f32025m;
    }

    /* renamed from: d */
    public final void m7233d(boolean z) {
        this.f32025m = z;
    }

    /* compiled from: SearchLongVideoFragment2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, m3940d2 = {"Lcom/niming/weipa/ui/search/fragment/SearchLongVideoFragment2$Companion;", "", "()V", "newInstance", "Lcom/niming/weipa/ui/search/fragment/SearchLongVideoFragment2;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.search.fragment.i$a */
    /* loaded from: classes2.dex */
    public static final class C6340a {
        private C6340a() {
        }

        public /* synthetic */ C6340a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final SearchLongVideoFragment2 m7232a() {
            Bundle bundle = new Bundle();
            SearchLongVideoFragment2 iVar = new SearchLongVideoFragment2();
            iVar.setArguments(bundle);
            return iVar;
        }
    }

    @Override // com.niming.weipa.p298ui.search.fragment.BaseSearchVideoFragment
    /* renamed from: B */
    public void mo7231B() {
        this.f32025m = false;
        XRefreshLayout xRefreshLayout = this.refreshLayout;
        if (xRefreshLayout != null) {
            xRefreshLayout.mo5865N(true);
        }
        HttpHelper2.m11293a().m11199h(this.f29122h, m7384t(), m7399D());
    }

    @Override // com.niming.weipa.p298ui.search.fragment.BaseSearchVideoFragment
    /* renamed from: C */
    public void mo7230C() {
        this.f32025m = true;
        this.refreshLayout.mo5865N(false);
        HttpHelper2.m11293a().m11186k(m7398E());
    }

    @Override // com.niming.weipa.p298ui.profile.profile_home.BaseLongVideoFragment
    @NotNull
    /* renamed from: u */
    protected BaseEmptyAdapter<VideoInfo2> mo7226u() {
        Activity activity = this.f28719c;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        return new CommonLongVideoAdapter(activity);
    }

    @Override // com.niming.weipa.p298ui.profile.profile_home.BaseLongVideoFragment
    /* renamed from: v */
    protected void mo7225v() {
        this.f31412k = mo7226u();
        this.f31412k.setOnItemClickListener(new C6341b());
        SpaceViewItemLine fVar = new SpaceViewItemLine(ConvertUtils.m29091a(10.0f));
        fVar.m6066a(false);
        fVar.m6065b(false);
        this.recyclerView.setPadding(SizeUtils.m30309a(10.0f), SizeUtils.m30309a(0.0f), SizeUtils.m30309a(10.0f), SizeUtils.m30309a(10.0f));
        this.recyclerView.addItemDecoration(fVar);
        RecyclerView recyclerView = this.recyclerView;
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "recyclerView");
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        RecyclerView recyclerView2 = this.recyclerView;
        Intrinsics.checkExpressionValueIsNotNull(recyclerView2, "recyclerView");
        recyclerView2.setAdapter(this.f31412k);
    }

    /* compiled from: SearchLongVideoFragment2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0006"}, m3940d2 = {"<anonymous>", "", "position", "", Progress.TAG, "id", "onItemClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.search.fragment.i$b */
    /* loaded from: classes2.dex */
    static final class C6341b implements BaseAdapter.AbstractC5107a {
        C6341b() {
        }

        @Override // com.niming.baseadapter.BaseAdapter.AbstractC5107a
        /* renamed from: a */
        public final void mo6818a(int i, int i2, int i3) {
            C5132b b = C5132b.m12191b();
            Intrinsics.checkExpressionValueIsNotNull(b, "ClickUtils.getInstance()");
            if (b.m12190c()) {
                SearchLongVideoFragment2.this.mo7227a(i, i2, i3);
            }
        }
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
}

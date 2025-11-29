package com.niming.weipa.p274ui.search.fragment;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.ConvertUtils;
import com.lili.dwalulu.R;
import com.lzy.okgo.model.Progress;
import com.niming.baseadapter.BaseAdapter;
import com.niming.baseadapter.BaseEmptyAdapter;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p272d.HttpHelper2;
import com.niming.weipa.p274ui.hot_video.activity.VideoListActivity;
import com.niming.weipa.p274ui.profile.p281a.ShortVideoAdapter;
import com.niming.weipa.widget.SpaceViewItemLine;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchShortVideoFragment2.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0014J\b\u0010\u0006\u001a\u00020\u0007H\u0014J \u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0014J\b\u0010\r\u001a\u00020\u0007H\u0016J\b\u0010\u000e\u001a\u00020\u0007H\u0016¨\u0006\u0010"}, m3936d2 = {"Lcom/niming/weipa/ui/search/fragment/SearchShortVideoFragment2;", "Lcom/niming/weipa/ui/search/fragment/BaseSearchVideoFragment;", "()V", "createAdapter", "Lcom/niming/baseadapter/BaseEmptyAdapter;", "Lcom/niming/weipa/model/VideoInfo2;", "initRecyclerView", "", "onVideoItemClick", "position", "", Progress.TAG, "id", "searchBuyKey", "searchBuyRecommend", "Companion", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.search.fragment.g  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class SearchShortVideoFragment2 extends BaseSearchVideoFragment {

    /* renamed from: j */
    public static final C5336a f28591j = new C5336a(null);

    /* renamed from: m */
    private HashMap f28592m;

    @Override // com.niming.weipa.p274ui.search.fragment.BaseSearchVideoFragment
    /* renamed from: F */
    public void mo6941F() {
        HashMap hashMap = this.f28592m;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.weipa.p274ui.search.fragment.BaseSearchVideoFragment
    /* renamed from: a */
    public View mo6940a(int i) {
        if (this.f28592m == null) {
            this.f28592m = new HashMap();
        }
        View view = (View) this.f28592m.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f28592m.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.weipa.p274ui.search.fragment.BaseSearchVideoFragment, com.niming.weipa.base.AbstractC4808a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        mo6941F();
    }

    /* compiled from: SearchShortVideoFragment2.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, m3936d2 = {"Lcom/niming/weipa/ui/search/fragment/SearchShortVideoFragment2$Companion;", "", "()V", "newInstance", "Lcom/niming/weipa/ui/search/fragment/SearchShortVideoFragment2;", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.search.fragment.g$a */
    /* loaded from: classes2.dex */
    public static final class C5336a {
        private C5336a() {
        }

        public /* synthetic */ C5336a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final SearchShortVideoFragment2 m6936a() {
            Bundle bundle = new Bundle();
            SearchShortVideoFragment2 gVar = new SearchShortVideoFragment2();
            gVar.setArguments(bundle);
            return gVar;
        }
    }

    @Override // com.niming.weipa.p274ui.search.fragment.BaseSearchVideoFragment
    /* renamed from: B */
    public void mo6943B() {
        this.refreshLayout.mo5944N(true);
        HttpHelper2.m8877a().m8830g(this.f26886h, m7046v(), m7061D());
    }

    @Override // com.niming.weipa.p274ui.search.fragment.BaseSearchVideoFragment
    /* renamed from: C */
    public void mo6942C() {
        this.refreshLayout.mo5944N(false);
        HttpHelper2.m8877a().m8819j(m7060E());
    }

    @Override // com.niming.weipa.p274ui.profile.profile_home.BaseLongVideoFragment
    /* renamed from: u */
    protected void mo6937u() {
        this.f28298k = mo6938t();
        this.f28298k.setOnItemClickListener(new C5337b());
        SpaceViewItemLine cVar = new SpaceViewItemLine(ConvertUtils.m26054a(9.0f));
        cVar.m6141a(true);
        cVar.m6140b(false);
        this.recyclerView.setBackgroundColor(getResources().getColor(R.color.color_18_19_37));
        this.recyclerView.m32970a(cVar);
        RecyclerView recyclerView = this.recyclerView;
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "recyclerView");
        recyclerView.setLayoutManager(new GridLayoutManager(this.f26512c, 2));
        RecyclerView recyclerView2 = this.recyclerView;
        Intrinsics.checkExpressionValueIsNotNull(recyclerView2, "recyclerView");
        recyclerView2.setAdapter(this.f28298k);
    }

    /* compiled from: SearchShortVideoFragment2.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0006"}, m3936d2 = {"<anonymous>", "", "position", "", Progress.TAG, "id", "onItemClick"}, m3935k = 3, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.search.fragment.g$b */
    /* loaded from: classes2.dex */
    static final class C5337b implements BaseAdapter.AbstractC4722a {
        C5337b() {
        }

        @Override // com.niming.baseadapter.BaseAdapter.AbstractC4722a
        /* renamed from: a */
        public final void mo6642a(int i, int i2, int i3) {
            SearchShortVideoFragment2.this.mo6939a(i, i2, i3);
        }
    }

    @Override // com.niming.weipa.p274ui.profile.profile_home.BaseLongVideoFragment
    @NotNull
    /* renamed from: t */
    protected BaseEmptyAdapter<VideoInfo2> mo6938t() {
        return new ShortVideoAdapter(this.f26512c);
    }

    @Override // com.niming.weipa.p274ui.profile.profile_home.BaseLongVideoFragment
    /* renamed from: a */
    protected void mo6939a(int i, int i2, int i3) {
        if (m7046v().length() == 0) {
            BaseEmptyAdapter adapter = this.f28298k;
            Intrinsics.checkExpressionValueIsNotNull(adapter, "adapter");
            VideoListActivity.m8031g(this.f26512c, (ArrayList) adapter.getData(), i, 5);
            return;
        }
        Activity activity = this.f26512c;
        BaseEmptyAdapter adapter2 = this.f28298k;
        Intrinsics.checkExpressionValueIsNotNull(adapter2, "adapter");
        VideoListActivity.m8043a(activity, (ArrayList) adapter2.getData(), i, this.f26886h + 1, m7046v(), 15);
    }
}

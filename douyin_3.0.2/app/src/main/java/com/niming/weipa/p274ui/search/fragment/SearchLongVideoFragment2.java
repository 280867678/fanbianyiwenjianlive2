package com.niming.weipa.p274ui.search.fragment;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.ConvertUtils;
import com.blankj.utilcode.util.SizeUtils;
import com.lili.dwalulu.R;
import com.lzy.okgo.model.Progress;
import com.niming.baseadapter.BaseAdapter;
import com.niming.baseadapter.BaseEmptyAdapter;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p272d.HttpHelper2;
import com.niming.weipa.p274ui.focus_on.activity.VideoDetailActivity;
import com.niming.weipa.p274ui.search.adapter.CommonLongVideoAdapter;
import com.niming.weipa.widget.SpaceViewItemLine;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchLongVideoFragment2.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0014J\b\u0010\f\u001a\u00020\rH\u0014J \u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010H\u0014J\b\u0010\u0013\u001a\u00020\rH\u0016J\b\u0010\u0014\u001a\u00020\rH\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u0016"}, m3936d2 = {"Lcom/niming/weipa/ui/search/fragment/SearchLongVideoFragment2;", "Lcom/niming/weipa/ui/search/fragment/BaseSearchVideoFragment;", "()V", "searchVideoRecommand", "", "getSearchVideoRecommand", "()Z", "setSearchVideoRecommand", "(Z)V", "createAdapter", "Lcom/niming/baseadapter/BaseEmptyAdapter;", "Lcom/niming/weipa/model/VideoInfo2;", "initRecyclerView", "", "onVideoItemClick", "position", "", Progress.TAG, "id", "searchBuyKey", "searchBuyRecommend", "Companion", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.search.fragment.f  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class SearchLongVideoFragment2 extends BaseSearchVideoFragment {

    /* renamed from: j */
    public static final C5334a f28587j = new C5334a(null);

    /* renamed from: m */
    private boolean f28588m;

    /* renamed from: n */
    private HashMap f28589n;

    @Override // com.niming.weipa.p274ui.search.fragment.BaseSearchVideoFragment
    /* renamed from: F */
    public void mo6941F() {
        HashMap hashMap = this.f28589n;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.weipa.p274ui.search.fragment.BaseSearchVideoFragment
    /* renamed from: a */
    public View mo6940a(int i) {
        if (this.f28589n == null) {
            this.f28589n = new HashMap();
        }
        View view = (View) this.f28589n.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f28589n.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.weipa.p274ui.search.fragment.BaseSearchVideoFragment, com.niming.weipa.base.AbstractC4808a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        mo6941F();
    }

    /* renamed from: G */
    public final boolean m6946G() {
        return this.f28588m;
    }

    /* renamed from: d */
    public final void m6945d(boolean z) {
        this.f28588m = z;
    }

    /* compiled from: SearchLongVideoFragment2.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, m3936d2 = {"Lcom/niming/weipa/ui/search/fragment/SearchLongVideoFragment2$Companion;", "", "()V", "newInstance", "Lcom/niming/weipa/ui/search/fragment/SearchLongVideoFragment2;", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.search.fragment.f$a */
    /* loaded from: classes2.dex */
    public static final class C5334a {
        private C5334a() {
        }

        public /* synthetic */ C5334a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final SearchLongVideoFragment2 m6944a() {
            Bundle bundle = new Bundle();
            SearchLongVideoFragment2 fVar = new SearchLongVideoFragment2();
            fVar.setArguments(bundle);
            return fVar;
        }
    }

    @Override // com.niming.weipa.p274ui.search.fragment.BaseSearchVideoFragment
    /* renamed from: B */
    public void mo6943B() {
        this.f28588m = false;
        this.refreshLayout.mo5944N(true);
        HttpHelper2.m8877a().m8826h(this.f26886h, m7046v(), m7061D());
    }

    @Override // com.niming.weipa.p274ui.search.fragment.BaseSearchVideoFragment
    /* renamed from: C */
    public void mo6942C() {
        this.f28588m = true;
        this.refreshLayout.mo5944N(false);
        HttpHelper2.m8877a().m8822i(m7060E());
    }

    @Override // com.niming.weipa.p274ui.profile.profile_home.BaseLongVideoFragment
    @NotNull
    /* renamed from: t */
    protected BaseEmptyAdapter<VideoInfo2> mo6938t() {
        Activity activity = this.f26512c;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        return new CommonLongVideoAdapter(activity);
    }

    /* compiled from: SearchLongVideoFragment2.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0006"}, m3936d2 = {"<anonymous>", "", "position", "", Progress.TAG, "id", "onItemClick"}, m3935k = 3, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.search.fragment.f$b */
    /* loaded from: classes2.dex */
    static final class C5335b implements BaseAdapter.AbstractC4722a {
        C5335b() {
        }

        @Override // com.niming.baseadapter.BaseAdapter.AbstractC4722a
        /* renamed from: a */
        public final void mo6642a(int i, int i2, int i3) {
            SearchLongVideoFragment2.this.mo6939a(i, i2, i3);
        }
    }

    @Override // com.niming.weipa.p274ui.profile.profile_home.BaseLongVideoFragment
    /* renamed from: u */
    protected void mo6937u() {
        this.f28298k = mo6938t();
        this.f28298k.setOnItemClickListener(new C5335b());
        SpaceViewItemLine cVar = new SpaceViewItemLine(ConvertUtils.m26054a(10.0f));
        cVar.m6141a(false);
        cVar.m6140b(false);
        this.recyclerView.setPadding(SizeUtils.m26797a(10.0f), SizeUtils.m26797a(0.0f), SizeUtils.m26797a(10.0f), SizeUtils.m26797a(10.0f));
        this.recyclerView.setBackgroundColor(getResources().getColor(R.color.color_18_19_37));
        this.recyclerView.m32970a(cVar);
        RecyclerView recyclerView = this.recyclerView;
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "recyclerView");
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        RecyclerView recyclerView2 = this.recyclerView;
        Intrinsics.checkExpressionValueIsNotNull(recyclerView2, "recyclerView");
        recyclerView2.setAdapter(this.f28298k);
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
}

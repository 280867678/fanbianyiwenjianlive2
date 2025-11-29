package com.niming.weipa.p298ui.profile.widget;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.beloo.widget.chipslayoutmanager.ChipsLayoutManager;
import com.blankj.utilcode.util.SizeUtils;
import com.lzy.okgo.model.Progress;
import com.niming.baseadapter.BaseAdapter;
import com.niming.framework.base.BaseView;
import com.niming.framework.p291a.C5132b;
import com.niming.framework.p291a.EventUtils;
import com.niming.weipa.C5205R;
import com.niming.weipa.model.NoticeEvent;
import com.niming.weipa.model.SearchBus;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p298ui.profile.adapter.SearchModelAdapter;
import com.niming.weipa.widget.SpaceViewItemLine;
import com.wechat.gogogo_0423.R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchModelItemView.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\f\u001a\u00020\rH\u0014J\b\u0010\u000e\u001a\u00020\u000fH\u0002J\b\u0010\u0010\u001a\u00020\u000fH\u0014J\b\u0010\u0011\u001a\u00020\u000fH\u0014R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u0012"}, m3940d2 = {"Lcom/niming/weipa/ui/profile/widget/SearchModelItemView;", "Lcom/niming/framework/base/BaseView;", "Lcom/niming/weipa/model/VideoInfo2;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "adapter", "Lcom/niming/weipa/ui/profile/adapter/SearchModelAdapter;", "getAdapter", "()Lcom/niming/weipa/ui/profile/adapter/SearchModelAdapter;", "setAdapter", "(Lcom/niming/weipa/ui/profile/adapter/SearchModelAdapter;)V", "getViewRes", "", "initRecyclerView", "", "initView", "update", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.profile.widget.SearchModelItemView */
/* loaded from: classes2.dex */
public final class SearchModelItemView extends BaseView<VideoInfo2> {
    @NotNull

    /* renamed from: a */
    public SearchModelAdapter f31578a;

    /* renamed from: b */
    private HashMap f31579b;

    /* renamed from: a */
    public View m7934a(int i) {
        if (this.f31579b == null) {
            this.f31579b = new HashMap();
        }
        View view = (View) this.f31579b.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f31579b.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: a */
    public void m7935a() {
        HashMap hashMap = this.f31579b;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.item_view_search_model;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchModelItemView(@NotNull Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    @NotNull
    public final SearchModelAdapter getAdapter() {
        SearchModelAdapter oVar = this.f31578a;
        if (oVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        return oVar;
    }

    public final void setAdapter(@NotNull SearchModelAdapter oVar) {
        Intrinsics.checkParameterIsNotNull(oVar, "<set-?>");
        this.f31578a = oVar;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        m7933b();
    }

    /* renamed from: b */
    private final void m7933b() {
        Context context = this.context;
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        this.f31578a = new SearchModelAdapter(context);
        RecyclerView recyclerView = (RecyclerView) m7934a(C5205R.C5207id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "recyclerView");
        SearchModelAdapter oVar = this.f31578a;
        if (oVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        recyclerView.setAdapter(oVar);
        RecyclerView recyclerView2 = (RecyclerView) m7934a(C5205R.C5207id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView2, "recyclerView");
        recyclerView2.setLayoutManager(ChipsLayoutManager.m32304a(getContext()).m32267a());
        SpaceViewItemLine fVar = new SpaceViewItemLine(SizeUtils.m30309a(8.0f));
        fVar.m6066a(false);
        fVar.m6065b(false);
        ((RecyclerView) m7934a(C5205R.C5207id.recyclerView)).addItemDecoration(fVar);
        SearchModelAdapter oVar2 = this.f31578a;
        if (oVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        oVar2.setOnItemClickListener(new C6147a());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SearchModelItemView.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0006"}, m3940d2 = {"<anonymous>", "", "position", "", Progress.TAG, "id", "onItemClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.widget.SearchModelItemView$a */
    /* loaded from: classes2.dex */
    public static final class C6147a implements BaseAdapter.AbstractC5107a {
        C6147a() {
        }

        @Override // com.niming.baseadapter.BaseAdapter.AbstractC5107a
        /* renamed from: a */
        public final void mo6818a(int i, int i2, int i3) {
            C5132b b = C5132b.m12191b();
            Intrinsics.checkExpressionValueIsNotNull(b, "ClickUtils.getInstance()");
            if (!b.m12190c()) {
                VideoInfo2.Keyword keyword = SearchModelItemView.this.getAdapter().getData().get(i);
                Intrinsics.checkExpressionValueIsNotNull(keyword, "adapter.data[position]");
                EventUtils.m12180c(new NoticeEvent(8, new SearchBus(keyword.getKeyword())));
            }
        }
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        SearchModelAdapter oVar = this.f31578a;
        if (oVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        T data = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data, "data");
        oVar.replaceAll(((VideoInfo2) data).getKeywordList());
    }
}

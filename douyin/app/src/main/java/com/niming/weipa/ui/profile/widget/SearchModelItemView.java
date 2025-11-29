package com.niming.weipa.ui.profile.widget;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.beloo.widget.chipslayoutmanager.ChipsLayoutManager;
import com.blankj.utilcode.util.z0;
import com.niming.baseadapter.a;
import com.niming.framework.b.b;
import com.niming.framework.b.d;
import com.niming.framework.base.BaseView;
import com.niming.weipa.R;
import com.niming.weipa.model.NoticeEvent;
import com.niming.weipa.model.SearchBus;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.ui.profile.adapter.o;
import com.niming.weipa.widget.f;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchModelItemView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\f\u001a\u00020\rH\u0014J\b\u0010\u000e\u001a\u00020\u000fH\u0002J\b\u0010\u0010\u001a\u00020\u000fH\u0014J\b\u0010\u0011\u001a\u00020\u000fH\u0014R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u0012"}, d2 = {"Lcom/niming/weipa/ui/profile/widget/SearchModelItemView;", "Lcom/niming/framework/base/BaseView;", "Lcom/niming/weipa/model/VideoInfo2;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "adapter", "Lcom/niming/weipa/ui/profile/adapter/SearchModelAdapter;", "getAdapter", "()Lcom/niming/weipa/ui/profile/adapter/SearchModelAdapter;", "setAdapter", "(Lcom/niming/weipa/ui/profile/adapter/SearchModelAdapter;)V", "getViewRes", "", "initRecyclerView", "", "initView", "update", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class SearchModelItemView extends BaseView<VideoInfo2> {
    @NotNull
    public o o0;
    private HashMap p0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SearchModelItemView.kt */
    /* loaded from: classes2.dex */
    public static final class a implements a.b {
        a() {
        }

        @Override // com.niming.baseadapter.a.b
        public final void a(int i, int i2, int i3) {
            b b2 = b.b();
            Intrinsics.checkExpressionValueIsNotNull(b2, "ClickUtils.getInstance()");
            if (!b2.a()) {
                VideoInfo2.Keyword keyword = SearchModelItemView.this.getAdapter().getData().get(i);
                Intrinsics.checkExpressionValueIsNotNull(keyword, "adapter.data[position]");
                d.b(new NoticeEvent(8, new SearchBus(keyword.getKeyword())));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchModelItemView(@NotNull Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    private final void b() {
        Context context = this.context;
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        this.o0 = new o(context);
        RecyclerView recyclerView = (RecyclerView) a(R.id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "recyclerView");
        o oVar = this.o0;
        if (oVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        recyclerView.setAdapter(oVar);
        RecyclerView recyclerView2 = (RecyclerView) a(R.id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView2, "recyclerView");
        recyclerView2.setLayoutManager(ChipsLayoutManager.a(getContext()).a());
        f fVar = new f(z0.a(8.0f));
        fVar.b(false);
        fVar.d(false);
        ((RecyclerView) a(R.id.recyclerView)).addItemDecoration(fVar);
        o oVar2 = this.o0;
        if (oVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        oVar2.setOnItemClickListener(new a());
    }

    public View a(int i) {
        if (this.p0 == null) {
            this.p0 = new HashMap();
        }
        View view = (View) this.p0.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.p0.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public void a() {
        HashMap hashMap = this.p0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @NotNull
    public final o getAdapter() {
        o oVar = this.o0;
        if (oVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        return oVar;
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return com.wechat.zeroone_twenty_five_0125.R.layout.item_view_search_model;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        b();
    }

    public final void setAdapter(@NotNull o oVar) {
        Intrinsics.checkParameterIsNotNull(oVar, "<set-?>");
        this.o0 = oVar;
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        o oVar = this.o0;
        if (oVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        T data = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data, "data");
        oVar.replaceAll(((VideoInfo2) data).getKeywordList());
    }
}

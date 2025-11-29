package com.niming.weipa.p298ui.discovered.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.niming.baseadapter.BaseAdapter;
import com.niming.weipa.p298ui.discovered.model.RankDetailItem;
import com.niming.weipa.p298ui.discovered.widget.DiscoverRenQiDetailItemView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: DiscoverRenQiDetailAdapter.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\"\u0010\f\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0014J$\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0015\u001a\u00020\u000f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0002H\u0014R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u0017"}, m3940d2 = {"Lcom/niming/weipa/ui/discovered/adapter/DiscoverRenQiDetailAdapter;", "Lcom/niming/baseadapter/BaseAdapter;", "Lcom/niming/weipa/ui/discovered/model/RankDetailItem$DataBean;", "context", "Landroid/content/Context;", "rankType", "", "(Landroid/content/Context;Ljava/lang/String;)V", "getRankType", "()Ljava/lang/String;", "setRankType", "(Ljava/lang/String;)V", "createItemView", "Landroid/view/View;", "viewType", "", "parent", "Landroid/view/ViewGroup;", "onBindView", "", "itemView", "position", "itemData", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.discovered.a.a  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class DiscoverRenQiDetailAdapter extends BaseAdapter<RankDetailItem.DataBean> {
    @NotNull

    /* renamed from: a */
    private String f29462a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoverRenQiDetailAdapter(@NotNull Context context, @NotNull String rankType) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(rankType, "rankType");
        this.f29462a = rankType;
    }

    @NotNull
    /* renamed from: a */
    public final String m10955a() {
        return this.f29462a;
    }

    /* renamed from: a */
    public final void m10951a(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.f29462a = str;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.baseadapter.RecyclerSupportAdapter
    @NotNull
    public View createItemView(@NotNull Context context, int i, @Nullable ViewGroup viewGroup) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        return new DiscoverRenQiDetailItemView(context, this.f29462a);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(@Nullable View view, int i, @Nullable RankDetailItem.DataBean dataBean) {
        if (view instanceof DiscoverRenQiDetailItemView) {
            ((DiscoverRenQiDetailItemView) view).setData(dataBean);
        }
        if (view != null) {
            view.setOnClickListener(new View$OnClickListenerC5327a(i, view, dataBean));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DiscoverRenQiDetailAdapter.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.discovered.a.a$a */
    /* loaded from: classes2.dex */
    public static final class View$OnClickListenerC5327a implements View.OnClickListener {

        /* renamed from: b */
        final /* synthetic */ int f29464b;

        /* renamed from: c */
        final /* synthetic */ View f29465c;

        /* renamed from: d */
        final /* synthetic */ RankDetailItem.DataBean f29466d;

        View$OnClickListenerC5327a(int i, View view, RankDetailItem.DataBean dataBean) {
            this.f29464b = i;
            this.f29465c = view;
            this.f29466d = dataBean;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            BaseAdapter.AbstractC5107a aVar = DiscoverRenQiDetailAdapter.this.listener;
            if (aVar != null) {
                int i = this.f29464b;
                int id = this.f29465c.getId();
                RankDetailItem.DataBean dataBean = this.f29466d;
                aVar.mo6818a(i, id, dataBean != null ? dataBean.getId() : -1);
            }
        }
    }
}

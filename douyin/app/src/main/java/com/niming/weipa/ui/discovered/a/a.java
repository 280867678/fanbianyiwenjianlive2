package com.niming.weipa.ui.discovered.a;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.niming.baseadapter.a;
import com.niming.weipa.ui.discovered.model.RankDetailItem;
import com.niming.weipa.ui.discovered.widget.DiscoverRenQiDetailItemView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: DiscoverRenQiDetailAdapter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\"\u0010\f\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0014J$\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0015\u001a\u00020\u000f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0002H\u0014R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/niming/weipa/ui/discovered/adapter/DiscoverRenQiDetailAdapter;", "Lcom/niming/baseadapter/BaseAdapter;", "Lcom/niming/weipa/ui/discovered/model/RankDetailItem$DataBean;", "context", "Landroid/content/Context;", "rankType", "", "(Landroid/content/Context;Ljava/lang/String;)V", "getRankType", "()Ljava/lang/String;", "setRankType", "(Ljava/lang/String;)V", "createItemView", "Landroid/view/View;", "viewType", "", "parent", "Landroid/view/ViewGroup;", "onBindView", "", "itemView", "position", "itemData", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class a extends com.niming.baseadapter.a<RankDetailItem.DataBean> {
    @NotNull
    private String o0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DiscoverRenQiDetailAdapter.kt */
    /* renamed from: com.niming.weipa.ui.discovered.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class View$OnClickListenerC0297a implements View.OnClickListener {
        final /* synthetic */ int p0;
        final /* synthetic */ View q0;
        final /* synthetic */ RankDetailItem.DataBean r0;

        View$OnClickListenerC0297a(int i, View view, RankDetailItem.DataBean dataBean) {
            this.p0 = i;
            this.q0 = view;
            this.r0 = dataBean;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            a.b bVar = ((com.niming.baseadapter.a) a.this).listener;
            if (bVar != null) {
                int i = this.p0;
                int id = this.q0.getId();
                RankDetailItem.DataBean dataBean = this.r0;
                bVar.a(i, id, dataBean != null ? dataBean.getId() : -1);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(@NotNull Context context, @NotNull String rankType) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(rankType, "rankType");
        this.o0 = rankType;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.baseadapter.p
    @NotNull
    public View createItemView(@NotNull Context context, int i, @Nullable ViewGroup viewGroup) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        return new DiscoverRenQiDetailItemView(context, this.o0);
    }

    @NotNull
    public final String d() {
        return this.o0;
    }

    public final void a(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.o0 = str;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(@Nullable View view, int i, @Nullable RankDetailItem.DataBean dataBean) {
        if (view instanceof DiscoverRenQiDetailItemView) {
            ((DiscoverRenQiDetailItemView) view).setData(dataBean);
        }
        if (view != null) {
            view.setOnClickListener(new View$OnClickListenerC0297a(i, view, dataBean));
        }
    }
}

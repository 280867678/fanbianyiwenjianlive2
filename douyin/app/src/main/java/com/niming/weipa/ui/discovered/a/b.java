package com.niming.weipa.ui.discovered.a;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.niming.baseadapter.a;
import com.niming.weipa.ui.discovered.model.DiscoverRecommendModel;
import com.niming.weipa.ui.discovered.widget.DiscoverSortRecommendViewItem;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: DiscoverTypeCommentAdapter.kt */
/* loaded from: classes2.dex */
public final class b extends a<DiscoverRecommendModel.DataBean> {
    public b(@Nullable Context context) {
        super(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(@Nullable View view, int i, @Nullable DiscoverRecommendModel.DataBean dataBean) {
        if (view instanceof DiscoverSortRecommendViewItem) {
            ((DiscoverSortRecommendViewItem) view).setData(dataBean);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.baseadapter.p
    @NotNull
    public View createItemView(@NotNull Context context, int i, @Nullable ViewGroup viewGroup) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        return new DiscoverSortRecommendViewItem(context);
    }
}

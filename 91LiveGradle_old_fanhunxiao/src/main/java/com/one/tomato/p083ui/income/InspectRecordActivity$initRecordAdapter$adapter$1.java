package com.one.tomato.p083ui.income;

import android.content.Context;
import android.support.p005v7.widget.RecyclerView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter;
import com.totfq.liverr.R;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;

/* renamed from: com.one.tomato.ui.income.InspectRecordActivity$initRecordAdapter$adapter$1 */
/* compiled from: InspectRecordActivity.kt */
public final class InspectRecordActivity$initRecordAdapter$adapter$1 extends BaseRecyclerViewAdapter<String> {
    @Override // com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter
    public void onEmptyRefresh(int i) {
    }

    @Override // com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter
    public void onLoadMore() {
    }

    InspectRecordActivity$initRecordAdapter$adapter$1(InspectRecordActivity inspectRecordActivity, Ref$ObjectRef ref$ObjectRef, Context context, int i, List list, RecyclerView recyclerView) {
        super(context, i, list, recyclerView);
    }

    /* access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, String str) {
        Intrinsics.checkParameterIsNotNull(baseViewHolder, "holder");
        Intrinsics.checkParameterIsNotNull(str, "itemData");
        super.convert(baseViewHolder, (Object) str);
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_title);
        Intrinsics.checkExpressionValueIsNotNull(textView, "tv_title");
        textView.setText(str);
    }
}

package com.one.tomato.mvp.p080ui.peripheral.view;

import android.support.p005v7.widget.RecyclerView;
import android.widget.TextView;
import com.one.tomato.R$id;
import com.one.tomato.mvp.p080ui.peripheral.adapter.NewPostImageItemAdapter;
import com.one.tomato.thirdpart.recyclerview.BaseLinearLayoutManager;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.mvp.ui.peripheral.view.PeripheralDetailActivity$initRecycler$1 */
/* compiled from: PeripheralDetailActivity.kt */
public final class PeripheralDetailActivity$initRecycler$1 extends RecyclerView.OnScrollListener {
    final /* synthetic */ BaseLinearLayoutManager $linearLayoutManager;
    final /* synthetic */ PeripheralDetailActivity this$0;

    PeripheralDetailActivity$initRecycler$1(PeripheralDetailActivity peripheralDetailActivity, BaseLinearLayoutManager baseLinearLayoutManager) {
        this.this$0 = peripheralDetailActivity;
        this.$linearLayoutManager = baseLinearLayoutManager;
    }

    @Override // android.support.p005v7.widget.RecyclerView.OnScrollListener
    public void onScrollStateChanged(RecyclerView recyclerView, int i) {
        List data;
        Intrinsics.checkParameterIsNotNull(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0) {
            int findFirstCompletelyVisibleItemPosition = this.$linearLayoutManager.findFirstCompletelyVisibleItemPosition();
            TextView textView = (TextView) this.this$0._$_findCachedViewById(R$id.text_show_index);
            if (textView != null) {
                StringBuilder sb = new StringBuilder();
                sb.append(findFirstCompletelyVisibleItemPosition + 1);
                sb.append('/');
                NewPostImageItemAdapter newPostImageItemAdapter = this.this$0.adapter;
                sb.append((newPostImageItemAdapter == null || (data = newPostImageItemAdapter.getData()) == null) ? null : Integer.valueOf(data.size()));
                textView.setText(sb.toString());
            }
        }
    }
}

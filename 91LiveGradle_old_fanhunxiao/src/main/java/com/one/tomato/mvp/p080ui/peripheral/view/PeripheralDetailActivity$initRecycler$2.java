package com.one.tomato.mvp.p080ui.peripheral.view;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.tomato.mvp.p080ui.showimage.ImageShowActivity;
import java.util.ArrayList;
import java.util.List;
import kotlin.TypeCastException;

/* access modifiers changed from: package-private */
/* renamed from: com.one.tomato.mvp.ui.peripheral.view.PeripheralDetailActivity$initRecycler$2 */
/* compiled from: PeripheralDetailActivity.kt */
public final class PeripheralDetailActivity$initRecycler$2 implements BaseQuickAdapter.OnItemClickListener {
    final /* synthetic */ PeripheralDetailActivity this$0;

    PeripheralDetailActivity$initRecycler$2(PeripheralDetailActivity peripheralDetailActivity) {
        this.this$0 = peripheralDetailActivity;
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
    public final void onItemClick(BaseQuickAdapter<Object, BaseViewHolder> baseQuickAdapter, View view, int i) {
        ImageShowActivity.Companion companion = ImageShowActivity.Companion;
        PeripheralDetailActivity peripheralDetailActivity = this.this$0;
        List<Object> data = baseQuickAdapter != null ? baseQuickAdapter.getData() : null;
        if (data != null) {
            companion.startActivity(peripheralDetailActivity, (ArrayList) data, i);
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type java.util.ArrayList<com.one.tomato.entity.ImageBean>");
    }
}

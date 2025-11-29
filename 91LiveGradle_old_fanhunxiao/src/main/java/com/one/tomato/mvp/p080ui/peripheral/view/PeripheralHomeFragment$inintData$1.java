package com.one.tomato.mvp.p080ui.peripheral.view;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.tomato.entity.PeripheralBean;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.mvp.ui.peripheral.view.PeripheralHomeFragment$inintData$1 */
/* compiled from: PeripheralHomeFragment.kt */
final class PeripheralHomeFragment$inintData$1 implements BaseQuickAdapter.OnItemClickListener {
    final /* synthetic */ PeripheralHomeFragment this$0;

    PeripheralHomeFragment$inintData$1(PeripheralHomeFragment peripheralHomeFragment) {
        this.this$0 = peripheralHomeFragment;
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
    public final void onItemClick(BaseQuickAdapter<Object, BaseViewHolder> baseQuickAdapter, View view, int i) {
        Intrinsics.checkExpressionValueIsNotNull(baseQuickAdapter, "adapter");
        Object obj = baseQuickAdapter.getData().get(i);
        if (obj != null) {
            PeripheralDetailActivity.Companion.startAct(this.this$0.getMContext(), ((PeripheralBean) obj).getUid());
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.one.tomato.entity.PeripheralBean");
    }
}

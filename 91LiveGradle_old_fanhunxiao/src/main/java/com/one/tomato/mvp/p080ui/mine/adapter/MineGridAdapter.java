package com.one.tomato.mvp.p080ui.mine.adapter;

import android.content.Context;
import android.support.p005v7.widget.RecyclerView;
import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.tomato.entity.C2388Ad;
import com.one.tomato.entity.MineItem;
import com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter;
import com.totfq.liverr.R;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.mvp.ui.mine.adapter.MineGridAdapter */
/* compiled from: MineGridAdapter.kt */
public final class MineGridAdapter extends BaseRecyclerViewAdapter<MineItem> {
    public MineGridAdapterListener listener;

    /* renamed from: com.one.tomato.mvp.ui.mine.adapter.MineGridAdapter$MineGridAdapterListener */
    /* compiled from: MineGridAdapter.kt */
    public interface MineGridAdapterListener {
        void onItemClick(int i);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public MineGridAdapter(Context context, List<? extends MineItem> list, RecyclerView recyclerView) {
        super(context, R.layout.item_mine_grid, list, recyclerView);
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(list, C2388Ad.TYPE_LIST);
        Intrinsics.checkParameterIsNotNull(recyclerView, "recyclerView");
    }

    /* access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, MineItem mineItem) {
        super.convert(baseViewHolder, (Object) mineItem);
        String str = null;
        if (baseViewHolder != null) {
            Integer valueOf = mineItem != null ? Integer.valueOf(mineItem.resId) : null;
            if (valueOf != null) {
                baseViewHolder.setImageResource(R.id.iv_res, valueOf.intValue());
            } else {
                Intrinsics.throwNpe();
                throw null;
            }
        }
        if (baseViewHolder != null) {
            if (mineItem != null) {
                str = mineItem.name;
            }
            baseViewHolder.setText(R.id.tv_title, str);
        }
    }

    @Override // com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter
    public void onRecyclerItemClick(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
        super.onRecyclerItemClick(baseQuickAdapter, view, i);
        MineGridAdapterListener mineGridAdapterListener = this.listener;
        if (mineGridAdapterListener != null) {
            mineGridAdapterListener.onItemClick(i);
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("listener");
            throw null;
        }
    }

    public final void setOnMineGridAdapterListener(MineGridAdapterListener mineGridAdapterListener) {
        Intrinsics.checkParameterIsNotNull(mineGridAdapterListener, "listener");
        this.listener = mineGridAdapterListener;
    }
}

package com.one.cucumber.main.channel;

import android.content.Context;
import android.os.Vibrator;
import android.support.p022v7.widget.GridLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.support.p022v7.widget.StaggeredGridLayoutManager;
import android.support.p022v7.widget.helper.ItemTouchHelper;

/* loaded from: classes4.dex */
public class ChannelButtonCallback extends ItemTouchHelper.Callback {

    /* renamed from: a */
    private final Context f30756a;

    @Override // android.support.p022v7.widget.helper.ItemTouchHelper.Callback
    public boolean isItemViewSwipeEnabled() {
        return false;
    }

    @Override // android.support.p022v7.widget.helper.ItemTouchHelper.Callback
    public boolean isLongPressDragEnabled() {
        return false;
    }

    @Override // android.support.p022v7.widget.helper.ItemTouchHelper.Callback
    public void onSwiped(RecyclerView.ViewHolder viewHolder, int i) {
    }

    public ChannelButtonCallback(Context context) {
        this.f30756a = context;
    }

    @Override // android.support.p022v7.widget.helper.ItemTouchHelper.Callback
    public int getMovementFlags(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        return makeMovementFlags(((layoutManager instanceof GridLayoutManager) || (layoutManager instanceof StaggeredGridLayoutManager)) ? 15 : 3, 0);
    }

    @Override // android.support.p022v7.widget.helper.ItemTouchHelper.Callback
    public boolean onMove(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2) {
        if (viewHolder.getItemViewType() != viewHolder2.getItemViewType()) {
            return false;
        }
        if (!(recyclerView.getAdapter() instanceof AbstractC9253b)) {
            return true;
        }
        ((AbstractC9253b) recyclerView.getAdapter()).mo38957a(viewHolder.getAdapterPosition(), viewHolder2.getAdapterPosition());
        return true;
    }

    @Override // android.support.p022v7.widget.helper.ItemTouchHelper.Callback
    public void onSelectedChanged(RecyclerView.ViewHolder viewHolder, int i) {
        ((Vibrator) this.f30756a.getSystemService("vibrator")).vibrate(70L);
        if (i != 0 && (viewHolder instanceof AbstractC9252a)) {
            ((AbstractC9252a) viewHolder).m40655a();
        }
        super.onSelectedChanged(viewHolder, i);
    }

    @Override // android.support.p022v7.widget.helper.ItemTouchHelper.Callback
    public void clearView(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
        if (viewHolder instanceof AbstractC9252a) {
            ((AbstractC9252a) viewHolder).m40654b();
        }
        super.clearView(recyclerView, viewHolder);
    }
}

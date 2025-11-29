package p477jc.helper;

import android.graphics.Canvas;
import android.support.p022v7.widget.RecyclerView;
import android.view.View;
import p477jc.helper.WeSwipeHelper;

/* renamed from: jc.helper.WeSwipeCallback */
/* loaded from: classes.dex */
public class WeSwipeCallback extends WeSwipeHelper.Callback {
    private int mRecoverAnimationDuration = 250;
    private boolean mSwipeEnable = true;

    @Override // p477jc.helper.WeSwipeHelper.Callback
    public final boolean onMove(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2) {
        return false;
    }

    @Override // p477jc.helper.WeSwipeHelper.Callback
    public void onSwiped(RecyclerView.ViewHolder viewHolder, int i) {
    }

    public void setRecoverAnimationDuration(int i) {
        this.mRecoverAnimationDuration = i;
    }

    public void setSwipeEnable(boolean z) {
        this.mSwipeEnable = z;
    }

    @Override // p477jc.helper.WeSwipeHelper.Callback
    public boolean isItemViewSwipeEnabled() {
        return this.mSwipeEnable;
    }

    @Override // p477jc.helper.WeSwipeHelper.Callback
    public int getMovementFlags(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
        return makeMovementFlags(0, 17);
    }

    @Override // p477jc.helper.WeSwipeHelper.Callback
    public long getRecoveryAnimationDuration() {
        return this.mRecoverAnimationDuration;
    }

    @Override // p477jc.helper.WeSwipeHelper.Callback
    public void onChildDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, View view, float f, float f2, int i, boolean z, float f3) {
        if (view != null) {
            float f4 = -f3;
            if (f >= f4) {
                f4 = f;
            }
            view.setTranslationX(f4);
        }
    }

    @Override // p477jc.helper.WeSwipeHelper.Callback
    public void clearView(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
        super.clearView(recyclerView, viewHolder);
    }

    @Override // p477jc.helper.WeSwipeHelper.Callback
    public void onSelectedChanged(RecyclerView.ViewHolder viewHolder, int i) {
        super.onSelectedChanged(viewHolder, i);
    }
}

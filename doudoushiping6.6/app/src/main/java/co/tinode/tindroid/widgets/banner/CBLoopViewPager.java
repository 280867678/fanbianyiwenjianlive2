package co.tinode.tindroid.widgets.banner;

import android.content.Context;
import android.support.p022v7.widget.RecyclerView;
import android.util.AttributeSet;

/* loaded from: classes2.dex */
public class CBLoopViewPager extends RecyclerView {
    public static final int FLING_MAX_VELOCITY = 3000;
    public static final float FLING_SCALE_DOWN_FACTOR = 0.5f;
    public static boolean mEnableLimitVelocity = true;

    public CBLoopViewPager(Context context) {
        super(context);
    }

    public CBLoopViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public CBLoopViewPager(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    private int solveVelocity(int i) {
        return i > 0 ? Math.min(i, 3000) : Math.max(i, -3000);
    }

    @Override // android.support.p022v7.widget.RecyclerView
    public boolean fling(int i, int i2) {
        if (mEnableLimitVelocity) {
            i = solveVelocity(i);
            i2 = solveVelocity(i2);
        }
        return super.fling(i, i2);
    }
}

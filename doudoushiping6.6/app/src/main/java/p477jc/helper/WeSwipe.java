package p477jc.helper;

import android.support.p022v7.widget.RecyclerView;
import android.util.Log;
import p477jc.helper.WeSwipeHelper;

/* renamed from: jc.helper.WeSwipe */
/* loaded from: classes.dex */
public class WeSwipe {
    private int mDuration;
    private int mPrivateFlag;
    private WeSwipeHelper mSwipeHelper;
    private final String TAG = "WeSwipe";
    private final int FLAG_MASK = 1;
    private int FLAG = 0;

    public boolean swipeEnable() {
        haveInit();
        return this.mSwipeHelper.swipeEnable();
    }

    public boolean isDebug() {
        return (this.mPrivateFlag & 8) != 0;
    }

    public static WeSwipe attach(RecyclerView recyclerView) {
        if (recyclerView != null) {
            return new WeSwipe().init(recyclerView);
        }
        throw new NullPointerException("WeSwipe : RecyclerView cannot be null !");
    }

    public WeSwipe setEnable(boolean z) {
        if (!haveInit()) {
            return this;
        }
        if (z) {
            this.mPrivateFlag |= 4;
        }
        WeSwipeHelper.Callback callback = this.mSwipeHelper.getCallback();
        if (callback instanceof WeSwipeCallback) {
            ((WeSwipeCallback) callback).setSwipeEnable(z);
        }
        return this;
    }

    public WeSwipe setRecoverAnimationDuration(int i) {
        if (!haveInit()) {
            return this;
        }
        this.mDuration = i;
        WeSwipeHelper.Callback callback = this.mSwipeHelper.getCallback();
        if (callback instanceof WeSwipeCallback) {
            ((WeSwipeCallback) callback).setRecoverAnimationDuration(i);
        }
        return this;
    }

    public WeSwipe setType(int i) {
        if (!haveInit()) {
            return this;
        }
        if ((i & 3) != 0) {
            this.mSwipeHelper.setItemSlideType(i);
        } else if (isDebug()) {
            Log.e("WeSwipe", "Please choose the right type: SWIPE_ITEM_TYPE_DEFAULT Or SWIPE_ITEM_TYPE_FLOWING .");
        }
        return this;
    }

    public WeSwipe isDebug(boolean z) {
        this.mPrivateFlag &= -9;
        return this;
    }

    private WeSwipe init(RecyclerView recyclerView) {
        this.mPrivateFlag = this.FLAG;
        this.mSwipeHelper = new WeSwipeHelper(new WeSwipeCallback());
        this.mSwipeHelper.attachToRecyclerView(recyclerView);
        this.mPrivateFlag |= 2;
        return this;
    }

    private boolean haveInit() {
        if ((this.mPrivateFlag & 2) != 0) {
            return this.mSwipeHelper != null;
        }
        throw new NullPointerException("WeSwipe : An unexpected error occurred in the init process !");
    }
}

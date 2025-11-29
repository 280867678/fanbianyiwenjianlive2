package com.slzhibo.library.ui.view.custom;

import android.view.ViewGroup.MarginLayoutParams;
import com.slzhibo.library.utils.SoftKeyBoardListener.OnSoftKeyBoardChangeListener;

class AnchorLiveEndView$3 implements OnSoftKeyBoardChangeListener {
    final /* synthetic */ AnchorLiveEndView this$0;

    AnchorLiveEndView$3(AnchorLiveEndView anchorLiveEndView) {
        this.this$0 = anchorLiveEndView;
    }

    public void keyBoardShow(int i) {
        MarginLayoutParams marginLayoutParams = (MarginLayoutParams) AnchorLiveEndView.access$100(this.this$0).getLayoutParams();
        marginLayoutParams.topMargin = -((i * 2) / 3);
        AnchorLiveEndView.access$100(this.this$0).setLayoutParams(marginLayoutParams);
    }

    public void keyBoardHide(int i) {
        MarginLayoutParams marginLayoutParams = (MarginLayoutParams) AnchorLiveEndView.access$100(this.this$0).getLayoutParams();
        marginLayoutParams.topMargin = 0;
        AnchorLiveEndView.access$100(this.this$0).setLayoutParams(marginLayoutParams);
    }
}

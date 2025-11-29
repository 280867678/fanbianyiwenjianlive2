package com.seven.movie.common.base;

import android.view.View;
import com.seven.movie.commonres.widget.TitleTheme.TitleThemeClick;

class HLWBaseFragment$1 implements TitleThemeClick {
    final /* synthetic */ HLWBaseFragment this$0;

    HLWBaseFragment$1(HLWBaseFragment hLWBaseFragment) {
        this.this$0 = hLWBaseFragment;
    }

    public void onLeftClick() {
        this.this$0.onLeftTitleClick();
    }

    public void onRightClick() {
        this.this$0.onRightTitleClick();
    }

    public void onRightClick(View view) {
        this.this$0.onRightTitleClick(view);
    }
}

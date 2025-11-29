package com.seven.movie.common.base;

import android.view.View;
import com.seven.movie.commonres.widget.TitleTheme.TitleThemeClick;

class HLWBaseActivity$1 implements TitleThemeClick {
    final /* synthetic */ HLWBaseActivity this$0;

    HLWBaseActivity$1(HLWBaseActivity hLWBaseActivity) {
        this.this$0 = hLWBaseActivity;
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

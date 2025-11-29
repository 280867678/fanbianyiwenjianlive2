package com.gen.mh.webapps.build.toolbar;

import android.view.View;

/* loaded from: classes.dex */
public interface ToolBar {
    View getView();

    void hideHomeButton(boolean z);

    void release();

    void setBackClickListener(View.OnClickListener onClickListener);

    void setNavigationBarColor(int i);

    void setNavigationBarTitle(String str);

    void setTextColor(int i);
}

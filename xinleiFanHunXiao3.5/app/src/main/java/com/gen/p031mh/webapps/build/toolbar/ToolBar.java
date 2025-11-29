package com.gen.p031mh.webapps.build.toolbar;

import android.view.View;

/* renamed from: com.gen.mh.webapps.build.toolbar.ToolBar */
/* loaded from: classes7.dex */
public interface ToolBar {
    View getView();

    void hideHomeButton(boolean z);

    void release();

    void setBackClickListener(View.OnClickListener onClickListener);

    void setNavigationBarColor(int i);

    void setNavigationBarTitle(String str);

    void setTextColor(int i);
}

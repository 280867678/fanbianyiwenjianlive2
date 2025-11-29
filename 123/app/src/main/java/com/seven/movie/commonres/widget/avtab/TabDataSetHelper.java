package com.seven.movie.commonres.widget.avtab;

import android.content.res.ColorStateList;
import com.common.use.delayclick.HOnClickListener;
import com.seven.movie.commonres.widget.tablayout.SmartTabLayout;

/* loaded from: classes10.dex */
public interface TabDataSetHelper {
    SmartTabLayout getSmartTabLayout();

    void setBottomViewShow(boolean z);

    void setClickTabListener(ClickTabListener clickTabListener);

    void setDefaultTextColor(ColorStateList colorStateList);

    void setDefaultTextSize(float f);

    void setDividerColor(int i);

    void setFilterViewImageRes(int i);

    void setHistoryViewImageRes(int i);

    void setIndicatorColor(int i);

    void setIndicatorThickness(int i);

    void setIndicatorWidth(int i);

    void setScanViewImageRes(int i);

    void setSearchViewBackgroundRes(int i);

    void setSearchViewImageRes(int i);

    void setSelectTextSize(float f);

    void setTextColor(int i);

    void showChannel(boolean z);

    void showDownHistory(boolean z);

    void showFilter(boolean z);

    void showNew(boolean z);

    void showPageIcon(int i, HOnClickListener hOnClickListener);

    void showScan(boolean z);
}

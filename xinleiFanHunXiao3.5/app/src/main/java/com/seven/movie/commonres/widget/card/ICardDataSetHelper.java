package com.seven.movie.commonres.widget.card;

import android.view.View;
import androidx.annotation.ColorInt;
import java.util.List;

/* loaded from: classes10.dex */
public interface ICardDataSetHelper {
    void bottomViewPaddingHorizontal(int i);

    LabelView getLeftTipsView();

    View getPicView();

    void setLabelData(List<String> list);

    void setLeftFontColor(@ColorInt int i);

    void setLeftShow(boolean z);

    void setLeftTips(String str);

    void setLeftTipsBg(@ColorInt int i);

    void setRightCheck(boolean z);

    void setRightCheckVisible(boolean z);

    void setSubTitle(String str);

    void setSubTitleShow(boolean z);

    void setTitle(String str);

    void setTitle(String str, String str2);

    void showTipOne(boolean z);

    void showTipTwo(boolean z);
}

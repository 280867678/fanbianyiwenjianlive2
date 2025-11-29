package com.seven.movie.commonres.widget;

import android.graphics.drawable.Drawable;
import android.view.View;

/* loaded from: classes10.dex */
public interface TitleTheme {

    /* loaded from: classes10.dex */
    public interface TitleThemeClick {
        void onLeftClick();

        void onRightClick();

        void onRightClick(View view);
    }

    void chooseGreyTheme();

    void chooseTransparentTheme();

    void chooseWhiteTheme();

    int getTitleHeight();

    void hasBackAndTitle(String str);

    void hasBackAndTitleAndRTxt(String str, String str2);

    void hasNoTitle();

    void hasOnlyTitle(String str);

    void hasTitleAndRTxt(String str, String str2);

    void hideRightTxt();

    void isLight(boolean z);

    void isLine(boolean z);

    View provideTitleBarView();

    void setImmersiveTitle();

    void setLeftResId(int i);

    void setRightRedPoint(int i);

    void setRightTextColor(int i);

    void setRightTxtDrawable(Drawable drawable);

    void setRightTxtDrawable2(Drawable drawable);

    void setTitleBarBg(int i);

    void setTitleColor(int i);

    void setTitleThemeClick(TitleThemeClick titleThemeClick);

    void showRightText(boolean z);

    void upDataTitleBg(int i);

    void upDataTitleResIdBg(int i);

    void updateLeftRes(int i);

    void updateRightTextAndDrawable(String str, Drawable drawable);

    void updateRightTxt(String str);

    void updateRightTxtColor(int i);

    void updateTitle(String str);
}

package com.seven.movie.actress.mvp.contract;

import android.app.Activity;
import com.jess.arms.mvp.IView;
import com.seven.movie.commonservice.actress.bean.PActress;
import com.seven.movie.commonservice.content.bean.McnInfoDetailInfop;
import com.seven.movie.commonservice.svideo.bean.ShortAuthorRep;

public interface ActressDetailContract$View extends IView {
    void cancelCollect(String str);

    void collected(String str);

    Activity getActivity();

    void setActressBackgroundColor(int i);

    void setBackBlackIcon();

    void setBackWhiteIcon();

    void setSearchHit(String str);

    void setTitleAlpha(float f);

    void setTitleBackgroundColor(int i);

    void setTitleBackgroundResource(int i);

    void setTitleBlackColor();

    void setTitleText(String str);

    void setTitleWhiteColor();

    void showAVIntro(PActress pActress);

    void showAVIntro(ShortAuthorRep shortAuthorRep);

    void showLine(boolean z);

    void showMCNIntro(McnInfoDetailInfop mcnInfoDetailInfop);

    void showSearchBtn(boolean z);

    void showUpIntro(McnInfoDetailInfop mcnInfoDetailInfop);
}

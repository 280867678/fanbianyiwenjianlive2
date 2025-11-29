package com.seven.movie.actress.mvp.contract;

import android.app.Activity;
import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;
import com.seven.movie.commonservice.actress.bean.PActress;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.content.bean.McnInfoDetailInfop;
import com.seven.movie.commonservice.svideo.bean.ShortAuthorRep;
import io.reactivex.Observable;

/* loaded from: classes8.dex */
public interface ActressDetailContract {

    /* loaded from: classes8.dex */
    public interface Model extends IModel {
        Observable<BaseRep<PActress>> queryFemaleById(int i);
    }

    /* loaded from: classes8.dex */
    public interface View extends IView {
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
}

package com.seven.movie.user.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;
import com.seven.movie.commonres.entity.PostFile;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.uploadfile.bean.PhoneMedia;
import com.seven.movie.commonservice.user.bean.Feedbackq;
import io.reactivex.Observable;
import java.util.List;

/* loaded from: classes6.dex */
public interface FeedBackDetailContract {

    /* loaded from: classes6.dex */
    public interface Model extends IModel {
        Observable<BaseRep<Boolean>> submitFeedBack(Feedbackq feedbackq);
    }

    /* loaded from: classes6.dex */
    public interface View extends IView {
        String getEtUserFeedBackText();

        List<PostFile> getPostfile();

        void hiddenNewLoading();

        void setPhoneMedia(PhoneMedia phoneMedia);

        void showNewLoading();
    }
}

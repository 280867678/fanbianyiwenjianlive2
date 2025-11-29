package com.seven.movie.lvideo.mvp.contract;

import android.content.Context;
import com.jess.arms.mvp.IModel;
import com.seven.movie.common.mvp.IPageView;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.lvideo.bean.CommentBean;
import com.seven.movie.commonservice.lvideo.bean.CommentLikeResponse;
import com.seven.movie.commonservice.lvideo.bean.CommentReportResponse;
import com.seven.movie.commonservice.lvideo.bean.CommentRequestBean;
import com.seven.movie.commonservice.lvideo.bean.CommentSubmitResponse;
import com.seven.movie.commonservice.svideo.bean.ShortAuthorRep;
import io.reactivex.Observable;
import java.util.List;

/* loaded from: classes14.dex */
public interface CommentVIewContract {

    /* loaded from: classes14.dex */
    public interface Model extends IModel {
        Observable<BaseRep<CommentLikeResponse>> likeComment(int i);

        Observable<BaseRep<List<CommentBean>>> queryComment(BasePageReq basePageReq);

        Observable<BaseRep<CommentReportResponse>> reportComment(int i);

        Observable<BaseRep<CommentSubmitResponse>> submitComment(CommentRequestBean commentRequestBean);

        Observable<BaseRep<ShortAuthorRep>> upUserInfo(int i);
    }

    /* loaded from: classes14.dex */
    public interface View extends IPageView {
        Context getMContext();

        void setCommentNum(int i);

        void submitUpdateComment(int i);
    }
}

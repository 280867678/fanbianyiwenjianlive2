package com.seven.movie.lvideo.mvp.contract;

import com.jess.arms.mvp.IModel;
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

public interface CommentVIewContract$Model extends IModel {
    Observable<BaseRep<CommentLikeResponse>> likeComment(int i);

    Observable<BaseRep<List<CommentBean>>> queryComment(BasePageReq basePageReq);

    Observable<BaseRep<CommentReportResponse>> reportComment(int i);

    Observable<BaseRep<CommentSubmitResponse>> submitComment(CommentRequestBean commentRequestBean);

    Observable<BaseRep<ShortAuthorRep>> upUserInfo(int i);
}

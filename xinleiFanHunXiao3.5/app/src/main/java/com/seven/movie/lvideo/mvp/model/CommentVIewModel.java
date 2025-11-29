package com.seven.movie.lvideo.mvp.model;

import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.lvideo.bean.CommentBean;
import com.seven.movie.commonservice.lvideo.bean.CommentLikeResponse;
import com.seven.movie.commonservice.lvideo.bean.CommentReportResponse;
import com.seven.movie.commonservice.lvideo.bean.CommentRequestBean;
import com.seven.movie.commonservice.lvideo.bean.CommentSubmitResponse;
import com.seven.movie.commonservice.svideo.bean.ShortAuthorRep;
import com.seven.movie.lvideo.mvp.contract.CommentVIewContract;
import com.seven.movie.lvideo.mvp.model.api.Api;
import io.reactivex.Observable;
import java.util.List;

/* loaded from: classes14.dex */
public class CommentVIewModel extends HBaseModel implements CommentVIewContract.Model {
    public CommentVIewModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }

    @Override // com.seven.movie.lvideo.mvp.contract.CommentVIewContract.Model
    public Observable<BaseRep<List<CommentBean>>> queryComment(BasePageReq basePageReq) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).queryComment(basePageReq);
    }

    @Override // com.seven.movie.lvideo.mvp.contract.CommentVIewContract.Model
    public Observable<BaseRep<CommentSubmitResponse>> submitComment(CommentRequestBean commentRequestBean) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).submitComment(convertBaseReq(commentRequestBean));
    }

    @Override // com.seven.movie.lvideo.mvp.contract.CommentVIewContract.Model
    public Observable<BaseRep<CommentLikeResponse>> likeComment(int i) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).likeComment(convertBaseReq(Integer.valueOf(i)));
    }

    @Override // com.seven.movie.lvideo.mvp.contract.CommentVIewContract.Model
    public Observable<BaseRep<CommentReportResponse>> reportComment(int i) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).reportComment(convertBaseReq(Integer.valueOf(i)));
    }

    @Override // com.seven.movie.lvideo.mvp.contract.CommentVIewContract.Model
    public Observable<BaseRep<ShortAuthorRep>> upUserInfo(int i) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).upUserInfo(convertBaseReq(Integer.valueOf(i)));
    }
}

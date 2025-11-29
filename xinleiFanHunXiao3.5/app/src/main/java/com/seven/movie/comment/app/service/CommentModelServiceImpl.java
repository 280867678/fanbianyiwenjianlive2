package com.seven.movie.comment.app.service;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.seven.movie.comment.mvp.model.api.Api;
import com.seven.movie.comment.mvp.model.entity.PLikeComment;
import com.seven.movie.comment.mvp.model.entity.PReportComment;
import com.seven.movie.comment.mvp.model.entity.PSubmitComment;
import com.seven.movie.comment.mvp.model.entity.QSubmitComment;
import com.seven.movie.common.Transformer;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.comment.bean.PQueryComment;
import com.seven.movie.commonservice.comment.bean.QQueryComment;
import com.seven.movie.commonservice.comment.service.CommentModelService;
import com.seven.movie.commonservice.common.HModelService;
import com.seven.movie.commonservice.common.NetModelCallback;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(name = "评论", path = RouterHub.COMMENT_MODEL_SERVICE)
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tJ\u001c\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\r2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u000e0\tJ*\u0010\u000f\u001a\u00020\u00052\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\u00112\u0014\u0010\b\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u0012\u0018\u00010\tJ*\u0010\u0006\u001a\u0016\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u0015\u0018\u00010\u00142\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\u0011H\u0016J\u001c\u0010\u0016\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\r2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00170\tJ\u001c\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00192\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u001a0\t¨\u0006\u001b"}, m104d2 = {"Lcom/seven/movie/comment/app/service/CommentModelServiceImpl;", "Lcom/seven/movie/commonservice/common/HModelService;", "Lcom/seven/movie/commonservice/comment/service/CommentModelService;", "()V", "deleteComment", "", "queryComment", "Lcom/seven/movie/commonservice/comment/bean/QQueryComment;", "callback", "Lcom/seven/movie/commonservice/common/NetModelCallback;", "", "likeComment", "commentId", "", "Lcom/seven/movie/comment/mvp/model/entity/PLikeComment;", "queryChildComment", "request", "Lcom/seven/movie/commonservice/api/BasePageReq;", "", "Lcom/seven/movie/commonservice/comment/bean/PQueryComment;", "Lio/reactivex/Observable;", "Lcom/seven/movie/commonservice/api/BaseRep;", "reportComment", "Lcom/seven/movie/comment/mvp/model/entity/PReportComment;", "submitComment", "Lcom/seven/movie/comment/mvp/model/entity/QSubmitComment;", "Lcom/seven/movie/comment/mvp/model/entity/PSubmitComment;", "module_comment_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes9.dex */
public final class CommentModelServiceImpl extends HModelService implements CommentModelService {
    @Override // com.seven.movie.commonservice.comment.service.CommentModelService
    @Nullable
    public Observable<BaseRep<List<PQueryComment>>> queryComment(@NotNull BasePageReq<QQueryComment> request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return ((Api) getApi(Api.class)).queryComment(request);
    }

    public final void queryChildComment(@NotNull BasePageReq<QQueryComment> request, @Nullable final NetModelCallback<List<PQueryComment>> netModelCallback) {
        Intrinsics.checkNotNullParameter(request, "request");
        ((Api) getApi(Api.class)).queryChildComment(request).compose(Transformer.getInstance().composeNoLoading()).subscribe(new ResultHandleSubscriber<List<PQueryComment>>() { // from class: com.seven.movie.comment.app.service.CommentModelServiceImpl$queryChildComment$1
            public void onSuccessHandler(@Nullable List<PQueryComment> list) {
                NetModelCallback netModelCallback2 = NetModelCallback.this;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(list);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerMsg(@NotNull String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.onErrorHandlerMsg(msg);
                NetModelCallback netModelCallback2 = NetModelCallback.this;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(msg);
                }
            }
        });
    }

    public final void submitComment(@NotNull QSubmitComment submitComment, @NotNull final NetModelCallback<PSubmitComment> callback) {
        Intrinsics.checkNotNullParameter(submitComment, "submitComment");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ((Api) getApi(Api.class)).submitComment(convertBaseReq(submitComment)).compose(Transformer.getInstance().composeNoLoading()).subscribe(new ResultHandleSubscriber<PSubmitComment>() { // from class: com.seven.movie.comment.app.service.CommentModelServiceImpl$submitComment$1
            public void onSuccessHandler(@NotNull PSubmitComment data) {
                Intrinsics.checkNotNullParameter(data, "data");
                NetModelCallback netModelCallback = NetModelCallback.this;
                if (netModelCallback != null) {
                    netModelCallback.onSuccess(data);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerMsg(@NotNull String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.onErrorHandlerMsg(msg);
                NetModelCallback netModelCallback = NetModelCallback.this;
                if (netModelCallback != null) {
                    netModelCallback.onFail(msg);
                }
            }
        });
    }

    public final void likeComment(int i, @NotNull final NetModelCallback<PLikeComment> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ((Api) getApi(Api.class)).likeComment(convertBaseReq(Integer.valueOf(i))).compose(Transformer.getInstance().composeNoLoading()).subscribe(new ResultHandleSubscriber<PLikeComment>() { // from class: com.seven.movie.comment.app.service.CommentModelServiceImpl$likeComment$1
            public void onSuccessHandler(@Nullable PLikeComment pLikeComment) {
                NetModelCallback netModelCallback = NetModelCallback.this;
                if (netModelCallback != null) {
                    netModelCallback.onSuccess(pLikeComment);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerMsg(@NotNull String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.onErrorHandlerMsg(msg);
                NetModelCallback netModelCallback = NetModelCallback.this;
                if (netModelCallback != null) {
                    netModelCallback.onFail(msg);
                }
            }
        });
    }

    public final void reportComment(int i, @NotNull final NetModelCallback<PReportComment> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ((Api) getApi(Api.class)).reportComment(convertBaseReq(Integer.valueOf(i))).compose(Transformer.getInstance().composeNoLoading()).subscribe(new ResultHandleSubscriber<PReportComment>() { // from class: com.seven.movie.comment.app.service.CommentModelServiceImpl$reportComment$1
            public void onSuccessHandler(@NotNull PReportComment data) {
                Intrinsics.checkNotNullParameter(data, "data");
                NetModelCallback netModelCallback = NetModelCallback.this;
                if (netModelCallback != null) {
                    netModelCallback.onSuccess(data);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerMsg(@NotNull String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.onErrorHandlerMsg(msg);
                NetModelCallback netModelCallback = NetModelCallback.this;
                if (netModelCallback != null) {
                    netModelCallback.onFail(msg);
                }
            }
        });
    }

    public final void deleteComment(@NotNull QQueryComment queryComment, @NotNull final NetModelCallback<Boolean> callback) {
        Intrinsics.checkNotNullParameter(queryComment, "queryComment");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ((Api) getApi(Api.class)).deleteComment(convertBaseReq(queryComment)).compose(Transformer.getInstance().composeNoLoading()).subscribe(new ResultHandleSubscriber<Boolean>() { // from class: com.seven.movie.comment.app.service.CommentModelServiceImpl$deleteComment$1
            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public /* bridge */ /* synthetic */ void onSuccessHandler(Boolean bool) {
                onSuccessHandler(bool.booleanValue());
            }

            public void onSuccessHandler(boolean z) {
                NetModelCallback netModelCallback = NetModelCallback.this;
                if (netModelCallback != null) {
                    netModelCallback.onSuccess(Boolean.valueOf(z));
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerMsg(@NotNull String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.onErrorHandlerMsg(msg);
                NetModelCallback netModelCallback = NetModelCallback.this;
                if (netModelCallback != null) {
                    netModelCallback.onFail(msg);
                }
            }
        });
    }
}
